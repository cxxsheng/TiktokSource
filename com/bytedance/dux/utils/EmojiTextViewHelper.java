package com.bytedance.dux.utils;

import X.C2233451CMy;
import android.text.InputFilter;
import android.widget.TextView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class EmojiTextViewHelper {
    public final TextView LIZ;
    public boolean LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public EmojiLoadCallbackImpl LJ;
    public final Lazy LJFF;

    public final C2233451CMy LIZ() {
        return (C2233451CMy) this.LJFF.getValue();
    }

    public final void LIZJ(boolean z) {
        this.LIZIZ = z;
        TextView textView = this.LIZ;
        textView.setFilters(LIZIZ(textView.getFilters()));
    }

    public EmojiTextViewHelper(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        this.LIZ = textView;
        this.LIZIZ = true;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(40));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 96));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 95));
    }

    public final InputFilter[] LIZIZ(InputFilter[] inputFilterArr) {
        if (inputFilterArr != null && ((Boolean) this.LIZLLL.getValue()).booleanValue()) {
            if (this.LIZIZ) {
                int length = inputFilterArr.length;
                if (!ArraysKt___ArraysKt.contains((C2233451CMy[]) inputFilterArr, LIZ())) {
                    int i = length + 1;
                    InputFilter[] inputFilterArr2 = new InputFilter[i];
                    for (int i2 = 0; i2 < i; i2++) {
                        inputFilterArr2[i2] = LIZ();
                    }
                    System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
                    return inputFilterArr2;
                }
            } else {
                int length2 = inputFilterArr.length;
                if (inputFilterArr.length != 0 && ArraysKt___ArraysKt.contains((C2233451CMy[]) inputFilterArr, LIZ())) {
                    int i3 = length2 - 1;
                    InputFilter[] inputFilterArr3 = new InputFilter[i3];
                    for (int i4 = 0; i4 < i3; i4++) {
                        inputFilterArr3[i4] = LIZ();
                    }
                    for (int i5 = 0; i5 < i3; i5++) {
                        if (!Intrinsics.areEqual(inputFilterArr[i5], LIZ())) {
                            inputFilterArr3[i5] = inputFilterArr[i5];
                        }
                    }
                    return inputFilterArr3;
                }
            }
        }
        return inputFilterArr;
    }
}
