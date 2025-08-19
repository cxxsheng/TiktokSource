package com.bytedance.locallife.host.tempo.view;

import X.C02A8;
import X.C0XNL;
import X.C1015280cPz;
import X.C1523420pdZ;
import X.C1910330zhc;
import X.C952350amU;
import Y.AObjectS174S0100000_37;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.evil.EvilView;
import com.bytedance.ies.ugc.aweme.tempo.api.ILoaderDelegate;
import com.bytedance.ies.ugc.aweme.tempo.api.ITempoLoadListener;
import com.bytedance.ies.ugc.aweme.tempo.api.LoadResult;
import com.bytedance.ies.ugc.aweme.tempo.api.LoadStatus;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.Cube;
import com.bytedance.locallife.dito.baseview.RoundFrameLayout;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.manager.DitoUpdateData;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.locallife.host.tempo.plugin.DitoTempoPlugin;
import com.bytedance.locallife.host.tempo.view.DitoTempoView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS118S1200000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public class DitoTempoView<T> extends BaseDitoView<DitoTempoModel<T>> {
    public static int G = -1;
    public static int H = -1;
    public static int I = -1;

    /* renamed from: J, reason: collision with root package name */
    public static int f7997J;
    public static boolean K;
    public boolean A;
    public boolean B;
    public final int C;
    public final Lazy D;
    public final AObjectS174S0100000_37 E;
    public Double F;
    public ILoaderDelegate v;
    public String w;
    public C1523420pdZ x;
    public final DitoTempoView<T>.b y;
    public boolean z;

    public void LJJJJIZL(Map<String, Object> extraDataMap) {
        Intrinsics.checkNotNullParameter(extraDataMap, "extraDataMap");
    }

    public void LJJJJJL() {
    }

    public final ILoaderDelegate getDelegate() {
        return this.v;
    }

    public final C1523420pdZ getMEngineContext() {
        return this.x;
    }

    public final void LJJJJL() {
        if (this.z) {
            return;
        }
        C952350amU.LIZLLL(new Runnable(this) { // from class: X.0zaF
            public CallbackRunnable _d_p;
            public final /* synthetic */ DitoTempoView<T> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                DitoTempoView<T> ditoTempoView = this.a;
                if (ditoTempoView.z) {
                    return;
                }
                ditoTempoView.getDataCenter().LJJJJZI(1, DitoTempoPlugin.f).setValue(new JSONObject());
                DitoViewModel ditoViewModel = ditoTempoView.getDitoViewModel();
                BaseDitoModel model = ditoTempoView.getModel();
                if (model != null) {
                    str = model.LIZIZ.LIZIZ;
                } else {
                    str = null;
                }
                Map<String, Double> map = DitoViewModel.I;
                List<BaseDitoModel<?>> listLJIIZILJ = ditoViewModel.LJIIZILJ(str, null);
                if (listLJIIZILJ != null && !listLJIIZILJ.isEmpty()) {
                    BaseDitoModel<?> baseDitoModel = listLJIIZILJ.get(0);
                    C1910330zhc c1910330zhc = baseDitoModel.LIZIZ;
                    c1910330zhc.getClass();
                    String strLJIIIIZZ = C1910330zhc.LJIIIIZZ(c1910330zhc);
                    CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) ditoViewModel.q).get(strLJIIIIZZ);
                    if (copyOnWriteArrayList != null) {
                        int iIndexOf = copyOnWriteArrayList.indexOf(baseDitoModel);
                        if (iIndexOf < 0) {
                            C1916390zrO c1916390zrO = C1916390zrO.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("index not found,");
                            sb.append(strLJIIIIZZ);
                            sb.append(',');
                            sb.append(baseDitoModel.LIZIZ.LIZIZ);
                            c1916390zrO.e("DitoViewModel", StringBuilderCache.release(sb));
                            return;
                        }
                        int size = listLJIIZILJ.size() + iIndexOf;
                        ArrayList arrayList = new ArrayList();
                        Iterator it = copyOnWriteArrayList.iterator();
                        int i = 0;
                        while (it.hasNext()) {
                            Object next = it.next();
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            } else {
                                if (iIndexOf > i || i >= size) {
                                }
                                i = i2;
                            }
                            arrayList.add(next);
                            i = i2;
                        }
                        List list = CollectionsKt___CollectionsKt.toList(arrayList);
                        copyOnWriteArrayList.clear();
                        if (true ^ list.isEmpty()) {
                            copyOnWriteArrayList.addAll(list);
                        }
                        ditoViewModel.LJJI(CollectionsKt__CollectionsJVMKt.listOf(new DitoUpdateData(strLJIIIIZZ, "remove", iIndexOf, listLJIIZILJ.size())));
                        copyOnWriteArrayList.addAll(iIndexOf, listLJIIZILJ);
                        ditoViewModel.LJJI(CollectionsKt__CollectionsJVMKt.listOf(new DitoUpdateData(strLJIIIIZZ, "loadMore", iIndexOf, listLJIIZILJ.size())));
                    }
                }
            }
        });
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJJI() {
        super.LJJJI();
        getDataCenter().LJJJJLL().observe(this, this.E);
    }

    private final int getPosititonInGroup() {
        C1910330zhc c1910330zhc;
        C1910330zhc c1910330zhc2;
        List<C1910330zhc> list;
        IntRange indices;
        int first;
        int last;
        C1910330zhc c1910330zhc3;
        List<C1910330zhc> list2;
        DitoTempoModel<T> model = getModel();
        if (model != null && (c1910330zhc = model.LIZIZ) != null && (c1910330zhc2 = c1910330zhc.LIZJ) != null && (list = c1910330zhc2.LIZLLL) != null && (indices = CollectionsKt__CollectionsKt.getIndices(list)) != null && (first = indices.getFirst()) <= (last = indices.getLast())) {
            while (true) {
                C1910330zhc c1910330zhc4 = c1910330zhc.LIZJ;
                if (c1910330zhc4 != null && (list2 = c1910330zhc4.LIZLLL) != null) {
                    c1910330zhc3 = list2.get(first);
                } else {
                    c1910330zhc3 = null;
                }
                if (Intrinsics.areEqual(c1910330zhc3, c1910330zhc)) {
                    return first;
                }
                if (first == last) {
                    break;
                }
                first++;
            }
        }
        return -1;
    }

    public final Double LJJJJJ() {
        DitoNode ditoNode;
        Map<String, String> template;
        String str;
        String queryParameter;
        DitoTempoModel<T> model = getModel();
        if (model == null || (ditoNode = model.LIZIZ.LIZ) == null || (template = ditoNode.getTemplate()) == null || (str = template.get("url")) == null || (queryParameter = Uri.parse(str).getQueryParameter("presetHeight")) == null) {
            return null;
        }
        return StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(queryParameter);
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        DitoTempoView<T>.b bVar = this.y;
        bVar.LIZ = DitoTempoView.this.getPosition();
        bVar.LIZIZ = true;
        if (!this.A && this.y.LIZIZ) {
            ILoaderDelegate iLoaderDelegate = this.v;
            if (iLoaderDelegate != null) {
                iLoaderDelegate.LIZLLL();
            }
            this.y.LIZIZ = false;
        }
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onPause() {
        LoadStatus status;
        super.onPause();
        ILoaderDelegate iLoaderDelegate = this.v;
        if (iLoaderDelegate != null) {
            status = iLoaderDelegate.getStatus();
        } else {
            status = null;
        }
        if (status == LoadStatus.LOADED_SUCCESS && !this.y.LIZIZ) {
            ILoaderDelegate iLoaderDelegate2 = this.v;
            if (iLoaderDelegate2 != null) {
                iLoaderDelegate2.LJ();
            }
            this.y.LIZIZ = true;
        }
        this.A = false;
    }

    public final void LJJJJLI() {
        EvilView evilViewRealView;
        ILoaderDelegate iLoaderDelegate = this.v;
        LoadStatus status = null;
        if (iLoaderDelegate != null && (evilViewRealView = iLoaderDelegate.realView()) != null) {
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.uikit_default_title_bar_height) + this.C;
            int screenHeight = UIUtils.getScreenHeight(getContext());
            Rect rect = new Rect();
            if (evilViewRealView.getGlobalVisibleRect(rect) && rect.top > dimensionPixelSize && rect.bottom < screenHeight && (!(~r1))) {
                if (!this.B) {
                    DitoTempoView<T>.b bVar = this.y;
                    bVar.LIZ = DitoTempoView.this.getPosition();
                    bVar.LIZJ = true;
                }
                ILoaderDelegate iLoaderDelegate2 = this.v;
                if (iLoaderDelegate2 != null) {
                    status = iLoaderDelegate2.getStatus();
                }
                if (status == LoadStatus.LOADED_SUCCESS && this.y.LIZJ) {
                    ILoaderDelegate iLoaderDelegate3 = this.v;
                    if (iLoaderDelegate3 != null) {
                        iLoaderDelegate3.LIZ();
                    }
                    this.y.LIZJ = false;
                    this.B = true;
                }
            }
        }
    }

    public final String getBundle() {
        String str;
        Object objCreateFailure;
        DitoNode ditoNode;
        Map<String, String> template;
        DitoTempoModel<T> model = getModel();
        Object obj = null;
        if (model != null && (ditoNode = model.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null) {
            str = template.get("url");
        } else {
            str = null;
        }
        try {
            objCreateFailure = Uri.parse(str).getQueryParameter("bundle");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.hos.tem1.v.dit6", "gbun", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        ILoaderDelegate iLoaderDelegate = this.v;
        if (iLoaderDelegate != null) {
            iLoaderDelegate.LJII();
        }
        this.z = true;
        H = -1;
        I = -1;
        G = -1;
        try {
            if (!K) {
                K = true;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("count", f7997J);
                C1015280cPz.LIZLLL("tempo_loading_count", jSONObject);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.hos.tem1.v.dit6", "rloacoubelea1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        f7997J = 0;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public void onCreate() throws JSONException {
        ILoaderDelegate iLoaderDelegate;
        super.onCreate();
        this.F = LJJJJJ();
        this.x = (C1523420pdZ) getDitoViewModel().A.get(DitoTempoPlugin.e);
        String bundle = getBundle();
        if (bundle == null) {
            bundle = "";
        }
        if (!getDitoViewModel().A.containsKey(bundle)) {
            MutableLiveData mutableLiveDataLJJJJZI = getDataCenter().LJJJJZI(1, "dito_fps_update_property");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", getBundle());
            jSONObject.put("value", true);
            mutableLiveDataLJJJJZI.setValue(jSONObject);
            getDitoViewModel().A.put(bundle, Boolean.TRUE);
        }
        if (this.v == null) {
            C1523420pdZ c1523420pdZ = this.x;
            if (c1523420pdZ != null) {
                iLoaderDelegate = (ILoaderDelegate) ServiceManager.get().getServiceForReal(ILoaderDelegate.class);
                if (iLoaderDelegate != null) {
                    iLoaderDelegate.LJI(c1523420pdZ);
                }
            } else {
                iLoaderDelegate = null;
            }
            this.v = iLoaderDelegate;
            if (iLoaderDelegate != null) {
                iLoaderDelegate.LIZIZ(new ITempoLoadListener(this) { // from class: X.0za4
                    public final /* synthetic */ DitoTempoView<T> LIZ;

                    @Override // com.bytedance.ies.ugc.aweme.tempo.api.ITempoLoadListener
                    public final void onLoadFail() {
                        RoundFrameLayout roundFrameLayout = this.LIZ;
                        ViewGroup.LayoutParams layoutParams = roundFrameLayout.getLayoutParams();
                        if (layoutParams == null || layoutParams.height != -2) {
                            ViewGroup.LayoutParams layoutParams2 = roundFrameLayout.getLayoutParams();
                            if (layoutParams2 != null) {
                                layoutParams2.height = -2;
                            }
                            roundFrameLayout.requestLayout();
                        }
                        DitoTempoView<T> ditoTempoView = this.LIZ;
                        ditoTempoView.getClass();
                        ThreadPoolHelper.getIOExecutor().submit(new RunnableC1905640za3(ditoTempoView, "tempo load fail", "tempo_load_fail"));
                    }

                    {
                        this.LIZ = this;
                    }

                    @Override // com.bytedance.ies.ugc.aweme.tempo.api.ITempoLoadListener
                    public final void onLoadFail(LoadResult loadResult) {
                        Intrinsics.checkNotNullParameter(loadResult, "loadResult");
                    }

                    @Override // com.bytedance.ies.ugc.aweme.tempo.api.ITempoLoadListener
                    public final void LIZ(JSONObject metricsInfo) {
                        String str;
                        Intrinsics.checkNotNullParameter(metricsInfo, "metricsInfo");
                        this.LIZ.LJJJJJL();
                        final DitoTempoView<T> ditoTempoView = this.LIZ;
                        TimonTransmit.android_view_View_post(ditoTempoView, new Runnable() { // from class: X.0za6
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                DitoTempoView<Object> ditoTempoView2 = ditoTempoView;
                                if (ditoTempoView2.A && ditoTempoView2.y.LIZ == ditoTempoView2.getPosition() && ditoTempoView.isShown() && ditoTempoView.getGlobalVisibleRect(new Rect())) {
                                    DitoTempoView<Object> ditoTempoView3 = ditoTempoView;
                                    if (ditoTempoView3.y.LIZIZ) {
                                        ILoaderDelegate iLoaderDelegate2 = ditoTempoView3.v;
                                        if (iLoaderDelegate2 != null) {
                                            iLoaderDelegate2.LIZLLL();
                                        }
                                        ditoTempoView3.y.LIZIZ = false;
                                    }
                                    ditoTempoView.LJJJJLI();
                                }
                            }
                        });
                        DitoTempoView.f7997J--;
                        DitoTempoView<T> ditoTempoView2 = this.LIZ;
                        ditoTempoView2.getClass();
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("bundle", ditoTempoView2.getBundle());
                            jSONObject2.put("maxDepth", DitoTempoView.H);
                            if (DitoTempoView.I > DitoTempoView.G) {
                                str = "down";
                            } else {
                                str = "up";
                            }
                            jSONObject2.put("direction", str);
                            C1015280cPz.LIZLLL("tempo_list_glance", jSONObject2);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.lo.hos.tem1.v.dit6", "rtem8gla", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                        DitoTempoView<T> ditoTempoView3 = this.LIZ;
                        ditoTempoView3.getClass();
                        ThreadPoolHelper.getIOExecutor().submit(new RunnableC1905640za3(ditoTempoView3, null, null));
                    }

                    @Override // com.bytedance.ies.ugc.aweme.tempo.api.ITempoLoadListener
                    public final void onLoadSuccess(String str, LoadResult loadResult, JSONObject metricsInfo) {
                        Intrinsics.checkNotNullParameter(loadResult, "loadResult");
                        Intrinsics.checkNotNullParameter(metricsInfo, "metricsInfo");
                    }
                });
            }
        }
        if (this.v != null) {
            this.F = LJJJJJ();
        }
        if (!((Boolean) this.D.getValue()).booleanValue()) {
            LJJJJL();
        }
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIL() throws JSONException {
        DitoNode ditoNode;
        Map<String, String> template;
        String str;
        Object value;
        String str2;
        Object objEmptyMap;
        Object objCreateFailure;
        boolean z;
        EvilView evilViewRealView;
        Integer value2;
        Set<String> queryParameterNames;
        String str3;
        DitoNode ditoNode2;
        Map<String, String> template2;
        Object objLIZJ;
        super.LJJIL();
        getDataCenter().LJJJJLL().observe(this, this.E);
        this.B = false;
        G = I;
        int position = getPosition();
        I = position;
        H = Math.max(H, position);
        BaseDitoModel model = getModel();
        if (model != null) {
            model.LIZLLL = ((Boolean) this.D.getValue()).booleanValue();
        }
        BaseDitoModel model2 = getModel();
        if (model2 != null && (ditoNode = model2.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null && (str = template.get("url")) != null && this.v != null) {
            String str4 = this.w;
            DitoTempoModel ditoTempoModel = (DitoTempoModel) getModel();
            if (ditoTempoModel != null) {
                value = ditoTempoModel.LJIIIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            } else {
                value = null;
            }
            if (!Intrinsics.areEqual(str4, value)) {
                DitoTempoModel ditoTempoModel2 = (DitoTempoModel) getModel();
                if (ditoTempoModel2 != null) {
                    Object value3 = ditoTempoModel2.LJIIIZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                    str2 = (String) value3;
                } else {
                    str2 = null;
                }
                this.w = str2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                BaseDitoModel model3 = getModel();
                if (model3 != null && (objLIZJ = model3.LIZJ()) != null) {
                    Gson gsonLIZIZ = C02A8.LIZIZ();
                    try {
                        Object objFromJson = gsonLIZIZ.fromJson(GsonProtectorUtils.toJson(gsonLIZIZ, objLIZJ), new TypeToken<Map<String, Object>>() { // from class: X.01li
                        }.getType());
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "{\n        gson.fromJson(…nString, typeToken)\n    }");
                        objEmptyMap = (Map) objFromJson;
                        if (objEmptyMap == null) {
                            objEmptyMap = MapsKt__MapsKt.emptyMap();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.com.ext2.MapExtKt", "tma", "java/lang/Exception", ProfileManager.VERSION);
                        objEmptyMap = new LinkedHashMap();
                    }
                } else {
                    objEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                linkedHashMap.putAll(objEmptyMap);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                String str5 = getDitoViewModel().z.get("dito_trace_session_id");
                if (str5 == null) {
                    str5 = "";
                }
                linkedHashMap2.put("sessionID", str5);
                linkedHashMap2.put("position", Integer.valueOf(getPosititonInGroup() + 1));
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                linkedHashMap2.put("componentID", string);
                JSONObject jSONObject = new JSONObject();
                try {
                    DitoTempoModel ditoTempoModel3 = (DitoTempoModel) getModel();
                    if (ditoTempoModel3 != null && (ditoNode2 = ditoTempoModel3.LIZIZ.LIZ) != null && (template2 = ditoNode2.getTemplate()) != null) {
                        str3 = template2.get("url");
                    } else {
                        str3 = null;
                    }
                    objCreateFailure = Uri.parse(str3);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.hos.tem1.v.dit6", "gep", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                Uri uri = (Uri) objCreateFailure;
                if (uri != null && (queryParameterNames = uri.getQueryParameterNames()) != null) {
                    for (String str6 : queryParameterNames) {
                        String queryParameter = uri.getQueryParameter(str6);
                        if (queryParameter == null) {
                            queryParameter = "";
                        }
                        jSONObject.put(str6, queryParameter);
                    }
                }
                linkedHashMap2.put("queryItems", jSONObject);
                String strLJIL = HostServiceUtilsKt.LJIIL().LJIL(getDitoViewModel().a);
                if (strLJIL != null) {
                    linkedHashMap2.put("btm_page_id", strLJIL);
                }
                LJJJJIZL(linkedHashMap2);
                linkedHashMap.put("__extraData", linkedHashMap2);
                ILoaderDelegate iLoaderDelegate = this.v;
                if (iLoaderDelegate != null) {
                    iLoaderDelegate.config(new ALambdaS118S1200000_37(str, (String) linkedHashMap, (Map<String, ? extends Object>) this, 6));
                }
                Cube.LIZ(str, linkedHashMap, 0, 20);
                this.A = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("加载时：");
                if (getDataCenter().LJJJJZ().getValue() == null || ((value2 = getDataCenter().LJJJJZ().getValue()) != null && value2.intValue() == 0)) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                StringBuilderCache.release(sb);
                ILoaderDelegate iLoaderDelegate2 = this.v;
                if (iLoaderDelegate2 != null) {
                    iLoaderDelegate2.load();
                }
                ILoaderDelegate iLoaderDelegate3 = this.v;
                if (iLoaderDelegate3 != null && (evilViewRealView = iLoaderDelegate3.realView()) != null && evilViewRealView.getParent() == null) {
                    addView(evilViewRealView);
                }
                f7997J++;
                K = false;
            }
        }
    }

    public final void setDelegate(ILoaderDelegate iLoaderDelegate) {
        this.v = iLoaderDelegate;
    }

    public final void setMEngineContext(C1523420pdZ c1523420pdZ) {
        this.x = c1523420pdZ;
    }

    public final class b {
        public int LIZ = 0;
        public boolean LIZIZ = false;
        public boolean LIZJ = false;

        public b() {
        }
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.hos.tem1.v.dit6", "com_bytedance_locallife_host_tempo_view_DitoTempoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DitoTempoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.y = new b();
        this.A = true;
        this.C = StatusBarUtils.getStatusBarHeight(context);
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37((DitoTempoView) this, 192));
        this.E = new AObjectS174S0100000_37(this, 32);
    }
}
