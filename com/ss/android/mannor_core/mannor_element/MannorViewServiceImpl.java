package com.ss.android.mannor_core.mannor_element;

import X.C347601Gl;
import android.widget.RelativeLayout;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.mannor_core.mannor_element.MannorView;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class MannorViewServiceImpl {
    public List<Object> createMannorViewBehavior(final C347601Gl mannorViewDepend) {
        Intrinsics.checkNotNullParameter(mannorViewDepend, "mannorViewDepend");
        return CollectionsKt__CollectionsJVMKt.listOf(new Behavior() { // from class: X.0amC
            {
                super("x-mannor-view");
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<RelativeLayout> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new MannorView(context, mannorViewDepend);
            }
        });
    }
}
