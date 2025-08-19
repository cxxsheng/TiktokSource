package com.ss.android.ugc.aweme.newdetail.component;

import X.C0XNL;
import X.C1002310c54;
import X.C1015870cQw;
import X.C1523420pdZ;
import X.C1910320zhb;
import X.C488301oU;
import Y.AObjectS174S0100000_37;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.cube.Cube;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.manager.DitoUpdateData;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.evil.EvilView;
import com.bytedance.ies.ugc.aweme.tempo.api.ILoaderDelegate;
import com.bytedance.ies.ugc.aweme.tempo.api.ITempoLoadListener;
import com.bytedance.ies.ugc.aweme.tempo.api.LoadResult;
import com.bytedance.ies.ugc.aweme.tempo.api.LoadStatus;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.dito.plugin.DitoTempoPlugin;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.newdetail.component.DitoTempoView;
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
    public static int f11424J;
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

    public void LJJJJZI(Map<String, Object> extraDataMap) {
        Intrinsics.checkNotNullParameter(extraDataMap, "extraDataMap");
    }

    public void LJJJLZIJ() {
    }

    public final ILoaderDelegate getDelegate() {
        return this.v;
    }

    public final C1523420pdZ getMEngineContext() {
        return this.x;
    }

    public final boolean LJJJLL() {
        return ((Boolean) this.D.getValue()).booleanValue();
    }

    public final void LJJJZ() {
        if (this.z) {
            return;
        }
        ThreadUtils.runOnUiThread(new Runnable(this) { // from class: X.0zaK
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
                ditoTempoView.getDataCenter().LJJJJZ(1, DitoTempoPlugin.f).setValue(new JSONObject());
                DitoViewModel ditoViewModel = ditoTempoView.getDitoViewModel();
                BaseDitoModel model = ditoTempoView.getModel();
                if (model != null) {
                    str = model.LIZIZ.LIZIZ;
                } else {
                    str = null;
                }
                List<BaseDitoModel<?>> listLJIILL = ditoViewModel.LJIILL(str, null);
                if (listLJIILL != null && !listLJIILL.isEmpty()) {
                    BaseDitoModel<?> baseDitoModel = listLJIILL.get(0);
                    C1910320zhb c1910320zhb = baseDitoModel.LIZIZ;
                    c1910320zhb.getClass();
                    String strLJIIJ = C1910320zhb.LJIIJ(c1910320zhb);
                    CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) ditoViewModel.r).get(strLJIIJ);
                    if (copyOnWriteArrayList != null) {
                        int iIndexOf = copyOnWriteArrayList.indexOf(baseDitoModel);
                        if (iIndexOf < 0) {
                            C1916670zrq c1916670zrq = C1916670zrq.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("index not found,");
                            sb.append(strLJIIJ);
                            sb.append(',');
                            sb.append(baseDitoModel.LIZIZ.LIZIZ);
                            c1916670zrq.e("DitoViewModel", StringBuilderCache.release(sb));
                            return;
                        }
                        int size = listLJIILL.size() + iIndexOf;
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
                        ditoViewModel.LJIJJLI(CollectionsKt__CollectionsJVMKt.listOf(new DitoUpdateData(strLJIIJ, "remove", iIndexOf, listLJIILL.size())));
                        copyOnWriteArrayList.addAll(iIndexOf, listLJIILL);
                        ditoViewModel.LJIJJLI(CollectionsKt__CollectionsJVMKt.listOf(new DitoUpdateData(strLJIIJ, "loadMore", iIndexOf, listLJIILL.size())));
                    }
                }
            }
        });
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public void LJJJJJL() {
        super.LJJJJJL();
        getDataCenter().LJJJJLI().observe(this, this.E);
    }

    public final void LJJLI() {
        if (!this.y.LIZIZ) {
            ILoaderDelegate iLoaderDelegate = this.v;
            if (iLoaderDelegate != null) {
                iLoaderDelegate.LJ();
            }
            this.y.LIZIZ = true;
        }
    }

    public final void LJJLIIIIJ() {
        if (this.y.LIZIZ) {
            ILoaderDelegate iLoaderDelegate = this.v;
            if (iLoaderDelegate != null) {
                iLoaderDelegate.LIZLLL();
            }
            this.y.LIZIZ = false;
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        DitoTempoView<T>.b bVar = this.y;
        bVar.LIZ = DitoTempoView.this.getPosition();
        bVar.LIZIZ = true;
        if (!this.A) {
            LJJLIIIIJ();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onPause() {
        LoadStatus status;
        super.onPause();
        ILoaderDelegate iLoaderDelegate = this.v;
        if (iLoaderDelegate != null) {
            status = iLoaderDelegate.getStatus();
        } else {
            status = null;
        }
        if (status == LoadStatus.LOADED_SUCCESS) {
            LJJLI();
        }
        this.A = false;
    }

    private final int getPosititonInGroup() {
        C1910320zhb c1910320zhb;
        C1910320zhb c1910320zhb2;
        List<C1910320zhb> list;
        IntRange indices;
        int first;
        int last;
        C1910320zhb c1910320zhb3;
        List<C1910320zhb> list2;
        DitoTempoModel<T> model = getModel();
        if (model != null && (c1910320zhb = model.LIZIZ) != null && (c1910320zhb2 = c1910320zhb.LIZJ) != null && (list = c1910320zhb2.LIZLLL) != null && (indices = CollectionsKt__CollectionsKt.getIndices(list)) != null && (first = indices.getFirst()) <= (last = indices.getLast())) {
            while (true) {
                C1910320zhb c1910320zhb4 = c1910320zhb.LIZJ;
                if (c1910320zhb4 != null && (list2 = c1910320zhb4.LIZLLL) != null) {
                    c1910320zhb3 = list2.get(first);
                } else {
                    c1910320zhb3 = null;
                }
                if (Intrinsics.areEqual(c1910320zhb3, c1910320zhb)) {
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

    public final Double LJJJLIIL() {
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

    public final void LJJL() {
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
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.new1.com3.dit6", "gbun", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public void onDestroy() {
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
                jSONObject.put("count", f11424J);
                C1002310c54.LIZLLL("tempo_loading_count", jSONObject);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.new1.com3.dit6", "rloacoubelea1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        f11424J = 0;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public void onCreate() {
        ILoaderDelegate iLoaderDelegate;
        super.onCreate();
        this.F = LJJJLIIL();
        this.x = (C1523420pdZ) getDitoViewModel().z.get(DitoTempoPlugin.e);
        String bundle = getBundle();
        if (bundle == null) {
            bundle = "";
        }
        if (!getDitoViewModel().z.containsKey(bundle)) {
            MutableLiveData mutableLiveDataLJJJJZ = getDataCenter().LJJJJZ(1, "dito_fps_update_property");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", getBundle());
            jSONObject.put("value", true);
            mutableLiveDataLJJJJZ.setValue(jSONObject);
            getDitoViewModel().z.put(bundle, Boolean.TRUE);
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
                iLoaderDelegate.LIZIZ(new ITempoLoadListener(this) { // from class: X.0za5
                    public final /* synthetic */ DitoTempoView<T> LIZ;

                    @Override // com.bytedance.ies.ugc.aweme.tempo.api.ITempoLoadListener
                    public final void onLoadFail() {
                        FrameLayout frameLayout = this.LIZ;
                        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                        if (layoutParams == null || layoutParams.height != -2) {
                            ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
                            if (layoutParams2 != null) {
                                layoutParams2.height = -2;
                            }
                            frameLayout.requestLayout();
                        }
                        DitoTempoView<T> ditoTempoView = this.LIZ;
                        ditoTempoView.getClass();
                        ThreadPoolHelper.getIOExecutor().submit(new RunnableC1905790zaI(ditoTempoView, "tempo load fail", "tempo_load_fail"));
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
                        this.LIZ.LJJJLZIJ();
                        final DitoTempoView<T> ditoTempoView = this.LIZ;
                        TimonTransmit.android_view_View_post(ditoTempoView, new Runnable() { // from class: X.0zaG
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                DitoTempoView<Object> ditoTempoView2 = ditoTempoView;
                                if (ditoTempoView2.A && ditoTempoView2.y.LIZ == ditoTempoView2.getPosition() && ditoTempoView.isShown() && ditoTempoView.getGlobalVisibleRect(new Rect())) {
                                    ditoTempoView.LJJLIIIIJ();
                                    ditoTempoView.LJJL();
                                }
                            }
                        });
                        DitoTempoView.f11424J--;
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
                            C1002310c54.LIZLLL("tempo_list_glance", jSONObject2);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.new1.com3.dit6", "rtem8gla", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                        DitoTempoView<T> ditoTempoView3 = this.LIZ;
                        ditoTempoView3.getClass();
                        ThreadPoolHelper.getIOExecutor().submit(new RunnableC1905790zaI(ditoTempoView3, null, null));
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
            this.F = LJJJLIIL();
        }
        if (!LJJJLL()) {
            LJJJZ();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public void LJJJJI() throws JSONException {
        DitoNode ditoNode;
        Map<String, String> template;
        String str;
        Object value;
        String str2;
        Map<String, Object> mapEmptyMap;
        Object objCreateFailure;
        boolean z;
        EvilView evilViewRealView;
        Integer value2;
        Set<String> queryParameterNames;
        String str3;
        DitoNode ditoNode2;
        Map<String, String> template2;
        Object objLIZJ;
        super.LJJJJI();
        getDataCenter().LJJJJLI().observe(this, this.E);
        this.B = false;
        G = I;
        int position = getPosition();
        I = position;
        H = Math.max(H, position);
        BaseDitoModel model = getModel();
        if (model != null) {
            model.LIZJ = LJJJLL();
        }
        BaseDitoModel model2 = getModel();
        if (model2 != null && (ditoNode = model2.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null && (str = template.get("url")) != null && this.v != null) {
            String str4 = this.w;
            DitoTempoModel ditoTempoModel = (DitoTempoModel) getModel();
            if (ditoTempoModel != null) {
                value = ditoTempoModel.LJIIIIZZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            } else {
                value = null;
            }
            if (!Intrinsics.areEqual(str4, value)) {
                DitoTempoModel ditoTempoModel2 = (DitoTempoModel) getModel();
                if (ditoTempoModel2 != null) {
                    Object value3 = ditoTempoModel2.LJIIIIZZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                    str2 = (String) value3;
                } else {
                    str2 = null;
                }
                this.w = str2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                BaseDitoModel model3 = getModel();
                if (model3 == null || (objLIZJ = model3.LIZJ()) == null || (mapEmptyMap = C488301oU.LIZLLL(objLIZJ)) == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                linkedHashMap.putAll(mapEmptyMap);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                String str5 = getDitoViewModel().y.get("dito_trace_session_id");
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
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.new1.com3.dit6", "gep", "java/lang/Throwable", ProfileManager.VERSION);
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
                String strLJFF = C1015870cQw.LJFF(getDitoViewModel().a);
                if (strLJFF != null) {
                    linkedHashMap2.put("btm_page_id", strLJFF);
                }
                LJJJJZI(linkedHashMap2);
                linkedHashMap.put("__extraData", linkedHashMap2);
                ILoaderDelegate iLoaderDelegate = this.v;
                if (iLoaderDelegate != null) {
                    iLoaderDelegate.config(new ALambdaS118S1200000_37(str, (String) this, (Map) linkedHashMap, (Map<String, ? extends Object>) 12));
                }
                Cube.LIZ(str, linkedHashMap, 0, 20);
                this.A = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("加载时：");
                if (getDataCenter().LJJJJLL().getValue() == null || ((value2 = getDataCenter().LJJJJLL().getValue()) != null && value2.intValue() == 0)) {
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
                f11424J++;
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

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.dit6", "com_ss_android_ugc_aweme_newdetail_component_DitoTempoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37((DitoTempoView) this, 354));
        this.E = new AObjectS174S0100000_37(this, 60);
    }
}
