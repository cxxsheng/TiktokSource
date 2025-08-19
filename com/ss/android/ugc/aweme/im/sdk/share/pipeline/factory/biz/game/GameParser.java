package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.game;

import X.AbstractC579110Mgk;
import X.C1847130y3g;
import X.C579520MhP;
import X.InterfaceC2397151Ily;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMiniAppContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GameParser implements ParserSliceFactory<ShareMiniAppContent> {
    public static volatile GameParser LIZ;

    public static GameParser LJ() {
        if (LIZ == null) {
            synchronized (GameParser.class) {
                if (LIZ == null) {
                    LIZ = new GameParser();
                }
            }
        }
        return LIZ;
    }

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<SharePackage, C579520MhP<ShareMiniAppContent>> LIZLLL() {
        return new AbstractC579110Mgk<ShareMiniAppContent>() { // from class: X.0Mgo
            @Override // X.AbstractC579110Mgk
            public final BaseContent LJ(SharePackage input, C1847130y3g shareContext) {
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                ShareMiniAppContent shareMiniAppContentFromSharePackage = ShareMiniAppContent.fromSharePackage(input);
                Intrinsics.checkNotNullExpressionValue(shareMiniAppContentFromSharePackage, "fromSharePackage(...)");
                return shareMiniAppContentFromSharePackage;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage sharePackage, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return Intrinsics.areEqual("game", sharePackage.getItemType());
    }
}
