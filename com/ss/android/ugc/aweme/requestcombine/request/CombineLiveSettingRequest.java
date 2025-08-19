package com.ss.android.ugc.aweme.requestcombine.request;

import X.AbstractC1294860jgv;
import X.C1294990jh8;
import X.C14O7;
import X.C14OE;
import X.C2319031FjG;
import X.C461700Hwr;
import X.C468020IGv;
import X.InterfaceC1294980jh7;
import Y.AContinuationS663S0100000_12;
import android.content.Context;
import bolts.Task;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.livesdk.preinit.LiveInitOptNewABProxy;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.settings.LiveSDKSettingResponse;
import com.ss.android.ugc.aweme.opt.live.LiveScenesInitManager;
import com.ss.android.ugc.aweme.requestcombine.model.BaseCombineMode;
import com.ss.android.ugc.aweme.requestcombine.model.LiveSettingCombineModel;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineDataModel;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineModel;
import com.ss.android.ugc.aweme.requestcombine.request.CombineLiveSettingRequest;
import com.ss.android.ugc.aweme.requesttask.idle.FetchLiveSettingRequest;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes21.dex */
public final class CombineLiveSettingRequest extends AbstractC1294860jgv {
    public BaseCombineMode LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1347));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 212));
    public WeakReference<Context> LIZLLL = new WeakReference<>(null);

    @Override // X.AbstractC1294860jgv
    public final String LIZIZ() {
        return "/webcast/setting/";
    }

    @Override // X.AbstractC1294860jgv
    public final BaseCombineMode LIZLLL() {
        return this.LIZIZ;
    }

    public final boolean LJII() {
        return ((Boolean) this.LIZ.getValue()).booleanValue();
    }

    @Override // X.AbstractC1294860jgv
    public final void LJ(Lego.RequestTransaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        FetchLiveSettingRequest fetchLiveSettingRequestLJLJLLL = LiveOuterService.LLLLLLIL().LJLJLLL();
        Intrinsics.checkNotNullExpressionValue(fetchLiveSettingRequestLJLJLLL, "provideFetchLiveSettingRequest(...)");
        transaction.addRequest((LegoRequest) fetchLiveSettingRequestLJLJLLL);
    }

    @Override // X.AbstractC1294860jgv
    public final SettingCombineModel LJI(SettingCombineModel settingModel) {
        Intrinsics.checkNotNullParameter(settingModel, "settingModel");
        if (!C461700Hwr.LIZJ()) {
            return settingModel;
        }
        LiveSettingCombineModel liveSetting = null;
        SettingCombineModel settingCombineModel = new SettingCombineModel(null);
        SettingCombineDataModel data = settingModel.getData();
        if (data != null) {
            liveSetting = data.getLiveSetting();
        }
        settingCombineModel.setData(new SettingCombineDataModel(null, null, null, null, null, null, null, null, null, null, null, liveSetting, null, null, null, null, null, null, null, null));
        settingCombineModel.setLogId(settingModel.getLogId());
        return settingCombineModel;
    }

    @Override // X.AbstractC1294860jgv
    public final Map<String, String> LIZJ(Context context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        LiveScenesInitManager.LIZIZ(14, null);
        C468020IGv.LIZ(context);
        this.LIZLLL = new WeakReference<>(context);
        HashMap map = new HashMap();
        map.put("live_settings_time", String.valueOf(((InterfaceC1294980jh7) this.LIZJ.getValue()).LIZIZ(context)));
        if (LiveInitOptNewABProxy.LIZ().LIZ()) {
            map.put("is_from_combine_", "true");
            LiveOuterService.LLLLLLIL().LJIJJ();
            C14OE c14oe = C14OE.a;
            c14oe.setAppContext(context);
            LiveOuterService.LLLLLLIL().LJIJJ();
            c14oe.putCommonParams(map);
            map.remove("is_from_combine_");
        } else if (LJII()) {
            LiveOuterService.LLLLLLIL().LLLLLIL().getClass();
            Live.preInitLiveInBoot("getLiveFeedFactory");
            Intrinsics.checkNotNullExpressionValue(C1294990jh8.LIZ, "inst(...)");
            C14OE c14oe2 = C14OE.a;
            c14oe2.setAppContext(context);
            LiveOuterService.LLLLLLIL().LLLLLIL().getClass();
            Live.preInitLiveInBoot("getLiveFeedFactory");
            c14oe2.putCommonParams(map);
        } else {
            LiveOuterService.LLLLLLIL().LJJIJ();
            C14OE c14oe3 = C14OE.a;
            c14oe3.setAppContext(context);
            LiveOuterService.LLLLLLIL().LJJIJ();
            c14oe3.putCommonParams(map);
        }
        Map<String, String> settingExtraParams = ((InterfaceC1294980jh7) this.LIZJ.getValue()).getSettingExtraParams();
        if (settingExtraParams == null) {
            settingExtraParams = new HashMap<>();
        }
        map.putAll(settingExtraParams);
        return map;
    }

    @Override // X.AbstractC1294860jgv
    public final boolean LJFF(SettingCombineModel settingCombineModel) {
        LiveSettingCombineModel liveSetting;
        long longValue;
        SettingCombineDataModel data;
        final LiveSDKSettingResponse liveSetting2 = null;
        if (settingCombineModel != null && (data = settingCombineModel.getData()) != null) {
            liveSetting = data.getLiveSetting();
            if (liveSetting != null) {
                liveSetting2 = liveSetting.getLiveSetting();
            }
        } else {
            liveSetting = null;
        }
        if (liveSetting2 == null || liveSetting2.status_code != 0) {
            return false;
        }
        if (!C461700Hwr.LIZJ()) {
            this.LIZIZ = liveSetting;
        }
        String logId = settingCombineModel.getLogId();
        if (logId == null) {
            logId = "";
        }
        liveSetting2.LJJLIIIJLJLI(logId);
        if (liveSetting.getHttpCode() == 200) {
            if (!liveSetting2.LJJLIIIJLLLLLLLZ()) {
                LiveSDKSettingResponse liveSDKSettingResponse = new LiveSDKSettingResponse();
                liveSDKSettingResponse.a = liveSetting2.a;
                if (LJII() && !LiveOuterService.LLLLLLIL().LLLLLIL().LIZ().LIZIZ(liveSDKSettingResponse)) {
                    return false;
                }
                if (!LJII()) {
                    C14O7 c14o7LLF = LiveOuterService.LLLLLLIL().LLF();
                    Context context = this.LIZLLL.get();
                    Intrinsics.checkNotNull(context);
                    JsonObject data2 = liveSetting2.a;
                    Intrinsics.checkNotNullExpressionValue(data2, "data");
                    if (!c14o7LLF.LJFF(context, data2)) {
                        return false;
                    }
                }
            }
            Runnable runnable = new Runnable() { // from class: X.0jh6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean zLIZIZ;
                    if (this.a.LJII()) {
                        zLIZIZ = LiveOuterService.LLLLLLIL().LLLLLIL().LIZ().LIZIZ(liveSetting2);
                    } else {
                        zLIZIZ = LiveOuterService.LLLLLLIL().LLJJJJ().LIZIZ(liveSetting2);
                    }
                    BaseResponse.ServerTimeExtra serverTimeExtra = liveSetting2.extra;
                    if (zLIZIZ && serverTimeExtra != null) {
                        CombineLiveSettingRequest combineLiveSettingRequest = this.a;
                        ((InterfaceC1294980jh7) combineLiveSettingRequest.LIZJ.getValue()).LIZ(serverTimeExtra.now, combineLiveSettingRequest.LIZLLL.get());
                    }
                }
            };
            if (!C2319031FjG.LJ() && !ABManager.getInstance().getBooleanValue(true, "combine_live_request_delay_opt", 31744, false)) {
                runnable.run();
            } else {
                if (C2319031FjG.LJ()) {
                    longValue = 5000;
                } else {
                    longValue = ABManager.getInstance().getLongValue(true, "combine_live_request_delay_time", 31744, 0L);
                }
                Task.delay(longValue).continueWith(new AContinuationS663S0100000_12(runnable, 25), Task.BACKGROUND_EXECUTOR);
            }
        }
        if (liveSetting.getHttpCode() == 200 && liveSetting2.status_code == 0) {
            return true;
        }
        return false;
    }
}
