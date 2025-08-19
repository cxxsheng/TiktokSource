package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.pic;

import X.AbstractC1744010vNM;
import X.AbstractC580110MiM;
import X.C1847130y3g;
import X.C579520MhP;
import X.C580350Mik;
import X.InterfaceC2397151Ily;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StoryPictureSend extends AbstractC580110MiM<StoryPictureContent> {
    public static volatile StoryPictureSend LIZ;

    public static StoryPictureSend LJII() {
        if (LIZ == null) {
            synchronized (StoryPictureSend.class) {
                if (LIZ == null) {
                    LIZ = new StoryPictureSend();
                }
            }
        }
        return LIZ;
    }

    @Override // X.AbstractC580110MiM
    public final InterfaceC2397151Ily<C579520MhP<StoryPictureContent>, C579520MhP<StoryPictureContent>> LJI() {
        return new AbstractC1744010vNM<StoryPictureContent>() { // from class: X.0Mih
            @Override // X.AbstractC1744010vNM
            public final void LJ(BaseContent baseContent, UrlModel urlModel) {
                StoryPictureContent t2 = (StoryPictureContent) baseContent;
                Intrinsics.checkNotNullParameter(t2, "t");
                Intrinsics.checkNotNullParameter(urlModel, "urlModel");
                t2.setUrl((EncryptUrlModel) urlModel);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        T t2 = input.LIZ;
        if ((t2 instanceof StoryPictureContent) && C580350Mik.LIZ(t2)) {
            return true;
        }
        return false;
    }
}
