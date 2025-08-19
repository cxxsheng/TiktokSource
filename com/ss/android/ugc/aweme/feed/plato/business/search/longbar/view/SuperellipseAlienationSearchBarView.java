package com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view;

import X.C0XNL;
import X.C1068910doU;
import X.C1225570htA;
import X.C2207261BKf;
import Y.ACListenerS63S0100000_26;
import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.viewmodel.SearchLongBarViewModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class SuperellipseAlienationSearchBarView extends CommonSearchLongBarView {

    /* renamed from: m, reason: collision with root package name */
    public final String f9995m;
    public final String n;
    public final Lazy o;
    public final View p;
    public final View q;
    public final TextView r;
    public final TextView s;

    @Override // com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SearchLongBarBaseView
    public String getSearchEntranceStyle() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SearchLongBarBaseView, android.view.View
    public String getTag() {
        return this.f9995m;
    }

    private final C2207261BKf getNitaView() {
        return (C2207261BKf) this.o.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SearchLongBarBaseView
    public final void LIZLLL() {
        super.LIZLLL();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SuperellipseAlienationSearchBarView$initAction$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, SuperellipseAlienationSearchBarView$initAction$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(SuperellipseAlienationSearchBarView$initAction$1 superellipseAlienationSearchBarView$initAction$1, View view) {
                String simpleName;
                SuperellipseAlienationSearchBarView superellipseAlienationSearchBarView = superellipseAlienationSearchBarView$initAction$1.a;
                superellipseAlienationSearchBarView.LJIILL(new ALambdaS910S0100000_26(superellipseAlienationSearchBarView, 202));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(superellipseAlienationSearchBarView$initAction$1.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.sea.lon9.v.SuperellipseAlienationSearchBarView$initAction$1", "com_ss_android_ugc_aweme_feed_plato_business_search_longbar_view_SuperellipseAlienationSearchBarView$initAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        TextView textView = this.s;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS63S0100000_26(this, 19));
        }
    }

    private final View getRoot() {
        View viewInflate;
        if (getNitaView() != null) {
            C2207261BKf nitaView = getNitaView();
            Intrinsics.checkNotNull(nitaView);
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            viewInflate = AbsGlobalNitaView.getReuseViewWithActvity$default(nitaView, R.layout.__res_0x7f0d116e, (Activity) context, false, 4, null);
        } else {
            viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d116e, null);
        }
        addView(viewInflate);
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    public final Map<String, String> getSearchParams() {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        SearchLongBarViewModel viewModel = getViewModel();
        if (viewModel != null && viewModel.Zk1() != null) {
            linkedHashMap.put("needBack2Origin", ProfileManager.VERSION);
            linkedHashMap.put("search_from", "search_bar_outer");
            C1225570htA value = viewModel.c.getValue();
            if (value != null && (str = value.LJ) != null) {
                linkedHashMap.put("search_qrec_impr_id", str);
                linkedHashMap.put("box_impr_id", str);
            }
        }
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SearchLongBarBaseView
    public final void LIZIZ() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = -1;
            layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 41, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            float f = 16;
            layoutParams2.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), (getStatusBarHeight() + getTitleBarHeight()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SearchLongBarBaseView
    public final void LJIILJJIL(C1225570htA model) {
        Intrinsics.checkNotNullParameter(model, "model");
        super.LJIILJJIL(model);
        TextView textView = this.r;
        if (textView != null) {
            textView.setText(model.LIZJ);
        }
        LJIILL(new ALambdaS499S0200000_26(model, this, 38));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.CommonSearchLongBarView, com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SearchLongBarBaseView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.sea.lon9.v.SuperellipseAlienationSearchBarView", "com_ss_android_ugc_aweme_feed_plato_business_search_longbar_view_SuperellipseAlienationSearchBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuperellipseAlienationSearchBarView(FragmentActivity context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f9995m = "SuperellipseAlienationSearchBarView";
        this.n = "long_bar_new";
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(345));
        View root = getRoot();
        this.p = root;
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id._35e_res_0x7f0ac34f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.m51);
        this.r = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id._3ch_res_0x7f0abebd);
        this.s = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.x9v);
        setTag(C1068910doU.LIZIZ.LIZLLL());
    }
}
