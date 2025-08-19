package com.ss.android.ugc.aweme.im.sdk.utils.report;

import X.AbstractC1727320uwR;
import X.C1727330uwS;
import X.C1727350uwU;
import X.InterfaceC1727300uwP;
import X.InterfaceC1727360uwV;
import X.InterfaceC1727580uwr;
import X.InterfaceC396210FYq;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class IMMobEvent implements InterfaceC1727580uwr, InterfaceC1727300uwP {
    public final String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public final Lazy LIZLLL;
    public final Map<String, String> LJ;
    public final List<InterfaceC1727300uwP> LJFF;

    public List<InterfaceC1727360uwV> LIZ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public List<String> LIZIZ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public List<String> LJFF() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC1727580uwr
    public void report() {
        if (ImAbNewReportBaseExperiment.LIZ()) {
            ImThreadManager.LJFF().submit(new Runnable() { // from class: X.0usK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1727330uwS c1727330uwS = (C1727330uwS) this.a.LIZLLL.getValue();
                    C1866710yZG.LJFF(c1727330uwS.LIZ, c1727330uwS.LIZ());
                }
            });
        }
    }

    public final class MustFillCheckInterceptor extends AbstractC1727320uwR {
        public MustFillCheckInterceptor() {
        }

        @Override // X.AbstractC1727320uwR
        public final C1727350uwU LIZIZ(C1727330uwS engine, Map<String, String> params, Map<String, String> appendParams) {
            Intrinsics.checkNotNullParameter(engine, "engine");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(appendParams, "appendParams");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(IMMobEvent.this.LIZIZ());
            Iterator it = ((ArrayList) IMMobEvent.this.LJFF).iterator();
            while (it.hasNext()) {
                arrayList2.addAll(((InterfaceC1727300uwP) it.next()).LIZIZ());
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (!params.containsKey(next)) {
                    arrayList.add(next);
                }
            }
            appendParams.put("missing_required_fields", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, (IMMobEvent$MustFillCheckInterceptor$checkParams$3) new Function1<String, CharSequence>() { // from class: com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent$MustFillCheckInterceptor$checkParams$3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ CharSequence invoke(String str) {
                    String it3 = str;
                    Intrinsics.checkNotNullParameter(it3, "it");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('\"');
                    sb.append(it3);
                    sb.append('\"');
                    return StringBuilderCache.release(sb);
                }
            }, 30, null));
            if (!(!arrayList.isEmpty())) {
                return null;
            }
            return new C1727350uwU(MobErrorType.MISS_PARAMS, CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        }
    }

    public final IMMobEvent LIZLLL(Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJ.putAll(params);
        return this;
    }

    public final void LJ(InterfaceC396210FYq provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (!(provider instanceof InterfaceC1727300uwP)) {
            return;
        }
        ((ArrayList) this.LJFF).add(provider);
    }

    @Override // X.InterfaceC1727580uwr
    public final IMMobEvent LIZJ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str == null) {
            return this;
        }
        this.LJ.put(key, str);
        return this;
    }

    public IMMobEvent(String eventName, String enterFrom, String str) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = eventName;
        this.LIZIZ = enterFrom;
        this.LIZJ = str;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 939));
        this.LJ = new LinkedHashMap();
        this.LJFF = new ArrayList();
    }

    public /* synthetic */ IMMobEvent(String str, String str2, String str3, int i) {
        this(str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? null : str3);
    }
}
