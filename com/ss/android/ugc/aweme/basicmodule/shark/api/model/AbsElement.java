package com.ss.android.ugc.aweme.basicmodule.shark.api.model;

import X.AbstractC992620bpR;
import X.C0WXG;
import X.C1907590zdC;
import X.C993420bqj;
import X.C993500bqr;
import X.InterfaceC993400bqh;
import X.InterfaceC993450bqm;
import X.InterfaceC993510bqs;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.View;
import android.view.Window;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.AbsoluteLayout;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public abstract class AbsElement<T extends View> {
    public boolean LIZ;
    public AbsElement<?> LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public WeakReference<T> LJII;
    public AbstractC992620bpR LJIIIZ;
    public boolean LJIIL;
    public final List<InterfaceC993400bqh> LIZIZ = new CopyOnWriteArrayList();
    public final Map<String, List<C0WXG>> LJFF = new LinkedHashMap();
    public final Map<String, Map<String, String>> LJI = new LinkedHashMap();
    public final List<InterfaceC993450bqm> LJIIIIZZ = new ArrayList();
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23((AbsElement) this, 182));
    public final Map<String, Object> LJIIJJI = new LinkedHashMap();

    public abstract void LIZ(T t2);

    public abstract T LIZLLL(Context context);

    public void LIZIZ() {
        ((LinkedHashMap) this.LJFF).clear();
    }

    public final String LJFF() {
        String str = (String) LJ("id");
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String LJII() {
        Object objLJ = LJ("display");
        if (objLJ == null) {
            objLJ = "flex";
        }
        return (String) objLJ;
    }

    public final Map<String, String> LJIILIIL() {
        return (Map) LJ("unique");
    }

    public final String LJIILL() {
        String str = (String) LJ("type");
        if (str == null) {
            return "";
        }
        return str;
    }

    public final T LJIILLIIL() {
        WeakReference<T> weakReference = this.LJII;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final boolean LJIIZILJ() {
        AbstractC992620bpR abstractC992620bpR = this.LJIIIZ;
        if ((abstractC992620bpR == null || !abstractC992620bpR.LJFF) && !this.LJIIL) {
            return false;
        }
        return true;
    }

    public final int LJI() {
        Object objLJ = LJ("cardType");
        Integer num = InterfaceC993510bqs.LIZ;
        if (objLJ == null) {
            objLJ = num;
        }
        return ((Number) objLJ).intValue();
    }

    public final float LJIIIIZZ() {
        Float f = (Float) LJ("flex");
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    public final float LJIIIZ() {
        Float f = (Float) LJ("flex-basis-percent");
        if (f != null) {
            return f.floatValue();
        }
        return -1.0f;
    }

    public final int LJIIJ() {
        Object objLJ = LJ("height");
        if (objLJ == null) {
            objLJ = -2;
        }
        return ((Number) objLJ).intValue();
    }

    public final Rect LJIIJJI() {
        Object objLJ = LJ("margin");
        Rect rect = new Rect();
        if (objLJ == null) {
            objLJ = rect;
        }
        return (Rect) objLJ;
    }

    public final Rect LJIIL() {
        Object objLJ = LJ("padding");
        Rect rect = new Rect();
        if (objLJ == null) {
            objLJ = rect;
        }
        return (Rect) objLJ;
    }

    public final int LJIILJJIL() {
        Object objLJ = LJ("width");
        if (objLJ == null) {
            objLJ = -2;
        }
        return ((Number) objLJ).intValue();
    }

    public void LJIJ() {
        Iterator<InterfaceC993450bqm> it = this.LJIIIIZZ.iterator();
        while (it.hasNext()) {
            it.next().LIZJ(this);
        }
    }

    public void LJIJI() {
        View viewLJIILLIIL = LJIILLIIL();
        if (viewLJIILLIIL != null) {
            ViewExtensionsKt.LJIIIZ(viewLJIILLIIL);
        }
        Iterator<InterfaceC993450bqm> it = this.LJIIIIZZ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(this);
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\nid: ");
        sb.append(LJFF());
        sb.append("\ntype: ");
        sb.append(LJIILL());
        sb.append("\ncardType: ");
        sb.append(LJI());
        sb.append("\nisFlexItem: ");
        sb.append(this.LIZLLL);
        sb.append("\nisGridItem: ");
        sb.append(this.LJ);
        sb.append("\nattrs: ");
        sb.append(this.LJIIJJI);
        sb.append("\n}\n");
        return StringBuilderCache.release(sb);
    }

    public final void LJIJJLI(Function1<? super Map<String, Object>, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(this.LJIIJJI);
    }

    public final <T1> T1 LJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        T1 t1 = (T1) ((LinkedHashMap) this.LJIIJJI).get(key);
        if (t1 == null) {
            return null;
        }
        return t1;
    }

    public void LJIJJ(T view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Iterator<InterfaceC993450bqm> it = this.LJIIIIZZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(this, view);
        }
    }

    public final void LJIL(boolean z) {
        if (this.LIZ != z) {
            this.LIZ = z;
            Iterator<InterfaceC993400bqh> it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZ(this.LIZ);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement] */
    /* JADX WARN: Type inference failed for: r1v16, types: [X.0bpQ] */
    public final T LIZJ(Context context) throws Exception {
        View viewLJIILLIIL;
        ?? r1;
        Context context2 = context;
        final ?? r0 = "context";
        Intrinsics.checkNotNullParameter(context2, "context");
        try {
            r0 = this;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (r0.LJIIZILJ() && r0.LJIILLIIL() != null) {
                if (r0.LJIILLIIL() instanceof AbsoluteLayout) {
                    View viewLJIILLIIL2 = r0.LJIILLIIL();
                    if (viewLJIILLIIL2 != null) {
                        ViewExtensionsKt.LJIIIZ(viewLJIILLIIL2);
                    }
                    viewLJIILLIIL = (T) r0.LIZLLL(context2);
                } else {
                    viewLJIILLIIL = r0.LJIILLIIL();
                    Intrinsics.checkNotNull(viewLJIILLIIL);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reuse view ");
                sb.append(viewLJIILLIIL);
                sb.append(" for ");
                sb.append(r0.LJFF());
                StringBuilderCache.release(sb);
                ViewExtensionsKt.LJIIIZ(viewLJIILLIIL);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("create new view for ");
                sb2.append(r0.LJFF());
                StringBuilderCache.release(sb2);
                viewLJIILLIIL = (T) r0.LIZLLL(context2);
            }
            if (!(context2 instanceof Activity)) {
                context2 = null;
            }
            Activity activity = (Activity) context2;
            if (activity != null && C993500bqr.LIZ(r0)) {
                final View viewLJIILLIIL3 = r0.LJIILLIIL();
                Window window = activity.getWindow();
                Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
                final C1907590zdC c1907590zdC = new C1907590zdC("nearby_diamond", viewLJIILLIIL, window, 0L, 50, 0.0f, false, null, false, 2024);
                final View view = viewLJIILLIIL;
                c1907590zdC.LIZ(new FmpCallback() { // from class: X.0blI
                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    public final boolean canStartCalculate() {
                        return FmpCallback.DefaultImpls.canStartCalculate(this);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    public final String getViewGroupName(View view2) {
                        return FmpCallback.DefaultImpls.getViewGroupName(this, view2);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    @Deprecated(level = DeprecationLevel.WARNING, message = "not recommend", replaceWith = @ReplaceWith(expression = "View#setTag(R.id.poi_dynamic_fmp_invalid_view_mark,true)", imports = {}))
                    public final boolean isViewValid(View view2) {
                        return FmpCallback.DefaultImpls.isViewValid(this, view2);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    public final boolean needCalculateCardFmp(View view2) {
                        return FmpCallback.DefaultImpls.needCalculateCardFmp(this, view2);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    public final void onFmpResult(FmpCallback.Type type, long j, long j2, FmpCallback.Metrics metrics) throws JSONException {
                        String str;
                        Intrinsics.checkNotNullParameter(type, "type");
                        Intrinsics.checkNotNullParameter(metrics, "metrics");
                        FmpCallback.DefaultImpls.onFmpResult(this, type, j, j2, metrics);
                        if (type == FmpCallback.Type.Normal) {
                            JSONObject jSONObject = new JSONObject();
                            AbsElement<View> absElement = r0;
                            View view2 = view;
                            View view3 = viewLJIILLIIL3;
                            jSONObject.put("id", absElement.LJFF());
                            jSONObject.put("duration", j);
                            jSONObject.put("calculate_time", metrics.LIZ);
                            jSONObject.put("calculate_count", metrics.LIZIZ);
                            if (Intrinsics.areEqual(view2, view3)) {
                                str = ProfileManager.VERSION;
                            } else {
                                str = "0";
                            }
                            jSONObject.put("is_reuse", str);
                            C993420bqj.LIZ("nearby_diamond_dsl_card_fmp", jSONObject);
                        }
                        c1907590zdC.LIZJ();
                    }

                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    public final void onCardStateChange(View view2, boolean z, boolean z2, long j, long j2) {
                        FmpCallback.DefaultImpls.onCardStateChange(this, view2, z, z2, j, j2);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    public final void onCalculateLayoutChange(long j, long j2, int i, int i2, int i3, int i4, float f, float f2, boolean z) {
                        FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, i, i2, i3, i4, f, f2, z);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    public final void onCalculateLayoutChange(long j, long j2, byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, float f, float f2, boolean z, DiffResult diffResult) {
                        FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, bArr, bArr2, i, i2, i3, i4, f, f2, z, diffResult);
                    }
                });
                c1907590zdC.LIZIZ();
            }
            r0.LJIJJ(viewLJIILLIIL);
            if (C993500bqr.LIZ(r0)) {
                C993420bqj.LIZJ(SystemClock.elapsedRealtime() - jElapsedRealtime, "perf_create_card_view", r0.LJFF(), r0.LJIILL(), true);
            }
            if (!Intrinsics.areEqual(r0.LJIILLIIL(), viewLJIILLIIL)) {
                r0.LJII = new WeakReference<>(viewLJIILLIIL);
                AbstractC992620bpR abstractC992620bpR = r0.LJIIIZ;
                if (abstractC992620bpR != null && (r1 = abstractC992620bpR.LJII) != 0) {
                    r1.LIZIZ(r0, viewLJIILLIIL);
                }
            }
            View v = viewLJIILLIIL;
            Intrinsics.checkNotNullParameter(v, "v");
            return (T) viewLJIILLIIL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sha1.api.mo.abs120", "cv", "java/lang/Exception", ProfileManager.VERSION);
            Pair[] pairArr = new Pair[2];
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            pairArr[0] = TuplesKt.to("errorMsg", message);
            pairArr[1] = TuplesKt.to("type", r0.LJIILL());
            SharkMobHelper.LIZJ("create_view_failed", "", "", MapsKt__MapsKt.mapOf(pairArr));
            throw e;
        }
    }
}
