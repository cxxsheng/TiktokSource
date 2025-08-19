package com.ss.android.ugc.aweme.dylite_homepage_setting;

import X.C18F3;
import android.content.Context;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes40.dex */
public interface IDyliteHomePageSettingService {
    boolean isOpen();

    void notifySettingButtonClick();

    void notifySettingButtonShow(CommonItemView commonItemView);

    void notifySettingDialogEditUpload(boolean z, String str, String str2);

    void openDyliteHomePageSetting(Context context);

    Disposable requestLuckyBagPopup(String str, Function1<? super C18F3, Unit> function1, Function1<? super String, Unit> function12);

    Disposable uploadLuckyBagPosition(String str, String str2, Function0<Unit> function0, Function1<? super String, Unit> function1);
}
