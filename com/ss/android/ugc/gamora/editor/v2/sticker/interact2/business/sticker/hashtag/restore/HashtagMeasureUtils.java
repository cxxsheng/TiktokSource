package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtag.restore;

import android.view.View;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.hashtag.HashTagInteractStickerViewNew;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class HashtagMeasureUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(399));

    public static Pair LIZ(HashtagStruct struct, int i, int i2) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        Lazy lazy = LIZ;
        ((HashTagInteractStickerViewNew) lazy.getValue()).D1(struct);
        ((View) lazy.getValue()).measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
        return TuplesKt.to(Integer.valueOf(((View) lazy.getValue()).getMeasuredWidth()), Integer.valueOf(((View) lazy.getValue()).getMeasuredHeight()));
    }
}
