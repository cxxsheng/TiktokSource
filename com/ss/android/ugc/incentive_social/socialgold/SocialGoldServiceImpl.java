package com.ss.android.ugc.incentive_social.socialgold;

import X.C08CF;
import X.C0LNW;
import X.C1044620dBJ;
import X.C1114080ezL;
import X.C112J;
import X.C112K;
import X.C1280290jJQ;
import X.C1355760lH9;
import X.C1GPL;
import X.C1GPP;
import X.C1GPR;
import X.C1GPS;
import X.C1GPY;
import X.C2293861Ejl;
import X.C779860Ubl;
import Y.ACallableS142S0200000_51;
import Y.ACallableS437S0100000_51;
import Y.AConsumerS138S0100000_51;
import Y.AObjectS166S0100000_29;
import Y.AObserverS277S0100000_51;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.circle.CircleManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster.api.TaskNativeRequest;
import com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.ui.ScanLightView;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.incentive_social.experiment.UGSocialBigFontExperiment;
import com.ss.android.ugc.incentive_social.socialgold.decouple.FeedSocialGoldDecoupleSettings;
import com.ss.android.ugc.incentive_social.socialgold.module.SocialGoldBottomModule;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS10S1200100_25;
import kotlin.jvm.internal.ALambdaS62S2100000_2;
import kotlin.jvm.internal.ALambdaS9S1000100_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public final class SocialGoldServiceImpl implements ISocialGoldService {
    public static final C1GPL Companion = new Object() { // from class: X.1GPL
    };
    public boolean afterSetTaskInfo;
    public String lastTryShowEntranceAid;
    public boolean openTaskTestLog;
    public final QLiveData<C1355760lH9> taskLive = new QLiveData<>();
    public final C1GPP rulesManager = new C1GPP();

    public boolean getTaskTestRemindOpen() {
        return this.openTaskTestLog;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public QLiveData<C1355760lH9> taskLiveDate() {
        return this.taskLive;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public boolean bigTextSizeOpen() {
        return UGSocialBigFontExperiment.LIZIZ();
    }

    public QUIModule provideSocialGoldButton() {
        return new SocialGoldBottomModule();
    }

    public void testClear() {
        C08CF.LIZ().clear();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public float feedScale() {
        if (UGSocialBigFontExperiment.LIZIZ()) {
            return UGSocialBigFontExperiment.LIZ();
        }
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public String getTaskKey() {
        String strLJFF;
        C1GPR c1gpr = this.rulesManager.LJI;
        if (c1gpr == null || (strLJFF = c1gpr.LJFF()) == null) {
            return "";
        }
        return strLJFF;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public boolean hasTaskInfo() {
        if (this.rulesManager.LJI != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public boolean isFeedShareDecoupleOptEnable() {
        return ((Boolean) FeedSocialGoldDecoupleSettings.LIZ.getValue()).booleanValue();
    }

    public SocialGoldServiceImpl() {
        initObserve();
        Lazy lazy = CircleManager.LIZ;
        CircleManager.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public int getAnchorAwardCount() {
        Integer numLIZLLL;
        C1GPR c1gpr = this.rulesManager.LJI;
        if (c1gpr != null && (numLIZLLL = c1gpr.LIZLLL()) != null) {
            return numLIZLLL.intValue();
        }
        return 100;
    }

    public final void initObserve() {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            this.taskLive.observeForever(new AObserverS277S0100000_51(this, 22));
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SocialGoldServiceImpl_initObserve");
        transmitHandler.post(new Runnable() { // from class: X.1GPO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.initObserve();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public boolean noTaskBottomInfoAfterInit() {
        Integer numLIZIZ;
        if (!this.afterSetTaskInfo) {
            return false;
        }
        C1GPP c1gpp = this.rulesManager;
        C1GPR c1gpr = c1gpp.LJI;
        if (c1gpr == null) {
            return true;
        }
        Integer numLIZIZ2 = c1gpr.LIZIZ();
        if (numLIZIZ2 != null && numLIZIZ2.intValue() == 1) {
            return false;
        }
        C1GPR c1gpr2 = c1gpp.LJI;
        if (c1gpr2 != null && (numLIZIZ = c1gpr2.LIZIZ()) != null && numLIZIZ.intValue() == 3) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public boolean frequencyShowPopover() {
        HashMap map;
        int iIntValue;
        String str = "null";
        long jLIZIZ = C1114080ezL.LIZIZ();
        try {
            map = (HashMap) GsonUtil.getGson().fromJson(C08CF.LIZ().getString("has_popover_shared_times_social", null), new TypeToken<HashMap<Long, Integer>>() { // from class: X.088F
            }.getType());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.inc1.soc2.rep3.soc3", "gsha1pop2tima", "java/lang/Throwable", ProfileManager.VERSION);
            String message = th.getMessage();
            if (message == null) {
                message = "null";
            }
            C779860Ubl.LIZIZ("SocialGoldFrequencyRepo", message);
        }
        if (map == null) {
            map = new HashMap();
        }
        Integer num = (Integer) map.get(Long.valueOf(jLIZIZ));
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue >= 1 || map.size() > 5) {
            return false;
        }
        map.put(Long.valueOf(jLIZIZ), 1);
        try {
            String json = GsonUtil.getGson().toJson(map);
            if (json != null) {
                C08CF.LIZ().storeString("has_popover_shared_times_social", json);
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.inc1.soc2.rep3.soc3", "trspop2", "java/lang/Throwable", ProfileManager.VERSION);
            String message2 = th2.getMessage();
            if (message2 != null) {
                str = message2;
            }
            C779860Ubl.LIZJ("SocialGoldFrequencyRepo", str);
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public boolean intervalNumFilter(String str) {
        return this.rulesManager.LIZJ(str, false);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public boolean isTaskDoing(String str) {
        return this.rulesManager.LIZIZ(str);
    }

    public void openTaskTestRemind(boolean z) {
        this.openTaskTestLog = z;
        Lazy lazy = CircleManager.LIZ;
        CircleManager.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public boolean pageEnable(String str) {
        return Intrinsics.areEqual("homepage_hot", str);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public boolean showDyliteSocialGold(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        return bundle.getBoolean("dylite_im_social_gold_show", false);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public void setShareTaskInfo(C1GPR c1gpr) {
        C1GPP c1gpp = this.rulesManager;
        c1gpp.LJI = c1gpr;
        Task.callInBackground(new ACallableS142S0200000_51(c1gpp, c1gpr, 2));
        this.afterSetTaskInfo = true;
    }

    public void shareComplete(String str) {
        C1GPP c1gpp = this.rulesManager;
        c1gpp.getClass();
        if (!TextUtils.isEmpty(str)) {
            HashSet<String> hashSet = c1gpp.LJFF;
            Intrinsics.checkNotNull(str);
            hashSet.add(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public void aidBind(String str) {
        C1GPP c1gpp = this.rulesManager;
        c1gpp.getClass();
        if (!TextUtils.isEmpty(str) && str != null) {
            int size = c1gpp.LIZJ.size();
            if (!c1gpp.LIZJ.containsKey(str)) {
                c1gpp.LIZJ.put(str, Integer.valueOf(size + 1));
                Task.callInBackground(new ACallableS437S0100000_51(c1gpp, 19));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public boolean isShowedInBottom(String str) {
        Integer num;
        C1GPP c1gpp = this.rulesManager;
        c1gpp.getClass();
        if (TextUtils.isEmpty(str) || !c1gpp.LIZIZ.containsKey(str)) {
            return false;
        }
        Integer num2 = c1gpp.LIZIZ.get(str);
        if ((num2 == null || num2.intValue() != 1) && ((num = c1gpp.LIZIZ.get(str)) == null || num.intValue() != 3)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public void onQuickShareClick(Aweme aweme) {
        String aid;
        C1GPP c1gpp = this.rulesManager;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (c1gpp.LIZIZ(aid)) {
            C1GPS c1gps = this.rulesManager.LJII;
            c1gps.LIZ = 0;
            c1gps.LIZIZ = 0;
            c1gps.LIZJ = 0L;
            c1gps.LIZLLL = false;
            C08CF.LIZ().clear();
        }
    }

    public final void startTitleIconGuidAnim(View view) {
        LottieAnimationView lottieAnimationView;
        if (view != null && (lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m3__res_0x7f0a57f1)) != null && !lottieAnimationView.isAnimating()) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.removeAllAnimatorListeners();
            lottieAnimationView.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.0lHw
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }
            });
            lottieAnimationView.playAnimation();
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public void logRemindForTest(final String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        if (this.openTaskTestLog) {
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("socialTask:");
                sb.append(str);
                DuxToastV2.makeShowSystemToast$default(duxToastV2, applicationContext, StringBuilderCache.release(sb), null, null, 0, true, null, false, 220, null);
                return;
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "SocialGoldServiceImpl_logRemindForTest");
            transmitHandler.post(new Runnable() { // from class: X.03hV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
                    Context applicationContext2 = AppContextManager.INSTANCE.getApplicationContext();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("socialTask:");
                    sb2.append(str);
                    DuxToastV2.makeShowSystemToast$default(duxToastV22, applicationContext2, StringBuilderCache.release(sb2), null, null, 0, true, null, false, 220, null);
                }
            });
        }
    }

    public void onShareClick(Aweme aweme) {
        String aid;
        C1GPP c1gpp = this.rulesManager;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (c1gpp.LIZIZ(aid)) {
            C1GPS c1gps = this.rulesManager.LJII;
            c1gps.LIZ = 0;
            c1gps.LIZIZ = 0;
            c1gps.LIZJ = 0L;
            c1gps.LIZLLL = false;
            C08CF.LIZ().clear();
        }
        C1GPP c1gpp2 = this.rulesManager;
        if (aweme != null) {
            aid2 = aweme.getAid();
        }
        c1gpp2.getClass();
        if (!TextUtils.isEmpty(aid2)) {
            HashSet<String> hashSet = c1gpp2.LJ;
            Intrinsics.checkNotNull(aid2);
            hashSet.add(aid2);
        }
    }

    public final void startTitleNumberGuidAnim(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int width;
        int height;
        final ScanLightView scanLightView = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d4p);
            scanLightView = (ScanLightView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wu9);
            if (scanLightView != null) {
                scanLightView.setAnimaDuration(1500L);
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        boolean z = false;
        if (scanLightView != null) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                width = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth();
            } else {
                width = 0;
            }
            C1044620dBJ.LJJJZ(scanLightView, width);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
            } else {
                height = 0;
            }
            C1044620dBJ.LJJJLL(scanLightView, height);
        }
        Bitmap bitmapLJIIL = C2293861Ejl.LJIIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playLightAnimation bitmap ");
        if (bitmapLJIIL != null) {
            z = true;
        }
        sb.append(z);
        ALog.i("SocialGoldServiceImpl", StringBuilderCache.release(sb));
        if (bitmapLJIIL != null && scanLightView != null) {
            scanLightView.setSrcBitmap(bitmapLJIIL);
            if (scanLightView.d != null) {
                TimonTransmit.android_view_View_post(scanLightView, new Runnable() { // from class: X.0Wmi
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ValueAnimator valueAnimator;
                        ValueAnimator valueAnimator2 = scanLightView.e;
                        if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = scanLightView.e) != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator valueAnimator3 = scanLightView.e;
                        if (valueAnimator3 != null) {
                            valueAnimator3.start();
                        }
                    }
                });
            }
        }
    }

    public void sendMessageBundleMark(Bundle sharePackageExtras) {
        Map map;
        Object obj;
        Map map2;
        Intrinsics.checkNotNullParameter(sharePackageExtras, "sharePackageExtras");
        try {
            boolean z = sharePackageExtras.getBoolean("dylite_im_social_gold_show", false);
            if (sharePackageExtras.get("mob_param_send_message") instanceof Map) {
                Object obj2 = sharePackageExtras.get("mob_param_send_message");
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.String>");
                map = TypeIntrinsics.asMutableMap(obj2);
            } else {
                map = new HashMap();
            }
            String str = "0";
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("is_gold_coins_show", obj);
            sharePackageExtras.putSerializable("mob_param_send_message", new HashMap(map));
            if (sharePackageExtras.get("mob_param_send_message_response") instanceof Map) {
                Object obj3 = sharePackageExtras.get("mob_param_send_message_response");
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.String>");
                map2 = TypeIntrinsics.asMutableMap(obj3);
            } else {
                map2 = new HashMap();
            }
            if (z) {
                str = ProfileManager.VERSION;
            }
            map2.put("is_gold_coins_show", str);
            sharePackageExtras.putSerializable("mob_param_send_message_response", new HashMap(map2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.inc1.soc2.soc17", "senmebunmar", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendMessageBundleMark ");
            sb.append(th);
            C779860Ubl.LIZIZ("SocialGoldServiceImpl", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public void cancelGuideAnim(final View view, final View view2) {
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.08JO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AnimatorSet animatorSet = C08JN.LIZ;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    AnimatorSet animatorSet2 = C08JN.LIZIZ;
                    if (animatorSet2 != null) {
                        animatorSet2.cancel();
                    }
                    C08JN.LIZ = null;
                    C08JN.LIZIZ = null;
                    View view3 = view2;
                    if (view3 != null) {
                        view3.setVisibility(8);
                    }
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public void awemeTaskBundleMark(Bundle sharePackageExtras, Bundle extras) {
        Intrinsics.checkNotNullParameter(sharePackageExtras, "sharePackageExtras");
        Intrinsics.checkNotNullParameter(extras, "extras");
        sharePackageExtras.putBoolean("dylite_im_social_gold_show", extras.getBoolean("dylite_im_social_gold_show", false));
        String string = extras.getString("dylite_im_social_task_key");
        if (string != null) {
            sharePackageExtras.putString("dylite_im_social_task_key", string);
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public void actualShowCoin(final String aid, final int i) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            this.rulesManager.LIZ(i, aid);
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SocialGoldServiceImpl_actualShowCoin");
        transmitHandler.post(new Runnable() { // from class: X.1GPJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.rulesManager.LIZ(i, aid);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public void awemeTaskBundleMark(Aweme aweme, Bundle extras) {
        String aid;
        String strLJFF;
        Intrinsics.checkNotNullParameter(extras, "extras");
        C1GPP c1gpp = this.rulesManager;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (c1gpp.LIZIZ(aid)) {
            C1GPR c1gpr = this.rulesManager.LJI;
            if (c1gpr == null || (strLJFF = c1gpr.LJFF()) == null) {
                strLJFF = "";
            }
            extras.putString("dylite_im_social_task_key", strLJFF);
            extras.putBoolean("dylite_im_social_gold_show", true);
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public void sendMessageBundleMark(Bundle sharePackageExtras, Map<String, String> map) {
        String str;
        Intrinsics.checkNotNullParameter(sharePackageExtras, "sharePackageExtras");
        try {
            sendMessageBundleMark(sharePackageExtras);
            boolean z = sharePackageExtras.getBoolean("dylite_im_social_gold_show", false);
            if (map != null) {
                if (z) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                map.put("is_gold_coins_show", str);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.inc1.soc2.soc17", "senmebunmar", "java/lang/Throwable", ProfileManager.VERSION);
            C779860Ubl.LIZIZ("SocialGoldServiceImpl", "sendMessageBundleMark " + th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.1GPM, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r6v4, types: [X.1GPN, java.lang.Runnable] */
    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public View getRemindView(final Context context, int i) throws Throwable {
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        TextView textView5;
        Intrinsics.checkNotNullParameter(context, "context");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d14d7, null, false);
                        if (UGSocialBigFontExperiment.LIZIZ()) {
                            float fLIZ = UGSocialBigFontExperiment.LIZ();
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kjo);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                                double d = 16;
                                layoutParams.width = (int) (UnitUtils.dp2px(d) * fLIZ);
                                layoutParams.height = (int) (UnitUtils.dp2px(d) * fLIZ);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
                            }
                        }
                    }
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d14d5, null, false);
                    TextView textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0n1_res_0x7f0aad99);
                    if (textView6 != null) {
                        textView6.setText(String.valueOf(getAnchorAwardCount()));
                    }
                    if (UGSocialBigFontExperiment.LIZIZ()) {
                        float fLIZ2 = UGSocialBigFontExperiment.LIZ();
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kjo);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                            double d2 = 16;
                            layoutParams2.width = (int) (UnitUtils.dp2px(d2) * fLIZ2);
                            layoutParams2.height = (int) (UnitUtils.dp2px(d2) * fLIZ2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams2);
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0n1_res_0x7f0aad99);
                        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof TextView) && (textView5 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3) != null) {
                            textView5.setTextSize(1, fLIZ2 * 14.0f);
                            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                        }
                    }
                }
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d14d6, null, false);
                TextView textView7 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0n1_res_0x7f0aad99);
                if (textView7 != null) {
                    textView7.setText(String.valueOf(getAnchorAwardCount()));
                }
                if (context instanceof LifecycleOwner) {
                    LifecycleOwner lifecycleOwner = (LifecycleOwner) context;
                    this.taskLive.observe(lifecycleOwner, new AObjectS166S0100000_29(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, 253));
                    final ?? r6 = new Runnable() { // from class: X.1GPN
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.startTitleIconGuidAnim(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        }
                    };
                    final ?? r2 = new Runnable() { // from class: X.1GPM
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.startTitleNumberGuidAnim(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        }
                    };
                    TimonTransmit.android_view_View_postDelayed(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, r6, 500L);
                    TimonTransmit.android_view_View_postDelayed(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, r2, 1350L);
                    lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0wFw
                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                            if (event == Lifecycle.Event.ON_DESTROY) {
                                onDestroy();
                            }
                        }

                        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                        public final void onDestroy() {
                            ((LifecycleOwner) context).getLifecycle().removeObserver(this);
                            TimonTransmit.android_view_View_removeCallbacks(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, r6);
                            TimonTransmit.android_view_View_removeCallbacks(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, r2);
                        }
                    });
                }
                if (UGSocialBigFontExperiment.LIZIZ()) {
                    float fLIZ3 = UGSocialBigFontExperiment.LIZ();
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0pm_res_0x7f0aadda);
                    if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 instanceof TextView) && (textView4 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4) != null) {
                        textView4.setTextSize(1, fLIZ3 * 14.0f);
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.m3__res_0x7f0a57f1);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                        ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getLayoutParams();
                        double d3 = 18;
                        layoutParams3.width = (int) (UnitUtils.dp2px(d3) * fLIZ3);
                        layoutParams3.height = (int) (UnitUtils.dp2px(d3) * fLIZ3);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, layoutParams3);
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0n1_res_0x7f0aad99);
                    if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 instanceof TextView) && (textView3 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6) != null) {
                        textView3.setTextSize(1, fLIZ3 * 14.0f);
                        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                    }
                }
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d14d4, null, false);
            TextView textView8 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0n1_res_0x7f0aad99);
            if (textView8 != null) {
                textView8.setText(String.valueOf(getAnchorAwardCount()));
            }
            if (context instanceof LifecycleOwner) {
                this.taskLive.observe((LifecycleOwner) context, new AObjectS166S0100000_29(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, 252));
            }
            if (UGSocialBigFontExperiment.LIZIZ()) {
                float fLIZ4 = UGSocialBigFontExperiment.LIZ();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0pm_res_0x7f0aadda);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 instanceof TextView) && (textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7) != null) {
                    textView2.setTextSize(1, 16 * fLIZ4);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kjo);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
                    ViewGroup.LayoutParams layoutParams4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.getLayoutParams();
                    double d4 = 14;
                    layoutParams4.width = (int) (UnitUtils.dp2px(d4) * fLIZ4);
                    layoutParams4.height = (int) (UnitUtils.dp2px(d4) * fLIZ4);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, layoutParams4);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0n1_res_0x7f0aad99);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 instanceof TextView) && (textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9) != null) {
                    textView.setTextSize(1, 14 * fLIZ4);
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                }
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0142  */
    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void tryShowEntrance(com.ss.android.ugc.aweme.feed.model.Aweme r15, java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 885
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.incentive_social.socialgold.SocialGoldServiceImpl.tryShowEntrance(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public void startGuideAnim(final View view, final View view2, final Function0<Unit> function0) {
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.08JM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C08JN.LIZ = new AnimatorSet();
                    Animator animatorLIZ = C08JN.LIZ(view, 1.0f, 0.0f, 200L, false);
                    animatorLIZ.setInterpolator(new InterpolatorC836940Wld(0.68f, 0.0f, 0.27f, 1.0f));
                    AnimatorSet animatorSet = new AnimatorSet();
                    Animator animatorLIZ2 = C08JN.LIZ(view2, 0.0f, 1.12f, 167L, false);
                    animatorLIZ2.setInterpolator(new InterpolatorC836940Wld(0.33f, 0.0f, 0.67f, 1.0f));
                    Animator animatorLIZ3 = C08JN.LIZ(view2, 1.12f, 0.98f, 133L, false);
                    animatorLIZ3.setInterpolator(new InterpolatorC836940Wld(0.33f, 0.0f, 0.67f, 1.0f));
                    Animator animatorLIZ4 = C08JN.LIZ(view2, 0.98f, 1.0f, 83L, false);
                    animatorLIZ4.setInterpolator(new InterpolatorC836940Wld(0.33f, 0.0f, 0.67f, 1.0f));
                    final Animator animatorLIZ5 = C08JN.LIZ(view2, 1.0f, 1.1f, 1000L, true);
                    animatorLIZ5.setInterpolator(new InterpolatorC836940Wld(0.33f, 0.0f, 0.67f, 1.0f));
                    animatorSet.playSequentially(animatorLIZ2, animatorLIZ3, animatorLIZ4, animatorLIZ5);
                    final View view3 = view2;
                    final Function0<Unit> function02 = function0;
                    TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.03jH
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            View view4 = view3;
                            if (view4 != null) {
                                view4.setScaleX(0.0f);
                            }
                            View view5 = view3;
                            if (view5 != null) {
                                view5.setScaleY(0.0f);
                            }
                            View view6 = view3;
                            if (view6 != null) {
                                view6.setVisibility(0);
                            }
                            Function0 function03 = function02;
                            if (function03 != null) {
                                function03.invoke();
                            }
                        }
                    });
                    AnimatorSet animatorSet2 = C08JN.LIZ;
                    if (animatorSet2 != null) {
                        animatorSet2.playSequentially(animatorLIZ, animatorSet);
                    }
                    AnimatorSet animatorSet3 = C08JN.LIZ;
                    if (animatorSet3 != null) {
                        animatorSet3.start();
                    }
                    C08JN.LIZIZ = new AnimatorSet();
                    Animator animatorLIZ6 = C08JN.LIZ(view2, 1.0f, 0.0f, 200L, false);
                    animatorLIZ6.setInterpolator(new InterpolatorC836940Wld(0.68f, 0.0f, 0.27f, 1.0f));
                    Animator animatorLIZ7 = C08JN.LIZ(view, 0.0f, 1.12f, 167L, false);
                    animatorLIZ7.setInterpolator(new InterpolatorC836940Wld(0.33f, 0.0f, 0.67f, 1.0f));
                    Animator animatorLIZ8 = C08JN.LIZ(view, 1.12f, 0.98f, 133L, false);
                    animatorLIZ8.setInterpolator(new InterpolatorC836940Wld(0.33f, 0.0f, 0.67f, 1.0f));
                    Animator animatorLIZ9 = C08JN.LIZ(view, 0.98f, 1.0f, 83L, false);
                    animatorLIZ9.setInterpolator(new InterpolatorC836940Wld(0.33f, 0.0f, 0.67f, 1.0f));
                    AnimatorSet animatorSet4 = C08JN.LIZIZ;
                    if (animatorSet4 != null) {
                        animatorSet4.playSequentially(animatorLIZ6, animatorLIZ7, animatorLIZ8, animatorLIZ9);
                    }
                    AnimatorSet animatorSet5 = C08JN.LIZIZ;
                    if (animatorSet5 != null) {
                        TimonTransmit.android_animation_Animator_addListener(animatorSet5, new Animator.AnimatorListener() { // from class: X.086C
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                                animatorLIZ5.cancel();
                            }
                        });
                    }
                    TimonTransmit.android_animation_Animator_addListener(animatorLIZ5, new Animator.AnimatorListener() { // from class: X.09DA
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            Task.delay(5000L).continueWith((Continuation<Void, TContinuationResult>) new Continuation() { // from class: X.09DB
                                @Override // bolts.Continuation
                                public final Object then(Task task) {
                                    AnimatorSet animatorSet6 = C08JN.LIZIZ;
                                    if (animatorSet6 != null) {
                                        animatorSet6.start();
                                        return Unit.INSTANCE;
                                    }
                                    return null;
                                }
                            }, Task.UI_THREAD_EXECUTOR);
                        }
                    });
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public void onGoldBottomClick(Context context, Aweme aweme, String str) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(context, "context");
        if (aweme == null) {
            return;
        }
        SharePackage aweme2 = ShareServiceImpl.LIZIZ().parseAweme(context, aweme, 0, str2, "dylite_coin_share_video_bottom_btn");
        awemeTaskBundleMark(aweme, aweme2.getExtras());
        IMProxy.get().getContactSelectPanelService().enterChooseContactForSocialGoldWithOutGroup(context, true, aweme2, null, null, str2, null);
        Pair[] pairArr = new Pair[5];
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        pairArr[0] = TuplesKt.to("enter_from", str2);
        pairArr[1] = TuplesKt.to("enter_method", "quick_share");
        pairArr[2] = TuplesKt.to("author_id", aweme.getAuthorUid());
        String aid = aweme.getAid();
        if (aid != null) {
            str3 = aid;
        }
        pairArr[3] = TuplesKt.to("group_id", str3);
        pairArr[4] = TuplesKt.to("is_gold_coins_show", ProfileManager.VERSION);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_share_friend_show", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.incentive_social.socialgold.SocialGoldServiceImpl", "com.ss.android.ugc.incentive_social.socialgold.SocialGoldServiceImpl", "onGoldBottomClick", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
        if (this.rulesManager.LIZIZ(aweme.getAid())) {
            C1GPS c1gps = this.rulesManager.LJII;
            c1gps.LIZ = 0;
            c1gps.LIZIZ = 0;
            c1gps.LIZJ = 0L;
            c1gps.LIZLLL = false;
            C08CF.LIZ().clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public boolean tryShowFirstGuidePopover(Activity activity, String aid, String popoverText, Long l) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(popoverText, "popoverText");
        if (!(activity instanceof FragmentActivity)) {
            return false;
        }
        ComponentActivity activity2 = (ComponentActivity) activity;
        Intrinsics.checkNotNullParameter(activity2, "activity");
        if (!C1GPY.LIZIZ.frequencyShowPopover()) {
            return false;
        }
        ShareGuidePopoverTrigger shareGuidePopoverTrigger = ShareGuidePopoverTrigger.LIZ;
        shareGuidePopoverTrigger.getClass();
        PopViewManager.LJIIIIZZ(activity2, new String[]{C0LNW.LIZ(shareGuidePopoverTrigger)}, new ALambdaS62S2100000_2(aid, popoverText, l, 3));
        PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, activity2, activity2), shareGuidePopoverTrigger);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public void tryAwardShare(Bundle sharePackageExtras, String str, Aweme aweme, String str2, String str3, String str4) {
        String taskKey;
        Integer numLJ;
        String aid;
        String str5 = str3;
        String str6 = str;
        String str7 = str2;
        Intrinsics.checkNotNullParameter(sharePackageExtras, "sharePackageExtras");
        C1GPP c1gpp = this.rulesManager;
        c1gpp.getClass();
        C1GPR c1gpr = c1gpp.LJI;
        String aid2 = null;
        if (c1gpr != null) {
            taskKey = c1gpr.LJFF();
        } else {
            taskKey = null;
        }
        C1GPR c1gpr2 = c1gpp.LJI;
        if (c1gpr2 != null) {
            numLJ = c1gpr2.LJ();
        } else {
            numLJ = null;
        }
        if (!TextUtils.isEmpty(taskKey) && numLJ != null) {
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (!Intrinsics.areEqual(str6, aid)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryAwardShare data.aid:");
                sb.append(str6);
                sb.append(" aweme.aid:");
                if (aweme != null) {
                    aid2 = aweme.getAid();
                }
                sb.append(aid2);
                C779860Ubl.LIZIZ("SocialGoldRulesManager", StringBuilderCache.release(sb));
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - c1gpp.LJIIIIZZ < 2000) {
                C779860Ubl.LIZIZ("SocialGoldRulesManager", "tryAwardShare too quick");
                return;
            }
            c1gpp.LJIIIIZZ = jCurrentTimeMillis;
            C1GPY c1gpy = C1GPY.LIZIZ;
            if (!c1gpy.isTaskDoing(str6) || !c1gpy.showDyliteSocialGold(sharePackageExtras)) {
                return;
            }
            TaskNativeRequest taskNativeRequest = C1280290jJQ.LIZ;
            String str8 = "";
            if (str7 == null) {
                str7 = "";
            }
            Intrinsics.checkNotNull(taskKey);
            int iIntValue = numLJ.intValue();
            Intrinsics.checkNotNullParameter(taskKey, "taskKey");
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("enter_from", str7);
            jsonObject.addProperty("task_key", taskKey);
            jsonObject.addProperty("task_id", Integer.valueOf(iIntValue));
            if (str6 == null) {
                str6 = "";
            }
            jsonObject.addProperty("item_id", str6);
            if (str5 == null) {
                str5 = "";
            }
            jsonObject.addProperty("target_id", str5);
            if (str4 != null) {
                str8 = str4;
            }
            jsonObject.addProperty("conversation_id", str8);
            C1280290jJQ.LIZ.doneSocialTask(jsonObject).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS10S1200100_25(aweme, c1gpp, "/aweme/lite/social/done_social_task", jCurrentTimeMillis, 2), 54), new AConsumerS138S0100000_51((Function1) new ALambdaS9S1000100_25("/aweme/lite/social/done_social_task", jCurrentTimeMillis, 4), 54));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("tryAwardShare taskKey:");
        sb2.append(taskKey);
        sb2.append(" taskId:");
        sb2.append(numLJ);
        C779860Ubl.LIZIZ("SocialGoldRulesManager", StringBuilderCache.release(sb2));
    }
}
