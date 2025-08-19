package com.bytedance.bdp.app.miniapp.business.security;

import X.C475230Ida;
import android.os.SystemClock;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class Policy {
    public final String LIZ;
    public final JSONObject LIZIZ;
    public final long LIZJ;
    public final boolean LIZLLL;
    public final ArrayList<String> LJ;
    public final JSONObject LJFF;
    public final JSONObject LJI;
    public C475230Ida LJII;
    public final boolean LJIIIIZZ;

    public enum ImgTask {
        qrcode,
        porn
    }

    public final JSONObject getContent() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Policy(pageId='");
        sb.append(this.LIZ);
        sb.append("', content=");
        sb.append(this.LIZIZ);
        sb.append(", createTimeMs=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ(boolean z) {
        if (z) {
            return this.LJ;
        }
        ArrayList<String> arrayList = this.LJ;
        ArrayList arrayList2 = new ArrayList();
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (!Intrinsics.areEqual(next, "sc_clt") && !Intrinsics.areEqual(next, "sc_dct")) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    public Policy(String pageId, JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        boolean zOptBoolean;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray2;
        JSONArray jSONArrayOptJSONArray3;
        ImgTask imgTask;
        JSONObject jSONObjectOptJSONObject3;
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        this.LIZ = pageId;
        this.LIZIZ = jSONObject;
        this.LIZJ = SystemClock.elapsedRealtime();
        this.LJ = new ArrayList<>();
        if (jSONObject != null) {
            jSONArrayOptJSONArray = jSONObject.optJSONArray("scene_list");
        } else {
            jSONArrayOptJSONArray = null;
        }
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (strOptString != null && !StringsKt__StringsKt.isBlank(strOptString)) {
                    this.LJ.add(strOptString);
                }
            }
        }
        JSONObject jSONObject2 = this.LIZIZ;
        if (jSONObject2 != null) {
            jSONObjectOptJSONObject = jSONObject2.optJSONObject("backend_features");
        } else {
            jSONObjectOptJSONObject = null;
        }
        this.LJI = jSONObjectOptJSONObject;
        this.LIZLLL = this.LJ.contains("sc_clt");
        this.LJ.contains("sc_dct");
        if (jSONObjectOptJSONObject != null && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("page_shield_check")) != null) {
            zOptBoolean = jSONObjectOptJSONObject3.optBoolean("is_shield", false);
        } else {
            zOptBoolean = false;
        }
        this.LJIIIIZZ = zOptBoolean;
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("「安全治理」检测规则解析完成，isShield = ");
            sb.append(zOptBoolean);
            sb.append(' ');
            BdpLogger.i("Policy", StringBuilderCache.release(sb));
        }
        if (jSONObjectOptJSONObject != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("sc_dct")) != null && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("cv_sc_urls")) != null && (jSONArrayOptJSONArray3 = jSONObjectOptJSONObject2.optJSONArray("mdls")) != null && jSONArrayOptJSONArray2.length() != 0 && jSONArrayOptJSONArray3.length() != 0) {
            this.LJII = new C475230Ida(null);
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                String strOptString2 = jSONArrayOptJSONArray2.optString(i2);
                if (strOptString2 != null && !StringsKt__StringsKt.isBlank(strOptString2)) {
                    C475230Ida c475230Ida = this.LJII;
                    Intrinsics.checkNotNull(c475230Ida);
                    c475230Ida.LIZ.add(strOptString2);
                }
            }
            int length3 = jSONArrayOptJSONArray3.length();
            for (int i3 = 0; i3 < length3; i3++) {
                JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray3.optJSONObject(i3);
                if (jSONObjectOptJSONObject4 != null) {
                    String name = jSONObjectOptJSONObject4.optString("name");
                    double dOptDouble = jSONObjectOptJSONObject4.optDouble("tsd", 0.0d);
                    if (name != null && !StringsKt__StringsKt.isBlank(name)) {
                        Intrinsics.checkNotNullExpressionValue(name, "name");
                        Locale locale = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                        String lowerCase = name.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        if (Intrinsics.areEqual(lowerCase, "qrcode")) {
                            imgTask = ImgTask.qrcode;
                        } else if (Intrinsics.areEqual(lowerCase, "porn")) {
                            imgTask = ImgTask.porn;
                        }
                        if (imgTask != null) {
                            Double dValueOf = Double.valueOf(dOptDouble);
                            C475230Ida c475230Ida2 = this.LJII;
                            Intrinsics.checkNotNull(c475230Ida2);
                            c475230Ida2.LIZIZ.put((EnumMap<ImgTask, Double>) imgTask, (ImgTask) dValueOf);
                        }
                    }
                }
            }
        }
        JSONObject jSONObject3 = this.LIZIZ;
        this.LJFF = jSONObject3 != null ? jSONObject3.optJSONObject("frodo_rule") : null;
    }
}
