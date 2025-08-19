package com.ss.android.ugc.aweme.live.goodsshelves.bean;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class MemberSchema implements Serializable {
    public final String member_schema_url;
    public final boolean show_member_entrance;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.show_member_entrance), this.member_schema_url};
    }

    public final MemberSchema copy(boolean z, String member_schema_url) {
        Intrinsics.checkNotNullParameter(member_schema_url, "member_schema_url");
        return new MemberSchema(z, member_schema_url);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MemberSchema) {
            return CheckNpe.checkEqual(((MemberSchema) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MemberSchema:%s,%s", LIZ());
    }

    public final String getMember_schema_url() {
        return this.member_schema_url;
    }

    public final boolean getShow_member_entrance() {
        return this.show_member_entrance;
    }

    public MemberSchema() {
        this(false, "");
    }

    public MemberSchema(boolean z, String member_schema_url) {
        Intrinsics.checkNotNullParameter(member_schema_url, "member_schema_url");
        this.show_member_entrance = z;
        this.member_schema_url = member_schema_url;
    }
}
