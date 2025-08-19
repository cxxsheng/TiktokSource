package com.ss.android.ugc.aweme.specact.pendant.debug;

import com.ss.android.ugc.aweme.local_test.services.UgDebugEditButtonViewProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;

/* loaded from: classes12.dex */
public final class UpdatePendantBubble implements UgDebugEditButtonViewProvider {
    public static volatile UpdatePendantBubble LIZ;

    public static UpdatePendantBubble LIZ() {
        if (LIZ == null) {
            synchronized (UpdatePendantBubble.class) {
                if (LIZ == null) {
                    LIZ = new UpdatePendantBubble();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugEditButtonViewProvider
    public final String btnText() {
        return "更新";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugEditButtonViewProvider
    public final String debugTitle() {
        return "更新挂件气泡文案";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugEditButtonViewProvider
    public final String hintText() {
        return "输入挂件气泡文案";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugEditButtonViewProvider
    public final Function1<String, Unit> btnClickAction() {
        return AFLambdaS383S0000000_25.get$arr$(539);
    }
}
