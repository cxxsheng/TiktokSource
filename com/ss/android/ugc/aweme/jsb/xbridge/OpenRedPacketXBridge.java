package com.ss.android.ugc.aweme.jsb.xbridge;

import X.C1142340fiv;
import X.C1150310fvm;
import X.C639802Uv;
import Y.AConsumerS112S0100000_25;
import android.content.Context;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.jsb.utils.ClearOpenRedPacketUtils;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS103S0400000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class OpenRedPacketXBridge extends XCoreBridgeMethod implements StatefulMethod {
    public Context a;

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return "openRedPacket";
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public final void setProviderFactory(XContextProviderFactory xContextProviderFactory) {
        Context context;
        setContextProviderFactory(xContextProviderFactory);
        if (xContextProviderFactory != null) {
            context = (Context) xContextProviderFactory.provideInstance(Context.class);
        } else {
            context = null;
        }
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.String] */
    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        if (this.a == null) {
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = XCollectionsKt.optString(params, "store_key", "default_store_key");
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = XCollectionsKt.optString(params, "enter_from", "h5");
        Lazy lazy = ClearOpenRedPacketUtils.LIZ;
        T storeKey = objectRef.element;
        Intrinsics.checkNotNullParameter(storeKey, "storeKey");
        if (((Boolean) ClearOpenRedPacketUtils.LIZ.getValue()).booleanValue()) {
            ((CopyOnWriteArrayList) ClearOpenRedPacketUtils.LIZIZ.getValue()).add(storeKey);
        }
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        if (iGoldBoosterServiceLIZ != null && iGoldBoosterServiceLIZ.checkAndTryInit()) {
            if (C1150310fvm.LIZ().LIZLLL((String) objectRef.element, Boolean.FALSE)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("back_code", -2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Store Key [");
                sb.append((String) objectRef.element);
                sb.append("] has been used");
                jSONObject.put(PushMessageHelper.ERROR_MESSAGE, StringBuilderCache.release(sb));
                C639802Uv.LIZ(callback, 0, "fail", jSONObject);
                return;
            }
            boolean z = C1142340fiv.LIZ;
            C1142340fiv.LIZ((String) objectRef2.element, false).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS103S0400000_25(callback, (XBridgeMethod.Callback) this, (OpenRedPacketXBridge) objectRef2, (Ref.ObjectRef<String>) objectRef, (Ref.ObjectRef<String>) 4), 81), new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(callback, 135), 81));
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("back_code", -1);
        jSONObject2.put(PushMessageHelper.ERROR_MESSAGE, "LuckyCat SDK has not init.");
        C639802Uv.LIZ(callback, 0, "fail", jSONObject2);
    }
}
