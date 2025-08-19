package com.bytedance.commerce.base.json;

import X.C603102Gs;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class JsonUtilKt {
    public static final JSONObject toJsonObject(String str) {
        if (str.length() == 0) {
            str = "{}";
        }
        return new JSONObject(str);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use 'JSONObject.parseV2' function instead", replaceWith = @ReplaceWith(expression = "<T> JSONObject.parseV2(init: JsonObjectInterface.() -> T): T?", imports = {}))
    public static final void parse(JSONObject jSONObject, Function1<Object, Unit> function1) {
        function1.invoke(new C603102Gs());
    }

    public static final <T> T parseV2(JSONObject jSONObject, Function1<Object, ? extends T> function1) {
        try {
            return function1.invoke(new C603102Gs());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com2.ba.jso.JsonUtilKt", "parseV2", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
