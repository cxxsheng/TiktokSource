package com.ss.android.ugc.aweme.share_fission.spi;

import X.C0UUJ;
import X.C1141540fhd;
import X.C1141560fhf;
import X.C1141570fhg;
import X.C1141590fhi;
import X.C1141600fhj;
import X.C537801wT;
import X.C992203nZ;
import X.C992703ne;
import Y.AConsumerS112S0100000_25;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.goldbooster_api.share_fission.model.ShareRightButtonData;
import com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share_fission.decouple.FeedShareFissionDecoupleSettings;
import com.ss.android.ugc.aweme.share_fission.feed.activity.ShareFissionFeedActivity;
import com.ss.android.ugc.aweme.share_fission.request_api.reflow_api.ReflowDoneApi;
import com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS12S0000100_4;
import kotlin.jvm.internal.ALambdaS52S0100100_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class ShareFissionFeedDyliteServiceImpl implements IShareFissionFeedService {
    public static final C1141600fhj Companion = new Object() { // from class: X.0fhj
    };
    public final Set<Runnable> loginReflowTasks = new LinkedHashSet();
    public final C1141570fhg accountListener = new IAccountService.ILoginOrLogoutListener() { // from class: X.0fhg
        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final String getListenerTag() {
            return "ShareFissionFeedDyliteServiceImpl";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final void onAccountResult(int i, boolean z, int i2, User user) {
            if (AccountProxyService.userService().isLogin()) {
                this.a.handleReflowTasks();
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService
    public boolean isMatchShareFissionRule() {
        C992703ne c992703ne = ShareFissionFeedVM.s;
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService
    public boolean isFeedShareDecoupleOptEnable() {
        return ((Boolean) FeedShareFissionDecoupleSettings.LIZ.getValue()).booleanValue();
    }

    public final void handleReflowTasks() {
        ALog.i("ShareFissionFeedService", "handleReflowTasks");
        Iterator<T> it = this.loginReflowTasks.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.loginReflowTasks.clear();
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        Intrinsics.checkNotNullExpressionValue(iAccountServiceLIZLLL, "getService(...)");
        iAccountServiceLIZLLL.removeLoginOrLogoutListener(this.accountListener);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService
    public void mobRightShareButtonClick() {
        String str;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = ActivityStack.getTopActivity();
        }
        C992703ne c992703ne = ShareFissionFeedVM.s;
        ShareFissionFeedVM shareFissionFeedVMLIZ = C992203nZ.LIZ(currentActivity);
        if (shareFissionFeedVMLIZ != null) {
            str = shareFissionFeedVMLIZ.r;
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("params_for_activity", "ug_activity");
        eventMapBuilderNewBuilder.appendParam("activity_name", "fission_video_share");
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("button_name", "weixin_chat");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("sdk_activity_landing_page_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share_fission.applog.ShareFissionAppLog", "com.ss.android.ugc.aweme.share_fission.applog.ShareFissionAppLog", "mobShareClick", "(Ljava/lang/String;)V", "0");
        C1141540fhd.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService
    public QLiveData<ShareRightButtonData> provideShareRightButtonLiveData(Activity activity) {
        C992703ne c992703ne = ShareFissionFeedVM.s;
        ShareFissionFeedVM shareFissionFeedVMLIZ = C992203nZ.LIZ(activity);
        if (shareFissionFeedVMLIZ != null) {
            return shareFissionFeedVMLIZ.k;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService
    public boolean isShareFissionInnerFeedSchema(String str) {
        if (str != null && str.length() != 0 && StringsKt__StringsJVMKt.startsWith$default(str, "aweme://aweme/lite_share_video_fission_detaillist", false, 2, null)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService
    public void mobReflowDialogClose(String str) {
        if (isShareFissionInnerFeedSchema(str)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("params_for_activity", "ug_activity");
            eventMapBuilderNewBuilder.appendParam("activity_name", "fission_video_share");
            eventMapBuilderNewBuilder.appendParam("pop_name", "backflow");
            eventMapBuilderNewBuilder.appendParam("button_name", "close");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("pop_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share_fission.applog.ShareFissionAppLog", "com.ss.android.ugc.aweme.share_fission.applog.ShareFissionAppLog", "mobReflowDialogClickClose", "()V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService
    public void mobReflowDialogOpen(String str) {
        if (isShareFissionInnerFeedSchema(str)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("params_for_activity", "ug_activity");
            eventMapBuilderNewBuilder.appendParam("activity_name", "fission_video_share");
            eventMapBuilderNewBuilder.appendParam("pop_name", "backflow");
            eventMapBuilderNewBuilder.appendParam("button_name", "ok");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("pop_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share_fission.applog.ShareFissionAppLog", "com.ss.android.ugc.aweme.share_fission.applog.ShareFissionAppLog", "mobReflowDialogClickOpen", "()V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService
    public void mobReflowDialogShow(String str) {
        if (isShareFissionInnerFeedSchema(str)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("params_for_activity", "ug_activity");
            eventMapBuilderNewBuilder.appendParam("activity_name", "fission_video_share");
            eventMapBuilderNewBuilder.appendParam("pop_name", "backflow");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("pop_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share_fission.applog.ShareFissionAppLog", "com.ss.android.ugc.aweme.share_fission.applog.ShareFissionAppLog", "mobReflowDialogShow", "()V", "0");
        }
    }

    public final void showToast(final String str) {
        final Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = ActivityStack.getTopActivity();
        }
        if (!currentActivity.isDestroyed() && !currentActivity.isFinishing()) {
            Intrinsics.checkNotNull(currentActivity);
        } else {
            currentActivity = ActivityStack.getPreviousActivity(currentActivity);
            Intrinsics.checkNotNull(currentActivity);
        }
        if (str != null && str.length() != 0) {
            C537801wT.LIZIZ(new Runnable() { // from class: X.03hX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, currentActivity, str, null, null, 0, true, null, false, 204, null);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService
    public void mobSharePanelShow(Activity activity) {
        if (activity != null && (activity instanceof FragmentActivity) && !activity.isFinishing() && !activity.isDestroyed()) {
            try {
                C1141590fhi c1141590fhi = (C1141590fhi) ViewModelProviders.of((FragmentActivity) activity).get(C1141590fhi.class);
                if (c1141590fhi != null && !c1141590fhi.a) {
                    c1141590fhi.a = true;
                    C1141540fhd.LIZIZ();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sha7.vie19.sha81", "g", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.i("ShareFissionFeedMobVM", "get vm failed, activity=" + activity + ", t=" + th);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0079  */
    @Override // com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void tryReflowDone(java.lang.String r15) {
        /*
            r14 = this;
            java.lang.String r9 = "parse reflowDone shareOutExtraParams="
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "tryReflowDone, schema="
            r1.append(r0)
            r2 = r15
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r4 = "ShareFissionFeedService"
            com.ss.android.agilelogger.ALog.i(r4, r0)
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Throwable"
            java.lang.String r5 = "trref7don1"
            java.lang.String r3 = "c.s.a.u.aw.sha7.spi.sha61"
            if (r2 == 0) goto Lc4
            int r0 = r2.length()     // Catch: java.lang.Throwable -> Lad
            if (r0 == 0) goto Lc4
            android.net.Uri r1 = android.net.Uri.parse(r2)     // Catch: java.lang.Throwable -> Lad
            java.lang.String r0 = "extra_params"
            java.lang.String r1 = r1.getQueryParameter(r0)     // Catch: java.lang.Throwable -> Lad
            if (r1 == 0) goto Lc4
            int r0 = r1.length()     // Catch: java.lang.Throwable -> Lad
            if (r0 == 0) goto Lc4
            java.lang.Class<X.0fhe> r0 = X.C1141550fhe.class
            java.lang.Object r2 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: java.lang.Throwable -> Lad
            X.0fhe r2 = (X.C1141550fhe) r2     // Catch: java.lang.Throwable -> Lad
            r13 = 0
            if (r2 == 0) goto L79
            java.lang.String r0 = r2.LIZIZ()     // Catch: java.lang.Throwable -> L54
            if (r0 == 0) goto L79
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Throwable -> L54
            java.lang.Integer r12 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L54
            goto L7a
        L54:
            r8 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, r3, r5, r6, r7)     // Catch: java.lang.Throwable -> Lad
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lad
            java.lang.String r0 = "get roundId err, roundIdStr="
            r1.append(r0)     // Catch: java.lang.Throwable -> Lad
            java.lang.String r0 = r2.LIZIZ()     // Catch: java.lang.Throwable -> Lad
            r1.append(r0)     // Catch: java.lang.Throwable -> Lad
            java.lang.String r0 = ", t="
            r1.append(r0)     // Catch: java.lang.Throwable -> Lad
            r1.append(r8)     // Catch: java.lang.Throwable -> Lad
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lad
            com.ss.android.agilelogger.ALog.i(r4, r0)     // Catch: java.lang.Throwable -> Lad
            r12 = r13
            goto L7a
        L79:
            r12 = r13
        L7a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lad
            r1.<init>(r9)     // Catch: java.lang.Throwable -> Lad
            r1.append(r2)     // Catch: java.lang.Throwable -> Lad
            java.lang.String r0 = ", roundId="
            r1.append(r0)     // Catch: java.lang.Throwable -> Lad
            r1.append(r12)     // Catch: java.lang.Throwable -> Lad
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> Lad
            com.ss.android.agilelogger.ALog.i(r4, r0)     // Catch: java.lang.Throwable -> Lad
            if (r2 == 0) goto L94
            goto L98
        L94:
            r9 = r13
            r10 = r13
            r11 = r13
            goto La8
        L98:
            java.lang.String r9 = r2.LIZJ()     // Catch: java.lang.Throwable -> Lad
            java.lang.String r10 = r2.LJ()     // Catch: java.lang.Throwable -> Lad
            java.lang.String r11 = r2.LIZLLL()     // Catch: java.lang.Throwable -> Lad
            java.lang.String r13 = r2.LIZ()     // Catch: java.lang.Throwable -> Lad
        La8:
            r8 = r14
            r8.reflowDone(r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> Lad
            return
        Lad:
            r2 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r3, r5, r6, r7)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "tryReflowDone err, t="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.e(r4, r0)
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share_fission.spi.ShareFissionFeedDyliteServiceImpl.tryReflowDone(java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService
    public boolean isInShareFissionFeedPage(Activity activity, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (activity != null) {
            return activity instanceof ShareFissionFeedActivity;
        }
        return TextUtils.equals(eventType, "share_fission_inner_feed");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService
    public void shareVideo(Activity activity, String enterFrom) {
        QLiveData<String> qLiveData;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (activity == null && (activity = AppMonitor.INSTANCE.getCurrentActivity()) == null) {
            activity = ActivityStack.getTopActivity();
        }
        C992703ne c992703ne = ShareFissionFeedVM.s;
        ShareFissionFeedVM shareFissionFeedVMLIZ = C992203nZ.LIZ(activity);
        if (shareFissionFeedVMLIZ != null && (qLiveData = shareFissionFeedVMLIZ.g) != null) {
            qLiveData.postValue(enterFrom);
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService
    public Animator provideShareRightIconSwitchAnimator(final View view, final View view2) {
        if (view != null && view2 != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.0f, 0.7f);
            objectAnimatorOfFloat.setDuration(100L);
            objectAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f));
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f, 0.7f);
            objectAnimatorOfFloat2.setDuration(100L);
            objectAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.07hw
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    final View view3 = view;
                    C537801wT.LIZIZ(new Runnable() { // from class: X.07hu
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            view3.setVisibility(8);
                            view3.setScaleX(1.0f);
                            view3.setScaleY(1.0f);
                        }
                    });
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    final View view3 = view;
                    C537801wT.LIZIZ(new Runnable() { // from class: X.07hv
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            view3.setScaleX(1.0f);
                            view3.setScaleY(1.0f);
                            view3.setVisibility(0);
                        }
                    });
                }
            });
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_X, 0.7f, 1.0f);
            objectAnimatorOfFloat3.setDuration(100L);
            objectAnimatorOfFloat3.setInterpolator(PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f));
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 0.7f, 1.0f);
            objectAnimatorOfFloat4.setDuration(100L);
            objectAnimatorOfFloat4.setInterpolator(PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f));
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
            TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.07hy
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    final View view3 = view2;
                    C537801wT.LIZIZ(new Runnable() { // from class: X.07hx
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            view3.setScaleX(1.0f);
                            view3.setScaleY(1.0f);
                            view3.setVisibility(0);
                        }
                    });
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    final View view3 = view2;
                    C537801wT.LIZIZ(new Runnable() { // from class: X.07hz
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            view3.setScaleX(0.7f);
                            view3.setScaleY(0.7f);
                            view3.setVisibility(0);
                        }
                    });
                }
            });
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playSequentially(animatorSet, animatorSet2);
            return animatorSet3;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService
    public void reflowDone(final String str, final String str2, final String str3, final Integer num, final String str4) {
        ALog.i("ShareFissionFeedService", "reflowDone");
        this.loginReflowTasks.add(new Runnable() { // from class: X.0fhh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.requestReflowDone(str, str2, str3, num, str4);
            }
        });
        if (AccountProxyService.userService().isLogin()) {
            handleReflowTasks();
            return;
        }
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        Intrinsics.checkNotNullExpressionValue(iAccountServiceLIZLLL, "getService(...)");
        iAccountServiceLIZLLL.addLoginOrLogoutListener(this.accountListener);
    }

    public final void requestReflowDone(String str, String str2, String str3, Integer num, String str4) {
        JsonObject jsonObject = new JsonObject();
        if (str2 != null) {
            jsonObject.addProperty("video_id", str2);
        }
        if (num != null) {
            num.intValue();
            jsonObject.addProperty("round_id", num);
        }
        if (str4 != null) {
            jsonObject.addProperty("game_type", str4);
        }
        C0UUJ c0uuj = new C0UUJ(str, "video_share", GsonUtil.toJson(jsonObject), 8);
        ALog.i("ShareFissionFeedService", "requestReflowDone");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ReflowDoneApi.LIZ.getClass();
        JsonObject jsonObject2 = new JsonObject();
        String str5 = c0uuj.LIZ;
        String str6 = "";
        if (str5 == null) {
            str5 = "";
        }
        jsonObject2.addProperty("invite_token", str5);
        String str7 = c0uuj.LIZIZ;
        if (str7 == null) {
            str7 = "";
        }
        jsonObject2.addProperty("invite_from", str7);
        String str8 = c0uuj.LIZJ;
        if (str8 != null) {
            str6 = str8;
        }
        jsonObject2.addProperty("invite_biz_params", str6);
        jsonObject2.addProperty("require_act_id", (Boolean) false);
        C1141560fhf.LIZIZ.request(jsonObject2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS52S0100100_25(this, jCurrentTimeMillis, 6), 109), new AConsumerS112S0100000_25((Function1) new ALambdaS12S0000100_4(jCurrentTimeMillis, 7), 109));
    }
}
