package com.ss.android.ugc.aweme.template;

import X.C0RK7;
import X.C0XNL;
import X.C1342610kvw;
import X.C2244551CmQ;
import X.C423120Gbj;
import X.InterfaceC432970Grc;
import android.app.Activity;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.template.CollectionDelegate;
import com.ss.android.ugc.aweme.tools.cutsamemv.event.TemplateCollectEvent;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.DataConvertKt;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.Extra;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class CollectionDelegate implements InterfaceC432970Grc {
    public final View a;
    public final View b;
    public final TemplateResponseItem c;
    public final Function0<Unit> d;
    public final Function0<Unit> e;
    public final Integer f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public boolean j;
    public boolean k;

    public final void LIZ(boolean z) {
        if (z) {
            TimonTransmit.android_view_View_postDelayed(this.a, new Runnable() { // from class: X.0kw2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZLLL(true);
                    final CollectionDelegate collectionDelegate = this.a;
                    TimonTransmit.android_view_View_postDelayed(collectionDelegate.b, new Runnable() { // from class: X.0kw8
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            CollectionDelegate collectionDelegate2 = collectionDelegate;
                            if (collectionDelegate2.k) {
                                collectionDelegate2.LIZLLL(true);
                            }
                        }
                    }, 150L);
                }
            }, 50L);
        } else {
            LIZLLL(false);
        }
    }

    public final void LIZLLL(boolean z) {
        int i;
        View view = this.b;
        int i2 = 0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        View view2 = this.a;
        if (z) {
            i2 = 8;
        }
        view2.setVisibility(i2);
    }

    public final void LIZIZ(boolean z) {
        if (!this.j) {
            return;
        }
        this.j = false;
        this.k = z;
        LIZ(z);
        ((C2244551CmQ) this.i.getValue()).sendRequest(Long.valueOf(this.c.getId()), this.f, Boolean.valueOf(z));
    }

    public final void LIZJ(Function1<? super Boolean, Unit> function1) {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, appContextManager.getApplicationContext(), "网络错误", null, null, 0, false, null, false, 252, null);
            function1.invoke(Boolean.FALSE);
        } else if (!AccountProxyService.userService().isLogin() && (this.b.getContext() instanceof Activity)) {
            AccountProxyService.showLogin(this.b.getContext(), "", "", null, null);
            function1.invoke(Boolean.FALSE);
        } else {
            function1.invoke(Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC432970Grc
    public final void u30(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.j = true;
        boolean z = true ^ this.k;
        this.k = z;
        LIZ(z);
        String strValueOf = String.valueOf(this.c.getId());
        boolean z2 = this.k;
        int iIntValue = -1;
        String strValueOf2 = String.valueOf(e.getMessage());
        Integer num = this.f;
        if (num != null) {
            iIntValue = num.intValue();
        }
        C1342610kvw.LIZJ(false, -1, strValueOf, strValueOf2, "", iIntValue, z2);
        C0RK7 c0rk7 = C0RK7.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCollectMovieFailed,mvID=");
        sb.append(this.c.getId());
        sb.append(",isCollect=");
        sb.append(this.k);
        sb.append(",mvType=");
        sb.append(this.f);
        sb.append(",errMsg=");
        sb.append(e.getMessage());
        ToolsLogUtil.i(c0rk7, "TemplateDetailFragment", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC432970Grc
    public final void oU(C423120Gbj collectResult) {
        String logId;
        int iIntValue;
        Intrinsics.checkNotNullParameter(collectResult, "collectResult");
        this.j = true;
        int iIntValue2 = -1;
        if (collectResult.LIZJ() != 0) {
            boolean z = true ^ this.k;
            this.k = z;
            LIZ(z);
            String strValueOf = String.valueOf(this.c.getId());
            boolean z2 = this.k;
            Integer numValueOf = Integer.valueOf(collectResult.LIZJ());
            String strLIZLLL = collectResult.LIZLLL();
            Extra extraLIZ = collectResult.LIZ();
            if (extraLIZ != null) {
                logId = extraLIZ.getLogId();
            } else {
                logId = null;
            }
            Integer num = this.f;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            C1342610kvw.LIZJ(false, numValueOf, strValueOf, strLIZLLL, logId, iIntValue, z2);
        }
        this.c.setCollected(this.k);
        EventBus.getDefault().post(new TemplateCollectEvent(this.k, DataConvertKt.toNewMvItem(this.c, 1, "")));
        String strValueOf2 = String.valueOf(this.c.getId());
        boolean z3 = this.k;
        Integer num2 = this.f;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        C1342610kvw.LIZJ(true, 0, strValueOf2, "", "", iIntValue2, z3);
    }

    public CollectionDelegate(View unCollectIv, View collectedIv, TemplateResponseItem templateData, Function0<Unit> function0, Function0<Unit> function02, Integer num) {
        Intrinsics.checkNotNullParameter(unCollectIv, "unCollectIv");
        Intrinsics.checkNotNullParameter(collectedIv, "collectedIv");
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        this.a = unCollectIv;
        this.b = collectedIv;
        this.c = templateData;
        this.d = function0;
        this.e = function02;
        this.f = num;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(649));
        this.g = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(648));
        this.h = lazy2;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 961));
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(150L);
        alphaAnimation.setFillAfter(true);
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 50.0f, 50.0f);
        scaleAnimation.setDuration(150L);
        scaleAnimation.setFillAfter(true);
        ((AnimationSet) lazy.getValue()).addAnimation(alphaAnimation);
        ((AnimationSet) lazy.getValue()).addAnimation(scaleAnimation);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation2.setDuration(150L);
        alphaAnimation2.setFillAfter(true);
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.7f, 1.0f, 0.7f, 1.0f, 50.0f, 50.0f);
        scaleAnimation2.setDuration(150L);
        scaleAnimation2.setFillAfter(true);
        ((AnimationSet) lazy2.getValue()).addAnimation(alphaAnimation2);
        ((AnimationSet) lazy2.getValue()).addAnimation(scaleAnimation2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(unCollectIv, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.template.CollectionDelegate.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                CollectionDelegate collectionDelegate = CollectionDelegate.this;
                collectionDelegate.LIZJ(new ALambdaS886S0100000_2(collectionDelegate, 388));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tem.CollectionDelegate$1", "com_ss_android_ugc_aweme_template_CollectionDelegate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(collectedIv, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.template.CollectionDelegate.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass2.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass2 anonymousClass2, View view) {
                String simpleName;
                CollectionDelegate collectionDelegate = CollectionDelegate.this;
                collectionDelegate.LIZJ(new ALambdaS886S0100000_2(collectionDelegate, 389));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tem.CollectionDelegate$2", "com_ss_android_ugc_aweme_template_CollectionDelegate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.j = true;
        boolean zIsCollected = templateData.isCollected();
        this.k = zIsCollected;
        LIZLLL(zIsCollected);
    }
}
