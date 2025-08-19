package com.bytedance.im.core.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ConversationExtOpConfig {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("need_write_old")
    public final boolean LIZIZ;

    @SerializedName("ext_not_consistency_report_sample")
    public final float LIZJ;

    @SerializedName("ext_consistency_report_sample")
    public final float LIZLLL;

    @SerializedName("ext_report_interval")
    public final long LJ;

    @SerializedName("ext_check_delay_time")
    public final long LJFF;

    @SerializedName("migrate_prefix_key")
    public final String LJI;

    @SerializedName("core_ext_white_list")
    public final List<String> LJII;

    @SerializedName("setting_ext_white_list")
    public final List<String> LJIIIIZZ;

    public final Object[] LJIIIIZZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Long.valueOf(this.LJFF), this.LJI, this.LJII, this.LJIIIIZZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ConversationExtOpConfig) {
            return CheckNpe.checkEqual(((ConversationExtOpConfig) obj).LJIIIIZZ(), LJIIIIZZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIIIZZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ConversationExtOpConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIIIIZZ());
    }

    public final List<String> LIZ() {
        return this.LJII;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LJFF;
    }

    public final float LIZLLL() {
        return this.LIZLLL;
    }

    public final float LJ() {
        return this.LIZJ;
    }

    public final long LJFF() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LJI;
    }

    public final boolean LJII() {
        return this.LIZIZ;
    }

    public final List<String> LJIIIZ() {
        return this.LJIIIIZZ;
    }

    public ConversationExtOpConfig() {
        this(false, true, 0.1f, 0.01f, 86400000L, 5000L, "", CollectionsKt__CollectionsKt.arrayListOf("a:stranger_box_uid", "a:s_sink_conversation", "a:s_hide_conversation"), CollectionsKt__CollectionsKt.arrayListOf("a:s_is_folded", "a:is_in_stranger_box", "s:mark_invisible_time"));
    }

    public ConversationExtOpConfig(boolean z, boolean z2, float f, float f2, long j, long j2, String migratePrefixKey, List<String> coreExtWhiteList, List<String> settingExtWhiteList) {
        Intrinsics.checkNotNullParameter(migratePrefixKey, "migratePrefixKey");
        Intrinsics.checkNotNullParameter(coreExtWhiteList, "coreExtWhiteList");
        Intrinsics.checkNotNullParameter(settingExtWhiteList, "settingExtWhiteList");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = f;
        this.LIZLLL = f2;
        this.LJ = j;
        this.LJFF = j2;
        this.LJI = migratePrefixKey;
        this.LJII = coreExtWhiteList;
        this.LJIIIIZZ = settingExtWhiteList;
    }
}
