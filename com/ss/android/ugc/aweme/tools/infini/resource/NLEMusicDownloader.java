package com.ss.android.ugc.aweme.tools.infini.resource;

import X.C2317371Fga;
import X.InterfaceC708840RkV;
import X.InterfaceC708860RkX;
import Y.AConsumerS103S0100000_16;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS98S1200000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class NLEMusicDownloader implements InterfaceC708860RkX {
    public NLEMusicDownloader(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
    }

    @Override // X.InterfaceC708860RkX
    public final void LIZ(String str, InterfaceC708840RkV interfaceC708840RkV) {
        if (str == null) {
            return;
        }
        C2317371Fga.LJII.queryMusicById(str).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS98S1200000_16(interfaceC708840RkV, this, str, 33), 67));
    }
}
