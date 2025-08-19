package com.ss.android.ugc.aweme.im.sdk.feed.greet;

import X.C0QNA;
import X.C0XNL;
import X.C1093210eRg;
import X.C1675190taM;
import X.C1675600tb1;
import X.C1676000tbf;
import X.C1682500tm9;
import X.C2247271Cqo;
import X.C2247371Cqy;
import X.C2247541CrF;
import X.C396430FZm;
import X.C406300Fph;
import X.C559490LqC;
import X.C785000Uk3;
import X.C786402vT;
import X.InterfaceC1312030k8c;
import X.InterfaceC2247311Cqs;
import X.InterfaceC2247491CrA;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.FeedSwipeGuideView;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.IMGreetOptionDialog;
import com.ss.android.ugc.aweme.im.sdk.feed.greet.AbsFeedCardPagerView;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ImUserActiveServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS222S1100000_48;
import kotlin.jvm.internal.ALambdaS970S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public final class FeedIMGreetCardSingleUserPagerView extends AbsFeedCardPagerView {
    public static final Set<String> v = new LinkedHashSet();

    /* renamed from: m, reason: collision with root package name */
    public boolean f10687m;
    public final Function2<Integer, String, Unit> n;
    public final InterfaceC2247491CrA o;
    public IUserActiveViewModel p;
    public boolean q;
    public final C1676000tbf r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC2247311Cqs f10688t;
    public final String u;

    @Override // X.InterfaceC1675940tbZ
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC1675940tbZ
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.feed.greet.AbsFeedCardPagerView, X.InterfaceC1675940tbZ
    public int getViewHolderType() {
        return 40;
    }

    public final InterfaceC2247311Cqs getAction() {
        return this.f10688t;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.feed.greet.AbsFeedCardPagerView
    public InterfaceC2247491CrA getMCardView() {
        return this.o;
    }

    public final IUserActiveViewModel getMStatusViewModel() {
        return this.p;
    }

    public final Function2<Integer, String, Unit> getReduceIMGreetCardListener() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.feed.greet.AbsFeedCardPagerView, android.view.View, X.InterfaceC1675940tbZ
    public String getTag() {
        return this.u;
    }

    private final User getMUser() {
        Aweme mAweme = getMAweme();
        if (mAweme != null) {
            return mAweme.getAuthor();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.feed.greet.AbsFeedCardPagerView
    public String getDefaultBgUrl() {
        return RelationService.INSTANCE.abService().LJIL();
    }

    private final boolean getMIsOnLine() {
        String secUid;
        Boolean first;
        User mUser = getMUser();
        if (mUser != null && (secUid = mUser.getSecUid()) != null && (first = UserActiveStatusManager.LJIILJJIL(secUid).getFirst()) != null) {
            return first.booleanValue();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.feed.greet.AbsFeedCardPagerView, X.InterfaceC1675940tbZ
    public int getAwemeType() {
        if (Intrinsics.areEqual(getEventType(), "homepage_hot")) {
            return 145;
        }
        return ReportExperiment.REPORT_RANDOM_MAX;
    }

    public final void LJII() {
        InterfaceC2247491CrA mCardView;
        IUserActiveViewModel iUserActiveViewModel;
        User mUser = getMUser();
        if (mUser != null && (iUserActiveViewModel = this.p) != null) {
            iUserActiveViewModel.l80(CollectionsKt__CollectionsKt.mutableListOf(mUser), UserActiveFetchScene.FEED_FAMILIAR_PULL, 0);
        }
        LJFF();
        setBgDrawable(getMDefaultBgDrawable());
        User mUser2 = getMUser();
        if (mUser2 != null && (mCardView = getMCardView()) != null) {
            mCardView.LJI(getMAweme(), mUser2);
        }
    }

    @Override // X.InterfaceC1675940tbZ
    public final void X0() {
        if (!this.s) {
            this.s = true;
            getMCardView().setMPageResumed(true);
            C1676000tbf c1676000tbf = this.r;
            if (!c1676000tbf.LIZIZ) {
                c1676000tbf.LIZIZ = true;
                c1676000tbf.LIZLLL = System.currentTimeMillis();
            }
        }
        IUserActiveViewModel iUserActiveViewModel = this.p;
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.LLILZIL(true);
        }
    }

    @Override // X.InterfaceC1675940tbZ
    public final void Y0() {
        this.s = false;
        getMCardView().setMPageResumed(false);
        C1676000tbf c1676000tbf = this.r;
        if (c1676000tbf.LIZIZ) {
            c1676000tbf.LIZIZ = false;
            c1676000tbf.LIZJ += System.currentTimeMillis() - c1676000tbf.LIZLLL;
        }
        IUserActiveViewModel iUserActiveViewModel = this.p;
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.LLILZIL(false);
        }
    }

    public final void LJIIJJI() {
        String uid;
        String str;
        FragmentActivity fragmentActivity;
        requestDisallowInterceptTouchEvent(true);
        C559490LqC.LIZIZ(30L);
        C1093210eRg c1093210eRg = IMGreetOptionDialog.Companion;
        Context context = getContext();
        FragmentManager supportFragmentManager = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        }
        Function2<Integer, String, Unit> function2 = this.n;
        User mUser = getMUser();
        c1093210eRg.getClass();
        C1093210eRg.LIZ(supportFragmentManager, function2, mUser);
        User mUser2 = getMUser();
        if (mUser2 != null && (uid = mUser2.getUid()) != null) {
            C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
            String mEventType = getMEventType();
            if (getMIsOnLine()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            C2247371Cqy.LJIJI(mEventType, uid, "long_press", str);
        }
    }

    public final void LJIIIZ() {
        String aid;
        String aid2;
        String uid;
        String uid2;
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("??ylq 打招呼单人卡片 取消btn被点击 aid =  ");
        Aweme mAweme = getMAweme();
        String aid3 = null;
        if (mAweme != null) {
            aid = mAweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C1682500tm9.LIZIZ(StringBuilderCache.release(sb));
        this.f10687m = true;
        C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
        String mEventType = getMEventType();
        Aweme mAweme2 = getMAweme();
        if (mAweme2 != null) {
            aid2 = mAweme2.getAid();
        } else {
            aid2 = null;
        }
        User mUser = getMUser();
        if (mUser != null) {
            uid = mUser.getUid();
        } else {
            uid = null;
        }
        C2247371Cqy.LIZ.LJIL(1, mEventType, aid2, uid, "0", true);
        Aweme mAweme3 = getMAweme();
        if (mAweme3 != null) {
            aid3 = mAweme3.getAid();
        }
        EventBusWrapper.post(new C406300Fph(aid3, getMEventType(), true));
        LJIIIIZZ("close");
        User mUser2 = getMUser();
        if (mUser2 != null && (uid2 = mUser2.getUid()) != null) {
            String mEventType2 = getMEventType();
            if (getMIsOnLine()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            C2247371Cqy.LJIJI(mEventType2, uid2, "close", str);
        }
    }

    public final void LJIIL() {
        String aid;
        String aid2;
        String uid;
        String uid2;
        String str;
        this.f10687m = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("??ylq 朋友主页卡片 下次再说btn被点击 aid =  ");
        Aweme mAweme = getMAweme();
        String aid3 = null;
        if (mAweme != null) {
            aid = mAweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C1682500tm9.LIZ(StringBuilderCache.release(sb));
        C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
        String mEventType = getMEventType();
        Aweme mAweme2 = getMAweme();
        if (mAweme2 != null) {
            aid2 = mAweme2.getAid();
        } else {
            aid2 = null;
        }
        User mUser = getMUser();
        if (mUser != null) {
            uid = mUser.getUid();
        } else {
            uid = null;
        }
        C2247371Cqy.LIZ.LJIL(4, mEventType, aid2, uid, "0", true);
        Aweme mAweme3 = getMAweme();
        if (mAweme3 != null) {
            aid3 = mAweme3.getAid();
        }
        EventBusWrapper.post(new C406300Fph(aid3, getMEventType(), false));
        LJIIIIZZ("dislike");
        User mUser2 = getMUser();
        if (mUser2 != null && (uid2 = mUser2.getUid()) != null) {
            String mEventType2 = getMEventType();
            if (getMIsOnLine()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            C2247371Cqy.LJIJI(mEventType2, uid2, "click_later", str);
        }
    }

    public final void setMStatusViewModel(IUserActiveViewModel iUserActiveViewModel) {
        this.p = iUserActiveViewModel;
    }

    public final void setAction(InterfaceC2247311Cqs interfaceC2247311Cqs) {
        Intrinsics.checkNotNullParameter(interfaceC2247311Cqs, "<set-?>");
        this.f10688t = interfaceC2247311Cqs;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.feed.greet.AbsFeedCardPagerView
    public final void LJI(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1682500tm9.LIZ(msg);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.feed.greet.AbsFeedCardPagerView, X.InterfaceC1675940tbZ
    public final void bind(Aweme aweme) {
        User user;
        if (aweme == null) {
            return;
        }
        this.h = aweme;
        if (aweme.getAuthor() != null) {
            LJII();
            return;
        }
        C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
        List<User> listLIZIZ = C2247371Cqy.LJFF().LIZIZ(0, getMEventType());
        if (listLIZIZ == null || (user = (User) CollectionsKt___CollectionsKt.first((List) listLIZIZ)) == null) {
            return;
        }
        aweme.setAid(C2247271Cqo.LIZ(user.getUid()));
        aweme.setAuthor(user);
        LJII();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.feed.greet.AbsFeedCardPagerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.f.gre.FeedIMGreetCardSingleUserPagerView", "com_ss_android_ugc_aweme_im_sdk_feed_greet_FeedIMGreetCardSingleUserPagerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIIIZZ(String str) {
        Fragment fragment;
        String aid;
        String str2;
        String str3;
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedEventCardInfo feedEventCardInfo2;
        FeedCardTemplateInfo feedCardTemplateInfo2;
        FeedEventCardInfo feedEventCardInfo3;
        C0QNA cardContext = getCardContext();
        if (cardContext != null && (fragment = cardContext.LIZ) != null && Intrinsics.areEqual(getMEventType(), "homepage_hot") && C786402vT.LIZ()) {
            C1675190taM.LJIIJJI(getMAweme(), getMEventType(), str);
            AlienCardTemplateManager alienCardTemplateManager = AlienCardTemplateManager.LIZ;
            String mEventType = getMEventType();
            Aweme mAweme = getMAweme();
            String str4 = null;
            if (mAweme != null) {
                aid = mAweme.getAid();
            } else {
                aid = null;
            }
            Aweme mAweme2 = getMAweme();
            if (mAweme2 != null && (feedEventCardInfo3 = mAweme2.feedEventCardInfo) != null) {
                str2 = feedEventCardInfo3.businessId;
            } else {
                str2 = null;
            }
            Aweme mAweme3 = getMAweme();
            if (mAweme3 != null && (feedEventCardInfo2 = mAweme3.feedEventCardInfo) != null && (feedCardTemplateInfo2 = feedEventCardInfo2.feedCardTemplate) != null) {
                str3 = feedCardTemplateInfo2.transInfo;
            } else {
                str3 = null;
            }
            Set<String> set = C1675600tb1.LIZ;
            String strLIZIZ = C1675600tb1.LIZIZ(getMAweme());
            Aweme mAweme4 = getMAweme();
            if (mAweme4 != null && (feedEventCardInfo = mAweme4.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null) {
                str4 = feedCardTemplateInfo.containerType;
            }
            alienCardTemplateManager.getClass();
            AlienCardTemplateViewModel alienCardTemplateViewModelLJIIL = AlienCardTemplateManager.LJIIL(fragment);
            if (alienCardTemplateViewModelLJIIL != null) {
                alienCardTemplateViewModelLJIIL.Yk1(mEventType, aid, str2, str3, strLIZIZ, str4);
            }
        }
    }

    @Override // X.InterfaceC1675940tbZ
    public final void Z0(Boolean bool) {
        String aid;
        boolean z;
        String str;
        User mUser;
        String uid;
        User author;
        C1676000tbf c1676000tbf = this.r;
        if (c1676000tbf.LIZIZ) {
            c1676000tbf.LIZIZ = false;
            c1676000tbf.LIZJ += System.currentTimeMillis() - c1676000tbf.LIZLLL;
            if (!c1676000tbf.LIZ) {
                c1676000tbf.LIZ = true;
            }
        }
        C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
        String mEventType = getMEventType();
        Aweme mAweme = getMAweme();
        String uid2 = null;
        if (mAweme != null) {
            aid = mAweme.getAid();
        } else {
            aid = null;
        }
        Aweme mAweme2 = getMAweme();
        if (mAweme2 != null && (author = mAweme2.getAuthor()) != null) {
            uid2 = author.getUid();
        }
        if (this.r.LIZ() && !this.q) {
            z = true;
        } else {
            z = false;
        }
        boolean mIsOnLine = getMIsOnLine();
        String str2 = ProfileManager.VERSION;
        if (!mIsOnLine) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        c2247371Cqy.LJIL(3, mEventType, aid, uid2, str, z);
        IUserActiveViewModel iUserActiveViewModel = this.p;
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.LLILZIL(false);
        }
        if (bool != null) {
            bool.booleanValue();
            getMCardView().LIZJ();
            if (!this.f10687m && (mUser = getMUser()) != null && (uid = mUser.getUid()) != null) {
                Set<String> set = v;
                if (!set.contains(uid)) {
                    String mEventType2 = getMEventType();
                    if (!getMIsOnLine()) {
                        str2 = "0";
                    }
                    C2247371Cqy.LJIJI(mEventType2, uid, "slide_up", str2);
                }
                set.add(uid);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.feed.greet.AbsFeedCardPagerView, X.InterfaceC1675940tbZ
    public final void onViewHolderSelected(int i) {
        String str;
        String aid;
        HashMap<String, String> mobParams;
        super.onViewHolderSelected(i);
        Aweme mAweme = getMAweme();
        if (mAweme != null && (mobParams = mAweme.getMobParams()) != null) {
            str = mobParams.get("im_greet_single_card_unique_key");
        } else {
            str = null;
        }
        String mEventType = getMEventType();
        if (Intrinsics.areEqual(mEventType, "homepage_familiar")) {
            C2247371Cqy.LIZ.LJJIIJ(str, new ALambdaS222S1100000_48(this, str, 5));
        } else if (Intrinsics.areEqual(mEventType, "homepage_hot")) {
            C2247371Cqy.LIZ.LJJIIJZLJL(str, new ALambdaS222S1100000_48(this, str, 6));
        }
        getMCardView().onViewHolderSelected(i);
        this.q = false;
        C785000Uk3 mFeedSwipeGuideManager = getMFeedSwipeGuideManager();
        String awemeUniqueKey = getAwemeUniqueKey();
        mFeedSwipeGuideManager.getClass();
        if (awemeUniqueKey != null && !StringsKt__StringsKt.isBlank(awemeUniqueKey)) {
            mFeedSwipeGuideManager.LIZ.add(awemeUniqueKey);
        }
        C1682500tm9.LIZIZ("??ylq IMGreet onViewHolderSelected ");
        C1676000tbf c1676000tbf = this.r;
        if (!c1676000tbf.LIZIZ) {
            c1676000tbf.LIZIZ = true;
            c1676000tbf.LIZJ = 0L;
            c1676000tbf.LIZLLL = System.currentTimeMillis();
        }
        Aweme mAweme2 = getMAweme();
        if (mAweme2 != null && (aid = mAweme2.getAid()) != null) {
            C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
            C2247371Cqy.LJJIII(aid);
        }
        IUserActiveViewModel iUserActiveViewModel = this.p;
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.LLILZIL(true);
        }
    }

    public final void LJIIJ(int i, String str) {
        String aid;
        String uid;
        String aid2;
        String str2;
        this.f10687m = true;
        C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
        String mEventType = getMEventType();
        Aweme mAweme = getMAweme();
        String aid3 = null;
        if (mAweme != null) {
            aid = mAweme.getAid();
        } else {
            aid = null;
        }
        User mUser = getMUser();
        if (mUser != null) {
            uid = mUser.getUid();
        } else {
            uid = null;
        }
        C2247371Cqy.LIZ.LJIL(i, mEventType, aid, uid, "0", true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("??ylq 长按删除 该 Aweme aid = ");
        Aweme mAweme2 = getMAweme();
        if (mAweme2 != null) {
            aid2 = mAweme2.getAid();
        } else {
            aid2 = null;
        }
        sb.append(aid2);
        C1682500tm9.LIZIZ(StringBuilderCache.release(sb));
        Aweme mAweme3 = getMAweme();
        if (mAweme3 != null) {
            aid3 = mAweme3.getAid();
        }
        EventBusWrapper.post(new C406300Fph(aid3, "", true));
        if (str != null) {
            String mEventType2 = getMEventType();
            if (getMIsOnLine()) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            C2247371Cqy.LJIJI(mEventType2, str, "dislike", str2);
        }
        if (i == 2) {
            LJIIIIZZ("long_press_dislike");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedIMGreetCardSingleUserPagerView(Context context, String eventType) {
        super(context, eventType);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1872, this);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.container);
        IMGreetCardView iMGreetCardView = new IMGreetCardView(context, this);
        iMGreetCardView.setId(R.id.k8l);
        SceneContextHookUtil.setViewInvokePoint(iMGreetCardView, "com.ss.android.ugc.aweme.im.sdk.feed.greet.FeedIMGreetCardSingleUserPagerView.<init>()");
        viewGroup.addView(iMGreetCardView, new FrameLayout.LayoutParams(-1, -1));
        this.n = new ALambdaS970S0100000_33(this, 39);
        this.o = (InterfaceC2247491CrA) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k8l);
        Lazy<ImUserActiveServiceImpl> lazy = ImUserActiveServiceImpl.LIZ;
        ImUserActiveServiceImpl imUserActiveServiceImplLIZ = C396430FZm.LIZ();
        UserActiveFetchScene userActiveFetchScene = UserActiveFetchScene.FEED_FAMILIAR_PULL;
        imUserActiveServiceImplLIZ.getClass();
        this.p = ImUserActiveServiceImpl.LJIILIIL(context, userActiveFetchScene, true, true);
        this.r = new C1676000tbf(getMEventType());
        this.f10688t = new InterfaceC2247311Cqs() { // from class: X.1CrB
            @Override // X.InterfaceC2247311Cqs
            public final void LIZ() {
                this.LIZ.q = true;
            }

            @Override // X.InterfaceC2247311Cqs
            public final void LIZJ() {
                this.LIZ.LJIIIZ();
            }

            @Override // X.InterfaceC2247311Cqs
            public final void LIZLLL() {
                this.LIZ.LJIIL();
            }

            @Override // X.InterfaceC2247311Cqs
            public final void LIZIZ(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.LIZ.LJIIJJI();
            }
        };
        this.u = "FeedIMGreetCardSingleUserPagerView";
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.apg);
        this.c = (FeedSwipeGuideView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zlw);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j7__res_0x7f0a452e);
        C1682500tm9.LIZ("initBackground");
        LightenImageRequestBuilder lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_load(getDefaultBgUrl());
        lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.loadBitmap(new C2247541CrF() { // from class: X.1Cr7
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                C1275970jCS.LIZ(bitmap);
                AbsFeedCardPagerView absFeedCardPagerView = this;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initBackground: onCompleted, bitmap=");
                sb.append(bitmap);
                absFeedCardPagerView.LJI(StringBuilderCache.release(sb));
                if (bitmap == null) {
                    return;
                }
                this.setMDefaultBgDrawable(new BitmapDrawable(this.getResources(), bitmap));
                if (!this.getMHasBindPalletBg()) {
                    AbsFeedCardPagerView absFeedCardPagerView2 = this;
                    absFeedCardPagerView2.setBgDrawable(absFeedCardPagerView2.getMDefaultBgDrawable());
                }
            }
        });
        View view = this.f;
        if (view != null) {
            view.getLayoutParams().height = (int) (this.g.LIZ * 0.35d);
            view.requestLayout();
        }
        LJ();
        InterfaceC2247491CrA mCardView = getMCardView();
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        String mEventType = getMEventType();
        Object context3 = getContext();
        Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        mCardView.LIZIZ((FragmentActivity) context2, mEventType, (LifecycleOwner) context3, this.f10688t);
        ((LongPressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p23)).setListener(new InterfaceC1312030k8c() { // from class: X.1CrE
            @Override // X.InterfaceC1312030k8c
            public final void LIZ(float f, float f2) {
                this.LIZ.LJIIJJI();
            }
        });
    }
}
