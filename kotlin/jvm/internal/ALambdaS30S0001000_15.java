package kotlin.jvm.internal;

import X.AbstractC629520Ofr;
import X.C0PDH;
import X.C629250OfQ;
import X.C645250PCm;
import X.C647790PMg;
import X.C648110PNm;
import X.C660160PoB;
import X.C944660aa5;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.avframework.livestreamv2.filter.ve.CameraAlgorithm;
import com.ss.ttm.player.MediaPlayer;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public class ALambdaS30S0001000_15 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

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
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S0001000_15(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS30S0001000_15 aLambdaS30S0001000_15, Object obj) {
        C660160PoB setState = (C660160PoB) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C660160PoB.LIZ(setState, 0, aLambdaS30S0001000_15.i0, 0, 0.0f, 0L, null, null, null, 509);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS30S0001000_15 aLambdaS30S0001000_15, Object obj) {
        C660160PoB setState = (C660160PoB) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C660160PoB.LIZ(setState, 0, 0, aLambdaS30S0001000_15.i0, 0.0f, 0L, null, null, null, 507);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS30S0001000_15 aLambdaS30S0001000_15, Object obj) {
        C660160PoB setState = (C660160PoB) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C660160PoB.LIZ(setState, aLambdaS30S0001000_15.i0, 0, 0, 0.0f, 0L, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS30S0001000_15 aLambdaS30S0001000_15, Object obj) {
        boolean z;
        AbstractC629520Ofr it = (AbstractC629520Ofr) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ == aLambdaS30S0001000_15.i0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS30S0001000_15 aLambdaS30S0001000_15, Object obj) {
        boolean z;
        CameraAlgorithm it = (CameraAlgorithm) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getFlag() == aLambdaS30S0001000_15.i0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS30S0001000_15 aLambdaS30S0001000_15, Object obj) {
        C647790PMg.LIZ.LIZ("xplay_init_callback_result", 1, 0, "", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("init_status", String.valueOf(aLambdaS30S0001000_15.i0))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS30S0001000_15 aLambdaS30S0001000_15, Object obj) {
        C647790PMg.LIZ.LIZ("xplay_init_callback_result", 1, -1, "", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("init_status", String.valueOf(aLambdaS30S0001000_15.i0)), TuplesKt.to("log_id", C648110PNm.LIZ((Throwable) obj))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS30S0001000_15 aLambdaS30S0001000_15, Object obj) {
        C0PDH doAsync = (C0PDH) obj;
        Intrinsics.checkNotNullParameter(doAsync, "$this$doAsync");
        float f = aLambdaS30S0001000_15.i0;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("progress", Float.valueOf(f));
        C645250PCm.LIZLLL("realtime_chorus", jsonObject, "onDownloadProgressUpdate");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS30S0001000_15 aLambdaS30S0001000_15, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set exposure: ");
        sb.append(aLambdaS30S0001000_15.i0);
        ALogger.d("FocusWidget", StringBuilderCache.release(sb));
        if (C629250OfQ.LIZ.getValue().booleanValue()) {
            C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.ANCHOR_SET_EXPOSURE, null, null, null);
            c944660aa5LIZJ.LJIILIIL(0);
            c944660aa5LIZJ.LJIIIIZZ("LiveFocusWidget set exposure", "status_msg");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("exposure value: ");
            sb2.append(aLambdaS30S0001000_15.i0);
            c944660aa5LIZJ.LJIILJJIL(StringBuilderCache.release(sb2));
            c944660aa5LIZJ.LIZ().LIZ();
        }
        return Unit.INSTANCE;
    }
}
