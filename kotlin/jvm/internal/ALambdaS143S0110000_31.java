package kotlin.jvm.internal;

import com.bytedance.ies.xelement.banner.LynxSwiperView;
import com.bytedance.interaction.game.api.container.IGameContainer;
import com.bytedance.interaction.game.container.InteractiveActivity;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class ALambdaS143S0110000_31 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS143S0110000_31 aLambdaS143S0110000_31) {
        IGameContainer iGameContainer = ((InteractiveActivity) aLambdaS143S0110000_31.l0).a;
        if (iGameContainer != null) {
            iGameContainer.onWindowFocusChanged(aLambdaS143S0110000_31.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS143S0110000_31 aLambdaS143S0110000_31) {
        List list = (List) aLambdaS143S0110000_31.l0;
        final boolean z = aLambdaS143S0110000_31.z1;
        list.add(new Behavior(z) { // from class: X.0qGD
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxSwiperView(context);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S0110000_31(InteractiveActivity interactiveActivity, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = interactiveActivity;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS143S0110000_31(List list, List<Behavior> list2, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l0 = list;
        this.z1 = list2;
    }
}
