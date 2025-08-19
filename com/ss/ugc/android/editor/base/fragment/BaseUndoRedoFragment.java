package com.ss.ugc.android.editor.base.fragment;

import X.C0SOK;
import X.C0SOT;
import X.C722910SHe;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.Operation;
import com.ss.ugc.android.editor.base.fragment.BaseUndoRedoFragment;
import com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public abstract class BaseUndoRedoFragment<VM extends BaseEditorViewModel> extends C0SOT {
    public final C0SOK g = new C722910SHe(this) { // from class: X.0SOK
        public final /* synthetic */ BaseUndoRedoFragment<VM> LIZ;

        {
            this.LIZ = this;
        }

        @Override // X.C0SM5
        public final void LIZIZ(Operation op, boolean z) {
            Intrinsics.checkNotNullParameter(op, "op");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BaseUndoRedoFragment::UndoRedoListener::succeed=");
            sb.append(z);
            sb.append(", Operation=");
            sb.append(op);
            C721270SAw.LIZ(StringBuilderCache.release(sb));
            if (z) {
                this.LIZ.wV();
            }
        }
    };
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1343));

    @Override // X.C0SOT, X.C0SOV, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/ugc/android/editor/base/fragment/BaseUndoRedoFragment";
    }

    @Override // X.C0SOT, X.C0SOV, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "BaseUndoRedoFragment";
    }

    public abstract void wV();

    public abstract VM xV();

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ((BaseEditorViewModel) this.h.getValue()).removeUndoRedoListener(this.g);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((BaseEditorViewModel) this.h.getValue()).addUndoRedoListener(this.g);
    }
}
