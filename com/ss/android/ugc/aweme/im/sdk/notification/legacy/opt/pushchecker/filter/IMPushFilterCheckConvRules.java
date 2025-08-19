package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.filter;

import X.AbstractC20455014u9;
import X.C1754270vdu;
import X.C2246801Cq3;
import X.C562430Luw;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.internal.IMessageListService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImFoldedBoxExp;
import com.ss.android.ugc.aweme.im.sdk.aidouble.SingleAIDoubleHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.CheckStage;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.ImPushCheckStage;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class IMPushFilterCheckConvRules extends AbstractC20455014u9 {
    public Message LJII;
    public Conversation LJIIIIZZ;

    @CheckStage(ImPushCheckStage.FILTER_INITIAL)
    public final CheckResult checkAIDoubleOwnerNotDisturb() {
        if (SingleAIDoubleHelper.LJI(this.LJIIIIZZ)) {
            return new CheckResult(false, "im_single_aidouble_owner_mute");
        }
        return null;
    }

    @CheckStage(ImPushCheckStage.FILTER_INITIAL)
    public final CheckResult checkBlockFormatEntry() {
        if (C1754270vdu.LJ().shouldBlockFormatEntry(this.LJIIIIZZ)) {
            return new CheckResult(false, "im_single_format_not_support");
        }
        return null;
    }

    @CheckStage(ImPushCheckStage.FILTER_INITIAL)
    public final CheckResult checkConversationExpired() {
        if (this.LJIIIIZZ != null) {
            IMessageListService iMessageListServiceLJI = C1754270vdu.LJI();
            Conversation conversation = this.LJIIIIZZ;
            Intrinsics.checkNotNull(conversation);
            if (iMessageListServiceLJI.LJIILLIIL(conversation)) {
                return new CheckResult(false, "conversation_expired");
            }
            return null;
        }
        return null;
    }

    @CheckStage(ImPushCheckStage.FILTER_INITIAL)
    public final CheckResult checkFoldBox() {
        Conversation conversation;
        if (ABImFoldedBoxExp.isOpen() && (conversation = this.LJIIIIZZ) != null && conversation.isFolded()) {
            return new CheckResult(false, "im_group_fold_box_exp");
        }
        return null;
    }

    @CheckStage(ImPushCheckStage.FILTER_INITIAL)
    public final CheckResult checkInvalidB2CConversation() {
        if (ConversationExtKt.LLIILII(this.LJIIIIZZ)) {
            return new CheckResult(false, "invalid_b2c_session");
        }
        return null;
    }

    @CheckStage(ImPushCheckStage.FILTER_INITIAL)
    public final CheckResult checkEcommerceMsgAndInLiveRoom() {
        Conversation conversation;
        Long lValueOf;
        ConversationCoreInfo coreInfo;
        if (this.LJII != null && (conversation = this.LJIIIIZZ) != null && conversation.isGroupChat()) {
            C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
            Conversation conversation2 = this.LJIIIIZZ;
            if (conversation2 != null && (coreInfo = conversation2.getCoreInfo()) != null) {
                lValueOf = Long.valueOf(coreInfo.getOwner());
            } else {
                lValueOf = null;
            }
            Message message = this.LJII;
            Intrinsics.checkNotNull(message);
            if (C2246801Cq3.LJIIL(message, lValueOf)) {
                return new CheckResult(false, "ecommerce_msg_and_in_live_room");
            }
        }
        return null;
    }

    @CheckStage(ImPushCheckStage.FILTER_INITIAL)
    public final CheckResult checkMutedGroupMentionSelfMsg() {
        Conversation conversation = this.LJIIIIZZ;
        if (conversation != null && this.LJII != null) {
            Intrinsics.checkNotNull(conversation);
            Message message = this.LJII;
            Intrinsics.checkNotNull(message);
            if (C562430Luw.LIZ(conversation, message)) {
                return new CheckResult(true, "muted_mention");
            }
            return null;
        }
        return null;
    }

    @CheckStage(ImPushCheckStage.FILTER_INITIAL)
    public final CheckResult checkCloudGameInviteMsg() {
        boolean z;
        Conversation conversation;
        Message message = this.LJII;
        if (message != null && message.getMsgType() == 96) {
            z = true;
        } else {
            z = false;
        }
        Integer numValueOf = null;
        if (!z || (conversation = this.LJIIIIZZ) == null || !conversation.isSingleChat()) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("filter_msg_type_");
        Message message2 = this.LJII;
        if (message2 != null) {
            numValueOf = Integer.valueOf(message2.getMsgType());
        }
        sb.append(numValueOf);
        return new CheckResult(false, StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    @com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.CheckStage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.innerpush.api.model.CheckResult checkUnread() {
        /*
            r7 = this;
            com.bytedance.im.core.model.Conversation r2 = r7.LJIIIIZZ
            if (r2 == 0) goto L48
            X.1CpO r0 = r7.LIZ
            r6 = 0
            if (r0 == 0) goto L2d
            boolean r1 = r0.LIZJ
            r0 = 1
            if (r1 != r0) goto L2d
        Le:
            java.lang.String r5 = "read_index"
            r3 = 0
            if (r0 == 0) goto L2f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            long r1 = r2.getReadIndex()
            com.bytedance.im.core.model.Message r0 = r7.LJII
            if (r0 == 0) goto L23
            long r3 = r0.getIndex()
        L23:
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L48
            com.ss.android.ugc.aweme.innerpush.api.model.CheckResult r0 = new com.ss.android.ugc.aweme.innerpush.api.model.CheckResult
            r0.<init>(r6, r5)
            return r0
        L2d:
            r0 = 0
            goto Le
        L2f:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            long r1 = r2.getReadIndex()
            com.bytedance.im.core.model.Message r0 = r7.LJII
            if (r0 == 0) goto L3e
            long r3 = r0.getIndex()
        L3e:
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 < 0) goto L48
            com.ss.android.ugc.aweme.innerpush.api.model.CheckResult r0 = new com.ss.android.ugc.aweme.innerpush.api.model.CheckResult
            r0.<init>(r6, r5)
            return r0
        L48:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.filter.IMPushFilterCheckConvRules.checkUnread():com.ss.android.ugc.aweme.innerpush.api.model.CheckResult");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a4 A[PHI: r7
      0x00a4: PHI (r7v2 boolean) = (r7v0 boolean), (r7v3 boolean), (r7v3 boolean), (r7v3 boolean) binds: [B:42:0x00a1, B:22:0x0038, B:30:0x0056, B:20:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    @com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.CheckStage(com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.ImPushCheckStage.FILTER_INITIAL)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.innerpush.api.model.CheckResult checkMuted() {
        /*
            r10 = this;
            com.bytedance.im.core.model.Message r3 = r10.LJII
            r9 = 0
            if (r3 == 0) goto Lac
            com.bytedance.im.core.model.Conversation r6 = r10.LJIIIIZZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            X.1CpO r0 = r10.LIZ
            if (r0 == 0) goto La9
            com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.PushCheckerScene r1 = r0.LIZIZ
        L10:
            com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.PushCheckerScene r0 = com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.PushCheckerScene.ST_NOTICE
            r8 = 1
            r2 = 0
            if (r1 == r0) goto La6
            r1 = 1
        L17:
            if (r6 == 0) goto La0
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager.LJLJJI(r6)
            if (r0 != 0) goto L25
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLLIIIIL(r6)
            if (r0 == 0) goto La0
        L25:
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLJILJILJ(r6, r3)
            if (r0 == 0) goto La0
            r7 = 1
        L2c:
            boolean r0 = r6.isMute()
            if (r0 == 0) goto L34
            if (r7 == 0) goto La4
        L34:
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLJJIJI(r6)
            if (r0 != 0) goto La4
            if (r1 == 0) goto L58
            com.bytedance.im.core.model.ConversationSettingInfo r0 = r6.getSettingInfo()
            if (r0 == 0) goto L9e
            java.util.Map r1 = r0.getExt()
            if (r1 == 0) goto L9e
            java.lang.String r0 = "a:s_awe_push_close"
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r1 = (java.lang.String) r1
        L50:
            java.lang.String r0 = "1"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto La4
        L58:
            r5 = 1
        L59:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r3 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.INNER_PUSH
            r0 = 3
            kotlin.Pair[] r4 = new kotlin.Pair[r0]
            java.lang.String r1 = "result"
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r4[r2] = r0
            java.lang.String r1 = "isSkipMuteMessage"
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r7)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r4[r8] = r0
            if (r6 == 0) goto L9c
            boolean r0 = r6.isMute()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
        L80:
            java.lang.String r0 = "isMute"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 2
            r4[r0] = r1
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r4)
            java.lang.String r0 = "IMPushFilterCheckConvRules_canShowAccordingToUnMuteState"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r3, r0, r1)
            if (r5 != 0) goto Lac
            com.ss.android.ugc.aweme.innerpush.api.model.CheckResult r1 = new com.ss.android.ugc.aweme.innerpush.api.model.CheckResult
            java.lang.String r0 = "conversation_unmute_state"
            r1.<init>(r2, r0)
            return r1
        L9c:
            r1 = r9
            goto L80
        L9e:
            r1 = r9
            goto L50
        La0:
            r7 = 0
            if (r6 == 0) goto La4
            goto L2c
        La4:
            r5 = 0
            goto L59
        La6:
            r1 = 0
            goto L17
        La9:
            r1 = r9
            goto L10
        Lac:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.filter.IMPushFilterCheckConvRules.checkMuted():com.ss.android.ugc.aweme.innerpush.api.model.CheckResult");
    }
}
