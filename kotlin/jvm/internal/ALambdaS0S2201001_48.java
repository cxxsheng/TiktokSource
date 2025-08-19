package kotlin.jvm.internal;

import android.graphics.drawable.Drawable;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.FacialState;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public class ALambdaS0S2201001_48 extends Lambda implements Function1 {
    public final int $t;
    public float f5;
    public int i4;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2201001_48 aLambdaS0S2201001_48, Object obj) {
        FacialState setState = (FacialState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        FacialState facialState = (FacialState) aLambdaS0S2201001_48.l2;
        return facialState.copy(facialState.isDarkMode, facialState.icon, facialState.iconDefault, facialState.contentBg, facialState.contentBgDefault, facialState.title, facialState.subNameTitle, facialState.subTitle, aLambdaS0S2201001_48.s1, Integer.valueOf(aLambdaS0S2201001_48.i4), Float.valueOf(aLambdaS0S2201001_48.f5), aLambdaS0S2201001_48.s0, (Drawable) aLambdaS0S2201001_48.l3, facialState.onCardClick, facialState.mobAttachCallback);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2201001_48 aLambdaS0S2201001_48, Object obj) {
        FacialState setState = (FacialState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        FacialState facialState = (FacialState) aLambdaS0S2201001_48.l2;
        return facialState.copy(facialState.isDarkMode, facialState.icon, facialState.iconDefault, facialState.contentBg, facialState.contentBgDefault, facialState.title, facialState.subNameTitle, facialState.subTitle, aLambdaS0S2201001_48.s1, Integer.valueOf(aLambdaS0S2201001_48.i4), Float.valueOf(aLambdaS0S2201001_48.f5), aLambdaS0S2201001_48.s0, (Drawable) aLambdaS0S2201001_48.l3, facialState.onCardClick, facialState.mobAttachCallback);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S2201001_48 aLambdaS0S2201001_48, Object obj) {
        FacialState setState = (FacialState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        FacialState facialState = (FacialState) aLambdaS0S2201001_48.l2;
        return facialState.copy(facialState.isDarkMode, facialState.icon, facialState.iconDefault, facialState.contentBg, facialState.contentBgDefault, facialState.title, facialState.subNameTitle, facialState.subTitle, aLambdaS0S2201001_48.s1, Integer.valueOf(aLambdaS0S2201001_48.i4), Float.valueOf(aLambdaS0S2201001_48.f5), aLambdaS0S2201001_48.s0, (Drawable) aLambdaS0S2201001_48.l3, facialState.onCardClick, facialState.mobAttachCallback);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2201001_48(FacialState facialState, String str, int i, float f, String str2, Drawable drawable, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = facialState;
        this.s1 = str;
        this.i4 = i;
        this.f5 = f;
        this.s0 = str2;
        this.l3 = drawable;
    }
}
