package com.bytedance.gamecp.cloudgame_impl.helper;

import X.AbstractC197420125v;
import X.AnonymousClass1208;
import X.AnonymousClass1258;
import X.C12CK;
import X.C1904840zYl;
import Y.AConsumerS126S0100000_39;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.api.LiveCloudGameApi;
import com.bytedance.gamecp.cloudgame_impl.api.SubscriptionReportSource;
import com.bytedance.gamecp.cloudgame_impl.jsb.ControlPanelAction;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.AFLambdaS423S0000000_10;
import kotlin.jvm.internal.ALambdaS3S2301000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class CloudGameSubscriptionHelper extends AbstractC197420125v {
    public final /* synthetic */ C1904840zYl c;
    public String d;
    public String e;
    public final String f;
    public Disposable g;

    @Override // X.AbstractC197420125v
    public final void LJIIIZ() {
        LJIILL();
    }

    @Override // X.AbstractC197420125v
    public final void LJFF() {
        this.c.LIZIZ();
        LJIILL();
    }

    public final void LJIILL() {
        String str = this.e;
        if (str != null) {
            HostProxy.getHostService().getHostCommonSubscribeService().LJJLIL(str, new ALambdaS923S0100000_39(this, 405), AFLambdaS423S0000000_10.get$arr$(2));
        }
    }

    public final int LJIIJ() {
        Object objCreateFailure;
        Object obj;
        int iDoubleValue;
        Double d;
        Map<String, Object> map;
        Object obj2 = null;
        try {
            CloudGameStartParam cloudGameStartParam = this.a.LJJJJ;
            if (cloudGameStartParam != null && (map = cloudGameStartParam.LJIIIIZZ) != null) {
                obj = map.get("subscription_scene_type");
            } else {
                obj = null;
            }
            if (!(obj instanceof Double) || (d = (Double) obj) == null) {
                iDoubleValue = 0;
            } else {
                iDoubleValue = (int) d.doubleValue();
            }
            objCreateFailure = Integer.valueOf(iDoubleValue);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.h.clo9", "gsub4scety", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj2 = objCreateFailure;
        }
        Integer num = (Integer) obj2;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // X.AbstractC197420125v
    public final void LIZIZ(boolean z) {
        String str;
        CloudGameStartParam cloudGameStartParam = this.a.LJJJJ;
        if (cloudGameStartParam != null) {
            str = cloudGameStartParam.LJ;
        } else {
            str = null;
        }
        this.d = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudGameSubscriptionHelper(AnonymousClass1258 middleWire) {
        super(middleWire);
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
        this.c = new C1904840zYl();
        this.f = "";
    }

    public static void LJIIL(int i, boolean z) {
        Object objCreateFailure;
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("buttonType", ControlPanelAction.SWITCH_SUBSCRIBE_SCENE.getKey());
            jSONObject.put("isSelected", z);
            jSONObject.put("sceneType", i);
            jSONArray.put(jSONObject);
            objCreateFailure = jSONArray.toString();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.h.clo9", "senupansta1jse", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "";
        }
        Intrinsics.checkNotNullExpressionValue(objCreateFailure, "getOrDefault(...)");
        try {
            IBrowserService browserService = HostProxy.getHostService().getBrowserService();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("data", objCreateFailure);
            browserService.sendEventToAllJsBridges("xplayUpdatePanelButtonState", jSONObject2);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.g.cl.h.clo9", "senupansta1jse", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final void LJIIJJI(int i, int i2, int i3) {
        LiveCloudGameApi liveCloudGameApi = (LiveCloudGameApi) C12CK.LIZ().LIZIZ(LiveCloudGameApi.class);
        String str = this.d;
        if (str == null) {
            str = "";
        }
        Disposable disposableSubscribe = liveCloudGameApi.subscriptionReport(i, str, i2, i3).subscribe(new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(168), 107), new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(169), 107));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.c.LIZ(disposableSubscribe);
    }

    public final void LJIILIIL(int i, SubscriptionReportSource source, String popId, String str, Function0<Unit> onNextEvent) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(popId, "popId");
        Intrinsics.checkNotNullParameter(onNextEvent, "onNextEvent");
        LJIILL();
        Disposable disposable = this.g;
        if (disposable != null) {
            C1904840zYl c1904840zYl = this.c;
            c1904840zYl.getClass();
            c1904840zYl.LIZ.remove(disposable);
        }
        Disposable disposableLIZJ = AnonymousClass1208.LIZJ(AnonymousClass1208.LIZIZ(HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("mainArch.commonSubscribeNotification")), new ALambdaS3S2301000_39(this, (CloudGameSubscriptionHelper) popId, (String) i, (int) source, (SubscriptionReportSource) str, (String) onNextEvent, (Function0<Unit>) 1));
        Intrinsics.checkNotNull(disposableLIZJ);
        Intrinsics.checkNotNullParameter(disposableLIZJ, "<this>");
        this.c.LIZ(disposableLIZJ);
        this.g = disposableLIZJ;
        HostProxy.getHostService().getHostCommonSubscribeService().LJIILJJIL(popId, "cloud_game_container");
    }
}
