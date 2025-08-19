package com.ss.android.ugc.aweme.base.livedata;

import X.C1019120cWB;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes17.dex */
public final class LiveDataBus {
    public final Map<String, NextLiveData<Object>> LIZ = new HashMap();

    public static LiveDataBus get() {
        return C1019120cWB.LIZ;
    }

    public synchronized <T> NextLiveData<T> with(String str, Class<T> cls) {
        if (!((HashMap) this.LIZ).containsKey(str)) {
            ((HashMap) this.LIZ).put(str, new NextLiveData());
        }
        return (NextLiveData) ((HashMap) this.LIZ).get(str);
    }
}
