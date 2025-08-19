package com.ss.android.ugc.playerkit.model.meta;

import android.text.TextUtils;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class VidToken implements Serializable {
    public final List<String> hosts;
    public final String token;
    public final int version;
    public final String vid;

    public final Object[] LIZ() {
        return new Object[]{this.vid, this.token, this.hosts, Integer.valueOf(this.version)};
    }

    public final VidToken copy(String vid, String token, List<String> hosts, int i) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(hosts, "hosts");
        return new VidToken(vid, token, hosts, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VidToken) {
            return CheckNpe.checkEqual(((VidToken) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VidToken:%s,%s,%s,%s", LIZ());
    }

    public final List<String> getHosts() {
        return this.hosts;
    }

    public final String getToken() {
        return this.token;
    }

    public final int getVersion() {
        return this.version;
    }

    public final String getVid() {
        return this.vid;
    }

    public final boolean isValid() {
        if (!TextUtils.isEmpty(this.vid) && !TextUtils.isEmpty(this.token) && !this.hosts.isEmpty()) {
            return true;
        }
        return false;
    }

    public final String tryGetHost() {
        if (this.hosts.isEmpty()) {
            return null;
        }
        return this.hosts.get(0);
    }

    public VidToken(String vid, String token, List<String> hosts, int i) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(hosts, "hosts");
        this.vid = vid;
        this.token = token;
        this.hosts = hosts;
        this.version = i;
    }
}
