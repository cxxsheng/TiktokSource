package com.ss.android.ugc.aweme.dsp.minibar;

import X.C2191501Aj3;
import X.C2191511Aj4;
import X.C2192401AkV;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes42.dex */
public final class MiniBarVisibleUtil {
    public static final MiniBarVisibleUtil LIZ;
    public static final HashMap<MDPageKey, Boolean> LIZIZ;
    public static boolean LIZJ;

    static {
        MiniBarVisibleUtil miniBarVisibleUtil = new MiniBarVisibleUtil();
        LIZ = miniBarVisibleUtil;
        LIZIZ = new HashMap<>();
        EventBusWrapper.register(miniBarVisibleUtil);
    }

    @Subscribe
    public final void subscribeMiniBarChangeEvent(C2191501Aj3 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C2192401AkV.LIZ(new ALambdaS877S0100000_46(event, 365), null);
    }

    @Subscribe
    public final void subscribeMiniBarShowEvent(C2191511Aj4 event) {
        MDPageKey mDPageKey;
        Intrinsics.checkNotNullParameter(event, "event");
        HashMap<MDPageKey, Boolean> map = LIZIZ;
        if (map.isEmpty()) {
            return;
        }
        if (map.containsKey(event.LJ) && (mDPageKey = event.LJ) != null) {
            map.put(mDPageKey, Boolean.valueOf(event.LIZJ));
        }
        Iterator<Map.Entry<MDPageKey, Boolean>> it = map.entrySet().iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (it.next().getValue().booleanValue()) {
                z = true;
            }
        }
        if (LIZJ != z) {
            LIZJ = z;
            if (z && !event.LIZLLL && C2192401AkV.LIZ(new ALambdaS877S0100000_46(event, 369), null) == null) {
                MiniLunaLoggerUtil.LJIIL(event.LJFF);
            }
        }
    }
}
