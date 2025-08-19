package com.ss.android.ugc.aweme.search.container;

import X.AbstractC1190590gyk;
import X.AnonymousClass0305;
import X.C1190620gyn;
import X.C1190630gyo;
import X.InterfaceC1190580gyj;
import Y.AObserverS256S0100000_26;
import android.provider.Settings;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.coremedia.iso.boxes.FreeBox;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.newhubble.model.SearchData;
import com.ss.android.ugc.aweme.search.visualsearch.ability.VisualMemoryMonitorAbility;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public abstract class MemoryMonitorAbility extends C1190620gyn {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 871));

    @Override // X.C1190620gyn, X.InterfaceC1190650gyq
    public final void onDestroy() {
        LJIIIZ(this, "destroy");
    }

    @Override // X.C1190620gyn, X.InterfaceC1190650gyq
    public final void onLowMemory() {
        LJIIIZ(this, "low_memory");
    }

    @Override // X.C1190620gyn, X.InterfaceC1190660gyr
    public final void LJI(C1190630gyo abilityContext) {
        Intrinsics.checkNotNullParameter(abilityContext, "abilityContext");
        this.a = abilityContext;
        InterfaceC1190580gyj interfaceC1190580gyj = (InterfaceC1190580gyj) this.c.getValue();
        if (interfaceC1190580gyj != null) {
            interfaceC1190580gyj.LIZLLL(abilityContext.LIZ, new AObserverS256S0100000_26(this, 89));
        }
    }

    public static void LJIIIZ(MemoryMonitorAbility memoryMonitorAbility, final String event) {
        final int size;
        String str;
        AnonymousClass0305 anonymousClass0305;
        FragmentActivity fragmentActivity;
        List<SearchData> list;
        final Integer num = null;
        memoryMonitorAbility.getClass();
        Intrinsics.checkNotNullParameter(event, "event");
        final long j = Runtime.getRuntime().totalMemory();
        final long jFreeMemory = Runtime.getRuntime().freeMemory();
        final long j2 = j - jFreeMemory;
        final long jMaxMemory = Runtime.getRuntime().maxMemory();
        final float f = j2 / jMaxMemory;
        AbstractC1190590gyk abstractC1190590gyk = (AbstractC1190590gyk) ((VisualMemoryMonitorAbility) memoryMonitorAbility).d.getValue();
        if (abstractC1190590gyk != null && (list = abstractC1190590gyk.a) != null) {
            size = ((ArrayList) list).size();
        } else {
            size = -1;
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1190630gyo c1190630gyo = memoryMonitorAbility.a;
        if (c1190630gyo != null && (fragmentActivity = c1190630gyo.LIZIZ) != null) {
            linkedHashMap.put("activity", fragmentActivity.getClass().getName());
        }
        C1190630gyo c1190630gyo2 = memoryMonitorAbility.a;
        if (c1190630gyo2 == null || (anonymousClass0305 = c1190630gyo2.LIZLLL) == null || (str = anonymousClass0305.LIZ) == null) {
            str = "";
        }
        linkedHashMap.put("identifier", str);
        ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0hFJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                linkedHashMap.put("total", String.valueOf(j / 1048576.0f));
                linkedHashMap.put(FreeBox.TYPE, String.valueOf(jFreeMemory / 1048576.0f));
                linkedHashMap.put("alloc", String.valueOf(j2 / 1048576.0f));
                linkedHashMap.put("max", String.valueOf(jMaxMemory / 1048576.0f));
                linkedHashMap.put("ratio", String.valueOf(f));
                linkedHashMap.put("page_size", String.valueOf(size));
                linkedHashMap.put("event", event);
                Integer num2 = num;
                if (num2 != null) {
                    linkedHashMap.put("current_pos", String.valueOf(num2.intValue()));
                }
                linkedHashMap.put("search_session_id", C1IUN.LIZJ.getSearchSessionId());
                linkedHashMap.put("always_finish_activities", String.valueOf(Settings.Global.getInt(AppContextManager.INSTANCE.getApplicationContext().getContentResolver(), "always_finish_activities", 0)));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("search_memory_info", linkedHashMap, "com.ss.android.ugc.aweme.search.container.MemoryMonitorAbility", "com.ss.android.ugc.aweme.search.container.MemoryMonitorAbility$mob$2", "run", "()V", "0");
            }
        });
    }
}
