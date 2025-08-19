package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar;

import X.C032K;
import X.C1401650mTA;
import X.C1402150mTy;
import X.C1402160mTz;
import X.C1402170mU0;
import X.C1402410mUO;
import X.C1402430mUQ;
import X.C1733260v61;
import X.C1752380var;
import X.C1838710xq6;
import X.C1848030y58;
import X.C21629519e6;
import X.InterfaceC1733310v66;
import Y.ACListenerS25S0300000_24;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar.CloseFriendsBaseBottomReplyPresenter;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.UIParams;
import com.ss.android.ugc.aweme.im.service.security.IIMSendMessageLinkService;
import com.ss.android.ugc.aweme.im.service.security.IMSendMessageLinkUtils;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.service.IExternalConversationService;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes24.dex */
public class CloseFriendsBaseBottomReplyPresenter extends MomentSyncPresenter {
    public CloseFriendsBaseBottomReplyPresenter() {
        super(0);
    }

    public int a0() {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 59, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + MomentUtilsInnerKt.LIZIZ(getQContext().activity()) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
    }

    public final void Z(String enterMethod, boolean z) {
        User author;
        UIParams uIParamsLJIIIZ;
        String string;
        String str;
        String aid;
        String str2;
        long jLongValue;
        String authorUid;
        String authorUid2;
        String authorUid3;
        int awemeType;
        User author2;
        String string2;
        QArchLiveData<Long> qArchLiveData;
        Long value;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        String eventType = null;
        final C1402430mUQ c1402430mUQW = W(null);
        Aweme aweme = this.l;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            IMUser iMUserFromUser = IMUser.Companion.fromUser(author);
            final Aweme aweme2 = this.l;
            if (aweme2 != null && (uIParamsLJIIIZ = IMProxy.get().getFeedService().LJIIIZ(author)) != null) {
                uIParamsLJIIIZ.setEditHintStr("发送私信");
                InterfaceC1733310v66 interfaceC1733310v66LJZL = IMProxy.get().getShareService().LJZL(1);
                if (interfaceC1733310v66LJZL != null) {
                    C1752380var c1752380var = new C1752380var(interfaceC1733310v66LJZL, 1, 1);
                    Lazy lazy = IMSendMessageLinkUtils.LIZ;
                    String uid = author.getUid();
                    LinkScene scene = LinkScene.OUT_SHARE;
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    ((IIMSendMessageLinkService) IMSendMessageLinkUtils.LIZ.getValue()).LIZ(iMUserFromUser, uid, scene);
                    IMSendMessageLinkUtils.LIZ(iMUserFromUser, c1752380var, scene);
                    IExternalShareService shareService = IMProxy.get().getShareService();
                    FragmentActivity fragmentActivityActivity = getQContext().activity();
                    aweme2.appendMobParam("to_mode", "0");
                    C1848030y58 c1848030y58 = new C1848030y58(aweme2, uIParamsLJIIIZ, c1752380var);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("enter_from", "close_friends_moment_reply");
                    linkedHashMap.put("enter_method", enterMethod);
                    linkedHashMap.put(PushMessageHelper.MESSAGE_TYPE, "ref_message");
                    linkedHashMap.put("moment_type", c1402430mUQW.LJ());
                    linkedHashMap.put("to_mode", "0");
                    User author3 = aweme2.getAuthor();
                    String str3 = "";
                    if (author3 == null || (string = Integer.valueOf(author3.getFollowStatus()).toString()) == null) {
                        string = "";
                    }
                    linkedHashMap.put("relation_tag", string);
                    if (c1402430mUQW.LJI()) {
                        str = "full";
                    } else {
                        str = "square";
                    }
                    linkedHashMap.put("pic_frame", str);
                    Aweme aweme3 = this.l;
                    if (aweme3 == null || (aid = aweme3.getAid()) == null) {
                        aid = "";
                    }
                    linkedHashMap.put("last_group_id", aid);
                    Aweme aweme4 = this.l;
                    if (aweme4 != null && aweme4.original == 0) {
                        str2 = "upload";
                    } else {
                        str2 = "shoot";
                    }
                    linkedHashMap.put("content_source", str2);
                    linkedHashMap.put("moment_privacy_status", C1402410mUO.LIZJ(this.l));
                    VideoItemParams videoItemParams = this.d;
                    if (videoItemParams != null) {
                        eventType = videoItemParams.getEventType();
                    }
                    String str4 = "close_friends_moment";
                    if (!Intrinsics.areEqual(eventType, "close_friends_moment")) {
                        linkedHashMap.put("previous_page", this.j);
                    }
                    if (C21629519e6.LJJJZ(this.l)) {
                        c1848030y58.LIZLLL = new C1733260v61(0, null, null, null, null, BrandService.INSTANCE.getString("{social_brand}"), null, 447);
                    } else if (C21629519e6.LJJIL(this.l)) {
                        if (!C21629519e6.LJIJJLI(this.l) && !C21629519e6.LJIJ(this.l)) {
                            BrandService brandService = BrandService.INSTANCE;
                            brandService.getClass();
                            c1848030y58.LIZLLL = new C1733260v61(0, null, null, null, null, brandService.getString("{social_brand}", BrandService.LIZIZ), null, 447);
                        } else {
                            c1848030y58.LIZLLL = new C1733260v61(0, null, null, null, null, "喊话", null, 447);
                        }
                    }
                    c1848030y58.LJFF = linkedHashMap;
                    c1848030y58.LJI = CollectionsKt__CollectionsKt.arrayListOf("SOCIAL_MOMENT_REPLAY_SOURCE_KEY");
                    C032K.LIZ("send_message", linkedHashMap);
                    C032K.LIZ("send_message_response", linkedHashMap);
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("switch_emoji_panel", z);
                    bundle.putBoolean("is_moment_notes", c1402430mUQW.LJIIL());
                    c1848030y58.LJ = bundle;
                    c1848030y58.LJIIJJI = new C1838710xq6(0);
                    C1733260v61 c1733260v61 = new C1733260v61(0, "close_friends_moment_reply", "click_close_friends_moment_reply", null, null, null, null, 505);
                    if (C21629519e6.LJJJZ(this.l)) {
                        c1733260v61.LJI = BrandService.INSTANCE.getString("{social_brand}");
                    } else if (C21629519e6.LJJIL(this.l)) {
                        if (!C21629519e6.LJIJJLI(this.l) && !C21629519e6.LJIJ(this.l)) {
                            BrandService brandService2 = BrandService.INSTANCE;
                            brandService2.getClass();
                            c1733260v61.LJI = brandService2.getString("{social_brand}", BrandService.LIZIZ);
                        } else {
                            c1733260v61.LJI = "喊话";
                        }
                    }
                    c1848030y58.LIZLLL = c1733260v61;
                    shareService.LJJLIIIJILLIZJL(fragmentActivityActivity, c1848030y58, iMUserFromUser, new SimpleImShareCallback() { // from class: com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar.CloseFriendsBaseBottomReplyPresenter$doReply$1$3
                        @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                        public void onShareStart(SharePackage sharePackage, List<? extends IMContact> contractList) {
                            Intrinsics.checkNotNullParameter(contractList, "contractList");
                            final CloseFriendsBaseBottomReplyPresenter closeFriendsBaseBottomReplyPresenter = this;
                            final Aweme aweme5 = aweme2;
                            closeFriendsBaseBottomReplyPresenter.getClass();
                            ThreadUtils.LIZJ(500L, new Runnable() { // from class: X.0mV8
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    FragmentActivity fragmentActivityActivity2 = closeFriendsBaseBottomReplyPresenter.getQContext().activity();
                                    if (!fragmentActivityActivity2.isFinishing() && !fragmentActivityActivity2.isDestroyed()) {
                                        CloseFriendsBaseBottomReplyPresenter closeFriendsBaseBottomReplyPresenter2 = closeFriendsBaseBottomReplyPresenter;
                                        Aweme aweme6 = aweme5;
                                        closeFriendsBaseBottomReplyPresenter2.getClass();
                                        User author4 = aweme6.getAuthor();
                                        if (author4 != null) {
                                            String strLIZIZ = UserNameUtils.LIZIZ(author4, "");
                                            C194945118q c194945118qLJIIIZ = MomentUtilsInnerKt.LJIIIZ(closeFriendsBaseBottomReplyPresenter2.a0(), closeFriendsBaseBottomReplyPresenter2.getQContext().activity());
                                            c194945118qLJIIIZ.LJIJJLI = false;
                                            c194945118qLJIIIZ.LIZIZ(R.drawable.__res_0x7f081d9d);
                                            Drawable drawable = ContextCompat.getDrawable(c194945118qLJIIIZ.LIZ, R.drawable.__res_0x7f081d9c);
                                            if (drawable != null) {
                                                c194945118qLJIIIZ.LJII = drawable;
                                            }
                                            String string3 = closeFriendsBaseBottomReplyPresenter2.getQContext().context().getString(R.string.__res_0x7f112d7d, strLIZIZ);
                                            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                            c194945118qLJIIIZ.LJ = string3;
                                            String string4 = closeFriendsBaseBottomReplyPresenter2.getQContext().context().getString(R.string.__res_0x7f112d5c);
                                            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                                            c194945118qLJIIIZ.LJIIIIZZ = string4;
                                            C194946118r c194946118r = new C194946118r(c194945118qLJIIIZ);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c194946118r.LIZJ, new ACListenerS25S0300000_24(closeFriendsBaseBottomReplyPresenter2, author4, aweme6, 4));
                                            c194946118r.LIZIZ();
                                        }
                                    }
                                }
                            });
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                        public void onShareSuccess(SharePackage sharePackage, boolean z2) {
                            long jLongValue2;
                            MutableLiveData<C1402170mU0> mutableLiveData;
                            QArchLiveData<Long> qArchLiveData2;
                            Long value2;
                            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                            C1402430mUQ c1402430mUQ = c1402430mUQW;
                            String enterFrom = this.d.LJJ().getEnterFrom();
                            String enterFrom2 = this.d.LJJ().getEnterFrom();
                            C1401650mTA c1401650mTA = this.a.LIZIZ;
                            if (c1401650mTA != null && (qArchLiveData2 = c1401650mTA.h) != null && (value2 = qArchLiveData2.getValue()) != null) {
                                jLongValue2 = value2.longValue();
                            } else {
                                jLongValue2 = -1;
                            }
                            C1402410mUO.LJIILIIL(c1402430mUQ, "close_friends_moment_reply", enterFrom, enterFrom2, Long.valueOf(jLongValue2), "bar");
                            C1402160mTz c1402160mTzLIZ = C1402150mTy.LIZ(this.d.fragment.getActivity());
                            if (c1402160mTzLIZ != null && (mutableLiveData = c1402160mTzLIZ.a) != null) {
                                mutableLiveData.setValue(new C1402170mU0(0, "closeInteractSendMessage", true, false));
                            }
                        }
                    });
                    String str5 = this.j;
                    String enterFrom = this.d.LJJ().getEnterFrom();
                    String enterFrom2 = this.d.LJJ().getEnterFrom();
                    C1401650mTA c1401650mTA = this.a.LIZIZ;
                    if (c1401650mTA != null && (qArchLiveData = c1401650mTA.h) != null && (value = qArchLiveData.getValue()) != null) {
                        jLongValue = value.longValue();
                    } else {
                        jLongValue = -1;
                    }
                    Long lValueOf = Long.valueOf(jLongValue);
                    IExternalConversationService conversationService = IMProxy.get().getConversationService();
                    Aweme aweme5 = c1402430mUQW.LIZ;
                    if (aweme5 != null) {
                        authorUid = aweme5.getAuthorUid();
                    } else {
                        authorUid = null;
                    }
                    String strLJIJJ = conversationService.LJIJJ(authorUid);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", str5);
                    Aweme aweme6 = c1402430mUQW.LIZ;
                    if (aweme6 != null) {
                        authorUid2 = aweme6.getAuthorUid();
                    } else {
                        authorUid2 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("to_user_id", authorUid2);
                    eventMapBuilderNewBuilder.appendParam("conversation_id", strLJIJJ);
                    eventMapBuilderNewBuilder.appendParam("chat_type", "private");
                    Aweme aweme7 = c1402430mUQW.LIZ;
                    if (aweme7 != null && (author2 = aweme7.getAuthor()) != null && (string2 = Integer.valueOf(author2.getFollowStatus()).toString()) != null) {
                        str3 = string2;
                    }
                    eventMapBuilderNewBuilder.appendParam("relation_tag", str3);
                    Aweme aweme8 = c1402430mUQW.LIZ;
                    if (aweme8 != null) {
                        authorUid3 = aweme8.getAuthorUid();
                    } else {
                        authorUid3 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("close_friends_relation_tag", C1402410mUO.LIZ(authorUid3));
                    Aweme aweme9 = c1402430mUQW.LIZ;
                    if (aweme9 != null) {
                        awemeType = aweme9.getAwemeType();
                    } else {
                        awemeType = 122;
                    }
                    eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
                    eventMapBuilderNewBuilder.appendParam("moment_type", c1402430mUQW.LJ());
                    eventMapBuilderNewBuilder.appendParam("click_place", "bar");
                    if (Intrinsics.areEqual(enterFrom, "exchange_photo_detail_masked") || Intrinsics.areEqual(enterFrom, "exchange_photo_detail")) {
                        str4 = "chat";
                    }
                    eventMapBuilderNewBuilder.appendParam("previous_enter_from", str4);
                    if (enterFrom2 != null) {
                        eventMapBuilderNewBuilder.appendParam("moment_enter_from", enterFrom2);
                    }
                    eventMapBuilderNewBuilder.appendParam("moment_publish_days", lValueOf);
                    eventMapBuilderNewBuilder.appendParam("privacy_status", C1402410mUO.LIZLLL(c1402430mUQW.LIZ));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_moment_message", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "sendMomentClickReplyMob", "(Lcom/ss/android/ugc/aweme/closefriends/moment/model/MomentModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "0");
                }
            }
            MomentUtilsInnerKt.LJIILIIL();
            return;
        }
        UIUtils.displayToast(UGFileUtilsKt.getContext(), R.string.__res_0x7f117386);
    }
}
