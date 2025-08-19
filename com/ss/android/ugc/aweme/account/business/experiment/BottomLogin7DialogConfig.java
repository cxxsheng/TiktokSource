package com.ss.android.ugc.aweme.account.business.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class BottomLogin7DialogConfig {

    @SerializedName("header_img_url")
    public final String headerImg;

    @SerializedName("support_scene")
    public final List<String> supportScene;

    public final BottomLogin7DialogConfig copy(List<String> list, String str) {
        return new BottomLogin7DialogConfig(list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BottomLogin7DialogConfig)) {
            return false;
        }
        BottomLogin7DialogConfig bottomLogin7DialogConfig = (BottomLogin7DialogConfig) obj;
        return Intrinsics.areEqual(this.supportScene, bottomLogin7DialogConfig.supportScene) && Intrinsics.areEqual(this.headerImg, bottomLogin7DialogConfig.headerImg);
    }

    public int hashCode() {
        List<String> list = this.supportScene;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.headerImg;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomLogin7DialogConfig(supportScene=");
        sb.append(this.supportScene);
        sb.append(", headerImg=");
        sb.append(this.headerImg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getHeaderImg() {
        return this.headerImg;
    }

    public final List<String> getSupportScene() {
        return this.supportScene;
    }

    public BottomLogin7DialogConfig() {
        this(null, null);
    }

    public BottomLogin7DialogConfig(List<String> list, String str) {
        this.supportScene = list;
        this.headerImg = str;
    }
}
