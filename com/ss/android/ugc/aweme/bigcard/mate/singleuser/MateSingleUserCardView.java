package com.ss.android.ugc.aweme.bigcard.mate.singleuser;

import X.AbstractC21647719h2;
import X.AbstractC874340YBp;
import X.C01B1;
import X.C03WM;
import X.C08CP;
import X.C08CQ;
import X.C0G0D;
import X.C0XNL;
import X.C1019850cXM;
import X.C1404830mYI;
import X.C1672040tVH;
import X.C1675200taN;
import X.C192315105m;
import X.C19294910Tw;
import X.C19311410a5;
import X.C19325210cJ;
import X.C19345910fe;
import X.C19357210hT;
import X.C19357310hU;
import X.C19357610hX;
import X.C19358110hc;
import X.C19360110hw;
import X.C19360210hx;
import X.C19362310iI;
import X.C19363210iR;
import X.C19368510jI;
import X.C19391710n2;
import X.C2227308hI;
import X.C556160Lkp;
import X.C565630M0g;
import X.C783910UiI;
import X.C818920Vxf;
import X.InterfaceC19352610gj;
import X.InterfaceC19362810iN;
import X.InterfaceC19364210ib;
import X.InterfaceC19364910ii;
import X.InterfaceC19367210j5;
import X.InterfaceC19371610jn;
import X.InterfaceC19374710kI;
import X.InterfaceC869940Xxl;
import Y.AObjectS166S0100000_29;
import Y.AObserverS259S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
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
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bigcard.AbsFeedCardView;
import com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateCardProvider;
import com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider;
import com.ss.android.ugc.aweme.bigcard.mate.singleuser.MateSingleUserCardView;
import com.ss.android.ugc.aweme.bigcard.widget.RecommendUserLargeCardAvatarImageWithVerify;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardClickEventType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.friends.ui.GroupedAvatars;
import com.ss.android.ugc.aweme.profile.model.RecLargeCardUserExtra;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.relation.view.RelationTagLayout;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.ApplyMateEvent;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.UserVerify;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class MateSingleUserCardView extends AbsFeedCardView implements InterfaceC869940Xxl<AbstractC874340YBp>, InterfaceC19364910ii {
    public final View A;
    public final String B;
    public Function1<? super Boolean, Unit> C;
    public LifecycleOwner D;
    public boolean E;
    public Function1<? super String, Unit> F;
    public C19360210hx G;
    public FragmentActivity H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f8692J;
    public final Lazy K;
    public final Lazy L;
    public final boolean d;
    public final RecommendUserLargeCardAvatarImageWithVerify e;
    public final TextView f;
    public final TextView g;
    public final View h;
    public final View i;
    public final TextView j;
    public final View k;
    public final SmartImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final SmartImageView f8693m;
    public final SmartImageView n;
    public final RelationTagLayout o;
    public final GroupedAvatars p;
    public final Lazy q;
    public final ConstraintLayout r;
    public final ConstraintLayout s;

    /* renamed from: t, reason: collision with root package name */
    public final DuxButton f8694t;
    public final View u;
    public final TransmitHandler v;
    public Lambda w;
    public final FamiliarMateScene x;
    public AbstractC21647719h2 y;
    public boolean z;

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public final boolean LJIILLIIL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public ImageView getMCloseBtn() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public final void LJIILJJIL() {
        LJIJ();
    }

    @Override // X.InterfaceC19364910ii
    public boolean getInterceptorSwapListenerInvoke() {
        return this.E;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public View getMCardView() {
        return this.A;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public View getMNegativeBtn() {
        return this.u;
    }

    @Override // X.InterfaceC19364910ii
    public boolean getMPageResumed() {
        return this.z;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public DuxButton getMPositiveBtn() {
        return this.f8694t;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public String getMTag() {
        return this.B;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public String getMEnterFrom() {
        return getMobParams().LIZ;
    }

    public final RelationItemViewMobParams getMobParams() {
        return this.x.getMobParams();
    }

    private final InterfaceC19374710kI<C19360110hw, C19345910fe, InterfaceC19367210j5> getAddMateComponent() {
        return (InterfaceC19374710kI) this.f8692J.getValue();
    }

    private final InterfaceC19374710kI<C19358110hc, C19357310hU, InterfaceC19371610jn> getDislikeComponent() {
        return (InterfaceC19374710kI) this.K.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    @Override // X.InterfaceC19364910ii
    public final void LIZJ() {
        TransmitHandler transmitHandler = this.v;
        final ?? r0 = this.w;
        transmitHandler.postDelayed(new Runnable(r0) { // from class: X.0lEm
            public CallbackRunnable _d_p;
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(r0, "function");
                this.a = r0;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.a.invoke();
            }
        }, 500L);
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public final void LJIILIIL() {
        Function1<? super String, Unit> function1 = this.F;
        if (function1 != null) {
            function1.invoke("click_delete");
        }
    }

    public final Aweme getAweme() {
        C19360210hx c19360210hx = this.G;
        if (c19360210hx != null) {
            return c19360210hx.LIZJ;
        }
        return null;
    }

    public final C19368510jI getComponentContext() {
        return (C19368510jI) this.I.getValue();
    }

    public final InterfaceC19362810iN getMTagLayoutManager() {
        return (InterfaceC19362810iN) this.L.getValue();
    }

    public final int getMTagWidth() {
        return ((Number) this.q.getValue()).intValue();
    }

    public final User getUser() {
        C19360210hx c19360210hx = this.G;
        if (c19360210hx != null) {
            return c19360210hx.LIZ;
        }
        return null;
    }

    private final boolean getNeedGuide() {
        HashMap<String, String> mobParams;
        String str;
        Aweme aweme = getAweme();
        if (aweme == null || (mobParams = aweme.getMobParams()) == null || (str = mobParams.get("mate_need_guide")) == null || !Boolean.parseBoolean(str)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public final InterfaceC19364210ib LJIIIIZZ() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new UIParam(context, getMHelper(), getNeedGuide());
    }

    public final boolean LJIJI() {
        boolean z;
        List<Aweme> list;
        C19360210hx c19360210hx = this.G;
        if (c19360210hx != null && (list = c19360210hx.LIZIZ) != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final C19357210hT getMateMobParams() {
        ALambdaS922S0100000_38 aLambdaS922S0100000_38 = new ALambdaS922S0100000_38(this, 96);
        User user = getUser();
        if (user != null) {
            return C19325210cJ.LIZJ(getMobParams(), user, aLambdaS922S0100000_38);
        }
        return C19325210cJ.LIZLLL(getMobParams(), aLambdaS922S0100000_38);
    }

    public final int getOrder() {
        Integer numValueOf;
        RecLargeCardUserExtra recLargeCardUserExtra;
        User user = getUser();
        if (user != null && (recLargeCardUserExtra = user.getRecLargeCardUserExtra()) != null) {
            numValueOf = Integer.valueOf(recLargeCardUserExtra.getOrder());
        } else {
            numValueOf = null;
        }
        return C0G0D.LJI(numValueOf);
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public final void LJIIL() {
        C08CQ c08cqLIZ = C08CP.LIZ(new ALambdaS922S0100000_38(this, 93));
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJJ(c08cqLIZ, new AObjectS166S0100000_29(this, 44));
        iUserService.LJJJJZI(new AObjectS166S0100000_29(this, 45));
        iUserService.LJIJI(c08cqLIZ, new AObjectS166S0100000_29(this, 46));
    }

    public final void LJIJJ() {
        FamiliarFeedMateListProvider familiarFeedMateListProvider = FamiliarFeedMateListProvider.LIZ;
        if (!FamiliarFeedMateListProvider.LJI(getUser())) {
            if (getMPageResumed()) {
                this.w = AFLambdaS336S0000000_38.get$arr$(71);
                Function1<? super Boolean, Unit> function1 = this.C;
                if (function1 != null) {
                    function1.invoke(Boolean.FALSE);
                    return;
                }
                return;
            }
            this.w = new ALambdaS869S0100000_38(this, 63);
        }
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public final void LJIIIZ() {
        super.LJIIIZ();
        if (this.d) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0lDk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MateSingleUserCardView mateSingleUserCardView = this.a;
                    FragmentActivity fragmentActivity = mateSingleUserCardView.H;
                    if (fragmentActivity != null) {
                        AbstractC21647719h2.w.getClass();
                        AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivity);
                        abstractC21647719h2LIZ.rl1(fragmentActivity, new AObserverS259S0100000_29(mateSingleUserCardView, 35));
                        mateSingleUserCardView.y = abstractC21647719h2LIZ;
                    }
                }
            });
        } else {
            FragmentActivity fragmentActivity = this.H;
            if (fragmentActivity != null) {
                AbstractC21647719h2.w.getClass();
                AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivity);
                abstractC21647719h2LIZ.rl1(fragmentActivity, new AObserverS259S0100000_29(this, 35));
                this.y = abstractC21647719h2LIZ;
            }
        }
        C08CQ c08cqLIZ = C08CP.LIZ(new ALambdaS922S0100000_38(this, 95));
        EventBusWrapper.safeRegisterOnCreate(this, this.D);
        C556160Lkp.LIZ.LJJIIJ(c08cqLIZ, new AObjectS166S0100000_29(this, 47));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.oak);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS922S0100000_38(this, 94));
        }
    }

    @Override // X.InterfaceC19364910ii
    public final void LJ() {
        String uid;
        User user = getUser();
        if (user != null && (uid = user.getUid()) != null && uid.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(user.getUid());
            sb.append('@');
            sb.append(getMobParams().LIZ);
            sb.append('@');
            sb.append(getContext().hashCode());
            if (getMobParams().LJJIFFI.add(StringBuilderCache.release(sb))) {
                C19362310iI c19362310iI = C19362310iI.LIZIZ;
                c19362310iI.LJIILL().LIZ(new C03WM(5, CollectionsKt__CollectionsJVMKt.listOf(uid))).subscribe();
                FamiliarFeedMateCardProvider familiarFeedMateCardProvider = FamiliarFeedMateCardProvider.LIZ;
                FamiliarFeedMateCardProvider.LIZIZ.add(uid);
                FamiliarFeedMateListProvider familiarFeedMateListProvider = FamiliarFeedMateListProvider.LIZ;
                FamiliarFeedMateListProvider.LIZIZ.add(uid);
                c19362310iI.LJJIFFI().LIZ(getMateMobParams(), AFLambdaS327S0000000_29.get$arr$(382));
                C19363210iR.LIZIZ.LJII(user, getMobParams(), getOrder());
                RelationService.INSTANCE.recUserLegacyService().LIZ();
                C818920Vxf.LIZ.LIZ(getMobParams().LJJ, user.getUid());
            }
        }
    }

    public final void LJIJ() {
        if (NoDoubleClickUtils.LIZ(this, 500L)) {
            return;
        }
        C19362310iI c19362310iI = C19362310iI.LIZIZ;
        c19362310iI.LJJIFFI().LJ(getMateMobParams(), "click_big_card", AFLambdaS317S0000000_19.get$arr$(CameraPositionConfigMaxFrameSize.DEFAULT));
        C19363210iR.LIZIZ.LIZLLL(getUser(), getMobParams(), getOrder());
        if (Intrinsics.areEqual(getMHelper().getEventType(), "homepage_hot")) {
            C1675200taN.LIZIZ(getAweme(), getMHelper().getEventType(), "enter_profile", AlienCardClickEventType.COMMON_ENTER_CARD);
        }
        if (!Intrinsics.areEqual(getMobParams().LIZ, "homepage_hot") && !Intrinsics.areEqual(getMobParams().LIZ, "homepage_familiar")) {
            c19362310iI.LJIILLIIL(getContext(), getMateMobParams(), "click_big_card", true);
            return;
        }
        C1672040tVH c1672040tVH = new C1672040tVH(getContext().hashCode(), 0);
        c1672040tVH.LIZJ = "click_big_card";
        EventBusWrapper.post(new C1404830mYI(getMobParams().LIZ, true));
        EventBusWrapper.post(c1672040tVH);
    }

    public void setInterceptorSwapListenerInvoke(boolean z) {
        this.E = z;
    }

    @Override // X.InterfaceC19364910ii
    public void setMPageResumed(boolean z) {
        this.z = z;
    }

    @Override // X.InterfaceC869940Xxl
    public final /* bridge */ /* synthetic */ void LJFF(RecyclerView.ViewHolder viewHolder) {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.big.mat1.singleuser.MateSingleUserCardView", "com_ss_android_ugc_aweme_bigcard_mate_singleuser_MateSingleUserCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onApplyMateEvent(ApplyMateEvent event) {
        String uid;
        Intrinsics.checkNotNullParameter(event, "event");
        List<C19311410a5> listLIZ = event.LIZ();
        if ((listLIZ instanceof Collection) && listLIZ.isEmpty()) {
            return;
        }
        Iterator<T> it = listLIZ.iterator();
        while (it.hasNext()) {
            String strLIZLLL = ((C19311410a5) it.next()).LIZLLL();
            User user = getUser();
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            if (Intrinsics.areEqual(strLIZLLL, uid)) {
                if (getMPageResumed()) {
                    this.w = AFLambdaS336S0000000_38.get$arr$(69);
                    Function1<? super Boolean, Unit> function1 = this.C;
                    if (function1 == null) {
                        return;
                    }
                    function1.invoke(Boolean.FALSE);
                    return;
                }
                this.w = new ALambdaS869S0100000_38(this, 61);
                return;
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDislikeFollowUnMateEvent(C19357610hX event) {
        String uid;
        Intrinsics.checkNotNullParameter(event, "event");
        User user = event.LIZ;
        String uid2 = null;
        if (user != null && user.getUid() != null) {
            User user2 = event.LIZ;
            if (user2 != null) {
                uid = user2.getUid();
            } else {
                uid = null;
            }
            User user3 = getUser();
            if (user3 != null) {
                uid2 = user3.getUid();
            }
            if (Intrinsics.areEqual(uid, uid2)) {
                if (getMPageResumed()) {
                    this.w = AFLambdaS336S0000000_38.get$arr$(70);
                    Function1<? super Boolean, Unit> function1 = this.C;
                    if (function1 != null) {
                        function1.invoke(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                this.w = new ALambdaS869S0100000_38(this, 62);
            }
        }
    }

    @Override // X.InterfaceC19364910ii
    public final void LIZLLL(C19360210hx struct) {
        String uid;
        String nickname;
        boolean z;
        List listEmptyList;
        UrlModel cover;
        UrlModel cover2;
        Video video;
        Video video2;
        Video video3;
        String string;
        ConstraintSet constraintSet;
        int iRoundToInt;
        List<Aweme> list;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        float fApplyDimension;
        DisplayMetrics displayMetrics;
        Intrinsics.checkNotNullParameter(struct, "struct");
        if (getMUIParam() == null) {
            LJII();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendUserLargeCardView.bind(): uid=");
        User user = struct.LIZ;
        UrlModel cover3 = null;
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
        this.G = struct;
        user3.getFollowStatus();
        RecommendUserLargeCardAvatarImageWithVerify recommendUserLargeCardAvatarImageWithVerify = this.e;
        recommendUserLargeCardAvatarImageWithVerify.LJIIIIZZ();
        recommendUserLargeCardAvatarImageWithVerify.LJI(new UserVerify(user3.getAvatarMedium(), user3.getCustomVerify(), user3.getEnterpriseVerifyReason(), Integer.valueOf(user3.getVerificationType()), user3.getWeiboVerify(), user3.getAccountCertInfoStruct()), new DummyImageDisplayListener() { // from class: X.10fY
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
                C19345510fa.LIZIZ.LIZ(this.LIZIZ.getMobParams().LIZ, false);
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                C19345510fa.LIZIZ.LIZ(this.LIZIZ.getMobParams().LIZ, true);
            }
        }, false);
        this.e.LJII(LJIJI());
        TextView textView = this.f;
        if (textView != null) {
            textView.setText(UserNameUtils.LIZIZ(user3, ""));
        }
        if (LJIJI()) {
            RelationTagLayout relationTagLayout = this.o;
            if (relationTagLayout != null) {
                relationTagLayout.setVisibility(8);
            }
        } else {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.10iX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getMTagLayoutManager().LIZJ(this.a.getMTagWidth(), user3);
                }
            });
        }
        ConstraintSet constraintSet2 = new ConstraintSet();
        constraintSet2.clone(this.r);
        if (!LJIJI()) {
            constraintSet2.clear(R.id.vmj);
            constraintSet2.connect(R.id.u7x, 4, R.id.vmj, 3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        constraintSet2.applyTo(this.r);
        TextView textView2 = this.j;
        String strLJJIIJ = C19391710n2.LIZIZ.LJJIIJ(user3);
        if (TextUtils.isEmpty(strLJJIIJ)) {
            if (!TextUtils.isEmpty(user3.getSignature())) {
                strLJJIIJ = user3.getSignature();
            } else {
                strLJJIIJ = textView2.getContext().getString(R.string.__res_0x7f117594);
            }
        }
        textView2.setText(strLJJIIJ);
        List<RelationLabelUser> relativeUserInfos = user3.getRelativeUserInfos();
        if (relativeUserInfos != null && !relativeUserInfos.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = !z;
        if (z2) {
            this.p.LIZJ(DuxUnitExtensionKt.dp2px(36), DuxUnitExtensionKt.dp2px(24));
            this.p.setVisibility(0);
            this.p.LIZ(relativeUserInfos);
        } else {
            this.p.setVisibility(8);
        }
        TextView textView3 = this.j;
        ViewGroup.LayoutParams layoutParams = textView3.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            float f = 10.0f;
            if (z2) {
                fApplyDimension = TypedValue.applyDimension(1, 10.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            } else {
                fApplyDimension = TypedValue.applyDimension(1, 40.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            }
            marginLayoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(fApplyDimension));
            if (LJIJI()) {
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                f = 32.0f;
            }
            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, marginLayoutParams);
        }
        C19360210hx c19360210hx = this.G;
        if (c19360210hx == null || (list = c19360210hx.LIZIZ) == null || (listEmptyList = CollectionsKt___CollectionsKt.take(list, 3)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty()) {
            this.k.setVisibility(8);
        } else {
            this.k.setVisibility(0);
            Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listEmptyList, 0);
            if (aweme != null && (video3 = aweme.getVideo()) != null) {
                cover = video3.getCover();
            } else {
                cover = null;
            }
            SmartImageView cover1 = this.l;
            Intrinsics.checkNotNullExpressionValue(cover1, "cover1");
            LJIIZILJ(cover1, cover);
            Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listEmptyList, 1);
            if (aweme2 != null && (video2 = aweme2.getVideo()) != null) {
                cover2 = video2.getCover();
            } else {
                cover2 = null;
            }
            SmartImageView cover22 = this.f8693m;
            Intrinsics.checkNotNullExpressionValue(cover22, "cover2");
            LJIIZILJ(cover22, cover2);
            Aweme aweme3 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listEmptyList, 2);
            if (aweme3 != null && (video = aweme3.getVideo()) != null) {
                cover3 = video.getCover();
            }
            SmartImageView cover32 = this.n;
            Intrinsics.checkNotNullExpressionValue(cover32, "cover3");
            LJIIZILJ(cover32, cover3);
            int size = listEmptyList.size();
            if (size > 0) {
                float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                if (size != 1) {
                    if (size != 2) {
                        GenericDraweeHierarchy hierarchy = this.l.getHierarchy();
                        RoundingParams roundingParams = new RoundingParams();
                        roundingParams.setCornersRadii(fRoundToInt, 0.0f, 0.0f, fRoundToInt);
                        hierarchy.setRoundingParams(roundingParams);
                        GenericDraweeHierarchy hierarchy2 = this.f8693m.getHierarchy();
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
                        GenericDraweeHierarchy hierarchy5 = this.f8693m.getHierarchy();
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
        }
        getAddMateComponent().LIZIZ(new C19360110hw(user3));
        getDislikeComponent().LIZIZ(new C19358110hc(user3));
        TextView textView4 = this.g;
        BrandService brandService = BrandService.INSTANCE;
        C1019850cXM c1019850cXMLIZ = C783910UiI.LIZ().LIZ();
        if (c1019850cXMLIZ == null) {
            c1019850cXMLIZ = new C1019850cXM();
        }
        String strLIZ = c1019850cXMLIZ.LIZ();
        if (strLIZ == null || (string = C19294910Tw.LJII(user3, strLIZ)) == null) {
            string = getContext().getString(R.string.__res_0x7f11759f);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        textView4.setText(brandService.getString(string));
        ConstraintSet constraintSet3 = new ConstraintSet();
        constraintSet3.clone(this.r);
        constraintSet3.clear(R.id.os5);
        if (!LJIJI()) {
            constraintSet3.connect(R.id.avatar, 3, R.id.n_s_res_0x7f0a5fb8, 3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 58, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            constraintSet3.connect(R.id.ob2, 3, R.id.avatar, 4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            constraintSet3.connect(R.id.u7x, 3, R.id.ob2, 4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            float f2 = 24;
            constraintSet3.connect(R.id.vmj, 3, R.id.u7x, 4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            constraintSet3.connect(R.id.kbk, 3, R.id.vmj, 4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            constraintSet3.connect(R.id.kbk, 1, R.id.vmj, 1);
            constraintSet3.connect(R.id.kbk, 2, R.id.vmj, 2);
            constraintSet = constraintSet3;
            constraintSet.connect(R.id.kbk, 4, R.id.n_s_res_0x7f0a5fb8, 4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        } else {
            constraintSet3.connect(R.id.avatar, 3, R.id.n_s_res_0x7f0a5fb8, 3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            float f3 = 16;
            constraintSet3.connect(R.id.ob2, 3, R.id.avatar, 4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            constraintSet3.connect(R.id.vmj, 3, R.id.ob2, 4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            constraintSet = constraintSet3;
            constraintSet.connect(R.id.line, 3, R.id.vmj, 4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            constraintSet.connect(R.id.oak, 3, R.id.line, 4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        constraintSet.applyTo(this.r);
        ConstraintSet constraintSet4 = new ConstraintSet();
        constraintSet4.clone(this.s);
        if (!LJIJI()) {
            constraintSet4.setHorizontalBias(R.id.kbk, 0.5f);
            constraintSet4.connect(R.id.kbk, 3, R.id.oak, 3, 0);
            constraintSet4.connect(R.id.kbk, 2, R.id.oak, 2, 0);
            constraintSet4.connect(R.id.kbk, 1, R.id.oak, 1, 0);
            constraintSet4.connect(R.id.kbk, 4, R.id.oak, 4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        } else {
            constraintSet4.connect(R.id.kbk, 3, R.id.oak, 3, 0);
            constraintSet4.connect(R.id.kbk, 6, R.id.oak, 6);
            constraintSet4.connect(R.id.kbk, 7, R.id.arrow, 6);
            constraintSet4.connect(R.id.kbk, 4, R.id.fce, 3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            constraintSet4.setHorizontalBias(R.id.kbk, 0.0f);
        }
        constraintSet4.applyTo(this.s);
        if (!LJIJI()) {
            this.i.setVisibility(8);
            this.h.setVisibility(8);
            this.k.setVisibility(8);
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0lSo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.o.getVisibility() == 8) {
                        this.a.r.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 360, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else {
                        this.a.r.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 380, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                }
            });
            return;
        }
        this.i.setVisibility(0);
        this.h.setVisibility(0);
        this.k.setVisibility(0);
        ViewGroup.LayoutParams layoutParams2 = this.r.getLayoutParams();
        InterfaceC19364210ib mUIParam = getMUIParam();
        if (mUIParam != null) {
            iRoundToInt = mUIParam.getCardHeight();
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 364, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        layoutParams2.height = (iRoundToInt - UIParam.LJIJI) - UIParam.LJIJ;
    }

    public static void LJIIZILJ(SmartImageView smartImageView, UrlModel urlModel) {
        if (urlModel == null) {
            smartImageView.setVisibility(4);
            return;
        }
        smartImageView.setVisibility(0);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        lightenImageRequestBuilderLoad.placeholder(R.color.__res_0x7f060098);
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display();
    }

    @Override // X.InterfaceC19364910ii
    public final void LIZIZ(final C19360210hx struct, final Function0<Unit> onSwapEnd) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(onSwapEnd, "onSwapEnd");
        final ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getMCardView(), "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(130L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0lH0
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                AbstractC21647719h2 abstractC21647719h2 = this.a.y;
                if (abstractC21647719h2 != null) {
                    abstractC21647719h2.Ol1("MateSingleUserCardView#changeScrollToProfileEnableState", true);
                }
                onSwapEnd.invoke();
            }
        });
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(getMCardView(), "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat2.setDuration(130L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.10iU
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateSingleUserCardView(Context context, InterfaceC19352610gj helper, boolean z) {
        super(context, helper);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.d = z;
        if (C01B1.LIZ()) {
            LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2cc1, this);
        } else {
            LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2cc0, this);
        }
        this.e = (RecommendUserLargeCardAvatarImageWithVerify) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avatar);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ob2);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kbk);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.arrow);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.line);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vmj);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fce);
        this.l = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_v_res_0x7f0a26ac);
        this.f8693m = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_w_res_0x7f0a26ad);
        this.n = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_x_res_0x7f0a26ae);
        this.o = (RelationTagLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u7x);
        this.p = (GroupedAvatars) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vmk);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.q = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 60));
        this.r = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n_s_res_0x7f0a5fb8);
        this.s = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.oak);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jbj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f8694t = (DuxButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s4d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.u = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MateSingleUserCardView_<init>_handler");
        this.v = transmitHandler;
        this.w = AFLambdaS336S0000000_38.get$arr$(72);
        this.x = FamiliarMateScene.LIZ;
        this.z = true;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.root_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.A = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.B = "RecommendUserLargeCardView";
        this.I = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(context, 54));
        this.f8692J = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 53));
        this.K = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 58));
        this.L = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 59));
    }

    @Override // X.InterfaceC19364910ii
    public final void LJI(FragmentActivity fragmentActivity, Function1<? super Boolean, Unit> swapListener, LifecycleOwner owner, Function0<Unit> function0, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12) {
        Intrinsics.checkNotNullParameter(swapListener, "swapListener");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.H = fragmentActivity;
        this.C = swapListener;
        this.D = owner;
        this.F = function12;
        LJIIIZ();
    }
}
