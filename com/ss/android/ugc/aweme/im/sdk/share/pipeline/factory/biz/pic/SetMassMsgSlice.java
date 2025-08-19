package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.pic;

import X.AbstractC1845090y0O;
import X.C1847130y3g;
import X.C579520MhP;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SetMassMsgSlice extends AbstractC1845090y0O<StoryPictureContent> {
    public static volatile SetMassMsgSlice LIZIZ;

    public static SetMassMsgSlice LJFF() {
        if (LIZIZ == null) {
            synchronized (SetMassMsgSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SetMassMsgSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return input.LIZ instanceof StoryPictureContent;
    }

    @Override // X.AbstractC1845090y0O
    public final void LJ(C579520MhP<StoryPictureContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        ((StoryPictureContent) input.LIZ).setMassMsg(1);
    }
}
