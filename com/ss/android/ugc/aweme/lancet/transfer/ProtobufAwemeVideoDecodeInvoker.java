package com.ss.android.ugc.aweme.lancet.transfer;

import X.C1256520ih5;
import X.C1690670tzK;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.IProtobufAwemeVideoDecodeInvoker;

/* loaded from: classes21.dex */
public class ProtobufAwemeVideoDecodeInvoker implements IProtobufAwemeVideoDecodeInvoker {
    public static boolean sIsFirst = true;
    public static volatile ProtobufAwemeVideoDecodeInvoker singletonServiceImplInstanceOfSPI;

    public static ProtobufAwemeVideoDecodeInvoker createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (ProtobufAwemeVideoDecodeInvoker.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new ProtobufAwemeVideoDecodeInvoker();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    public static IProtobufAwemeVideoDecodeInvoker createIProtobufAwemeVideoDecodeInvokerbyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IProtobufAwemeVideoDecodeInvoker.class, z);
        if (serviceFromMap != null) {
            return (IProtobufAwemeVideoDecodeInvoker) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    public void decode(Aweme aweme) {
        boolean z;
        if (sIsFirst) {
            if (ABManager.getInstance().getIntValue(true, "cold_boot_video_prerender_experiment", 31744, 0) == 4) {
                z = true;
            } else {
                z = false;
            }
            if (z && C1256520ih5.LIZ) {
                C1690670tzK.LJII().LLFF(aweme);
            }
        }
        sIsFirst = false;
    }
}
