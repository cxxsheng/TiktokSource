package com.ss.android.ugc.aweme.sticker.longvideo;

import X.AbstractC952740an7;
import X.C0G0D;
import X.C0M4T;
import X.C0XNL;
import X.C1338990kq6;
import X.C1665280tKN;
import X.C1665620tKv;
import X.C411100FxR;
import X.C952750an8;
import X.C952760an9;
import X.InterfaceC1665500tKj;
import X.InterfaceC1666970tN6;
import Y.ACListenerS16S0200000_2;
import Y.AConsumerS109S0100000_22;
import Y.ATListenerS613S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.InteractSceneType;
import com.ss.android.ugc.aweme.base.InteractStickerContainer;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AppointmentStickerStruct;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class LongVideoInteractStickerView extends ConstraintLayout implements InterfaceC1665500tKj {
    public InteractStickerStruct a;
    public InteractSceneType b;
    public AppointmentStickerStruct c;
    public InteractStickerParams d;
    public Aweme e;
    public Disposable f;
    public ConstraintLayout g;
    public AbstractC952740an7 h;
    public DmtTextView i;
    public LottieAnimationView j;
    public DmtTextView k;
    public DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public DmtTextView f12785m;

    @Override // X.InterfaceC1665500tKj
    public final void T9() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void U9(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final ViewGroup.LayoutParams Z9() {
        return null;
    }

    @Override // X.InterfaceC1665500tKj
    public final void clearData() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onDestroy() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onPause() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onRenderFirstFrame(String str) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void LJIILLIIL() {
        C1338990kq6.LIZIZ(this);
    }

    public final Aweme getAweme() {
        return this.e;
    }

    public final InteractStickerStruct getData() {
        return this.a;
    }

    public final InteractSceneType getInteractSceneType() {
        return this.b;
    }

    public final InteractStickerParams getInteractStickerParams() {
        return this.d;
    }

    @Override // X.InterfaceC1665500tKj
    public InteractStickerStruct getStruct() {
        return this.a;
    }

    @Override // X.InterfaceC1665500tKj
    public final void S9() {
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void D1() {
        String str;
        C1665280tKN c1665280tKN;
        if (!AccountProxyService.userService().isLogin()) {
            Context context = getContext();
            InteractStickerParams interactStickerParams = this.d;
            if (interactStickerParams == null || (c1665280tKN = interactStickerParams.LJIJI) == null || (str = c1665280tKN.LIZ) == null) {
                str = "";
            }
            AccountProxyService.showLogin(context, str, "", null, new AccountProxyService.OnLoginCallback() { // from class: X.0an6
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    this.a.H1();
                }
            });
            return;
        }
        H1();
    }

    public final void L1() {
        LottieAnimationView lottieAnimationView = this.j;
        if (lottieAnimationView != null) {
            lottieAnimationView.setImageResource(R.drawable.__res_0x7f0833ab);
            lottieAnimationView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        DmtTextView dmtTextView = this.f12785m;
        if (dmtTextView != null) {
            dmtTextView.setText(getResources().getText(R.string.__res_0x7f1185ff));
        }
        DmtTextView dmtTextView2 = this.f12785m;
        if (dmtTextView2 != null) {
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061233));
        }
    }

    public final void P1() {
        LottieAnimationView lottieAnimationView = this.j;
        if (lottieAnimationView != null) {
            lottieAnimationView.setImageResource(R.drawable.__res_0x7f0833ac);
            lottieAnimationView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        DmtTextView dmtTextView = this.f12785m;
        if (dmtTextView != null) {
            dmtTextView.setText(getResources().getText(R.string.__res_0x7f118600));
        }
        DmtTextView dmtTextView2 = this.f12785m;
        if (dmtTextView2 != null) {
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
        }
    }

    public final void H1() {
        Long lValueOf = null;
        E1("lv_button_click", null);
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        String str = "";
        if (Intrinsics.areEqual(this.h, C952750an8.LIZ)) {
            LVideoAppointmentApi.LIZ.getClass();
            LVideoAppointmentApi lVideoAppointmentApiLIZ = C411100FxR.LIZ();
            AppointmentStickerStruct appointmentStickerStruct = this.c;
            if (appointmentStickerStruct != null) {
                String str2 = appointmentStickerStruct.appointmentId;
                if (str2 != null) {
                    str = str2;
                }
                lValueOf = Long.valueOf(appointmentStickerStruct.appointmentType);
            }
            this.f = lVideoAppointmentApiLIZ.addAppointment(str, C0G0D.LJII(lValueOf)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 669), 245), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 670), 245));
            return;
        }
        LVideoAppointmentApi.LIZ.getClass();
        LVideoAppointmentApi lVideoAppointmentApiLIZ2 = C411100FxR.LIZ();
        AppointmentStickerStruct appointmentStickerStruct2 = this.c;
        if (appointmentStickerStruct2 != null) {
            String str3 = appointmentStickerStruct2.appointmentId;
            if (str3 != null) {
                str = str3;
            }
            lValueOf = Long.valueOf(appointmentStickerStruct2.appointmentType);
        }
        this.f = lVideoAppointmentApiLIZ2.clearAppointment(str, C0G0D.LJII(lValueOf)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 671), 245), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 672), 245));
    }

    public final void I1() {
        long j;
        int width;
        Video video;
        Video video2;
        String strLIZLLL;
        String strLJFF;
        String str;
        ConstraintLayout constraintLayout = this.g;
        String str2 = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            constraintLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.c9y);
        ConstraintLayout constraintLayout2 = this.g;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            constraintLayout2 = null;
        }
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout2, R.id.c93);
        this.i = dmtTextView;
        if (dmtTextView != null) {
            dmtTextView.setImportantForAccessibility(2);
        }
        ConstraintLayout constraintLayout3 = this.g;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            constraintLayout3 = null;
        }
        this.j = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout3, R.id.c90);
        ConstraintLayout constraintLayout4 = this.g;
        if (constraintLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            constraintLayout4 = null;
        }
        this.f12785m = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout4, R.id.c92);
        ConstraintLayout constraintLayout5 = this.g;
        if (constraintLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            constraintLayout5 = null;
        }
        DmtTextView dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout5, R.id.c9v);
        this.k = dmtTextView2;
        if (dmtTextView2 != null) {
            dmtTextView2.setImportantForAccessibility(2);
        }
        ConstraintLayout constraintLayout6 = this.g;
        if (constraintLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            constraintLayout6 = null;
        }
        DmtTextView dmtTextView3 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout6, R.id.c9w);
        this.l = dmtTextView3;
        if (dmtTextView3 != null) {
            dmtTextView3.setImportantForAccessibility(2);
        }
        DmtTextView dmtTextView4 = this.i;
        if (dmtTextView4 != null) {
            AppointmentStickerStruct appointmentStickerStruct = this.c;
            if (appointmentStickerStruct != null && (str = appointmentStickerStruct.title) != null) {
                str2 = str;
            }
            dmtTextView4.setText(str2);
        }
        DmtTextView dmtTextView5 = this.i;
        int height = 0;
        if (dmtTextView5 != null) {
            dmtTextView5.setVisibility(0);
        }
        AppointmentStickerStruct appointmentStickerStruct2 = this.c;
        if (appointmentStickerStruct2 != null) {
            j = appointmentStickerStruct2.onlineTime;
        } else {
            j = 0;
        }
        DmtTextView dmtTextView6 = this.k;
        if (dmtTextView6 != null) {
            if (j > 0) {
                Long lValueOf = Long.valueOf(1000 * j);
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                strLJFF = C0M4T.LJFF(lValueOf, context, System.currentTimeMillis());
            } else {
                strLJFF = "精彩即将上线";
            }
            dmtTextView6.setText(strLJFF);
        }
        DmtTextView dmtTextView7 = this.l;
        if (dmtTextView7 != null) {
            if (j > 0) {
                strLIZLLL = C0M4T.LIZLLL(Long.valueOf(j * 1000));
            } else {
                strLIZLLL = "";
            }
            dmtTextView7.setText(strLIZLLL);
        }
        if (Intrinsics.areEqual(this.h, C952760an9.LIZ)) {
            L1();
        } else {
            P1();
        }
        Aweme aweme = this.e;
        if (aweme != null && (video2 = aweme.getVideo()) != null) {
            width = video2.getWidth();
        } else {
            width = 0;
        }
        Aweme aweme2 = this.e;
        if (aweme2 != null && (video = aweme2.getVideo()) != null) {
            height = video.getHeight();
        }
        if (width > height) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.05CW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view;
                    ViewParent parent;
                    ViewParent parent2;
                    ViewParent parent3 = this.a.getParent();
                    Object parent4 = null;
                    if (parent3 != null && (parent = parent3.getParent()) != null && (parent2 = parent.getParent()) != null) {
                        parent4 = parent2.getParent();
                    }
                    if ((parent4 instanceof View) && (view = (View) parent4) != null) {
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS613S0100000_2(this.a, 10));
                    }
                }
            });
            return;
        }
        DmtTextView dmtTextView8 = this.f12785m;
        if (dmtTextView8 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView8, new ACListenerS16S0200000_2(dmtTextView8, this, 1095));
    }

    public final void setAweme(Aweme aweme) {
        this.e = aweme;
    }

    public final void setData(InteractStickerStruct interactStickerStruct) {
        this.a = interactStickerStruct;
    }

    public void setDefaultPosition(InteractStickerContainer interactStickerContainer) {
        C1338990kq6.LIZ(this, interactStickerContainer);
    }

    public final void setInteractStickerParams(InteractStickerParams interactStickerParams) {
        this.d = interactStickerParams;
    }

    @Override // X.InterfaceC1665500tKj
    public final void X9(boolean z) {
        if (z) {
            I1();
        }
    }

    @Override // X.InterfaceC1665500tKj
    public final void ba(InteractStickerContainer container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    public final void setInteractSceneType(InteractSceneType interactSceneType) {
        Intrinsics.checkNotNullParameter(interactSceneType, "<set-?>");
        this.b = interactSceneType;
    }

    @Override // X.InterfaceC1665500tKj
    public final void aa(boolean z) {
        if (z) {
            E1("lv_button_show", null);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.lon10.LongVideoInteractStickerView", "com_ss_android_ugc_aweme_sticker_longvideo_LongVideoInteractStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongVideoInteractStickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, -1);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = InteractSceneType.VIEW;
        this.h = C952750an8.LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0026 A[PHI: r1
      0x0026: PHI (r1v19 java.lang.String) = (r1v1 java.lang.String), (r1v20 java.lang.String) binds: [B:14:0x0024, B:12:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002e A[PHI: r1
      0x002e: PHI (r1v2 java.lang.String) = (r1v1 java.lang.String), (r1v19 java.lang.String), (r1v19 java.lang.String) binds: [B:14:0x0024, B:16:0x0028, B:18:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0031 A[PHI: r1 r8
      0x0031: PHI (r1v18 java.lang.String) = (r1v2 java.lang.String), (r1v19 java.lang.String) binds: [B:20:0x002f, B:18:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x0031: PHI (r8v3 java.lang.String) = (r8v0 java.lang.String), (r8v4 java.lang.String) binds: [B:20:0x002f, B:18:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0039 A[PHI: r1 r8
      0x0039: PHI (r1v3 java.lang.String) = (r1v2 java.lang.String), (r1v18 java.lang.String), (r1v18 java.lang.String) binds: [B:20:0x002f, B:22:0x0033, B:24:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x0039: PHI (r8v1 java.lang.String) = (r8v0 java.lang.String), (r8v3 java.lang.String), (r8v3 java.lang.String) binds: [B:20:0x002f, B:22:0x0033, B:24:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void E1(java.lang.String r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.longvideo.LongVideoInteractStickerView.E1(java.lang.String, java.lang.String):void");
    }

    @Override // X.InterfaceC1665500tKj
    public final void W9(InteractStickerStruct data, InteractStickerParams interactStickerParams, InteractSceneType interactSceneType, Aweme aweme, InterfaceC1666970tN6 callback) throws Throwable {
        AbstractC952740an7 abstractC952740an7;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(interactSceneType, "interactSceneType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = data;
        this.d = interactStickerParams;
        this.b = interactSceneType;
        this.c = data.appointmentInfo;
        this.e = aweme;
        Object systemService = getContext().getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) systemService, R.layout.__res_0x7f0d2214, this, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        this.g = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        AppointmentStickerStruct appointmentStickerStruct = this.c;
        if (appointmentStickerStruct != null && appointmentStickerStruct.appointmentStatus == 2) {
            abstractC952740an7 = C952760an9.LIZ;
        } else {
            abstractC952740an7 = C952750an8.LIZ;
        }
        this.h = abstractC952740an7;
        I1();
    }

    @Override // X.InterfaceC1665500tKj
    public final void Y9(InteractStickerStruct struct, NormalTrackTimeStamp location, C1665620tKv containerPosition, InteractStickerContainer container, int i, int i2, Integer num) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(containerPosition, "containerPosition");
        Intrinsics.checkNotNullParameter(container, "container");
        C1338990kq6.LIZJ(this, struct, location, containerPosition, container, i, i2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("location:x:");
        sb.append(location.getX());
        sb.append(", y:");
        sb.append(location.getY());
        sb.append(", width:");
        sb.append(location.getWidth());
        sb.append(", height:");
        sb.append(location.getHeight());
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("raw:x:");
        sb2.append(getX());
        sb2.append(" y:");
        sb2.append(getY());
        StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("topBarrier=");
        sb3.append(num);
        StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("screenWidth=");
        sb4.append(ScreenUtils.getScreenWidth(getContext()));
        StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("screenHeight=");
        sb5.append(ScreenUtils.getScreenHeight(getContext()));
        StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("getNavigationBarHeight=");
        sb6.append(ScreenUtils.getNavigationBarHeight(getContext()));
        StringBuilderCache.release(sb6);
    }
}
