package com.bytedance.locallife.tempo2.jsb;

import X.C1521110pZq;
import X.C1906070zak;
import android.content.Context;
import android.view.View;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.utils.ApplicationUtil;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.vmruntime.impl.bridge.TempoBaseModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TempoDitoModule extends TempoBaseModule {
    public static final C1906070zak Companion = new Object() { // from class: X.0zak
    };
    public final TempoView tempoView;

    public final DitoViewModel getDitoViewModel() {
        DitoViewModel ditoViewModel;
        Object obj = this.mParam;
        if ((obj instanceof DitoViewModel) && (ditoViewModel = (DitoViewModel) obj) != null) {
            return ditoViewModel;
        }
        View view = this.tempoView;
        while (view != null) {
            if (view instanceof BaseDitoView) {
                BaseDitoView baseDitoView = (BaseDitoView) view;
                if (baseDitoView.ditoViewModel == null) {
                    return null;
                }
                return baseDitoView.getDitoViewModel();
            }
            Object parent = view.getParent();
            if (!(parent instanceof View)) {
                break;
            }
            view = (View) parent;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x00a2, code lost:
    
        if (kotlin.Unit.INSTANCE == null) goto L10;
     */
    @com.bytedance.vmsdk.jsbridge.JSMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.vmsdk.jsbridge.utils.WritableMap getDitoContainerSize(java.lang.String r14) {
        /*
            r13 = this;
            java.lang.String r0 = "containerType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            com.bytedance.vmsdk.jsbridge.utils.JavaOnlyMap r6 = new com.bytedance.vmsdk.jsbridge.utils.JavaOnlyMap
            r6.<init>()
            java.lang.String r12 = "width"
            r0 = -1
            r6.putInt(r12, r0)
            java.lang.String r10 = "height"
            r6.putInt(r10, r0)
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r9 = r13.getDitoViewModel()
            java.lang.String r5 = "msg"
            r7 = 0
            java.lang.String r8 = " no match view container"
            java.lang.String r4 = "getDitoContainerSize: "
            java.lang.String r3 = "DitoLynxContextModel"
            java.lang.String r2 = "code"
            if (r9 == 0) goto La4
            com.bytedance.locallife.dito.core.DitoFragment r0 = r9.a
            java.util.Map r11 = r0.UV()
            com.bytedance.locallife.dito.core.DitoFragment r0 = r9.a
            android.view.View r1 = r0.getView()
            java.lang.String r0 = "page"
            r11.put(r0, r1)
            java.lang.Object r11 = r11.get(r14)
            android.view.View r11 = (android.view.View) r11
            if (r11 == 0) goto L62
            int r0 = r11.getWidth()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 1
            int r0 = r13.sizeAdapter(r0, r1)
            r6.putInt(r12, r0)
            int r0 = r11.getHeight()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r0 = r13.sizeAdapter(r0, r1)
            r6.putInt(r10, r0)
            r6.putInt(r2, r1)
        L61:
            return r6
        L62:
            X.0zrO r1 = X.C1916390zrO.LIZ
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r4)
            r0.append(r14)
            r0.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.e(r3, r0)
            r6.putInt(r2, r7)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "not contains this container:"
            r1.append(r0)
            r1.append(r14)
            java.lang.String r0 = ",only contains:"
            r1.append(r0)
            com.bytedance.locallife.dito.core.DitoFragment r0 = r9.a
            java.util.Map r0 = r0.UV()
            java.util.Set r0 = r0.keySet()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r6.putString(r5, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L61
        La4:
            X.0zrO r1 = X.C1916390zrO.LIZ
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r4)
            r0.append(r14)
            r0.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.e(r3, r0)
            r6.putInt(r2, r7)
            java.lang.String r0 = "not attach to dito target"
            r6.putString(r5, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.tempo2.jsb.TempoDitoModule.getDitoContainerSize(java.lang.String):com.bytedance.vmsdk.jsbridge.utils.WritableMap");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TempoDitoModule(Context context, Object any) {
        C1521110pZq c1521110pZq;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(any, "any");
        TempoView tempoView = null;
        if ((any instanceof C1521110pZq) && (c1521110pZq = (C1521110pZq) any) != null) {
            tempoView = c1521110pZq.LIZ;
        }
        super(tempoView, context);
        this.tempoView = ((C1521110pZq) any).LIZ;
    }

    private final int sizeAdapter(Number number, boolean z) {
        if (Intrinsics.areEqual((Object) number, (Object) 0)) {
            return 0;
        }
        if (z) {
            return (int) ((number.floatValue() / ApplicationUtil.LIZ().getResources().getDisplayMetrics().density) + 0.5f);
        }
        return number.intValue();
    }
}
