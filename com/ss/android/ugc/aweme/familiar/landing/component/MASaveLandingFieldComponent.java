package com.ss.android.ugc.aweme.familiar.landing.component;

import X.C039G;
import X.C0O4K;
import X.C700290RSe;
import X.InterfaceC1277160jEN;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.notice.FamiliarDotNoticeSettingManager;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes40.dex */
public final class MASaveLandingFieldComponent extends BaseComponent<ViewModel> implements InterfaceC1277160jEN {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(2);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.BEFORE_SUPER_ON_DESTROY, false, "beforeSuperOnDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MASaveLandingFieldComponent";
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterForeground() {
    }

    @Override // X.InterfaceC1277160jEN
    public final void onMainActivityResumed() {
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterBackGround() {
        if (FamiliarDotNoticeSettingManager.LIZ.LIZ()) {
            long jLJII = NoticeManager.LJII(53);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateFamiliarTabDotCount5, app切后台时记录landing字段，count = ");
            sb.append(jLJII);
            C700290RSe.LIZ(StringBuilderCache.release(sb), "onAppEnterBackGround");
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            BusinessComponentServiceUtils.getAppStateReporter().LIZJ(this);
        } else if (i == 102) {
            BusinessComponentServiceUtils.getAppStateReporter().LIZ(this);
        }
    }
}
