package com.tt.miniapp.business.permission.entity;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class PermissionDescription {
    public final String extraInfo;
    public final String name;

    public final String getExtraInfo() {
        return this.extraInfo;
    }

    public final String getName() {
        return this.name;
    }

    public PermissionDescription(String description) {
        String strReplace$default;
        Intrinsics.checkNotNullParameter(description, "description");
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) description, new String[]{"（"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() == 2) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default((String) listSplit$default.get(1), "）", "", false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        this.name = (String) listSplit$default.get(0);
        this.extraInfo = strReplace$default;
    }
}
