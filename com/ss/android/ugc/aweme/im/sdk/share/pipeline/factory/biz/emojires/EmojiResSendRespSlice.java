package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.emojires;

import X.C1847130y3g;
import X.C1847620y4T;
import X.InterfaceC2397151Ily;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendRespSliceFactory;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class EmojiResSendRespSlice implements SendRespSliceFactory {
    public static volatile EmojiResSendRespSlice LIZ;

    public static EmojiResSendRespSlice LJ() {
        if (LIZ == null) {
            synchronized (EmojiResSendRespSlice.class) {
                if (LIZ == null) {
                    LIZ = new EmojiResSendRespSlice();
                }
            }
        }
        return LIZ;
    }

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<C1847620y4T, C1847620y4T> LIZLLL() {
        return new InterfaceC2397151Ily<C1847620y4T, C1847620y4T>() { // from class: X.0y4U
            @Override // X.InterfaceC2397151Ily
            public final Observable<C1847620y4T> LIZ(C1847620y4T c1847620y4T, C1847130y3g shareContext) {
                C1847620y4T input = c1847620y4T;
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                if (input.LIZJ) {
                    C1848800y6N.LJLJJL(shareContext.LIZJ, input.LIZIZ, null);
                } else {
                    C1848800y6N.LJLJJL(shareContext.LIZJ, null, Long.valueOf(C1754620veT.LJ(input.LIZIZ)));
                }
                Observable<C1847620y4T> observableJust = Observable.just(input);
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                return observableJust;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendRespSliceFactory
    public final boolean LIZIZ(C1847620y4T input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return Intrinsics.areEqual(shareContext.LIZJ.getItemType(), "emoji_resource");
    }
}
