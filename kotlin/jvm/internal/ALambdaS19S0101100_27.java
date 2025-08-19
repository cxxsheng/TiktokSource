package kotlin.jvm.internal;

import X.C1249490iVk;
import X.C1296300jjF;
import X.InterfaceC832770Weu;
import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.timon.log.TMLogCollector;
import com.bytedance.timon.log.TMLogCollectorWrapper;
import com.bytedance.timon.log.codec_v2.AppModeUpdate;
import com.bytedance.timon.log.codec_v2.TagPacket;
import com.bytedance.timon.log.trace.TMBloomFilter;
import com.bytedance.timonbase.TMEnv;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes21.dex */
public class ALambdaS19S0101100_27 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public long j2;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS19S0101100_27 aLambdaS19S0101100_27) {
        super/*com.bytedance.timon.log.TMLogCollector*/.LJI(aLambdaS19S0101100_27.i1, aLambdaS19S0101100_27.j2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS19S0101100_27 aLambdaS19S0101100_27) throws JSONException {
        C1249490iVk c1249490iVk = ((TMLogCollector) aLambdaS19S0101100_27.l0).LJIILIIL;
        if (c1249490iVk != null) {
            C1296300jjF c1296300jjF = TagPacket.LIZ;
            c1249490iVk.LIZ(new AppModeUpdate((int) (aLambdaS19S0101100_27.j2 - ((Number) TagPacket.LIZIZ.getValue()).longValue()), (byte) aLambdaS19S0101100_27.i1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS19S0101100_27 aLambdaS19S0101100_27) throws IOException {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
        boolean z = TMEnv.LIZ;
        Application application = TMEnv.LJ;
        if (application != null) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(application);
        } else {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = null;
        }
        MappedByteBuffer map = new RandomAccessFile(new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "timon_stack_hash_bloom_filter_array2.dat"), "rw").getChannel().map(FileChannel.MapMode.READ_WRITE, 0L, ((TMBloomFilter.PersistBitArray) aLambdaS19S0101100_27.l0).LJ);
        long jCurrentTimeMillis = System.currentTimeMillis();
        TMBloomFilter.PersistBitArray persistBitArray = (TMBloomFilter.PersistBitArray) aLambdaS19S0101100_27.l0;
        if (jCurrentTimeMillis - persistBitArray.LIZ > aLambdaS19S0101100_27.i1 * 86400000 || persistBitArray.LJ != persistBitArray.LIZIZ || persistBitArray.LIZJ != aLambdaS19S0101100_27.j2) {
            InterfaceC832770Weu interfaceC832770Weu = TMBloomFilter.PersistBitArray.LJFF;
            interfaceC832770Weu.putLong("bf_create_time", jCurrentTimeMillis);
            interfaceC832770Weu.putInt("bf_size", ((TMBloomFilter.PersistBitArray) aLambdaS19S0101100_27.l0).LJ);
            interfaceC832770Weu.putLong("update_version_code", aLambdaS19S0101100_27.j2);
            int i = ((TMBloomFilter.PersistBitArray) aLambdaS19S0101100_27.l0).LJ;
            for (int i2 = 0; i2 < i; i2++) {
                map.put(i2, (byte) 0);
            }
        }
        return map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S0101100_27(TMLogCollectorWrapper tMLogCollectorWrapper, int i, long j, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = tMLogCollectorWrapper;
        this.i1 = i;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S0101100_27(TMBloomFilter.PersistBitArray persistBitArray, long j, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = persistBitArray;
        this.j2 = j;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S0101100_27(TMLogCollector tMLogCollector, long j, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = tMLogCollector;
        this.j2 = j;
        this.i1 = i;
    }
}
