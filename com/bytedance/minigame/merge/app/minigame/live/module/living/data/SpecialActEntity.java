package com.bytedance.minigame.merge.app.minigame.live.module.living.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class SpecialActEntity {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("state")
    public final int state;

    @SerializedName("type")
    public final int type;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.type), Integer.valueOf(this.state)};
    }

    public final SpecialActEntity copy(int i, int i2) {
        return new SpecialActEntity(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SpecialActEntity) {
            return CheckNpe.checkEqual(((SpecialActEntity) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SpecialActEntity:%s,%s", getObjects());
    }

    public final String getExtra() {
        return this.extra;
    }

    public final int getState() {
        return this.state;
    }

    public final int getType() {
        return this.type;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public SpecialActEntity(int i, int i2) {
        this.type = i;
        this.state = i2;
    }

    public SpecialActEntity(int i, int i2, String str) {
        this(i, i2);
        this.extra = str;
    }
}
