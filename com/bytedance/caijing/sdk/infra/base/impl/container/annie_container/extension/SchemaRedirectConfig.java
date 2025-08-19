package com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension;

import com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension.Config;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class SchemaRedirectConfig {
    public static final Companion LIZJ = new Companion(0);
    public boolean LIZ;
    public final ArrayList<Config> LIZIZ;

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }

        public static SchemaRedirectConfig LIZ(JSONObject jsonObject) {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            try {
                SchemaRedirectConfig schemaRedirectConfig = new SchemaRedirectConfig(0);
                schemaRedirectConfig.LIZ = jsonObject.optBoolean("enable", false);
                JSONArray jSONArrayOptJSONArray = jsonObject.optJSONArray("rules");
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null) {
                            ArrayList<Config> arrayList = schemaRedirectConfig.LIZIZ;
                            Config.LJI.getClass();
                            arrayList.add(Config.Companion.LIZ(jSONObjectOptJSONObject));
                        }
                    }
                }
                return schemaRedirectConfig;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.con.ann10.ext1.SchemaRedirectConfig$Companion", "fj", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return new SchemaRedirectConfig(0);
            }
        }
    }

    public SchemaRedirectConfig(int i) {
        ArrayList<Config> arrayList = new ArrayList<>();
        this.LIZ = false;
        this.LIZIZ = arrayList;
    }
}
