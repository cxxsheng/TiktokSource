package com.ss.android.ugc.aweme.im.business.sharemergepage;

import X.C0MPA;
import X.C20437114rG;
import X.C20951082o;
import X.C580520Mj1;
import X.C580540Mj3;
import X.C580550Mj4;
import X.InterfaceC557060LmH;
import Y.ACallableS4S0200100_13;
import Y.AConsumerS100S0100000_13;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ShareMergeMsgDbModel;
import com.bytedance.im.core.utils.MsgExtKt;
import com.ss.android.ugc.aweme.im.abtest.ShareMergeMsgRefreshTimeIntervalExperiment;
import com.ss.android.ugc.aweme.im.abtest.ShareMergeRefreshTimeIntervalConfigExperiment;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.business.sharemergepage.util.ShareMergeUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeItem;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes6.dex */
public class ShareMergeDataManager {
    public static final int LIZLLL = ((Number) ShareMergeMsgRefreshTimeIntervalExperiment.LIZ.getValue()).intValue();
    public final Message LIZ;
    public final Lazy LIZIZ;
    public final String LIZJ;

    public Object LJIIJ(List<Long> list, List<ShareMergeMsgDbModel> list2, List<ShareMergeItem> list3, boolean z, Continuation<? super List<Message>> continuation) {
        return LJIIJJI(this, list, list2, list3, z, continuation);
    }

    public final ShareMergeContent LJ() {
        return (ShareMergeContent) this.LIZIZ.getValue();
    }

