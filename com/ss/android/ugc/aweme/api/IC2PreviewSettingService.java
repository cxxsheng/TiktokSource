package com.ss.android.ugc.aweme.api;

import android.content.Context;
import com.ss.android.ugc.aweme.setting.ui.ShowC2HomePageClickEntrySettingDialog;
import com.ss.android.ugc.aweme.setting.ui.ShowC2PreviewEntrySettingDialog;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes14.dex */
public interface IC2PreviewSettingService {
    boolean LIZ();

    ShowC2HomePageClickEntrySettingDialog LIZIZ(Context context, boolean z, boolean z2, String str, Function2 function2);

    boolean LIZJ();

    ShowC2PreviewEntrySettingDialog LIZLLL(Context context, boolean z, Function1 function1);

    String getSetting();

    boolean isOpen();
}
