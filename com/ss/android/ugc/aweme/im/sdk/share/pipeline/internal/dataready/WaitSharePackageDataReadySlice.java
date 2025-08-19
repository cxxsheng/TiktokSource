package com.ss.android.ugc.aweme.im.sdk.share.pipeline.internal.dataready;

import X.C1847130y3g;
import X.C579520MhP;
import X.C579970Mi8;
import X.InterfaceC2397151Ily;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class WaitSharePackageDataReadySlice implements ParserSliceFactory<BaseContent> {
    public static volatile WaitSharePackageDataReadySlice LIZ;

    public static WaitSharePackageDataReadySlice LJ() {
        if (LIZ == null) {
            synchronized (WaitSharePackageDataReadySlice.class) {
                if (LIZ == null) {
                    LIZ = new WaitSharePackageDataReadySlice();
                }
            }
        }
        return LIZ;
    }

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<SharePackage, C579520MhP<BaseContent>> LIZLLL() {
        return C579970Mi8.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return !input.getExtras().getBoolean("data_ready", true);
    }
}
