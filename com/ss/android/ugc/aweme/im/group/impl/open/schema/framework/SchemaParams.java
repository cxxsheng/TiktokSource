package com.ss.android.ugc.aweme.im.group.impl.open.schema.framework;

import java.io.Serializable;

/* loaded from: classes54.dex */
public class SchemaParams implements Serializable {

    @SchemaParam(description = "调用方所属的业务线，详见 https://bytedance.larkoffice.com/wiki/SB8Uw4rJuinoEskfMibciX0yndc", isRequired = true, key = "biz_line", minVersion = "33.6.0")
    public int bizLine;

    @SchemaParam(description = "要使用的能力，比如加群弹窗、公开群创建页", isRequired = true, key = "target", minVersion = "33.6.0")
    public String target = "default_target";

    @SchemaParam(description = "调用方的业务场景，详见 https://bytedance.larkoffice.com/wiki/SB8Uw4rJuinoEskfMibciX0yndc", isRequired = true, key = "biz_scene", minVersion = "33.6.0")
    public String bizScene = "default_biz_scene";

    @SchemaParam(description = "来源，用于埋点，需要 DA 给分配一个 value", isRequired = true, key = "enter_from", minVersion = "33.6.0")
    public String enterFrom = "default_enter_from";

    @SchemaParam(description = "来源，用于埋点，需要 DA 给分配一个 value", isRequired = true, key = "enter_method", minVersion = "33.6.0")
    public String enterMethod = "default_enter_method";
}
