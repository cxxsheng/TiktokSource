package com.ss.android.ugc.aweme.recuser.core.item.view.vertical;

import X.C0XNL;
import X.C104L;
import X.C104P;
import X.C1072340du1;
import X.C1212670hYM;
import X.C192285104i;
import X.C19320810bb;
import X.C19322910bw;
import X.C19323010bx;
import X.C19323110by;
import X.C19325210cJ;
import X.C818920Vxf;
import X.InterfaceC1082820eAv;
import X.InterfaceC564700Lyb;
import X.InterfaceC781030Ude;
import android.content.res.Resources;
import android.os.Build;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.recuser.core.item.bean.RecUserUser;
import com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView;
import com.ss.android.ugc.aweme.recuser.core.item.view.vertical.RecUserUserItemView;
import com.ss.android.ugc.aweme.recuser.core.item.view.vertical.widget.RelationActionLayout;
import com.ss.android.ugc.aweme.recuser.core.item.view.vertical.widget.RelationAvatarLayout;
import com.ss.android.ugc.aweme.recuser.core.item.view.vertical.widget.RelationRecommendReasonLayout;
import com.ss.android.ugc.aweme.recuser.core.item.view.vertical.widget.RelationUsernameLayout;
import com.ss.android.ugc.aweme.recuser.core.item.view.vertical.widget.recpost.RelationPostAwemeLayout;
import com.ss.android.ugc.aweme.recuser.core.logic.RecommendUserHelper;
import com.ss.android.ugc.aweme.recuser.core.viewmodel.RecUserViewModel;
import com.ss.android.ugc.aweme.recuserdialog.RecommendUserActiveHelper;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KClass;

/* loaded from: classes33.dex */
public final class RecUserUserItemView extends AbsRecUserItemView<RecUserUser> implements InterfaceC564700Lyb {
    public final C19322910bw e;
    public final RelationItemViewMobParams f;
    public RecUserUser g;
    public int h;
    public final C19323110by i;
    public final Lazy j;
    public final Lazy k;
    public final C104L l;

    /* renamed from: m, reason: collision with root package name */
    public final View f11952m;
    public final View n;
    public final View o;
    public final RelationAvatarLayout p;
    public final RelationUsernameLayout q;
    public final RelationRecommendReasonLayout r;
    public final RelationActionLayout s;

    /* renamed from: t, reason: collision with root package name */
    public final RelationPostAwemeLayout f11953t;
    public final Lazy u;
    public final C19320810bb v;

    public final View getDivider() {
        return this.f11952m;
    }

    private final InterfaceC1082820eAv getActiveStatusViewHolder() {
        return (InterfaceC1082820eAv) this.u.getValue();
    }

    private final View getMainAreaView() {
        return (View) this.j.getValue();
    }

    private final LinearLayout getMainAreaViewVerticalContainer() {
        return (LinearLayout) this.k.getValue();
    }

    private final String getShownId() {
        String uid;
        RecUserUser recUserUser = this.g;
        if (recUserUser != null) {
            uid = recUserUser.getUid();
        } else {
            uid = null;
        }
        return String.valueOf(uid);
    }

    public final RecUserViewModel getRecUserViewModel() {
        return (RecUserViewModel) this.i.getValue();
    }

    private final int getHorizontalCenterAreaMarginStart() {
        int layoutRightToParentLeftDistance;
        RelationAvatarLayout relationAvatarLayout = this.p;
        if (relationAvatarLayout != null) {
            layoutRightToParentLeftDistance = relationAvatarLayout.getLayoutRightToParentLeftDistance();
        } else {
            layoutRightToParentLeftDistance = 0;
        }
        return layoutRightToParentLeftDistance + ((int) getContext().getResources().getDimension(R.dimen.__res_0x7f070994));
    }

    private final int getLayoutResource() {
        Integer numValueOf = Integer.valueOf(this.e.LJIILJJIL);
        if (numValueOf.intValue() != 0) {
            return numValueOf.intValue();
        }
        return R.layout.__res_0x7f0d2cb8;
    }

