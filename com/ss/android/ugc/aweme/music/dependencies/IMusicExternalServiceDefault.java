package com.ss.android.ugc.aweme.music.dependencies;

import X.C1DNM;
import X.C1DQS;
import X.C1DRW;
import X.C1DRX;
import X.InterfaceC1234170i72;
import X.InterfaceC1346950l2w;
import X.InterfaceC2259521DPf;
import X.InterfaceC2259851DQm;
import X.InterfaceC2260231DRy;
import X.InterfaceC538980KyD;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService;
import com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig;
import com.ss.android.ugc.aweme.music.model.MobClick;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class IMusicExternalServiceDefault implements IMusicExternalService {
    @Override // com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService
    public final C1DNM LIZLLL(IMusicExternalService.SPKey spKey) {
        Intrinsics.checkNotNullParameter(spKey, "spKey");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService
    public final InterfaceC2259851DQm LJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService
    public final C1DRX LJFF() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService
    public final InterfaceC1346950l2w LJII() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService
    public final InterfaceC1234170i72 LIZ() {
        return new InterfaceC1234170i72() { // from class: X.1DQY
            @Override // X.InterfaceC1234170i72
            public final Activity getCurrentActivity() {
                return null;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService
    public final InterfaceC2260231DRy LIZIZ() {
        return new InterfaceC2260231DRy() { // from class: X.0Kob
            @Override // X.InterfaceC2260231DRy
            public final String LIZ() {
                return "";
            }

            @Override // X.InterfaceC2260231DRy
            public final Context getApplication() {
                Application application = ApplicationHolder.getApplication();
                Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                return application;
            }

            @Override // X.InterfaceC2260231DRy
            public final String LIZIZ() {
                String string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(ApplicationHolder.getApplication()).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService
    public final InterfaceC2259521DPf LIZJ() {
        return new InterfaceC2259521DPf() { // from class: X.1DQZ
            @Override // X.InterfaceC2259521DPf
            public final void LIZ(Context context, String string) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(string, "string");
            }

            @Override // X.InterfaceC2259521DPf
            public final void LIZIZ(Context context, String string) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(string, "string");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService
    public final InterfaceC538980KyD LJI() {
        return new InterfaceC538980KyD() { // from class: X.0Ky8
            @Override // X.InterfaceC538980KyD
            public final void LIZ(InterfaceC538990KyE iLoginOrLogoutListener) {
                Intrinsics.checkNotNullParameter(iLoginOrLogoutListener, "iLoginOrLogoutListener");
            }

            @Override // X.InterfaceC538980KyD
            public final void LIZIZ(Context ctx, Bundle bundle, Function1<? super Boolean, Unit> callback) {
                Intrinsics.checkNotNullParameter(ctx, "ctx");
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                Intrinsics.checkNotNullParameter(callback, "callback");
            }

            @Override // X.InterfaceC538980KyD
            public final String getCurUserId() {
                return "";
            }

            @Override // X.InterfaceC538980KyD
            public final boolean isLogin() {
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService
    public final C1DRW LJIIIIZZ() {
        return new C1DRW() { // from class: X.0K3d
            @Override // X.C1DRW
            public final void LIZ(String audioFilePath, Function1<? super Integer, Unit> function1) {
                Intrinsics.checkNotNullParameter(audioFilePath, "audioFilePath");
            }

            @Override // X.C1DRW
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.C1DRW
            public final void LIZJ(MusicBuzModel musicBuzModel) {
            }

            @Override // X.C1DRW
            public final void LIZLLL(String mp3FilePath, C1DQE c1dqe) {
                Intrinsics.checkNotNullParameter(mp3FilePath, "mp3FilePath");
            }

            @Override // X.C1DRW
            public final boolean enableFontScaleModeInCamera() {
                return false;
            }

            @Override // X.C1DRW
            public final float fontScale() {
                return 1.0f;
            }

            @Override // X.C1DRW
            public final void zoomView(View view, boolean z) {
                Intrinsics.checkNotNullParameter(view, "view");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService
    public final IMusicSettingConfig LJIIIZ() {
        return new IMusicSettingConfig() { // from class: X.1CmD
            @Override // com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig
            public final boolean LIZLLL() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig
            public final boolean LJ() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig
            public final boolean LJFF() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig
            public final boolean LJI() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig
            public final int LJII() {
                return 0;
            }

            @Override // com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig
            public final boolean LJIIIIZZ() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig
            public final String LJIIIZ() {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig
            public final boolean LJIIJ() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig
            public final int LJIIJJI() {
                return 0;
            }

            @Override // com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig
            public final boolean LJIIL() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig
            public final boolean LJIILIIL() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig
            public final boolean isDebug() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig
            public final boolean isNeedToSwitchToHttps() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig
            public final boolean LIZJ() {
                return ComplianceServiceProvider.businessService().isPersonalRecommendOn();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService
    public final C1DQS LJIIJ() {
        return new C1DQS() { // from class: X.1DQT
            @Override // X.C1DQS
            public final void LIZ(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.C1DQS
            public final void LIZIZ(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.C1DQS
            public final void LIZJ(Function1 putParams) {
                Intrinsics.checkNotNullParameter(putParams, "putParams");
            }

            @Override // X.C1DQS
            public final void LIZLLL(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.C1DQS
            public final void d(String str) {
                Intrinsics.checkNotNullParameter(str, "str");
            }

            @Override // X.C1DQS
            public final void e(String str) {
                Intrinsics.checkNotNullParameter(str, "str");
            }

            @Override // X.C1DQS
            public final void ensureNotReachHere(String str) {
            }

            @Override // X.C1DQS
            public final void i(String str) {
                Intrinsics.checkNotNullParameter(str, "str");
            }

            @Override // X.C1DQS
            public final void monitorCommonLog(String logtype, String str, JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(logtype, "logtype");
            }

            @Override // X.C1DQS
            public final void monitorStatusRate(String serviceName, int i, JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(serviceName, "serviceName");
            }

            @Override // X.C1DQS
            public void onEvent(MobClick mobClick) {
                Intrinsics.checkNotNullParameter(mobClick, "mobClick");
            }

            @Override // X.C1DQS
            public final void onEventV3(String eventName, Map<String, String> map) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
            }

            @Override // X.C1DQS
            public final void onEventV3(String eventName, JSONObject json) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(json, "json");
            }
        };
    }
}
