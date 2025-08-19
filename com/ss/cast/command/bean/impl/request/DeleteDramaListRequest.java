package com.ss.cast.command.bean.impl.request;

import com.ss.cast.command.bean.api.BaseCmd;
import com.ss.cast.command.bean.impl.cmd.DeleteDramaListCmd;
import java.util.List;

/* loaded from: classes43.dex */
public class DeleteDramaListRequest extends BaseCmd<DeleteDramaListCmd> {
    public DeleteDramaListRequest(String str, List<String> list) {
        super(str);
        this.body = new DeleteDramaListCmd(list);
    }
}
