package com.ss.android.ugc.aweme.shortvideo.shootmode;

import X.C2276541Dwv;
import X.C687100QqX;
import X.C687130Qqa;
import X.C687160Qqd;
import X.C687690QrU;
import X.C689040Qtf;
import X.InterfaceC687050QqS;
import X.InterfaceC687120QqZ;
import Y.AConsumerS103S0100000_16;
import Y.AObjectS286S0100000_16;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.shootmode.NewBottomTabScene;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.landing.ToolsRecordTabConfig;
import com.ss.android.ugc.aweme.shortvideo.widget.TabHost;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.tools.view.widget.StyleEdgeTransparentView;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.camera.Mode;
import io.reactivex.subjects.ReplaySubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS120S0101000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public final class NewBottomTabScene extends UIScene<C687130Qqa, C687100QqX> {
    public final List<InterfaceC687120QqZ> a;
    public final C689040Qtf<Pair<Boolean, Boolean>> b;
    public final ReplaySubject<Pair<InterfaceC687120QqZ, Boolean>> c;
    public final Function0<Unit> d;
    public final ShortVideoContext e;
    public TabHost f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final List<InterfaceC687050QqS> j;
    public boolean k;

    public final LinearLayout LLJJJIL() {
        return (LinearLayout) this.g.getValue();
    }

    public final StyleEdgeTransparentView LLJJL() {
        return (StyleEdgeTransparentView) this.i.getValue();
    }

    public final void LLJLLIL() {
        ViewGroup.LayoutParams layoutParams = LLJJL().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        float fDip2Px = UIUtils.dip2Px(requireActivity(), 16.0f);
        int i = marginLayoutParams.leftMargin;
        if (i > 0) {
            if (marginLayoutParams.rightMargin > 0) {
                StyleEdgeTransparentView styleEdgeTransparentViewLLJJL = LLJJL();
                styleEdgeTransparentViewLLJJL.b = styleEdgeTransparentViewLLJJL.g | styleEdgeTransparentViewLLJJL.f;
                styleEdgeTransparentViewLLJJL.invalidate();
                LLJJL().setDrawSize(fDip2Px);
                return;
            }
        } else if (i == 0) {
            StyleEdgeTransparentView styleEdgeTransparentViewLLJJL2 = LLJJL();
            styleEdgeTransparentViewLLJJL2.b = styleEdgeTransparentViewLLJJL2.f;
            styleEdgeTransparentViewLLJJL2.invalidate();
            LLJJL().setDrawSize(fDip2Px);
            return;
        }
        if (marginLayoutParams.rightMargin == 0) {
            StyleEdgeTransparentView styleEdgeTransparentViewLLJJL3 = LLJJL();
            styleEdgeTransparentViewLLJJL3.b = styleEdgeTransparentViewLLJJL3.g;
            styleEdgeTransparentViewLLJJL3.invalidate();
            LLJJL().setDrawSize(fDip2Px);
            return;
        }
        LLJJL().setDrawSize(0.0f);
    }

    public final int LLJJJ(Object obj) {
        TabHost tabHost = this.f;
        if (tabHost == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
            tabHost = null;
        }
        int tabCount = tabHost.getTabCount();
        for (int i = 0; i < tabCount; i++) {
            TabHost tabHost2 = this.f;
            if (tabHost2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabHost");
                tabHost2 = null;
            }
            if (Intrinsics.areEqual(obj, tabHost2.LIZ(i))) {
                return i;
            }
        }
        return -1;
    }

    public final void LLJLLL(int i) {
        TabHost tabHost = null;
        if (i > 1) {
            TabHost tabHost2 = this.f;
            if (tabHost2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabHost");
            } else {
                tabHost = tabHost2;
            }
            tabHost.setScrollEnabled(true);
            return;
        }
        TabHost tabHost3 = this.f;
        if (tabHost3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
        } else {
            tabHost = tabHost3;
        }
        tabHost.setScrollEnabled(false);
    }

    public final void LLJJIJIIJIL(InterfaceC687120QqZ interfaceC687120QqZ) {
        Map<String, String> modeName;
        CameraComposer camera;
        Mode mode;
        C687160Qqd c687160Qqd = new C687160Qqd(C687690QrU.LIZ(), LLJJJIL().getContext());
        c687160Qqd.setUseNormalFontStyle(false);
        if (StudioCreateCameraSpecificationsRecord.LIZ()) {
            int i = C2276541Dwv.LIZ;
            C2276541Dwv.LIZLLL(getSceneContext());
        }
        Creation creation = this.e.U6;
        if (creation != null && (camera = creation.getCamera()) != null && (mode = camera.getMode()) != null) {
            modeName = mode.getModeName();
        } else {
            modeName = null;
        }
        String strLJ = "";
        if (modeName != null && modeName.containsKey(interfaceC687120QqZ.LIZIZ().getLabel())) {
            String str = modeName.get(interfaceC687120QqZ.LIZIZ().getLabel());
            if (str != null) {
                strLJ = str;
            }
        } else {
            String tag = interfaceC687120QqZ.LIZIZ().getLabel();
            Intrinsics.checkNotNullParameter(tag, "tag");
            String str2 = ToolsRecordTabConfig.LIZ().getTabName().get(tag);
            if (str2 != null) {
                strLJ = str2;
            }
            if (!StringExtKt.isNotNullOrEmpty(strLJ)) {
                strLJ = interfaceC687120QqZ.LJ();
            }
        }
        c687160Qqd.setText(strLJ);
        interfaceC687120QqZ.LIZ();
        Integer num = 0;
        if (num.intValue() != 0) {
            Drawable drawable = c687160Qqd.getContext().getResources().getDrawable(num.intValue());
            drawable.setBounds(0, 1, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight() + 1);
            c687160Qqd.getTextView().setCompoundDrawables(drawable, null, null, null);
            c687160Qqd.getTextView().setCompoundDrawablePadding((int) UIUtils.dip2Px(c687160Qqd.getContext(), 3.0f));
        }
        c687160Qqd.setTag(interfaceC687120QqZ.LIZIZ().getUiTag());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c687160Qqd, new ViewGroup.LayoutParams(-2, -1));
        LLJJJIL().addView(c687160Qqd);
    }

    public final void LLJJIJIL(String str, Function1<? super C687160Qqd, Unit> operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (LLJJJIL().getChildCount() <= 0) {
            return;
        }
        int childCount = LLJJJIL().getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(LLJJJIL(), i);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C687160Qqd) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && Intrinsics.areEqual(str, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag())) {
                operation.invoke(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id.b_f_res_0x7f0a12fe);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.f = (TabHost) viewRequireViewById;
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            LLJJIJIIJIL((InterfaceC687120QqZ) it.next());
        }
        LLJLLL(this.a.size());
        TabHost tabHost = this.f;
        TabHost tabHost2 = null;
        if (tabHost == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
            tabHost = null;
        }
        tabHost.g.add(new TabHost.OnTabIndexChangedListener() { // from class: X.0QqW
            @Override // com.ss.android.ugc.aweme.shortvideo.widget.TabHost.OnTabIndexChangedListener
            public final /* synthetic */ boolean blockSelected(int i, int i2) {
                return TabHost.OnTabIndexChangedListener.CC.$default$blockSelected(this, i, i2);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.widget.TabHost.OnTabIndexChangedListener
            public final void LIZ(int i, int i2, int i3, boolean z) {
                if ((!this.LIZ.a.isEmpty()) && i2 >= 0 && i2 < this.LIZ.a.size()) {
                    this.LIZ.getUiActions().LIZ.invoke(this.LIZ.a.get(i2), Integer.valueOf(i3));
                }
            }
        });
        Iterator<InterfaceC687120QqZ> it2 = this.a.iterator();
        final int i = 0;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            if (it2.next().LIZIZ() == CameraShootMode.SHOOT_MODE_INSPIRE) {
                if (i >= 0 && i < LLJJJIL().getChildCount() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(LLJJJIL(), i)) != null) {
                    final Ref.IntRef intRef = new Ref.IntRef();
                    TabHost tabHost3 = this.f;
                    if (tabHost3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tabHost");
                        tabHost3 = null;
                    }
                    final int scaledTouchSlop = ViewConfiguration.get(tabHost3.getContext()).getScaledTouchSlop();
                    TabHost tabHost4 = this.f;
                    if (tabHost4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tabHost");
                        tabHost4 = null;
                    }
                    LinearLayout linearLayoutLLJJJIL = LLJJJIL();
                    Intrinsics.checkNotNullExpressionValue(linearLayoutLLJJJIL, "<get-tabContainer>(...)");
                    LLJLIL(tabHost4, linearLayoutLLJJJIL, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, i);
                    TabHost tabHost5 = this.f;
                    if (tabHost5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tabHost");
                        tabHost5 = null;
                    }
                    tabHost5.setTabOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: X.0Qqc
                        @Override // android.view.View.OnScrollChangeListener
                        public final void onScrollChange(View view2, int i2, int i3, int i4, int i5) {
                            Ref.IntRef intRef2 = intRef;
                            if (i2 - intRef2.element < scaledTouchSlop) {
                                return;
                            }
                            intRef2.element = i2;
                            NewBottomTabScene newBottomTabScene = this;
                            TabHost tabHost6 = newBottomTabScene.f;
                            if (tabHost6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tabHost");
                                tabHost6 = null;
                            }
                            LinearLayout linearLayoutLLJJJIL2 = this.LLJJJIL();
                            Intrinsics.checkNotNullExpressionValue(linearLayoutLLJJJIL2, "access$getTabContainer(...)");
                            newBottomTabScene.LLJLIL(tabHost6, linearLayoutLLJJJIL2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, i);
                        }
                    });
                }
            } else {
                i++;
            }
        }
        Iterator it3 = ((ArrayList) this.j).iterator();
        while (it3.hasNext()) {
            Object next = it3.next();
            TabHost tabHost6 = this.f;
            if (tabHost6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabHost");
                tabHost6 = null;
            }
            tabHost6.h.add(next);
        }
        TabHost tabHost7 = this.f;
        if (tabHost7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
            tabHost7 = null;
        }
        tabHost7.setAccessibilityTraversalAfter(R.id._0uf_res_0x7f0aaeae);
        TabHost tabHost8 = this.f;
        if (tabHost8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabHost");
        } else {
            tabHost2 = tabHost8;
        }
        tabHost2.setScrollFlyingOptimize(true);
        C689040Qtf<Pair<Boolean, Boolean>> c689040Qtf = this.b;
        if (c689040Qtf != null) {
            c689040Qtf.observe(this, new AObjectS286S0100000_16(this, 267));
        }
        ((ImageView) this.h.getValue()).setVisibility(8);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.shootmode.NewBottomTabScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C687130Qqa) obj).LIZ;
            }
        }, null, new ALambdaS900S0100000_16(this, 614), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.shootmode.NewBottomTabScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C687130Qqa) obj).LIZIZ;
            }
        }, null, new ALambdaS900S0100000_16(this, 615), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.shootmode.NewBottomTabScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C687130Qqa) obj).LIZJ;
            }
        }, null, new ALambdaS900S0100000_16(this, 616), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.shootmode.NewBottomTabScene$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C687130Qqa) obj).LIZLLL;
            }
        }, null, new ALambdaS900S0100000_16(this, 617), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.shootmode.NewBottomTabScene$initObserver$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C687130Qqa) obj).LJ;
            }
        }, null, new ALambdaS900S0100000_16(this, 608), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.shootmode.NewBottomTabScene$initObserver$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C687130Qqa) obj).LJI;
            }
        }, null, new ALambdaS900S0100000_16(this, 609), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.shootmode.NewBottomTabScene$initObserver$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C687130Qqa) obj).LJIIIIZZ;
            }
        }, null, new ALambdaS900S0100000_16(this, 610), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.shootmode.NewBottomTabScene$initObserver$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C687130Qqa) obj).LJFF;
            }
        }, null, new ALambdaS900S0100000_16(this, 611), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.shootmode.NewBottomTabScene$initObserver$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C687130Qqa) obj).LJIIIZ;
            }
        }, null, new ALambdaS900S0100000_16(this, 612), 2, null);
        this.c.subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 613), 42));
        this.d.invoke();
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d443b, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void LLJLIL(TabHost tabHost, LinearLayout linearLayout, View view, int i) {
        if (!this.k) {
            Rect rect = new Rect();
            linearLayout.getChildVisibleRect(view, rect, new Point(0, 0));
            if (rect.right > 0 && rect.left < tabHost.getWidth()) {
                this.k = true;
                CreativeMonitorExperiment.LJII("shoot_page_tab_expose", new ALambdaS120S0101000_16(this, i, 8));
            }
        }
    }

    public NewBottomTabScene(List<InterfaceC687120QqZ> tabList, C689040Qtf<Pair<Boolean, Boolean>> c689040Qtf, ReplaySubject<Pair<InterfaceC687120QqZ, Boolean>> asyncRegisterShootModeUIEvent, Function0<Unit> onViewCreated, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        Intrinsics.checkNotNullParameter(asyncRegisterShootModeUIEvent, "asyncRegisterShootModeUIEvent");
        Intrinsics.checkNotNullParameter(onViewCreated, "onViewCreated");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.a = tabList;
        this.b = c689040Qtf;
        this.c = asyncRegisterShootModeUIEvent;
        this.d = onViewCreated;
        this.e = shortVideoContext;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 648));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 647));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 649));
        this.j = new ArrayList();
    }
}
