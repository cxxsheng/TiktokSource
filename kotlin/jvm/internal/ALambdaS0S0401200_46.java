package kotlin.jvm.internal;

import X.C21713119ra;
import X.C2187981AdN;
import X.C2188271Adq;
import X.InterfaceC2197131As8;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.local.ApiLocalException;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;
import com.ss.android.ugc.aweme.miniluna.vip.LunaCJBridgeObserver;
import com.ss.android.ugc.aweme.miniluna.vip.PayResult;
import com.ss.android.ugc.aweme.miniluna.vip.model.PayChannel;
import com.ss.android.ugc.aweme.miniluna.vip.network.bean.Assets;
import com.ss.android.ugc.aweme.miniluna.vip.network.bean.ValidateResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes42.dex */
public class ALambdaS0S0401200_46 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public long j5;
    public long j6;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0401200_46 aLambdaS0S0401200_46, Object obj) throws JSONException {
        List<JsonElement> assetInfoList;
        ValidateResponse validateResponse = (ValidateResponse) obj;
        C21713119ra.LIZIZ.LJ(LunaCJBridgeObserver.LJ, new ALambdaS188S0101000_46(aLambdaS0S0401200_46.i4, (PayChannel) aLambdaS0S0401200_46.l1, 3));
        LunaCJBridgeObserver lunaCJBridgeObserver = (LunaCJBridgeObserver) aLambdaS0S0401200_46.l3;
        int i = aLambdaS0S0401200_46.i4;
        lunaCJBridgeObserver.getClass();
        if (LunaCJBridgeObserver.LJ(i)) {
            LunaCJBridgeObserver lunaCJBridgeObserver2 = (LunaCJBridgeObserver) aLambdaS0S0401200_46.l3;
            MiniLunaLoggerUtil.LJJI(lunaCJBridgeObserver2.LIZIZ(lunaCJBridgeObserver2.LIZIZ, aLambdaS0S0401200_46.j6, (PayChannel) aLambdaS0S0401200_46.l1, aLambdaS0S0401200_46.i4, "success", lunaCJBridgeObserver2.LIZJ));
        }
        InterfaceC2197131As8 interfaceC2197131As8 = ((LunaCJBridgeObserver) aLambdaS0S0401200_46.l3).LIZ;
        PayResult payResult = new PayResult();
        int i2 = aLambdaS0S0401200_46.i4;
        PayChannel payChannel = (PayChannel) aLambdaS0S0401200_46.l1;
        payResult.LIZ = 1;
        payResult.LIZIZ = Integer.valueOf(i2);
        payChannel.getValue();
        Assets assets = validateResponse.getAssets();
        if (assets != null && (assetInfoList = assets.getAssetInfoList()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(assetInfoList, 10));
            Iterator<T> it = assetInfoList.iterator();
            while (it.hasNext()) {
                String string = ((JsonElement) it.next()).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                arrayList.add(string);
            }
        }
        interfaceC2197131As8.LIZIZ(payResult);
        LunaCJBridgeObserver lunaCJBridgeObserver3 = (LunaCJBridgeObserver) aLambdaS0S0401200_46.l3;
        MiniLunaLoggerUtil.LJJIII(LunaCJBridgeObserver.LIZLLL(lunaCJBridgeObserver3.LIZIZ, validateResponse, null, aLambdaS0S0401200_46.j5, (PayChannel) aLambdaS0S0401200_46.l1, aLambdaS0S0401200_46.i4, lunaCJBridgeObserver3.LIZJ, (String) ((Ref.ObjectRef) aLambdaS0S0401200_46.l0).element, (Long) aLambdaS0S0401200_46.l2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v9, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0401200_46 aLambdaS0S0401200_46, Object obj) throws JSONException {
        String str;
        LunaBaseResponse lunaBaseResponse;
        Throwable th = (Throwable) obj;
        if (((CharSequence) ((Ref.ObjectRef) aLambdaS0S0401200_46.l0).element).length() == 0) {
            BaseResponse second = C2188271Adq.LIZJ(th).getSecond();
            if ((second instanceof LunaBaseResponse) && (lunaBaseResponse = (LunaBaseResponse) second) != null) {
                LunaBaseResponse.Companion.getClass();
                ((Ref.ObjectRef) aLambdaS0S0401200_46.l0).element = C2187981AdN.LIZ(lunaBaseResponse);
            } else {
                ((Ref.ObjectRef) aLambdaS0S0401200_46.l0).element = "no log id without lunaBaseResponse";
            }
        }
        C21713119ra.LIZIZ.LJ(LunaCJBridgeObserver.LJ, new ALambdaS188S0101000_46(aLambdaS0S0401200_46.i4, (PayChannel) aLambdaS0S0401200_46.l1, 4));
        LunaCJBridgeObserver lunaCJBridgeObserver = (LunaCJBridgeObserver) aLambdaS0S0401200_46.l3;
        int i = aLambdaS0S0401200_46.i4;
        lunaCJBridgeObserver.getClass();
        if (LunaCJBridgeObserver.LJ(i)) {
            if (th instanceof ApiLocalException) {
                str = "cancel";
            } else {
                str = "fail";
            }
            LunaCJBridgeObserver lunaCJBridgeObserver2 = (LunaCJBridgeObserver) aLambdaS0S0401200_46.l3;
            MiniLunaLoggerUtil.LJJI(lunaCJBridgeObserver2.LIZIZ(lunaCJBridgeObserver2.LIZIZ, aLambdaS0S0401200_46.j6, (PayChannel) aLambdaS0S0401200_46.l1, aLambdaS0S0401200_46.i4, str, lunaCJBridgeObserver2.LIZJ));
        }
        InterfaceC2197131As8 interfaceC2197131As8 = ((LunaCJBridgeObserver) aLambdaS0S0401200_46.l3).LIZ;
        PayResult payResult = new PayResult();
        int i2 = aLambdaS0S0401200_46.i4;
        payResult.LIZ = 0;
        payResult.LIZIZ = Integer.valueOf(i2);
        interfaceC2197131As8.LIZIZ(payResult);
        LunaCJBridgeObserver lunaCJBridgeObserver3 = (LunaCJBridgeObserver) aLambdaS0S0401200_46.l3;
        MiniLunaLoggerUtil.LJJIII(LunaCJBridgeObserver.LIZLLL(lunaCJBridgeObserver3.LIZIZ, null, th, aLambdaS0S0401200_46.j5, (PayChannel) aLambdaS0S0401200_46.l1, aLambdaS0S0401200_46.i4, lunaCJBridgeObserver3.LIZJ, (String) ((Ref.ObjectRef) aLambdaS0S0401200_46.l0).element, (Long) aLambdaS0S0401200_46.l2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x000f: IPUT (r11 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS0S0401200_46) (LINE:134414351) kotlin.jvm.internal.ALambdaS0S0401200_46.l2 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x000b: IPUT (r8 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS0S0401200_46) (LINE:134414347) kotlin.jvm.internal.ALambdaS0S0401200_46.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS0S0401200_46(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, LunaCJBridgeObserver lunaCJBridgeObserver, int i, long j, PayChannel payChannel, long j2, Long l) {
        Object obj;
        Object obj2;
        super(1);
        this.$t = l;
        this.l0 = objectRef;
        this.l3 = objectRef2;
        this.i4 = lunaCJBridgeObserver;
        this.j6 = i;
        this.l1 = obj;
        this.j5 = payChannel;
        this.l2 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x000d: IPUT (r10 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS0S0401200_46) (LINE:134479885) kotlin.jvm.internal.ALambdaS0S0401200_46.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS0S0401200_46) (LINE:134479881) kotlin.jvm.internal.ALambdaS0S0401200_46.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS0S0401200_46(LunaCJBridgeObserver lunaCJBridgeObserver, LunaCJBridgeObserver lunaCJBridgeObserver2, int i, long j, PayChannel payChannel, long j2, Ref.ObjectRef<String> objectRef, Long l) {
        Object obj;
        Object obj2;
        super(1);
        this.$t = l;
        this.l3 = lunaCJBridgeObserver;
        this.i4 = lunaCJBridgeObserver2;
        this.j6 = i;
        this.l1 = obj;
        this.j5 = payChannel;
        this.l0 = obj2;
        this.l2 = objectRef;
    }
}
