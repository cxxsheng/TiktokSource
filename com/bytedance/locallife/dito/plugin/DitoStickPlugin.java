package com.bytedance.locallife.dito.plugin;

import X.C1907990zdq;
import X.C1908100ze1;
import X.C1910470zhq;
import X.C1911370zjI;
import X.C1912220zkf;
import X.C1912680zlP;
import X.C1912750zlW;
import X.C1916390zrO;
import Y.AObserverS267S0100000_37;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.baseview.DitoStickLayout;
import com.bytedance.locallife.dito.core.AbsDitoPlugin;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.ChildViewStick;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.data.DitoStyle;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoStickPlugin extends AbsDitoPlugin {
    public final boolean d;
    public boolean e;
    public final boolean f;
    public final Rect g;
    public final Rect h;
    public DitoStickLayout i;

    @Override // com.bytedance.locallife.dito.core.AbsDitoPlugin, X.InterfaceC1911430zjO
    public final String getName() {
        return "dito_stick_plugin";
    }

    public final DitoStickLayout LJIIIIZZ() {
        DitoStickLayout ditoStickLayoutDW;
        if (this.i == null) {
            DitoFragment ditoFragmentLJFF = LJFF();
            if (ditoFragmentLJFF != null) {
                ditoStickLayoutDW = ditoFragmentLJFF.dW();
            } else {
                ditoStickLayoutDW = null;
            }
            this.i = ditoStickLayoutDW;
        }
        return this.i;
    }

    public DitoStickPlugin() {
        Dito dito = Dito.LIZ;
        this.d = C1912680zlP.LJIIJ().getEnableMultiSticky();
        this.f = C1912680zlP.LJIIJ().getEnableNewStickClick();
        this.g = new Rect();
        this.h = new Rect();
    }

    @Override // com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        super.LJII();
        DitoFragment ditoFragmentLJFF = LJFF();
        if (ditoFragmentLJFF != null) {
            LJ().LJZL().observe(ditoFragmentLJFF, new AObserverS267S0100000_37(this, 86));
            LJ().LJLI().observe(ditoFragmentLJFF, new AObserverS267S0100000_37(this, 87));
            LJ().LJLJJI().observe(ditoFragmentLJFF, new AObserverS267S0100000_37(this, 88));
            LJ().LL().observe(ditoFragmentLJFF, new AObserverS267S0100000_37(this, 89));
            LJI().g.LJJIJIIJI().observe(ditoFragmentLJFF, new AObserverS267S0100000_37(this, 90));
        }
    }

    public final int LJIIIZ(BaseDitoView<?> baseDitoView) {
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
        if (C1912220zkf.LJIIIZ(stickUntilComponentId)) {
            C1916390zrO c1916390zrO = C1916390zrO.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stick until component id: ");
            sb.append(stickUntilComponentId);
            c1916390zrO.d("stick_dito", StringBuilderCache.release(sb));
            IndexedValue<BaseDitoModel<?>> indexedValueLJI = LJI().LJI(baseDitoView.LJJIJIIJI(), "body");
            IndexedValue<BaseDitoModel<?>> indexedValueLJI2 = LJI().LJI(stickUntilComponentId, "body");
            if (indexedValueLJI != null && indexedValueLJI2 != null && indexedValueLJI2.getIndex() > indexedValueLJI.getIndex()) {
                DitoViewModel ditoViewModelLJI = LJI();
                Intrinsics.checkNotNull(stickUntilComponentId);
                BaseDitoView baseDitoViewLJIIIZ = DitoViewModel.LJIIIZ(ditoViewModelLJI.a.kW(), stickUntilComponentId);
                if (baseDitoViewLJIIIZ != null) {
                    c1916390zrO.d("stick_dito", "found stick until component view.");
                    boolean z = C1910470zhq.LIZ;
                    Integer numLJIIIIZZ = C1910470zhq.LJIIIIZZ(baseDitoViewLJIIIZ);
                    if (numLJIIIIZZ == null) {
                        return Integer.MIN_VALUE;
                    }
                    return numLJIIIIZZ.intValue();
                }
                C1907990zdq value = LJI().g.LJJJJLL().getValue();
                if (value != null) {
                    i = value.LJFF;
                } else {
                    i = 0;
                }
                if (i > indexedValueLJI2.getIndex()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("can't find stick until component view, but first visible model index ");
                    sb2.append(i);
                    sb2.append(" > target model index. ");
                    sb2.append(indexedValueLJI2.getIndex());
                    c1916390zrO.d("stick_dito", StringBuilderCache.release(sb2));
                    return Integer.MIN_VALUE;
                }
                c1916390zrO.d("stick_dito", "can't find stick until component view, but model exist, keep stick.");
                return UserPublishActiveness.INVALID_VALUE;
            }
        }
        C1916390zrO.LIZ.d("stick_dito", "use origin dito view as bottom");
        boolean z2 = C1910470zhq.LIZ;
        Integer numLJIIIIZZ2 = C1910470zhq.LJIIIIZZ(baseDitoView);
        if (numLJIIIIZZ2 == null) {
            return Integer.MIN_VALUE;
        }
        return numLJIIIIZZ2.intValue();
    }

    public final void LJIIJJI(View view, BaseDitoView<?> baseDitoView, String str, Integer num) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iIntValue;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        ViewGroup.MarginLayoutParams marginLayoutParams5;
        boolean z = C1910470zhq.LIZ;
        Integer numLJIIIIZZ = C1910470zhq.LJIIIIZZ(view);
        if (numLJIIIIZZ == null) {
            C1916390zrO c1916390zrO = C1916390zrO.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("viewTag = ");
            sb.append(str);
            sb.append(", stickView未在屏幕内");
            c1916390zrO.d("sub_stick_top_margin", StringBuilderCache.release(sb));
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            int iLJIIIZ = LJIIIZ(baseDitoView);
            boolean z2 = false;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                C1907990zdq value = LJ().LJJJJLL().getValue();
                if (value != null) {
                    iIntValue = value.LIZIZ;
                } else {
                    iIntValue = 0;
                }
            }
            C1916390zrO c1916390zrO2 = C1916390zrO.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("viewTag = ");
            sb2.append(str);
            sb2.append(", dy = ");
            sb2.append(iIntValue);
            sb2.append(", stickViewBottom = ");
            sb2.append(numLJIIIIZZ);
            sb2.append(", baseDitoViewBottom = ");
            sb2.append(iLJIIIZ);
            c1916390zrO2.d("sub_stick_top_margin", StringBuilderCache.release(sb2));
            if (iIntValue > 0) {
                if (numLJIIIIZZ.intValue() > iLJIIIZ) {
                    if (Math.abs(marginLayoutParams.topMargin) == view.getHeight()) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("viewTag = ");
                        sb3.append(str);
                        sb3.append(", 上移到了最大距离");
                        c1916390zrO2.d("sub_stick_top_margin", StringBuilderCache.release(sb3));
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
                        c1916390zrO2.d("sub_stick_top_margin", StringBuilderCache.release(sb4));
                        int i2 = -view.getHeight();
                        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                        if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                            marginLayoutParams4.topMargin = i2;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams3);
                        }
                        view.setVisibility(4);
                        z2 = true;
                    }
                    LJ().LJLJI().setValue(new C1912750zlW(view, str, z2));
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("viewTag = ");
                    sb5.append(str);
                    sb5.append(" 上移, ditoTopMargin = ");
                    sb5.append(marginLayoutParams.topMargin);
                    sb5.append(", height = ");
                    sb5.append(view.getHeight());
                    c1916390zrO2.d("sub_stick_top_margin", StringBuilderCache.release(sb5));
                    return;
                }
                return;
            }
            if (iIntValue < 0 && numLJIIIIZZ.intValue() < iLJIIIZ) {
                if (Math.abs(marginLayoutParams.topMargin) == 0) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("viewTag = ");
                    sb6.append(str);
                    sb6.append(", 下移到了最大距离");
                    c1916390zrO2.d("sub_stick_top_margin", StringBuilderCache.release(sb6));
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
                LJ().LJLJI().setValue(new C1912750zlW(view, str, false));
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("viewTag = ");
                sb7.append(str);
                sb7.append(" 上移, ditoTopMargin = ");
                sb7.append(marginLayoutParams.topMargin);
                sb7.append(", height = ");
                sb7.append(view.getHeight());
                c1916390zrO2.d("sub_stick_top_margin", StringBuilderCache.release(sb7));
            }
        }
    }

    public final void LJIIJ(ViewGroup viewGroup, DitoStickLayout ditoStickLayout, int i, String tag, int i2, Function1<? super View, Unit> function1) {
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        boolean z;
        View childAt;
        ViewGroup viewGroup4;
        if (i > 0) {
            return;
        }
        View view = (View) CollectionsKt___CollectionsKt.lastOrNull(C1910470zhq.LJ(ditoStickLayout));
        View childAt2 = null;
        if ((view instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view) != null) {
            C1911370zjI c1911370zjI = ditoStickLayout.getStickMap().get(tag);
            if (c1911370zjI != null) {
                viewGroup3 = c1911370zjI.LIZIZ;
            } else {
                viewGroup3 = null;
            }
            if (!Intrinsics.areEqual(viewGroup3, viewGroup2)) {
                return;
            }
            C1916390zrO c1916390zrO = C1916390zrO.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stick: stickView = ");
            sb.append(viewGroup2);
            sb.append(" 取消吸顶");
            c1916390zrO.i("stick_dito", StringBuilderCache.release(sb));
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
            LJ().LJLILLLLZI().setValue(new C1908100ze1(childAt2, viewGroup2, false, tag));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(android.view.View r14, android.view.ViewGroup r15, com.bytedance.locallife.dito.baseview.DitoStickLayout r16, int r17, java.lang.String r18, kotlin.jvm.functions.Function0<? extends android.view.ViewGroup> r19) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.dito.plugin.DitoStickPlugin.LJIIL(android.view.View, android.view.ViewGroup, com.bytedance.locallife.dito.baseview.DitoStickLayout, int, java.lang.String, kotlin.jvm.functions.Function0):void");
    }
}
