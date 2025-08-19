package com.ss.android.ugc.aweme.im.business.sharemergepage.refresh;

import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.MsgExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes6.dex */
public final class AwemeCoverRefresher {
    public static final AwemeCoverRefresher LIZ = new AwemeCoverRefresher();

    public static Object LIZ(Message message, ShareMergeContent shareMergeContent, List list, Continuation continuation) {
        String mergeShareCardConId;
        if (shareMergeContent != null) {
            long originConvId = shareMergeContent.getOriginConvId();
            if (message != null && (mergeShareCardConId = MsgExtKt.getMergeShareCardConId(message)) != null) {
                if (list == null) {
                    return Unit.INSTANCE;
                }
                Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new AwemeCoverRefresher$doRefresh$2(originConvId, mergeShareCardConId, list, message, null), continuation);
                if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objWithContext;
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x014d A[Catch: all -> 0x01a4, TryCatch #0 {all -> 0x01a4, blocks: (B:12:0x0040, B:71:0x0174, B:73:0x017a, B:78:0x019e, B:16:0x0050, B:17:0x006b, B:19:0x0071, B:20:0x0084, B:21:0x008d, B:23:0x0096, B:36:0x00de, B:26:0x00a5, B:30:0x00cb, B:37:0x00e2, B:41:0x00ed, B:42:0x0108, B:44:0x010e, B:46:0x011a, B:48:0x0128, B:54:0x013d, B:61:0x014d, B:62:0x0151, B:65:0x0158, B:49:0x012f, B:51:0x0133, B:66:0x015c, B:70:0x0167), top: B:83:0x0023 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(long r19, java.lang.String r21, java.util.List<com.bytedance.im.core.model.Message> r22, com.bytedance.im.core.model.Message r23, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r24) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.sharemergepage.refresh.AwemeCoverRefresher.LIZIZ(long, java.lang.String, java.util.List, com.bytedance.im.core.model.Message, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c2  */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(long r21, java.util.List<? extends kotlin.Pair<com.bytedance.im.core.model.ShareMergeMsgDbModel, ? extends java.util.List<java.lang.String>>> r23, java.util.Map<java.lang.Long, com.bytedance.im.core.model.Message> r24, com.bytedance.im.core.model.Message r25, kotlin.coroutines.Continuation<? super kotlin.Unit> r26) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.sharemergepage.refresh.AwemeCoverRefresher.LIZJ(long, java.util.List, java.util.Map, com.bytedance.im.core.model.Message, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
