package com.bytedance.livesdk.impl.component;

import X.InterfaceC21634319es;
import android.content.Intent;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.live.multitask.IndependentTaskManager;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class IndependentTaskComponent extends BaseComponent<ViewModel> implements InterfaceC21634319es {
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "IndependentTaskComponent";
    }

    @Override // X.InterfaceC21634319es
    public final boolean onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (!IndependentTaskManager.LIZ.isMultiTaskOpen()) {
            IndependentTaskManager.LIZLLL("IndependentTaskManager", "multi task not open");
            return false;
        }
        if ((intent.getFlags() & 2097152) != 0 && intent.getBooleanExtra("independent_task_need_check_live", false)) {
            IndependentTaskManager.LIZLLL("IndependentTaskManager", "click notify enter");
            IndependentTaskManager.LIZIZ = true;
            IndependentTaskManager.LJ = true;
            return false;
        }
        if ((intent.getFlags() & 2097152) != 0) {
            IndependentTaskManager.LIZIZ = true;
            IndependentTaskManager.LIZLLL("IndependentTaskManager", "click desktop icon");
            return false;
        }
        IndependentTaskManager.LIZLLL("IndependentTaskManager", "not click desktop icon");
        IndependentTaskManager.LIZIZ = false;
        return false;
    }
}
