package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import kotlin.jvm.functions.Function0;

/* loaded from: classes11.dex */
public class ALambdaS17S0120000_18 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS17S0120000_18 aLambdaS17S0120000_18) {
        boolean z;
        if (((AwemeDraft) aLambdaS17S0120000_18.l0).LJJLIIIJLLLLLLLZ() == null && !aLambdaS17S0120000_18.z1 && !((AwemeDraft) aLambdaS17S0120000_18.l0).LLJILJIL() && !((AwemeDraft) aLambdaS17S0120000_18.l0).LLJJL() && !((AwemeDraft) aLambdaS17S0120000_18.l0).LLILZ() && !aLambdaS17S0120000_18.z2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS17S0120000_18 aLambdaS17S0120000_18) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[generateSaveHandlers] isMultiEditType = ");
        sb.append(aLambdaS17S0120000_18.z2);
        sb.append("  isFromCut = ");
        sb.append(AwemeDraftExtension.LJIILLIIL((AwemeDraft) aLambdaS17S0120000_18.l0));
        sb.append("  canvasSupportCut = ");
        sb.append(aLambdaS17S0120000_18.z1);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        if (aLambdaS17S0120000_18.z2 && !AwemeDraftExtension.LJIILLIIL((AwemeDraft) aLambdaS17S0120000_18.l0) && !aLambdaS17S0120000_18.z1 && !AwemeDraftExtension.LJIILL((AwemeDraft) aLambdaS17S0120000_18.l0)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S0120000_18(boolean z, AwemeDraft awemeDraft, boolean z2, int i) {
        super(0);
        this.$t = i;
        this.z2 = z;
        this.l0 = awemeDraft;
        this.z1 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S0120000_18(AwemeDraft awemeDraft, boolean z, boolean z2, int i) {
        super(0);
        this.$t = i;
        this.l0 = awemeDraft;
        this.z1 = z;
        this.z2 = z2;
    }
}
