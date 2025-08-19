package com.ss.android.ugc.aweme.openplatform.entity;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PageInfo {

    @SerializedName("button_text")
    public String actionText;

    @SerializedName("can_skip_confirm")
    public boolean canSkipConfirm;

    @SerializedName("can_user_select")
    public boolean canUserSelect;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description;

    @SerializedName("hide_scope_desc")
    public boolean hideScopeDesc;
    public int localAuthLevel;

    @SerializedName("can_show_account")
    public boolean showAccount;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public ArrayList<String> scopes = new ArrayList<>();

    @SerializedName("no_auth_scopes")
    public Map<String, String> noAuthScopes = MapsKt__MapsKt.emptyMap();

    public final String getActionText() {
        return this.actionText;
    }

    public final boolean getCanSkipConfirm() {
        return this.canSkipConfirm;
    }

    public final boolean getCanUserSelect() {
        return this.canUserSelect;
    }

    public final String getDescription() {
        return this.description;
    }

    public final boolean getHideScopeDesc() {
        return this.hideScopeDesc;
    }

    public final int getLocalAuthLevel() {
        return this.localAuthLevel;
    }

    public final Map<String, String> getNoAuthScopes() {
        return this.noAuthScopes;
    }

    public final ArrayList<String> getScopes() {
        return this.scopes;
    }

    public final boolean getShowAccount() {
        return this.showAccount;
    }

    public final PageInfo deepCopy() {
        PageInfo pageInfo = new PageInfo();
        pageInfo.scopes.addAll(this.scopes);
        pageInfo.canSkipConfirm = this.canSkipConfirm;
        pageInfo.description = this.description;
        pageInfo.actionText = this.actionText;
        pageInfo.hideScopeDesc = this.hideScopeDesc;
        pageInfo.showAccount = this.showAccount;
        pageInfo.canUserSelect = this.canUserSelect;
        pageInfo.localAuthLevel = this.localAuthLevel;
        pageInfo.noAuthScopes = this.noAuthScopes;
        return pageInfo;
    }

    public final void setActionText(String str) {
        this.actionText = str;
    }

    public final void setCanSkipConfirm(boolean z) {
        this.canSkipConfirm = z;
    }

    public final void setCanUserSelect(boolean z) {
        this.canUserSelect = z;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setHideScopeDesc(boolean z) {
        this.hideScopeDesc = z;
    }

    public final void setLocalAuthLevel(int i) {
        this.localAuthLevel = i;
    }

    public final void setShowAccount(boolean z) {
        this.showAccount = z;
    }

    public final void setNoAuthScopes(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.noAuthScopes = map;
    }

    public final void setScopes(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.scopes = arrayList;
    }
}
