package com.ss.android.ugc.aweme.infoSticker;

import X.C2268221DjV;
import X.C318960CVn;
import X.InterfaceC1358270lLC;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS107S0400000_29;
import kotlin.jvm.internal.ALambdaS252S0300000_29;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes24.dex */
public final class LogNewDownloadObserver implements InterfaceC1358270lLC<InfoStickerEffect, C318960CVn> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(231));

    @Override // X.InterfaceC1358270lLC
    public final void LIZIZ(int i, int i2, InfoStickerEffect key) {
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // X.InterfaceC1358270lLC
    public final void LIZ(Long l, Object obj, Object obj2) {
        InfoStickerEffect key = (InfoStickerEffect) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            JSONObject jSONObject = new JSONObject();
            String json = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().toJson(key.getFileUrl());
            String str = "";
            if (json == null) {
                json = "";
            }
            jSONObject.put("url", json);
            jSONObject.put("duration", String.valueOf(l));
            String effectId = key.getEffectId();
            if (effectId == null) {
                effectId = "";
            }
            jSONObject.put("effect_id", effectId);
            String name = key.getName();
            if (name != null) {
                str = name;
            }
            jSONObject.put("effect_name", str);
            jSONObject.put("effect_type", key.getEffectType());
            TerminalMonitor.monitorStatusRate("info_sticker_download_error_rate", 0, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inf2.log23", "odowsu", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        CreativeMonitorExperiment.LJII("tool_performance_resource_download", new ALambdaS252S0300000_29(l, key, this, 5));
    }

    @Override // X.InterfaceC1358270lLC
    public final void LIZJ(InfoStickerEffect infoStickerEffect, Long l, Exception exc, C318960CVn c318960CVn) {
        int iIntValue;
        Integer num;
        InfoStickerEffect key = infoStickerEffect;
        C318960CVn c318960CVn2 = c318960CVn;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            JSONObject jSONObject = new JSONObject();
            String effectId = key.getEffectId();
            String str = "";
            if (effectId == null) {
                effectId = "";
            }
            jSONObject.put("effect_id", effectId);
            String name = key.getName();
            if (name == null) {
                name = "";
            }
            jSONObject.put("effect_name", name);
            Integer effectType = key.getEffectType();
            if (effectType != null) {
                iIntValue = effectType.intValue();
            } else {
                iIntValue = -1;
            }
            jSONObject.put("effect_type", iIntValue);
            String json = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().toJson(key.getFileUrl());
            if (json != null) {
                str = json;
            }
            jSONObject.put("url", str);
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, Log.getStackTraceString(exc));
            String str2 = null;
            if (c318960CVn2 != null) {
                num = c318960CVn2.LIZ;
            } else {
                num = null;
            }
            jSONObject.put("errorCode", String.valueOf(num));
            if (c318960CVn2 != null) {
                str2 = c318960CVn2.LIZIZ;
            }
            jSONObject.put("errorMsg", String.valueOf(str2));
            TerminalMonitor.monitorStatusRate("info_sticker_download_error_rate", 1, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inf2.log23", "odowfai", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        CreativeMonitorExperiment.LJII("tool_performance_resource_download", new ALambdaS107S0400000_29(l, key, c318960CVn2, this, 3));
    }
}
