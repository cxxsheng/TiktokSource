package com.ss.android.ugc.aweme.tools.live.sticker.interceptor;

import X.C0RQX;
import X.C0RVK;
import X.C700680RTr;
import X.C701270RVy;
import X.InterfaceC692370Qz2;
import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.sticker.dispatcher.inteceptor.InterceptResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class StickerCheckStoragePermissionInterceptor implements InterfaceC692370Qz2 {
    public final FragmentActivity LIZ;

    public StickerCheckStoragePermissionInterceptor(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
    }

    @Override // X.InterfaceC692370Qz2
    public final <T> InterceptResult LIZ(C0RVK<T> request) {
        Effect effect;
        Intrinsics.checkNotNullParameter(request, "request");
        if ((request instanceof C700680RTr) && (effect = ((C700680RTr) request).LIZ) != null) {
            boolean zLIZJ = C701270RVy.LIZJ(effect);
            boolean zLJIJ = C0RQX.LJIJ(effect);
            if (zLIZJ || zLJIJ) {
                List listLJII = CreativePermissionManager.LJII(this.LIZ, 23);
                if (Build.VERSION.SDK_INT >= 34 && !((ArrayList) listLJII).contains("android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
                    return new InterceptResult(false, null);
                }
                ArrayList arrayList = (ArrayList) listLJII;
                if (arrayList.isEmpty()) {
                    return new InterceptResult(false, null);
                }
                CreativePermissionManager.LJJII(this.LIZ, (String[]) arrayList.toArray(new String[0]), 23, AFLambdaS356S0000000_4.get$arr$(614), AFLambdaS356S0000000_4.get$arr$(615), new ALambdaS482S0200000_9(listLJII, (List<String>) this, (StickerCheckStoragePermissionInterceptor) 257));
                return new InterceptResult(true, null);
            }
        }
        return new InterceptResult(false, null);
    }
}
