package com.bytedance.dux.utils;

import android.widget.EditText;
import com.bytedance.dux.api.IDuxEmojiService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class EmojiEditTextHelper {
    public final EditText LIZ;
    public boolean LIZIZ;
    public EmojiLoadCallbackImpl LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    public final IDuxEmojiService LIZ() {
        return (IDuxEmojiService) this.LIZLLL.getValue();
    }

    public EmojiEditTextHelper(EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        this.LIZ = editText;
        this.LIZIZ = true;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(38));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 93));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 94));
    }
}
