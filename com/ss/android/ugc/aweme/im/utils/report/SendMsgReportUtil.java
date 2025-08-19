package com.ss.android.ugc.aweme.im.utils.report;

import X.C1717510ugc;
import X.C1724620us5;
import X.C1724660us9;
import X.C1740710vI2;
import Y.AConsumerS121S0100000_34;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.functions.BiConsumer;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS349S0300000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class SendMsgReportUtil {
    public static final SendMsgResponse LIZ = new SendMsgResponse();

    @JvmStatic
    public static final void LIZIZ(Message message) throws Throwable {
        Intrinsics.checkNotNullParameter(message, "message");
        SendMsgResponse sendMsgResponse = LIZ;
        sendMsgResponse.getClass();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) sendMsgResponse.LIZ.getValue();
        String uuid = message.getUuid();
        if (uuid == null) {
            uuid = "";
        }
        Triple triple = (Triple) concurrentHashMap.remove(uuid);
        if (triple != null) {
            Single singleSubscribeOn = Single.just(message).subscribeOn(ImThreadManager.LIZLLL());
            final ALambdaS349S0300000_34 aLambdaS349S0300000_34 = new ALambdaS349S0300000_34(sendMsgResponse, (SendMsgResponse) triple, (Triple<String, ? extends JSONObject, ? extends List<String>>) message, (Message) 9);
            singleSubscribeOn.subscribe(new BiConsumer(aLambdaS349S0300000_34) { // from class: X.0uru
                public final /* synthetic */ Function2 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS349S0300000_34, "function");
                    this.a = aLambdaS349S0300000_34;
                }

                @Override // io.reactivex.functions.BiConsumer
                public final /* synthetic */ void accept(Object obj, Object obj2) {
                    this.a.invoke(obj, obj2);
                }
            });
        }
    }

    public static int LIZ(int i, String str) {
        if (str != null) {
            try {
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
                if (intOrNull != null) {
                    i = intOrNull.intValue();
                    return i;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ut.rep1.sen55", "con1strtint3", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
        }
        return i;
    }

    public static String LIZJ(String str, C1724660us9 c1724660us9, Message message) {
        C1724620us5 c1724620us5;
        Intrinsics.checkNotNullParameter(message, "message");
        String str2 = null;
        if ((c1724660us9 instanceof C1724620us5) && (c1724620us5 = (C1724620us5) c1724660us9) != null && c1724620us5.LJIJJLI) {
            return "birthday_person";
        }
        if (C1717510ugc.LIZJ(str, C1740710vI2.LIZJ(), message)) {
            return "system_emoji";
        }
        if (c1724660us9 != null) {
            str2 = c1724660us9.LIZ;
        }
        if (!Intrinsics.areEqual(str2, "mp")) {
            return str;
        }
        return "share_mp";
    }

    @JvmStatic
    public static final void LIZLLL(final int i, Message localMessage, final SendMsgMetrics sendMsgMetrics) {
        Intrinsics.checkNotNullParameter(localMessage, "localMessage");
        final long jUptimeMillis = SystemClock.uptimeMillis();
        Observable.just(localMessage).observeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS121S0100000_34(new Function1<Message, Unit>() { // from class: com.ss.android.ugc.aweme.im.utils.report.SendMsgReportUtil$sendCommonMessageResponse$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:106:0x0263  */
            /* JADX WARN: Removed duplicated region for block: B:111:0x0272  */
            /* JADX WARN: Removed duplicated region for block: B:116:0x0281  */
            /* JADX WARN: Removed duplicated region for block: B:121:0x0290  */
            /* JADX WARN: Removed duplicated region for block: B:126:0x029f  */
            /* JADX WARN: Removed duplicated region for block: B:129:0x02bc  */
            /* JADX WARN: Removed duplicated region for block: B:132:0x02c9  */
            /* JADX WARN: Removed duplicated region for block: B:135:0x02d6  */
            /* JADX WARN: Removed duplicated region for block: B:143:0x0307  */
            /* JADX WARN: Removed duplicated region for block: B:148:0x0314  */
            /* JADX WARN: Removed duplicated region for block: B:153:0x0323  */
            /* JADX WARN: Removed duplicated region for block: B:155:0x0335  */
            /* JADX WARN: Removed duplicated region for block: B:156:0x0337  */
            /* JADX WARN: Removed duplicated region for block: B:157:0x033a  */
            /* JADX WARN: Removed duplicated region for block: B:159:0x033d  */
            /* JADX WARN: Removed duplicated region for block: B:160:0x033f  */
            /* JADX WARN: Removed duplicated region for block: B:161:0x0341  */
            /* JADX WARN: Removed duplicated region for block: B:162:0x0345  */
            /* JADX WARN: Removed duplicated region for block: B:163:0x0349  */
            /* JADX WARN: Removed duplicated region for block: B:165:0x0350  */
            /* JADX WARN: Removed duplicated region for block: B:167:0x0356  */
            /* JADX WARN: Removed duplicated region for block: B:168:0x035a  */
            /* JADX WARN: Removed duplicated region for block: B:169:0x035d  */
            /* JADX WARN: Removed duplicated region for block: B:170:0x0361  */
            /* JADX WARN: Removed duplicated region for block: B:171:0x0364  */
            /* JADX WARN: Removed duplicated region for block: B:178:0x037b  */
            /* JADX WARN: Removed duplicated region for block: B:181:0x0382  */
            /* JADX WARN: Removed duplicated region for block: B:187:0x0392 A[PHI: r20
              0x0392: PHI (r20v2 com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent) = 
              (r20v1 com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent)
              (r20v1 com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent)
              (r20v3 com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent)
              (r20v3 com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent)
             binds: [B:189:0x0398, B:191:0x039c, B:184:0x038c, B:186:0x0390] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:188:0x0396  */
            /* JADX WARN: Removed duplicated region for block: B:204:0x03d0  */
            /* JADX WARN: Removed duplicated region for block: B:209:0x03e4  */
            /* JADX WARN: Removed duplicated region for block: B:212:0x03fd  */
            /* JADX WARN: Removed duplicated region for block: B:224:0x045a  */
            /* JADX WARN: Removed duplicated region for block: B:227:0x0469  */
            /* JADX WARN: Removed duplicated region for block: B:233:0x0491  */
            /* JADX WARN: Removed duplicated region for block: B:236:0x04aa  */
            /* JADX WARN: Removed duplicated region for block: B:249:0x04d6  */
            /* JADX WARN: Removed duplicated region for block: B:287:0x0582  */
            /* JADX WARN: Removed duplicated region for block: B:298:0x05b2  */
            /* JADX WARN: Removed duplicated region for block: B:299:0x05b6  */
            /* JADX WARN: Removed duplicated region for block: B:300:0x05ba  */
            /* JADX WARN: Removed duplicated region for block: B:301:0x05be  */
            /* JADX WARN: Removed duplicated region for block: B:317:0x05fc A[Catch: Exception -> 0x0620, TryCatch #0 {Exception -> 0x0620, blocks: (B:317:0x05fc, B:319:0x0604, B:321:0x060b, B:324:0x0614, B:325:0x061a, B:302:0x05c1, B:305:0x05c9, B:311:0x05db, B:313:0x05ea, B:314:0x05f3), top: B:525:0x05c1 }] */
            /* JADX WARN: Removed duplicated region for block: B:318:0x05ff  */
            /* JADX WARN: Removed duplicated region for block: B:321:0x060b A[Catch: Exception -> 0x0620, TryCatch #0 {Exception -> 0x0620, blocks: (B:317:0x05fc, B:319:0x0604, B:321:0x060b, B:324:0x0614, B:325:0x061a, B:302:0x05c1, B:305:0x05c9, B:311:0x05db, B:313:0x05ea, B:314:0x05f3), top: B:525:0x05c1 }] */
            /* JADX WARN: Removed duplicated region for block: B:324:0x0614 A[Catch: Exception -> 0x0620, TryCatch #0 {Exception -> 0x0620, blocks: (B:317:0x05fc, B:319:0x0604, B:321:0x060b, B:324:0x0614, B:325:0x061a, B:302:0x05c1, B:305:0x05c9, B:311:0x05db, B:313:0x05ea, B:314:0x05f3), top: B:525:0x05c1 }] */
            /* JADX WARN: Removed duplicated region for block: B:326:0x061e  */
            /* JADX WARN: Removed duplicated region for block: B:331:0x0654  */
            /* JADX WARN: Removed duplicated region for block: B:341:0x0675  */
            /* JADX WARN: Removed duplicated region for block: B:344:0x0682  */
            /* JADX WARN: Removed duplicated region for block: B:360:0x06c8  */
            /* JADX WARN: Removed duplicated region for block: B:361:0x06ca  */
            /* JADX WARN: Removed duplicated region for block: B:364:0x06d2  */
            /* JADX WARN: Removed duplicated region for block: B:367:0x06d8  */
            /* JADX WARN: Removed duplicated region for block: B:369:0x06df  */
            /* JADX WARN: Removed duplicated region for block: B:372:0x06eb  */
            /* JADX WARN: Removed duplicated region for block: B:398:0x078c  */
            /* JADX WARN: Removed duplicated region for block: B:399:0x0790  */
            /* JADX WARN: Removed duplicated region for block: B:403:0x07b9  */
            /* JADX WARN: Removed duplicated region for block: B:408:0x07e0  */
            /* JADX WARN: Removed duplicated region for block: B:420:0x083a  */
            /* JADX WARN: Removed duplicated region for block: B:429:0x0881  */
            /* JADX WARN: Removed duplicated region for block: B:439:0x08bc  */
            /* JADX WARN: Removed duplicated region for block: B:457:0x0949  */
            /* JADX WARN: Removed duplicated region for block: B:460:0x0958  */
            /* JADX WARN: Removed duplicated region for block: B:467:0x097e  */
            /* JADX WARN: Removed duplicated region for block: B:471:0x0987 A[Catch: all -> 0x09a2, TryCatch #1 {all -> 0x09a2, blocks: (B:469:0x0981, B:471:0x0987, B:473:0x0991, B:475:0x099d, B:474:0x0995), top: B:527:0x0981 }] */
            /* JADX WARN: Removed duplicated region for block: B:495:0x09ef  */
            /* JADX WARN: Removed duplicated region for block: B:500:0x0a08  */
            /* JADX WARN: Removed duplicated region for block: B:514:0x0a40  */
            /* JADX WARN: Removed duplicated region for block: B:515:0x0a46  */
            /* JADX WARN: Removed duplicated region for block: B:525:0x05c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:52:0x0170  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x0177  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x0183  */
            /* JADX WARN: Removed duplicated region for block: B:61:0x0187  */
            /* JADX WARN: Removed duplicated region for block: B:68:0x019a  */
            /* JADX WARN: Removed duplicated region for block: B:76:0x01b5  */
            /* JADX WARN: Removed duplicated region for block: B:79:0x01c3  */
            /* JADX WARN: Removed duplicated region for block: B:94:0x0243  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.bytedance.im.core.model.Message r38) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 2687
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.utils.report.SendMsgReportUtil$sendCommonMessageResponse$1.invoke(java.lang.Object):java.lang.Object");
            }
        }, 114), new AConsumerS121S0100000_34(AFLambdaS392S0000000_34.get$arr$(273), 114));
    }
}
