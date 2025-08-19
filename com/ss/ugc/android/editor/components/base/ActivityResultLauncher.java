package com.ss.ugc.android.editor.components.base;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.ss.ugc.android.editor.components.base.api.IAlbumService;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ActivityResultLauncher {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(441));

    public static List LIZ(FragmentActivity activity, Intent intent, Integer num) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IAlbumService iAlbumService = (IAlbumService) LIZ.getValue();
        if (iAlbumService != null) {
            return iAlbumService.LIZ(activity, intent);
        }
        return null;
    }
}
