package com.bytedance.dux.selection;

import X.C08LM;
import X.C0FWI;
import X.C0XNL;
import X.C10D1;
import X.C839270WpO;
import X.InterfaceC839310WpS;
import X.InterfaceC839320WpT;
import X.InterfaceC839360WpX;
import X.InterfaceC839370WpY;
import Y.ACListenerS12S0201000_20;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.api.DuxComponent;
import com.bytedance.dux.common.DuxConfig;
import com.bytedance.dux.common.PadAdaptScene;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.largefont.DuxLargeFontHelper;
import com.bytedance.dux.radio.DuxRadio;
import com.bytedance.dux.selection.DuxSelectionPanelView;
import com.bytedance.dux.selection.DuxSingleSelectionPanelView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public abstract class DuxSelectionPanelView extends LinearLayout {
    public static final DuxComponent r = DuxComponent.SELECTION;
    public final boolean a;
    public final boolean b;
    public final LinearLayout c;
    public final FrameLayout d;
    public final NestedScrollView e;
    public final ConstraintLayout f;
    public InterfaceC839360WpX g;
    public boolean h;
    public View i;
    public boolean j;
    public final List<DuxSelectionPanelItemView> k;
    public DuxSingleSelectionPanelView.OnItemSelectListener l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC839320WpT f7516m;
    public InterfaceC839370WpY n;
    public boolean o;
    public final List<C0FWI<? super SelectionItemData>> p;
    public final List<SelectionItemData> q;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DuxSelectionPanelView(Context context, AttributeSet attributeSet) {
        this(0, 60, context, attributeSet, (Boolean) null, (boolean) (0 == true ? 1 : 0));
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxSelectionPanelView(Context context, AttributeSet attributeSet, int i, Boolean bool) {
        this(i, 48, context, attributeSet, bool, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public abstract void LJ();

    public abstract boolean LJFF();

    public abstract void select(int i);

    public static class SelectionItemData {
        public final Drawable LIZ;
        public final String LIZIZ;
        public final String LIZJ;

        /* JADX WARN: Multi-variable type inference failed */
        public SelectionItemData() {
            this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 15);
        }

        public Drawable LIZ() {
            return this.LIZ;
        }

        public String LIZIZ() {
            return this.LIZJ;
        }

        public String LIZJ() {
            return this.LIZIZ;
        }

        public SelectionItemData(Drawable drawable, String str, String str2) {
            this.LIZ = drawable;
            this.LIZIZ = str;
            this.LIZJ = str2;
        }

        public /* synthetic */ SelectionItemData(Drawable drawable, String str, String str2, int i) {
            this((i & 1) != 0 ? null : drawable, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2);
        }
    }

    public final boolean getAdaptLargeFont() {
        return this.o;
    }

    public final List<DuxSelectionPanelItemView> getItemViews() {
        return this.k;
    }

    public final DuxSingleSelectionPanelView.OnItemSelectListener getOnItemSelectListener() {
        return this.l;
    }

    public final InterfaceC839370WpY getOnItemSelectedListener() {
        return this.n;
    }

    public final InterfaceC839320WpT getOnMultiItemSelectListener() {
        return this.f7516m;
    }

    public final void LJI() {
        this.f.setMinHeight(0);
        this.f.setMinimumHeight(0);
        this.h = false;
    }

    public final void LJII() {
        getBottomDivider().setVisibility(0);
    }

    public final View getBottomDivider() {
        View view = this.i;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bottomDivider");
        return null;
    }

    public final void LIZ() {
        boolean z = DuxConfig.LIZ;
        if (!DuxConfig.LIZIZ(PadAdaptScene.SELECTION_PANEL)) {
            return;
        }
        LJI();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iLIZLLL = C10D1.LIZLLL(context);
        if (iLIZLLL == -1) {
            LJ();
        } else {
            setScrollViewHeight(iLIZLLL);
        }
    }

    public final void LIZJ() {
        if (!LJFF()) {
            if (this.l != null || this.n != null) {
                Iterator it = ((ArrayList) this.k).iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    DuxSelectionPanelItemView duxSelectionPanelItemView = (DuxSelectionPanelItemView) next;
                    if (duxSelectionPanelItemView.D1()) {
                        DuxSingleSelectionPanelView.OnItemSelectListener onItemSelectListener = this.l;
                        if (onItemSelectListener != null) {
                            onItemSelectListener.onItemSelected(duxSelectionPanelItemView, i);
                        }
                        InterfaceC839370WpY interfaceC839370WpY = this.n;
                        if (interfaceC839370WpY != null) {
                            interfaceC839370WpY.LIZ(duxSelectionPanelItemView, (SelectionItemData) CollectionsKt___CollectionsKt.getOrNull(this.q, i));
                            return;
                        }
                        return;
                    }
                    i = i2;
                }
            }
        }
    }

    public final void LIZLLL() {
        if (LJFF() && this.f7516m != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = ((ArrayList) this.k).iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                DuxSelectionPanelItemView duxSelectionPanelItemView = (DuxSelectionPanelItemView) next;
                if (duxSelectionPanelItemView.D1()) {
                    arrayList.add(duxSelectionPanelItemView);
                    arrayList2.add(Integer.valueOf(i));
                }
                i = i2;
            }
            InterfaceC839320WpT interfaceC839320WpT = this.f7516m;
            if (interfaceC839320WpT != null) {
                interfaceC839320WpT.LIZ(arrayList, arrayList2);
            }
        }
    }

    public final void setAdaptLargeFont(boolean z) {
        this.o = z;
    }

    public final void setOnItemSelectListener(DuxSingleSelectionPanelView.OnItemSelectListener onItemSelectListener) {
        this.l = onItemSelectListener;
    }

    public final void setOnItemSelectedListener(InterfaceC839370WpY interfaceC839370WpY) {
        this.n = interfaceC839370WpY;
    }

    public final void setOnMultiItemSelectListener(InterfaceC839320WpT interfaceC839320WpT) {
        this.f7516m = interfaceC839320WpT;
    }

    public final void showDividers(boolean z) {
        this.j = z;
    }

    public final void callConcreteItemSelected(int i) {
        InterfaceC839320WpT interfaceC839320WpT = this.f7516m;
        if (interfaceC839320WpT != null) {
            interfaceC839320WpT.LIZIZ();
        }
    }

    public final void setBottomDivider(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.i = view;
    }

    public final void setIconLoader(InterfaceC839360WpX loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        this.g = loader;
    }

    public final int dpToPx(int i) {
        return MathKt__MathJVMKt.roundToInt(getResources().getDisplayMetrics().density * i);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.sel5.DuxSelectionPanelView", "com_bytedance_dux_selection_DuxSelectionPanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setScrollViewHeight(int i) {
        ConstraintLayout.LayoutParams layoutParams;
        if (this.o) {
            ViewGroup.LayoutParams layoutParams2 = this.e.getLayoutParams();
            if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
                ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
                ((ViewGroup.MarginLayoutParams) layoutParams).height = i;
            } else {
                layoutParams = new ConstraintLayout.LayoutParams(-1, i);
            }
        } else {
            layoutParams = new ConstraintLayout.LayoutParams(-1, i);
        }
        if (((ArrayList) this.k).size() < 4 && this.h) {
            ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-1, -2);
            layoutParams3.topToBottom = -1;
            layoutParams3.bottomToBottom = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, layoutParams3);
            layoutParams.bottomToTop = -1;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, layoutParams);
    }

    public final <T extends SelectionItemData> void setItemView(List<? extends Pair<? extends T, ? extends InterfaceC839310WpS<T>>> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        ((ArrayList) this.p).clear();
        List<DuxSelectionPanelItemView> list = this.k;
        if (list != null) {
            ((ArrayList) list).clear();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.c);
        int i = 0;
        for (Object obj : items) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Pair pair = (Pair) obj;
            SelectionItemData selectionItemData = (SelectionItemData) pair.getFirst();
            C839270WpO c839270WpOLIZ = ((InterfaceC839310WpS) pair.getSecond()).LIZ(selectionItemData);
            ((ArrayList) this.q).add(selectionItemData);
            if ((c839270WpOLIZ instanceof C0FWI) && c839270WpOLIZ != null) {
                ((ArrayList) this.p).add(c839270WpOLIZ);
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C08LM c08lmLIZIZ = c839270WpOLIZ.LIZIZ(context, this.j, this.o, this.a);
            List<DuxSelectionPanelItemView> list2 = this.k;
            c08lmLIZIZ.setSelectMode(LJFF());
            if (selectionItemData.LIZ() == null && TextUtils.isEmpty(selectionItemData.LIZIZ())) {
                ViewExtensionsKt.makeGone(c08lmLIZIZ.getIconView());
            } else {
                ViewExtensionsKt.LJIIIIZZ(c08lmLIZIZ.getIconView());
                InterfaceC839360WpX interfaceC839360WpX = this.g;
                DuxImageView iconView = c08lmLIZIZ.getIconView();
                Context context2 = c08lmLIZIZ.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                interfaceC839360WpX.LIZ(iconView, selectionItemData, context2);
            }
            c08lmLIZIZ.getTextView().setText(selectionItemData.LIZJ());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c08lmLIZIZ, new ACListenerS12S0201000_20(this, c08lmLIZIZ, i, 1));
            DuxRadio radioView = c08lmLIZIZ.getRadioView();
            if (this.b) {
                radioView.setAdaptDarkModeForStyle1(true);
            }
            this.c.addView(c08lmLIZIZ);
            c839270WpOLIZ.LIZ(this.c, c08lmLIZIZ, selectionItemData);
            ((ArrayList) list2).add(c08lmLIZIZ);
            i = i2;
        }
        ViewExtensionsKt.makeGone(((DuxSelectionPanelItemView) CollectionsKt___CollectionsKt.last((List) this.k)).h);
        LJ();
        LIZ();
    }

    public final void setItems(List<? extends SelectionItemData> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        int i = 0;
        for (Object obj : items) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            SelectionItemData selectionItemData = (SelectionItemData) obj;
            List<DuxSelectionPanelItemView> list = this.k;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DuxSelectionPanelItemView duxSelectionPanelItemView = new DuxSelectionPanelItemView(context, null, false, this.j, Boolean.valueOf(this.o), this.a);
            duxSelectionPanelItemView.setSelectMode(LJFF());
            if (selectionItemData.LIZ() == null && TextUtils.isEmpty(selectionItemData.LIZIZ())) {
                ViewExtensionsKt.makeGone(duxSelectionPanelItemView.getIconView());
            } else {
                ViewExtensionsKt.LJIIIIZZ(duxSelectionPanelItemView.getIconView());
                InterfaceC839360WpX interfaceC839360WpX = this.g;
                DuxImageView iconView = duxSelectionPanelItemView.getIconView();
                Context context2 = duxSelectionPanelItemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                interfaceC839360WpX.LIZ(iconView, selectionItemData, context2);
            }
            duxSelectionPanelItemView.getTextView().setText(selectionItemData.LIZJ());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxSelectionPanelItemView, new ACListenerS12S0201000_20(this, duxSelectionPanelItemView, i, 2));
            DuxRadio radioView = duxSelectionPanelItemView.getRadioView();
            if (this.b) {
                radioView.setAdaptDarkModeForStyle1(true);
            }
            this.c.addView(duxSelectionPanelItemView);
            ((ArrayList) list).add(duxSelectionPanelItemView);
            i = i2;
        }
        ViewExtensionsKt.makeGone(((DuxSelectionPanelItemView) CollectionsKt___CollectionsKt.last((List) this.k)).h);
        LJ();
        LIZ();
    }

    public static void LIZIZ(DuxSelectionPanelView duxSelectionPanelView, ConstraintLayout view) {
        duxSelectionPanelView.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        duxSelectionPanelView.d.addView(view);
    }

    public final void setItemMargin(int i, int i2, int i3, int i4) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.f.getLayoutParams());
        layoutParams.setMargins(i, i2, i3, i4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f, layoutParams);
        this.f.requestLayout();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DuxSelectionPanelView(int i, int i2, Context context, AttributeSet attributeSet, Boolean bool, boolean z) {
        boolean z2 = z;
        int i3 = i;
        this((i2 & 4) != 0 ? R.style.__res_0x7f1203c0 : i3, context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 8) == 0 ? bool : null, (i2 & 16) != 0 ? false : z2, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxSelectionPanelView(int i, Context context, AttributeSet attributeSet, Boolean bool, boolean z, boolean z2) {
        super(new ContextThemeWrapper(context, i), attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = z;
        this.b = z2;
        this.g = new InterfaceC839360WpX() { // from class: X.0WpP
            @Override // X.InterfaceC839360WpX
            public final void LIZ(DuxImageView iconImageView, DuxSelectionPanelView.SelectionItemData data, Context context2) {
                Intrinsics.checkNotNullParameter(iconImageView, "iconImageView");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(context2, "context");
                iconImageView.setImageDrawable(data.LIZ());
            }
        };
        this.h = true;
        this.k = new ArrayList();
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.o = DuxLargeFontHelper.LIZ(r, bool);
        this.p = new ArrayList();
        this.q = new ArrayList();
        LinearLayout.inflate(getContext(), R.layout.__res_0x7f0d0c39, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, -1));
        setOrientation(1);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jqf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.c = linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cgo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.md7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        NestedScrollView nestedScrollView = (NestedScrollView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.e = nestedScrollView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tmc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.a7l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        setBottomDivider(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
        if (this.o) {
            linearLayout.setPadding(0, 0, 0, 0);
        }
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        BreakPointConfig breakPointConfig = new BreakPointConfig(nestedScrollView);
        OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.0WpV
            @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
            public final void onChange(BreakPointUpdate breakPointUpdate) {
                Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                this.a.LIZ();
            }
        };
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LIZIZ(breakPointConfig, true, onBreakPointChangeListener);
    }
}
