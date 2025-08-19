package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.game;

import X.C1743640vMl;
import X.C1847130y3g;
import X.C579520MhP;
import X.C580100MiL;
import X.InterfaceC2397151Ily;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendSliceFactory;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GameSendSlice implements SendSliceFactory<BaseContent> {
    public static volatile GameSendSlice LIZ;

    public static GameSendSlice LJ() {
        if (LIZ == null) {
            synchronized (GameSendSlice.class) {
                if (LIZ == null) {
                    LIZ = new GameSendSlice();
                }
            }
        }
        return LIZ;
    }

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<C579520MhP<BaseContent>, C579520MhP<BaseContent>> LIZLLL() {
        return C580100MiL.LIZ(new InterfaceC2397151Ily<C579520MhP<BaseContent>, C579520MhP<BaseContent>>() { // from class: X.0MiJ
            @Override // X.InterfaceC2397151Ily
            public final Observable<C579520MhP<BaseContent>> LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                UIUtils.displayToast(C1740710vI2.LIZJ(), R.string.__res_0x7f114964);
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
        return Intrinsics.areEqual(shareContext.LIZJ.getItemType(), "game");
    }
}
