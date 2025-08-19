package kotlin.jvm.internal;

import X.C0AAB;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C17S0;
import X.C17UX;
import X.C20936016pX;
import X.C21071617Rf;
import X.C21071917Ri;
import X.C21072517Ro;
import X.C21078917Ua;
import X.C21079717Ui;
import X.C776930USy;
import X.InterfaceC20867216eR;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.profit.lottery.Lottery;
import com.bytedance.android.live.profit.lottery.LotteryRepository;
import com.bytedance.android.live.profit.lottery.LotteryState;
import com.bytedance.android.live.profit.lottery.LotteryTraceMonitor;
import com.bytedance.android.live.profit.lottery.ParticipateStatus;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.live.dynamicresource.client.ResourceClientContext;
import com.bytedance.live.dynamicresource.producer.AssetsResProducer;
import com.bytedance.live.dynamicresource.producer.GeckoResProducer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public class ALambdaS32S0600000_43 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS32S0600000_43 aLambdaS32S0600000_43, Object realEntrance) {
        Intrinsics.checkNotNullParameter(realEntrance, "realEntrance");
        AssetsResProducer assetsResProducer = (AssetsResProducer) aLambdaS32S0600000_43.l5;
        Object obj = aLambdaS32S0600000_43.l4;
        ResourceClientContext resourceClientContext = (ResourceClientContext) aLambdaS32S0600000_43.l0;
        ALambdaS516S0200000_43 aLambdaS516S0200000_43 = new ALambdaS516S0200000_43((Disposable) aLambdaS32S0600000_43.l1, (Disposable) aLambdaS32S0600000_43.l3, 87);
        ALambdaS474S0200000_1 aLambdaS474S0200000_1 = new ALambdaS474S0200000_1((Disposable) aLambdaS32S0600000_43.l1, (Disposable) aLambdaS32S0600000_43.l2, (Function1<? super Throwable, Unit>) 10);
        assetsResProducer.getClass();
        assetsResProducer.LIZ.LIZ(resourceClientContext.LJIIIZ.invoke(realEntrance, obj), resourceClientContext.LJII, aLambdaS516S0200000_43, aLambdaS474S0200000_1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS32S0600000_43 aLambdaS32S0600000_43, Object realEntrance) {
        Intrinsics.checkNotNullParameter(realEntrance, "realEntrance");
        GeckoResProducer geckoResProducer = (GeckoResProducer) aLambdaS32S0600000_43.l5;
        Object obj = aLambdaS32S0600000_43.l4;
        ResourceClientContext resourceClientContext = (ResourceClientContext) aLambdaS32S0600000_43.l0;
        ALambdaS516S0200000_43 aLambdaS516S0200000_43 = new ALambdaS516S0200000_43((Disposable) aLambdaS32S0600000_43.l1, (Disposable) aLambdaS32S0600000_43.l3, 88);
        ALambdaS474S0200000_1 aLambdaS474S0200000_1 = new ALambdaS474S0200000_1((Disposable) aLambdaS32S0600000_43.l1, (Disposable) aLambdaS32S0600000_43.l2, (Function1<? super Throwable, Unit>) 11);
        geckoResProducer.getClass();
        geckoResProducer.LIZ.LIZ(resourceClientContext.LIZ(resourceClientContext.LJIIIZ.invoke(realEntrance, obj)), resourceClientContext.LJII, new ALambdaS262S0300000_39(geckoResProducer, (GeckoResProducer<Object, Object, Object>) obj, aLambdaS516S0200000_43, (Function1<Object, Unit>) 23), aLambdaS474S0200000_1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS32S0600000_43 aLambdaS32S0600000_43, Object obj) throws JSONException {
        Long lValueOf;
        boolean z;
        LotteryState state;
        C21072517Ro c21072517RoLIZ;
        C21079717Ui c21079717Ui = (C21079717Ui) obj;
        LotteryTraceMonitor.EventName eventName = LotteryTraceMonitor.EventName.lottery_draw_compensate_request_success;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lotteryid = ");
        Lottery lottery = (Lottery) aLambdaS32S0600000_43.l3;
        if (lottery != null && (state = lottery.getState()) != null && (c21072517RoLIZ = C21071617Rf.LIZ(state)) != null) {
            lValueOf = Long.valueOf(c21072517RoLIZ.LIZ);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        LotteryTraceMonitor.LIZ(eventName, StringBuilderCache.release(sb));
        ((LotteryRepository) aLambdaS32S0600000_43.l5).k.LIZJ(c21079717Ui.LIZ);
        if (((Boolean) C21071917Ri.LJIILIIL.getValue(null, C21071917Ri.LIZ[12])).booleanValue()) {
            ALogger.i("LotteryRepository", "from checkCandidateState");
            C0AAB.LIZ(String.valueOf(((C21072517Ro) aLambdaS32S0600000_43.l1).LIZ), c21079717Ui.LIZIZ);
        }
        ParticipateStatus participateStatus = c21079717Ui.LIZ;
        ParticipateStatus participateStatus2 = ParticipateStatus.PARTICIPATEINSUCCESS;
        boolean z2 = false;
        if (participateStatus != participateStatus2 && participateStatus != ParticipateStatus.ISLUCKY) {
            z = false;
        } else {
            z = true;
        }
        ParticipateStatus participateStatus3 = ParticipateStatus.ISLUCKY;
        if (participateStatus == participateStatus3) {
            z2 = true;
        }
        boolean zLJFF = ((LotteryRepository) aLambdaS32S0600000_43.l5).LJFF();
        JsonObject jsonObject = new JsonObject();
        Object obj2 = (C776930USy) aLambdaS32S0600000_43.l0;
        Gson gson = new Gson();
        if (obj2 == null) {
            obj2 = "";
        }
        jsonObject.add("rawRes", GsonProtectorUtils.toJsonTree(gson, obj2));
        C17S0 c17s0 = new C17S0(jsonObject, z, z2, zLJFF);
        ((LotteryRepository) aLambdaS32S0600000_43.l5).LIZJ((Lottery) aLambdaS32S0600000_43.l3, c17s0);
        ((C21078917Ua) aLambdaS32S0600000_43.l2).LIZIZ(c17s0.toString());
        LotteryState lotteryState = (LotteryState) aLambdaS32S0600000_43.l4;
        if (lotteryState != null && C21071617Rf.LIZ(lotteryState) != null) {
            LotteryRepository lotteryRepository = (LotteryRepository) aLambdaS32S0600000_43.l5;
            C21072517Ro lotteryInfo = C21071617Rf.LIZ((LotteryState) aLambdaS32S0600000_43.l4);
            Intrinsics.checkNotNull(lotteryInfo);
            Intrinsics.checkNotNullParameter(lotteryRepository, "<this>");
            Intrinsics.checkNotNullParameter(lotteryInfo, "lotteryInfo");
            JSONObject jSONObject = new JSONObject();
            C17UX.LIZ(lotteryRepository, jSONObject);
            BaseMonitor.LJIILIIL(jSONObject, "lottery_id", lotteryInfo.LIZ);
            BaseMonitor.LJIILJJIL(jSONObject, "is_participate", String.valueOf(c17s0.LIZ));
            BaseMonitor.LJIILJJIL(jSONObject, "is_lucky", String.valueOf(c17s0.LIZIZ));
            C17UX.LJ("ttlive_lottery_participate_status_new", jSONObject);
        }
        ParticipateStatus participateStatus4 = c21079717Ui.LIZ;
        if (participateStatus4 == participateStatus2 || participateStatus4 == participateStatus3) {
            C21072517Ro c21072517Ro = (C21072517Ro) aLambdaS32S0600000_43.l1;
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZ("lottery_id", String.valueOf(c21072517Ro.LIZ));
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("lottery_check_candidate_state", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0600000_43(Lottery lottery, LotteryRepository lotteryRepository, C21072517Ro c21072517Ro, C21078917Ua c21078917Ua, LotteryState lotteryState, C776930USy c776930USy, int i) {
        super(1);
        this.$t = i;
        this.l3 = lottery;
        this.l5 = lotteryRepository;
        this.l1 = c21072517Ro;
        this.l2 = c21078917Ua;
        this.l4 = lotteryState;
        this.l0 = c776930USy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS32S0600000_43(AssetsResProducer assetsResProducer, AssetsResProducer<EntranceModel, LayoutConfig, RouterKey> assetsResProducer2, RouterKey routerkey, ResourceClientContext<EntranceModel, LayoutConfig, RouterKey> resourceClientContext, Disposable disposable, Function1<? super LayoutConfig, Unit> function1, Function1<? super Throwable, Unit> function12) {
        super(1);
        this.$t = function12;
        this.l5 = assetsResProducer;
        this.l4 = assetsResProducer2;
        this.l0 = routerkey;
        this.l1 = resourceClientContext;
        this.l3 = disposable;
        this.l2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS32S0600000_43(GeckoResProducer geckoResProducer, GeckoResProducer<EntranceModel, LayoutConfig, RouterKey> geckoResProducer2, RouterKey routerkey, ResourceClientContext<EntranceModel, LayoutConfig, RouterKey> resourceClientContext, Disposable disposable, Function1<? super LayoutConfig, Unit> function1, Function1<? super Throwable, Unit> function12) {
        super(1);
        this.$t = function12;
        this.l5 = geckoResProducer;
        this.l4 = geckoResProducer2;
        this.l0 = routerkey;
        this.l1 = resourceClientContext;
        this.l3 = disposable;
        this.l2 = function1;
    }
}
