package com.bytedance.android.xr.widget.dialog;

import X.C1814480xD1;
import X.C1817500xHt;
import X.C1822360xPj;
import X.InterpolatorC836960Wlf;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.group.room.RoomRole;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.widget.dialog.FeedShareMoreFunctionDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class FeedShareMoreFunctionDialog extends PopupWindow {
    public final Context LIZ;
    public final int[] LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;
    public final Lazy LJIJI;
    public final Lazy LJIJJ;
    public final Lazy LJIJJLI;
    public final Lazy LJIL;
    public final Lazy LJJ;
    public String LJJI;

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        if (isShowing()) {
            LIZIZ(false, this.LIZLLL);
        }
    }

    public final void LJIIIIZZ() {
        ((ImageView) this.LJIILLIIL.getValue()).setImageResource(R.drawable.__res_0x7f082ee2);
        ((TextView) this.LJIILL.getValue()).setText(this.LIZ.getResources().getText(R.string.__res_0x7f11baf7));
    }

    public final void LJFF() throws JSONException {
        ServerRoom serverRoom;
        String str;
        XRLiveCoreController.a.getClass();
        XrRoomInfo xrRoomInfo = XRLiveCoreController.e;
        if (xrRoomInfo != null && xrRoomInfo.LJJJJ() && (serverRoom = xrRoomInfo.LIZJ) != null && serverRoom.isCoPlayWatch()) {
            View view = (View) this.LJIJJLI.getValue();
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = (View) this.LJJ.getValue();
            if (view2 != null) {
                view2.setVisibility(0);
            }
            String str2 = C1817500xHt.LIZ;
            String strLJIIZILJ = xrRoomInfo.LJIIZILJ();
            if (xrRoomInfo.LIZ == RoomRole.CALLER) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            C1817500xHt.LJIIL(strLJIIZILJ, str, "show");
            return;
        }
        View view3 = (View) this.LJJ.getValue();
        if (view3 != null) {
            view3.setVisibility(8);
        }
        View view4 = (View) this.LJIJJLI.getValue();
        if (view4 == null) {
            return;
        }
        view4.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII() {
        /*
            r3 = this;
            kotlin.Lazy r0 = r3.LJIIZILJ
            java.lang.Object r0 = r0.getValue()
            android.view.View r0 = (android.view.View) r0
            java.lang.String r2 = "<get-reportLayout>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            X.C1822360xPj.LJFF(r0)
            kotlin.Lazy r0 = r3.LJII
            java.lang.Object r0 = r0.getValue()
            android.view.View r0 = (android.view.View) r0
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            r0 = 160(0xa0, float:2.24E-43)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Number r0 = X.C1814130xCS.LIZ(r0)
            int r0 = r0.intValue()
            r1.width = r0
            com.bytedance.android.xr.business.manager.xr.XRLiveCoreController r0 = com.bytedance.android.xr.business.manager.xr.XRLiveCoreController.a
            r0.getClass()
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = com.bytedance.android.xr.business.manager.xr.XRLiveCoreController.e
            if (r0 == 0) goto L61
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r0.LIZJ
            if (r0 == 0) goto L61
            boolean r1 = r0.isCoPlayWatch()
            r0 = 1
            if (r1 != r0) goto L61
        L40:
            java.lang.String r1 = "<get-dividerReporter>(...)"
            if (r0 == 0) goto L63
            kotlin.Lazy r0 = r3.LJIIZILJ
            java.lang.Object r0 = r0.getValue()
            android.view.View r0 = (android.view.View) r0
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            X.C1822360xPj.LJI(r0)
            kotlin.Lazy r0 = r3.LJIL
            java.lang.Object r0 = r0.getValue()
            android.view.View r0 = (android.view.View) r0
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            X.C1822360xPj.LJI(r0)
            return
        L61:
            r0 = 0
            goto L40
        L63:
            kotlin.Lazy r0 = r3.LJIL
            java.lang.Object r0 = r0.getValue()
            android.view.View r0 = (android.view.View) r0
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            X.C1822360xPj.LJFF(r0)
            kotlin.Lazy r0 = r3.LJIIZILJ
            java.lang.Object r0 = r0.getValue()
            android.view.View r0 = (android.view.View) r0
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            X.C1822360xPj.LJFF(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.widget.dialog.FeedShareMoreFunctionDialog.LJII():void");
    }

    public static void LIZ(FeedShareMoreFunctionDialog feedShareMoreFunctionDialog) {
        super.dismiss();
    }

    public final void LJ(boolean z) {
        C1814480xD1.LIZJ(this.LJJI);
        if (z) {
            ((ImageView) this.LJIIJ.getValue()).setImageResource(R.drawable.__res_0x7f087505);
            ((TextView) this.LJIIIZ.getValue()).setText(this.LIZ.getResources().getText(R.string.__res_0x7f11ba0b));
        } else {
            ((ImageView) this.LJIIJ.getValue()).setImageResource(R.drawable.__res_0x7f087504);
            ((TextView) this.LJIIIZ.getValue()).setText(this.LIZ.getResources().getText(R.string.__res_0x7f11ba0c));
        }
    }

    public final void LJI(boolean z) {
        C1814480xD1.LIZLLL(this.LJJI);
        if (z) {
            ((ImageView) this.LJIILIIL.getValue()).setImageResource(R.drawable.__res_0x7f08750a);
            ((TextView) this.LJIIL.getValue()).setText(this.LIZ.getResources().getText(R.string.__res_0x7f11baea));
        } else {
            ((ImageView) this.LJIILIIL.getValue()).setImageResource(R.drawable.__res_0x7f087509);
            ((TextView) this.LJIIL.getValue()).setText(this.LIZ.getResources().getText(R.string.__res_0x7f11baec));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedShareMoreFunctionDialog(Context context) {
        super(LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4524, (ViewGroup) null), -2, -2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = new int[2];
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<View>() { // from class: com.bytedance.android.xr.widget.dialog.FeedShareMoreFunctionDialog$arrowView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ View invoke() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0.getContentView(), R.id._5dp_res_0x7f0acb8f);
            }
        });
        this.LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 216));
        this.LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<View>() { // from class: com.bytedance.android.xr.widget.dialog.FeedShareMoreFunctionDialog$rootLayout$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ View invoke() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0.getContentView(), R.id.dialog_container);
            }
        });
        this.LJII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 224));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<View>() { // from class: com.bytedance.android.xr.widget.dialog.FeedShareMoreFunctionDialog$cameraView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ View invoke() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0.getContentView(), R.id.rjk);
            }
        });
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<TextView>() { // from class: com.bytedance.android.xr.widget.dialog.FeedShareMoreFunctionDialog$cameraTextView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ TextView invoke() {
                return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0.getContentView(), R.id.rjm);
            }
        });
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<ImageView>() { // from class: com.bytedance.android.xr.widget.dialog.FeedShareMoreFunctionDialog$cameraImageView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ImageView invoke() {
                return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0.getContentView(), R.id.rjl);
            }
        });
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<View>() { // from class: com.bytedance.android.xr.widget.dialog.FeedShareMoreFunctionDialog$micView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ View invoke() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0.getContentView(), R.id.rj7);
            }
        });
        this.LJIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<TextView>() { // from class: com.bytedance.android.xr.widget.dialog.FeedShareMoreFunctionDialog$micTextView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ TextView invoke() {
                return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0.getContentView(), R.id.rj9);
            }
        });
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<ImageView>() { // from class: com.bytedance.android.xr.widget.dialog.FeedShareMoreFunctionDialog$micImageView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ImageView invoke() {
                return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0.getContentView(), R.id.rj8);
            }
        });
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<View>() { // from class: com.bytedance.android.xr.widget.dialog.FeedShareMoreFunctionDialog$volumeView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ View invoke() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0.getContentView(), R.id.rhm);
            }
        });
        this.LJIILL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<TextView>() { // from class: com.bytedance.android.xr.widget.dialog.FeedShareMoreFunctionDialog$volumeTextView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ TextView invoke() {
                return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0.getContentView(), R.id.rho);
            }
        });
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<ImageView>() { // from class: com.bytedance.android.xr.widget.dialog.FeedShareMoreFunctionDialog$volumeImageView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ImageView invoke() {
                return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0.getContentView(), R.id.rhn);
            }
        });
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 223));
        this.LJIJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 222));
        this.LJIJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 221));
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 220));
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 217));
        this.LJIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 219));
        this.LJJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 218));
        setOutsideTouchable(true);
        setFocusable(true);
    }

    public final void LIZIZ(final boolean z, boolean z2) {
        float f;
        float f2;
        long j;
        InterpolatorC836960Wlf interpolatorC836960Wlf;
        if (this.LIZJ) {
            return;
        }
        this.LIZJ = true;
        float f3 = 0.0f;
        if (z) {
            f = 0.0f;
            f2 = 1.0f;
            j = 250;
        } else {
            f = 1.0f;
            f2 = 0.0f;
            j = 300;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(f, f2);
        if (z2) {
            f3 = 1.0f;
        }
        ScaleAnimation scaleAnimation = new ScaleAnimation(f, f2, f, f2, 1, 0.9f, 1, f3);
        if (z) {
            interpolatorC836960Wlf = new InterpolatorC836960Wlf(0.3f, 1.0f, 0.7f, 1.0f);
        } else {
            interpolatorC836960Wlf = new InterpolatorC836960Wlf(0.25f, 0.1f, 0.25f, 1.0f);
        }
        TimonTransmit.android_view_View_postDelayed((View) this.LJI.getValue(), new Runnable() { // from class: X.0xAW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeedShareMoreFunctionDialog feedShareMoreFunctionDialog = this.a;
                feedShareMoreFunctionDialog.LIZJ = false;
                ((View) feedShareMoreFunctionDialog.LJI.getValue()).clearAnimation();
                if (!z && this.a.isShowing()) {
                    FeedShareMoreFunctionDialog feedShareMoreFunctionDialog2 = this.a;
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        FeedShareMoreFunctionDialog.LIZ(feedShareMoreFunctionDialog2);
                        return;
                    }
                    if (C1261570ipE.LIZIZ()) {
                        C851540XLx.LIZ(feedShareMoreFunctionDialog2);
                    }
                    FeedShareMoreFunctionDialog.LIZ(feedShareMoreFunctionDialog2);
                }
            }
        }, j);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(alphaAnimation);
        animationSet.addAnimation(scaleAnimation);
        animationSet.setFillAfter(true);
        animationSet.setRepeatCount(0);
        animationSet.setDuration(j);
        animationSet.setInterpolator(interpolatorC836960Wlf);
        ((View) this.LJI.getValue()).startAnimation(animationSet);
    }

    public final void LIZLLL(View anchorView, String str, boolean z) {
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        this.LJJI = str;
        this.LIZLLL = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(anchorView, this.LIZIZ);
        View view = (View) this.LJIIJJI.getValue();
        Intrinsics.checkNotNullExpressionValue(view, "<get-micView>(...)");
        C1822360xPj.LJFF(view);
        LJ(z);
        LJIIIIZZ();
        View view2 = (View) this.LJIJ.getValue();
        Intrinsics.checkNotNullExpressionValue(view2, "<get-inviteView>(...)");
        C1822360xPj.LJI(view2);
        ((TextView) this.LJIJI.getValue()).setText(this.LIZ.getResources().getText(R.string.__res_0x7f11ba1d));
        ((ImageView) this.LJIJJ.getValue()).setImageResource(R.drawable.__res_0x7f082fb8);
        LJII();
        LJFF();
        View view3 = (View) this.LJFF.getValue();
        Intrinsics.checkNotNullExpressionValue(view3, "<get-arrowUpView>(...)");
        C1822360xPj.LJI(view3);
        View view4 = (View) this.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(view4, "<get-arrowView>(...)");
        C1822360xPj.LJFF(view4);
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(anchorView, iArr);
        getContentView().measure(0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this, anchorView, 0, ((iArr[0] + anchorView.getWidth()) + 25) - getContentView().getMeasuredWidth(), (iArr[1] - getContentView().getMeasuredHeight()) - 30);
        LIZIZ(true, true);
    }

    public final void LIZJ(final View anchorView, String str, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        this.LJJI = str;
        this.LIZLLL = false;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(anchorView, this.LIZIZ);
        View view = (View) this.LJIJ.getValue();
        Intrinsics.checkNotNullExpressionValue(view, "<get-inviteView>(...)");
        C1822360xPj.LJFF(view);
        LJ(z);
        LJI(z2);
        LJIIIIZZ();
        LJII();
        LJFF();
        TimonTransmit.android_view_View_post((View) this.LJ.getValue(), new Runnable() { // from class: X.0xAX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view2 = (View) this.a.LJ.getValue();
                FeedShareMoreFunctionDialog feedShareMoreFunctionDialog = this.a;
                View view3 = anchorView;
                feedShareMoreFunctionDialog.getClass();
                view2.setTranslationX((-((view3.getRight() - view3.getLeft()) - (((View) feedShareMoreFunctionDialog.LJ.getValue()).getRight() - ((View) feedShareMoreFunctionDialog.LJ.getValue()).getLeft()))) / 2.0f);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(this, anchorView, 0, 0);
        LIZIZ(true, false);
    }
}
