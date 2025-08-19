package com.ss.android.ugc.aweme.playlet.tab;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.playlet.model.PlayletTabLandingParam;
import com.ss.android.ugc.aweme.playlet.service.PlayletTabService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class PlayletTabLogger {
    public static Map<String, String> LIZ;
    public static long LIZIZ;
    public static final MutableLiveData<Boolean> LIZJ;
    public static final MutableLiveData<Integer> LIZLLL;
    public static final MutableLiveData<Boolean> LJ;
    public static final MutableLiveData<Boolean> LJFF;
    public static String LJI;
    public static final MutableLiveData<Boolean> LJII;
    public static final Lazy LJIIIIZZ;
    public static String LJIIIZ;

    static {
        Boolean bool = Boolean.FALSE;
        LIZJ = new MutableLiveData<>(bool);
        LIZLLL = new MutableLiveData<>();
        LJ = new MutableLiveData<>(bool);
        LJFF = new MutableLiveData<>(bool);
        LJI = "click_playlet_tab";
        LJII = new MutableLiveData<>(bool);
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(489));
    }

    @JvmStatic
    public static final void LIZJ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(LIZ());
        eventMapBuilderNewBuilder.appendParam("click_type", "more_playlet");
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_playlet_stream");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlet_category_module_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.tab.PlayletTabLogger", "com.ss.android.ugc.aweme.playlet.tab.PlayletTabLogger", "logSkyLightMoreSeriesShow", "()V", ProfileManager.VERSION);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final Map<String, String> LIZ() {
        String from;
        String extraParams;
        boolean z;
        String str;
        Map<String, String> linkedHashMap = LIZ;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        String str2 = LJIIIZ;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("first_page_openway_ofday", str2);
        PlayletTabLandingParam playletTabLandingParamLJJI = PlayletTabService.LJJIJIIJI().LJJI();
        if (playletTabLandingParamLJJI == null || (from = playletTabLandingParamLJJI.getFrom()) == null) {
            from = "";
        }
        linkedHashMap.put("first_page_openway", from);
        linkedHashMap.put("previous_page", from);
        if (playletTabLandingParamLJJI == null || (extraParams = playletTabLandingParamLJJI.getExtraParams()) == null) {
            extraParams = "";
        }
        if (extraParams.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            try {
                String strOptString = new JSONObject(extraParams).optString("install_name");
                Result.m1866constructorimpl(strOptString);
                str = strOptString;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.tab.PlayletTabLogger", "getCommonLogParams", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                str = objCreateFailure;
            }
            if (!Result.m1872isFailureimpl(str)) {
                str3 = str;
            }
        }
        Intrinsics.checkNotNull(str3);
        linkedHashMap.put("install_name", str3);
        return linkedHashMap;
    }

    @JvmStatic
    public static final void LIZIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(LIZ());
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("tab_type", enterFrom);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_playlet_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.tab.PlayletTabLogger", "com.ss.android.ugc.aweme.playlet.tab.PlayletTabLogger", "logPlayletFeedPageShowNew", "(Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
