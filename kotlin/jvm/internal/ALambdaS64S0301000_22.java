package kotlin.jvm.internal;

import X.C943040aXT;
import X.C943070aXW;
import X.C943150aXe;
import X.C943160aXf;
import android.content.Context;
import android.util.AttributeSet;
import com.ss.android.ugc.aweme.discover.mixfeed.player.program.SearchVSCore;
import com.ss.android.ugc.aweme.xsearch.livereplay.SearchLiveReplayCore;
import kotlin.jvm.functions.Function0;

/* loaded from: classes16.dex */
public class ALambdaS64S0301000_22 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS64S0301000_22 aLambdaS64S0301000_22) {
        SearchLiveReplayCore searchLiveReplayCore = new SearchLiveReplayCore((Context) aLambdaS64S0301000_22.l1, (AttributeSet) aLambdaS64S0301000_22.l0, aLambdaS64S0301000_22.i3);
        ((C943150aXe) aLambdaS64S0301000_22.l2).j = new C943070aXW(searchLiveReplayCore.getDataProvider());
        searchLiveReplayCore.LIZ(new ALambdaS853S0100000_22((C943150aXe) aLambdaS64S0301000_22.l2, 792));
        searchLiveReplayCore.LIZ(new ALambdaS853S0100000_22((C943150aXe) aLambdaS64S0301000_22.l2, 793));
        searchLiveReplayCore.LIZIZ(new ALambdaS853S0100000_22((C943150aXe) aLambdaS64S0301000_22.l2, 794));
        searchLiveReplayCore.LIZIZ(new ALambdaS853S0100000_22((C943150aXe) aLambdaS64S0301000_22.l2, 795));
        ((C943150aXe) aLambdaS64S0301000_22.l2).addView(searchLiveReplayCore);
        return searchLiveReplayCore;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS64S0301000_22 aLambdaS64S0301000_22) {
        SearchVSCore searchVSCore = new SearchVSCore((Context) aLambdaS64S0301000_22.l1, (AttributeSet) aLambdaS64S0301000_22.l0, aLambdaS64S0301000_22.i3);
        ((C943160aXf) aLambdaS64S0301000_22.l2).k = new C943040aXT(searchVSCore.getDataProvider());
        searchVSCore.LIZIZ(new ALambdaS853S0100000_22((C943160aXf) aLambdaS64S0301000_22.l2, 803));
        searchVSCore.LIZIZ(new ALambdaS853S0100000_22((C943160aXf) aLambdaS64S0301000_22.l2, 804));
        searchVSCore.LIZ(new ALambdaS853S0100000_22((C943160aXf) aLambdaS64S0301000_22.l2, 805));
        searchVSCore.LIZ(new ALambdaS853S0100000_22((C943160aXf) aLambdaS64S0301000_22.l2, 806));
        ((C943160aXf) aLambdaS64S0301000_22.l2).addView(searchVSCore);
        return searchVSCore;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS64S0301000_22(Context context, AttributeSet attributeSet, int i, C943160aXf c943160aXf, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = context;
        this.l0 = attributeSet;
        this.i3 = i;
        this.l2 = c943160aXf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS64S0301000_22(Context context, AttributeSet attributeSet, int i, C943150aXe c943150aXe, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = context;
        this.l0 = attributeSet;
        this.i3 = i;
        this.l2 = c943150aXe;
    }
}
