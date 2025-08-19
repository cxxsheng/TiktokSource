package com.ss.android.mannor_core.manager;

import X.C14T8;
import X.C191Z;
import X.C21502918ym;
import X.C21503618yt;
import X.C21504918z6;
import X.C21505818zF;
import X.C21505918zG;
import X.C21506318zK;
import X.C21506718zO;
import X.C21507818zZ;
import X.C21508518zg;
import X.InterfaceC21506818zP;
import X.InterfaceC215114190j;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.bytedance.scene.Scene;
import com.ss.android.mannor_data.model.AdData;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS95S1000000_44;
import kotlin.jvm.internal.ALambdaS981S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class MannorManager implements InterfaceC215114190j {
    public C21505918zG LIZ;
    public final C21508518zg LIZIZ = new Object() { // from class: X.18zg
    };
    public final C21506718zO LIZJ = new C21506718zO();
    public final C21505818zF LIZLLL = new C21505818zF();
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 87));
    public final HashMap<String, Object> LJFF = new HashMap<>();
    public final C14T8 LJI = new ByteXGenericLifecycleObserver() { // from class: X.14T8
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws JSONException {
            if (event == Lifecycle.Event.ON_DESTROY) {
                onDestroy();
            } else if (event == Lifecycle.Event.ON_RESUME) {
                onResume();
            } else if (event == Lifecycle.Event.ON_PAUSE) {
                onPause();
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        public final void onDestroy() throws JSONException {
            this.a.release();
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
        public final void onPause() {
            this.a.LJ("mannor.onAppEnterBackground", null);
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
        public final void onResume() {
            this.a.LJ("mannor.onAppEnterForeground", null);
        }
    };

    @Override // X.InterfaceC215114190j
    public final void LIZ() throws JSONException {
        render();
    }

    @Override // X.InterfaceC215114190j
    public final void LIZJ() throws JSONException {
        LJI();
    }

    @Override // X.InterfaceC215114190j
    public final void onUnBind() throws JSONException {
        release();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0813  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0819  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x081b A[Catch: all -> 0x082e, TRY_LEAVE, TryCatch #6 {all -> 0x082e, blocks: (B:262:0x0815, B:265:0x081b), top: B:316:0x0815 }] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0845 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0854  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0862  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x08b0  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x08bd  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x08de  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x08fe  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0901  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x094e  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0715 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0535 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0717 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:372:0x04da A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.18zg] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.14T8] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MannorManager(X.C21505918zG r40) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.mannor_core.manager.MannorManager.<init>(X.18zG):void");
    }

    @Override // X.InterfaceC215114190j
    public final ILokiBus LJFF() {
        return this.LIZLLL.LJIIL;
    }

    @Override // X.InterfaceC215114190j
    public final C21502918ym Yd() {
        return LIZIZ();
    }

    @Override // X.InterfaceC215114190j
    public final List<InterfaceC21506818zP> getComponents() {
        return this.LIZJ.LIZIZ;
    }

    public final C21502918ym LIZIZ() {
        return (C21502918ym) this.LJ.getValue();
    }

    @Override // X.InterfaceC215114190j
    public final void Wd() {
        C21506718zO c21506718zO = this.LIZJ;
        c21506718zO.getClass();
        CollectionsKt__MutableCollectionsKt.removeAll((List) c21506718zO.LIZIZ, (Function1) new ALambdaS95S1000000_44("3457", 1));
    }

    @Override // X.InterfaceC215114190j
    public final void be() {
        ILokiBus iLokiBus = this.LIZLLL.LJIIL;
        if (iLokiBus != null) {
            iLokiBus.LIZIZ(new C21507818zZ("viewDisAppeared", null, null, null));
        }
    }

    @Override // X.InterfaceC215114190j
    public final void onVisible() {
        ILokiBus iLokiBus = this.LIZLLL.LJIIL;
        if (iLokiBus != null) {
            iLokiBus.LIZIZ(new C21507818zZ("viewAppeared", null, null, null));
        }
    }

    @Override // X.InterfaceC215114190j
    public final void Xd() {
        Iterator it = ((ArrayList) this.LIZJ.LIZIZ).iterator();
        while (it.hasNext()) {
            InterfaceC21506818zP interfaceC21506818zP = (InterfaceC21506818zP) it.next();
            interfaceC21506818zP.LJ(new ALambdaS981S0100000_44(interfaceC21506818zP, 9));
        }
    }

    @Override // X.InterfaceC215114190j
    public final void LJI() throws JSONException {
        C191Z c191z;
        InterfaceC215114190j interfaceC215114190j;
        AdData adData;
        String str;
        C21506718zO c21506718zO = this.LIZJ;
        Iterator it = ((ArrayList) c21506718zO.LIZIZ).iterator();
        while (true) {
            String str2 = null;
            if (!it.hasNext()) {
                break;
            }
            InterfaceC21506818zP interfaceC21506818zP = (InterfaceC21506818zP) it.next();
            interfaceC21506818zP.destroy();
            C21505818zF c21505818zF = c21506718zO.LIZ;
            if (c21505818zF == null) {
                adData = null;
            } else {
                adData = c21505818zF.LIZIZ;
                str2 = c21505818zF.LJ;
            }
            JSONObject jSONObjectLIZJ = C21504918z6.LIZJ(adData, str2);
            C21505818zF c21505818zF2 = c21506718zO.LIZ;
            if (c21505818zF2 == null || (str = c21505818zF2.LJIILJJIL) == null) {
                str = "";
            }
            jSONObjectLIZJ.put(Scene.SCENE_SERVICE, str);
            C21504918z6.LIZLLL("Mannor_SDK_Mannor_Manager", C21504918z6.LIZ("MannorComponentManager", "destroy", jSONObjectLIZJ));
            interfaceC21506818zP.setShow(false);
        }
        for (Map.Entry<String, Object> entry : this.LJFF.entrySet()) {
            Object value = entry.getValue();
            if ((value instanceof InterfaceC215114190j) && (interfaceC215114190j = (InterfaceC215114190j) value) != null) {
                interfaceC215114190j.LJI();
            }
            Object value2 = entry.getValue();
            if ((value2 instanceof C191Z) && (c191z = (C191Z) value2) != null) {
                c191z.LJI();
            }
        }
        this.LJFF.clear();
    }

    @Override // X.InterfaceC215114190j
    public final void release() throws JSONException {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        C191Z c191z;
        InterfaceC215114190j interfaceC215114190j;
        C21505818zF c21505818zF = this.LIZLLL;
        if (!c21505818zF.LJJ) {
            C21503618yt.LIZ(c21505818zF, "mannor_component_manager_destroy", null);
            C21503618yt.LIZIZ(this.LIZLLL, "mannor_component_manager_destroy", null);
        }
        for (Map.Entry<String, Object> entry : this.LJFF.entrySet()) {
            Object value = entry.getValue();
            if ((value instanceof InterfaceC215114190j) && (interfaceC215114190j = (InterfaceC215114190j) value) != null) {
                interfaceC215114190j.release();
            }
            Object value2 = entry.getValue();
            if ((value2 instanceof C191Z) && (c191z = (C191Z) value2) != null) {
                c191z.release();
            }
        }
        this.LJFF.clear();
        LJI();
        C21506718zO c21506718zO = this.LIZJ;
        ((ArrayList) c21506718zO.LIZIZ).clear();
        c21506718zO.LIZ = null;
        Object obj = this.LIZLLL.LIZ;
        if ((obj instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) obj) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this.LJI);
        }
        this.LIZLLL.LIZ();
        C21505918zG c21505918zG = this.LIZ;
        if (c21505918zG != null) {
            c21505918zG.LIZ = null;
            c21505918zG.LIZIZ = null;
            c21505918zG.LIZJ = null;
            c21505918zG.LIZLLL = null;
            c21505918zG.LJ = null;
            c21505918zG.LJFF = null;
            c21505918zG.LJI = null;
            c21505918zG.LJII = null;
            c21505918zG.LJIIIIZZ = null;
            c21505918zG.LJIIIZ = null;
            c21505918zG.LJIIJ = null;
            c21505918zG.LJIIJJI = null;
            c21505918zG.LJIILIIL = null;
        }
        this.LIZ = null;
    }

    @Override // X.InterfaceC215114190j
    public final void render() throws JSONException {
        Object objValueOf;
        Map<String, ComponentData> map;
        ComponentData componentData;
        ComponentData.LayoutInformation layoutInformation;
        C21503618yt.LIZ(this.LIZLLL, "mannor_component_manager_show", null);
        C21503618yt.LIZIZ(this.LIZLLL, "mannor_component_manager_show", null);
        C21506718zO c21506718zO = this.LIZJ;
        C21503618yt.LIZIZ(c21506718zO.LIZ, "mannor_component_render", new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("render_status", "start_render"), TuplesKt.to("components_size", Integer.valueOf(((ArrayList) c21506718zO.LIZIZ).size())))));
        Iterator it = ((ArrayList) c21506718zO.LIZIZ).iterator();
        while (it.hasNext()) {
            InterfaceC21506818zP interfaceC21506818zP = (InterfaceC21506818zP) it.next();
            c21506718zO.LIZ("start_component_render", interfaceC21506818zP.getType());
            if (interfaceC21506818zP.LJII()) {
                c21506718zO.LIZ("isRendered", interfaceC21506818zP.getType());
            } else if (interfaceC21506818zP.LJIIIIZZ()) {
                interfaceC21506818zP.render();
                c21506718zO.LIZ("prerender", interfaceC21506818zP.getType());
                C21504918z6.LIZLLL("Mannor_SDK_Mannor_Manager", Intrinsics.stringPlus("render component id is ", interfaceC21506818zP.getType()));
            } else if (interfaceC21506818zP.LIZ()) {
                interfaceC21506818zP.render();
                c21506718zO.LIZ("render", interfaceC21506818zP.getType());
                C21504918z6.LIZLLL("Mannor_SDK_Mannor_Manager", Intrinsics.stringPlus("render component id is ", interfaceC21506818zP.getType()));
            } else if (interfaceC21506818zP.LIZIZ()) {
                interfaceC21506818zP.LIZJ();
                c21506718zO.LIZ("postRender", interfaceC21506818zP.getType());
                C21504918z6.LIZLLL("Mannor_SDK_Mannor_Manager", Intrinsics.stringPlus("postRender component id is ", interfaceC21506818zP.getType()));
            } else {
                C21505818zF c21505818zF = c21506718zO.LIZ;
                if (c21505818zF != null && (map = c21505818zF.LJI) != null && (componentData = (ComponentData) ((LinkedHashMap) map).get(interfaceC21506818zP.getType())) != null && (layoutInformation = componentData.getLayoutInformation()) != null) {
                    objValueOf = Integer.valueOf(layoutInformation.getRenderMode());
                } else {
                    objValueOf = "";
                }
                c21506718zO.LIZ(Intrinsics.stringPlus("error_renderMode:", objValueOf), interfaceC21506818zP.getType());
                C21504918z6.LIZLLL("Mannor_SDK_Mannor_Manager", Intrinsics.stringPlus("errorRender component id is ", interfaceC21506818zP.getType()));
            }
            interfaceC21506818zP.LJIIL(System.currentTimeMillis());
        }
    }

    @Override // X.InterfaceC215114190j
    public final void ce(JSONObject jSONObject) {
        if (Intrinsics.areEqual("move_components", "move_components")) {
            C21506318zK c21506318zK = new C21506318zK();
            c21506318zK.LIZ(this.LIZLLL.LJIILL.LIZIZ);
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            c21506318zK.LIZJ(jSONObject);
        }
    }

    @Override // X.InterfaceC215114190j
    public final InterfaceC21506818zP LIZLLL(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C21506718zO c21506718zO = this.LIZJ;
        c21506718zO.getClass();
        List<InterfaceC21506818zP> list = c21506718zO.LIZIZ;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((InterfaceC21506818zP) next).LIZLLL(type)) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            return (InterfaceC21506818zP) it2.next();
        }
        return null;
    }

    @Override // X.InterfaceC215114190j
    public final boolean ae(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C21506718zO c21506718zO = this.LIZJ;
        c21506718zO.getClass();
        List<InterfaceC21506818zP> list = c21506718zO.LIZIZ;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((InterfaceC21506818zP) next).LIZLLL(type)) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            return ((InterfaceC21506818zP) it2.next()).isShow();
        }
        return false;
    }

    @Override // X.InterfaceC215114190j
    public final void LJ(String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        ILokiBus iLokiBus = this.LIZLLL.LJIIL;
        if (iLokiBus != null) {
            iLokiBus.LIZIZ(new C21507818zZ(event, null, null, jSONObject));
        }
    }

    @Override // X.InterfaceC215114190j
    public final void Zd(String type, Function2<? super Boolean, ? super String, Unit> resultCallback) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        C21506718zO c21506718zO = this.LIZJ;
        c21506718zO.getClass();
        List<InterfaceC21506818zP> list = c21506718zO.LIZIZ;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((InterfaceC21506818zP) next).LIZLLL(type)) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((InterfaceC21506818zP) it2.next()).LJFF(resultCallback);
        }
    }
}
