package com.bytedance.ies.ugc.aweme.hangout.bean;

import X.C1BFH;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes42.dex */
public class LSearchCommParam {
    public static final C1BFH Companion = new Object() { // from class: X.1BFH
    };
    public static final LSearchCommParam DEFAULT = new LSearchCommParam(true, true);

    @SerializedName("experience_middle_page")
    public final boolean experienceMiddlePage;

    @SerializedName("landing_experience_2tab")
    public final boolean landingExperience2Tab;

    public boolean getExperienceMiddlePage() {
        return this.experienceMiddlePage;
    }

    public final boolean getLandingExperience2Tab() {
        return this.landingExperience2Tab;
    }

    public LSearchCommParam() {
        this(false, false);
    }

    public LSearchCommParam(boolean z, boolean z2) {
        this.experienceMiddlePage = z;
        this.landingExperience2Tab = z2;
    }
}
