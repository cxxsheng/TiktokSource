package com.ss.android.ugc.aweme.playlet.uimodule;

import X.C972160bIR;
import X.C975970bOa;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class PlayletLogDebugUtil {
    public static final PlayletLogDebugUtil INSTANCE = new PlayletLogDebugUtil();

    public final void openPlayletLogTestTag() throws JSONException {
        C972160bIR c972160bIR = C972160bIR.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        c972160bIR.getClass();
        C972160bIR.LIZJ.put(C975970bOa.class, Boolean.TRUE);
        SharedPreferences sharedPreferences = C972160bIR.LIZLLL;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sp");
            sharedPreferences = null;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (editorEdit != null) {
            String name = C975970bOa.class.getName();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("isOpen", true);
                jSONObject.put("lastModifiedTimeStamp", jCurrentTimeMillis);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.deb.tag.ba.LtedTagManager$TagMeta", "tj", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            SharedPreferences.Editor editorPutString = editorEdit.putString(name, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            if (editorPutString != null) {
                editorPutString.apply();
            }
        }
    }
}
