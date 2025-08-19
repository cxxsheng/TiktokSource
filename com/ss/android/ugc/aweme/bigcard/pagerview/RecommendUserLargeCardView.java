package com.ss.android.ugc.aweme.bigcard.pagerview;

import X.AbstractC21647719h2;
import X.AbstractC874340YBp;
import X.C01B1;
import X.C03WM;
import X.C08CP;
import X.C08CQ;
import X.C0G0D;
import X.C0WV9;
import X.C0XNL;
import X.C104F;
import X.C1404830mYI;
import X.C1672040tVH;
import X.C1675200taN;
import X.C192310105h;
import X.C192315105m;
import X.C19322510bs;
import X.C19325210cJ;
import X.C19337510eI;
import X.C19357210hT;
import X.C19357310hU;
import X.C19358110hc;
import X.C19360210hx;
import X.C19362310iI;
import X.C19363210iR;
import X.C19368510jI;
import X.C19391710n2;
import X.C19442610vF;
import X.C19512111Fk;
import X.C1EAQ;
import X.C2227308hI;
import X.C2381951I6c;
import X.C556160Lkp;
import X.C562600LvD;
import X.C565630M0g;
import X.C818920Vxf;
import X.InterfaceC1477705jg;
import X.InterfaceC192309105g;
import X.InterfaceC19352610gj;
import X.InterfaceC19362810iN;
import X.InterfaceC19364210ib;
import X.InterfaceC19364910ii;
import X.InterfaceC19365210il;
import X.InterfaceC19371610jn;
import X.InterfaceC19374710kI;
import X.InterfaceC869940Xxl;
import X.RunnableC1382150lxi;
import X.RunnableC1382160lxj;
import Y.ACListenerS16S0200000_2;
import Y.AObjectS166S0100000_29;
import Y.AObserverS259S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.bigcard.AbsFeedCardView;
import com.ss.android.ugc.aweme.bigcard.exp.FamiliarFeedMateCardTextSettings;
import com.ss.android.ugc.aweme.bigcard.mate.singleuser.FamiliarMateScene;
import com.ss.android.ugc.aweme.bigcard.pagerview.LargeCardRecyclerView;
import com.ss.android.ugc.aweme.bigcard.pagerview.RecommendUserLargeCardView;
import com.ss.android.ugc.aweme.bigcard.widget.RecommendUserLargeCardAvatarImageWithVerify;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardClickEventType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.friends.ui.GroupedAvatars;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService;
import com.ss.android.ugc.aweme.profile.model.RecLargeCardUserExtra;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import com.ss.android.ugc.aweme.relation.view.RelationTagLayout;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.UserVerify;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class RecommendUserLargeCardView extends AbsFeedCardView implements InterfaceC869940Xxl<AbstractC874340YBp>, InterfaceC1477705jg, InterfaceC19364910ii {
    public boolean A;
    public final View B;
    public final String C;
    public Function1<? super Boolean, Unit> D;
    public LifecycleOwner E;
    public Function0<Unit> F;
    public Function1<? super String, Unit> G;
    public Function1<? super String, Unit> H;
    public C19360210hx I;

    /* renamed from: J, reason: collision with root package name */
    public final Set<User> f8704J;
    public List<? extends Aweme> K;
    public final Lazy L;
    public final Lazy M;
    public FragmentActivity N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f8705O;
    public String P;
    public final Lazy Q;
    public final Lazy R;
    public final Lazy S;
    public final boolean d;
    public final RecommendUserLargeCardAvatarImageWithVerify e;
    public final DmtTextView f;
    public final RelationTagLayout g;
    public final GroupedAvatars h;
    public final DmtTextView i;
    public final View j;
    public final ConstraintLayout k;
    public final SmartImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final SmartImageView f8706m;
    public final SmartImageView n;
    public final FollowUserButton o;
    public final View p;
    public final ImageView q;
    public final LargeCardRecyclerView r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final TransmitHandler f8707t;
    public final RunnableC1382150lxi u;
    public InterfaceC19365210il v;
    public final RunnableC1382160lxj w;
    public AbstractC21647719h2 x;
    public int y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public final void LJIILL() {
    }

    @Override // X.InterfaceC1477705jg
    public final /* synthetic */ void onClickDiggItem(View view, Aweme aweme, int i) {
    }

    @Override // X.InterfaceC1477705jg
    public final /* synthetic */ void onClickWithType(View view, Aweme aweme, String str, int i) {
    }

    public void setInterceptorSwapListenerInvoke(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public View getMCardView() {
        return this.B;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public ImageView getMCloseBtn() {
        return this.q;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public View getMNegativeBtn() {
        return this.p;
    }

    @Override // X.InterfaceC19364910ii
    public boolean getMPageResumed() {
        return this.A;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public FollowUserButton getMPositiveBtn() {
        return this.o;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public String getMTag() {
        return this.C;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public String getMEnterFrom() {
        return getMMobParams().LIZ;
    }

    public final RelationItemViewMobParams getMMobParams() {
        return this.v.getMobParams();
    }

    private final InterfaceC19374710kI<C19358110hc, C19357310hU, InterfaceC19371610jn> getDislikeComponent() {
        return (InterfaceC19374710kI) this.R.getValue();
    }

    private final BaseAdapter<Aweme> getMAdapter() {
        return (BaseAdapter) this.f8705O.getValue();
    }

    private final C19442610vF getMFollowUserBlock() {
        return (C19442610vF) this.S.getValue();
    }

    @Override // X.InterfaceC19364910ii
    public final void LIZJ() {
        if (getMUser() != null) {
            this.f8707t.postDelayed(this.u, 500L);
        }
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public final void LJIILIIL() {
        Function1<? super String, Unit> function1 = this.H;
        if (function1 != null) {
            function1.invoke("click_delete");
        }
    }

    public final Aweme getAweme() {
        C19360210hx c19360210hx = this.I;
        if (c19360210hx != null) {
            return c19360210hx.LIZJ;
        }
        return null;
    }

    public final C19368510jI getComponentContext() {
        return (C19368510jI) this.Q.getValue();
    }

    public final IGoldFamiliarFollowService getGoldFamiliarFollowService() {
        Object value = this.z.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IGoldFamiliarFollowService) value;
    }

    @Override // X.InterfaceC19364910ii
    public boolean getInterceptorSwapListenerInvoke() {
        getGoldFamiliarFollowService().LIZJ();
        return false;
    }

    public final InterfaceC19362810iN getMTagLayoutManager() {
        return (InterfaceC19362810iN) this.M.getValue();
    }

    public final int getMTagWidth() {
        return ((Number) this.L.getValue()).intValue();
    }

    public final User getMUser() {
        C19360210hx c19360210hx = this.I;
        if (c19360210hx != null) {
            return c19360210hx.LIZ;
        }
        return null;
    }

    private final boolean getMIsNextCard() {
        Boolean boolValueOf;
        RecLargeCardUserExtra recLargeCardUserExtra;
        User mUser = getMUser();
        if (mUser != null && (recLargeCardUserExtra = mUser.getRecLargeCardUserExtra()) != null) {
            boolValueOf = Boolean.valueOf(recLargeCardUserExtra.isNextCard());
        } else {
            boolValueOf = null;
        }
        return C0G0D.LIZLLL(boolValueOf);
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public final InterfaceC19364210ib LJIIIIZZ() {
        if (C01B1.LIZ()) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return new C2381951I6c(context, getMHelper());
        }
        return super.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public final boolean LJIILLIIL() {
        Function1<? super String, Unit> function1;
        if (!C01B1.LIZ() && (function1 = this.G) != null) {
            function1.invoke("click_follow_card");
            return true;
        }
        return true;
    }

    public final boolean LJIJI() {
        boolean z;
        List<Aweme> list;
        C19360210hx c19360210hx = this.I;
        if (c19360210hx != null && (list = c19360210hx.LIZIZ) != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final int getMOrder() {
        Integer numValueOf;
        RecLargeCardUserExtra recLargeCardUserExtra;
        User mUser = getMUser();
        if (mUser != null && (recLargeCardUserExtra = mUser.getRecLargeCardUserExtra()) != null) {
            numValueOf = Integer.valueOf(recLargeCardUserExtra.getOrder());
        } else {
            numValueOf = null;
        }
        return C0G0D.LJI(numValueOf);
    }

    public final C19357210hT getMateMobParams() {
        ALambdaS922S0100000_38 aLambdaS922S0100000_38 = new ALambdaS922S0100000_38(this, BuildConfig.VERSION_CODE);
        User mUser = getMUser();
        if (mUser != null) {
            return C19325210cJ.LIZJ(getMMobParams(), mUser, aLambdaS922S0100000_38);
        }
        return C19325210cJ.LIZLLL(getMMobParams(), aLambdaS922S0100000_38);
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public final void LJIIL() {
        FollowUserButton mPositiveBtn = getMPositiveBtn();
        mPositiveBtn.setTheme(2);
        mPositiveBtn.setUnFollowBgResId(R.drawable.__res_0x7f085c25);
        mPositiveBtn.setFollowedBgResId(R.drawable.__res_0x7f08528d);
        mPositiveBtn.setTextSize(15.0f);
        mPositiveBtn.setTextTypeface(Typeface.DEFAULT_BOLD);
        C19322510bs c19322510bs = new C19322510bs();
        FamiliarFeedMateCardTextSettings familiarFeedMateCardTextSettings = FamiliarFeedMateCardTextSettings.INSTANCE;
        c19322510bs.LIZLLL = familiarFeedMateCardTextSettings.get().getFollowBtnText();
        c19322510bs.LJ = familiarFeedMateCardTextSettings.get().getFollowBackBtnConfig();
        mPositiveBtn.setFollowUserButtonTextConfig(c19322510bs.LIZ());
        C08CQ c08cqLIZ = C08CP.LIZ(new ALambdaS922S0100000_38(this, 119));
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJJ(c08cqLIZ, new AObjectS166S0100000_29(this, 51));
        iUserService.LJIJI(c08cqLIZ, new AObjectS166S0100000_29(this, 52));
    }

    @Override // X.InterfaceC19364910ii
    public final void LJ() {
        User mUser = getMUser();
        if (mUser == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(mUser.getUid());
        sb.append('@');
        sb.append(getMMobParams().LIZ);
        sb.append('@');
        sb.append(getContext().hashCode());
        String strRelease = StringBuilderCache.release(sb);
        if (C19325210cJ.LIZ(null, getMMobParams()) && getMMobParams().LJJIFFI.add(strRelease)) {
            C104F c104fLJIILL = C19362310iI.LIZIZ.LJIILL();
            String uid = mUser.getUid();
            if (uid == null) {
                uid = "";
            }
            c104fLJIILL.LIZ(new C03WM(5, CollectionsKt__CollectionsJVMKt.listOf(uid))).subscribe();
            C19363210iR.LIZIZ.LJII(mUser, getMMobParams(), getMOrder());
            RelationService.INSTANCE.recUserLegacyService().LIZ();
            C818920Vxf.LIZ.LIZ(getMMobParams().LJJ, mUser.getUid());
        }
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public final void LJIIIZ() {
        TextView textView;
        super.LJIIIZ();
        View mNegativeBtn = getMNegativeBtn();
        if ((mNegativeBtn instanceof TextView) && (textView = (TextView) mNegativeBtn) != null) {
            String cancelFollowBtnConfig = FamiliarFeedMateCardTextSettings.INSTANCE.get().getCancelFollowBtnConfig();
            if (cancelFollowBtnConfig == null) {
                cancelFollowBtnConfig = "";
            }
            textView.setText(cancelFollowBtnConfig);
        }
        if (!C01B1.LIZ()) {
            final LargeCardRecyclerView largeCardRecyclerView = this.r;
            largeCardRecyclerView.setAdapter(getMAdapter());
            largeCardRecyclerView.setAwemeListener(new RecommendUserLargeCardView$initRecyclerView$1$1(this));
            largeCardRecyclerView.setCardLongPressListener(this.G);
            largeCardRecyclerView.setCardClickListener(new ALambdaS869S0100000_38(this, 105));
            largeCardRecyclerView.setLayoutManager(new WrapGridLayoutManager(largeCardRecyclerView.getContext(), 3, 0));
            largeCardRecyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0E5C
                public final Path a = new Path();
                public final RectF b = new RectF();
                public final Rect c = new Rect();
                public final float d;

                {
                    this.d = UIUtils.dip2Px(this.e.getContext(), 8.0f);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(c, "c");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, 0);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt == null) {
                        return;
                    }
                    parent.getDecoratedBoundsWithMargins(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, this.c);
                    RectF rectF = this.b;
                    Rect rect = this.c;
                    rectF.left = rect.left;
                    rectF.right = Float.MAX_VALUE;
                    rectF.top = rect.top;
                    rectF.bottom = Float.MAX_VALUE;
                    Path path = this.a;
                    float f = this.d;
                    path.addRoundRect(rectF, f, f, Path.Direction.CW);
                    c.clipPath(this.a);
                    this.a.reset();
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, parent.getChildCount() - 1);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 == null) {
                        return;
                    }
                    parent.getDecoratedBoundsWithMargins(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, this.c);
                    RectF rectF2 = this.b;
                    LargeCardRecyclerView largeCardRecyclerView2 = this.e;
                    rectF2.left = 0.0f;
                    rectF2.right = this.c.right - UIUtils.dip2Px(largeCardRecyclerView2.getContext(), 2.0f);
                    rectF2.top = 0.0f;
                    rectF2.bottom = this.c.bottom - UIUtils.dip2Px(largeCardRecyclerView2.getContext(), 2.0f);
                    Path path2 = this.a;
                    RectF rectF3 = this.b;
                    float f2 = this.d;
                    path2.addRoundRect(rectF3, f2, f2, Path.Direction.CW);
                    c.clipPath(this.a);
                    this.a.reset();
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    outRect.set(0, 0, (int) UIUtils.dip2Px(this.e.getContext(), 2.0f), 0);
                }
            });
            largeCardRecyclerView.setNestedScrollingEnabled(false);
        }
        if (this.d) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0lDm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecommendUserLargeCardView recommendUserLargeCardView = this.a;
                    FragmentActivity fragmentActivity = recommendUserLargeCardView.N;
                    if (fragmentActivity != null) {
                        AbstractC21647719h2.w.getClass();
                        AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivity);
                        abstractC21647719h2LIZ.rl1(fragmentActivity, new AObserverS259S0100000_29(recommendUserLargeCardView, 36));
                        recommendUserLargeCardView.x = abstractC21647719h2LIZ;
                    }
                }
            });
        } else {
            FragmentActivity fragmentActivity = this.N;
            if (fragmentActivity != null) {
                AbstractC21647719h2.w.getClass();
                AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivity);
                abstractC21647719h2LIZ.rl1(fragmentActivity, new AObserverS259S0100000_29(this, 36));
                this.x = abstractC21647719h2LIZ;
            }
        }
        getGoldFamiliarFollowService().LJIIJJI();
        C556160Lkp.LIZ.LJJIIJ(C08CP.LIZ(new ALambdaS922S0100000_38(this, 120)), new AObjectS166S0100000_29(this, 53));
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public final void LJIILJJIL() {
        Function0<Unit> function0 = this.F;
        if (function0 != null) {
            function0.invoke();
        }
        if (!NoDoubleClickUtils.LIZ(this, 500L)) {
            RelationService.INSTANCE.getFeedRecommendUserExitActionMobHelper().LIZIZ("enter_others_homepage", getMMobParams());
            C19363210iR c19363210iR = C19363210iR.LIZIZ;
            c19363210iR.LJI(getMOrder(), getMUser(), getMMobParams());
            c19363210iR.LIZLLL(getMUser(), getMMobParams(), getMOrder());
            LJIJJ("enter_profile");
            if (!Intrinsics.areEqual(getMMobParams().LIZ, "homepage_hot") && !Intrinsics.areEqual(getMMobParams().LIZ, "homepage_familiar")) {
                c19363210iR.LJIILJJIL(getContext(), getMUser(), getMMobParams(), getMOrder());
                return;
            }
            C1672040tVH c1672040tVH = new C1672040tVH(getContext().hashCode(), 0);
            c1672040tVH.LIZJ = "click_big_card";
            EventBusWrapper.post(new C1404830mYI(getMMobParams().LIZ, true));
            EventBusWrapper.post(c1672040tVH);
        }
    }

    public final void LJIIZILJ() {
        ConstraintSet constraintSet;
        int iRoundToInt;
        int iRoundToInt2;
        ConstraintSet constraintSet2 = new ConstraintSet();
        constraintSet2.clone(this.k);
        constraintSet2.clear(R.id.os5);
        if (!LJIJI()) {
            float f = 56;
            constraintSet2.connect(R.id.avatar, 3, R.id.n_s_res_0x7f0a5fb8, 3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            constraintSet2.connect(R.id.ob2, 3, R.id.avatar, 4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            constraintSet2.connect(R.id.u7x, 3, R.id.ob2, 4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            constraintSet2.connect(R.id.vmj, 3, R.id.u7x, 4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            constraintSet = constraintSet2;
            constraintSet.connect(R.id.vmj, 4, R.id.n_s_res_0x7f0a5fb8, 4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        } else {
            constraintSet2.connect(R.id.avatar, 3, R.id.n_s_res_0x7f0a5fb8, 3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            constraintSet2.connect(R.id.ob2, 3, R.id.avatar, 4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            constraintSet2.connect(R.id.vmj, 3, R.id.ob2, 4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            constraintSet2.connect(R.id.vmj, 4, R.id.fce, 3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            constraintSet2.connect(R.id.fce, 3, R.id.vmj, 4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            constraintSet = constraintSet2;
            constraintSet.connect(R.id.n_s_res_0x7f0a5fb8, 4, R.id.fce, 4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        constraintSet.applyTo(this.k);
        if (!LJIJI()) {
            float f2 = 346;
            this.k.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            getMCardView().getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.k.getLayoutParams();
        InterfaceC19364210ib mUIParam = getMUIParam();
        if (mUIParam != null) {
            iRoundToInt = mUIParam.getCardHeight();
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 374, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        layoutParams.height = iRoundToInt;
        ViewGroup.LayoutParams layoutParams2 = getMCardView().getLayoutParams();
        InterfaceC19364210ib mUIParam2 = getMUIParam();
        if (mUIParam2 != null) {
            iRoundToInt2 = mUIParam2.getCardHeight();
        } else {
            iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 374, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        layoutParams2.height = iRoundToInt2;
        getMCardView().requestLayout();
    }

    @Override // X.InterfaceC19364910ii
    public void setMPageResumed(boolean z) {
        this.A = z;
    }

    @Override // X.InterfaceC869940Xxl
    public final /* bridge */ /* synthetic */ void LJFF(RecyclerView.ViewHolder viewHolder) {
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView, X.InterfaceC19365510io
    public final void LIZ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.LIZ(newConfig);
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.10ia
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIZILJ();
            }
        });
    }

    public final void LJIJJ(String str) {
        if (Intrinsics.areEqual(getMHelper().getEventType(), "homepage_hot")) {
            C1675200taN.LIZIZ(getAweme(), getMHelper().getEventType(), str, AlienCardClickEventType.COMMON_ENTER_CARD);
        }
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.big.pag9.rec94", "com_ss_android_ugc_aweme_bigcard_pagerview_RecommendUserLargeCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC19364910ii
    public final void LIZLLL(C19360210hx struct) {
        String uid;
        String nickname;
        float f;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        boolean zAreEqual;
        boolean z;
        List<? extends Aweme> listTake;
        Aweme aweme;
        UrlModel cover;
        Aweme aweme2;
        UrlModel cover2;
        Aweme aweme3;
        int size;
        Aweme aweme4;
        Video video;
        Aweme aweme5;
        Video video2;
        Aweme aweme6;
        Video video3;
        List<Aweme> list;
        List<Aweme> list2;
        UrlModel cover3;
        String uri;
        UrlModel cover4;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        DisplayMetrics displayMetrics;
        Intrinsics.checkNotNullParameter(struct, "struct");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendUserLargeCardView.bind(): uid=");
        User user = struct.LIZ;
        UrlModel cover5 = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        sb.append(", nickname=");
        User user2 = struct.LIZ;
        if (user2 != null) {
            nickname = user2.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        C192315105m.LIZLLL(StringBuilderCache.release(sb));
        final User user3 = struct.LIZ;
        if (user3 == null) {
            return;
        }
        this.s = false;
        this.I = struct;
        this.v = FamiliarMateScene.LIZ;
        getMPositiveBtn().setUser(getMUser());
        getMFollowUserBlock().LJ(user3);
        user3.getFollowStatus();
        RecommendUserLargeCardAvatarImageWithVerify recommendUserLargeCardAvatarImageWithVerify = this.e;
        recommendUserLargeCardAvatarImageWithVerify.LJIIIIZZ();
        recommendUserLargeCardAvatarImageWithVerify.LJI(new UserVerify(user3.getAvatarMedium(), user3.getCustomVerify(), user3.getEnterpriseVerifyReason(), Integer.valueOf(user3.getVerificationType()), user3.getWeiboVerify(), user3.getAccountCertInfoStruct()), new DummyImageDisplayListener() { // from class: X.10iO
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri2, View view, Throwable th) {
                C19345510fa.LIZIZ.LIZ(this.LIZIZ.getMMobParams().LIZ, false);
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri2, View view, ImageInfo imageInfo, Animatable animatable) {
                C19345510fa.LIZIZ.LIZ(this.LIZIZ.getMMobParams().LIZ, true);
            }
        }, false);
        this.e.LJII(LJIJI());
        RecommendUserLargeCardAvatarImageWithVerify recommendUserLargeCardAvatarImageWithVerify2 = this.e;
        boolean z2 = !LJIJI();
        Context context = recommendUserLargeCardAvatarImageWithVerify2.getContext();
        float f2 = 24.0f;
        if (z2) {
            f = 56.0f;
        } else {
            f = 24.0f;
        }
        int iDip2Px = (int) UIUtils.dip2Px(context, f);
        ViewGroup.LayoutParams layoutParams = recommendUserLargeCardAvatarImageWithVerify2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = iDip2Px;
        recommendUserLargeCardAvatarImageWithVerify2.requestLayout();
        DmtTextView dmtTextView = this.f;
        if (dmtTextView != null) {
            dmtTextView.setText(UserNameUtils.LIZIZ(user3, ""));
        }
        if (LJIJI()) {
            RelationTagLayout relationTagLayout = this.g;
            if (relationTagLayout != null) {
                relationTagLayout.setVisibility(8);
            }
        } else {
            RelationTagLayout relationTagLayout2 = this.g;
            if (relationTagLayout2 != null) {
                relationTagLayout2.setVisibility(0);
            }
            RelationTagLayout relationTagLayout3 = this.g;
            ViewGroup.LayoutParams layoutParams2 = relationTagLayout3.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relationTagLayout3, marginLayoutParams);
            }
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.10iY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getMTagLayoutManager().LIZJ(this.a.getMTagWidth(), user3);
                }
            });
        }
        DmtTextView dmtTextView2 = this.i;
        String strLJJIIJ = C19391710n2.LIZIZ.LJJIIJ(user3);
        if (!TextUtils.isEmpty(strLJJIIJ)) {
            zAreEqual = Intrinsics.areEqual(strLJJIIJ, dmtTextView2.getContext().getString(R.string.__res_0x7f117594));
            this.P = strLJJIIJ;
        } else {
            if (!TextUtils.isEmpty(user3.getSignature())) {
                this.P = null;
                strLJJIIJ = user3.getSignature();
            } else {
                strLJJIIJ = dmtTextView2.getContext().getString(R.string.__res_0x7f117594);
                this.P = strLJJIIJ;
            }
            zAreEqual = true;
        }
        dmtTextView2.setText(strLJJIIJ);
        List<RelationLabelUser> relativeUserInfos = user3.getRelativeUserInfos();
        if (!zAreEqual && relativeUserInfos != null && !relativeUserInfos.isEmpty()) {
            z = true;
            this.h.LIZJ(DuxUnitExtensionKt.dp2px(36), DuxUnitExtensionKt.dp2px(24));
            this.h.setVisibility(0);
            this.h.LIZ(relativeUserInfos);
        } else {
            z = false;
            this.h.setVisibility(8);
        }
        DmtTextView dmtTextView3 = this.i;
        ViewGroup.LayoutParams layoutParams3 = dmtTextView3.getLayoutParams();
        if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
            if (z) {
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                f2 = 10.0f;
            } else {
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            marginLayoutParams2.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, displayMetrics)));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView3, marginLayoutParams2);
        }
        getDislikeComponent().LIZIZ(new C19358110hc(user3));
        C19360210hx c19360210hx = this.I;
        if (c19360210hx != null && (list2 = c19360210hx.LIZIZ) != null) {
            for (Aweme aweme7 : list2) {
                InterfaceC192309105g interfaceC192309105gRecUserService = RelationService.INSTANCE.recUserService();
                Video video4 = aweme7.getVideo();
                if (video4 != null) {
                    cover3 = video4.getCover();
                } else {
                    cover3 = null;
                }
                Video video5 = aweme7.getVideo();
                if (video5 != null && (cover4 = video5.getCover()) != null) {
                    uri = cover4.getUri();
                } else {
                    uri = null;
                }
                interfaceC192309105gRecUserService.LJI(new C192310105h(cover3, uri, "recommendCard"));
            }
        }
        C19360210hx c19360210hx2 = this.I;
        if (c19360210hx2 != null && (list = c19360210hx2.LIZIZ) != null) {
            listTake = CollectionsKt___CollectionsKt.take(list, 3);
        } else {
            listTake = null;
        }
        this.K = listTake;
        if (!C01B1.LIZ()) {
            LargeCardRecyclerView largeCardRecyclerView = this.r;
            if (LJIJI()) {
                getMAdapter().setData(this.K);
                largeCardRecyclerView.setVisibility(0);
            } else {
                largeCardRecyclerView.setVisibility(8);
            }
        } else {
            List<? extends Aweme> list3 = this.K;
            if (list3 != null && !list3.isEmpty()) {
                this.j.setVisibility(0);
                List<? extends Aweme> list4 = this.K;
                if (list4 != null) {
                    aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list4, 0);
                } else {
                    aweme = null;
                }
                List<? extends Aweme> list5 = this.K;
                if (list5 != null && (aweme6 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list5, 0)) != null && (video3 = aweme6.getVideo()) != null) {
                    cover = video3.getCover();
                } else {
                    cover = null;
                }
                SmartImageView cover1 = this.l;
                Intrinsics.checkNotNullExpressionValue(cover1, "cover1");
                LJIJ(aweme, cover, cover1);
                List<? extends Aweme> list6 = this.K;
                if (list6 != null) {
                    aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list6, 1);
                } else {
                    aweme2 = null;
                }
                List<? extends Aweme> list7 = this.K;
                if (list7 != null && (aweme5 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list7, 1)) != null && (video2 = aweme5.getVideo()) != null) {
                    cover2 = video2.getCover();
                } else {
                    cover2 = null;
                }
                SmartImageView cover22 = this.f8706m;
                Intrinsics.checkNotNullExpressionValue(cover22, "cover2");
                LJIJ(aweme2, cover2, cover22);
                List<? extends Aweme> list8 = this.K;
                if (list8 != null) {
                    aweme3 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list8, 2);
                } else {
                    aweme3 = null;
                }
                List<? extends Aweme> list9 = this.K;
                if (list9 != null && (aweme4 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list9, 2)) != null && (video = aweme4.getVideo()) != null) {
                    cover5 = video.getCover();
                }
                SmartImageView cover32 = this.n;
                Intrinsics.checkNotNullExpressionValue(cover32, "cover3");
                LJIJ(aweme3, cover5, cover32);
                List<? extends Aweme> list10 = this.K;
                if (list10 != null && (size = list10.size()) > 0) {
                    float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    if (size != 1) {
                        if (size != 2) {
                            GenericDraweeHierarchy hierarchy = this.l.getHierarchy();
                            RoundingParams roundingParams = new RoundingParams();
                            roundingParams.setCornersRadii(fRoundToInt, 0.0f, 0.0f, fRoundToInt);
                            hierarchy.setRoundingParams(roundingParams);
                            GenericDraweeHierarchy hierarchy2 = this.f8706m.getHierarchy();
                            RoundingParams roundingParams2 = new RoundingParams();
                            roundingParams2.setCornersRadius(0.0f);
                            hierarchy2.setRoundingParams(roundingParams2);
                            GenericDraweeHierarchy hierarchy3 = this.n.getHierarchy();
                            RoundingParams roundingParams3 = new RoundingParams();
                            roundingParams3.setCornersRadii(0.0f, fRoundToInt, fRoundToInt, 0.0f);
                            hierarchy3.setRoundingParams(roundingParams3);
                        } else {
                            GenericDraweeHierarchy hierarchy4 = this.l.getHierarchy();
                            RoundingParams roundingParams4 = new RoundingParams();
                            roundingParams4.setCornersRadii(fRoundToInt, 0.0f, 0.0f, fRoundToInt);
                            hierarchy4.setRoundingParams(roundingParams4);
                            GenericDraweeHierarchy hierarchy5 = this.f8706m.getHierarchy();
                            RoundingParams roundingParams5 = new RoundingParams();
                            roundingParams5.setCornersRadii(0.0f, fRoundToInt, fRoundToInt, 0.0f);
                            hierarchy5.setRoundingParams(roundingParams5);
                        }
                    } else {
                        GenericDraweeHierarchy hierarchy6 = this.l.getHierarchy();
                        RoundingParams roundingParams6 = new RoundingParams();
                        roundingParams6.setCornersRadius(fRoundToInt);
                        hierarchy6.setRoundingParams(roundingParams6);
                    }
                }
            } else {
                this.j.setVisibility(8);
            }
        }
        if (getMUIParam() == null) {
            LJII();
        }
        LJIIZILJ();
    }

    @Override // X.InterfaceC19364910ii
    public final void LIZIZ(final C19360210hx struct, final Function0<Unit> onSwapEnd) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(onSwapEnd, "onSwapEnd");
        final ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getMCardView(), "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(130L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0lH1
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                AbstractC21647719h2 abstractC21647719h2 = this.a.x;
                if (abstractC21647719h2 != null) {
                    abstractC21647719h2.Ol1("RecUserLargeCardView#changeScrollToProfileEnableState", true);
                }
                onSwapEnd.invoke();
            }
        });
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(getMCardView(), "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat2.setDuration(130L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.10iW
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                this.a.LIZLLL(struct);
                objectAnimatorOfFloat.start();
            }
        });
        objectAnimatorOfFloat2.start();
    }

    public final void LJIJ(Aweme aweme, UrlModel urlModel, SmartImageView smartImageView) {
        if (urlModel != null && aweme != null) {
            smartImageView.setVisibility(0);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.placeholder(R.color.__res_0x7f060098);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS16S0200000_2(this, aweme, 327));
            return;
        }
        smartImageView.setVisibility(4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v45, types: [X.0lxi] */
    /* JADX WARN: Type inference failed for: r0v48, types: [X.0lxj] */
    public RecommendUserLargeCardView(Context context, InterfaceC19352610gj helper, boolean z) {
        super(context, helper);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.d = z;
        if (C01B1.LIZ()) {
            LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2cce, this);
        } else {
            LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2ccd, this);
        }
        this.e = (RecommendUserLargeCardAvatarImageWithVerify) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avatar);
        this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ob2);
        this.g = (RelationTagLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u7x);
        this.h = (GroupedAvatars) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vmk);
        this.i = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vmj);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fce);
        this.k = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n_s_res_0x7f0a5fb8);
        this.l = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_v_res_0x7f0a26ac);
        this.f8706m = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_w_res_0x7f0a26ad);
        this.n = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_x_res_0x7f0a26ae);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jbq);
        FollowUserButton followUserButton = (FollowUserButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        followUserButton.setFromUserCardView(true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "also(...)");
        this.o = followUserButton;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s4d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.q = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mov);
        this.r = (LargeCardRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bc__res_0x7f0a0d5d);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RecommendUserLargeCardView_<init>_mHandler");
        this.f8707t = transmitHandler;
        this.u = new Runnable() { // from class: X.0lxi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecommendUserLargeCardView recommendUserLargeCardView = this.a;
                User mUser = recommendUserLargeCardView.getMUser();
                recommendUserLargeCardView.getClass();
                if (mUser != null) {
                    if (mUser.getFollowStatus() != 0 || mUser.isBlock) {
                        RecommendUserLargeCardView recommendUserLargeCardView2 = this.a;
                        recommendUserLargeCardView2.s = true;
                        Function1<? super Boolean, Unit> function1 = recommendUserLargeCardView2.D;
                        if (function1 != null) {
                            function1.invoke(Boolean.FALSE);
                        }
                    }
                }
            }
        };
        new CompositeDisposable();
        this.v = new C19337510eI();
        this.w = new Runnable() { // from class: X.0lxj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecommendUserLargeCardView recommendUserLargeCardView = this.a;
                recommendUserLargeCardView.s = true;
                Function1<? super Boolean, Unit> function1 = recommendUserLargeCardView.D;
                if (function1 != null) {
                    function1.invoke(Boolean.FALSE);
                }
            }
        };
        this.z = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(94));
        this.A = true;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.c6h);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.B = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.C = "RecommendUserLargeCardView";
        this.f8704J = new LinkedHashSet();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.L = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 109));
        this.M = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 108));
        this.f8705O = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 106));
        this.Q = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(context, 100));
        this.R = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 104));
        this.S = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 107));
    }

    @Override // X.InterfaceC1477705jg
    public final void onClick(View view, Aweme aweme, String str) {
        List<? extends Aweme> mutableList;
        String uid;
        String secUid;
        String aid;
        String uid2;
        String str2;
        Function0<Unit> function0 = this.F;
        if (function0 != null) {
            function0.invoke();
        }
        if (!NetworkStateManager.getInstance().LIZ()) {
            DmtToast.makeNegativeToast(getContext(), R.string.network_unavailable).show();
            return;
        }
        List<? extends Aweme> list = this.K;
        String secUid2 = null;
        if (list != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        } else {
            mutableList = null;
        }
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        User mUser = getMUser();
        if (mUser != null) {
            uid = mUser.getUid();
        } else {
            uid = null;
        }
        User mUser2 = getMUser();
        if (mUser2 != null) {
            secUid = mUser2.getSecUid();
        } else {
            secUid = null;
        }
        int enterpriseType = 0;
        C562600LvD.LIZ = c19512111Fk.getAwemeModel(mutableList, uid, secUid, false);
        Bundle bundle = new Bundle();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        bundle.putString("id", aid);
        bundle.putString("video_from", "from_rec_large_card");
        bundle.putInt("video_type", 0);
        User mUser3 = getMUser();
        if (mUser3 != null) {
            uid2 = mUser3.getUid();
        } else {
            uid2 = null;
        }
        bundle.putString("userid", uid2);
        User mUser4 = getMUser();
        if (mUser4 != null) {
            secUid2 = mUser4.getSecUid();
        }
        bundle.putString("sec_userid", secUid2);
        if (aweme != null) {
            enterpriseType = aweme.getEnterpriseType();
        }
        bundle.putInt("profile_enterprise_type", enterpriseType);
        bundle.putString("refer", "others_homepage");
        bundle.putInt("from_post_list", 1);
        bundle.putString("card_type", getMMobParams().LJJII);
        HashMap map = new HashMap();
        if (getMIsNextCard()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_next_card", str2);
        map.put("item_source", "big_card");
        bundle.putSerializable("feed_param_log_extra", map);
        HashMap map2 = new HashMap();
        map2.put("previous_recommend_reason", this.P);
        bundle.putSerializable("feed_param_extra", map2);
        if (view == null) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(C0WV9.LIZ(getContext()), "aweme://aweme/detail/");
            smartRouteBuildRoute.withParam(bundle);
            smartRouteBuildRoute.open();
        } else {
            C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight());
            Intrinsics.checkNotNullExpressionValue(c1eaqLIZ, "makeClipRevealAnimation(...)");
            SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(C0WV9.LIZ(getContext()), "aweme://aweme/detail/");
            smartRouteBuildRoute2.withParam(bundle);
            smartRouteBuildRoute2.withBundleAnimation(c1eaqLIZ.toBundle());
            smartRouteBuildRoute2.open();
        }
        C19363210iR.LIZIZ.LIZIZ(getMUser(), getMMobParams(), getMOrder());
        LJIJJ("enter_video");
    }

    @Override // X.InterfaceC19364910ii
    public final void LJI(FragmentActivity fragmentActivity, Function1<? super Boolean, Unit> swapListener, LifecycleOwner owner, Function0<Unit> function0, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12) {
        Intrinsics.checkNotNullParameter(swapListener, "swapListener");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.N = fragmentActivity;
        this.D = swapListener;
        this.E = owner;
        this.F = function0;
        this.G = function1;
        this.H = function12;
        LJIIIZ();
    }
}
