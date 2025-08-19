package kotlin.jvm.internal;

import com.bytedance.bdp.app.miniapp.business.security.DetectionCallback;
import com.bytedance.bdp.app.miniapp.business.security.SensitiveService;
import com.bytedance.bdp.app.miniapp.reader.host.ReaderDataStorageService;
import com.bytedance.bdp.app.miniapp.reader.util.ReaderEventUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.uniservice.security.UnisusSecuritySearchResult;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public class ALambdaS1S3200100_11 extends Lambda implements Function2 {
    public final int $t;
    public long j5;
    public Object l3;
    public Object l4;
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
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S3200100_11 aLambdaS1S3200100_11, Object obj, Object obj2) {
        boolean z;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        String str = aLambdaS1S3200100_11.s2;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        String str2 = "";
        if (!z) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            SensitiveService sensitiveService = ((ReaderDataStorageService) aLambdaS1S3200100_11.l4).getSensitiveService();
            String str3 = aLambdaS1S3200100_11.s2;
            if (str3 != null) {
                str2 = str3;
            }
            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("traffic");
            final ReaderDataStorageService readerDataStorageService = (ReaderDataStorageService) aLambdaS1S3200100_11.l4;
            final String str4 = aLambdaS1S3200100_11.s0;
            final String str5 = aLambdaS1S3200100_11.s1;
            final long j = aLambdaS1S3200100_11.j5;
            final AbsentValue absentValue = (AbsentValue) aLambdaS1S3200100_11.l3;
            final String str6 = aLambdaS1S3200100_11.s2;
            sensitiveService.detectAndMaskSensitiveWords(str2, arrayListArrayListOf, true, new DetectionCallback() { // from class: X.0IaS
                @Override // com.bytedance.bdp.app.miniapp.business.security.DetectionCallback
                public final void onFail(String errMsg) {
                    int length;
                    Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                    ReaderDataStorageService readerDataStorageService2 = readerDataStorageService;
                    Long l = readerDataStorageService2.runningDetectTask.get(readerDataStorageService2.generateDetectTaskKey(str4, str5));
                    long j2 = j;
                    if (l != null && l.longValue() == j2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("detect title failed, errMsg=");
                        sb.append(errMsg);
                        BdpLogger.e("ReaderDataStorageService", StringBuilderCache.release(sb));
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        BdpAppContext appContext = readerDataStorageService.getAppContext();
                        String str7 = str6;
                        if (str7 != null) {
                            length = str7.length();
                        } else {
                            length = 0;
                        }
                        ReaderEventUtil.LIZJ(length, jCurrentTimeMillis2, 0L, 0L, 0, 0, MiPushMessage.KEY_TITLE, str4, str5, 1, errMsg, appContext);
                        absentValue.setValueIfAbsent("");
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("detect title ignored, currentTaskKey=");
                    sb2.append(j);
                    sb2.append(", runningDetectTaskKey=");
                    sb2.append(l);
                    BdpLogger.e("ReaderDataStorageService", StringBuilderCache.release(sb2));
                    absentValue.setError(new Exception("title detect ignored"));
                }

                @Override // com.bytedance.bdp.app.miniapp.business.security.DetectionCallback
                public final void LIZ(boolean z2, ArrayList<UnisusSecuritySearchResult> arrayList, C473310IaU c473310IaU) {
                    ReaderDataStorageService readerDataStorageService2 = readerDataStorageService;
                    Long l = readerDataStorageService2.runningDetectTask.get(readerDataStorageService2.generateDetectTaskKey(str4, str5));
                    long j2 = j;
                    int length = 0;
                    if (l != null && l.longValue() == j2) {
                        if (c473310IaU != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("detect title success, maskNum=");
                            sb.append(c473310IaU.LIZIZ);
                            BdpLogger.d("ReaderDataStorageService", StringBuilderCache.release(sb));
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            BdpAppContext appContext = readerDataStorageService.getAppContext();
                            String str7 = str6;
                            if (str7 != null) {
                                length = str7.length();
                            }
                            ReaderEventUtil.LIZJ(length, jCurrentTimeMillis2, c473310IaU.LJ, c473310IaU.LJFF, c473310IaU.LIZIZ, c473310IaU.LIZJ, MiPushMessage.KEY_TITLE, str4, str5, 0, "success", appContext);
                            absentValue.setValueIfAbsent(c473310IaU.LIZ);
                            return;
                        }
                        BdpLogger.e("ReaderDataStorageService", "detect title failed, maskResult is null");
                        absentValue.setValueIfAbsent("");
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("detect title ignored, currentTaskKey=");
                    sb2.append(j);
                    sb2.append(", runningDetectTaskKey=");
                    sb2.append(l);
                    BdpLogger.e("ReaderDataStorageService", StringBuilderCache.release(sb2));
                    absentValue.setError(new Exception("title detect ignored"));
                }
            });
            return Unit.INSTANCE;
        }
        BdpLogger.e("ReaderDataStorageService", "detect title failed, title is null or blank");
        return ((AbsentValue) aLambdaS1S3200100_11.l3).setValueIfAbsent("");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S3200100_11 aLambdaS1S3200100_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        return chainCreate.map(new ALambdaS1S3200100_11(aLambdaS1S3200100_11.s2, (String) aLambdaS1S3200100_11.l4, (ReaderDataStorageService) aLambdaS1S3200100_11.l3, (AbsentValue<String>) aLambdaS1S3200100_11.s0, aLambdaS1S3200100_11.s1, (String) aLambdaS1S3200100_11.j5, 0L)).waitIfAbsent((AbsentValue) aLambdaS1S3200100_11.l3, 1000L).map(new ALambdaS948S0100000_11((AbsentValue) aLambdaS1S3200100_11.l3, (AbsentValue<String>) 128));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S3200100_11 aLambdaS1S3200100_11, Object obj, Object obj2) {
        boolean z;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        String str = aLambdaS1S3200100_11.s1;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        String str2 = "";
        if (!z) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            SensitiveService sensitiveService = ((ReaderDataStorageService) aLambdaS1S3200100_11.l4).getSensitiveService();
            String str3 = aLambdaS1S3200100_11.s1;
            if (str3 != null) {
                str2 = str3;
            }
            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("traffic");
            final ReaderDataStorageService readerDataStorageService = (ReaderDataStorageService) aLambdaS1S3200100_11.l4;
            final String str4 = aLambdaS1S3200100_11.s0;
            final String str5 = aLambdaS1S3200100_11.s2;
            final long j = aLambdaS1S3200100_11.j5;
            final AbsentValue absentValue = (AbsentValue) aLambdaS1S3200100_11.l3;
            final String str6 = aLambdaS1S3200100_11.s1;
            sensitiveService.detectAndMaskSensitiveWords(str2, arrayListArrayListOf, true, new DetectionCallback() { // from class: X.0IaT
                @Override // com.bytedance.bdp.app.miniapp.business.security.DetectionCallback
                public final void onFail(String errMsg) {
                    int length;
                    Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                    ReaderDataStorageService readerDataStorageService2 = readerDataStorageService;
                    Long l = readerDataStorageService2.runningDetectTask.get(readerDataStorageService2.generateDetectTaskKey(str4, str5));
                    long j2 = j;
                    if (l != null && l.longValue() == j2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("detect content failed, errMsg=");
                        sb.append(errMsg);
                        BdpLogger.e("ReaderDataStorageService", StringBuilderCache.release(sb));
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        BdpAppContext appContext = readerDataStorageService.getAppContext();
                        String str7 = str6;
                        if (str7 != null) {
                            length = str7.length();
                        } else {
                            length = 0;
                        }
                        ReaderEventUtil.LIZJ(length, jCurrentTimeMillis2, 0L, 0L, 0, 0, MiPushMessage.KEY_CONTENT, str4, str5, 1, errMsg, appContext);
                        absentValue.setValueIfAbsent("");
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("detect content ignored, currentTaskKey=");
                    sb2.append(j);
                    sb2.append(", runningDetectTaskKey=");
                    sb2.append(l);
                    BdpLogger.e("ReaderDataStorageService", StringBuilderCache.release(sb2));
                    absentValue.setError(new Exception("content detect ignored"));
                }

                @Override // com.bytedance.bdp.app.miniapp.business.security.DetectionCallback
                public final void LIZ(boolean z2, ArrayList<UnisusSecuritySearchResult> arrayList, C473310IaU c473310IaU) {
                    ReaderDataStorageService readerDataStorageService2 = readerDataStorageService;
                    Long l = readerDataStorageService2.runningDetectTask.get(readerDataStorageService2.generateDetectTaskKey(str4, str5));
                    long j2 = j;
                    int length = 0;
                    if (l != null && l.longValue() == j2) {
                        if (c473310IaU != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("detect content success, maskNum=");
                            sb.append(c473310IaU.LIZIZ);
                            BdpLogger.d("ReaderDataStorageService", StringBuilderCache.release(sb));
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            BdpAppContext appContext = readerDataStorageService.getAppContext();
                            String str7 = str6;
                            if (str7 != null) {
                                length = str7.length();
                            }
                            ReaderEventUtil.LIZJ(length, jCurrentTimeMillis2, c473310IaU.LJ, c473310IaU.LJFF, c473310IaU.LIZIZ, c473310IaU.LIZJ, MiPushMessage.KEY_CONTENT, str4, str5, 0, "success", appContext);
                            absentValue.setValueIfAbsent(c473310IaU.LIZ);
                            return;
                        }
                        BdpLogger.e("ReaderDataStorageService", "detect content failed, maskResult is null");
                        absentValue.setValueIfAbsent("");
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("detect content ignored, currentTaskKey=");
                    sb2.append(j);
                    sb2.append(", runningDetectTaskKey=");
                    sb2.append(l);
                    BdpLogger.e("ReaderDataStorageService", StringBuilderCache.release(sb2));
                    absentValue.setError(new Exception("content detect ignored"));
                }
            });
            return Unit.INSTANCE;
        }
        BdpLogger.e("ReaderDataStorageService", "detect content failed, content is null or blank");
        return ((AbsentValue) aLambdaS1S3200100_11.l3).setValueIfAbsent("");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1S3200100_11 aLambdaS1S3200100_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        return chainCreate.map(new ALambdaS1S3200100_11(aLambdaS1S3200100_11.s1, (String) aLambdaS1S3200100_11.l4, (ReaderDataStorageService) aLambdaS1S3200100_11.l3, (AbsentValue<String>) aLambdaS1S3200100_11.s0, aLambdaS1S3200100_11.s2, (String) aLambdaS1S3200100_11.j5, 2L)).waitIfAbsent((AbsentValue) aLambdaS1S3200100_11.l3, 1000L).map(new ALambdaS948S0100000_11((AbsentValue) aLambdaS1S3200100_11.l3, (AbsentValue<String>) 129));
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0000: IPUT (r10 I:int), (r2 I:kotlin.jvm.internal.ALambdaS1S3200100_11) (LINE:117702656) kotlin.jvm.internal.ALambdaS1S3200100_11.$t int, block:B:2:0x0000 */
    public ALambdaS1S3200100_11(java.lang.String r3, java.lang.String r4, com.bytedance.bdp.app.miniapp.reader.host.ReaderDataStorageService r5, com.bytedance.bdp.appbase.chain.AbsentValue<java.lang.String> r6, java.lang.String r7, java.lang.String r8, long r9) {
        /*
            r2 = this;
            r2.$t = r10
            if (r10 == 0) goto L16
            r1 = r2
            r1.s1 = r3
            r1.l4 = r4
            r1.l3 = r5
            r1.s0 = r6
            r1.s2 = r7
            r1.j5 = r8
            r0 = 2
        L12:
            r1.<init>(r0)
            return
        L16:
            r1 = r2
            r1.s2 = r3
            r1.l4 = r4
            r1.l3 = r5
            r1.s0 = r6
            r1.s1 = r7
            r1.j5 = r8
            r0 = 2
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1S3200100_11.<init>(java.lang.String, com.bytedance.bdp.app.miniapp.reader.host.ReaderDataStorageService, com.bytedance.bdp.appbase.chain.AbsentValue, java.lang.String, java.lang.String, long, int):void");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0000: IPUT (r10 I:int), (r2 I:kotlin.jvm.internal.ALambdaS1S3200100_11) (LINE:117768192) kotlin.jvm.internal.ALambdaS1S3200100_11.$t int, block:B:2:0x0000 */
    public ALambdaS1S3200100_11(com.bytedance.bdp.appbase.chain.AbsentValue r3, com.bytedance.bdp.appbase.chain.AbsentValue<java.lang.String> r4, java.lang.String r5, com.bytedance.bdp.app.miniapp.reader.host.ReaderDataStorageService r6, java.lang.String r7, java.lang.String r8, long r9) {
        /*
            r2 = this;
            r2.$t = r10
            int r10 = 1 - r10
            if (r10 == 0) goto L18
            r1 = r2
            r1.l3 = r3
            r1.s1 = r4
            r1.l4 = r5
            r1.s0 = r6
            r1.s2 = r7
            r1.j5 = r8
            r0 = 2
        L14:
            r1.<init>(r0)
            return
        L18:
            r1 = r2
            r1.l3 = r3
            r1.s2 = r4
            r1.l4 = r5
            r1.s0 = r6
            r1.s1 = r7
            r1.j5 = r8
            r0 = 2
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1S3200100_11.<init>(com.bytedance.bdp.appbase.chain.AbsentValue, java.lang.String, com.bytedance.bdp.app.miniapp.reader.host.ReaderDataStorageService, java.lang.String, java.lang.String, long, int):void");
    }
}
