package com.ss.android.ugc.aweme.im.shareflip;

import X.C318800CUx;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.quick.presenter.IIMShareIconFlipService;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMShareIconFlipExp;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class IMShareIconFlipService implements IIMShareIconFlipService {
    public static volatile IMShareIconFlipService LIZ;

    public static IMShareIconFlipService LJ() {
        if (LIZ == null) {
            synchronized (IMShareIconFlipService.class) {
                if (LIZ == null) {
                    LIZ = new IMShareIconFlipService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.IIMShareIconFlipService
    public final String LIZ() {
        return IMShareIconFlipExp.LIZ().LJII();
    }

    public static IIMShareIconFlipService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMShareIconFlipService.class, false);
        if (serviceFromMap != null) {
            return (IIMShareIconFlipService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.IIMShareIconFlipService
    public final void LIZJ(String str) {
        if (!IMShareIconFlipExp.LIZ().LIZIZ()) {
            return;
        }
        EventBusWrapper.post(new C318800CUx(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.IIMShareIconFlipService
    public final HashMap<String, String> LIZIZ(Map<String, String> originMap) {
        Intrinsics.checkNotNullParameter(originMap, "originMap");
        HashMap<String, String> map = new HashMap<>();
        if (!IMShareIconFlipExp.LIZ().LIZIZ()) {
            return map;
        }
        for (Object obj : IMShareIconFlipPresenter.E) {
            String str = originMap.get(obj);
            if (str != null) {
                map.put(obj, str);
            }
        }
        return map;
    }
}
