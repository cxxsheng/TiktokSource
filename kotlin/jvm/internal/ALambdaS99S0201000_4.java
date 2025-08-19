package kotlin.jvm.internal;

import X.C2332108yC;
import android.view.View;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent;
import com.ss.android.ugc.aweme.homepage.tab.top.TopTabAntiBurnManager$checkBadgeColorFilter$1;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.InnerUploadErr;
import com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.EcMediaChooseActivity;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes45.dex */
public class ALambdaS99S0201000_4 extends Lambda implements Function0 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS99S0201000_4 aLambdaS99S0201000_4) {
        ((Pair) aLambdaS99S0201000_4.l0).getSecond();
        CreativeStyleToastFactory.LIZIZ(aLambdaS99S0201000_4.i2, (EcMediaChooseActivity) aLambdaS99S0201000_4.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS99S0201000_4 aLambdaS99S0201000_4) {
        String str;
        C2332108yC c2332108yC = ((MFTopTabComponent) aLambdaS99S0201000_4.l1).B;
        if (c2332108yC != null) {
            int i = aLambdaS99S0201000_4.i2;
            View view = (View) aLambdaS99S0201000_4.l0;
            Intrinsics.checkNotNullParameter(view, "view");
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        str = "";
                    } else {
                        str = "BadgeText";
                    }
                } else {
                    str = "NumberDot";
                }
            } else {
                str = "RedDot";
            }
            Object obj = ((LinkedHashMap) c2332108yC.LIZ).get(str);
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(obj, bool)) {
                c2332108yC.LIZ.put(str, bool);
                BuildersKt__Builders_commonKt.launch$default(c2332108yC.LIZIZ, null, null, new TopTabAntiBurnManager$checkBadgeColorFilter$1(view, str, c2332108yC, null), 3, null).invokeOnCompletion(new ALambdaS130S1100000_4(c2332108yC, str, 7));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS99S0201000_4(Pair pair, Pair<? extends InnerUploadErr, ? extends Throwable> pair2, EcMediaChooseActivity ecMediaChooseActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = pair;
        this.l1 = pair2;
        this.i2 = ecMediaChooseActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS99S0201000_4(MFTopTabComponent mFTopTabComponent, int i, View view, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = mFTopTabComponent;
        this.i2 = i;
        this.l0 = view;
    }
}
