package com.ss.android.ugc.aweme.bigcard.mate.singleuser;

import X.AbstractC21647719h2;
import X.AnonymousClass1164;
import X.C0G0D;
import X.C0XNL;
import X.C1023810cdk;
import X.C192315105m;
import X.C19336010e3;
import X.C19337610eJ;
import X.C19337710eK;
import X.C19337910eM;
import X.C19338110eO;
import X.C19338210eP;
import X.C19360210hx;
import X.C19362310iI;
import X.C19377810kn;
import X.C19453810x3;
import X.C269060AZp;
import X.C565630M0g;
import X.InterfaceC19364910ii;
import X.InterfaceC2137908Ja;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView;
import com.ss.android.ugc.aweme.bigcard.FeedSwipeGuideView;
import com.ss.android.ugc.aweme.bigcard.experiment.FeedRecommendUserCardInsertSettings;
import com.ss.android.ugc.aweme.bigcard.utils.RecCardDuplicateManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.RecLargeCardUserExtra;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class MateSingleUserPagerViewV2 extends AbsFeedCardPagerView {

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC19364910ii f8699m;
    public final String n;
    public final C19338110eO o;
    public boolean p;
    public boolean q;
    public final View r;
    public final FrameLayout s;

    /* renamed from: t, reason: collision with root package name */
    public Lambda f8700t;

    @Override // X.InterfaceC1675930tbY
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC19352610gj
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1675930tbY
    public final void W0(int i) {
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView, X.InterfaceC1675930tbY
    public int getViewHolderType() {
        return 4;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView
    public InterfaceC19364910ii getMCardView() {
        return this.f8699m;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView, android.view.View, X.InterfaceC1675930tbY
    public String getTag() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView, X.InterfaceC1675930tbY
    public int getAwemeType() {
        this.o.getClass();
        return 145;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView
    public String getDefaultBgUrl() {
        return FeedRecommendUserCardInsertSettings.LIZ();
    }

    private final User getUser() {
        Aweme mAweme = getMAweme();
        if (mAweme != null) {
            return mAweme.getAuthor();
        }
        return null;
    }

    @Override // X.InterfaceC1675930tbY
    public final void Y0() {
        this.p = false;
        getMCardView().setMPageResumed(false);
    }

    private final int getOrder() {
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

    @Override // X.InterfaceC1675930tbY
    public final void X0() {
        if (!this.p) {
            this.p = true;
            getMCardView().setMPageResumed(true);
            getMCardView().LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView, X.InterfaceC1675930tbY, X.InterfaceC19352610gj
    public String getAwemeUniqueKey() {
        HashMap<String, String> mobParams;
        String str;
        Aweme mAweme = getMAweme();
        if (mAweme == null || (mobParams = mAweme.getMobParams()) == null || (str = mobParams.get("rec_user_large_card_unique_key")) == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView, X.InterfaceC1675930tbY
    public final void unBind() {
        super.unBind();
        EventBusWrapper.unregister(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedRecommendSingleUserPagerView.unBind: this=");
        sb.append(hashCode());
        C192315105m.LIZLLL(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView
    public final void LIZLLL() {
        Aweme mAweme;
        HashMap<String, String> mobParams;
        String str;
        FeedSwipeGuideView mSwipeGuide = getMSwipeGuide();
        if (mSwipeGuide != null) {
            mSwipeGuide.LIZ();
        }
        int i = 0;
        boolean z = true;
        if (Intrinsics.areEqual(getEventType(), "homepage_familiar") && ((mAweme = getMAweme()) == null || (mobParams = mAweme.getMobParams()) == null || (str = mobParams.get("mate_need_guide")) == null || !Boolean.parseBoolean(str))) {
            z = false;
        }
        FeedSwipeGuideView mSwipeGuide2 = getMSwipeGuide();
        if (mSwipeGuide2 != null) {
            if (!z) {
                i = 8;
            }
            mSwipeGuide2.setVisibility(i);
        }
    }

    public final void LJI() {
        RecLargeCardUserExtra recLargeCardUserExtra;
        List<Aweme> awemeList;
        GradientDrawable gradientDrawableLIZJ = C19453810x3.LIZJ(C269060AZp.LIZ(getUser()));
        if (gradientDrawableLIZJ == null) {
            setBgDrawable(getMDefaultBgDrawable());
        } else {
            setBgDrawable(gradientDrawableLIZJ);
            setMHasBindPalletBg(true);
            User user = getUser();
            if (user != null && (recLargeCardUserExtra = user.getRecLargeCardUserExtra()) != null) {
                recLargeCardUserExtra.setCardBackground("head");
            }
        }
        InterfaceC19364910ii mCardView = getMCardView();
        User user2 = getUser();
        User user3 = getUser();
        if (user3 != null) {
            awemeList = user3.getAwemeList();
        } else {
            awemeList = null;
        }
        mCardView.LIZLLL(new C19360210hx(user2, awemeList, getMAweme()));
    }

    public final void LJII() {
        String uid;
        String nickname;
        getMCardView().LJ();
        C19337910eM c19337910eM = C19337910eM.LIZ;
        User user = getUser();
        String uid2 = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        C19337910eM.LJII(uid);
        if (this.q && getMCardView().getMPageResumed()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[RecUserBigCardImpressionEvent] post nickName: ");
            User user2 = getUser();
            if (user2 != null) {
                nickname = user2.getNickname();
            } else {
                nickname = null;
            }
            sb.append(nickname);
            sb.append(" eventType: ");
            sb.append(getEventType());
            LJFF(StringBuilderCache.release(sb));
            String strLIZJ = C19337710eK.LIZJ(getMAweme());
            User user3 = getUser();
            if (user3 != null) {
                uid2 = user3.getUid();
            }
            EventBusWrapper.post(new C19337610eJ(strLIZJ, uid2, getEventType()));
        }
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView
    public final void LJFF(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C192315105m.LIZLLL(msg);
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.big.mat1.singleuser.MateSingleUserPagerViewV2", "com_ss_android_ugc_aweme_bigcard_mate_singleuser_MateSingleUserPagerViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1675930tbY
    public final void Z0(Boolean bool) {
        String aid;
        String uid;
        MateSingleUserCardViewV2 mateSingleUserCardViewV2;
        this.q = false;
        InterfaceC19364910ii mCardView = getMCardView();
        String nickname = null;
        if ((mCardView instanceof MateSingleUserCardViewV2) && (mateSingleUserCardViewV2 = (MateSingleUserCardViewV2) mCardView) != null) {
            mateSingleUserCardViewV2.setHolderSelected(false);
        }
        if (bool != null) {
            bool.booleanValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onViewHolderUnselected: aid=");
            Aweme mAweme = getMAweme();
            if (mAweme != null) {
                aid = mAweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            sb.append(", uid=");
            User user = getUser();
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            sb.append(uid);
            sb.append(", nickname=");
            User user2 = getUser();
            if (user2 != null) {
                nickname = user2.getNickname();
            }
            sb.append(nickname);
            C192315105m.LIZLLL(StringBuilderCache.release(sb));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onRecUserBigCardImpression(C19337610eJ event) {
        String str;
        String uid;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[RecUserBigCardImpressionEvent] recieve nickName: ");
        sb.append(event.LIZJ);
        sb.append(" eventType: ");
        sb.append(getEventType());
        LJFF(StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(event.LIZ, C19337710eK.LIZJ(getMAweme())) && (str = event.LIZIZ) != null && !StringsKt__StringsKt.isBlank(str)) {
            String str2 = event.LIZIZ;
            User user = getUser();
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            if (Intrinsics.areEqual(str2, uid) && C19336010e3.LIZ()) {
                LJIIIIZZ(false);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView, X.InterfaceC1675930tbY
    public final void onViewHolderSelected(int i) {
        String aid;
        String uid;
        MateSingleUserCardViewV2 mateSingleUserCardViewV2;
        super.onViewHolderSelected(i);
        this.q = true;
        InterfaceC19364910ii mCardView = getMCardView();
        String nickname = null;
        if ((mCardView instanceof MateSingleUserCardViewV2) && (mateSingleUserCardViewV2 = (MateSingleUserCardViewV2) mCardView) != null) {
            mateSingleUserCardViewV2.setHolderSelected(true);
        }
        this.o.onViewHolderSelected(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewHolderSelected: aid=");
        Aweme mAweme = getMAweme();
        if (mAweme != null) {
            aid = mAweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", uid=");
        User user = getUser();
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        sb.append(", nickname=");
        User user2 = getUser();
        if (user2 != null) {
            nickname = user2.getNickname();
        }
        sb.append(nickname);
        C192315105m.LIZLLL(StringBuilderCache.release(sb));
        LJII();
        this.f8700t.invoke();
        this.f8700t = AFLambdaS336S0000000_38.get$arr$(86);
    }

    public final void LJIIIIZZ(boolean z) {
        Aweme mAweme;
        String uid;
        String nickname;
        String string;
        FragmentActivity fragmentActivity;
        InterfaceC2137908Ja interfaceC2137908Ja;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[swapNextRecUser] isClickPassBtn: ");
        sb.append(z);
        sb.append(" eventType: ");
        sb.append(getEventType());
        LJFF(StringBuilderCache.release(sb));
        if (getMCardView().getInterceptorSwapListenerInvoke() || (mAweme = getMAweme()) == null) {
            return;
        }
        if (z) {
            EventBusWrapper.post(new C19377810kn(0, mAweme.getAid(), "", getMEventType(), C19337710eK.LIZJ(mAweme)));
            return;
        }
        User userLIZ = this.o.LIZ(true);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("bind: getNextUser, nextUser=");
        sb2.append(userLIZ);
        sb2.append(", uid=");
        List<Aweme> awemeList = null;
        if (userLIZ != null) {
            uid = userLIZ.getUid();
        } else {
            uid = null;
        }
        sb2.append(uid);
        sb2.append("}, nickname=");
        if (userLIZ != null) {
            nickname = userLIZ.getNickname();
        } else {
            nickname = null;
        }
        sb2.append(nickname);
        sb2.append(", eventType=");
        sb2.append(getMEventType());
        C192315105m.LIZLLL(StringBuilderCache.release(sb2));
        if (userLIZ != null) {
            Aweme awemeM838clone = mAweme.m838clone();
            awemeM838clone.setAid(C19337710eK.LIZ(userLIZ.getUid()));
            awemeM838clone.setAuthor(userLIZ);
            setMAweme(awemeM838clone);
            this.o.LIZIZ = awemeM838clone;
            if (this.s.getWidth() > 0 && this.s.getHeight() > 0) {
                FrameLayout container = this.s;
                Intrinsics.checkNotNullExpressionValue(container, "container");
                Bitmap bitmapFromView = ViewExtensionFunctionsKt.getBitmapFromView(container);
                View view = this.r;
                view.setBackground(new BitmapDrawable(view.getResources(), bitmapFromView));
                view.setVisibility(0);
                LJI();
                LJII();
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.r, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat.setDuration(150L);
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0tbU
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        View view2 = this.a.r;
                        if (view2 != null) {
                            view2.setVisibility(8);
                        }
                    }
                });
                objectAnimatorOfFloat.start();
            } else {
                InterfaceC19364910ii mCardView = getMCardView();
                User user = getUser();
                User user2 = getUser();
                if (user2 != null) {
                    awemeList = user2.getAwemeList();
                }
                mCardView.LIZIZ(new C19360210hx(user, awemeList, getMAweme()), new ALambdaS869S0100000_38(this, 82));
            }
            EventBusWrapper.post(new C1023810cdk(awemeM838clone, getMEventType()));
            if (!this.q) {
                return;
            }
            Context context = getContext();
            if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
                return;
            }
            AbstractC21647719h2.w.getClass();
            ActivityResultCaller activityResultCallerDl1 = C565630M0g.LIZ(fragmentActivity).dl1("page_profile");
            if (!(activityResultCallerDl1 instanceof InterfaceC2137908Ja) || (interfaceC2137908Ja = (InterfaceC2137908Ja) activityResultCallerDl1) == null) {
                return;
            }
            interfaceC2137908Ja.Uj(awemeM838clone);
            return;
        }
        if (C19362310iI.LIZIZ.LJIIIIZZ()) {
            string = getContext().getString(R.string.__res_0x7f1175a2);
        } else {
            string = getContext().getString(R.string.__res_0x7f1175a3);
        }
        Intrinsics.checkNotNull(string);
        EventBusWrapper.post(new C19377810kn(0, mAweme.getAid(), string, getMEventType(), C19337710eK.LIZJ(mAweme)));
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView, X.InterfaceC1675930tbY
    public final void bind(Aweme aweme) {
        String uid;
        String nickname;
        String aid;
        String uid2;
        String nickname2;
        String aid2;
        String uid3;
        String uid4;
        if (aweme == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n            FeedRecommendSingleUserPagerView.bind(): this=");
        sb.append(hashCode());
        sb.append("\n            eventType = ");
        sb.append(getMEventType());
        sb.append("\n            aweme.aid=");
        sb.append(aweme.getAid());
        sb.append(",\n            aweme.author.uid=");
        User author = aweme.getAuthor();
        String nickname3 = null;
        if (author != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        sb.append("\n            aweme.author.nickname=");
        User author2 = aweme.getAuthor();
        if (author2 != null) {
            nickname = author2.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append("\n            mAweme.aid=");
        Aweme mAweme = getMAweme();
        if (mAweme != null) {
            aid = mAweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(",\n            mAweme.author.uid=");
        User user = getUser();
        if (user != null) {
            uid2 = user.getUid();
        } else {
            uid2 = null;
        }
        sb.append(uid2);
        sb.append(",\n            mAweme.author.nickname=");
        User user2 = getUser();
        if (user2 != null) {
            nickname2 = user2.getNickname();
        } else {
            nickname2 = null;
        }
        sb.append(nickname2);
        sb.append("\n        ");
        C192315105m.LIZLLL(StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)));
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
        String aid3 = aweme.getAid();
        Aweme mAweme2 = getMAweme();
        if (mAweme2 != null) {
            aid2 = mAweme2.getAid();
        } else {
            aid2 = null;
        }
        if (Intrinsics.areEqual(aid3, aid2)) {
            return;
        }
        this.h = aweme;
        this.o.LIZIZ = aweme;
        if (aweme.getAuthor() != null) {
            Map<String, Set<String>> map = RecCardDuplicateManager.LIZ;
            String eventType = getEventType();
            User author3 = aweme.getAuthor();
            if (author3 == null || (uid4 = author3.getUid()) == null) {
                uid4 = "";
            }
            if (RecCardDuplicateManager.LIZ(eventType, uid4)) {
                LIZLLL();
                LJI();
                return;
            }
        }
        User userLIZ = this.o.LIZ(false);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("bind: getNextUser, user=");
        sb2.append(userLIZ);
        sb2.append(", uid=");
        if (userLIZ != null) {
            uid3 = userLIZ.getUid();
        } else {
            uid3 = null;
        }
        sb2.append(uid3);
        sb2.append("}, nickname=");
        if (userLIZ != null) {
            nickname3 = userLIZ.getNickname();
        }
        sb2.append(nickname3);
        C192315105m.LIZLLL(StringBuilderCache.release(sb2));
        if (userLIZ != null && !AnonymousClass1164.LIZIZ.LJIIIIZZ().getEnable()) {
            aweme.setAuthor(userLIZ);
            this.f8700t = AFLambdaS336S0000000_38.get$arr$(83);
            LIZLLL();
            LJI();
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("FeedRecommendSingleUserPagerView.bind: user=");
        sb3.append(userLIZ);
        sb3.append(", filter=");
        sb3.append(AnonymousClass1164.LIZIZ.LJIIIIZZ().getEnable());
        EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb3));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateSingleUserPagerViewV2(Context context, String eventType) {
        super(context, eventType);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2cc3, this);
        MateSingleUserCardViewV2 mateSingleUserCardViewV2 = new MateSingleUserCardViewV2(context, this);
        mateSingleUserCardViewV2.setId(R.id.vwx);
        SceneContextHookUtil.setViewInvokePoint(mateSingleUserCardViewV2, "com.ss.android.ugc.aweme.bigcard.mate.singleuser.MateSingleUserPagerViewV2.<init>()");
        ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content)).addView(mateSingleUserCardViewV2, new FrameLayout.LayoutParams(-1, -1));
        this.f8699m = (InterfaceC19364910ii) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vwx);
        this.n = "FeedRecommendSingleUserPagerView";
        this.o = C19338210eP.LIZ(getMAweme(), getMEventType());
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p5w);
        this.s = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.container);
        this.f8700t = AFLambdaS336S0000000_38.get$arr$(85);
        super.LJ();
        InterfaceC19364910ii mCardView = getMCardView();
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        MateSingleUserPagerViewV2$initPagerView$1 mateSingleUserPagerViewV2$initPagerView$1 = new MateSingleUserPagerViewV2$initPagerView$1(this);
        Object context3 = getContext();
        Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        mCardView.LJI((FragmentActivity) context2, mateSingleUserPagerViewV2$initPagerView$1, (LifecycleOwner) context3, AFLambdaS336S0000000_38.get$arr$(84), AFLambdaS396S0000000_38.get$arr$(111), AFLambdaS396S0000000_38.get$arr$(112));
    }
}
