package com.ss.android.ugc.aweme.app.service;

import O.O;
import X.C1112104Gm;
import X.C1127650fLE;
import X.C1139700fef;
import X.C1218340hhV;
import X.C1222230hnm;
import X.C1222260hnp;
import X.C1222300hnt;
import X.C1222370ho0;
import X.C20473814xB;
import X.C20473914xC;
import X.InterfaceC1036180cxh;
import X.InterfaceC1153320g0d;
import X.InterfaceC1153560g11;
import X.InterfaceC1222080hnX;
import X.InterfaceC1222090hnY;
import X.InterfaceC1222240hnn;
import X.InterfaceC1222250hno;
import X.InterfaceC1222280hnr;
import X.InterfaceC1222290hns;
import X.InterfaceC20477814xp;
import X.InterfaceC20480614yH;
import Y.AConsumerS113S0100000_26;
import android.R;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckyhost.api.api.timer.LuckyTimerStatus;
import com.im.infra.utils.IMExtKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.service.HubbleSearchLuckyImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.deeplink.ISearchLuckyService;
import com.ss.android.ugc.aweme.deeplink.Task;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes20.dex */
public final class HubbleSearchLuckyImpl implements ISearchLuckyService {
    public static String currentAction;
    public static Disposable enterBackgroundDisposable;
    public static boolean fromAgreePrivacyPolicy;
    public static boolean isAllreadyEnterBackground;
    public static String queryWord;
    public static WeakReference<DuxPopover> weakReferenceDuxPopover;
    public final Lazy keva$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(28));
    public static final C1222260hnp Companion = new Object() { // from class: X.0hnp
    };
    public static boolean needShowMainSearchBarTip = true;
    public static boolean needShowMiddlePageTip = true;
    public static boolean needShowMainAITabTip = true;
    public static boolean needShowAIPageTip = true;
    public static boolean needShowMainInterest = true;
    public static List<InterfaceC1222250hno> forceLoginListeners = new CopyOnWriteArrayList();
    public static Map<InterfaceC1222290hns, InterfaceC20480614yH> luckyTaskListeners = new HashMap();

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public String getQueryWord() {
        return queryWord;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public void start() {
        fromAgreePrivacyPolicy = true;
        EventBusWrapper.register(this);
    }

    public String getColdStartStatus() {
        if (fromAgreePrivacyPolicy) {
            return "0";
        }
        return ProfileManager.VERSION;
    }

    public final Keva getKeva() {
        return (Keva) this.keva$delegate.getValue();
    }

    public long getMainInterestShowTime() {
        return getKeva().getLong("show_main_interest_time_without_lucky", 0L);
    }

    public boolean isC2PageTask() {
        return Intrinsics.areEqual(currentAction, Task.SEARCH_C2_PAGE.getAction());
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public boolean isSearchAITask() {
        return Intrinsics.areEqual(currentAction, Task.SEARCH_AI_TASK.getAction());
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public boolean isSearchInterest() {
        return Intrinsics.areEqual(currentAction, Task.SEARCH_INTEREST.getAction());
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public boolean isSearchTask() {
        return Intrinsics.areEqual(currentAction, Task.SEARCH_TASK.getAction());
    }

    private final void doCancel() {
        for (InterfaceC1222250hno interfaceC1222250hno : forceLoginListeners) {
            if (interfaceC1222250hno != null) {
                interfaceC1222250hno.onCancel();
            }
        }
    }

    private final void doDestroy() {
        for (InterfaceC1222250hno interfaceC1222250hno : forceLoginListeners) {
            if (interfaceC1222250hno != null) {
                interfaceC1222250hno.LIZ();
            }
        }
    }

    private final void doSuccess() {
        for (InterfaceC1222250hno interfaceC1222250hno : forceLoginListeners) {
            if (interfaceC1222250hno != null) {
                interfaceC1222250hno.onSuccess();
            }
        }
    }

    private final boolean isNormal() {
        if (!ComplianceServiceProvider.businessService().isGuestMode() && !ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return true;
        }
        return false;
    }

    public boolean hasShowMainInterest() {
        if (!needShowMainInterest || !getKeva().getBoolean("need_show_main_interest_key", true)) {
            return true;
        }
        return false;
    }

    public boolean isLuckyTask() {
        if (!isSearchTask() && !isSearchAITask() && !isC2PageTask() && !isSearchInterest()) {
            return false;
        }
        return true;
    }

    public void onMainPageCreate() {
        isAllreadyEnterBackground = false;
        enterBackgroundDisposable = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS113S0100000_26(AFLambdaS384S0000000_26.get$arr$(7), 2));
    }

    public void onMainPageDestroy() {
        Disposable disposable;
        Disposable disposable2 = enterBackgroundDisposable;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = enterBackgroundDisposable) != null) {
            disposable.dispose();
        }
        enterBackgroundDisposable = null;
    }

    private final void dismissTips() {
        DuxPopover duxPopover;
        try {
            WeakReference<DuxPopover> weakReference = weakReferenceDuxPopover;
            if (weakReference != null && (duxPopover = weakReference.get()) != null) {
                ALog.d("ISearchLuckyService", "dismiss popover tip");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
                WeakReference<DuxPopover> weakReference2 = weakReferenceDuxPopover;
                if (weakReference2 != null) {
                    weakReference2.clear();
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.se.hub2", "distip", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("ISearchLuckyService", "dismiss popover tip error: ", e);
        }
    }

    private final void onSchemaChanged() {
        Iterator<Map.Entry<InterfaceC1222290hns, InterfaceC20480614yH>> it = luckyTaskListeners.entrySet().iterator();
        while (it.hasNext()) {
            InterfaceC1222290hns key = it.next().getKey();
            if (key != null) {
                key.LIZIZ();
            }
        }
    }

    private final String getLogTask() {
        String str = currentAction;
        if (Intrinsics.areEqual(str, Task.SEARCH_TASK.getAction())) {
            return "task1";
        }
        if (Intrinsics.areEqual(str, Task.SEARCH_AI_TASK.getAction())) {
            return "task2";
        }
        if (Intrinsics.areEqual(str, Task.SEARCH_C2_PAGE.getAction())) {
            return "task3";
        }
        if (Intrinsics.areEqual(str, Task.SEARCH_INTEREST.getAction())) {
            return "task4";
        }
        return "no task single";
    }

    private final boolean isEffectiveCounterTask() {
        InterfaceC1222280hnr interfaceC1222280hnr = (InterfaceC1222280hnr) C1127650fLE.LIZ(InterfaceC1222280hnr.class);
        if (interfaceC1222280hnr != null) {
            if (interfaceC1222280hnr.getData().LJFF()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getLogTask());
                sb.append(" 任务过期");
                ALog.d("ISearchLuckyService", StringBuilderCache.release(sb));
                return false;
            }
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getLogTask());
        sb2.append(" 计数任务还没有创建");
        ALog.d("ISearchLuckyService", StringBuilderCache.release(sb2));
        return false;
    }

    private final boolean isEffectiveTimerTask() {
        LuckyTimerStatus luckyTimerStatusLIZIZ;
        InterfaceC1222240hnn interfaceC1222240hnn = (InterfaceC1222240hnn) C1127650fLE.LIZ(InterfaceC1222240hnn.class);
        if (interfaceC1222240hnn != null && (luckyTimerStatusLIZIZ = interfaceC1222240hnn.LIZIZ()) != null) {
            if (C1218340hhV.LIZIZ[luckyTimerStatusLIZIZ.ordinal()] != 1) {
                return true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getLogTask());
            sb.append(" 任务过期");
            ALog.d("ISearchLuckyService", StringBuilderCache.release(sb));
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getLogTask());
        sb2.append(" 计时任务还没有创建");
        ALog.d("ISearchLuckyService", StringBuilderCache.release(sb2));
        return false;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public String getCounterTaskStatus() {
        InterfaceC1222280hnr interfaceC1222280hnr;
        C20473914xC data;
        if (isEffectiveCounterTask() && (interfaceC1222280hnr = (InterfaceC1222280hnr) C1127650fLE.LIZ(InterfaceC1222280hnr.class)) != null && (data = interfaceC1222280hnr.getData()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getLogTask());
            sb.append(" getCounterTaskStatus() ackedCount=");
            sb.append(data.LIZ());
            sb.append("  targetCount=");
            sb.append(data.LJIIIZ());
            ALog.d("ISearchLuckyService", StringBuilderCache.release(sb));
            if (data.LIZ() == 0) {
                return "0";
            }
            if (data.LIZ() < data.LJIIIZ()) {
                return ProfileManager.VERSION;
            }
            if (data.LIZ() == data.LJIIIZ()) {
                return "2";
            }
            return "3";
        }
        return "3";
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public String getTimerTaskStatus() {
        LuckyTimerStatus luckyTimerStatusLIZIZ;
        C20473814xB c20473814xBLIZJ;
        C1139700fef c1139700fefLJ;
        if (isEffectiveTimerTask()) {
            InterfaceC1222240hnn interfaceC1222240hnn = (InterfaceC1222240hnn) C1127650fLE.LIZ(InterfaceC1222240hnn.class);
            if (interfaceC1222240hnn != null) {
                luckyTimerStatusLIZIZ = interfaceC1222240hnn.LIZIZ();
            } else {
                luckyTimerStatusLIZIZ = null;
            }
            if (luckyTimerStatusLIZIZ == LuckyTimerStatus.TASK_TIME_END) {
                return "2";
            }
            InterfaceC1222240hnn interfaceC1222240hnn2 = (InterfaceC1222240hnn) C1127650fLE.LIZ(InterfaceC1222240hnn.class);
            if (interfaceC1222240hnn2 != null && (c20473814xBLIZJ = interfaceC1222240hnn2.LIZJ()) != null && (c1139700fefLJ = c20473814xBLIZJ.LJ()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getLogTask());
                sb.append(" getTimerTaskStatus() ackedTs=");
                sb.append(c1139700fefLJ.LIZ());
                sb.append(" targetTs=");
                sb.append(c1139700fefLJ.LJI());
                ALog.d("ISearchLuckyService", StringBuilderCache.release(sb));
                if (c1139700fefLJ.LIZ() == 0) {
                    return "0";
                }
                if (c1139700fefLJ.LIZ() > 0 && c1139700fefLJ.LIZ() < c1139700fefLJ.LJI()) {
                    return ProfileManager.VERSION;
                }
                return "3";
            }
            return "3";
        }
        return "3";
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onForceLoginEvent(C1222300hnt event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    public final void setDuxPopover(DuxPopover duxPopover) {
        weakReferenceDuxPopover = new WeakReference<>(duxPopover);
    }

    private final boolean isAnchorVisible(View view) {
        if (view != null && view.isShown()) {
            return view.getGlobalVisibleRect(new Rect());
        }
        return false;
    }

    private final boolean isMainSchema(Intent intent) {
        String string;
        Uri data;
        if (intent != null && (data = intent.getData()) != null) {
            string = data.toString();
        } else {
            string = null;
        }
        return isMainSchema(string);
    }

    public void addForceLoginListener(InterfaceC1222250hno interfaceC1222250hno) {
        if (isNormal() && fromAgreePrivacyPolicy) {
            forceLoginListeners.add(interfaceC1222250hno);
        }
    }

    public void addLuckyTaskListener(final InterfaceC1222290hns listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!isNormal()) {
            return;
        }
        InterfaceC20480614yH interfaceC20480614yH = new InterfaceC20480614yH() { // from class: X.0hnq
            @Override // X.InterfaceC20480614yH
            public final void LIZIZ(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.InterfaceC20480614yH
            public final void LIZ() {
                listener.LIZ();
            }
        };
        luckyTaskListeners.put(listener, interfaceC20480614yH);
        C1222230hnm.LIZ.add(interfaceC20480614yH);
    }

    public void removeForceLoginListener(InterfaceC1222250hno interfaceC1222250hno) {
        if (isNormal() && fromAgreePrivacyPolicy) {
            forceLoginListeners.remove(interfaceC1222250hno);
        }
    }

    private final FrameLayout getActivityRoot(Activity activity) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        if (activity == null) {
            try {
                activity = ActivityStack.getValidTopActivity();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.se.hub2", "gacroo", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.e("ISearchLuckyService", "getActivityRoot error", th);
            }
        }
        if (activity != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.content);
        }
        return null;
    }

    private final String getLogTask(Task task) {
        int i = C1218340hhV.LIZ[task.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return "task4";
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return "task3";
            }
            return "task2";
        }
        return "task1";
    }

    private final boolean isMainSchema(String str) {
        if (str != null) {
            try {
                Uri uri = Uri.parse(str);
                if (Intrinsics.areEqual(uri.getScheme(), "snssdk615883")) {
                    if (Intrinsics.areEqual(uri.getAuthority(), "land_tab")) {
                        return true;
                    }
                    return false;
                }
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.se.hub2", "ismaisc", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("ISearchLuckyService", e);
                return false;
            }
        }
        return false;
    }

    public void removeLuckyTaskListener(InterfaceC1222290hns listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!isNormal()) {
            return;
        }
        InterfaceC20480614yH interfaceC20480614yH = luckyTaskListeners.get(listener);
        if (interfaceC20480614yH != null) {
            CopyOnWriteArrayList<InterfaceC20480614yH> copyOnWriteArrayList = C1222230hnm.LIZ;
            C1222230hnm.LIZ.remove(interfaceC20480614yH);
        }
        luckyTaskListeners.remove(listener);
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public void handle(Uri uri) {
        if (!isNormal()) {
            ALog.d("ISearchLuckyService", "handle schema not normal mode");
            return;
        }
        if (uri != null && Intrinsics.areEqual(uri.getAuthority(), "luckydog") && Intrinsics.areEqual(uri.getPath(), "/union")) {
            try {
                Uri uri2 = Uri.parse(uri.getQueryParameter("luckydog_target_page"));
                if (Intrinsics.areEqual(uri2.getAuthority(), "land_tab")) {
                    currentAction = uri2.getQueryParameter("action");
                    queryWord = uri2.getQueryParameter("query");
                    new StringBuilder();
                    ALog.d("ISearchLuckyService", O.C(getLogTask(), " handle currentAction=", currentAction, "  queryWord=", queryWord));
                    onSchemaChanged();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.se.hub2", "h", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("ISearchLuckyService", "handle schema error: ", e);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public boolean isInterceptMainPageLanding(String str) {
        boolean z;
        boolean zIsMainSchema = isMainSchema(str);
        if (ActivityStack.getMainActivity() != null) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schema=");
        sb.append(str);
        ALog.d("ISearchLuckyService", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isMainSchema=");
        sb2.append(zIsMainSchema);
        sb2.append(" hasMainActivity=");
        sb2.append(z);
        sb2.append(" isAllreadyEnterBackground=");
        sb2.append(isAllreadyEnterBackground);
        ALog.d("ISearchLuckyService", StringBuilderCache.release(sb2));
        if (!z || !zIsMainSchema || isAllreadyEnterBackground || !Intrinsics.areEqual(getColdStartStatus(), "0")) {
            return false;
        }
        ALog.d("ISearchLuckyService", "拦截zlink==============》");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public void showAIPageTip(View view) {
        if (isNormal() && isSearchAITask() && needShowAIPageTip) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("task2 showAIPageTip task_status=");
            sb.append(getTimerTaskStatus());
            ALog.d("ISearchLuckyService", StringBuilderCache.release(sb));
            dismissTips();
            showTip(view, "点击发送，马上完成任务", new InterfaceC1222080hnX() { // from class: X.0hna
                @Override // X.InterfaceC1222080hnX
                public final void LIZ(Activity activity, View anchor, DuxPopover popover) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(popover, "popover");
                    Intrinsics.checkNotNullParameter(anchor, "anchor");
                    popover.show(anchor, 48, false, 10000.0f, -((int) ((popover.getMeasuredWidth() - (DuxPopoverLayout.E + DuxPopoverLayout.C)) - (anchor.getWidth() / 2))), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    this.LIZ.setDuxPopover(popover);
                    ALog.d("ISearchLuckyService", "task2 show AIPageTip");
                }
            }, new InterfaceC1222090hnY() { // from class: X.0hni
                @Override // X.InterfaceC1222090hnY
                public final void LIZ() {
                    HubbleSearchLuckyImpl.needShowAIPageTip = false;
                    this.LIZ.mobCloseTips("ai_chat", Task.SEARCH_AI_TASK.getAction(), null);
                    ALog.d("ISearchLuckyService", "task2 click close AIPageTip");
                }
            }, false);
            mobShowTips("ai_chat", Task.SEARCH_AI_TASK.getAction(), null);
            return;
        }
        ALog.d("ISearchLuckyService", "task2 dissatisfy condition not show AIPageTip");
    }

    public void showMainAITabTip(View view) {
        if (isNormal() && isSearchAITask() && needShowMainAITabTip) {
            needShowMainAITabTip = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("task2 showMainAITabTip task_status=");
            sb.append(getTimerTaskStatus());
            ALog.d("ISearchLuckyService", StringBuilderCache.release(sb));
            dismissTips();
            showTip(view, "体验AI搜索，继续完成任务", new InterfaceC1222080hnX() { // from class: X.0hne
                @Override // X.InterfaceC1222080hnX
                public final void LIZ(Activity activity, View anchor, DuxPopover popover) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(popover, "popover");
                    Intrinsics.checkNotNullParameter(anchor, "anchor");
                    popover.show(anchor, 48, true, 0.0f, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    this.LIZ.setDuxPopover(popover);
                    ALog.d("ISearchLuckyService", "task2 show MainAITabTip");
                }
            }, new InterfaceC1222090hnY() { // from class: X.0hnh
                @Override // X.InterfaceC1222090hnY
                public final void LIZ() {
                    this.LIZ.mobCloseTips("homepage_search_home", Task.SEARCH_AI_TASK.getAction(), null);
                    ALog.d("ISearchLuckyService", "task2 click close MainAITabTip");
                }
            }, false);
            mobShowTips("homepage_search_home", Task.SEARCH_AI_TASK.getAction(), null);
            return;
        }
        ALog.d("ISearchLuckyService", "task2 dissatisfy condition not show MainAITabTip");
    }

    public void showMainInterest(View view) {
        if (isNormal() && isSearchInterest() && needShowMainInterest && isAnchorVisible(view)) {
            needShowMainInterest = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("task4 showMainInterestTip task_status=");
            sb.append(getCounterTaskStatus());
            ALog.d("ISearchLuckyService", StringBuilderCache.release(sb));
            dismissTips();
            showTip(view, "解锁兴趣，继续完成任务", new InterfaceC1222080hnX() { // from class: X.0hnb
                @Override // X.InterfaceC1222080hnX
                public final void LIZ(Activity activity, View anchor, DuxPopover popover) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(popover, "popover");
                    Intrinsics.checkNotNullParameter(anchor, "anchor");
                    popover.show(anchor, 80, false, 10000.0f, -((int) ((popover.getMeasuredWidth() - (DuxPopoverLayout.E + DuxPopoverLayout.C)) - (anchor.getWidth() / 2))), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    this.LIZ.setDuxPopover(popover);
                    ALog.d("ISearchLuckyService", "task4 show MainInterestTip");
                }
            }, new InterfaceC1222090hnY() { // from class: X.0hng
                @Override // X.InterfaceC1222090hnY
                public final void LIZ() {
                    this.LIZ.mobCloseTips("homepage_search_home", Task.SEARCH_INTEREST.getAction(), "interest_page");
                    ALog.d("ISearchLuckyService", "task4 click close MainInterestTip");
                }
            }, false);
            mobShowTips("homepage_search_home", Task.SEARCH_INTEREST.getAction(), "interest_page");
            return;
        }
        ALog.d("ISearchLuckyService", "task4 dissatisfy condition not show MainInterestTip");
    }

    public void showMainSearchBarTip(View view) {
        if (isNormal() && isSearchTask() && needShowMainSearchBarTip) {
            needShowMainSearchBarTip = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("task1 showMainSearchBarTip status=");
            sb.append(getTimerTaskStatus());
            ALog.d("ISearchLuckyService", StringBuilderCache.release(sb));
            dismissTips();
            showTip(view, "点击“搜索”，继续完成任务", new InterfaceC1222080hnX() { // from class: X.0hnc
                @Override // X.InterfaceC1222080hnX
                public final void LIZ(Activity activity, View anchor, DuxPopover popover) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(popover, "popover");
                    Intrinsics.checkNotNullParameter(anchor, "anchor");
                    popover.show(anchor, 80, false, 10000.0f, -((int) ((popover.getMeasuredWidth() - (DuxPopoverLayout.E + DuxPopoverLayout.C)) - (anchor.getWidth() / 2))), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    this.LIZ.setDuxPopover(popover);
                    ALog.d("ISearchLuckyService", "task1 show MainSearchBarTip");
                }
            }, new InterfaceC1222090hnY() { // from class: X.0hnj
                @Override // X.InterfaceC1222090hnY
                public final void LIZ() {
                    this.LIZ.mobCloseTips("homepage_search_home", Task.SEARCH_TASK.getAction(), null);
                    ALog.d("ISearchLuckyService", "task1 click close MainSearchBarTip");
                }
            }, false);
            mobShowTips("homepage_search_home", Task.SEARCH_TASK.getAction(), null);
            return;
        }
        ALog.d("ISearchLuckyService", "task1 dissatisfy condition not show MainSearchBarTip");
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public void showMiddlePageTip(View view) {
        if (isNormal() && isSearchTask() && needShowMiddlePageTip) {
            needShowMiddlePageTip = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("task1 showMiddlePageTip task_status=");
            sb.append(getTimerTaskStatus());
            ALog.d("ISearchLuckyService", StringBuilderCache.release(sb));
            dismissTips();
            showTip(view, "点击“搜索”，继续完成任务", new InterfaceC1222080hnX() { // from class: X.0hnd
                @Override // X.InterfaceC1222080hnX
                public final void LIZ(Activity activity, View anchor, DuxPopover popover) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(popover, "popover");
                    Intrinsics.checkNotNullParameter(anchor, "anchor");
                    popover.show(anchor, 80, false, 10000.0f, -((int) ((popover.getMeasuredWidth() - (DuxPopoverLayout.E + DuxPopoverLayout.C)) - (anchor.getWidth() / 2))), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    this.LIZ.setDuxPopover(popover);
                    ALog.d("ISearchLuckyService", "task1 show MiddlePageTip");
                }
            }, new InterfaceC1222090hnY() { // from class: X.0hnk
                @Override // X.InterfaceC1222090hnY
                public final void LIZ() {
                    this.LIZ.mobCloseTips("search_middle_page", Task.SEARCH_TASK.getAction(), null);
                    ALog.d("ISearchLuckyService", "task1 click close MiddlePageTip");
                }
            }, false);
            mobShowTips("search_middle_page", Task.SEARCH_TASK.getAction(), null);
            return;
        }
        ALog.d("ISearchLuckyService", "task1 dissatisfy condition not show MiddlePageTip");
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public void addCount(Task task) {
        C20473914xC data;
        String strLIZIZ;
        C20473914xC data2;
        String strLIZIZ2;
        Intrinsics.checkNotNullParameter(task, "task");
        if (!isNormal()) {
            ALog.d("ISearchLuckyService", "addCount not normal mode");
            return;
        }
        String str = "";
        if (currentAction == null) {
            InterfaceC1222280hnr interfaceC1222280hnr = (InterfaceC1222280hnr) C1127650fLE.LIZ(InterfaceC1222280hnr.class);
            if (interfaceC1222280hnr != null && (data2 = interfaceC1222280hnr.getData()) != null && (strLIZIZ2 = data2.LIZIZ()) != null) {
                str = strLIZIZ2;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getLogTask(task));
            sb.append(" 挂件计数一次  status=");
            sb.append(getCounterTaskStatus());
            sb.append(" countActionType=");
            sb.append(str);
            ALog.d("ISearchLuckyService", StringBuilderCache.release(sb));
            InterfaceC20477814xp interfaceC20477814xp = (InterfaceC20477814xp) C1127650fLE.LIZ(InterfaceC20477814xp.class);
            if (interfaceC20477814xp != null) {
                interfaceC20477814xp.LIZIZ(str, String.valueOf(System.currentTimeMillis()));
                return;
            }
            return;
        }
        if (task == Task.SEARCH_INTEREST) {
            if (isSearchInterest()) {
                InterfaceC1222280hnr interfaceC1222280hnr2 = (InterfaceC1222280hnr) C1127650fLE.LIZ(InterfaceC1222280hnr.class);
                if (interfaceC1222280hnr2 != null && (data = interfaceC1222280hnr2.getData()) != null && (strLIZIZ = data.LIZIZ()) != null) {
                    str = strLIZIZ;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("task4 挂件计数一次  status=");
                sb2.append(getCounterTaskStatus());
                sb2.append(" countActionType=");
                sb2.append(str);
                ALog.d("ISearchLuckyService", StringBuilderCache.release(sb2));
                InterfaceC20477814xp interfaceC20477814xp2 = (InterfaceC20477814xp) C1127650fLE.LIZ(InterfaceC20477814xp.class);
                if (interfaceC20477814xp2 != null) {
                    interfaceC20477814xp2.LIZIZ(str, String.valueOf(System.currentTimeMillis()));
                    return;
                }
                return;
            }
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(getLogTask());
        sb3.append(" addCount api 调用错误");
        ALog.d("ISearchLuckyService", StringBuilderCache.release(sb3));
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public void startTimingPendant(Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (!isNormal()) {
            ALog.d("ISearchLuckyService", "startTimingPendant not normal mode");
            return;
        }
        if (currentAction == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getLogTask(task));
            sb.append(" 挂件开始计时  status=");
            sb.append(getTimerTaskStatus());
            ALog.d("ISearchLuckyService", StringBuilderCache.release(sb));
            InterfaceC1153560g11 interfaceC1153560g11 = (InterfaceC1153560g11) C1127650fLE.LIZ(InterfaceC1153560g11.class);
            if (interfaceC1153560g11 != null) {
                interfaceC1153560g11.LIZIZ(task.getAction());
                return;
            }
            return;
        }
        int i = C1218340hhV.LIZ[task.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    ALog.d("ISearchLuckyService", "task4 startTimingPendant api 调用错误");
                    return;
                }
                if (!isC2PageTask()) {
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("task3 挂件开始计时 status=");
                sb2.append(getTimerTaskStatus());
                ALog.d("ISearchLuckyService", StringBuilderCache.release(sb2));
                InterfaceC1153560g11 interfaceC1153560g112 = (InterfaceC1153560g11) C1127650fLE.LIZ(InterfaceC1153560g11.class);
                if (interfaceC1153560g112 == null) {
                    return;
                }
                interfaceC1153560g112.LIZIZ(task.getAction());
                return;
            }
            if (!isSearchAITask()) {
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("task2 挂件开始计时  status=");
            sb3.append(getTimerTaskStatus());
            ALog.d("ISearchLuckyService", StringBuilderCache.release(sb3));
            InterfaceC1153560g11 interfaceC1153560g113 = (InterfaceC1153560g11) C1127650fLE.LIZ(InterfaceC1153560g11.class);
            if (interfaceC1153560g113 == null) {
                return;
            }
            interfaceC1153560g113.LIZIZ(task.getAction());
            return;
        }
        if (!isSearchTask()) {
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("task1 挂件开始计时  status=");
        sb4.append(getTimerTaskStatus());
        ALog.d("ISearchLuckyService", StringBuilderCache.release(sb4));
        InterfaceC1153560g11 interfaceC1153560g114 = (InterfaceC1153560g11) C1127650fLE.LIZ(InterfaceC1153560g11.class);
        if (interfaceC1153560g114 == null) {
            return;
        }
        interfaceC1153560g114.LIZIZ(task.getAction());
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public void stopTimingPendant(Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (!isNormal()) {
            ALog.d("ISearchLuckyService", "stopTimingPendant not normal mode");
            return;
        }
        if (currentAction == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getLogTask(task));
            sb.append(" 挂件停止计时  status=");
            sb.append(getTimerTaskStatus());
            ALog.d("ISearchLuckyService", StringBuilderCache.release(sb));
            InterfaceC1153560g11 interfaceC1153560g11 = (InterfaceC1153560g11) C1127650fLE.LIZ(InterfaceC1153560g11.class);
            if (interfaceC1153560g11 != null) {
                interfaceC1153560g11.LIZJ(task.getAction());
                return;
            }
            return;
        }
        int i = C1218340hhV.LIZ[task.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    ALog.d("ISearchLuckyService", "task4 stopTimingPendant api 调用错误");
                    return;
                }
                if (!isC2PageTask()) {
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("task3 挂件停止计时  status=");
                sb2.append(getTimerTaskStatus());
                ALog.d("ISearchLuckyService", StringBuilderCache.release(sb2));
                InterfaceC1153560g11 interfaceC1153560g112 = (InterfaceC1153560g11) C1127650fLE.LIZ(InterfaceC1153560g11.class);
                if (interfaceC1153560g112 == null) {
                    return;
                }
                interfaceC1153560g112.LIZJ(task.getAction());
                return;
            }
            if (!isSearchAITask()) {
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("task2 挂件停止计时  status=");
            sb3.append(getTimerTaskStatus());
            ALog.d("ISearchLuckyService", StringBuilderCache.release(sb3));
            InterfaceC1153560g11 interfaceC1153560g113 = (InterfaceC1153560g11) C1127650fLE.LIZ(InterfaceC1153560g11.class);
            if (interfaceC1153560g113 == null) {
                return;
            }
            interfaceC1153560g113.LIZJ(task.getAction());
            return;
        }
        if (!isSearchTask()) {
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("task1 挂件停止计时  status=");
        sb4.append(getTimerTaskStatus());
        ALog.d("ISearchLuckyService", StringBuilderCache.release(sb4));
        InterfaceC1153560g11 interfaceC1153560g114 = (InterfaceC1153560g11) C1127650fLE.LIZ(InterfaceC1153560g11.class);
        if (interfaceC1153560g114 == null) {
            return;
        }
        interfaceC1153560g114.LIZJ(task.getAction());
    }

    public void showMainInterestWithoutLucky(View view, String str) {
        String str2 = str;
        if (needShowMainInterest && getKeva().getBoolean("need_show_main_interest_key", true)) {
            needShowMainInterest = false;
            getKeva().storeBoolean("need_show_main_interest_key", false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("task4 showMainInterestWithoutLucky task_status=");
            sb.append(getCounterTaskStatus());
            ALog.d("ISearchLuckyService", StringBuilderCache.release(sb));
            dismissTips();
            if (str2 == null) {
                str2 = "";
            }
            showTip(view, str2, new InterfaceC1222080hnX() { // from class: X.0hnf
                @Override // X.InterfaceC1222080hnX
                public final void LIZ(Activity activity, View anchor, DuxPopover popover) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(popover, "popover");
                    Intrinsics.checkNotNullParameter(anchor, "anchor");
                    popover.show(anchor, 80, false, 10000.0f, -((int) ((popover.getMeasuredWidth() - (DuxPopoverLayout.E + DuxPopoverLayout.C)) - (anchor.getWidth() / 2))), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    this.LIZ.getKeva().storeLong("show_main_interest_time_without_lucky", System.currentTimeMillis());
                    this.LIZ.setDuxPopover(popover);
                    ALog.d("ISearchLuckyService", "task4 show normalMainInterestTip");
                }
            }, new InterfaceC1222090hnY() { // from class: X.0hnl
                @Override // X.InterfaceC1222090hnY
                public final void LIZ() {
                    this.LIZ.mobCloseTips("homepage_search_home", null, "normal_interest_detail");
                    ALog.d("ISearchLuckyService", "task4 click close normalMainInterestTip");
                }
            }, true);
            mobShowTips("homepage_search_home", null, "normal_interest_detail");
            return;
        }
        ALog.d("ISearchLuckyService", "task4 dissatisfy condition normal MainInterestTip has shown");
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public void hidePendant(Task task, Activity activity) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (!isNormal()) {
            ALog.d("ISearchLuckyService", "hidePendant not normal mode");
            return;
        }
        if (currentAction == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getLogTask(task));
            sb.append(" 隐藏挂件  status=");
            sb.append(getTimerTaskStatus());
            ALog.d("ISearchLuckyService", StringBuilderCache.release(sb));
            InterfaceC1153320g0d interfaceC1153320g0d = (InterfaceC1153320g0d) C1127650fLE.LIZ(InterfaceC1153320g0d.class);
            if (interfaceC1153320g0d != null) {
                interfaceC1153320g0d.LIZ(task.getAction(), new C1222370ho0(getActivityRoot(activity), null, 6));
                return;
            }
            return;
        }
        int i = C1218340hhV.LIZ[task.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        if (isSearchInterest()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("task4 隐藏挂件  status=");
                            sb2.append(getCounterTaskStatus());
                            ALog.d("ISearchLuckyService", StringBuilderCache.release(sb2));
                            InterfaceC1153320g0d interfaceC1153320g0d2 = (InterfaceC1153320g0d) C1127650fLE.LIZ(InterfaceC1153320g0d.class);
                            if (interfaceC1153320g0d2 != null) {
                                interfaceC1153320g0d2.LIZ(task.getAction(), new C1222370ho0(getActivityRoot(activity), null, 6));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                if (!isC2PageTask()) {
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("task3 隐藏挂件  status=");
                sb3.append(getTimerTaskStatus());
                ALog.d("ISearchLuckyService", StringBuilderCache.release(sb3));
                InterfaceC1153320g0d interfaceC1153320g0d3 = (InterfaceC1153320g0d) C1127650fLE.LIZ(InterfaceC1153320g0d.class);
                if (interfaceC1153320g0d3 == null) {
                    return;
                }
                interfaceC1153320g0d3.LIZ(task.getAction(), new C1222370ho0(getActivityRoot(activity), null, 6));
                return;
            }
            if (!isSearchAITask()) {
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("task2 隐藏挂件  status=");
            sb4.append(getTimerTaskStatus());
            ALog.d("ISearchLuckyService", StringBuilderCache.release(sb4));
            InterfaceC1153320g0d interfaceC1153320g0d4 = (InterfaceC1153320g0d) C1127650fLE.LIZ(InterfaceC1153320g0d.class);
            if (interfaceC1153320g0d4 == null) {
                return;
            }
            interfaceC1153320g0d4.LIZ(task.getAction(), new C1222370ho0(getActivityRoot(activity), null, 6));
            return;
        }
        if (!isSearchTask()) {
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("task1 隐藏挂件  status=");
        sb5.append(getTimerTaskStatus());
        ALog.d("ISearchLuckyService", StringBuilderCache.release(sb5));
        InterfaceC1153320g0d interfaceC1153320g0d5 = (InterfaceC1153320g0d) C1127650fLE.LIZ(InterfaceC1153320g0d.class);
        if (interfaceC1153320g0d5 == null) {
            return;
        }
        interfaceC1153320g0d5.LIZ(task.getAction(), new C1222370ho0(getActivityRoot(activity), null, 6));
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ISearchLuckyService
    public void showPendant(Task task, Activity activity) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (!isNormal()) {
            ALog.d("ISearchLuckyService", "showPendant not normal mode");
            return;
        }
        if (currentAction == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getLogTask(task));
            sb.append(" 展示挂件  status=");
            sb.append(getTimerTaskStatus());
            ALog.d("ISearchLuckyService", StringBuilderCache.release(sb));
            InterfaceC1153320g0d interfaceC1153320g0d = (InterfaceC1153320g0d) C1127650fLE.LIZ(InterfaceC1153320g0d.class);
            if (interfaceC1153320g0d != null) {
                interfaceC1153320g0d.LIZIZ(task.getAction(), new C1222370ho0(getActivityRoot(activity), null, 6));
                return;
            }
            return;
        }
        int i = C1218340hhV.LIZ[task.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        if (isSearchInterest()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("task4 展示挂件 status=");
                            sb2.append(getCounterTaskStatus());
                            ALog.d("ISearchLuckyService", StringBuilderCache.release(sb2));
                            InterfaceC1153320g0d interfaceC1153320g0d2 = (InterfaceC1153320g0d) C1127650fLE.LIZ(InterfaceC1153320g0d.class);
                            if (interfaceC1153320g0d2 != null) {
                                interfaceC1153320g0d2.LIZIZ(task.getAction(), new C1222370ho0(getActivityRoot(activity), null, 6));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                if (!isC2PageTask()) {
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("task3 展示挂件  status=");
                sb3.append(getTimerTaskStatus());
                ALog.d("ISearchLuckyService", StringBuilderCache.release(sb3));
                InterfaceC1153320g0d interfaceC1153320g0d3 = (InterfaceC1153320g0d) C1127650fLE.LIZ(InterfaceC1153320g0d.class);
                if (interfaceC1153320g0d3 == null) {
                    return;
                }
                interfaceC1153320g0d3.LIZIZ(task.getAction(), new C1222370ho0(getActivityRoot(activity), null, 6));
                return;
            }
            if (!isSearchAITask()) {
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("task2 展示挂件  status=");
            sb4.append(getTimerTaskStatus());
            ALog.d("ISearchLuckyService", StringBuilderCache.release(sb4));
            InterfaceC1153320g0d interfaceC1153320g0d4 = (InterfaceC1153320g0d) C1127650fLE.LIZ(InterfaceC1153320g0d.class);
            if (interfaceC1153320g0d4 == null) {
                return;
            }
            interfaceC1153320g0d4.LIZIZ(task.getAction(), new C1222370ho0(getActivityRoot(activity), null, 6));
            return;
        }
        if (!isSearchTask()) {
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("task1 展示挂件  status=");
        sb5.append(getTimerTaskStatus());
        ALog.d("ISearchLuckyService", StringBuilderCache.release(sb5));
        InterfaceC1153320g0d interfaceC1153320g0d5 = (InterfaceC1153320g0d) C1127650fLE.LIZ(InterfaceC1153320g0d.class);
        if (interfaceC1153320g0d5 == null) {
            return;
        }
        interfaceC1153320g0d5.LIZIZ(task.getAction(), new C1222370ho0(getActivityRoot(activity), null, 6));
    }

    private final void mobShowTips(String str, String str2, String str3) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (str2 != null) {
            eventMapBuilderNewBuilder.appendParam("task_name", str2);
        }
        if (str3 != null) {
            eventMapBuilderNewBuilder.appendParam("user_from", str3);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("incentive_popup_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.app.service.HubbleSearchLuckyImpl", "com.ss.android.ugc.aweme.app.service.HubbleSearchLuckyImpl", "mobShowTips", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public final void mobCloseTips(String str, String str2, String str3) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (str2 != null) {
            eventMapBuilderNewBuilder.appendParam("task_name", str2);
        }
        eventMapBuilderNewBuilder.appendParam("action_type", "close");
        if (str3 != null) {
            eventMapBuilderNewBuilder.appendParam("user_from", str3);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("incentive_popup_close", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.app.service.HubbleSearchLuckyImpl", "com.ss.android.ugc.aweme.app.service.HubbleSearchLuckyImpl", "mobCloseTips", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    private final void showTip(final View view, final String str, final InterfaceC1222080hnX interfaceC1222080hnX, final InterfaceC1222090hnY interfaceC1222090hnY, final boolean z) {
        final Activity activity;
        if (view != null) {
            Context context = view.getContext();
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                IMExtKt.LJIIJJI(activity, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.app.service.HubbleSearchLuckyImpl$showTip$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r6v0, types: [X.04Gl, android.view.View] */
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        ?? r6 = new C1112104Gm(activity) { // from class: X.04Gl
                            public final ImageView b;
                            public final TextView c;
                            public final ImageView d;

                            public final ImageView getIvClose() {
                                return this.d;
                            }

                            public final ImageView getIvIcon() {
                                return this.b;
                            }

                            public final void setTips(CharSequence charSequence) {
                                Intrinsics.checkNotNullParameter(charSequence, "charSequence");
                                this.c.setText(charSequence);
                            }

                            @Override // X.C1112104Gm, android.view.View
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
                                        CatcherTrace.reportThrowable(e, "c.b.du.pop.v.LuckyPopoverView", "com_bytedance_dux_popover_view_LuckyPopoverView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, null, false);
                                Intrinsics.checkNotNullParameter(context, "context");
                                LinearLayout.inflate(context, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d0c1c, this);
                                setOrientation(0);
                                float f = 8;
                                setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                setBackground(ContextCompat.getDrawable(context, com.ss.android.ugc.aweme.R.drawable.__res_0x7f081853));
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.iv_icon);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                                ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                this.b = imageView;
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.tv_tips);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                                TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                                this.c = textView;
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.iv_close);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                                ImageView imageView2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                                this.d = imageView2;
                                textView.setMaxLines(1);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                C1111104Gc.LIZJ(textView, 14.0f);
                                C1111104Gc.LIZ(24, 24, imageView);
                                C1111104Gc.LIZ(12, 12, imageView2);
                            }
                        };
                        if (z) {
                            r6.getIvIcon().setVisibility(8);
                            float f = 8;
                            r6.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        }
                        ALog.d("ISearchLuckyService", "show popover tip");
                        DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                        builder.setAutoDismissDelayMillis(0L);
                        builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), com.ss.android.ugc.aweme.R.color.__res_0x7f0601ff));
                        builder.setUseDefaultView(false);
                        builder.showAsDropDown(true);
                        builder.setView(r6);
                        builder.setOutSideTouchable(true);
                        InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: X.0hnZ
                            @Override // X.InterfaceC1036180cxh
                            public final void bubbleShow() {
                            }
                        };
                        builder.getClass();
                        builder.LJIJJLI = interfaceC1036180cxh;
                        DuxPopover duxPopoverBuild = builder.build();
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(duxPopoverBuild.LJIIJJI(), "alpha", 0.0f, 1.0f);
                        objectAnimatorOfFloat.setDuration(200L);
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(duxPopoverBuild.LJIIJJI(), "alpha", 1.0f, 0.0f);
                        objectAnimatorOfFloat2.setDuration(90L);
                        Intrinsics.checkNotNull(objectAnimatorOfFloat);
                        Intrinsics.checkNotNull(objectAnimatorOfFloat2);
                        duxPopoverBuild.LJJJ = objectAnimatorOfFloat;
                        duxPopoverBuild.LJJJI = objectAnimatorOfFloat2;
                        duxPopoverBuild.setAnimationStyle(0);
                        r6.setTips(str);
                        ViewExtensionFunctionsKt.onDebounceClick(500L, r6.getIvClose(), new ALambdaS499S0200000_26(interfaceC1222090hnY, duxPopoverBuild, 8));
                        interfaceC1222080hnX.LIZ(activity, view, duxPopoverBuild);
                        return Unit.INSTANCE;
                    }
                }, 500L);
            }
        }
    }
}
