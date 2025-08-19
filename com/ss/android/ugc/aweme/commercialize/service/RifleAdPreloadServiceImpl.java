package com.ss.android.ugc.aweme.commercialize.service;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.utils.RiflePreloadViewTags;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RifleAdPreloadServiceImpl implements IRifleAdPreloadService {
    public static volatile RifleAdPreloadServiceImpl LJFF;
    public WeakReference<Activity> LIZLLL;
    public final Map<String, int[]> LIZ = new LinkedHashMap();
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public final Map<Context, List<View>> LJ = new LinkedHashMap();

    public static RifleAdPreloadServiceImpl LJFF() {
        if (LJFF == null) {
            synchronized (RifleAdPreloadServiceImpl.class) {
                if (LJFF == null) {
                    LJFF = new RifleAdPreloadServiceImpl();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IRifleAdPreloadService
    public final void LIZIZ() {
        LJII(AFLambdaS323S0000000_25.get$arr$(186));
    }

    public static IRifleAdPreloadService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRifleAdPreloadService.class, false);
        if (serviceFromMap != null) {
            return (IRifleAdPreloadService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IRifleAdPreloadService
    public final void unbind() {
        this.LIZJ.set(false);
        this.LIZLLL = null;
        ((LinkedHashMap) this.LJ).clear();
    }

    public static void LJII(final Function0 function0) {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            Task.callInBackground(new Callable() { // from class: X.01my
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    function0.invoke();
                    return Unit.INSTANCE;
                }
            });
        } else {
            function0.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IRifleAdPreloadService
    public final void LIZJ(final Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.LIZ.isEmpty() && !this.LIZIZ.get()) {
            this.LIZIZ.compareAndSet(false, true);
            this.LIZJ.compareAndSet(false, true);
            this.LIZLLL = new WeakReference<>(context);
            LIZIZ();
            return;
        }
        LJII(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.commercialize.service.RifleAdPreloadServiceImpl$preloadRifleViews$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                RifleAdPreloadServiceImpl rifleAdPreloadServiceImpl = this.this$0;
                Activity context2 = context;
                try {
                    for (Map.Entry entry : ((LinkedHashMap) rifleAdPreloadServiceImpl.LIZ).entrySet()) {
                        int[] resIds = (int[]) entry.getValue();
                        String tag = (String) entry.getKey();
                        Intrinsics.checkNotNullParameter(context2, "context");
                        Intrinsics.checkNotNullParameter(resIds, "resIds");
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        AdViewPreloadServiceImpl.LJ().LIZIZ(context2, resIds, tag, 1);
                    }
                    rifleAdPreloadServiceImpl.LJI(context2);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.se.RifleAdPreloadServiceImpl$preloadRifleViews$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final void LJI(Context context) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.LJ;
        Object arrayList = linkedHashMap.get(context);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(context, arrayList);
        }
        List list = (List) arrayList;
        while (list.size() < 2) {
            View bulletLoadingView = BulletService.createIBulletServicebyMonsterPlugin(false).getBulletLoadingView(context);
            if (bulletLoadingView != null) {
                list.add(bulletLoadingView);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IRifleAdPreloadService
    public final View getContainerLoadingView(Context context) {
        View view;
        Intrinsics.checkNotNullParameter(context, "context");
        List list = (List) ((LinkedHashMap) this.LJ).get(context);
        if (list != null && (view = (View) CollectionsKt__MutableCollectionsKt.removeFirstOrNull(list)) != null) {
            LJII(new ALambdaS526S0200000_1(this, context, 22));
            return view;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IRifleAdPreloadService
    public final void LIZLLL(Map<String, int[]> views) {
        WeakReference<Activity> weakReference;
        Activity activity;
        Intrinsics.checkNotNullParameter(views, "views");
        ((LinkedHashMap) this.LIZ).clear();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, int[]> entry : views.entrySet()) {
            if (!Intrinsics.areEqual(entry.getKey(), RiflePreloadViewTags.TAG_RIFLE_LAYOUT_ICON_BUTTON.getTag())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        this.LIZ.putAll(linkedHashMap);
        Map<String, int[]> map = this.LIZ;
        RiflePreloadViewTags riflePreloadViewTags = RiflePreloadViewTags.TAG_RIFLE_ROOT_CONTAINER;
        Object obj = ((LinkedHashMap) map).get(riflePreloadViewTags.getTag());
        if (obj == null) {
            obj = new int[0];
        }
        List mutableList = ArraysKt___ArraysKt.toMutableList((int[]) obj);
        mutableList.add(Integer.valueOf(R.layout.__res_0x7f0d2ce2));
        this.LIZ.put(riflePreloadViewTags.getTag(), CollectionsKt___CollectionsKt.toIntArray(mutableList));
        if (this.LIZJ.get() && (weakReference = this.LIZLLL) != null && (activity = weakReference.get()) != null) {
            LIZJ(activity);
            WeakReference<Activity> weakReference2 = this.LIZLLL;
            if (weakReference2 != null) {
                weakReference2.clear();
            }
            this.LIZLLL = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IRifleAdPreloadService
    public final View LIZ(Activity context, int i, ViewGroup viewGroup, boolean z) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Map<String, int[]> map = this.LIZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                if (ArraysKt___ArraysKt.contains((int[]) entry.getValue(), i)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            objCreateFailure = (String) CollectionsKt___CollectionsKt.first(linkedHashMap.keySet());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.se.rif6", "gvtag", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str = (String) objCreateFailure;
        if (str == null) {
            return null;
        }
        return AdViewPreloadServiceImpl.LJ().LIZLLL(context, i, str, viewGroup, z, 0);
    }
}
