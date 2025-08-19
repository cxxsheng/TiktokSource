package com.ss.avframework.livestreamv2.log;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public interface ILogUploader {
    public static final Companion Companion = Companion.$$INSTANCE;

    void uploadLog(JSONObject jSONObject);

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final ILogUploader dummy = new ILogUploader() { // from class: com.ss.avframework.livestreamv2.log.ILogUploader$Companion$dummy$1
            @Override // com.ss.avframework.livestreamv2.log.ILogUploader
            public void uploadLog(JSONObject obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
            }
        };

        public final ILogUploader getDummy() {
            return dummy;
        }
    }
}
