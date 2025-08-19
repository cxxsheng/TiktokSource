package com.bytedance.ies.ui_for_d.viewModel;

import X.C2187001Abn;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ProfileNaviOnboardingState implements State {
    public int currGender;
    public final int selectedPosition;
    public boolean shouldStartAutoCreation;
    public List<C2187001Abn> starterAvatarList;
    public C2187001Abn starterAvatarSelected;

    public final ProfileNaviOnboardingState copy(List<C2187001Abn> starterAvatarList, C2187001Abn c2187001Abn, boolean z, int i, int i2) {
        Intrinsics.checkNotNullParameter(starterAvatarList, "starterAvatarList");
        return new ProfileNaviOnboardingState(starterAvatarList, c2187001Abn, z, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileNaviOnboardingState)) {
            return false;
        }
        ProfileNaviOnboardingState profileNaviOnboardingState = (ProfileNaviOnboardingState) obj;
        return Intrinsics.areEqual(this.starterAvatarList, profileNaviOnboardingState.starterAvatarList) && Intrinsics.areEqual(this.starterAvatarSelected, profileNaviOnboardingState.starterAvatarSelected) && this.shouldStartAutoCreation == profileNaviOnboardingState.shouldStartAutoCreation && this.currGender == profileNaviOnboardingState.currGender && this.selectedPosition == profileNaviOnboardingState.selectedPosition;
    }

    public int hashCode() {
        int iHashCode = this.starterAvatarList.hashCode() * 31;
        C2187001Abn c2187001Abn = this.starterAvatarSelected;
        return ((((((iHashCode + (c2187001Abn == null ? 0 : c2187001Abn.hashCode())) * 31) + (this.shouldStartAutoCreation ? 1231 : 1237)) * 31) + this.currGender) * 31) + this.selectedPosition;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileNaviOnboardingState(starterAvatarList=");
        sb.append(this.starterAvatarList);
        sb.append(", starterAvatarSelected=");
        sb.append(this.starterAvatarSelected);
        sb.append(", shouldStartAutoCreation=");
        sb.append(this.shouldStartAutoCreation);
        sb.append(", currGender=");
        sb.append(this.currGender);
        sb.append(", selectedPosition=");
        sb.append(this.selectedPosition);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCurrGender() {
        return this.currGender;
    }

    public final int getSelectedPosition() {
        return this.selectedPosition;
    }

    public final boolean getShouldStartAutoCreation() {
        return this.shouldStartAutoCreation;
    }

    public final List<C2187001Abn> getStarterAvatarList() {
        return this.starterAvatarList;
    }

    public final C2187001Abn getStarterAvatarSelected() {
        return this.starterAvatarSelected;
    }

    public ProfileNaviOnboardingState() {
        this(CollectionsKt__CollectionsKt.emptyList(), null, false, 0, -1);
    }

    public final void setCurrGender(int i) {
        this.currGender = i;
    }

    public final void setShouldStartAutoCreation(boolean z) {
        this.shouldStartAutoCreation = z;
    }

    public final void setStarterAvatarSelected(C2187001Abn c2187001Abn) {
        this.starterAvatarSelected = c2187001Abn;
    }

    public final void setStarterAvatarList(List<C2187001Abn> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.starterAvatarList = list;
    }

    public ProfileNaviOnboardingState(List<C2187001Abn> starterAvatarList, C2187001Abn c2187001Abn, boolean z, int i, int i2) {
        Intrinsics.checkNotNullParameter(starterAvatarList, "starterAvatarList");
        this.starterAvatarList = starterAvatarList;
        this.starterAvatarSelected = c2187001Abn;
        this.shouldStartAutoCreation = z;
        this.currGender = i;
        this.selectedPosition = i2;
    }
}
