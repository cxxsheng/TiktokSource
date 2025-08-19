package com.bytedance.android.shopping.skubuy.ability;

import X.C0E6Y;
import X.C353950DnS;
import X.C355560Dq3;
import X.InterfaceC355520Dpz;
import X.InterfaceC355980Dqj;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.shopping.abscontainer.arch.platform.toast.PlatformToast;
import com.gyf.barlibrary.ImmersionBar;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes53.dex */
public final class SkuBuyUiAbility implements InterfaceC355520Dpz {
    public final InterfaceC355980Dqj LIZ;
    public final C355560Dq3 LIZIZ;
    public final YaTaInstance LIZJ;

    @Override // X.InterfaceC355520Dpz
    public final View getViewByCode(String str) {
        C355560Dq3 c355560Dq3;
        if (!Intrinsics.areEqual(str, "main_scroll_view") || (c355560Dq3 = this.LIZIZ) == null) {
            return null;
        }
        return c355560Dq3.LIZ;
    }

    @Override // X.InterfaceC355520Dpz
    public final void showToast(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        PlatformToast.LIZ(this.LIZ.getContainerContext(), content);
    }

    @Override // X.InterfaceC355520Dpz
    public final View findSliceView(Map<String, ?> map) {
        boolean z;
        C0E6Y c0e6y;
        String strLJIJJ;
        if (map != null && !map.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z || (c0e6y = (C0E6Y) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZJ.LJIJI(new ALambdaS891S0100000_7(map, (Map<String, ?>) 482)))) == null || (strLJIJJ = c0e6y.LJIJJ()) == null || strLJIJJ.length() == 0) {
            return null;
        }
        return this.LIZJ.LJJIJIIJIL(strLJIJJ);
    }

    @Override // X.InterfaceC355520Dpz
    public final void setStatusBar(String theme) {
        ImmersionBar immersionBarWith;
        Intrinsics.checkNotNullParameter(theme, "theme");
        if (Intrinsics.areEqual(theme, "dark")) {
            ImmersionBar immersionBarWith2 = ImmersionBar.with(this.LIZ.getContainerContext());
            if (immersionBarWith2 != null) {
                immersionBarWith2.statusBarDarkFont(false);
                immersionBarWith2.init();
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(theme, "light") || (immersionBarWith = ImmersionBar.with(this.LIZ.getContainerContext())) == null) {
            return;
        }
        immersionBarWith.statusBarDarkFont(true);
        immersionBarWith.init();
    }

    @Override // X.InterfaceC355520Dpz
    public final Map<String, Integer> getBoundingRect(View view) {
        SlcDisplayMetrics displayMetrics;
        if (view == null) {
            return null;
        }
        ConstraintLayout rootView = this.LIZ.getRootView();
        SlcRenderContext slcRenderContext = (SlcRenderContext) this.LIZJ.LJJIIZI(Reflection.getOrCreateKotlinClass(SlcRenderContext.class));
        if (slcRenderContext == null || (displayMetrics = slcRenderContext.getDisplayMetrics()) == null) {
            return null;
        }
        return MapsKt__MapsKt.mapOf(TuplesKt.to("width", Integer.valueOf((int) SlcDimensExtensionsKt.slcPxToDpFloat(Integer.valueOf(view.getWidth()), displayMetrics))), TuplesKt.to("height", Integer.valueOf((int) SlcDimensExtensionsKt.slcPxToDpFloat(Integer.valueOf(view.getHeight()), displayMetrics))), TuplesKt.to("top", Integer.valueOf((int) SlcDimensExtensionsKt.slcPxToDpFloat(Integer.valueOf(C353950DnS.LIZIZ(view, rootView)), displayMetrics))), TuplesKt.to("left", Integer.valueOf((int) SlcDimensExtensionsKt.slcPxToDpFloat(Integer.valueOf(C353950DnS.LIZ(view, rootView)), displayMetrics))));
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x006e, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0063  */
    @Override // X.InterfaceC355520Dpz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Integer, java.lang.String> getSliceMetaInfo(java.util.Map<java.lang.String, ?> r12) {
        /*
            r11 = this;
            if (r12 == 0) goto Ld
            boolean r0 = r12.isEmpty()
            if (r0 != 0) goto Ld
            r0 = 0
        L9:
            r7 = 0
            if (r0 == 0) goto Lf
            return r7
        Ld:
            r0 = 1
            goto L9
        Lf:
            com.bytedance.android.ec.yata.YaTaInstance r1 = r11.LIZJ
            java.lang.String r0 = "body"
            java.util.List r6 = r1.LJIILLIIL(r0)
            r5 = -1
            if (r6 == 0) goto L7e
            java.util.Iterator r10 = r6.iterator()
            r9 = 0
        L1f:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L72
            java.lang.Object r4 = r10.next()
            X.0E6Y r4 = (X.C0E6Y) r4
            boolean r0 = r12.isEmpty()
            if (r0 != 0) goto L71
            java.util.Set r0 = r12.entrySet()
            java.util.Iterator r8 = r0.iterator()
        L39:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L71
            java.lang.Object r3 = r8.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r2 = r3.getKey()
            java.lang.String r2 = (java.lang.String) r2
            X.0E6m r0 = r4.getNodeInfo()
            com.bytedance.android.ec.yata.common.protocol.data.NodeData r1 = r0.getNodeData()
            if (r1 == 0) goto L63
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.Object r1 = r1.LJIIIZ(r2, r0)
            boolean r0 = r1 instanceof java.lang.Object
            if (r0 != 0) goto L64
        L63:
            r1 = r7
        L64:
            java.lang.Object r0 = r3.getValue()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L39
            int r9 = r9 + 1
            goto L1f
        L71:
            r5 = r9
        L72:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r6, r5)
            X.0E6Y r0 = (X.C0E6Y) r0
            if (r0 == 0) goto L7e
            java.lang.String r7 = r0.LJIJJ()
        L7e:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.skubuy.ability.SkuBuyUiAbility.getSliceMetaInfo(java.util.Map):kotlin.Pair");
    }

    public SkuBuyUiAbility(InterfaceC355980Dqj platformContainerDelegate, C355560Dq3 c355560Dq3, YaTaInstance yataInstance) {
        Intrinsics.checkNotNullParameter(platformContainerDelegate, "platformContainerDelegate");
        Intrinsics.checkNotNullParameter(yataInstance, "yataInstance");
        this.LIZ = platformContainerDelegate;
        this.LIZIZ = c355560Dq3;
        this.LIZJ = yataInstance;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01a7  */
    @Override // X.InterfaceC355520Dpz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void scrollToComponent(android.view.View r20, android.view.View r21, java.lang.Integer r22, java.util.Map<java.lang.String, ?> r23, final java.lang.String r24, kotlin.jvm.functions.Function0<kotlin.Unit> r25) {
        /*
            Method dump skipped, instructions count: 700
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.skubuy.ability.SkuBuyUiAbility.scrollToComponent(android.view.View, android.view.View, java.lang.Integer, java.util.Map, java.lang.String, kotlin.jvm.functions.Function0):void");
    }
}
