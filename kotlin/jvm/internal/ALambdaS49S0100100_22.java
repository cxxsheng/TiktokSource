package kotlin.jvm.internal;

import X.C0ZPF;
import X.C1621630sBy;
import X.C21223317um;
import X.C931050aE8;
import X.InterfaceC913090ZlA;
import android.widget.TextView;
import com.bytedance.android.live.impl.strategy.Strategy;
import com.bytedance.android.live.impl.strategy.StrategySource;
import com.bytedance.android.live.profit.scoreboard.ScoreboardExternalServiceFacade;
import com.bytedance.android.livesdk.floatview.VideoFloatWindowView;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.livesdk.profile.viewmodel.VSProgramViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.feed.widget.backCard.LivePreviewRoomBackCardWidget;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ALambdaS49S0100100_22 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS49S0100100_22 aLambdaS49S0100100_22, Object obj) {
        C931050aE8 c931050aE8 = ((VSProgramViewModel) aLambdaS49S0100100_22.l0).h;
        if (c931050aE8 != null) {
            c931050aE8.LJFF = System.currentTimeMillis() - aLambdaS49S0100100_22.j1;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS49S0100100_22 aLambdaS49S0100100_22, Object obj) {
        C0ZPF c0zpf = (C0ZPF) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("banner state changed: ");
        sb.append(c0zpf);
        C21223317um.LIZLLL("ScoreboardServiceFacade", StringBuilderCache.release(sb));
        ((ScoreboardExternalServiceFacade) aLambdaS49S0100100_22.l0).d.onNext(TuplesKt.to(Long.valueOf(aLambdaS49S0100100_22.j1), c0zpf));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS49S0100100_22 aLambdaS49S0100100_22, Object obj) throws JSONException {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((ComponentTraceHelper.CommonProcess) aLambdaS49S0100100_22.l0).getProcess());
        sb.append("_duration");
        it.put(StringBuilderCache.release(sb), System.currentTimeMillis() - aLambdaS49S0100100_22.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS49S0100100_22 aLambdaS49S0100100_22, Object obj) {
        Throwable obj2 = (Throwable) obj;
        Intrinsics.checkNotNullParameter(obj2, "obj");
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = StrategySource.LIZ;
        StrategySource.LIZJ = System.currentTimeMillis() - aLambdaS49S0100100_22.j1;
        String strValueOf = String.valueOf(obj2.getMessage());
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        StrategySource.LIZIZ = strValueOf;
        Strategy strategyLIZ = StrategySource.LIZ();
        if (strategyLIZ != null) {
            Function1 function1 = (Function1) aLambdaS49S0100100_22.l0;
            StrategySource.LIZLLL = System.currentTimeMillis() - jCurrentTimeMillis;
            function1.invoke(strategyLIZ);
        } else {
            Function1 function12 = (Function1) aLambdaS49S0100100_22.l0;
            String strLJII = SharedPrefHelper.LIZIZ(C1621630sBy.LJI()).LJII("ttlivesdk_strategy_data", "");
            StrategySource.LIZ = 1006;
            if (strLJII != null && strLJII.length() != 0) {
                Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), strLJII, (Class<Object>) Strategy.class);
                StrategySource.LIZLLL = System.currentTimeMillis() - jCurrentTimeMillis;
                Intrinsics.checkNotNull(objFromJson);
                function12.invoke(objFromJson);
            } else {
                StrategySource.LIZ = 1007;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS49S0100100_22 aLambdaS49S0100100_22, Object obj) {
        InterfaceC913090ZlA interfaceC913090ZlA;
        Long l = (Long) obj;
        TextView textView = (TextView) ((VideoFloatWindowView) aLambdaS49S0100100_22.l0).LJ(R.id.i_m_res_0x7f0a3f96);
        long j = aLambdaS49S0100100_22.j1;
        Intrinsics.checkNotNull(l);
        textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11971f, Long.valueOf((j - l.longValue()) - 1)));
        if ((aLambdaS49S0100100_22.j1 - l.longValue()) - 1 == 0 && (interfaceC913090ZlA = ((VideoFloatWindowView) aLambdaS49S0100100_22.l0).b) != null) {
            interfaceC913090ZlA.LIZJ();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS49S0100100_22 r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS49S0100100_22.invoke$6(kotlin.jvm.internal.ALambdaS49S0100100_22, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS49S0100100_22 r9, java.lang.Object r10) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS49S0100100_22.invoke$0(kotlin.jvm.internal.ALambdaS49S0100100_22, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS49S0100100_22) (LINE:50462723) kotlin.jvm.internal.ALambdaS49S0100100_22.j1 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS49S0100100_22) (LINE:50462725) kotlin.jvm.internal.ALambdaS49S0100100_22.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS49S0100100_22, kotlin.jvm.internal.Lambda] */
    public ALambdaS49S0100100_22(long j, long j2, Function1<? super Strategy, Unit> function1) {
        long j3;
        Object obj;
        lambda.$t = function1;
        lambda.j1 = j3;
        lambda.l0 = obj;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS49S0100100_22(ScoreboardExternalServiceFacade scoreboardExternalServiceFacade, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = scoreboardExternalServiceFacade;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS49S0100100_22(ComponentTraceHelper.CommonProcess commonProcess, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = commonProcess;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS49S0100100_22(LivePreviewRoomBackCardWidget livePreviewRoomBackCardWidget, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = livePreviewRoomBackCardWidget;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS49S0100100_22(VideoFloatWindowView videoFloatWindowView, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = videoFloatWindowView;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS49S0100100_22(VSProgramViewModel vSProgramViewModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = vSProgramViewModel;
        this.j1 = j;
    }
}
