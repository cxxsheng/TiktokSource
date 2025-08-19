package com.ss.cast.command.bean.impl.cmd;

import com.ss.cast.command.bean.api.Cmd;
import java.util.List;

/* loaded from: classes43.dex */
public class DeleteDramaListCmd extends Cmd {
    public List<String> dramaIds;

    public List<String> getDramaIds() {
        return this.dramaIds;
    }

    public void setDramaIds(List<String> list) {
        this.dramaIds = list;
    }

    public DeleteDramaListCmd(List<String> list) {
        super("DeleteDramaList");
        this.dramaIds = list;
    }
}
