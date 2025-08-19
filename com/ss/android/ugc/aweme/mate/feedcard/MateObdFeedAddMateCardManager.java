package com.ss.android.ugc.aweme.mate.feedcard;

import X.C19390310mo;
import X.C962450b2m;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes33.dex */
public final class MateObdFeedAddMateCardManager {
    public static final MateObdFeedAddMateCardManager LIZ = new MateObdFeedAddMateCardManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS336S0000000_38.get$arr$(424));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(425));

    public static MutableLiveData LIZ() {
        return (MutableLiveData) LIZJ.getValue();
    }

    public static void LIZJ() {
        ToolsExtKt.runInUIThread(new ALambdaS869S0100000_38((LifecycleOwner) null, 423));
    }

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        RelationLog.i("MateObdFeedAddMateCardManager", msg);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMateObdRequestEvent(C962450b2m event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZJ == 7) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mate obd request event: success ");
            sb.append(event.LIZ);
            sb.append(", total ");
            sb.append(event.LIZIZ);
            LIZIZ(StringBuilderCache.release(sb));
            LIZ().setValue(new C19390310mo(event.LIZ, event.LIZIZ));
        }
    }
}
