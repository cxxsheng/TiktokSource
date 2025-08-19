package com.ss.android.ugc.aweme.sticker.channel.monitor;

import X.C1G59;
import X.C2317371Fga;
import X.C418520GMl;
import X.InterfaceC692890Qzs;
import X.InterfaceC8174031d;
import Y.AObjectS286S0100000_16;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.EffectTrackEvent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class EffectMonitorServiceResolver implements InterfaceC8174031d, ByteXGenericLifecycleObserver {
    public final ShortVideoContext a;
    public final InterfaceC692890Qzs b;
    public final LifecycleOwner c;
    public final Map<Integer, List<EffectTrackEvent>> d;
    public boolean e;

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onHostPaused() {
        this.e = false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onHostResumed() {
        this.e = true;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onHostResumed();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onHostPaused();
        }
    }

    @Override // X.InterfaceC8174031d
    public final List<Integer> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(41);
    }

    public EffectMonitorServiceResolver(ShortVideoContext shortVideoContext, InterfaceC692890Qzs recordControlApi, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(recordControlApi, "recordControlApi");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = shortVideoContext;
        this.b = recordControlApi;
        this.c = lifecycleOwner;
        this.d = new LinkedHashMap();
        this.e = true;
        lifecycleOwner.getLifecycle().addObserver(this);
        recordControlApi.DK().observe(lifecycleOwner, new AObjectS286S0100000_16(this, 339));
        recordControlApi.oj0().observe(lifecycleOwner, new AObjectS286S0100000_16(this, 340));
    }

    @Override // X.InterfaceC8174031d
    public final void LIZ(String interfaceName, int i, JSONObject requestJsonObject, Effect effect) {
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(interfaceName, "interfaceName");
        Intrinsics.checkNotNullParameter(requestJsonObject, "requestJsonObject");
        if (TextUtils.equals("trackservice", interfaceName) && this.e && (jSONObjectOptJSONObject = requestJsonObject.optJSONObject("body")) != null) {
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleEffectMessage::requestJsonObject = ");
            sb.append(requestJsonObject);
            C1G59.LIZLLL(c418520GMl, "EffectMonitorService", StringBuilderCache.release(sb));
            Map map = (Map) GsonProtectorUtils.fromJson(C2317371Fga.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject.optJSONObject("params")), new TypeToken<Map<String, ? extends String>>() { // from class: X.0880
            }.getType());
            boolean z = false;
            int iOptInt = jSONObjectOptJSONObject.optInt("type", 0);
            if ((iOptInt & 1) != 0) {
                String strOptString = jSONObjectOptJSONObject.optString("event");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("handleEffectMessage::Report in Shooting, eventName = ");
                sb2.append(strOptString);
                C1G59.LIZLLL(c418520GMl, "EffectMonitorService", StringBuilderCache.release(sb2));
                Intrinsics.checkNotNull(strOptString);
                CreativeMonitorExperiment.LJII(strOptString, new ALambdaS232S0300000_9(map, (Map<String, String>) this, (EffectMonitorServiceResolver) effect, (Effect) 54));
            }
            if ((iOptInt & 2) != 0 || (iOptInt & 4) != 0) {
                Intrinsics.checkNotNull(map);
                EffectTrackEvent effectTrackEvent = new EffectTrackEvent(map, iOptInt);
                int size = this.a.LIZLLL().size();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Report in Edit/Publish page::segmentIndex = ");
                sb3.append(size);
                C1G59.LIZLLL(c418520GMl, "EffectMonitorService", StringBuilderCache.release(sb3));
                if (!this.d.containsKey(Integer.valueOf(size))) {
                    this.d.put(Integer.valueOf(size), new ArrayList());
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("paramsEventMap not contains = ");
                    sb4.append(size);
                    sb4.append(", then add it");
                    C1G59.LIZLLL(c418520GMl, "EffectMonitorService", StringBuilderCache.release(sb4));
                } else {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("paramsEventMap contains = ");
                    sb5.append(size);
                    C1G59.LIZLLL(c418520GMl, "EffectMonitorService", StringBuilderCache.release(sb5));
                }
                List list = (List) ((LinkedHashMap) this.d).get(Integer.valueOf(size));
                if (list != null && !list.contains(effectTrackEvent)) {
                    z = true;
                }
                if (z) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("key = ");
                    sb6.append(size);
                    sb6.append(" value(paramsEventList) not contains = ");
                    sb6.append(effectTrackEvent);
                    C1G59.LIZLLL(c418520GMl, "EffectMonitorService", StringBuilderCache.release(sb6));
                    list.add(effectTrackEvent);
                    return;
                }
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("key = ");
                sb7.append(size);
                sb7.append(" value(paramsEventList) contains = ");
                sb7.append(effectTrackEvent);
                sb7.append(", do nothing");
                C1G59.LIZLLL(c418520GMl, "EffectMonitorService", StringBuilderCache.release(sb7));
            }
        }
    }
}
