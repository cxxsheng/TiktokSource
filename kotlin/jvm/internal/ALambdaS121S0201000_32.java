package kotlin.jvm.internal;

import X.C1627370sLE;
import X.C1627550sLW;
import X.InterfaceC1605620rm9;
import android.graphics.Rect;
import android.text.Editable;
import android.text.SpannableString;
import com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.ss.android.ugc.aweme.im.sdk.chat.view.RichEditText;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes27.dex */
public class ALambdaS121S0201000_32 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS121S0201000_32 aLambdaS121S0201000_32) {
        Editable text = ((RichEditText) aLambdaS121S0201000_32.l1).getText();
        if (text != null) {
            text.insert(aLambdaS121S0201000_32.i2, (SpannableString) aLambdaS121S0201000_32.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS121S0201000_32 aLambdaS121S0201000_32) {
        Editable text = ((RichEditText) aLambdaS121S0201000_32.l1).getText();
        if (text != null) {
            text.insert(aLambdaS121S0201000_32.i2, (SpannableString) aLambdaS121S0201000_32.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS121S0201000_32 aLambdaS121S0201000_32) {
        return new C1627550sLW(CollectionsKt__CollectionsJVMKt.listOf((C1627370sLE) aLambdaS121S0201000_32.l0), (int) (((Rect) ((List) aLambdaS121S0201000_32.l1).get(aLambdaS121S0201000_32.i2)).left - ((C1627370sLE) aLambdaS121S0201000_32.l0).LIZIZ.getX()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS121S0201000_32 aLambdaS121S0201000_32) {
        PublicScreenConfigSliderView publicScreenConfigSliderView = (PublicScreenConfigSliderView) aLambdaS121S0201000_32.l1;
        publicScreenConfigSliderView.i = false;
        int i = publicScreenConfigSliderView.f;
        int i2 = aLambdaS121S0201000_32.i2;
        if (i != i2) {
            publicScreenConfigSliderView.f = i2;
            publicScreenConfigSliderView.c.setText(publicScreenConfigSliderView.h[i2]);
            InterfaceC1605620rm9 interfaceC1605620rm9 = ((PublicScreenConfigSliderView) aLambdaS121S0201000_32.l1).d;
            if (interfaceC1605620rm9 != null) {
                interfaceC1605620rm9.LIZ(aLambdaS121S0201000_32.i2);
            }
        }
        if (((Ref.IntRef) aLambdaS121S0201000_32.l0).element < 5) {
            ManyAnimator.Companion.getClass();
            ManyAnimator.animateFallback = true;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS121S0201000_32(List list, List<Rect> list2, int i, C1627370sLE c1627370sLE) {
        super(0);
        this.$t = c1627370sLE;
        this.l1 = list;
        this.i2 = list2;
        this.l0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S0201000_32(PublicScreenConfigSliderView publicScreenConfigSliderView, int i, Ref.IntRef intRef, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = publicScreenConfigSliderView;
        this.i2 = i;
        this.l0 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S0201000_32(RichEditText richEditText, int i, SpannableString spannableString, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = richEditText;
        this.i2 = i;
        this.l0 = spannableString;
    }
}
