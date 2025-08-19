package com.ss.android.ugc.aweme.openplatform.entity;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes47.dex */
public final class ScopeInfo {

    @SerializedName("desc")
    public String desc;

    @SerializedName("explanation")
    public String explanation;

    @SerializedName("auth_level")
    public final int level;

    @SerializedName("replace_scope")
    public final String replaceScope;

    @SerializedName("scope_in_short")
    public String shortScopeDesc;

    @SerializedName("state")
    public final boolean state = true;

    public final String getDesc() {
        return this.desc;
    }

    public final String getExplanation() {
        return this.explanation;
    }

    public final int getLevel() {
        return this.level;
    }

    public final String getReplaceScope() {
        return this.replaceScope;
    }

    public final String getShortScopeDesc() {
        return this.shortScopeDesc;
    }

    public final boolean getState() {
        return this.state;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setExplanation(String str) {
        this.explanation = str;
    }

    public final void setShortScopeDesc(String str) {
        this.shortScopeDesc = str;
    }
}
