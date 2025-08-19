package com.ss.android.ugc.aweme.ml.feature.track;

import X.C13B5;
import X.C13C9;
import X.C19948512ue;
import X.C199923134c;
import X.C199925134e;
import X.C199926134f;
import X.C468580IIz;
import X.InterfaceC19936012sd;
import Y.ACallableS427S0100000_40;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.audio.AudioUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feature.api.SmartByteBenchService;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class DeviceInfoTrackerImpl implements InterfaceC19936012sd {
    public static final /* synthetic */ int o = 0;
    public boolean a;
    public boolean b;
    public long e;
    public long f;
    public long g;
    public int h;
    public int k;

    /* renamed from: m, reason: collision with root package name */
    public int f11311m;
    public int c = 1;
    public int d = 5000;
    public final ArrayList<JSONObject> i = new ArrayList<>();
    public JSONObject j = new JSONObject();
    public String l = "";
    public final int n = 5;

    public static final class SaveContent {

        @SerializedName("list")
        public ArrayList<JSONObject> list;

        public final ArrayList<JSONObject> getList() {
            return this.list;
        }

        public final void setList(ArrayList<JSONObject> arrayList) {
            this.list = arrayList;
        }
    }

    public final void LIZIZ() {
        Iterator<JSONObject> it = this.i.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            JSONObject next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            JSONObject jSONObject = next;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(Scene.SCENE_SERVICE, "device_info_tracker");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("device_info", jSONObject.opt("device_info"));
            jSONObject3.put("last_enter_time", jSONObject.opt("last_enter_time"));
            jSONObject3.put("last_leave_time", jSONObject.opt("last_leave_time"));
            jSONObject2.put("device_info_predict", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ml_track_data_rpt", jSONObject2, "com.ss.android.ugc.aweme.ml.feature.track.DeviceInfoTrackerImpl", "com.ss.android.ugc.aweme.ml.feature.track.DeviceInfoTrackerImpl", "reportStoreDeviceInfoJson", "()V", "0");
            jSONObject2.toString();
        }
        this.i.clear();
        LIZJ();
    }

    public final void LIZJ() {
        System.currentTimeMillis();
        SaveContent saveContent = new SaveContent();
        ArrayList<JSONObject> arrayList = new ArrayList<>();
        Iterator<JSONObject> it = this.i.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            JSONObject next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            arrayList.add(next);
        }
        if (arrayList.isEmpty()) {
            C199926134f.LJIIIIZZ("device_info_tracker");
        } else {
            saveContent.setList(arrayList);
            C199926134f.LJIILIIL("device_info_tracker", C13C9.LIZIZ(saveContent));
        }
    }

    public final void LIZ() throws JSONException {
        if (this.e == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.e = jCurrentTimeMillis;
            C199926134f.LJIIL("last_enter_time", jCurrentTimeMillis);
            this.j.put("device_score", SmartByteBenchService.Holder.LIZ().getByteBenchScore("overall_score"));
            this.j.put("cpu_score", SmartByteBenchService.Holder.LIZ().getByteBenchScore("cpu_score"));
            this.j.put("memory_score", SmartByteBenchService.Holder.LIZ().getByteBenchScore("memory_score"));
            this.j.put("video_score", SmartByteBenchService.Holder.LIZ().getByteBenchScore("video_score"));
            this.j.put("io_score", SmartByteBenchService.Holder.LIZ().getByteBenchScore("io_score"));
            this.j.put("video_play_score", SmartByteBenchService.Holder.LIZ().getByteBenchScore("video_play_scene"));
        }
        JSONObject jSONObject = this.j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.k);
        sb.append("-battery_pct");
        jSONObject.put(StringBuilderCache.release(sb), C199923134c.LIZ());
        JSONObject jSONObject2 = this.j;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.k);
        sb2.append("-is_charge");
        jSONObject2.put(StringBuilderCache.release(sb2), C199923134c.LJIILIIL() ? 1 : 0);
        JSONObject jSONObject3 = this.j;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.k);
        sb3.append("-battery_temperature");
        jSONObject3.put(StringBuilderCache.release(sb3), Float.valueOf(C199923134c.LIZIZ()));
        JSONObject jSONObject4 = this.j;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(this.k);
        sb4.append("-har_status");
        jSONObject4.put(StringBuilderCache.release(sb4), this.f11311m);
        JSONObject jSONObject5 = this.j;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(this.k);
        sb5.append("-sound_output_device");
        jSONObject5.put(StringBuilderCache.release(sb5), AudioUtils.getSoundOutputDevice(AppContextManager.INSTANCE.getApplicationContext()));
        JSONObject jSONObject6 = this.j;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(this.k);
        sb6.append("-volume");
        jSONObject6.put(StringBuilderCache.release(sb6), AudioUtils.getVolume());
        JSONObject jSONObject7 = this.j;
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(this.k);
        sb7.append("-cpu_rate");
        String strRelease = StringBuilderCache.release(sb7);
        C199925134e.LIZJ();
        jSONObject7.put(strRelease, Float.valueOf((float) C199925134e.LIZIZ));
        JSONObject jSONObject8 = this.j;
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(this.k);
        sb8.append("-storage_usage_rate");
        String strRelease2 = StringBuilderCache.release(sb8);
        C468580IIz.LIZJ();
        jSONObject8.put(strRelease2, Float.valueOf((float) C468580IIz.LIZIZ));
        JSONObject jSONObject9 = this.j;
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append(this.k);
        sb9.append("-net_quality");
        jSONObject9.put(StringBuilderCache.release(sb9), C13B5.LIZIZ());
        this.k++;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.j);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        this.l = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        C199926134f.LJIILIIL("last_device_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        this.f = jCurrentTimeMillis2;
        C199926134f.LJIIL("last_leave_time", jCurrentTimeMillis2);
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) throws JSONException {
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "app_background")) {
            if (AppMonitor.INSTANCE.isAppBackground()) {
                Task.callInBackground(new ACallableS427S0100000_40(this, 30));
                return;
            }
            this.e = 0L;
            this.l = "";
            this.j = new JSONObject();
            this.k = 0;
            LIZ();
            return;
        }
        if (!Intrinsics.areEqual(type, "play_first_frame")) {
            return;
        }
        int i = this.h;
        if (i < this.c) {
            this.h = i + 1;
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i2 = this.d;
        if (i2 >= 0 && jCurrentTimeMillis - this.g < i2) {
            return;
        }
        if (this.i.size() >= this.n) {
            LIZIZ();
        }
        LIZ();
        this.g = jCurrentTimeMillis;
    }
}
