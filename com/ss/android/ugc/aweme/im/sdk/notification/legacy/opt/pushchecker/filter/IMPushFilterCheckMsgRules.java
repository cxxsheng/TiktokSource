package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.filter;

import X.AbstractC20455014u9;
import X.C1705330uMy;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1865790yXm;
import X.C2246391CpO;
import X.C2246851Cq8;
import X.C572150MPi;
import android.text.TextUtils;
import com.bytedance.android.xrtc.proxy.IMXRtcProxyImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupSplitBillContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TransferGroupContent;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.PushCheckerScene;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.PushSettingOpenState;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.CheckStage;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.ImPushCheckStage;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIMRefactorOpt;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class IMPushFilterCheckMsgRules extends AbstractC20455014u9 {
    public Message LJII;

    @CheckStage(ImPushCheckStage.FILTER_INITIAL)
    public final CheckResult checkGroupFreqCtrl() {
        Message message = this.LJII;
        if (message != null) {
            C2246851Cq8 c2246851Cq8 = C2246851Cq8.LIZ;
            Intrinsics.checkNotNull(message);
            if (!c2246851Cq8.LIZIZ(message)) {
                return new CheckResult(false, "im_group_inner_push_freq_ctrl");
            }
            return null;
        }
        return null;
    }

    @CheckStage(ImPushCheckStage.FILTER_INITIAL)
    public final CheckResult checkAIStream() {
        Message message;
        Message message2;
        if (C1705330uMy.LIZJ(this.LJII)) {
            Message message3 = this.LJII;
            if ((message3 != null && !CommonExtKt.LJJJJ(message3)) || ((message = this.LJII) != null && !CommonExtKt.LJJJLIIL(message))) {
                return new CheckResult(false, "ai_stream_text");
            }
            Message message4 = this.LJII;
            if (message4 != null && CommonExtKt.LJJJLIIL(message4) && (message2 = this.LJII) != null) {
                CommonExtKt.LJJJJZI(message2);
                return null;
            }
            return null;
        }
        return null;
    }

    @CheckStage(ImPushCheckStage.FILTER_INITIAL)
    public final CheckResult checkConversationType() {
        Iterator<T> it = this.LJI.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            Message message = this.LJII;
            if (message != null && message.getConversationType() == iIntValue) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("conversationType_");
                sb.append(iIntValue);
                return new CheckResult(false, StringBuilderCache.release(sb));
            }
        }
        return null;
    }

    @CheckStage
    public final CheckResult checkDeleteStatus() {
        Message message;
        Message message2;
        if (InnerPushIMRefactorOpt.INSTANCE.isExp2()) {
            Message message3 = this.LJII;
            if ((message3 != null && message3.isDeleted()) || (((message = this.LJII) != null && CommonExtKt.LJJJLL(message)) || ((message2 = this.LJII) != null && message2.isRecalled()))) {
                return new CheckResult(false, "msg_illegal_state");
            }
            return null;
        }
        return null;
    }

    @CheckStage(ImPushCheckStage.FILTER_INITIAL)
    public final CheckResult checkExtCloseNotification() {
        PushCheckerScene pushCheckerScene;
        String str;
        Map<String, String> ext;
        C2246391CpO c2246391CpO = this.LIZ;
        if (c2246391CpO != null) {
            pushCheckerScene = c2246391CpO.LIZIZ;
        } else {
            pushCheckerScene = null;
        }
        if (pushCheckerScene != PushCheckerScene.ST_NOTICE) {
            Message message = this.LJII;
            if (message != null && (ext = message.getExt()) != null) {
                str = ext.get("a:s_awe_push_close");
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(ProfileManager.VERSION, str)) {
                return new CheckResult(false, "a:s_awe_push_close");
            }
        }
        return null;
    }

    @CheckStage(ImPushCheckStage.FILTER_INITIAL)
    public final CheckResult checkGroupSplitBill() {
        boolean z;
        GroupSplitBillContent groupSplitBillContent;
        Message message = this.LJII;
        if (message != null && message.getMsgType() == 151) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(this.LJII, true);
            if (!(baseContentLJLIL instanceof GroupSplitBillContent) || (groupSplitBillContent = (GroupSplitBillContent) baseContentLJLIL) == null || !groupSplitBillContent.isPayer()) {
                return new CheckResult(false, "group_split_bill_mention");
            }
        }
        return null;
    }

    @CheckStage(ImPushCheckStage.FILTER_INITIAL)
    public final CheckResult checkGroupTransfer() {
        boolean z;
        TransferGroupContent transferGroupContent;
        Message message = this.LJII;
        if (message != null && message.getMsgType() == 149) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(this.LJII, true);
            if ((baseContentLJLIL instanceof TransferGroupContent) && (transferGroupContent = (TransferGroupContent) baseContentLJLIL) != null && transferGroupContent.isThirdParty()) {
                return new CheckResult(false, "transfer_group_third_party");
            }
        }
        return null;
    }

    @CheckStage(ImPushCheckStage.FILTER_INITIAL)
    public final CheckResult checkHideStatus() {
        String str;
        Map<String, String> ext;
        Message message = this.LJII;
        if (message != null && (ext = message.getExt()) != null) {
            str = ext.get("a:s_async_hide_status");
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(ProfileManager.VERSION, str)) {
            return null;
        }
        return new CheckResult(false, "hide_status");
    }

    @CheckStage(ImPushCheckStage.FILTER_INITIAL)
    public final CheckResult checkMixPhoto() {
        PushCheckerScene pushCheckerScene;
        String str;
        Map<String, String> ext;
        C2246391CpO c2246391CpO = this.LIZ;
        if (c2246391CpO != null) {
            pushCheckerScene = c2246391CpO.LIZIZ;
        } else {
            pushCheckerScene = null;
        }
        if (pushCheckerScene == PushCheckerScene.ST_NOTICE) {
            Message message = this.LJII;
            if (message != null && (ext = message.getExt()) != null) {
                str = ext.get("a:s_awe_mix_push_enable");
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(ProfileManager.VERSION, str)) {
                return new CheckResult(false, "a:s_awe_mix_push_enable");
            }
        }
        return null;
    }

    @CheckStage
    public final CheckResult checkReadStatus() {
        boolean z;
        Message message;
        PushCheckerScene pushCheckerScene;
        C2246391CpO c2246391CpO = this.LIZ;
        if (c2246391CpO != null && c2246391CpO.LIZJ) {
            z = true;
        } else {
            z = false;
        }
        if (!z && (message = this.LJII) != null && message.getReadStatus() == 1) {
            C2246391CpO c2246391CpO2 = this.LIZ;
            if (c2246391CpO2 != null) {
                pushCheckerScene = c2246391CpO2.LIZIZ;
            } else {
                pushCheckerScene = null;
            }
            if (pushCheckerScene != PushCheckerScene.ST_NOTICE) {
                return new CheckResult(false, "state_read");
            }
        }
        return null;
    }

    @CheckStage(ImPushCheckStage.FILTER_INITIAL)
    public final CheckResult checkSelfSender() {
        boolean z;
        Message message;
        PushCheckerScene pushCheckerScene;
        C2246391CpO c2246391CpO = this.LIZ;
        if (c2246391CpO != null && c2246391CpO.LIZJ) {
            z = true;
        } else {
            z = false;
        }
        if (z || (message = this.LJII) == null || !message.isSelf()) {
            return null;
        }
        C2246391CpO c2246391CpO2 = this.LIZ;
        if (c2246391CpO2 != null) {
            pushCheckerScene = c2246391CpO2.LIZIZ;
        } else {
            pushCheckerScene = null;
        }
        if (pushCheckerScene == PushCheckerScene.ST_NOTICE) {
            return null;
        }
        return new CheckResult(false, "self_sender");
    }

    @CheckStage(ImPushCheckStage.FILTER_INITIAL)
    public final CheckResult checkShareMergeCracking() {
        Message message;
        Message message2 = this.LJII;
        if (message2 != null && message2.getMsgType() == 136 && (message = this.LJII) != null && CommonExtKt.LJJJLL(message)) {
            return new CheckResult(false, "share_merge_cracking");
        }
        return null;
    }

    @CheckStage
    public final CheckResult checkTopActivity() {
        String conversationId;
        Message message = this.LJII;
        if (message != null) {
            conversationId = message.getConversationId();
        } else {
            conversationId = null;
        }
        if (!Intrinsics.areEqual(conversationId, IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getConversationService().LIZ())) {
            return null;
        }
        return new CheckResult(false, "top_chat_conversationid");
    }

    @CheckStage(ImPushCheckStage.FILTER_INITIAL)
    public final CheckResult checkChatCall() {
        boolean z;
        boolean z2;
        Message message;
        Message message2 = this.LJII;
        if (message2 != null && message2.getMsgType() == 73) {
            z = true;
        } else {
            z = false;
        }
        if (!z && ((message = this.LJII) == null || message.getMsgType() != 1017)) {
            return null;
        }
        IIMXRtcProxy iIMXRtcProxyLJJJLZIJ = IMXRtcProxyImpl.LJJJLZIJ();
        if (iIMXRtcProxyLJJJLZIJ != null && iIMXRtcProxyLJJJLZIJ.LJJJJJL()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (C1865790yXm.LJI()) {
                return new CheckResult(true, "");
            }
            return new CheckResult(false, "chat_call");
        }
        return new CheckResult(false, "chat_call");
    }

    @CheckStage(ImPushCheckStage.FILTER_INITIAL)
    public final CheckResult checkDirectInvite() {
        boolean z;
        String str;
        Map<String, String> ext;
        Message message = this.LJII;
        if (message != null && message.getMsgType() == 78) {
            z = true;
        } else {
            z = false;
        }
        Integer numValueOf = null;
        if (z) {
            Message message2 = this.LJII;
            if (message2 == null || (ext = message2.getExt()) == null || (str = ext.get("a:s_awe_dr_show_push")) == null) {
                str = "";
            }
            if (!TextUtils.equals(ProfileManager.VERSION, str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("msgType_");
                Message message3 = this.LJII;
                if (message3 != null) {
                    numValueOf = Integer.valueOf(message3.getMsgType());
                }
                sb.append(numValueOf);
                return new CheckResult(false, StringBuilderCache.release(sb));
            }
        }
        return null;
    }

    @CheckStage(ImPushCheckStage.FILTER_INITIAL)
    public final CheckResult checkPushSetting() {
        PushSettingOpenState pushSettingOpenState;
        Message message;
        Message message2;
        NotificationManager.LIZ().LJIIJ();
        if (IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getExperimentService().LJJJ() != null) {
            if (NotificationManager.LIZ().LJJJJI() && NotificationManager.LIZ().LJJIJ()) {
                pushSettingOpenState = PushSettingOpenState.OPEN_ALL;
            } else if (NotificationManager.LIZ().LJJIJ()) {
                pushSettingOpenState = PushSettingOpenState.PRIVATE_ONLY;
            } else if (NotificationManager.LIZ().LJJJJI()) {
                pushSettingOpenState = PushSettingOpenState.GROUP_ONLY;
            } else {
                pushSettingOpenState = PushSettingOpenState.CLOSE_ALL;
            }
        } else {
            pushSettingOpenState = PushSettingOpenState.CLOSE_ALL;
        }
        if (pushSettingOpenState != PushSettingOpenState.OPEN_ALL) {
            if (pushSettingOpenState != PushSettingOpenState.PRIVATE_ONLY || ((message2 = this.LJII) != null && message2.getConversationType() == IMEnum.ConversationType.GROUP_CHAT)) {
                if (pushSettingOpenState == PushSettingOpenState.GROUP_ONLY && (message = this.LJII) != null && message.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
                    return null;
                }
                return new CheckResult(false, "push_setting_switch");
            }
            return null;
        }
        return null;
    }

    @CheckStage(ImPushCheckStage.FILTER_INITIAL)
    public final CheckResult checkScreenShotNotice() {
        String conversationId;
        Message message = this.LJII;
        if (message != null && CommonExtKt.LJJJ(message)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Message message2 = this.LJII;
            if (message2 != null && (conversationId = message2.getConversationId()) != null) {
                int iLIZIZ = C572150MPi.LIZ().LIZIZ();
                List<Long> listLJJJJ = C1754050vdY.LJ().LJJJJ(conversationId);
                if (listLJJJJ == null) {
                    listLJJJJ = new ArrayList<>();
                }
                if (listLJJJJ.size() < iLIZIZ) {
                    listLJJJJ.add(Long.valueOf(jCurrentTimeMillis));
                } else if (listLJJJJ.size() == iLIZIZ && Math.abs(listLJJJJ.get(0).longValue() - jCurrentTimeMillis) > 1200000) {
                    listLJJJJ.remove(0);
                    listLJJJJ.add(Long.valueOf(jCurrentTimeMillis));
                } else {
                    return new CheckResult(false, "screen_shot_system_notice");
                }
                C1754050vdY.LJ().LJLL(conversationId, listLJJJJ);
                return null;
            }
            return null;
        }
        return null;
    }

    @CheckStage(ImPushCheckStage.FILTER_INITIAL)
    public final CheckResult checkMsgType() {
        Integer numValueOf = null;
        for (Map.Entry<Integer, Integer> entry : this.LJFF.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            if (iIntValue2 > -1) {
                if (numValueOf == null) {
                    BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(this.LJII, true);
                    if (baseContentLJLIL != null) {
                        numValueOf = Integer.valueOf(baseContentLJLIL.getType());
                    } else {
                        numValueOf = null;
                    }
                }
                Message message = this.LJII;
                if (message != null && iIntValue == message.getMsgType() && numValueOf != null && iIntValue2 == numValueOf.intValue()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("msgType_");
                    sb.append(iIntValue);
                    sb.append("_aweType_");
                    sb.append(iIntValue2);
                    return new CheckResult(false, StringBuilderCache.release(sb));
                }
            } else {
                Message message2 = this.LJII;
                if (message2 != null && iIntValue == message2.getMsgType()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("msgType_");
                    sb2.append(iIntValue);
                    return new CheckResult(false, StringBuilderCache.release(sb2));
                }
            }
        }
        return null;
    }
}
