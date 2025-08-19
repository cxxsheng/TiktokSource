package kotlin.jvm.internal;

import X.C19545211Sd;
import com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener;
import com.bytedance.android.gamecp.base.core.service.depend.InstalledFinishData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes35.dex */
public class ALambdaS72S0301000_39 extends Lambda implements Function0 {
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS72S0301000_39 aLambdaS72S0301000_39) {
        ((C19545211Sd) aLambdaS72S0301000_39.l0).LJJZZIII = aLambdaS72S0301000_39.i3;
        ((IGameDownloadListener) aLambdaS72S0301000_39.l2).onInstalled((InstalledFinishData) aLambdaS72S0301000_39.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS72S0301000_39 aLambdaS72S0301000_39) {
        ((C19545211Sd) aLambdaS72S0301000_39.l0).LJJZZIII = aLambdaS72S0301000_39.i3;
        ((IGameDownloadListener) aLambdaS72S0301000_39.l2).onInstalled((InstalledFinishData) aLambdaS72S0301000_39.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS72S0301000_39(C19545211Sd c19545211Sd, int i, IGameDownloadListener iGameDownloadListener, InstalledFinishData installedFinishData, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = c19545211Sd;
        this.i3 = i;
        this.l2 = iGameDownloadListener;
        this.l1 = installedFinishData;
    }
}
