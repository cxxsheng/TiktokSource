package com.ss.android.ugc.aweme.innerpush.tools;

import android.content.Context;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.innerpush.ab.InnerPushCoverDetectSettings;
import com.ss.android.ugc.aweme.innerpush.ab.InnerPushPerformanceSettings;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIssueFixSettings;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.banner.window.ActivityBannerWindow;
import com.ss.android.ugc.aweme.innerpush.banner.window.BannerWindow;
import com.ss.android.ugc.aweme.innerpush.mob.InnerPushPerformanceMonitor;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes42.dex */
public final class BannerViewVisibleDetector {
    public static final BannerViewVisibleDetector INSTANCE = new BannerViewVisibleDetector();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CoverResult {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CoverResult[] $VALUES;
        public final int value;
        public static final CoverResult INITIAL = new CoverResult("INITIAL", 0, -1);
        public static final CoverResult NOT_COVERED = new CoverResult("NOT_COVERED", 1, 0);
        public static final CoverResult COVERED = new CoverResult("COVERED", 2, 1);
        public static final CoverResult ADD_SUCCEED = new CoverResult("ADD_SUCCEED", 3, 2);
        public static final CoverResult ADD_FAILED = new CoverResult("ADD_FAILED", 4, 3);
        public static final CoverResult DETECT_FAILED = new CoverResult("DETECT_FAILED", 5, 4);

        public static final /* synthetic */ CoverResult[] $values() {
            return new CoverResult[]{INITIAL, NOT_COVERED, COVERED, ADD_SUCCEED, ADD_FAILED, DETECT_FAILED};
        }

        public static EnumEntries<CoverResult> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static CoverResult[] values() {
            return (CoverResult[]) $VALUES.clone();
        }

        static {
            CoverResult[] coverResultArr$values = $values();
            $VALUES = coverResultArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(coverResultArr$values);
        }

        public static CoverResult valueOf(String str) {
            return (CoverResult) Enum.valueOf(CoverResult.class, str);
        }

        public CoverResult(String str, int i, int i2) {
            this.value = i2;
        }
    }

