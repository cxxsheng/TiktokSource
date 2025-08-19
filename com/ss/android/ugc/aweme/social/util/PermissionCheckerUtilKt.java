package com.ss.android.ugc.aweme.social.util;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.shortvideo.permission.AdoptStoragePermissionAboveR;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.utils.PermissionUtils;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PermissionCheckerUtilKt {
    public static final void LIZ(FragmentActivity context, Function0<Unit> onGrantedAction, final Function0<Unit> onDeniedAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onGrantedAction, "onGrantedAction");
        Intrinsics.checkNotNullParameter(onDeniedAction, "onDeniedAction");
        if (!AdoptStoragePermissionAboveR.LIZ() && !CreativePermissionManager.LJFF(9, context)) {
            PermissionUtils.LIZLLL(context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 9, new ALambdaS849S0100000_18(onGrantedAction, (Function0<Unit>) 325), new ALambdaS895S0100000_11(onDeniedAction, 97), new Function2<Bundle, List<? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.social.util.PermissionCheckerUtilKt$checkStoragePermission$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle, List<? extends String> list) {
                    Intrinsics.checkNotNullParameter(list, "<unused var>");
                    onDeniedAction.invoke();
                    return Unit.INSTANCE;
                }
            });
        } else {
            onGrantedAction.invoke();
        }
    }
}
