package com.bytedance.ies.ugc.aweme.commercialize.splash.ab;

import X.C02TQ;
import X.C18XB;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Objects;

/* loaded from: classes40.dex */
public final class AwemeSplashRealtimeModel {
    public static final C18XB Companion = new Object() { // from class: X.18XB
    };
    public static final AwemeSplashRealtimeModel DEFAULT = new AwemeSplashRealtimeModel(0, 0, 0);

    @SerializedName("key_enable")
    public final int enable;

    @SerializedName("key_aweme_frame_delay")
    public final int frameDelay;

    @SerializedName("key_use_get_request")
    public final int useGetRequest;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.enable), Integer.valueOf(this.frameDelay), Integer.valueOf(this.useGetRequest)};
    }

    public final AwemeSplashRealtimeModel copy(int i, int i2, int i3) {
        return new AwemeSplashRealtimeModel(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AwemeSplashRealtimeModel) {
            return CheckNpe.checkEqual(((AwemeSplashRealtimeModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public Class getGsonSetClass() {
        return AwemeSplashRealtimeModel.class;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public void setGsonField(String str, Object obj) {
        int iHashCode = str.hashCode();
        if (iHashCode == -662666535) {
            if (str.equals("key_aweme_frame_delay")) {
                this.frameDelay = C02TQ.LIZLLL(obj);
            }
        } else if (iHashCode == 119892835) {
            if (str.equals("key_enable")) {
                this.enable = C02TQ.LIZLLL(obj);
            }
        } else if (iHashCode == 462805518 && str.equals("key_use_get_request")) {
            this.useGetRequest = C02TQ.LIZLLL(obj);
        }
    }

    public String toString() {
        return CheckNpe.toStringFormat("AwemeSplashRealtimeModel:%s,%s,%s", getObjects());
    }

    public final int getEnable() {
        return this.enable;
    }

    public final int getFrameDelay() {
        return this.frameDelay;
    }

    public final int getUseGetRequest() {
        return this.useGetRequest;
    }

    public AwemeSplashRealtimeModel() {
        this(0, 0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
    public final boolean enable() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = Boolean.TRUE;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    public AwemeSplashRealtimeModel(int i, int i2, int i3) {
        this.enable = i;
        this.frameDelay = i2;
        this.useGetRequest = i3;
    }
}
