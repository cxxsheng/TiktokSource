package com.ss.android.ugc.aweme.viewModel;

import X.InterfaceC2186101AaL;
import android.graphics.Bitmap;
import com.bytedance.ies.logic.model.api.data.ProfileNaviDataModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ProfileNaviAutoCreationState implements State {
    public boolean autoCreationComplete;
    public boolean isBackPressed;
    public boolean isCreateProfileImage;
    public ProfileNaviDataModel profileNaviDataModel;
    public final InterfaceC2186101AaL selectedSkintone;
    public Bitmap selfieBitmap;
    public boolean shouldShowSkintoneSelectFragment;

    public final ProfileNaviAutoCreationState copy(boolean z, Bitmap bitmap, boolean z2, boolean z3, boolean z4, ProfileNaviDataModel profileNaviDataModel, InterfaceC2186101AaL interfaceC2186101AaL) {
        return new ProfileNaviAutoCreationState(z, bitmap, z2, z3, z4, profileNaviDataModel, interfaceC2186101AaL);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileNaviAutoCreationState)) {
            return false;
        }
        ProfileNaviAutoCreationState profileNaviAutoCreationState = (ProfileNaviAutoCreationState) obj;
        return this.isCreateProfileImage == profileNaviAutoCreationState.isCreateProfileImage && Intrinsics.areEqual(this.selfieBitmap, profileNaviAutoCreationState.selfieBitmap) && this.shouldShowSkintoneSelectFragment == profileNaviAutoCreationState.shouldShowSkintoneSelectFragment && this.isBackPressed == profileNaviAutoCreationState.isBackPressed && this.autoCreationComplete == profileNaviAutoCreationState.autoCreationComplete && Intrinsics.areEqual(this.profileNaviDataModel, profileNaviAutoCreationState.profileNaviDataModel) && Intrinsics.areEqual(this.selectedSkintone, profileNaviAutoCreationState.selectedSkintone);
    }

    public int hashCode() {
        int i = (this.isCreateProfileImage ? 1231 : 1237) * 31;
        Bitmap bitmap = this.selfieBitmap;
        int iHashCode = (((((((i + (bitmap == null ? 0 : bitmap.hashCode())) * 31) + (this.shouldShowSkintoneSelectFragment ? 1231 : 1237)) * 31) + (this.isBackPressed ? 1231 : 1237)) * 31) + (this.autoCreationComplete ? 1231 : 1237)) * 31;
        ProfileNaviDataModel profileNaviDataModel = this.profileNaviDataModel;
        int iHashCode2 = (iHashCode + (profileNaviDataModel == null ? 0 : profileNaviDataModel.hashCode())) * 31;
        InterfaceC2186101AaL interfaceC2186101AaL = this.selectedSkintone;
        return iHashCode2 + (interfaceC2186101AaL != null ? interfaceC2186101AaL.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileNaviAutoCreationState(isCreateProfileImage=");
        sb.append(this.isCreateProfileImage);
        sb.append(", selfieBitmap=");
        sb.append(this.selfieBitmap);
        sb.append(", shouldShowSkintoneSelectFragment=");
        sb.append(this.shouldShowSkintoneSelectFragment);
        sb.append(", isBackPressed=");
        sb.append(this.isBackPressed);
        sb.append(", autoCreationComplete=");
        sb.append(this.autoCreationComplete);
        sb.append(", profileNaviDataModel=");
        sb.append(this.profileNaviDataModel);
        sb.append(", selectedSkintone=");
        sb.append(this.selectedSkintone);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getAutoCreationComplete() {
        return this.autoCreationComplete;
    }

    public final ProfileNaviDataModel getProfileNaviDataModel() {
        return this.profileNaviDataModel;
    }

    public final InterfaceC2186101AaL getSelectedSkintone() {
        return this.selectedSkintone;
    }

    public final Bitmap getSelfieBitmap() {
        return this.selfieBitmap;
    }

    public final boolean getShouldShowSkintoneSelectFragment() {
        return this.shouldShowSkintoneSelectFragment;
    }

    public final boolean isBackPressed() {
        return this.isBackPressed;
    }

    public final boolean isCreateProfileImage() {
        return this.isCreateProfileImage;
    }

    public ProfileNaviAutoCreationState() {
        this(false, null, false, false, false, null, null);
    }

    public final void setAutoCreationComplete(boolean z) {
        this.autoCreationComplete = z;
    }

    public final void setBackPressed(boolean z) {
        this.isBackPressed = z;
    }

    public final void setCreateProfileImage(boolean z) {
        this.isCreateProfileImage = z;
    }

    public final void setProfileNaviDataModel(ProfileNaviDataModel profileNaviDataModel) {
        this.profileNaviDataModel = profileNaviDataModel;
    }

    public final void setSelfieBitmap(Bitmap bitmap) {
        this.selfieBitmap = bitmap;
    }

    public final void setShouldShowSkintoneSelectFragment(boolean z) {
        this.shouldShowSkintoneSelectFragment = z;
    }

    public ProfileNaviAutoCreationState(boolean z, Bitmap bitmap, boolean z2, boolean z3, boolean z4, ProfileNaviDataModel profileNaviDataModel, InterfaceC2186101AaL interfaceC2186101AaL) {
        this.isCreateProfileImage = z;
        this.selfieBitmap = bitmap;
        this.shouldShowSkintoneSelectFragment = z2;
        this.isBackPressed = z3;
        this.autoCreationComplete = z4;
        this.profileNaviDataModel = profileNaviDataModel;
        this.selectedSkintone = interfaceC2186101AaL;
    }
}
