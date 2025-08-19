package com.ss.android.ugc.aweme.account.component;

import X.C039G;
import X.C0O4K;
import X.C395690FWq;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes12.dex */
public final class MAAccountQQComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(1);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAAccountQQComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        Intent intent;
        Bundle extras;
        super.run(i, state, bundle, c039g, z);
        if (i == 101 && (intent = getActivity().getIntent()) != null && (extras = intent.getExtras()) != null) {
            String str = "";
            String string = extras.getString("mobile_phone_for_qq_login", "");
            if (string != null) {
                str = string;
            }
            C395690FWq.LIZ(getActivity(), str);
            Log log = Log.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mobile is ");
            sb.append(str);
            log.d("MAAccountQQComponent", StringBuilderCache.release(sb));
        }
    }
}
