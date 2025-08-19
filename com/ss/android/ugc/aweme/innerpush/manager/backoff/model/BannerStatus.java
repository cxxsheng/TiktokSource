package com.ss.android.ugc.aweme.innerpush.manager.backoff.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class BannerStatus {
    public String id;
    public final String scene;
    public String state;
    public final String time;

    private Object[] getObjects() {
        return new Object[]{this.id, this.state, this.time, this.scene};
    }

    public final BannerStatus copy(String id, String state, String time, String scene) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(scene, "scene");
        return new BannerStatus(id, state, time, scene);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BannerStatus) {
            return CheckNpe.checkEqual(((BannerStatus) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BannerStatus:%s,%s,%s,%s", getObjects());
    }

    public final String getId() {
        return this.id;
    }

    public final String getScene() {
        return this.scene;
    }

    public final String getState() {
        return this.state;
    }

    public final String getTime() {
        return this.time;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setState(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.state = str;
    }

    public BannerStatus(String id, String state, String time, String scene) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.id = id;
        this.state = state;
        this.time = time;
        this.scene = scene;
    }
}
