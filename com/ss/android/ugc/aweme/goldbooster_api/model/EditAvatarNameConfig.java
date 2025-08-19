package com.ss.android.ugc.aweme.goldbooster_api.model;

import android.text.SpannableStringBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class EditAvatarNameConfig implements Serializable {
    public final transient SpannableStringBuilder a;
    public final transient SpannableStringBuilder b;
    public final String finishButton;
    public final String type;

    public final EditAvatarNameConfig copy(SpannableStringBuilder spannableStringBuilder, String str, SpannableStringBuilder spannableStringBuilder2, String str2) {
        return new EditAvatarNameConfig(spannableStringBuilder, str, spannableStringBuilder2, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditAvatarNameConfig)) {
            return false;
        }
        EditAvatarNameConfig editAvatarNameConfig = (EditAvatarNameConfig) obj;
        return Intrinsics.areEqual(this.a, editAvatarNameConfig.a) && Intrinsics.areEqual(this.finishButton, editAvatarNameConfig.finishButton) && Intrinsics.areEqual(this.b, editAvatarNameConfig.b) && Intrinsics.areEqual(this.type, editAvatarNameConfig.type);
    }

    public int hashCode() {
        SpannableStringBuilder spannableStringBuilder = this.a;
        int iHashCode = (spannableStringBuilder == null ? 0 : spannableStringBuilder.hashCode()) * 31;
        String str = this.finishButton;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        SpannableStringBuilder spannableStringBuilder2 = this.b;
        int iHashCode3 = (iHashCode2 + (spannableStringBuilder2 == null ? 0 : spannableStringBuilder2.hashCode())) * 31;
        String str2 = this.type;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditAvatarNameConfig(avatarDesc=");
        sb.append((Object) this.a);
        sb.append(", finishButton=");
        sb.append(this.finishButton);
        sb.append(", nameDesc=");
        sb.append((Object) this.b);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SpannableStringBuilder getAvatarDesc() {
        return this.a;
    }

    public final String getFinishButton() {
        return this.finishButton;
    }

    public final SpannableStringBuilder getNameDesc() {
        return this.b;
    }

    public final String getType() {
        return this.type;
    }

    public EditAvatarNameConfig(SpannableStringBuilder spannableStringBuilder, String str, SpannableStringBuilder spannableStringBuilder2, String str2) {
        this.a = spannableStringBuilder;
        this.finishButton = str;
        this.b = spannableStringBuilder2;
        this.type = str2;
    }
}
