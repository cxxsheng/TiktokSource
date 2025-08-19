package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@ABKey("im_album_data_refactor")
/* loaded from: classes6.dex */
public final class ImAlbumRefactorExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(173));

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static boolean LIZIZ() {
        if (LIZ() && ImMediaDataSetting.LIZIZ().LJII()) {
            return true;
        }
        return false;
    }
}
