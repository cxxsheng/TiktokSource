package com.tt.miniapp.video.plugin.event;

import com.tt.miniapp.video.plugin.base.IVideoPluginCommand;

/* loaded from: classes43.dex */
public class BasePluginCommand implements IVideoPluginCommand {
    public int command;
    public Object params;

    @Override // com.tt.miniapp.video.plugin.base.IVideoPluginCommand
    public int getCommand() {
        return this.command;
    }

    @Override // com.tt.miniapp.video.plugin.base.IVideoPluginCommand
    public Object getParams() {
        return this.params;
    }

    public BasePluginCommand(int i, Object obj) {
        this.command = i;
        this.params = obj;
    }
}
