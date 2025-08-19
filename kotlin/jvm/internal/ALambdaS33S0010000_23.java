package kotlin.jvm.internal;

import X.C1D5L;
import X.C961810b1k;
import X.C969780bEb;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.repetition.FamiliarRepetitionFeedDeteriorationBeat;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedModelUtils;
import com.ss.android.ugc.aweme.utils.SocialLog;
import kotlin.jvm.functions.Function1;

/* loaded from: classes17.dex */
public class ALambdaS33S0010000_23 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S0010000_23(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS33S0010000_23 aLambdaS33S0010000_23, Object obj) {
        C969780bEb setState = (C969780bEb) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C969780bEb.LIZ(setState, false, aLambdaS33S0010000_23.z0, null, 508);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS33S0010000_23 aLambdaS33S0010000_23, Object obj) {
        C969780bEb setState = (C969780bEb) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C969780bEb.LIZ(setState, true, aLambdaS33S0010000_23.z0, null, 508);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS33S0010000_23 aLambdaS33S0010000_23, Object obj) {
        C961810b1k updateViewState = (C961810b1k) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        boolean z = aLambdaS33S0010000_23.z0;
        updateViewState.getClass();
        return new C961810b1k(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS33S0010000_23 aLambdaS33S0010000_23, Object obj) {
        boolean z;
        FamiliarFeed it = (FamiliarFeed) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FamiliarFeedModelUtils.INSTANCE.getClass();
        if (FamiliarFeedModelUtils.LJII(it)) {
            if (aLambdaS33S0010000_23.z0 && FamiliarRepetitionFeedDeteriorationBeat.LJ.LIZIZ()) {
                ((C1D5L) FamiliarRepetitionFeedDeteriorationBeat.LJFF.getValue()).trigger();
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS33S0010000_23 aLambdaS33S0010000_23, Object obj) {
        FamiliarFeed familiarFeed = (FamiliarFeed) obj;
        Intrinsics.checkNotNullParameter(familiarFeed, "familiarFeed");
        if (familiarFeed.getFeedType() == 65298) {
            SocialLog socialLog = SocialLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handle LiveCard Filter, should remove: ");
            sb.append(aLambdaS33S0010000_23.z0);
            socialLog.LIZLLL("StoryFlow", StringBuilderCache.release(sb));
            return Boolean.valueOf(!aLambdaS33S0010000_23.z0);
        }
        return Boolean.FALSE;
    }
}
