package com.ss.android.ugc.aweme.commercialize.anchor;

import X.AbstractC20838016Zj;
import X.C20838116Zk;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AnchorPublishStruct {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("icon")
    public final UrlModel LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    @SerializedName("web_url")
    public String LIZLLL;

    @SerializedName("added_icon")
    public final UrlModel LJ;

    @SerializedName("desc")
    public final String LJFF;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LJI;

    @SerializedName("is_recommend")
    public boolean LJII;

    @SerializedName("is_beta")
    public final boolean LJIIIIZZ;

    @SerializedName("hashtag")
    public final String LJIIIZ;

    @SerializedName("scope")
    public final int LJIIJ;

    @Expose(deserialize = false, serialize = false)
    public Function0<Unit> LJIIJJI;

    @Expose(deserialize = false, serialize = false)
    public ExtensionMisc LJIIL;

    @Expose(deserialize = false, serialize = false)
    public final boolean LJIILIIL;

    @SerializedName("schema_url")
    public final String LJIILJJIL;

    @SerializedName("log_extra")
    public final String LJIILL;

    @SerializedName("toast_content")
    public final AnchorToast LJIILLIIL;

    @SerializedName("biz_source")
    public final String LJIIZILJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJIJ;
    public Long LJIJI;
    public AbstractC20838016Zj LJIJJ;

    public final void LJIIJJI() {
        this.LJII = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorPublishStruct)) {
            return false;
        }
        AnchorPublishStruct anchorPublishStruct = (AnchorPublishStruct) obj;
        return this.LIZ == anchorPublishStruct.LIZ && Intrinsics.areEqual(this.LIZIZ, anchorPublishStruct.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anchorPublishStruct.LIZJ) && Intrinsics.areEqual(this.LIZLLL, anchorPublishStruct.LIZLLL) && Intrinsics.areEqual(this.LJ, anchorPublishStruct.LJ) && Intrinsics.areEqual(this.LJFF, anchorPublishStruct.LJFF) && Intrinsics.areEqual(this.LJI, anchorPublishStruct.LJI) && this.LJII == anchorPublishStruct.LJII && this.LJIIIIZZ == anchorPublishStruct.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, anchorPublishStruct.LJIIIZ) && this.LJIIJ == anchorPublishStruct.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, anchorPublishStruct.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, anchorPublishStruct.LJIIL) && this.LJIILIIL == anchorPublishStruct.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, anchorPublishStruct.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, anchorPublishStruct.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, anchorPublishStruct.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, anchorPublishStruct.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, anchorPublishStruct.LJIJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        UrlModel urlModel = this.LIZIZ;
        int iHashCode = (i + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode6 = (((((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        String str5 = this.LJIIIZ;
        int iHashCode7 = (((((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.LJIIJ) * 31) + this.LJIIJJI.hashCode()) * 31;
        ExtensionMisc extensionMisc = this.LJIIL;
        int iHashCode8 = (((iHashCode7 + (extensionMisc == null ? 0 : extensionMisc.hashCode())) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31;
        String str6 = this.LJIILJJIL;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIILL;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        AnchorToast anchorToast = this.LJIILLIIL;
        int iHashCode11 = (iHashCode10 + (anchorToast == null ? 0 : anchorToast.hashCode())) * 31;
        String str8 = this.LJIIZILJ;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIJ;
        return iHashCode12 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() {
        return "AnchorPublishStruct(type=" + this.LIZ + ", icon=" + this.LIZIZ + ", title=" + this.LIZJ + ", webUrl=" + this.LIZLLL + ", addedIcon=" + this.LJ + ", desc=" + this.LJFF + ", content=" + this.LJI + ", isRecommend=" + this.LJII + ", isBeta=" + this.LJIIIIZZ + ", hashtag=" + this.LJIIIZ + ", scope=" + this.LJIIJ + ", onClickAction=" + this.LJIIJJI + ", extensionMisc=" + this.LJIIL + ", enable=" + this.LJIILIIL + ", scheme=" + this.LJIILJJIL + ", logExtra=" + this.LJIILL + ", anchorToast=" + this.LJIILLIIL + ", bizSource=" + this.LJIIZILJ + ", extra=" + this.LJIJ + ')';
    }

    public final UrlModel LIZ() {
        return this.LJ;
    }

    public final AnchorToast LIZIZ() {
        return this.LJIILLIIL;
    }

    public final String LIZJ() {
        return this.LJIIZILJ;
    }

    public final String LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LJIJ;
    }

    public final UrlModel LJI() {
        return this.LIZIZ;
    }

    public final String LJII() {
        return this.LJIILL;
    }

    public final String LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final boolean LJIIIZ() {
        return this.LJIIIIZZ;
    }

    public final boolean LJIIJ() {
        return this.LJII;
    }

    public final String getTitle() {
        return this.LIZJ;
    }

    public final int getType() {
        return this.LIZ;
    }

    public AnchorPublishStruct(int i, UrlModel urlModel, String str, String str2, UrlModel urlModel2, String str3, String str4, boolean z, boolean z2, String str5, int i2, Function0<Unit> onClickAction, ExtensionMisc extensionMisc, boolean z3, String str6, String str7, AnchorToast anchorToast, String str8, String str9) {
        Intrinsics.checkNotNullParameter(onClickAction, "onClickAction");
        this.LIZ = i;
        this.LIZIZ = urlModel;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = urlModel2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = z;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = str5;
        this.LJIIJ = i2;
        this.LJIIJJI = onClickAction;
        this.LJIIL = extensionMisc;
        this.LJIILIIL = z3;
        this.LJIILJJIL = str6;
        this.LJIILL = str7;
        this.LJIILLIIL = anchorToast;
        this.LJIIZILJ = str8;
        this.LJIJ = str9;
        this.LJIJJ = C20838116Zk.LIZ;
    }
}
