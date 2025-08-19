package com.bytedance.android.livesdk.popup.manager;

import X.C1254800ieJ;
import X.C1FXQ;
import X.C1FXS;
import X.C1FXX;
import android.view.View;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.popup.manager.LivePopupInfo;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class LivePopupWindow extends PopupWindow {
    public final LivePopupWindowManager LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;
    public C1FXX LJ;
    public LivePopupInfo LJFF;

    public LivePopupWindow() {
        this(null, 0, 0, false);
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        LivePopupInfo livePopupInfo = this.LJFF;
        if (livePopupInfo != null) {
            livePopupInfo.LIZ(LivePopupInfo.State.DISMISSED);
        }
    }

    public static void LIZ(LivePopupWindow livePopupWindow) {
        super.dismiss();
    }

    public final void setPriorityLevel(int i) {
        this.LIZIZ = i;
    }

    @Override // android.widget.PopupWindow
    public final void showAsDropDown(View anchor) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(this, anchor, 0, 0);
    }

    @Override // android.widget.PopupWindow
    public final void showAsDropDown(View anchor, int i, int i2) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(this, anchor, i, i2, 8388659);
    }

    public LivePopupWindow(View view, int i, int i2, boolean z) {
        super(view, i, i2, z);
        this.LIZ = LivePopupWindowManager.LIZLLL.getValue();
        this.LIZIZ = 1;
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View anchor, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        this.LJFF = this.LIZ.LIZ(this, new C1FXQ(i, i2, i3, anchor), this.LJ);
    }

    @Override // android.widget.PopupWindow
    public void showAtLocation(View parent, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.LJFF = this.LIZ.LIZ(this, new C1FXS(i, i2, i3, parent), this.LJ);
    }

    public static void LIZIZ(LivePopupWindow livePopupWindow, View view, int i, int i2, int i3) {
        Intrinsics.checkNotNull(livePopupWindow, "null cannot be cast to non-null type android.widget.PopupWindow");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(livePopupWindow);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(livePopupWindow);
        }
        super.showAsDropDown(view, i, i2, i3);
        C1254800ieJ.LIZ(livePopupWindow);
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(livePopupWindow, view);
    }

    public static void LIZJ(LivePopupWindow livePopupWindow, View view, int i, int i2, int i3) {
        Intrinsics.checkNotNull(livePopupWindow, "null cannot be cast to non-null type android.widget.PopupWindow");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(livePopupWindow);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(livePopupWindow);
        }
        super.showAtLocation(view, i, i2, i3);
        C1254800ieJ.LIZ(livePopupWindow);
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(livePopupWindow, view);
    }
}
