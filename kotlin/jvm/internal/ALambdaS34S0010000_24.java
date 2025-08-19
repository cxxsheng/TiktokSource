package kotlin.jvm.internal;

import X.C1037920d0V;
import X.C1063160dfD;
import X.InterfaceC1071980dtR;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes18.dex */
public class ALambdaS34S0010000_24 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S0010000_24(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS34S0010000_24 aLambdaS34S0010000_24, Object obj) {
        InterfaceC1071980dtR eachComponent = (InterfaceC1071980dtR) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.LIZ(aLambdaS34S0010000_24.z0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS34S0010000_24 aLambdaS34S0010000_24, Object obj) {
        int i;
        C1037920d0V updateViewState = (C1037920d0V) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        if (aLambdaS34S0010000_24.z0) {
            i = 0;
        } else {
            i = 8;
        }
        return new C1037920d0V(new C1063160dfD(Integer.valueOf(i)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS34S0010000_24 aLambdaS34S0010000_24, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", "image_preview");
        if (aLambdaS34S0010000_24.z0) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("change_state", str);
        return Unit.INSTANCE;
    }
}
