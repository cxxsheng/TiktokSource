package com.ss.android.ugc.aweme.legoImp.inflate;

import X.C02XH;
import X.C03A4;
import X.C0QLV;
import X.C21586419Tf;
import X.C2234501CQz;
import Y.ARunnableS376S0100000_40;
import Y.ARunnableS45S0101000_40;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.cathy.CathyInitTask;
import com.ss.android.ugc.aweme.cathy.CathyOptV1;
import com.ss.android.ugc.aweme.experiment.BootInflateExperiment;
import com.ss.android.ugc.aweme.experiment.DegradeCommonItemFeedOnly;
import com.ss.android.ugc.aweme.experiment.DegradeViewInflateAB;
import com.ss.android.ugc.aweme.experiment.LegoInflateAdditionalCount;
import com.ss.android.ugc.aweme.experiment.LegoInflateLockAB;
import com.ss.android.ugc.aweme.experiment.LegoInflateX2CDelay;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.lego.experiment.LegoHandlerReuseHandlerThread;
import com.ss.android.ugc.aweme.legoImp.inflate.ItemFeedPreloadLayoutIdProvider;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class X2CItemFeed extends BaseX2CParallelInflate {
    public volatile WeakReference<Activity> a;
    public final ConcurrentHashMap<Integer, View> b = new ConcurrentHashMap<>();

    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public String key() {
        return "X2CItemFeed";
    }

    @Override // com.ss.android.ugc.aweme.legoImp.inflate.BaseX2CParallelInflate
    public final int additionalCacheCount() {
        Lazy lazy = LegoInflateAdditionalCount.LIZ;
        return ((Number) LegoInflateAdditionalCount.LIZ.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.legoImp.inflate.BaseX2CParallelInflate, com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate
    public final void recycleView() {
        if ((LegoInflateLockAB.LIZ() & 8) == 0) {
            super.recycleView();
        }
    }

    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate
    public final int cacheCount() {
        BootHomeStyleService.LIZ.getClass();
        if (BootHomeStyleService.Companion.LIZ().LIZLLL("interactive") || (LegoInflateLockAB.LIZ() & 256) != 0) {
            return 1;
        }
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate
    public final int[] layoutResId() {
        C03A4 c03a4;
        if (((Number) DegradeCommonItemFeedOnly.LIZ.getValue()).intValue() == 1) {
            c03a4 = new C03A4() { // from class: X.03A3
                @Override // X.C03A4
                public final int[] LIZ() {
                    return CollectionsKt___CollectionsKt.toIntArray(CollectionsKt__CollectionsKt.mutableListOf(Integer.valueOf(R.layout.__res_0x7f0d0888)));
                }
            };
        } else if (DegradeViewInflateAB.LIZ()) {
            c03a4 = new C03A4() { // from class: X.03A2
                @Override // X.C03A4
                public final int[] LIZ() {
                    List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(Integer.valueOf(R.layout.__res_0x7f0d0888), Integer.valueOf(R.layout.__res_0x7f0d08d8), Integer.valueOf(R.layout.__res_0x7f0d0901), Integer.valueOf(R.layout.__res_0x7f0d08f8), Integer.valueOf(R.layout.__res_0x7f0d090c), Integer.valueOf(R.layout.__res_0x7f0d08f6), Integer.valueOf(R.layout.__res_0x7f0d08fa), Integer.valueOf(R.layout.__res_0x7f0d089e), Integer.valueOf(R.layout.__res_0x7f0d0883), Integer.valueOf(R.layout.__res_0x7f0d08bb), Integer.valueOf(R.layout.__res_0x7f0d09e7), Integer.valueOf(R.layout.__res_0x7f0d09d1), Integer.valueOf(R.layout.__res_0x7f0d0905));
                    Set services = ServiceManager.get().getServices(ItemFeedPreloadLayoutIdProvider.class);
                    Intrinsics.checkNotNull(services);
                    Iterator it = services.iterator();
                    while (it.hasNext()) {
                        int[] layoutId = ((ItemFeedPreloadLayoutIdProvider) it.next()).getLayoutId();
                        Intrinsics.checkNotNullExpressionValue(layoutId, "getLayoutId(...)");
                        for (int i : layoutId) {
                            listMutableListOf.add(Integer.valueOf(i));
                        }
                    }
                    return CollectionsKt___CollectionsKt.toIntArray(listMutableListOf);
                }
            };
        } else if (!C21586419Tf.LIZ().LIZ) {
            c03a4 = new C03A4() { // from class: X.14L1
                @Override // X.C03A4
                public final int[] LIZ() {
                    return new int[]{R.layout.__res_0x7f0d0888, R.layout.__res_0x7f0d08d8, R.layout.__res_0x7f0d07cb, R.layout.__res_0x7f0d090c, R.layout.__res_0x7f0d08f8, R.layout.__res_0x7f0d08fe, R.layout.__res_0x7f0d08ff, R.layout.__res_0x7f0d0901, R.layout.__res_0x7f0d090e, R.layout.__res_0x7f0d09e5, R.layout.__res_0x7f0d08fa, R.layout.__res_0x7f0d0910, R.layout.__res_0x7f0d0911, R.layout.__res_0x7f0d09e7, R.layout.__res_0x7f0d090a, R.layout.__res_0x7f0d090b, R.layout.__res_0x7f0d09e6, R.layout.__res_0x7f0d08da, R.layout.__res_0x7f0d08db, R.layout.__res_0x7f0d09a6, R.layout.__res_0x7f0d08be, R.layout.__res_0x7f0d0898, R.layout.__res_0x7f0d09e8, R.layout.__res_0x7f0d0892, R.layout.__res_0x7f0d0891, R.layout.__res_0x7f0d07f0, R.layout.__res_0x7f0d0891, R.layout.__res_0x7f0d08ae, R.layout.__res_0x7f0d08c1, R.layout.__res_0x7f0d08f6, R.layout.__res_0x7f0d07f1, R.layout.__res_0x7f0d08f6, R.layout.__res_0x7f0d089e, R.layout.__res_0x7f0d08bb, R.layout.__res_0x7f0d0883, R.layout.__res_0x7f0d07d8, R.layout.__res_0x7f0d07e1, R.layout.__res_0x7f0d09c7};
                }
            };
        } else {
            c03a4 = new C03A4() { // from class: X.14L2
                @Override // X.C03A4
                public final int[] LIZ() {
                    return new int[]{R.layout.__res_0x7f0d0888, R.layout.__res_0x7f0d08d8, R.layout.__res_0x7f0d07cb, R.layout.__res_0x7f0d090c, R.layout.__res_0x7f0d08f8, R.layout.__res_0x7f0d08fe, R.layout.__res_0x7f0d08ff, R.layout.__res_0x7f0d0901, R.layout.__res_0x7f0d090e, R.layout.__res_0x7f0d09e5, R.layout.__res_0x7f0d08fa, R.layout.__res_0x7f0d0910, R.layout.__res_0x7f0d0911, R.layout.__res_0x7f0d09e7, R.layout.__res_0x7f0d090a, R.layout.__res_0x7f0d090b, R.layout.__res_0x7f0d09e6, R.layout.__res_0x7f0d08da, R.layout.__res_0x7f0d08db, R.layout.__res_0x7f0d09a6, R.layout.common_feed_bottom_view_layout, R.layout.__res_0x7f0d08be, R.layout.__res_0x7f0d0898, R.layout.__res_0x7f0d09e8, R.layout.__res_0x7f0d0892, R.layout.__res_0x7f0d0891, R.layout.__res_0x7f0d07f0, R.layout.__res_0x7f0d0891, R.layout.__res_0x7f0d08ae, R.layout.__res_0x7f0d08c1, R.layout.__res_0x7f0d08f6, R.layout.__res_0x7f0d07f1, R.layout.__res_0x7f0d089e, R.layout.__res_0x7f0d08bb, R.layout.__res_0x7f0d0883, R.layout.__res_0x7f0d07d8, R.layout.__res_0x7f0d07e1, R.layout.__res_0x7f0d0905, R.layout.__res_0x7f0d09c7};
                }
            };
        }
        return c03a4.LIZ();
    }

    public final View LJ(Context context, View view) {
        if (view != null && view.getContext() != context) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("x2cItemFeed cathyCheckFail, view = ");
            sb.append(view);
            sb.append(", originContext = ");
            sb.append(context);
            ALog.e("Cathy", StringBuilderCache.release(sb), new Throwable());
        }
        return view;
    }

    @Override // com.ss.android.ugc.aweme.legoImp.inflate.BaseX2CParallelInflate, com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate, com.ss.android.ugc.aweme.lego.LegoInflate
    public final void inflate(Context context, Activity activity) {
        boolean z;
        int iIntValue;
        Handler uIResource;
        if (isUseParallelInflate()) {
            if (this.a == null && activity != null) {
                synchronized (this) {
                    if (this.a == null) {
                        this.a = new WeakReference<>(activity);
                        z = true;
                    } else {
                        z = false;
                    }
                }
            } else {
                z = false;
            }
            super.inflate(context, activity);
            if (z) {
                if (!BootInflateExperiment.LIZ(1)) {
                    if (LegoHandlerReuseHandlerThread.INSTANCE.getFrescoInReuse()) {
                        uIResource = LegoExecutor.INSTANCE.getLegoHandler();
                    } else {
                        uIResource = LegoExecutor.INSTANCE.getUIResource();
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load("");
                    lightenImageRequestBuilderLoad.LIZLLL = activity;
                    uIResource.post(new ARunnableS376S0100000_40(lightenImageRequestBuilderLoad, 6));
                }
                if ((LegoInflateLockAB.LIZ() & 256) != 0 && (iIntValue = ((Number) LegoInflateX2CDelay.LIZ.getValue()).intValue()) >= 0) {
                    LegoExecutor.INSTANCE.getUIResource().postDelayed(new ARunnableS45S0101000_40(this, iIntValue, 1), iIntValue);
                    return;
                }
                return;
            }
            return;
        }
        super.inflate(context, activity);
        if (this.a == null && activity != null && !BootInflateExperiment.LIZ(1)) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load("");
            lightenImageRequestBuilderLoad2.LIZLLL = activity;
            lightenImageRequestBuilderLoad2.loadBitmap();
        }
        this.a = new WeakReference<>(activity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.legoImp.inflate.BaseX2CParallelInflate, com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate
    public View getView(final Context context, final int i) throws Throwable {
        View view;
        final WeakReference<Activity> weakReference = this.a;
        if (!MainServiceImpl.createIMainServicebyMonsterPlugin(false).isMainPage(context)) {
            if (this.b != null || (weakReference != null && weakReference.get() != null)) {
                this.b.clear();
                if (weakReference != null) {
                    weakReference.clear();
                }
            }
            if (context instanceof C0QLV) {
                View viewLIZ = ((C0QLV) context).getInflater().LIZ(i);
                LJ(context, viewLIZ);
                return viewLIZ;
            }
            if (!isX2CAsyncInflateOpen() && !isX2COpen()) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, new FrameLayout(context), false);
                LJ(context, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
            return onCallAndInflate(context, i, false);
        }
        if (isX2CAsyncInflateOpen()) {
            if (isUseParallelInflate()) {
                View parallelResult = getParallelResult(i);
                if (parallelResult != null) {
                    LJ(context, parallelResult);
                    return parallelResult;
                }
            } else {
                synchronized (this.viewCaches) {
                    int size = this.viewCaches.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        View view2 = this.viewCaches.get(i2).get(i);
                        if (view2 != null) {
                            this.viewCaches.get(i2).remove(i);
                            if (i2 == size - 1 && weakReference != null && weakReference.get() != null && this.b != null) {
                                LegoExecutor.INSTANCE.getUIResource().postDelayed(new Runnable() { // from class: X.03iQ
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        X2CItemFeed x2CItemFeed = this.a;
                                        WeakReference weakReference2 = weakReference;
                                        int i3 = i;
                                        Context context2 = context;
                                        x2CItemFeed.getClass();
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        CrashlyticsWrapper.log("x2cItemFeed", "start inflate");
                                        ConcurrentHashMap<Integer, View> concurrentHashMap = x2CItemFeed.b;
                                        Object obj = weakReference2.get();
                                        if (concurrentHashMap != null && obj != null) {
                                            concurrentHashMap.put(Integer.valueOf(i3), x2CItemFeed.onCallAndInflate(context2, i3, false));
                                        }
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("end inflate,  duration: ");
                                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                        CrashlyticsWrapper.log("x2cItemFeed", StringBuilderCache.release(sb));
                                    }
                                }, 500L);
                            }
                            return view2;
                        }
                    }
                }
            }
            if (this.b != null && weakReference != null && weakReference.get() != context) {
                this.b.clear();
            }
            ConcurrentHashMap<Integer, View> concurrentHashMap = this.b;
            if (concurrentHashMap != null && (view = concurrentHashMap.get(Integer.valueOf(i))) != null) {
                this.b.remove(Integer.valueOf(i));
                return view;
            }
            return onCallAndInflate(context, i, false);
        }
        if (isX2COpen()) {
            return onCallAndInflate(context, i, false);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, new FrameLayout(context), false);
    }

    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate
    public final View onCallAndInflate(Context context, int i, boolean z) {
        Context contextLIZJ;
        if (CathyOptV1.LIZ()) {
            contextLIZJ = CathyInitTask.a.LIZJ(context);
        } else {
            contextLIZJ = context;
        }
        try {
            View view = C2234501CQz.LIZIZ(contextLIZJ, i, new FrameLayout(context), false, -1);
            if (CathyOptV1.LIZ() && (context instanceof Activity)) {
                Field field = C02XH.LIZ;
                Activity activity = (Activity) context;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(activity, "activity");
                C02XH.LIZIZ(activity, view);
            }
            LJ(context, view);
            return view;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.inf4.x2c", "ocalandinf", "java/lang/Throwable", ProfileManager.VERSION);
            View view2 = C2234501CQz.LIZIZ(contextLIZJ, i, new FrameLayout(context), false, -1);
            if (CathyOptV1.LIZ() && (context instanceof Activity)) {
                Field field2 = C02XH.LIZ;
                Activity activity2 = (Activity) context;
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(activity2, "activity");
                C02XH.LIZIZ(activity2, view2);
            }
            LJ(context, view2);
            return view2;
        }
    }
}
