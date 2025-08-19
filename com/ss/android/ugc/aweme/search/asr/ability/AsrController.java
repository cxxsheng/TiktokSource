package com.ss.android.ugc.aweme.search.asr.ability;

import O.O;
import X.C0K2A;
import X.C1174090gY8;
import X.C1206830hOw;
import X.InterfaceC1201170hFo;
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
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.asr.ability.AsrController;
import com.ss.android.ugc.aweme.search.asr.ability.AsrSignalEnum;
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
    public final InterfaceC1201170hFo LIZ;
    public final Gson LIZIZ;
    public long LIZJ;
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

    public final void LIZIZ() {
        if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            LIZJ(AsrSignalEnum.NETWORK_FAIL);
            InterfaceC1201170hFo interfaceC1201170hFo = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AsrController onFailed network fail, vosId: ");
            sb.append(this.LIZ.LJIIIIZZ());
            sb.append(" taskId: ");
            sb.append(this.LJII);
            interfaceC1201170hFo.i(StringBuilderCache.release(sb));
            return;
        }
        LIZJ(AsrSignalEnum.NETWORK_NOT_AVAILABLE);
        InterfaceC1201170hFo interfaceC1201170hFo2 = this.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("AsrController onFailed network not available, vosId: ");
        sb2.append(this.LIZ.LJIIIIZZ());
        sb2.append(" taskId: ");
        sb2.append(this.LJII);
        interfaceC1201170hFo2.i(StringBuilderCache.release(sb2));
    }

    public final void LIZJ(AsrSignalEnum asrSignalEnum) {
        C1174090gY8.LIZ(this.LIZ.LJIILJJIL(), asrSignalEnum);
    }

    public final void LIZLLL(boolean z) {
        this.LJIIIZ = false;
        if (this.LJIIIIZZ != z) {
            this.LJIIIIZZ = z;
            C1174090gY8.LIZ(this.LIZ.LJIIIZ(), Boolean.valueOf(z));
        }
    }

    public final void LIZ(boolean z) {
        InterfaceC1201170hFo interfaceC1201170hFo = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AsrController start destroy handle with force: ");
        sb.append(z);
        interfaceC1201170hFo.i(StringBuilderCache.release(sb));
        this.LJ.LIZIZ(z);
        this.LIZ.i("AsrController destroy handle success");
    }

    public AsrController(InterfaceC1201170hFo asrContext) {
        Intrinsics.checkNotNullParameter(asrContext, "asrContext");
        this.LIZ = asrContext;
        this.LIZIZ = GsonUtil.getGson();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(asrContext.getScene());
        sb.append("_AsrController");
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2(StringBuilderCache.release(sb));
        this.LJ = new C1206830hOw(new InterfaceC1206850hOy() { // from class: X.0hFm
            @Override // X.InterfaceC1206850hOy
            public final void onFailed() {
                this.LIZ.LIZIZ();
            }

            @Override // X.InterfaceC1206850hOy
            public final void onFinished() {
                AsrController asrController = this.LIZ;
                if (asrController.LJIIJ) {
                    InterfaceC1201170hFo interfaceC1201170hFo = asrController.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("AsrController onFinished, vosId: ");
                    sb2.append(asrController.LIZ.LJIIIIZZ());
                    sb2.append(" taskId: ");
                    sb2.append(asrController.LJII);
                    interfaceC1201170hFo.i(StringBuilderCache.release(sb2));
                    asrController.LIZJ(AsrSignalEnum.RECOGNITION_COMPLETION);
                    return;
                }
                asrController.LIZJ(AsrSignalEnum.NULL_INPUT);
            }

            @Override // X.InterfaceC1206850hOy
            public final void onProcess(byte[] buffer) {
                Intrinsics.checkNotNullParameter(buffer, "buffer");
                AsrController asrController = this.LIZ;
                asrController.getClass();
                if (!asrController.LJIIJJI) {
                    asrController.LIZJ(AsrSignalEnum.FIRST_VOICE_SEND);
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
                        }
                        asrController.LIZLLL(true);
                        InterfaceC1201170hFo interfaceC1201170hFo = asrController.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("AsrController socket connected success, vosId: ");
                        sb2.append(asrController.LIZ.LJIIIIZZ());
                        sb2.append(" taskId: ");
                        sb2.append(asrController.LJII);
                        interfaceC1201170hFo.i(StringBuilderCache.release(sb2));
                        if (asrController.LIZJ != 0) {
                            long jCurrentTimeMillis = System.currentTimeMillis() - asrController.LIZJ;
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("asr_connection_latency", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.asr.ability.AsrController", "com.ss.android.ugc.aweme.search.asr.ability.AsrController", "mobConnectSuccessDuration", "(J)V", "0");
                            InterfaceC1201170hFo interfaceC1201170hFo2 = asrController.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("AsrController socket connected success,连接成功所花时间：");
                            sb3.append(jCurrentTimeMillis);
                            interfaceC1201170hFo2.i(StringBuilderCache.release(sb3));
                        }
                        asrController.LIZJ = 0L;
                        return;
                    }
                    asrController.LIZLLL(false);
                    InterfaceC1201170hFo interfaceC1201170hFo3 = asrController.LIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("AsrController socket connected closed, vosId: ");
                    sb4.append(asrController.LIZ.LJIIIIZZ());
                    sb4.append(" taskId: ");
                    sb4.append(asrController.LJII);
                    interfaceC1201170hFo3.i(StringBuilderCache.release(sb4));
                    asrController.LIZJ = 0L;
                    return;
                }
                asrController.LIZLLL(false);
                asrController.LIZIZ();
                InterfaceC1201170hFo interfaceC1201170hFo4 = asrController.LIZ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("AsrController socket connect failed, vosId: ");
                sb5.append(asrController.LIZ.LJIIIIZZ());
                sb5.append(" taskId: ");
                sb5.append(asrController.LJII);
                interfaceC1201170hFo4.i(StringBuilderCache.release(sb5));
                asrController.LIZJ = 0L;
            }

            @Override // X.InterfaceC1206850hOy
            public final void LIZ(String str, String str2) {
                List<C1180860gj3> listLIZIZ;
                C1180860gj3 c1180860gj3;
                String strLIZ;
                String strLIZIZ;
                AsrController asrController = this.LIZ;
                asrController.LJII = str2;
                int iLIZ = 0;
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    try {
                        C412780G0j c412780G0j = (C412780G0j) asrController.LIZIZ.fromJson(str, C412780G0j.class);
                        if (c412780G0j != null && (listLIZIZ = c412780G0j.LIZIZ()) != null && (c1180860gj3 = (C1180860gj3) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ)) != null && (strLIZ = c1180860gj3.LIZ()) != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
                            if (!asrController.LJIIJ) {
                                asrController.LIZJ(AsrSignalEnum.AVAILABLE_INPUT);
                            }
                            asrController.LJIIJ = true;
                            String str3 = "";
                            if (Intrinsics.areEqual(c1180860gj3.LIZIZ(), Boolean.FALSE)) {
                                asrController.LJI = "";
                                new StringBuilder();
                                asrController.LJFF = O.C(asrController.LJFF, c1180860gj3.LIZ());
                                InterfaceC1201170hFo interfaceC1201170hFo = asrController.LIZ;
                                C412770G0i c412770G0iLIZ = c412780G0j.LIZ();
                                if (c412770G0iLIZ != null) {
                                    iLIZ = c412770G0iLIZ.LIZ();
                                }
                                interfaceC1201170hFo.LIZLLL(iLIZ);
                            } else {
                                asrController.LJI = c1180860gj3.LIZ();
                            }
                            InterfaceC1201170hFo interfaceC1201170hFo2 = asrController.LIZ;
                            C412770G0i c412770G0iLIZ2 = c412780G0j.LIZ();
                            if (c412770G0iLIZ2 != null && (strLIZIZ = c412770G0iLIZ2.LIZIZ()) != null) {
                                str3 = strLIZIZ;
                            }
                            interfaceC1201170hFo2.LJIILLIIL(str3);
                            asrController.LIZ.d(O.C("AsrController onRecognizing, rawData: ", str));
                            NextLiveData nextLiveDataLIZ = asrController.LIZ.LIZ();
                            new StringBuilder();
                            C1174090gY8.LIZ(nextLiveDataLIZ, O.C(asrController.LJFF, asrController.LJI));
                            asrController.LIZ.d(O.C("AsrController onRecognizing, result: ", asrController.LJFF, asrController.LJI));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.asr.abi.asr6", "orec41", "java/lang/Exception", ProfileManager.VERSION);
                        asrController.LIZ.e(O.C("AsrController onRecognizing fail, rawData: ", str, ", vosId: ", asrController.LIZ.LJIIIIZZ(), " taskId: ", asrController.LJII), e);
                    }
                }
            }
        }, new InterfaceC1206860hOz() { // from class: X.0hFl
            @Override // X.InterfaceC1206860hOz
            public final boolean LIZ() {
                return this.LIZ.LIZ.LJIIJ();
            }

            @Override // X.InterfaceC1206860hOz
            public final String getToken() {
                return (String) this.LIZ.LJIILIIL.getValue();
            }

            @Override // X.InterfaceC1206860hOz
            public final String getAppkey() {
                String appkey = this.LIZ.LIZ.getAppkey();
                InterfaceC1201170hFo interfaceC1201170hFo = this.LIZ.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("AsrController appkey is ");
                sb2.append(appkey);
                interfaceC1201170hFo.i(StringBuilderCache.release(sb2));
                return appkey;
            }

            @Override // X.InterfaceC1206860hOz
            public final String getExtra() throws JSONException {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                try {
                    JSONObject jSONObject = new JSONObject();
                    AsrController asrController = this.LIZ;
                    jSONObject.putOpt("vos_id", asrController.LIZ.LJIIIIZZ());
                    if (asrController.LIZ.LJIILIIL()) {
                        jSONObject.putOpt("search_history", asrController.LIZ.LJIJ());
                    }
                    jSONObject.putOpt("did", TeaAgent.getServerDeviceId());
                    jSONObject.putOpt("uid", AccountProxyService.userService().getCurUserId());
                    jSONObject.putOpt("appid", Integer.valueOf(AppContextManager.INSTANCE.getAppId()));
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.asr.abi.AsrController$provider$1", "gex", "java/lang/Exception", ProfileManager.VERSION);
                    this.LIZ.LIZ.e("AsrController getExtra fail", e);
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                }
                this.LIZ.LIZ.i(O.C("AsrController extra is ", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            }
        });
        this.LJFF = "";
        this.LJI = "";
        this.LJIIL = true;
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 778));
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper(), new Handler.Callback() { // from class: X.0hFn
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
                        InterfaceC1201170hFo interfaceC1201170hFo = asrController.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("AsrController start create handle with async mode: ");
                        sb2.append(asrController.LJIIL);
                        sb2.append(", voiId: ");
                        sb2.append(asrController.LIZ.LJIIIIZZ());
                        interfaceC1201170hFo.i(StringBuilderCache.release(sb2));
                        asrController.LIZJ = System.currentTimeMillis();
                        int iLIZ = asrController.LJ.LIZ(asrController.LJIIL);
                        asrController.LJ.getClass();
                        if (iLIZ == 0) {
                            InterfaceC1201170hFo interfaceC1201170hFo2 = asrController.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("AsrController create handle success, voiId: ");
                            sb3.append(asrController.LIZ.LJIIIIZZ());
                            interfaceC1201170hFo2.i(StringBuilderCache.release(sb3));
                            break;
                        } else {
                            InterfaceC1201170hFo interfaceC1201170hFo3 = asrController.LIZ;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("AsrController create handle fail, voiId: ");
                            sb4.append(asrController.LIZ.LJIIIIZZ());
                            sb4.append(", res: ");
                            sb4.append(iLIZ);
                            interfaceC1201170hFo3.i(StringBuilderCache.release(sb4));
                            break;
                        }
                    case 2:
                        this.a.LIZ(true);
                        break;
                    case 3:
                        AsrController asrController2 = this.a;
                        if (asrController2.LJIIIIZZ && !asrController2.LJIIJ) {
                            asrController2.LIZJ(AsrSignalEnum.SILENCE_TIMEOUT);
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
                        this.a.LIZ(false);
                        break;
                    case 6:
                        AsrController asrController3 = this.a;
                        asrController3.getClass();
                        asrController3.LIZJ(AsrSignalEnum.INPUT_TIMEOUT);
                        break;
                }
            }
        });
        QmiHandler.setName2(transmitHandler, "AsrController_initHandler");
        this.LIZLLL = transmitHandler;
        asrContext.LJ().observe(asrContext.getLifecycleOwner(), new C0K2A(new ALambdaS910S0100000_26(this, 385)));
    }
}
