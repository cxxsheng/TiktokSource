package com.ss.android.ugc.aweme.share;

import X.InterfaceC1081140e8D;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes38.dex */
public interface IUgScreenshotShareService {
    IScreenshotCommonModel LIZ(FragmentActivity fragmentActivity, Fragment fragment, SharePackage sharePackage);

    IScreenshotAction LIZIZ(IScreenshotCommonModel iScreenshotCommonModel, InterfaceC1081140e8D interfaceC1081140e8D, Function1<? super Integer, Unit> function1);
}
