package com.ss.android.ugc.aweme.im.sdk.abtest;

import android.os.Build;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumRefactorExp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@ABKey("im_media_album_uri_opt_key")
/* loaded from: classes6.dex */
public final class ImMediaAlbumExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(302));

    public static boolean LIZ() {
        if (!ImAlbumRefactorExp.LIZ()) {
            Lazy lazy = ImMediaAlbumVersionExperiment.LIZ;
            if (Build.VERSION.SDK_INT < ((Number) ImMediaAlbumVersionExperiment.LIZ.getValue()).intValue()) {
                return false;
            }
            return true;
        }
        return true;
    }
}
