package com.bytedance.android.livesdk.service;

import X.C1885700z3t;
import X.C289910BHu;
import X.C936910aNa;
import X.C937320aOF;
import X.InterfaceC2266941DhR;
import X.InterfaceC923230a1W;
import X.InterfaceC937330aOG;
import X.InterfaceC937520aOZ;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.gecko.LiveGeckoClientImpl;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.ILiveMiscService;
import com.bytedance.android.livesdkapi.util.IScreenRotateMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class LiveMiscService implements ILiveMiscService {
    @Override // com.bytedance.android.livesdkapi.ILiveMiscService
    public InterfaceC937330aOG getClassLoadOptHelper() {
        return new InterfaceC937330aOG() { // from class: X.0aOE
            @Override // X.InterfaceC937330aOG
            public final void LIZ() {
            }
        };
    }

    @Override // com.bytedance.android.livesdkapi.ILiveMiscService
    public InterfaceC2266941DhR getStatusBarAdapterHelper() {
        return new InterfaceC2266941DhR() { // from class: X.0ZMD
            @Override // X.InterfaceC2266941DhR
            public final void LIZ() {
                C1503405np.LIZJ = true;
            }

            @Override // X.InterfaceC2266941DhR
            public final boolean LIZJ() {
                return C1503405np.LIZIZ;
            }

            @Override // X.InterfaceC2266941DhR
            public final boolean LIZIZ() {
                return FoldScreenUtils.LJFF();
            }

            @Override // X.InterfaceC2266941DhR
            public final boolean LIZLLL() {
                return C1503405np.LIZJ();
            }

            @Override // X.InterfaceC2266941DhR
            public final boolean isDigHole(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return DigHoleScreenUtil.LIZ(context);
            }
        };
    }

    @Override // com.bytedance.android.livesdkapi.ILiveMiscService
    public InterfaceC937520aOZ getVBootHelper() {
        return new InterfaceC937520aOZ() { // from class: X.0aOD
            @Override // X.InterfaceC937520aOZ
            public final int LIZ() {
                return C918000Zt5.LIZ.getValue().LIZIZ;
            }

            @Override // X.InterfaceC937520aOZ
            public final void startVBoost(int i) {
                C937340aOH.LIZ(0, i);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0aOF] */
    @Override // com.bytedance.android.livesdkapi.ILiveMiscService
    public C937320aOF getLogObserver() {
        return new Object() { // from class: X.0aOF
        };
    }

    @Override // com.bytedance.android.livesdkapi.ILiveMiscService
    public boolean isPadABOn() {
        return PadConfigUtils.LIZJ();
    }

    @Override // com.bytedance.android.livesdkapi.ILiveMiscService
    public boolean isPadInVSFullScreen() {
        PadConfigUtils.LIZJ();
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.ILiveMiscService
    public InterfaceC923230a1W getRxBus() {
        RxBus rxBusLIZJ = RxBus.LIZJ();
        Intrinsics.checkNotNullExpressionValue(rxBusLIZJ, "getInstance(...)");
        return rxBusLIZJ;
    }

    @Override // com.bytedance.android.livesdkapi.ILiveMiscService
    public IScreenRotateMonitor screenRotateMonitor() {
        return ((IScreenRotateService) ServiceManager.LJIIJ(IScreenRotateService.class)).rotateMonitor(null);
    }

    @Override // com.bytedance.android.livesdkapi.ILiveMiscService
    public String getCurrentUserId() {
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        return currentUserIdStr;
    }

    @Override // com.bytedance.android.livesdkapi.ILiveMiscService
    public String getChannelPath(String channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return LiveGeckoClientImpl.LJFF.getValue().getChannelPath(channel);
    }

    @Override // com.bytedance.android.livesdkapi.ILiveMiscService
    public void monitorImageNetwork(Object builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        try {
            new C1885700z3t().LIZJ((ImageRequestBuilder) builder);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.se.liv567", "moimnet", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.livesdkapi.ILiveMiscService
    public <T> T getLiveProperties(String key, T defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        T tLIZ = new PluginProperty(key, defaultValue).LIZ();
        if (tLIZ != null) {
            return tLIZ;
        }
        return defaultValue;
    }

    @Override // com.bytedance.android.livesdkapi.ILiveMiscService
    public <T> void setLiveProperties(String key, T defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        C289910BHu.LJ(new PluginProperty(key, defaultValue), defaultValue);
    }

    @Override // com.bytedance.android.livesdkapi.ILiveMiscService
    public String getOriginalResolutionName(boolean z, String targetValue) {
        Intrinsics.checkNotNull(targetValue);
        AudienceVideoResolutionManager audienceVideoResolutionManager = AudienceVideoResolutionManager.LIZ;
        Intrinsics.checkNotNullParameter(targetValue, "targetValue");
        if (z) {
            for (String str : AudienceVideoResolutionManager.LJJI.keySet()) {
                if (TextUtils.equals(AudienceVideoResolutionManager.LJJI.get(str), targetValue)) {
                    return str;
                }
            }
            return targetValue;
        }
        for (String str2 : AudienceVideoResolutionManager.LJIL.keySet()) {
            if (TextUtils.equals(AudienceVideoResolutionManager.LJIL.get(str2), targetValue)) {
                return str2;
            }
        }
        return "1080p";
    }

    @Override // com.bytedance.android.livesdkapi.ILiveMiscService
    public void monitorStatus(String serviceName, int i, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        C936910aNa.LJII(serviceName, i, map);
    }

    @Override // com.bytedance.android.livesdkapi.ILiveMiscService
    public void monitorStatus(String serviceName, int i, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        C936910aNa.LJIIIIZZ(serviceName, i, jSONObject);
    }

    @Override // com.bytedance.android.livesdkapi.ILiveMiscService
    public void monitorStatusWithDuration(String serviceName, int i, long j, Map<String, ? extends Object> map) throws JSONException {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        C936910aNa.LJIIIZ(i, serviceName, j, map);
    }

    @Override // com.bytedance.android.livesdkapi.ILiveMiscService
    public void monitorStatusWithDuration(String serviceName, int i, long j, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        C936910aNa.LJIIJ(serviceName, i, j, jSONObject);
    }
}
