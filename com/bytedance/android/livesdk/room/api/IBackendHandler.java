package com.bytedance.android.livesdk.room.api;

import android.os.Bundle;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public interface IBackendHandler {

    /* renamed from: com.bytedance.android.livesdk.room.api.IBackendHandler$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static boolean $default$getIntoMap(IBackendHandler iBackendHandler) {
            return false;
        }

        public static boolean $default$isList(IBackendHandler iBackendHandler) {
            return false;
        }

        public static boolean $default$isPBWithoutBody(IBackendHandler iBackendHandler) {
            return false;
        }

        public static boolean $default$returnOriginalResponse(IBackendHandler iBackendHandler) {
            return false;
        }
    }

    JSONObject LIZ(Bundle bundle);

    String LIZIZ();

    boolean LIZJ();

    Class<?> LIZLLL();

    boolean LJFF();

    boolean enable();

    String getPath();

    boolean isPBWithoutBody();

    boolean returnOriginalResponse();
}
