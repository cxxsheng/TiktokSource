package com.ss.android.ugc.aweme.playlet.tab;

import X.C1444660naX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes5.dex */
public final class PlayletTabAwemeDataFetch {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(362));
    public static JsonObject LIZIZ;

    /* JADX WARN: Type inference failed for: r0v19, types: [T, java.lang.String] */
    public static void LIZ(JsonObject jsonObject) {
        Object objCreateFailure;
        JsonElement jsonElement;
        String asString;
        if (jsonObject == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Object obj = "";
        objectRef.element = "";
        try {
            JsonArray asJsonArray = jsonObject.getAsJsonArray("series_play_info");
            if (asJsonArray != null) {
                Iterator<JsonElement> it = asJsonArray.iterator();
                while (it.hasNext()) {
                    JsonObject asJsonObject = it.next().getAsJsonObject();
                    if (asJsonObject != null && (jsonElement = asJsonObject.get("aweme_id")) != null && (asString = jsonElement.getAsString()) != null && asString.length() > 0) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        sb.append(asString);
                    }
                }
            }
            if (sb.length() > 0 && StringsKt__StringsKt.startsWith$default((CharSequence) sb, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, (Object) null)) {
                objectRef.element = sb.subSequence(1, sb.length()).toString();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.tab.pla36", "fetawe", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (((CharSequence) objectRef.element).length() == 0) {
            return;
        }
        try {
            objCreateFailure = ((LogPbBean) C1444660naX.LIZIZ.fromJson(jsonObject.get("log_pb").toString(), LogPbBean.class)).getImprId();
            if (objCreateFailure == null) {
                objCreateFailure = "";
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.tab.pla36", "fetawe", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) LIZ.getValue(), null, null, new PlayletTabAwemeDataFetch$fetchAwemes$2(objectRef, (String) obj, null), 3, null);
    }
}
