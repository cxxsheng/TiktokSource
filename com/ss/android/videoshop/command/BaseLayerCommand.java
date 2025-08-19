package com.ss.android.videoshop.command;

/* loaded from: classes40.dex */
public class BaseLayerCommand implements IVideoLayerCommand {
    public int command;
    public Object params;

    @Override // com.ss.android.videoshop.command.IVideoLayerCommand
    public int getCommand() {
        return this.command;
    }

    @Override // com.ss.android.videoshop.command.IVideoLayerCommand
    public Object getParams() {
        return this.params;
    }

    public BaseLayerCommand(int i) {
        this.command = i;
    }

    public BaseLayerCommand(int i, Object obj) {
        this.command = i;
        this.params = obj;
    }
}
