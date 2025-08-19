package com.bytedance.ies.ugc.aweme.category.utils;

import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes.dex */
public final class CachedAweme implements Serializable {
    public transient Aweme a;
    public final Function0<String> id;

    public CachedAweme(Function0<String> id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
    }

    public final Aweme getValue(Object obj, KProperty<?> property) {
        String aid;
        Intrinsics.checkNotNullParameter(property, "property");
        String strInvoke = this.id.invoke();
        Aweme awemeById = null;
        if (strInvoke != null && strInvoke.length() != 0) {
            Aweme aweme = this.a;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(strInvoke, aid)) {
                return aweme;
            }
            IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
            if (iAwemeServiceLJIJI != null) {
                awemeById = iAwemeServiceLJIJI.getAwemeById(strInvoke);
            }
            this.a = awemeById;
            return awemeById;
        }
        if (this.a != null) {
            this.a = null;
        }
        return null;
    }
}
