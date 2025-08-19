package com.bytedance.android.window.shop.home.presenter;

import X.AbstractC609590Noo;
import X.C0NJI;
import X.C596250NKa;
import X.C605410Ni4;
import X.ViewOnClickListenerC609490Noe;
import Y.AObjectS152S0100000_14;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.legacy.StatusBarUtils;
import com.bytedance.android.ec.core.utils.CStatusBarUtils;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.StatusBarFontTool;
import com.bytedance.android.window.shop.home.tab.common.WindowConstDef;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class ECWindowTopInfoBarPresenter extends AbstractC609590Noo implements View.OnClickListener {
    public ViewOnClickListenerC609490Noe h;
    public View i;
    public View j;
    public ImageView k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f7335m;
    public ImageView n;
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 678));

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            k0(this, view);
        } else {
            OperateMonitor.onClick(view, ECWindowTopInfoBarPresenter.class.getName());
            k0(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        View view = getQuery().find(R.id.g63).view();
        this.i = view;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topBarContainer");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, this);
        this.j = getQuery().find(R.id.g3w).view();
        ImageView imageView = (ImageView) getQuery().find(R.id.g6u).view();
        if (a0().i.isSplitStyle()) {
            imageView.setImageResource(R.drawable.__res_0x7f0810d8);
        }
        this.k = imageView;
        this.n = (ImageView) getQuery().find(R.id.ha0).view();
        this.l = (ImageView) getQuery().find(R.id.g60).view();
        this.f7335m = (ImageView) getQuery().find(R.id.g6z).view();
        ImageView imageView2 = this.k;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backBtn");
            imageView2 = null;
        }
        C605410Ni4<WindowLayoutType> c605410Ni4 = WindowConstDef.LIZ;
        Lazy lazy = WindowConstDef.LJIILLIIL;
        C0NJI.LJIIIZ(C596250NKa.LIZ(Float.valueOf(((Number) lazy.getValue()).floatValue())), imageView2);
        View view2 = (View) this.o.getValue();
        Intrinsics.checkNotNullExpressionValue(view2, "<get-actionButtonGroup>(...)");
        C0NJI.LJIIIZ(C596250NKa.LIZ(Float.valueOf(((Number) lazy.getValue()).floatValue())), view2);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type android.view.View.OnClickListener");
        ImageView imageView3 = this.k;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backBtn");
            imageView3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, this);
        ImageView imageView4 = this.f7335m;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreBtn");
            imageView4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, this);
        ImageView imageView5 = this.l;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchViewPlaceholder");
            imageView5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView5, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getQuery().find(R.id.g6w).view(), this);
        QContext qContext = getQContext();
        FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
        if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
            fragmentActivityFindFragmentActivity = qContext.activity();
        }
        StatusBarFontTool.INSTANCE.trySetStatusBar(fragmentActivityFindFragmentActivity, fragmentActivityFindFragmentActivity.getWindow(), false);
        CStatusBarUtils.Companion.adjustStatusBar(getQuery().find(R.id.g6d).view());
        a0().v.setValue(Integer.valueOf(StatusBarUtils.getStatusBarHeight(fragmentActivityFindFragmentActivity) + getQuery().find(R.id.g6w).view().getLayoutParams().height));
        a0().doEventAction("show_search", TuplesKt.to("enter_from", "search_window"));
        a0().u.LIZIZ(d0(), new AObjectS152S0100000_14(this, 308), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0031, code lost:
    
        if (r1.invoke(X.C282010Aui.LIZ).booleanValue() != false) goto L125;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x025e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void k0(com.bytedance.android.window.shop.home.presenter.ECWindowTopInfoBarPresenter r14, android.view.View r15) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1126
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.window.shop.home.presenter.ECWindowTopInfoBarPresenter.k0(com.bytedance.android.window.shop.home.presenter.ECWindowTopInfoBarPresenter, android.view.View):void");
    }
}
