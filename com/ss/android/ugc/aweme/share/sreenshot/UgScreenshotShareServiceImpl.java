package com.ss.android.ugc.aweme.share.sreenshot;

import X.C20655915lS;
import X.InterfaceC1081140e8D;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.share.IScreenshotAction;
import com.ss.android.ugc.aweme.share.IScreenshotCommonModel;
import com.ss.android.ugc.aweme.share.IUgScreenshotShareService;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class UgScreenshotShareServiceImpl implements IUgScreenshotShareService {
    public static volatile UgScreenshotShareServiceImpl LIZ;

    public static UgScreenshotShareServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (UgScreenshotShareServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new UgScreenshotShareServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.share.IUgScreenshotShareService
    public final IScreenshotCommonModel LIZ(FragmentActivity activity, Fragment fragment, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!(sharePackage instanceof AwemeSharePackage)) {
            return null;
        }
        return new C20655915lS(activity, fragment, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.share.IUgScreenshotShareService
    public final IScreenshotAction LIZIZ(IScreenshotCommonModel model, InterfaceC1081140e8D channelKey, Function1<? super Integer, Unit> cb) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(cb, "cb");
        if (!(model instanceof C20655915lS)) {
            return null;
        }
        return new ScreenshotAction((C20655915lS) model, channelKey, cb);
    }
}
