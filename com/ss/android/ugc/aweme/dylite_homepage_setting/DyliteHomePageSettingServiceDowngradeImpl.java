package com.ss.android.ugc.aweme.dylite_homepage_setting;

import X.C18F3;
import android.content.Context;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.ss.android.ugc.MonsterSingleTon;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DyliteHomePageSettingServiceDowngradeImpl implements IDyliteHomePageSettingService {
    public static volatile DyliteHomePageSettingServiceDowngradeImpl LIZ;

    public static DyliteHomePageSettingServiceDowngradeImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (DyliteHomePageSettingServiceDowngradeImpl.class) {
                if (LIZ == null) {
                    LIZ = new DyliteHomePageSettingServiceDowngradeImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.dylite_homepage_setting.IDyliteHomePageSettingService
    public final boolean isOpen() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.dylite_homepage_setting.IDyliteHomePageSettingService
    public final void notifySettingButtonClick() {
    }

    @Override // com.ss.android.ugc.aweme.dylite_homepage_setting.IDyliteHomePageSettingService
    public final void notifySettingButtonShow(CommonItemView commonItemView) {
    }

    @Override // com.ss.android.ugc.aweme.dylite_homepage_setting.IDyliteHomePageSettingService
    public final void notifySettingDialogEditUpload(boolean z, String str, String str2) {
    }

    @Override // com.ss.android.ugc.aweme.dylite_homepage_setting.IDyliteHomePageSettingService
    public final void openDyliteHomePageSetting(Context context) {
    }

    @Override // com.ss.android.ugc.aweme.dylite_homepage_setting.IDyliteHomePageSettingService
    public final Disposable requestLuckyBagPopup(String luckyBagLoc, Function1<? super C18F3, Unit> onSuccess, Function1<? super String, Unit> onFailed) {
        Intrinsics.checkNotNullParameter(luckyBagLoc, "luckyBagLoc");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.dylite_homepage_setting.IDyliteHomePageSettingService
    public final Disposable uploadLuckyBagPosition(String str, String luckyBagLoc, Function0<Unit> onSuccess, Function1<? super String, Unit> onFailed) {
        Intrinsics.checkNotNullParameter(luckyBagLoc, "luckyBagLoc");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        return null;
    }

    public static IDyliteHomePageSettingService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDyliteHomePageSettingService.class, false);
        if (serviceFromMap != null) {
            return (IDyliteHomePageSettingService) serviceFromMap;
        }
        return LIZIZ();
    }
}
