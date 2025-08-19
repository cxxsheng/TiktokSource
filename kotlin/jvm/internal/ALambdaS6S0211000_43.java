package kotlin.jvm.internal;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.gift.platform.format.panel.adapter.FormatGiftDialogViewPagerAdapter;
import com.bytedance.android.livesdk.gift.vs.panel.adapter.VSGiftDialogViewPagerAdapter;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes39.dex */
public class ALambdaS6S0211000_43 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S0211000_43 aLambdaS6S0211000_43, Object obj) {
        Disposable disposable = ((FormatGiftDialogViewPagerAdapter) aLambdaS6S0211000_43.l1).l;
        if (disposable != null) {
            disposable.dispose();
        }
        ((FormatGiftDialogViewPagerAdapter) aLambdaS6S0211000_43.l1).LJJIII((RecyclerView) aLambdaS6S0211000_43.l0, aLambdaS6S0211000_43.z2, aLambdaS6S0211000_43.i3);
        ((FormatGiftDialogViewPagerAdapter) aLambdaS6S0211000_43.l1).LJJIIJ((RecyclerView) aLambdaS6S0211000_43.l0, aLambdaS6S0211000_43.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S0211000_43 aLambdaS6S0211000_43, Object obj) {
        Disposable disposable = ((VSGiftDialogViewPagerAdapter) aLambdaS6S0211000_43.l1).f6559m;
        if (disposable != null) {
            disposable.dispose();
        }
        ((VSGiftDialogViewPagerAdapter) aLambdaS6S0211000_43.l1).LJJIII((RecyclerView) aLambdaS6S0211000_43.l0, aLambdaS6S0211000_43.z2, aLambdaS6S0211000_43.i3);
        ((VSGiftDialogViewPagerAdapter) aLambdaS6S0211000_43.l1).LJJIIJ((RecyclerView) aLambdaS6S0211000_43.l0, aLambdaS6S0211000_43.i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0211000_43(FormatGiftDialogViewPagerAdapter formatGiftDialogViewPagerAdapter, RecyclerView recyclerView, int i, boolean z, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = formatGiftDialogViewPagerAdapter;
        this.l0 = recyclerView;
        this.i3 = i;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0211000_43(VSGiftDialogViewPagerAdapter vSGiftDialogViewPagerAdapter, RecyclerView recyclerView, int i, boolean z, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = vSGiftDialogViewPagerAdapter;
        this.l0 = recyclerView;
        this.i3 = i;
        this.z2 = z;
    }
}
