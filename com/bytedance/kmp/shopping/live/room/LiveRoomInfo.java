package com.bytedance.kmp.shopping.live.room;

import X.C0FGL;
import X.C0FGO;
import X.C0FGP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.json.Json;

@Serializable
/* loaded from: classes54.dex */
public final class LiveRoomInfo {
    public static final Companion Companion = new Companion();
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;

    public static final class Companion {
        public final KSerializer<LiveRoomInfo> serializer() {
            return C0FGO.LIZ;
        }
    }

    public LiveRoomInfo() {
    }

    public final String toString() {
        String strEncodeToString;
        try {
            Json json = C0FGL.LIZ;
            json.getSerializersModule();
            strEncodeToString = json.encodeToString(Companion.serializer(), this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.km.sh.l.r.LiveRoomInfo", "tstr", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            C0FGP.LIZ.LJIIIIZZ(message, null, ExceptionsKt__ExceptionsKt.stackTraceToString(e));
            strEncodeToString = null;
        }
        if (strEncodeToString == null) {
            return "";
        }
        return strEncodeToString;
    }

    public LiveRoomInfo(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0FGO.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str3;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str4;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str5;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str6;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str7;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = str8;
        }
    }
}
