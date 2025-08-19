package com.ss.android.ugc.aweme.tools.infini.nativetext;

import X.AbstractC726330SUi;
import X.C0T2U;
import X.C1371290lgC;
import X.C1373670lk2;
import X.C1EHE;
import X.C1EHI;
import X.C2268221DjV;
import X.C739730StE;
import X.C950703gs;
import X.InterfaceC1229990i0I;
import X.InterfaceC1371310lgE;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.view.ColorSelectLayout;
import com.ss.android.ugc.aweme.editSticker.text.view.TextSelectFontStyleGridLayout;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene;
import com.ss.android.ugc.aweme.nativetext.NativeStylePanelTab;
import com.ss.android.ugc.aweme.tools.infini.nativetext.EditTextInputScene;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.ALambdaS985S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes46.dex */
public final class EditTextInputScene extends BaseNativeTextInputScene<C1EHI> {
    public TextView C;
    public TextView D;
    public C950703gs z;
    public final Map<NativeStylePanelTab, DuxTabLayout.Tab> x = new LinkedHashMap();
    public final Map<NativeStylePanelTab, View> y = new LinkedHashMap();
    public final Lazy A = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 231));
    public final Lazy B = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 230));

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene
    public final void LLJJIJIIJIL() {
        FrameLayout frameLayout = this.k;
        if (frameLayout != null) {
            frameLayout.setBackground(null);
        }
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        ((LinkedHashMap) this.x).clear();
        ((LinkedHashMap) this.y).clear();
        ViewPager viewPager = this.q;
        if (viewPager != null) {
            viewPager.removeOnPageChangeListener((ViewPager.OnPageChangeListener) getUiActions());
        }
        this.z = null;
        super.onDestroyView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.03gs, androidx.viewpager.widget.PagerAdapter] */
    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene
    public final void initView() throws Resources.NotFoundException {
        super.initView();
        ViewPager viewPager = this.q;
        if (viewPager != null) {
            viewPager.addOnPageChangeListener((ViewPager.OnPageChangeListener) getUiActions());
        }
        ?? r2 = new PagerAdapter(new EditTextInputScene$initViewPager$1(this), new EditTextInputScene$initViewPager$2(this)) { // from class: X.03gs
            public final Function1<Integer, View> a;
            public final Function0<Integer> b;

            @Override // androidx.viewpager.widget.PagerAdapter
            public final boolean isViewFromObject(View view, Object object) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(object, "object");
                return view == object;
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                return this.b.invoke().intValue();
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(getViewByIndex, "getViewByIndex");
                Intrinsics.checkNotNullParameter(getPageCount, "getPageCount");
                this.a = getViewByIndex;
                this.b = getPageCount;
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final Object instantiateItem(ViewGroup container, int i) {
                Intrinsics.checkNotNullParameter(container, "container");
                View viewInvoke = this.a.invoke(Integer.valueOf(i));
                container.addView(viewInvoke);
                return viewInvoke;
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final void destroyItem(ViewGroup container, int i, Object object) {
                Intrinsics.checkNotNullParameter(container, "container");
                Intrinsics.checkNotNullParameter(object, "object");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) object);
            }
        };
        this.z = r2;
        ViewPager viewPager2 = this.q;
        if (viewPager2 != 0) {
            viewPager2.setAdapter(r2);
        }
        Iterator<NativeStylePanelTab> it = NativeStylePanelTab.getEntries().iterator();
        while (it.hasNext()) {
            LLLFF(it.next());
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._18f_res_0x7f0ab72a);
        this.D = textView;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.D;
        if (textView2 != null) {
            C1373670lk2.LIZLLL(textView2, new ALambdaS880S0100000_49(this, 228));
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._18g_res_0x7f0ab72b);
        this.C = textView3;
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
        TextView textView4 = this.C;
        if (textView4 != null) {
            C1373670lk2.LIZLLL(textView4, new ALambdaS880S0100000_49(this, 229));
        }
        DuxTabLayout duxTabLayout = this.p;
        if (duxTabLayout != null) {
            duxTabLayout.setOnTabClickListener(new InterfaceC1229990i0I() { // from class: X.1Dnv
                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC1229990i0I
                public final void LIZ(DuxTabLayout.Tab tab) {
                    EditTextInputScene editTextInputScene = this.LIZ;
                    for (Map.Entry entry : ((LinkedHashMap) editTextInputScene.x).entrySet()) {
                        if (Intrinsics.areEqual(entry.getValue(), tab)) {
                            ((C1EHI) editTextInputScene.getUiActions()).c.invoke(entry.getKey());
                        }
                    }
                }
            });
        }
        DuxTabLayout duxTabLayout2 = this.p;
        if (duxTabLayout2 != null) {
            duxTabLayout2.setSelectedTabIndicatorWidth(DuxUnitExtensionKt.dp2px(20));
        }
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene
    public final void LLJJIJIL() {
        super.LLJJIJIL();
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.nativetext.EditTextInputScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1EHE) obj).LJI;
            }
        }), new ALambdaS933S0100000_49(this, 255));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.nativetext.EditTextInputScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1EHE) obj).LJFF;
            }
        }), new ALambdaS933S0100000_49(this, 256));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.nativetext.EditTextInputScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1EHE) obj).LJ);
            }
        }), new ALambdaS933S0100000_49(this, 257));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.nativetext.EditTextInputScene$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1EHE) obj).LIZLLL);
            }
        }), new ALambdaS933S0100000_49(this, 258));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.nativetext.EditTextInputScene$initObserver$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1EHE) obj).LJII);
            }
        }), new ALambdaS933S0100000_49(this, 248));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.nativetext.EditTextInputScene$initObserver$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1EHE) obj).LJIIIIZZ);
            }
        }), new ALambdaS933S0100000_49(this, 249));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.nativetext.EditTextInputScene$initObserver$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Float.valueOf(((C1EHE) obj).LJIIIZ);
            }
        }), new ALambdaS933S0100000_49(this, 250));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.nativetext.EditTextInputScene$initObserver$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1EHE) obj).LJIILIIL);
            }
        }), new ALambdaS933S0100000_49(this, 251));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.nativetext.EditTextInputScene$initObserver$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1EHE) obj).LJIIL);
            }
        }), new ALambdaS933S0100000_49(this, 252));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.nativetext.EditTextInputScene$initObserver$19
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1EHE) obj).LJIIJJI);
            }
        }), new ALambdaS933S0100000_49(this, 253));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.nativetext.EditTextInputScene$initObserver$21
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1EHE) obj).LJIIJ);
            }
        }), new ALambdaS933S0100000_49(this, 254));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.nativetext.EditTextInputScene$initObserver$23
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1EHE) obj).LJIILJJIL);
            }
        }), new ALambdaS901S0100000_17(this, 618));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.nativetext.EditTextInputScene$initObserver$25
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1EHE) obj).LJIILL);
            }
        }), new ALambdaS886S0100000_2(this, 405));
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene
    public final void LLJJL(String type) {
        C1371290lgC c1371290lgC;
        Intrinsics.checkNotNullParameter(type, "type");
        super.LLJJL(type);
        Object obj = ((LinkedHashMap) this.y).get(NativeStylePanelTab.FONT);
        if ((obj instanceof TextSelectFontStyleGridLayout) && (c1371290lgC = (C1371290lgC) obj) != null) {
            c1371290lgC.LJFF();
        }
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene
    public final void LLJLIL(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (getUiStates().getState().LJIILLIIL != null) {
            super.LLJLIL(content);
        }
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene
    public final void LLJJJ(int i) {
        LinearLayout linearLayout;
        super.LLJJJ(i);
        View view = (View) ((LinkedHashMap) this.y).get(NativeStylePanelTab.STYLE);
        if (view != null && (linearLayout = (LinearLayout) view.findViewWithTag("tag_text_align_view")) != null) {
            C0T2U.LIZJ(Integer.valueOf(i), linearLayout, (Drawable) this.B.getValue());
        }
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [X.0SvD] */
    public final View LLLFF(NativeStylePanelTab nativeStylePanelTab) {
        View frameLayout;
        if (((LinkedHashMap) this.y).get(nativeStylePanelTab) == null) {
            int i = C739730StE.LIZ[nativeStylePanelTab.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        Context contextRequireSceneContext = requireSceneContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
                        frameLayout = C0T2U.LIZIZ(contextRequireSceneContext, null, null, null, (Drawable) this.B.getValue(), (Drawable) this.A.getValue(), new ALambdaS985S0100000_49(this, 15), new ALambdaS985S0100000_49(this, 16), null, new AbstractC726330SUi() { // from class: X.0SvD
                            @Override // X.AbstractC726330SUi
                            public final void LIZJ(int i2) {
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.AbstractC726330SUi
                            public final void LIZIZ(int i2) {
                                ((C1EHI) this.LIZ.getUiActions()).f.invoke(Float.valueOf(i2 / 100.0f));
                            }
                        }, new ALambdaS933S0100000_49(this, 247));
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    Context contextRequireSceneContext2 = requireSceneContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext2, "requireSceneContext(...)");
                    frameLayout = C0T2U.LIZ(contextRequireSceneContext2, new InterfaceC1371310lgE() { // from class: X.1EHC
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // X.InterfaceC1371310lgE
                        public final void LIZ(C1371380lgL c1371380lgL) {
                            Function1<String, Unit> function1 = ((C1EHI) this.LIZ.getUiActions()).g;
                            String fileName = c1371380lgL.LJ;
                            Intrinsics.checkNotNullExpressionValue(fileName, "fileName");
                            function1.invoke(fileName);
                        }
                    });
                }
            } else {
                frameLayout = new FrameLayout(requireSceneContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
            }
            this.y.put(nativeStylePanelTab, frameLayout);
        }
        Object obj = ((LinkedHashMap) this.y).get(nativeStylePanelTab);
        Intrinsics.checkNotNull(obj);
        return (View) obj;
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene
    public final void LLJJJIL(int i, TextStickerEditText.FillMode mode) {
        ColorSelectLayout colorSelectLayout;
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(mode, "mode");
        super.LLJJJIL(i, mode);
        Map<NativeStylePanelTab, View> map = this.y;
        NativeStylePanelTab nativeStylePanelTab = NativeStylePanelTab.STYLE;
        View view = (View) ((LinkedHashMap) map).get(nativeStylePanelTab);
        if (view != null && (linearLayout = (LinearLayout) view.findViewWithTag("tag_text_model_view")) != null) {
            C0T2U.LIZLLL(mode, linearLayout, (Drawable) this.A.getValue());
        }
        View view2 = (View) ((LinkedHashMap) this.y).get(nativeStylePanelTab);
        if (view2 != null && (colorSelectLayout = (ColorSelectLayout) view2.findViewWithTag("tag_text_color_view")) != null) {
            colorSelectLayout.setSelectColorView(i);
        }
    }

    public final DuxTabLayout.Tab LLL(int i, int i2, DuxTabLayout duxTabLayout) {
        TextView textView;
        View customView;
        ImageView imageView;
        DuxTabLayout.Tab tabLJIIJJI = duxTabLayout.LJIIJJI(R.layout.__res_0x7f0d35c6);
        Intrinsics.checkNotNullExpressionValue(tabLJIIJJI, "newTab(...)");
        tabLJIIJJI.LIZIZ(i);
        Context sceneContext = getSceneContext();
        if (sceneContext != null && (customView = tabLJIIJJI.getCustomView()) != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id._0d9_res_0x7f0aac0d)) != null) {
            imageView.setImageDrawable(ContextCompat.getDrawable(sceneContext, i2));
        }
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera()) {
            View customView2 = tabLJIIJJI.getCustomView();
            if (customView2 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView2, android.R.id.text1)) != null) {
                textView.setTextSize(1, 17.25f);
            }
            C2268221DjV.LIZ().LJJLIIIJLJLI().LJFF(tabLJIIJJI.getView(), "NO_ZOOM_ALL");
        }
        return tabLJIIJJI;
    }
}
