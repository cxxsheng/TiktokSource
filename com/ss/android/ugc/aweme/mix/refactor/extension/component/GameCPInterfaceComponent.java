package com.ss.android.ugc.aweme.mix.refactor.extension.component;

import X.C03JP;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class GameCPInterfaceComponent extends AbsCompilationComponent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameCPInterfaceComponent(IDetailFeedContext<CompilationPageParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void afterOnViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Fragment fragmentP = getDetailFeedContext().getFeedContext().getFragmentP();
        if (fragmentP != null) {
            LIZLLL().d.observe(fragmentP, new C03JP(new ALambdaS913S0100000_29(this, 455)));
        }
    }
}
