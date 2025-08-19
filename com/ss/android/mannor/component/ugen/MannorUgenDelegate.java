package com.ss.android.mannor.component.ugen;

import X.AbstractC21494718xS;
import X.C21491318wu;
import X.C21505818zF;
import X.C21509818zt;
import X.C373600Ee3;
import X.InterfaceC21510018zv;
import X.InterfaceC891803Tt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.styletemplatemodel.TemplateData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class MannorUgenDelegate {
    public final C21505818zF LIZ;
    public final ComponentData LIZIZ;
    public final String LIZJ;
    public InterfaceC21510018zv LIZLLL;
    public final C21509818zt LJ;
    public CoroutineScope LJFF;
    public TemplateData LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;

    public static CoroutineScope LIZIZ() {
        return CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C373600Ee3(CoroutineExceptionHandler.Key)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0qwz, X.18xS] */
    public final void LIZLLL() throws JSONException {
        String openUrl;
        String str;
        String clickTrackUrlList;
        Object appData;
        this.LJ.LJIIIIZZ = false;
        if (!CoroutineScopeKt.isActive(this.LJFF)) {
            this.LJFF = LIZIZ();
        }
        ?? r1 = new AbstractC21494718xS() { // from class: X.0qwz
            @Override // X.InterfaceC1519340pWz
            public final String getName() {
                return "mannor.getVideoProgressTime";
            }

            @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
            public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
                InterfaceC1573890qwy interfaceC1573890qwy;
                Intrinsics.checkNotNullParameter(component, "component");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.LIZIZ(component, params, iReturn);
                MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
                if (mannorContextProviderFactory != null && (interfaceC1573890qwy = (InterfaceC1573890qwy) mannorContextProviderFactory.LIZIZ(InterfaceC1573890qwy.class)) != null) {
                    interfaceC1573890qwy.LIZ(iReturn);
                }
            }
        };
        r1.LIZ(this.LIZ.LJIILL.LIZIZ);
        Unit unit = null;
        BuildersKt__Builders_commonKt.launch$default(this.LJFF, null, null, new MannorUgenDelegate$render$1(r1, this, null), 3, null);
        TemplateData templateData = this.LJI;
        boolean z = true;
        if (templateData != null && templateData.getTemplateType() == 0) {
            C21509818zt c21509818zt = this.LJ;
            TemplateData templateData2 = c21509818zt.LJI;
            if (templateData2 == null) {
                openUrl = null;
            } else {
                openUrl = templateData2.getOpenUrl();
                if (openUrl != null && openUrl.length() != 0) {
                    z = false;
                }
            }
            if (z) {
                openUrl = "";
            } else {
                try {
                    C21491318wu c21491318wu = new C21491318wu();
                    c21491318wu.LIZ(c21509818zt.LJFF);
                    String strOptString = c21491318wu.LIZJ(new JSONObject()).optString("aid", "1128");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("snssdk");
                    sb.append((Object) strOptString);
                    sb.append("%3A%2F%2Fadx");
                    String strReplace$default = StringsKt__StringsJVMKt.replace$default(openUrl, "__back_url__", StringBuilderCache.release(sb), false, 4, (Object) null);
                    Result.m1866constructorimpl(strReplace$default);
                    str = strReplace$default;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.man1.com3.ugen.MannorDSLDownloadHandler", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    str = objCreateFailure;
                }
                if (Result.m1869exceptionOrNullimpl(str) == null) {
                    openUrl = str;
                }
            }
            JSONObject jSONObject = c21509818zt.LIZIZ;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("open_url", openUrl);
            jSONObject2.put("download_mode", 0);
            TemplateData templateData3 = c21509818zt.LJI;
            if (templateData3 == null) {
                clickTrackUrlList = null;
            } else {
                clickTrackUrlList = templateData3.getClickTrackUrlList();
            }
            jSONObject2.put("click_track_url_list", clickTrackUrlList);
            try {
                TemplateData templateData4 = c21509818zt.LJI;
                if (templateData4 != null && (appData = templateData4.getAppData()) != null && (appData instanceof Map)) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : ((Map) appData).entrySet()) {
                        if (entry.getKey() instanceof String) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    for (Object obj : linkedHashMap.keySet()) {
                        if (obj != null) {
                            jSONObject2.put((String) obj, linkedHashMap.get(obj));
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    }
                    unit = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.man1.com3.ugen.MannorDSLDownloadHandler", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
            jSONObject.put("data", jSONObject2);
            c21509818zt.LIZJ.LIZJ(c21509818zt.LIZIZ);
        }
    }

    public final void LIZ(String str) {
        IComponentView iComponentViewLJIIJ;
        InterfaceC21510018zv interfaceC21510018zv = this.LIZLLL;
        if (interfaceC21510018zv != null && (iComponentViewLJIIJ = interfaceC21510018zv.LJIIJ()) != null) {
            iComponentViewLJIIJ.triggerUGViewFunc(str, null);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.Object r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.mannor.component.ugen.MannorUgenDelegate.LIZJ(java.lang.Object, java.lang.String):void");
    }

    public MannorUgenDelegate(C21505818zF mannorContextHolder, ComponentData componentData, String type) {
        Object objCreateFailure;
        Object obj;
        Intrinsics.checkNotNullParameter(mannorContextHolder, "mannorContextHolder");
        Intrinsics.checkNotNullParameter(componentData, "componentData");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = mannorContextHolder;
        this.LIZIZ = componentData;
        this.LIZJ = type;
        this.LJ = new C21509818zt();
        this.LJFF = LIZIZ();
        if (componentData.getDataModel() != null) {
            Object dataModel = componentData.getDataModel();
            obj = (TemplateData) (dataModel instanceof TemplateData ? dataModel : null);
        } else {
            try {
                objCreateFailure = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<TemplateData>() { // from class: X.1903
                }.getType());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.man1.com3.ugen.MannorUgenDelegate", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            obj = (InterfaceC891803Tt) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure);
            componentData.setDataModel(obj);
        }
        this.LJI = (TemplateData) obj;
    }
}
