package com.ss.android.ugc.aweme.rewarded_ad.draw.v2.presenter;

import X.C1355290lGO;
import X.C1355480lGh;
import X.C19OK;
import X.C510750Jtm;
import Y.ACListenerS49S0100000_12;
import android.animation.Animator;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.pendant_base.view.base.SimpleRoundProgress;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MainPendantPresenter extends QPresenter {
    public ViewGroup a;
    public ViewGroup b;
    public DmtTextView c;
    public DmtTextView d;
    public SimpleRoundProgress e;
    public DmtTextView f;
    public DmtTextView g;
    public DmtTextView h;
    public ViewGroup i;
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 643));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 645));
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final int f11968m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public boolean r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public Function0<? extends Aweme> f11969t;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        ((Animator) this.n.getValue()).cancel();
        ((Animator) this.o.getValue()).cancel();
        this.f11969t = null;
    }

    public MainPendantPresenter() {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        this.l = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 52.0f);
        this.f11968m = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 136.0f);
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 642));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 640));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 641));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 644));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C19OK c19ok;
        ViewGroup viewGroup = null;
        if ((qModel instanceof C19OK) && (c19ok = (C19OK) qModel) != null) {
            this.s = c19ok.a;
            this.f11969t = c19ok.c;
        }
        this.a = (ViewGroup) getQuery().find(R.id.qey).view();
        this.b = (ViewGroup) getQuery().find(R.id.qez).view();
        this.c = (DmtTextView) getQuery().find(R.id.qe0).view();
        this.d = (DmtTextView) getQuery().find(R.id.qe5).view();
        this.e = (SimpleRoundProgress) getQuery().find(R.id.qe3).view();
        this.f = (DmtTextView) getQuery().find(R.id.qe2).view();
        this.g = (DmtTextView) getQuery().find(R.id.qe1).view();
        this.h = (DmtTextView) getQuery().find(R.id.qev).view();
        this.i = (ViewGroup) getQuery().find(R.id.qe6).view();
        ((C1355290lGO) this.j.getValue()).a.observe(getQContext().activity(), new C510750Jtm(new ALambdaS913S0100000_29(this, 485)));
        ((C1355290lGO) this.j.getValue()).b.observe(getQContext().activity(), new C510750Jtm(new ALambdaS913S0100000_29(this, 486)));
        ((C1355480lGh) this.k.getValue()).a.observe(getQContext().activity(), new C510750Jtm(new ALambdaS909S0100000_25(this, 175)));
        ((C1355290lGO) this.j.getValue()).c.observe(getQContext().activity(), new C510750Jtm(new ALambdaS913S0100000_29(this, 487)));
        ((C1355480lGh) this.k.getValue()).b.observe(getQContext().activity(), new C510750Jtm(new ALambdaS896S0100000_12(this, 740)));
        ViewGroup viewGroup2 = this.i;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roundRoot");
        } else {
            viewGroup = viewGroup2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS49S0100000_12(this, 51));
    }
}
