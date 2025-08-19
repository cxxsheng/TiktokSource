package com.ss.android.ugc.aweme.school.detail.data.model;

import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SchoolDetailFlowParam extends DetailFeedParam {
    public String enterMethod;
    public String schoolName = "";

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getSchoolName() {
        return this.schoolName;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setSchoolName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.schoolName = str;
    }
}
