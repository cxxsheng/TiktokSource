package com.bytedance.locallife.pdp.container.impl;

import X.C1276160jCl;
import X.C16P5;
import X.C1915410zpo;
import X.C1916880zsB;
import X.C1GFA;
import X.C20812816Pr;
import X.C965390b7W;
import X.InterfaceC1916910zsE;
import X.InterfaceC20811816Ph;
import X.InterfaceC20812516Po;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.locallife.cube.Cube;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.locallife.cube.api.config.LoadType;
import com.bytedance.locallife.cube.api.i.ICubeGlobalListener;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.locallife.pdp.container.GoodsDetailBizContainerFragment;
import com.bytedance.locallife.pdp.container.api.PreloadScene;
import com.bytedance.locallife.pdp.container.impl.DefaultPreloadManagerProvider;
import com.bytedance.locallife.pdp.opt.GoodsDetailOptManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.poi.bean.DetailEnterPage;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS29S0401000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public final class DefaultPreloadManagerProvider implements InterfaceC20811816Ph {
    public final C1916880zsB LIZ;
    public final GoodsDetailOptManager LIZIZ;
    public final List<String> LIZJ;
    public final List<String> LIZLLL;
    public CubeConfig LJ;
    public CubeConfig LJFF;
    public final C1276160jCl<CubeConfig> LJI;
    public final Lazy LJII;

    @Override // X.InterfaceC20811816Ph
    public final List<String> LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC20811816Ph
    public final C16P5 LIZIZ() {
        return this.LIZ.LJII;
    }

    @Override // X.InterfaceC20811816Ph
    public final void LIZ() {
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LJII.getValue(), null);
        CubeConfig cubeConfig = this.LJ;
        if (cubeConfig != null) {
            C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
            Cube.LJIIJ(cubeConfig);
        }
        CubeConfig cubeConfig2 = this.LJFF;
        if (cubeConfig2 != null) {
            C1276160jCl<ICubeGlobalListener> c1276160jCl2 = Cube.LIZ;
            Cube.LJIIJ(cubeConfig2);
        }
        this.LIZIZ.getClass();
        if (GoodsDetailOptManager.LJI()) {
            Iterator<CubeConfig> it = this.LJI.iterator();
            while (it.hasNext()) {
                CubeConfig it2 = it.next();
                C1276160jCl<ICubeGlobalListener> c1276160jCl3 = Cube.LIZ;
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                Cube.LJIIJ(it2);
            }
        }
    }

    @Override // X.InterfaceC20811816Ph
    public final void LJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        GoodsDetailOptManager goodsDetailOptManager = GoodsDetailOptManager.LIZ;
        synchronized (GoodsDetailOptManager.LIZLLL()) {
            GoodsDetailOptManager.LIZLLL().remove(activity.toString());
        }
    }

    @Override // X.InterfaceC20811816Ph
    public final boolean LJJIJIIJI(String str) {
        List<String> list = this.LIZJ;
        if (list != null) {
            C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
            if (list.contains(Cube.LJFF(str))) {
                return true;
            }
        }
        List<String> list2 = this.LIZLLL;
        if (list2 != null) {
            C1276160jCl<ICubeGlobalListener> c1276160jCl2 = Cube.LIZ;
            if (list2.contains(Cube.LJFF(str))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public DefaultPreloadManagerProvider(C1916880zsB config) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = GoodsDetailOptManager.LIZ;
        List<String> list = config.LIZLLL;
        ArrayList arrayList2 = null;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (String str : list) {
                C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
                String strLJFF = Cube.LJFF(str);
                if (strLJFF != null) {
                    Cube.LJIIIZ(strLJFF);
                } else {
                    strLJFF = null;
                }
                arrayList.add(strLJFF);
            }
        } else {
            arrayList = null;
        }
        this.LIZJ = arrayList;
        List<C965390b7W> list2 = this.LIZ.LJI;
        if (list2 != null) {
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (C965390b7W c965390b7W : list2) {
                C1276160jCl<ICubeGlobalListener> c1276160jCl2 = Cube.LIZ;
                String strLJFF2 = Cube.LJFF(c965390b7W.LIZ);
                if (strLJFF2 != null) {
                    Cube.LJIIIZ(strLJFF2);
                } else {
                    strLJFF2 = null;
                }
                arrayList3.add(strLJFF2);
            }
            arrayList2 = arrayList3;
        }
        this.LIZLLL = arrayList2;
        this.LJI = new C1276160jCl<>();
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(129));
    }

    @Override // X.InterfaceC20811816Ph
    public final void LJJIZ(String str, Map<String, ? extends Object> rawDataWrapper) {
        Intrinsics.checkNotNullParameter(rawDataWrapper, "rawDataWrapper");
        if (this.LIZ.LJ) {
            GoodsDetailOptManager goodsDetailOptManager = GoodsDetailOptManager.LIZ;
            Cube.LIZ(str, rawDataWrapper, 0, 20);
        }
    }

    public final CubeConfig LJIIIZ(FragmentActivity fragmentActivity, boolean z) {
        if (z) {
            CubeConfig cubeConfig = this.LJFF;
            if (cubeConfig == null) {
                GoodsDetailOptManager goodsDetailOptManager = this.LIZIZ;
                C16P5 c16p5 = this.LIZ.LJII;
                GoodsDetailOptManager goodsDetailOptManager2 = GoodsDetailOptManager.LIZ;
                goodsDetailOptManager.getClass();
                CubeConfig cubeConfigLJ = GoodsDetailOptManager.LJ(fragmentActivity, c16p5, false);
                this.LJFF = cubeConfigLJ;
                return cubeConfigLJ;
            }
            return cubeConfig;
        }
        CubeConfig cubeConfig2 = this.LJ;
        if (cubeConfig2 == null) {
            GoodsDetailOptManager goodsDetailOptManager3 = this.LIZIZ;
            C16P5 c16p52 = this.LIZ.LJII;
            GoodsDetailOptManager goodsDetailOptManager4 = GoodsDetailOptManager.LIZ;
            goodsDetailOptManager3.getClass();
            CubeConfig cubeConfigLIZIZ = GoodsDetailOptManager.LIZIZ(fragmentActivity, c16p52, false);
            this.LJ = cubeConfigLIZIZ;
            return cubeConfigLIZIZ;
        }
        return cubeConfig2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0zsC, android.os.MessageQueue$IdleHandler] */
    @Override // X.InterfaceC20811816Ph
    public final void LJI(PreloadScene scene, final InterfaceC1916910zsE context) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(context, "context");
        GoodsDetailBizContainerFragment goodsDetailBizContainerFragmentR0 = context.r0();
        goodsDetailBizContainerFragmentR0.getClass();
        FragmentActivity activity = goodsDetailBizContainerFragmentR0.getActivity();
        int i = C20812816Pr.LIZ[scene.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    GoodsDetailOptManager goodsDetailOptManager = this.LIZIZ;
                    String strRW = context.getInfo().RW();
                    C1916880zsB c1916880zsB = this.LIZ;
                    C16P5 c16p5 = c1916880zsB.LJII;
                    List<String> list = c1916880zsB.LIZLLL;
                    List<C965390b7W> list2 = c1916880zsB.LJI;
                    goodsDetailOptManager.getClass();
                    GoodsDetailOptManager.LJIIIZ(activity, strRW, c16p5, list, list2);
                    return;
                }
                return;
            }
            GoodsDetailOptManager goodsDetailOptManager2 = this.LIZIZ;
            GoodsDetailBizContainerFragment goodsDetailBizContainerFragmentR02 = context.r0();
            goodsDetailBizContainerFragmentR02.getClass();
            final String strRW2 = context.getInfo().RW();
            C1916880zsB c1916880zsB2 = this.LIZ;
            final C16P5 lynxLoadConfig = c1916880zsB2.LJII;
            final List<String> list3 = c1916880zsB2.LIZLLL;
            final List<C965390b7W> list4 = c1916880zsB2.LJI;
            goodsDetailOptManager2.getClass();
            Intrinsics.checkNotNullParameter(lynxLoadConfig, "lynxLoadConfig");
            View view = goodsDetailBizContainerFragmentR02.getView();
            FragmentActivity fragmentActivityRequireActivity = goodsDetailBizContainerFragmentR02.requireActivity();
            if (view == null || fragmentActivityRequireActivity == null) {
                return;
            }
            String name = fragmentActivityRequireActivity.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "activity::class.java.name");
            if (GoodsDetailOptManager.LJII(name)) {
                return;
            }
            final WeakReference weakReference = new WeakReference(fragmentActivityRequireActivity);
            final ?? r3 = new MessageQueue.IdleHandler() { // from class: X.0zsC
                @Override // android.os.MessageQueue.IdleHandler
                public final boolean queueIdle() {
                    Activity activity2 = weakReference.get();
                    if (activity2 == null) {
                        return false;
                    }
                    GoodsDetailOptManager goodsDetailOptManager3 = GoodsDetailOptManager.LIZ;
                    GoodsDetailOptManager.LJIIIZ(activity2, strRW2, lynxLoadConfig, list3, list4);
                    return false;
                }
            };
            if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                Looper.myQueue().addIdleHandler(r3);
                return;
            } else {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0ISN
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
            LJIIIIZZ(context, this.LIZ.LIZIZ, context.g1().LLLZZIL());
        } else {
            ((Handler) this.LJII.getValue()).post(new Runnable() { // from class: X.0zsD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DefaultPreloadManagerProvider defaultPreloadManagerProvider = this.a;
                    InterfaceC1916910zsE interfaceC1916910zsE = context;
                    defaultPreloadManagerProvider.LJIIIIZZ(interfaceC1916910zsE, defaultPreloadManagerProvider.LIZ.LIZJ, interfaceC1916910zsE.g1().LLLZZIL());
                }
            });
        }
    }

    @Override // X.InterfaceC20811816Ph
    public final void LIZLLL(Activity activity, String str, DetailEnterPage detailEnterPage) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (detailEnterPage == DetailEnterPage.POI && !this.LIZ.LJFF) {
            return;
        }
        GoodsDetailOptManager goodsDetailOptManager = GoodsDetailOptManager.LIZ;
        C1916880zsB c1916880zsB = this.LIZ;
        GoodsDetailOptManager.LJIIIZ(activity, str, c1916880zsB.LJII, c1916880zsB.LIZLLL, c1916880zsB.LJI);
    }

    @Override // X.InterfaceC20811816Ph
    public final IPoiLynxKitDelegate LJFF(InterfaceC1916910zsE context, CubeInternalSchemaModel cubeInternalSchemaModel, Function1<? super CubeConfig, Unit> function1) {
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
        return LJIIJ(cubeInternalSchemaModel, LJIIIZ(activity, z), function1);
    }

    public final IPoiLynxKitDelegate LJIIJ(CubeInternalSchemaModel cubeInternalSchemaModel, CubeConfig oldConfig, Function1 function1) throws JSONException {
        this.LIZIZ.getClass();
        if (GoodsDetailOptManager.LJI()) {
            C1GFA c1gfa = C1GFA.LIZ;
            String schema = cubeInternalSchemaModel.getSchema();
            c1gfa.getClass();
            Intrinsics.checkNotNullParameter(oldConfig, "oldConfig");
            oldConfig = C1GFA.LJIIJJI(C1GFA.LJIIL(schema), oldConfig);
        }
        C1915410zpo.LIZIZ(oldConfig, new ALambdaS921S0100000_37(cubeInternalSchemaModel, 260));
        if (function1 != null) {
            function1.invoke(oldConfig);
        }
        return Cube.LIZLLL(oldConfig, cubeInternalSchemaModel, System.currentTimeMillis());
    }

    @Override // X.InterfaceC20811816Ph
    public final IPoiLynxKitDelegate LJII(InterfaceC1916910zsE context, CubeInternalSchemaModel cubeInternalSchemaModel, Function1<? super CubeConfig, Unit> function1) {
        CubeConfig cubeConfigLIZIZ;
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
            C16P5 c16p5 = this.LIZ.LJII;
            goodsDetailOptManager.getClass();
            cubeConfigLIZIZ = GoodsDetailOptManager.LJ(activity, c16p5, true);
        } else {
            GoodsDetailOptManager goodsDetailOptManager2 = this.LIZIZ;
            C16P5 c16p52 = this.LIZ.LJII;
            goodsDetailOptManager2.getClass();
            cubeConfigLIZIZ = GoodsDetailOptManager.LIZIZ(activity, c16p52, true);
        }
        return LJIIJ(cubeInternalSchemaModel, cubeConfigLIZIZ, function1);
    }

    public final void LJIIIIZZ(InterfaceC1916910zsE interfaceC1916910zsE, int i, InterfaceC20812516Po interfaceC20812516Po) {
        GoodsDetailBizContainerFragment goodsDetailBizContainerFragmentR0 = interfaceC1916910zsE.r0();
        goodsDetailBizContainerFragmentR0.getClass();
        FragmentActivity activity = goodsDetailBizContainerFragmentR0.getActivity();
        if (activity == null) {
            return;
        }
        GoodsDetailOptManager goodsDetailOptManager = GoodsDetailOptManager.LIZ;
        CubeConfig cubeConfigLJIIIZ = LJIIIZ(activity, false);
        String strRW = interfaceC1916910zsE.getInfo().RW();
        C1916880zsB c1916880zsB = this.LIZ;
        GoodsDetailOptManager.LJIIIIZZ(i, cubeConfigLJIIIZ, strRW, c1916880zsB.LIZLLL, c1916880zsB.LJI, new ALambdaS29S0401000_37(this, interfaceC20812516Po, i, activity, LoadType.OLD_PRELOAD_WITH_DATA, 0), new ALambdaS29S0401000_37(this, interfaceC20812516Po, i, activity, LoadType.NEW_PRELOAD_WITH_DATA, 0));
    }
}
