package com.ss.android.ugc.aweme.pad_impl.business.ug;

import X.C0IIG;
import X.C109X;
import android.content.Context;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.pad_api.business.ug.IPadBusinessUGService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PadBusinessUGServiceImpl implements IPadBusinessUGService {
    public static volatile PadBusinessUGServiceImpl LIZ;

    public static PadBusinessUGServiceImpl LJ() {
        if (LIZ == null) {
            synchronized (PadBusinessUGServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PadBusinessUGServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IPadBusinessUGService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadBusinessUGService.class, false);
        if (serviceFromMap != null) {
            return (IPadBusinessUGService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.ug.IPadBusinessUGService
    public final boolean LIZ() {
        if (C0IIG.LIZ()) {
            C109X.LIZ("PadBusinessUGService", "in pad mode,pad orientation_landscape");
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.ug.IPadBusinessUGService
    public final boolean LIZIZ(Function0<Boolean> isLiveShareType) {
        Intrinsics.checkNotNullParameter(isLiveShareType, "isLiveShareType");
        if (C0IIG.LIZ()) {
            C109X.LIZ("PadBusinessUGService", "in pad mode,judge is Live type");
            return isLiveShareType.invoke().booleanValue();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.ug.IPadBusinessUGService
    public final int LIZJ(int i, int i2, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C0IIG.LIZ()) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            int i3 = DuxWindowAdaptManager.LJI(null).LIZLLL - i2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("in pad mode,dialogHeight = ");
            sb.append(i3);
            sb.append(",normalDialogHeight = ");
            sb.append(i);
            C109X.LIZ("PadBusinessUGService", StringBuilderCache.release(sb));
            return i3;
        }
        return i;
    }
}
