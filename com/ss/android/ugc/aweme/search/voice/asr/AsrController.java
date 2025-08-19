package com.ss.android.ugc.aweme.search.voice.asr;

import O.O;
import X.C1170050gRc;
import X.C1172810gW4;
import X.C1172920gWF;
import X.C1206830hOw;
import X.C511020JuD;
import X.InterfaceC1206850hOy;
import X.InterfaceC1206860hOz;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.search.abtest.experiment.VoiceSearchExperiment;
import com.ss.android.ugc.aweme.search.voice.asr.AsrController;
import com.ss.android.ugc.aweme.search.voice.component.AbsVosComponent;
import com.ss.android.ugc.aweme.search.voice.constant.TouchModeEnum;
import com.ss.android.ugc.aweme.search.voice.constant.VosSignalEnum;
import com.ss.android.ugc.aweme.search.voice.viewmodel.VosViewModel;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class AsrController {
    public final AbsVosComponent LIZ;
    public final Gson LIZIZ;
    public final PthreadHandlerThreadV2 LIZJ;
    public final TransmitHandler LIZLLL;
    public final C1206830hOw LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public boolean LJIIIIZZ;
    public volatile boolean LJIIIZ;
    public volatile boolean LJIIJ;
    public volatile boolean LJIIJJI;
    public boolean LJIIL;
    public final Lazy LJIILIIL;

    public final VosViewModel LIZLLL() {
        return this.LIZ.LJIIIZ();
    }

    public final boolean LIZ() {
        VoiceSearchExperiment.Config configZk1;
        if (LIZLLL().s != TouchModeEnum.CLICK || (configZk1 = LIZLLL().Zk1()) == null || !configZk1.getOptFinishedSignal()) {
            return false;
        }
        return true;
    }

    public final String LIZJ() {
        String str = this.LJII;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("taskId is ");
            sb.append(this.LJII);
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    public final void LJFF() {
        C1172810gW4.LJ(300, LIZJ());
        if (this.LJIIJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFinished, vosId: ");
            sb.append(LIZLLL().h);
            sb.append(" taskId: ");
            sb.append(this.LJII);
            C1170050gRc.LIZJ(StringBuilderCache.release(sb));
            LJI(VosSignalEnum.RECOGNITION_COMPLETION);
            return;
        }
        LJI(VosSignalEnum.NULL_INPUT);
    }

    public final void LJ() {
        if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            LJI(VosSignalEnum.NETWORK_FAIL);
            C1172810gW4.LJ(302, LIZJ());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFailed network fail, vosId: ");
            sb.append(LIZLLL().h);
            sb.append(" taskId: ");
            sb.append(this.LJII);
            C1170050gRc.LIZJ(StringBuilderCache.release(sb));
            return;
        }
        LJI(VosSignalEnum.NETWORK_NOT_AVAILABLE);
        C1172810gW4.LJ(301, LIZJ());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onFailed network not available, vosId: ");
        sb2.append(LIZLLL().h);
        sb2.append(" taskId: ");
        sb2.append(this.LJII);
        C1170050gRc.LIZJ(StringBuilderCache.release(sb2));
    }

    public final void LJIIIIZZ() {
        this.LJFF = "";
        this.LJI = "";
        this.LJII = null;
        this.LJIIJ = false;
        this.LJIIJJI = false;
        LIZLLL().y.setValue("");
        LIZLLL().q = null;
        LIZLLL().r = null;
        LIZLLL().i = 0;
        LIZLLL().j = 0;
        QmiHandler.removeMessages2(this.LIZLLL, 3);
        QmiHandler.removeMessages2(this.LIZLLL, 7);
        QmiHandler.removeMessages2(this.LIZLLL, 6);
        this.LIZLLL.sendEmptyMessage(2);
    }

    public final void LJI(VosSignalEnum vosSignalEnum) {
        C1172920gWF.LIZ(LIZLLL().x, vosSignalEnum);
    }

    public final void LIZIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start destroy handle with force: ");
        sb.append(z);
        C1170050gRc.LIZJ(StringBuilderCache.release(sb));
        this.LJ.LIZIZ(z);
        C1170050gRc.LIZJ("destroy handle success");
    }

    public final void LJII(boolean z) {
        this.LJIIIZ = false;
        if (this.LJIIIIZZ != z) {
            this.LJIIIIZZ = z;
            C1172920gWF.LIZ(LIZLLL().A, Boolean.valueOf(z));
        }
    }

    public AsrController(AbsVosComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.LIZ = component;
        this.LIZIZ = GsonUtil.getGson();
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2(FunctoolsKt.LIZIZ(this));
        this.LIZJ = pthreadHandlerThreadV2;
        this.LJ = new C1206830hOw(new InterfaceC1206850hOy() { // from class: X.0gWX
            @Override // X.InterfaceC1206850hOy
            public final void onFailed() {
                this.LIZ.LJ();
            }

            @Override // X.InterfaceC1206850hOy
            public final void onFinished() {
                if (this.LIZ.LIZ()) {
                    return;
                }
                this.LIZ.LJFF();
            }

            @Override // X.InterfaceC1206850hOy
            public final void onProcess(byte[] buffer) {
                Intrinsics.checkNotNullParameter(buffer, "buffer");
                AsrController asrController = this.LIZ;
                asrController.getClass();
                if (!asrController.LJIIJJI) {
                    C1172920gWF.LIZ(asrController.LIZLLL().x, VosSignalEnum.FIRST_VOICE_SEND);
                }
                asrController.LJIIJJI = true;
            }

            @Override // X.InterfaceC1206850hOy
            public final void onSocketStateChange(int i) {
                AsrController asrController = this.LIZ;
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            asrController.getClass();
                            return;
                        } else {
                            asrController.LJII(true);
                            C1172810gW4.LJ(CameraPositionSearchWaitTime.DEFAULT, asrController.LIZJ());
                            return;
                        }
                    }
                    asrController.LJII(false);
                    C1172810gW4.LJ(202, asrController.LIZJ());
                    return;
                }
                asrController.LJII(false);
                asrController.LJ();
                C1172810gW4.LJ(201, asrController.LIZJ());
            }

            @Override // X.InterfaceC1206850hOy
            public final void LIZ(String str, String str2) {
                List<C1180850gj2> listLIZIZ;
                C1180850gj2 c1180850gj2;
                String strLIZ;
                AsrController asrController = this.LIZ;
                asrController.LJII = str2;
                int iLIZ = 0;
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    try {
                        C966180b8n c966180b8n = (C966180b8n) asrController.LIZIZ.fromJson(str, C966180b8n.class);
                        if (c966180b8n != null && (listLIZIZ = c966180b8n.LIZIZ()) != null && (c1180850gj2 = (C1180850gj2) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ)) != null && (strLIZ = c1180850gj2.LIZ()) != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
                            if (!asrController.LJIIJ) {
                                asrController.LJI(VosSignalEnum.AVAILABLE_INPUT);
                            }
                            asrController.LJIIJ = true;
                            Boolean boolLIZIZ = c1180850gj2.LIZIZ();
                            Boolean bool = Boolean.FALSE;
                            if (Intrinsics.areEqual(boolLIZIZ, bool)) {
                                asrController.LJI = "";
                                new StringBuilder();
                                asrController.LJFF = O.C(asrController.LJFF, c1180850gj2.LIZ());
                                VosViewModel vosViewModelLIZLLL = asrController.LIZLLL();
                                C966170b8m c966170b8mLIZ = c966180b8n.LIZ();
                                if (c966170b8mLIZ != null) {
                                    iLIZ = c966170b8mLIZ.LIZ();
                                }
                                vosViewModelLIZLLL.i = iLIZ;
                            } else {
                                asrController.LJI = c1180850gj2.LIZ();
                            }
                            C1170050gRc.LIZ(O.C("onRecognizing, rawData: ", str));
                            if (Intrinsics.areEqual(c1180850gj2.LIZJ(), Boolean.TRUE)) {
                                VosViewModel vosViewModelLIZLLL2 = asrController.LIZLLL();
                                new StringBuilder();
                                vosViewModelLIZLLL2.q = O.C(asrController.LJFF, asrController.LJI);
                                C1172920gWF.LIZ(asrController.LIZLLL().x, VosSignalEnum.SOFT_COMPLETION);
                            } else {
                                NextLiveData<String> nextLiveData = asrController.LIZLLL().y;
                                new StringBuilder();
                                C1172920gWF.LIZ(nextLiveData, O.C(asrController.LJFF, asrController.LJI));
                                C1170050gRc.LIZ(O.C("onRecognizing, result: ", asrController.LJFF, asrController.LJI));
                            }
                            if (Intrinsics.areEqual(c1180850gj2.LIZIZ(), bool) && asrController.LIZ()) {
                                asrController.LJFF();
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.voi.asr.asr6", "orec41", "java/lang/Exception", ProfileManager.VERSION);
                        C1170050gRc.LIZIZ(O.C("onRecognizing fail, rawData: ", str, ", vosId: ", asrController.LIZLLL().h, " taskId: ", asrController.LJII), e);
                    }
                }
            }
        }, new InterfaceC1206860hOz() { // from class: X.0gWB
            @Override // X.InterfaceC1206860hOz
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1206860hOz
            public final String getToken() {
                return (String) this.LIZ.LJIILIIL.getValue();
            }

            @Override // X.InterfaceC1206860hOz
            public final String getAppkey() {
                String str = this.LIZ.LIZLLL().g;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("appkey is ");
                sb.append(str);
                C1170050gRc.LIZJ(StringBuilderCache.release(sb));
                return str;
            }

            @Override // X.InterfaceC1206860hOz
            public final String getExtra() throws JSONException {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                try {
                    JSONObject jSONObject = new JSONObject();
                    AsrController asrController = this.LIZ;
                    jSONObject.putOpt("vos_id", asrController.LIZLLL().h);
                    jSONObject.putOpt("search_history", asrController.LIZLLL().al1(asrController.LIZ.a.LIZIZ().a));
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.voi.asr.AsrController$provider$1", "gex", "java/lang/Exception", ProfileManager.VERSION);
                    C1170050gRc.LIZIZ("getExtra fail", e);
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                }
                C1170050gRc.LIZJ(O.C("extra is ", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            }
        });
        this.LJFF = "";
        this.LJI = "";
        this.LJIIL = true;
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1056));
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper(), new Handler.Callback() { // from class: X.0gWY
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LIZ(message);
                    StackCarrier.restore();
                    return true;
                } catch (Throwable th) {
                    StackCarrier.restore();
                    throw th;
                }
            }

            public final void LIZ(Message message) {
                Intrinsics.checkNotNullParameter(message, "message");
                switch (message.what) {
                    case 1:
                        AsrController asrController = this.a;
                        asrController.LJIIIZ = true;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("start create handle with async mode: ");
                        sb.append(asrController.LJIIL);
                        sb.append(", voiId: ");
                        sb.append(asrController.LIZLLL().h);
                        C1170050gRc.LIZJ(StringBuilderCache.release(sb));
                        C1172810gW4.LJ(100, null);
                        int iLIZ = asrController.LJ.LIZ(asrController.LJIIL);
                        asrController.LJ.getClass();
                        if (iLIZ == 0) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("create handle success, voiId: ");
                            sb2.append(asrController.LIZLLL().h);
                            C1170050gRc.LIZJ(StringBuilderCache.release(sb2));
                            C1172810gW4.LJ(101, null);
                            break;
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("create handle fail, voiId: ");
                            sb3.append(asrController.LIZLLL().h);
                            sb3.append(", res: ");
                            sb3.append(iLIZ);
                            C1170050gRc.LIZJ(StringBuilderCache.release(sb3));
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("res: ");
                            sb4.append(iLIZ);
                            C1172810gW4.LJ(102, StringBuilderCache.release(sb4));
                            break;
                        }
                    case 2:
                        this.a.LIZIZ(true);
                        break;
                    case 3:
                        AsrController asrController2 = this.a;
                        if (asrController2.LJIIIIZZ && !asrController2.LJIIJ) {
                            asrController2.LJI(VosSignalEnum.SILENCE_TIMEOUT);
                            break;
                        }
                        break;
                    case 4:
                        byte[] byteArray = message.getData().getByteArray("audio_data");
                        if (byteArray != null) {
                            this.a.LJ.LIZJ(byteArray);
                            break;
                        }
                        break;
                    case 5:
                        this.a.LIZIZ(false);
                        break;
                    case 6:
                        AsrController asrController3 = this.a;
                        asrController3.getClass();
                        asrController3.LJI(VosSignalEnum.INPUT_TIMEOUT);
                        break;
                    case 7:
                        AsrController asrController4 = this.a;
                        if (asrController4.LJIIIIZZ && !asrController4.LJIIJ) {
                            asrController4.LJI(VosSignalEnum.INPUT_HINT);
                            break;
                        }
                        break;
                }
            }
        });
        QmiHandler.setName2(transmitHandler, "AsrController_initHandler");
        this.LIZLLL = transmitHandler;
        LIZLLL().z.observe(component.a.LIZIZ, new C511020JuD(new ALambdaS910S0100000_26(this, 645)));
    }
}
