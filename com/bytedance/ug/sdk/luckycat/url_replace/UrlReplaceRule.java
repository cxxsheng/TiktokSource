package com.bytedance.ug.sdk.luckycat.url_replace;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class UrlReplaceRule {

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public String path;

    @SerializedName("replace_path")
    public String replacePath;
    public ReplaceType replaceType = ReplaceType.NOT_INIT;

    @SerializedName("replace_type")
    public String replaceTypeStr;

    public final String getPath() {
        return this.path;
    }

    public final String getReplacePath() {
        return this.replacePath;
    }

    public final String getReplaceTypeStr() {
        return this.replaceTypeStr;
    }

    public int hashCode() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.path);
        sb.append(this.replacePath);
        sb.append(this.replaceTypeStr);
        return StringBuilderCache.release(sb).hashCode();
    }

    public final ReplaceType getReplaceType() {
        ReplaceType replaceType = this.replaceType;
        if (replaceType != ReplaceType.NOT_INIT) {
            return replaceType;
        }
        String str = this.replaceTypeStr;
        ReplaceType replaceType2 = ReplaceType.FOREGROUND;
        if (!Intrinsics.areEqual(str, replaceType2.getValue())) {
            replaceType2 = ReplaceType.BACKGROUND;
            if (!Intrinsics.areEqual(str, replaceType2.getValue())) {
                replaceType2 = ReplaceType.FORCE;
                if (!Intrinsics.areEqual(str, replaceType2.getValue())) {
                    replaceType2 = ReplaceType.PAGE_VISIBLE;
                    Intrinsics.areEqual(str, replaceType2.getValue());
                }
            }
        }
        this.replaceType = replaceType2;
        return replaceType2;
    }

    public final boolean isValid() {
        if (TextUtils.isEmpty(this.path) || TextUtils.isEmpty(this.replacePath) || Intrinsics.areEqual(this.path, this.replacePath) || getReplaceType() == ReplaceType.NOT_INIT) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrlReplaceRule(path=");
        sb.append(this.path);
        sb.append(", newPath=");
        sb.append(this.replacePath);
        sb.append(", replaceTypeStr=");
        sb.append(this.replaceTypeStr);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setPath(String str) {
        this.path = str;
    }

    public final void setReplacePath(String str) {
        this.replacePath = str;
    }

    public final void setReplaceType(ReplaceType replaceType) {
        this.replaceType = replaceType;
    }

    public final void setReplaceTypeStr(String str) {
        this.replaceTypeStr = str;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof UrlReplaceRule)) {
            return false;
        }
        UrlReplaceRule urlReplaceRule = (UrlReplaceRule) obj;
        if (!Intrinsics.areEqual(urlReplaceRule.path, this.path) || !Intrinsics.areEqual(urlReplaceRule.replacePath, this.replacePath) || !Intrinsics.areEqual(urlReplaceRule.replaceTypeStr, this.replaceTypeStr)) {
            return false;
        }
        return true;
    }
}
