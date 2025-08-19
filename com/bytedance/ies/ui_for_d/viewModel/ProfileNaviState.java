package com.bytedance.ies.ui_for_d.viewModel;

import X.C963230b42;
import com.bytedance.ies.logic.model.api.data.ProfileNaviUserConfigureModel;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.services.clonex.UserStruct;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ProfileNaviState implements State {
    public String applyKey;
    public Boolean autoSwitchAvatar;
    public String enterFrom;
    public String fontEndSchema;
    public final boolean isFirstCreate;
    public final boolean isNightMode;
    public List<ProfileNaviUserConfigureModel> otherUserConfig;
    public ProfileNaviUserConfigureModel selfUserConfig;
    public boolean skipCreatedRedirection;
    public C963230b42 userStuffResponse;
    public List<UserStruct> users;

    public final ProfileNaviState copy(List<UserStruct> users, ProfileNaviUserConfigureModel profileNaviUserConfigureModel, List<ProfileNaviUserConfigureModel> list, Boolean bool, boolean z, boolean z2, C963230b42 c963230b42, String str, boolean z3, String str2, String str3) {
        Intrinsics.checkNotNullParameter(users, "users");
        return new ProfileNaviState(users, profileNaviUserConfigureModel, list, bool, z, z2, c963230b42, str, z3, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileNaviState)) {
            return false;
        }
        ProfileNaviState profileNaviState = (ProfileNaviState) obj;
        return Intrinsics.areEqual(this.users, profileNaviState.users) && Intrinsics.areEqual(this.selfUserConfig, profileNaviState.selfUserConfig) && Intrinsics.areEqual(this.otherUserConfig, profileNaviState.otherUserConfig) && Intrinsics.areEqual(this.autoSwitchAvatar, profileNaviState.autoSwitchAvatar) && this.isNightMode == profileNaviState.isNightMode && this.isFirstCreate == profileNaviState.isFirstCreate && Intrinsics.areEqual(this.userStuffResponse, profileNaviState.userStuffResponse) && Intrinsics.areEqual(this.fontEndSchema, profileNaviState.fontEndSchema) && this.skipCreatedRedirection == profileNaviState.skipCreatedRedirection && Intrinsics.areEqual(this.enterFrom, profileNaviState.enterFrom) && Intrinsics.areEqual(this.applyKey, profileNaviState.applyKey);
    }

    public int hashCode() {
        int iHashCode = this.users.hashCode() * 31;
        ProfileNaviUserConfigureModel profileNaviUserConfigureModel = this.selfUserConfig;
        int iHashCode2 = (iHashCode + (profileNaviUserConfigureModel == null ? 0 : profileNaviUserConfigureModel.hashCode())) * 31;
        List<ProfileNaviUserConfigureModel> list = this.otherUserConfig;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.autoSwitchAvatar;
        int iHashCode4 = (((((iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31) + (this.isNightMode ? 1231 : 1237)) * 31) + (this.isFirstCreate ? 1231 : 1237)) * 31;
        C963230b42 c963230b42 = this.userStuffResponse;
        int iHashCode5 = (iHashCode4 + (c963230b42 == null ? 0 : c963230b42.hashCode())) * 31;
        String str = this.fontEndSchema;
        int iHashCode6 = (((iHashCode5 + (str == null ? 0 : str.hashCode())) * 31) + (this.skipCreatedRedirection ? 1231 : 1237)) * 31;
        String str2 = this.enterFrom;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.applyKey;
        return iHashCode7 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "ProfileNaviState(users=" + this.users + ", selfUserConfig=" + this.selfUserConfig + ", otherUserConfig=" + this.otherUserConfig + ", autoSwitchAvatar=" + this.autoSwitchAvatar + ", isNightMode=" + this.isNightMode + ", isFirstCreate=" + this.isFirstCreate + ", userStuffResponse=" + this.userStuffResponse + ", fontEndSchema=" + this.fontEndSchema + ", skipCreatedRedirection=" + this.skipCreatedRedirection + ", enterFrom=" + this.enterFrom + ", applyKey=" + this.applyKey + ')';
    }

    public final String getApplyKey() {
        return this.applyKey;
    }

    public final Boolean getAutoSwitchAvatar() {
        return this.autoSwitchAvatar;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getFontEndSchema() {
        return this.fontEndSchema;
    }

    public final List<ProfileNaviUserConfigureModel> getOtherUserConfig() {
        return this.otherUserConfig;
    }

    public final ProfileNaviUserConfigureModel getSelfUserConfig() {
        return this.selfUserConfig;
    }

    public final boolean getSkipCreatedRedirection() {
        return this.skipCreatedRedirection;
    }

    public final C963230b42 getUserStuffResponse() {
        return this.userStuffResponse;
    }

    public final List<UserStruct> getUsers() {
        return this.users;
    }

    public final boolean isFirstCreate() {
        return this.isFirstCreate;
    }

    public final boolean isNightMode() {
        return this.isNightMode;
    }

    public ProfileNaviState() {
        this(CollectionsKt__CollectionsKt.emptyList(), null, null, null, false, false, null, null, false, null, null);
    }

    public final void setApplyKey(String str) {
        this.applyKey = str;
    }

    public final void setAutoSwitchAvatar(Boolean bool) {
        this.autoSwitchAvatar = bool;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setFontEndSchema(String str) {
        this.fontEndSchema = str;
    }

    public final void setOtherUserConfig(List<ProfileNaviUserConfigureModel> list) {
        this.otherUserConfig = list;
    }

    public final void setSelfUserConfig(ProfileNaviUserConfigureModel profileNaviUserConfigureModel) {
        this.selfUserConfig = profileNaviUserConfigureModel;
    }

    public final void setSkipCreatedRedirection(boolean z) {
        this.skipCreatedRedirection = z;
    }

    public final void setUserStuffResponse(C963230b42 c963230b42) {
        this.userStuffResponse = c963230b42;
    }

    public final void setUsers(List<UserStruct> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.users = list;
    }

    public ProfileNaviState(List<UserStruct> users, ProfileNaviUserConfigureModel profileNaviUserConfigureModel, List<ProfileNaviUserConfigureModel> list, Boolean bool, boolean z, boolean z2, C963230b42 c963230b42, String str, boolean z3, String str2, String str3) {
        Intrinsics.checkNotNullParameter(users, "users");
        this.users = users;
        this.selfUserConfig = profileNaviUserConfigureModel;
        this.otherUserConfig = list;
        this.autoSwitchAvatar = bool;
        this.isNightMode = z;
        this.isFirstCreate = z2;
        this.userStuffResponse = c963230b42;
        this.fontEndSchema = str;
        this.skipCreatedRedirection = z3;
        this.enterFrom = str2;
        this.applyKey = str3;
    }
}
