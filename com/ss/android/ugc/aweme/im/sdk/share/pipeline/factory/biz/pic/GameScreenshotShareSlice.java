package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.pic;

import X.C1847130y3g;
import X.C579520MhP;
import X.InterfaceC2397151Ily;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.Observable;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GameScreenshotShareSlice extends StoryPictureSendOpt {
    public static volatile GameScreenshotShareSlice LIZIZ;

    public static GameScreenshotShareSlice LJIIIIZZ() {
        if (LIZIZ == null) {
            synchronized (GameScreenshotShareSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new GameScreenshotShareSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // X.AbstractC580110MiM
    public final InterfaceC2397151Ily<C579520MhP<StoryPictureContent>, C579520MhP<StoryPictureContent>> LJFF() {
        return new InterfaceC2397151Ily<C579520MhP<StoryPictureContent>, C579520MhP<StoryPictureContent>>() { // from class: X.0Min
            @Override // X.InterfaceC2397151Ily
            public final Observable<C579520MhP<StoryPictureContent>> LIZ(C579520MhP<StoryPictureContent> input, C1847130y3g shareContext) {
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                Observable<C579520MhP<StoryPictureContent>> observableJust = Observable.just(input);
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                return observableJust;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.pic.StoryPictureSendOpt, com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        if (Intrinsics.areEqual(shareContext.LIZJ.getItemType(), "pic")) {
            SharePackage.Companion.getClass();
            if (ArraysKt___ArraysKt.contains(SharePackage.miniProgramDesArr, shareContext.LIZJ.getDescription())) {
                return true;
            }
            return false;
        }
        return false;
    }
}
