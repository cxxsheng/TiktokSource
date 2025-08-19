package com.ss.android.ecom.pigeon.conv.requestmodel;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class UserEnterChatRequest {
    public String LIZ = "";
    public String LIZIZ = "";
    public final String LIZJ = "";
    public String LIZLLL = "";
    public Map<String, String> LJ;
    public Map<String, String> LJFF;

    public final void setExt(Map<String, String> map) {
        this.LJ = map;
    }

    public final void setExtension(Map<String, String> map) {
        this.LJFF = map;
    }

    public final void setCardUrlContextParam(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }

    public final void setPigeonBizType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }

    public final void setPigeonShopId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }
}
