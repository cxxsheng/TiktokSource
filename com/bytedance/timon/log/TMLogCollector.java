package com.bytedance.timon.log;

import X.C1243720iMR;
import X.C1245370iP6;
import X.C1245400iP9;
import X.C1246500iQv;
import X.C1249250iVM;
import X.C1249260iVN;
import X.C1249490iVk;
import X.C1249500iVl;
import X.C1249510iVm;
import X.C1249520iVn;
import X.C1249540iVp;
import X.C1296300jjF;
import X.C408401bb;
import X.InterfaceC1245120iOh;
import X.InterfaceC1249600iVv;
import X.InterfaceC968670bCo;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.log.codec_v2.ApiCall;
import com.bytedance.timon.log.codec_v2.PageTrace;
import com.bytedance.timon.log.codec_v2.TagBody;
import com.bytedance.timon.log.codec_v2.TagPacket;
import com.bytedance.timon.log.formatter.JsonFormatter;
import com.bytedance.timon.log.model.TimonLog;
import com.bytedance.timon.log.trace.HashTraceHolder;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.TMInjection;
import com.bytedance.timonbase.report.TMDataCollector;
import com.bytedance.timonbase.scene.ScenesDetector;
import com.coremedia.iso.boxes.UserBox;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS363S0000000_10;
import kotlin.jvm.internal.ALambdaS0S0112100_27;
import kotlin.jvm.internal.ALambdaS18S1200100_27;
import kotlin.jvm.internal.ALambdaS19S0101100_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class TMLogCollector implements InterfaceC968670bCo {
    public boolean LIZIZ;
    public int LJII;
    public int LJIIIIZZ;
    public C1249490iVk LJIILIIL;
    public final InterfaceC1245120iOh LJIILJJIL;
    public final Function1<Long, ByteBuffer> LJIILL;
    public final byte LJIILLIIL;
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public List<String> LIZJ = CollectionsKt__CollectionsJVMKt.listOf("api_params");
    public int LIZLLL = 10000;
    public final C1249250iVM LJ = new C1249250iVM();
    public final C1249500iVl LJFF = new C1249500iVl();
    public InterfaceC1249600iVv LJI = JsonFormatter.LIZIZ;
    public final byte[] LJIIIZ = new byte[16];
    public final byte[] LJIIJ = new byte[16];
    public final byte[] LJIIJJI = new byte[16];
    public final byte[] LJIIL = new byte[12];

    public final void LIZIZ() {
        C1249500iVl c1249500iVl = this.LJFF;
        if (c1249500iVl.LJI - c1249500iVl.LIZLLL < 32) {
            LIZLLL("overflow");
        }
    }

    public final void LIZLLL(String str) {
        int i;
        byte[] bArr;
        TimonLog timonLog;
        C1249260iVN c1249260iVNLIZJ = this.LJFF.LIZJ();
        if (c1249260iVNLIZJ != null) {
            try {
                byte b = c1249260iVNLIZJ.LIZLLL;
                if (b <= 3) {
                    if (b >= 3) {
                        C1249490iVk c1249490iVk = this.LJIILIIL;
                        if (c1249490iVk != null) {
                            c1249490iVk.LIZIZ(str);
                            return;
                        }
                        return;
                    }
                    if (b == 2) {
                        i = 16;
                    } else {
                        i = 12;
                    }
                    int length = c1249260iVNLIZJ.LJI;
                    int i2 = this.LJFF.LJI;
                    if (length > i2) {
                        length = i2;
                    }
                    LinkedList linkedList = new LinkedList();
                    if (b != 2) {
                        bArr = this.LJIIL;
                    } else {
                        bArr = this.LJIIJJI;
                    }
                    TimonLog timonLogLIZ = null;
                    while (length >= i) {
                        ByteBuffer byteBuffer = this.LJFF.LIZJ;
                        if (byteBuffer != null) {
                            byteBuffer.get(bArr);
                        }
                        if (TMEnv.LIZ) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("read: ");
                            timonLog = timonLogLIZ;
                            sb.append(ArraysKt___ArraysKt.joinToString$default(bArr, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) AFLambdaS363S0000000_10.get$arr$(19), 31, (Object) null));
                            C1243720iMR.LIZ("TMLogCollector", StringBuilderCache.release(sb));
                        } else {
                            timonLog = timonLogLIZ;
                        }
                        timonLogLIZ = C1249510iVm.LIZ(bArr, this.LJ, c1249260iVNLIZJ.LIZLLL);
                        if (timonLogLIZ != null) {
                            if (timonLogLIZ.LIZJ == TimonLog.LogType.Group && timonLog != null) {
                                int i3 = timonLogLIZ.LJIIIIZZ;
                                if (i3 > 10) {
                                    linkedList.add(TimonLog.LIZ(timonLog, i3, 1983));
                                } else {
                                    long j = timonLog.LIZLLL;
                                    TimonLog timonLogLIZ2 = TimonLog.LIZ(timonLog, 0, 2047);
                                    IntRange intRangeUntil = RangesKt___RangesKt.until(0, timonLogLIZ.LJIIIIZZ);
                                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
                                    Iterator<Integer> it = intRangeUntil.iterator();
                                    while (it.hasNext()) {
                                        ((IntIterator) it).nextInt();
                                        arrayList.add(Long.valueOf(j));
                                    }
                                    timonLogLIZ2.LIZJ().clear();
                                    timonLogLIZ2.LIZJ().addAll(arrayList);
                                    linkedList.add(timonLogLIZ2);
                                }
                                timonLogLIZ = timonLog;
                            } else {
                                linkedList.add(timonLogLIZ);
                            }
                        } else {
                            timonLogLIZ = timonLog;
                        }
                        if (linkedList.size() >= this.LIZLLL) {
                            LJII(linkedList, c1249260iVNLIZJ, str);
                            linkedList = new LinkedList();
                            timonLogLIZ = null;
                        }
                        length -= bArr.length;
                    }
                    if (!linkedList.isEmpty()) {
                        LJII(linkedList, c1249260iVNLIZJ, str);
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("read version = ");
                    sb2.append((int) b);
                    sb2.append(", maxSupportVersion=3");
                    throw new IllegalStateException(StringBuilderCache.release(sb2));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.tim.log.TMLogCollector", "internalReport", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("internalReportError:");
                sb3.append(e.getMessage());
                C1245400iP9.LIZ(StringBuilderCache.release(sb3));
            }
        }
        this.LJFF.LIZIZ(this.LJIILLIIL);
    }

    public void LJI(int i, long j) {
        if (!this.LIZ.get()) {
            return;
        }
        this.LJIILJJIL.LIZ(new ALambdaS19S0101100_27(this, j, i, 0));
    }

    public void LJ(String str, PageTrace.Lifecycle lifecycle, long j) {
        if (!this.LIZ.get()) {
            return;
        }
        this.LJIILJJIL.LIZ(new ALambdaS18S1200100_27(this, j, str, lifecycle, 0));
    }

    public TMLogCollector(C1245370iP6 c1245370iP6, Function1 function1, byte b) {
        this.LJIILJJIL = c1245370iP6;
        this.LJIILL = function1;
        this.LJIILLIIL = b;
    }

    public final void LJII(List<TimonLog> list, C1249260iVN c1249260iVN, String str) throws JSONException {
        C1249540iVp c1249540iVp;
        Object next;
        JSONObject jSONObject = new JSONObject();
        if (list.isEmpty()) {
            c1249540iVp = new C1249540iVp(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), null, 26);
        } else {
            ArrayList arrayList = new ArrayList();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (TimonLog timonLog : list) {
                if (timonLog.LIZJ == TimonLog.LogType.ApiCall && timonLog.LJIIIIZZ == 0) {
                    Integer numValueOf = Integer.valueOf(timonLog.LJ);
                    Object linkedList = linkedHashMap.get(numValueOf);
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                        linkedHashMap.put(numValueOf, linkedList);
                    }
                    List list2 = (List) linkedList;
                    Iterator it = list2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            Pair pair = (Pair) next;
                            if (Intrinsics.areEqual(timonLog.LJFF, ((TimonLog) pair.getFirst()).LJFF) && timonLog.LJI == ((TimonLog) pair.getFirst()).LJI && C408401bb.LIZIZ(timonLog.LJII, ((TimonLog) pair.getFirst()).LJII) && timonLog.LJIIJJI == ((TimonLog) pair.getFirst()).LJIIJJI && timonLog.LJIIL == ((TimonLog) pair.getFirst()).LJIIL) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    Pair pair2 = (Pair) next;
                    if (pair2 != null) {
                        ((LinkedList) pair2.getSecond()).addAll(timonLog.LIZJ());
                    } else {
                        list2.add(new Pair(timonLog, new LinkedList()));
                    }
                } else {
                    arrayList.add(timonLog);
                }
            }
            Iterator it2 = linkedHashMap.values().iterator();
            while (it2.hasNext()) {
                for (Pair pair3 : (List) it2.next()) {
                    if (((AbstractCollection) pair3.getSecond()).isEmpty()) {
                        arrayList.add(pair3.getFirst());
                    } else {
                        ((TimonLog) pair3.getFirst()).LIZJ().addAll((List) pair3.getSecond());
                        arrayList.add(pair3.getFirst());
                    }
                }
            }
            c1249540iVp = new C1249540iVp(arrayList, CollectionsKt__CollectionsKt.emptyList(), null, 26);
        }
        String str2 = this.LJI.format(c1249540iVp);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
        jSONObject.put(UserBox.TYPE, StringsKt__StringsJVMKt.replace$default(string, Constants.ACCEPT_TIME_SEPARATOR_SERVER, "", false, 4, (Object) null));
        jSONObject.put("data", str2);
        jSONObject.put("data_type", this.LJI.name());
        jSONObject.put("data_length", str2.length());
        jSONObject.put("data_version", Byte.valueOf(c1249260iVN.LIZLLL));
        jSONObject.put("batch_upload_size", this.LIZLLL);
        jSONObject.put("log_size", list.size());
        jSONObject.put("trigger_scene", str);
        jSONObject.put("compressed_size", c1249540iVp.LIZ.size());
        jSONObject.put(Constants.EXTRA_KEY_APP_VERSION_CODE, c1249260iVN.LJ);
        jSONObject.put("timon_sdk_version", c1249260iVN.LIZ);
        boolean z = TMEnv.LIZ;
        jSONObject.put("process_name", C1246500iQv.LIZ());
        TMDataCollector.INSTANCE.reportAppLog("timon_action_log", jSONObject, false, null);
    }

    public void LJFF(final int i, final int i2, long j, final boolean z) {
        long jCurrentTimeMillis = j;
        if (!this.LIZ.get()) {
            return;
        }
        if (jCurrentTimeMillis == -1) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        if (this.LJIILLIIL >= 3) {
            this.LJIILJJIL.LIZ(new ALambdaS0S0112100_27(this, jCurrentTimeMillis, i, i2, z, 0));
        } else {
            final long j2 = jCurrentTimeMillis;
            this.LJIILJJIL.LIZ(new Function0<Unit>() { // from class: com.bytedance.timon.log.TMLogCollector$logShieldFilter$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    int iLIZJ = this.this$0.LJ.LIZJ(i);
                    byte[] bArr = this.this$0.LJIIIZ;
                    long j3 = j2;
                    int i3 = i2;
                    boolean z2 = z;
                    int i4 = ScenesDetector.LIZIZ;
                    ByteBuffer buffer = ByteBuffer.wrap(bArr);
                    Intrinsics.checkExpressionValueIsNotNull(buffer, "buffer");
                    long j4 = buffer.getLong();
                    long j5 = (j3 << 4) | buffer.getLong() | 5 | ((iLIZJ + 1) << 47);
                    if (z2) {
                        j5 |= 144115188075855872L;
                    }
                    buffer.rewind();
                    buffer.putLong(i3 | j4 | (i4 << 32));
                    buffer.putLong(j5);
                    TMLogCollector tMLogCollector = this.this$0;
                    C1249500iVl.LIZ(tMLogCollector.LJFF, tMLogCollector.LJIIIZ);
                    C408401bb.LIZ(this.this$0.LJIIIZ);
                    this.this$0.LIZIZ();
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public final void LIZJ(final Context context, final int i, final int i2, int i3, String str, List<String> list, final long j) throws IllegalAccessException, IllegalArgumentException {
        InterfaceC1249600iVv interfaceC1249600iVv;
        if (this.LIZ.get()) {
            return;
        }
        if (Intrinsics.areEqual(str, "protobuf")) {
            try {
                Object obj = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.timon.protobuf.ProtobufFormatter").getDeclaredField("INSTANCE").get(null);
                if (obj != null) {
                    interfaceC1249600iVv = (InterfaceC1249600iVv) obj;
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.timon.log.formatter.Formatter");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.tim.log.formatter.FormatterFactory", "obt", "java/lang/Exception", ProfileManager.VERSION);
                interfaceC1249600iVv = JsonFormatter.LIZIZ;
            }
        } else {
            interfaceC1249600iVv = new InterfaceC1249600iVv() { // from class: X.0iXB
                public static final C1296300jjF LIZ;

                @Override // X.InterfaceC1249600iVv
                public final String name() {
                    return "hybrid";
                }

                static {
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(0);
                    Intrinsics.checkExpressionValueIsNotNull(byteBufferAllocate, "ByteBuffer.allocate(0)");
                    LIZ = new C1296300jjF(byteBufferAllocate, 2);
                }

                @Override // X.InterfaceC1249600iVv
                public final String format(C1249540iVp c1249540iVp) {
                    int iLIZ;
                    LIZ.LIZ.clear();
                    for (Object obj2 : c1249540iVp.LIZLLL) {
                        if (obj2 != null) {
                            ((TagBody) obj2).pack(LIZ);
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.timon.log.codec_v2.TagBody");
                        }
                    }
                    C1296300jjF c1296300jjF = LIZ;
                    c1296300jjF.LIZ.flip();
                    C1250370iXA c1250370iXA = C1250370iXA.LJI;
                    ByteBuffer byteBuffer = c1296300jjF.LIZ;
                    int iLIZIZ = c1250370iXA.LIZIZ(byteBuffer.remaining());
                    byte[] bArrCopyOf = new byte[iLIZIZ];
                    if (byteBuffer.hasArray()) {
                        iLIZ = c1250370iXA.LIZ(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.arrayOffset() + byteBuffer.limit(), bArrCopyOf);
                        byteBuffer.position(byteBuffer.limit());
                    } else {
                        int iRemaining = byteBuffer.remaining();
                        byte[] bArr = new byte[iRemaining];
                        byteBuffer.get(bArr);
                        iLIZ = c1250370iXA.LIZ(bArr, 0, iRemaining, bArrCopyOf);
                    }
                    if (iLIZ != iLIZIZ) {
                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, iLIZ);
                    }
                    byte[] output = ByteBuffer.wrap(bArrCopyOf).array();
                    Intrinsics.checkExpressionValueIsNotNull(output, "output");
                    return new String(output, Charsets.UTF_8);
                }
            };
            if (!Intrinsics.areEqual(str, "hybrid")) {
                interfaceC1249600iVv = JsonFormatter.LIZIZ;
            }
        }
        this.LJI = interfaceC1249600iVv;
        this.LIZLLL = i3;
        this.LIZJ = list;
        this.LJIILIIL = new C1249490iVk(this.LJIILLIIL, this.LJFF, i3, this.LJI);
        this.LJIILJJIL.LIZ(new Function0<Unit>() { // from class: com.bytedance.timon.log.TMLogCollector$initial$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:82:0x0270  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 711
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.log.TMLogCollector$initial$1.invoke():java.lang.Object");
            }
        });
    }

    @Override // X.InterfaceC968670bCo
    public void LIZ(final int i, final String str, final boolean z, final Map<String, String> map, String str2, final int i2, final ApiCall.TraceType traceType, final List<? extends Throwable> list, final int i3, long j, final String str3) {
        final long jCurrentTimeMillis = j;
        if (!this.LIZ.get()) {
            return;
        }
        if (TMEnv.LIZ) {
            C1243720iMR.LIZIZ("APPMODE_DET", "LogApiCall:", Integer.valueOf(i), Integer.valueOf(i2), traceType, Integer.valueOf(i3));
        }
        if (jCurrentTimeMillis == -1) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        if (this.LJIILLIIL >= 3) {
            this.LJIILJJIL.LIZ(new Function0<Unit>() { // from class: com.bytedance.timon.log.TMLogCollector$logApiCall$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                    int[] intArray;
                    if (traceType == ApiCall.TraceType.stackHash) {
                        List list2 = list;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Integer.valueOf(HashTraceHolder.LJIIIZ.LIZIZ((Throwable) it.next())));
                        }
                        intArray = CollectionsKt___CollectionsKt.toIntArray(arrayList);
                    } else {
                        intArray = new int[]{i3};
                    }
                    C1249490iVk c1249490iVk = this.this$0.LJIILIIL;
                    if (c1249490iVk != null) {
                        C1296300jjF c1296300jjF = TagPacket.LIZ;
                        int iLongValue = (int) (jCurrentTimeMillis - ((Number) TagPacket.LIZIZ.getValue()).longValue());
                        boolean z2 = z;
                        int i4 = i;
                        String str4 = str;
                        if (str4 == null) {
                            str4 = "";
                        }
                        Type type = C1249520iVn.LIZ;
                        String json = GsonProtectorUtils.toJson(TMInjection.LIZ(), map);
                        Intrinsics.checkExpressionValueIsNotNull(json, "TMInjection.gson.toJson(params)");
                        ApiCall apiCall = new ApiCall(iLongValue, z2, i4, str4, json, (byte) i2, traceType, intArray);
                        apiCall.setSceneContext(str3);
                        c1249490iVk.LIZ(apiCall);
                    }
                    return Unit.INSTANCE;
                }
            });
        } else {
            this.LJIILJJIL.LIZ(new TMLogCollector$logApiCall$2(this, i, str, map, str2, z, jCurrentTimeMillis, i2, i3));
        }
    }
}
