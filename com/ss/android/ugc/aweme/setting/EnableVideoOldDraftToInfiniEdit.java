package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("enable_video_old_draft_to_infini_edit")
/* loaded from: classes11.dex */
public final class EnableVideoOldDraftToInfiniEdit {

    @Group(english = "default", value = "线上")
    public static final boolean DEFAULT = false;
    public static final EnableVideoOldDraftToInfiniEdit INSTANCE = new EnableVideoOldDraftToInfiniEdit();

    @Group(isDefault = true, value = "支持跳转Infini编辑页面")
    public static final boolean OPEN = true;
    public static final Lazy isEnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(351));

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    public final boolean getOPEN() {
        return OPEN;
    }

    public final boolean isEnable() {
        return ((Boolean) isEnable$delegate.getValue()).booleanValue();
    }
}
