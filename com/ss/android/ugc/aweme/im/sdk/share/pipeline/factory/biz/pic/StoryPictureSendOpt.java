package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.pic;

import X.AbstractC580110MiM;
import X.C1847130y3g;
import X.C579520MhP;
import X.C580350Mik;
import X.C580360Mil;
import X.C580370Mim;
import X.InterfaceC2397151Ily;
import Y.AOSubscribeS374S0200000_34;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class StoryPictureSendOpt extends AbstractC580110MiM<StoryPictureContent> {
    public static volatile StoryPictureSendOpt LIZ;

    public static StoryPictureSendOpt LJII() {
        if (LIZ == null) {
            synchronized (StoryPictureSendOpt.class) {
                if (LIZ == null) {
                    LIZ = new StoryPictureSendOpt();
                }
            }
        }
        return LIZ;
    }

    @Override // X.AbstractC580110MiM
    public final InterfaceC2397151Ily<C579520MhP<StoryPictureContent>, C579520MhP<StoryPictureContent>> LJI() {
        return new MonitorPipeLine<C579520MhP<StoryPictureContent>, C579520MhP<StoryPictureContent>>() { // from class: X.0Mij
            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            public final String LIZIZ() {
                return "image_upload_opt";
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            public final Observable<C579520MhP<StoryPictureContent>> LIZLLL(C579520MhP<StoryPictureContent> c579520MhP, C1847130y3g shareContext) {
                C579520MhP<StoryPictureContent> input = c579520MhP;
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                Observable<C579520MhP<StoryPictureContent>> observableCreate = Observable.create(new AOSubscribeS374S0200000_34(shareContext, input, 1));
                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                return observableCreate;
            }
        };
    }

    @Override // X.AbstractC580110MiM
    public final InterfaceC2397151Ily<C579520MhP<StoryPictureContent>, C579520MhP<StoryPictureContent>> LJ() {
        C580360Mil c580360Mil = new C580370Mim<Object>() { // from class: X.0Mil
        };
        Intrinsics.checkNotNull(c580360Mil, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.PipeLine<com.ss.android.ugc.aweme.im.sdk.share.pipeline.ShareContent<com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent>, com.ss.android.ugc.aweme.im.sdk.share.pipeline.ShareContent<com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent>>");
        return c580360Mil;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendSliceFactory
    public boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        T t2 = input.LIZ;
        if ((t2 instanceof StoryPictureContent) && C580350Mik.LIZ(t2)) {
            return true;
        }
        return false;
    }
}