    private final List<View> getAllRootViews() {
        ArrayList arrayList = new ArrayList();
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.WindowManagerGlobal");
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getInstance", new Class[0]), null, new Object[0]);
            Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mViews");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
            if (obj instanceof Object[]) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : (Object[]) obj) {
                    if (obj2 instanceof View) {
                        arrayList2.add(obj2);
                    }
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList.add((View) it.next());
                }
            } else if (obj instanceof List) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : (Iterable) obj) {
                    if (obj3 instanceof View) {
                        arrayList3.add(obj3);
                    }
                }
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    arrayList.add((View) it2.next());
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inn.t.ban13", "galroovie", "java/lang/Throwable", ProfileManager.VERSION);
            InnerPushLog2.e(InnerPushModuleTag.ERROR, "getAllRootViews error", null, null);
        }
        return arrayList;
    }

    public final int getRealScreenWidth(Context context) {
        if (context == null) {
            return 0;
        }
        Object systemService = context.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        if (i == 0) {
            return ScreenUtils.getScreenWidth(context);
        }
        return i;
    }

    public final Task<Boolean> detectCoveredBeforeAdd(final View view, final BaseBannerView bannerView) {
        Intrinsics.checkNotNullParameter(bannerView, "bannerView");
        Task<Boolean> taskCallInBackground = Task.callInBackground(new Callable() { // from class: com.ss.android.ugc.aweme.innerpush.tools.BannerViewVisibleDetector.detectCoveredBeforeAdd.1
            @Override // java.util.concurrent.Callable
            public final Boolean call() {
                boolean zDetectCovered;
                int screenWidth2;
                try {
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inn.t.BannerViewVisibleDetector$detectCoveredBeforeAdd$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                    zDetectCovered = false;
                }
                if (view == null) {
                    return Boolean.TRUE;
                }
                if (InnerPushIssueFixSettings.fixVisibleDetect()) {
                    screenWidth2 = BannerViewVisibleDetector.INSTANCE.getRealScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
                } else {
                    screenWidth2 = ScreenUtils.getScreenWidth2(AppContextManager.INSTANCE.getApplicationContext());
                }
                FrameLayout.LayoutParams bannerLayoutParams = bannerView.getBannerLayoutParams();
                int i = bannerLayoutParams.width;
                if (i <= 0) {
                    i = screenWidth2;
                }
                int i2 = screenWidth2 - i;
                int i3 = bannerLayoutParams.topMargin;
                zDetectCovered = BannerViewVisibleDetector.INSTANCE.detectCovered(view, new Rect(i2 / 2, i3, screenWidth2 - (i2 / 2), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + i3));
                return Boolean.valueOf(zDetectCovered);
            }
        });
        Intrinsics.checkNotNullExpressionValue(taskCallInBackground, "callInBackground(...)");
        return taskCallInBackground;
    }

    public final boolean detectCovered(View view, Rect rect) {
        List<View> allRootViews = getAllRootViews();
        ArrayList arrayList = new ArrayList();
        for (Object obj : allRootViews) {
            View view2 = (View) obj;
            if (view2.getVisibility() == 0 && !Intrinsics.areEqual(view2, view)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            View view3 = (View) it.next();
            Rect rect2 = new Rect();
            view3.getGlobalVisibleRect(rect2);
            int[] iArr = {0, 0};
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view3, iArr);
            int i = iArr[0];
            if (Rect.intersects(rect, new Rect(i, iArr[1], rect2.width() + i, iArr[1] + rect2.height()))) {
                return true;
            }
        }
        return false;
    }

    public final void detectCoveredOnAnimEnd(final View view, BaseBannerView bannerView, BannerWindow bannerWindow) {
        CoverResult coverResult;
        Intrinsics.checkNotNullParameter(bannerView, "bannerView");
        Intrinsics.checkNotNullParameter(bannerWindow, "bannerWindow");
        if (InnerPushPerformanceSettings.isEnabled() && InnerPushCoverDetectSettings.isEnabled()) {
            if (bannerWindow instanceof ActivityBannerWindow) {
                final Rect rect = new Rect();
                bannerView.getGlobalVisibleRect(rect);
                if (!rect.isEmpty() && view != null) {
                    Task.callInBackground(new Callable() { // from class: com.ss.android.ugc.aweme.innerpush.tools.BannerViewVisibleDetector.detectCoveredOnAnimEnd.1
                        @Override // java.util.concurrent.Callable
                        public final CoverResult call() {
                            try {
                                if (BannerViewVisibleDetector.INSTANCE.detectCovered(view, rect)) {
                                    return CoverResult.COVERED;
                                }
                                return CoverResult.NOT_COVERED;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inn.t.BannerViewVisibleDetector$detectCoveredOnAnimEnd$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                                return CoverResult.DETECT_FAILED;
                            }
                        }
                    }).continueWith(new Continuation() { // from class: com.ss.android.ugc.aweme.innerpush.tools.BannerViewVisibleDetector.detectCoveredOnAnimEnd.2
                        @Override // bolts.Continuation
                        public /* bridge */ /* synthetic */ Object then(Task task) {
                            m931then((Task<CoverResult>) task);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: then, reason: collision with other method in class */
                        public final void m931then(Task<CoverResult> task) {
                            InnerPushPerformanceMonitor innerPushPerformanceMonitor = InnerPushPerformanceMonitor.INSTANCE;
                            CoverResult result = task.getResult();
                            Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                            innerPushPerformanceMonitor.reportPushAnimEnd(result);
                        }
                    });
                    return;
                } else {
                    InnerPushPerformanceMonitor.INSTANCE.reportPushAnimEnd(CoverResult.ADD_FAILED);
                    return;
                }
            }
            Rect rect2 = new Rect();
            boolean globalVisibleRect = bannerView.getGlobalVisibleRect(rect2);
            InnerPushPerformanceMonitor innerPushPerformanceMonitor = InnerPushPerformanceMonitor.INSTANCE;
            if (globalVisibleRect && !rect2.isEmpty()) {
                coverResult = CoverResult.ADD_SUCCEED;
            } else {
                coverResult = CoverResult.ADD_FAILED;
            }
            innerPushPerformanceMonitor.reportPushAnimEnd(coverResult);
        }
    }
}
