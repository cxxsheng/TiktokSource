package com.ss.android.ugc.aweme.trade.goods.container.impl;

import X.C16P6;
import X.C1918060zu5;
import X.C1918070zu6;
import X.C1GFB;
import X.C20813016Pt;
import X.C965400b7X;
import X.InterfaceC1918100zu9;
import X.InterfaceC20811916Pi;
import X.InterfaceC20812616Pp;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.cube.Cube;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeCreateThreadStrategy;
import com.bytedance.ies.ugc.aweme.cube.api.config.LoadType;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.poi.bean.DetailEnterPage;
import com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment;
import com.ss.android.ugc.aweme.trade.goods.container.api.PreloadScene;
import com.ss.android.ugc.aweme.trade.goods.container.impl.DefaultPreloadManagerProvider;
import com.ss.android.ugc.aweme.trade.goods.opt.GoodsDetailOptManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.ConcurrentHashSet;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS29S0401000_37;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public final class DefaultPreloadManagerProvider implements InterfaceC20811916Pi {
    public final C1918070zu6 LIZ;
    public final GoodsDetailOptManager LIZIZ;
    public final List<String> LIZJ;
    public final List<String> LIZLLL;
    public CubeConfig LJ;
    public CubeConfig LJFF;
    public final ConcurrentHashSet<CubeConfig> LJI;
    public final Lazy LJII;

    @Override // X.InterfaceC20811916Pi
    public final List<String> LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC20811916Pi
    public final C16P6 LIZIZ() {
        return this.LIZ.LJII;
    }

    @Override // X.InterfaceC20811916Pi
    public final void LIZ() {
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LJII.getValue(), null);
        CubeConfig cubeConfig = this.LJ;
        if (cubeConfig != null) {
            com.ss.android.ugc.aweme.utils.ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
            Cube.LJIIJ(cubeConfig);
        }
        CubeConfig cubeConfig2 = this.LJFF;
        if (cubeConfig2 != null) {
            com.ss.android.ugc.aweme.utils.ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet2 = Cube.LIZ;
            Cube.LJIIJ(cubeConfig2);
        }
        this.LIZIZ.getClass();
        if (GoodsDetailOptManager.LJII()) {
            Iterator<CubeConfig> it = this.LJI.iterator();
            while (it.hasNext()) {
                CubeConfig next = it.next();
                com.ss.android.ugc.aweme.utils.ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet3 = Cube.LIZ;
                Intrinsics.checkNotNull(next);
                Cube.LJIIJ(next);
            }
        }
    }

    @Override // X.InterfaceC20811916Pi
    public final void LJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        GoodsDetailOptManager goodsDetailOptManager = GoodsDetailOptManager.LIZ;
        if (GoodsDetailOptManager.LIZIZ()) {
            synchronized (GoodsDetailOptManager.LJ()) {
                GoodsDetailOptManager.LJ().remove(activity.toString());
            }
        }
    }

    @Override // X.InterfaceC20811916Pi
    public final boolean LJJIJIIJI(String str) {
        List<String> list = this.LIZJ;
        if (list != null) {
            com.ss.android.ugc.aweme.utils.ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
            C1GFB.LIZ.getClass();
            if (list.contains(C1GFB.LJII(str))) {
                return true;
            }
        }
        List<String> list2 = this.LIZLLL;
        if (list2 != null) {
            com.ss.android.ugc.aweme.utils.ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet2 = Cube.LIZ;
            C1GFB.LIZ.getClass();
            if (list2.contains(C1GFB.LJII(str))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public DefaultPreloadManagerProvider(C1918070zu6 config) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = GoodsDetailOptManager.LIZ;
        List<String> list = config.LIZLLL;
        ArrayList arrayList2 = null;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (String str : list) {
                com.ss.android.ugc.aweme.utils.ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
                C1GFB.LIZ.getClass();
                String strLJII = C1GFB.LJII(str);
                if (strLJII != null) {
                    Cube.LJIIIZ(strLJII);
                } else {
                    strLJII = null;
                }
                arrayList.add(strLJII);
            }
        } else {
            arrayList = null;
        }
        this.LIZJ = arrayList;
        List<C965400b7X> list2 = this.LIZ.LJI;
        if (list2 != null) {
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (C965400b7X c965400b7X : list2) {
                com.ss.android.ugc.aweme.utils.ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet2 = Cube.LIZ;
                String str2 = c965400b7X.LIZ;
                C1GFB.LIZ.getClass();
                String strLJII2 = C1GFB.LJII(str2);
                if (strLJII2 != null) {
                    Cube.LJIIIZ(strLJII2);
                } else {
                    strLJII2 = null;
                }
                arrayList3.add(strLJII2);
            }
            arrayList2 = arrayList3;
        }
        this.LIZLLL = arrayList2;
        this.LJI = new ConcurrentHashSet<>();
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(975));
    }

    @Override // X.InterfaceC20811916Pi
    public final void LJJIZ(String str, Map<String, ? extends Object> rawDataWrapper) {
        Intrinsics.checkNotNullParameter(rawDataWrapper, "rawDataWrapper");
        if (this.LIZ.LJ) {
            GoodsDetailOptManager goodsDetailOptManager = GoodsDetailOptManager.LIZ;
            if (GoodsDetailOptManager.LIZIZ()) {
                Cube.LIZ(str, rawDataWrapper, 0, 20);
            }
        }
    }

    public final CubeConfig LJIIIZ(FragmentActivity fragmentActivity, boolean z) {
        if (z) {
            CubeConfig cubeConfig = this.LJFF;
            if (cubeConfig == null) {
                GoodsDetailOptManager goodsDetailOptManager = this.LIZIZ;
                C16P6 c16p6 = this.LIZ.LJII;
                GoodsDetailOptManager goodsDetailOptManager2 = GoodsDetailOptManager.LIZ;
                goodsDetailOptManager.getClass();
                CubeConfig cubeConfigLJFF = GoodsDetailOptManager.LJFF(fragmentActivity, c16p6, false);
                this.LJFF = cubeConfigLJFF;
                return cubeConfigLJFF;
            }
            return cubeConfig;
        }
        CubeConfig cubeConfig2 = this.LJ;
        if (cubeConfig2 == null) {
            GoodsDetailOptManager goodsDetailOptManager3 = this.LIZIZ;
            C16P6 c16p62 = this.LIZ.LJII;
            GoodsDetailOptManager goodsDetailOptManager4 = GoodsDetailOptManager.LIZ;
            goodsDetailOptManager3.getClass();
            CubeConfig cubeConfigLIZJ = GoodsDetailOptManager.LIZJ(fragmentActivity, c16p62, false);
            this.LJ = cubeConfigLIZJ;
            return cubeConfigLIZJ;
        }
        return cubeConfig2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0zu7, android.os.MessageQueue$IdleHandler] */
    @Override // X.InterfaceC20811916Pi
    public final void LJI(PreloadScene scene, final InterfaceC1918100zu9 context) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(context, "context");
        GoodsDetailBizContainerFragment goodsDetailBizContainerFragmentR0 = context.r0();
        goodsDetailBizContainerFragmentR0.getClass();
        FragmentActivity activity = goodsDetailBizContainerFragmentR0.getActivity();
        int i = C20813016Pt.LIZ[scene.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    GoodsDetailOptManager goodsDetailOptManager = this.LIZIZ;
                    String strOW = context.getInfo().OW();
                    C1918070zu6 c1918070zu6 = this.LIZ;
                    C16P6 c16p6 = c1918070zu6.LJII;
                    List<String> list = c1918070zu6.LIZLLL;
                    List<C965400b7X> list2 = c1918070zu6.LJI;
                    goodsDetailOptManager.getClass();
                    GoodsDetailOptManager.LJIIJ(activity, strOW, c16p6, list, list2);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            GoodsDetailOptManager goodsDetailOptManager2 = this.LIZIZ;
            GoodsDetailBizContainerFragment goodsDetailBizContainerFragmentR02 = context.r0();
            goodsDetailBizContainerFragmentR02.getClass();
            final String strOW2 = context.getInfo().OW();
            C1918070zu6 c1918070zu62 = this.LIZ;
            final C16P6 lynxLoadConfig = c1918070zu62.LJII;
            final List<String> list3 = c1918070zu62.LIZLLL;
            final List<C965400b7X> list4 = c1918070zu62.LJI;
            goodsDetailOptManager2.getClass();
            Intrinsics.checkNotNullParameter(lynxLoadConfig, "lynxLoadConfig");
            if (!GoodsDetailOptManager.LIZIZ()) {
                return;
            }
            View view = goodsDetailBizContainerFragmentR02.getView();
            FragmentActivity fragmentActivityRequireActivity = goodsDetailBizContainerFragmentR02.requireActivity();
            if (view == null || fragmentActivityRequireActivity == null || !GoodsDetailOptManager.LIZIZ()) {
                return;
            }
            String name = fragmentActivityRequireActivity.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (GoodsDetailOptManager.LJIIIIZZ(name)) {
                return;
            }
            final WeakReference weakReference = new WeakReference(fragmentActivityRequireActivity);
            final ?? r3 = new MessageQueue.IdleHandler() { // from class: X.0zu7
                @Override // android.os.MessageQueue.IdleHandler
                public final boolean queueIdle() {
                    Activity activity2 = weakReference.get();
                    if (activity2 == null) {
                        return false;
                    }
                    GoodsDetailOptManager goodsDetailOptManager3 = GoodsDetailOptManager.LIZ;
                    GoodsDetailOptManager.LJIIJ(activity2, strOW2, lynxLoadConfig, list3, list4);
                    return false;
                }
            };
            if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                Looper.myQueue().addIdleHandler(r3);
                return;
            } else {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0ISO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Looper.myQueue().addIdleHandler(r3);
                    }
                });
                return;
            }
        }
        if (!this.LIZ.LIZ) {
            return;
        }
        if ((activity instanceof LifecycleOwner) && TextUtils.equals(activity.getLifecycle().getClass().getName(), "androidx.lifecycle.LifecycleRegistry")) {
            int i2 = this.LIZ.LIZIZ;
            InterfaceC20812616Pp interfaceC20812616PpLLLZZIL = context.g1().LLLZZIL();
            CubeCreateThreadStrategy cubeCreateThreadStrategy = CubeCreateThreadStrategy.ON_UI_THREAD;
            LJIIIIZZ(context, i2, interfaceC20812616PpLLLZZIL);
            return;
        }
        ((Handler) this.LJII.getValue()).post(new Runnable() { // from class: X.0zu8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DefaultPreloadManagerProvider defaultPreloadManagerProvider = this.a;
                InterfaceC1918100zu9 interfaceC1918100zu9 = context;
                int i3 = defaultPreloadManagerProvider.LIZ.LIZJ;
                CubeCreateThreadStrategy cubeCreateThreadStrategy2 = CubeCreateThreadStrategy.ON_UI_THREAD;
                defaultPreloadManagerProvider.LJIIIIZZ(interfaceC1918100zu9, i3, interfaceC1918100zu9.g1().LLLZZIL());
            }
        });
    }

    @Override // X.InterfaceC20811916Pi
    public final void LIZLLL(Activity activity, String str, DetailEnterPage detailEnterPage) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (detailEnterPage == DetailEnterPage.POI && !this.LIZ.LJFF) {
            return;
        }
        GoodsDetailOptManager goodsDetailOptManager = GoodsDetailOptManager.LIZ;
        C1918070zu6 c1918070zu6 = this.LIZ;
        GoodsDetailOptManager.LJIIJ(activity, str, c1918070zu6.LJII, c1918070zu6.LIZLLL, c1918070zu6.LJI);
    }

    @Override // X.InterfaceC20811916Pi
    public final IPoiLynxKitDelegate LJFF(InterfaceC1918100zu9 context, CubeInternalSchemaModel cubeInternalSchemaModel, Function1<? super CubeConfig, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        GoodsDetailBizContainerFragment goodsDetailBizContainerFragmentR0 = context.r0();
        goodsDetailBizContainerFragmentR0.getClass();
        FragmentActivity activity = goodsDetailBizContainerFragmentR0.getActivity();
        if (activity == null) {
            return null;
        }
        String schema = cubeInternalSchemaModel.getSchema();
        boolean z = false;
        if (schema != null && StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "threadStrategy", false, 2, (Object) null)) {
            z = true;
        }
        return LJIIJ(context, cubeInternalSchemaModel, LJIIIZ(activity, z), function1);
    }

    @Override // X.InterfaceC20811916Pi
    public final IPoiLynxKitDelegate LJII(InterfaceC1918100zu9 context, CubeInternalSchemaModel cubeInternalSchemaModel, Function1<? super CubeConfig, Unit> function1) {
        CubeConfig cubeConfigLIZJ;
        Intrinsics.checkNotNullParameter(context, "context");
        GoodsDetailBizContainerFragment goodsDetailBizContainerFragmentR0 = context.r0();
        goodsDetailBizContainerFragmentR0.getClass();
        FragmentActivity activity = goodsDetailBizContainerFragmentR0.getActivity();
        if (activity == null) {
            return null;
        }
        String schema = cubeInternalSchemaModel.getSchema();
        if (schema != null && StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "threadStrategy", false, 2, (Object) null)) {
            GoodsDetailOptManager goodsDetailOptManager = this.LIZIZ;
            C16P6 c16p6 = this.LIZ.LJII;
            goodsDetailOptManager.getClass();
            cubeConfigLIZJ = GoodsDetailOptManager.LJFF(activity, c16p6, true);
        } else {
            GoodsDetailOptManager goodsDetailOptManager2 = this.LIZIZ;
            C16P6 c16p62 = this.LIZ.LJII;
            goodsDetailOptManager2.getClass();
            cubeConfigLIZJ = GoodsDetailOptManager.LIZJ(activity, c16p62, true);
        }
        return LJIIJ(context, cubeInternalSchemaModel, cubeConfigLIZJ, function1);
    }

    public final void LJIIIIZZ(InterfaceC1918100zu9 interfaceC1918100zu9, int i, InterfaceC20812616Pp interfaceC20812616Pp) {
        GoodsDetailBizContainerFragment goodsDetailBizContainerFragmentR0 = interfaceC1918100zu9.r0();
        goodsDetailBizContainerFragmentR0.getClass();
        FragmentActivity activity = goodsDetailBizContainerFragmentR0.getActivity();
        if (activity == null) {
            return;
        }
        GoodsDetailOptManager goodsDetailOptManager = GoodsDetailOptManager.LIZ;
        CubeConfig cubeConfigLJIIIZ = LJIIIZ(activity, false);
        String strOW = interfaceC1918100zu9.getInfo().OW();
        C1918070zu6 c1918070zu6 = this.LIZ;
        GoodsDetailOptManager.LJIIIZ(i, cubeConfigLJIIIZ, strOW, c1918070zu6.LIZLLL, c1918070zu6.LJI, new ALambdaS29S0401000_37(this, interfaceC20812616Pp, i, activity, LoadType.OLD_PRELOAD_WITH_DATA, 1), new ALambdaS29S0401000_37(this, interfaceC20812616Pp, i, activity, LoadType.NEW_PRELOAD_WITH_DATA, 1));
    }

    public final IPoiLynxKitDelegate LJIIJ(InterfaceC1918100zu9 interfaceC1918100zu9, CubeInternalSchemaModel cubeInternalSchemaModel, CubeConfig oldConfig, Function1<? super CubeConfig, Unit> function1) throws JSONException {
        this.LIZIZ.getClass();
        if (GoodsDetailOptManager.LJII()) {
            C1GFB c1gfb = C1GFB.LIZ;
            String schema = cubeInternalSchemaModel.getSchema();
            c1gfb.getClass();
            Intrinsics.checkNotNullParameter(oldConfig, "oldConfig");
            oldConfig = C1GFB.LJIIJJI(C1GFB.LJIIL(schema), oldConfig);
        }
        C1918060zu5.LIZIZ(oldConfig, new ALambdaS510S0200000_37(interfaceC1918100zu9, cubeInternalSchemaModel, 94));
        if (function1 != null) {
            function1.invoke(oldConfig);
        }
        return Cube.LIZLLL(oldConfig, cubeInternalSchemaModel, System.currentTimeMillis());
    }
}
