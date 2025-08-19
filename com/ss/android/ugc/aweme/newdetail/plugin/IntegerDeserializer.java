package com.ss.android.ugc.aweme.newdetail.plugin;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class IntegerDeserializer implements JsonDeserializer<Integer> {
    @Override // com.google.gson.JsonDeserializer
    public final Integer deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.plu.int66", "des2", "java/lang/Exception", ProfileManager.VERSION);
            ToolsLogUtil.LIZIZ("Deserializer bgv failed " + e);
        }
        if (!Intrinsics.areEqual(json.getAsString(), "") && !Intrinsics.areEqual(json.getAsString(), "null")) {
            if (Intrinsics.areEqual(json.getAsString(), "true")) {
                return 1;
            }
            if (Intrinsics.areEqual(json.getAsString(), "false")) {
                return 0;
            }
            try {
                return Integer.valueOf(json.getAsInt());
            } catch (NumberFormatException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.new1.plu.int66", "des2", "java/lang/NumberFormatException", ProfileManager.VERSION);
                throw new JsonSyntaxException(e2);
            }
        }
        return 0;
    }
}
