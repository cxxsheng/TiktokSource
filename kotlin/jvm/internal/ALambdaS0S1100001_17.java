package kotlin.jvm.internal;

import X.C1369560ldP;
import X.C712410RqG;
import com.ss.android.ugc.asve.editor.nlepro.operate.filter.FilterParams;
import com.ss.android.ugc.aweme.filter.FilterBean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS0S1100001_17 extends Lambda implements Function1 {
    public final int $t;
    public float f2;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1100001_17 aLambdaS0S1100001_17, Object obj) {
        C712410RqG editorPro = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        FilterParams colorFilter = editorPro.LJ().getColorFilter();
        if (colorFilter != null) {
            String str = aLambdaS0S1100001_17.s0;
            FilterBean filterBean = (FilterBean) aLambdaS0S1100001_17.l1;
            float f = aLambdaS0S1100001_17.f2;
            Intrinsics.checkNotNull(str);
            colorFilter.LIZJ(str, Float.valueOf(0.0f), "leftSlidePosition");
            editorPro.LJ().LJJIJIIJI(colorFilter);
            colorFilter.LIZJ(str, null, "leftSlidePosition");
            colorFilter.LIZJ(str, Float.valueOf(f), C1369560ldP.LIZJ(filterBean));
            editorPro.LJ().LJJIJIIJI(colorFilter);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1100001_17 aLambdaS0S1100001_17, Object obj) {
        C712410RqG editorPro = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        FilterParams colorFilter = editorPro.LJ().getColorFilter();
        if (colorFilter != null) {
            String str = aLambdaS0S1100001_17.s0;
            FilterBean filterBean = (FilterBean) aLambdaS0S1100001_17.l1;
            float f = aLambdaS0S1100001_17.f2;
            Intrinsics.checkNotNull(str);
            colorFilter.LIZJ(str, Float.valueOf(1.0f), "rightSlidePosition");
            editorPro.LJ().LJJIJIIJI(colorFilter);
            colorFilter.LIZJ(str, null, "rightSlidePosition");
            colorFilter.LIZJ(str, Float.valueOf(f), C1369560ldP.LIZJ(filterBean));
            editorPro.LJ().LJJIJIIJI(colorFilter);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1100001_17(String str, FilterBean filterBean, float f, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = filterBean;
        this.f2 = f;
    }
}
