package com.bytedance.android.ug.legacy.api.desktopguide;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class DesktopRequestData {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public JSONObject LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DesktopRequestData)) {
            return false;
        }
        DesktopRequestData desktopRequestData = (DesktopRequestData) obj;
        return Intrinsics.areEqual(this.LIZ, desktopRequestData.LIZ) && Intrinsics.areEqual(this.LIZIZ, desktopRequestData.LIZIZ) && Intrinsics.areEqual(this.LIZJ, desktopRequestData.LIZJ) && Intrinsics.areEqual(this.LIZLLL, desktopRequestData.LIZLLL) && Intrinsics.areEqual(this.LJ, desktopRequestData.LJ) && Intrinsics.areEqual(this.LJFF, desktopRequestData.LJFF) && Intrinsics.areEqual(this.LJI, desktopRequestData.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        JSONObject jSONObject = this.LJI;
        return iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DesktopRequestData(sceneName=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", guideStyleType=");
        sb.append(this.LIZJ);
        sb.append(", passControlLevel=");
        sb.append(this.LIZLLL);
        sb.append(", needLoading=");
        sb.append(this.LJ);
        sb.append(", traceId=");
        sb.append(this.LJFF);
        sb.append(", extraParams=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEnterFrom() {
        return this.LIZIZ;
    }

    public final Bundle LIZJ() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Bundle bundle = new Bundle();
        bundle.putString("scene_name", this.LIZ);
        bundle.putString("enter_from", this.LIZIZ);
        bundle.putString("guide_style_type", this.LIZJ);
        bundle.putString("pass_control_level", this.LIZLLL);
        bundle.putString("need_loading", this.LJ);
        JSONObject jSONObject = this.LJI;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        bundle.putString("extra_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        bundle.putString("trace_id", this.LJFF);
        return bundle;
    }

    public final HashMap<String, String> LIZIZ() {
        String strValueOf;
        Object objOpt;
        JSONObject jSONObject = this.LJI;
        if (jSONObject == null) {
            return new HashMap<>();
        }
        Iterator<String> itKeys = jSONObject.keys();
        HashMap<String, String> map = new HashMap<>();
        while (true) {
            boolean z = false;
            if (itKeys != null && itKeys.hasNext()) {
                z = true;
            }
            if (z) {
                String next = itKeys.next();
                try {
                    JSONObject jSONObject2 = this.LJI;
                    if (jSONObject2 != null) {
                        objOpt = jSONObject2.opt(next);
                    } else {
                        objOpt = null;
                    }
                    strValueOf = String.valueOf(objOpt);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.api.des.des23", "exptma", "java/lang/Exception", ProfileManager.VERSION);
                    strValueOf = "";
                }
                if (true ^ StringsKt__StringsKt.isBlank(strValueOf)) {
                    map.put(next, strValueOf);
                }
            } else {
                return map;
            }
        }
    }

    public final HashMap<String, String> LIZLLL(HashMap<String, String> map) {
        HashMap<String, String> mapLIZIZ = LIZIZ();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                mapLIZIZ.put(entry.getKey(), entry.getValue());
            }
        }
        return mapLIZIZ;
    }

    public static DesktopRequestData LIZ(DesktopRequestData desktopRequestData, String str, String str2, int i) {
        String sceneName;
        String enterFrom;
        String needLoading;
        String traceId;
        String passControlLevel = str2;
        String guideStyleType = str;
        JSONObject jSONObject = null;
        if ((i & 1) != 0) {
            sceneName = desktopRequestData.LIZ;
        } else {
            sceneName = null;
        }
        if ((i & 2) != 0) {
            enterFrom = desktopRequestData.LIZIZ;
        } else {
            enterFrom = null;
        }
        if ((i & 4) != 0) {
            guideStyleType = desktopRequestData.LIZJ;
        }
        if ((i & 8) != 0) {
            passControlLevel = desktopRequestData.LIZLLL;
        }
        if ((i & 16) != 0) {
            needLoading = desktopRequestData.LJ;
        } else {
            needLoading = null;
        }
        if ((i & 32) != 0) {
            traceId = desktopRequestData.LJFF;
        } else {
            traceId = null;
        }
        if ((i & 64) != 0) {
            jSONObject = desktopRequestData.LJI;
        }
        desktopRequestData.getClass();
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(guideStyleType, "guideStyleType");
        Intrinsics.checkNotNullParameter(passControlLevel, "passControlLevel");
        Intrinsics.checkNotNullParameter(needLoading, "needLoading");
        Intrinsics.checkNotNullParameter(traceId, "traceId");
        return new DesktopRequestData(sceneName, enterFrom, guideStyleType, passControlLevel, needLoading, traceId, jSONObject);
    }

    public DesktopRequestData(String sceneName, String enterFrom, String guideStyleType, String passControlLevel, String needLoading, String traceId, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(guideStyleType, "guideStyleType");
        Intrinsics.checkNotNullParameter(passControlLevel, "passControlLevel");
        Intrinsics.checkNotNullParameter(needLoading, "needLoading");
        Intrinsics.checkNotNullParameter(traceId, "traceId");
        this.LIZ = sceneName;
        this.LIZIZ = enterFrom;
        this.LIZJ = guideStyleType;
        this.LIZLLL = passControlLevel;
        this.LJ = needLoading;
        this.LJFF = traceId;
        this.LJI = jSONObject;
    }
}
