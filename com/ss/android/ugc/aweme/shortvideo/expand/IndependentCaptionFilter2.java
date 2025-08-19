package com.ss.android.ugc.aweme.shortvideo.expand;

import X.C2268221DjV;
import android.app.Activity;
import android.app.Application;
import android.text.InputFilter;
import android.text.Spanned;
import android.widget.EditText;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.CreateEnableLimitImagePublishTextCount;
import com.ss.android.ugc.aweme.shortvideo.experiment.ImagesCaptionMaxLength;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class IndependentCaptionFilter2 implements InputFilter {
    public final int a;
    public final Lazy b;

    public IndependentCaptionFilter2(int i, Function0<? extends EditText> associatedEditTextGetter) {
        Intrinsics.checkNotNullParameter(associatedEditTextGetter, "associatedEditTextGetter");
        this.a = i;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(associatedEditTextGetter, (Function0<Unit>) 83));
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        int length;
        int iMin = Math.min(this.a - ((EditText) this.b.getValue()).getText().length(), ImagesCaptionMaxLength.LIZ());
        if (spanned != null) {
            length = spanned.length();
        } else {
            length = 0;
        }
        int i5 = iMin - (length - (i4 - i3));
        Activity currentActivity = ApplicationHolder.getCurrentActivity();
        if (currentActivity != null && i5 < i2 - i) {
            if (iMin != ImagesCaptionMaxLength.LIZ()) {
                if (CreateEnableLimitImagePublishTextCount.LIZ()) {
                    Application applicationLIZIZ = C2268221DjV.LIZIZ();
                    String string = currentActivity.getString(R.string.__res_0x7f117ac3);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(this.a)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    CreativeStyleToastFactory.LIZLLL(applicationLIZIZ, str, CreativeStyleToastFactory.ToastScene.PUBLISH);
                } else {
                    Application applicationLIZIZ2 = C2268221DjV.LIZIZ();
                    String string2 = currentActivity.getString(R.string.__res_0x7f117ac2);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String str2 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(this.a)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    CreativeStyleToastFactory.LIZLLL(applicationLIZIZ2, str2, CreativeStyleToastFactory.ToastScene.PUBLISH);
                }
            } else {
                Application applicationLIZIZ3 = C2268221DjV.LIZIZ();
                String string3 = currentActivity.getString(R.string.__res_0x7f112c1d);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String str3 = String.format(string3, Arrays.copyOf(new Object[]{Integer.valueOf(ImagesCaptionMaxLength.LIZ())}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                CreativeStyleToastFactory.LIZLLL(applicationLIZIZ3, str3, CreativeStyleToastFactory.ToastScene.PUBLISH);
            }
        }
        if (i5 <= 0) {
            return "";
        }
        if (i5 >= i2 - i) {
            return null;
        }
        int i6 = i5 + i;
        Intrinsics.checkNotNull(charSequence);
        if (Character.isHighSurrogate(charSequence.charAt(i6 - 1)) && i6 - 1 == i) {
            return "";
        }
        return charSequence.subSequence(i, i6);
    }
}
