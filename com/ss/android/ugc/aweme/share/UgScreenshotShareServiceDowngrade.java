package com.ss.android.ugc.aweme.share;

import X.InterfaceC1081140e8D;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class UgScreenshotShareServiceDowngrade implements IUgScreenshotShareService {
    @Override // com.ss.android.ugc.aweme.share.IUgScreenshotShareService
    public final IScreenshotCommonModel LIZ(FragmentActivity activity, Fragment fragment, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.share.IUgScreenshotShareService
    public final IScreenshotAction LIZIZ(IScreenshotCommonModel model, InterfaceC1081140e8D channelKey, Function1<? super Integer, Unit> cb) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(cb, "cb");
        return null;
    }
}
