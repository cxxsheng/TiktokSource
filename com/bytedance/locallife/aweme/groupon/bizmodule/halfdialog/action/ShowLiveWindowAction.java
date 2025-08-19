package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.action;

import X.C1017960cUJ;
import android.app.Dialog;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.locallife.aweme.groupon.struct.NearbyLiveWindowStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ShowLiveWindowAction {
    public static final /* synthetic */ int LJI = 0;
    public final NearbyLiveWindowStruct LIZ;
    public final NearbyPageType LIZIZ;
    public DialogFragment LIZJ;
    public Fragment LIZLLL;
    public boolean LJ;
    public final Lazy LJFF;

    public final FrameLayout LIZ() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Dialog dialog;
        Window window;
        DialogFragment dialogFragment = this.LIZJ;
        if (dialogFragment != null && (dialog = dialogFragment.getDialog()) != null && (window = dialog.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        if (!(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof FrameLayout)) {
            return null;
        }
        return (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
    }

    public final FrameLayout LIZIZ() {
        View view;
        Fragment fragment = this.LIZLLL;
        if (fragment != null) {
            view = fragment.getView();
        } else {
            view = null;
        }
        if (!(view instanceof FrameLayout)) {
            return null;
        }
        return (FrameLayout) view;
    }

    public final void LIZJ() {
        DialogFragment dialogFragment;
        FrameLayout frameLayoutLIZ;
        if (!this.LJ || (dialogFragment = this.LIZJ) == null) {
            return;
        }
        if (this.LIZ.getShowScene() == 1) {
            frameLayoutLIZ = LIZIZ();
        } else {
            frameLayoutLIZ = LIZ();
        }
        if (frameLayoutLIZ == null) {
            return;
        }
        C1017960cUJ c1017960cUJ = C1017960cUJ.LIZ;
        C1017960cUJ.LIZLLL(dialogFragment, frameLayoutLIZ, this.LIZIZ);
        this.LJ = false;
    }

    public final void LIZLLL() {
        Fragment fragment;
        InnerContextEntity.InnerFloatExtra innerFloatExtra;
        FrameLayout frameLayoutLIZIZ = LIZIZ();
        if (frameLayoutLIZIZ == null || (fragment = this.LIZLLL) == null) {
            return;
        }
        C1017960cUJ c1017960cUJ = C1017960cUJ.LIZ;
        if (C1017960cUJ.LJ() && (innerFloatExtra = C1017960cUJ.LJI) != null) {
            InnerContextEntity.InnerFloatExtra innerFloatExtra2 = new InnerContextEntity.InnerFloatExtra();
            innerFloatExtra2.setRequestPage(innerFloatExtra.getRequestPage());
            innerFloatExtra2.setBusinessLine(innerFloatExtra.getBusinessLine());
            innerFloatExtra2.setEnterRoomId(innerFloatExtra.getEnterRoomId());
            innerFloatExtra2.setMobParams(innerFloatExtra.getMobParams());
            innerFloatExtra2.setParams(innerFloatExtra.getParams());
            innerFloatExtra2.setEnableChangePosition(innerFloatExtra.getEnableChangePosition());
            innerFloatExtra2.setExtParams(innerFloatExtra.getExtParams());
            innerFloatExtra2.setMute(innerFloatExtra.getMute());
            innerFloatExtra2.setForceNewActivityWhenJumpRoom(innerFloatExtra.getForceNewActivityWhenJumpRoom());
            innerFloatExtra2.setFinishOnClick(innerFloatExtra.getFinishOnClick());
            innerFloatExtra2.setOnClickListener(innerFloatExtra.getOnClickListener());
            innerFloatExtra2.setForceResumeWhenStop(innerFloatExtra.getForceResumeWhenStop());
            innerFloatExtra2.setResolution(innerFloatExtra.getResolution());
            innerFloatExtra2.setInBackGroud(innerFloatExtra.getInBackGroud());
            innerFloatExtra2.setForceNotSharedLiveClient(innerFloatExtra.getForceNotSharedLiveClient());
            innerFloatExtra2.setUserCustomJump(innerFloatExtra.getUserCustomJump());
            C1017960cUJ.LJI = innerFloatExtra2;
            innerFloatExtra2.setEnableChangePosition(false);
            ILiveVideoFloatWindowService iLiveVideoFloatWindowService = C1017960cUJ.LIZJ;
            if (iLiveVideoFloatWindowService != null) {
                iLiveVideoFloatWindowService.showFloatWindow(fragment, frameLayoutLIZIZ, C1017960cUJ.LJI);
            }
        }
        this.LJ = true;
    }

    public ShowLiveWindowAction(NearbyLiveWindowStruct data, NearbyPageType type) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = data;
        this.LIZIZ = type;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 488));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(android.widget.FrameLayout r15, androidx.fragment.app.Fragment r16) {
        /*
            r14 = this;
            X.0cUJ r0 = X.C1017960cUJ.LIZ
            X.0cUK r2 = new X.0cUK
            com.bytedance.locallife.aweme.groupon.struct.NearbyLiveWindowStruct r0 = r14.LIZ
            long r3 = r0.getRoomId()
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r7 = r14.LIZIZ
            r8 = 0
            kotlin.jvm.internal.ALambdaS548S0200000_23 r9 = new kotlin.jvm.internal.ALambdaS548S0200000_23
            r0 = 6
            r6 = r15
            r9.<init>(r14, r6, r0)
            X.0bwE r10 = new X.0bwE
            r10.<init>()
            kotlin.Lazy r0 = r14.LJFF
            java.lang.Object r11 = r0.getValue()
            kotlin.jvm.functions.Function0 r11 = (kotlin.jvm.functions.Function0) r11
            com.bytedance.locallife.aweme.groupon.struct.NearbyLiveWindowStruct r0 = r14.LIZ
            java.lang.Float r0 = r0.getWindowTopPercent()
            if (r0 == 0) goto L80
            r0.floatValue()
            com.bytedance.locallife.aweme.groupon.struct.NearbyLiveWindowStruct r0 = r14.LIZ
            java.lang.Float r0 = r0.getWindowTopPercent()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            float r1 = r0.floatValue()
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L80
            com.bytedance.locallife.aweme.groupon.struct.NearbyLiveWindowStruct r0 = r14.LIZ
            java.lang.Float r0 = r0.getWindowTopPercent()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            float r1 = r0.floatValue()
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L80
            android.widget.RelativeLayout$LayoutParams r12 = new android.widget.RelativeLayout$LayoutParams
            r0 = -2
            r12.<init>(r0, r0)
            r0 = 11
            r12.addRule(r0)
            int r0 = X.C840900Ws1.LIZIZ()
            float r1 = (float) r0
            com.bytedance.locallife.aweme.groupon.struct.NearbyLiveWindowStruct r0 = r14.LIZ
            java.lang.Float r0 = r0.getWindowTopPercent()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            float r0 = r0.floatValue()
            float r1 = r1 * r0
            int r0 = (int) r1
            r12.topMargin = r0
        L72:
            r13 = 80
            r5 = r16
            r2.<init>(r3, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            X.C1017960cUJ.LJI(r2)
            r0 = 1
            r14.LJ = r0
            return
        L80:
            r12 = 0
            goto L72
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.action.ShowLiveWindowAction.LJ(android.widget.FrameLayout, androidx.fragment.app.Fragment):void");
    }
}
