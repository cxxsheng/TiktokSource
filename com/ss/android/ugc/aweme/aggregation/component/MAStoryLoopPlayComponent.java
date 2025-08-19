package com.ss.android.ugc.aweme.aggregation.component;

import X.C039G;
import X.C0O4K;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes12.dex */
public final class MAStoryLoopPlayComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection b;
    public boolean a;

    static {
        ArrayList arrayList = new ArrayList(3);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(102, 0, State.ON_PAUSE, false, "onPause"));
        arrayList.add(new C0O4K(103, 0, State.ON_WINDOW_FOCUS_CHANGED, false, "onWindowsFocusChange"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAStoryLoopPlayComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        Boolean boolValueOf;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            this.a = true;
            return;
        }
        if (i == 102) {
            this.a = false;
            return;
        }
        if (i == 103) {
            if (bundle != null) {
                boolValueOf = Boolean.valueOf(bundle.getBoolean("onWindowFocusChanged_hasFocus"));
            } else {
                boolValueOf = null;
            }
            if (this.a && boolValueOf != null) {
                PhotosService.LIZIZ.LJJLIIIJILLIZJL("focus", !boolValueOf.booleanValue());
            }
        }
    }
}
