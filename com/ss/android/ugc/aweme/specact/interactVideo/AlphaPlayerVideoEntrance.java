package com.ss.android.ugc.aweme.specact.interactVideo;

import X.C1FOJ;
import X.C1FOP;
import X.C1FOQ;
import X.C1FOS;
import X.C1FOU;
import X.C2309971FNg;
import X.C2339031GaQ;
import X.C2354571GzU;
import X.InterfaceC1139990ff8;
import X.InterfaceC21406918jI;
import X.InterfaceC21407118jK;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS235S0200000_50;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.aweme.specact.interactVideo.AlphaPlayerVideoEntrance;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.io.File;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.ALambdaS224S1100000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS91S1000000_40;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class AlphaPlayerVideoEntrance extends AbstractActivityVideoEntrance implements ByteXGenericLifecycleObserver {
    public FrameLayout r;
    public FrameLayout s;

    /* renamed from: t, reason: collision with root package name */
    public FrameLayout f12740t;
    public C2354571GzU u;
    public C2354571GzU v;
    public C2354571GzU w;
    public final C1FOS x;

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @Override // com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance, X.C1BZ0
    public final void LIZLLL() {
        CampaignLogger.INSTANCE.i("activity_video", "AlphaPlayerVideoEntrance resetViewVisibility(): start invoke");
        super.LIZLLL();
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            ViewExtensionsKt.makeGone(frameLayout);
        }
        FrameLayout frameLayout2 = this.s;
        if (frameLayout2 != null) {
            ViewExtensionsKt.makeGone(frameLayout2);
        }
        FrameLayout frameLayout3 = this.f12740t;
        if (frameLayout3 != null) {
            ViewExtensionsKt.makeGone(frameLayout3);
        }
    }

    public final void LJIJJ() {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlphaPlayerVideoEntrance releaseTempSmallVideoPlayer(): mTempSmallAlphaVideoContainer=");
        sb.append(this.f12740t);
        campaignLogger.i("activity_video", StringBuilderCache.release(sb));
        FrameLayout frameLayout = this.f12740t;
        if (frameLayout != null) {
            LJIJJLI(this.w, frameLayout);
        }
    }

    @Override // com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance
    public final void LJIILLIIL() {
        LJIJ("showBigView(): start");
        super.LJIILLIIL();
        Context context = this.h;
        if (context != null) {
            C1FOU c1fou = this.a;
            C1FOJ c1foj = c1fou.LJII;
            if (c1foj != null) {
                c1foj.LJIIIIZZ(context, new InterfaceC1139990ff8() { // from class: com.ss.android.ugc.aweme.specact.interactVideo.AlphaPlayerVideoEntrance$showBigView$1$1
                    @Override // X.InterfaceC1139990ff8
                    public final void onFail(String activityId) {
                        Intrinsics.checkNotNullParameter(activityId, "activityId");
                        C1FOU c1fou2 = this.LIZ.a;
                        C2309971FNg.LIZIZ(1, c1fou2.LIZLLL, 1, 1, c1fou2.LJFF, AFLambdaS398S0000000_40.get$arr$(123));
                        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("AlphaPlayerVideoEntrance showBigView(): mSubData.lottieResource?.loadResource failed! activity id = ");
                        sb.append(this.LIZ.a.LIZLLL);
                        campaignLogger.i("activity_video", StringBuilderCache.release(sb));
                    }

                    @Override // X.InterfaceC1139990ff8
                    public final void onSuccess(String activityId) {
                        C1FOJ c1foj2;
                        String strLIZIZ;
                        C1FOJ c1foj3;
                        String strLIZJ;
                        String strLIZIZ2;
                        String strLIZJ2;
                        FrameLayout frameLayout;
                        Intrinsics.checkNotNullParameter(activityId, "activityId");
                        this.LIZ.LJIJI(1, "showBigView(): onSuccess", activityId);
                        if (Intrinsics.areEqual(this.LIZ.a.LIZLLL, activityId) && (c1foj2 = this.LIZ.a.LJII) != null && (strLIZIZ = c1foj2.LIZIZ()) != null && strLIZIZ.length() != 0 && (c1foj3 = this.LIZ.a.LJII) != null && (strLIZJ = c1foj3.LIZJ()) != null && strLIZJ.length() != 0) {
                            if (((Boolean) ActivityVideoShowSmallOptimize.LIZ.getValue()).booleanValue() && (frameLayout = this.LIZ.s) != null) {
                                ViewExtensionsKt.makeGone(frameLayout);
                            }
                            this.LIZ.LJIIJ();
                            FrameLayout frameLayout2 = this.LIZ.r;
                            if (frameLayout2 != null) {
                                ViewExtensionsKt.LJIIIIZZ(frameLayout2);
                            }
                            ImageView imageView = this.LIZ.c;
                            if (imageView != null) {
                                ViewExtensionsKt.LJIIIIZZ(imageView);
                            }
                            AlphaPlayerVideoEntrance alphaPlayerVideoEntrance = this.LIZ;
                            C2354571GzU c2354571GzU = alphaPlayerVideoEntrance.u;
                            C1FOJ c1foj4 = alphaPlayerVideoEntrance.a.LJII;
                            String str = "";
                            if (c1foj4 == null || (strLIZIZ2 = c1foj4.LIZIZ()) == null) {
                                strLIZIZ2 = "";
                            }
                            C1FOJ c1foj5 = this.LIZ.a.LJII;
                            if (c1foj5 != null && (strLIZJ2 = c1foj5.LIZJ()) != null) {
                                str = strLIZJ2;
                            }
                            AlphaPlayerVideoEntrance.LJIL(c2354571GzU, strLIZIZ2, str, new ALambdaS881S0100000_50(this.LIZ, 272));
                            this.LIZ.LJIJ("showBigView(): onSuccess");
                            return;
                        }
                        C1FOU c1fou2 = this.LIZ.a;
                        C2309971FNg.LIZIZ(1, c1fou2.LIZLLL, 1, 1, c1fou2.LJFF, AFLambdaS398S0000000_40.get$arr$(124));
                        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("AlphaPlayerVideoEntrance showBigView(): mSubData.lottieResource path为空! activity id = ");
                        sb.append(this.LIZ.a.LIZLLL);
                        campaignLogger.i("activity_video", StringBuilderCache.release(sb));
                    }
                });
                return;
            }
            C2309971FNg.LIZIZ(1, c1fou.LIZLLL, 1, 1, c1fou.LJFF, AFLambdaS398S0000000_40.get$arr$(126));
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AlphaPlayerVideoEntrance showBigView(): mSubData.lottieResource == null activity id = ");
            sb.append(this.a.LIZLLL);
            campaignLogger.i("activity_video", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance, X.C1BZ0
    public final void unBind() {
        Lifecycle lifecycle;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.i("activity_video", "AlphaPlayerVideoEntrance unBind()");
        super.unBind();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlphaPlayerVideoEntrance releaseBigVideoPlayer(): mBigAlphaVideoContainer=");
        sb.append(this.r);
        campaignLogger.i("activity_video", StringBuilderCache.release(sb));
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            LJIJJLI(this.u, frameLayout);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("AlphaPlayerVideoEntrance releaseSmallVideoPlayer(): mSmallAlphaVideoContainer=");
        sb2.append(this.s);
        campaignLogger.i("activity_video", StringBuilderCache.release(sb2));
        FrameLayout frameLayout2 = this.s;
        if (frameLayout2 != null) {
            LJIJJLI(this.v, frameLayout2);
        }
        LJIJJ();
        FragmentActivity fragmentActivity = this.i;
        if (fragmentActivity != null && (lifecycle = fragmentActivity.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance
    public final void LJIIIZ() {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.i("activity_video", "AlphaPlayerVideoEntrance initView(): start invoke");
        super.LJIIIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlphaPlayerVideoEntrance initView(): bigStubView=");
        sb.append(this.k);
        sb.append(", smallStubView=");
        sb.append(this.f12739m);
        campaignLogger.i("activity_video", StringBuilderCache.release(sb));
        View view = this.k;
        FrameLayout frameLayout3 = null;
        if (view != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yl8);
        } else {
            frameLayout = null;
        }
        this.f12740t = frameLayout;
        C2354571GzU c2354571GzU = this.w;
        if (c2354571GzU != null) {
            c2354571GzU.LIZ(frameLayout);
        }
        View view2 = this.f12739m;
        if (view2 != null && (frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ylo)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout2, new ACListenerS40S0100000_2(this, 4032));
        } else {
            frameLayout2 = null;
        }
        this.s = frameLayout2;
        C2354571GzU c2354571GzU2 = this.v;
        if (c2354571GzU2 != null) {
            c2354571GzU2.LIZ(frameLayout2);
        }
        View view3 = this.k;
        if (view3 != null) {
            frameLayout3 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.by_);
        }
        this.r = frameLayout3;
        C2354571GzU c2354571GzU3 = this.u;
        if (c2354571GzU3 != null) {
            c2354571GzU3.LIZ(frameLayout3);
        }
        ImageView imageView = new ImageView(this.h);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(DuxUnitExtensionKt.dp2px(45), DuxUnitExtensionKt.dp2px(45));
        layoutParams.gravity = 5;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        imageView.setPadding(DuxUnitExtensionKt.dp2px(9), DuxUnitExtensionKt.dp2px(9), DuxUnitExtensionKt.dp2px(9), DuxUnitExtensionKt.dp2px(9));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 4033));
        imageView.setImageResource(R.drawable.__res_0x7f08145d);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        FrameLayout frameLayout4 = this.r;
        if (frameLayout4 != null) {
            frameLayout4.addView(imageView);
        }
        this.c = imageView;
        LJIJ("initView(): end");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1FOS] */
    public AlphaPlayerVideoEntrance(C1FOU mSubData) {
        super(mSubData);
        Intrinsics.checkNotNullParameter(mSubData, "mSubData");
        this.x = new InterfaceC21406918jI() { // from class: X.1FOS
            @Override // X.InterfaceC21406918jI
            public final /* synthetic */ void LIZJ(Map map) {
            }

            @Override // X.InterfaceC21406918jI
            public final void LIZIZ(Exception exc, String str) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AlphaPlayerVideoEntrance monitorInit() called with: player=");
                sb.append(str);
                sb.append(", e=");
                sb.append(exc);
                campaignLogger.i("activity_video", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC21406918jI
            public final void LIZ(int i, int i2, String str, String str2, boolean z) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AlphaPlayerVideoEntrance monitor() called with: state = ");
                sb.append(z);
                sb.append(", playType = ");
                sb.append(str);
                sb.append(", what = ");
                sb.append(i);
                sb.append(", extra = ");
                sb.append(i2);
                sb.append(", errorInfo = ");
                sb.append(str2);
                campaignLogger.i("activity_video", StringBuilderCache.release(sb));
            }
        };
    }

    @Override // X.C1BZ0
    public final void LIZJ(final String showType) {
        Intrinsics.checkNotNullParameter(showType, "showType");
        LJIJ("showSmallView(): start");
        FrameLayout frameLayout = this.s;
        if (frameLayout != null) {
            ViewExtensionsKt.LJIIIIZZ(frameLayout);
        }
        Context context = this.h;
        if (context != null) {
            C1FOJ c1foj = this.a.LJII;
            if (c1foj != null) {
                c1foj.LJIIIIZZ(context, new InterfaceC1139990ff8() { // from class: com.ss.android.ugc.aweme.specact.interactVideo.AlphaPlayerVideoEntrance$showSmallView$1$1
                    @Override // X.InterfaceC1139990ff8
                    public final void onFail(String activityId) {
                        Intrinsics.checkNotNullParameter(activityId, "activityId");
                        C1FOU c1fou = this.LIZ.a;
                        C2309971FNg.LIZIZ(1, c1fou.LIZLLL, 2, 1, c1fou.LJFF, new ALambdaS91S1000000_40(showType, 7));
                        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("AlphaPlayerVideoEntrance showSmallView(): mSubData.lottieResource?.loadResource failed! activity id = ");
                        sb.append(this.LIZ.a.LIZLLL);
                        campaignLogger.i("activity_video", StringBuilderCache.release(sb));
                    }

                    @Override // X.InterfaceC1139990ff8
                    public final void onSuccess(String activityId) {
                        C1FOJ c1foj2;
                        String strLIZLLL;
                        C1FOJ c1foj3;
                        String strLJFF;
                        String strLIZLLL2;
                        String strLJFF2;
                        Intrinsics.checkNotNullParameter(activityId, "activityId");
                        this.LIZ.LJIJI(2, "showSmallView(): onSuccess", activityId);
                        if (Intrinsics.areEqual(this.LIZ.a.LIZLLL, activityId) && (c1foj2 = this.LIZ.a.LJII) != null && (strLIZLLL = c1foj2.LIZLLL()) != null && strLIZLLL.length() != 0 && (c1foj3 = this.LIZ.a.LJII) != null && (strLJFF = c1foj3.LJFF()) != null && strLJFF.length() != 0) {
                            C1FOU c1fou = this.LIZ.a;
                            C2309971FNg.LIZIZ(0, c1fou.LIZLLL, 2, 1, c1fou.LJFF, new ALambdaS91S1000000_40(showType, 9));
                            this.LIZ.LJIIJJI(showType);
                            AlphaPlayerVideoEntrance alphaPlayerVideoEntrance = this.LIZ;
                            C2354571GzU c2354571GzU = alphaPlayerVideoEntrance.v;
                            C1FOJ c1foj4 = alphaPlayerVideoEntrance.a.LJII;
                            String str = "";
                            if (c1foj4 == null || (strLIZLLL2 = c1foj4.LIZLLL()) == null) {
                                strLIZLLL2 = "";
                            }
                            C1FOJ c1foj5 = this.LIZ.a.LJII;
                            if (c1foj5 != null && (strLJFF2 = c1foj5.LJFF()) != null) {
                                str = strLJFF2;
                            }
                            AlphaPlayerVideoEntrance.LJIL(c2354571GzU, strLIZLLL2, str, null);
                            this.LIZ.LJIJ("showSmallView(): onSuccess");
                            return;
                        }
                        C1FOU c1fou2 = this.LIZ.a;
                        C2309971FNg.LIZIZ(1, c1fou2.LIZLLL, 2, 1, c1fou2.LJFF, new ALambdaS91S1000000_40(showType, 8));
                        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("AlphaPlayerVideoEntrance showSmallView(): mSubData.lottieResource path为空! activity id = ");
                        sb.append(this.LIZ.a.LIZLLL);
                        campaignLogger.i("activity_video", StringBuilderCache.release(sb));
                    }
                });
            } else {
                new ALambdaS224S1100000_50(this, showType, 8);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance
    public final void LJIILJJIL(boolean z) {
        Integer numValueOf;
        Context context;
        C1FOJ c1foj;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.i("activity_video", "AlphaPlayerVideoEntrance onClose(): start invoke");
        FrameLayout frameLayout = this.d;
        if (frameLayout != null) {
            ViewExtensionsKt.makeGone(frameLayout);
        }
        super.LJIILJJIL(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlphaPlayerVideoEntrance showSmallWithAnimation(): feedRootView=");
        View view = this.e;
        if (view != null) {
            numValueOf = Integer.valueOf(view.getId());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", mContext=");
        sb.append(this.h);
        sb.append(", ");
        sb.append(this.a.LJII);
        campaignLogger.i("activity_video", StringBuilderCache.release(sb));
        if (this.e != null && (context = this.h) != null && (c1foj = this.a.LJII) != null) {
            c1foj.LJIIIIZZ(context, new InterfaceC1139990ff8() { // from class: X.1FOK
                @Override // X.InterfaceC1139990ff8
                public final void onFail(String activityId) {
                    Intrinsics.checkNotNullParameter(activityId, "activityId");
                }

                @Override // X.InterfaceC1139990ff8
                public final void onSuccess(String activityId) {
                    C1FOJ c1foj2;
                    String strLIZLLL;
                    C1FOJ c1foj3;
                    String strLJFF;
                    int width;
                    int height;
                    String strLIZLLL2;
                    String strLJFF2;
                    Intrinsics.checkNotNullParameter(activityId, "activityId");
                    this.LIZ.LJIJI(2, "showSmallWithAnimation(): onSuccess", activityId);
                    if (Intrinsics.areEqual(this.LIZ.a.LIZLLL, activityId) && (c1foj2 = this.LIZ.a.LJII) != null && (strLIZLLL = c1foj2.LIZLLL()) != null && strLIZLLL.length() != 0 && (c1foj3 = this.LIZ.a.LJII) != null && (strLJFF = c1foj3.LJFF()) != null && strLJFF.length() != 0) {
                        this.LIZ.LJIIJJI("change_small");
                        int[] iArr = new int[2];
                        FrameLayout frameLayout2 = this.LIZ.s;
                        if (frameLayout2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(frameLayout2, iArr);
                        }
                        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("AlphaPlayerVideoEntrance showSmallWithAnimation(): mSmallAlphaVideoContainer.x=");
                        sb2.append(iArr[0]);
                        sb2.append(", mSmallAlphaVideoContainer.y=");
                        sb2.append(iArr[1]);
                        campaignLogger2.i("activity_video", StringBuilderCache.release(sb2));
                        FrameLayout frameLayout3 = this.LIZ.b;
                        if (frameLayout3 != null) {
                            width = frameLayout3.getWidth();
                        } else {
                            width = 0;
                        }
                        int i = width / 2;
                        FrameLayout frameLayout4 = this.LIZ.b;
                        if (frameLayout4 != null) {
                            height = frameLayout4.getHeight();
                        } else {
                            height = 0;
                        }
                        Point point = new Point(i, height / 2);
                        Point point2 = new Point((int) UIUtils.dip2Px(this.LIZ.h, 12.0f), iArr[1] - ((int) UIUtils.dip2Px(this.LIZ.h, 43.0f)));
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("AlphaPlayerVideoEntrance showSmallWithAnimation():startPosition.x=");
                        sb3.append(point.x);
                        sb3.append(", startPosition.y=");
                        sb3.append(point.y);
                        sb3.append(", endPosition.x=");
                        sb3.append(point2.x);
                        sb3.append(", endPosition.y=");
                        sb3.append(point2.y);
                        sb3.append(' ');
                        campaignLogger2.i("activity_video", StringBuilderCache.release(sb3));
                        Point point3 = new Point(((point.x + point2.x) / 2) - 100, point.y - 200);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("AlphaPlayerVideoEntrance showSmallWithAnimation():controlPoint.x=");
                        sb4.append(point.x);
                        sb4.append(", controlPoint.y=");
                        sb4.append(point.y);
                        sb4.append(' ');
                        campaignLogger2.i("activity_video", StringBuilderCache.release(sb4));
                        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new C835500WjJ(point3), point, point2);
                        valueAnimatorOfObject.setDuration(500L);
                        valueAnimatorOfObject.addUpdateListener(new AUListenerS235S0200000_50(valueAnimatorOfObject, this.LIZ, 4));
                        final AlphaPlayerVideoEntrance alphaPlayerVideoEntrance = this.LIZ;
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfObject, new AnimatorListenerAdapter() { // from class: X.1FOL
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                String strCurrentShowTab;
                                InterfaceC829820Wa9 homeSideBarAbility;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                super.onAnimationCancel(animation);
                                alphaPlayerVideoEntrance.o = false;
                                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                                String strCurrentShowTab2 = null;
                                if (topTabAbility != null) {
                                    strCurrentShowTab = topTabAbility.currentShowTab();
                                } else {
                                    strCurrentShowTab = null;
                                }
                                if (Intrinsics.areEqual(strCurrentShowTab, "homepage_hot_container")) {
                                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                                    if (bottomTabAbility != null) {
                                        strCurrentShowTab2 = bottomTabAbility.currentShowTab();
                                    }
                                    if (Intrinsics.areEqual(strCurrentShowTab2, "homepage_home") && ((homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility()) == null || !homeSideBarAbility.LJIILIIL())) {
                                        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
                                    }
                                }
                                alphaPlayerVideoEntrance.LJIJ("showSmallWithAnimation(): onAnimationCancel()");
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                String strCurrentShowTab;
                                InterfaceC829820Wa9 homeSideBarAbility;
                                C1FOJ c1foj4;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                final AlphaPlayerVideoEntrance alphaPlayerVideoEntrance2 = alphaPlayerVideoEntrance;
                                alphaPlayerVideoEntrance2.LJIJ("showSmallAlphaVideoView(): start");
                                C2354571GzU c2354571GzU = alphaPlayerVideoEntrance2.v;
                                if (c2354571GzU != null) {
                                    c2354571GzU.LIZ(alphaPlayerVideoEntrance2.s);
                                }
                                FrameLayout frameLayout5 = alphaPlayerVideoEntrance2.s;
                                if (frameLayout5 != null) {
                                    frameLayout5.setVisibility(0);
                                }
                                Context context2 = alphaPlayerVideoEntrance2.h;
                                if (context2 != null && (c1foj4 = alphaPlayerVideoEntrance2.a.LJII) != null) {
                                    c1foj4.LJIIIIZZ(context2, new InterfaceC1139990ff8() { // from class: X.1FOM
                                        @Override // X.InterfaceC1139990ff8
                                        public final void onFail(String activityId2) {
                                            Intrinsics.checkNotNullParameter(activityId2, "activityId");
                                        }

                                        @Override // X.InterfaceC1139990ff8
                                        public final void onSuccess(String activityId2) {
                                            C1FOJ c1foj5;
                                            String strLIZLLL3;
                                            C1FOJ c1foj6;
                                            String strLJFF3;
                                            String strLIZLLL4;
                                            String strLJFF4;
                                            Intrinsics.checkNotNullParameter(activityId2, "activityId");
                                            alphaPlayerVideoEntrance2.LJIJI(2, "showSmallAlphaVideoView(): onSuccess", activityId2);
                                            if (Intrinsics.areEqual(alphaPlayerVideoEntrance2.a.LIZLLL, activityId2) && (c1foj5 = alphaPlayerVideoEntrance2.a.LJII) != null && (strLIZLLL3 = c1foj5.LIZLLL()) != null && strLIZLLL3.length() != 0 && (c1foj6 = alphaPlayerVideoEntrance2.a.LJII) != null && (strLJFF3 = c1foj6.LJFF()) != null && strLJFF3.length() != 0) {
                                                C1FOJ c1foj7 = alphaPlayerVideoEntrance2.a.LJII;
                                                String str = "";
                                                if (c1foj7 == null || (strLIZLLL4 = c1foj7.LIZLLL()) == null) {
                                                    strLIZLLL4 = "";
                                                }
                                                C1FOJ c1foj8 = alphaPlayerVideoEntrance2.a.LJII;
                                                if (c1foj8 != null && (strLJFF4 = c1foj8.LJFF()) != null) {
                                                    str = strLJFF4;
                                                }
                                                DataSource dataSourceLJIIZILJ = AlphaPlayerVideoEntrance.LJIIZILJ(strLIZLLL4, str);
                                                if (dataSourceLJIIZILJ != null) {
                                                    AlphaPlayerVideoEntrance alphaPlayerVideoEntrance3 = alphaPlayerVideoEntrance2;
                                                    C2354571GzU c2354571GzU2 = alphaPlayerVideoEntrance3.v;
                                                    if (c2354571GzU2 != null) {
                                                        c2354571GzU2.h = new InterfaceC21407118jK() { // from class: X.1FOO
                                                            @Override // X.InterfaceC21407118jK
                                                            public final void LIZ() {
                                                            }

                                                            @Override // X.InterfaceC21407118jK
                                                            public final void LIZIZ(int i2, int i3, DataSource.ScaleType scaleType) {
                                                            }

                                                            @Override // X.InterfaceC21407118jK
                                                            public final void LIZLLL() {
                                                                CampaignLogger.INSTANCE.i("activity_video", "AlphaPlayerVideoEntrance showSmallAlphaVideoView(): startAction()");
                                                            }
                                                        };
                                                        c2354571GzU2.LJII(dataSourceLJIIZILJ, false);
                                                    }
                                                    alphaPlayerVideoEntrance3.LJIJ("showSmallAlphaVideoView(): smallPlayerController.start() onSuccess");
                                                }
                                            }
                                        }
                                    });
                                }
                                alphaPlayerVideoEntrance2.LJIJ("showSmallAlphaVideoView(): end");
                                FrameLayout frameLayout6 = alphaPlayerVideoEntrance.b;
                                if (frameLayout6 != null) {
                                    ViewExtensionsKt.makeGone(frameLayout6);
                                }
                                FrameLayout frameLayout7 = alphaPlayerVideoEntrance.f12740t;
                                if (frameLayout7 != null) {
                                    ViewExtensionsKt.makeGone(frameLayout7);
                                }
                                alphaPlayerVideoEntrance.LJIJJ();
                                alphaPlayerVideoEntrance.o = false;
                                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                                String strCurrentShowTab2 = null;
                                if (topTabAbility != null) {
                                    strCurrentShowTab = topTabAbility.currentShowTab();
                                } else {
                                    strCurrentShowTab = null;
                                }
                                if (Intrinsics.areEqual(strCurrentShowTab, "homepage_hot_container")) {
                                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                                    if (bottomTabAbility != null) {
                                        strCurrentShowTab2 = bottomTabAbility.currentShowTab();
                                    }
                                    if (Intrinsics.areEqual(strCurrentShowTab2, "homepage_home") && ((homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility()) == null || !homeSideBarAbility.LJIILIIL())) {
                                        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
                                    }
                                }
                                alphaPlayerVideoEntrance.LJIJ("showSmallWithAnimation(): onAnimationEnd()");
                            }
                        });
                        valueAnimatorOfObject.start();
                        this.LIZ.o = true;
                        AlphaPlayerVideoEntrance alphaPlayerVideoEntrance2 = this.LIZ;
                        FrameLayout frameLayout5 = alphaPlayerVideoEntrance2.f12740t;
                        if (frameLayout5 != null) {
                            frameLayout5.setVisibility(0);
                            FrameLayout frameLayout6 = alphaPlayerVideoEntrance2.f12740t;
                            if (frameLayout6 != null && alphaPlayerVideoEntrance2.w != null) {
                                ViewExtensionsKt.LJIIIIZZ(frameLayout6);
                                C2354571GzU c2354571GzU = alphaPlayerVideoEntrance2.w;
                                C1FOJ c1foj4 = alphaPlayerVideoEntrance2.a.LJII;
                                String str = "";
                                if (c1foj4 == null || (strLIZLLL2 = c1foj4.LIZLLL()) == null) {
                                    strLIZLLL2 = "";
                                }
                                C1FOJ c1foj5 = alphaPlayerVideoEntrance2.a.LJII;
                                if (c1foj5 != null && (strLJFF2 = c1foj5.LJFF()) != null) {
                                    str = strLJFF2;
                                }
                                AlphaPlayerVideoEntrance.LJIL(c2354571GzU, strLIZLLL2, str, null);
                                alphaPlayerVideoEntrance2.LJIJ("showTempSmallAlphaVideo(): end");
                            }
                        }
                        this.LIZ.LJIJ("showSmallWithAnimation(): end");
                    }
                }
            });
        }
    }

    public final void LJIJ(String str) {
        boolean z;
        boolean z2;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlphaPlayerVideoEntrance ");
        sb.append(str);
        sb.append(": mBigAlphaVideoContainer.isVisible=");
        FrameLayout frameLayout = this.r;
        boolean z3 = true;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", mTempSmallAlphaVideoContainer.isVisible=");
        FrameLayout frameLayout2 = this.f12740t;
        if (frameLayout2 != null && frameLayout2.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        sb.append(", mSmallAlphaVideoContainer.isVisible=");
        FrameLayout frameLayout3 = this.s;
        if (frameLayout3 == null || frameLayout3.getVisibility() != 0) {
            z3 = false;
        }
        sb.append(z3);
        campaignLogger.i("activity_video", StringBuilderCache.release(sb));
    }

    public static void LJIJJLI(C2354571GzU c2354571GzU, ViewGroup viewGroup) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlphaPlayerVideoEntrance releaseVideoPlayer(): player=");
        sb.append(c2354571GzU);
        sb.append(", layout=");
        sb.append(Integer.valueOf(viewGroup.getId()));
        campaignLogger.i("activity_video", StringBuilderCache.release(sb));
        if (c2354571GzU != null) {
            c2354571GzU.stop();
            c2354571GzU.LIZJ(viewGroup);
            c2354571GzU.release();
        }
    }

    public static DataSource LJIIZILJ(String str, String str2) {
        String strLJ;
        File file = new File(str2);
        if (file.exists() && (strLJ = FileUtils.LJ(file, "UTF-8")) != null && strLJ.length() != 0) {
            C1FOQ c1foq = (C1FOQ) GsonProtectorUtils.fromJson(GsonUtil.getGson(), strLJ, C1FOQ.class);
            DataSource dataSource = new DataSource();
            if (c1foq != null) {
                C1FOP c1fopLIZIZ = c1foq.LIZIZ();
                if (c1fopLIZIZ != null) {
                    DataSource.DataInfo dataInfo = new DataSource.DataInfo(str);
                    dataInfo.setScaleType(c1fopLIZIZ.LIZJ());
                    dataInfo.setVersion(c1fopLIZIZ.LJII());
                    dataInfo.setTotalFrame(c1fopLIZIZ.LJI());
                    dataInfo.setVideoWidth(c1fopLIZIZ.LJIIIZ());
                    dataInfo.setVideoHeight(c1fopLIZIZ.LJIIIIZZ());
                    dataInfo.setActualWidth(c1fopLIZIZ.LIZIZ());
                    dataInfo.setActualHeight(c1fopLIZIZ.LIZ());
                    dataInfo.setAlphaArea(c1fopLIZIZ.LIZLLL());
                    dataInfo.setRgbArea(c1fopLIZIZ.LJFF());
                    dataInfo.setMasks(c1fopLIZIZ.LJ());
                    dataSource.setPortraitDataInfo(dataInfo);
                    dataSource.setLoop(true);
                }
                C1FOP c1fopLIZ = c1foq.LIZ();
                if (c1fopLIZ != null) {
                    DataSource.DataInfo dataInfo2 = new DataSource.DataInfo(str);
                    dataInfo2.setScaleType(c1fopLIZ.LIZJ());
                    dataInfo2.setVersion(c1fopLIZ.LJII());
                    dataInfo2.setTotalFrame(c1fopLIZ.LJI());
                    dataInfo2.setVideoWidth(c1fopLIZ.LJIIIZ());
                    dataInfo2.setVideoHeight(c1fopLIZ.LJIIIIZZ());
                    dataInfo2.setActualWidth(c1fopLIZ.LIZIZ());
                    dataInfo2.setActualHeight(c1fopLIZ.LIZ());
                    dataInfo2.setAlphaArea(c1fopLIZ.LIZLLL());
                    dataInfo2.setRgbArea(c1fopLIZ.LJFF());
                    dataInfo2.setMasks(c1fopLIZ.LJ());
                    dataSource.setLandscapeDataInfo(dataInfo2);
                    dataSource.setLoop(true);
                }
            }
            if (c1foq.LIZ() != null && c1foq.LIZIZ() == null) {
                dataSource.setPortraitDataInfo(dataSource.getDataInfo(2));
            }
            if (c1foq.LIZIZ() != null && c1foq.LIZ() == null) {
                dataSource.setLandscapeDataInfo(dataSource.getDataInfo(1));
            }
            return dataSource;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0065 A[PHI: r2
      0x0065: PHI (r2v2 java.lang.String) = (r2v0 java.lang.String), (r2v6 java.lang.String) binds: [B:18:0x0061, B:6:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0070 A[PHI: r2
      0x0070: PHI (r2v3 java.lang.String) = (r2v2 java.lang.String), (r2v4 java.lang.String) binds: [B:20:0x0069, B:14:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJI(int r7, java.lang.String r8, java.lang.String r9) {
        /*
            r6 = this;
            java.lang.String r1 = ""
            r5 = 2
            r4 = 1
            r3 = 0
            if (r7 == r4) goto L5b
            if (r7 == r5) goto L46
            r2 = r1
        La:
            if (r7 == r4) goto L65
            if (r7 == r5) goto L50
        Le:
            com.ss.android.ugc.campaign.log.CampaignLogger r4 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "AlphaPlayerVideoEntrance "
            r3.append(r0)
            r3.append(r8)
            java.lang.String r0 = ": mSubData.lottieResource load resource success: mSubData.activityId与activityId相等: "
            r3.append(r0)
            X.1FOU r0 = r6.a
            java.lang.String r0 = r0.LIZLLL
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r9)
            r3.append(r0)
            java.lang.String r0 = ", \n\t\t\t\tvideo path = "
            r3.append(r0)
            r3.append(r2)
            java.lang.String r0 = " \n\t\t\t\tconfig path = "
            r3.append(r0)
            r3.append(r1)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            java.lang.String r0 = "activity_video"
            r4.i(r0, r1)
            return
        L46:
            X.1FOU r0 = r6.a
            X.1FOJ r0 = r0.LJII
            if (r0 == 0) goto L72
            java.lang.String r2 = r0.LIZLLL()
        L50:
            X.1FOU r0 = r6.a
            X.1FOJ r0 = r0.LJII
            if (r0 == 0) goto L70
            java.lang.String r1 = r0.LJFF()
            goto Le
        L5b:
            X.1FOU r0 = r6.a
            X.1FOJ r0 = r0.LJII
            if (r0 == 0) goto L72
            java.lang.String r2 = r0.LIZIZ()
        L65:
            X.1FOU r0 = r6.a
            X.1FOJ r0 = r0.LJII
            if (r0 == 0) goto L70
            java.lang.String r1 = r0.LIZJ()
            goto Le
        L70:
            r1 = r3
            goto Le
        L72:
            r2 = r3
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.specact.interactVideo.AlphaPlayerVideoEntrance.LJIJI(int, java.lang.String, java.lang.String):void");
    }

    public static void LJIL(C2354571GzU c2354571GzU, String str, String str2, Function0 function0) {
        DataSource dataSourceLJIIZILJ;
        if (c2354571GzU != null && (dataSourceLJIIZILJ = LJIIZILJ(str, str2)) != null) {
            c2354571GzU.h = new InterfaceC21407118jK() { // from class: X.1FOR
                @Override // X.InterfaceC21407118jK
                public final void LIZ() {
                }

                @Override // X.InterfaceC21407118jK
                public final void LIZIZ(int i, int i2, DataSource.ScaleType scaleType) {
                }

                @Override // X.InterfaceC21407118jK
                public final void LIZLLL() {
                }
            };
            c2354571GzU.LJII(dataSourceLJIIZILJ, false);
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance, X.C1BZ0
    public final void LIZIZ(View view, Aweme aweme, boolean z, FragmentActivity fragmentActivity) {
        String aid;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlphaPlayerVideoEntrance onBind(): aweme=");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", isFeed=");
        sb.append(z);
        campaignLogger.i("activity_video", StringBuilderCache.release(sb));
        Context context = view.getContext();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("AlphaPlayerVideoEntrance initVideoPlayers(): mContext=");
        sb2.append(context);
        campaignLogger.i("activity_video", StringBuilderCache.release(sb2));
        if (context != null) {
            C2339031GaQ c2339031GaQ = new C2339031GaQ();
            c2339031GaQ.LIZ = context;
            c2339031GaQ.LIZIZ = fragmentActivity;
            c2339031GaQ.LIZJ = 1;
            ALambdaS926S0100000_42 aLambdaS926S0100000_42 = new ALambdaS926S0100000_42(context, 499);
            C2354571GzU c2354571GzU = (C2354571GzU) aLambdaS926S0100000_42.invoke(c2339031GaQ);
            c2354571GzU.LIZIZ(this.x);
            this.u = c2354571GzU;
            C2354571GzU c2354571GzU2 = (C2354571GzU) aLambdaS926S0100000_42.invoke(c2339031GaQ);
            c2354571GzU2.LIZIZ(this.x);
            this.v = c2354571GzU2;
            C2354571GzU c2354571GzU3 = (C2354571GzU) aLambdaS926S0100000_42.invoke(c2339031GaQ);
            c2354571GzU3.LIZIZ(this.x);
            this.w = c2354571GzU3;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("AlphaPlayerVideoEntrance initVideoPlayers(): bigPlayerController=");
        sb3.append(this.u);
        sb3.append(", smallPlayerController=");
        sb3.append(this.v);
        sb3.append(", smallTempPlayerController=");
        sb3.append(this.w);
        campaignLogger.i("activity_video", StringBuilderCache.release(sb3));
        super.LIZIZ(view, aweme, z, fragmentActivity);
        fragmentActivity.getLifecycle().addObserver(this);
    }
}
