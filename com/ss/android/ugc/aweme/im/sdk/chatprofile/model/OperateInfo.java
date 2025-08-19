package com.ss.android.ugc.aweme.im.sdk.chatprofile.model;

import X.C1835480xkt;
import android.text.SpannableString;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;

/* loaded from: classes29.dex */
public final class OperateInfo {

    @SerializedName("uid")
    public Long LIZ;

    @SerializedName("sec_uid")
    public String LIZIZ;

    @SerializedName("nick_name")
    public String LIZJ;

    @SerializedName("avatar_thumb")
    public UrlModel LIZLLL;

    @SerializedName("create_time_str")
    public String LJ;

    @SerializedName("create_time")
    public Long LJFF;

    @SerializedName("group_role_tag_type")
    public Integer LJI = 0;

    @SerializedName("operation_text")
    public String LJII;

    @SerializedName("templates")
    public List<C1835480xkt> LJIIIIZZ;
    public int LJIIIZ;
    public SpannableString LJIIJ;

    public final UrlModel LIZ() {
        return this.LIZLLL;
    }

    public final Long LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final Integer LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LJII;
    }

    public final List<C1835480xkt> LJI() {
        return this.LJIIIIZZ;
    }
}
