package com.bytedance.sdk.adinnovation.loki.manager;

import X.AbstractC21384018fb;
import X.C1147060fqX;
import X.C1525440pgp;
import X.C1565490qjQ;
import X.C1573640qwZ;
import X.C1574080qxH;
import X.C1574670qyE;
import X.C1574690qyG;
import X.C1574780qyP;
import X.C191Z;
import X.C21358918bY;
import X.C21381518fC;
import X.C21383418fV;
import X.C21383518fW;
import X.C21383618fX;
import X.InterfaceC1147070fqY;
import X.InterfaceC1519330pWy;
import X.InterfaceC1564270qhS;
import X.InterfaceC1574050qxE;
import X.InterfaceC21381618fD;
import X.InterfaceC21383918fa;
import X.InterfaceC21384318fe;
import X.InterfaceC21418818lD;
import X.InterfaceC279890ArI;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.adinnovation.loki.manager.AdInnovationContainerManager;
import com.bytedance.sdk.adinnovation.model.InnovationData;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.ALambdaS970S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class AdInnovationContainerManager implements InterfaceC21418818lD {
    public final boolean LIZ;
    public final Context LIZIZ;
    public final RelativeLayout LIZJ;
    public final Map<String, Object> LIZLLL;
    public final InterfaceC1564270qhS LJ;
    public final AbstractC21384018fb LJFF;
    public C191Z LJI;
    public InnovationData LJII;
    public final InterfaceC21384318fe LJIIIIZZ;
    public Set<String> LJIIIZ;
    public C21383418fV LJIIJ;
    public final InterfaceC279890ArI LJIIJJI;
    public final InterfaceC1147070fqY LJIIL;
    public final boolean LJIILIIL;
    public final C21383518fW LJIILJJIL;

    @Override // X.InterfaceC21418818lD
    public final void LIZ() {
        C21383418fV c21383418fV = this.LJIIJ;
        if (c21383418fV != null) {
            c21383418fV.LJIILIIL();
        }
    }

    @Override // X.InterfaceC21418818lD
    public final void load() {
        C191Z c191z = this.LJI;
        if (c191z != null) {
            c191z.render();
        }
    }

    @Override // X.InterfaceC21418818lD
    public final void onReset() {
        C21383418fV c21383418fV = this.LJIIJ;
        if (c21383418fV != null) {
            c21383418fV.LJIILIIL();
        }
        C191Z c191z = this.LJI;
        if (c191z != null) {
            c191z.release();
        }
        Map<String, Object> map = this.LIZLLL;
        if (map != null) {
            map.clear();
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [X.0qpJ] */
    public final void LJFF() {
        String str;
        C1574670qyE c1574670qyE;
        final AbstractC21384018fb abstractC21384018fb = this.LJFF;
        final ALambdaS917S0100000_33 aLambdaS917S0100000_33 = new ALambdaS917S0100000_33(this, 126);
        final ALambdaS970S0100000_33 aLambdaS970S0100000_33 = new ALambdaS970S0100000_33(this, 8);
        InterfaceC21383918fa interfaceC21383918fa = new InterfaceC21383918fa(abstractC21384018fb, aLambdaS917S0100000_33, aLambdaS970S0100000_33) { // from class: X.18fY
            public final AbstractC21384018fb LIZ;
            public final Function1<? super Boolean, Unit> LIZIZ;
            public final Function2<? super String, ? super JSONObject, Unit> LIZJ;

            @Override // X.InterfaceC21383918fa
            public final void LIZJ() {
            }

            @Override // X.InterfaceC21383918fa
            public final void LIZIZ() {
                AbstractC21384018fb abstractC21384018fb2 = this.LIZ;
                if (abstractC21384018fb2 != null) {
                    abstractC21384018fb2.LIZIZ();
                }
            }

            @Override // X.InterfaceC21383918fa
            public final boolean LIZLLL() {
                AbstractC21384018fb abstractC21384018fb2 = this.LIZ;
                if (abstractC21384018fb2 == null || !abstractC21384018fb2.LIZLLL()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC21383918fa
            public final void LJ(JSONObject jSONObject) {
                AbstractC21384018fb abstractC21384018fb2 = this.LIZ;
                if (abstractC21384018fb2 != null) {
                    abstractC21384018fb2.LJ(jSONObject);
                }
            }

            @Override // X.InterfaceC21383918fa
            public final void LIZ(boolean z) {
                Function1<? super Boolean, Unit> function1 = this.LIZIZ;
                if (function1 != null) {
                    function1.invoke(Boolean.valueOf(z));
                }
                AbstractC21384018fb abstractC21384018fb2 = this.LIZ;
                if (abstractC21384018fb2 != null) {
                    abstractC21384018fb2.LIZ(z);
                }
            }

            @Override // X.InterfaceC21383918fa
            public final void LJFF(String str2, JSONObject jSONObject) {
                AbstractC21384018fb abstractC21384018fb2 = this.LIZ;
                if (abstractC21384018fb2 != null) {
                    abstractC21384018fb2.LJFF(str2, jSONObject);
                }
            }

            @Override // X.InterfaceC21383918fa
            public final void sendEvent(String event, JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(event, "event");
                Function2<? super String, ? super JSONObject, Unit> function2 = this.LIZJ;
                if (function2 != null) {
                    function2.invoke(event, jSONObject);
                }
            }

            {
                this.LIZ = abstractC21384018fb;
                this.LIZIZ = aLambdaS917S0100000_33;
                this.LIZJ = aLambdaS970S0100000_33;
            }
        };
        C21381518fC c21381518fC = new C21381518fC();
        c21381518fC.LIZ = this.LIZIZ;
        c21381518fC.LIZIZ = this.LJ;
        c21381518fC.LIZJ = this.LJII;
        c21381518fC.LIZLLL = interfaceC21383918fa;
        c21381518fC.LJ = this.LJIIJJI;
        c21381518fC.LJFF = this.LJIIIIZZ;
        c21381518fC.LJI = new InterfaceC21381618fD() { // from class: X.18fZ
            @Override // X.InterfaceC21381618fD
            public final JSONObject getContainerSize() throws JSONException {
                int iLIZ;
                int iLIZ2;
                AdInnovationContainerManager adInnovationContainerManager = this.LIZ;
                if (adInnovationContainerManager.LIZJ != null) {
                    float height = 0.0f;
                    iLIZ = C0ZPE.LIZ(adInnovationContainerManager.LIZIZ, r0.getWidth());
                    AdInnovationContainerManager adInnovationContainerManager2 = this.LIZ;
                    Context context = adInnovationContainerManager2.LIZIZ;
                    RelativeLayout relativeLayout = adInnovationContainerManager2.LIZJ;
                    if (relativeLayout != null) {
                        height = relativeLayout.getHeight();
                    }
                    iLIZ2 = C0ZPE.LIZ(context, height);
                } else {
                    iLIZ = 0;
                    iLIZ2 = 0;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("top", 0);
                jSONObject.put("left", 0);
                jSONObject.put("right", iLIZ);
                jSONObject.put("bottom", iLIZ2);
                return jSONObject;
            }
        };
        C21383418fV c21383418fV = new C21383418fV(c21381518fC);
        this.LJIIJ = c21383418fV;
        this.LJIIIZ = c21383418fV.LJI();
        if (this.LIZIZ != null) {
            RelativeLayout relativeLayout = this.LIZJ;
            Intrinsics.checkNotNull(relativeLayout);
            Map<String, ? extends ViewGroup> containers = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("default", relativeLayout));
            Object obj = new Object() { // from class: X.18fh
            };
            C1147060fqX.LIZ = this.LIZ;
            C1147060fqX.LIZIZ = this.LJIIL;
            C1573640qwZ c1573640qwZ = new C1573640qwZ();
            Context ctx = this.LIZIZ;
            Intrinsics.checkNotNull(ctx);
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            c1573640qwZ.LIZ.LIZ = ctx;
            c1573640qwZ.LIZ.LIZIZ = LJ(this.LJII);
            c1573640qwZ.LIZ.LJII = new C1525440pgp(null, obj, new InterfaceC1519330pWy() { // from class: X.0qpJ
                @Override // X.InterfaceC1519330pWy
                public final Map<String, InterfaceC1519340pWz> LIZIZ() {
                    ArrayMap arrayMap = new ArrayMap();
                    Set<String> set = this.LIZ.LJIIIZ;
                    if (set != null && !set.isEmpty()) {
                        Set<String> set2 = this.LIZ.LJIIIZ;
                        Intrinsics.checkNotNull(set2);
                        for (final String str2 : set2) {
                            final AdInnovationContainerManager adInnovationContainerManager = this.LIZ;
                            arrayMap.put(str2, new AbstractC21384518fg() { // from class: X.18fc
                                @Override // X.InterfaceC1519340pWz
                                public final String getName() {
                                    return str2;
                                }

                                @Override // X.InterfaceC1519340pWz
                                public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
                                    JSONObject jSONObjectInvoke;
                                    Intrinsics.checkNotNullParameter(component, "component");
                                    Intrinsics.checkNotNullParameter(params, "params");
                                    Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                                    C21383418fV c21383418fV2 = adInnovationContainerManager.LJIIJ;
                                    if (c21383418fV2 != null) {
                                        jSONObjectInvoke = c21383418fV2.invoke(str2, params);
                                    } else {
                                        jSONObjectInvoke = null;
                                    }
                                    iReturn.onSuccess(jSONObjectInvoke);
                                }
                            });
                        }
                    }
                    return arrayMap;
                }

                @Override // X.InterfaceC1519330pWy
                public final InterfaceC1519340pWz LIZ(String methodName) {
                    Intrinsics.checkNotNullParameter(methodName, "methodName");
                    return new InterfaceC1519340pWz() { // from class: X.0pad
                        @Override // X.InterfaceC1519340pWz
                        public final void LIZ(Object obj2) {
                        }

                        @Override // X.InterfaceC1519340pWz
                        public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
                            Intrinsics.checkNotNullParameter(component, "component");
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                        }

                        @Override // X.InterfaceC1519340pWz
                        public final void destroy() {
                        }

                        @Override // X.InterfaceC1519340pWz
                        public final String getName() {
                            return "";
                        }
                    };
                }
            }, 1);
            if (this.LIZ) {
                str = "49077650b1c008ddd3556a1afa08abd1";
            } else {
                str = "2e00ab79b254b2f09ca94ea913ac333c";
            }
            c1573640qwZ.LIZ.LIZJ = new C1565490qjQ(str, false);
            Intrinsics.checkNotNullParameter(containers, "containers");
            c1573640qwZ.LIZ.LIZLLL = containers;
            C21383518fW lifeCycle = this.LJIILJJIL;
            Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
            c1573640qwZ.LIZ.LJIIIZ = lifeCycle;
            if (this.LJIIL != null) {
                C1574690qyG c1574690qyG = new C1574690qyG();
                InterfaceC1574050qxE interfaceC1574050qxE = new InterfaceC1574050qxE() { // from class: X.0qx8
                    @Override // X.InterfaceC1574050qxE
                    public final String[] LIZ(String str2) {
                        Object objCreateFailure;
                        Context context = this.LIZ.LIZIZ;
                        try {
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.sd.adinnovation.lok.preloadjs.pre51", "papat5bur", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (str2 != null) {
                            Uri uri = Uri.parse(str2);
                            return C1147060fqX.LIZ(context, uri.getQueryParameter("preload_prefix"), uri.getQueryParameter("preload_channel"), uri.getQueryParameter("preload_modules"));
                        }
                        Result.m1866constructorimpl(null);
                        objCreateFailure = null;
                        Result.m1869exceptionOrNullimpl(objCreateFailure);
                        return null;
                    }
                };
                c1574670qyE = c1574690qyG.LIZ;
                c1574670qyE.LJ = interfaceC1574050qxE;
                c1574670qyE.LIZ = this.LJIILIIL;
            } else {
                C1574690qyG c1574690qyG2 = new C1574690qyG();
                boolean z = this.LJIILIIL;
                c1574670qyE = c1574690qyG2.LIZ;
                c1574670qyE.LIZ = z;
            }
            C1574080qxH c1574080qxH = new C1574080qxH(false, false, c1574670qyE, null, 27);
            C1574780qyP c1574780qyP = c1573640qwZ.LIZ;
            c1574780qyP.LJIIJ = c1574080qxH;
            this.LJI = c1574780qyP.LIZ();
        }
    }

    @Override // X.InterfaceC21418818lD
    public final void LIZIZ(boolean z) {
        C21383418fV c21383418fV = this.LJIIJ;
        if (c21383418fV != null) {
            c21383418fV.LJIILJJIL(z);
        }
    }

    @Override // X.InterfaceC21418818lD
    public final void LIZLLL(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                InnovationData innovationData = (InnovationData) new Gson().fromJson(str, InnovationData.class);
                C21383418fV c21383418fV = this.LJIIJ;
                if (c21383418fV != null) {
                    c21383418fV.LJIIIZ = innovationData;
                    c21383418fV.LJII = innovationData.getComponentData().getUrl();
                }
                C191Z c191z = this.LJI;
                if (c191z != null) {
                    c191z.LIZIZ(LJ(innovationData));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.adinnovation.lok.man.AdInnovationContainerManager", "reuseRender", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.18fW] */
    public AdInnovationContainerManager(C21358918bY builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZIZ = builder.LIZ;
        this.LIZ = builder.LIZIZ;
        String str = builder.LIZJ;
        this.LIZLLL = builder.LIZLLL;
        this.LIZJ = builder.LJ;
        this.LJ = builder.LJFF;
        this.LJFF = builder.LJII;
        this.LJIIIIZZ = builder.LJI;
        this.LJIIJJI = builder.LJIIIIZZ;
        this.LJIIL = builder.LJIIIZ;
        this.LJIILIIL = builder.LJIIJ;
        if (!TextUtils.isEmpty(str)) {
            try {
                this.LJII = (InnovationData) new Gson().fromJson(str, InnovationData.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.adinnovation.lok.man.AdInnovationContainerManager", "initAdInnovationData", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        this.LJIILJJIL = new ILokiComponentLifeCycle() { // from class: X.18fW
            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LIZ(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LIZJ(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LIZLLL(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void onLoadTemplateFinish(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LJ(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                AbstractC21384018fb abstractC21384018fb = this.LIZ.LJFF;
                if (abstractC21384018fb != null) {
                    abstractC21384018fb.LJII(true);
                }
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LJFF(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                AbstractC21384018fb abstractC21384018fb = this.LIZ.LJFF;
                if (abstractC21384018fb != null) {
                    abstractC21384018fb.LJII(false);
                }
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void onRenderSuccess(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                C21383418fV c21383418fV = this.LIZ.LJIIJ;
                if (c21383418fV != null) {
                    c21383418fV.LJIIIIZZ();
                }
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void onStartLoadTemplate(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                C21383418fV c21383418fV = this.LIZ.LJIIJ;
                if (c21383418fV != null) {
                    c21383418fV.LJIIIZ();
                }
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void onPageStart(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                C21383418fV c21383418fV = this.LIZ.LJIIJ;
                if (c21383418fV != null && c21383418fV.LIZ != 3) {
                    c21383418fV.LIZ = 3;
                    C21383618fX c21383618fX = c21383418fV.LJIIJJI;
                    if (c21383618fX != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - c21383418fV.LJIJJ;
                        Map<String, Object> mapLIZ = c21383618fX.LIZ();
                        HashMap map = (HashMap) mapLIZ;
                        map.put("state", "load_template_finish");
                        map.put("duration", Long.valueOf(jCurrentTimeMillis));
                        c21383618fX.LIZJ("innovation_ad_container_load", mapLIZ);
                    }
                }
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LIZIZ(InterfaceC21510018zv lokiComponent) throws JSONException {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                C21383418fV c21383418fV = this.LIZ.LJIIJ;
                if (c21383418fV != null) {
                    c21383418fV.LIZ = 5;
                    c21383418fV.LJIIZILJ = true;
                    C21383618fX c21383618fX = c21383418fV.LJIIJJI;
                    if (c21383618fX != null) {
                        c21383618fX.LIZIZ(c21383418fV.LIZLLL, c21383418fV.LJ, c21383418fV.LJFF, c21383418fV.LJI, "lynx_container");
                        JSONArray jSONArray = c21383418fV.LJIILL;
                        if (jSONArray != null && jSONArray.length() > 0) {
                            c21383418fV.LJIIJJI.LIZLLL(c21383418fV.LJIILL);
                            c21383418fV.LJIILL = new JSONArray();
                        }
                        HashMap<String, C21384218fd> map = c21383418fV.LJIILLIIL;
                        if (map != null && map.size() > 0) {
                            for (C21384218fd c21384218fd : c21383418fV.LJIILLIIL.values()) {
                                c21383418fV.LJIIJJI.LIZIZ(c21384218fd.LIZIZ, c21384218fd.LIZJ, c21384218fd.LIZLLL, c21384218fd.LJ, c21384218fd.LIZ);
                            }
                            c21383418fV.LJIILLIIL.clear();
                        }
                    }
                }
                AbstractC21384018fb abstractC21384018fb = this.LIZ.LJFF;
                if (abstractC21384018fb != null) {
                    abstractC21384018fb.LJIIIIZZ();
                }
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void onStartLoad(InterfaceC21510018zv lokiComponent) throws JSONException {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                AdInnovationContainerManager adInnovationContainerManager = this.LIZ;
                C21383418fV c21383418fV = adInnovationContainerManager.LJIIJ;
                if (c21383418fV != null) {
                    JSONObject appInfo = c21383418fV.getAppInfo();
                    Intrinsics.checkNotNullExpressionValue(appInfo, "appInfo");
                    linkedHashMap.put("innovation_app_info", appInfo);
                }
                Map<String, Object> map = adInnovationContainerManager.LIZLLL;
                if (map != null && (!map.isEmpty())) {
                    linkedHashMap.put("innovation_extra_params", map);
                }
                lokiComponent.setGlobalProps(linkedHashMap);
                C21383418fV c21383418fV2 = this.LIZ.LJIIJ;
                if (c21383418fV2 != null) {
                    c21383418fV2.LJIIJ();
                }
                AbstractC21384018fb abstractC21384018fb = this.LIZ.LJFF;
                if (abstractC21384018fb != null) {
                    abstractC21384018fb.LJI(lokiComponent);
                }
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LJI(InterfaceC21510018zv lokiComponent, C1673790tY6 error) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                Intrinsics.checkNotNullParameter(error, "error");
                C21383418fV c21383418fV = this.LIZ.LJIIJ;
                if (c21383418fV != null) {
                    c21383418fV.LJIIJJI(error.LIZ, error.LIZJ);
                }
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LJII(InterfaceC21510018zv lokiComponent, JSONObject extra) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                Intrinsics.checkNotNullParameter(extra, "extra");
                C21383418fV c21383418fV = this.LIZ.LJIIJ;
                if (c21383418fV != null) {
                    c21383418fV.LJIIL();
                }
            }
        };
    }

    public static List LJ(InnovationData innovationData) throws JSONException {
        ArrayList arrayList = new ArrayList();
        if (innovationData != null) {
            String url = innovationData.getComponentData().getUrl();
            String data = innovationData.getComponentData().getData();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", url);
            jSONObject.put("data", new JSONObject(data));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("slot_name", "default");
            jSONObject2.put("offset_left", 0);
            jSONObject2.put("offset_top", 0);
            jSONObject2.put("offset_right", 0);
            jSONObject2.put("offset_bottom", 0);
            jSONObject2.put("visible", false);
            jSONObject.put("layout", jSONObject2);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "jsonObject.toString()");
            arrayList.add(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        return arrayList;
    }

    @Override // X.InterfaceC21418818lD
    public final void LIZJ(JSONArray jSONArray) {
        C21383418fV c21383418fV = this.LJIIJ;
        if (c21383418fV != null) {
            if (c21383418fV.LJIIZILJ) {
                C21383618fX c21383618fX = c21383418fV.LJIIJJI;
                if (c21383618fX != null) {
                    c21383618fX.LIZLLL(jSONArray);
                    return;
                }
                return;
            }
            if (jSONArray == null || jSONArray.length() <= 0) {
                return;
            }
            if (c21383418fV.LJIILL == null) {
                c21383418fV.LJIILL = new JSONArray();
            }
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    c21383418fV.LJIILL.put(JSONArrayProtectorUtils.getJSONObject(jSONArray, i));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.sd.adinnovation.co.AdInnovationManager", "setSafeArea", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    @Override // X.InterfaceC21418818lD
    public void onAnchorChangeEvent(String str, int i, int i2, int i3, int i4) {
        C21383418fV c21383418fV = this.LJIIJ;
        if (c21383418fV != null) {
            c21383418fV.onAnchorChangeEvent(str, i, i2, i3, i4);
        }
    }
}
