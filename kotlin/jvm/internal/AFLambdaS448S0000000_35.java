package kotlin.jvm.internal;

import X.C1759120vlj;
import X.C1771900w6L;
import X.C1772060w6b;
import X.C1772360w75;
import X.C1791470wbu;
import X.C19676311rq;
import X.C2401421Isr;
import X.C940680aTf;
import X.C942780aX3;
import X.InterfaceC1791490wbw;
import X.InterfaceC940690aTg;
import android.widget.CompoundButton;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.mannor.ability.feedback.IFeedbackApi;
import com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$initMannor$6$createRetrofit$1;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class AFLambdaS448S0000000_35 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(9);
    public final int $t;

    public static AFLambdaS448S0000000_35 get$arr$(int i) {
        AFLambdaS448S0000000_35 aFLambdaS448S0000000_35 = (AFLambdaS448S0000000_35) arr$.get(i);
        if (aFLambdaS448S0000000_35 != null) {
            return aFLambdaS448S0000000_35;
        }
        arr$.compareAndSet(i, null, new AFLambdaS448S0000000_35(i));
        return (AFLambdaS448S0000000_35) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS448S0000000_35(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS448S0000000_35 aFLambdaS448S0000000_35, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((Unit) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((Unit) obj2, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS448S0000000_35 aFLambdaS448S0000000_35, Object obj, Object obj2) throws IOException {
        IOException exception = (IOException) obj2;
        Intrinsics.checkNotNullParameter((File) obj, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(exception, "exception");
        throw exception;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS448S0000000_35 aFLambdaS448S0000000_35, Object obj, Object obj2) {
        C1759120vlj state = (C1759120vlj) obj;
        C19676311rq c19676311rq = (C19676311rq) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        if (c19676311rq != null) {
            return C19676311rq.LIZJ(c19676311rq, Intrinsics.areEqual(state.LIZ, Boolean.TRUE), 0.0f, 191);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS448S0000000_35 aFLambdaS448S0000000_35, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        return (String) param.data;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS448S0000000_35 aFLambdaS448S0000000_35, Object obj, Object obj2) {
        Throwable throwable = (Throwable) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request resource failed, errorMsg is ");
        sb.append(throwable.getMessage());
        C2401421Isr.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.AFLambdaS448S0000000_35 r2, java.lang.Object r3, java.lang.Object r4) {
        /*
            X.1Cm7 r3 = (X.C2244361Cm7) r3
            X.1Cm7 r4 = (X.C2244361Cm7) r4
            boolean r0 = r3.LJFF
            if (r0 == 0) goto L12
            boolean r0 = r4.LJFF
            if (r0 != 0) goto L18
            r0 = -1
        Ld:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L12:
            boolean r0 = r4.LJFF
            if (r0 == 0) goto L18
            r0 = 1
            goto Ld
        L18:
            java.util.Locale r0 = java.util.Locale.CHINESE
            java.text.Collator r2 = java.text.Collator.getInstance(r0)
            java.lang.String r1 = r3.LIZLLL
            java.lang.String r0 = r4.LIZLLL
            int r0 = r2.compare(r1, r0)
            if (r0 != 0) goto Ld
            java.util.Locale r0 = java.util.Locale.CHINESE
            java.text.Collator r2 = java.text.Collator.getInstance(r0)
            java.lang.String r1 = r3.LIZ
            java.lang.String r0 = r4.LIZ
            int r0 = r2.compare(r1, r0)
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS448S0000000_35.invoke$6(kotlin.jvm.internal.AFLambdaS448S0000000_35, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS448S0000000_35 aFLambdaS448S0000000_35, Object obj, Object obj2) {
        String str;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter((CompoundButton) obj, "<unused var>");
        C1772360w75.LIZ.storeBoolean("save_local_with_frame", zBooleanValue);
        C1772060w6b.LIZ.getClass();
        C942780aX3 c942780aX3 = new C942780aX3();
        String str2 = "on";
        if (!zBooleanValue) {
            str = "on";
        } else {
            str = "off";
        }
        C940680aTf c940680aTf = InterfaceC940690aTg.LIZ;
        c942780aX3.LJ("from_status", str, c940680aTf);
        if (!zBooleanValue) {
            str2 = "off";
        }
        c942780aX3.LJ("to_status", str2, c940680aTf);
        C1771900w6L.LIZ("click_moment_save_frame", c942780aX3.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS448S0000000_35 aFLambdaS448S0000000_35, Object obj, Object obj2) {
        IFeedbackApi iFeedbackApi;
        JsonObject jsonObject;
        JSONObject feedbackDislikeReportParams = (JSONObject) obj;
        final Function1 result = (Function1) obj2;
        Intrinsics.checkNotNullParameter(feedbackDislikeReportParams, "feedbackDislikeReportParams");
        Intrinsics.checkNotNullParameter(result, "result");
        InterfaceC1791490wbw interfaceC1791490wbwLIZ = C1791470wbu.LIZ();
        if (interfaceC1791490wbwLIZ != null && (iFeedbackApi = (IFeedbackApi) ((BdpMannorAdServiceImpl$initMannor$6$createRetrofit$1) interfaceC1791490wbwLIZ).LIZ(IFeedbackApi.class)) != null) {
            JsonElement jsonElement = GsonProtectorUtils.parse(new JsonParser(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(feedbackDislikeReportParams));
            if (jsonElement instanceof JsonObject) {
                jsonObject = (JsonObject) jsonElement;
            } else {
                jsonObject = null;
            }
            Call<String> callDoPostJson = iFeedbackApi.doPostJson("/api/ad/v1/dislike/", jsonObject, null, null, true);
            if (callDoPostJson != null) {
                callDoPostJson.enqueue(new Callback<String>() { // from class: X.02SN
                    @Override // com.bytedance.retrofit2.Callback
                    public final void onFailure(Call<String> call, Throwable t2) {
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(t2, "t");
                        result.invoke(Boolean.FALSE);
                    }

                    @Override // com.bytedance.retrofit2.Callback
                    public final void onResponse(Call<String> call, SsResponse<String> response) {
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(response, "response");
                        result.invoke(Boolean.TRUE);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS448S0000000_35 aFLambdaS448S0000000_35, Object obj, Object obj2) {
        IFeedbackApi iFeedbackApi;
        JsonObject jsonObject;
        JSONObject feedbackInfoParams = (JSONObject) obj;
        final Function1 result = (Function1) obj2;
        Intrinsics.checkNotNullParameter(feedbackInfoParams, "feedbackInfoParams");
        Intrinsics.checkNotNullParameter(result, "result");
        InterfaceC1791490wbw interfaceC1791490wbwLIZ = C1791470wbu.LIZ();
        if (interfaceC1791490wbwLIZ != null && (iFeedbackApi = (IFeedbackApi) ((BdpMannorAdServiceImpl$initMannor$6$createRetrofit$1) interfaceC1791490wbwLIZ).LIZ(IFeedbackApi.class)) != null) {
            JsonElement jsonElement = GsonProtectorUtils.parse(new JsonParser(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(feedbackInfoParams));
            if (jsonElement instanceof JsonObject) {
                jsonObject = (JsonObject) jsonElement;
            } else {
                jsonObject = null;
            }
            Call<String> callDoPostJson = iFeedbackApi.doPostJson("/api/ad/v1/report/feedback/", jsonObject, null, null, true);
            if (callDoPostJson != null) {
                callDoPostJson.enqueue(new Callback<String>() { // from class: X.02SO
                    @Override // com.bytedance.retrofit2.Callback
                    public final void onFailure(Call<String> call, Throwable t2) {
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(t2, "t");
                        result.invoke(Boolean.FALSE);
                    }

                    @Override // com.bytedance.retrofit2.Callback
                    public final void onResponse(Call<String> call, SsResponse<String> response) {
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(response, "response");
                        result.invoke(Boolean.TRUE);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }
}
