package com.ss.android.ugc.aweme.feed.bottombar.operation;

import X.AbstractC550300LbN;
import X.C1079780e61;
import X.C1318760kJT;
import X.C1733260v61;
import X.C1752380var;
import X.C1848030y58;
import X.C21629519e6;
import X.C404380Fmb;
import X.InterfaceC1733310v66;
import X.InterfaceC1854150yF0;
import X.InterfaceC550250LbI;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.exp.BottomTabHeightOptimizeExp;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.UIParams;
import com.ss.android.ugc.aweme.im.service.service.IExternalConversationService;
import com.ss.android.ugc.aweme.im.service.service.IExternalMiscService;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.im.service.service.IImShareServiceKt;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes18.dex */
public final class StoryReplyBottomView extends AbstractC550300LbN {
    @Override // X.AbstractC550510Lbi
    public final void LJIIIIZZ(C1318760kJT c1318760kJT) {
    }

    @Override // X.AbstractC550510Lbi
    public final void LJIIIZ() {
    }

    @Override // X.AbstractC550300LbN
    public final boolean LJIIZILJ() {
        return false;
    }

    @Override // X.AbstractC550300LbN
    public final void onShow() {
        LJIILJJIL().setAlpha(1.0f);
    }

    @Override // X.AbstractC550300LbN
    public final void LJIJI() {
        if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL() && C21629519e6.LJIJI(this.a)) {
            EventBusWrapper.unregister(this);
        }
    }

    public final String LJJII() {
        String aid;
        Aweme aweme = this.a;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("story_bottom_reply_");
            sb.append(aid);
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    public final void LJJIII() {
        if (!C21629519e6.LJIJI(this.a)) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(LJJIFFI());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("moment_send_message", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.bottombar.operation.StoryReplyBottomView", "com.ss.android.ugc.aweme.feed.bottombar.operation.StoryReplyBottomView", "mobSendSuccess", "()V", "0");
    }

    public final Map<String, String> LJJIFFI() {
        String authorUid;
        String authorUid2;
        String string;
        int awemeType;
        String previousPage;
        String enterFrom;
        String groupIdForMob;
        String authorUid3;
        FeedParam feedParamLJJIL;
        FeedParam feedParamLJJIL2;
        User author;
        HashMap map = new HashMap();
        map.put("enter_from", "chat");
        map.put("enter_chat_from", "close_friends_moment");
        map.put("enter_method", "click_message");
        map.put("click_place", "bar");
        Aweme aweme = this.a;
        String str = "";
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        map.put("to_user_id", authorUid);
        IExternalConversationService conversationService = IMProxy.get().getConversationService();
        Aweme aweme2 = this.a;
        if (aweme2 != null) {
            authorUid2 = aweme2.getAuthorUid();
        } else {
            authorUid2 = null;
        }
        String strLJIJJ = conversationService.LJIJJ(authorUid2);
        if (strLJIJJ == null) {
            strLJIJJ = "";
        }
        map.put("conversation_id", strLJIJJ);
        Aweme aweme3 = this.a;
        if (aweme3 == null || (author = aweme3.getAuthor()) == null || (string = Integer.valueOf(author.getFollowStatus()).toString()) == null) {
            string = "";
        }
        map.put("relation_tag", string);
        Aweme aweme4 = this.a;
        if (aweme4 != null) {
            awemeType = aweme4.getAwemeType();
        } else {
            awemeType = 122;
        }
        map.put("aweme_type", String.valueOf(awemeType));
        map.put("moment_type", C21629519e6.LJI(this.a));
        InterfaceC550250LbI interfaceC550250LbI = this.i;
        if (interfaceC550250LbI == null || (feedParamLJJIL2 = interfaceC550250LbI.LJJIL()) == null || (previousPage = feedParamLJJIL2.getPreviousPage()) == null) {
            previousPage = "";
        }
        map.put("previous_enter_from", previousPage);
        InterfaceC550250LbI interfaceC550250LbI2 = this.i;
        if (interfaceC550250LbI2 == null || (feedParamLJJIL = interfaceC550250LbI2.LJJIL()) == null || (enterFrom = feedParamLJJIL.getEnterFrom()) == null) {
            enterFrom = "";
        }
        map.put("moment_enter_from", enterFrom);
        Aweme aweme5 = this.a;
        if (aweme5 == null || (groupIdForMob = aweme5.getGroupIdForMob()) == null) {
            groupIdForMob = "";
        }
        map.put("group_id", groupIdForMob);
        Aweme aweme6 = this.a;
        if (aweme6 != null && (authorUid3 = aweme6.getAuthorUid()) != null) {
            str = authorUid3;
        }
        map.put("author_id", str);
        map.put("is_moment", C404380Fmb.LJFF(C21629519e6.LJJIL(this.a)));
        map.put("is_new_story", C404380Fmb.LJFF(C21629519e6.LJJJZ(this.a)));
        return map;
    }

    @Subscribe
    public final void onShareSuccess(C1079780e61 shareSuccessEvent) {
        Intrinsics.checkNotNullParameter(shareSuccessEvent, "shareSuccessEvent");
        if (Intrinsics.areEqual(shareSuccessEvent.LIZ, LJJII())) {
            LJJIII();
        }
    }

    @Override // X.AbstractC550510Lbi
    public final void LJII(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oda);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        LJJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v1z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        View viewLJIILL = LJIILL();
        if (viewLJIILL != null) {
            IMExtKt.setHeight(viewLJIILL, ECDensityUtil.INSTANCE.getDp(Integer.valueOf(BottomTabHeightOptimizeExp.LIZ())));
        }
    }

    @Override // X.AbstractC550510Lbi
    public final void LJI(VideoItemParams videoItemParams) {
        super.LJI(videoItemParams);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.e, R.id.hma);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2039));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.e, R.id.msg_et);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 2040));
        }
        if (this.f1653m) {
            if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL() && C21629519e6.LJIJI(this.a)) {
                EventBusWrapper.register(this);
            }
            this.f1653m = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryReplyBottomView(View view, InterfaceC550250LbI managerContext) {
        super(view, managerContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
    }

    public final void LJJIIJ(Context context, boolean z) {
        FragmentActivity fragmentActivityLJIILIIL;
        User author;
        InterfaceC1854150yF0 feedService;
        UIParams uIParamsLJIIIIZZ;
        IIMService iIMService;
        IExternalShareService shareService;
        InterfaceC1733310v66 interfaceC1733310v66LJZL;
        C1752380var c1752380var;
        String str;
        IExternalMiscService miscService;
        Aweme aweme = this.a;
        if (aweme == null || (fragmentActivityLJIILIIL = LJIILIIL(this.d)) == null || (author = aweme.getAuthor()) == null) {
            return;
        }
        IIMService iIMService2 = IMProxy.get();
        if (iIMService2 != null && (miscService = iIMService2.getMiscService()) != null) {
            miscService.setLastGroupId(aweme.getAid(), aweme.getAuthorUid(), "fast_reply");
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("switch_emoji_panel", z);
        if (C21629519e6.LJIJI(aweme)) {
            bundle.putBoolean("is_moment_notes", C21629519e6.LJIJJLI(aweme));
        }
        IIMService iIMService3 = IMProxy.get();
        if (iIMService3 != null && (feedService = iIMService3.getFeedService()) != null && (uIParamsLJIIIIZZ = feedService.LJIIIIZZ(context, aweme)) != null && (iIMService = IMProxy.get()) != null && (shareService = iIMService.getShareService()) != null && (interfaceC1733310v66LJZL = shareService.LJZL(1)) != null) {
            if (C21629519e6.LJIJI(this.a)) {
                c1752380var = new C1752380var(interfaceC1733310v66LJZL, 1, 1);
            } else {
                c1752380var = new C1752380var(interfaceC1733310v66LJZL);
            }
            C1848030y58 c1848030y58 = new C1848030y58(aweme, uIParamsLJIIIIZZ, c1752380var);
            if (IMProxy.get().getExperimentService().LLIIIZ()) {
                c1848030y58.LJIILIIL = true;
                c1848030y58.LJIILJJIL = this.b;
            }
            IMUser iMUserFromUser = IMUser.Companion.fromUser(author);
            c1848030y58.LJFF = LJJIFFI();
            c1848030y58.LJIIIZ = LJJIFFI();
            c1848030y58.LJIIJ = LJJIFFI();
            if (C21629519e6.LJJJZ(this.a)) {
                c1848030y58.LIZLLL = new C1733260v61(0, null, null, null, null, BrandService.INSTANCE.getString("{social_brand}"), null, 447);
            } else if (C21629519e6.LJJIL(this.a)) {
                if (!C21629519e6.LJIJJLI(this.a) && !C21629519e6.LJIJ(this.a)) {
                    BrandService brandService = BrandService.INSTANCE;
                    brandService.getClass();
                    c1848030y58.LIZLLL = new C1733260v61(0, null, null, null, null, brandService.getString("{social_brand}", BrandService.LIZIZ), null, 447);
                } else {
                    c1848030y58.LIZLLL = new C1733260v61(0, null, null, null, null, "喊话", null, 447);
                }
            }
            c1848030y58.LJ = bundle;
            if (C21629519e6.LJIJI(aweme)) {
                c1848030y58.LJIIIIZZ = LJJII();
            }
            IMProxy.get().getShareService().LJJLIIIJILLIZJL(fragmentActivityLJIILIIL, c1848030y58, iMUserFromUser, new IImShareCallback() { // from class: com.ss.android.ugc.aweme.feed.bottombar.operation.StoryReplyBottomView$showMessagePanel$1
                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onContactSelect(IMContact iMContact) {
                    IImShareCallback.DefaultImpls.onContactSelect(this, iMContact);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareResult(boolean z2) {
                    IImShareCallback.DefaultImpls.onShareResult(this, z2);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public boolean onPreShare(SharePackage sharePackage) {
                    return IImShareCallback.DefaultImpls.onPreShare(this, sharePackage);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareCancel(SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareFailed(SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onChannelShare(String str2, SharePackage sharePackage) {
                    IImShareCallback.DefaultImpls.onChannelShare(this, str2, sharePackage);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onDataNotReady(SharePackage sharePackage, Function1<? super SharePackage, Unit> function1) {
                    IImShareCallback.DefaultImpls.onDataNotReady(this, sharePackage, function1);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareComplete(SharePackage sharePackage, List<? extends IMContact> list) {
                    IImShareCallback.DefaultImpls.onShareComplete(this, sharePackage, list);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareSuccessWithSingleUser(SharePackage sharePackage, IMContact iMContact) {
                    IImShareCallback.DefaultImpls.onShareSuccessWithSingleUser(this, sharePackage, iMContact);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareSuccessWithUser(SharePackage sharePackage, List<? extends IMContact> list) {
                    IImShareCallback.DefaultImpls.onShareSuccessWithUser(this, sharePackage, list);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareSuccess(SharePackage sharePackage, boolean z2) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    this.this$0.LJJIII();
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareStart(SharePackage sharePackage, List<? extends IMContact> contractList) {
                    Intrinsics.checkNotNullParameter(contractList, "contractList");
                    IImShareCallback.DefaultImpls.onShareStart(this, sharePackage, contractList);
                    if (sharePackage != null) {
                        IImShareServiceKt.appendSendMsgParams(sharePackage, this.this$0.LJJIFFI());
                        IImShareServiceKt.appendSendMsgResponseParams(sharePackage, this.this$0.LJJIFFI());
                    }
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onDismiss(Long l, SharePackage sharePackage, Context context2) {
                    IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context2);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onPanelHeadClick(boolean z2, IMContact iMContact, String str2) {
                    IImShareCallback.DefaultImpls.onPanelHeadClick(this, z2, iMContact, str2);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onSendMessageSuccess(Conversation conversation, Message message, SharePackage sharePackage) {
                    IImShareCallback.DefaultImpls.onSendMessageSuccess(this, conversation, message, sharePackage);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareFailedWithUser(SharePackage sharePackage, List<? extends IMContact> list, IMError iMError) {
                    IImShareCallback.DefaultImpls.onShareFailedWithUser(this, sharePackage, list, iMError);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onSendMessageFailed(Conversation conversation, Message message, IMError iMError, SharePackage sharePackage) {
                    IImShareCallback.DefaultImpls.onSendMessageFailed(this, conversation, message, iMError, sharePackage);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onChannelShare(String str2, boolean z2, SharePackage sharePackage, Context context2) {
                    IImShareCallback.DefaultImpls.onChannelShare(this, str2, z2, sharePackage, context2);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onDismiss(Long l, SharePackage sharePackage, Context context2, Bundle bundle2) {
                    IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context2, bundle2);
                }
            });
            if (C21629519e6.LJIJI(this.a)) {
                str = "click_moment_message";
            } else {
                str = "story_send_message";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Map<String, String> mapLJJIFFI = LJJIFFI();
            ((HashMap) mapLJJIFFI).put("enter_from", this.b);
            eventMapBuilderNewBuilder.appendParam(mapLJJIFFI);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.bottombar.operation.StoryReplyBottomView", "com.ss.android.ugc.aweme.feed.bottombar.operation.StoryReplyBottomView", "mobMessageClick", "()V", "0");
        }
    }
}
