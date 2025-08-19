package com.bytedance.ies.android.loki_core;

import X.AbstractC1574740qyL;
import X.C1519210pWm;
import X.C1519230pWo;
import X.C1519400pX5;
import X.C1519420pX7;
import X.C1525440pgp;
import X.C1553790qQY;
import X.C1565490qjQ;
import X.C1574240qxX;
import X.C1574400qxn;
import X.C1574440qxr;
import X.C1574720qyJ;
import X.C1574730qyK;
import X.C1574750qyM;
import X.C1574790qyQ;
import X.C1574820qyT;
import X.C1574840qyV;
import X.C1574850qyW;
import X.C1574860qyX;
import X.C1574870qyY;
import X.C1574940qyf;
import X.C191Z;
import X.InterfaceC1519340pWz;
import X.InterfaceC1519450pXA;
import X.InterfaceC21510018zv;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.bytedance.ies.android.loki_api.model.LokiComponentData;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.ies.android.loki_base.lifecycle.ComponentLifecycleWrapper;
import com.bytedance.ies.android.loki_base.monitor.LokiComponentMonitorSession;
import com.bytedance.ies.android.loki_component.LokiComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.ALambdaS968S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LokiHandler implements C191Z {
    public boolean LIZ;
    public boolean LIZIZ;
    public List<LokiComponent> LIZJ;
    public final C1574790qyQ LIZLLL;
    public C1574850qyW LJ;
    public final C1574860qyX LJFF;
    public final C1574720qyJ LJI;
    public final C1574730qyK LJII;
    public final C1574840qyV LJIIIIZZ;

    @Override // X.C191Z
    public final List<InterfaceC21510018zv> getComponents() {
        return this.LIZJ;
    }

    @Override // X.C191Z
    public final ILokiBus LIZ() {
        if (this.LIZIZ) {
            LokiLogger.LIZ("LokiHandler", "the handler has been released");
            return null;
        }
        C1574750qyM c1574750qyM = this.LIZLLL.LJFF;
        if (c1574750qyM != null) {
            C1574850qyW c1574850qyW = this.LJ;
            if (c1574850qyW == null) {
                c1574850qyW = new C1574850qyW(c1574750qyM);
            }
            if (this.LJ == null) {
                this.LJ = c1574850qyW;
            }
            return c1574850qyW;
        }
        Lazy lazy = LokiLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJIIIIZZ.LJIIL);
        sb.append(" LokiHandler, getLokiBus contextHolder?.bus is null");
        LokiLogger.LIZJ(StringBuilderCache.release(sb), null, 2);
        return null;
    }

    @Override // X.C191Z
    public final void preRender() {
        C1519230pWo.LIZ(24, "main_process", "开始预渲染", this.LJIIIIZZ.LJIIL, null, null);
        this.LIZ = true;
        List<LokiComponent> list = this.LIZJ;
        if (list != null) {
            for (LokiComponent lokiComponent : list) {
                lokiComponent.LJ(new ALambdaS968S0100000_31(lokiComponent, 4));
            }
        }
    }

    @Override // X.C191Z
    public final void render() {
        C1519230pWo.LIZ(24, "main_process", "开始渲染", this.LJIIIIZZ.LJIIL, null, null);
        this.LIZ = true;
        List<LokiComponent> list = this.LIZJ;
        if (list != null) {
            for (LokiComponent lokiComponent : list) {
                if (!lokiComponent.LJII()) {
                    if (lokiComponent.LJIIIIZZ()) {
                        LokiLogger.LIZ("LokiHandler", "render when shouldPreRender");
                        lokiComponent.render();
                    }
                    if (lokiComponent.LIZ()) {
                        lokiComponent.render();
                    }
                    if (lokiComponent.LIZIZ()) {
                        lokiComponent.LIZJ();
                    }
                }
            }
        }
    }

    @Override // X.C191Z
    public final void LJI() {
        if (this.LIZ) {
            C1553790qQY c1553790qQY = this.LIZLLL.LJIIJ;
            if (c1553790qQY != null) {
                C1519420pX7 c1519420pX7 = new C1519420pX7("loki_statistic", c1553790qQY.LIZJ);
                c1519420pX7.LIZIZ(c1553790qQY.LIZIZ);
                C1574870qyY c1574870qyY = c1553790qQY.LIZ;
                c1574870qyY.getClass();
                c1519420pX7.LIZ(Integer.valueOf(c1574870qyY.LIZ), "total_num");
                c1519420pX7.LIZ(Integer.valueOf(c1574870qyY.LIZJ), "start_load_num");
                c1519420pX7.LIZ(Integer.valueOf(c1574870qyY.LIZLLL), "success_load_template_num");
                c1519420pX7.LIZ(Integer.valueOf(c1574870qyY.LJI), "fail_load_num");
                c1519420pX7.LIZ(Integer.valueOf(c1574870qyY.LJ), "first_screen");
                c1519420pX7.LIZ(Integer.valueOf(c1574870qyY.LJFF), "success_load_num");
                c1519420pX7.LIZ(Integer.valueOf(c1574870qyY.LJII), "fail_in_fe");
                c1519420pX7.LIZ(Integer.valueOf(c1574870qyY.LJIIIIZZ), "fail_in_lynx_error");
                c1519420pX7.LIZ(Integer.valueOf(c1574870qyY.LJIIIZ), "untreated_error");
                c1519420pX7.LIZ(Integer.valueOf(c1574870qyY.LJIIJJI), "times");
                c1519420pX7.LIZJ();
                C1574870qyY c1574870qyY2 = c1553790qQY.LIZ;
                c1574870qyY2.LIZJ = 0;
                c1574870qyY2.LIZLLL = 0;
                c1574870qyY2.LJI = 0;
                c1574870qyY2.LJ = 0;
                c1574870qyY2.LJFF = 0;
                c1574870qyY2.LJII = 0;
                c1574870qyY2.LJIIIIZZ = 0;
                c1574870qyY2.LJIIIZ = 0;
                c1574870qyY2.LJIIJJI++;
            }
            List<LokiComponent> list = this.LIZJ;
            if (list != null) {
                Iterator<LokiComponent> it = list.iterator();
                while (it.hasNext()) {
                    it.next().destroy();
                }
            }
            this.LIZ = false;
            C1574790qyQ c1574790qyQ = this.LIZLLL;
            Iterator it2 = ((ConcurrentHashMap) c1574790qyQ.LJIIIZ).entrySet().iterator();
            while (it2.hasNext()) {
                ((InterfaceC1519340pWz) ((Map.Entry) it2.next()).getValue()).destroy();
            }
            ((ConcurrentHashMap) c1574790qyQ.LJIIIZ).clear();
        }
    }

    @Override // X.C191Z
    public final void release() {
        Lifecycle lifecycle;
        C1519230pWo.LIZ(24, "main_process", "最终销毁", this.LJIIIIZZ.LJIIL, null, null);
        LJI();
        this.LIZJ = null;
        Object obj = this.LJIIIIZZ.LJIIIZ;
        if (!(obj instanceof LifecycleOwner)) {
            obj = null;
        }
        LifecycleOwner lifecycleOwner = (LifecycleOwner) obj;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this.LJFF);
        }
        C1574790qyQ c1574790qyQ = this.LIZLLL;
        c1574790qyQ.LJIIL = true;
        c1574790qyQ.LIZ = null;
        c1574790qyQ.LIZIZ = null;
        c1574790qyQ.LIZJ = null;
        c1574790qyQ.LIZLLL = null;
        c1574790qyQ.LJ = null;
        c1574790qyQ.LJI = null;
        c1574790qyQ.LJII = null;
        c1574790qyQ.LJIIIIZZ.LIZ.clear();
        C1574750qyM c1574750qyM = c1574790qyQ.LJFF;
        if (c1574750qyM != null) {
            c1574750qyM.LIZIZ.clear();
            c1574750qyM.LIZ.clear();
        }
        c1574790qyQ.LJFF = null;
        C1574240qxX c1574240qxX = c1574790qyQ.LJIILJJIL;
        for (Map.Entry entry : ((LinkedHashMap) c1574240qxX.LIZ).entrySet()) {
            Iterator it = ((Iterable) entry.getValue()).iterator();
            while (it.hasNext()) {
                ((View) entry.getKey()).removeOnLayoutChangeListener((View.OnLayoutChangeListener) it.next());
            }
        }
        ((LinkedHashMap) c1574240qxX.LIZ).clear();
        this.LIZIZ = true;
    }

    @Override // X.C191Z
    public final InterfaceC21510018zv LIZLLL(String typeOrId) {
        LokiComponent next;
        Intrinsics.checkNotNullParameter(typeOrId, "typeOrId");
        List<LokiComponent> list = this.LIZJ;
        LokiComponent lokiComponent = null;
        if (list != null) {
            Iterator<LokiComponent> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next.LIZLLL(typeOrId)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            LokiComponent lokiComponent2 = next;
            if (lokiComponent2 != null) {
                return lokiComponent2;
            }
        }
        List<LokiComponent> list2 = this.LIZJ;
        if (list2 == null) {
            return null;
        }
        Iterator<LokiComponent> it2 = list2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            LokiComponent next2 = it2.next();
            if (Intrinsics.areEqual(next2.LJIIIZ.getComponentId(), typeOrId)) {
                lokiComponent = next2;
                break;
            }
        }
        return lokiComponent;
    }

    @Override // X.C191Z
    public final void LIZIZ(List<String> newComponentData) {
        int size;
        int size2;
        C1565490qjQ c1565490qjQ;
        String templateUrl;
        LokiComponent lokiComponent;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(newComponentData, "newComponentData");
        List<LokiComponentData> listLIZ = C1574820qyT.LIZ(newComponentData, this.LJIIIIZZ.LIZJ);
        int size3 = 0;
        if (!listLIZ.isEmpty()) {
            int size4 = listLIZ.size();
            List<LokiComponent> list = this.LIZJ;
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            if (size4 <= size) {
                Lazy lazy = LokiLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on reuse render, new size = ");
                sb.append(listLIZ.size());
                sb.append(", component size = ");
                List<LokiComponent> list2 = this.LIZJ;
                if (list2 != null) {
                    size2 = list2.size();
                } else {
                    size2 = 0;
                }
                sb.append(size2);
                LokiLogger.LIZ("LokiHandler", StringBuilderCache.release(sb));
                C1574790qyQ c1574790qyQ = this.LIZLLL;
                C1574940qyf c1574940qyf = c1574790qyQ.LIZIZ;
                if (c1574940qyf != null) {
                    c1565490qjQ = c1574940qyf.LIZIZ;
                } else {
                    c1565490qjQ = null;
                }
                c1574790qyQ.LIZIZ = new C1574940qyf(listLIZ, c1565490qjQ);
                int i = 0;
                for (Object obj : listLIZ) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    LokiComponentData lokiComponentData = (LokiComponentData) obj;
                    Lazy lazy2 = LokiLogger.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("on reuse render, update component data, new url = ");
                    if (lokiComponentData != null) {
                        templateUrl = lokiComponentData.getTemplateUrl();
                    } else {
                        templateUrl = null;
                    }
                    sb2.append(templateUrl);
                    LokiLogger.LIZ("LokiHandler", StringBuilderCache.release(sb2));
                    List<LokiComponent> list3 = this.LIZJ;
                    if (list3 != null && (lokiComponent = list3.get(i)) != null && lokiComponentData != null) {
                        lokiComponent.LJIIIZ = lokiComponentData;
                        IComponentView iComponentView = lokiComponent.LIZJ;
                        if (iComponentView != null) {
                            iComponentView.updateData(lokiComponentData);
                        }
                        lokiComponent.LIZIZ = false;
                        String businessData = lokiComponentData.getBusinessData();
                        if (businessData != null) {
                            try {
                                objCreateFailure = new JSONObject(businessData);
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ie.a.lok24.lok1", "updateDataWhenReused", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                                lokiComponent.setGlobalProps(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("lynx_raw_data", objCreateFailure)));
                            }
                            Result.m1865boximpl(objCreateFailure);
                        }
                        C1553790qQY c1553790qQYLIZLLL = lokiComponent.LJIIIIZZ.LIZLLL();
                        if (c1553790qQYLIZLLL != null) {
                            Map<String, Object> map = c1553790qQYLIZLLL.LIZIZ;
                            if (map != null) {
                                map.put("is_reuse_render", Boolean.TRUE);
                            }
                            LokiComponentContextHolder lokiComponentContextHolder = lokiComponent.LJFF;
                            if (lokiComponentContextHolder != null) {
                                lokiComponentContextHolder.LIZIZ = new LokiComponentMonitorSession(lokiComponent.LJIIIZ.getComponentId(), lokiComponent.LJIIIZ.getTemplateUrl(), Integer.valueOf(lokiComponent.LJIIIZ.getComponentType()), c1553790qQYLIZLLL);
                            }
                        }
                    }
                    i = i2;
                }
                LokiLogger.LIZ("LokiHandler", "trigger to reuse render");
                render();
                return;
            }
        }
        Lazy lazy3 = LokiLogger.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("reuse render fail, new size = ");
        sb3.append(listLIZ.size());
        sb3.append(", component size = ");
        List<LokiComponent> list4 = this.LIZJ;
        if (list4 != null) {
            size3 = list4.size();
        }
        sb3.append(size3);
        LokiLogger.LIZ("LokiHandler", StringBuilderCache.release(sb3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0qyJ] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0qyK] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0qyX, androidx.lifecycle.LifecycleObserver] */
    public LokiHandler(C1574840qyV lokiResourcePackage) {
        C1525440pgp c1525440pgp;
        Object objValueOf;
        C1574870qyY c1574870qyY;
        int size;
        List<LokiComponentData> list;
        List listFilterNotNull;
        List<LokiComponentData> list2;
        List listFilterNotNull2;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(lokiResourcePackage, "lokiResourcePackage");
        this.LJIIIIZZ = lokiResourcePackage;
        C1574790qyQ c1574790qyQ = new C1574790qyQ();
        this.LIZLLL = c1574790qyQ;
        ?? r4 = new ByteXGenericLifecycleObserver() { // from class: X.0qyX
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                } else if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                this.a.release();
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                List<LokiComponent> list3 = this.a.LIZJ;
                if (list3 != null) {
                    Iterator<T> it = list3.iterator();
                    while (it.hasNext()) {
                        IComponentView iComponentView = ((LokiComponent) it.next()).LIZJ;
                        if (iComponentView != null) {
                            iComponentView.refreshLayout();
                        }
                    }
                }
            }
        };
        this.LJFF = r4;
        this.LJI = new AbstractC1574740qyL<JSONObject>() { // from class: X.0qyJ
            @Override // X.AbstractC1574740qyL
            public void onEvent(AbstractC1574710qyI<JSONObject> event) {
                boolean z;
                int iHashCode;
                int iHashCode2;
                int iHashCode3;
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C1574400qxn) {
                    Lazy lazy = LokiLogger.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LokiHandler#OnReceive ");
                    sb.append(((C1574400qxn) event).LIZ);
                    sb.append(", event detail msg: ");
                    sb.append("data = ");
                    sb.append(event.LIZ());
                    sb.append(", 指定目标id = ");
                    C1574400qxn c1574400qxn = (C1574400qxn) event;
                    sb.append(c1574400qxn.LIZJ);
                    sb.append(", ");
                    sb.append("from index = ");
                    sb.append(c1574400qxn.LIZLLL);
                    LokiLogger.LIZ("LOKI_DISPATCH_EVENT", StringBuilderCache.release(sb));
                    LokiLogger.LIZ("LOKI_DISPATCH_EVENT", "当前场景里所有组件(hashcode): ");
                    List<LokiComponent> list3 = this.LIZ.LIZJ;
                    if (list3 != null) {
                        for (LokiComponent lokiComponent : list3) {
                            Lazy lazy2 = LokiLogger.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("id = ");
                            sb2.append(lokiComponent.LJIIIZ.getComponentId());
                            sb2.append(", ");
                            sb2.append("component hashcode = ");
                            sb2.append(lokiComponent.hashCode());
                            sb2.append(", ");
                            sb2.append("componentView hashcode = ");
                            IComponentView iComponentViewLJIIJ = lokiComponent.LJIIJ();
                            if (iComponentViewLJIIJ != null) {
                                iHashCode3 = iComponentViewLJIIJ.hashCode();
                            } else {
                                iHashCode3 = 0;
                            }
                            sb2.append(iHashCode3);
                            sb2.append("url = ");
                            sb2.append(lokiComponent.LJIIIZ.getTemplateUrl());
                            LokiLogger.LIZ("LOKI_DISPATCH_EVENT", StringBuilderCache.release(sb2));
                        }
                    }
                    String str = c1574400qxn.LIZJ;
                    if (str != null && str.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        LokiLogger.LIZ("LOKI_DISPATCH_EVENT", "没有指定id，过滤后，发送");
                        List<LokiComponent> list4 = this.LIZ.LIZJ;
                        if (list4 != null) {
                            ArrayList arrayList = new ArrayList();
                            for (LokiComponent lokiComponent2 : list4) {
                                if (!lokiComponent2.LJI(c1574400qxn.LIZLLL)) {
                                    arrayList.add(lokiComponent2);
                                }
                            }
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                LokiComponent lokiComponent3 = (LokiComponent) it.next();
                                LokiLogger.LIZ("LOKI_DISPATCH_EVENT", "过滤后的遍历：");
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("id = ");
                                sb3.append(lokiComponent3.LJIIIZ.getComponentId());
                                sb3.append(", ");
                                sb3.append("component hashcode = ");
                                sb3.append(lokiComponent3.hashCode());
                                sb3.append(", ");
                                sb3.append("url = ");
                                sb3.append(lokiComponent3.LJIIIZ.getTemplateUrl());
                                sb3.append(", ");
                                sb3.append("componentView hashcode = ");
                                IComponentView iComponentViewLJIIJ2 = lokiComponent3.LJIIJ();
                                if (iComponentViewLJIIJ2 != null) {
                                    iHashCode2 = iComponentViewLJIIJ2.hashCode();
                                } else {
                                    iHashCode2 = 0;
                                }
                                sb3.append(iHashCode2);
                                sb3.append(", ");
                                sb3.append("event = ");
                                sb3.append(c1574400qxn.LIZ);
                                LokiLogger.LIZ("LOKI_DISPATCH_EVENT", StringBuilderCache.release(sb3));
                                IComponentView iComponentViewLJIIJ3 = lokiComponent3.LJIIJ();
                                if (iComponentViewLJIIJ3 != null) {
                                    iComponentViewLJIIJ3.sendEvent(c1574400qxn.LIZ, event.LIZ());
                                }
                            }
                            return;
                        }
                        return;
                    }
                    LokiLogger.LIZ("LOKI_DISPATCH_EVENT", "有指定id，过滤后，发送");
                    List<LokiComponent> list5 = this.LIZ.LIZJ;
                    if (list5 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (LokiComponent lokiComponent4 : list5) {
                            LokiComponent lokiComponent5 = lokiComponent4;
                            String str2 = c1574400qxn.LIZJ;
                            if (str2 != null) {
                                if (Intrinsics.areEqual(lokiComponent5.LJIIIZ.getComponentId(), str2)) {
                                    arrayList2.add(lokiComponent4);
                                }
                            } else {
                                lokiComponent5.getClass();
                            }
                        }
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            LokiComponent lokiComponent6 = (LokiComponent) it2.next();
                            LokiLogger.LIZ("LOKI_DISPATCH_EVENT", "过滤后的遍历：");
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("id = ");
                            sb4.append(lokiComponent6.LJIIIZ.getComponentId());
                            sb4.append(", ");
                            sb4.append("component hashcode = ");
                            sb4.append(lokiComponent6.hashCode());
                            sb4.append(", ");
                            sb4.append("url = ");
                            sb4.append(lokiComponent6.LJIIIZ.getTemplateUrl());
                            sb4.append(", ");
                            sb4.append("componentView hashcode = ");
                            IComponentView iComponentViewLJIIJ4 = lokiComponent6.LJIIJ();
                            if (iComponentViewLJIIJ4 != null) {
                                iHashCode = iComponentViewLJIIJ4.hashCode();
                            } else {
                                iHashCode = 0;
                            }
                            sb4.append(iHashCode);
                            sb4.append(", ");
                            sb4.append("event = ");
                            sb4.append(c1574400qxn.LIZ);
                            LokiLogger.LIZ("LOKI_DISPATCH_EVENT", StringBuilderCache.release(sb4));
                            IComponentView iComponentViewLJIIJ5 = lokiComponent6.LJIIJ();
                            if (iComponentViewLJIIJ5 != null) {
                                iComponentViewLJIIJ5.sendEvent(c1574400qxn.LIZ, event.LIZ());
                            }
                        }
                    }
                }
            }
        };
        this.LJII = new AbstractC1574740qyL<String>() { // from class: X.0qyK
            @Override // X.AbstractC1574740qyL
            public void onEvent(AbstractC1574710qyI<String> event) {
                List<LokiComponent> list3;
                Intrinsics.checkNotNullParameter(event, "event");
                if ((event instanceof C1574440qxr) && (list3 = this.LIZ.LIZJ) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (LokiComponent lokiComponent : list3) {
                        LokiComponent lokiComponent2 = lokiComponent;
                        String strLIZ = event.LIZ();
                        if (strLIZ != null) {
                            if (Intrinsics.areEqual(lokiComponent2.LJIIIZ.getComponentId(), strLIZ)) {
                                arrayList.add(lokiComponent);
                            }
                        } else {
                            lokiComponent2.getClass();
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((LokiComponent) it.next()).render();
                    }
                }
            }
        };
        Object obj = lokiResourcePackage.LJIIIZ;
        ArrayList arrayList = null;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) (obj instanceof LifecycleOwner ? obj : null);
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != 0) {
            lifecycle.addObserver(r4);
        }
        C1574940qyf c1574940qyf = new C1574940qyf(C1574820qyT.LIZ(lokiResourcePackage.LJIIJ.LIZ, lokiResourcePackage.LIZJ), lokiResourcePackage.LJIIJ.LIZIZ);
        Context context = lokiResourcePackage.LJIIIZ;
        InterfaceC1519450pXA interfaceC1519450pXA = (InterfaceC1519450pXA) C1519210pWm.LIZ(InterfaceC1519450pXA.class);
        List<Object> arrayList2 = (interfaceC1519450pXA == null || (arrayList2 = interfaceC1519450pXA.LIZ()) == null) ? new ArrayList<>() : arrayList2;
        c1574790qyQ.LIZ = context;
        c1574790qyQ.LIZIZ = c1574940qyf;
        c1574790qyQ.LJFF = new C1574750qyM();
        C1525440pgp c1525440pgp2 = lokiResourcePackage.LIZIZ;
        if (c1525440pgp2 != null) {
            InterfaceC1519450pXA interfaceC1519450pXA2 = (InterfaceC1519450pXA) C1519210pWm.LIZ(InterfaceC1519450pXA.class);
            Map<String, Class<? extends InterfaceC1519340pWz>> linkedHashMap = (interfaceC1519450pXA2 == null || (linkedHashMap = interfaceC1519450pXA2.LJIIJJI()) == null) ? new LinkedHashMap<>() : linkedHashMap;
            C1525440pgp c1525440pgp3 = lokiResourcePackage.LIZIZ;
            Map linkedHashMap2 = (c1525440pgp3 == null || (linkedHashMap2 = c1525440pgp3.LIZ) == null) ? new LinkedHashMap() : linkedHashMap2;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.putAll(linkedHashMap2);
            linkedHashMap3.putAll(linkedHashMap);
            c1525440pgp = new C1525440pgp(linkedHashMap3, c1525440pgp2.LIZIZ, c1525440pgp2.LIZJ);
        } else {
            c1525440pgp = null;
        }
        c1574790qyQ.LJII = c1525440pgp;
        c1574790qyQ.LIZLLL = lokiResourcePackage.LJIIJJI;
        c1574790qyQ.LJ = lokiResourcePackage.LIZ;
        c1574790qyQ.LIZJ = new C1519400pX5();
        c1574790qyQ.LJI = lokiResourcePackage.LJIIL;
        ComponentLifecycleWrapper componentLifecycleWrapper = c1574790qyQ.LJIIIIZZ;
        ILokiComponentLifeCycle iLokiComponentLifeCycle = lokiResourcePackage.LJ;
        if (iLokiComponentLifeCycle != null) {
            componentLifecycleWrapper.LIZ.add(iLokiComponentLifeCycle);
        } else {
            componentLifecycleWrapper.getClass();
        }
        Map<String, Object> map = lokiResourcePackage.LIZLLL;
        if (map == null) {
            c1574790qyQ.LJIIJ = new C1553790qQY(context, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("container_type", "loki")));
        } else {
            try {
                Result.m1866constructorimpl(map.put("container_type", "loki"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.a.loki_core.LokiHandler", "prepareContext", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            c1574790qyQ.LJIIJ = new C1553790qQY(context, this.LJIIIIZZ.LIZLLL);
        }
        arrayList2.addAll(this.LJIIIIZZ.LJFF);
        c1574790qyQ.LJIILIIL = arrayList2;
        C1574840qyV c1574840qyV = this.LJIIIIZZ;
        c1574790qyQ.LJIIJJI = c1574840qyV.LIZJ;
        c1574790qyQ.LJIILL = c1574840qyV.LJII;
        c1574790qyQ.LJIILLIIL = c1574840qyV.LJI;
        c1574790qyQ.LJIJ = c1574840qyV.LJIIIIZZ;
        String str = c1574840qyV.LJIIL;
        Pair[] pairArr = new Pair[1];
        List<LokiComponentData> list3 = c1574940qyf.LIZ;
        if (list3 != null) {
            objValueOf = Integer.valueOf(list3.size());
        } else {
            objValueOf = "解析失败";
        }
        pairArr[0] = TuplesKt.to("components.size", String.valueOf(objValueOf));
        C1519230pWo.LIZ(16, "main_process", "main_process", str, null, MapsKt__MapsKt.mutableMapOf(pairArr));
        C1574940qyf c1574940qyf2 = this.LIZLLL.LIZIZ;
        String strJoinToString$default = (c1574940qyf2 == null || (list2 = c1574940qyf2.LIZ) == null || (listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(list2)) == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listFilterNotNull2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS389S0000000_31.get$arr$(23), 30, null)) == null) ? "" : strJoinToString$default;
        C1574940qyf c1574940qyf3 = this.LIZLLL.LIZIZ;
        if (c1574940qyf3 != null && (list = c1574940qyf3.LIZ) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list)) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
            Iterator it = listFilterNotNull.iterator();
            while (it.hasNext()) {
                arrayList.add(new LokiComponent(this.LIZLLL, (LokiComponentData) it.next()));
            }
        }
        this.LIZJ = arrayList;
        C1574750qyM c1574750qyM = this.LIZLLL.LJFF;
        if (c1574750qyM != null) {
            c1574750qyM.LIZ(C1574400qxn.class, this.LJI);
        }
        C1574750qyM c1574750qyM2 = this.LIZLLL.LJFF;
        if (c1574750qyM2 != null) {
            c1574750qyM2.LIZ(C1574440qxr.class, this.LJII);
        }
        C1553790qQY c1553790qQY = this.LIZLLL.LJIIJ;
        if (c1553790qQY != null) {
            C1519420pX7 c1519420pX7 = new C1519420pX7("loki_init", c1553790qQY.LIZJ);
            c1519420pX7.LIZIZ(c1553790qQY.LIZIZ);
            c1519420pX7.LIZ(strJoinToString$default, "ids");
            c1519420pX7.LIZJ();
        }
        C1553790qQY c1553790qQY2 = this.LIZLLL.LJIIJ;
        if (c1553790qQY2 != null && (c1574870qyY = c1553790qQY2.LIZ) != null) {
            List<LokiComponentData> list4 = c1574940qyf.LIZ;
            if (list4 != null) {
                size = list4.size();
            } else {
                size = 0;
            }
            c1574870qyY.LIZ = size;
            List<LokiComponentData> list5 = c1574940qyf.LIZ;
            c1574870qyY.LIZIZ = list5 != null ? list5.size() : 0;
        }
    }
}
