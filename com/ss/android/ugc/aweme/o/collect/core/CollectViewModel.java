package com.ss.android.ugc.aweme.o.collect.core;

import X.C0XN0;
import X.C1341050ktQ;
import X.C1341120ktX;
import X.C1341130ktY;
import X.C1341500ku9;
import X.C1341520kuB;
import X.C1341530kuC;
import X.C1341550kuE;
import X.InterfaceC1319840kLD;
import X.InterfaceC1340780ksz;
import X.InterfaceC1340810kt2;
import android.content.Context;
import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.favorites.model.CollectsResponse;
import com.ss.android.ugc.aweme.o.collect.core.CollectAction;
import com.ss.android.ugc.aweme.o.collect.util.CollectEventDispatcher;
import com.ss.android.ugc.aweme.o.common.logger.LoggerType;
import com.ss.android.ugc.aweme.platform.collect.base.CollectClient;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes22.dex */
public final class CollectViewModel extends C0XN0 {
    public String a;
    public InterfaceC1319840kLD b;
    public WeakReference<Context> c;
    public final MutableLiveData<C1341550kuE> d;
    public final CollectEventDispatcher e;
    public C1341530kuC f;
    public final C1341120ktX g;
    public CollectClient<C1341050ktQ, C1341130ktY, InterfaceC1340780ksz, CollectsResponse> h;
    public final List<Function0<Unit>> i;
    public final C1341500ku9 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0ktX] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0ku9] */
    public CollectViewModel(ViewModelProvider.Factory factory) {
        super(factory);
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.a = "unknown";
        this.d = new MutableLiveData<>();
        this.e = new CollectEventDispatcher();
        this.f = C1341520kuB.LIZIZ(LoggerType.COLLECT);
        this.g = new InterfaceC1340810kt2<C1341050ktQ, InterfaceC1340780ksz, CollectsResponse>() { // from class: X.0ktX
            @Override // X.InterfaceC1340810kt2
            public final void unBind() {
            }

            @Override // X.InterfaceC1340810kt2
            public final void LIZJ(boolean z) throws JSONException {
                CollectAction collectAction;
                CollectEventDispatcher collectEventDispatcher = this.a.e;
                if (z) {
                    collectAction = CollectAction.COLLECT;
                } else {
                    collectAction = CollectAction.UNCOLLECT;
                }
                collectEventDispatcher.LJFF(collectAction);
            }

            @Override // X.InterfaceC1340810kt2
            public final void LIZLLL(boolean z) throws JSONException {
                CollectAction collectAction;
                CollectEventDispatcher collectEventDispatcher = this.a.e;
                if (z) {
                    collectAction = CollectAction.COLLECT;
                } else {
                    collectAction = CollectAction.UNCOLLECT;
                }
                collectEventDispatcher.LIZLLL(collectAction);
            }

            @Override // X.InterfaceC1340810kt2
            public final void LIZ(Object response, boolean z) throws JSONException {
                CollectAction collectAction;
                Intrinsics.checkNotNullParameter(response, "response");
                CollectEventDispatcher collectEventDispatcher = this.a.e;
                if (z) {
                    collectAction = CollectAction.COLLECT;
                } else {
                    collectAction = CollectAction.UNCOLLECT;
                }
                collectEventDispatcher.LIZJ(collectAction);
            }

            @Override // X.InterfaceC1340810kt2
            public final void LIZIZ(InterfaceC1340780ksz collectView, InterfaceC1340790kt0 collectData, InterfaceC1340110kru client) {
                Intrinsics.checkNotNullParameter(collectView, "collectView");
                Intrinsics.checkNotNullParameter(collectData, "collectData");
                Intrinsics.checkNotNullParameter(client, "client");
            }
        };
        this.i = new ArrayList();
        this.j = new InterfaceC1340780ksz() { // from class: X.0ku9
            public Function0<Unit> LIZ;
            public volatile C1341550kuE LIZIZ;

            @Override // X.InterfaceC1340780ksz
            public final void onBind() {
            }

            @Override // X.InterfaceC1340780ksz
            public final void onUnBind() {
            }

            @Override // X.InterfaceC1340780ksz
            public final Context context() {
                Context context;
                C1341530kuC.LIZ(this.LIZJ.f, "CollectViewModel", "proxy#context");
                WeakReference<Context> weakReference = this.LIZJ.c;
                if (weakReference == null || (context = weakReference.get()) == null) {
                    return AppContextManager.INSTANCE.getApplicationContext();
                }
                return context;
            }

            @Override // X.InterfaceC1340780ksz
            public final void performClick() {
                C1341530kuC.LIZ(this.LIZJ.f, "CollectViewModel", "proxy#performClick");
                Function0<Unit> function0 = this.LIZ;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            {
                C1341550kuE c1341550kuE = C1341550kuE.LJ;
                this.LIZIZ = C1341550kuE.LJ;
            }

            public final void LIZ(C1341550kuE c1341550kuE) {
                this.LIZIZ = c1341550kuE;
                if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                    this.LIZJ.d.setValue(c1341550kuE);
                } else {
                    this.LIZJ.d.postValue(c1341550kuE);
                }
            }

            @Override // X.InterfaceC1340780ksz
            public final void setClickListener(Function0<Unit> listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                C1341530kuC.LIZ(this.LIZJ.f, "CollectViewModel", "proxy#setClickListener");
                this.LIZ = listener;
            }

            @Override // X.InterfaceC1340780ksz
            public final void setAccessibilityMsg(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                C1341530kuC c1341530kuC = this.LIZJ.f;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("proxy#setAccessibilityMsg=");
                sb.append(msg);
                C1341530kuC.LIZ(c1341530kuC, "CollectViewModel", StringBuilderCache.release(sb));
                LIZ(C1341550kuE.LIZ(this.LIZIZ, false, false, null, msg, 7));
            }

            @Override // X.InterfaceC1340780ksz
            public final void setText(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                C1341530kuC c1341530kuC = this.LIZJ.f;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("proxy#setText=");
                sb.append(text);
                C1341530kuC.LIZ(c1341530kuC, "CollectViewModel", StringBuilderCache.release(sb));
                LIZ(C1341550kuE.LIZ(this.LIZIZ, false, false, text, null, 11));
            }

            @Override // X.InterfaceC1340780ksz
            public final void setToCollect(boolean z) {
                C1341530kuC c1341530kuC = this.LIZJ.f;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("proxy#setToCollect, ");
                sb.append(z);
                C1341530kuC.LIZ(c1341530kuC, "CollectViewModel", StringBuilderCache.release(sb));
                LIZ(C1341550kuE.LIZ(this.LIZIZ, true, z, null, null, 12));
            }

            @Override // X.InterfaceC1340780ksz
            public final void setToUnCollect(boolean z) {
                C1341530kuC c1341530kuC = this.LIZJ.f;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("proxy#setToUnCollect, ");
                sb.append(z);
                C1341530kuC.LIZ(c1341530kuC, "CollectViewModel", StringBuilderCache.release(sb));
                LIZ(C1341550kuE.LIZ(this.LIZIZ, false, z, null, null, 12));
            }
        };
    }
}
