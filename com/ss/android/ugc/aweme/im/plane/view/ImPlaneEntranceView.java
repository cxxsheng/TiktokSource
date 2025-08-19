package com.ss.android.ugc.aweme.im.plane.view;

import X.C0XNL;
import X.C1750190vXK;
import X.C1BN0;
import X.C20637715iW;
import X.InterfaceC1109500erx;
import X.InterfaceC1863550yUA;
import X.InterfaceC20636315iI;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.OpenResultCallback;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.plane.view.ImPlaneEntranceView;
import com.ss.android.ugc.aweme.im.plane.view.ImPlaneEntranceViewManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.experiment.ABImGlobalPlaneExp;
import com.ss.android.ugc.aweme.im.service.experiment.ImRedPointSizeOpt;
import com.ss.android.ugc.aweme.im.service.service.EnterMessageListActivityParams;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.topwindow.data.GlobalPlaneTopWindowManager;
import com.ss.android.ugc.aweme.im.zoom.IMViewZoomHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.MainTopbarIconServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class ImPlaneEntranceView extends ConstraintLayout implements InterfaceC20636315iI {
    public final String a;
    public ImageView b;
    public TextView c;
    public ViewGroup d;
    public boolean e;
    public RemoteImageView f;
    public DuxBadgeView g;

    public final boolean getAlreadyShowNewMsgForProfile() {
        return this.e;
    }

    public final RemoteImageView getAvatarIv() {
        return this.f;
    }

    public final String getFirstTabId() {
        return this.a;
    }

    public final ImageView getIconIv() {
        return this.b;
    }

    public final ViewGroup getIconIvContainer() {
        return this.d;
    }

    public final TextView getIconTv() {
        return this.c;
    }

    public final DuxBadgeView getRedTipsCountViewNew() {
        return this.g;
    }

    @Override // X.InterfaceC20636315iI
    public View getAnchorView() {
        RemoteImageView remoteImageView = this.f;
        if (remoteImageView != null && remoteImageView.getVisibility() == 0) {
            return this.f;
        }
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ImPlaneEntranceViewManager.LJ(this, "onAttachedToWindow");
        if (ImPlaneEntranceViewManager.LJII) {
            ImPlaneEntranceViewManager.LJFF(ImPlaneEntranceViewManager.LJI);
        }
    }

    public final void E1() {
        String str;
        InterfaceC1863550yUA imGlobalPlaneService = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getImGlobalPlaneService();
        EnterMessageListActivityParams enterMessageListActivityParams = new EnterMessageListActivityParams();
        if (Intrinsics.areEqual(this.a, "homepage_familiar")) {
            str = "from_global_plane_familiar";
        } else if (Intrinsics.areEqual(this.a, "homepage_profile")) {
            str = "from_global_plane_profiler";
        } else {
            str = "from_global_plane_feed";
        }
        enterMessageListActivityParams.setEnterFrom(str);
        imGlobalPlaneService.LIZ(enterMessageListActivityParams, new OpenResultCallback() { // from class: X.15is
            @Override // com.bytedance.router.OpenResultCallback
            public final void onActionResult(Object obj) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onFail(String str2, String str3) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onIntercept(String str2) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onMatched(String str2) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onMissed(String str2) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onSuccess() {
            }
        });
        if (Intrinsics.areEqual(this.a, "homepage_profile")) {
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.15eU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.setAlreadyShowNewMsgForProfile(true);
                    ImPlaneEntranceView imPlaneEntranceView = this.a;
                    Set<ImPlaneEntranceView> set = ImPlaneEntranceViewManager.LIZ;
                    imPlaneEntranceView.D1(ImPlaneEntranceViewManager.LJI);
                }
            }, 500L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Set<ImPlaneEntranceView> set = ImPlaneEntranceViewManager.LIZ;
        Set<ImPlaneEntranceView> set2 = ImPlaneEntranceViewManager.LIZ;
        set2.remove(this);
        if (set2.isEmpty()) {
            IMKevaConfig.Companion.getClass();
            ImPlaneEntranceViewManager.LJI((UrlModel) GsonUtil.LIZ(C1750190vXK.LIZ().getImPlaneTopKAvatarSp(), UrlModel.class));
            ImPlaneEntranceViewManager.LJII(C1750190vXK.LIZ().getImPlaneTopKUid());
            ImPlaneEntranceViewManager.LJFF = false;
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.bH0(ImPlaneEntranceViewManager.LJIIIZ);
            }
        }
    }

    public final void setAlreadyShowNewMsgForProfile(boolean z) {
        this.e = z;
    }

    public final void setAvatarIv(RemoteImageView remoteImageView) {
        this.f = remoteImageView;
    }

    public final void setIconIv(ImageView imageView) {
        this.b = imageView;
    }

    public final void setIconIvContainer(ViewGroup viewGroup) {
        this.d = viewGroup;
    }

    public final void setIconTv(TextView textView) {
        this.c = textView;
    }

    public final void setRedTipsCountViewNew(DuxBadgeView duxBadgeView) {
        this.g = duxBadgeView;
    }

    @Override // X.InterfaceC20636315iI
    public final void LLFFF(int i) {
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setColorFilter(i);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.plane.v.ImPlaneEntranceView", "com_ss_android_ugc_aweme_im_plane_view_ImPlaneEntranceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void D1(int i) {
        ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(this, 324);
        ALambdaS873S0100000_42 aLambdaS873S0100000_422 = new ALambdaS873S0100000_42(this, 327);
        ALambdaS873S0100000_42 aLambdaS873S0100000_423 = new ALambdaS873S0100000_42(this, 325);
        ALambdaS873S0100000_42 aLambdaS873S0100000_424 = new ALambdaS873S0100000_42(this, 326);
        new ALambdaS873S0100000_42(this, 328);
        InterfaceC1863550yUA.LIZ.getClass();
        C20637715iW c20637715iW = ABImGlobalPlaneExp.LIZ;
        if (i > 0) {
            RemoteImageView remoteImageView = this.f;
            if (remoteImageView != null && remoteImageView.getVisibility() == 0) {
                if (this.e) {
                    aLambdaS873S0100000_423.invoke();
                    return;
                } else {
                    aLambdaS873S0100000_424.invoke();
                    return;
                }
            }
            if (this.e) {
                aLambdaS873S0100000_42.invoke();
                return;
            } else {
                aLambdaS873S0100000_422.invoke();
                return;
            }
        }
        aLambdaS873S0100000_42.invoke();
    }

    public ImPlaneEntranceView(Context context) throws Throwable {
        int i;
        super(context);
        this.a = "homepage_familiar";
        if (Intrinsics.areEqual("homepage_familiar", "homepage_profile")) {
            i = R.layout.__res_0x7f0d1bce;
        } else {
            i = R.layout.__res_0x7f0d1bcd;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, this, true);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.icon_iv);
        this.b = imageView;
        if (imageView != null) {
            imageView.setScaleType(ImageView.ScaleType.CENTER);
        }
        ImageView imageView2 = this.b;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avatar_iv);
        this.f = remoteImageView;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(8);
        }
        DuxBadgeView duxBadgeView = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vtp);
        this.g = duxBadgeView;
        if (duxBadgeView != null) {
            duxBadgeView.LJJ(ImRedPointSizeOpt.LIZ().LIZ(), (int) (ImRedPointSizeOpt.LIZ().LIZIZ() * IMViewZoomHelper.LIZ()));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS16S0200000_2(this, this, 685));
        ImageView imageView3 = this.b;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS16S0200000_2(imageView3, this, 686));
        }
        RemoteImageView remoteImageView2 = this.f;
        if (remoteImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView2, new ACListenerS40S0100000_2(this, 2639));
        }
        if (Intrinsics.areEqual("homepage_familiar", "homepage_profile")) {
            this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k15);
            this.d = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k0m);
            ImageView imageView4 = this.b;
            if (imageView4 != null) {
                imageView4.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            }
        }
        Set<ImPlaneEntranceView> set = ImPlaneEntranceViewManager.LIZ;
        if (!ImPlaneEntranceViewManager.LJFF) {
            ImPlaneEntranceViewManager.LJFF = true;
            IMKevaConfig.Companion.getClass();
            ImPlaneEntranceViewManager.LJI((UrlModel) GsonUtil.LIZ(C1750190vXK.LIZ().getImPlaneTopKAvatarSp(), UrlModel.class));
            ImPlaneEntranceViewManager.LJII(C1750190vXK.LIZ().getImPlaneTopKUid());
            ImTask.callInBackground("TopKAvatarShowMode_tryInit", new Callable() { // from class: X.15ir
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
                    if (mPFTabChangeAbility != null) {
                        mPFTabChangeAbility.kf1(ImPlaneEntranceViewManager.LJIIIZ);
                    }
                    ImPlaneEntranceViewManager.LJIIIIZZ();
                    return Unit.INSTANCE;
                }
            });
            AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.15ip
                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final /* synthetic */ AccountListenerParam getListenerParam() {
                    return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final String getListenerTag() {
                    return "ImPlaneEntranceView";
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final void onAccountResult(int i2, boolean z, int i3, User user) {
                    if (z && i2 == 3) {
                        ImPlaneEntranceViewManager.LJFF(0);
                    }
                }
            });
        }
        ImPlaneEntranceViewManager.LIZ.add(this);
        if (Intrinsics.areEqual("homepage_familiar", "homepage_profile")) {
            InterfaceC1863550yUA.LIZ.getClass();
            C20637715iW c20637715iW = ABImGlobalPlaneExp.LIZ;
            ImageView imageView5 = this.b;
            if (imageView5 != null) {
                imageView5.setImageResource(R.drawable.im_plane_entrance);
            }
        } else {
            ImageView imageView6 = this.b;
            if (imageView6 != null) {
                InterfaceC1863550yUA.LIZ.getClass();
                C20637715iW c20637715iW2 = ABImGlobalPlaneExp.LIZ;
                ImageView imageView7 = this.b;
                if (imageView7 != null) {
                    imageView7.setImageResource(R.drawable.im_plane_entrance);
                }
                if (Intrinsics.areEqual("homepage_familiar", "homepage_home")) {
                    MainTopbarIconServiceImpl.LJFF().LIZ(imageView6, R.drawable.im_plane_entrance, R.drawable.im_plane_entrance_night);
                }
            }
        }
        if (Intrinsics.areEqual("homepage_familiar", "homepage_home") || Intrinsics.areEqual("homepage_familiar", "homepage_familiar")) {
            GlobalPlaneTopWindowManager globalPlaneTopWindowManager = GlobalPlaneTopWindowManager.a;
            ((ArrayList) GlobalPlaneTopWindowManager.h).add(new InterfaceC1109500erx() { // from class: X.15io
                @Override // X.InterfaceC1109500erx
                public final void LIZ(String from, boolean z) {
                    Intrinsics.checkNotNullParameter(from, "from");
                    Set<ImPlaneEntranceView> set2 = ImPlaneEntranceViewManager.LIZ;
                    ImPlaneEntranceViewManager.LJ(this.LIZ, "GlobalPlaneTopWindowManager.addShowStateObserver");
                }
            });
        }
    }
}
