package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes16.dex */
public final class SearchMediumActor {
    public static final Companion Companion = new Companion();

    @SerializedName("avatar")
    public UrlModel avatar;

    @SerializedName("follow_status")
    public Integer followStatus;

    @SerializedName("id")
    public String id;

    @SerializedName("real_name")
    public String realName;

    @SerializedName("role_name")
    public String roleName;

    @SerializedName("schema")
    public String schema;

    @SerializedName("schema_type")
    public Integer schemaType;

    @SerializedName("sec_uid")
    public String secUid;

    @SerializedName("verification_type")
    public Integer verificationType;

    public static final class Companion {
    }

    public final UrlModel LIZ() {
        return this.avatar;
    }

    public final String LIZIZ() {
        return this.id;
    }

    public final String LIZJ() {
        return this.realName;
    }

    public final String LIZLLL() {
        return this.roleName;
    }

    public final String LJ() {
        return this.schema;
    }

    public final boolean LJFF() {
        Integer num = this.verificationType;
        if (num != null && num.intValue() == 2) {
            return true;
        }
        return false;
    }

    public final boolean LJI() {
        Integer num = this.schemaType;
        if (num != null && num.intValue() == 2) {
            return true;
        }
        return false;
    }

    public final boolean LJII() {
        Integer num = this.schemaType;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJIIIIZZ() {
        Integer num = this.verificationType;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }
}
