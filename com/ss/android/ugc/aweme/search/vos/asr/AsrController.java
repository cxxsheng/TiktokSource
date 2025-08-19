package com.ss.android.ugc.aweme.search.vos.asr;

import O.O;
import X.C1172860gW9;
import X.C1173580gXJ;
import X.C1173730gXY;
import X.C1206830hOw;
import X.C511130JuO;
import X.InterfaceC1206850hOy;
import X.InterfaceC1206860hOz;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.vos.asr.AsrController;
import com.ss.android.ugc.aweme.search.vos.component.VosComponent;
import com.ss.android.ugc.aweme.search.vos.constant.TouchModeEnum;
import com.ss.android.ugc.aweme.search.vos.constant.VosSignalEnum;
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
    public final VosComponent LIZ;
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

    public final String LIZ() {
        String str = this.LJII;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("taskId is ");
            sb.append(this.LJII);
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    public final void LIZIZ() {
        if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            LIZJ(VosSignalEnum.NETWORK_FAIL);
            C1172860gW9.LIZ(302, LIZ());
        } else {
            LIZJ(VosSignalEnum.NETWORK_NOT_AVAILABLE);
            C1172860gW9.LIZ(301, LIZ());
        }
    }

    public final void LJ() {
        this.LJFF = "";
        this.LJI = "";
        this.LJII = null;
        this.LJIIJ = false;
        this.LJIIJJI = false;
        this.LIZ.LJII.l.setValue("");
        C1173730gXY c1173730gXY = this.LIZ.LJII;
        c1173730gXY.f2974t = null;
        c1173730gXY.p = 0;
        c1173730gXY.q = 0;
        QmiHandler.removeMessages2(this.LIZLLL, 3);
        QmiHandler.removeMessages2(this.LIZLLL, 7);
        QmiHandler.removeMessages2(this.LIZLLL, 6);
        this.LIZLLL.sendEmptyMessage(2);
    }

    public final void LIZJ(VosSignalEnum vosSignalEnum) {
        C1173580gXJ.LIZ(this.LIZ.LJII.h, vosSignalEnum);
    }

    public final void LIZLLL(boolean z) {
        this.LJIIIZ = false;
        if (this.LJIIIIZZ != z) {
            this.LJIIIIZZ = z;
            C1173580gXJ.LIZ(this.LIZ.LJII.f2973m, Boolean.valueOf(z));
        }
    }

    public AsrController(VosComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.LIZ = component;
        this.LIZIZ = GsonUtil.getGson();
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("AsrController");
        this.LIZJ = pthreadHandlerThreadV2;
        this.LJ = new C1206830hOw(new InterfaceC1206850hOy() { // from class: X.0gXj
            @Override // X.InterfaceC1206850hOy
            public final void onFailed() {
                this.LIZ.LIZIZ();
            }

            @Override // X.InterfaceC1206850hOy
            public final void onFinished() {
                AsrController asrController = this.LIZ;
                if (asrController.LIZ.LJII.u == TouchModeEnum.CLICK) {
                    return;
                }
                asrController.getClass();
                C1172860gW9.LIZ(300, asrController.LIZ());
                if (asrController.LJIIJ) {
                    asrController.LIZJ(VosSignalEnum.RECOGNITION_COMPLETION);
                } else {
                    asrController.LIZJ(VosSignalEnum.NULL_INPUT);
                }
            }

            @Override // X.InterfaceC1206850hOy
            public final void onProcess(byte[] buffer) {
                Intrinsics.checkNotNullParameter(buffer, "buffer");
                AsrController asrController = this.LIZ;
                asrController.getClass();
                if (!asrController.LJIIJJI) {
                    C1173580gXJ.LIZ(asrController.LIZ.LJII.h, VosSignalEnum.FIRST_VOICE_SEND);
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
                            asrController.LIZLLL(true);
                            C1172860gW9.LIZ(CameraPositionSearchWaitTime.DEFAULT, asrController.LIZ());
                            return;
                        }
                    }
                    asrController.LIZLLL(false);
                    C1172860gW9.LIZ(202, asrController.LIZ());
                    return;
                }
                asrController.LIZLLL(false);
                asrController.LIZIZ();
                C1172860gW9.LIZ(201, asrController.LIZ());
            }

            @Override // X.InterfaceC1206850hOy
            public final void LIZ(String str, String str2) {
                List<C1180840gj1> listLIZIZ;
                C1180840gj1 c1180840gj1;
                String strLIZ;
                int iLIZ;
                AsrController asrController = this.LIZ;
                asrController.LJII = str2;
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    try {
                        C966150b8k c966150b8k = (C966150b8k) asrController.LIZIZ.fromJson(str, C966150b8k.class);
                        if (c966150b8k != null && (listLIZIZ = c966150b8k.LIZIZ()) != null && (c1180840gj1 = (C1180840gj1) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ)) != null && (strLIZ = c1180840gj1.LIZ()) != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
                            if (!asrController.LJIIJ) {
                                asrController.LIZJ(VosSignalEnum.AVAILABLE_INPUT);
                            }
                            asrController.LJIIJ = true;
                            Boolean boolLIZIZ = c1180840gj1.LIZIZ();
                            Boolean bool = Boolean.FALSE;
                            if (Intrinsics.areEqual(boolLIZIZ, bool)) {
                                asrController.LJI = "";
                                new StringBuilder();
                                asrController.LJFF = O.C(asrController.LJFF, c1180840gj1.LIZ());
                                C1173730gXY c1173730gXY = asrController.LIZ.LJII;
                                C966160b8l c966160b8lLIZ = c966150b8k.LIZ();
                                if (c966160b8lLIZ != null) {
                                    iLIZ = c966160b8lLIZ.LIZ();
                                } else {
                                    iLIZ = 0;
                                }
                                c1173730gXY.p = iLIZ;
                            } else {
                                asrController.LJI = c1180840gj1.LIZ();
                            }
                            if (Intrinsics.areEqual(c1180840gj1.LIZJ(), Boolean.TRUE)) {
                                C1173730gXY c1173730gXY2 = asrController.LIZ.LJII;
                                new StringBuilder();
                                c1173730gXY2.f2974t = O.C(asrController.LJFF, asrController.LJI);
                                C1173580gXJ.LIZ(asrController.LIZ.LJII.h, VosSignalEnum.SOFT_COMPLETION);
                            } else {
                                NextLiveData<String> nextLiveData = asrController.LIZ.LJII.l;
                                new StringBuilder();
                                C1173580gXJ.LIZ(nextLiveData, O.C(asrController.LJFF, asrController.LJI));
                            }
                            if (Intrinsics.areEqual(c1180840gj1.LIZIZ(), bool) && asrController.LIZ.LJII.u == TouchModeEnum.CLICK) {
                                C1172860gW9.LIZ(300, asrController.LIZ());
                                if (asrController.LJIIJ) {
                                    asrController.LIZJ(VosSignalEnum.RECOGNITION_COMPLETION);
                                } else {
                                    asrController.LIZJ(VosSignalEnum.NULL_INPUT);
                                }
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vos.asr.asr6", "orec41", "java/lang/Exception", ProfileManager.VERSION);
                        ECExceptionMonitor.ensureNotReachHereDetail(e.toString());
                    }
                }
            }
        }, new InterfaceC1206860hOz() { // from class: X.0gXN
            @Override // X.InterfaceC1206860hOz
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1206860hOz
            public final String getAppkey() {
                return this.LIZ.LIZ.LJII.d;
            }

            @Override // X.InterfaceC1206860hOz
            public final String getToken() {
                return (String) this.LIZ.LJIILIIL.getValue();
            }

            @Override // X.InterfaceC1206860hOz
            public final String getExtra() throws JSONException {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("vos_id", this.LIZ.LIZ.LJII.o);
                    jSONObject.putOpt("search_history", "");
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vos.asr.AsrController$provider$1", "gex", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHereDetail(e.toString());
                    return "";
                }
            }
        });
        this.LJFF = "";
        this.LJI = "";
        this.LJIIL = true;
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1127));
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper(), new Handler.Callback() { // from class: X.0gXl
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
                        C1172860gW9.LIZ(100, null);
                        int iLIZ = asrController.LJ.LIZ(asrController.LJIIL);
                        asrController.LJ.getClass();
                        if (iLIZ == 0) {
                            C1172860gW9.LIZ(101, null);
                            break;
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("res: ");
                            sb.append(iLIZ);
                            C1172860gW9.LIZ(102, StringBuilderCache.release(sb));
                            break;
                        }
                    case 2:
                        this.a.LJ.LIZIZ(true);
                        break;
                    case 3:
                        AsrController asrController2 = this.a;
                        if (asrController2.LJIIIIZZ && !asrController2.LJIIJ) {
                            asrController2.LIZJ(VosSignalEnum.SILENCE_TIMEOUT);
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
                        this.a.LJ.LIZIZ(false);
                        break;
                    case 6:
                        AsrController asrController3 = this.a;
                        asrController3.getClass();
                        asrController3.LIZJ(VosSignalEnum.INPUT_TIMEOUT);
                        break;
                    case 7:
                        AsrController asrController4 = this.a;
                        if (asrController4.LJIIIIZZ && !asrController4.LJIIJ) {
                            asrController4.LIZJ(VosSignalEnum.INPUT_HINT);
                            break;
                        }
                        break;
                }
            }
        });
        QmiHandler.setName2(transmitHandler, "AsrController_initHandler");
        this.LIZLLL = transmitHandler;
        component.LJII.r.observe(component.LIZIZ, new C511130JuO(new ALambdaS910S0100000_26(this, 669)));
    }
}
