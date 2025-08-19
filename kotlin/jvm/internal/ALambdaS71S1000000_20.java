package kotlin.jvm.internal;

import X.C0MRZ;
import X.C19552811Vb;
import X.C1BQX;
import X.C853210XSi;
import X.C856190Xba;
import X.InterfaceC852400XPf;
import android.util.Log;
import com.bytedance.android.gamecp.business.gamedetail.base.track.GameDetailTrackV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes14.dex */
public class ALambdaS71S1000000_20 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS71S1000000_20(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS71S1000000_20 aLambdaS71S1000000_20, Object obj) {
        Map processedMap = (Map) obj;
        Intrinsics.checkNotNullParameter(processedMap, "processedMap");
        GameDetailTrackV2.LJII(aLambdaS71S1000000_20.s0, processedMap, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS71S1000000_20 aLambdaS71S1000000_20, Object obj) {
        Map processedMap = (Map) obj;
        Intrinsics.checkNotNullParameter(processedMap, "processedMap");
        GameDetailTrackV2.LJII(aLambdaS71S1000000_20.s0, processedMap, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS71S1000000_20 aLambdaS71S1000000_20, Object obj) {
        InterfaceC852400XPf ability = (InterfaceC852400XPf) obj;
        Intrinsics.checkNotNullParameter(ability, "ability");
        ability.removePendantView(aLambdaS71S1000000_20.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS71S1000000_20 aLambdaS71S1000000_20, Object obj) {
        C856190Xba setState = (C856190Xba) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new C856190Xba(new C853210XSi(true, 0, aLambdaS71S1000000_20.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS71S1000000_20 aLambdaS71S1000000_20, Object obj) {
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("un parcelled failed. data:");
        sb.append(aLambdaS71S1000000_20.s0);
        c1bqx.LIZIZ("AssetInfoComponent", StringBuilderCache.release(sb), (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS71S1000000_20 aLambdaS71S1000000_20, Object obj) {
        Map processedMap = (Map) obj;
        Intrinsics.checkNotNullParameter(processedMap, "processedMap");
        C19552811Vb.LJI(aLambdaS71S1000000_20.s0, new String[]{"Room", "PageSourceLog"}, processedMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS71S1000000_20 aLambdaS71S1000000_20, Object obj) {
        EventMapBuilder emitBlockingWordsEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(emitBlockingWordsEvent, "$this$emitBlockingWordsEvent");
        emitBlockingWordsEvent.appendParam("key_content", aLambdaS71S1000000_20.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS71S1000000_20 aLambdaS71S1000000_20, Object obj) {
        EventMapBuilder emitBlockingWordsEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(emitBlockingWordsEvent, "$this$emitBlockingWordsEvent");
        emitBlockingWordsEvent.appendParam("key_content", aLambdaS71S1000000_20.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS71S1000000_20 aLambdaS71S1000000_20, Object obj) {
        EventMapBuilder emitBlockingWordsEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(emitBlockingWordsEvent, "$this$emitBlockingWordsEvent");
        emitBlockingWordsEvent.appendParam("key_content", aLambdaS71S1000000_20.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS71S1000000_20 aLambdaS71S1000000_20, Object obj) {
        EventMapBuilder emitBlockingWordsEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(emitBlockingWordsEvent, "$this$emitBlockingWordsEvent");
        emitBlockingWordsEvent.appendParam("key_content", aLambdaS71S1000000_20.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS71S1000000_20 aLambdaS71S1000000_20, Object obj) {
        Throwable t2 = (Throwable) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MaterialShareUtil.showShareDialog -> Share remote file '");
        sb.append(aLambdaS71S1000000_20.s0);
        sb.append("' failed: ");
        sb.append(Log.getStackTraceString(t2));
        CrashlyticsWrapper.log(6, "MaterialShareUtil", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS71S1000000_20 aLambdaS71S1000000_20, Object obj) {
        Throwable t2 = (Throwable) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MaterialShareUtil.showShareDialog -> Share local file '");
        sb.append(aLambdaS71S1000000_20.s0);
        sb.append("' failed: ");
        sb.append(Log.getStackTraceString(t2));
        CrashlyticsWrapper.log(6, "MaterialShareUtil", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS71S1000000_20 aLambdaS71S1000000_20, Object obj) {
        String sourceName = (String) obj;
        Intrinsics.checkNotNullParameter(sourceName, "sourceName");
        if (Intrinsics.areEqual(sourceName, aLambdaS71S1000000_20.s0)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(aLambdaS71S1000000_20.s0);
            sb.append(" download already");
            C0MRZ.LIZJ("FeedVideoRedPacketLynxPanelActivity", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }
}
