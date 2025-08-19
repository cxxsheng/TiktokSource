package com.ss.android.ugc.aweme.miniluna.idl.vip;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class BannerV2 {
    public final List<RichText> desc;
    public final String title;

    private Object[] getObjects() {
        return new Object[]{this.title, this.desc};
    }

    public final BannerV2 copy(String title, List<RichText> desc) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        return new BannerV2(title, desc);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BannerV2) {
            return CheckNpe.checkEqual(((BannerV2) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BannerV2:%s,%s", getObjects());
    }

    public final List<RichText> getDesc() {
        return this.desc;
    }

    public final String getTitle() {
        return this.title;
    }

    public BannerV2(String title, List<RichText> desc) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.title = title;
        this.desc = desc;
    }
}
