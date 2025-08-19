package com.ss.android.ugc.aweme.im.group.impl.open.schema;

import com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.SchemaParam;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.SchemaParams;

/* loaded from: classes31.dex */
public final class ShowPublicGroupActiveDialogParams extends SchemaParams {

    @SchemaParam(description = "是否使用半屏模式，0 全屏，1 半屏", isRequired = false, key = "float_mode", minVersion = "34.7.0")
    public int floatMode;
}
