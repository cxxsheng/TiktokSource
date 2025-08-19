package com.ss.android.ugc.aweme.im.feedguide.friendinteraction;

import O.O;
import X.AbstractC1079860e69;
import X.C011S;
import X.C08XK;
import X.C0K1F;
import X.C1072340du1;
import X.C1079530e5c;
import X.C1079790e62;
import X.C1079870e6A;
import X.C10881047g;
import X.C1146530fpg;
import X.C1655810t56;
import X.C1707880uR5;
import X.C1729700v0H;
import X.C1744080vNT;
import X.C1754050vdY;
import X.C21620319cc;
import X.C21629519e6;
import X.C404880FnP;
import X.C775250UMm;
import X.C894303Us;
import X.InterfaceC1659530tB6;
import Y.ACListenerS37S0200000_24;
import Y.AObserverS254S0100000_24;
import Y.AUListenerS0S0100001_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.familiar.canvas.StorySourceType;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnUnitType;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.BottomActionTracker;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.abtest.ABAwemeRecEmojiCheckFilterSetting;
import com.ss.android.ugc.aweme.im.abtest.IMFastChatKeepShowExp;
import com.ss.android.ugc.aweme.im.abtest.IMFeedGuideBigFontV2Exp;
import com.ss.android.ugc.aweme.im.abtest.IMReplyChatTextSettings;
import com.ss.android.ugc.aweme.im.feedguide.friendinteraction.FriendFeedImInteractionPresenter;
import com.ss.android.ugc.aweme.im.feedguide.friendinteraction.ui.FriendFeedEmojiBar;
import com.ss.android.ugc.aweme.im.feedguide.unreadshare.IMFeedBottomBtnMigrateExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.FriendFastChatUseSmartEmojiExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.FriendFeedFastChatPermanentExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.FriendFeedLightInteractionExp;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.zoom.IMSimpleLargeFontHelper;
import com.ss.android.ugc.aweme.im.zoom.MaxWidthFrameLayout;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.BtnData;
import com.ss.ugc.aweme.CommonBtnBasicInfoStruct;
import com.ss.ugc.aweme.CommonBtnInfoStruct;
import com.ss.ugc.aweme.CommonBtnStruct;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS639S0200000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class FriendFeedImInteractionPresenter extends AbstractC1079860e69 implements IFeedBottomBtnPresenter {
    public static WeakReference<FriendFeedImInteractionPresenter> n;
    public static final Lazy<List<String>> o = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(203));
    public final String a;
    public final IFeedBottomBtnAbility b;
    public View c;
    public boolean d;
    public int e;
    public final C1079790e62 f;
    public C1655810t56 g;
    public boolean h;
    public boolean i;
    public String j;
    public boolean k;
    public Disposable l;

    /* renamed from: m, reason: collision with root package name */
    public final String f10585m;

    public FriendFeedImInteractionPresenter() {
        this((String) null, 3);
    }

    @Override // X.AbstractC1079860e69
    public final boolean enableInterceptFirstHandleVisibility() {
        return !V();
    }

    public final IMFastChatFragmentVM U() {
        Fragment fragment = this.videoItemParams.fragment;
        Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
        return C10881047g.LIZ(fragment);
    }

    public final boolean V() {
        if (ArraysKt___ArraysKt.contains((String[]) IMFeedBottomBtnMigrateExp.LIZIZ.getValue(), "like_im") && this.b != null) {
            return true;
        }
        return false;
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        IMLog.LIZIZ("FriendFeedImInteraction", "unBindSafe");
        super.unBindSafe();
        EventBusWrapper.unregister(this);
        a0("unbindSafe");
    }

    public final void onLeavePage() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLeavePage,currentAID=");
        sb.append(this.videoItemParams.getAweme().getAid());
        IMLog.LIZIZ("FriendFeedImInteraction", StringBuilderCache.release(sb));
        FriendFeedFastChatPermanentExp.Config config = FriendFeedFastChatPermanentExp.LIZ;
        if (!FriendFeedFastChatPermanentExp.LIZ() && IMFastChatKeepShowExp.LIZIZ() == 0) {
            a0("onLeavePage");
            return;
        }
        FriendFeedEmojiBar friendFeedEmojiBar = this.f.LIZIZ;
        if (friendFeedEmojiBar == null) {
            return;
        }
        friendFeedEmojiBar.LJI();
    }

    public final void tryMobFeedButtonClick() {
        if (V()) {
            IFeedBottomBtnAbility iFeedBottomBtnAbility = this.b;
            if (iFeedBottomBtnAbility != null) {
                iFeedBottomBtnAbility.LIZJ(false, BtnUnitType.CUSTOM, null);
                return;
            }
            return;
        }
        String str = this.a;
        if (str == null) {
            return;
        }
        Lazy lazy = BottomActionTracker.LIZ;
        BottomActionTracker.LIZIZ(str, this.videoItemParams.getAweme(), this.videoItemParams.getEventType(), null, null, null, false, false, null);
    }

    public final void onEnterPage() {
        View view;
        n = new WeakReference<>(this);
        FriendFeedFastChatPermanentExp.Config config = FriendFeedFastChatPermanentExp.LIZ;
        if (FriendFeedFastChatPermanentExp.LIZ()) {
            VideoItemParams videoItemParams = this.videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
            if (shouldShow(videoItemParams)) {
                this.e = 0;
                this.h = false;
                Z(this, "selected");
                return;
            }
            return;
        }
        if (IMFastChatKeepShowExp.LIZIZ() == 0) {
            return;
        }
        VideoItemParams videoItemParams2 = this.videoItemParams;
        Intrinsics.checkNotNullExpressionValue(videoItemParams2, "videoItemParams");
        IMFastChatFragmentVM iMFastChatFragmentVMU = U();
        if (iMFastChatFragmentVMU == null) {
            return;
        }
        String str = this.f10585m;
        Aweme aweme = videoItemParams2.getAweme();
        T(videoItemParams2);
        if (!iMFastChatFragmentVMU.al1(str, aweme) || Z(this, "enterPage_keepshow") || !hasBind() || this.e != 1 || (view = this.c) == null || view.getVisibility() != 0) {
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.FAST_REPLY, "tryKeepShowTrigger,补偿 show埋点", null);
        X();
        FriendFeedEmojiBar friendFeedEmojiBar = this.f.LIZIZ;
        if (friendFeedEmojiBar == null) {
            return;
        }
        friendFeedEmojiBar.LJFF();
    }

    public final void X() {
        Integer numValueOf;
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.videoItemParams.getEventType());
        eventMapBuilderNewBuilder.appendParam("to_user_id", this.videoItemParams.getAweme().authorUserId);
        eventMapBuilderNewBuilder.appendParam("group_id", this.videoItemParams.getAweme().getAid());
        this.f.getClass();
        eventMapBuilderNewBuilder.appendParam("show_type", "input_box");
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_fast_interaction");
        eventMapBuilderNewBuilder.appendParam("author_id", this.videoItemParams.getAweme().getAuthorUid());
        User author = this.videoItemParams.getAweme().getAuthor();
        if (author != null) {
            numValueOf = Integer.valueOf(author.getFollowStatus());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", String.valueOf(numValueOf));
        boolean zIsStory = this.videoItemParams.getAweme().isStory();
        String str2 = ProfileManager.VERSION;
        if (!zIsStory) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_story", str);
        if (!C21629519e6.LJJL(this.videoItemParams.getAweme())) {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_new_story", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("fast_interaction_section_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.feedguide.friendinteraction.FriendFeedImInteractionPresenter", "com.ss.android.ugc.aweme.im.feedguide.friendinteraction.FriendFeedImInteractionPresenter", "mobShow", "()V", "0");
    }

    public final void Y() {
        IMFastChatFragmentVM iMFastChatFragmentVMU;
        IMLog.LIZIZ("FriendFeedImInteraction", "hideWithAnimation() called");
        this.e = 2;
        final View view = this.c;
        if (view != null) {
            if (view.getVisibility() == 8) {
                IFeedBottomBtnAbility iFeedBottomBtnAbility = this.b;
                if (iFeedBottomBtnAbility != null) {
                    iFeedBottomBtnAbility.LIZIZ();
                }
            } else {
                final float f = this.f.LJ;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                valueAnimatorOfFloat.setDuration(200L);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0100001_1(f, view, 14));
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(200L);
                animatorSet.play(valueAnimatorOfFloat).with(objectAnimatorOfFloat);
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0e68
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        view.setVisibility(8);
                        view.setAlpha(1.0f);
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        layoutParams.height = (int) f;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                        IMLog.LIZIZ("FriendFeedImInteraction", "hideWithAnimation onAnimationCancel");
                        IFeedBottomBtnAbility iFeedBottomBtnAbility2 = this.b;
                        if (iFeedBottomBtnAbility2 != null) {
                            iFeedBottomBtnAbility2.LIZIZ();
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        view.setVisibility(8);
                        view.setAlpha(1.0f);
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        layoutParams.height = (int) f;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                        IMLog.LIZIZ("FriendFeedImInteraction", "hideWithAnimation onAnimationEnd");
                        IFeedBottomBtnAbility iFeedBottomBtnAbility2 = this.b;
                        if (iFeedBottomBtnAbility2 != null) {
                            iFeedBottomBtnAbility2.LIZIZ();
                        }
                    }
                });
                animatorSet.start();
                C1754050vdY.LJ().LIZ.storeInt("key_friend_feed_interaction_bar_show_count", 0);
                C1754050vdY.LJ().LIZ.storeLong("key_friend_feed_interaction_bar_exit_time", 0L);
            }
        }
        String aid = this.videoItemParams.getAweme().getAid();
        if (aid == null) {
            return;
        }
        String eventType = this.videoItemParams.getEventType();
        List<String> value = o.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(eventType);
        sb.append('_');
        sb.append(aid);
        value.add(StringBuilderCache.release(sb));
        if (IMFastChatKeepShowExp.LIZIZ() != 0 && (iMFastChatFragmentVMU = U()) != null) {
            iMFastChatFragmentVMU.cl1(this.f10585m, this.videoItemParams.getAweme(), C894303Us.LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final Map<String, String> provideShowTrackParams() {
        String previousPage;
        Integer numValueOf;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Aweme aweme = this.videoItemParams.getAweme();
        if (aweme != null) {
            String eventType = this.videoItemParams.getEventType();
            String str = "";
            if (eventType == null) {
                eventType = "";
            }
            linkedHashMap.put("enter_from", eventType);
            FeedParam feedParamLJJ = this.videoItemParams.LJJ();
            if (feedParamLJJ == null || (previousPage = feedParamLJJ.getPreviousPage()) == null) {
                previousPage = "";
            }
            linkedHashMap.put("previous_page", previousPage);
            linkedHashMap.put("enter_method", "friends_watching_fast_reply");
            String authorUid = aweme.getAuthorUid();
            if (authorUid == null) {
                authorUid = "";
            }
            linkedHashMap.put("author_id", authorUid);
            String aid = aweme.getAid();
            if (aid != null) {
                str = aid;
            }
            linkedHashMap.put("group_id", str);
            linkedHashMap.put("section_type", "message");
            StorySourceType.Companion.getClass();
            int type = StorySourceType.BIRTHDAY_STORY.getType();
            Integer num = aweme.storySourceType;
            if (num != null && type == num.intValue()) {
                linkedHashMap.put("is_birthday", ProfileManager.VERSION);
            }
            User author = aweme.getAuthor();
            if (author != null) {
                numValueOf = Integer.valueOf(author.getFollowStatus());
            } else {
                numValueOf = null;
            }
            linkedHashMap.put("relation_tag", String.valueOf(numValueOf));
        }
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final void N(String btnName) {
        Intrinsics.checkNotNullParameter(btnName, "btnName");
    }

    @Override // X.AbstractC1079860e69, X.InterfaceC816740Vu9
    public final void setModuleVisibility(int i) {
        if (V()) {
            handleModuleVisibility(i);
        } else {
            super.setModuleVisibility(i);
        }
    }

    public static int T(VideoItemParams videoItemParams) {
        IFeedDataContext iFeedDataContextFeedDataContext;
        InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
        if (interfaceC1659530tB6 != null && (iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext()) != null) {
            return iFeedDataContextFeedDataContext.getCurrentPosition();
        }
        return -1;
    }

    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Aweme aweme = videoItemParams.getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        return C1079870e6A.LIZJ(aweme, videoItemParams.getEventType(), CollectionsKt__CollectionsKt.arrayListOf(this.a), false);
    }

    public final void tryMobFeedButtonShow(boolean z) {
        View view;
        if (!V() && this.a != null && this.k && hasBind()) {
            if (!z || ((view = this.c) != null && view.getVisibility() == 0)) {
                this.k = false;
                Lazy lazy = BottomActionTracker.LIZ;
                BottomActionTracker.LIZLLL(this.a, this.videoItemParams.getAweme(), this.videoItemParams.getEventType(), null, null, false, null);
            }
        }
    }

    public final void a0(String source) {
        IFeedBottomBtnAbility iFeedBottomBtnAbility;
        String aid;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(source, "source");
        IMLog.LIZIZ("FriendFeedImInteraction", "reset");
        if (this.e != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reset currentState=");
            sb.append(this.e);
            sb.append("，aid=");
            VideoItemParams videoItemParams = this.videoItemParams;
            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            sb.append(",hashcode=");
            sb.append(hashCode());
            sb.append(",source=");
            sb.append(source);
            IMLog.i(StringBuilderCache.release(sb));
        }
        this.e = 0;
        this.h = false;
        View view = this.c;
        if (view != null) {
            C1707880uR5.LIZLLL(view);
        }
        C1079790e62 c1079790e62 = this.f;
        c1079790e62.LIZJ = null;
        c1079790e62.LIZLLL = 0;
        c1079790e62.LJFF = null;
        Disposable disposable = this.l;
        if (disposable != null) {
            disposable.dispose();
        }
        if (V() && (iFeedBottomBtnAbility = this.b) != null) {
            iFeedBottomBtnAbility.LIZIZ();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onHalfChatReplied(C1079530e5c event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IMLog.LIZIZ("FriendFeedImInteraction", "onHalfChatReplied() called");
        Aweme aweme = this.videoItemParams.getAweme();
        String str = event.LIZIZ;
        if (str != null && str.length() != 0 && Intrinsics.areEqual(event.LIZIZ, aweme.getAuthorUid())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onHalfChatReplied,");
            sb.append(event.LIZIZ);
            sb.append(" handled");
            IMLog.i("FriendFeedImInteraction", StringBuilderCache.release(sb));
            this.h = true;
            if (this.e == 1) {
                Y();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onShareCompleteEvent(ShareCompleteEvent event) {
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        IMLog.LIZIZ("FriendFeedImInteraction", "onShareCompleteEvent() called");
        Aweme aweme = this.videoItemParams.getAweme();
        if (!Intrinsics.areEqual(event.aid, aweme.getAid())) {
            return;
        }
        IMContact iMContact = event.contact;
        if ((iMContact instanceof IMUser) && Intrinsics.areEqual(((IMUser) iMContact).getUid(), aweme.getAuthorUid())) {
            z = true;
        } else {
            z = false;
        }
        List<IMContact> contactList = event.contactList;
        Intrinsics.checkNotNullExpressionValue(contactList, "contactList");
        Iterator<T> it = contactList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            IMContact iMContact2 = (IMContact) next;
            if ((iMContact2 instanceof IMUser) && Intrinsics.areEqual(((IMUser) iMContact2).getUid(), aweme.getAuthorUid())) {
                if (next == null) {
                    break;
                }
            }
        }
        if (!z) {
            return;
        }
        IMLog.i("FriendFeedImInteraction", O.C("onShareCompleteEvent,", event.aid, " handled"));
        this.h = true;
        if (this.e == 1) {
            Y();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x013e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01bc  */
    @Override // X.AbstractC1079860e69, X.InterfaceC816740Vu9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean handleModuleVisibility(int r14) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.feedguide.friendinteraction.FriendFeedImInteractionPresenter.handleModuleVisibility(int):boolean");
    }

    @Override // X.AbstractC1079860e69, X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        View view;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        MaxWidthFrameLayout maxWidthFrameLayout;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        float fApplyDimension;
        super.onBindSafe(qModel);
        if (!this.d) {
            this.d = true;
            Intrinsics.checkNotNullParameter(getView(), "rootView");
            View rootView = getQuery().find(R.id.oc7).view();
            this.c = rootView;
            C1079790e62 c1079790e62 = this.f;
            c1079790e62.getClass();
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            c1079790e62.LIZ = (MentionEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.k60);
            c1079790e62.LIZIZ = (FriendFeedEmojiBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.hlj);
            MentionEditText mentionEditText = c1079790e62.LIZ;
            if (mentionEditText != null) {
                mentionEditText.setSingleLine();
            }
            MentionEditText mentionEditText2 = c1079790e62.LIZ;
            if (mentionEditText2 != null) {
                mentionEditText2.setEllipsize(TextUtils.TruncateAt.END);
            }
            MentionEditText mentionEditText3 = c1079790e62.LIZ;
            if (mentionEditText3 != null) {
                C1072340du1.LIZJ(mentionEditText3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            if (IMFeedGuideBigFontV2Exp.LIZ()) {
                int i = C775250UMm.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            fApplyDimension = TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        fApplyDimension = TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                    }
                } else {
                    fApplyDimension = TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                }
                MentionEditText mentionEditText4 = c1079790e62.LIZ;
                if (mentionEditText4 != null) {
                    mentionEditText4.setTextSize(0, fApplyDimension);
                }
            }
            ViewGroup.MarginLayoutParams marginLayoutParams3 = null;
            if (c1079790e62.LJI.V()) {
                ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams2.setMarginEnd(0);
                    marginLayoutParams2.rightMargin = 0;
                } else {
                    marginLayoutParams2 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(rootView, marginLayoutParams2);
            }
            if (IMFeedGuideBigFontV2Exp.LIZ()) {
                c1079790e62.LJ = TypedValue.applyDimension(1, 46, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                if ((rootView instanceof MaxWidthFrameLayout) && (maxWidthFrameLayout = (MaxWidthFrameLayout) rootView) != null) {
                    maxWidthFrameLayout.setMaxWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 260, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    marginLayoutParams.height = (int) c1079790e62.LJ;
                    marginLayoutParams3 = marginLayoutParams;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(rootView, marginLayoutParams3);
            }
            if (!IMFeedGuideBigFontV2Exp.LIZ() && C08XK.LIZIZ()) {
                float fLIZ = C08XK.LIZ();
                if (fLIZ > 1.0f) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("adaptLargeFont,fontScale=");
                    sb.append(fLIZ);
                    IMLog.i("FriendFeedImInteraction", StringBuilderCache.release(sb));
                    float fApplyDimension2 = (TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * fLIZ) + TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                    c1079790e62.LJ = fApplyDimension2;
                    Lazy lazy = IMSimpleLargeFontHelper.LIZ;
                    IMSimpleLargeFontHelper.LIZ(fLIZ, MathKt__MathJVMKt.roundToInt(fApplyDimension2), rootView, true);
                }
            }
            FriendFeedFastChatPermanentExp.Config config = FriendFeedFastChatPermanentExp.LIZ;
            if (FriendFeedFastChatPermanentExp.LIZ() && (view = this.c) != null) {
                view.setVisibility(0);
            }
        }
        EventBusWrapper.register(this);
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        boolean z;
        Aweme aweme;
        CommonBtnStruct commonBtnStruct;
        List<CommonBtnInfoStruct> list;
        Object next;
        CommonBtnBasicInfoStruct commonBtnBasicInfoStruct;
        List<BtnData> list2;
        Object next2;
        String str;
        Aweme aweme2;
        String str2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        int i = C011S.LIZ;
        if (SettingsManager.getInstance().getIntValue("im_friend_interactive_strategy_opt", 1) == 1) {
            Aweme aweme3 = this.videoItemParams.getAweme();
            if (aweme3 != null && (commonBtnStruct = aweme3.commonButton) != null && (list = commonBtnStruct.buttonList) != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        CommonBtnBasicInfoStruct commonBtnBasicInfoStruct2 = ((CommonBtnInfoStruct) next).basicInfo;
                        if (commonBtnBasicInfoStruct2 != null) {
                            str2 = commonBtnBasicInfoStruct2.btnName;
                        } else {
                            str2 = null;
                        }
                        if (C1146530fpg.LIZ(str2, this.a)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                CommonBtnInfoStruct commonBtnInfoStruct = (CommonBtnInfoStruct) next;
                if (commonBtnInfoStruct != null && (commonBtnBasicInfoStruct = commonBtnInfoStruct.basicInfo) != null && (list2 = commonBtnBasicInfoStruct.btnDatas) != null) {
                    Iterator<T> it2 = list2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next2 = it2.next();
                            if (Intrinsics.areEqual(((BtnData) next2).key, "fast_interaction_section_show_strategy")) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    BtnData btnData = (BtnData) next2;
                    if (btnData != null && (str = btnData.value) != null) {
                        try {
                            JSONObject jSONObject = new JSONObject(str);
                            boolean zOptBoolean = jSONObject.optBoolean("direct_show", false);
                            boolean zOptBoolean2 = jSONObject.optBoolean("after_digg", false);
                            final boolean zOptBoolean3 = jSONObject.optBoolean("after_play_finished", false);
                            final boolean zOptBoolean4 = jSONObject.optBoolean("during_playing", false);
                            final int iOptInt = jSONObject.optInt("play_seconds", UserPublishActiveness.INVALID_VALUE);
                            if (zOptBoolean) {
                                feedItemFragmentVM.k.observe(fragment, new AObserverS254S0100000_24(this, 24));
                                feedItemFragmentVM.s.observe(fragment, new AObserverS254S0100000_24(this, 25));
                            }
                            if (zOptBoolean2) {
                                feedItemFragmentVM.A4.observe(fragment, new AObserverS254S0100000_24(this, 21));
                            }
                            if (zOptBoolean3) {
                                feedItemFragmentVM.O4.observe(fragment, new AObserverS254S0100000_24(this, 22));
                                feedItemFragmentVM.P3.observe(fragment, new AObserverS254S0100000_24(this, 23));
                            }
                            if (zOptBoolean4) {
                                feedItemFragmentVM.v2.observe(fragment, new Observer() { // from class: X.0e65
                                    @Override // androidx.lifecycle.Observer
                                    public final void onChanged(Object obj) {
                                        Pair it3 = (Pair) obj;
                                        Intrinsics.checkNotNullParameter(it3, "it");
                                        long currentPosition = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
                                        if (currentPosition >= iOptInt * 1000) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("currentPlayTime=");
                                            sb.append(currentPosition);
                                            sb.append(",totalTime = ");
                                            sb.append(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration());
                                            sb.append(",playSeconds=");
                                            sb.append(iOptInt);
                                            IMLog.LIZIZ("FriendFeedImInteraction", StringBuilderCache.release(sb));
                                            if (Intrinsics.areEqual(it3.getSecond(), this.videoItemParams.getAweme().getAid())) {
                                                FriendFeedImInteractionPresenter friendFeedImInteractionPresenter = this;
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("newStrategy_start_");
                                                sb2.append(iOptInt);
                                                sb2.append("seconds");
                                                FriendFeedImInteractionPresenter.Z(friendFeedImInteractionPresenter, StringBuilderCache.release(sb2));
                                            }
                                        }
                                    }
                                });
                            }
                            feedItemFragmentVM.b.observe(fragment, new AObserverS254S0100000_24(this, 26));
                            C1655810t56 c1655810t56 = (C1655810t56) getQContext().vmOfFragment(C1655810t56.class, fragment);
                            this.g = c1655810t56;
                            if (c1655810t56 != null) {
                                c1655810t56.b.observe(fragment, new Observer() { // from class: X.0e66
                                    @Override // androidx.lifecycle.Observer
                                    public final void onChanged(Object obj) {
                                        C1076240e0J c1076240e0J;
                                        Aweme aweme4;
                                        C1075890dzk it3 = (C1075890dzk) obj;
                                        Intrinsics.checkNotNullParameter(it3, "it");
                                        String str3 = it3.LIZ;
                                        String aid = null;
                                        if (Intrinsics.areEqual(str3, "on_play_completed")) {
                                            Object obj2 = it3.LIZIZ;
                                            if ((obj2 instanceof C1076240e0J) && obj2 != null) {
                                                boolean z2 = zOptBoolean3;
                                                FriendFeedImInteractionPresenter friendFeedImInteractionPresenter = this;
                                                if (z2) {
                                                    FriendFeedImInteractionPresenter.Z(friendFeedImInteractionPresenter, "newStrategy_playComplete-story");
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        if (!Intrinsics.areEqual(str3, "on_progress_update")) {
                                            return;
                                        }
                                        Object obj3 = it3.LIZIZ;
                                        if (!(obj3 instanceof C1076240e0J) || (c1076240e0J = (C1076240e0J) obj3) == null) {
                                            return;
                                        }
                                        FriendFeedImInteractionPresenter friendFeedImInteractionPresenter2 = this;
                                        boolean z3 = zOptBoolean4;
                                        int i2 = iOptInt;
                                        long currentPosition = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
                                        String str4 = c1076240e0J.LIZJ;
                                        VideoItemParams videoItemParams = friendFeedImInteractionPresenter2.videoItemParams;
                                        if (videoItemParams != null && (aweme4 = videoItemParams.getAweme()) != null) {
                                            aid = aweme4.getAid();
                                        }
                                        if (!Intrinsics.areEqual(str4, aid) || c1076240e0J.LIZIZ == 100.0f || !z3 || currentPosition < i2 * 1000) {
                                            return;
                                        }
                                        FriendFeedImInteractionPresenter.Z(friendFeedImInteractionPresenter2, "newStrategy_5seconds-story");
                                    }
                                });
                                VideoItemParams videoItemParams = this.videoItemParams;
                                if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null && aweme2.isFamiliarGroup()) {
                                    c1655810t56.s.observe(fragment, new C0K1F(new ALambdaS908S0100000_24(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID)));
                                    return;
                                }
                                return;
                            }
                            return;
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.fee40.friendinteraction.FriendFeedImInteractionPresenter", "getBtnExtraJsonObj", "org/json/JSONException", ProfileManager.VERSION);
                            IMLog2.LIZJ(IMModuleTag.FAST_REPLY, "get json obj error, string=".concat(str));
                            return;
                        }
                    }
                }
            }
            IMLog2.LIZJ(IMModuleTag.FAST_REPLY, "target btnDataValue  is null");
            return;
        }
        if ((FriendFeedLightInteractionExp.LIZ().getCondition() & 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("observeVM-diggUpdate, feedItemViewModel=");
            sb.append(feedItemFragmentVM);
            IMLog.LIZIZ("FriendFeedImInteraction", StringBuilderCache.release(sb));
            feedItemFragmentVM.A4.observe(fragment, new AObserverS254S0100000_24(this, 13));
        }
        if ((FriendFeedLightInteractionExp.LIZ().getCondition() & 2) == 2) {
            feedItemFragmentVM.O4.observe(fragment, new AObserverS254S0100000_24(this, 14));
            feedItemFragmentVM.P3.observe(fragment, new AObserverS254S0100000_24(this, 15));
        }
        FriendFeedFastChatPermanentExp.Config config = FriendFeedFastChatPermanentExp.LIZ;
        if (FriendFeedFastChatPermanentExp.LIZ()) {
            feedItemFragmentVM.k.observe(fragment, new AObserverS254S0100000_24(this, 16));
            feedItemFragmentVM.s.observe(fragment, new AObserverS254S0100000_24(this, 17));
        }
        feedItemFragmentVM.b.observe(fragment, new AObserverS254S0100000_24(this, 18));
        C1655810t56 c1655810t562 = (C1655810t56) getQContext().vmOfFragment(C1655810t56.class, fragment);
        this.g = c1655810t562;
        if (c1655810t562 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("storyEvent,observe=");
            sb2.append(c1655810t562);
            IMLog.LIZIZ("FriendFeedImInteraction", StringBuilderCache.release(sb2));
            if ((FriendFeedLightInteractionExp.LIZ().getCondition() & 2) == 2) {
                c1655810t562.b.observe(fragment, new AObserverS254S0100000_24(this, 19));
            }
            if (FriendFeedFastChatPermanentExp.LIZ()) {
                c1655810t562.f3556m.observe(fragment, new AObserverS254S0100000_24(this, 20));
            }
            VideoItemParams videoItemParams2 = this.videoItemParams;
            if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null && aweme.isFamiliarGroup()) {
                c1655810t562.s.observe(fragment, new C0K1F(new ALambdaS908S0100000_24(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE)));
            }
        }
    }

    public /* synthetic */ FriendFeedImInteractionPresenter(String str, int i) {
        this((i & 1) != 0 ? null : str, (IFeedBottomBtnAbility) null);
    }

    public FriendFeedImInteractionPresenter(String str, IFeedBottomBtnAbility iFeedBottomBtnAbility) {
        this.a = str;
        this.b = iFeedBottomBtnAbility;
        this.f10585m = "friend_feed";
        this.f = new C1079790e62(this);
    }

    @Override // X.AbstractC1079860e69, X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        super.mustBind(qModel, qUIManager);
        if (V() && this.e == 1) {
            IFeedBottomBtnAbility iFeedBottomBtnAbility = this.b;
            if (iFeedBottomBtnAbility != null) {
                iFeedBottomBtnAbility.showBtn(AFLambdaS382S0000000_24.get$arr$(90));
            }
            View view = this.c;
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    public static void W(FriendFeedImInteractionPresenter friendFeedImInteractionPresenter, String clickType) {
        Integer numValueOf;
        String str;
        String str2;
        friendFeedImInteractionPresenter.getClass();
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", friendFeedImInteractionPresenter.videoItemParams.getEventType());
        eventMapBuilderNewBuilder.appendParam("to_user_id", friendFeedImInteractionPresenter.videoItemParams.getAweme().authorUserId);
        eventMapBuilderNewBuilder.appendParam("group_id", friendFeedImInteractionPresenter.videoItemParams.getAweme().getAid());
        friendFeedImInteractionPresenter.f.getClass();
        eventMapBuilderNewBuilder.appendParam("show_type", "input_box");
        eventMapBuilderNewBuilder.appendParam("click_type", clickType);
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_fast_interaction");
        eventMapBuilderNewBuilder.appendParam("author_id", friendFeedImInteractionPresenter.videoItemParams.getAweme().getAuthorUid());
        User author = friendFeedImInteractionPresenter.videoItemParams.getAweme().getAuthor();
        if (author != null) {
            numValueOf = Integer.valueOf(author.getFollowStatus());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", String.valueOf(numValueOf));
        boolean zIsStory = friendFeedImInteractionPresenter.videoItemParams.getAweme().isStory();
        String str3 = ProfileManager.VERSION;
        if (!zIsStory) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_story", str);
        if (!C21629519e6.LJJL(friendFeedImInteractionPresenter.videoItemParams.getAweme())) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_new_story", str2);
        if (!C21629519e6.LJJIL(friendFeedImInteractionPresenter.videoItemParams.getAweme())) {
            str3 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_moment", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("fast_interaction_section_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.feedguide.friendinteraction.FriendFeedImInteractionPresenter", "com.ss.android.ugc.aweme.im.feedguide.friendinteraction.FriendFeedImInteractionPresenter", "mobClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/model/IMFastChatEmoji;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.CharSequence] */
    public static boolean Z(FriendFeedImInteractionPresenter friendFeedImInteractionPresenter, String source) {
        String aid;
        String aid2;
        Aweme aweme;
        User author;
        boolean z;
        Aweme aweme2;
        View view;
        String uid;
        Aweme aweme3;
        friendFeedImInteractionPresenter.getClass();
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepareShow() called with: source = ");
        sb.append(source);
        sb.append(",hashcode=");
        sb.append(friendFeedImInteractionPresenter.hashCode());
        sb.append(",aid =");
        VideoItemParams videoItemParams = friendFeedImInteractionPresenter.videoItemParams;
        if (videoItemParams != null && (aweme3 = videoItemParams.getAweme()) != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        IMLog.i("FriendFeedImInteraction", StringBuilderCache.release(sb));
        friendFeedImInteractionPresenter.videoItemParams.getClass();
        if (!friendFeedImInteractionPresenter.hasBind()) {
            IMLog.LIZIZ("FriendFeedImInteraction", "prepareShow() but hasBind== false， return");
        } else {
            View view2 = friendFeedImInteractionPresenter.c;
            if (view2 != null) {
                User author2 = friendFeedImInteractionPresenter.videoItemParams.getAweme().getAuthor();
                if (author2 != null) {
                    uid = author2.getUid();
                } else {
                    uid = null;
                }
                C1744080vNT.LIZLLL(view2, uid);
            }
            if (!friendFeedImInteractionPresenter.V()) {
                Object parent = friendFeedImInteractionPresenter.getView().getParent();
                if (!(parent instanceof View) || (view = (View) parent) == null || view.getVisibility() != 0) {
                    IMLog.LIZIZ("FriendFeedImInteraction", "prepareShow but parentView is not visible");
                    return false;
                }
            }
            int i = friendFeedImInteractionPresenter.e;
            if (i != 2 && i != 1) {
                if (friendFeedImInteractionPresenter.h) {
                    IMLog.LIZIZ("FriendFeedImInteraction", "prepareShow() but mTargetShared， return");
                    return false;
                }
                VideoItemParams videoItemParams2 = friendFeedImInteractionPresenter.videoItemParams;
                Intrinsics.checkNotNullExpressionValue(videoItemParams2, "videoItemParams");
                if (friendFeedImInteractionPresenter.shouldShow(videoItemParams2)) {
                    friendFeedImInteractionPresenter.f.getClass();
                    friendFeedImInteractionPresenter.j = source;
                    C1079790e62 c1079790e62 = friendFeedImInteractionPresenter.f;
                    c1079790e62.getClass();
                    IMLog.LIZIZ("FriendFeedImInteraction", "bindShowView");
                    VideoItemParams videoItemParams3 = c1079790e62.LJI.videoItemParams;
                    if (videoItemParams3 != null && (aweme2 = videoItemParams3.getAweme()) != null) {
                        aid2 = aweme2.getAid();
                    } else {
                        aid2 = null;
                    }
                    c1079790e62.LJFF = aid2;
                    FriendFeedEmojiBar friendFeedEmojiBar = c1079790e62.LIZIZ;
                    if (friendFeedEmojiBar != null) {
                        FriendFeedImInteractionPresenter friendFeedImInteractionPresenter2 = c1079790e62.LJI;
                        friendFeedEmojiBar.setOnEmojiClickListener(new ALambdaS639S0200000_24(c1079790e62, friendFeedImInteractionPresenter2, 5));
                        friendFeedImInteractionPresenter2.getClass();
                        Lazy lazy = FriendFastChatUseSmartEmojiExp.LIZ;
                        if (((Number) lazy.getValue()).intValue() == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            IMLog.LIZIZ("FriendFeedImInteraction", "use smart emoji");
                            friendFeedEmojiBar.LJIIIIZZ();
                            VideoItemParams videoItemParams4 = friendFeedImInteractionPresenter2.videoItemParams;
                            Intrinsics.checkNotNullExpressionValue(videoItemParams4, "access$getVideoItemParams$p$s-214730602(...)");
                            friendFeedImInteractionPresenter2.l = friendFeedEmojiBar.LIZJ(videoItemParams4);
                        } else if (((Number) lazy.getValue()).intValue() == 2) {
                            IMLog.LIZIZ("FriendFeedImInteraction", "use recent emoji");
                            if ((((Number) ABAwemeRecEmojiCheckFilterSetting.LIZ.getValue()).intValue() & 1) == 1) {
                                friendFeedEmojiBar.LJIIIIZZ();
                                VideoItemParams videoItemParams5 = friendFeedImInteractionPresenter2.videoItemParams;
                                Intrinsics.checkNotNullExpressionValue(videoItemParams5, "access$getVideoItemParams$p$s-214730602(...)");
                                friendFeedImInteractionPresenter2.l = FriendFeedEmojiBar.LJII(videoItemParams5, new ALambdaS908S0100000_24(friendFeedEmojiBar, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
                            } else {
                                friendFeedEmojiBar.LIZ();
                            }
                        } else {
                            IMLog.LIZIZ("FriendFeedImInteraction", "use origin emoji");
                            if ((((Number) ABAwemeRecEmojiCheckFilterSetting.LIZ.getValue()).intValue() & 1) == 1) {
                                friendFeedEmojiBar.LJIIIIZZ();
                                VideoItemParams videoItemParams6 = friendFeedImInteractionPresenter2.videoItemParams;
                                Intrinsics.checkNotNullExpressionValue(videoItemParams6, "access$getVideoItemParams$p$s-214730602(...)");
                                friendFeedImInteractionPresenter2.l = FriendFeedEmojiBar.LJII(videoItemParams6, new ALambdaS908S0100000_24(friendFeedEmojiBar, 512));
                            } else {
                                friendFeedEmojiBar.LIZIZ();
                            }
                        }
                    }
                    MentionEditText mentionEditText = c1079790e62.LIZ;
                    if (mentionEditText != null) {
                        mentionEditText.setFocusable(false);
                    }
                    MentionEditText mentionEditText2 = c1079790e62.LIZ;
                    if (mentionEditText2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mentionEditText2, new ACListenerS37S0200000_24(c1079790e62, c1079790e62.LJI, 46));
                    }
                    String str = (String) IMReplyChatTextSettings.LIZ.getValue();
                    VideoItemParams videoItemParams7 = c1079790e62.LJI.videoItemParams;
                    if (videoItemParams7 != null && (aweme = videoItemParams7.getAweme()) != null && (author = aweme.getAuthor()) != null) {
                        String strLJIILL = C1729700v0H.LJIILL(IMUser.Companion.fromUser(author), true, "familiar_feed.name.interaction_reply", null);
                        String strRelease = str;
                        if (strLJIILL.length() > 0) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(str);
                            sb2.append(' ');
                            sb2.append(strLJIILL);
                            strRelease = StringBuilderCache.release(sb2);
                        }
                        MentionEditText mentionEditText3 = c1079790e62.LIZ;
                        if (mentionEditText3 != null) {
                            String strLJIL = strRelease;
                            if (C404880FnP.LIZIZ) {
                                strLJIL = EmojiServiceProxy.get().LJIL(c1079790e62.LIZ, strRelease);
                            }
                            mentionEditText3.setHint(strLJIL);
                        }
                    }
                    VideoItemParams videoItemParams8 = friendFeedImInteractionPresenter.videoItemParams;
                    Intrinsics.checkNotNullExpressionValue(videoItemParams8, "videoItemParams");
                    friendFeedImInteractionPresenter.tryShowModule(videoItemParams8);
                    return true;
                }
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("prepareShow() but mShowState=");
                sb3.append(friendFeedImInteractionPresenter.e);
                sb3.append("， return");
                IMLog.LIZIZ("FriendFeedImInteraction", StringBuilderCache.release(sb3));
                return false;
            }
        }
        return false;
    }
}
