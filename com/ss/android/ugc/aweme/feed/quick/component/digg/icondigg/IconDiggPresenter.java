package com.ss.android.ugc.aweme.feed.quick.component.digg.icondigg;

import X.C0XNL;
import X.C1006503ps;
import X.C1062680deR;
import X.C1077650e2a;
import X.C1341530kuC;
import X.C14C1;
import X.C20265814Bh;
import X.C2264731Dds;
import X.C816020Vsz;
import X.InterfaceC1666690tMe;
import Y.AObjectS177S0100000_40;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.component.digg.DiggViewModel;
import com.ss.android.ugc.aweme.feed.widget.DiggAnimationView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS977S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class IconDiggPresenter extends C20265814Bh {
    public final C14C1 d;
    public final AObjectS177S0100000_40 e;
    public final IconDiggPresenter$diggClickListener$1 f;
    public final Function1<QModel, Drawable> g;
    public final Function1<QModel, Drawable> h;

    public final void a0() {
        DiggAnimationView diggAnimationView;
        View view = getQuery().find(R.id.f55).view();
        if (view instanceof DiggAnimationView) {
            diggAnimationView = (DiggAnimationView) view;
        } else {
            diggAnimationView = null;
        }
        C14C1 c14c1 = this.d;
        if (c14c1 != null && c14c1.LJIIIZ) {
            if (diggAnimationView != null) {
                diggAnimationView.LJ(diggAnimationView, c14c1.LJII);
            }
        } else {
            if (diggAnimationView == null) {
                return;
            }
            Boolean bool = (Boolean) diggAnimationView.getTag(R.id.x_a_res_0x7f0a9eaa);
            if (bool != null && bool.booleanValue()) {
                C1006503ps.LIZ(diggAnimationView);
            } else {
                if (diggAnimationView.isSelected()) {
                    return;
                }
                diggAnimationView.LJIIIIZZ();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.feed.quick.component.digg.icondigg.IconDiggPresenter$diggClickListener$1] */
    public IconDiggPresenter(C14C1 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.d = config;
        this.e = new AObjectS177S0100000_40(this, 44);
        this.f = new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.feed.quick.component.digg.icondigg.IconDiggPresenter$diggClickListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, IconDiggPresenter$diggClickListener$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(IconDiggPresenter$diggClickListener$1 iconDiggPresenter$diggClickListener$1, View view) {
                ViewParent parent;
                ViewGroup viewGroup;
                Boolean boolValueOf;
                String str;
                String str2;
                C1062680deR value = iconDiggPresenter$diggClickListener$1.a.U().al1().getValue();
                View view2 = iconDiggPresenter$diggClickListener$1.a.getQuery().find(R.id.f55).view();
                String simpleName = null;
                if (!(view2 instanceof DiggAnimationView)) {
                    view2 = null;
                }
                IconDiggPresenter iconDiggPresenter = iconDiggPresenter$diggClickListener$1.a;
                iconDiggPresenter.getClass();
                if (view2 != null) {
                    parent = view2.getParent();
                } else {
                    parent = null;
                }
                if (parent instanceof ViewGroup) {
                    viewGroup = (ViewGroup) parent;
                } else {
                    viewGroup = null;
                }
                C1341530kuC c1341530kuCV = iconDiggPresenter.V();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("check clip Config, start from ");
                sb.append(viewGroup);
                C1341530kuC.LIZ(c1341530kuCV, "IconDiggPresenter", StringBuilderCache.release(sb));
                while (viewGroup != null) {
                    if (viewGroup.getClipChildren()) {
                        C1341530kuC c1341530kuCV2 = iconDiggPresenter.V();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("clipChildren is true, maybe you should set it to false. View info: ");
                        sb2.append(viewGroup.getClass().getSimpleName());
                        sb2.append(' ');
                        sb2.append(viewGroup);
                        C1341530kuC.LIZ(c1341530kuCV2, "IconDiggPresenter", StringBuilderCache.release(sb2));
                    }
                    if (viewGroup.getClipToPadding()) {
                        C1341530kuC c1341530kuCV3 = iconDiggPresenter.V();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("clipToPadding is true, maybe you should set it to false. View info: ");
                        sb3.append(viewGroup.getClass().getSimpleName());
                        sb3.append(' ');
                        sb3.append(viewGroup);
                        C1341530kuC.LIZ(c1341530kuCV3, "IconDiggPresenter", StringBuilderCache.release(sb3));
                    }
                    ViewParent parent2 = viewGroup.getParent();
                    if (!(parent2 instanceof ViewGroup)) {
                        break;
                    } else {
                        viewGroup = (ViewGroup) parent2;
                    }
                }
                if (value != null) {
                    boolValueOf = Boolean.valueOf(value.LIZIZ);
                } else {
                    boolValueOf = null;
                }
                String str3 = "click_like";
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    iconDiggPresenter$diggClickListener$1.a.a0();
                    DiggViewModel diggViewModelU = iconDiggPresenter$diggClickListener$1.a.U();
                    FragmentActivity fragmentActivityActivity = iconDiggPresenter$diggClickListener$1.a.getQContext().activity();
                    IconDiggPresenter iconDiggPresenter2 = iconDiggPresenter$diggClickListener$1.a;
                    C14C1 c14c1 = iconDiggPresenter2.d;
                    if (c14c1 != null && (str2 = c14c1.LIZ) != null) {
                        str3 = str2;
                    }
                    diggViewModelU.dl1(fragmentActivityActivity, str3, new ALambdaS977S0100000_40(iconDiggPresenter2, 13));
                } else if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                    iconDiggPresenter$diggClickListener$1.a.a0();
                    DiggViewModel diggViewModelU2 = iconDiggPresenter$diggClickListener$1.a.U();
                    FragmentActivity fragmentActivityActivity2 = iconDiggPresenter$diggClickListener$1.a.getQContext().activity();
                    IconDiggPresenter iconDiggPresenter3 = iconDiggPresenter$diggClickListener$1.a;
                    C14C1 c14c12 = iconDiggPresenter3.d;
                    if (c14c12 != null && (str = c14c12.LIZ) != null) {
                        str3 = str;
                    }
                    diggViewModelU2.Yk1(fragmentActivityActivity2, str3, new ALambdaS977S0100000_40(iconDiggPresenter3, 14));
                } else {
                    C1341530kuC c1341530kuCV4 = iconDiggPresenter$diggClickListener$1.a.V();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("unknow digg state: ");
                    sb4.append(value);
                    C1341530kuC.LIZJ(c1341530kuCV4, "IconDiggPresenter", StringBuilderCache.release(sb4));
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(System.currentTimeMillis());
                        sb5.append(",2,");
                        sb5.append(iconDiggPresenter$diggClickListener$1.toString());
                        sb5.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb5.append(simpleName);
                        sb5.append(',');
                        sb5.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb5.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.com3.dig1.icondigg.IconDiggPresenter$diggClickListener$1", "com_ss_android_ugc_aweme_feed_quick_component_digg_icondigg_IconDiggPresenter$diggClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        this.g = new ALambdaS913S0100000_29(this, 332);
        this.h = new ALambdaS913S0100000_29(this, 333);
    }

    public final String Y(C1062680deR c1062680deR) {
        long j = c1062680deR.LIZ;
        if (j <= 0) {
            String string = getQContext().context().getString(R.string.__res_0x7f112493);
            Intrinsics.checkNotNull(string);
            return string;
        }
        C1077650e2a c1077650e2a = C1077650e2a.LIZ;
        String string2 = getQContext().context().getString(R.string.__res_0x7f112493);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return C1077650e2a.LIZIZ(c1077650e2a, j, string2, true, false, false, 16);
    }

    public final void Z(boolean z) {
        int i;
        if (!C2264731Dds.LIZJ()) {
            return;
        }
        View view = getQuery().find(R.id.f55).view();
        view.setImportantForAccessibility(1);
        Context context = getQContext().context();
        if (z) {
            i = R.string.__res_0x7f110dc8;
        } else {
            i = R.string.__res_0x7f110dca;
        }
        String string = context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
        accessibilityEventObtain.setPackageName(view.getContext().getPackageName());
        accessibilityEventObtain.setClassName(view.getClass().getName());
        accessibilityEventObtain.setSource(view);
        accessibilityEventObtain.getText().add(string);
        view.getParent().requestSendAccessibilityEvent(view, accessibilityEventObtain);
    }

    @Override // X.C20265814Bh
    public final void X(QModel model, InterfaceC1666690tMe diggParams) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(diggParams, "diggParams");
        U().al1().removeObserver(this.e);
        getQuery().find(R.id.f6f).clickListener(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C20265814Bh
    public final void W(QModel model, InterfaceC1666690tMe diggParams) {
        Drawable drawable;
        Function4<QModel, ConstraintLayout, ImageView, DuxTextView, Unit> function4;
        Function1<QModel, DuxTextView.TextSpec> function1;
        DuxTextView.TextSpec textSpecInvoke;
        Function1<QModel, Integer> function12;
        Integer numInvoke;
        Drawable drawableInvoke;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(diggParams, "diggParams");
        getQuery().find(R.id.f64).clickListener(this.f);
        U().al1().observeForever(this.e);
        C14C1 c14c1 = this.d;
        QModel qModel = this.b;
        C816020Vsz c816020Vsz = null;
        Drawable drawableInvoke2 = null;
        c816020Vsz = null;
        if (qModel != null && c14c1 != null) {
            Function1<QModel, Drawable> function13 = c14c1.LIZLLL;
            if (function13 == null && (function13 = this.g) == null) {
                drawableInvoke = null;
            } else {
                drawableInvoke = function13.invoke(qModel);
            }
            Function1<QModel, Drawable> function14 = c14c1.LIZJ;
            if (function14 != null || (function14 = this.h) != null) {
                drawableInvoke2 = function14.invoke(qModel);
            }
            c816020Vsz = new C816020Vsz(drawableInvoke2, drawableInvoke);
        }
        ConfigurableDiggAnimationView configurableDiggAnimationView = (ConfigurableDiggAnimationView) getQuery().find(R.id.f55).view();
        if (configurableDiggAnimationView.f == null) {
            configurableDiggAnimationView.f = configurableDiggAnimationView.getDrawable();
        }
        configurableDiggAnimationView.e = c816020Vsz;
        if ((c816020Vsz == null || (drawable = c816020Vsz.LIZ) == null) && (drawable = configurableDiggAnimationView.f) == null) {
            drawable = ContextCompat.getDrawable(configurableDiggAnimationView.getContext(), R.drawable.__res_0x7f0841eb);
        }
        configurableDiggAnimationView.b = drawable;
        configurableDiggAnimationView.setImageDrawable(drawable);
        C14C1 c14c12 = this.d;
        if (c14c12 != null && (function12 = c14c12.LJFF) != null && (numInvoke = function12.invoke(model)) != null) {
            ((TextView) getQuery().find(R.id.f6g).view()).setTextColor(numInvoke.intValue());
        }
        C14C1 c14c13 = this.d;
        if (c14c13 != null && (function1 = c14c13.LJI) != null && (textSpecInvoke = function1.invoke(model)) != null) {
            ((DuxTextView) getQuery().find(R.id.f6g).view()).setTextSpec(textSpecInvoke);
        }
        C14C1 c14c14 = this.d;
        if (c14c14 != null && (function4 = c14c14.LJIIIIZZ) != 0) {
            function4.invoke(model, getQuery().find(R.id.f64).view(), getQuery().find(R.id.f55).view(), getQuery().find(R.id.f6g).view());
        }
    }
}
