package com.ss.android.ugc.playerkit.exp.model;

import X.C389801Wr;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PreparingResumePageConfig {
    public static final C389801Wr Companion = new Object() { // from class: X.01Wr
    };

    @SerializedName("data")
    public final List<String> data;

    @SerializedName("mode")
    public final int mode;

    public final PreparingResumePageConfig copy(int i, List<String> list) {
        return new PreparingResumePageConfig(i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreparingResumePageConfig)) {
            return false;
        }
        PreparingResumePageConfig preparingResumePageConfig = (PreparingResumePageConfig) obj;
        return this.mode == preparingResumePageConfig.mode && Intrinsics.areEqual(this.data, preparingResumePageConfig.data);
    }

    public int hashCode() {
        int i = this.mode * 31;
        List<String> list = this.data;
        return i + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreparingResumePageConfig(mode=");
        sb.append(this.mode);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getData() {
        return this.data;
    }

    public final int getMode() {
        return this.mode;
    }

    public PreparingResumePageConfig() {
        this(0, new ArrayList());
    }

    @JvmStatic
    public static final boolean isPageEnable(String str) {
        Companion.getClass();
        return PlayerSettingCenter.getPreparingResumeOptPageConfig().isEnable(str);
    }

    public final boolean isEnable(String str) {
        List<String> list;
        List<String> list2;
        int i = this.mode;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (!TextUtils.isEmpty(str) && (list2 = this.data) != null && CollectionsKt___CollectionsKt.contains(list2, str)) {
                        return false;
                    }
                } else {
                    return false;
                }
            } else {
                if (!TextUtils.isEmpty(str) && (list = this.data) != null) {
                    return CollectionsKt___CollectionsKt.contains(list, str);
                }
                return false;
            }
        }
        return true;
    }

    public PreparingResumePageConfig(int i, List<String> list) {
        this.mode = i;
        this.data = list;
    }
}
