package com.ss.android.ugc.aweme.socialnotice.bean;

import X.C14GB;
import X.C2242211Cie;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;

/* loaded from: classes44.dex */
public final class VoteNotice implements C14GB {

    @SerializedName("from_user")
    public List<? extends User> a;

    @SerializedName("image_url")
    public UrlModel b;

    @SerializedName("option_text")
    public String c;

    @SerializedName("merge_count")
    public int d;

    @SerializedName("ref_type")
    public int e;

    @SerializedName("relation_label")
    public RelationDynamicLabel f;

    @SerializedName("schema_url")
    public String g;

    @SerializedName("label_list")
    public List<C2242211Cie> h;

    @SerializedName("option_id")
    public Long i;

    @SerializedName("aweme")
    public Aweme j;
    public String k;
    public int l;

    @Override // X.C14GB
    public final String getLabelText() {
        return "";
    }

    public final UrlModel LIZ() {
        return this.b;
    }

    public final List<C2242211Cie> LIZIZ() {
        return this.h;
    }

    public final Long LIZJ() {
        return this.i;
    }

    public final String LIZLLL() {
        return this.c;
    }

    public final int LJ() {
        return this.e;
    }

    public final String LJFF() {
        return this.g;
    }

    public final List<User> LJI() {
        return this.a;
    }

    @Override // X.C14GB
    public final Aweme getAweme() {
        return this.j;
    }

    @Override // X.C14GB
    public final String getLabelTracking() {
        return this.k;
    }

    @Override // X.C14GB
    public final int getLabelType() {
        return this.l;
    }

    public final int getMergeCount() {
        return this.d;
    }

    public final RelationDynamicLabel getRelationLabel() {
        return this.f;
    }

    @Override // X.C14GB
    public final User getUser() {
        boolean z;
        List<? extends User> list;
        List<? extends User> list2 = this.a;
        if (list2 != null && !list2.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z || (list = this.a) == null) {
            return null;
        }
        return list.get(0);
    }
}
