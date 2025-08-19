package kotlin.jvm.internal;

import X.C1164480gId;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.ss.android.ugc.aweme.search.swipeback.SearchPageSlideTool;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public class ALambdaS0S0801001_26 extends Lambda implements Function1 {
    public final int $t;
    public float f9;
    public int i8;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0801001_26 aLambdaS0S0801001_26, Object obj) {
        ((Boolean) obj).booleanValue();
        ((AppCompatImageView) aLambdaS0S0801001_26.l6).setVisibility(aLambdaS0S0801001_26.i8);
        if (((Ref.BooleanRef) aLambdaS0S0801001_26.l7).element) {
            ((AppCompatImageView) aLambdaS0S0801001_26.l6).setImageBitmap(null);
        } else {
            ((AppCompatImageView) aLambdaS0S0801001_26.l6).setBackground((Drawable) aLambdaS0S0801001_26.l4);
        }
        ((View) aLambdaS0S0801001_26.l0).setTranslationX(aLambdaS0S0801001_26.f9);
        ((View) aLambdaS0S0801001_26.l0).setBackground((Drawable) aLambdaS0S0801001_26.l3);
        SearchPageSlideTool.LIZJ((C1164480gId) aLambdaS0S0801001_26.l2, (Triple) aLambdaS0S0801001_26.l5);
        ((Function2) aLambdaS0S0801001_26.l1).invoke(Boolean.TRUE, "drawer");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0801001_26 aLambdaS0S0801001_26, Object obj) {
        ((Boolean) obj).booleanValue();
        ((AppCompatImageView) aLambdaS0S0801001_26.l6).setVisibility(aLambdaS0S0801001_26.i8);
        if (((Ref.BooleanRef) aLambdaS0S0801001_26.l7).element) {
            ((AppCompatImageView) aLambdaS0S0801001_26.l6).setImageBitmap(null);
        } else {
            ((AppCompatImageView) aLambdaS0S0801001_26.l6).setBackground((Drawable) aLambdaS0S0801001_26.l4);
        }
        ((View) aLambdaS0S0801001_26.l0).setTranslationX(aLambdaS0S0801001_26.f9);
        ((View) aLambdaS0S0801001_26.l0).setBackground((Drawable) aLambdaS0S0801001_26.l3);
        ((View) aLambdaS0S0801001_26.l0).setVisibility(4);
        SearchPageSlideTool.LIZJ((C1164480gId) aLambdaS0S0801001_26.l2, (Triple) aLambdaS0S0801001_26.l5);
        ((Function2) aLambdaS0S0801001_26.l1).invoke(Boolean.TRUE, "drawer");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S0801001_26(AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, int i, Ref.BooleanRef booleanRef, Drawable drawable, View view, float f, Drawable drawable2, C1164480gId c1164480gId, Triple<Boolean, Boolean, Boolean> triple, Function2<? super Boolean, ? super String, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l6 = appCompatImageView;
        this.i8 = appCompatImageView2;
        this.l7 = i;
        this.l4 = booleanRef;
        this.l0 = drawable;
        this.f9 = view;
        this.l3 = f;
        this.l2 = drawable2;
        this.l5 = c1164480gId;
        this.l1 = triple;
    }
}