    public final void LJII() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ShareMergeDataManager$preloadFirstPage$1(this, null), 2, null);
    }

    public ShareMergeDataManager(Message originMsg) {
        Intrinsics.checkNotNullParameter(originMsg, "originMsg");
        this.LIZ = originMsg;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 472));
        String mergeShareCardConId = MsgExtKt.getMergeShareCardConId(originMsg);
        this.LIZJ = mergeShareCardConId == null ? "" : mergeShareCardConId;
    }

    public final void LIZ(Message msg) {
        int newMrShareVersion;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (C580520Mj1.LIZIZ) {
            long msgId = this.LIZ.getMsgId();
            if (msgId > 0) {
                Map<String, String> localExt = msg.getLocalExt();
                Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                localExt.put("a:share_merge_origin_msg_id", String.valueOf(msgId));
            }
            ShareMergeContent shareMergeContentLJ = LJ();
            if (shareMergeContentLJ != null) {
                newMrShareVersion = shareMergeContentLJ.getNewMrShareVersion();
            } else {
                newMrShareVersion = 0;
            }
            Map<String, String> localExt2 = msg.getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt2, "getLocalExt(...)");
            localExt2.put("a:share_merge_origin_version", String.valueOf(newMrShareVersion));
        }
        Map<String, String> localExt3 = msg.getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt3, "getLocalExt(...)");
        localExt3.put("a:is_share_merge", ProfileManager.VERSION);
        String originId = this.LIZJ;
        Intrinsics.checkNotNullParameter(originId, "originId");
        Map<String, String> localExt4 = msg.getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt4, "getLocalExt(...)");
        localExt4.put("a:share_merge_origin_con_id", originId);
    }

    public Message LIZLLL(ShareMergeItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC557060LmH.LIZ.getClass();
        C0MPA.LIZ();
        Message messageBuild = C20437114rG.LIZIZ.LIZ().build();
        messageBuild.setMsgId(item.getMsgId());
        messageBuild.setMsgType(-2);
        messageBuild.setSender(item.getUid());
        messageBuild.setSecSender(item.getSec_uid());
        messageBuild.setCreatedAt(item.getCreateTime());
        messageBuild.setConversationId("");
        messageBuild.setUuid(UUID.randomUUID().toString());
        TextContent textContent = new TextContent();
        ShareMergeUtils shareMergeUtils = ShareMergeUtils.LIZ;
        int msgType = item.getMsgType();
        int aweType = item.getAweType();
        shareMergeUtils.getClass();
        textContent.setText(ShareMergeUtils.LIZJ(msgType, aweType));
        messageBuild.setContent(FormatExtensionKtKt.toJSONString(textContent));
        Intrinsics.checkNotNull(messageBuild);
        return messageBuild;
    }

    public final void LJIIL(long j, List list) {
        if (list.isEmpty()) {
            return;
        }
        Task.call(new ACallableS4S0200100_13(j, this, list, 0), ImThreadManager.LJFF());
    }

    public static Object LJIIIZ(C20951082o c20951082o, Continuation continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        ChatRoomApiUtil.LIZ.getMergeMsgCardList(c20951082o).observeOn(Schedulers.io()).subscribe(new AConsumerS100S0100000_13((Function1) new Function1<MergeMsgCardResponse, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeDataManager$requestNet$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MergeMsgCardResponse mergeMsgCardResponse) {
                MergeMsgCardResponse mergeMsgCardResponse2 = mergeMsgCardResponse;
                Continuation<MergeMsgCardResponse> continuation2 = safeContinuation;
                Result.m1866constructorimpl(mergeMsgCardResponse2);
                continuation2.resumeWith(mergeMsgCardResponse2);
                return Unit.INSTANCE;
            }
        }, 59), new AConsumerS100S0100000_13((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeDataManager$requestNet$2$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                Continuation<MergeMsgCardResponse> continuation2 = safeContinuation;
                Intrinsics.checkNotNull(th2);
                Object objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
                continuation2.resumeWith(objCreateFailure);
                return Unit.INSTANCE;
            }
        }, 59));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public boolean LJI(long j, long j2) {
        C580540Mj3 c580540Mj3 = ShareMergeRefreshTimeIntervalConfigExperiment.LIZ;
        for (C580550Mj4 c580550Mj4 : ((C580540Mj3) ShareMergeRefreshTimeIntervalConfigExperiment.LIZIZ.getValue()).LIZ()) {
            if (j <= c580550Mj4.LIZIZ()) {
                if (j2 < c580550Mj4.LIZ()) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e5, code lost:
    
        if (r14 != null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ef, code lost:
    
        if (X.C1748690vUu.LIZ(r13) != false) goto L42;
     */
    /* JADX WARN: Path cross not found for [B:13:0x0050, B:15:0x0056], limit reached: 80 */
    /* JADX WARN: Path cross not found for [B:31:0x00c0, B:40:0x00e7], limit reached: 80 */
    /* JADX WARN: Path cross not found for [B:40:0x00e7, B:44:0x00f6], limit reached: 80 */
    /* JADX WARN: Path cross not found for [B:42:0x00f1, B:44:0x00f6], limit reached: 80 */
    /* JADX WARN: Path cross not found for [B:44:0x00f6, B:40:0x00e7], limit reached: 80 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01c7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00f3 -> B:15:0x0056). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0141 -> B:11:0x004c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.util.List<com.bytedance.im.core.model.ShareMergeMsgDbModel> r20, java.util.List<com.bytedance.im.core.model.Message> r21, kotlin.coroutines.Continuation<? super kotlin.Unit> r22) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeDataManager.LIZIZ(java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0079, code lost:
    
        r11 = r7.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0081, code lost:
    
        if (r11.hasNext() == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0083, code lost:
    
        r9 = r11.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0094, code lost:
    
        if (((com.bytedance.im.core.model.ShareMergeMsgDbModel) r9).getMsgId() != r12.getMsgId()) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0096, code lost:
    
        r9 = (com.bytedance.im.core.model.ShareMergeMsgDbModel) r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0098, code lost:
    
        if (r9 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009a, code lost:
    
        r9 = r9.getMsg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009e, code lost:
    
        if (r9 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a1, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a3, code lost:
    
        r9 = r5.LIZLLL(r12);
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0118 A[LOOP:3: B:54:0x0112->B:56:0x0118, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(int r15, java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeItem> r16, kotlin.coroutines.Continuation<? super java.util.List<com.bytedance.im.core.model.Message>> r17) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeDataManager.LIZJ(int, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeItem> r22, boolean r23, kotlin.coroutines.Continuation<? super kotlin.Pair<? extends java.util.List<com.bytedance.im.core.model.ShareMergeMsgDbModel>, ? extends java.util.List<com.bytedance.im.core.model.Message>>> r24) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 719
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeDataManager.LJFF(java.util.List, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f3 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01e6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0207 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIIIZZ(int r15, java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeItem> r16, kotlin.coroutines.Continuation<? super java.util.List<com.bytedance.im.core.model.Message>> r17) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeDataManager.LJIIIIZZ(int, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d6 A[Catch: Exception -> 0x020f, TryCatch #0 {Exception -> 0x020f, blocks: (B:25:0x00ae, B:29:0x00be, B:31:0x00c2, B:32:0x00c4, B:34:0x00d6, B:35:0x00e3, B:37:0x00e9, B:38:0x00f3, B:40:0x00f9, B:47:0x0113, B:49:0x0125, B:51:0x012e, B:52:0x013b, B:54:0x0141, B:55:0x0153, B:56:0x0160, B:58:0x0166, B:60:0x017b, B:61:0x017f, B:63:0x0188, B:64:0x019c, B:65:0x01a9, B:67:0x01af, B:68:0x01c1, B:69:0x01c9, B:71:0x01cf, B:72:0x01dd, B:74:0x01e3, B:81:0x01f9, B:83:0x01fd, B:84:0x0205, B:86:0x0209, B:87:0x020e, B:48:0x0121, B:18:0x0066, B:22:0x0091), top: B:93:0x0066 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0121 A[Catch: Exception -> 0x020f, TryCatch #0 {Exception -> 0x020f, blocks: (B:25:0x00ae, B:29:0x00be, B:31:0x00c2, B:32:0x00c4, B:34:0x00d6, B:35:0x00e3, B:37:0x00e9, B:38:0x00f3, B:40:0x00f9, B:47:0x0113, B:49:0x0125, B:51:0x012e, B:52:0x013b, B:54:0x0141, B:55:0x0153, B:56:0x0160, B:58:0x0166, B:60:0x017b, B:61:0x017f, B:63:0x0188, B:64:0x019c, B:65:0x01a9, B:67:0x01af, B:68:0x01c1, B:69:0x01c9, B:71:0x01cf, B:72:0x01dd, B:74:0x01e3, B:81:0x01f9, B:83:0x01fd, B:84:0x0205, B:86:0x0209, B:87:0x020e, B:48:0x0121, B:18:0x0066, B:22:0x0091), top: B:93:0x0066 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012e A[Catch: Exception -> 0x020f, TryCatch #0 {Exception -> 0x020f, blocks: (B:25:0x00ae, B:29:0x00be, B:31:0x00c2, B:32:0x00c4, B:34:0x00d6, B:35:0x00e3, B:37:0x00e9, B:38:0x00f3, B:40:0x00f9, B:47:0x0113, B:49:0x0125, B:51:0x012e, B:52:0x013b, B:54:0x0141, B:55:0x0153, B:56:0x0160, B:58:0x0166, B:60:0x017b, B:61:0x017f, B:63:0x0188, B:64:0x019c, B:65:0x01a9, B:67:0x01af, B:68:0x01c1, B:69:0x01c9, B:71:0x01cf, B:72:0x01dd, B:74:0x01e3, B:81:0x01f9, B:83:0x01fd, B:84:0x0205, B:86:0x0209, B:87:0x020e, B:48:0x0121, B:18:0x0066, B:22:0x0091), top: B:93:0x0066 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0209 A[Catch: Exception -> 0x020f, TryCatch #0 {Exception -> 0x020f, blocks: (B:25:0x00ae, B:29:0x00be, B:31:0x00c2, B:32:0x00c4, B:34:0x00d6, B:35:0x00e3, B:37:0x00e9, B:38:0x00f3, B:40:0x00f9, B:47:0x0113, B:49:0x0125, B:51:0x012e, B:52:0x013b, B:54:0x0141, B:55:0x0153, B:56:0x0160, B:58:0x0166, B:60:0x017b, B:61:0x017f, B:63:0x0188, B:64:0x019c, B:65:0x01a9, B:67:0x01af, B:68:0x01c1, B:69:0x01c9, B:71:0x01cf, B:72:0x01dd, B:74:0x01e3, B:81:0x01f9, B:83:0x01fd, B:84:0x0205, B:86:0x0209, B:87:0x020e, B:48:0x0121, B:18:0x0066, B:22:0x0091), top: B:93:0x0066 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0223 A[RETURN] */
    /* JADX WARN: Type inference failed for: r12v1, types: [X.082o] */
    /* JADX WARN: Type inference failed for: r7v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.util.Collection] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LJIIJJI(com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeDataManager r17, java.util.List<java.lang.Long> r18, java.util.List<com.bytedance.im.core.model.ShareMergeMsgDbModel> r19, java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeItem> r20, boolean r21, kotlin.coroutines.Continuation<? super java.util.List<com.bytedance.im.core.model.Message>> r22) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeDataManager.LJIIJJI(com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeDataManager, java.util.List, java.util.List, java.util.List, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
