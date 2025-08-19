package com.bytedance.locallife.pdp.container.view;

import X.C0XNL;
import X.C1907990zdq;
import X.C20807116Nm;
import X.InterfaceC1916930zsG;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.cube.ExtFunctionKt;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import defpackage.v2;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class GoodsDetailNewBaseLynxView extends AbsDitoBaseLynxView<C20807116Nm> {
    public IPoiLynxKitDelegate H0;
    public final CopyOnWriteArrayList<InterfaceC1916930zsG<?>> W;

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final boolean LJJJZ(View view) {
        return false;
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final boolean LJJL(View view) {
        return false;
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final boolean LJJLI(C1907990zdq message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return false;
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final IPoiLynxKitDelegate LJJJLL() {
        return this.H0;
    }

    public final IPoiLynxKitDelegate getDelegate() {
        return this.H0;
    }

    public final CopyOnWriteArrayList<InterfaceC1916930zsG<?>> getGoodsLynxViewListener() {
        return this.W;
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public String getContainerID() {
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.H0;
        if (iPoiLynxKitDelegate != null) {
            return iPoiLynxKitDelegate.getContainerID();
        }
        return null;
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public View getRealView() {
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.H0;
        if (iPoiLynxKitDelegate != null) {
            return iPoiLynxKitDelegate.realView();
        }
        return null;
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIJ() {
        super.LJJIJ();
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.H0;
        if (iPoiLynxKitDelegate != null) {
            iPoiLynxKitDelegate.sendEvent("poi_d_event_component_complete_show", new JSONObject());
        }
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final void LJJLIIIIJ() {
        super.LJJLIIIIJ();
        Iterator<InterfaceC1916930zsG<?>> it = this.W.iterator();
        while (it.hasNext()) {
            it.next().onAppEnterBackground();
        }
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final void LJJLIIIJLLLLLLLZ() {
        super.LJJLIIIJLLLLLLLZ();
        Iterator<InterfaceC1916930zsG<?>> it = this.W.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final void LJJLIIJ() {
        super.LJJLIIJ();
        Iterator<InterfaceC1916930zsG<?>> it = this.W.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL();
        }
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView
    public void onDestroy() {
        super.onDestroy();
        Iterator<InterfaceC1916930zsG<?>> it = this.W.iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
        this.W.clear();
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView
    public void onResume() {
        super.onResume();
        Iterator<InterfaceC1916930zsG<?>> it = this.W.iterator();
        while (it.hasNext()) {
            it.next().onResume();
        }
    }

    public final void setDelegate(IPoiLynxKitDelegate iPoiLynxKitDelegate) {
        this.H0 = iPoiLynxKitDelegate;
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final LynxBaseUI LJJJJJ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.H0;
        if (iPoiLynxKitDelegate != null) {
            return iPoiLynxKitDelegate.findLynxUIById(id);
        }
        return null;
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final View LJJJJL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.H0;
        if (iPoiLynxKitDelegate != null) {
            return iPoiLynxKitDelegate.findViewByIdSelector(id);
        }
        return null;
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final void LJJJLIIL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.H0;
        if (iPoiLynxKitDelegate != null) {
            iPoiLynxKitDelegate.layoutLynxUI(id);
        }
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final void LJJJLZIJ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.H0;
        if (iPoiLynxKitDelegate != null) {
            iPoiLynxKitDelegate.measureLynxUI(id);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoodsDetailNewBaseLynxView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.W = new CopyOnWriteArrayList<>();
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.pd.con.v.GoodsDetailNewBaseLynxView", "com_bytedance_locallife_pdp_container_view_GoodsDetailNewBaseLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final void LJJJJZ(String id, MotionEvent ev) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(ev, "ev");
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.H0;
        if (iPoiLynxKitDelegate != null) {
            iPoiLynxKitDelegate.hitTest(id, ev);
        }
    }

    @Override // X.InterfaceC1912960zlr
    public final void ah(String eventName, Map<String, ? extends Object> map) {
        JSONObject jSONObjectLIZLLL;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.H0;
        if (iPoiLynxKitDelegate != null) {
            if (map != null) {
                jSONObjectLIZLLL = ExtFunctionKt.LIZLLL(map);
            } else {
                jSONObjectLIZLLL = null;
            }
            iPoiLynxKitDelegate.sendEvent(eventName, jSONObjectLIZLLL);
        }
    }
}