    public final String getLoggerContext() {
        String uid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uid: ");
        RecUserUser recUserUser = this.g;
        String nickname = null;
        if (recUserUser != null) {
            uid = recUserUser.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        sb.append(" nickName: ");
        RecUserUser recUserUser2 = this.g;
        if (recUserUser2 != null) {
            nickname = recUserUser2.getNickname();
        }
        sb.append(nickname);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView
    public final void LIZIZ() {
        RecUserUser recUserUser = this.g;
        if (recUserUser == null) {
            return;
        }
        C104L c104l = this.l;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("impression ");
        sb.append(getLoggerContext());
        c104l.LIZ(StringBuilderCache.release(sb));
        if (C19325210cJ.LIZ(recUserUser, this.f) && this.f.LJJIFFI.add(getShownId())) {
            RecommendUserHelper.LJIILL(recUserUser, this.f, this.h);
            C818920Vxf.LIZ.LIZ(this.f.LJJ, recUserUser.getUid());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 1) {
            RecUserUser recUserUser = this.g;
            if (recUserUser != null) {
                recUserUser.setNewRecommend(false);
            }
            View view = this.n;
            if (view != null && view.getVisibility() == 0) {
                view.setVisibility(8);
            }
            View view2 = this.o;
            if (view2 != null && view2.getVisibility() == 0) {
                view2.setVisibility(8);
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.co.it.v.ver5.RecUserUserItemView", "com_ss_android_ugc_aweme_recuser_core_item_view_vertical_RecUserUserItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v35, types: [X.10bb] */
    public RecUserUserItemView(C192285104i recUserContext) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super(recUserContext);
        Intrinsics.checkNotNullParameter(recUserContext, "recUserContext");
        C104P c104p = recUserContext.b;
        C19322910bw c19322910bw = c104p.LJ.LJ;
        this.e = c19322910bw;
        RelationItemViewMobParams relationItemViewMobParams = c104p.LIZLLL;
        this.f = relationItemViewMobParams;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(RecUserViewModel.class);
        this.i = new C19323110by(orCreateKotlinClass, new ALambdaS869S0100000_38(orCreateKotlinClass, 684), new ALambdaS869S0100000_38(recUserContext, 685), new ALambdaS869S0100000_38(recUserContext, 686), null);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 668));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 669));
        this.l = new C104L(recUserContext.b);
        if (relationItemViewMobParams.LJJ == 0) {
            C1212670hYM.LIZIZ("recommend type is UNKNOWN");
        }
        LayoutInflater.from(getContext()).inflate(getLayoutResource(), this);
        setFocusable(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setFocusedByDefault(true);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -2));
        this.f11952m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f_d_res_0x7f0a2ce8);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p5w);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ei5);
        RelationAvatarLayout relationAvatarLayout = (RelationAvatarLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n_t_res_0x7f0a5f91);
        if (relationAvatarLayout != null) {
            relationAvatarLayout.LIZIZ(relationItemViewMobParams, c19322910bw.LJ, this);
        } else {
            relationAvatarLayout = null;
        }
        this.p = relationAvatarLayout;
        RelationUsernameLayout relationUsernameLayout = (RelationUsernameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ojm);
        if (relationUsernameLayout != null) {
            relationUsernameLayout.LIZIZ(relationItemViewMobParams, c19322910bw.LJFF, this);
        } else {
            relationUsernameLayout = null;
        }
        this.q = relationUsernameLayout;
        RelationRecommendReasonLayout relationRecommendReasonLayout = (RelationRecommendReasonLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ofk);
        if (relationRecommendReasonLayout != null) {
            relationRecommendReasonLayout.LIZJ(relationItemViewMobParams, c19322910bw.LJI, c19322910bw);
        } else {
            relationRecommendReasonLayout = null;
        }
        this.r = relationRecommendReasonLayout;
        RelationActionLayout relationActionLayout = (RelationActionLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n_5);
        if (relationActionLayout != null) {
            relationActionLayout.LIZLLL(relationItemViewMobParams, c19322910bw.LJII, c19322910bw);
            relationActionLayout.setRemoveAction(new ALambdaS922S0100000_38(this, 825));
        } else {
            relationActionLayout = null;
        }
        this.s = relationActionLayout;
        RelationPostAwemeLayout relationPostAwemeLayout = (RelationPostAwemeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.oe9);
        if (relationPostAwemeLayout != null) {
            int horizontalCenterAreaMarginStart = getHorizontalCenterAreaMarginStart();
            C19323010bx c19323010bx = c19322910bw.LJIIIIZZ.LJ;
            c19323010bx.LIZ = horizontalCenterAreaMarginStart;
            c19323010bx.LJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            c19323010bx.LJII = true;
            c19323010bx.LJI = 0;
            relationPostAwemeLayout.LIZ(c19322910bw.LJIIIIZZ);
        } else {
            relationPostAwemeLayout = null;
        }
        this.f11953t = relationPostAwemeLayout;
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 667));
        if (c19322910bw.LIZIZ != 1) {
            TypedValue typedValue = new TypedValue();
            getContext().getTheme().resolveAttribute(android.R.attr.selectableItemBackground, typedValue, true);
            setBackgroundResource(typedValue.resourceId);
        } else {
            setBackgroundResource(R.drawable.__res_0x7f080ce5);
        }
        ViewExtensionFunctionsKt.onDebounceClick(500L, this, new ALambdaS922S0100000_38(this, 824));
        if (c19322910bw.LJIIIZ >= 0) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                int iDp2px = UnitUtils.dp2px(c19322910bw.LJIIIZ);
                marginLayoutParams.setMarginStart(iDp2px);
                marginLayoutParams.setMarginEnd(iDp2px);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, marginLayoutParams);
            }
        }
        View mainAreaView = getMainAreaView();
        if (mainAreaView != null) {
            C1072340du1.LIZ(mainAreaView, 0);
        }
        if (relationPostAwemeLayout != null) {
            ViewExKt.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), relationPostAwemeLayout);
        }
        LinearLayout mainAreaViewVerticalContainer = getMainAreaViewVerticalContainer();
        if (mainAreaViewVerticalContainer != null) {
            C1072340du1.LIZ(mainAreaViewVerticalContainer, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        this.v = new InterfaceC781030Ude() { // from class: X.10bb
            @Override // X.InterfaceC781030Ude
            public final void LIZ(Pair<Boolean, String> pair) throws Resources.NotFoundException {
                String nickname;
                RecUserUser recUserUser;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onActiveStatusUpdate, online -> ");
                sb.append(pair.getFirst().booleanValue());
                sb.append(", ");
                RecUserUser recUserUser2 = this.LIZ.g;
                Integer numValueOf = null;
                if (recUserUser2 != null) {
                    nickname = recUserUser2.getNickname();
                } else {
                    nickname = null;
                }
                sb.append(nickname);
                sb.append(", followStatus=");
                RecUserUser recUserUser3 = this.LIZ.g;
                if (recUserUser3 != null) {
                    numValueOf = Integer.valueOf(recUserUser3.getFollowStatus());
                }
                sb.append(numValueOf);
                String strRelease = StringBuilderCache.release(sb);
                if (pair.getFirst().booleanValue()) {
                    RecommendUserActiveHelper.LIZLLL(strRelease);
                }
                RecUserUserItemView recUserUserItemView = this.LIZ;
                RelationActionLayout relationActionLayout2 = recUserUserItemView.s;
                if (relationActionLayout2 != null) {
                    RecUserUser recUserUser4 = recUserUserItemView.g;
                    boolean z = false;
                    if (pair.getFirst().booleanValue() && (recUserUser = this.LIZ.g) != null && C19315810an.LIZJ(recUserUser)) {
                        z = true;
                    }
                    if (recUserUser4 != null) {
                        FollowUserButton followUserButton = relationActionLayout2.e;
                        if (followUserButton != null) {
                            followUserButton.setOnlineStatus(z);
                        }
                        FollowUserButton followUserButton2 = relationActionLayout2.e;
                        if (followUserButton2 != null) {
                            followUserButton2.LJIIIZ(recUserUser4.getFollowStatus(), recUserUser4.getFollowerStatus());
                        }
                    }
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x016c  */
    @Override // com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C100K r15) {
        /*
            Method dump skipped, instructions count: 700
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.recuser.core.item.view.vertical.RecUserUserItemView.LIZ(X.100K):void");
    }

    @Override // X.InterfaceC564700Lyb
    public final boolean LJI(RelationItemViewMobParams mobParams, String str) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        if (Intrinsics.areEqual(str, "click_user_name")) {
            RecommendUserHelper.LIZIZ(getContext(), this.g, mobParams, this.h);
            RecommendUserHelper.LIZJ(this.g, mobParams, "click_name", this.h);
            if (C19325210cJ.LIZ(this.g, mobParams)) {
                RecommendUserHelper.LJIIIIZZ(this.g, mobParams, this.h);
            }
            Function1<Integer, Unit> function1 = this.e.LJIIL;
            if (function1 != null) {
                function1.invoke(2);
            }
            return true;
        }
        if (Intrinsics.areEqual(str, "click_avatar")) {
            RecommendUserHelper.LIZIZ(getContext(), this.g, mobParams, this.h);
            RecommendUserHelper.LIZJ(this.g, mobParams, "click_head", this.h);
            if (C19325210cJ.LIZ(this.g, mobParams)) {
                RecommendUserHelper.LJIIIIZZ(this.g, mobParams, this.h);
            }
            Function1<Integer, Unit> function12 = this.e.LJIIL;
            if (function12 != null) {
                function12.invoke(2);
            }
            return true;
        }
        return false;
    }
}
