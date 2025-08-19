package kotlin.jvm.internal;

import X.C2222881BsZ;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.reader.host.ReaderDataStorageService;
import com.bytedance.bdp.app.miniapp.reader.util.ReaderEventUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class ALambdaS0S1200300_47 extends Lambda implements Function0 {
    public final int $t;
    public long j3;
    public long j4;
    public long j5;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1200300_47 aLambdaS0S1200300_47) {
        ReaderEventUtil.LIZIZ(((ReaderDataStorageService) aLambdaS0S1200300_47.l2).getAppContext(), "user", "userContentsStatus", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aLambdaS0S1200300_47.l1).length(), aLambdaS0S1200300_47.j5, 0L, "read", true, aLambdaS0S1200300_47.j4, 0L, aLambdaS0S1200300_47.j3, ((ReaderDataStorageService) aLambdaS0S1200300_47.l2).calculateUserStorageSizeSum(), 0L, 0L, aLambdaS0S1200300_47.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S1200300_47 aLambdaS0S1200300_47) {
        ReaderEventUtil.LIZIZ(((ReaderDataStorageService) aLambdaS0S1200300_47.l2).getAppContext(), "sdk", "contents", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aLambdaS0S1200300_47.l1).length(), aLambdaS0S1200300_47.j5, 0L, "read", true, aLambdaS0S1200300_47.j4, 0L, aLambdaS0S1200300_47.j3, ((ReaderDataStorageService) aLambdaS0S1200300_47.l2).calculateSdkStorageSizeSum(), 0L, 0L, aLambdaS0S1200300_47.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S1200300_47 aLambdaS0S1200300_47) {
        ReaderEventUtil.LIZIZ(((ReaderDataStorageService) aLambdaS0S1200300_47.l2).getAppContext(), "sdk", "contents", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aLambdaS0S1200300_47.l1).length(), aLambdaS0S1200300_47.j5, 0L, "read", true, aLambdaS0S1200300_47.j4, 0L, aLambdaS0S1200300_47.j3, ((ReaderDataStorageService) aLambdaS0S1200300_47.l2).calculateSdkStorageSizeSum(), 0L, 0L, aLambdaS0S1200300_47.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1200300_47 aLambdaS0S1200300_47) {
        long length;
        JSONObject jSONObject;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        long jCalculateSdkStorageSizeSum = ((ReaderDataStorageService) aLambdaS0S1200300_47.l2).calculateSdkStorageSizeSum();
        BdpAppContext appContext = ((ReaderDataStorageService) aLambdaS0S1200300_47.l2).getAppContext();
        C2222881BsZ c2222881BsZ = (C2222881BsZ) aLambdaS0S1200300_47.l1;
        if (c2222881BsZ != null && (jSONObject = c2222881BsZ.LJIIIIZZ) != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) != null) {
            length = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length();
        } else {
            length = 0;
        }
        ReaderEventUtil.LIZIZ(appContext, "sdk", "contents", length, aLambdaS0S1200300_47.j5, 0L, "read", true, aLambdaS0S1200300_47.j4, 0L, aLambdaS0S1200300_47.j3, jCalculateSdkStorageSizeSum, 0L, 0L, aLambdaS0S1200300_47.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1200300_47(ReaderDataStorageService readerDataStorageService, C2222881BsZ c2222881BsZ, long j, long j2, long j3, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = readerDataStorageService;
        this.l1 = c2222881BsZ;
        this.j5 = j;
        this.j4 = j2;
        this.j3 = j3;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1200300_47(ReaderDataStorageService readerDataStorageService, JSONObject jSONObject, long j, long j2, long j3, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = readerDataStorageService;
        this.l1 = jSONObject;
        this.j5 = j;
        this.j4 = j2;
        this.j3 = j3;
        this.s0 = str;
    }
}
