package com.bytedance.locallife.dito.model;

import X.C1910330zhc;
import X.C1910780ziL;
import X.C1912220zkf;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoActionModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public abstract class BaseDitoModel<T> {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final DitoViewModel LIZ;
    public final C1910330zhc LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public final Map<String, Object> LJ;
    public Object LJFF;
    public C1910780ziL LJI;
    public final Map<String, Object> LJII;

    public void LJII() {
    }

    public void LJIIIIZZ(int i) {
    }

    public final T LIZJ() {
        T t2;
        DitoNode ditoNode = this.LIZIZ.LIZ;
        if (ditoNode == null || (t2 = (T) ditoNode.getRawData()) == null) {
            return null;
        }
        return t2;
    }

    public void LJI() {
        this.LIZ.g.LJJJLIIL().setValue(this);
        C1912220zkf.LJIILJJIL(this.LIZ, 0L, new ALambdaS868S0100000_37(this, 178));
    }

    public String LJFF() {
        String subType;
        DitoNode ditoNode = this.LIZIZ.LIZ;
        if (ditoNode != null && ditoNode.isStickNode()) {
            return this.LIZIZ.LIZIZ;
        }
        DitoNode ditoNode2 = this.LIZIZ.LIZ;
        if (ditoNode2 != null && (subType = ditoNode2.getSubType()) != null) {
            return subType;
        }
        return "";
    }

    public final Object LJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((LinkedHashMap) this.LJII).get(key);
    }

    public Object LIZ(JsonObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return GsonProtectorUtils.fromJson(this.LIZ.f7976m, (JsonElement) data, LIZLLL(getClass()));
    }

    public final List<DitoActionModel> LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        DitoNode ditoNode = this.LIZIZ.LIZ;
        if (ditoNode != null) {
            return ditoNode.getActions(eventName);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Class LIZLLL(java.lang.Class r3) {
        /*
            java.lang.String r0 = "modelClass"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.reflect.Type r1 = r3.getGenericSuperclass()
            boolean r0 = r1 instanceof java.lang.reflect.ParameterizedType
            r2 = 0
            if (r0 == 0) goto L38
            java.lang.reflect.ParameterizedType r1 = (java.lang.reflect.ParameterizedType) r1
            if (r1 == 0) goto L38
            java.lang.reflect.Type[] r1 = r1.getActualTypeArguments()
            if (r1 == 0) goto L38
            r0 = 0
            r1 = r1[r0]
            if (r1 != 0) goto L30
        L1d:
            java.lang.Class r0 = r3.getSuperclass()
            if (r0 == 0) goto L30
            java.lang.Class r1 = r3.getSuperclass()
            java.lang.String r0 = "modelClass.superclass"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Class r1 = LIZLLL(r1)
        L30:
            boolean r0 = r1 instanceof java.lang.Class
            if (r0 == 0) goto L37
            r2 = r1
            java.lang.Class r2 = (java.lang.Class) r2
        L37:
            return r2
        L38:
            r1 = r2
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.dito.model.BaseDitoModel.LIZLLL(java.lang.Class):java.lang.Class");
    }

    public final void LJIIIZ(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJII.put(key, value);
    }

    public BaseDitoModel(DitoViewModel viewModel, C1910330zhc treeNode) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        this.LIZ = viewModel;
        this.LIZIZ = treeNode;
        this.LIZJ = -1;
        this.LIZLLL = true;
        this.LJ = new LinkedHashMap();
        this.LJI = new C1910780ziL();
        this.LJII = new LinkedHashMap();
    }
}
