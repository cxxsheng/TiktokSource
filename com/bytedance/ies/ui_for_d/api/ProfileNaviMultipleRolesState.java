package com.bytedance.ies.ui_for_d.api;

import X.C0DWW;
import X.C11I7;
import X.C2186041AaF;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.services.clonex.PublishMentionUser;
import com.ss.android.ugc.aweme.services.clonex.UserStruct;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ProfileNaviMultipleRolesState implements State {
    public final String actionPoseKey;
    public final List<C2186041AaF> allActions;
    public final List<UserStruct> allRoles;
    public final String backgroundKey;
    public final List<Effect> backgrounds;
    public final boolean changeBackgroundVisible;
    public final boolean changeClothes;
    public final boolean changeFriendsVisible;
    public final String enterFrom;
    public final String enterMethod;
    public final boolean enterMultiRoles;
    public Set<UserStruct> enterRoles;
    public final String exclusiveGroups;
    public final C11I7<Async<List<PublishMentionUser>>> fetchExtraUsers;
    public final String hashtags;
    public final boolean isEditorFinish;
    public Boolean landingFriendPageFlag;
    public final C2186041AaF lastAction;
    public final String mentions;
    public final Boolean resetBg;
    public boolean rolesChangeFinished;
    public final List<UserStruct> searchedRoles;
    public C2186041AaF selectedAction;
    public final Effect selectedBg;
    public final Set<UserStruct> selectedRoles;
    public final String switchDefaultActionToast;

    public final ProfileNaviMultipleRolesState copy(boolean z, List<C2186041AaF> allActions, C2186041AaF selectedAction, C2186041AaF lastAction, List<UserStruct> allRoles, List<UserStruct> searchedRoles, Set<UserStruct> selectedRoles, List<? extends Effect> backgrounds, Effect effect, Boolean bool, boolean z2, String enterFrom, String enterMethod, Set<UserStruct> enterRoles, boolean z3, String str, String str2, Boolean bool2, boolean z4, boolean z5, boolean z6, String str3, String str4, String str5, String str6, C11I7<? extends Async<? extends List<PublishMentionUser>>> fetchExtraUsers) {
        Intrinsics.checkNotNullParameter(allActions, "allActions");
        Intrinsics.checkNotNullParameter(selectedAction, "selectedAction");
        Intrinsics.checkNotNullParameter(lastAction, "lastAction");
        Intrinsics.checkNotNullParameter(allRoles, "allRoles");
        Intrinsics.checkNotNullParameter(searchedRoles, "searchedRoles");
        Intrinsics.checkNotNullParameter(selectedRoles, "selectedRoles");
        Intrinsics.checkNotNullParameter(backgrounds, "backgrounds");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(enterRoles, "enterRoles");
        Intrinsics.checkNotNullParameter(fetchExtraUsers, "fetchExtraUsers");
        return new ProfileNaviMultipleRolesState(z, allActions, selectedAction, lastAction, allRoles, searchedRoles, selectedRoles, backgrounds, effect, bool, z2, enterFrom, enterMethod, enterRoles, z3, str, str2, bool2, z4, z5, z6, str3, str4, str5, str6, fetchExtraUsers);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileNaviMultipleRolesState)) {
            return false;
        }
        ProfileNaviMultipleRolesState profileNaviMultipleRolesState = (ProfileNaviMultipleRolesState) obj;
        return this.enterMultiRoles == profileNaviMultipleRolesState.enterMultiRoles && Intrinsics.areEqual(this.allActions, profileNaviMultipleRolesState.allActions) && Intrinsics.areEqual(this.selectedAction, profileNaviMultipleRolesState.selectedAction) && Intrinsics.areEqual(this.lastAction, profileNaviMultipleRolesState.lastAction) && Intrinsics.areEqual(this.allRoles, profileNaviMultipleRolesState.allRoles) && Intrinsics.areEqual(this.searchedRoles, profileNaviMultipleRolesState.searchedRoles) && Intrinsics.areEqual(this.selectedRoles, profileNaviMultipleRolesState.selectedRoles) && Intrinsics.areEqual(this.backgrounds, profileNaviMultipleRolesState.backgrounds) && Intrinsics.areEqual(this.selectedBg, profileNaviMultipleRolesState.selectedBg) && Intrinsics.areEqual(this.resetBg, profileNaviMultipleRolesState.resetBg) && this.rolesChangeFinished == profileNaviMultipleRolesState.rolesChangeFinished && Intrinsics.areEqual(this.enterFrom, profileNaviMultipleRolesState.enterFrom) && Intrinsics.areEqual(this.enterMethod, profileNaviMultipleRolesState.enterMethod) && Intrinsics.areEqual(this.enterRoles, profileNaviMultipleRolesState.enterRoles) && this.changeClothes == profileNaviMultipleRolesState.changeClothes && Intrinsics.areEqual(this.backgroundKey, profileNaviMultipleRolesState.backgroundKey) && Intrinsics.areEqual(this.actionPoseKey, profileNaviMultipleRolesState.actionPoseKey) && Intrinsics.areEqual(this.landingFriendPageFlag, profileNaviMultipleRolesState.landingFriendPageFlag) && this.isEditorFinish == profileNaviMultipleRolesState.isEditorFinish && this.changeFriendsVisible == profileNaviMultipleRolesState.changeFriendsVisible && this.changeBackgroundVisible == profileNaviMultipleRolesState.changeBackgroundVisible && Intrinsics.areEqual(this.switchDefaultActionToast, profileNaviMultipleRolesState.switchDefaultActionToast) && Intrinsics.areEqual(this.exclusiveGroups, profileNaviMultipleRolesState.exclusiveGroups) && Intrinsics.areEqual(this.mentions, profileNaviMultipleRolesState.mentions) && Intrinsics.areEqual(this.hashtags, profileNaviMultipleRolesState.hashtags) && Intrinsics.areEqual(this.fetchExtraUsers, profileNaviMultipleRolesState.fetchExtraUsers);
    }

    public int hashCode() {
        int iHashCode = (((((((((((((((this.enterMultiRoles ? 1231 : 1237) * 31) + this.allActions.hashCode()) * 31) + this.selectedAction.hashCode()) * 31) + this.lastAction.hashCode()) * 31) + this.allRoles.hashCode()) * 31) + this.searchedRoles.hashCode()) * 31) + this.selectedRoles.hashCode()) * 31) + this.backgrounds.hashCode()) * 31;
        Effect effect = this.selectedBg;
        int iHashCode2 = (iHashCode + (effect == null ? 0 : effect.hashCode())) * 31;
        Boolean bool = this.resetBg;
        int iHashCode3 = (((((((((((iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31) + (this.rolesChangeFinished ? 1231 : 1237)) * 31) + this.enterFrom.hashCode()) * 31) + this.enterMethod.hashCode()) * 31) + this.enterRoles.hashCode()) * 31) + (this.changeClothes ? 1231 : 1237)) * 31;
        String str = this.backgroundKey;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.actionPoseKey;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool2 = this.landingFriendPageFlag;
        int iHashCode6 = (((((((iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31) + (this.isEditorFinish ? 1231 : 1237)) * 31) + (this.changeFriendsVisible ? 1231 : 1237)) * 31) + (this.changeBackgroundVisible ? 1231 : 1237)) * 31;
        String str3 = this.switchDefaultActionToast;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.exclusiveGroups;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.mentions;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.hashtags;
        return ((iHashCode9 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.fetchExtraUsers.hashCode();
    }

    public String toString() {
        return "ProfileNaviMultipleRolesState(enterMultiRoles=" + this.enterMultiRoles + ", allActions=" + this.allActions + ", selectedAction=" + this.selectedAction + ", lastAction=" + this.lastAction + ", allRoles=" + this.allRoles + ", searchedRoles=" + this.searchedRoles + ", selectedRoles=" + this.selectedRoles + ", backgrounds=" + this.backgrounds + ", selectedBg=" + this.selectedBg + ", resetBg=" + this.resetBg + ", rolesChangeFinished=" + this.rolesChangeFinished + ", enterFrom=" + this.enterFrom + ", enterMethod=" + this.enterMethod + ", enterRoles=" + this.enterRoles + ", changeClothes=" + this.changeClothes + ", backgroundKey=" + this.backgroundKey + ", actionPoseKey=" + this.actionPoseKey + ", landingFriendPageFlag=" + this.landingFriendPageFlag + ", isEditorFinish=" + this.isEditorFinish + ", changeFriendsVisible=" + this.changeFriendsVisible + ", changeBackgroundVisible=" + this.changeBackgroundVisible + ", switchDefaultActionToast=" + this.switchDefaultActionToast + ", exclusiveGroups=" + this.exclusiveGroups + ", mentions=" + this.mentions + ", hashtags=" + this.hashtags + ", fetchExtraUsers=" + this.fetchExtraUsers + ')';
    }

    public final String getActionPoseKey() {
        return this.actionPoseKey;
    }

    public final List<C2186041AaF> getAllActions() {
        return this.allActions;
    }

    public final List<UserStruct> getAllRoles() {
        return this.allRoles;
    }

    public final String getBackgroundKey() {
        return this.backgroundKey;
    }

    public final List<Effect> getBackgrounds() {
        return this.backgrounds;
    }

    public final boolean getChangeBackgroundVisible() {
        return this.changeBackgroundVisible;
    }

    public final boolean getChangeClothes() {
        return this.changeClothes;
    }

    public final boolean getChangeFriendsVisible() {
        return this.changeFriendsVisible;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final boolean getEnterMultiRoles() {
        return this.enterMultiRoles;
    }

    public final Set<UserStruct> getEnterRoles() {
        return this.enterRoles;
    }

    public final String getExclusiveGroups() {
        return this.exclusiveGroups;
    }

    public final C11I7<Async<List<PublishMentionUser>>> getFetchExtraUsers() {
        return this.fetchExtraUsers;
    }

    public final String getHashtags() {
        return this.hashtags;
    }

    public final Boolean getLandingFriendPageFlag() {
        return this.landingFriendPageFlag;
    }

    public final C2186041AaF getLastAction() {
        return this.lastAction;
    }

    public final String getMentions() {
        return this.mentions;
    }

    public final Boolean getResetBg() {
        return this.resetBg;
    }

    public final boolean getRolesChangeFinished() {
        return this.rolesChangeFinished;
    }

    public final List<UserStruct> getSearchedRoles() {
        return this.searchedRoles;
    }

    public final C2186041AaF getSelectedAction() {
        return this.selectedAction;
    }

    public final Effect getSelectedBg() {
        return this.selectedBg;
    }

    public final Set<UserStruct> getSelectedRoles() {
        return this.selectedRoles;
    }

    public final String getSwitchDefaultActionToast() {
        return this.switchDefaultActionToast;
    }

    public final boolean isEditorFinish() {
        return this.isEditorFinish;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ProfileNaviMultipleRolesState() {
        Effect effect = null;
        int i = 7;
        this(false, CollectionsKt__CollectionsKt.emptyList(), new C2186041AaF(effect, i), new C2186041AaF(effect, i), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), SetsKt__SetsKt.emptySet(), CollectionsKt__CollectionsKt.emptyList(), null, Boolean.FALSE, false, "", "", SetsKt__SetsKt.emptySet(), false, null, null, null, false, true, true, null, null, null, null, new C11I7(C0DWW.LIZ));
    }

    public final void setLandingFriendPageFlag(Boolean bool) {
        this.landingFriendPageFlag = bool;
    }

    public final void setRolesChangeFinished(boolean z) {
        this.rolesChangeFinished = z;
    }

    public final void setEnterRoles(Set<UserStruct> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.enterRoles = set;
    }

    public final void setSelectedAction(C2186041AaF c2186041AaF) {
        Intrinsics.checkNotNullParameter(c2186041AaF, "<set-?>");
        this.selectedAction = c2186041AaF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProfileNaviMultipleRolesState(boolean z, List<C2186041AaF> allActions, C2186041AaF selectedAction, C2186041AaF lastAction, List<UserStruct> allRoles, List<UserStruct> searchedRoles, Set<UserStruct> selectedRoles, List<? extends Effect> backgrounds, Effect effect, Boolean bool, boolean z2, String enterFrom, String enterMethod, Set<UserStruct> enterRoles, boolean z3, String str, String str2, Boolean bool2, boolean z4, boolean z5, boolean z6, String str3, String str4, String str5, String str6, C11I7<? extends Async<? extends List<PublishMentionUser>>> fetchExtraUsers) {
        Intrinsics.checkNotNullParameter(allActions, "allActions");
        Intrinsics.checkNotNullParameter(selectedAction, "selectedAction");
        Intrinsics.checkNotNullParameter(lastAction, "lastAction");
        Intrinsics.checkNotNullParameter(allRoles, "allRoles");
        Intrinsics.checkNotNullParameter(searchedRoles, "searchedRoles");
        Intrinsics.checkNotNullParameter(selectedRoles, "selectedRoles");
        Intrinsics.checkNotNullParameter(backgrounds, "backgrounds");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(enterRoles, "enterRoles");
        Intrinsics.checkNotNullParameter(fetchExtraUsers, "fetchExtraUsers");
        this.enterMultiRoles = z;
        this.allActions = allActions;
        this.selectedAction = selectedAction;
        this.lastAction = lastAction;
        this.allRoles = allRoles;
        this.searchedRoles = searchedRoles;
        this.selectedRoles = selectedRoles;
        this.backgrounds = backgrounds;
        this.selectedBg = effect;
        this.resetBg = bool;
        this.rolesChangeFinished = z2;
        this.enterFrom = enterFrom;
        this.enterMethod = enterMethod;
        this.enterRoles = enterRoles;
        this.changeClothes = z3;
        this.backgroundKey = str;
        this.actionPoseKey = str2;
        this.landingFriendPageFlag = bool2;
        this.isEditorFinish = z4;
        this.changeFriendsVisible = z5;
        this.changeBackgroundVisible = z6;
        this.switchDefaultActionToast = str3;
        this.exclusiveGroups = str4;
        this.mentions = str5;
        this.hashtags = str6;
        this.fetchExtraUsers = fetchExtraUsers;
    }
}
