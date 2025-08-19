package kotlin.jvm.internal;

import X.C12M5;
import X.C1430970nES;
import X.C1468430oCs;
import Y.AFunctionS463S0100000_30;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcastgame.opengame.service.OpenPlatformMonitorService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.jsbridge.methods.upload.UploadApi;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedFile;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class ALambdaS23S1201000_30 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS23S1201000_30 aLambdaS23S1201000_30, Object obj) {
        C1468430oCs params = (C1468430oCs) obj;
        Intrinsics.checkNotNullParameter(params, "$this$params");
        params.LIZ(new ALambdaS914S0100000_30((OpenPlatformMonitorService) aLambdaS23S1201000_30.l2, 639));
        params.LIZJ(new ALambdaS914S0100000_30((OpenPlatformMonitorService) aLambdaS23S1201000_30.l2, 640));
        new ALambdaS23S1101000_30(aLambdaS23S1201000_30.i3, (Integer) aLambdaS23S1201000_30.l1, aLambdaS23S1201000_30.s0, 5).invoke(params.LJFF);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS23S1201000_30 aLambdaS23S1201000_30, Object obj) throws JSONException {
        JsonElement jsonElement;
        JsonObject asJsonObject;
        C12M5 result = (C12M5) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        int iIncrementAndGet = ((AtomicInteger) aLambdaS23S1201000_30.l2).incrementAndGet();
        CallContext callContext = (CallContext) aLambdaS23S1201000_30.l1;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("progress", (int) ((iIncrementAndGet / aLambdaS23S1201000_30.i3) * 100));
        callContext.sendJsEvent("subscribe.upload.progress", jSONObject);
        String str = aLambdaS23S1201000_30.s0;
        Gson gson = GsonHelper.get();
        JsonElement jsonElement2 = ((C1430970nES) result.LIZJ).b;
        if (jsonElement2 != null && (asJsonObject = jsonElement2.getAsJsonObject()) != null) {
            jsonElement = asJsonObject.get("image");
        } else {
            jsonElement = null;
        }
        return new Pair(str, GsonProtectorUtils.fromJson(gson, jsonElement, ImageModel.class));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS23S1201000_30 aLambdaS23S1201000_30, Object obj) {
        String path = (String) obj;
        Intrinsics.checkNotNullParameter(path, "path");
        File file = new File(path);
        MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
        multipartTypedOutput.addPart("file", new TypedFile("multipart/form-data", file));
        return ((UploadApi) LiveClient.get().getService(UploadApi.class)).uploadImage(aLambdaS23S1201000_30.s0, multipartTypedOutput).subscribeOn(Schedulers.io()).map(new AFunctionS463S0100000_30((Function1) new ALambdaS23S1201000_30((AtomicInteger) aLambdaS23S1201000_30.l2, (CallContext) aLambdaS23S1201000_30.l1, path, aLambdaS23S1201000_30.i3, 1), 46));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S1201000_30(String str, AtomicInteger atomicInteger, CallContext callContext, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.l2 = atomicInteger;
        this.l1 = callContext;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S1201000_30(AtomicInteger atomicInteger, CallContext callContext, String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = atomicInteger;
        this.l1 = callContext;
        this.s0 = str;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S1201000_30(OpenPlatformMonitorService openPlatformMonitorService, int i, Integer num, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = openPlatformMonitorService;
        this.i3 = i;
        this.l1 = num;
        this.s0 = str;
    }
}
