package com.ss.android.ugc.aweme.services.social.composer.slabs;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ToolbarConfig implements Slab, Serializable {
    public ArrayList<String> allowList;
    public ArrayList<Integer> disableList = new ArrayList<>();

    @Deprecated(message = "use enableList instead")
    public static /* synthetic */ void getDisableList$annotations() {
    }

    public final ArrayList<String> getAllowList() {
        return this.allowList;
    }

    public final ArrayList<Integer> getDisableList() {
        return this.disableList;
    }

    @Deprecated(message = "use enable instead")
    public final void disable(Function0<Integer> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        this.disableList.add(init.invoke());
    }

    public final void allow(Function0<? extends List<String>> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        if (this.allowList == null) {
            this.allowList = new ArrayList<>();
        }
        ArrayList<String> arrayList = this.allowList;
        if (arrayList != null) {
            arrayList.addAll(init.invoke());
        }
    }
}
