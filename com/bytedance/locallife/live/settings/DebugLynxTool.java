package com.bytedance.locallife.live.settings;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.URLEncoder;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class DebugLynxTool {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DebugLynxTool$keve$2) new Function0<Keva>() { // from class: com.bytedance.locallife.live.settings.DebugLynxTool$keve$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return Keva.getRepo("local_life_lynx");
        }
    });
    public static final String LIZIZ = "debug_local_life_shelf";
    public static final String LIZJ = "debug_local_life_shelf_switch";

    public static boolean LIZIZ() {
        Keva keva;
        if (!LiveLifeSaaSUtil.LJIIIIZZ() || (keva = (Keva) LIZ.getValue()) == null) {
            return false;
        }
        return keva.getBoolean(LIZJ, false);
    }

    public static String LIZ(String str) {
        String string;
        try {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("bundle");
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            StringBuilder sb = new StringBuilder("http://");
            Keva keva = (Keva) LIZ.getValue();
            if (keva != null) {
                string = keva.getString(LIZIZ, "");
            } else {
                string = null;
            }
            if (string == null) {
                string = "";
            }
            sb.append(string);
            sb.append('/');
            return builderClearQuery.appendQueryParameter("surl", sb.toString()).build().toString() + "output%2F" + URLEncoder.encode(queryParameter, "UTF-8");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.l.set1.deb18", "con1tipsch", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                return "";
            }
            throw new KotlinNothingValueException();
        }
    }
}
