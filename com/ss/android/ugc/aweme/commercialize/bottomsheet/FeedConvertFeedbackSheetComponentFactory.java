package com.ss.android.ugc.aweme.commercialize.bottomsheet;

import X.C146D;
import com.ss.android.ugc.aweme.ad.feed.bottomsheet.IFeedConvertFeedbackSheetFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedConvertFeedbackSheetComponentFactory implements IFeedConvertFeedbackSheetFactory {
    public static volatile FeedConvertFeedbackSheetComponentFactory LIZ;

    public static FeedConvertFeedbackSheetComponentFactory LIZIZ() {
        if (LIZ == null) {
            synchronized (FeedConvertFeedbackSheetComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new FeedConvertFeedbackSheetComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.bottomsheet.IFeedConvertFeedbackSheetFactory
    public final FeedConvertFeedbackSheetComponent LIZ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new FeedConvertFeedbackSheetComponent(provider);
    }
}
