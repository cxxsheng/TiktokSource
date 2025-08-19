package kotlin.jvm.internal;

import X.C1774180wA1;
import X.C1774210wA4;
import X.C1774220wA5;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.creativex.camerakit.camera.session.recorder.impl.VERecorderCallbackRegistry;
import com.minigame.merge.miniapp.business.ad.InspireVideoAdBackupService;
import com.minigame.merge.miniapp.livecast.core.reader.WindowCaptureFrameReader;
import com.tt.miniapp.livecast.LiveCastController;
import com.tt.miniapp.livecast.core.LiveCastCache;
import com.tt.miniapp.livecast.core.reader.CustomerProcessFrameReader;
import com.tt.miniapp.livecast.core.reader.IFrameReader;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class ALambdaS1020S0100000_35 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1020S0100000_35(WindowCaptureFrameReader windowCaptureFrameReader, int i) {
        super(3);
        this.$t = i;
        this.l0 = windowCaptureFrameReader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1020S0100000_35(VERecorderCallbackRegistry vERecorderCallbackRegistry, int i) {
        super(3);
        this.$t = i;
        this.l0 = vERecorderCallbackRegistry;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1020S0100000_35(BdpAppContext bdpAppContext, int i) {
        super(3);
        this.$t = i;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1020S0100000_35(CustomerProcessFrameReader customerProcessFrameReader, int i) {
        super(3);
        this.$t = i;
        this.l0 = customerProcessFrameReader;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1020S0100000_35 aLambdaS1020S0100000_35, Object obj, Object obj2, Object obj3) {
        String eventName = (String) obj;
        String uniqueId = (String) obj2;
        String data = (String) obj3;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(data, "data");
        BdpLogger.i("VideoInspireManager", "videoBecomeInspired");
        ((InspireVideoAdBackupService) ((BdpAppContext) aLambdaS1020S0100000_35.l0).getService(InspireVideoAdBackupService.class)).onVideoBecomeInspired(uniqueId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1020S0100000_35 aLambdaS1020S0100000_35, Object obj, Object obj2, Object obj3) {
        String eventName = (String) obj;
        String uniqueId = (String) obj2;
        String data = (String) obj3;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(data, "data");
        BdpLogger.i("VideoInspireManager", "remove");
        ((InspireVideoAdBackupService) ((BdpAppContext) aLambdaS1020S0100000_35.l0).getService(InspireVideoAdBackupService.class)).onLynxPageClose(uniqueId, new JSONObject(data).optInt("removeType"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1020S0100000_35 aLambdaS1020S0100000_35, Object obj, Object obj2, Object obj3) {
        Boolean boolValueOf;
        Flow certain = (Flow) obj;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        WindowCaptureFrameReader windowCaptureFrameReader = (WindowCaptureFrameReader) aLambdaS1020S0100000_35.l0;
        synchronized (windowCaptureFrameReader.LJI) {
            C1774180wA1 c1774180wA1 = windowCaptureFrameReader.LJIIIZ;
            if (c1774180wA1 != null) {
                windowCaptureFrameReader.LJIIIZ = null;
                C1774210wA4 c1774210wA4 = C1774220wA5.LIZ;
                C1774220wA5.LIZJ(c1774180wA1.LIZ);
            }
            windowCaptureFrameReader.LJIIIIZZ.LIZJ();
            C1774220wA5.LIZ();
            windowCaptureFrameReader.LIZLLL.quitSafely();
            boolValueOf = Boolean.valueOf(windowCaptureFrameReader.LJ.quitSafely());
        }
        return boolValueOf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1020S0100000_35 aLambdaS1020S0100000_35, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        String str = (String) obj3;
        if (!((VERecorderCallbackRegistry) aLambdaS1020S0100000_35.l0).LIZJ.invoke().booleanValue()) {
            Iterator<Function3<Integer, Integer, String, Unit>> it = ((VERecorderCallbackRegistry) aLambdaS1020S0100000_35.l0).LJIIIZ.iterator();
            while (it.hasNext()) {
                it.next().invoke(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1020S0100000_35 aLambdaS1020S0100000_35, Object obj, Object obj2, Object obj3) {
        IFrameReader iFrameReaderRemoveHostReader;
        Flow certain = (Flow) obj;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        Object mLock = ((CustomerProcessFrameReader) aLambdaS1020S0100000_35.l0).getMLock();
        CustomerProcessFrameReader customerProcessFrameReader = (CustomerProcessFrameReader) aLambdaS1020S0100000_35.l0;
        synchronized (mLock) {
            CustomerProcessFrameReader.Frame cacheFrame = customerProcessFrameReader.getCacheFrame();
            if (cacheFrame != null) {
                customerProcessFrameReader.setCacheFrame(null);
                LiveCastCache.INSTANCE.put(cacheFrame.getBitmap());
            }
            customerProcessFrameReader.getFrameWriter().release();
            LiveCastCache.INSTANCE.clear();
            customerProcessFrameReader.mProducerThread.quitSafely();
            customerProcessFrameReader.mCustomerThread.quitSafely();
            iFrameReaderRemoveHostReader = LiveCastController.removeHostReader(customerProcessFrameReader.getAppId());
        }
        return iFrameReaderRemoveHostReader;
    }
}
