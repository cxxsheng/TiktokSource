package kotlin.jvm.internal;

import X.C1IGX;
import X.C747110TCg;
import X.C752070TVi;
import android.app.Activity;
import com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.template.TemplateScene;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes11.dex */
public class ALambdaS18S0202000_18 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public int i3;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS18S0202000_18 aLambdaS18S0202000_18) {
        TemplateScene.LLJLIL((TemplateScene) aLambdaS18S0202000_18.l1, aLambdaS18S0202000_18.i2, aLambdaS18S0202000_18.i3, false, true, (List) aLambdaS18S0202000_18.l0, false, 36);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS18S0202000_18 aLambdaS18S0202000_18) {
        Activity activity = ((C747110TCg) aLambdaS18S0202000_18.l1).c;
        if (activity != null) {
            C752070TVi.LJIIIIZZ((IChapterEditData) aLambdaS18S0202000_18.l0, "advanced_settings", aLambdaS18S0202000_18.i2 + 1, "unknown");
            C752070TVi.LJIIJJI(activity, (IChapterEditData) aLambdaS18S0202000_18.l0, aLambdaS18S0202000_18.i3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S0202000_18(C747110TCg c747110TCg, IChapterEditData iChapterEditData, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l1 = c747110TCg;
        this.l0 = iChapterEditData;
        this.i2 = i;
        this.i3 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS18S0202000_18(TemplateScene templateScene, TemplateScene templateScene2, int i, int i2, List<C1IGX> list) {
        super(0);
        this.$t = list;
        this.l1 = templateScene;
        this.i2 = templateScene2;
        this.i3 = i;
        this.l0 = i2;
    }
}
