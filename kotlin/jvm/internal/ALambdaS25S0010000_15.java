package kotlin.jvm.internal;

import X.C0PDH;
import X.C0PQL;
import X.C645250PCm;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.JsonObject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class ALambdaS25S0010000_15 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S0010000_15(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS25S0010000_15 aLambdaS25S0010000_15, Object obj) throws JSONException {
        C0PQL.LJ(-1, (Throwable) obj, "fail", aLambdaS25S0010000_15.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS25S0010000_15 aLambdaS25S0010000_15, Object obj) {
        String str;
        C0PDH doAsync = (C0PDH) obj;
        Intrinsics.checkNotNullParameter(doAsync, "$this$doAsync");
        if (aLambdaS25S0010000_15.z0) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("is_pause", str);
        C645250PCm.LIZLLL("realtime_chorus", jsonObject, "onSongPlayPause");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS25S0010000_15 aLambdaS25S0010000_15, Object obj) {
        C0PDH doAsync = (C0PDH) obj;
        Intrinsics.checkNotNullParameter(doAsync, "$this$doAsync");
        boolean z = aLambdaS25S0010000_15.z0;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("open", Boolean.valueOf(z));
        C645250PCm.LIZLLL("realtime_chorus", jsonObject, "onHeadSetChange");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS25S0010000_15 aLambdaS25S0010000_15, Object obj) {
        C0PDH doAsync = (C0PDH) obj;
        Intrinsics.checkNotNullParameter(doAsync, "$this$doAsync");
        boolean z = aLambdaS25S0010000_15.z0;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("open", Boolean.valueOf(z));
        C645250PCm.LIZLLL("realtime_chorus", jsonObject, "onExternalSoundCard");
        return Unit.INSTANCE;
    }
}
