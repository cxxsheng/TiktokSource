package com.bytedance.libcore.datastore;

import X.AbstractC1273700j8n;
import X.C1273100j7p;
import X.C1273190j7y;
import X.C1273660j8j;
import X.C1273670j8k;
import X.C1273690j8m;
import X.C1273750j8s;
import X.C1273850j92;
import X.C1273870j94;
import X.C1274490jA4;
import X.C1274500jA5;
import X.C1274720jAR;
import X.InterfaceC1273880j95;
import android.content.Context;
import android.os.Environment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.libcore.config.ScalpelPerfConfigHelper;
import com.bytedance.libcore.context.SAppContext;
import com.bytedance.libcore.datastore.PerfInfoType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.protos.BlockMethod;
import com.bytedance.scalpel.protos.EvilMethodInfoMsg;
import com.bytedance.scalpel.protos.EvilMethodTraceInfoMsg;
import com.bytedance.scalpel.protos.MethodMapping;
import com.squareup.wire.Message;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.xiaomi.mipush.sdk.Constants;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class FeedbackPerfDataConsumer implements InterfaceC1273880j95 {
    public static final FeedbackPerfDataConsumer LIZ = new FeedbackPerfDataConsumer();
    public static final ArrayList<Integer> LIZIZ;
    public static final File LIZJ;
    public static final Lazy LIZLLL;
    public static final Map<Integer, C1273660j8j> LJ;
    public static final Lazy LJFF;

    public static C1273190j7y LIZIZ() {
        return (C1273190j7y) LJFF.getValue();
    }

    static {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
        int i;
        int i2;
        PerfInfoType perfInfoType = PerfInfoType.TypeEvilMethod;
        PerfInfoType perfInfoType2 = PerfInfoType.TypeEvilMethodV2;
        LIZIZ = CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf(perfInfoType.getValue()), Integer.valueOf(perfInfoType2.getValue()));
        Context context = SAppContext.LIZ.context();
        if (context == null) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = null;
        } else {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
        }
        LIZJ = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "serialized.scal");
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(137));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJ = linkedHashMap;
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(138));
        if (ScalpelPerfConfigHelper.LIZ()) {
            i = 20;
        } else {
            i = 60;
        }
        if (LIZIZ().LIZIZ) {
            Integer numValueOf = Integer.valueOf(PerfInfoType.TypeFps.getValue());
            if (ScalpelPerfConfigHelper.LIZ()) {
                i2 = 250;
            } else {
                i2 = LivePhotoEditExperiments.DEFAULT;
            }
            linkedHashMap.put(numValueOf, new C1273660j8j(i2));
        }
        if (LIZIZ().LJFF) {
            linkedHashMap.put(Integer.valueOf(PerfInfoType.TypeCpu.getValue()), new C1273660j8j(i));
            linkedHashMap.put(Integer.valueOf(PerfInfoType.TypeCpuException.getValue()), new C1273660j8j(1));
        }
        if (LIZIZ().LIZJ) {
            linkedHashMap.put(Integer.valueOf(perfInfoType.getValue()), new C1273660j8j(1));
            linkedHashMap.put(Integer.valueOf(perfInfoType2.getValue()), new C1273660j8j(1));
        }
        if (LIZIZ().LIZLLL) {
            linkedHashMap.put(Integer.valueOf(PerfInfoType.TypeMemory.getValue()), new C1273660j8j(i));
        }
        if (LIZIZ().LJII) {
            linkedHashMap.put(Integer.valueOf(PerfInfoType.TypePlayerBlock.getValue()), new C1273660j8j(i));
        }
        if (LIZIZ().LJI) {
            linkedHashMap.put(Integer.valueOf(PerfInfoType.TypePower.getValue()), new C1273660j8j(i));
        }
        if (LIZIZ().LJIIIIZZ) {
            linkedHashMap.put(Integer.valueOf(PerfInfoType.TypeCrash.getValue()), new C1273660j8j(20));
        }
    }

    public static void LIZJ() {
        AbstractC1273700j8n c1273690j8m;
        File file = LIZJ;
        if (file.exists() && file.canRead()) {
            System.currentTimeMillis();
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
            for (C1273660j8j c1273660j8j : ((LinkedHashMap) LJ).values()) {
                ((ArrayList) c1273660j8j.LIZJ).clear();
                c1273660j8j.LIZIZ = 0;
            }
            while (true) {
                if (dataInputStream.available() <= 24) {
                    break;
                }
                if (dataInputStream.readInt() != 1935892844) {
                    C1273100j7p.LIZIZ("formed file: not enough after magic", "Scalpel");
                    break;
                }
                final long j = dataInputStream.readLong();
                int i = dataInputStream.readInt();
                int i2 = dataInputStream.readInt();
                if (dataInputStream.available() < i2) {
                    C1273100j7p.LIZIZ("formed file: not enough for data", "Scalpel");
                    break;
                }
                byte[] bArr = new byte[i2];
                dataInputStream.read(bArr);
                if (j > ((Number) LIZLLL.getValue()).longValue() && !LIZIZ.contains(Integer.valueOf(i))) {
                    if (i == PerfInfoType.TypeFps.getValue()) {
                        c1273690j8m = new C1273690j8m(j);
                    } else if (i == PerfInfoType.TypeCpu.getValue()) {
                        c1273690j8m = new C1274490jA4(j);
                    } else if (i == PerfInfoType.TypeEvilMethod.getValue()) {
                        c1273690j8m = new AbstractC1273700j8n(j) { // from class: X.0j93
                            public final long[] LIZLLL = new long[0];
                            public final PerfInfoType LJ = PerfInfoType.TypeEvilMethod;

                            @Override // X.AbstractC1273700j8n
                            public final PerfInfoType LIZIZ() {
                                return this.LJ;
                            }

                            @Override // X.AbstractC1273700j8n
                            public final Message<?, ?> LIZ() {
                                if (this.LIZJ == null) {
                                    EvilMethodInfoMsg.Builder builder = new EvilMethodInfoMsg.Builder();
                                    builder.time_base = 0L;
                                    for (long j2 : this.LIZLLL) {
                                        builder.methods.add(Long.valueOf(j2));
                                    }
                                    this.LIZJ = builder.build();
                                }
                                Message<?, ?> message = this.LIZJ;
                                Intrinsics.checkNotNull(message);
                                return message;
                            }

                            public final String toString() {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("EvilMethodInfo{timeBase=");
                                sb.append(0L);
                                sb.append(", methods.size=");
                                sb.append(this.LIZLLL.length);
                                sb.append('}');
                                return StringBuilderCache.release(sb);
                            }
                        };
                    } else if (i == PerfInfoType.TypeMemory.getValue()) {
                        c1273690j8m = new C1274720jAR(j);
                    } else if (i == PerfInfoType.TypePlayerBlock.getValue()) {
                        c1273690j8m = new C1273750j8s(j);
                    } else if (i == PerfInfoType.TypePower.getValue()) {
                        c1273690j8m = new C1273850j92(j);
                    } else if (i == PerfInfoType.TypeCrash.getValue()) {
                        c1273690j8m = new C1273870j94(j, SCrashType.UnknownCrash.getValue());
                    } else if (i == PerfInfoType.TypeEvilMethodV2.getValue()) {
                        c1273690j8m = new AbstractC1273700j8n(j) { // from class: X.0jAh
                            public final List<BlockMethod> LIZLLL = new ArrayList();
                            public final List<MethodMapping> LJ = new ArrayList();
                            public final PerfInfoType LJFF = PerfInfoType.TypeEvilMethodV2;

                            @Override // X.AbstractC1273700j8n
                            public final PerfInfoType LIZIZ() {
                                return this.LJFF;
                            }

                            @Override // X.AbstractC1273700j8n
                            public final Message<?, ?> LIZ() {
                                if (this.LIZJ == null) {
                                    EvilMethodTraceInfoMsg.Builder builder = new EvilMethodTraceInfoMsg.Builder();
                                    builder.block_method_list = this.LIZLLL;
                                    builder.method_mapping = this.LJ;
                                    this.LIZJ = builder.build();
                                }
                                Message<?, ?> message = this.LIZJ;
                                Intrinsics.checkNotNull(message);
                                return message;
                            }
                        };
                    } else if (i == PerfInfoType.TypeCpuException.getValue()) {
                        c1273690j8m = new C1274500jA5(j);
                    }
                    c1273690j8m.LIZIZ = bArr;
                    C1273660j8j c1273660j8j2 = (C1273660j8j) ((LinkedHashMap) LJ).get(Integer.valueOf(i));
                    if (c1273660j8j2 != null) {
                        c1273660j8j2.LIZ(c1273690j8m);
                    }
                }
            }
            dataInputStream.close();
        }
    }

    public static void LIZLLL(boolean z) {
        try {
            if (Environment.getDataDirectory().getFreeSpace() > 52428800) {
                File file = LIZJ;
                if (!file.exists()) {
                    try {
                        file.createNewFile();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lib.dat17.FeedbackPerfDataConsumer", "saveData$libcore_feedback_release", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return;
                    }
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
                try {
                    Iterator it = ((LinkedHashMap) LJ).values().iterator();
                    while (it.hasNext()) {
                        Iterator it2 = ((ArrayList) ((C1273660j8j) it.next()).LIZJ).iterator();
                        while (it2.hasNext()) {
                            AbstractC1273700j8n abstractC1273700j8n = (AbstractC1273700j8n) it2.next();
                            if (!LIZIZ.contains(Integer.valueOf(abstractC1273700j8n.LIZIZ().getValue())) && (!z || jCurrentTimeMillis - abstractC1273700j8n.LIZ <= Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL)) {
                                long j = abstractC1273700j8n.LIZ;
                                int value = abstractC1273700j8n.LIZIZ().getValue();
                                if (abstractC1273700j8n.LIZIZ == null) {
                                    abstractC1273700j8n.LIZIZ = abstractC1273700j8n.LIZ().encode();
                                }
                                byte[] bArr = abstractC1273700j8n.LIZIZ;
                                Intrinsics.checkNotNull(bArr);
                                C1273670j8k c1273670j8k = new C1273670j8k(j, value, bArr);
                                dataOutputStream.writeInt(1935892844);
                                dataOutputStream.writeLong(c1273670j8k.LIZ);
                                dataOutputStream.writeInt(c1273670j8k.LIZIZ);
                                dataOutputStream.writeInt(c1273670j8k.LIZJ.length);
                                dataOutputStream.write(c1273670j8k.LIZJ);
                            }
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.lib.dat17.FeedbackPerfDataConsumer", "saveData$libcore_feedback_release", "java/lang/Exception", ProfileManager.VERSION);
                }
                dataOutputStream.close();
                return;
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.lib.ut.StorageUtil", "freeSize", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
        C1273100j7p.LIZIZ("free space not full to write msg", "Scalpel");
    }

    @Override // X.InterfaceC1273880j95
    public final void LIZ(final long j, final PerfInfoType dataType, final Message<?, ?> message) {
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Intrinsics.checkNotNullParameter(message, "message");
        if (!LIZIZ().LJIIIZ) {
            return;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) LJ;
        C1273660j8j c1273660j8j = (C1273660j8j) linkedHashMap.get(Integer.valueOf(dataType.getValue()));
        if (c1273660j8j == null) {
            return;
        }
        for (C1273660j8j c1273660j8j2 : linkedHashMap.values()) {
            if (((ArrayList) c1273660j8j2.LIZJ).size() == c1273660j8j2.LIZ) {
                break;
            }
        }
        c1273660j8j.LIZ(new AbstractC1273700j8n(j, dataType, message) { // from class: X.0j8l
            public final PerfInfoType LIZLLL;
            public final /* synthetic */ Message<?, ?> LJ;

            @Override // X.AbstractC1273700j8n
            public final Message<?, ?> LIZ() {
                return this.LJ;
            }

            @Override // X.AbstractC1273700j8n
            public final PerfInfoType LIZIZ() {
                return this.LIZLLL;
            }

            {
                this.LJ = message;
                this.LIZLLL = dataType;
            }
        });
    }
}
