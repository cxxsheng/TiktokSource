package kotlin.jvm.internal;

import X.C0IZ9;
import X.C2216601BiR;
import X.C473260IaP;
import X.InterfaceC2213031Bcg;
import Y.AActionS605S0100000_47;
import com.GlobalProxyLancet;
import com.byted.cast.common.sink.CastInfo;
import com.bytedance.android.live.broadcast.liveprocast.ByteCastSinkWrapper;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.innerability.HandlePageEventListenerApiHandler;
import com.dragon.reader.lib.datalevel.model.OriginalContentResult;
import com.dragon.reader.lib.datalevel.model.Result;
import com.dragon.reader.lib.model.LayoutType;
import com.dragon.reader.parser.normal.delegate.DrawLineInvokeProxy;
import io.reactivex.Single;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class ALambdaS48S2200000_47 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS48S2200000_47 aLambdaS48S2200000_47) {
        return ((DrawLineInvokeProxy) aLambdaS48S2200000_47.l3).getTarget().getKeywordAdLine(aLambdaS48S2200000_47.s0, aLambdaS48S2200000_47.s1, (Map) aLambdaS48S2200000_47.l2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS48S2200000_47 aLambdaS48S2200000_47) {
        int i;
        ByteCastSinkWrapper byteCastSinkWrapper = (ByteCastSinkWrapper) aLambdaS48S2200000_47.l3;
        CopyOnWriteArraySet<InterfaceC2213031Bcg> copyOnWriteArraySet = byteCastSinkWrapper.LJI.get(byteCastSinkWrapper.LIZIZ);
        if (copyOnWriteArraySet != null) {
            String str = aLambdaS48S2200000_47.s0;
            String str2 = aLambdaS48S2200000_47.s1;
            CastInfo castInfo = (CastInfo) aLambdaS48S2200000_47.l2;
            Iterator<InterfaceC2213031Bcg> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                InterfaceC2213031Bcg next = it.next();
                CastInfo.StopInfo stopInfo = castInfo.stopInfo;
                if (stopInfo != null) {
                    i = stopInfo.stopReason;
                } else {
                    i = 0;
                }
                next.LIZIZ(i, str, str2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS48S2200000_47 aLambdaS48S2200000_47) {
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_handle_page_event", ((HandlePageEventListenerApiHandler) aLambdaS48S2200000_47.l3).getContext(), null, null);
        c473260IaPLIZ.LIZ.kv("event_name", aLambdaS48S2200000_47.s0);
        c473260IaPLIZ.LIZ.kv("data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aLambdaS48S2200000_47.l2));
        c473260IaPLIZ.LIZ.kv("from", aLambdaS48S2200000_47.s1);
        c473260IaPLIZ.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS48S2200000_47 aLambdaS48S2200000_47) {
        final boolean z;
        final C2216601BiR c2216601BiR = (C2216601BiR) aLambdaS48S2200000_47.l3;
        final String str = aLambdaS48S2200000_47.s0;
        if (((LayoutType) aLambdaS48S2200000_47.l2) == LayoutType.RE_LOAD) {
            z = true;
        } else {
            z = false;
        }
        c2216601BiR.getClass();
        Single singleFromCallable = Single.fromCallable(new Callable() { // from class: X.1BiS
            @Override // java.util.concurrent.Callable
            public final Object call() throws Throwable {
                Result originalContentAsync = c2216601BiR.LIZIZ.getBookProviderProxy().getOriginalContentAsync(str, z);
                if ((originalContentAsync instanceof OriginalContentResult) && originalContentAsync != null) {
                    return originalContentAsync;
                }
                throw new IllegalStateException("getOriginalContentAsync return type");
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(singleFromCallable, "Single.fromCallable {\n  …c return type\")\n        }");
        Single singleCache = singleFromCallable.doFinally(new AActionS605S0100000_47(aLambdaS48S2200000_47, 3)).cache();
        Intrinsics.checkExpressionValueIsNotNull(singleCache, "loadChapterOriginalConte…\n                .cache()");
        return singleCache;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S2200000_47(DrawLineInvokeProxy drawLineInvokeProxy, String str, String str2, Map map, int i) {
        super(0);
        this.$t = i;
        this.l3 = drawLineInvokeProxy;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S2200000_47(ByteCastSinkWrapper byteCastSinkWrapper, String str, String str2, CastInfo castInfo, int i) {
        super(0);
        this.$t = i;
        this.l3 = byteCastSinkWrapper;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = castInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S2200000_47(HandlePageEventListenerApiHandler handlePageEventListenerApiHandler, String str, JSONObject jSONObject, String str2, int i) {
        super(0);
        this.$t = i;
        this.l3 = handlePageEventListenerApiHandler;
        this.s0 = str;
        this.l2 = jSONObject;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S2200000_47(C2216601BiR c2216601BiR, String str, LayoutType layoutType, String str2, int i) {
        super(0);
        this.$t = i;
        this.l3 = c2216601BiR;
        this.s0 = str;
        this.l2 = layoutType;
        this.s1 = str2;
    }
}
