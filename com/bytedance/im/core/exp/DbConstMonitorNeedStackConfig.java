package com.bytedance.im.core.exp;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DbConstMonitorNeedStackConfig {

    @SerializedName("enable_stack")
    public final boolean LIZ;

    @SerializedName("tag_prefix_white_list")
    public final List<String> LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DbConstMonitorNeedStackConfig) {
            return CheckNpe.checkEqual(((DbConstMonitorNeedStackConfig) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DbConstMonitorNeedStackConfig:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public DbConstMonitorNeedStackConfig() {
        this(true, CollectionsKt__CollectionsKt.arrayListOf("IMConversationCommonDao.getConversation(Long,Boolean,Boolean)", "IMConversationCommonDao.getConversation(String,Boolean,Boolean)"));
    }

    public DbConstMonitorNeedStackConfig(boolean z, List<String> tagPrefixWhiteList) {
        Intrinsics.checkNotNullParameter(tagPrefixWhiteList, "tagPrefixWhiteList");
        this.LIZ = z;
        this.LIZIZ = tagPrefixWhiteList;
    }
}
