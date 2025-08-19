package com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.firego;

import X.C1726280uul;
import X.InterfaceC1297880jln;
import android.view.ViewStub;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.sdk.firego.IIMFireGoService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class IMFireGoImpl implements IIMFireGoService {
    public static volatile IMFireGoImpl LIZ;

    public static IMFireGoImpl LIZJ() {
        if (LIZ == null) {
            synchronized (IMFireGoImpl.class) {
                if (LIZ == null) {
                    LIZ = new IMFireGoImpl();
                }
            }
        }
        return LIZ;
    }

    public static IIMFireGoService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMFireGoService.class, false);
        if (serviceFromMap != null) {
            return (IIMFireGoService) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.firego.IIMFireGoService
    public final InterfaceC1297880jln LIZ(FragmentActivity owner, ViewStub viewStub) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        return new C1726280uul(owner, viewStub);
    }
}
