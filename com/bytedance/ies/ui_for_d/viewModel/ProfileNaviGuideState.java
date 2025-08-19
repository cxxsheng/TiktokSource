package com.bytedance.ies.ui_for_d.viewModel;

import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes42.dex */
public final class ProfileNaviGuideState implements State {
    public boolean shouldShowOnBoarding;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.shouldShowOnBoarding)};
    }

    public final ProfileNaviGuideState copy(boolean z) {
        return new ProfileNaviGuideState(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ProfileNaviGuideState) {
            return CheckNpe.checkEqual(((ProfileNaviGuideState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ProfileNaviGuideState:%s", getObjects());
    }

    public final boolean getShouldShowOnBoarding() {
        return this.shouldShowOnBoarding;
    }

    public ProfileNaviGuideState() {
        this(false);
    }

    public final void setShouldShowOnBoarding(boolean z) {
        this.shouldShowOnBoarding = z;
    }

    public ProfileNaviGuideState(boolean z) {
        this.shouldShowOnBoarding = z;
    }
}
