package com.ss.android.ugc.gamora.editor.dialog;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.shortvideo.savelocal.SaveLocalPermissionCheckerApi;
import com.ss.android.ugc.gamora.editor.toolbar.util.CheckStoragePermissionKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SaveLocalPermissionCheckerImpl implements SaveLocalPermissionCheckerApi {
    public static volatile SaveLocalPermissionCheckerImpl LIZ;

    public static SaveLocalPermissionCheckerImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (SaveLocalPermissionCheckerImpl.class) {
                if (LIZ == null) {
                    LIZ = new SaveLocalPermissionCheckerImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.savelocal.SaveLocalPermissionCheckerApi
    public final void LIZ(FragmentActivity activity, Function0<Unit> onGrantedAction, Function0<Unit> onDeniedAction, Function0<Unit> onForbiddenAction) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onGrantedAction, "onGrantedAction");
        Intrinsics.checkNotNullParameter(onDeniedAction, "onDeniedAction");
        Intrinsics.checkNotNullParameter(onForbiddenAction, "onForbiddenAction");
        CheckStoragePermissionKt.LIZ(activity, new ALambdaS849S0100000_18(onGrantedAction, (Function0<Unit>) 931), new ALambdaS529S0200000_4(activity, (FragmentActivity) onDeniedAction, (Function0<Unit>) 107), new ALambdaS543S0200000_18(activity, (FragmentActivity) onForbiddenAction, (Function0<Unit>) 114));
    }
}
