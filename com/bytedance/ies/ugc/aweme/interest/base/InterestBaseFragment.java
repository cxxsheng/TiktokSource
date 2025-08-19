package com.bytedance.ies.ugc.aweme.interest.base;

import android.content.Context;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public abstract class InterestBaseFragment extends AmeBaseFragment {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 62));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 60));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 61));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 159));

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/interest/base/InterestBaseFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "InterestBaseFragment";
    }

    public final String getActivityId() {
        return (String) this.d.getValue();
    }

    public final void showToast(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        IDuxToastOperation iDuxToastOperationMakeShowSystemToast$default = DuxToastV2.makeShowSystemToast$default(duxToastV2, contextRequireContext, content, null, null, 0, true, null, false, 220, null);
        if (iDuxToastOperationMakeShowSystemToast$default != null) {
            iDuxToastOperationMakeShowSystemToast$default.makeShow(3000, 17);
        }
    }
}
