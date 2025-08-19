package com.tt.miniapp.component.nativeview.liveplayer.core.event.mp;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class LivePlayerMpEvent {
    public static final Companion Companion = new Companion();
    public String mpName;
    public final Map<String, Object> params;

    public static final class Companion {
    }

    private Object[] getObjects() {
        return new Object[]{this.mpName, this.params};
    }

    public final LivePlayerMpEvent copy(String mpName, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(mpName, "mpName");
        Intrinsics.checkNotNullParameter(params, "params");
        return new LivePlayerMpEvent(mpName, params);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LivePlayerMpEvent) {
            return CheckNpe.checkEqual(((LivePlayerMpEvent) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LivePlayerMpEvent:%s,%s", getObjects());
    }

    /* loaded from: classes43.dex */
    public static final class MpParamsBuilder {
        public final HashMap<String, Object> params = new HashMap<>();

        public final Map<String, Object> build() {
            return this.params;
        }

        public final MpParamsBuilder code(int i) {
            this.params.put("code", Integer.valueOf(i));
            return this;
        }

        public final MpParamsBuilder duration(long j) {
            this.params.put("duration", Long.valueOf(j));
            return this;
        }

        public final MpParamsBuilder errCode(int i) {
            this.params.put("errCode", Integer.valueOf(i));
            return this;
        }

        public final MpParamsBuilder errMsg(String errMsg) {
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            this.params.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, errMsg);
            return this;
        }

        public final MpParamsBuilder errorCode(int i) {
            this.params.put("errorCode", Integer.valueOf(i));
            return this;
        }

        public final MpParamsBuilder errorType(String errorType) {
            Intrinsics.checkNotNullParameter(errorType, "errorType");
            this.params.put("errorType", errorType);
            return this;
        }

        public final MpParamsBuilder isWeb(boolean z) {
            this.params.put("isWeb", Boolean.valueOf(z));
            return this;
        }

        public final MpParamsBuilder src(String src) {
            Intrinsics.checkNotNullParameter(src, "src");
            this.params.put("src", src);
            return this;
        }

        public final MpParamsBuilder status(String status) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.params.put("status", status);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final MpParamsBuilder all(Map<String, ? extends Object> map) {
            if (map == null) {
                return this;
            }
            for (Object obj : map.keySet()) {
                Object obj2 = map.get(obj);
                if (obj2 != null) {
                    this.params.put(obj, obj2);
                }
            }
            return this;
        }
    }

    public final String getMpName() {
        return this.mpName;
    }

    public final Map<String, Object> getParams() {
        return this.params;
    }

    public final void setMpName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mpName = str;
    }

    public LivePlayerMpEvent(String mpName, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(mpName, "mpName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.mpName = mpName;
        this.params = params;
    }
}
