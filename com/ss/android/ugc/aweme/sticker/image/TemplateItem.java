package com.ss.android.ugc.aweme.sticker.image;

import X.C1350050l7w;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes11.dex */
public final class TemplateItem {

    @SerializedName("template_id")
    public Long LIZ;

    @SerializedName(Constants.APP_ID)
    public Integer LIZIZ;

    @SerializedName("region_key")
    public String LIZJ;

    @SerializedName("type")
    public Integer LIZLLL;

    @SerializedName("media_id")
    public Long LJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LJFF;

    @SerializedName("desc")
    public String LJI;

    @SerializedName("width")
    public Integer LJII;

    @SerializedName("height")
    public Integer LJIIIIZZ;

    @SerializedName("md5")
    public String LJIIIZ;

    @SerializedName("TemplateUri")
    public String LJIIJ;

    @SerializedName("cover")
    public C1350050l7w LJIIJJI;

    @SerializedName("tags")
    public List<String> LJIIL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LJIILIIL;

    @SerializedName("provider")
    public Integer LJIILJJIL;

    public final C1350050l7w LIZ() {
        return this.LJIIJJI;
    }

    public final String LIZIZ() {
        return this.LJIILIIL;
    }

    public final Long LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final Long getTemplateID() {
        return this.LIZ;
    }

    public TemplateItem() {
        this(-1L, -1, "", -1, -1L, "", "", -1, -1, "", "", null, CollectionsKt__CollectionsKt.emptyList(), "", null);
    }

    public TemplateItem(Long l, Integer num, String str, Integer num2, Long l2, String str2, String str3, Integer num3, Integer num4, String str4, String str5, C1350050l7w c1350050l7w, List<String> list, String str6, Integer num5) {
        this.LIZ = l;
        this.LIZIZ = num;
        this.LIZJ = str;
        this.LIZLLL = num2;
        this.LJ = l2;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = num3;
        this.LJIIIIZZ = num4;
        this.LJIIIZ = str4;
        this.LJIIJ = str5;
        this.LJIIJJI = c1350050l7w;
        this.LJIIL = list;
        this.LJIILIIL = str6;
        this.LJIILJJIL = num5;
    }
}
