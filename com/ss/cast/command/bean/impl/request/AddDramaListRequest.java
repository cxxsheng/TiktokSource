package com.ss.cast.command.bean.impl.request;

import com.byted.cast.common.bean.DramaBean;
import com.ss.cast.command.bean.api.BaseCmd;
import com.ss.cast.command.bean.impl.cmd.AddDramaListCmd;
import java.util.List;

/* loaded from: classes43.dex */
public class AddDramaListRequest extends BaseCmd<AddDramaListCmd> {
    public AddDramaListRequest(String str, List<DramaBean> list, String str2) {
        super(str);
        this.body = new AddDramaListCmd(list, str2);
    }
}
