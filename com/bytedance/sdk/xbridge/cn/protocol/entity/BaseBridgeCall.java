package com.bytedance.sdk.xbridge.cn.protocol.entity;

import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public abstract class BaseBridgeCall<INPUT> {
    public final String LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public Long LJFF;
    public Long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public int LJIIIZ;
    public String LJIIJ;
    public boolean LJIIJJI;
    public IDLXBridgeMethod.XBridgeThreadType LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public Integer LJIILL;
    public String LJIILLIIL;
    public boolean LJIIZILJ;
    public final String LJIJ;
    public int LJIJI;
    public long LJIJJ;
    public long LJIJJLI;
    public int LJIL;
    public String LJJ;
    public int LJJI;
    public String LJJIFFI;
    public String LJJII;
    public int LJJIII;
    public JSONObject LJJIIJ;
    public boolean LJJIIJZLJL;
    public int LJJIIZ;
    public boolean LJJIIZI;
    public boolean LJJIJ;
    public boolean LJJIJIIJI;
    public boolean LJJIJIIJIL;
    public final Map<String, Object> LJJIJIL;

    public abstract PlatformType LIZJ();

    public abstract String LIZLLL();

    public abstract INPUT getParams();

    public final Integer getAppId() {
        return this.LJIILL;
    }

    public final int getCode() {
        return this.LJIIIZ;
    }

    public final String getId() {
        return this.LIZIZ;
    }

    public final String getMessage() {
        return this.LJIIJ;
    }

    public final String getMethodName() {
        return this.LIZ;
    }

    public final String getNamespace() {
        return this.LIZJ;
    }

    public final long getNativeCallStartTime() {
        return this.LJ;
    }

    public final long getNativeCallbackTime() {
        return this.LJII;
    }

    public final boolean isUsePiperData() {
        return this.LJJIIJZLJL;
    }

    public JSONObject LIZ() {
        return new JSONObject();
    }

    public final String LIZIZ() {
        if (!StringsKt__StringsKt.isBlank(this.LIZJ)) {
            return this.LIZJ;
        }
        return this.LIZLLL;
    }

    public final void LJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZJ = str;
    }

    public BaseBridgeCall(String methodName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        this.LIZ = methodName;
        System.currentTimeMillis();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        this.LIZIZ = string;
        this.LIZJ = "";
        this.LIZLLL = "default_bid";
        this.LJ = System.currentTimeMillis();
        this.LJII = System.currentTimeMillis();
        this.LJIIIIZZ = System.currentTimeMillis();
        this.LJIIIZ = -1000;
        this.LJIIJ = "Get message before callback";
        this.LJIILIIL = "";
        this.LJIILJJIL = "";
        this.LJIILL = 0;
        this.LJIIZILJ = true;
        this.LJIJ = IDLXBridgeMethod.Access.PRIVATE.getValue();
        this.LJIJI = -1;
        this.LJIJJ = System.currentTimeMillis();
        this.LJIJJLI = System.currentTimeMillis();
        this.LJJ = "";
        this.LJJIFFI = "";
        this.LJJII = "";
        this.LJJIIZI = true;
        this.LJJIJIL = new LinkedHashMap();
    }
}
