package com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors;

import X.InterfaceC20357814eT;
import android.util.Pair;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.MessageStatus;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class UpdateMessageExtCmdProcessor extends MultiInstanceBaseObject implements InterfaceC20357814eT {

    public static final class Companion {
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateMessageExtCmdProcessor(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final boolean h3(Message msg) {
        List<Long> mentionIds;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.isRecalled() && (mentionIds = msg.getMentionIds()) != null && (!mentionIds.isEmpty())) {
            return getIMMentionDaoDelegate().delete(msg.getConversationId(), msg.getUuid());
        }
        return false;
    }

    public final void i3(final MessageBody messageBody) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ref_");
        sb.append(messageBody.ext.get("s:server_message_id"));
        final String strRelease = StringBuilderCache.release(sb);
        List<Pair> list = (List) queryKvDBSync("updateReferenceMessagesByRecall", DbExePriority.NORMAL, new ArrayList(0), new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.UpdateMessageExtCmdProcessor$updateReferenceMessagesByRecall$data$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                return this.a.getIMMsgKvDaoDelegate().L2(strRelease);
            }
        });
        Intrinsics.checkNotNull(list);
        if (!list.isEmpty()) {
            final ArrayList arrayList = new ArrayList();
            for (Pair pair : list) {
                final String str = (String) pair.first;
                ReferenceInfo.Builder builderNewBuilder = ((ReferenceInfo) GsonProtectorUtils.fromJson(GsonUtil.getGson(), (String) pair.second, ReferenceInfo.class)).newBuilder();
                builderNewBuilder.referenced_message_status(MessageStatus.RECALLED);
                ReferenceInfo referenceInfoBuild = builderNewBuilder.build();
                final String json = GsonProtectorUtils.toJson(GsonUtil.getGson(), referenceInfoBuild);
                writeKvDB("updateReferenceMessagesByRecall", DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.UpdateMessageExtCmdProcessor$updateReferenceMessagesByRecall$1
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        return Boolean.valueOf(this.a.getIMMsgKvDaoDelegate().Z2(str, strRelease, json));
                    }
                });
                Message messageLLLIIIIL = getIMMsgDaoDelegate().LLLIIIIL(messageBody.conversation_id, str);
                if (messageLLLIIIIL != null) {
                    messageLLLIIIIL.setRefMsg(referenceInfoBuild);
                    arrayList.add(messageLLLIIIIL);
                }
            }
            if (!arrayList.isEmpty()) {
                getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.UpdateMessageExtCmdProcessor$updateReferenceMessagesByRecall$2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.getObserverUtils().onUpdateMessage(arrayList, -1);
                    }
                });
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c3, code lost:
    
        if ((!r10.isEmpty()) == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c9, code lost:
    
        if (r25.isBeenMentionedAnyway() == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d5, code lost:
    
        if (r25.getIndex() <= r4.getReadIndex()) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d7, code lost:
    
        r8.add(r25);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g3(final com.bytedance.im.core.model.Message r25) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.UpdateMessageExtCmdProcessor.g3(com.bytedance.im.core.model.Message):void");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|(5:197|3|(1:9)|10|(1:199))|(1:33)(5:193|16|(23:181|18|(0)(4:22|185|23|(1:28)(1:27))|42|201|43|(1:45)(1:46)|(1:48)|187|49|(1:54)(1:53)|55|(8:(0)|67|(2:70|(1:74))|75|189|76|77|(15:179|79|(11:82|(1:86)|87|(1:91)|92|93|191|94|(2:96|207)(1:208)|97|80)|206|(2:99|102)|103|(1:105)|106|(6:113|(1:115)|116|(1:118)|119|(1:121))|122|195|123|(8:127|177|128|(6:131|183|132|(2:134|204)(1:205)|135|129)|203|(2:137|140)|141|(1:143))|144|(3:(3:147|(1:149)(1:150)|151)|153|154))(6:106|(8:109|111|113|(0)|116|(0)|119|(0))|122|195|123|(11:125|127|177|128|(1:129)|203|(0)|141|(0)|144|(0))(0)))(1:59)|(1:62)|63|(1:66)|67|(2:70|(2:72|74)(0))|75|189|76|77|(0)(0))|175|176)|34|35|(2:37|38)(1:39)|(1:41)(5:42|201|43|(0)(0)|(0))|187|49|(4:51|54|55|(9:57|(3:(0)|63|(1:66))|67|(0)|75|189|76|77|(0)(0))(0))(0)|175|176|(2:(0)|(1:198))) */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0443, code lost:
    
        if (r9 == false) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x045f, code lost:
    
        r5 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02c4 A[Catch: Exception -> 0x045b, TryCatch #7 {Exception -> 0x045b, blocks: (B:94:0x0282, B:96:0x029d, B:102:0x02ad, B:103:0x02b0, B:105:0x02b8, B:106:0x02c4, B:109:0x02d2, B:111:0x02d8, B:113:0x02e2, B:115:0x02ec, B:116:0x02f3, B:118:0x030a, B:119:0x030d, B:121:0x0315, B:122:0x0321), top: B:191:0x0282 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02ec A[Catch: Exception -> 0x045b, TryCatch #7 {Exception -> 0x045b, blocks: (B:94:0x0282, B:96:0x029d, B:102:0x02ad, B:103:0x02b0, B:105:0x02b8, B:106:0x02c4, B:109:0x02d2, B:111:0x02d8, B:113:0x02e2, B:115:0x02ec, B:116:0x02f3, B:118:0x030a, B:119:0x030d, B:121:0x0315, B:122:0x0321), top: B:191:0x0282 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x030a A[Catch: Exception -> 0x045b, TryCatch #7 {Exception -> 0x045b, blocks: (B:94:0x0282, B:96:0x029d, B:102:0x02ad, B:103:0x02b0, B:105:0x02b8, B:106:0x02c4, B:109:0x02d2, B:111:0x02d8, B:113:0x02e2, B:115:0x02ec, B:116:0x02f3, B:118:0x030a, B:119:0x030d, B:121:0x0315, B:122:0x0321), top: B:191:0x0282 }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0315 A[Catch: Exception -> 0x045b, TryCatch #7 {Exception -> 0x045b, blocks: (B:94:0x0282, B:96:0x029d, B:102:0x02ad, B:103:0x02b0, B:105:0x02b8, B:106:0x02c4, B:109:0x02d2, B:111:0x02d8, B:113:0x02e2, B:115:0x02ec, B:116:0x02f3, B:118:0x030a, B:119:0x030d, B:121:0x0315, B:122:0x0321), top: B:191:0x0282 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0339 A[Catch: Exception -> 0x0459, TRY_LEAVE, TryCatch #9 {Exception -> 0x0459, blocks: (B:123:0x032b, B:125:0x0331, B:127:0x0339), top: B:195:0x032b }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0375 A[Catch: Exception -> 0x03ed, TRY_LEAVE, TryCatch #0 {Exception -> 0x03ed, blocks: (B:128:0x035e, B:129:0x036f, B:131:0x0375), top: B:177:0x035e }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03fa A[Catch: Exception -> 0x0457, TryCatch #3 {Exception -> 0x0457, blocks: (B:144:0x0406, B:147:0x041e, B:151:0x042f, B:132:0x03c5, B:134:0x03e2, B:140:0x03ef, B:141:0x03f2, B:143:0x03fa), top: B:183:0x03c5 }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x01c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fc A[Catch: Exception -> 0x0461, TryCatch #13 {Exception -> 0x0461, blocks: (B:43:0x00e5, B:45:0x00fc, B:48:0x0127, B:51:0x013b, B:57:0x0152, B:62:0x0166, B:63:0x0172, B:66:0x0189, B:70:0x019a, B:72:0x01ac, B:74:0x01b4, B:93:0x027e, B:46:0x011d), top: B:201:0x00e5 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011d A[Catch: Exception -> 0x0461, TryCatch #13 {Exception -> 0x0461, blocks: (B:43:0x00e5, B:45:0x00fc, B:48:0x0127, B:51:0x013b, B:57:0x0152, B:62:0x0166, B:63:0x0172, B:66:0x0189, B:70:0x019a, B:72:0x01ac, B:74:0x01b4, B:93:0x027e, B:46:0x011d), top: B:201:0x00e5 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0127 A[Catch: Exception -> 0x0461, TRY_LEAVE, TryCatch #13 {Exception -> 0x0461, blocks: (B:43:0x00e5, B:45:0x00fc, B:48:0x0127, B:51:0x013b, B:57:0x0152, B:62:0x0166, B:63:0x0172, B:66:0x0189, B:70:0x019a, B:72:0x01ac, B:74:0x01b4, B:93:0x027e, B:46:0x011d), top: B:201:0x00e5 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0166 A[Catch: Exception -> 0x0461, TryCatch #13 {Exception -> 0x0461, blocks: (B:43:0x00e5, B:45:0x00fc, B:48:0x0127, B:51:0x013b, B:57:0x0152, B:62:0x0166, B:63:0x0172, B:66:0x0189, B:70:0x019a, B:72:0x01ac, B:74:0x01b4, B:93:0x027e, B:46:0x011d), top: B:201:0x00e5 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0198 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b4 A[Catch: Exception -> 0x0461, TRY_LEAVE, TryCatch #13 {Exception -> 0x0461, blocks: (B:43:0x00e5, B:45:0x00fc, B:48:0x0127, B:51:0x013b, B:57:0x0152, B:62:0x0166, B:63:0x0172, B:66:0x0189, B:70:0x019a, B:72:0x01ac, B:74:0x01b4, B:93:0x027e, B:46:0x011d), top: B:201:0x00e5 }] */
    @Override // X.InterfaceC20357814eT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult LJJIJ(int r35, com.bytedance.im.core.model.CommandMessage r36, com.bytedance.im.core.proto.MessageBody r37) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1165
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.UpdateMessageExtCmdProcessor.LJJIJ(int, com.bytedance.im.core.model.CommandMessage, com.bytedance.im.core.proto.MessageBody):com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult");
    }
}
