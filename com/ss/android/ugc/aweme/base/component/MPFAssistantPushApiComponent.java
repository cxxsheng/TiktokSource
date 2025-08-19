package com.ss.android.ugc.aweme.base.component;

import X.C039G;
import X.C0O4K;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.base.task.AssistantPushTask;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes12.dex */
public final class MPFAssistantPushApiComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(1);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFAssistantPushApiComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            Lego.Transaction transaction = Lego.INSTANCE.transaction();
            transaction.add((LegoRequest) new AssistantPushTask());
            transaction.commit();
        }
    }
}
