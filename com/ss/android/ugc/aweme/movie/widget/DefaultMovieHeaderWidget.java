package com.ss.android.ugc.aweme.movie.widget;

import O.O;
import X.C098S;
import X.C0R1K;
import X.C1072340du1;
import X.C10OL;
import X.C1328340kYv;
import X.C1335300kk9;
import X.C1336170klY;
import X.C1339690krE;
import X.C1342040kv1;
import X.C1342130kvA;
import X.C1342150kvC;
import X.C1342200kvH;
import X.C1B0H;
import X.C2249061Cth;
import X.C432540Gqv;
import X.C555070Lj4;
import X.C693630R2o;
import X.InterfaceC1334110kiE;
import X.InterfaceC1342270kvO;
import Y.ACListenerS16S0200000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.movie.presenter.MovieDetailState;
import com.ss.android.ugc.aweme.movie.presenter.MovieDetailViewModel;
import com.ss.android.ugc.aweme.movie.widget.DefaultMovieHeaderWidget;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.shortvideo.model.MvModel;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import com.ss.android.ugc.aweme.tools_detail.common.view.WelfareActivityView;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS965S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty1;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public class DefaultMovieHeaderWidget implements InterfaceC1342270kvO<C1342200kvH>, BaseJediView, View.OnClickListener {
    public C1342130kvA A;
    public BubblePopupWindow B;
    public C1328340kYv C;
    public boolean D;
    public final FragmentActivity a;
    public final Lifecycle b;
    public final MovieDetailViewModel c;
    public final String d;
    public final Integer e;
    public final String f;
    public final String g;
    public final Boolean h;
    public ViewGroup i;
    public RemoteImageView j;
    public DmtTextView k;
    public DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f11360m;
    public TextView n;
    public ViewGroup o;
    public CheckableImageView p;
    public DmtTextView q;
    public ViewGroup r;
    public AvatarImageWithVerify s;

    /* renamed from: t, reason: collision with root package name */
    public DmtTextView f11361t;
    public ViewStub u;
    public DuxTextView v;
    public WelfareActivityView w;
    public TextView x;
    public TextView y;
    public View z;

    public int LJ() {
        return R.layout.__res_0x7f0d3738;
    }

    public int LJFF(boolean z) {
        return z ? R.drawable.__res_0x7f084238 : R.drawable.__res_0x7f081732;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.b;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    public final ViewGroup LJI() {
        ViewGroup viewGroup = this.o;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mCollectProp");
        return null;
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final boolean LIZLLL() {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
            DmtToast.makeNeutralToast(appContextManager.getApplicationContext(), R.string.__res_0x7f116154).show();
            return false;
        }
        return true;
    }

    public final boolean LJIIIIZZ() {
        Integer num = this.e;
        if (num != null && num.intValue() == 12) {
            C1342130kvA c1342130kvA = this.A;
            if (c1342130kvA == null || c1342130kvA.LIZLLL() == null) {
                return false;
            }
        } else {
            IntRange intRange = new IntRange(1, 3);
            Integer num2 = this.e;
            if (num2 == null || !intRange.contains(num2.intValue())) {
                return false;
            }
        }
        return true;
    }

    public final void LJIIJ() {
        C1335300kk9.LIZIZ("mv_anchor_page", "mv");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("from_group_id", this.f);
        eventMapBuilderNewBuilder.appendParam("mv_type", LJII(this.e));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("favourite_mv_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.movie.widget.DefaultMovieHeaderWidget", "com.ss.android.ugc.aweme.movie.widget.DefaultMovieHeaderWidget", "onShowCollectTips", "()V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI() {
        /*
            r6 = this;
            X.0kvA r0 = r6.A
            r5 = 0
            if (r0 == 0) goto L2b
            boolean r0 = X.C432540Gqv.LIZIZ(r0)
            r4 = 1
            if (r0 != r4) goto L2b
        Lc:
            org.greenrobot.eventbus.EventBus r3 = org.greenrobot.eventbus.EventBus.getDefault()
            com.ss.android.ugc.aweme.tools.cutsamemv.event.TemplateCollectEvent r2 = new com.ss.android.ugc.aweme.tools.cutsamemv.event.TemplateCollectEvent
            X.0kvA r1 = r6.A
            if (r1 == 0) goto L2a
            java.lang.Integer r0 = r6.e
            if (r0 == 0) goto L1e
            int r5 = r0.intValue()
        L1e:
            com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem r0 = X.C432540Gqv.LJ(r5, r1)
            if (r0 == 0) goto L2a
            r2.<init>(r4, r0)
            r3.post(r2)
        L2a:
            return
        L2b:
            r4 = 0
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.movie.widget.DefaultMovieHeaderWidget.LJIIJJI():void");
    }

    public final void LJIIIZ() {
        int i;
        C1335300kk9.LIZ("mv_anchor_page", "mv");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("from_group_id", this.f);
        eventMapBuilderNewBuilder.appendParam("mv_type", LJII(this.e));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_favourite_collection_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.movie.widget.DefaultMovieHeaderWidget", "com.ss.android.ugc.aweme.movie.widget.DefaultMovieHeaderWidget", "onClickCollectTips", "()V", "0");
        IExternalService.Companion companion = IExternalService.Companion;
        if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().landingProfileAfterCollecting()) {
            FragmentActivity fragmentActivity = this.a;
            if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().profileEffectTemplateTab()) {
                i = 22;
            } else {
                i = 15;
            }
            C10OL.LIZ(fragmentActivity, i, "mv_anchor_page", "toast");
            return;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.a, "aweme://favorite");
        smartRouteBuildRoute.withParam("enter_from", "mv_anchor_page");
        smartRouteBuildRoute.withParam("enter_method", "toast");
        smartRouteBuildRoute.withParam("tab_name", "template");
        smartRouteBuildRoute.open();
    }

    @Override // X.InterfaceC1342270kvO
    public final boolean LIZIZ(NewFaceStickerBean newFaceStickerBean) {
        return C1342040kv1.LIZIZ(newFaceStickerBean);
    }

    public final String LJII(Integer num) {
        Boolean boolValueOf;
        TemplateResponseItem templateResponseItemLIZLLL;
        String extra;
        if (num != null && num.intValue() == 12) {
            C1342130kvA c1342130kvA = this.A;
            if (c1342130kvA != null && c1342130kvA.LIZLLL() != null) {
                return "jianying_mv";
            }
            return "mv";
        }
        C1339690krE c1339690krE = C1339690krE.LIZ;
        C1342130kvA c1342130kvA2 = this.A;
        if (c1342130kvA2 != null && (templateResponseItemLIZLLL = c1342130kvA2.LIZLLL()) != null && (extra = templateResponseItemLIZLLL.getExtra()) != null) {
            boolValueOf = Boolean.valueOf(StringsKt__StringsKt.contains((CharSequence) extra, (CharSequence) "DYNAMIC_T", true));
        } else {
            boolValueOf = null;
        }
        boolean zLIZIZ = C098S.LIZIZ(boolValueOf);
        c1339690krE.getClass();
        return C1339690krE.LIZIZ(zLIZIZ ? 1 : 0, num);
    }

    public final void LJIILIIL(User user) {
        String str;
        C2249061Cth.LIZLLL();
        C2249061Cth c2249061Cth = C2249061Cth.LJFF;
        C1B0H c1b0h = new C1B0H(O.C("aweme://user/profile/", user.getUid()));
        c1b0h.LIZIZ("sec_user_id", user.getSecUid());
        c1b0h.LIZIZ("enter_from", "prop_page");
        c2249061Cth.LJIIIZ(c1b0h.LIZJ());
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_name");
        eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
        eventMapBuilderNewBuilder.appendParam("relation_tag", user.getFollowStatus());
        if (LJIIIIZZ()) {
            str = "jianying_mv_page";
        } else {
            str = "mv_page";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        TrackerAttributionWrapper.LJFF("enter_personal_detail", eventMapBuilderNewBuilder.builder(), C1336170klY.LIZIZ(this.c.b, "enter_personal_detail"), "com.ss.android.ugc.aweme.movie.widget.DefaultMovieHeaderWidget", "com.ss.android.ugc.aweme.movie.widget.DefaultMovieHeaderWidget", "toAuthorProfile", "(Lcom/ss/android/ugc/aweme/profile/model/User;)V");
    }

    public final void LJIILL(C1342130kvA c1342130kvA) {
        boolean z;
        int i;
        Integer num = this.e;
        if (num != null && num.intValue() == 14) {
            z = true;
        } else {
            z = false;
        }
        DmtTextView dmtTextView = null;
        if (z && !IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().optCollectService()) {
            LJI().setVisibility(4);
            return;
        }
        if (c1342130kvA.LJ() && IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().optCollectService()) {
            LJI().setVisibility(4);
            return;
        }
        LJI().setVisibility(0);
        CheckableImageView checkableImageView = this.p;
        if (checkableImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCollectIv");
            checkableImageView = null;
        }
        checkableImageView.setImageResource(LJFF(C432540Gqv.LIZIZ(c1342130kvA)));
        DmtTextView dmtTextView2 = this.q;
        if (dmtTextView2 != null) {
            dmtTextView = dmtTextView2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("mCollectTxt");
        }
        if (C432540Gqv.LIZIZ(c1342130kvA)) {
            i = R.string.__res_0x7f115fb8;
        } else {
            i = R.string.__res_0x7f1185ee;
        }
        dmtTextView.setText(i);
        if (!this.D) {
            this.D = true;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.g);
            eventMapBuilderNewBuilder.appendParam("from_group_id", this.f);
            eventMapBuilderNewBuilder.appendParam("mv_type", LJII(this.e));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("favourite_icon_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.movie.widget.DefaultMovieHeaderWidget", "com.ss.android.ugc.aweme.movie.widget.DefaultMovieHeaderWidget", "updateCollectUI", "(Lcom/ss/android/ugc/aweme/movie/model/MvDetailModel;)V", "0");
        }
    }

    @Override // X.InterfaceC1342490kvk
    public void LIZ(ViewGroup container) throws Throwable {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), R.layout.__res_0x7f0d3739, container, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kkj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(viewGroup2, "<set-?>");
        this.i = viewGroup2;
        ViewGroup viewGroup3 = null;
        if (C098S.LIZIZ(this.h)) {
            ViewGroup viewGroup4 = this.i;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerLayout");
                viewGroup4 = null;
            }
            ViewGroup.LayoutParams layoutParams = viewGroup4.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rlk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        RemoteImageView remoteImageView = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(remoteImageView, "<set-?>");
        this.j = remoteImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rl0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNullParameter(dmtTextView, "<set-?>");
        this.k = dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rly);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        DmtTextView dmtTextView2 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        Intrinsics.checkNotNullParameter(dmtTextView2, "<set-?>");
        this.l = dmtTextView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rv5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        ViewGroup viewGroup5 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        Intrinsics.checkNotNullParameter(viewGroup5, "<set-?>");
        this.f11360m = viewGroup5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rv4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.n = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rwq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        ViewGroup viewGroup6 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        Intrinsics.checkNotNullParameter(viewGroup6, "<set-?>");
        this.o = viewGroup6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rwr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        CheckableImageView checkableImageView = (CheckableImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        Intrinsics.checkNotNullParameter(checkableImageView, "<set-?>");
        this.p = checkableImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rws);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        DmtTextView dmtTextView3 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        Intrinsics.checkNotNullParameter(dmtTextView3, "<set-?>");
        this.q = dmtTextView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rwj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        ViewStub viewStub = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        Intrinsics.checkNotNullParameter(viewStub, "<set-?>");
        this.u = viewStub;
        this.w = (WelfareActivityView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4_h_res_0x7f0aca96);
        CheckableImageView checkableImageView2 = this.p;
        if (checkableImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCollectIv");
            checkableImageView2 = null;
        }
        checkableImageView2.setOnStateChangeListener(new InterfaceC1334110kiE() { // from class: X.0kvQ
            @Override // X.InterfaceC1334110kiE
            public final void onAnimationEnd() {
            }

            @Override // X.InterfaceC1334110kiE
            public final void onStateChange(int i) {
                DefaultMovieHeaderWidget defaultMovieHeaderWidget;
                C1342130kvA c1342130kvA;
                if (i == 1 && (c1342130kvA = (defaultMovieHeaderWidget = this.LIZ).A) != null) {
                    defaultMovieHeaderWidget.c.cl1(c1342130kvA);
                }
            }
        });
        this.z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1p_res_0x7f0a04a8);
        this.y = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1i_res_0x7f0a04a1);
        this.x = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1j_res_0x7f0a04a2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.afi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.v = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        IExternalService.Companion companion = IExternalService.Companion;
        if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().enableFontScaleModeOutCamera() && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pgr)) != null) {
            IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().zoomViewGroup(viewGroup, true, false);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJI(), this);
        ViewGroup viewGroup7 = this.f11360m;
        if (viewGroup7 != null) {
            viewGroup3 = viewGroup7;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("mAuthorProfileView");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup3, this);
        selectNonNullSubscribe(this.c, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.movie.widget.DefaultMovieHeaderWidget$install$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((MovieDetailState) obj).getFavoriteStateChangedEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS965S0100000_28(this, 22));
        selectNonNullSubscribe(this.c, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.movie.widget.DefaultMovieHeaderWidget$install$4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((MovieDetailState) obj).getFavoriteSuccessEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS965S0100000_28(this, 23));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Integer numValueOf;
        String str;
        C1342130kvA c1342130kvA;
        TemplateResponseItem templateResponseItemLIZLLL;
        User author;
        MvModel mvModelLIZIZ;
        ViewEventTracker.onViewClick(view);
        Integer numValueOf2 = null;
        if (view != null) {
            numValueOf = Integer.valueOf(view.getId());
        } else {
            numValueOf = null;
        }
        ViewGroup viewGroup = this.f11360m;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAuthorProfileView");
            viewGroup = null;
        }
        int id = viewGroup.getId();
        if (numValueOf != null && numValueOf.intValue() == id) {
            if (!LIZLLL()) {
                return;
            }
            C1342130kvA c1342130kvA2 = this.A;
            if ((c1342130kvA2 != null && (mvModelLIZIZ = c1342130kvA2.LIZIZ()) != null && (author = mvModelLIZIZ.getAuthor()) != null) || ((c1342130kvA = this.A) != null && (templateResponseItemLIZLLL = c1342130kvA.LIZLLL()) != null && (author = templateResponseItemLIZLLL.getAuthor()) != null)) {
                LJIILIIL(author);
                return;
            }
            return;
        }
        int id2 = LJI().getId();
        if (numValueOf == null || numValueOf.intValue() != id2 || !LIZLLL()) {
            return;
        }
        String str2 = "";
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(this.a, "", "", null, null);
            return;
        }
        C1342130kvA c1342130kvA3 = this.A;
        if (c1342130kvA3 != null) {
            CheckableImageView checkableImageView = this.p;
            if (checkableImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCollectIv");
                checkableImageView = null;
            }
            checkableImageView.LJI();
            this.c.Zk1(c1342130kvA3);
            if (C432540Gqv.LIZIZ(c1342130kvA3)) {
                str = "favourite_mv";
            } else {
                str = "cancel_favourite_mv";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.g);
            eventMapBuilderNewBuilder.appendParam("mv_id", this.d);
            eventMapBuilderNewBuilder.appendParam("from_group_id", this.f);
            eventMapBuilderNewBuilder.appendParam("group_id", this.f);
            eventMapBuilderNewBuilder.appendParam("previous_page", this.g);
            eventMapBuilderNewBuilder.appendParam("mv_type", LJII(this.e));
            eventMapBuilderNewBuilder.appendParam("is_half_screen", C098S.LIZIZ(this.c.a) ? 1 : 0);
            if (!C098S.LIZIZ(this.h)) {
                str2 = "feed_detail";
            }
            eventMapBuilderNewBuilder.appendParam("mv_detail_type", str2);
            C1342130kvA c1342130kvA4 = this.A;
            if (c1342130kvA4 != null) {
                numValueOf2 = Integer.valueOf(ObjectExtKt.toInt(c1342130kvA4.LJ()));
            }
            eventMapBuilderNewBuilder.appendParam("is_pic_template", numValueOf2);
            TrackerAttributionWrapper.LJFF(str, eventMapBuilderNewBuilder.builder(), C1336170klY.LIZIZ(this.c.b, str), "com.ss.android.ugc.aweme.movie.widget.DefaultMovieHeaderWidget", "com.ss.android.ugc.aweme.movie.widget.DefaultMovieHeaderWidget", "handleCollect", "()V");
        }
        BubblePopupWindow bubblePopupWindow = this.B;
        if (bubblePopupWindow != null && bubblePopupWindow.isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(bubblePopupWindow);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x014e  */
    @Override // X.InterfaceC1342270kvO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void render(X.C1342200kvH r12) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.movie.widget.DefaultMovieHeaderWidget.render(java.lang.Object):void");
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    public final void LJIIL(boolean z, C1342200kvH c1342200kvH) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        if (!C1342150kvC.LIZ(c1342200kvH)) {
            return;
        }
        DuxTextView duxTextView = this.v;
        ViewGroup viewGroup = null;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aigcWarningView");
            duxTextView = null;
        }
        if (z) {
            if (TiktokSkinHelper.isNightMode()) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0DFFFFFF");
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#08000000");
            }
            duxTextView.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        }
        duxTextView.setVisibility(0);
        ViewGroup viewGroup2 = this.i;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("headerLayout");
        }
        C1072340du1.LIZ(viewGroup, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v34, types: [android.view.ViewGroup] */
    public final void LJIILJJIL(User user, C1342200kvH c1342200kvH) {
        boolean z;
        int i;
        DmtTextView dmtTextView = null;
        int i2 = 8;
        if (user == null) {
            ?? r0 = this.f11360m;
            if (r0 != 0) {
                dmtTextView = r0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("mAuthorProfileView");
            }
            dmtTextView.setVisibility(8);
            LJIIL(false, c1342200kvH);
            return;
        }
        ViewGroup viewGroup = this.f11360m;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAuthorProfileView");
            viewGroup = null;
        }
        viewGroup.setVisibility(0);
        TextView textView = this.n;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAuthorNickname");
            textView = null;
        }
        textView.setText(user.getNickname());
        if (this.r == null) {
            ViewStub viewStub = this.u;
            if (viewStub == null) {
                Intrinsics.throwUninitializedPropertyAccessException("plateAuthorViewStub");
                viewStub = null;
            }
            viewStub.setLayoutResource(LJ());
            ViewStub viewStub2 = this.u;
            if (viewStub2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("plateAuthorViewStub");
                viewStub2 = null;
            }
            View viewInflate = viewStub2.inflate();
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup2 = (ViewGroup) viewInflate;
            this.r = viewGroup2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.j0l);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            AvatarImageWithVerify avatarImageWithVerify = (AvatarImageWithVerify) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            Intrinsics.checkNotNullParameter(avatarImageWithVerify, "<set-?>");
            this.s = avatarImageWithVerify;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._1qa_res_0x7f0ab453);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            DmtTextView dmtTextView2 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            Intrinsics.checkNotNullParameter(dmtTextView2, "<set-?>");
            this.f11361t = dmtTextView2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, new ACListenerS16S0200000_2(this, user, 815));
            if (user.getVerificationType() == 6) {
                z = true;
            } else {
                z = false;
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.yui);
            if (textView2 != null) {
                if (z) {
                    i = R.string.__res_0x7f118aaa;
                } else {
                    i = R.string.__res_0x7f118aa7;
                }
                textView2.setText(C555070Lj4.LIZIZ(i));
            }
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.nti);
            if (imageView != null) {
                if (z) {
                    i2 = 0;
                }
                imageView.setVisibility(i2);
            }
        }
        AvatarImageWithVerify avatarImageWithVerify2 = this.s;
        if (avatarImageWithVerify2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPlateAuthorAvatar");
            avatarImageWithVerify2 = null;
        }
        avatarImageWithVerify2.LJFF(user.getAvatarMedium());
        AvatarImageWithVerify avatarImageWithVerify3 = this.s;
        if (avatarImageWithVerify3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPlateAuthorAvatar");
            avatarImageWithVerify3 = null;
        }
        avatarImageWithVerify3.LIZJ();
        DmtTextView dmtTextView3 = this.f11361t;
        if (dmtTextView3 != null) {
            dmtTextView = dmtTextView3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("mPlateAuthorName");
        }
        dmtTextView.setText(user.getNickname());
        LJIIL(true, c1342200kvH);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }

    public DefaultMovieHeaderWidget(FragmentActivity context, Lifecycle _lifecycle, MovieDetailViewModel viewModel, String mvId, Integer num, String str, String str2, Boolean bool) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(_lifecycle, "_lifecycle");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        this.a = context;
        this.b = _lifecycle;
        this.c = viewModel;
        this.d = mvId;
        this.e = num;
        this.f = str;
        this.g = str2;
        this.h = bool;
    }
}
