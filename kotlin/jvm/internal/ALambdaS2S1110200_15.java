package kotlin.jvm.internal;

import com.bytedance.live.livelink.kmp.impl.base.statistic.InteractLogStatics;
import com.google.gson.JsonObject;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public class ALambdaS2S1110200_15 extends Lambda implements Function0 {
    public final int $t;
    public long j3;
    public long j4;
    public Object l1;
    public String s0;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S1110200_15 aLambdaS2S1110200_15) {
        String str;
        InteractLogStatics interactLogStatics = (InteractLogStatics) aLambdaS2S1110200_15.l1;
        if (aLambdaS2S1110200_15.z2) {
            str = "rtc_remote_user_joined";
        } else {
            str = "rtc_remote_user_offline";
        }
        JsonObject jsonObjectLJIIIZ = interactLogStatics.LJIIIZ(Long.valueOf(aLambdaS2S1110200_15.j4), str);
        if (jsonObjectLJIIIZ != null) {
            jsonObjectLJIIIZ.addProperty("remote_rtc_user_id", aLambdaS2S1110200_15.s0);
            jsonObjectLJIIIZ.addProperty("elapsed", Long.valueOf(aLambdaS2S1110200_15.j3));
            ((InteractLogStatics) aLambdaS2S1110200_15.l1).LJIIJJI(jsonObjectLJIIIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S1110200_15 aLambdaS2S1110200_15) {
        String str;
        ConcurrentHashMap<String, Boolean> concurrentHashMap;
        InteractLogStatics interactLogStatics = (InteractLogStatics) aLambdaS2S1110200_15.l1;
        if (aLambdaS2S1110200_15.z2) {
            str = "rtc_first_remote_audio";
        } else {
            str = "rtc_first_remote_video";
        }
        JsonObject jsonObjectLJIIIZ = interactLogStatics.LJIIIZ(Long.valueOf(aLambdaS2S1110200_15.j4), str);
        if (jsonObjectLJIIIZ != null) {
            if (aLambdaS2S1110200_15.z2) {
                concurrentHashMap = ((InteractLogStatics) aLambdaS2S1110200_15.l1).LIZLLL;
            } else {
                concurrentHashMap = ((InteractLogStatics) aLambdaS2S1110200_15.l1).LJ;
            }
            Boolean bool = Boolean.TRUE;
            if (concurrentHashMap.containsKey(aLambdaS2S1110200_15.s0)) {
                bool = concurrentHashMap.get(aLambdaS2S1110200_15.s0);
            }
            jsonObjectLJIIIZ.addProperty("remote_rtc_user_id", aLambdaS2S1110200_15.s0);
            jsonObjectLJIIIZ.addProperty("elapsed", Long.valueOf(aLambdaS2S1110200_15.j3));
            jsonObjectLJIIIZ.addProperty("first_joined", bool);
            concurrentHashMap.put(aLambdaS2S1110200_15.s0, Boolean.FALSE);
            ((InteractLogStatics) aLambdaS2S1110200_15.l1).LJIIJJI(jsonObjectLJIIIZ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1110200_15(InteractLogStatics interactLogStatics, boolean z, long j, String str, long j2, int i) {
        super(0);
        this.$t = i;
        this.l1 = interactLogStatics;
        this.z2 = z;
        this.j4 = j;
        this.s0 = str;
        this.j3 = j2;
    }
}
