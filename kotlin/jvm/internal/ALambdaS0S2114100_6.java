package kotlin.jvm.internal;

import X.C0CB7;
import X.C0CKT;
import X.C12M5;
import X.C1428350nAE;
import X.C1621630sBy;
import X.C306710BtS;
import X.C308920Bx1;
import X.C308930Bx2;
import X.C308980Bx7;
import X.C309230BxW;
import X.C309420Bxp;
import android.content.res.Resources;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.revenue.battle.GuestBattleWidget;
import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfoResponse;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class ALambdaS0S2114100_6 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public int i5;
    public int i6;
    public int i7;
    public long j8;
    public Object l2;
    public String s0;
    public String s1;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2114100_6 aLambdaS0S2114100_6, Object obj) throws JSONException, Resources.NotFoundException {
        Throwable e = (Throwable) obj;
        GuestBattleWidget guestBattleWidget = (GuestBattleWidget) aLambdaS0S2114100_6.l2;
        guestBattleWidget.q = false;
        ExceptionUtils.handleException(guestBattleWidget.context, e, C1621630sBy.LJJIII(R.string.__res_0x7f1199cc));
        C309420Bxp c309420Bxp = C309420Bxp.LIZ;
        Intrinsics.checkNotNull(e);
        String currentState = ((GuestBattleWidget) aLambdaS0S2114100_6.l2).vh().LIZIZ;
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openBattle failed ");
        sb.append(e);
        ALogger.e("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        C309420Bxp.LJIJ(e, jSONObject);
        jSONObject.put("current_state", currentState);
        c309420Bxp.LJIJJ("start_battle_failed", jSONObject);
        C0CB7.LJLJJL("start_battle_failed", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#GuestBattleDebug# [tryStartGuestBattle] exception duration: ");
        sb2.append(aLambdaS0S2114100_6.i4);
        sb2.append(", loserNum: ");
        sb2.append(aLambdaS0S2114100_6.i5);
        ALogger.d("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb2));
        if (C1428350nAE.LIZ(e) == 4004252) {
            C306710BtS.LIZIZ(aLambdaS0S2114100_6.i4, aLambdaS0S2114100_6.i6, aLambdaS0S2114100_6.s0, aLambdaS0S2114100_6.i7, "fail_peakhour", aLambdaS0S2114100_6.s1, aLambdaS0S2114100_6.z3);
        } else {
            C306710BtS.LIZIZ(aLambdaS0S2114100_6.i4, aLambdaS0S2114100_6.i6, aLambdaS0S2114100_6.s0, aLambdaS0S2114100_6.i7, "fail_others", aLambdaS0S2114100_6.s1, aLambdaS0S2114100_6.z3);
        }
        if (!C308980Bx7.LIZ.getValue().booleanValue()) {
            LiveTracingMonitor.EventModule eventModule = C308930Bx2.LIZ;
            long j = aLambdaS0S2114100_6.j8;
            C308930Bx2.LIZLLL.LIZ();
            C308930Bx2.LIZIZ = false;
            JSONObject jSONObject2 = new JSONObject();
            C0CKT.LIZ.LJJ(LinkMonitorData.CreateGuestBattleRequest, C308930Bx2.LIZ, System.currentTimeMillis() - j, e, jSONObject2, false);
            String str = String.format("createGuestBattleApiFailed, extra: %s", Arrays.copyOf(new Object[]{jSONObject2}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            ALogger.d("GuestBattleFullLinkMonitor", str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2114100_6 aLambdaS0S2114100_6, Object obj) throws JSONException {
        IGuestBattleInfo iGuestBattleInfo;
        List<? extends IGuestBattleInfo.IBattleResult> arrayList;
        IGuestBattleInfoResponse iGuestBattleInfoResponse;
        IGuestBattleInfo battleInfo;
        C12M5 c12m5 = (C12M5) obj;
        ((GuestBattleWidget) aLambdaS0S2114100_6.l2).q = false;
        FlexModel flexOriginInstance = null;
        if (c12m5 != null && (iGuestBattleInfoResponse = (IGuestBattleInfoResponse) c12m5.LIZJ) != null && (battleInfo = iGuestBattleInfoResponse.getBattleInfo()) != null) {
            flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(battleInfo);
        }
        if ((flexOriginInstance instanceof IGuestBattleInfo) && (iGuestBattleInfo = (IGuestBattleInfo) flexOriginInstance) != null) {
            ((GuestBattleWidget) aLambdaS0S2114100_6.l2).Eh(GsonProtectorUtils.toJsonTree(new Gson(), c12m5.LIZJ).getAsJsonObject(), "playmode_api_start");
            if (!C308980Bx7.LIZ.getValue().booleanValue()) {
                LiveTracingMonitor.EventModule eventModule = C308930Bx2.LIZ;
                long j = aLambdaS0S2114100_6.j8;
                String logId = c12m5.logId;
                Intrinsics.checkNotNullParameter(logId, "logId");
                JSONObject jSONObject = new JSONObject();
                C308930Bx2.LIZJ(iGuestBattleInfo, jSONObject);
                C0CKT.LJJIFFI(LinkMonitorData.CreateGuestBattleRequest, C308930Bx2.LIZ, System.currentTimeMillis() - j, logId, jSONObject, 96);
                ALogger.d("GuestBattleFullLinkMonitor", "createGuestBattleApiSuccess");
                C308920Bx1 c308920Bx1 = C308930Bx2.LIZLLL;
                c308920Bx1.LIZJ = System.currentTimeMillis() - c308920Bx1.LIZ;
                c308920Bx1.LJIIL.onNext(Unit.INSTANCE);
                String str = String.format("createGuestBattleApiSuccess, extra: %s", Arrays.copyOf(new Object[]{jSONObject}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                ALogger.d("GuestBattleFullLinkMonitor", str);
            }
            List<IGuestBattleInfo.IBattleResult> rawResults = iGuestBattleInfo.getRawResults();
            if (rawResults == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) rawResults)) == null) {
                arrayList = new ArrayList<>();
            }
            iGuestBattleInfo.setResults(arrayList);
            iGuestBattleInfo.setSourceFrom("create_api");
            ((GuestBattleWidget) aLambdaS0S2114100_6.l2).n.LIZIZ(new C309230BxW(iGuestBattleInfo));
            C309420Bxp c309420Bxp = C309420Bxp.LIZ;
            String currentState = ((GuestBattleWidget) aLambdaS0S2114100_6.l2).vh().LIZIZ;
            Intrinsics.checkNotNullParameter(currentState, "currentState");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("battle_info", iGuestBattleInfo);
            jSONObject2.put("current_state", currentState);
            c309420Bxp.LJIJJ("start_battle_success", jSONObject2);
            C0CB7.LJLJJL("start_battle_success", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2))));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#GuestBattleDebug# [tryStartGuestBattle] response duration: ");
            sb.append(aLambdaS0S2114100_6.i4);
            sb.append(", loserNum: ");
            sb.append(aLambdaS0S2114100_6.i5);
            sb.append(". battleInfo: ");
            sb.append(iGuestBattleInfo);
            ALogger.d("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb));
            C306710BtS.LIZIZ(aLambdaS0S2114100_6.i4, aLambdaS0S2114100_6.i6, aLambdaS0S2114100_6.s0, aLambdaS0S2114100_6.i7, "success", aLambdaS0S2114100_6.s1, aLambdaS0S2114100_6.z3);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2114100_6(GuestBattleWidget guestBattleWidget, long j, int i, int i2, String str, boolean z, int i3, int i4, String str2, int i5) {
        super(1);
        this.$t = i5;
        this.l2 = guestBattleWidget;
        this.j8 = j;
        this.i4 = i;
        this.i5 = i2;
        this.s0 = str;
        this.z3 = z;
        this.i6 = i3;
        this.i7 = i4;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2114100_6(GuestBattleWidget guestBattleWidget, int i, int i2, String str, boolean z, int i3, int i4, String str2, long j, int i5) {
        super(1);
        this.$t = i5;
        this.l2 = guestBattleWidget;
        this.i4 = i;
        this.i5 = i2;
        this.s0 = str;
        this.z3 = z;
        this.i6 = i3;
        this.i7 = i4;
        this.s1 = str2;
        this.j8 = j;
    }
}
