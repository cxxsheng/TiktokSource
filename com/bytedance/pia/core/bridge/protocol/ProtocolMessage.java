package com.bytedance.pia.core.bridge.protocol;

import X.C1GDC;
import X.C1GDN;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pia.core.utils.GsonUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ProtocolMessage {
    public static final /* synthetic */ int LJI = 0;

    @SerializedName("type")
    public final Type LIZ;

    @SerializedName("id")
    public final Integer LIZIZ;

    @SerializedName("data")
    public final JsonObject LIZJ;

    @SerializedName("name")
    public final String LIZLLL;

    @SerializedName("status")
    public final Integer LJ;

    @SerializedName("err_msg")
    public final String LJFF;

    /* loaded from: classes13.dex */
    public enum Type {
        Invocation,
        Callback
    }

    public final C1GDC LIZ() {
        Integer num;
        if (Type.Callback != this.LIZ || (num = this.LIZIZ) == null || num.intValue() == 0 || this.LJ == null) {
            return null;
        }
        return new C1GDC(this.LIZIZ.intValue(), this.LJ.intValue(), this.LIZJ, this.LJFF);
    }

    public final C1GDN LIZIZ() {
        Integer num;
        if (Type.Invocation != this.LIZ || TextUtils.isEmpty(this.LIZLLL) || (num = this.LIZIZ) == null) {
            return null;
        }
        int iIntValue = num.intValue();
        String str = this.LIZLLL;
        Intrinsics.checkNotNull(str);
        return new C1GDN(this.LIZJ, str, iIntValue);
    }

    @JvmStatic
    public static final JsonObject LIZJ(C1GDC c1gdc) {
        Object objCreateFailure;
        int i = c1gdc.LIZ;
        Object obj = null;
        if (i == 0) {
            return null;
        }
        try {
            JsonElement jsonTree = GsonUtils.LIZIZ().toJsonTree(new ProtocolMessage(Type.Callback, Integer.valueOf(i), c1gdc.LIZJ, null, Integer.valueOf(c1gdc.LIZIZ), c1gdc.LIZLLL));
            Intrinsics.checkNotNull(jsonTree, "null cannot be cast to non-null type com.google.gson.JsonObject");
            objCreateFailure = (JsonObject) jsonTree;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.br.pro12.ProtocolMessage$Companion", "toRaw", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (JsonObject) obj;
    }

    @JvmStatic
    public static final JsonObject LIZLLL(C1GDN c1gdn) {
        Object objCreateFailure;
        Object obj = null;
        if (TextUtils.isEmpty(c1gdn.LIZIZ)) {
            return null;
        }
        try {
            JsonElement jsonTree = GsonUtils.LIZIZ().toJsonTree(new ProtocolMessage(Type.Invocation, Integer.valueOf(c1gdn.LIZ), c1gdn.LIZJ, c1gdn.LIZIZ, null, null));
            Intrinsics.checkNotNull(jsonTree, "null cannot be cast to non-null type com.google.gson.JsonObject");
            objCreateFailure = (JsonObject) jsonTree;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.br.pro12.ProtocolMessage$Companion", "toRaw", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (JsonObject) obj;
    }

    public ProtocolMessage(Type type, Integer num, JsonObject jsonObject, String str, Integer num2, String str2) {
        this.LIZ = type;
        this.LIZIZ = num;
        this.LIZJ = jsonObject;
        this.LIZLLL = str;
        this.LJ = num2;
        this.LJFF = str2;
    }
}
