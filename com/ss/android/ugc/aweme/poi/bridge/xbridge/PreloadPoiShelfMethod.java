package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import X.C13IS;
import X.C13IU;
import X.C13IW;
import X.C13IX;
import X.C13IY;
import X.C13IZ;
import X.C404970FnY;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.pitaya.PoiPTYManager;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.PitayaPoiShelfViewModel;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.PreloadPoiShelfMethod;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.PreloadPoiShelfMethod$ptyResultCallBack$1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class PreloadPoiShelfMethod extends C13IX {
    public static final /* synthetic */ int e = 0;
    public final PreloadPoiShelfMethod$ptyResultCallBack$1 d = new PreloadPoiShelfMethod$ptyResultCallBack$1(this);

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final boolean canRunInBackground() {
        return true;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        C404970FnY c404970FnY;
        List<String> listLIZ;
        C13IW params = (C13IW) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle: params = ");
        sb.append(params.toJSON());
        C13IS.LIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = new StringBuilder("handle: params = ");
        List<C13IY> spuList = params.getSpuList();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(spuList, 10));
        Iterator<T> it = spuList.iterator();
        while (it.hasNext()) {
            arrayList.add(((C13IY) it.next()).getSpuID());
        }
        sb2.append(arrayList);
        C13IS.LIZ(sb2.toString());
        C404970FnY c404970FnY2 = C13IZ.LIZ;
        if (c404970FnY2 != null && c404970FnY2.LIZIZ()) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            Fragment fragmentFindFragmentByTag = null;
            if (currentActivity != null && (currentActivity instanceof FragmentActivity)) {
                FragmentActivity fragmentActivity = (FragmentActivity) currentActivity;
                fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("DITO_POI_DETAIL");
                if (fragmentFindFragmentByTag == null) {
                    fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("poi");
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("handle: ");
            sb3.append(fragmentFindFragmentByTag);
            C13IS.LIZ(StringBuilderCache.release(sb3));
            if (fragmentFindFragmentByTag != null) {
                final PitayaPoiShelfViewModel pitayaPoiShelfViewModel = (PitayaPoiShelfViewModel) new ViewModelProvider(fragmentFindFragmentByTag).get(PitayaPoiShelfViewModel.class);
                pitayaPoiShelfViewModel.getClass();
                Set<C13IU> set = pitayaPoiShelfViewModel.c;
                List<C13IY> spuList2 = params.getSpuList();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : spuList2) {
                    C404970FnY c404970FnY3 = C13IZ.LIZ;
                    String bizCode = ((C13IY) obj).getBizCode();
                    if (bizCode != null && (c404970FnY = C13IZ.LIZ) != null && (listLIZ = c404970FnY.LIZ()) != null) {
                        Iterator<T> it2 = listLIZ.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                Object next = it2.next();
                                if (Intrinsics.areEqual(next, bizCode)) {
                                    if (next != null) {
                                        arrayList2.add(obj);
                                    }
                                }
                            }
                        }
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    C13IY c13iy = (C13IY) it3.next();
                    arrayList3.add(new C13IU(params.getPoiID(), c13iy.getSchema(), c13iy.getSpuID(), c13iy.getBizCode(), params.getContainerID(), params.getPoiEnterID(), params.getLogParams()));
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    Object next2 = it4.next();
                    if (!pitayaPoiShelfViewModel.c.contains(next2)) {
                        arrayList4.add(next2);
                    }
                }
                set.addAll(arrayList4);
                if (!pitayaPoiShelfViewModel.a) {
                    pitayaPoiShelfViewModel.a = true;
                    fragmentFindFragmentByTag.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.13IR
                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            if (event == Lifecycle.Event.ON_CREATE) {
                                onCreate();
                            } else if (event == Lifecycle.Event.ON_STOP) {
                                onStop();
                            } else if (event == Lifecycle.Event.ON_DESTROY) {
                                onDestroy();
                            }
                        }

                        @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
                        public final void onStop() {
                        }

                        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                        public final void onDestroy() {
                            int i = PreloadPoiShelfMethod.e;
                            PoiPTYManager.LIZIZ("poi_shelf_preload_galileo");
                        }

                        @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
                        public final void onCreate() {
                            PitayaPoiShelfViewModel pitayaPoiShelfViewModel2 = pitayaPoiShelfViewModel;
                            if (pitayaPoiShelfViewModel2.b) {
                                int i = PreloadPoiShelfMethod.e;
                                return;
                            }
                            pitayaPoiShelfViewModel2.b = true;
                            int i2 = PreloadPoiShelfMethod.e;
                            PreloadPoiShelfMethod$ptyResultCallBack$1 preloadPoiShelfMethod$ptyResultCallBack$1 = this.d;
                            preloadPoiShelfMethod$ptyResultCallBack$1.setPitayaVM(pitayaPoiShelfViewModel);
                            PoiPTYManager.LIZ("poi_shelf_preload_galileo", preloadPoiShelfMethod$ptyResultCallBack$1);
                        }
                    });
                }
            }
        }
    }
}
