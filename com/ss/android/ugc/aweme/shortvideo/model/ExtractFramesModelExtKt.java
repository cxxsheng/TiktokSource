package com.ss.android.ugc.aweme.shortvideo.model;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.tools.CukaieManifest;

/* loaded from: classes9.dex */
public final class ExtractFramesModelExtKt {
    public static final ExtractFramesModel LIZ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            try {
                return (ExtractFramesModel) GsonProtectorUtils.fromJson(new GsonBuilder().create(), str, ExtractFramesModel.class);
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.mo.ext44", "str7mod", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                CukaieManifest.LJFF().e(O.C("parser frames data error:\n", str));
            }
        }
        return null;
    }
}
