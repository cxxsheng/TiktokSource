package com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view;

import X.C057X;
import X.C083V;
import X.C0XNL;
import X.C1093210eRg;
import X.C1682500tm9;
import X.C2247201Cqh;
import X.C2247271Cqo;
import X.C2247371Cqy;
import X.C2247541CrF;
import X.C559490LqC;
import X.InterfaceC1312030k8c;
import X.InterfaceC1659530tB6;
import X.InterfaceC2247331Cqu;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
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
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.AbsFeedIMGreetPagerView;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import defpackage.v2;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class FeedIMGreetSingleCardPagerView extends AbsFeedIMGreetPagerView {
    public static final Set<String> w = new LinkedHashSet();
    public boolean q;
    public final InterfaceC2247331Cqu r;
    public final View s;

    /* renamed from: t, reason: collision with root package name */
    public final FrameLayout f10685t;
    public final View u;
    public InterfaceC1659530tB6 v;

    @Override // com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.AbsFeedIMGreetPagerView
    public int getInflateLayoutId() {
        return R.layout.__res_0x7f0d1be8;
    }

    public final InterfaceC2247331Cqu getMCardViewRoot() {
        return this.r;
    }

    private final User getMUser() {
        Aweme mAweme = getMAweme();
        if (mAweme != null) {
            return mAweme.getAuthor();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.AbsFeedIMGreetPagerView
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

    @Override // com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.AbsFeedIMGreetPagerView, X.InterfaceC1676010tbg
    public final void LIZJ() {
        User mUser;
        String uid;
        String str;
        super.LIZJ();
        this.r.LIZJ();
        if (!this.q && (mUser = getMUser()) != null && (uid = mUser.getUid()) != null) {
            Set<String> set = w;
            if (!set.contains(uid)) {
                C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
                String mEventType = getMEventType();
                if (getMIsOnLine()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                C2247371Cqy.LJIJI(mEventType, uid, "slide_up", str);
            }
            set.add(uid);
        }
    }

    public final void LJIIIZ() {
        IUserActiveViewModel mStatusViewModel;
        IMLog iMLog = IMLog.LIZ;
        User mUser = getMUser();
        if (mUser != null && (mStatusViewModel = getMStatusViewModel()) != null) {
            mStatusViewModel.l80(CollectionsKt__CollectionsKt.mutableListOf(mUser), UserActiveFetchScene.FEED_FAMILIAR_PULL, 0);
        }
        LJFF();
        setBgDrawable(getMDefaultBgDrawable());
        User mUser2 = getMUser();
        if (mUser2 != null) {
            this.r.LIZIZ(mUser2);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.AbsFeedIMGreetPagerView
    public final void LJII() {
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
        Function2<Integer, String, Unit> reduceIMGreetCardListener = getReduceIMGreetCardListener();
        User mUser = getMUser();
        c1093210eRg.getClass();
        C1093210eRg.LIZ(supportFragmentManager, reduceIMGreetCardListener, mUser);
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

    @Override // com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.AbsFeedIMGreetPagerView, X.InterfaceC1676010tbg
    public final void onViewHolderSelected(int i) {
        super.onViewHolderSelected(i);
        this.r.onViewHolderSelected(i);
        IMLog iMLog = IMLog.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.AbsFeedIMGreetPagerView, X.InterfaceC1676010tbg
    public final void LIZ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.LIZ(newConfig);
        View view = this.u;
        view.getLayoutParams().height = (int) (getMPagerViewUIParam().LIZ * 0.35d);
        view.requestLayout();
        LJ();
        this.r.LIZ(newConfig);
    }

    public void LJIIIIZZ(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C2247201Cqh c2247201Cqh = new C2247201Cqh(context);
        c2247201Cqh.setId(R.id.k8l);
        SceneContextHookUtil.setViewInvokePoint(c2247201Cqh, "com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.FeedIMGreetSingleCardPagerView.addCardView()");
        container.addView(c2247201Cqh, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.AbsFeedIMGreetPagerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.f.fa.gre.v.FeedIMGreetSingleCardPagerView", "com_ss_android_ugc_aweme_im_sdk_feed_familiar_greet_view_FeedIMGreetSingleCardPagerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIJ(int i) {
        String aid;
        IFeedDataContext iFeedDataContextFeedDataContext;
        String aid2;
        String uid;
        String uid2;
        String str;
        IFeedDataContext iFeedDataContextFeedDataContext2;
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
        sb.append(" feedDataContext = ");
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.v;
        if (interfaceC1659530tB6 != null) {
            iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext();
        } else {
            iFeedDataContextFeedDataContext = null;
        }
        sb.append(iFeedDataContextFeedDataContext);
        IMLog.LIZ(StringBuilderCache.release(sb));
        this.q = true;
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
        C2247371Cqy.LIZ.LJIL(i, mEventType, aid2, uid, "0", true);
        InterfaceC1659530tB6 interfaceC1659530tB62 = this.v;
        if (interfaceC1659530tB62 != null && (iFeedDataContextFeedDataContext2 = interfaceC1659530tB62.feedDataContext()) != null) {
            Aweme mAweme3 = getMAweme();
            if (mAweme3 != null) {
                aid3 = mAweme3.getAid();
            }
            iFeedDataContextFeedDataContext2.LJIIJ(aid3, "none");
        }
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

    public final void LJIIJJI(int i) {
        String aid;
        IFeedDataContext iFeedDataContextFeedDataContext;
        String aid2;
        String uid;
        String str;
        FeedViewPagerContext feedViewPagerContext;
        this.q = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("??lyd 朋友主页卡片 下次再说btn被点击 aid =  ");
        Aweme mAweme = getMAweme();
        String uid2 = null;
        if (mAweme != null) {
            aid = mAweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" feedDataContext = ");
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.v;
        if (interfaceC1659530tB6 != null) {
            iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext();
        } else {
            iFeedDataContextFeedDataContext = null;
        }
        sb.append(iFeedDataContextFeedDataContext);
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
            uid2 = mUser.getUid();
        }
        C2247371Cqy.LIZ.LJIL(i, mEventType, aid2, uid2, "0", true);
        InterfaceC1659530tB6 interfaceC1659530tB62 = this.v;
        if (interfaceC1659530tB62 != null && (feedViewPagerContext = interfaceC1659530tB62.feedViewPagerContext()) != null) {
            feedViewPagerContext.moveViewPagerToNext(true);
        }
        User mUser2 = getMUser();
        if (mUser2 != null && (uid = mUser2.getUid()) != null) {
            String mEventType2 = getMEventType();
            if (getMIsOnLine()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            C2247371Cqy.LJIJI(mEventType2, uid, "click_later", str);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeedIMGreetSingleCardPagerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.AbsFeedIMGreetPagerView, X.InterfaceC1676010tbg
    public final void bind(Aweme aweme, int i) {
        User user;
        if (aweme == null) {
            return;
        }
        super.bind(aweme, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("??ylq IMGreet bind  aweme.aid = ");
        sb.append(aweme.getAid());
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (aweme.getAuthor() != null) {
            LJIIIZ();
        } else {
            C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
            List<User> listLIZ = C2247371Cqy.LJFF().LIZ(0);
            if (listLIZ != null && (user = (User) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null) {
                aweme.setAid(C2247271Cqo.LIZ(user.getUid()));
                aweme.setAuthor(user);
                LJIIIZ();
            }
        }
        this.q = false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.AbsFeedIMGreetPagerView
    public final void LJI(int i, String str) {
        String aid;
        String uid;
        String aid2;
        IFeedDataContext iFeedDataContextFeedDataContext;
        Integer numValueOf;
        String str2;
        IFeedDataContext iFeedDataContextFeedDataContext2;
        IFeedDataContext iFeedDataContextFeedDataContext3;
        String aid3;
        this.q = true;
        C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
        String mEventType = getMEventType();
        Aweme mAweme = getMAweme();
        C083V c083vLJIIJ = null;
        String aid4 = null;
        c083vLJIIJ = null;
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
        sb.append("??ylq 长按删除  该 Aweme aid = ");
        Aweme mAweme2 = getMAweme();
        if (mAweme2 != null) {
            aid2 = mAweme2.getAid();
        } else {
            aid2 = null;
        }
        sb.append(aid2);
        sb.append(" feedContext = ");
        sb.append(this.v);
        sb.append(" feedDataContent = ");
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.v;
        if (interfaceC1659530tB6 != null) {
            iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext();
        } else {
            iFeedDataContextFeedDataContext = null;
        }
        sb.append(iFeedDataContextFeedDataContext);
        sb.append(" 当前Awewe的位置 = ");
        InterfaceC1659530tB6 interfaceC1659530tB62 = this.v;
        if (interfaceC1659530tB62 != null && (iFeedDataContextFeedDataContext3 = interfaceC1659530tB62.feedDataContext()) != null) {
            Aweme mAweme3 = getMAweme();
            if (mAweme3 != null) {
                aid3 = mAweme3.getAid();
            } else {
                aid3 = null;
            }
            numValueOf = Integer.valueOf(iFeedDataContextFeedDataContext3.getAwemePosition(aid3));
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C1682500tm9.LIZIZ(StringBuilderCache.release(sb));
        InterfaceC1659530tB6 interfaceC1659530tB63 = this.v;
        if (interfaceC1659530tB63 != null && (iFeedDataContextFeedDataContext2 = interfaceC1659530tB63.feedDataContext()) != null) {
            Aweme mAweme4 = getMAweme();
            if (mAweme4 != null) {
                aid4 = mAweme4.getAid();
            }
            c083vLJIIJ = iFeedDataContextFeedDataContext2.LJIIJ(aid4, "none");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("??ylq 长按删除  deleteResult = ");
        sb2.append(c083vLJIIJ);
        sb2.append(' ');
        C1682500tm9.LIZIZ(StringBuilderCache.release(sb2));
        if (str != null) {
            String mEventType2 = getMEventType();
            if (getMIsOnLine()) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            C2247371Cqy.LJIJI(mEventType2, str, "dislike", str2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedIMGreetSingleCardPagerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(getInflateLayoutId(), this);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.container);
        Intrinsics.checkNotNull(viewGroup);
        LJIIIIZZ(viewGroup);
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k8l);
        Intrinsics.checkNotNull(callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.IIMGreetSingleCardView");
        this.r = (InterfaceC2247331Cqu) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p5w);
        this.f10685t = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.container);
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j7__res_0x7f0a452e);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.AbsFeedIMGreetPagerView, X.InterfaceC1676010tbg
    public final void LIZLLL(String eventType, InterfaceC1659530tB6 feedContext, C057X c057x) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        super.LIZLLL(eventType, feedContext, c057x);
        this.v = feedContext;
        IMLog iMLog = IMLog.LIZ;
        LightenImageRequestBuilder lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_load(getDefaultBgUrl());
        lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.loadBitmap(new C2247541CrF() { // from class: X.1Cr8
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                C1275970jCS.LIZ(bitmap);
                if (bitmap == null) {
                    return;
                }
                this.setMDefaultBgDrawable(new BitmapDrawable(this.getResources(), bitmap));
                if (!this.getMHasBindPalletBg()) {
                    AbsFeedIMGreetPagerView absFeedIMGreetPagerView = this;
                    absFeedIMGreetPagerView.setBgDrawable(absFeedIMGreetPagerView.getMDefaultBgDrawable());
                }
            }
        });
        View view = this.u;
        view.getLayoutParams().height = (int) (getMPagerViewUIParam().LIZ * 0.35d);
        view.requestLayout();
        LJ();
        InterfaceC2247331Cqu interfaceC2247331Cqu = this.r;
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        String mEventType = getMEventType();
        Object context2 = getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        interfaceC2247331Cqu.LJI((FragmentActivity) context, mEventType, (LifecycleOwner) context2, AFLambdaS346S0000000_48.get$arr$(276), new FeedIMGreetSingleCardPagerView$initView$2(this), new FeedIMGreetSingleCardPagerView$initView$3(this), new FeedIMGreetSingleCardPagerView$initView$4(this), new ALambdaS879S0100000_48(this, 227), getAction());
        LongPressLayout mLongPressLayout = getMLongPressLayout();
        if (mLongPressLayout != null) {
            mLongPressLayout.setListener(new InterfaceC1312030k8c() { // from class: X.1CrD
                @Override // X.InterfaceC1312030k8c
                public final void LIZ(float f, float f2) {
                    this.LIZ.LJII();
                }
            });
        }
    }
}
