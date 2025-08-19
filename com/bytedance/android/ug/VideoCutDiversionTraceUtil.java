package com.bytedance.android.ug;

import android.app.Activity;
import android.content.ComponentName;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class VideoCutDiversionTraceUtil {
    public static final String EXIT_TYPE_EXIT;
    public static final String LIZ;
    public static final String LIZIZ;
    public static volatile JSONObject LIZJ;
    public static volatile boolean LIZLLL;

    @JvmStatic
    public static final void needContinueRecodeOnExitMiddlePage() {
        LIZLLL = true;
    }

    static {
        new VideoCutDiversionTraceUtil();
        EXIT_TYPE_EXIT = "exit";
        LIZ = "to_lv";
        LIZIZ = "other";
        LIZJ = new JSONObject();
    }

    @JvmStatic
    public static final boolean isBackToMiddlePage() {
        ComponentName componentName;
        String className;
        Activity previousActivity = ActivityStack.getPreviousActivity();
        if (previousActivity == null || (componentName = previousActivity.getComponentName()) == null || (className = componentName.getClassName()) == null || !StringsKt__StringsKt.contains$default((CharSequence) className, (CharSequence) "VideoCutDetailPageActivityV2", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void beginRecordOnEnterMiddlePage(String str, String str2) {
        JSONObject jSONObjectPut;
        try {
            if (LIZLLL) {
                LIZLLL = false;
                return;
            }
            LIZJ = new JSONObject();
            JSONObject jSONObject = LIZJ;
            if (jSONObject != null) {
                jSONObject.put("start_time", System.currentTimeMillis());
            }
            JSONObject jSONObject2 = LIZJ;
            if (jSONObject2 != null) {
                jSONObject2.put("enter_from", str);
            }
            JSONObject jSONObject3 = LIZJ;
            if (jSONObject3 != null) {
                jSONObjectPut = jSONObject3.put("from_entrance", str2);
            } else {
                jSONObjectPut = null;
            }
            Result.m1866constructorimpl(jSONObjectPut);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ug.vid130", "begrecoenmidpag", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final void endRecodeOnExitMiddlePage(String str, String str2, String str3, String str4, String str5) {
        JSONObject jSONObject;
        try {
            if (LIZJ != null) {
                JSONObject jSONObject2 = LIZJ;
                boolean z = true;
                if ((jSONObject2 == null || jSONObject2.length() != 0) && !LIZLLL) {
                    JSONObject jSONObject3 = LIZJ;
                    if (jSONObject3 != null) {
                        if (str3 == null) {
                            str3 = "";
                        }
                        jSONObject3.put("group_id", str3);
                    }
                    JSONObject jSONObject4 = LIZJ;
                    if (jSONObject4 != null) {
                        if (str4 == null) {
                            str4 = "";
                        }
                        jSONObject4.put("author_id", str4);
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject5 = LIZJ;
                    if (jSONObject5 != null) {
                        jSONObject5.put("end_time", jCurrentTimeMillis);
                    }
                    JSONObject jSONObject6 = LIZJ;
                    if (jSONObject6 != null) {
                        long jOptLong = jSONObject6.optLong("start_time");
                        if (jOptLong != 0 && (jSONObject = LIZJ) != null) {
                            jSONObject.put("stay_duration", jCurrentTimeMillis - jOptLong);
                        }
                    }
                    JSONObject jSONObject7 = LIZJ;
                    if (jSONObject7 != null) {
                        jSONObject7.put("from_app_name", AppContextManager.INSTANCE.getAppName());
                    }
                    JSONObject jSONObject8 = LIZJ;
                    if (jSONObject8 != null) {
                        jSONObject8.put("target_app_name", "videocut");
                    }
                    if (StringExtKt.isNotNullOrEmpty(str2)) {
                        Uri uri = Uri.parse(str2);
                        JSONObject jSONObject9 = LIZJ;
                        if (jSONObject9 != null) {
                            jSONObject9.put("jianying_mv_id", uri.getQueryParameter("template_id"));
                        }
                    } else {
                        JSONObject jSONObject10 = LIZJ;
                        if (jSONObject10 != null) {
                            jSONObject10.put("jianying_mv_id", str5);
                        }
                    }
                    if (str != null && str.length() != 0) {
                        z = false;
                    }
                    if (!z) {
                        JSONObject jSONObject11 = LIZJ;
                        if (jSONObject11 != null) {
                            jSONObject11.put("type", str);
                        }
                    } else {
                        JSONObject jSONObject12 = LIZJ;
                        if (jSONObject12 != null) {
                            jSONObject12.put("type", LIZIZ);
                        }
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("mid_page_consume", LIZJ, "com.bytedance.android.ug.VideoCutDiversionTraceUtil", "com.bytedance.android.ug.VideoCutDiversionTraceUtil", "endRecodeOnExitMiddlePage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
                    LIZJ = null;
                    LIZLLL = false;
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ug.vid130", "endrec6oeximidpag", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
