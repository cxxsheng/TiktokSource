package com.ss.android.ugc.aweme.services;

import X.InterfaceC2313461FaH;
import X.InterfaceC2313521FaN;
import X.InterfaceC2313541FaP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.services.NLECreativeExpProviderServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import dmt.av.video.editorfactory.service.INLECreativeExpProviderService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class NLECreativeExpProviderServiceImpl implements INLECreativeExpProviderService {
    public static volatile NLECreativeExpProviderServiceImpl singletonServiceImplInstanceOfSPI;

    public static NLECreativeExpProviderServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (NLECreativeExpProviderServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new NLECreativeExpProviderServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    public static /* synthetic */ boolean lambda$semisugar$isEnabled$0() {
        return true;
    }

    public static /* synthetic */ boolean lambda$semisugar$isEnabled$1() {
        return true;
    }

    @Override // dmt.av.video.editorfactory.service.INLECreativeExpProviderService
    public InterfaceC2313461FaH getAdvancedEditCallback() {
        return new InterfaceC2313461FaH() { // from class: X.1Fa6
            @Override // X.InterfaceC2313461FaH
            public final boolean isEnabled() {
                return NLECreativeExpProviderServiceImpl.lambda$semisugar$isEnabled$1();
            }
        };
    }

    @Override // dmt.av.video.editorfactory.service.INLECreativeExpProviderService
    public InterfaceC2313521FaN getCallBack() {
        return new AnonymousClass1();
    }

    @Override // dmt.av.video.editorfactory.service.INLECreativeExpProviderService
    public InterfaceC2313541FaP getVEPublicCallback() {
        return new InterfaceC2313541FaP() { // from class: X.1FaK
        };
    }

    /* renamed from: com.ss.android.ugc.aweme.services.NLECreativeExpProviderServiceImpl$1, reason: invalid class name */
    public class AnonymousClass1 implements InterfaceC2313521FaN {
        public boolean isEnabled() {
            return true;
        }

        public AnonymousClass1() {
        }

        public void monitorDuration(boolean z, final String str, final double d) {
            CreativeMonitorExperiment.LJIIJ("nle_method_cost", new Function1() { // from class: X.1FaO
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NLECreativeExpProviderServiceImpl.AnonymousClass1.lambda$monitorDuration$0(d, str, (JSONObject) obj);
                }
            });
        }

        public static /* synthetic */ Unit lambda$monitorDuration$0(double d, String str, JSONObject jSONObject) throws JSONException {
            try {
                jSONObject.put("duration", d);
                jSONObject.put("methodName", str);
                jSONObject.put("is_nle", "yes");
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.NLECreativeExpProviderServiceImpl$1", "lambda$monitorDuration$0", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
    }

    public static INLECreativeExpProviderService createINLECreativeExpProviderServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INLECreativeExpProviderService.class, z);
        if (serviceFromMap != null) {
            return (INLECreativeExpProviderService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }
}
