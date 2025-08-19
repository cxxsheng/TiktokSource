package com.bytedance.ies.web.jsbridge2;

import X.C1519850pXo;
import android.text.TextUtils;
import com.bytedance.ies.web.jsbridge2.TimeLineEvent;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes26.dex */
public class Js2JavaCall {
    public final int LIZ;
    public final String LIZIZ;
    public final Boolean LIZJ;
    public final List<TimeLineEvent> LIZLLL;
    public final String callbackId;
    public final String iFrameUrl;
    public final String methodName;
    public final String namespace;
    public final String params;
    public final String type;
    public final String version;

    public static final class Builder {
        public String LIZ;
        public String LIZIZ;
        public String LIZJ;
        public String LIZLLL;
        public String LJ;
        public String LJFF;
        public String LJI;
        public String LJII;
        public Boolean LJIIIIZZ = Boolean.FALSE;

        public Js2JavaCall build() {
            return new Js2JavaCall(this);
        }

        public Builder setCallbackId(String str) {
            this.LJ = str;
            return this;
        }

        public Builder setIFrameUrl(String str) {
            this.LJI = str;
            return this;
        }

        public Builder setMethodName(String str) {
            this.LIZJ = str;
            return this;
        }

        public Builder setNamespace(String str) {
            this.LJFF = str;
            return this;
        }

        public Builder setParams(String str) {
            this.LIZLLL = str;
            return this;
        }

        public Builder setType(String str) {
            this.LIZIZ = str;
            return this;
        }

        public Builder setVersion(String str) {
            this.LIZ = str;
            return this;
        }

        public Builder shouldHook(Boolean bool) {
            this.LJIIIIZZ = bool;
            return this;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public final String toString() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("methodName: ");
        sb.append(this.methodName);
        sb.append(", params: ");
        sb.append(this.params);
        sb.append(", callbackId: ");
        sb.append(this.callbackId);
        sb.append(", type: ");
        sb.append(this.type);
        sb.append(", iFrameUrl: ");
        String str2 = "null";
        if (TextUtils.isEmpty(this.iFrameUrl)) {
            str = "null";
        } else {
            str = this.iFrameUrl;
        }
        sb.append(str);
        sb.append(", safeV1AuthUrl: ");
        if (!TextUtils.isEmpty(this.LIZIZ)) {
            str2 = this.LIZIZ;
        }
        sb.append(str2);
        sb.append(", version: ");
        sb.append(this.version);
        sb.append(", ");
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZ(Js2JavaCall js2JavaCall) {
        if (js2JavaCall == null || js2JavaCall.LIZ != 1 || TextUtils.isEmpty(js2JavaCall.methodName) || TextUtils.isEmpty(js2JavaCall.params)) {
            return true;
        }
        return false;
    }

    public Js2JavaCall(String str) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.LIZLLL = copyOnWriteArrayList;
        this.version = null;
        this.type = null;
        this.methodName = null;
        this.params = null;
        this.callbackId = str;
        this.namespace = null;
        this.LIZ = -5;
        this.iFrameUrl = null;
        this.LIZIZ = null;
        this.LIZJ = Boolean.FALSE;
        C1519850pXo c1519850pXo = new C1519850pXo();
        c1519850pXo.LIZJ(str, "callbackId");
        c1519850pXo.LIZJ(-5, "code");
        c1519850pXo.LIZ(TimeLineEvent.Constants.LABEL_CREATE_JAVA_CALL, copyOnWriteArrayList);
    }

    public Js2JavaCall(Builder builder) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.LIZLLL = copyOnWriteArrayList;
        String str = builder.LIZ;
        this.version = str;
        String str2 = builder.LIZIZ;
        this.type = str2;
        String str3 = builder.LIZJ;
        this.methodName = str3;
        String str4 = builder.LIZLLL;
        this.params = str4;
        String str5 = builder.LJ;
        this.callbackId = str5;
        String str6 = builder.LJFF;
        this.namespace = str6;
        this.LIZ = 1;
        String str7 = builder.LJI;
        this.iFrameUrl = str7;
        String str8 = builder.LJII;
        this.LIZIZ = str8;
        this.LIZJ = builder.LJIIIIZZ;
        C1519850pXo c1519850pXo = new C1519850pXo();
        c1519850pXo.LIZJ(str, "version");
        c1519850pXo.LIZJ(str2, "type");
        c1519850pXo.LIZJ(str3, "methodName");
        c1519850pXo.LIZJ(str4, "params");
        c1519850pXo.LIZJ(str6, "namespace");
        c1519850pXo.LIZJ(str5, "callbackId");
        c1519850pXo.LIZJ(str6, "namespace");
        c1519850pXo.LIZJ(str7, "iFrameUrl");
        c1519850pXo.LIZJ(str8, "safeV1AuthUrl");
        c1519850pXo.LIZ(TimeLineEvent.Constants.LABEL_CREATE_JAVA_CALL, copyOnWriteArrayList);
    }
}
