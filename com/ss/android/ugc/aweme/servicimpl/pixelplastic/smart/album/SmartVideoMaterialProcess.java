package com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.album;

import X.AbstractC677400Qat;
import X.C1879620yu5;
import X.C1879630yu6;
import X.C421990GZu;
import X.C677380Qar;
import X.C677390Qas;
import X.C703450Rbo;
import X.C756170Tee;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.album.importpipeline.Tarot;
import com.ss.android.ugc.aweme.album.importpipeline.TarotV2;
import com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes9.dex */
public final class SmartVideoMaterialProcess {
    public final Tarot LIZ;
    public final TarotV2 LIZIZ;

    public SmartVideoMaterialProcess(Tarot tarot, TarotV2 tarotV2) {
        this.LIZ = tarot;
        this.LIZIZ = tarotV2;
    }

    public final void LIZIZ(List<? extends MediaModel> selectMediaModel, Function2<? super List<C756170Tee>, ? super String, Unit> callBack) {
        Intrinsics.checkNotNullParameter(selectMediaModel, "selectMediaModel");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SmartVideoMaterialProcess$materialTarotTask$1(selectMediaModel, this, callBack, null), 2, null);
    }

    public static C756170Tee LIZ(C1879630yu6 c1879630yu6, LivePhotoMode livePhotoMode) {
        C1879620yu5 c1879620yu5LJI;
        int i;
        AbstractC677400Qat abstractC677400Qat;
        C703450Rbo c703450Rbo = c1879630yu6.LJI().LJII;
        if (c703450Rbo != null) {
            if (AlbumChangeLivePhotoState.LIZ() && livePhotoMode == LivePhotoMode.STATIC) {
                if (c703450Rbo != null) {
                    c1879620yu5LJI = c703450Rbo.LIZ;
                    if (c1879620yu5LJI == null) {
                    }
                }
                c1879620yu5LJI = c1879630yu6.LJI();
            } else {
                if (c703450Rbo != null) {
                    c1879620yu5LJI = c703450Rbo.LIZIZ;
                    if (c1879620yu5LJI == null) {
                    }
                }
                c1879620yu5LJI = c1879630yu6.LJI();
            }
        } else {
            c1879620yu5LJI = c1879630yu6.LJI();
        }
        String strLIZ = C421990GZu.LIZ(c1879630yu6.LIZ.LIZ);
        String str = c1879620yu5LJI.LIZ;
        if (str == null) {
            str = "";
        }
        int i2 = c1879620yu5LJI.LIZLLL;
        int i3 = c1879620yu5LJI.LJ;
        boolean z = c1879620yu5LJI.LJFF;
        if (!z) {
            i = (int) c1879620yu5LJI.LIZJ;
        } else {
            i = 5000;
        }
        if (!z) {
            abstractC677400Qat = C677390Qas.LIZ;
        } else {
            abstractC677400Qat = C677380Qar.LIZ;
        }
        return new C756170Tee(strLIZ, str, false, i2, i3, i, c1879630yu6.LJI().LIZIZ.LIZLLL, abstractC677400Qat, null, null, 6408);
    }
}
