package com.ss.android.ugc.aweme.sticker.channel;

import X.C1G59;
import X.C418520GMl;
import X.C512430JwU;
import X.C699860RQn;
import X.InterfaceC692890Qzs;
import X.InterfaceC700130RRo;
import X.InterfaceC8174031d;
import Y.AObjectS286S0100000_16;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.effect.AIEffectCaptionModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class EffectExchangeMsgResolver implements InterfaceC8174031d {
    public final ShortVideoContext a;
    public final InterfaceC700130RRo b;
    public final InterfaceC692890Qzs c;
    public final LifecycleOwner d;
    public AIEffectCaptionModel e;
    public final List<AIEffectCaptionModel> f;

    @Override // X.InterfaceC8174031d
    public final List<Integer> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(41);
    }

    public EffectExchangeMsgResolver(ShortVideoContext shortVideoContext, InterfaceC700130RRo stickerDataManager, InterfaceC692890Qzs recordControlApi, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(recordControlApi, "recordControlApi");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = shortVideoContext;
        this.b = stickerDataManager;
        this.c = recordControlApi;
        this.d = lifecycleOwner;
        this.f = new ArrayList();
        stickerDataManager.stickerChanges().LJIJJ().observe(lifecycleOwner, new C512430JwU(new ALambdaS900S0100000_16(this, 782)));
        recordControlApi.m31().observe(lifecycleOwner, new AObjectS286S0100000_16(this, 331));
        recordControlApi.s6().observe(lifecycleOwner, new AObjectS286S0100000_16(this, 332));
        recordControlApi.tJ().LJ(new AObjectS286S0100000_16(this, 333));
        recordControlApi.oj0().observe(lifecycleOwner, new AObjectS286S0100000_16(this, 334));
        recordControlApi.Wv().observe(lifecycleOwner, new AObjectS286S0100000_16(this, 335));
    }

    @Override // X.InterfaceC8174031d
    public final void LIZ(String interfaceName, int i, JSONObject requestJsonObject, Effect effect) {
        String sdkExtra;
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        Intrinsics.checkNotNullParameter(interfaceName, "interfaceName");
        Intrinsics.checkNotNullParameter(requestJsonObject, "requestJsonObject");
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleEffectMessage::message = ");
        sb.append(interfaceName);
        sb.append("  ");
        sb.append(requestJsonObject);
        C1G59.LIZLLL(c418520GMl, "EffectExchangeMsgResolver", StringBuilderCache.release(sb));
        if (TextUtils.equals("messageExchange", interfaceName)) {
            String effectId = null;
            if (effect != null && (sdkExtra = effect.getSdkExtra()) != null && C699860RQn.LJIILJJIL(sdkExtra, "ai_cam_image_to_text")) {
                String strOptString2 = requestJsonObject.optString("stickerName");
                JSONObject jSONObjectOptJSONObject4 = requestJsonObject.optJSONObject("data");
                if (jSONObjectOptJSONObject4 != null) {
                    strOptString = jSONObjectOptJSONObject4.optString(MiPushMessage.KEY_CONTENT);
                } else {
                    strOptString = null;
                }
                JSONObject jSONObjectOptJSONObject5 = requestJsonObject.optJSONObject("data");
                if (jSONObjectOptJSONObject5 != null) {
                    jSONObjectOptJSONObject = jSONObjectOptJSONObject5.optJSONObject("position");
                } else {
                    jSONObjectOptJSONObject = null;
                }
                if (!Intrinsics.areEqual(strOptString2, "AICamImageToText")) {
                    return;
                }
                ShortVideoContext shortVideoContext = this.a;
                if (shortVideoContext.x5 == null) {
                    shortVideoContext.x5 = new ArrayList<>();
                }
                if (strOptString != null && strOptString.length() != 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("handleEffectMessage::currentText = ");
                    sb2.append(strOptString);
                    C1G59.LIZLLL(c418520GMl, "EffectExchangeMsgResolver", StringBuilderCache.release(sb2));
                    double dOptDouble = 0.5d;
                    if (jSONObjectOptJSONObject != null) {
                        dOptDouble = jSONObjectOptJSONObject.optDouble("x", 0.5d);
                    }
                    double dOptDouble2 = 0.3d;
                    if (jSONObjectOptJSONObject != null) {
                        dOptDouble2 = jSONObjectOptJSONObject.optDouble("y", 0.3d);
                    }
                    Effect currentEffect = this.b.getCurrentEffect();
                    if (currentEffect != null) {
                        effectId = currentEffect.getEffectId();
                    }
                    this.e = new AIEffectCaptionModel(strOptString, effectId, -1.0d, -1.0d, dOptDouble, dOptDouble2, null);
                    CreativeMonitorExperiment.LJII("ai_text_load_finish", new ALambdaS141S1100000_16(this, strOptString, 41));
                }
                if (!this.a.LJJIJIIJI() && (jSONObjectOptJSONObject2 = requestJsonObject.optJSONObject("data")) != null && jSONObjectOptJSONObject2.has("timestamp") && (jSONObjectOptJSONObject3 = requestJsonObject.optJSONObject("data")) != null) {
                    double dOptDouble3 = jSONObjectOptJSONObject3.optDouble("timestamp");
                    AIEffectCaptionModel aIEffectCaptionModel = this.e;
                    if (aIEffectCaptionModel != null) {
                        aIEffectCaptionModel.setStartTime(this.a.LJII() + (dOptDouble3 * 1000));
                    }
                }
            }
        }
    }
}
