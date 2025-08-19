package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("reupload_anchor_priority_adjust")
/* loaded from: classes.dex */
public final class ReuploadAnchorPriorityAdjust {

    @Group(isDefault = true, value = "关闭")
    public static final boolean DEFAULT = false;
    public static final ReuploadAnchorPriorityAdjust INSTANCE = new ReuploadAnchorPriorityAdjust();

    @Group("开启")
    public static final boolean ENABLE = true;
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy((ReuploadAnchorPriorityAdjust$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.setting.ReuploadAnchorPriorityAdjust$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "reupload_anchor_priority_adjust", 31744, false));
        }
    });

    @JvmStatic
    public static /* synthetic */ void getEnable$annotations() {
    }

    public static final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
