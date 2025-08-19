package com.ss.android.ugc.aweme.fund.redpacket.viewmodel;

import X.C1AYN;
import X.C1AYO;
import X.C2185381AYb;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.common.ListViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class RedPacketViewModel<T> extends ListViewModel<T> {
    public C2185381AYb e = new C2185381AYb("", "");
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46((RedPacketViewModel) this, 680));

    public final String kl1() {
        String str = this.e.LIZ;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String ll1() {
        String str = this.e.LIZIZ;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final BaseRedPacketContent ml1() {
        return (BaseRedPacketContent) this.f.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ol1(com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo r12) {
        /*
            r11 = this;
            X.1AYb r0 = r11.e
            com.bytedance.im.core.model.Message r2 = r0.LIZLLL
            r4 = 0
            if (r2 == 0) goto La9
            if (r12 == 0) goto La9
            java.util.Map r5 = r2.getLocalExt()
            java.lang.String r6 = "getLocalExt(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            long r9 = r12.getCurUserReceivedAmount()
            r7 = 0
            int r0 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            r3 = 1
            if (r0 > 0) goto L37
            boolean r0 = r12.isAllReceived()
            if (r0 == 0) goto L9d
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r11.kl1()
            com.bytedance.im.core.model.Conversation r0 = r1.LJII(r0)
            if (r0 == 0) goto L8e
            boolean r0 = r0.isSingleChat()
            if (r0 != r3) goto L8e
        L37:
            java.lang.String r1 = "opened"
        L39:
            java.lang.String r0 = "a:s_awe_red_packet_state"
            r5.put(r0, r1)
            java.util.Map r5 = r2.getLocalExt()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            java.lang.String r1 = "a:s_awe_red_packet_tea_source"
            java.lang.String r0 = r12.getTeaSource()
            r5.put(r1, r0)
            java.util.Map r5 = r2.getLocalExt()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            java.lang.String[] r0 = r12.getRecvUserIds()
            if (r0 == 0) goto L61
            java.lang.Object r4 = kotlin.collections.ArraysKt.firstOrNull(r0)
            java.lang.String r4 = (java.lang.String) r4
        L61:
            boolean r0 = X.C568800MCl.LJIIIIZZ(r4)
            if (r0 == 0) goto L8b
            java.lang.String r1 = "1"
        L69:
            java.lang.String r0 = "a:s_awe_red_packet_is_exclusive_user"
            r5.put(r0, r1)
            com.bytedance.ies.im.core.client.MessageOperatorImpl r4 = X.C1745320vPT.LIZ()
            X.0v7S r1 = new X.0v7S
            r1.<init>()
            com.bytedance.im.core.model.UpdateMessageParam$Companion r0 = com.bytedance.im.core.model.UpdateMessageParam.LJIIIIZZ
            r0.getClass()
            com.bytedance.im.core.model.UpdateMessageParam$Builder r0 = new com.bytedance.im.core.model.UpdateMessageParam$Builder
            r0.<init>()
            r0.LIZLLL = r3
            com.bytedance.im.core.model.UpdateMessageParam r0 = r0.LIZ()
            r4.LJIILIIL(r2, r1, r0)
            return
        L8b:
            java.lang.String r1 = "0"
            goto L69
        L8e:
            int r1 = r12.getRedPacketType()
            com.ss.android.ugc.aweme.fund.redpacket.def.RedPacketType r0 = com.ss.android.ugc.aweme.fund.redpacket.def.RedPacketType.SINGLE_FIXED
            int r0 = r0.getValue()
            if (r1 == r0) goto L37
            java.lang.String r1 = "none_left"
            goto L39
        L9d:
            boolean r0 = r12.isOverDue()
            if (r0 == 0) goto La6
            java.lang.String r1 = "expired"
            goto L39
        La6:
            java.lang.String r1 = "unopened"
            goto L39
        La9:
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "updateRedPacketMessage invalid: "
            r3.append(r0)
            if (r2 == 0) goto Ld7
            long r0 = r2.getMsgId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        Lbc:
            r3.append(r0)
            java.lang.String r0 = ", "
            r3.append(r0)
            if (r12 == 0) goto Lca
            java.lang.String r4 = r12.toDebugString()
        Lca:
            r3.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            java.lang.String r0 = "RedPacketViewModel"
            X.C0MRZ.LIZIZ(r0, r1)
            return
        Ld7:
            r0 = r4
            goto Lbc
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketViewModel.ol1(com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo):void");
    }

    public static void nl1(BaseResponse baseResponse, C1AYO logData, String url, long j, int i, String str) {
        int i2;
        String str2;
        Intrinsics.checkNotNullParameter(logData, "logData");
        Intrinsics.checkNotNullParameter(url, "url");
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("url", url);
        pairArr[1] = TuplesKt.to("cost_duration", Long.valueOf(j));
        int i3 = -1;
        if (baseResponse != null) {
            i2 = baseResponse.status_code;
        } else {
            i2 = -1;
        }
        pairArr[2] = TuplesKt.to("status_code", Integer.valueOf(i2));
        if (baseResponse == null || (str2 = baseResponse.status_msg) == null) {
            str2 = "";
        }
        pairArr[3] = TuplesKt.to("status_msg", str2);
        pairArr[4] = TuplesKt.to("biz_code", Integer.valueOf(i));
        if (str == null) {
            str = "";
        }
        pairArr[5] = TuplesKt.to("biz_msg", str);
        if (baseResponse != null) {
            i3 = baseResponse.error_code;
        }
        pairArr[6] = TuplesKt.to("error_code", Integer.valueOf(i3));
        pairArr[7] = TuplesKt.to("platform", "android");
        C1AYN.LJIJI("wallet_rd_redpacket_request_result", logData, MapsKt__MapsKt.mapOf(pairArr));
    }
}
