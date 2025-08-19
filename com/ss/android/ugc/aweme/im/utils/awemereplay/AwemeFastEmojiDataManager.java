package com.ss.android.ugc.aweme.im.utils.awemereplay;

import X.C1708260uRh;
import X.C1708830uSc;
import X.C1731290v2q;
import X.C1733080v5j;
import X.C1733090v5k;
import X.C576640Mcl;
import Y.AConsumerS121S0100000_34;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApi;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.utils.ImApiDyeHelper;
import com.ss.android.ugc.aweme.im.service.model.AwemeEmojiReplyResponse;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.reactivex.Observable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS42S0200100_34;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes29.dex */
public final class AwemeFastEmojiDataManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(733));

    public static Observable LIZIZ(C1733080v5j request) {
        Intrinsics.checkNotNullParameter(request, "request");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        String str = request.LIZ;
        int i = request.LIZIZ;
        int i2 = request.LIZJ;
        String str2 = request.LIZLLL;
        String str3 = request.LJ;
        String str4 = request.LJFF;
        String str5 = request.LJI;
        CommonNetApi commonNetApi = CommonNetApiUtil.LIZ;
        String strLIZ = ImApiDyeHelper.LIZ(false);
        CommonNetApi commonNetApi2 = CommonNetApiUtil.LIZ;
        if (str5 == null) {
            str5 = "";
        }
        Observable<AwemeEmojiReplyResponse> emojiReplyInfo = commonNetApi2.getEmojiReplyInfo(strLIZ, str, i, i2, str2, str3, str4, str5);
        Long l = request.LJII;
        if (l != null) {
            Intrinsics.checkNotNull(l);
            emojiReplyInfo = emojiReplyInfo.timeout(l.longValue(), TimeUnit.MILLISECONDS);
        }
        Observable<AwemeEmojiReplyResponse> observableDoOnEach = emojiReplyInfo.doOnEach(new AConsumerS121S0100000_34(new ALambdaS42S0200100_34(booleanRef, jCurrentTimeMillis, request, 3), 113));
        Intrinsics.checkNotNullExpressionValue(observableDoOnEach, "doOnEach(...)");
        return observableDoOnEach;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.bytedance.im.core.model.Message r5) {
        /*
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.abtest.ABImBulletReplyBugfixSetting.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            r4 = 0
            r0 = 1
            if (r1 != r0) goto L8a
            int r1 = r5.getMsgType()
            r0 = 8
            if (r1 == r0) goto L2b
            r0 = 77
            if (r1 == r0) goto L2b
            r0 = 110(0x6e, float:1.54E-43)
            if (r1 == r0) goto L3c
            r0 = 168(0xa8, float:2.35E-43)
            if (r1 == r0) goto L2b
        L29:
            r4 = 1
        L2a:
            return r4
        L2b:
            boolean r0 = X.C1732790v5G.LJIIIIZZ(r5)
            if (r0 == 0) goto L2a
            java.lang.Boolean r0 = r5.disableReply()
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L2a
            goto L29
        L3c:
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r3 = X.C576640Mcl.LIZ(r5)
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent
            if (r0 == 0) goto L89
            com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent r3 = (com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent) r3
            if (r3 == 0) goto L89
            java.lang.Boolean r0 = r5.disableReply()
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L72
            java.lang.String r0 = r3.getItemId()
            if (r0 == 0) goto L73
            int r0 = r0.length()
            if (r0 == 0) goto L73
            int[] r1 = X.C010T.LIZ()
            int r0 = r3.getType()
            boolean r0 = kotlin.collections.ArraysKt.contains(r1, r0)
            if (r0 == 0) goto L73
            boolean r0 = X.C1732790v5G.LJIIIIZZ(r5)
            if (r0 != 0) goto L73
        L72:
            return r4
        L73:
            int r2 = r5.getMsgType()
            int r0 = r3.getType()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageMenu r0 = com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageMenu.Reply
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageConfManager.LJIIJJI(r2, r1, r0)
            if (r0 == 0) goto L72
            r4 = 1
            return r4
        L89:
            return r4
        L8a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.utils.awemereplay.AwemeFastEmojiDataManager.LIZ(com.bytedance.im.core.model.Message):boolean");
    }

    public static void LIZJ(C1733090v5k request, Function1 callback) {
        ShareAwemeContent shareAwemeContent;
        ImBulletViewContent imBulletViewContent;
        C1708260uRh c1708260uRh;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Message message = request.LIZ;
        boolean z = false;
        if (request.LJII && (c1708260uRh = (C1708260uRh) ((LRUCache) LIZ.getValue()).LIZIZ(Long.valueOf(message.getMsgId()))) != null) {
            callback.invoke(new C1708830uSc(0, c1708260uRh));
            return;
        }
        ALambdaS507S0200000_34 aLambdaS507S0200000_34 = new ALambdaS507S0200000_34(message, (Message) callback, (Function1<? super C1708830uSc, Unit>) NitaOptAB.OPEN_ALL);
        Message message2 = request.LIZ;
        if ((!request.LIZIZ || !message2.isSelf()) && !message2.isRecalled() && !message2.isDeleted() && !CommonExtKt.LJJJLL(message2) && !C1731290v2q.LJIIL(message2) && LIZ(message2)) {
            z = true;
        }
        if (!z) {
            aLambdaS507S0200000_34.invoke(new C1708830uSc(1, null));
            return;
        }
        int msgType = message.getMsgType();
        if (msgType != 8) {
            if (msgType != 27) {
                if (msgType != 30) {
                    if (msgType != 77) {
                        if (msgType != 116) {
                            if (msgType != 168) {
                                if (msgType != 110) {
                                    if (msgType != 111) {
                                        aLambdaS507S0200000_34.invoke(new C1708830uSc(1, null));
                                        return;
                                    }
                                } else {
                                    BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
                                    if (!(baseContentLIZ instanceof ImBulletViewContent) || (imBulletViewContent = (ImBulletViewContent) baseContentLIZ) == null) {
                                        return;
                                    }
                                    LIZLLL(request, imBulletViewContent.getItemId(), imBulletViewContent.getDescription(), "share_video", aLambdaS507S0200000_34);
                                    return;
                                }
                            }
                        }
                    }
                }
                LIZLLL(request, null, null, "im_video", aLambdaS507S0200000_34);
                return;
            }
            LIZLLL(request, null, null, "im_picture", aLambdaS507S0200000_34);
            return;
        }
        BaseContent baseContentLIZ2 = C576640Mcl.LIZ(message);
        if (!(baseContentLIZ2 instanceof ShareAwemeContent) || (shareAwemeContent = (ShareAwemeContent) baseContentLIZ2) == null) {
            return;
        }
        LIZLLL(request, shareAwemeContent.getItemId(), shareAwemeContent.getTitle(), "share_video", aLambdaS507S0200000_34);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(X.C1733090v5k r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, kotlin.jvm.functions.Function1 r25) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.utils.awemereplay.AwemeFastEmojiDataManager.LIZLLL(X.0v5k, java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1):void");
    }
}
