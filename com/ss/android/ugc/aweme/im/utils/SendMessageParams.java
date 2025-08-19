package com.ss.android.ugc.aweme.im.utils;

import X.C1724620us5;
import X.C1724660us9;
import Y.AConsumerS121S0100000_34;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Single;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes29.dex */
public final class SendMessageParams {
    public static final /* synthetic */ int LIZLLL = 0;
    public final Message LIZ;
    public final String LIZIZ;
    public final SendMessageSource LIZJ;

    public final void LIZIZ(final Map<String, String> map) {
        Message message = this.LIZ;
        if (message == null) {
            IMLog.e("message", "SendMessageParams report error,localMessage = null");
        } else {
            Single.just(message).observeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS121S0100000_34(new Function1<Message, Unit>() { // from class: com.ss.android.ugc.aweme.im.utils.SendMessageParams$report$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:160:0x0388  */
                /* JADX WARN: Removed duplicated region for block: B:194:0x043c  */
                /* JADX WARN: Removed duplicated region for block: B:196:0x0444  */
                /* JADX WARN: Removed duplicated region for block: B:19:0x008a  */
                /* JADX WARN: Removed duplicated region for block: B:200:0x0459  */
                /* JADX WARN: Removed duplicated region for block: B:207:0x0470 A[LOOP:9: B:205:0x046a->B:207:0x0470, LOOP_END] */
                /* JADX WARN: Removed duplicated region for block: B:212:0x0494  */
                /* JADX WARN: Removed duplicated region for block: B:218:0x04a6  */
                /* JADX WARN: Removed duplicated region for block: B:221:0x04b9  */
                /* JADX WARN: Removed duplicated region for block: B:226:0x04d3  */
                /* JADX WARN: Removed duplicated region for block: B:236:0x0512  */
                /* JADX WARN: Removed duplicated region for block: B:239:0x051f  */
                /* JADX WARN: Removed duplicated region for block: B:242:0x0538 A[ADDED_TO_REGION] */
                /* JADX WARN: Removed duplicated region for block: B:247:0x0550  */
                /* JADX WARN: Removed duplicated region for block: B:24:0x00b1  */
                /* JADX WARN: Removed duplicated region for block: B:250:0x0579  */
                /* JADX WARN: Removed duplicated region for block: B:258:0x0592  */
                /* JADX WARN: Removed duplicated region for block: B:269:0x05c3  */
                /* JADX WARN: Removed duplicated region for block: B:273:0x05ce  */
                /* JADX WARN: Removed duplicated region for block: B:277:0x05db  */
                /* JADX WARN: Removed duplicated region for block: B:280:0x05e2  */
                /* JADX WARN: Removed duplicated region for block: B:286:0x05fe A[ADDED_TO_REGION] */
                /* JADX WARN: Removed duplicated region for block: B:292:0x0612 A[LOOP:3: B:290:0x060c->B:292:0x0612, LOOP_END] */
                /* JADX WARN: Removed duplicated region for block: B:294:0x0629  */
                /* JADX WARN: Removed duplicated region for block: B:295:0x062b  */
                /* JADX WARN: Removed duplicated region for block: B:29:0x00c0  */
                /* JADX WARN: Removed duplicated region for block: B:304:0x0656  */
                /* JADX WARN: Removed duplicated region for block: B:308:0x066a  */
                /* JADX WARN: Removed duplicated region for block: B:311:0x0676  */
                /* JADX WARN: Removed duplicated region for block: B:317:0x0688  */
                /* JADX WARN: Removed duplicated region for block: B:318:0x068a  */
                /* JADX WARN: Removed duplicated region for block: B:319:0x068d  */
                /* JADX WARN: Removed duplicated region for block: B:322:0x0694 A[Catch: all -> 0x06b3, TryCatch #0 {all -> 0x06b3, blocks: (B:320:0x068e, B:322:0x0694, B:324:0x069e, B:326:0x06ae, B:325:0x06a2), top: B:553:0x068e }] */
                /* JADX WARN: Removed duplicated region for block: B:32:0x00e8  */
                /* JADX WARN: Removed duplicated region for block: B:340:0x06fa  */
                /* JADX WARN: Removed duplicated region for block: B:343:0x0707  */
                /* JADX WARN: Removed duplicated region for block: B:346:0x071a  */
                /* JADX WARN: Removed duplicated region for block: B:349:0x0725  */
                /* JADX WARN: Removed duplicated region for block: B:358:0x0757  */
                /* JADX WARN: Removed duplicated region for block: B:35:0x00f2  */
                /* JADX WARN: Removed duplicated region for block: B:361:0x075e  */
                /* JADX WARN: Removed duplicated region for block: B:380:0x07b0  */
                /* JADX WARN: Removed duplicated region for block: B:383:0x07be  */
                /* JADX WARN: Removed duplicated region for block: B:401:0x0805  */
                /* JADX WARN: Removed duplicated region for block: B:408:0x0820  */
                /* JADX WARN: Removed duplicated region for block: B:411:0x0833  */
                /* JADX WARN: Removed duplicated region for block: B:419:0x0859  */
                /* JADX WARN: Removed duplicated region for block: B:428:0x0875  */
                /* JADX WARN: Removed duplicated region for block: B:432:0x0886  */
                /* JADX WARN: Removed duplicated region for block: B:43:0x0128  */
                /* JADX WARN: Removed duplicated region for block: B:453:0x08ea  */
                /* JADX WARN: Removed duplicated region for block: B:458:0x0910  */
                /* JADX WARN: Removed duplicated region for block: B:462:0x091c  */
                /* JADX WARN: Removed duplicated region for block: B:463:0x0923  */
                /* JADX WARN: Removed duplicated region for block: B:464:0x0926  */
                /* JADX WARN: Removed duplicated region for block: B:466:0x0939  */
                /* JADX WARN: Removed duplicated region for block: B:468:0x093f  */
                /* JADX WARN: Removed duplicated region for block: B:46:0x0142  */
                /* JADX WARN: Removed duplicated region for block: B:471:0x0946  */
                /* JADX WARN: Removed duplicated region for block: B:479:0x0964  */
                /* JADX WARN: Removed duplicated region for block: B:482:0x0971  */
                /* JADX WARN: Removed duplicated region for block: B:486:0x09a4  */
                /* JADX WARN: Removed duplicated region for block: B:48:0x0153  */
                /* JADX WARN: Removed duplicated region for block: B:493:0x09d5  */
                /* JADX WARN: Removed duplicated region for block: B:495:0x09dc  */
                /* JADX WARN: Removed duplicated region for block: B:507:0x0a19  */
                /* JADX WARN: Removed duplicated region for block: B:511:0x0a3b  */
                /* JADX WARN: Removed duplicated region for block: B:60:0x01a1  */
                /* JADX WARN: Removed duplicated region for block: B:61:0x01a4  */
                /* JADX WARN: Removed duplicated region for block: B:62:0x01a7  */
                /* JADX WARN: Removed duplicated region for block: B:64:0x01ae  */
                /* JADX WARN: Removed duplicated region for block: B:68:0x01d0 A[Catch: Exception -> 0x01e2, TryCatch #4 {Exception -> 0x01e2, blocks: (B:66:0x01b5, B:68:0x01d0, B:71:0x01dc), top: B:561:0x01b5 }] */
                /* JADX WARN: Removed duplicated region for block: B:76:0x01f0  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.bytedance.im.core.model.Message r28) {
                    /*
                        Method dump skipped, instructions count: 2932
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.utils.SendMessageParams$report$1.invoke(java.lang.Object):java.lang.Object");
                }
            }, 112), new AConsumerS121S0100000_34(AFLambdaS392S0000000_34.get$arr$(272), 112));
        }
    }

    public static void LIZJ(C1724660us9 c1724660us9, Map map) {
        String str;
        if (c1724660us9 instanceof C1724620us5) {
            C1724620us5 c1724620us5 = (C1724620us5) c1724660us9;
            map.put("pic_frame", c1724620us5.LJJIII);
            map.put("moment_type", c1724620us5.LJJIIJZLJL);
            map.put("to_mode", c1724620us5.LJJIIJ);
            Map<String, String> map2 = c1724620us5.LJIJI;
            if (map2 != null && (str = map2.get("moment_enter_from")) != null && (!StringsKt__StringsKt.isBlank(str))) {
                map.put("moment_enter_from", str);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.bytedance.im.core.model.Message r7, java.util.Map r8) {
        /*
            java.lang.String r1 = r7.getConversationId()
            java.lang.String r0 = "getConversationId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            X.14qf r0 = X.C1723450uqC.LIZ()
            com.bytedance.im.core.model.Conversation r0 = r0.LJII(r1)
            boolean r1 = com.ss.android.ugc.aweme.im.sdk.aidouble.SingleAIDoubleHelper.LJFF(r0)
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ABIMAIChatSwitchSetting.LIZ()
            java.lang.String r5 = "1"
            java.lang.String r6 = "0"
            if (r0 == 0) goto L49
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r7.getConversationId()
            com.bytedance.im.core.model.Conversation r1 = r1.LJII(r0)
            if (r1 == 0) goto Lc9
            java.lang.String r0 = "fillAIChatMobParams"
            com.ss.android.ugc.aweme.im.service.model.IMUser r2 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJIJJ(r1, r0)
        L33:
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.aidouble.SingleAIDoubleHelper.LJIIIZ(r2)
            if (r0 == 0) goto L45
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.aidouble.SingleAIDoubleHelper.LJIIJ(r1)
            if (r0 == 0) goto Lc6
            r1 = r5
        L40:
            java.lang.String r0 = "ai_response_status"
            r8.put(r0, r1)
        L45:
            boolean r1 = com.ss.android.ugc.aweme.im.sdk.aidouble.SingleAIDoubleHelper.LJII(r2)
        L49:
            if (r1 == 0) goto Lc4
            r1 = r5
        L4c:
            java.lang.String r0 = "is_have_private_chat_ai"
            r8.put(r0, r1)
            java.util.List r2 = r7.getMentionIds()
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r7.getConversationId()
            com.bytedance.im.core.model.Conversation r4 = r1.LJII(r0)
            if (r2 == 0) goto Lc2
            boolean r0 = r2.isEmpty()
            r3 = 1
            r0 = r0 ^ 1
            if (r0 == 0) goto Lc2
            java.util.Iterator r2 = r2.iterator()
        L70:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lc2
            java.lang.Object r0 = r2.next()
            java.lang.Long r0 = (java.lang.Long) r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            long r0 = r0.longValue()
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLFZ(r0, r4)
            if (r0 == 0) goto L70
        L89:
            java.lang.String r0 = "if_at_group_ai"
            if (r3 == 0) goto Lbe
            r8.put(r0, r5)
        L90:
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJIILL(r4)
            if (r0 != 0) goto L9d
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJIIL(r4)
            if (r0 != 0) goto L9d
            r5 = r6
        L9d:
            java.lang.String r0 = "is_have_group_chat_ai"
            r8.put(r0, r5)
            X.0xqJ r0 = X.C1838840xqJ.LIZIZ
            X.0ugO r1 = r0.LJII()
            java.lang.String r0 = r7.getConversationId()
            if (r0 != 0) goto Lb0
            java.lang.String r0 = ""
        Lb0:
            boolean r0 = r1.LJI(r0)
            java.lang.String r1 = X.C404380Fmb.LJFF(r0)
            java.lang.String r0 = "is_open_group_chat_ai"
            r8.put(r0, r1)
            return
        Lbe:
            r8.put(r0, r6)
            goto L90
        Lc2:
            r3 = 0
            goto L89
        Lc4:
            r1 = r6
            goto L4c
        Lc6:
            r1 = r6
            goto L40
        Lc9:
            r2 = 0
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.utils.SendMessageParams.LIZ(com.bytedance.im.core.model.Message, java.util.Map):void");
    }

    public SendMessageParams(Message message, String enterMethod, SendMessageSource source) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = message;
        this.LIZIZ = enterMethod;
        this.LIZJ = source;
    }
}
