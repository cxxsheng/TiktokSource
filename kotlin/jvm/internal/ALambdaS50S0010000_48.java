package kotlin.jvm.internal;

import X.C2255961DBn;
import X.C2256041DBv;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveAnchorInfoState;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveStatusState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public class ALambdaS50S0010000_48 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S0010000_48(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS50S0010000_48 aLambdaS50S0010000_48, Object obj) {
        LiveAnchorInfoState setState = (LiveAnchorInfoState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.anchorName, setState.preloadAvatarData, setState.avatarUrlModel, setState.callId, aLambdaS50S0010000_48.z0, setState.showLivePendantInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS50S0010000_48 aLambdaS50S0010000_48, Object obj) {
        LiveAnchorInfoState setState = (LiveAnchorInfoState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.anchorName, setState.preloadAvatarData, setState.avatarUrlModel, setState.callId, setState.canShow, aLambdaS50S0010000_48.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS50S0010000_48 aLambdaS50S0010000_48, Object obj) {
        LiveStatus liveStatus;
        LiveStatusState setState = (LiveStatusState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if (aLambdaS50S0010000_48.z0) {
            liveStatus = LiveStatus.GROUP_LIVE;
        } else {
            liveStatus = LiveStatus.NORMAL_LIVE;
        }
        return new LiveStatusState(liveStatus, "直播中", "", null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS50S0010000_48 aLambdaS50S0010000_48, Object obj) {
        C2255961DBn it = (C2255961DBn) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.LIZLLL, C2256041DBv.LIZ)) {
            it.LJ = aLambdaS50S0010000_48.z0;
        }
        return Unit.INSTANCE;
    }
}
