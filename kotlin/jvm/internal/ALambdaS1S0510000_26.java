package kotlin.jvm.internal;

import X.C1196980h93;
import X.C1IR8;
import X.InterfaceC1184650gpA;
import X.InterfaceC1215020hc9;
import X.InterfaceC535040Krr;
import bolts.Task;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.TopOneCardModule;
import com.ss.android.ugc.aweme.search.ai.commonbiz.sse.SseChunkStreamNetworkCore;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommandData;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public class ALambdaS1S0510000_26 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public boolean z5;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0510000_26 aLambdaS1S0510000_26, Object obj) {
        InterfaceC1215020hc9 interfaceC1215020hc9 = (InterfaceC1215020hc9) obj;
        if (interfaceC1215020hc9 != null) {
            interfaceC1215020hc9.LIZIZ(((Ref.IntRef) aLambdaS1S0510000_26.l3).element, ((Ref.BooleanRef) aLambdaS1S0510000_26.l1).element);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0510000_26 aLambdaS1S0510000_26, Object obj) {
        final Task t2 = (Task) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        final C1196980h93 c1196980h93 = (C1196980h93) aLambdaS1S0510000_26.l0;
        final Map map = (Map) aLambdaS1S0510000_26.l3;
        final boolean z = aLambdaS1S0510000_26.z5;
        final RequestType requestType = (RequestType) aLambdaS1S0510000_26.l2;
        final SseChunkStreamNetworkCore sseChunkStreamNetworkCore = (SseChunkStreamNetworkCore) aLambdaS1S0510000_26.l4;
        final Map map2 = (Map) aLambdaS1S0510000_26.l1;
        return new InterfaceC535040Krr<C1IR8>() { // from class: X.0h96
            @Override // X.InterfaceC535040Krr
            public final void onError(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                c1196980h93.LJFF(e);
            }

            @Override // X.InterfaceC535040Krr
            public void onEvent(String str, String str2, C1IR8 c1ir8) {
                AiStreamCommandData aiStreamCommandData;
                if (c1196980h93.LIZJ()) {
                    return;
                }
                Set<InterfaceC1184650gpA> set = map.get(Task.BACKGROUND_EXECUTOR);
                if (set != null) {
                    CachalotALog.LJ("SseChunkStreamCore", "BaseNetworkCore.doRequest.continueWith handlerInBackground.forEach");
                    RequestType requestType2 = requestType;
                    SseChunkStreamNetworkCore<C1IR8> sseChunkStreamNetworkCore2 = sseChunkStreamNetworkCore;
                    Task<?> task = t2;
                    Map<String, Object> map3 = map2;
                    for (InterfaceC1184650gpA interfaceC1184650gpA : set) {
                        ResponseType responseType = sseChunkStreamNetworkCore2.LIZIZ;
                        Object result = task.getResult();
                        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                        interfaceC1184650gpA.LIZIZ(requestType2, responseType, result, map3);
                    }
                }
                Set<InterfaceC1184650gpA> set2 = map.get(Task.UI_THREAD_EXECUTOR);
                if (set2 != null) {
                    CachalotALog.LJ("SseChunkStreamCore", "BaseNetworkCore.doRequest.continueWith handlerInUIThread.forEach");
                    RequestType requestType3 = requestType;
                    SseChunkStreamNetworkCore<C1IR8> sseChunkStreamNetworkCore3 = sseChunkStreamNetworkCore;
                    Task<?> task2 = t2;
                    Map<String, Object> map4 = map2;
                    for (InterfaceC1184650gpA interfaceC1184650gpA2 : set2) {
                        ResponseType responseType2 = sseChunkStreamNetworkCore3.LIZIZ;
                        Object result2 = task2.getResult();
                        Intrinsics.checkNotNullExpressionValue(result2, "getResult(...)");
                        interfaceC1184650gpA2.LIZIZ(requestType3, responseType2, result2, map4);
                    }
                }
                if (Intrinsics.areEqual(str2, "done")) {
                    c1196980h93.LJ(!z);
                } else if ((c1ir8 instanceof AiStreamCommandData) && (aiStreamCommandData = (AiStreamCommandData) c1ir8) != null) {
                    c1196980h93.onEvent(str, str2, aiStreamCommandData);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S0510000_26 aLambdaS1S0510000_26, Object obj) {
        final Task t2 = (Task) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        final Map map = (Map) aLambdaS1S0510000_26.l3;
        final C1196980h93 c1196980h93 = (C1196980h93) aLambdaS1S0510000_26.l0;
        final boolean z = aLambdaS1S0510000_26.z5;
        final RequestType requestType = (RequestType) aLambdaS1S0510000_26.l2;
        final SseChunkStreamNetworkCore sseChunkStreamNetworkCore = (SseChunkStreamNetworkCore) aLambdaS1S0510000_26.l4;
        final Map map2 = (Map) aLambdaS1S0510000_26.l1;
        return new InterfaceC535040Krr<T>() { // from class: X.0h98
            @Override // X.InterfaceC535040Krr
            public final void onError(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                c1196980h93.LJFF(e);
            }

            /* JADX WARN: Incorrect types in method signature: (Ljava/lang/String;Ljava/lang/String;TT;)V */
            @Override // X.InterfaceC535040Krr
            public void onEvent(String str, String str2, C1IR8 c1ir8) {
                AiStreamCommandData aiStreamCommandData;
                Set<InterfaceC1184650gpA> set = map.get(Task.BACKGROUND_EXECUTOR);
                if (set != null) {
                    RequestType requestType2 = requestType;
                    SseChunkStreamNetworkCore<T> sseChunkStreamNetworkCore2 = sseChunkStreamNetworkCore;
                    Task<?> task = t2;
                    Map<String, Object> map3 = map2;
                    for (InterfaceC1184650gpA interfaceC1184650gpA : set) {
                        ResponseType responseType = sseChunkStreamNetworkCore2.LIZIZ;
                        Object result = task.getResult();
                        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                        interfaceC1184650gpA.LIZIZ(requestType2, responseType, result, map3);
                    }
                }
                Set<InterfaceC1184650gpA> set2 = map.get(Task.UI_THREAD_EXECUTOR);
                if (set2 != null) {
                    RequestType requestType3 = requestType;
                    SseChunkStreamNetworkCore<T> sseChunkStreamNetworkCore3 = sseChunkStreamNetworkCore;
                    Task<?> task2 = t2;
                    Map<String, Object> map4 = map2;
                    for (InterfaceC1184650gpA interfaceC1184650gpA2 : set2) {
                        ResponseType responseType2 = sseChunkStreamNetworkCore3.LIZIZ;
                        Object result2 = task2.getResult();
                        Intrinsics.checkNotNullExpressionValue(result2, "getResult(...)");
                        interfaceC1184650gpA2.LIZIZ(requestType3, responseType2, result2, map4);
                    }
                }
                if (Intrinsics.areEqual(str2, "done")) {
                    c1196980h93.LJ(!z);
                } else if ((c1ir8 instanceof AiStreamCommandData) && (aiStreamCommandData = (AiStreamCommandData) c1ir8) != null) {
                    c1196980h93.onEvent(str, str2, aiStreamCommandData);
                }
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0510000_26(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, boolean z, TopOneCardModule topOneCardModule, Ref.IntRef intRef, Ref.IntRef intRef2, int i) {
        super(1);
        this.$t = i;
        this.l1 = booleanRef;
        this.l2 = booleanRef2;
        this.z5 = z;
        this.l4 = topOneCardModule;
        this.l0 = intRef;
        this.l3 = intRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S0510000_26(C1196980h93 c1196980h93, C1196980h93 c1196980h932, Map<Executor, ? extends Set<InterfaceC1184650gpA>> map, boolean z, RequestType requestType, SseChunkStreamNetworkCore<C1IR8> sseChunkStreamNetworkCore, Map<String, Object> map2) {
        super(1);
        this.$t = map2;
        this.l0 = c1196980h93;
        this.l3 = c1196980h932;
        this.z5 = map;
        this.l2 = z;
        this.l4 = requestType;
        this.l1 = sseChunkStreamNetworkCore;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S0510000_26(Map map, Map<Executor, ? extends Set<InterfaceC1184650gpA>> map2, C1196980h93 c1196980h93, boolean z, RequestType requestType, SseChunkStreamNetworkCore<T> sseChunkStreamNetworkCore, Map<String, Object> map3) {
        super(1);
        this.$t = map3;
        this.l3 = map;
        this.l0 = map2;
        this.z5 = c1196980h93;
        this.l2 = z;
        this.l4 = requestType;
        this.l1 = sseChunkStreamNetworkCore;
    }
}
