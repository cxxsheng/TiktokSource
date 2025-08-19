package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SubscribeFeedStatusModel {
    public static final Companion Companion = new Companion();
    public final boolean isSubscribe;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.isSubscribe)};
    }

    public final SubscribeFeedStatusModel copy(boolean z) {
        return new SubscribeFeedStatusModel(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SubscribeFeedStatusModel) {
            return CheckNpe.checkEqual(((SubscribeFeedStatusModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SubscribeFeedStatusModel:%s", getObjects());
    }

    public final boolean isSubscribe() {
        return this.isSubscribe;
    }

    public SubscribeFeedStatusModel(boolean z) {
        this.isSubscribe = z;
    }

    public static final class Companion {
        public final SubscribeFeedStatusModel parse(JSONObject jSONObject) {
            boolean zOptBoolean;
            if (jSONObject != null) {
                zOptBoolean = jSONObject.optBoolean("is_subscribe");
            } else {
                zOptBoolean = false;
            }
            return new SubscribeFeedStatusModel(zOptBoolean);
        }
    }
}
