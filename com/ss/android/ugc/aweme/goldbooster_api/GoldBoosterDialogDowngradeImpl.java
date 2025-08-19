package com.ss.android.ugc.aweme.goldbooster_api;

import X.C0WJ2;
import android.app.Activity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.goldbooster_api.model.DialogCloseWay;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class GoldBoosterDialogDowngradeImpl implements IGoldBoosterDialog {
    public static volatile GoldBoosterDialogDowngradeImpl LIZ;

    public static GoldBoosterDialogDowngradeImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (GoldBoosterDialogDowngradeImpl.class) {
                if (LIZ == null) {
                    LIZ = new GoldBoosterDialogDowngradeImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog
    public final C0WJ2 getCurrentDialogInfo() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog
    public final Object getPublishPermissionDialogExtConfig() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog
    public final void mobClickFailureEvent(String str, String str2, String failureReason, C0WJ2 dialogInfo) {
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        Intrinsics.checkNotNullParameter(dialogInfo, "dialogInfo");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog
    public final void mobClickSuccessEvent(String str, String toPosition, C0WJ2 dialogInfo) {
        Intrinsics.checkNotNullParameter(toPosition, "toPosition");
        Intrinsics.checkNotNullParameter(dialogInfo, "dialogInfo");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog
    public final void mobCloseEvent(DialogCloseWay closeWay, C0WJ2 dialogInfo) {
        Intrinsics.checkNotNullParameter(closeWay, "closeWay");
        Intrinsics.checkNotNullParameter(dialogInfo, "dialogInfo");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog
    public final void mobRequestFailureEvent(Integer num, String str, String str2, C0WJ2 dialogInfo, boolean z) {
        Intrinsics.checkNotNullParameter(dialogInfo, "dialogInfo");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog
    public final void mobRequestSuccessEvent(long j, Integer num, String str, String str2, C0WJ2 dialogInfo, boolean z) {
        Intrinsics.checkNotNullParameter(dialogInfo, "dialogInfo");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog
    public final void mobResourceFailureEvent(String failureReason, String str, C0WJ2 dialogInfo) {
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        Intrinsics.checkNotNullParameter(dialogInfo, "dialogInfo");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog
    public final void mobResourceSuccessEvent(long j, String str, C0WJ2 dialogInfo) {
        Intrinsics.checkNotNullParameter(dialogInfo, "dialogInfo");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog
    public final void mobShowFailureEvent(String failureReason, C0WJ2 dialogInfo, boolean z) {
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        Intrinsics.checkNotNullParameter(dialogInfo, "dialogInfo");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog
    public final void mobShowSuccessEvent(C0WJ2 dialogInfo, Integer num, boolean z) {
        Intrinsics.checkNotNullParameter(dialogInfo, "dialogInfo");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog
    public final void mobTriggerEvent(String str, C0WJ2 dialogInfo, boolean z) {
        Intrinsics.checkNotNullParameter(dialogInfo, "dialogInfo");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog
    public final void tryShowRetentionDialog(Activity activity, int i, String str, String str2, Function1<? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    public static IGoldBoosterDialog LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGoldBoosterDialog.class, false);
        if (serviceFromMap != null) {
            return (IGoldBoosterDialog) serviceFromMap;
        }
        return LIZIZ();
    }
}
