package com.ss.android.ugc.aweme.feed.pioneer.component;

import X.C039G;
import X.C0O4K;
import X.C19353610gt;
import X.C19914612pB;
import X.C985403mT;
import X.C997103oM;
import X.InterfaceC20123613hn;
import android.os.Bundle;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.pioneer.FollowPageState;
import com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent;
import com.ss.android.ugc.aweme.follow.launch.FollowLaunchRecorder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes36.dex */
public final class FollowPageLoadReporterComponent extends AbsFollowPageComponent {
    public static final /* synthetic */ Collection d;

    static {
        ArrayList arrayList = new ArrayList(1);
        d = arrayList;
        arrayList.add(new C0O4K(101, 0, FollowPageState.ON_CREATE, false, "onCreate"));
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final Collection<C0O4K<FollowPageState>> getComponentMessages() {
        return d;
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final String key() {
        return "FollowPageLoadReporterComponent";
    }

    public static void LJIIZILJ(InterfaceC20123613hn interfaceC20123613hn) {
        int i = FollowLaunchRecorder.LIZIZ;
        FollowLaunchRecorder.LIZIZ = i + 1;
        interfaceC20123613hn.LIZJ(Integer.valueOf(i), "launch_times");
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        interfaceC20123613hn.LIZJ(Long.valueOf(timeUnit.toSeconds(System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ)), "app_launch_gap_seconds");
        Lazy lazy = FollowLaunchRecorder.LIZ;
        long jCurrentTimeMillis = -1;
        long j = ((Keva) lazy.getValue()).getLong(FollowLaunchRecorder.LIZ(), -1L);
        ((Keva) lazy.getValue()).storeLong(FollowLaunchRecorder.LIZ(), System.currentTimeMillis());
        if (j > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - j;
        }
        interfaceC20123613hn.LIZJ(Long.valueOf(timeUnit.toSeconds(jCurrentTimeMillis)), "launch_gap_seconds");
        C19914612pB.LIZ.getClass();
        ConcurrentHashMap<String, Object> concurrentHashMap = C19914612pB.LIZIZ;
        Map map = MapsKt__MapsKt.toMap(concurrentHashMap);
        concurrentHashMap.clear();
        for (Map.Entry entry : map.entrySet()) {
            interfaceC20123613hn.LIZJ(entry.getValue(), (String) entry.getKey());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent
    public final void LJIILL(int i, Bundle bundle, C039G c039g) {
        if (i == 101) {
            InterfaceC20123613hn interfaceC20123613hnLIZJ = C19353610gt.LIZJ("homepage_follow");
            if (!interfaceC20123613hnLIZJ.isValid()) {
                InterfaceC20123613hn interfaceC20123613hnLIZLLL = C19353610gt.LIZLLL(C985403mT.LIZ("homepage_follow"), "homepage_follow");
                if (interfaceC20123613hnLIZLLL != null) {
                    interfaceC20123613hnLIZLLL.LIZJ(1, "is_on_create");
                    LJIIZILJ(interfaceC20123613hnLIZLLL);
                    return;
                }
                return;
            }
            LJIIZILJ(interfaceC20123613hnLIZJ);
        }
    }
}
