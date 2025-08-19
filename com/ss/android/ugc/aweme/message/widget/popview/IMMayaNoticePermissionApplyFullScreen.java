package com.ss.android.ugc.aweme.message.widget.popview;

import X.C20539915Is;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

@ABKey("im_ds_notice_permission_apply_full_screen")
/* loaded from: classes38.dex */
public final class IMMayaNoticePermissionApplyFullScreen {
    public static final IMMayaNoticePermissionApplyFullScreen LIZ = new IMMayaNoticePermissionApplyFullScreen();

    @Group(isDefault = true)
    public static final C20539915Is LIZIZ;
    public static C20539915Is LIZJ;
    public static final Lazy LIZLLL;

    static {
        C20539915Is c20539915Is = new C20539915Is();
        c20539915Is.LJIIJJI(Boolean.TRUE);
        LIZIZ = c20539915Is;
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(216));
    }

    public static C20539915Is LIZ(IMMayaNoticePermissionApplyFullScreen iMMayaNoticePermissionApplyFullScreen) {
        iMMayaNoticePermissionApplyFullScreen.getClass();
        C20539915Is c20539915Is = LIZJ;
        if (c20539915Is == null) {
            ABManager aBManager = ABManager.getInstance();
            c20539915Is = LIZIZ;
            C20539915Is c20539915Is2 = (C20539915Is) aBManager.getValueSafely(true, "im_ds_notice_permission_apply_full_screen", 31744, C20539915Is.class, c20539915Is);
            if (c20539915Is2 != null) {
                c20539915Is = c20539915Is2;
            }
            if (!Intrinsics.areEqual(c20539915Is.LJII(), Boolean.TRUE)) {
                LIZJ = c20539915Is;
            } else {
                Lazy lazy = LIZLLL;
                LIZJ = (C20539915Is) lazy.getValue();
                return (C20539915Is) lazy.getValue();
            }
        }
        return c20539915Is;
    }
}
