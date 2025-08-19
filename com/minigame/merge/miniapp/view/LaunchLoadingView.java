package com.minigame.merge.miniapp.view;

import X.C0J9U;
import X.C0JEW;
import X.C0XNL;
import X.C10923048w;
import X.C10924048x;
import X.C485420Iu1;
import X.C492840JEh;
import X.C496360JRv;
import X.RunnableC492850JEi;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS302S0100000_11;
import Y.ARunnableS347S0100000_11;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomDrawableConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomLaunchViewConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.interaction.util.InteractionSdkKt;
import com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService;
import com.bytedance.minigame.merge.appbase.titlebar.BdpTitleBarHelper;
import com.bytedance.minigame.merge.appbase.titlebar.BdpTitleBarV2;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.minigame.merge.miniapp.experiment.MiniGameUIExperiment;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.minigame.merge.miniapp.view.LaunchLoadingView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class LaunchLoadingView extends RelativeLayout {
    public static final ArrayList<String> D = new ArrayList<String>() { // from class: com.minigame.merge.miniapp.view.LaunchLoadingView.1
        {
            add("60002");
        }
    };
    public int A;
    public int B;
    public Integer C;
    public final Long a;
    public boolean b;
    public RelativeLayout c;
    public FrameLayout d;
    public BdpTitleBarV2 e;
    public FrameLayout f;
    public ImageView g;
    public TextView h;
    public RoundedImageView i;
    public TextView j;
    public ImageView k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f8316m;
    public ImageView n;
    public TextView o;
    public RelativeLayout p;
    public View q;
    public final BdpAppContext r;
    public ImageView s;

    /* renamed from: t, reason: collision with root package name */
    public RightAgeDialog f8317t;
    public BdpCustomUiConfig u;
    public C10923048w v;
    public TextView w;
    public volatile boolean x;
    public final boolean y;
    public boolean z;

    public LaunchLoadingView() {
        throw null;
    }

    public BdpCustomUiConfig getHostCustomUiConfig() {
        return BdpTitleBarHelper.INSTANCE.getHostCustomUiConfig();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        BdpCustomLaunchViewConfig bdpCustomLaunchViewConfig;
        BdpCustomLaunchViewConfig.LaunchLoadingListener launchLoadingListener;
        super.onAttachedToWindow();
        BdpCustomUiConfig hostCustomUiConfig = getHostCustomUiConfig();
        this.u = hostCustomUiConfig;
        if (hostCustomUiConfig != null) {
            BdpCustomDrawableConfig bdpCustomDrawableConfig = hostCustomUiConfig.getBdpCustomDrawableConfig();
            BdpCustomLaunchViewConfig bdpCustomLaunchViewConfig2 = this.u.getBdpCustomLaunchViewConfig();
            if (bdpCustomDrawableConfig != null && bdpCustomLaunchViewConfig2 != null) {
                C0J9U.LIZLLL(new RunnableC492850JEi(this, bdpCustomLaunchViewConfig2), true);
            }
        }
        BdpCustomUiConfig hostCustomUiConfig2 = getHostCustomUiConfig();
        if (hostCustomUiConfig2 != null && (bdpCustomLaunchViewConfig = hostCustomUiConfig2.getBdpCustomLaunchViewConfig()) != null && (launchLoadingListener = bdpCustomLaunchViewConfig.getLaunchLoadingListener()) != null) {
            launchLoadingListener.onLoadingStart(new BdpCustomLaunchViewConfig.ILaunchLoadingController() { // from class: X.0JA1
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomLaunchViewConfig.ILaunchLoadingController
                public final void tryFinishAppAndRemoveTask() {
                    ((LaunchScheduler) this.LIZ.r.getService(LaunchScheduler.class)).tryFinishApp(202, ExitReason.LAUNCH_ERROR, "LoadingView LoadingStart");
                }
            });
        }
    }

    public final void LIZIZ() {
        SchemaInfo schemeInfo = this.r.getAppInfo().getSchemeInfo();
        int i = 0;
        if (schemeInfo != null) {
            if (!InteractionSdkKt.openGameUseInteractionSdk(schemeInfo) || InteractionSdkKt.getInteractiveConfig(schemeInfo) == null || InteractionSdkKt.getInteractiveConfig(schemeInfo).optInt("hideTip") != 1) {
                this.r.getApplicationContext();
                JSONObject jSONObjectLIZLLL = C485420Iu1.LIZLLL(GameSettings.IS_HIDE_BOTTOM_TIP);
                if (jSONObjectLIZLLL == null) {
                    try {
                        jSONObjectLIZLLL = new JSONObject("{\"closeGameTips\": [\"tte684903979bdf21a02\", \"tt521124accd2b7abe\", \"tt365e40e3a9609cdf07\", \"ttf9bc8f016682d60a02\"]}");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.v.lau19", "ishibottip1", "org/json/JSONException", ProfileManager.VERSION);
                        return;
                    }
                }
                String appId = schemeInfo.getAppId();
                JSONArray jSONArrayOptJSONArray = jSONObjectLIZLLL.optJSONArray("closeGameTips");
                if (jSONArrayOptJSONArray == null) {
                    return;
                }
                while (true) {
                    if (i < jSONArrayOptJSONArray.length()) {
                        if (appId.equals(jSONArrayOptJSONArray.opt(i))) {
                            break;
                        } else {
                            i++;
                        }
                    } else if (!((PermissionService) this.r.getService(PermissionService.class)).enableTeenMode()) {
                        return;
                    }
                }
            }
            this.k.setVisibility(4);
            if (!this.b) {
                this.l.setVisibility(4);
            }
            if (!this.b) {
                C0J9U.LIZLLL(new Runnable() { // from class: X.0JEo
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.s.setVisibility(8);
                    }
                }, true);
            }
        }
    }

    public final void LIZJ() {
        BdpLogger.d("LaunchLoadingView", "initViewInternal...");
        this.c = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nlo);
        this.d = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nl9);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f = frameLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        BdpTitleBarV2 bdpTitleBarV2LIZ = C0JEW.LIZ(this.r, this.f);
        this.e = bdpTitleBarV2LIZ;
        bdpTitleBarV2LIZ.setId(View.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(bdpTitleBarV2LIZ, "com.minigame.merge.miniapp.view.LaunchLoadingView.initViewInternal()");
        FrameLayout frameLayout2 = this.f;
        frameLayout2.setId(View.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(frameLayout2, "com.minigame.merge.miniapp.view.LaunchLoadingView.initViewInternal()");
        this.f.addView(this.e.getRootView());
        this.c.addView(this.f.getRootView());
        BdpTitleBarHelper.INSTANCE.configTitleBarWithHeight(getContext(), this.e.getRootView(), !this.z);
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.nnr);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.nlv);
        this.i = (RoundedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.nns);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.nkl);
        this.k = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.q24);
        this.l = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.q3a);
        this.f8316m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.nlw);
        this.n = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.nl__res_0x7f0a5b69);
        this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.q5__res_0x7f0a716a);
        this.p = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.q5__res_0x7f0a716b);
        if (this.z) {
            this.w = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.q4u);
        }
        this.j.setTypeface(Typeface.defaultFromStyle(1));
        this.o.setTypeface(Typeface.defaultFromStyle(1));
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.q6q);
        this.s = imageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 1239));
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.q90);
        Context context = getContext();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.q.getLayoutParams();
        if (this.z) {
            layoutParams.topMargin = (int) C496360JRv.LIZJ(52.0f);
        } else {
            layoutParams.topMargin = C492840JEh.LIZIZ(context) / 3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.q, layoutParams);
        this.q.requestLayout();
        if (HostAppInfoUtil.getInstance().isDyBasedApp()) {
            AwemePaasTargetUtilsKt.call(new AObjectS302S0100000_11(new ARunnableS347S0100000_11(this, 32), 14));
        }
        if (this.y) {
            getContext();
            C10924048x c10924048x = new C10924048x(C496360JRv.LIZIZ(4.0f));
            Context context2 = getContext();
            Intrinsics.checkNotNullParameter(context2, "context");
            this.v = new C10923048w(context2, c10924048x);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.addRule(3, this.q.getId());
            layoutParams2.addRule(5, this.i.getId());
            layoutParams2.leftMargin = -C492840JEh.LIZ(getContext(), 8.0f);
            this.c.addView(this.v, layoutParams2);
            C10923048w c10923048w = this.v;
            c10923048w.setId(View.generateViewId());
            SceneContextHookUtil.setViewInvokePoint(c10923048w, "com.minigame.merge.miniapp.view.LaunchLoadingView.initCircleLoading()");
            ViewGroup.LayoutParams layoutParams3 = this.i.getLayoutParams();
            this.r.getCurrentActivity();
            int iLIZIZ = (int) C496360JRv.LIZIZ(56.0f);
            layoutParams3.height = iLIZIZ;
            layoutParams3.width = iLIZIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.i, layoutParams3);
            this.h.setVisibility(8);
            if (!this.z) {
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.j.getLayoutParams();
                getContext();
                layoutParams4.topMargin = (int) C496360JRv.LIZIZ(20.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.j, layoutParams4);
            }
        }
        SchemaInfo schemeInfo = this.r.getAppInfo().getSchemeInfo();
        if (schemeInfo != null && "restart".equals(schemeInfo.getCustomField("bdp_launch_type"))) {
            onConfigurationChanged(getResources().getConfiguration());
        }
        LIZIZ();
    }

    public static String LIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("正在加载 ");
        sb.append(i);
        sb.append("%");
        return StringBuilderCache.release(sb);
    }

    public void setBdpTitleBarVisibility(int i) {
        if (8 == i) {
            this.e.setVisibility(4);
        } else {
            this.e.setVisibility(i);
        }
    }

    public final void LIZLLL(long j) {
        int i;
        if (this.C != null) {
            return;
        }
        int i2 = this.A;
        int i3 = this.B;
        if (i2 - i3 > 18) {
            i = 6;
        } else {
            i = 3;
        }
        int iMax = Math.max(0, Math.min(i2, i3 + i));
        if (iMax <= this.B) {
            return;
        }
        this.B = iMax;
        this.C = Integer.valueOf(BdpPool.postMain(j, new Runnable() { // from class: X.0JEj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LaunchLoadingView launchLoadingView = this.a;
                C10912048l c10912048l = null;
                ObjectAnimator objectAnimator = null;
                launchLoadingView.C = null;
                if (launchLoadingView.x) {
                    return;
                }
                LaunchLoadingView launchLoadingView2 = this.a;
                if (launchLoadingView2.y) {
                    int i4 = launchLoadingView2.B;
                    if (i4 >= 100) {
                        ObjectAnimator objectAnimator2 = launchLoadingView2.v.b;
                        if (objectAnimator2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mProgressAnimator");
                        } else {
                            objectAnimator = objectAnimator2;
                        }
                        objectAnimator.start();
                    } else {
                        C10912048l c10912048l2 = launchLoadingView2.v.a;
                        if (c10912048l2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mProgressView");
                        } else {
                            c10912048l = c10912048l2;
                        }
                        c10912048l.setSweepAngle(i4);
                    }
                } else {
                    launchLoadingView2.h.setText(LaunchLoadingView.LIZ(launchLoadingView2.B));
                }
                LaunchLoadingView launchLoadingView3 = this.a;
                if (launchLoadingView3.B < launchLoadingView3.A) {
                    launchLoadingView3.LIZLLL(16L);
                }
            }
        }));
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.v.lau19", "com_minigame_merge_miniapp_view_LaunchLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setProgressTvVisibility(int i) {
        if (!this.y) {
            if (this.f8316m.getVisibility() == 0) {
                this.h.setVisibility(4);
            } else if (8 == i) {
                this.h.setVisibility(4);
            } else {
                this.h.setVisibility(i);
            }
        }
    }

    public void setTargetProgress(int i) {
        if (this.x || i < this.A) {
            return;
        }
        this.A = Math.max(0, Math.min(100, i));
        if (this.b) {
            return;
        }
        BdpPool.postMain(new Runnable() { // from class: X.0JEq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.x) {
                    return;
                }
                this.a.LIZLLL(0L);
            }
        });
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        BdpLogger.d("LaunchLoadingView", "initViewInternal...onConfigurationChanged");
        if (configuration.orientation == 2 || this.r.getAppInfo().isLandScape()) {
            BdpLogger.d("LaunchLoadingView", "initViewInternal...onConfigurationChanged, is landscape");
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.l.getLayoutParams();
            layoutParams.addRule(14);
            layoutParams.width = C492840JEh.LIZ(getContext(), 310.0f);
            layoutParams.height = C492840JEh.LIZ(getContext(), 30.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.l, layoutParams);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.s.getLayoutParams();
            layoutParams2.removeRule(17);
            layoutParams2.addRule(21);
            layoutParams2.rightMargin = C492840JEh.LIZ(getContext(), 25.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.s, layoutParams2);
            RelativeLayout relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.q3b);
            if (relativeLayout != null) {
                RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
                layoutParams3.width = -1;
                layoutParams3.bottomMargin = C492840JEh.LIZ(getContext(), 25.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, layoutParams3);
                relativeLayout.requestLayout();
            }
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, 1);
            Context context = this.q.getContext();
            if (C492840JEh.LIZIZ == 0 || C492840JEh.LIZ == 0) {
                try {
                    DisplayMetrics displayMetrics = new DisplayMetrics();
                    ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
                    C492840JEh.LIZIZ = displayMetrics.widthPixels;
                    C492840JEh.LIZ = displayMetrics.heightPixels;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.ba.ut.DensityUtil", "getMinHeight", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            BdpLogger.d("getScreenHeight", " widthPixels: " + C492840JEh.LIZIZ + ", heightPixels: " + C492840JEh.LIZ);
            layoutParams4.topMargin = (int) (((float) Math.min(C492840JEh.LIZIZ, C492840JEh.LIZ)) * 0.25f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.q, layoutParams4);
            this.q.requestLayout();
            RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) this.i.getLayoutParams();
            layoutParams5.addRule(3, this.q.getId());
            if (this.v != null) {
                getContext();
                layoutParams5.topMargin = (int) C496360JRv.LIZIZ(8.0f);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.i, layoutParams5);
            this.i.requestLayout();
            RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) this.j.getLayoutParams();
            if (this.v != null) {
                layoutParams6.topMargin = C492840JEh.LIZ(getContext(), 20.0f);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.j, layoutParams6);
            this.j.requestLayout();
            this.k.setTranslationY(C492840JEh.LIZ(getContext(), 12.0f));
            this.k.requestLayout();
            RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, -2);
            if (this.v != null) {
                layoutParams7.addRule(3, this.j.getId());
            } else {
                layoutParams7.addRule(3, this.h.getId());
            }
            layoutParams7.topMargin = C492840JEh.LIZ(getContext(), 25.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.p, layoutParams7);
            this.p.requestLayout();
        }
    }

    public LaunchLoadingView(BdpAppContext bdpAppContext, boolean z) throws InterruptedException {
        int i;
        super(bdpAppContext.getApplicationContext());
        this.f8317t = null;
        this.y = MiniGameUIExperiment.LIZ().LIZIZ();
        this.z = false;
        this.A = 0;
        this.B = 0;
        this.C = null;
        this.a = Long.valueOf(SystemClock.uptimeMillis());
        this.r = bdpAppContext;
        boolean zIsLaunchWithFloatStyle = ((MiniAppStatusService) bdpAppContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle();
        this.z = zIsLaunchWithFloatStyle;
        if (zIsLaunchWithFloatStyle) {
            i = R.layout.__res_0x7f0d2594;
        } else {
            i = R.layout.__res_0x7f0d258f;
            if (z) {
                new AsyncLayoutInflater(bdpAppContext.getApplicationContext()).LIZ(R.layout.__res_0x7f0d258f, this, new AsyncLayoutInflater.OnInflateFinishedListener() { // from class: X.0JEp
                    @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
                    public final /* synthetic */ void onCancel(int i2) {
                        AsyncLayoutInflater.OnInflateFinishedListener.CC.$default$onCancel(this, i2);
                    }

                    @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
                    public final void onInflateFinished(View view, int i2, ViewGroup viewGroup) {
                        LaunchLoadingView launchLoadingView = this.LIZ;
                        launchLoadingView.getClass();
                        if (viewGroup != null) {
                            viewGroup.addView(view);
                            launchLoadingView.LIZJ();
                        }
                    }
                });
                return;
            }
        }
        LayoutInflater.from(bdpAppContext.getApplicationContext()).inflate(i, this);
        LIZJ();
    }
}
