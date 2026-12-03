package de.jost_net.JVerein.Messaging;

import de.willuhn.jameica.messaging.Message;

public class GuiExtendMessage implements Message
{
  private final String className;

  private final Object currentObject;

  private final GuiExtension extension;

  public GuiExtendMessage(String className, Object currentObject,
      GuiExtension extension)
  {
    this.className = className;
    this.currentObject = currentObject;
    this.extension = extension;
  }

  public String getClassName()
  {
    return className;
  }

  public Object getCurrentObject()
  {
    return currentObject;
  }

  public GuiExtension getExtension()
  {
    return extension;
  }
}
