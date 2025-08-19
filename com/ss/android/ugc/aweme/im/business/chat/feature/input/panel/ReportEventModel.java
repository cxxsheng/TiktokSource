package com.ss.android.ugc.aweme.im.business.chat.feature.input.panel;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ReportEventModel {
    public final String enter_type;

    private Object[] getObjects() {
        return new Object[]{this.enter_type};
    }

    public final ReportEventModel copy(String enter_type) {
        Intrinsics.checkNotNullParameter(enter_type, "enter_type");
        return new ReportEventModel(enter_type);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ReportEventModel) {
            return CheckNpe.checkEqual(((ReportEventModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ReportEventModel:%s", getObjects());
    }

    public final String getEnter_type() {
        return this.enter_type;
    }

    public ReportEventModel(String enter_type) {
        Intrinsics.checkNotNullParameter(enter_type, "enter_type");
        this.enter_type = enter_type;
    }
}
