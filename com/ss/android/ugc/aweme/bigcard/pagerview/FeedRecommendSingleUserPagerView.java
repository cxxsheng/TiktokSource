package com.ss.android.ugc.aweme.bigcard.pagerview;

import X.AbstractC21647719h2;
import X.AnonymousClass1164;
import X.C0G0D;
import X.C0XNL;
import X.C1023810cdk;
import X.C1093200eRf;
import X.C192315105m;
import X.C19325210cJ;
import X.C19337510eI;
import X.C19337610eJ;
import X.C19337710eK;
import X.C19337910eM;
import X.C19345410fZ;
import X.C19360210hx;
import X.C19362310iI;
import X.C19363210iR;
import X.C19364610if;
import X.C19377810kn;
import X.C19453810x3;
import X.C269060AZp;
import X.C556160Lkp;
import X.C559490LqC;
import X.C565630M0g;
import X.C785000Uk3;
import X.InterfaceC1312030k8c;
import X.InterfaceC19364910ii;
import X.InterfaceC19365210il;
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
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView;
import com.ss.android.ugc.aweme.bigcard.experiment.FeedRecommendUserCardInsertSettings;
import com.ss.android.ugc.aweme.bigcard.mate.singleuser.FamiliarMateScene;
import com.ss.android.ugc.aweme.bigcard.widget.RecommendUserOptionDialog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService;
import com.ss.android.ugc.aweme.profile.model.RecLargeCardUserExtra;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.core.logic.RecommendUserHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.ImageUrlStruct;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class FeedRecommendSingleUserPagerView extends AbsFeedCardPagerView {

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC19364910ii f8702m;
    public final Function1<Boolean, Unit> n;
    public InterfaceC19365210il o;
    public boolean p;
    public boolean q;
    public final String r;
    public Lambda s;

    /* renamed from: t, reason: collision with root package name */
    public final View f8703t;
    public final FrameLayout u;
    public final Function1<String, Unit> v;
    public final Function0<Unit> w;
    public final Function0<Unit> x;
    public final Lazy y;
    public final Lazy z;

    public /* synthetic */ FeedRecommendSingleUserPagerView() {
        throw null;
    }

    @Override // X.InterfaceC19352610gj
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView, X.InterfaceC1675930tbY
    public int getViewHolderType() {
        return 4;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView
    public InterfaceC19364910ii getMCardView() {
        return this.f8702m;
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView, android.view.View, X.InterfaceC1675930tbY
    public String getTag() {
        return this.r;
    }

    @Override // X.InterfaceC1675930tbY
    public final void LIZIZ() {
        C19364610if.LIZJ(getMEventType());
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView, X.InterfaceC1675930tbY
    public int getAwemeType() {
        return this.o.getAwemeType();
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView
    public String getDefaultBgUrl() {
        return FeedRecommendUserCardInsertSettings.LIZ();
    }

    private final IGoldFamiliarFollowService getGoldFamiliarFollowService() {
        Object value = this.y.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IGoldFamiliarFollowService) value;
    }

    private final Context getMContext() {
        Context context = getContext();
        if (context == null) {
            return AppContextManager.INSTANCE.getApplicationContext();
        }
        return context;
    }

    private final AbstractC21647719h2 getMStateManager() {
        return (AbstractC21647719h2) this.z.getValue();
    }

    @Override // X.InterfaceC1675930tbY
    public final void Y0() {
        this.p = false;
        getMCardView().setMPageResumed(false);
    }

    public final User getMUser() {
        Aweme mAweme = getMAweme();
        if (mAweme != null) {
            return mAweme.getAuthor();
        }
        return null;
    }

    @Override // X.InterfaceC1675930tbY
    public final void X0() {
        C19364610if.LIZJ(getMEventType());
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

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView, X.InterfaceC1675930tbY
    public final void unBind() {
        EventBusWrapper.unregister(this);
        super.unBind();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedRecommendSingleUserPagerView.unBind: this=");
        sb.append(hashCode());
        C192315105m.LIZLLL(StringBuilderCache.release(sb));
    }

    public final void LJI() {
        RecLargeCardUserExtra recLargeCardUserExtra;
        List<Aweme> awemeList;
        GradientDrawable gradientDrawableLIZJ = C19453810x3.LIZJ(C269060AZp.LIZ(getMUser()));
        if (gradientDrawableLIZJ == null) {
            setBgDrawable(getMDefaultBgDrawable());
        } else {
            setBgDrawable(gradientDrawableLIZJ);
            setMHasBindPalletBg(true);
            User mUser = getMUser();
            if (mUser != null && (recLargeCardUserExtra = mUser.getRecLargeCardUserExtra()) != null) {
                recLargeCardUserExtra.setCardBackground("head");
            }
        }
        InterfaceC19364910ii mCardView = getMCardView();
        User mUser2 = getMUser();
        User mUser3 = getMUser();
        if (mUser3 != null) {
            awemeList = mUser3.getAwemeList();
        } else {
            awemeList = null;
        }
        mCardView.LIZLLL(new C19360210hx(mUser2, awemeList, getMAweme()));
    }

    public final void LJIIIZ() {
        String uid;
        String uid2;
        getMCardView().LJ();
        C19337910eM c19337910eM = C19337910eM.LIZ;
        User mUser = getMUser();
        if (mUser != null) {
            uid = mUser.getUid();
        } else {
            uid = null;
        }
        C19337910eM.LJII(uid);
        C785000Uk3 mFeedSwipeGuideManager = getMFeedSwipeGuideManager();
        String awemeUniqueKey = getAwemeUniqueKey();
        mFeedSwipeGuideManager.getClass();
        if (awemeUniqueKey != null && !StringsKt__StringsKt.isBlank(awemeUniqueKey)) {
            mFeedSwipeGuideManager.LIZ.add(awemeUniqueKey);
        }
        String strLIZJ = C19337710eK.LIZJ(getMAweme());
        User mUser2 = getMUser();
        if (mUser2 != null) {
            uid2 = mUser2.getUid();
        } else {
            uid2 = null;
        }
        EventBusWrapper.post(new C19337610eJ(strLIZJ, uid2, null));
    }

    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView
    public final void LJFF(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C192315105m.LIZLLL(msg);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0023  */
    @Override // X.InterfaceC1675930tbY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W0(int r4) {
        /*
            r3 = this;
            r0 = -1
            if (r4 == r0) goto L29
            r0 = 1
            if (r4 == r0) goto L29
            r0 = 2
            if (r4 == r0) goto L26
            r0 = 3
            if (r4 == r0) goto L23
            r0 = 4
            if (r4 == r0) goto L20
            r0 = 5
            if (r4 == r0) goto L23
            java.lang.String r2 = ""
        L14:
            X.10if r1 = X.C19364610if.LIZ
            X.10il r0 = r3.o
            com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams r0 = r0.getMobParams()
            r1.LIZIZ(r2, r0)
            return
        L20:
            java.lang.String r2 = "change_bottom_tab"
            goto L14
        L23:
            java.lang.String r2 = "change_upper_tab"
            goto L14
        L26:
            java.lang.String r2 = "enter_others_homepage"
            goto L14
        L29:
            java.lang.String r2 = "turn_background"
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bigcard.pagerview.FeedRecommendSingleUserPagerView.W0(int):void");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onRecUserBigCardImpression(C19337610eJ event) {
        String str;
        String uid;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(event.LIZ, C19337710eK.LIZJ(getMAweme())) && (str = event.LIZIZ) != null && !StringsKt__StringsKt.isBlank(str)) {
            String str2 = event.LIZIZ;
            User mUser = getMUser();
            if (mUser != null) {
                uid = mUser.getUid();
            } else {
                uid = null;
            }
            if (Intrinsics.areEqual(str2, uid)) {
                LJIIJ(false);
            }
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.big.pag9.FeedRecommendSingleUserPagerView", "com_ss_android_ugc_aweme_bigcard_pagerview_FeedRecommendSingleUserPagerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1675930tbY
    public final void Z0(Boolean bool) {
        String str;
        String aid;
        String uid;
        getGoldFamiliarFollowService().LIZIZ();
        this.q = false;
        if (bool != null) {
            bool.booleanValue();
            C19364610if c19364610if = C19364610if.LIZ;
            if (bool.booleanValue()) {
                str = "slide_up";
            } else {
                str = "slide_down";
            }
            c19364610if.LIZIZ(str, this.o.getMobParams());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onViewHolderUnselected: aid=");
            Aweme mAweme = getMAweme();
            String nickname = null;
            if (mAweme != null) {
                aid = mAweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            sb.append(", uid=");
            User mUser = getMUser();
            if (mUser != null) {
                uid = mUser.getUid();
            } else {
                uid = null;
            }
            sb.append(uid);
            sb.append(", nickname=");
            User mUser2 = getMUser();
            if (mUser2 != null) {
                nickname = mUser2.getNickname();
            }
            sb.append(nickname);
            C192315105m.LIZLLL(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView, X.InterfaceC1675930tbY
    public final void onViewHolderSelected(int i) {
        String aid;
        String uid;
        super.onViewHolderSelected(i);
        getGoldFamiliarFollowService().LIZIZ();
        this.q = true;
        this.o.onViewHolderSelected(i);
        C19364610if.LIZJ(getMEventType());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewHolderSelected: aid=");
        Aweme mAweme = getMAweme();
        String nickname = null;
        if (mAweme != null) {
            aid = mAweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", uid=");
        User mUser = getMUser();
        if (mUser != null) {
            uid = mUser.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        sb.append(", nickname=");
        User mUser2 = getMUser();
        if (mUser2 != null) {
            nickname = mUser2.getNickname();
        }
        sb.append(nickname);
        C192315105m.LIZLLL(StringBuilderCache.release(sb));
        LJIIIZ();
        this.s.invoke();
        this.s = AFLambdaS336S0000000_38.get$arr$(93);
    }

    public final void LJIIIIZZ(String str) {
        FragmentManager supportFragmentManager;
        Integer numValueOf;
        int length;
        String desc;
        List<ImageUrlStruct> list;
        FragmentActivity fragmentActivity;
        requestDisallowInterceptTouchEvent(true);
        C559490LqC.LIZIZ(30L);
        C1093200eRf c1093200eRf = RecommendUserOptionDialog.Companion;
        Context context = getContext();
        String uid = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        } else {
            supportFragmentManager = null;
        }
        Function0<Unit> function0 = this.w;
        Function1<Boolean, Unit> function1 = this.n;
        Function1<String, Unit> function12 = this.v;
        Function0<Unit> function02 = this.x;
        User mUser = getMUser();
        c1093200eRf.getClass();
        C1093200eRf.LIZ(supportFragmentManager, function0, function1, function12, function02, mUser);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme mAweme = getMAweme();
        if (mAweme != null && (list = mAweme.images) != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("pic_cnt", numValueOf);
        Aweme mAweme2 = getMAweme();
        if (mAweme2 != null && (desc = mAweme2.getDesc()) != null) {
            length = desc.length();
        } else {
            length = 0;
        }
        eventMapBuilderNewBuilder.appendParam("text_length", length);
        eventMapBuilderNewBuilder.appendParam("enter_from", getMEventType());
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        User mUser2 = getMUser();
        if (mUser2 != null) {
            uid = mUser2.getUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_trans_layer", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bigcard.pagerview.FeedRecommendSingleUserPagerView", "com.ss.android.ugc.aweme.bigcard.pagerview.FeedRecommendSingleUserPagerView", "onLongPress", "(Ljava/lang/String;)V", "0");
    }

    public final void LJIIJ(boolean z) {
        Aweme mAweme;
        String uid;
        String nickname;
        int i;
        FragmentActivity fragmentActivity;
        InterfaceC2137908Ja interfaceC2137908Ja;
        if (getMCardView().getInterceptorSwapListenerInvoke() || (mAweme = getMAweme()) == null) {
            return;
        }
        if (z) {
            C19364610if c19364610if = C19364610if.LIZ;
            C19364610if.LIZLLL = true;
            c19364610if.LIZIZ("delete", this.o.getMobParams());
            EventBusWrapper.post(new C19377810kn(0, mAweme.getAid(), "", getMEventType(), C19337710eK.LIZJ(mAweme)));
            return;
        }
        User userLIZ = this.o.LIZ(true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind: getNextUser, nextUser=");
        sb.append(userLIZ);
        sb.append(", uid=");
        List<Aweme> awemeList = null;
        if (userLIZ != null) {
            uid = userLIZ.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        sb.append("}, nickname=");
        if (userLIZ != null) {
            nickname = userLIZ.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        C192315105m.LIZLLL(StringBuilderCache.release(sb));
        if (userLIZ != null) {
            Aweme awemeM838clone = mAweme.m838clone();
            awemeM838clone.setAid(C19337710eK.LIZ(userLIZ.getUid()));
            awemeM838clone.setAuthor(userLIZ);
            setMAweme(awemeM838clone);
            this.o = FamiliarMateScene.LIZ;
            if (this.u.getWidth() > 0 && this.u.getHeight() > 0) {
                FrameLayout mContainer = this.u;
                Intrinsics.checkNotNullExpressionValue(mContainer, "mContainer");
                Bitmap bitmapFromView = ViewExtensionFunctionsKt.getBitmapFromView(mContainer);
                View view = this.f8703t;
                view.setBackground(new BitmapDrawable(view.getResources(), bitmapFromView));
                view.setVisibility(0);
                LJI();
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f8703t, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat.setDuration(150L);
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.10ij
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        View view2 = this.a.f8703t;
                        if (view2 != null) {
                            view2.setVisibility(8);
                        }
                        this.a.LJIIIZ();
                    }
                });
                objectAnimatorOfFloat.start();
            } else {
                InterfaceC19364910ii mCardView = getMCardView();
                User mUser = getMUser();
                User mUser2 = getMUser();
                if (mUser2 != null) {
                    awemeList = mUser2.getAwemeList();
                }
                mCardView.LIZIZ(new C19360210hx(mUser, awemeList, getMAweme()), new ALambdaS869S0100000_38(this, 96));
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
            i = R.string.__res_0x7f1175a2;
        } else {
            i = R.string.__res_0x7f1175a3;
        }
        EventBusWrapper.post(new C19377810kn(0, mAweme.getAid(), getMContext().getString(i), getMEventType(), C19337710eK.LIZJ(mAweme)));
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
        if (aweme == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n            FeedRecommendSingleUserPagerView.bind(): this=");
        sb.append(hashCode());
        sb.append("\n            eventType = ");
        sb.append(getMEventType());
        sb.append("\n            \n            aweme.aid=");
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
        sb.append("\n            \n            mAweme.aid=");
        Aweme mAweme = getMAweme();
        if (mAweme != null) {
            aid = mAweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(",\n            mAweme.author.uid=");
        User mUser = getMUser();
        if (mUser != null) {
            uid2 = mUser.getUid();
        } else {
            uid2 = null;
        }
        sb.append(uid2);
        sb.append(",\n            mAweme.author.nickname=");
        User mUser2 = getMUser();
        if (mUser2 != null) {
            nickname2 = mUser2.getNickname();
        } else {
            nickname2 = null;
        }
        sb.append(nickname2);
        sb.append("\n        ");
        C192315105m.LIZLLL(StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)));
        EventBusWrapper.register(this);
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
        this.o = FamiliarMateScene.LIZ;
        if (aweme.getAuthor() != null) {
            LIZLLL();
            LJI();
            return;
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
            aweme.setAid(C19337710eK.LIZ(userLIZ.getUid()));
            aweme.setAuthor(userLIZ);
            LIZLLL();
            LJI();
            this.s = AFLambdaS336S0000000_38.get$arr$(89);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("FeedRecommendSingleUserPagerView.bind: user=");
        sb3.append(userLIZ);
        sb3.append(", filter=");
        sb3.append(AnonymousClass1164.LIZIZ.LJIIIIZZ().getEnable());
        EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb3));
    }

    public final void LJII(int i, User user) {
        if (user == null) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(getMContext())) {
            DmtToast.makeNegativeToast(getMContext(), R.string.network_unavailable).show();
            return;
        }
        if (C19325210cJ.LIZ(null, this.o.getMobParams())) {
            RecommendUserHelper.LJII(user, this.o.getMobParams(), i);
        }
        if (user.getFollowStatus() == 0) {
            C19363210iR c19363210iR = C19363210iR.LIZIZ;
            String uid = user.getUid();
            if (uid == null) {
                uid = "";
            }
            c19363210iR.LIZJ(new C19345410fZ(uid, user.getSecUid(), (String) null, (String) null, 28));
        }
        C556160Lkp.LIZ.LJIJJLI(user);
        DmtToast.makeNeutralToast(getMContext(), R.string.__res_0x7f110e20).show();
        C19364610if c19364610if = C19364610if.LIZ;
        C19364610if.LIZLLL = true;
        c19364610if.LIZIZ("dislike", this.o.getMobParams());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedRecommendSingleUserPagerView(Context context, String eventType, boolean z) {
        super(context, eventType);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2caf, this);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.container);
        RecommendUserLargeCardView recommendUserLargeCardView = new RecommendUserLargeCardView(context, this, z);
        recommendUserLargeCardView.setId(R.id.vwx);
        SceneContextHookUtil.setViewInvokePoint(recommendUserLargeCardView, "com.ss.android.ugc.aweme.bigcard.pagerview.FeedRecommendSingleUserPagerView.<init>()");
        viewGroup.addView(recommendUserLargeCardView, new FrameLayout.LayoutParams(-1, -1));
        this.f8702m = (InterfaceC19364910ii) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vwx);
        ALambdaS922S0100000_38 aLambdaS922S0100000_38 = new ALambdaS922S0100000_38(this, 114);
        this.n = aLambdaS922S0100000_38;
        this.o = new C19337510eI();
        this.r = "FeedRecommendSingleUserPagerView";
        this.s = AFLambdaS336S0000000_38.get$arr$(92);
        this.f8703t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p5w);
        this.u = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.container);
        ALambdaS922S0100000_38 aLambdaS922S0100000_382 = new ALambdaS922S0100000_38(this, 113);
        this.v = aLambdaS922S0100000_382;
        this.w = new ALambdaS869S0100000_38(this, 98);
        this.x = new ALambdaS869S0100000_38(this, 97);
        this.y = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(90));
        this.z = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(context, 34));
        super.LJ();
        InterfaceC19364910ii mCardView = getMCardView();
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        Object context3 = getContext();
        Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        mCardView.LJI((FragmentActivity) context2, aLambdaS922S0100000_38, (LifecycleOwner) context3, AFLambdaS336S0000000_38.get$arr$(91), new FeedRecommendSingleUserPagerView$initPagerView$2(this), aLambdaS922S0100000_382);
        ((LongPressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p23)).setListener(new InterfaceC1312030k8c() { // from class: X.10in
            @Override // X.InterfaceC1312030k8c
            public final void LIZ(float f, float f2) {
                this.LIZ.LJIIIIZZ("click_follow_card");
            }
        });
    }
}
