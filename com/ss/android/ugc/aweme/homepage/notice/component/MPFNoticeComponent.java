package com.ss.android.ugc.aweme.homepage.notice.component;

import X.C039G;
import X.C08D7;
import X.C0O4K;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes12.dex */
public final class MPFNoticeComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(1);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BOTTOM_TAB_CLICK, false, "onBottomTabClick"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFNoticeComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        String string;
        super.run(i, state, bundle, c039g, z);
        if (i == 101 && (C08D7.LIZ & 16) != 16) {
            if (bundle != null) {
                string = bundle.getString("bottomTabName");
            } else {
                string = null;
            }
            if ("NOTIFICATION".equals(string)) {
                NoticeManager.LIZ("MPFNoticeComponent_onBottomTabClick", 998);
            }
        }
    }
}
