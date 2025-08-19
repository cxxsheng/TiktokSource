package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.liveadvancedannounce;

import X.C05I4;
import X.C0FEA;
import X.C0MFG;
import X.C0MFH;
import X.C0MYS;
import X.C1722340uoP;
import X.C1745320vPT;
import X.C1831510xeU;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C20550915My;
import X.C20847116bC;
import X.C2249621Cub;
import X.C2249661Cuf;
import X.C2249671Cug;
import X.C559630LqQ;
import X.C571090MLg;
import X.InterfaceC581950MlK;
import Y.ACListenerS45S0100000_8;
import Y.ACListenerS84S0100000_48;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.view.SmartAvatarBorderView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.liveadvancedannounce.LiveAdvancedAnnounceCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.api.LiveAdvancedNoticeApi;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.ImAdvancedNoticeStatusResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.LiveAnnouncementStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.SubscribeInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.WebcastAnnouncementInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LiveAdvancedNoticeContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.ALambdaS984S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

@Deprecated(message = "已下线，待删码")
/* loaded from: classes44.dex */
public final class LiveAdvancedAnnounceCellUI extends AbsCellUI<LiveAdvancedAnnounceState> {
    public static final C2249671Cug Companion = new Object() { // from class: X.1Cug
    };
    public long appointmentId;
    public LiveAdvancedNoticeContent content;
    public Conversation conversation;
    public Message currentMessage;
    public View devider;
    public boolean isSelfMessage;
    public boolean isSender;
    public Message lastMsg;
    public DmtTextView liveDisableStatusTv;
    public TextView liveMessageContentTv;
    public AvatarImageView livingAvatarIv;
    public LottieAnimationView livingPlaying;
    public ConstraintLayout livingWrapperCl;
    public Message message;
    public TextView messageTitleTv;
    public C2249621Cub noticeCache;
    public DmtTextView subscribeBtnTv;
    public ConstraintLayout subscriberCl;
    public TextView subscriberCountTv;
    public ConstraintLayout subscriberWrapper;
    public final String TAG = "LiveAdvancedAnnounceViewHolder";
    public final Lazy mRecyclerView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 444));
    public final Lazy dynamicGradientDrawable$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 443));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    private final void bindMsgChange() {
        this.noticeCache = new C2249621Cub();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    private final void bindLivingRoomOwnerAvatarIv() {
        ConversationExtKt.LJJIJIIJI(this.conversation, new ALambdaS984S0100000_48(this, 21));
    }

    private final C1722340uoP getDynamicGradientDrawable() {
        return (C1722340uoP) this.dynamicGradientDrawable$delegate.getValue();
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    private final String getPushOpenType() {
        return PlatformAbility.LIZIZ.getLive().LJIIIIZZ();
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    public final RecyclerView getMRecyclerView() {
        return (RecyclerView) this.mRecyclerView$delegate.getValue();
    }

    private final boolean isFinalStatus() {
        C2249621Cub c2249621Cub = this.noticeCache;
        if (c2249621Cub == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noticeCache");
            c2249621Cub = null;
        }
        ImAdvancedNoticeStatusResponse imAdvancedNoticeStatusResponse = c2249621Cub.LIZ;
        if (imAdvancedNoticeStatusResponse != null) {
            return imAdvancedNoticeStatusResponse.LJJLIIJ();
        }
        return false;
    }

    public final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(LiveAdvancedAnnounceCellLogic.class);
        }
        return null;
    }

    public final void setOnClickListener() {
        ACListenerS84S0100000_48 aCListenerS84S0100000_48 = new ACListenerS84S0100000_48(this, 5);
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(aCListenerS84S0100000_48, 31);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
        DmtTextView dmtTextView = this.subscribeBtnTv;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subscribeBtnTv");
            dmtTextView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS45S0100000_8(this, 17));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
        if (!this.isSender) {
            C2249621Cub c2249621Cub = this.noticeCache;
            Integer status = null;
            if (c2249621Cub == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noticeCache");
                c2249621Cub = null;
            }
            if (c2249621Cub.LIZ != null) {
                String conversationId = getCurrentMessage().getConversationId();
                C2249621Cub c2249621Cub2 = this.noticeCache;
                if (c2249621Cub2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noticeCache");
                    c2249621Cub2 = null;
                }
                ImAdvancedNoticeStatusResponse imAdvancedNoticeStatusResponse = c2249621Cub2.LIZ;
                if (imAdvancedNoticeStatusResponse != null) {
                    status = imAdvancedNoticeStatusResponse.getStatus();
                }
                int status2 = LiveAnnouncementStatus.StatusLiving.getStatus();
                if (status != null && status.intValue() == status2) {
                    i = 2;
                } else {
                    int status3 = LiveAnnouncementStatus.StatusNormal.getStatus();
                    if (status != null && status.intValue() == status3) {
                        i = 1;
                    }
                    mobLiveAnnounceCardEvent("livesdk_live_announce_card_show");
                }
                C1854550yFe.LJLILLLLZI(i, conversationId, String.valueOf(getCurrentMessage().getSender()));
                mobLiveAnnounceCardEvent("livesdk_live_announce_card_show");
            }
        }
    }

    public final void updateAnnouncementStatusNotWannaSee() {
        Integer subscribeCount;
        SubscribeInfo subscribeInfoLJJLIIIJLLLLLLLZ;
        int iIntValue;
        Integer subscribeCount2;
        C2249621Cub c2249621Cub = this.noticeCache;
        if (c2249621Cub == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noticeCache");
            c2249621Cub = null;
        }
        ImAdvancedNoticeStatusResponse imAdvancedNoticeStatusResponse = c2249621Cub.LIZ;
        if (imAdvancedNoticeStatusResponse != null) {
            SubscribeInfo subscribeInfoLJJLIIIJLLLLLLLZ2 = imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ();
            if (subscribeInfoLJJLIIIJLLLLLLLZ2 != null) {
                subscribeInfoLJJLIIIJLLLLLLLZ2.setSubscribeStatus(0);
            }
            SubscribeInfo subscribeInfoLJJLIIIJLLLLLLLZ3 = imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ();
            if (subscribeInfoLJJLIIIJLLLLLLLZ3 != null) {
                SubscribeInfo subscribeInfoLJJLIIIJLLLLLLLZ4 = imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ();
                if (subscribeInfoLJJLIIIJLLLLLLLZ4 != null && (subscribeCount2 = subscribeInfoLJJLIIIJLLLLLLLZ4.getSubscribeCount()) != null) {
                    iIntValue = subscribeCount2.intValue();
                } else {
                    iIntValue = 1;
                }
                subscribeInfoLJJLIIIJLLLLLLLZ3.setSubscribeCount(Integer.valueOf(iIntValue - 1));
            }
            SubscribeInfo subscribeInfoLJJLIIIJLLLLLLLZ5 = imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ();
            if (subscribeInfoLJJLIIIJLLLLLLLZ5 != null && (subscribeCount = subscribeInfoLJJLIIIJLLLLLLLZ5.getSubscribeCount()) != null && subscribeCount.intValue() < 0 && (subscribeInfoLJJLIIIJLLLLLLLZ = imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ()) != null) {
                subscribeInfoLJJLIIIJLLLLLLLZ.setSubscribeCount(0);
            }
            C20847116bC.LIZIZ(imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ());
            updateMsgLocalExt(imAdvancedNoticeStatusResponse);
            refreshSubscriberUI(imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ(), null);
        }
    }

    public final void updateAnnouncementStatusWannaSee() {
        int iIntValue;
        Integer subscribeCount;
        C2249621Cub c2249621Cub = this.noticeCache;
        if (c2249621Cub == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noticeCache");
            c2249621Cub = null;
        }
        ImAdvancedNoticeStatusResponse imAdvancedNoticeStatusResponse = c2249621Cub.LIZ;
        if (imAdvancedNoticeStatusResponse != null) {
            SubscribeInfo subscribeInfoLJJLIIIJLLLLLLLZ = imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ();
            if (subscribeInfoLJJLIIIJLLLLLLLZ != null) {
                subscribeInfoLJJLIIIJLLLLLLLZ.setSubscribeStatus(1);
            }
            SubscribeInfo subscribeInfoLJJLIIIJLLLLLLLZ2 = imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ();
            if (subscribeInfoLJJLIIIJLLLLLLLZ2 != null) {
                SubscribeInfo subscribeInfoLJJLIIIJLLLLLLLZ3 = imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ();
                if (subscribeInfoLJJLIIIJLLLLLLLZ3 != null && (subscribeCount = subscribeInfoLJJLIIIJLLLLLLLZ3.getSubscribeCount()) != null) {
                    iIntValue = subscribeCount.intValue();
                } else {
                    iIntValue = 0;
                }
                subscribeInfoLJJLIIIJLLLLLLLZ2.setSubscribeCount(Integer.valueOf(iIntValue + 1));
            }
            C20847116bC.LIZJ(imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ());
            updateMsgLocalExt(imAdvancedNoticeStatusResponse);
            refreshSubscriberUI(imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ(), null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bindStatusBar() {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.liveadvancedannounce.LiveAdvancedAnnounceCellUI.bindStatusBar():void");
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    private final boolean thisMessageIsTooOld(Long l) {
        if (l == null || l.longValue() == 0 || System.currentTimeMillis() - l.longValue() <= 86400000) {
            return false;
        }
        return true;
    }

    public final ImAdvancedNoticeStatusResponse convertAvatarUrlsOnOrigin(ImAdvancedNoticeStatusResponse imAdvancedNoticeStatusResponse) {
        SubscribeInfo subscribeInfoLJJLIIIJLLLLLLLZ = imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ();
        if (subscribeInfoLJJLIIIJLLLLLLLZ != null) {
            subscribeInfoLJJLIIIJLLLLLLLZ.setLocalAvatarUrl(C20847116bC.LIZ(subscribeInfoLJJLIIIJLLLLLLLZ.getSubscribeList()));
        }
        return imAdvancedNoticeStatusResponse;
    }

    private final void bindContent(LiveAdvancedNoticeContent liveAdvancedNoticeContent) {
        TextView textView = this.liveMessageContentTv;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveMessageContentTv");
            textView = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("直播时间：");
        sb.append(LiveAdvancedNoticeContent.Companion.toDisplayTime(liveAdvancedNoticeContent.getScheduleTime()));
        sb.append('\n');
        sb.append(liveAdvancedNoticeContent.getContent());
        textView.setText(StringBuilderCache.release(sb));
    }

    private final String convertAvatarUrlsCombineStr(List<String> list) {
        if (list != null && !list.isEmpty()) {
            int size = 4;
            if (list.size() < 4) {
                size = list.size();
            }
            return CollectionsKt___CollectionsKt.joinToString$default(list.subList(0, size), ";", null, null, 0, null, null, 62, null);
        }
        return null;
    }

    public final void makeStatusFinalAndSolid(LiveAnnouncementStatus liveAnnouncementStatus) {
        C2249621Cub c2249621Cub = this.noticeCache;
        if (c2249621Cub == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noticeCache");
            c2249621Cub = null;
        }
        ImAdvancedNoticeStatusResponse imAdvancedNoticeStatusResponse = c2249621Cub.LIZ;
        if (imAdvancedNoticeStatusResponse != null) {
            imAdvancedNoticeStatusResponse.LJJLJLI(Integer.valueOf(liveAnnouncementStatus.getStatus()));
            imAdvancedNoticeStatusResponse.LJJLL(null);
            imAdvancedNoticeStatusResponse.LJJLJ(null);
        }
        Message message = this.message;
        if (message != null) {
            message.addLocalExt("ext_is_final", ProfileManager.VERSION);
            message.addLocalExt("ext_status", String.valueOf(liveAnnouncementStatus.getStatus()));
            message.addLocalExt("ext_status_desc", liveAnnouncementStatus.getDesc());
            message.clearLocalExt("ext_subscriber_count");
            message.clearLocalExt("ext_subscriber_avatar_urls");
            message.clearLocalExt("ext_subscribe_status");
            message.clearLocalExt("ext_room_id");
            MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
            IRequestListener<Message> iRequestListener = new IRequestListener<Message>() { // from class: X.1Cui
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Message message2) {
                    IMLog.i(this.a.TAG, "makeStatusFinalAndSolid success");
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    Integer numValueOf;
                    String statusMsg;
                    String logId;
                    String str = this.a.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("makeStatusFinalAndSolid fail!:code:");
                    String checkMsg = null;
                    if (iMError != null) {
                        numValueOf = Integer.valueOf(iMError.getCode());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(", statusMsg: ");
                    if (iMError != null) {
                        statusMsg = iMError.getStatusMsg();
                    } else {
                        statusMsg = null;
                    }
                    sb.append(statusMsg);
                    sb.append(", logId: ");
                    if (iMError != null) {
                        logId = iMError.getLogId();
                    } else {
                        logId = null;
                    }
                    sb.append(logId);
                    sb.append(", checkMsg: ");
                    if (iMError != null) {
                        checkMsg = iMError.getCheckMsg();
                    }
                    sb.append(checkMsg);
                    IMLog.e(str, StringBuilderCache.release(sb));
                }
            };
            UpdateMessageParam.LJIIIIZZ.getClass();
            messageOperatorImplLIZ.LJIILIIL(message, iRequestListener, UpdateMessageParam.LJIIJJI);
        }
    }

    private final ImAdvancedNoticeStatusResponse generateLocalStatusFromLocalExt(Message message) {
        int status;
        Long longOrNull;
        int iIntValue;
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        Map<String, String> localExt = message.getLocalExt();
        String str = localExt.get("ext_status");
        if (str != null && (intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            status = intOrNull3.intValue();
        } else {
            status = LiveAnnouncementStatus.StatusNormal.getStatus();
        }
        String str2 = localExt.get("ext_room_id");
        List listSplit$default = null;
        if (str2 != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2);
        } else {
            longOrNull = null;
        }
        String str3 = localExt.get("ext_subscriber_count");
        int iIntValue2 = 0;
        if (str3 != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str3)) != null) {
            iIntValue = intOrNull2.intValue();
        } else {
            iIntValue = 0;
        }
        String str4 = localExt.get("ext_subscriber_avatar_urls");
        if (str4 != null && StringUtilKt.isNotNullOrEmpty(str4) && (!StringsKt__StringsKt.split$default((CharSequence) str4, new String[]{";"}, false, 0, 6, (Object) null).isEmpty())) {
            listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str4, new String[]{";"}, false, 0, 6, (Object) null);
        }
        String str5 = localExt.get("ext_subscribe_status");
        if (str5 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str5)) != null) {
            iIntValue2 = intOrNull.intValue();
        }
        return C2249661Cuf.LIZ(status, longOrNull, iIntValue, listSplit$default, Integer.valueOf(iIntValue2));
    }

    private final void updateContentBg(Message message) {
        if (message == null) {
            return;
        }
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.isSelfMessage);
        if (this.isSelfMessage) {
            View contentView = getMHolderContext().getContentView();
            if (contentView != null) {
                contentView.setBackground(getDynamicGradientDrawable());
            }
        } else {
            View contentView2 = getMHolderContext().getContentView();
            if (contentView2 != null) {
                contentView2.setBackgroundResource(c0mysLIZ.LJIIJ);
            }
        }
        TextView textView = this.messageTitleTv;
        DmtTextView dmtTextView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageTitleTv");
            textView = null;
        }
        TextView textView2 = this.messageTitleTv;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageTitleTv");
            textView2 = null;
        }
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView2.getContext(), c0mysLIZ.LIZLLL));
        View view = this.devider;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("devider");
            view = null;
        }
        view.setBackgroundResource(c0mysLIZ.LJIL);
        TextView textView3 = this.liveMessageContentTv;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveMessageContentTv");
            textView3 = null;
        }
        TextView textView4 = this.liveMessageContentTv;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveMessageContentTv");
            textView4 = null;
        }
        textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView4.getContext(), c0mysLIZ.LIZLLL));
        TextView textView5 = this.subscriberCountTv;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subscriberCountTv");
            textView5 = null;
        }
        TextView textView6 = this.subscriberCountTv;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subscriberCountTv");
            textView6 = null;
        }
        textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView6.getContext(), c0mysLIZ.LJJ));
        DmtTextView dmtTextView2 = this.liveDisableStatusTv;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveDisableStatusTv");
            dmtTextView2 = null;
        }
        DmtTextView dmtTextView3 = this.liveDisableStatusTv;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveDisableStatusTv");
            dmtTextView3 = null;
        }
        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), c0mysLIZ.LJJI));
        DmtTextView dmtTextView4 = this.liveDisableStatusTv;
        if (dmtTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveDisableStatusTv");
        } else {
            dmtTextView = dmtTextView4;
        }
        dmtTextView.setBackgroundResource(c0mysLIZ.LJJII);
    }

    public final void mobLiveAnnounceCardEvent(String str) {
        Object contentObj;
        LiveAdvancedNoticeContent liveAdvancedNoticeContent;
        long owner;
        boolean z;
        String str2;
        String string;
        Long announcementId;
        SubscribeInfo subscribeInfoLJJLIIIJLLLLLLLZ;
        Integer subscribeStatus;
        Member member;
        ConversationCoreInfo coreInfo;
        Message message = this.message;
        C2249621Cub c2249621Cub = null;
        if (message != null) {
            contentObj = message.getContentObj();
        } else {
            contentObj = null;
        }
        if (contentObj instanceof LiveAdvancedNoticeContent) {
            liveAdvancedNoticeContent = (LiveAdvancedNoticeContent) contentObj;
        } else {
            liveAdvancedNoticeContent = null;
        }
        Conversation conversation = this.conversation;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null) {
            owner = coreInfo.getOwner();
        } else {
            owner = 0;
        }
        Conversation conversation2 = this.conversation;
        if (conversation2 != null && (member = conversation2.getMember()) != null && member.getRole() == GroupRole.OWNER.getValue()) {
            z = true;
        } else {
            z = false;
        }
        String str3 = "0";
        if (!z) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        C2249621Cub c2249621Cub2 = this.noticeCache;
        if (c2249621Cub2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noticeCache");
        } else {
            c2249621Cub = c2249621Cub2;
        }
        ImAdvancedNoticeStatusResponse imAdvancedNoticeStatusResponse = c2249621Cub.LIZ;
        if (imAdvancedNoticeStatusResponse != null && (subscribeInfoLJJLIIIJLLLLLLLZ = imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ()) != null && (subscribeStatus = subscribeInfoLJJLIIIJLLLLLLLZ.getSubscribeStatus()) != null && subscribeStatus.intValue() == 0) {
            str3 = ProfileManager.VERSION;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("anchor_id", String.valueOf(owner));
        c1849320y7D.LJJIFFI("enter_from_merge", "chat");
        c1849320y7D.LJJIFFI("enter_method", "fans_group");
        if (liveAdvancedNoticeContent == null || (announcementId = liveAdvancedNoticeContent.getAnnouncementId()) == null || (string = announcementId.toString()) == null) {
            string = "";
        }
        c1849320y7D.LJJIFFI("appointment_id", string);
        c1849320y7D.LJJIFFI("push_open_type", getPushOpenType());
        c1849320y7D.LJJIFFI("is_anchor", str2);
        c1849320y7D.LJJIFFI("is_able_click", str3);
        try {
            c1849320y7D.LJJIFFI("__need_pass_other_fields__", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("int64_features", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("event_author_id", owner)))));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.liveadvancedannounce.LiveAdvancedAnnounceCellUI", "mlivann1care", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
        }
        C1866710yZG.LJFF(str, c1849320y7D.builder());
    }

    @Subscribe
    public final void onLiveAnnouncementInfoCheck(C20550915My event) {
        Integer subscribeStatus;
        Integer subscribeStatus2;
        Integer subscribeStatus3;
        SubscribeInfo subscribeInfoLJJLIIIJLLLLLLLZ;
        SubscribeInfo subscribeInfoLJJLIIIJLLLLLLLZ2;
        Integer subscribeStatus4;
        Intrinsics.checkNotNullParameter(event, "event");
        WebcastAnnouncementInfo webcastAnnouncementInfo = event.LIZ;
        Message message = this.lastMsg;
        if (message != null && webcastAnnouncementInfo.getMsgId() == message.getMsgId()) {
            C2249621Cub c2249621Cub = this.noticeCache;
            if (c2249621Cub == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noticeCache");
                c2249621Cub = null;
            }
            ImAdvancedNoticeStatusResponse imAdvancedNoticeStatusResponse = c2249621Cub.LIZ;
            if (imAdvancedNoticeStatusResponse != null) {
                Integer status = imAdvancedNoticeStatusResponse.getStatus();
                int status2 = LiveAnnouncementStatus.StatusNormal.getStatus();
                if (status != null && status.intValue() == status2 && 1 != 0) {
                    C2249621Cub c2249621Cub2 = this.noticeCache;
                    if (c2249621Cub2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("noticeCache");
                        c2249621Cub2 = null;
                    }
                    ImAdvancedNoticeStatusResponse imAdvancedNoticeStatusResponse2 = c2249621Cub2.LIZ;
                    if (imAdvancedNoticeStatusResponse2 == null || (subscribeInfoLJJLIIIJLLLLLLLZ2 = imAdvancedNoticeStatusResponse2.LJJLIIIJLLLLLLLZ()) == null || (subscribeStatus4 = subscribeInfoLJJLIIIJLLLLLLLZ2.getSubscribeStatus()) == null || subscribeStatus4.intValue() != 2) {
                        C2249621Cub c2249621Cub3 = this.noticeCache;
                        if (c2249621Cub3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("noticeCache");
                            c2249621Cub3 = null;
                        }
                        ImAdvancedNoticeStatusResponse imAdvancedNoticeStatusResponse3 = c2249621Cub3.LIZ;
                        if (imAdvancedNoticeStatusResponse3 != null && (subscribeInfoLJJLIIIJLLLLLLLZ = imAdvancedNoticeStatusResponse3.LJJLIIIJLLLLLLLZ()) != null) {
                            subscribeStatus = subscribeInfoLJJLIIIJLLLLLLLZ.getSubscribeStatus();
                        } else {
                            subscribeStatus = null;
                        }
                        SubscribeInfo subscribeInfo = webcastAnnouncementInfo.getSubscribeInfo();
                        if (subscribeInfo != null) {
                            subscribeStatus2 = subscribeInfo.getSubscribeStatus();
                        } else {
                            subscribeStatus2 = null;
                        }
                        if (!Intrinsics.areEqual(subscribeStatus, subscribeStatus2)) {
                            SubscribeInfo subscribeInfo2 = webcastAnnouncementInfo.getSubscribeInfo();
                            if (subscribeInfo2 != null && (subscribeStatus3 = subscribeInfo2.getSubscribeStatus()) != null) {
                                if (subscribeStatus3.intValue() == 1) {
                                    updateAnnouncementStatusWannaSee();
                                    return;
                                } else {
                                    updateAnnouncementStatusNotWannaSee();
                                    return;
                                }
                            }
                            return;
                        }
                    }
                }
            }
            C2249621Cub c2249621Cub4 = this.noticeCache;
            if (c2249621Cub4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noticeCache");
                c2249621Cub4 = null;
            }
            ImAdvancedNoticeStatusResponse imAdvancedNoticeStatusResponse4 = c2249621Cub4.LIZ;
            if (imAdvancedNoticeStatusResponse4 != null) {
                refreshSubscriberUI(imAdvancedNoticeStatusResponse4.LJJLIIIJLLLLLLLZ(), null);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.qsp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.messageTitleTv = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.d_r_res_0x7f0a1fe5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.devider = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.oz0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.liveMessageContentTv = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.ze__res_0x7f0aa5ea);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.subscriberWrapper = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.ze8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.subscriberCl = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.ze9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.subscriberCountTv = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.zeg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.subscribeBtnTv = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.pbe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.livingWrapperCl = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.pbd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.livingAvatarIv = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.n_z_res_0x7f0a5f46);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.livingPlaying = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.ozz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.liveDisableStatusTv = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        setOnClickListener();
    }

    public final void requestSubscribeLiving(final boolean z) {
        String str;
        long jLongValue;
        long msgId;
        long conversationShortId;
        String conversationId;
        Long longOrNull;
        mobLiveAnnounceCardEvent("livesdk_live_announce_card_click");
        C1854550yFe.LJLIL(1, getCurrentMessage().getConversationId(), String.valueOf(getCurrentMessage().getSender()));
        Message message = this.message;
        Pair[] pairArr = new Pair[1];
        if (z) {
            str = "appointment";
        } else {
            str = "cancel_appointment";
        }
        pairArr[0] = TuplesKt.to("click_type", str);
        C571090MLg.LJI(message, "enterprise_click_company_message", MapsKt__MapsKt.hashMapOf(pairArr), null, 8);
        LiveAdvancedNoticeApi.LIZ.getClass();
        LiveAdvancedNoticeApi liveAdvancedNoticeApiLIZ = LiveAdvancedNoticeApi.Companion.LIZ();
        Message message2 = this.message;
        if (message2 != null && (conversationId = message2.getConversationId()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(conversationId)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        Message message3 = this.message;
        if (message3 != null) {
            msgId = message3.getMsgId();
        } else {
            msgId = 0;
        }
        Message message4 = this.message;
        if (message4 != null) {
            conversationShortId = message4.getConversationShortId();
        } else {
            conversationShortId = 0;
        }
        C1831510xeU.LIZJ(liveAdvancedNoticeApiLIZ.subscribeLive(jLongValue, z ? 1 : 0, msgId, conversationShortId, this.appointmentId), new ApiObserver<BaseResponse>() { // from class: X.16bs
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(BaseResponse baseResponse) {
                String string;
                BaseResponse baseResponse2 = baseResponse;
                if (baseResponse2 != null && baseResponse2.status_code == 0) {
                    boolean z2 = z;
                    LiveAdvancedAnnounceCellUI liveAdvancedAnnounceCellUI = this.d;
                    if (z2) {
                        C1745020vOz.LJII(liveAdvancedAnnounceCellUI.getItemView().getContext(), R.string.__res_0x7f1143ed, 0, 12);
                        liveAdvancedAnnounceCellUI.updateAnnouncementStatusWannaSee();
                        liveAdvancedAnnounceCellUI.mobLiveAnnounceCardEvent("livesdk_live_announce_card_click_success");
                    } else {
                        liveAdvancedAnnounceCellUI.updateAnnouncementStatusNotWannaSee();
                    }
                    IMLog.i(liveAdvancedAnnounceCellUI.TAG, "requestSubscribeLiving success");
                    return;
                }
                LiveAdvancedAnnounceCellUI liveAdvancedAnnounceCellUI2 = this.d;
                if (baseResponse2 == null || (string = baseResponse2.status_msg) == null) {
                    string = liveAdvancedAnnounceCellUI2.getItemView().getContext().getString(R.string.__res_0x7f114529);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                C1745020vOz.LJIIIIZZ(liveAdvancedAnnounceCellUI2.getItemView().getContext(), string, 0, 12);
                String str2 = liveAdvancedAnnounceCellUI2.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestSubscribeLiving fail:");
                sb.append(string);
                IMLog.i(str2, StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                String string = this.d.getItemView().getContext().getString(R.string.__res_0x7f114529);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                C1745020vOz.LJIIIIZZ(this.d.getItemView().getContext(), string, 0, 12);
                String str2 = this.d.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestSubscribeLiving onError:");
                sb.append(string);
                IMLog.i(str2, StringBuilderCache.release(sb));
            }
        }, null);
    }

    public final void updateMsgLocalExt(ImAdvancedNoticeStatusResponse imAdvancedNoticeStatusResponse) {
        String string;
        List<String> localAvatarUrl;
        Integer subscribeStatus;
        String string2;
        Integer subscribeCount;
        Message message = this.message;
        if (message != null) {
            String str = "0";
            message.addLocalExt("ext_is_final", "0");
            message.addLocalExt("ext_status", String.valueOf(imAdvancedNoticeStatusResponse.LJJZ().getStatus()));
            message.addLocalExt("ext_status_desc", imAdvancedNoticeStatusResponse.LJJZ().getDesc());
            SubscribeInfo subscribeInfoLJJLIIIJLLLLLLLZ = imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ();
            if (subscribeInfoLJJLIIIJLLLLLLLZ == null || (subscribeCount = subscribeInfoLJJLIIIJLLLLLLLZ.getSubscribeCount()) == null || (string = subscribeCount.toString()) == null) {
                string = "0";
            }
            message.addLocalExt("ext_subscriber_count", string);
            SubscribeInfo subscribeInfoLJJLIIIJLLLLLLLZ2 = imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ();
            String string3 = null;
            if (subscribeInfoLJJLIIIJLLLLLLLZ2 != null) {
                localAvatarUrl = subscribeInfoLJJLIIIJLLLLLLLZ2.getLocalAvatarUrl();
            } else {
                localAvatarUrl = null;
            }
            message.addLocalExt("ext_subscriber_avatar_urls", convertAvatarUrlsCombineStr(localAvatarUrl));
            SubscribeInfo subscribeInfoLJJLIIIJLLLLLLLZ3 = imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ();
            if (subscribeInfoLJJLIIIJLLLLLLLZ3 != null && (subscribeStatus = subscribeInfoLJJLIIIJLLLLLLLZ3.getSubscribeStatus()) != null && (string2 = subscribeStatus.toString()) != null) {
                str = string2;
            }
            message.addLocalExt("ext_subscribe_status", str);
            Long lLJJLIIIJLJLI = imAdvancedNoticeStatusResponse.LJJLIIIJLJLI();
            if (lLJJLIIIJLJLI != null) {
                string3 = lLJJLIIIJLJLI.toString();
            }
            message.addLocalExt("ext_room_id", string3);
            MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
            IRequestListener<Message> iRequestListener = new IRequestListener<Message>() { // from class: X.1Cuk
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Message message2) {
                    IMLog.i(this.a.TAG, "updateMsgLocalExt success");
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    Integer numValueOf;
                    String statusMsg;
                    String logId;
                    String str2 = this.a.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updateMsgLocalExt fail!:code:");
                    String checkMsg = null;
                    if (iMError != null) {
                        numValueOf = Integer.valueOf(iMError.getCode());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(", statusMsg: ");
                    if (iMError != null) {
                        statusMsg = iMError.getStatusMsg();
                    } else {
                        statusMsg = null;
                    }
                    sb.append(statusMsg);
                    sb.append(", logId: ");
                    if (iMError != null) {
                        logId = iMError.getLogId();
                    } else {
                        logId = null;
                    }
                    sb.append(logId);
                    sb.append(", checkMsg: ");
                    if (iMError != null) {
                        checkMsg = iMError.getCheckMsg();
                    }
                    sb.append(checkMsg);
                    IMLog.e(str2, StringBuilderCache.release(sb));
                }
            };
            UpdateMessageParam.LJIIIIZZ.getClass();
            messageOperatorImplLIZ.LJIILIIL(message, iRequestListener, UpdateMessageParam.LJIIJJI);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d192c, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v49, types: [androidx.constraintlayout.widget.ConstraintLayout] */
    private final void refreshSubscriberUI(SubscribeInfo subscribeInfo, Boolean bool) {
        int size;
        List listReversed;
        boolean z;
        String strLIZ;
        Integer subscribeStatus;
        int i = 8;
        TextView textView = null;
        if (subscribeInfo == null) {
            ?? r0 = this.subscriberWrapper;
            if (r0 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("subscriberWrapper");
            } else {
                textView = r0;
            }
            textView.setVisibility(8);
            return;
        }
        DmtTextView dmtTextView = this.subscribeBtnTv;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subscribeBtnTv");
            dmtTextView = null;
        }
        if (this.isSender || (Intrinsics.areEqual(bool, Boolean.TRUE) && (subscribeStatus = subscribeInfo.getSubscribeStatus()) != null && subscribeStatus.intValue() == 2)) {
            dmtTextView.setVisibility(8);
        } else {
            dmtTextView.setVisibility(0);
            Integer subscribeStatus2 = subscribeInfo.getSubscribeStatus();
            if (subscribeStatus2 != null && subscribeStatus2.intValue() == 0) {
                z = true;
            } else {
                z = false;
            }
            dmtTextView.setSelected(z);
            if (dmtTextView.isSelected()) {
                strLIZ = C0FEA.LIZ(R.string.__res_0x7f114285);
            } else {
                strLIZ = C0FEA.LIZ(R.string.__res_0x7f114283);
            }
            dmtTextView.setText(strLIZ);
            if (dmtTextView.isSelected()) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView.getResources(), R.color.__res_0x7f060156));
            } else {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView.getResources(), R.color.__res_0x7f060187));
            }
        }
        ConstraintLayout constraintLayout = this.subscriberCl;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subscriberCl");
            constraintLayout = null;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            ConstraintLayout constraintLayout2 = this.subscriberCl;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subscriberCl");
                constraintLayout2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(constraintLayout2, i2).setVisibility(8);
        }
        ConstraintLayout constraintLayout3 = this.subscriberCl;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subscriberCl");
            constraintLayout3 = null;
        }
        List<String> localAvatarUrl = subscribeInfo.getLocalAvatarUrl();
        if (localAvatarUrl != null && !localAvatarUrl.isEmpty()) {
            i = 0;
        }
        constraintLayout3.setVisibility(i);
        List<String> localAvatarUrl2 = subscribeInfo.getLocalAvatarUrl();
        if (localAvatarUrl2 != null) {
            size = localAvatarUrl2.size();
        } else {
            size = 0;
        }
        List<String> localAvatarUrl3 = subscribeInfo.getLocalAvatarUrl();
        if (localAvatarUrl3 != null) {
            if (size > 3) {
                size = 3;
            }
            List<String> listSubList = localAvatarUrl3.subList(0, size);
            if (listSubList != null && (listReversed = CollectionsKt___CollectionsKt.reversed(listSubList)) != null) {
                int i3 = 0;
                for (Object obj : listReversed) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    String str = (String) obj;
                    ConstraintLayout constraintLayout4 = this.subscriberCl;
                    if (constraintLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("subscriberCl");
                        constraintLayout4 = null;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(constraintLayout4, i3);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type com.im.infra.view.SmartAvatarBorderView");
                    SmartAvatarBorderView smartAvatarBorderView = (SmartAvatarBorderView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                    smartAvatarBorderView.setVisibility(0);
                    smartAvatarBorderView.setBorderColor(MessageCellStyleHelper.LIZ(this.isSelfMessage).LJJIFFI);
                    smartAvatarBorderView.setBorderWidth(2);
                    FrescoLoadParams frescoLoadParams = new FrescoLoadParams(smartAvatarBorderView);
                    frescoLoadParams.LIZLLL = str;
                    frescoLoadParams.setCallerId("cause_LiveAdvancedAnnounceViewHolder");
                    ImFrescoHelper.loadFresco(frescoLoadParams);
                    i3 = i4;
                }
            }
        }
        TextView textView2 = this.subscriberCountTv;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subscriberCountTv");
        } else {
            textView = textView2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(subscribeInfo.getSubscribeCount());
        sb.append("人想看");
        textView.setText(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((LiveAdvancedAnnounceState) c05i4, i, (List<? extends Object>) list);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.liveadvancedannounce.LiveAdvancedAnnounceState r18, int r19, java.util.List<? extends java.lang.Object> r20) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.liveadvancedannounce.LiveAdvancedAnnounceCellUI.onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.liveadvancedannounce.LiveAdvancedAnnounceState, int, java.util.List):void");
    }

    private final void requestMessageLatestState(long j, long j2, long j3, long j4, final Function1<? super ImAdvancedNoticeStatusResponse, Unit> function1) {
        LiveAdvancedNoticeApi.LIZ.getClass();
        C1831510xeU.LIZJ(LiveAdvancedNoticeApi.Companion.LIZ().getImAdvancedNoticeStatus(j, j2, j3, j4), new ApiObserver<ImAdvancedNoticeStatusResponse>() { // from class: X.15OK
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(ImAdvancedNoticeStatusResponse imAdvancedNoticeStatusResponse) {
                ImAdvancedNoticeStatusResponse imAdvancedNoticeStatusResponse2 = imAdvancedNoticeStatusResponse;
                if (imAdvancedNoticeStatusResponse2 != null && imAdvancedNoticeStatusResponse2.status_code == 0) {
                    function1.invoke(imAdvancedNoticeStatusResponse2);
                } else {
                    function1.invoke(null);
                }
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                String str = this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onError:");
                sb.append(e.getMessage());
                IMLog.e(str, StringBuilderCache.release(sb));
                function1.invoke(null);
            }
        }, null);
    }
}
