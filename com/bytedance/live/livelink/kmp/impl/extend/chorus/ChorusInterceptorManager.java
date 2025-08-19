package com.bytedance.live.livelink.kmp.impl.extend.chorus;

import X.C0P2L;
import X.C0P2S;
import X.C0P4R;
import com.bytedance.live.livelink.kmp.impl.extend.ExtendContext;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class ChorusInterceptorManager implements C0P4R {
    public final ExtendContext LIZ;
    public final C0P2S LIZIZ;
    public final CompositeDisposable LIZJ;
    public String LIZLLL;

    @Override // X.C0P4R
    public final ExtendContext LIZJ() {
        return this.LIZ;
    }

    public final void onRtcRoomEvent(C0P2L c0p2l) {
        Boolean bool;
        Function1 chorusInterceptorManager$onRtcRoomEvent$func$2;
        String str = c0p2l.LIZIZ.LIZ;
        HashMap<String, Object> map = c0p2l.LIZJ;
        if (Intrinsics.areEqual(str, "onUserPublishStreamAudio")) {
            Object obj = map.get("uid");
            if ((obj instanceof String) && obj != null) {
                Object obj2 = map.get("isPublish");
                if ((obj2 instanceof Boolean) && (bool = (Boolean) obj2) != null) {
                    if (bool.booleanValue()) {
                        chorusInterceptorManager$onRtcRoomEvent$func$2 = new ChorusInterceptorManager$onRtcRoomEvent$func$1(this);
                    } else {
                        chorusInterceptorManager$onRtcRoomEvent$func$2 = new ChorusInterceptorManager$onRtcRoomEvent$func$2(this);
                    }
                    chorusInterceptorManager$onRtcRoomEvent$func$2.invoke(obj);
                }
            }
        }
    }

    public ChorusInterceptorManager(ExtendContext extendContext, C0P2S chorusScope) {
        Intrinsics.checkNotNullParameter(extendContext, "extendContext");
        Intrinsics.checkNotNullParameter(chorusScope, "chorusScope");
        this.LIZ = extendContext;
        this.LIZIZ = chorusScope;
        this.LIZJ = new CompositeDisposable();
        this.LIZLLL = "none";
    }
}
