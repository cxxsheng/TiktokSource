package com.ss.android.ugc.aweme.ml.feature.track;

import X.C13C9;
import X.C19948512ue;
import X.C199926134f;
import X.InterfaceC19936012sd;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.scene.Scene;
import com.bytedance.ttnet.TTNetInit;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class WeakNetTrackerImpl implements InterfaceC19936012sd {
    public static final /* synthetic */ int h = 0;
    public boolean a;
    public long b;
    public boolean c;
    public long d;
    public long e;
    public final ArrayList<JSONObject> f = new ArrayList<>();
    public final String g = "weak_net_tracker";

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

    public final void LIZ() {
        System.currentTimeMillis();
        SaveContent saveContent = new SaveContent();
        ArrayList<JSONObject> arrayList = new ArrayList<>();
        Iterator<JSONObject> it = this.f.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            JSONObject next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            arrayList.add(next);
        }
        if (arrayList.isEmpty()) {
            C199926134f.LJIIIIZZ(this.g);
            return;
        }
        saveContent.setList(arrayList);
        C199926134f.LJIILIIL(this.g, C13C9.LIZIZ(saveContent));
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) throws JSONException {
        Integer num;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "app_background")) {
            if (AppMonitor.INSTANCE.isAppBackground()) {
                C199926134f.LJIIL("update_time", System.currentTimeMillis());
                return;
            }
            long j = this.b;
            if (TTNetInit.getEffectiveConnectionType() >= 3) {
                this.c = false;
                return;
            } else {
                if (System.currentTimeMillis() - this.d <= j) {
                    return;
                }
                this.c = false;
                return;
            }
        }
        if (!Intrinsics.areEqual(type, "net_level_change")) {
            return;
        }
        Object objLIZIZ = null;
        if (c19948512ue != null) {
            objLIZIZ = c19948512ue.LIZIZ("type");
        }
        if (!(objLIZIZ instanceof Integer) || (num = (Integer) objLIZIZ) == null) {
            return;
        }
        if (num.intValue() <= 3) {
            if (this.c) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.d = jCurrentTimeMillis;
            this.c = true;
            this.e = jCurrentTimeMillis;
            C199926134f.LJIIL("enter_time", jCurrentTimeMillis);
            C199926134f.LJIIL("update_time", this.e);
            return;
        }
        if (this.c) {
            this.e = System.currentTimeMillis();
            this.c = false;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Scene.SCENE_SERVICE, this.g);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("enter_time", this.d);
            jSONObject2.put("leave_time", this.e);
            jSONObject2.put("user_exit_app", 0);
            jSONObject.put("predict", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ml_track_data_rpt", jSONObject, "com.ss.android.ugc.aweme.ml.feature.track.WeakNetTrackerImpl", "com.ss.android.ugc.aweme.ml.feature.track.WeakNetTrackerImpl", "onSmartCommonEvent", "(Ljava/lang/String;Lcom/ss/ugc/clientai/core/api/SmartMethodParams;)V", "0");
            C199926134f.LJIIL("enter_time", 0L);
        }
        if (!(!this.f.isEmpty())) {
            return;
        }
        Iterator<JSONObject> it = this.f.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            JSONObject next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            JSONObject jSONObject3 = next;
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(Scene.SCENE_SERVICE, this.g);
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("enter_time", jSONObject3.opt("enter_time"));
            jSONObject5.put("leave_time", jSONObject3.opt("update_time"));
            jSONObject5.put("user_exit_app", 1);
            jSONObject4.put("predict", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ml_track_data_rpt", jSONObject4, "com.ss.android.ugc.aweme.ml.feature.track.WeakNetTrackerImpl", "com.ss.android.ugc.aweme.ml.feature.track.WeakNetTrackerImpl", "onSmartCommonEvent", "(Ljava/lang/String;Lcom/ss/ugc/clientai/core/api/SmartMethodParams;)V", "0");
        }
        this.f.clear();
        LIZ();
    }
}
