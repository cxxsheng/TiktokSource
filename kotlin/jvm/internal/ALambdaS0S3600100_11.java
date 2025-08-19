package kotlin.jvm.internal;

import X.C0JOS;
import X.C0JOV;
import X.C2223361BtL;
import X.C495420JOf;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.reader.host.ReaderDataStorageService;
import com.bytedance.bdp.app.miniapp.reader.host.ReaderSettingsHelper;
import com.bytedance.bdp.app.miniapp.se.security.sensitive.SensitiveServiceImpl;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.storage.kv.AbsKVStorage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS0S3600100_11 extends Lambda implements Function2 {
    public final int $t;
    public long j9;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public Object l8;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S3600100_11 aLambdaS0S3600100_11, Object obj, Object obj2) {
        String strOptString;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        final PuppetValue puppetValueSuspendChain = map.suspendChain();
        Lazy lazy = ReaderSettingsHelper.LJI;
        if (((Boolean) lazy.getValue()).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("writeNovelData: shouldDetectWords(async), key=");
            sb.append(aLambdaS0S3600100_11.s2);
            BdpLogger.i("ReaderDataStorageService", StringBuilderCache.release(sb));
            ((Ref.LongRef) aLambdaS0S3600100_11.l7).element = System.currentTimeMillis();
            ((AbsKVStorage) aLambdaS0S3600100_11.l6).setValue(aLambdaS0S3600100_11.s2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aLambdaS0S3600100_11.l3), aLambdaS0S3600100_11.s1);
            ((Ref.LongRef) aLambdaS0S3600100_11.l5).element = System.currentTimeMillis();
            Map<String, Long> contentRecentlyUsed = ((ReaderDataStorageService) aLambdaS0S3600100_11.l8).getContentRecentlyUsed((AbsKVStorage) aLambdaS0S3600100_11.l6);
            String str = aLambdaS0S3600100_11.s2;
            long j = aLambdaS0S3600100_11.j9;
            ReaderDataStorageService readerDataStorageService = (ReaderDataStorageService) aLambdaS0S3600100_11.l8;
            AbsKVStorage absKVStorage = (AbsKVStorage) aLambdaS0S3600100_11.l6;
            contentRecentlyUsed.put(str, Long.valueOf(j));
            readerDataStorageService.updateContentRecentlyUsed(absKVStorage, contentRecentlyUsed);
            ((AbsKVStorage) aLambdaS0S3600100_11.l6).setValue("__timestamp__", String.valueOf(aLambdaS0S3600100_11.j9), "timestamp");
            AbsKVStorage absKVStorage2 = (AbsKVStorage) aLambdaS0S3600100_11.l6;
            if (absKVStorage2 instanceof C2223361BtL) {
                ((ReaderDataStorageService) aLambdaS0S3600100_11.l8).sdkBookLru((C2223361BtL) absKVStorage2);
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("writeNovelData: shouldDetectWords(sync), key=");
            sb2.append(aLambdaS0S3600100_11.s2);
            BdpLogger.i("ReaderDataStorageService", StringBuilderCache.release(sb2));
        }
        ReaderDataStorageService readerDataStorageService2 = (ReaderDataStorageService) aLambdaS0S3600100_11.l8;
        readerDataStorageService2.runningDetectTask.put(readerDataStorageService2.generateDetectTaskKey(aLambdaS0S3600100_11.s0, aLambdaS0S3600100_11.s2), Long.valueOf(aLambdaS0S3600100_11.j9));
        ((Ref.LongRef) aLambdaS0S3600100_11.l4).element = System.currentTimeMillis();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("writeNovelData: shouldDetectWords, startTimestamp=");
        sb3.append(((Ref.LongRef) aLambdaS0S3600100_11.l4).element);
        BdpLogger.i("ReaderDataStorageService", StringBuilderCache.release(sb3));
        JSONObject jSONObjectOptJSONObject = ((JSONObject) aLambdaS0S3600100_11.l3).optJSONObject("contentDetail");
        String strOptString2 = null;
        if (jSONObjectOptJSONObject != null) {
            strOptString = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_TITLE);
            strOptString2 = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_CONTENT);
        } else {
            strOptString = null;
        }
        AbsentValue absentValue = new AbsentValue();
        AbsentValue absentValue2 = new AbsentValue();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        Chain chainCombine = chainCreate.asMulti().appendJoin(new ALambdaS1S3200100_11(absentValue, (AbsentValue<String>) strOptString, (String) aLambdaS0S3600100_11.l8, (ReaderDataStorageService) aLambdaS0S3600100_11.s0, aLambdaS0S3600100_11.s2, (String) aLambdaS0S3600100_11.j9, 1L)).appendJoin(new ALambdaS1S3200100_11(absentValue2, (AbsentValue<String>) strOptString2, (String) aLambdaS0S3600100_11.l8, (ReaderDataStorageService) aLambdaS0S3600100_11.s0, aLambdaS0S3600100_11.s2, (String) aLambdaS0S3600100_11.j9, 3L)).combine(new ALambdaS51S2200000_11(strOptString, jSONObjectOptJSONObject, strOptString2, (JSONObject) aLambdaS0S3600100_11.l3, 6));
        final ReaderDataStorageService readerDataStorageService3 = (ReaderDataStorageService) aLambdaS0S3600100_11.l8;
        final String str2 = aLambdaS0S3600100_11.s0;
        final String str3 = aLambdaS0S3600100_11.s2;
        final long j2 = aLambdaS0S3600100_11.j9;
        final AbsKVStorage absKVStorage3 = (AbsKVStorage) aLambdaS0S3600100_11.l6;
        final JSONObject jSONObject = (JSONObject) aLambdaS0S3600100_11.l3;
        final String str4 = aLambdaS0S3600100_11.s1;
        final Ref.LongRef longRef = (Ref.LongRef) aLambdaS0S3600100_11.l7;
        final Ref.LongRef longRef2 = (Ref.LongRef) aLambdaS0S3600100_11.l5;
        chainCombine.certain(new Function3<Flow, Boolean, Throwable, Unit>() { // from class: com.bytedance.bdp.app.miniapp.reader.host.ReaderDataStorageService$writeNovelData$1$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x008d  */
            @Override // kotlin.jvm.functions.Function3
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.bytedance.bdp.appbase.chain.Flow r10, java.lang.Boolean r11, java.lang.Throwable r12) {
                /*
                    Method dump skipped, instructions count: 321
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.reader.host.ReaderDataStorageService$writeNovelData$1$5.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        }).start();
        if (!((Boolean) lazy.getValue()).booleanValue()) {
            puppetValueSuspendChain.suspend(1L, TimeUnit.SECONDS);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0187 A[PHI: r11
      0x0187: PHI (r11v2 org.json.JSONObject) = (r11v1 org.json.JSONObject), (r11v6 org.json.JSONObject) binds: [B:57:0x0183, B:28:0x00fb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x018c A[PHI: r11 r12
      0x018c: PHI (r11v3 org.json.JSONObject) = (r11v2 org.json.JSONObject), (r11v5 org.json.JSONObject), (r11v5 org.json.JSONObject) binds: [B:60:0x0188, B:31:0x0101, B:33:0x0105] A[DONT_GENERATE, DONT_INLINE]
      0x018c: PHI (r12v1 X.0JOc) = (r12v0 X.0JOc), (r12v3 X.0JOc), (r12v3 X.0JOc) binds: [B:60:0x0188, B:31:0x0101, B:33:0x0105] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS0S3600100_11 r19, java.lang.Object r20, java.lang.Object r21) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS0S3600100_11.invoke$1(kotlin.jvm.internal.ALambdaS0S3600100_11, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS0S3600100_11) (LINE:184745987) kotlin.jvm.internal.ALambdaS0S3600100_11.j9 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS0S3600100_11) (LINE:184745989) kotlin.jvm.internal.ALambdaS0S3600100_11.l8 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS0S3600100_11, kotlin.jvm.internal.Lambda] */
    public ALambdaS0S3600100_11(long j, long j2, SensitiveServiceImpl sensitiveServiceImpl, String str, String str2, JSONObject jSONObject, C0JOS c0jos, String str3, NetResult<C495420JOf> netResult, Ref.BooleanRef booleanRef, C0JOV c0jov) {
        long j3;
        Object obj;
        lambda.$t = c0jov;
        lambda.j9 = j3;
        lambda.l8 = obj;
        lambda.s0 = sensitiveServiceImpl;
        lambda.s1 = str;
        lambda.l4 = str2;
        lambda.l7 = jSONObject;
        lambda.s2 = c0jos;
        lambda.l5 = str3;
        lambda.l6 = netResult;
        lambda.l3 = booleanRef;
        ?? lambda = new Lambda(2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3600100_11(String str, Ref.LongRef longRef, AbsKVStorage absKVStorage, JSONObject jSONObject, String str2, Ref.LongRef longRef2, ReaderDataStorageService readerDataStorageService, long j, String str3, Ref.LongRef longRef3, int i) {
        super(2);
        this.$t = i;
        this.s2 = str;
        this.l7 = longRef;
        this.l6 = absKVStorage;
        this.l3 = jSONObject;
        this.s1 = str2;
        this.l5 = longRef2;
        this.l8 = readerDataStorageService;
        this.j9 = j;
        this.s0 = str3;
        this.l4 = longRef3;
    }
}
