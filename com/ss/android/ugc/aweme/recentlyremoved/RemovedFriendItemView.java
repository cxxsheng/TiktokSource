package com.ss.android.ugc.aweme.recentlyremoved;

import X.C01BC;
import X.C0XNL;
import X.C1212670hYM;
import X.C19320910bc;
import X.C19322910bw;
import X.C19325210cJ;
import X.C818920Vxf;
import X.InterfaceC1082820eAv;
import X.InterfaceC1824606yX;
import X.InterfaceC564700Lyb;
import X.InterfaceC781030Ude;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.highperformanceview.layout.MeasureOnceFrameLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.recuser.core.item.view.vertical.widget.RelationActionLayout;
import com.ss.android.ugc.aweme.recuser.core.item.view.vertical.widget.RelationAvatarLayout;
import com.ss.android.ugc.aweme.recuser.core.item.view.vertical.widget.RelationRecommendReasonLayout;
import com.ss.android.ugc.aweme.recuser.core.item.view.vertical.widget.RelationUsernameLayout;
import com.ss.android.ugc.aweme.recuser.core.logic.RecommendUserHelper;
import com.ss.android.ugc.aweme.recuserdialog.RecommendUserActiveHelper;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import com.ss.android.ugc.aweme.setting.SkinResourceManager;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RemovedFriendItemView extends MeasureOnceFrameLayout implements InterfaceC564700Lyb {
    public final RelationActionLayout A;
    public final C19320910bc B;
    public final RelationItemViewMobParams o;
    public final C19322910bw p;
    public InterfaceC1824606yX<User> q;
    public User r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11943t;
    public final View u;
    public final View v;
    public final View w;
    public final RelationAvatarLayout x;
    public final RelationUsernameLayout y;
    public final RelationRecommendReasonLayout z;

    public final User getData() {
        return this.r;
    }

    public final View getDivider() {
        return this.u;
    }

    public final InterfaceC1824606yX<User> getListener() {
        return this.q;
    }

    public final RelationActionLayout getMActionLayout() {
        return this.A;
    }

    private final InterfaceC1082820eAv getActiveStatusViewHolder() {
        return (InterfaceC1082820eAv) this.f11943t.getValue();
    }

    private final String getShownId() {
        String uid;
        User user = this.r;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        return String.valueOf(uid);
    }

    private final int getLayoutResource() {
        Integer numValueOf = Integer.valueOf(this.p.LJIILJJIL);
        if (numValueOf.intValue() != 0) {
            return numValueOf.intValue();
        }
        return R.layout.__res_0x7f0d2cb8;
    }

    public final void LJIILLIIL() {
        User user = this.r;
        if (user != null && C19325210cJ.LIZ(null, this.o) && this.o.LJJIFFI.add(getShownId())) {
            RecommendUserHelper.LJIILL(user, this.o, this.s);
            C818920Vxf.LIZ.LIZ(this.o.LJJ, user.getUid());
        }
    }

    public final void setListener(InterfaceC1824606yX<User> interfaceC1824606yX) {
        this.q = interfaceC1824606yX;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 1) {
            User user = this.r;
            if (user != null) {
                user.setNewRecommend(false);
            }
            View view = this.v;
            if (view != null && view.getVisibility() == 0) {
                view.setVisibility(8);
            }
            View view2 = this.w;
            if (view2 != null && view2.getVisibility() == 0) {
                view2.setVisibility(8);
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // com.bytedance.highperformanceview.layout.MeasureOnceFrameLayout, com.bytedance.highperformanceview.fps.FpsControlFrameLayout, com.bytedance.highperformanceview.hpview.HPFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.recentlyremoved.RemovedFriendItemView", "com_ss_android_ugc_aweme_recentlyremoved_RemovedFriendItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC564700Lyb
    public final boolean LJI(RelationItemViewMobParams mobParams, String str) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        if (Intrinsics.areEqual(str, "click_user_name")) {
            RecommendUserHelper.LIZIZ(getContext(), this.r, mobParams, this.s);
            RecommendUserHelper.LIZJ(this.r, mobParams, "click_name", this.s);
            if (C19325210cJ.LIZ(this.r, mobParams)) {
                RecommendUserHelper.LJIIIIZZ(this.r, mobParams, this.s);
            }
            Function1<Integer, Unit> function1 = this.p.LJIIL;
            if (function1 != null) {
                function1.invoke(2);
            }
            return true;
        }
        if (Intrinsics.areEqual(str, "click_avatar")) {
            RecommendUserHelper.LIZIZ(getContext(), this.r, mobParams, this.s);
            RecommendUserHelper.LIZJ(this.r, mobParams, "click_head", this.s);
            if (C19325210cJ.LIZ(this.r, mobParams)) {
                RecommendUserHelper.LJIIIIZZ(this.r, mobParams, this.s);
            }
            Function1<Integer, Unit> function12 = this.p.LJIIL;
            if (function12 != null) {
                function12.invoke(2);
            }
            return true;
        }
        return false;
    }

    public final void LJIILL(User user, int i) {
        boolean z;
        TextView mRecommendReason;
        InterfaceC1082820eAv activeStatusViewHolder;
        int i2;
        int i3;
        if (user == null) {
            return;
        }
        this.r = user;
        this.s = i;
        if (C01BC.LIZ() || (this.p.LIZLLL && user.isNewRecommend())) {
            z = true;
        } else {
            z = false;
        }
        this.v.setBackgroundResource(R.color.__res_0x7f06002d);
        View view = this.v;
        if (view != null) {
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            view.setVisibility(i3);
        }
        View view2 = this.w;
        if (view2 != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            view2.setVisibility(i2);
        }
        View view3 = this.w;
        if (view3 != null) {
            view3.setBackground(SkinResourceManager.INSTANCE.getDotBackground(view3.getContext(), R.drawable.__res_0x7f082124));
        }
        RelationAvatarLayout relationAvatarLayout = this.x;
        if (relationAvatarLayout != null) {
            relationAvatarLayout.LIZ(user);
        }
        RelationUsernameLayout relationUsernameLayout = this.y;
        if (relationUsernameLayout != null) {
            relationUsernameLayout.LIZ(user);
        }
        RelationRecommendReasonLayout relationRecommendReasonLayout = this.z;
        if (relationRecommendReasonLayout != null) {
            relationRecommendReasonLayout.c = user;
            relationRecommendReasonLayout.LIZ(null, user);
        }
        RelationActionLayout relationActionLayout = this.A;
        if (relationActionLayout != null) {
            relationActionLayout.LIZ(user, this.s);
        }
        if (this.p.LJIIJ && (activeStatusViewHolder = getActiveStatusViewHolder()) != null) {
            activeStatusViewHolder.LIZIZ(user.getSecUid(), 0, this.B);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(user.getNickname());
        sb.append(user.getRecommendReason());
        setContentDescription(StringBuilderCache.release(sb));
        RelationRecommendReasonLayout relationRecommendReasonLayout2 = this.z;
        if (relationRecommendReasonLayout2 != null && (mRecommendReason = relationRecommendReasonLayout2.getMRecommendReason()) != null && mRecommendReason.getVisibility() == 8 && this.p.LIZJ) {
            RelationUsernameLayout relationUsernameLayout2 = this.y;
            if (relationUsernameLayout2 != null) {
                relationUsernameLayout2.setPadding(0, UnitUtils.dp2px(12.0d), 0, 0);
                return;
            }
            return;
        }
        RelationUsernameLayout relationUsernameLayout3 = this.y;
        if (relationUsernameLayout3 == null) {
            return;
        }
        relationUsernameLayout3.setPadding(0, 0, 0, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.10bc] */
    public RemovedFriendItemView(Context context, RelationItemViewMobParams mobParams, C19322910bw config) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(config, "config");
        this.o = mobParams;
        this.p = config;
        if (mobParams.LJJ == 0) {
            C1212670hYM.LIZIZ("recommend type is UNKNOWN");
        }
        LayoutInflater.from(context).inflate(getLayoutResource(), this);
        setFocusable(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setFocusedByDefault(true);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -2));
        this.f11943t = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 644));
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.divider);
        this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p5w);
        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ei5);
        RelationAvatarLayout relationAvatarLayout = (RelationAvatarLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n_t_res_0x7f0a5f91);
        if (relationAvatarLayout != null) {
            relationAvatarLayout.LIZIZ(mobParams, config.LJ, this);
        } else {
            relationAvatarLayout = null;
        }
        this.x = relationAvatarLayout;
        RelationUsernameLayout relationUsernameLayout = (RelationUsernameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ojm);
        if (relationUsernameLayout != null) {
            relationUsernameLayout.LIZIZ(mobParams, config.LJFF, this);
        } else {
            relationUsernameLayout = null;
        }
        this.y = relationUsernameLayout;
        RelationRecommendReasonLayout relationRecommendReasonLayout = (RelationRecommendReasonLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ofk);
        if (relationRecommendReasonLayout != null) {
            relationRecommendReasonLayout.LIZJ(mobParams, config.LJI, config);
        } else {
            relationRecommendReasonLayout = null;
        }
        this.z = relationRecommendReasonLayout;
        RelationActionLayout relationActionLayout = (RelationActionLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n_5);
        if (relationActionLayout != null) {
            relationActionLayout.LIZLLL(mobParams, config.LJII, config);
        } else {
            relationActionLayout = null;
        }
        this.A = relationActionLayout;
        if (config.LIZIZ != 1) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(android.R.attr.selectableItemBackground, typedValue, true);
            setBackgroundResource(typedValue.resourceId);
        } else {
            setBackgroundResource(R.drawable.__res_0x7f080ce5);
        }
        ViewExtensionFunctionsKt.onDebounceClick(500L, this, new ALambdaS511S0200000_38(this, context, 128));
        if (config.LJIIIZ >= 0) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                int iDp2px = UnitUtils.dp2px(config.LJIIIZ);
                marginLayoutParams.setMarginStart(iDp2px);
                marginLayoutParams.setMarginEnd(iDp2px);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, marginLayoutParams);
            }
        }
        this.B = new InterfaceC781030Ude() { // from class: X.10bc
            @Override // X.InterfaceC781030Ude
            public final void LIZ(Pair<Boolean, String> pair) throws Resources.NotFoundException {
                String nickname;
                User user;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onActiveStatusUpdate, online -> ");
                sb.append(pair.getFirst().booleanValue());
                sb.append(", ");
                User user2 = this.LIZ.r;
                Integer numValueOf = null;
                if (user2 != null) {
                    nickname = user2.getNickname();
                } else {
                    nickname = null;
                }
                sb.append(nickname);
                sb.append(", followStatus=");
                User user3 = this.LIZ.r;
                if (user3 != null) {
                    numValueOf = Integer.valueOf(user3.getFollowStatus());
                }
                sb.append(numValueOf);
                String strRelease = StringBuilderCache.release(sb);
                if (pair.getFirst().booleanValue()) {
                    RecommendUserActiveHelper.LIZLLL(strRelease);
                }
                RelationActionLayout mActionLayout = this.LIZ.getMActionLayout();
                if (mActionLayout != null) {
                    User user4 = this.LIZ.r;
                    boolean z = false;
                    if (pair.getFirst().booleanValue() && (user = this.LIZ.r) != null && C19315810an.LIZJ(user)) {
                        z = true;
                    }
                    if (user4 != null) {
                        FollowUserButton followUserButton = mActionLayout.e;
                        if (followUserButton != null) {
                            followUserButton.setOnlineStatus(z);
                        }
                        FollowUserButton followUserButton2 = mActionLayout.e;
                        if (followUserButton2 != null) {
                            followUserButton2.LJIIIZ(user4.getFollowStatus(), user4.getFollowerStatus());
                        }
                    }
                }
            }
        };
    }
}
