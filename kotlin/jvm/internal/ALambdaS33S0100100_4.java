package kotlin.jvm.internal;

import X.C1AYN;
import X.C21031085q;
import X.C2388009Hf;
import X.InterfaceC537170KvI;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public class ALambdaS33S0100100_4 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS33S0100100_4 aLambdaS33S0100100_4, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        AvAlbumMobUtilsKt.LIZ(creativeMobEvent, (AvAlbumModel) aLambdaS33S0100100_4.l0);
        creativeMobEvent.appendParam("cost", aLambdaS33S0100100_4.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS33S0100100_4 aLambdaS33S0100100_4, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "BulletPopupAdjustHeightEvent$handle$1$1_invoke");
            final InterfaceC537170KvI interfaceC537170KvI = (InterfaceC537170KvI) aLambdaS33S0100100_4.l0;
            transmitHandler.postDelayed(new Runnable() { // from class: X.07we
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC537170KvI.onSuccess(null, 0, "report success");
                }
            }, aLambdaS33S0100100_4.j1);
        } else {
            ((InterfaceC537170KvI) aLambdaS33S0100100_4.l0).onFailed(-1, "No popup exists");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS33S0100100_4 aLambdaS33S0100100_4, Object obj) {
        Exception it = (Exception) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((TheaterFilterViewModel) aLambdaS33S0100100_4.l0).setState(AFLambdaS413S0000000_53.get$arr$(301));
        C2388009Hf.LJ("lvideo_filter_category_load_result", null, System.currentTimeMillis() - aLambdaS33S0100100_4.j1, 1, new JSONObject());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS33S0100100_4 aLambdaS33S0100100_4, Object obj) {
        Throwable th = (Throwable) obj;
        Function1 function1 = (Function1) aLambdaS33S0100100_4.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request error: ");
        sb.append(th.getMessage());
        C21031085q.LIZ(-1, System.currentTimeMillis() - aLambdaS33S0100100_4.j1, "/luckycat/crossover/v1/general_get_time_token/", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS33S0100100_4 aLambdaS33S0100100_4, Object obj) throws JSONException {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Function2 function2 = (Function2) aLambdaS33S0100100_4.l0;
        String str = "";
        if (function2 != null) {
            Boolean bool = Boolean.FALSE;
            String message = it.getMessage();
            if (message == null) {
                message = "";
            }
            function2.invoke(bool, message);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS33S0100100_4.j1;
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("url", "/promotion_put/query_common_put_promotion_info");
        pairArr[1] = TuplesKt.to("cost_duration", Long.valueOf(jCurrentTimeMillis));
        pairArr[2] = TuplesKt.to("biz_code", -1);
        String message2 = it.getMessage();
        if (message2 != null) {
            str = message2;
        }
        pairArr[3] = TuplesKt.to("biz_msg", str);
        pairArr[4] = TuplesKt.to("platform", "android");
        C1AYN.LJI(MapsKt__MapsKt.mapOf(pairArr));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0000: IPUT (r6 I:int), (r2 I:kotlin.jvm.internal.ALambdaS33S0100100_4) (LINE:50462720) kotlin.jvm.internal.ALambdaS33S0100100_4.$t int, block:B:2:0x0000 */
    public ALambdaS33S0100100_4(Function2 function2, Function2<? super Boolean, ? super String, Unit> function22, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = function2;
        this.j1 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S0100100_4(AvAlbumModel avAlbumModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = avAlbumModel;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S0100100_4(TheaterFilterViewModel theaterFilterViewModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = theaterFilterViewModel;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0000: IPUT (r6 I:int), (r2 I:kotlin.jvm.internal.ALambdaS33S0100100_4) (LINE:50659328) kotlin.jvm.internal.ALambdaS33S0100100_4.$t int, block:B:2:0x0000 */
    public ALambdaS33S0100100_4(Function1 function1, Function1<? super Throwable, Unit> function12, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = function1;
        this.j1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S0100100_4(long j, InterfaceC537170KvI interfaceC537170KvI, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = interfaceC537170KvI;
    }
}
