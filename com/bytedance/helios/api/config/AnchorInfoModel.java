package com.bytedance.helios.api.config;

import X.C283460Ax3;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes21.dex */
public final class AnchorInfoModel {

    @SerializedName("anchor_type")
    public final String LIZ;

    @SerializedName("anchor_pages")
    public final List<String> LIZIZ;

    @SerializedName("anchor_lifecycles")
    public final List<String> LIZJ;

    @SerializedName("resource_ids")
    public final List<String> LIZLLL;

    @SerializedName("anchor_time_delay")
    public final long LJ;

    @SerializedName("max_anchor_check_count")
    public final int LJFF;

    @SerializedName("resource_pages")
    public final List<String> LJI;

    @SerializedName("remove_anchor_lifecycles")
    public final List<String> LJII;

    @SerializedName("skip_anchor_actions")
    public final List<String> LJIIIIZZ;

    @SerializedName("exempt_fragments")
    public final List<String> LJIIIZ;

    @SerializedName("check_fragments")
    public final List<C283460Ax3> LJIIJ;

    public final Object[] LJII() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Long.valueOf(this.LJ), Integer.valueOf(this.LJFF), this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnchorInfoModel) {
            return CheckNpe.checkEqual(((AnchorInfoModel) obj).LJII(), LJII());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJII());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnchorInfoModel:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJII());
    }

    public final List<String> LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final List<C283460Ax3> LJ() {
        return this.LJIIJ;
    }

    public final List<String> LJFF() {
        return this.LJIIIZ;
    }

    public final int LJI() {
        return this.LJFF;
    }

    public final List<String> LJIIIIZZ() {
        return this.LJII;
    }

    public final List<String> LJIIIZ() {
        return this.LIZLLL;
    }

    public final List<String> LJIIJ() {
        return this.LJI;
    }

    public final List<String> LJIIJJI() {
        return this.LJIIIIZZ;
    }

    public AnchorInfoModel() {
        this("multiple_page", CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsJVMKt.listOf("onActivityStop"), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"cr", "ar", "nar"}), PageSessionHandleDelay.DEFAULT, 3, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"onActivityStart", "onActivityResume"}), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public AnchorInfoModel(String str, List<String> list, List<String> list2, List<String> list3, long j, int i, List<String> list4, List<String> list5, List<String> list6, List<String> list7, List<C283460Ax3> list8) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = list3;
        this.LJ = j;
        this.LJFF = i;
        this.LJI = list4;
        this.LJII = list5;
        this.LJIIIIZZ = list6;
        this.LJIIIZ = list7;
        this.LJIIJ = list8;
    }
}
