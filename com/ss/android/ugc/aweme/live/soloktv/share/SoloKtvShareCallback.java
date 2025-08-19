package com.ss.android.ugc.aweme.live.soloktv.share;

import com.ss.android.ugc.aweme.im.service.share.callback.IImFetchBulletDataCallback;
import com.ss.android.ugc.aweme.live.soloktv.share.PersonalKaraokeStationSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class SoloKtvShareCallback implements IImFetchBulletDataCallback {
    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImFetchBulletDataCallback
    public final void onDataNotReady(SharePackage unreadySharePackage, Function1<? super SharePackage, Unit> onDataReady) {
        Intrinsics.checkNotNullParameter(unreadySharePackage, "unreadySharePackage");
        Intrinsics.checkNotNullParameter(onDataReady, "onDataReady");
        PersonalKaraokeStationSharePackage.Companion.LIZ(unreadySharePackage.getExtras(), new ALambdaS489S0200000_16((Function1) onDataReady, (Function1<? super SharePackage, Unit>) unreadySharePackage, (SharePackage) 87));
    }
}
