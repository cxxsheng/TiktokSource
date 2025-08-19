package com.ss.android.ugc.aweme.im.share.impl;

import X.C1723450uqC;
import X.C1847670y4Y;
import X.C1866710yZG;
import X.C205096157b;
import X.InterfaceC1847200y3n;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.share.abtest.ImShareSendMessageSuccessMonitorSetting;
import com.ss.android.ugc.aweme.im.share.abtest.ImUnreadShareTagDisplaySuccessMonitorSetting;
import com.ss.android.ugc.aweme.im.share.api.IIMShareSLOService;
import com.ss.android.ugc.aweme.im.share.mob.ShareSLOSendMessageCallback;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.ugc.aweme.IMShareRecordStruct;
import com.ss.ugc.aweme.IMShareStruct;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IMShareSLOServiceImpl implements IIMShareSLOService {
    public static volatile IMShareSLOServiceImpl LIZ;

    public static IMShareSLOServiceImpl LJIIL() {
        if (LIZ == null) {
            synchronized (IMShareSLOServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new IMShareSLOServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareSLOService
    public final InterfaceC1847200y3n LJI() {
        if (!ImShareSendMessageSuccessMonitorSetting.LIZ()) {
            return null;
        }
        return new InterfaceC1847200y3n() { // from class: X.0y2f
            @Override // X.InterfaceC1847200y3n
            public final void LIZ(SharePackage sharePackage, List<IMContact> list) {
                C1847670y4Y.LJII(true, null, sharePackage, null, null, list);
            }

            @Override // X.InterfaceC1847200y3n
            public final void LIZIZ(SharePackage sharePackage, String str, List list) {
                C1847670y4Y.LJII(false, null, sharePackage, str, null, list);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareSLOService
    public final IImShareCallback LJIIJ() {
        if (!ImShareSendMessageSuccessMonitorSetting.LIZ()) {
            return null;
        }
        return new ShareSLOSendMessageCallback();
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareSLOService
    public final boolean LJ(String str) {
        Set<String> set = C1847670y4Y.LIZ;
        return C1847670y4Y.LIZJ(str);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareSLOService
    public final boolean LJFF(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        Set<String> set = C1847670y4Y.LIZ;
        return C1847670y4Y.LIZ.remove(token);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareSLOService
    public final void LJIIIZ(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        Set<String> set = C1847670y4Y.LIZ;
        C1847670y4Y.LIZ.add(token);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareSLOService
    public final boolean LJII(Integer num, BaseContent baseContent) {
        Set<String> set = C1847670y4Y.LIZ;
        return C1847670y4Y.LIZLLL(num, baseContent, false);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareSLOService
    public final void LIZIZ(Aweme aweme, String str, String str2) {
        String aid;
        IMShareStruct iMShareStruct;
        List<IMShareRecordStruct> list;
        IMShareRecordStruct iMShareRecordStruct;
        Set<String> set = C1847670y4Y.LIZ;
        if (((Boolean) ImUnreadShareTagDisplaySuccessMonitorSetting.LIZ.getValue()).booleanValue()) {
            C205096157b c205096157b = (C205096157b) C1866710yZG.LIZJ();
            c205096157b.LJJIIZ("enter_from", str);
            String strLJJLIIIJJIZ = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            c205096157b.LJJIIZ("group_id", aid);
            if (aweme != null && (iMShareStruct = aweme.imShare) != null && (list = iMShareStruct.shareRecords) != null && (iMShareRecordStruct = (IMShareRecordStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                c205096157b.LJJIIZ("conversation_id", iMShareRecordStruct.convId);
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(iMShareRecordStruct.convId);
                if (conversationLJII != null) {
                    strLJJLIIIJJIZ = ConversationExtKt.LJJLIIIJJIZ(conversationLJII);
                }
                c205096157b.LJJIIZ("chat_type", strLJJLIIIJJIZ);
                c205096157b.LJJIIZ("from_user_id", String.valueOf(iMShareRecordStruct.fromUid));
            }
            c205096157b.LJJIIZ("failed_reason", str2);
            C1866710yZG.LJI("unread_share_tag_display_failed", c205096157b.LJJIIZI());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0087 A[PHI: r12
      0x0087: PHI (r12v1 java.lang.String) = (r12v0 java.lang.String), (r12v5 java.lang.String) binds: [B:28:0x0084, B:8:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b7  */
    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareSLOService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIIZZ(java.lang.Exception r17, java.lang.String r18, com.ss.android.ugc.aweme.feed.param.FeedParam r19) {
        /*
            r16 = this;
            r14 = 0
            r5 = r19
            if (r5 == 0) goto L83
            java.util.HashMap<java.lang.String, java.lang.String> r1 = r5.extra
            if (r1 == 0) goto L83
            java.lang.String r0 = "message_type"
            java.lang.Object r12 = r1.get(r0)
            java.lang.String r12 = (java.lang.String) r12
        L11:
            java.util.HashMap<java.lang.String, java.lang.String> r1 = r5.extra
            if (r1 == 0) goto L87
            java.lang.String r0 = "im_card_enter_video_token"
            java.lang.Object r2 = r1.get(r0)
            java.lang.String r2 = (java.lang.String) r2
        L1d:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.SHARE
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[ShareSLO]tryLogVideoPlayFailed: "
            r3.append(r0)
            if (r5 == 0) goto L81
            java.lang.String r0 = r5.getAid()
        L2e:
            r3.append(r0)
            java.lang.String r0 = ", enterToken: "
            r3.append(r0)
            r3.append(r2)
            java.lang.String r0 = ", msgType: "
            r3.append(r0)
            r3.append(r12)
            java.lang.String r0 = ", reason: "
            r3.append(r0)
            r11 = r18
            r3.append(r11)
            java.lang.String r0 = ", e: "
            r3.append(r0)
            r13 = r17
            if (r13 == 0) goto L7f
            java.lang.String r0 = r13.getMessage()
            if (r0 != 0) goto L62
            java.lang.Class r0 = r13.getClass()
            java.lang.String r0 = r0.getSimpleName()
        L62:
            r3.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r1, r0, r14)
            java.util.Set<java.lang.String> r0 = X.C1847670y4Y.LIZ
            if (r12 == 0) goto L7d
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r12)
        L74:
            r4 = 1
            boolean r0 = X.C1847670y4Y.LIZLLL(r0, r14, r4)
            r1 = 0
            if (r0 != 0) goto L89
            return r1
        L7d:
            r0 = r14
            goto L74
        L7f:
            r0 = r14
            goto L62
        L81:
            r0 = r14
            goto L2e
        L83:
            r12 = r14
            if (r5 == 0) goto L87
            goto L11
        L87:
            r2 = r14
            goto L1d
        L89:
            if (r2 == 0) goto Lbf
            java.util.Set<java.lang.String> r0 = X.C1847670y4Y.LIZ
            boolean r0 = r0.remove(r2)
            if (r0 == 0) goto Lbf
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r2)
            if (r0 == 0) goto La6
            long r2 = r0.longValue()
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r2
            java.lang.Long r14 = java.lang.Long.valueOf(r0)
        La6:
            java.lang.String r6 = r5.getEventType()
            java.lang.String r7 = r5.getEnterMethodValue()
            java.lang.String r8 = r5.getImChatType()
            r9 = 0
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            if (r12 != 0) goto Lb9
            java.lang.String r12 = ""
        Lb9:
            r15 = 8
            X.C1847670y4Y.LJ(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return r4
        Lbf:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.impl.IMShareSLOServiceImpl.LJIIIIZZ(java.lang.Exception, java.lang.String, com.ss.android.ugc.aweme.feed.param.FeedParam):boolean");
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareSLOService
    public final void LIZLLL(int i, String enterFrom, String buttonType, int i2, Boolean bool) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Set<String> set = C1847670y4Y.LIZ;
        C1847670y4Y.LJFF(i, enterFrom, buttonType, i2, bool);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareSLOService
    public final void LIZ(boolean z, Integer num, SharePackage sharePackage, String str, Integer num2, List<? extends IMContact> list) {
        Set<String> set = C1847670y4Y.LIZ;
        C1847670y4Y.LJII(z, num, sharePackage, str, num2, list);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareSLOService
    public final void LIZJ(int i, String enterFrom, boolean z, String str, List<String> list, Boolean bool) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Set<String> set = C1847670y4Y.LIZ;
        C1847670y4Y.LJIIJ(i, enterFrom, z, str, list, bool);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareSLOService
    public final void LJIIJJI(String str, String str2, String str3, Message message, Boolean bool, String str4, String msgType) {
        Intrinsics.checkNotNullParameter(msgType, "msgType");
        C1847670y4Y.LJ(str, str2, str3, message, bool, str4, msgType, null, null, 384);
    }
}
