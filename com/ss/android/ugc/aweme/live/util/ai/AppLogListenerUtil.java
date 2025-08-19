package com.ss.android.ugc.aweme.live.util.ai;

import X.C03AO;
import X.C19948512ue;
import X.C199700j2;
import X.C595102Dq;
import X.InterfaceC594602Dl;
import X.InterfaceC595302Ds;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AppLogListenerUtil implements InterfaceC594602Dl {
    public static final AppLogListenerUtil a;
    public static final Lazy b;
    public static final Set<String> c;
    public static final List<String> d;

    @Override // X.InterfaceC594602Dl
    public final Set<String> LIZ() {
        return c;
    }

    public static ConcurrentHashMap LIZJ() {
        return (ConcurrentHashMap) b.getValue();
    }

    static {
        AppLogListenerUtil appLogListenerUtil = new AppLogListenerUtil();
        a = appLogListenerUtil;
        b = LazyKt__LazyJVMKt.lazy((AppLogListenerUtil$appLogListenerMap$2) new Function0<ConcurrentHashMap<InterfaceC595302Ds, Set<? extends String>>>() { // from class: com.ss.android.ugc.aweme.live.util.ai.AppLogListenerUtil$appLogListenerMap$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ConcurrentHashMap<InterfaceC595302Ds, Set<? extends String>> invoke() {
                return new ConcurrentHashMap<>();
            }
        });
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        c = linkedHashSet;
        List<String> listEmptyList = C199700j2.LIZIZ;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        d = listEmptyList;
        if (!listEmptyList.isEmpty()) {
            linkedHashSet.addAll(listEmptyList);
            C595102Dq.LIZ().LJIIJ(appLogListenerUtil);
        }
    }

    @Override // X.InterfaceC594602Dl
    public final void LIZIZ(String event, C19948512ue params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!c.contains(event)) {
            return;
        }
        Iterator it = LIZJ().entrySet().iterator();
        while (true) {
            JSONObject jSONObject = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Map.Entry entry = (Map.Entry) next;
            if (((Set) entry.getValue()).contains(event)) {
                try {
                    InterfaceC595302Ds interfaceC595302Ds = (InterfaceC595302Ds) entry.getKey();
                    Object obj = params.LIZIZ;
                    if (obj instanceof JSONObject) {
                        jSONObject = (JSONObject) obj;
                    }
                    interfaceC595302Ds.LIZ(event, jSONObject);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.uti.ai.app58", "dis2e", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        if (d.contains(event)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("action_");
            sb.append(event);
            EventBusWrapper.post(new C03AO(StringBuilderCache.release(sb), null));
        }
    }
}
