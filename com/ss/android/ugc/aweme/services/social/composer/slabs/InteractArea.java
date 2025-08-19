package com.ss.android.ugc.aweme.services.social.composer.slabs;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class InteractArea implements Slab, Serializable {
    public ArrayList<Area> areas = new ArrayList<>();

    public final ArrayList<Area> getAreas() {
        return this.areas;
    }

    public final Area area(Function1<? super Area, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        Area area = new Area();
        init.invoke(area);
        this.areas.add(area);
        return area;
    }
}
