package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainactivity;

import X.C039G;
import X.C0O4K;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.HomepageMallRouteAnimExperiment;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes12.dex */
public final class MAMallComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection c;
    public final String a = "com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB";
    public boolean b;

    static {
        ArrayList arrayList = new ArrayList(2);
        c = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_NEW_INTNET, false, "onNewIntent"));
        arrayList.add(new C0O4K(102, 0, State.ON_PAUSE, false, "onPause"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAMallComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        Intent intent;
        Bundle extras;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            if (HomepageMallRouteAnimExperiment.isOpen() && (intent = getActivity().getIntent()) != null && (extras = intent.getExtras()) != null && TextUtils.equals(extras.getString(this.a, ""), "MALL")) {
                getActivity().overridePendingTransition(R.anim.__res_0x7f010194, R.anim.__res_0x7f010195);
                this.b = true;
                return;
            }
            return;
        }
        if (i == 102 && HomepageMallRouteAnimExperiment.isOpen() && this.b) {
            getActivity().overridePendingTransition(0, 0);
            this.b = false;
        }
    }
}
