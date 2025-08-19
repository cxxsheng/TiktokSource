package com.ss.android.ugc.aweme.services.external;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ChooseMediaConfig {
    public final String chooseMediaScene;
    public final boolean isPickImageOnly;
    public final int maxChooseCount;
    public final int maxDurationSeconds;
    public final String nextButtonTitle;

    public final ChooseMediaConfig copy(int i, int i2, String str, boolean z, String str2) {
        return new ChooseMediaConfig(i, i2, str, z, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChooseMediaConfig)) {
            return false;
        }
        ChooseMediaConfig chooseMediaConfig = (ChooseMediaConfig) obj;
        return this.maxDurationSeconds == chooseMediaConfig.maxDurationSeconds && this.maxChooseCount == chooseMediaConfig.maxChooseCount && Intrinsics.areEqual(this.nextButtonTitle, chooseMediaConfig.nextButtonTitle) && this.isPickImageOnly == chooseMediaConfig.isPickImageOnly && Intrinsics.areEqual(this.chooseMediaScene, chooseMediaConfig.chooseMediaScene);
    }

    public int hashCode() {
        int i = ((this.maxDurationSeconds * 31) + this.maxChooseCount) * 31;
        String str = this.nextButtonTitle;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + (this.isPickImageOnly ? 1231 : 1237)) * 31;
        String str2 = this.chooseMediaScene;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChooseMediaConfig(maxDurationSeconds=");
        sb.append(this.maxDurationSeconds);
        sb.append(", maxChooseCount=");
        sb.append(this.maxChooseCount);
        sb.append(", nextButtonTitle=");
        sb.append(this.nextButtonTitle);
        sb.append(", isPickImageOnly=");
        sb.append(this.isPickImageOnly);
        sb.append(", chooseMediaScene=");
        sb.append(this.chooseMediaScene);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getChooseMediaScene() {
        return this.chooseMediaScene;
    }

    public final int getMaxChooseCount() {
        return this.maxChooseCount;
    }

    public final int getMaxDurationSeconds() {
        return this.maxDurationSeconds;
    }

    public final String getNextButtonTitle() {
        return this.nextButtonTitle;
    }

    public final boolean isPickImageOnly() {
        return this.isPickImageOnly;
    }

    public ChooseMediaConfig(int i, int i2, String str, boolean z, String str2) {
        this.maxDurationSeconds = i;
        this.maxChooseCount = i2;
        this.nextButtonTitle = str;
        this.isPickImageOnly = z;
        this.chooseMediaScene = str2;
    }
}
