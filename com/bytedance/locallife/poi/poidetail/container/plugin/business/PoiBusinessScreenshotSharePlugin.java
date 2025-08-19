package com.bytedance.locallife.poi.poidetail.container.plugin.business;

import X.C1095550eVS;
import X.C165E;
import X.C165G;
import X.C1906380zbF;
import X.C1908940zfN;
import X.C207461160a;
import X.HandlerC207626166j;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.biz.screenshot.ScreenShotHelper;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.bytedance.locallife.poi.poidetail.screenshot.PoiScreenshotShareManager;
import com.bytedance.locallife.poi.poidetail.screenshot.model.PoiScreenshotMode;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.screenshot.PoiScreenshotType;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiBusinessScreenshotSharePlugin extends PoiDetailBizContainerPlugin {
    public PoiScreenshotShareManager d;
    public final C165G e = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: X.165G
        @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
        public final void onWindowFocusChanged(boolean z) {
            PoiScreenshotShareManager poiScreenshotShareManager = this.a.d;
            if (poiScreenshotShareManager != null) {
                poiScreenshotShareManager.f = z;
            }
        }
    };

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILJJIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        PoiScreenshotShareManager poiScreenshotShareManager = this.d;
        if (poiScreenshotShareManager != null) {
            poiScreenshotShareManager.e = false;
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        PoiScreenshotShareManager poiScreenshotShareManager = this.d;
        if (poiScreenshotShareManager != null) {
            poiScreenshotShareManager.e = true;
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIJ(C1906380zbF lifeData) {
        View view;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        DitoFragment ditoFragmentLJFF = LJFF();
        if (ditoFragmentLJFF != null && (view = ditoFragmentLJFF.getView()) != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnWindowFocusChangeListener(this.e);
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        View view;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        PoiScreenshotShareManager poiScreenshotShareManager = this.d;
        if (poiScreenshotShareManager != null) {
            poiScreenshotShareManager.a.LJFF = null;
            String[] strArr = ScreenShotHelper.LIZ;
            ScreenShotHelper.LJ((C165E) poiScreenshotShareManager.i.getValue());
            ArrayList arrayList = (ArrayList) C1095550eVS.LIZ;
            if (!arrayList.isEmpty()) {
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    ArrayList arrayList2 = (ArrayList) C1095550eVS.LIZ;
                    if (Intrinsics.areEqual(((Pair) arrayList2.get(size)).getSecond(), poiScreenshotShareManager)) {
                        arrayList2.remove(size);
                    }
                }
            }
            HandlerC207626166j handlerC207626166j = poiScreenshotShareManager.h;
            if (handlerC207626166j != null) {
                QmiHandler.removeCallbacksAndMessages2(handlerC207626166j, null);
            }
            poiScreenshotShareManager.g.quitSafely();
            poiScreenshotShareManager.j.LIZ(poiScreenshotShareManager);
        }
        DitoFragment ditoFragmentLJFF = LJFF();
        if (ditoFragmentLJFF != null && (view = ditoFragmentLJFF.getView()) != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnWindowFocusChangeListener(this.e);
        }
    }

    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin
    public final void LJJI(C1908940zfN data) {
        FragmentActivity activity;
        PoiScreenshotMode poiScreenshotMode;
        String str;
        RecyclerView recyclerView;
        boolean zBooleanValue;
        Boolean bool;
        Intrinsics.checkNotNullParameter(data, "data");
        DitoFragment ditoFragmentLJFF = LJFF();
        if (ditoFragmentLJFF != null && (activity = ditoFragmentLJFF.getActivity()) != null) {
            if (LJI().s.LIZ == 0) {
                poiScreenshotMode = PoiScreenshotMode.FULL_SCREEN;
            } else {
                poiScreenshotMode = PoiScreenshotMode.HALF_SCREEN;
            }
            WeakReference weakReference = new WeakReference(activity);
            PoiBundle poiBundleLJIJJLI = LJIJJLI();
            PoiDetail poiDetailLJIL = LJIL();
            Object obj = LJI().A.get("poi_detail_str");
            View view = null;
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            C207461160a c207461160a = new C207461160a(weakReference, poiBundleLJIJJLI, poiDetailLJIL, str);
            DitoFragment ditoFragmentLJFF2 = LJFF();
            if (ditoFragmentLJFF2 != null) {
                recyclerView = ditoFragmentLJFF2.l;
            } else {
                recyclerView = null;
            }
            c207461160a.LJFF = new WeakReference<>(recyclerView);
            DitoFragment ditoFragmentLJFF3 = LJFF();
            if (ditoFragmentLJFF3 != null) {
                view = ditoFragmentLJFF3.getView();
            }
            c207461160a.LJI = new WeakReference<>(view);
            PoiBundle poiBundleLJIJJLI2 = LJIJJLI();
            if (poiBundleLJIJJLI2 != null && (bool = poiBundleLJIJJLI2.isCollected) != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            c207461160a.LJ = zBooleanValue;
            PoiScreenshotShareManager poiScreenshotShareManager = new PoiScreenshotShareManager(c207461160a, PoiScreenshotType.POI, poiScreenshotMode);
            this.d = poiScreenshotShareManager;
            ThreadMethodProxy.start(poiScreenshotShareManager.g);
            String[] strArr = ScreenShotHelper.LIZ;
            ScreenShotHelper.LIZ((C165E) poiScreenshotShareManager.i.getValue());
            PoiScreenshotType type = poiScreenshotShareManager.b;
            Intrinsics.checkNotNullParameter(type, "type");
            ((ArrayList) C1095550eVS.LIZ).add(new Pair(type, poiScreenshotShareManager));
            poiScreenshotShareManager.j.LIZIZ(poiScreenshotShareManager);
        }
    }
}
