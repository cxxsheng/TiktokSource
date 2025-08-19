package kotlin.jvm.internal;

import X.C5643021u;
import android.content.Context;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallBottomEntranceFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class ALambdaS34S1100100_14 extends Lambda implements Function0 {
    public final int $t;
    public long j2;
    public Object l1;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS34S1100100_14 aLambdaS34S1100100_14) {
        if (aLambdaS34S1100100_14.s0 != null) {
            ((ECHybridNetworkVO) aLambdaS34S1100100_14.l1).LJIIIIZZ.getChunkedDataReceivedTimestamps().put(aLambdaS34S1100100_14.s0, Long.valueOf(aLambdaS34S1100100_14.j2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS34S1100100_14 aLambdaS34S1100100_14) throws JSONException {
        if (((ShoppingMallBottomEntranceFragment) aLambdaS34S1100100_14.l1).isAdded()) {
            ShoppingMallBottomEntranceFragment shoppingMallBottomEntranceFragment = (ShoppingMallBottomEntranceFragment) aLambdaS34S1100100_14.l1;
            shoppingMallBottomEntranceFragment.V0 = false;
            shoppingMallBottomEntranceFragment.CW(aLambdaS34S1100100_14.j2, aLambdaS34S1100100_14.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS34S1100100_14 aLambdaS34S1100100_14) {
        Context applicationContext = HybridAppInfoService.INSTANCE.getApplicationContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS34S1100100_14.s0);
        sb.append(" waiting ");
        sb.append(aLambdaS34S1100100_14.j2);
        sb.append("ms for basic params preparing, repeatCount = ");
        sb.append(((Ref.IntRef) aLambdaS34S1100100_14.l1).element);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(applicationContext, StringBuilderCache.release(sb), 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS34S1100100_14 aLambdaS34S1100100_14) {
        String str;
        ECHybridNetworkTask.ChunkObserver chunkObserver = (ECHybridNetworkTask.ChunkObserver) aLambdaS34S1100100_14.l1;
        ECHybridNetworkTask.CallbackList callbackList = chunkObserver.LIZLLL;
        String str2 = chunkObserver.LIZ;
        String str3 = aLambdaS34S1100100_14.s0;
        if (str3 == null) {
            str = "";
        } else {
            str = str3;
        }
        ECHybridNetworkVO eCHybridNetworkVO = chunkObserver.LIZIZ;
        C5643021u.LIZIZ(new ALambdaS34S1100100_14(str3, eCHybridNetworkVO, aLambdaS34S1100100_14.j2, 1));
        callbackList.LIZLLL(eCHybridNetworkVO, str2, str, ((ECHybridNetworkTask.ChunkObserver) aLambdaS34S1100100_14.l1).LIZJ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S1100100_14(String str, ECHybridNetworkVO eCHybridNetworkVO, long j, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = eCHybridNetworkVO;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S1100100_14(ShoppingMallBottomEntranceFragment shoppingMallBottomEntranceFragment, String str, long j, int i) {
        super(0);
        this.$t = i;
        this.l1 = shoppingMallBottomEntranceFragment;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S1100100_14(String str, long j, Ref.IntRef intRef, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.j2 = j;
        this.l1 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S1100100_14(ECHybridNetworkTask.ChunkObserver chunkObserver, String str, long j, int i) {
        super(0);
        this.$t = i;
        this.l1 = chunkObserver;
        this.s0 = str;
        this.j2 = j;
    }
}
