package com.ss.android.ugc.aweme.search.ai.commonbiz.sse.common;

import X.AbstractC1197040h99;
import X.C1197060h9B;
import X.C1197110h9G;
import X.C2333871GHe;
import X.C535230KsA;
import X.InterfaceC1197080h9D;
import X.InterfaceC1197150h9K;
import X.InterfaceC535040Krr;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommandData;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchStreamCore<T> implements InterfaceC1197080h9D<T> {
    public final InterfaceC1197150h9K LIZ;
    public final AbstractC1197040h99<T> LIZIZ;
    public C2333871GHe LIZJ;
    public final AtomicBoolean LIZLLL;
    public final Map<String, Object> LJ;
    public Object LJFF;
    public final C535230KsA LJI;

    @Override // X.InterfaceC1197080h9D
    public final C535230KsA LIZIZ() {
        return this.LJI;
    }

    @Override // X.InterfaceC1197080h9D
    public final Object LIZLLL() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1197080h9D
    public final Map<String, Object> getParams() {
        return new HashMap(this.LJ);
    }

    @Override // X.InterfaceC1197080h9D
    public final void LIZ() {
        AbstractC1197040h99<T> abstractC1197040h99 = this.LIZIZ;
        abstractC1197040h99.LIZ.clear();
        abstractC1197040h99.LIZIZ.clear();
        abstractC1197040h99.LIZLLL.addAll(abstractC1197040h99.LJ);
        abstractC1197040h99.LJ.clear();
    }

    @Override // X.InterfaceC1197080h9D
    public final void stopStream() {
        C2333871GHe c2333871GHe = this.LIZJ;
        if (c2333871GHe != null) {
            c2333871GHe.LIZLLL = true;
            try {
                c2333871GHe.LIZ.close();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.sse.ser36", "sto", "java/lang/Exception", ProfileManager.VERSION);
                SearchTool.LJIIL("SearchCommonCustomCrash", e);
            }
        }
    }

    @Override // X.InterfaceC1197080h9D
    public final void startStreaming() {
        if (this.LIZLLL.get()) {
            return;
        }
        this.LIZLLL.set(true);
        this.LJI.LIZ = Long.valueOf(System.currentTimeMillis());
        this.LIZ.LIZ(new ALambdaS910S0100000_26((SearchStreamCore) this, 265));
    }

    @Override // X.InterfaceC1197080h9D
    public final ConcurrentLinkedDeque<C1197110h9G<T>> LJ() {
        AiStreamCommandData aiStreamCommandDataLIZ;
        AbstractC1197040h99<T> abstractC1197040h99 = this.LIZIZ;
        abstractC1197040h99.getClass();
        ConcurrentLinkedDeque<C1197110h9G<T>> concurrentLinkedDeque = new ConcurrentLinkedDeque<>();
        Iterator<C1197110h9G<String>> it = abstractC1197040h99.LIZLLL.iterator();
        while (it.hasNext()) {
            C1197110h9G<String> next = it.next();
            String str = next.LIZIZ;
            String str2 = next.LIZJ;
            Intrinsics.checkNotNull(str2, "null cannot be cast to non-null type kotlin.String");
            String data = str2;
            Intrinsics.checkNotNullParameter(data, "data");
            if (Intrinsics.areEqual(str, "done")) {
                aiStreamCommandDataLIZ = null;
            } else {
                aiStreamCommandDataLIZ = abstractC1197040h99.LIZ(data);
            }
            concurrentLinkedDeque.add(new C1197110h9G<>(next.LIZ, next.LIZIZ, aiStreamCommandDataLIZ));
        }
        return concurrentLinkedDeque;
    }

    @Override // X.InterfaceC1197080h9D
    public final boolean LJFF(Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.LIZIZ.LIZIZ(this.LJ, params);
    }

    public SearchStreamCore(C1197060h9B streamProvider, AbstractC1197040h99 repo) {
        Intrinsics.checkNotNullParameter(streamProvider, "streamProvider");
        Intrinsics.checkNotNullParameter(repo, "repo");
        this.LIZ = streamProvider;
        this.LIZIZ = repo;
        this.LIZLLL = new AtomicBoolean(false);
        this.LJ = new LinkedHashMap();
        this.LJI = new C535230KsA(0);
    }

    @Override // X.InterfaceC1197080h9D
    public final void LIZJ(InterfaceC535040Krr<T> callback, boolean z) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (z) {
            AbstractC1197040h99<T> abstractC1197040h99 = this.LIZIZ;
            abstractC1197040h99.getClass();
            Iterator<C1197110h9G<T>> it = abstractC1197040h99.LIZJ.iterator();
            while (it.hasNext()) {
                C1197110h9G<T> next = it.next();
                callback.onEvent(next.LIZ, next.LIZIZ, next.LIZJ);
            }
        } else {
            AbstractC1197040h99<T> abstractC1197040h992 = this.LIZIZ;
            abstractC1197040h992.getClass();
            Iterator<C1197110h9G<T>> it2 = abstractC1197040h992.LIZIZ.iterator();
            while (it2.hasNext()) {
                C1197110h9G<T> next2 = it2.next();
                callback.onEvent(next2.LIZ, next2.LIZIZ, next2.LIZJ);
            }
        }
        AbstractC1197040h99<T> abstractC1197040h993 = this.LIZIZ;
        abstractC1197040h993.getClass();
        abstractC1197040h993.LIZ.add(callback);
    }
}
