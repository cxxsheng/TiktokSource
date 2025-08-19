package com.bytedance.ies.ui_for_d.viewModel;

import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.clonex.LightInteractModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ProfileNaviVirtualRoleState implements State {
    public final boolean changeClothes;
    public final boolean changeEmotions;
    public List<LightInteractModel> interactList;
    public final boolean isMyself;
    public String userName;
    public String userState;
    public String videoPath;

    public final ProfileNaviVirtualRoleState copy(String str, String str2, String str3, List<LightInteractModel> list, boolean z, boolean z2, boolean z3) {
        return new ProfileNaviVirtualRoleState(str, str2, str3, list, z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileNaviVirtualRoleState)) {
            return false;
        }
        ProfileNaviVirtualRoleState profileNaviVirtualRoleState = (ProfileNaviVirtualRoleState) obj;
        return Intrinsics.areEqual(this.videoPath, profileNaviVirtualRoleState.videoPath) && Intrinsics.areEqual(this.userName, profileNaviVirtualRoleState.userName) && Intrinsics.areEqual(this.userState, profileNaviVirtualRoleState.userState) && Intrinsics.areEqual(this.interactList, profileNaviVirtualRoleState.interactList) && this.changeClothes == profileNaviVirtualRoleState.changeClothes && this.changeEmotions == profileNaviVirtualRoleState.changeEmotions && this.isMyself == profileNaviVirtualRoleState.isMyself;
    }

    public int hashCode() {
        String str = this.videoPath;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.userName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.userState;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<LightInteractModel> list = this.interactList;
        return ((((((iHashCode3 + (list != null ? list.hashCode() : 0)) * 31) + (this.changeClothes ? 1231 : 1237)) * 31) + (this.changeEmotions ? 1231 : 1237)) * 31) + (this.isMyself ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileNaviVirtualRoleState(videoPath=");
        sb.append(this.videoPath);
        sb.append(", userName=");
        sb.append(this.userName);
        sb.append(", userState=");
        sb.append(this.userState);
        sb.append(", interactList=");
        sb.append(this.interactList);
        sb.append(", changeClothes=");
        sb.append(this.changeClothes);
        sb.append(", changeEmotions=");
        sb.append(this.changeEmotions);
        sb.append(", isMyself=");
        sb.append(this.isMyself);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getChangeClothes() {
        return this.changeClothes;
    }

    public final boolean getChangeEmotions() {
        return this.changeEmotions;
    }

    public final List<LightInteractModel> getInteractList() {
        return this.interactList;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final String getUserState() {
        return this.userState;
    }

    public final String getVideoPath() {
        return this.videoPath;
    }

    public final boolean isMyself() {
        return this.isMyself;
    }

    public ProfileNaviVirtualRoleState() {
        this(null, null, null, null, false, false, false);
    }

    public final void setInteractList(List<LightInteractModel> list) {
        this.interactList = list;
    }

    public final void setUserName(String str) {
        this.userName = str;
    }

    public final void setUserState(String str) {
        this.userState = str;
    }

    public final void setVideoPath(String str) {
        this.videoPath = str;
    }

    public ProfileNaviVirtualRoleState(String str, String str2, String str3, List<LightInteractModel> list, boolean z, boolean z2, boolean z3) {
        this.videoPath = str;
        this.userName = str2;
        this.userState = str3;
        this.interactList = list;
        this.changeClothes = z;
        this.changeEmotions = z2;
        this.isMyself = z3;
    }
}
