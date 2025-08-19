package com.ss.android.ugc.aweme.awemepaas_adapt.douyin;

import X.C1270840j4B;
import X.C21637319fM;
import X.C454070HkY;
import X.C788130Up6;
import X.InterfaceC1269790j2U;
import android.net.Uri;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemepaas_adapt.IMainFlavorService;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.service.HomepageComplexServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class DefaultMainFlavorService implements IMainFlavorService {
    public static volatile DefaultMainFlavorService LIZ;

    public static DefaultMainFlavorService LJIILJJIL() {
        if (LIZ == null) {
            synchronized (DefaultMainFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultMainFlavorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMainFlavorService
    public final void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMainFlavorService
    public final void LJFF() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMainFlavorService
    public final void LJIIIIZZ() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMainFlavorService
    public final void LJIIIZ() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMainFlavorService
    public final void LJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMainFlavorService
    public final void LJIIL() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMainFlavorService
    public final void LIZ() {
        C21637319fM.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMainFlavorService
    public final void preloadNitaView() {
        C21637319fM.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMainFlavorService
    public final void LIZIZ() {
        HomepageComplexServiceImpl.LIZ().LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMainFlavorService
    public final void initNotificationChannel() {
        C454070HkY.LIZ().initNotificationChannel();
    }

    public static IMainFlavorService LJIILIIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMainFlavorService.class, false);
        if (serviceFromMap != null) {
            return (IMainFlavorService) serviceFromMap;
        }
        return LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMainFlavorService
    public final boolean LIZLLL(MicroAppModel microAppModel) {
        return C1270840j4B.LIZ(microAppModel);
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMainFlavorService
    public final void LJI(AmeActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMainFlavorService
    public final void LJIIJJI(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMainFlavorService
    public final void LIZJ(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C788130Up6.LIZ.getClass();
        InterfaceC1269790j2U interfaceC1269790j2U = (InterfaceC1269790j2U) C788130Up6.LJFF(InterfaceC1269790j2U.class, lifecycleOwner);
        if (interfaceC1269790j2U != null) {
            interfaceC1269790j2U.PT();
        }
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMainFlavorService
    public final void LJII(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C788130Up6.LIZ.getClass();
        InterfaceC1269790j2U interfaceC1269790j2U = (InterfaceC1269790j2U) C788130Up6.LJFF(InterfaceC1269790j2U.class, lifecycleOwner);
        if (interfaceC1269790j2U != null) {
            interfaceC1269790j2U.SB0();
        }
    }
}
