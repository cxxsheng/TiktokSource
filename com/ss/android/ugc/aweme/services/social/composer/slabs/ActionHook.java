package com.ss.android.ugc.aweme.services.social.composer.slabs;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes50.dex */
public final class ActionHook implements Slab, Serializable {
    public Function2<Object, Object, Unit> hook;

    public final Function2<Object, Object, Unit> getHook() {
        return this.hook;
    }

    public final void setHook(Function2<Object, Object, Unit> function2) {
        this.hook = function2;
    }
}
