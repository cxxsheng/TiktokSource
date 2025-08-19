package com.bytedance.caijing.sdk.infra.base.api.container.webMonitor;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Calendar;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class PageConfig {
    public static final Companion Companion = new Companion();
    public final ArrayList<Integer> days;
    public final String url;

    public final ArrayList<Integer> getDays() {
        return this.days;
    }

    public final String getUrl() {
        return this.url;
    }

    public PageConfig() {
        this(new ArrayList(), "");
    }

    public final boolean isMonitor(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (Intrinsics.areEqual(url, this.url) && this.days.contains(Integer.valueOf(Calendar.getInstance().get(5)))) {
            return true;
        }
        return false;
    }

    public static final class Companion {
        public final PageConfig fromJson(JSONObject jsonObject) {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            try {
                JSONArray jSONArrayOptJSONArray = jsonObject.optJSONArray("days");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                String strOptString = jsonObject.optString("url", "");
                ArrayList arrayList = new ArrayList();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i)));
                }
                Intrinsics.checkNotNull(strOptString);
                return new PageConfig(arrayList, strOptString);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.api.con.web26.pag21", "fj", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return new PageConfig(new ArrayList(), "");
            }
        }
    }

    public PageConfig(ArrayList<Integer> days, String url) {
        Intrinsics.checkNotNullParameter(days, "days");
        Intrinsics.checkNotNullParameter(url, "url");
        this.days = days;
        this.url = url;
    }
}
