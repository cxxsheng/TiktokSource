package com.ss.android.ugc.aweme.bigcard.mate.singleuser;

import X.AbstractC874340YBp;
import X.C03WM;
import X.C08CP;
import X.C08CQ;
import X.C0G0D;
import X.C0XNL;
import X.C1232390i4A;
import X.C1233690i6G;
import X.C1404830mYI;
import X.C1672040tVH;
import X.C1675200taN;
import X.C192247102w;
import X.C192315105m;
import X.C19311410a5;
import X.C19325210cJ;
import X.C19336010e3;
import X.C19338110eO;
import X.C19338210eP;
import X.C19357210hT;
import X.C19357610hX;
import X.C19358510hg;
import X.C19360210hx;
import X.C19362310iI;
import X.C19362510iK;
import X.C19363210iR;
import X.C2381941I6b;
import X.C556160Lkp;
import X.C818920Vxf;
import X.InterfaceC19352610gj;
import X.InterfaceC19364210ib;
import X.InterfaceC19364410id;
import X.InterfaceC19364910ii;
import X.InterfaceC869940Xxl;
import Y.AObjectS166S0100000_29;
import Y.AObjectS175S0100000_38;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.bigcard.AbsFeedCardView;
import com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateCardProvider;
import com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider;
import com.ss.android.ugc.aweme.bigcard.utils.RecCardDuplicateManager;
import com.ss.android.ugc.aweme.common.follow.AddButtonType;
import com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardClickEventType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.RecLargeCardUserExtra;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.ApplyMateEvent;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class MateSingleUserCardViewV2 extends AbsFeedCardView implements InterfaceC869940Xxl<AbstractC874340YBp>, InterfaceC19364910ii {
    public final FrameLayout d;
    public final FrameLayout e;
    public final View f;
    public final View g;
    public final TransmitHandler h;
    public Lambda i;
    public final C19338110eO j;
    public InterfaceC19364410id k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final View f8695m;
    public final String n;
    public Function1<? super Boolean, Unit> o;
    public LifecycleOwner p;
    public boolean q;
    public boolean r;
    public Function1<? super String, Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public C19360210hx f8696t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;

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

    @Override // X.InterfaceC19364910ii
    public boolean getInterceptorSwapListenerInvoke() {
        return this.r;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public View getMCardView() {
        return this.f8695m;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public View getMNegativeBtn() {
        return this.g;
    }

    @Override // X.InterfaceC19364910ii
    public boolean getMPageResumed() {
        return this.l;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public View getMPositiveBtn() {
        return this.f;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public String getMTag() {
        return this.n;
    }

    private final RelationItemViewMobParams getMobParams() {
        return this.j.getMobParams();
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public String getMEnterFrom() {
        return getMobParams().LIZ;
    }

    private final RecCardFriendButtonView getAddMateButtonView() {
        return (RecCardFriendButtonView) this.w.getValue();
    }

    private final C19358510hg getCollectionCardView() {
        return (C19358510hg) this.v.getValue();
    }

    private final RecCardFollowButtonView getFollowButtonView() {
        return (RecCardFollowButtonView) this.x.getValue();
    }

    private final C19362510iK getNonPublishCardView() {
        return (C19362510iK) this.u.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    @Override // X.InterfaceC19364910ii
    public final void LIZJ() {
        TransmitHandler transmitHandler = this.h;
        final ?? r0 = this.i;
        transmitHandler.postDelayed(new Runnable(r0) { // from class: X.0lEn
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
        Function1<? super String, Unit> function1 = this.s;
        if (function1 != null) {
            function1.invoke("click_delete");
        }
    }

    public final Aweme getAweme() {
        C19360210hx c19360210hx = this.f8696t;
        if (c19360210hx != null) {
            return c19360210hx.LIZJ;
        }
        return null;
    }

    public final User getUser() {
        C19360210hx c19360210hx = this.f8696t;
        if (c19360210hx != null) {
            return c19360210hx.LIZ;
        }
        return null;
    }

    private final C19357210hT getMateMobParams() {
        ALambdaS922S0100000_38 aLambdaS922S0100000_38 = new ALambdaS922S0100000_38(this, 99);
        User user = getUser();
        if (user != null) {
            return C19325210cJ.LIZJ(getMobParams(), user, aLambdaS922S0100000_38);
        }
        return C19325210cJ.LIZLLL(getMobParams(), aLambdaS922S0100000_38);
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
        return new C2381941I6b(context, getMHelper());
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public final void LJIIIZ() {
        super.LJIIIZ();
        C08CQ c08cqLIZ = C08CP.LIZ(new ALambdaS922S0100000_38(this, 98));
        EventBusWrapper.safeRegisterOnCreate(this, this.p);
        C556160Lkp.LIZ.LJJIIJ(c08cqLIZ, new AObjectS175S0100000_38(this, 14));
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
    public final void LJIIJ() {
        super.LJIIJ();
        getNonPublishCardView().f3947m = this.p;
        getCollectionCardView().r = this.p;
        getAddMateButtonView().setOwner(this.p);
        RecCardFollowButtonView followButtonView = getFollowButtonView();
        followButtonView.setOwner(followButtonView.getOwner());
        followButtonView.setMActionListener(null);
        followButtonView.setSwapListener(this.o);
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public final void LJIIL() {
        C08CQ c08cqLIZ = C08CP.LIZ(new ALambdaS922S0100000_38(this, 97));
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJJ(c08cqLIZ, new AObjectS166S0100000_29(this, 49));
        iUserService.LJJJJZI(new AObjectS166S0100000_29(this, 50));
        iUserService.LJIJI(c08cqLIZ, new AObjectS166S0100000_29(this, 48));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ() {
        /*
            r2 = this;
            com.ss.android.ugc.aweme.profile.model.User r0 = r2.getUser()
            r1 = 1
            if (r0 == 0) goto L19
            boolean r0 = X.C192247102w.LIZIZ(r0)
            if (r0 != r1) goto L19
            com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider r0 = com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider.LIZ
            com.ss.android.ugc.aweme.profile.model.User r0 = r2.getUser()
            boolean r0 = com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider.LJI(r0)
            if (r0 == 0) goto L35
        L19:
            com.ss.android.ugc.aweme.profile.model.User r0 = r2.getUser()
            if (r0 == 0) goto L4e
            boolean r0 = X.C192247102w.LIZ(r0)
            if (r0 != r1) goto L4e
            com.ss.android.ugc.aweme.profile.model.User r1 = r2.getUser()
            if (r1 == 0) goto L4e
            int r0 = r1.getFollowStatus()
            if (r0 != 0) goto L35
            boolean r0 = r1.isBlock
            if (r0 == 0) goto L4e
        L35:
            boolean r0 = r2.getMPageResumed()
            if (r0 == 0) goto L4f
            r0 = 77
            kotlin.jvm.internal.AFLambdaS336S0000000_38 r0 = kotlin.jvm.internal.AFLambdaS336S0000000_38.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS336S0000000_38 r0 = (kotlin.jvm.internal.AFLambdaS336S0000000_38) r0
            r2.i = r0
            kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r1 = r2.o
            if (r1 == 0) goto L4e
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.invoke(r0)
        L4e:
            return
        L4f:
            kotlin.jvm.internal.ALambdaS869S0100000_38 r1 = new kotlin.jvm.internal.ALambdaS869S0100000_38
            r0 = 67
            r1.<init>(r2, r0)
            r2.i = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bigcard.mate.singleuser.MateSingleUserCardViewV2.LJIIZILJ():void");
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardView
    public final void LJIILJJIL() {
        boolean z;
        if (!NoDoubleClickUtils.LIZ(this, 500L)) {
            User user = getUser();
            if (user != null && C192247102w.LIZIZ(user)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                C19362310iI.LIZIZ.LJJIFFI().LJ(getMateMobParams(), "click_big_card", AFLambdaS317S0000000_19.get$arr$(CameraPositionConfigMaxFrameSize.DEFAULT));
            }
            C19363210iR.LIZIZ.LIZLLL(getUser(), getMobParams(), getOrder());
            C1675200taN.LIZIZ(getAweme(), getMHelper().getEventType(), "enter_profile", AlienCardClickEventType.COMMON_ENTER_CARD);
            if (!Intrinsics.areEqual(getMobParams().LIZ, "homepage_hot") && !Intrinsics.areEqual(getMobParams().LIZ, "homepage_familiar")) {
                C19362310iI.LIZIZ.LJIILLIIL(getContext(), getMateMobParams(), "click_big_card", true);
                return;
            }
            C1672040tVH c1672040tVH = new C1672040tVH(getContext().hashCode(), 0);
            c1672040tVH.LIZJ = "click_big_card";
            EventBusWrapper.post(new C1404830mYI(getMobParams().LIZ, true));
            EventBusWrapper.post(c1672040tVH);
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
                if (C192247102w.LIZIZ(user)) {
                    c19362310iI.LJJIFFI().LIZ(getMateMobParams(), AFLambdaS327S0000000_29.get$arr$(382));
                }
                C19363210iR.LIZIZ.LJII(user, getMobParams(), getOrder());
                RelationService.INSTANCE.recUserLegacyService().LIZ();
                C818920Vxf.LIZ.LIZ(getMobParams().LJJ, user.getUid());
            }
            if (getMPageResumed() && this.q) {
                Map<String, Set<String>> map = RecCardDuplicateManager.LIZ;
                String eventType = getMHelper().getEventType();
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                if (C19336010e3.LIZ()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("recordUserIdImpression eventType: [");
                    sb2.append(eventType);
                    sb2.append("]  uid: [");
                    sb2.append(uid);
                    sb2.append(']');
                    RelationLog.i("RecCardDuplicateManager", StringBuilderCache.release(sb2));
                    if (!TextUtils.isEmpty(eventType) && !TextUtils.isEmpty(uid)) {
                        Map<String, Set<String>> map2 = RecCardDuplicateManager.LIZ;
                        LinkedHashMap linkedHashMap = (LinkedHashMap) map2;
                        Set<String> linkedHashSet = (Set) linkedHashMap.get(eventType);
                        if (linkedHashSet == null) {
                            linkedHashSet = new LinkedHashSet<>();
                        }
                        if (!linkedHashSet.contains(uid)) {
                            linkedHashSet.add(uid);
                        }
                        if (linkedHashMap.get(eventType) == null) {
                            map2.put(eventType, linkedHashSet);
                        }
                    }
                }
                String eventType2 = getMHelper().getEventType();
                Intrinsics.checkNotNullParameter(eventType2, "eventType");
                if (((Boolean) RecCardDuplicateManager.LIZJ.getValue()).booleanValue()) {
                    Set<String> set = RecCardDuplicateManager.LIZIZ;
                    if (!set.contains(eventType2)) {
                        set.add(eventType2);
                        String str = "homepage_hot";
                        if (Intrinsics.areEqual(eventType2, "homepage_hot")) {
                            str = "homepage_familiar";
                        } else if (!Intrinsics.areEqual(eventType2, "homepage_familiar")) {
                            str = "";
                        }
                        EventBusWrapper.post(new C1233690i6G(str));
                    }
                }
            }
        }
    }

    public final void setHolderSelected(boolean z) {
        this.q = z;
    }

    public void setInterceptorSwapListenerInvoke(boolean z) {
        this.r = z;
    }

    @Override // X.InterfaceC19364910ii
    public void setMPageResumed(boolean z) {
        this.l = z;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.big.mat1.singleuser.MateSingleUserCardViewV2", "com_ss_android_ugc_aweme_bigcard_mate_singleuser_MateSingleUserCardViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onApplyMateEvent(ApplyMateEvent event) {
        String uid;
        Intrinsics.checkNotNullParameter(event, "event");
        User user = getUser();
        if (user != null && !C192247102w.LIZIZ(user)) {
            return;
        }
        List<C19311410a5> listLIZ = event.LIZ();
        if ((listLIZ instanceof Collection) && listLIZ.isEmpty()) {
            return;
        }
        Iterator<T> it = listLIZ.iterator();
        while (it.hasNext()) {
            String strLIZLLL = ((C19311410a5) it.next()).LIZLLL();
            User user2 = getUser();
            if (user2 != null) {
                uid = user2.getUid();
            } else {
                uid = null;
            }
            if (Intrinsics.areEqual(strLIZLLL, uid)) {
                if (getMPageResumed()) {
                    this.i = AFLambdaS336S0000000_38.get$arr$(74);
                    Function1<? super Boolean, Unit> function1 = this.o;
                    if (function1 == null) {
                        return;
                    }
                    function1.invoke(Boolean.FALSE);
                    return;
                }
                this.i = new ALambdaS869S0100000_38(this, 64);
                return;
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDislikeFollow(C1232390i4A event) {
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
                    this.i = AFLambdaS336S0000000_38.get$arr$(75);
                    Function1<? super Boolean, Unit> function1 = this.o;
                    if (function1 != null) {
                        function1.invoke(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                this.i = new ALambdaS869S0100000_38(this, 65);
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
                    this.i = AFLambdaS336S0000000_38.get$arr$(76);
                    Function1<? super Boolean, Unit> function1 = this.o;
                    if (function1 != null) {
                        function1.invoke(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                this.i = new ALambdaS869S0100000_38(this, 66);
            }
        }
    }

    @Override // X.InterfaceC19364910ii
    public final void LIZLLL(C19360210hx struct) {
        String uid;
        Intrinsics.checkNotNullParameter(struct, "struct");
        if (getMUIParam() == null) {
            LJII();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendUserLargeCardView.bind(): uid=");
        User user = struct.LIZ;
        String nickname = null;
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
        }
        sb.append(nickname);
        C192315105m.LIZLLL(StringBuilderCache.release(sb));
        User user3 = struct.LIZ;
        if (user3 == null) {
            return;
        }
        this.f8696t = struct;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.e);
        List<Aweme> awemeList = user3.getAwemeList();
        if (awemeList != null && !awemeList.isEmpty()) {
            getCollectionCardView().LIZIZ(struct);
            this.d.addView(getCollectionCardView());
            this.k = getCollectionCardView();
        } else {
            getNonPublishCardView().LIZIZ(struct);
            this.d.addView(getNonPublishCardView());
            this.k = getNonPublishCardView();
        }
        if (user3.getButtonType() == AddButtonType.ADD_FRIEND.getType()) {
            getAddMateButtonView().LIZ(struct);
            this.e.addView(getAddMateButtonView());
        } else {
            getFollowButtonView().LIZ(struct);
            this.e.addView(getFollowButtonView());
        }
        this.i = AFLambdaS336S0000000_38.get$arr$(73);
    }

    @Override // X.InterfaceC19364910ii
    public final void LIZIZ(final C19360210hx struct, final Function0<Unit> onSwapEnd) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(onSwapEnd, "onSwapEnd");
        final ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getMCardView(), "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(130L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0lH2
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                this.a.getClass();
                onSwapEnd.invoke();
            }
        });
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(getMCardView(), "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat2.setDuration(130L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.10iV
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
    public MateSingleUserCardViewV2(Context context, InterfaceC19352610gj helper) {
        super(context, helper);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(helper, "helper");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2cc2, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n9o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n9k);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.f = new View(context);
        this.g = new View(context);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MateSingleUserCardViewV2_<init>_handler");
        this.h = transmitHandler;
        this.i = AFLambdaS336S0000000_38.get$arr$(78);
        this.j = C19338210eP.LIZ(getAweme(), helper.getEventType());
        this.l = true;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.root_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f8695m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.n = "RecommendUserLargeCardView";
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.u = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS563S0200000_38(context, this, 8));
        this.v = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS563S0200000_38(context, this, 6));
        this.w = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS563S0200000_38(context, this, 5));
        this.x = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS563S0200000_38(context, this, 7));
    }

    @Override // X.InterfaceC19364910ii
    public final void LJI(FragmentActivity fragmentActivity, Function1<? super Boolean, Unit> swapListener, LifecycleOwner owner, Function0<Unit> function0, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12) {
        Intrinsics.checkNotNullParameter(swapListener, "swapListener");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.o = swapListener;
        this.p = owner;
        this.s = function12;
        LJIIIZ();
    }
}
