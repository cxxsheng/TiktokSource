package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.web;

import X.C1743640vMl;
import X.C1847130y3g;
import X.C579520MhP;
import X.C580100MiL;
import X.InterfaceC2397151Ily;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendSliceFactory;
import com.ss.android.ugc.aweme.im.service.share.ImWebSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class WebSendSlice implements SendSliceFactory<BaseContent> {
    public static volatile WebSendSlice LIZ;

    public static WebSendSlice LJ() {
        if (LIZ == null) {
            synchronized (WebSendSlice.class) {
                if (LIZ == null) {
                    LIZ = new WebSendSlice();
                }
            }
        }
        return LIZ;
    }

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<C579520MhP<BaseContent>, C579520MhP<BaseContent>> LIZLLL() {
        return C580100MiL.LIZ(new InterfaceC2397151Ily<C579520MhP<BaseContent>, C579520MhP<BaseContent>>() { // from class: X.0MiK
            @Override // X.InterfaceC2397151Ily
            public final Observable<C579520MhP<BaseContent>> LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                SharePackage sharePackage = shareContext.LIZJ;
                Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.share.ImWebSharePackage");
                if (((ImWebSharePackage) sharePackage).b) {
                    return C1847140y3h.LIZ.LIZ(input, shareContext);
                }
                Observable<C579520MhP<BaseContent>> observableJust = Observable.just(input);
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                return observableJust;
            }
        }, C1743640vMl.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        if (Intrinsics.areEqual(shareContext.LIZJ.getItemType(), "web") && (shareContext.LIZJ instanceof ImWebSharePackage)) {
            return true;
        }
        return false;
    }
}
