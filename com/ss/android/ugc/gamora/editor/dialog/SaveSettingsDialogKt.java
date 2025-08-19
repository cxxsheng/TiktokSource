package com.ss.android.ugc.gamora.editor.dialog;

import X.C0SA7;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.gamora.editor.toolbar.util.CheckStoragePermissionKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SaveSettingsDialogKt {
    public static final void LIZIZ(FragmentActivity activity, Function0<Unit> onGrantedAction) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onGrantedAction, "onGrantedAction");
        CheckStoragePermissionKt.LIZ(activity, new ALambdaS849S0100000_18(onGrantedAction, (Function0<Unit>) 932), new ALambdaS843S0100000_12(activity, 376), new ALambdaS849S0100000_18(activity, 933));
    }

    public static final void LIZ(FragmentActivity activity, C0SA7 mobParam, Function0<Unit> onGrantedAction) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        Intrinsics.checkNotNullParameter(onGrantedAction, "onGrantedAction");
        if (mobParam.LIZIZ == 68) {
            if (Intrinsics.areEqual(mobParam.LIZ, "slideshow")) {
                VideoEditPageMobHelper.LJJZZIII(mobParam.LIZJ);
            } else {
                VideoEditPageMobHelper.LJJLL(mobParam.LIZJ);
            }
        } else {
            VideoEditPageMobHelper.LLIFFJFJJ(mobParam);
        }
        CheckStoragePermissionKt.LIZ(activity, new ALambdaS849S0100000_18(onGrantedAction, (Function0<Unit>) 934), new ALambdaS843S0100000_12(activity, 377), new ALambdaS849S0100000_18(activity, 935));
    }
}
