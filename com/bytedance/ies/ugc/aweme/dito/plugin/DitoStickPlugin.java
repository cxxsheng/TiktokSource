package com.bytedance.ies.ugc.aweme.dito.plugin;

import X.C1908080zdz;
import X.C1909810zgm;
import X.C1911470zjS;
import X.C1912740zlV;
import X.C1916670zrq;
import X.C506420Jmn;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.baseview.DitoStickLayout;
import com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.ChildViewStick;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.data.DitoStyle;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoStickPlugin extends AbsDitoPlugin {
    public final boolean d;
    public boolean e;
    public final boolean f;
    public final Rect g;
    public final Rect h;
    public DitoStickLayout i;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin, X.InterfaceC1911420zjN
    public final String getName() {
        return "dito_stick_plugin";
    }

    public final DitoStickLayout LJI() {
        DitoStickLayout ditoStickLayoutAW;
        if (this.i == null) {
            DitoFragment ditoFragmentLIZIZ = LIZIZ();
            if (ditoFragmentLIZIZ != null) {
                ditoStickLayoutAW = ditoFragmentLIZIZ.aW();
            } else {
                ditoStickLayoutAW = null;
            }
            this.i = ditoStickLayoutAW;
        }
        return this.i;
    }

    public DitoStickPlugin() {
        Dito dito = Dito.LIZ;
        this.d = Dito.LIZJ().getEnableMultiSticky();
        this.f = Dito.LIZJ().getEnableNewStickClick();
        this.g = new Rect();
        this.h = new Rect();
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final void LJFF() {
        super.LJFF();
        DitoFragment ditoFragmentLIZIZ = LIZIZ();
        if (ditoFragmentLIZIZ != null) {
            LIZ().LJZI().observe(ditoFragmentLIZIZ, new C506420Jmn(new ALambdaS921S0100000_37(this, 191)));
            LIZ().LJL().observe(ditoFragmentLIZIZ, new C506420Jmn(new ALambdaS921S0100000_37(this, 192)));
            LIZ().LJLJI().observe(ditoFragmentLIZIZ, new C506420Jmn(new ALambdaS921S0100000_37(this, 193)));
            LIZ().LJZL().observe(ditoFragmentLIZIZ, new C506420Jmn(new ALambdaS921S0100000_37(this, 194)));
            LJ().g.LJJIJIIJI().observe(ditoFragmentLIZIZ, new C506420Jmn(new ALambdaS921S0100000_37(this, 195)));
        }
    }

    public final int LJII(BaseDitoView<?> baseDitoView) {
        String stickUntilComponentId;
        int i;
        DitoNode ditoNode;
        DitoStyle style;
        ChildViewStick childViewStick;
        BaseDitoModel model = baseDitoView.getModel();
        if (model != null && (ditoNode = model.LIZIZ.LIZ) != null && (style = ditoNode.getStyle()) != null && (childViewStick = style.getChildViewStick()) != null) {
            stickUntilComponentId = childViewStick.getStickUntilComponentId();
        } else {
            stickUntilComponentId = null;
        }
        if (DitoExtUtilsKt.isNotNullOrEmpty(stickUntilComponentId)) {
            C1916670zrq c1916670zrq = C1916670zrq.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stick until component id: ");
            sb.append(stickUntilComponentId);
            c1916670zrq.d("stick_dito", StringBuilderCache.release(sb));
            IndexedValue<BaseDitoModel<?>> indexedValueLJFF = LJ().LJFF(baseDitoView.LJJIZ(), "body");
            IndexedValue<BaseDitoModel<?>> indexedValueLJFF2 = LJ().LJFF(stickUntilComponentId, "body");
            if (indexedValueLJFF != null && indexedValueLJFF2 != null && indexedValueLJFF2.getIndex() > indexedValueLJFF.getIndex()) {
                DitoViewModel ditoViewModelLJ = LJ();
                Intrinsics.checkNotNull(stickUntilComponentId);
                BaseDitoView baseDitoViewLJII = DitoViewModel.LJII(ditoViewModelLJ.a.gW(), stickUntilComponentId);
                if (baseDitoViewLJII != null) {
                    c1916670zrq.d("stick_dito", "found stick until component view.");
                    DitoUIUtils.INSTANCE.getClass();
                    Integer numLJI = DitoUIUtils.LJI(baseDitoViewLJII);
                    if (numLJI == null) {
                        return Integer.MIN_VALUE;
                    }
                    return numLJI.intValue();
                }
                C1909810zgm value = LJ().g.LJJJJLI().getValue();
                if (value != null) {
                    i = value.LJFF;
                } else {
                    i = 0;
                }
                if (i > indexedValueLJFF2.getIndex()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("can't find stick until component view, but first visible model index ");
                    sb2.append(i);
                    sb2.append(" > target model index. ");
                    sb2.append(indexedValueLJFF2.getIndex());
                    c1916670zrq.d("stick_dito", StringBuilderCache.release(sb2));
                    return Integer.MIN_VALUE;
                }
                c1916670zrq.d("stick_dito", "can't find stick until component view, but model exist, keep stick.");
                return UserPublishActiveness.INVALID_VALUE;
            }
        }
        C1916670zrq.LIZ.d("stick_dito", "use origin dito view as bottom");
        DitoUIUtils.INSTANCE.getClass();
        Integer numLJI2 = DitoUIUtils.LJI(baseDitoView);
        if (numLJI2 == null) {
            return Integer.MIN_VALUE;
        }
        return numLJI2.intValue();
    }

    public final void LJIIIZ(View view, BaseDitoView<?> baseDitoView, String str, Integer num) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iIntValue;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        ViewGroup.MarginLayoutParams marginLayoutParams5;
        DitoUIUtils.INSTANCE.getClass();
        Integer numLJI = DitoUIUtils.LJI(view);
        if (numLJI == null) {
            C1916670zrq c1916670zrq = C1916670zrq.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("viewTag = ");
            sb.append(str);
            sb.append(", stickView未在屏幕内");
            c1916670zrq.d("sub_stick_top_margin", StringBuilderCache.release(sb));
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            int iLJII = LJII(baseDitoView);
            boolean z = false;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                C1909810zgm value = LIZ().LJJJJLI().getValue();
                if (value != null) {
                    iIntValue = value.LIZIZ;
                } else {
                    iIntValue = 0;
                }
            }
            C1916670zrq c1916670zrq2 = C1916670zrq.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("viewTag = ");
            sb2.append(str);
            sb2.append(", dy = ");
            sb2.append(iIntValue);
            sb2.append(", stickViewBottom = ");
            sb2.append(numLJI);
            sb2.append(", baseDitoViewBottom = ");
            sb2.append(iLJII);
            c1916670zrq2.d("sub_stick_top_margin", StringBuilderCache.release(sb2));
            if (iIntValue > 0) {
                if (numLJI.intValue() > iLJII) {
                    if (Math.abs(marginLayoutParams.topMargin) == view.getHeight()) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("viewTag = ");
                        sb3.append(str);
                        sb3.append(", 上移到了最大距离");
                        c1916670zrq2.d("sub_stick_top_margin", StringBuilderCache.release(sb3));
                        return;
                    }
                    int i = -iIntValue;
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                        marginLayoutParams5.topMargin += i;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
                    }
                    if (Math.abs(marginLayoutParams.topMargin) >= view.getHeight()) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("viewTag = ");
                        sb4.append(str);
                        sb4.append(", 上移过多，修正为：stickView.height = ");
                        sb4.append(view.getHeight());
                        c1916670zrq2.d("sub_stick_top_margin", StringBuilderCache.release(sb4));
                        int i2 = -view.getHeight();
                        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                        if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                            marginLayoutParams4.topMargin = i2;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams3);
                        }
                        view.setVisibility(4);
                        z = true;
                    }
                    LIZ().LJLILLLLZI().setValue(new C1912740zlV(view, str, z));
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("viewTag = ");
                    sb5.append(str);
                    sb5.append(" 上移, ditoTopMargin = ");
                    sb5.append(marginLayoutParams.topMargin);
                    sb5.append(", height = ");
                    sb5.append(view.getHeight());
                    c1916670zrq2.d("sub_stick_top_margin", StringBuilderCache.release(sb5));
                    return;
                }
                return;
            }
            if (iIntValue < 0 && numLJI.intValue() < iLJII) {
                if (Math.abs(marginLayoutParams.topMargin) == 0) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("viewTag = ");
                    sb6.append(str);
                    sb6.append(", 下移到了最大距离");
                    c1916670zrq2.d("sub_stick_top_margin", StringBuilderCache.release(sb6));
                    return;
                }
                int i3 = -iIntValue;
                ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
                if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                    marginLayoutParams3.topMargin += i3;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams4);
                }
                view.setVisibility(0);
                if (marginLayoutParams.topMargin > 0) {
                    ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
                    if ((layoutParams5 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams5) != null) {
                        marginLayoutParams2.topMargin = 0;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams5);
                    }
                }
                LIZ().LJLILLLLZI().setValue(new C1912740zlV(view, str, false));
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("viewTag = ");
                sb7.append(str);
                sb7.append(" 上移, ditoTopMargin = ");
                sb7.append(marginLayoutParams.topMargin);
                sb7.append(", height = ");
                sb7.append(view.getHeight());
                c1916670zrq2.d("sub_stick_top_margin", StringBuilderCache.release(sb7));
            }
        }
    }

    public final void LJIIIIZZ(ViewGroup viewGroup, DitoStickLayout ditoStickLayout, int i, String tag, int i2, Function1<? super View, Unit> function1) {
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        boolean z;
        View childAt;
        ViewGroup viewGroup4;
        if (i > 0) {
            return;
        }
        View view = (View) CollectionsKt___CollectionsKt.lastOrNull((List) DitoUIUtils.INSTANCE.getChildren(ditoStickLayout));
        View childAt2 = null;
        if ((view instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view) != null) {
            C1911470zjS c1911470zjS = ditoStickLayout.getStickMap().get(tag);
            if (c1911470zjS != null) {
                viewGroup3 = c1911470zjS.LIZIZ;
            } else {
                viewGroup3 = null;
            }
            if (!Intrinsics.areEqual(viewGroup3, viewGroup2)) {
                return;
            }
            C1916670zrq c1916670zrq = C1916670zrq.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stick: stickView = ");
            sb.append(viewGroup2);
            sb.append(" 取消吸顶");
            c1916670zrq.i("stick_dito", StringBuilderCache.release(sb));
            if (!this.f && !this.e) {
                z = false;
            } else {
                z = true;
            }
            if (z && i2 == 1) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                if (viewGroup2.getChildCount() > 0) {
                    childAt = viewGroup2.getChildAt(0);
                } else {
                    childAt = null;
                }
                boolean z2 = childAt instanceof ViewGroup;
                if (z2) {
                    ViewGroup viewGroup5 = (ViewGroup) childAt;
                    if (viewGroup5.getChildCount() > 0) {
                        childAt2 = viewGroup5.getChildAt(0);
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
                if (z2 && (viewGroup4 = (ViewGroup) childAt) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup4);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(ditoStickLayout, viewGroup2);
                ditoStickLayout.a.remove(tag);
            } else {
                Intrinsics.checkNotNullParameter(tag, "tag");
                if (viewGroup2.getChildCount() > 0) {
                    childAt2 = viewGroup2.getChildAt(0);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(ditoStickLayout, viewGroup2);
                ditoStickLayout.a.remove(tag);
            }
            function1.invoke(childAt2);
            if (childAt2 != null) {
                viewGroup.addView(childAt2);
            }
            LIZ().LJLIL().setValue(new C1908080zdz(childAt2, viewGroup2, false, tag));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(android.view.View r14, android.view.ViewGroup r15, com.bytedance.ies.ugc.aweme.dito.baseview.DitoStickLayout r16, int r17, java.lang.String r18, kotlin.jvm.functions.Function0<? extends android.view.ViewGroup> r19) {
        /*
            r13 = this;
            if (r17 >= 0) goto L3
            return
        L3:
            java.lang.String r0 = "tag"
            r3 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r0 = r16
            java.util.LinkedHashMap<java.lang.String, X.0zjS> r0 = r0.a
            boolean r0 = r0.containsKey(r3)
            if (r0 == 0) goto L15
            return
        L15:
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r1 = r13.LJ()
            java.lang.String r0 = "body"
            kotlin.collections.IndexedValue r1 = r1.LJFF(r3, r0)
            r7 = 0
            if (r1 == 0) goto L40
            java.lang.Object r0 = r1.getValue()
        L26:
            java.lang.String r5 = "stick_dito"
            if (r0 != 0) goto L42
            X.0zrq r2 = X.C1916670zrq.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            java.lang.String r0 = " has removed"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.i(r5, r0)
            return
        L40:
            r0 = r7
            goto L26
        L42:
            int r2 = r1.getIndex()
            com.bytedance.ies.ugc.aweme.dito.core.DitoFragment r0 = r13.LIZIZ()
            if (r0 == 0) goto L91
            androidx.recyclerview.widget.RecyclerView r0 = r0.l
            if (r0 == 0) goto L91
            androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r0.getLayoutManager()
        L54:
            r6 = 0
            r4 = 1
            if (r1 == 0) goto L8f
            boolean r0 = r1 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r0 == 0) goto L7a
            androidx.recyclerview.widget.LinearLayoutManager r1 = (androidx.recyclerview.widget.LinearLayoutManager) r1
            int r0 = r1.findLastVisibleItemPosition()
        L62:
            if (r2 <= r0) goto L93
            X.0zrq r2 = X.C1916670zrq.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            java.lang.String r0 = " removed from bottom"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.i(r5, r0)
            return
        L7a:
            boolean r0 = r1 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager
            if (r0 == 0) goto L8f
            androidx.recyclerview.widget.StaggeredGridLayoutManager r1 = (androidx.recyclerview.widget.StaggeredGridLayoutManager) r1
            int[] r1 = r1.findLastVisibleItemPositions(r7)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            int r0 = r1.length
            if (r0 == 0) goto L8f
            int r0 = r1.length
            int r0 = r0 - r4
            r0 = r1[r0]
            goto L62
        L8f:
            r0 = -1
            goto L62
        L91:
            r1 = r7
            goto L54
        L93:
            X.0zrq r2 = X.C1916670zrq.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "stick: nodetag = "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = "  stickView = "
            r1.append(r0)
            r1.append(r14)
            java.lang.String r0 = " 吸顶"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.i(r5, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r15, r14)
            android.view.ViewParent r0 = r14.getParent()
            if (r0 == 0) goto Lda
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r7 = r13.LJ()
            com.bytedance.ies.ugc.aweme.dito.log.error.SUB_STICK_VIEW_PARENT_ERROR r8 = com.bytedance.ies.ugc.aweme.dito.log.error.SUB_STICK_VIEW_PARENT_ERROR.LIZ
            java.lang.String r9 = "stickParentView remove stickView fail"
            kotlin.Pair[] r1 = new kotlin.Pair[r4]
            java.lang.String r0 = "node_tag"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r3)
            r1[r6] = r0
            java.util.Map r10 = kotlin.collections.MapsKt.mutableMapOf(r1)
            r11 = 0
            r12 = r11
            com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt.LJIIJ(r7, r8, r9, r10, r11, r12)
            return
        Lda:
            java.lang.Object r2 = r19.invoke()
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoDataCenter r0 = r13.LIZ()
            X.0zqd r1 = r0.LJLIL()
            X.0zdz r0 = new X.0zdz
            r0.<init>(r14, r2, r4, r3)
            r1.setValue(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.dito.plugin.DitoStickPlugin.LJIIJ(android.view.View, android.view.ViewGroup, com.bytedance.ies.ugc.aweme.dito.baseview.DitoStickLayout, int, java.lang.String, kotlin.jvm.functions.Function0):void");
    }
}
