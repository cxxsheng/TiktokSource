package com.ss.android.ugc.aweme.feed.long_press_panel.base;

import X.C0USV;
import X.C1090680eNb;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelViewModel;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes18.dex */
public final class LongPressPanelDelegate implements QModel {
    public final LongPressPanelContext a;
    public final LongPressPanelParams b;
    public final C1090680eNb c;
    public LongPressPanelRootModule d;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onHomeSideBarStateChangedEvent(C0USV event) {
        MutableLiveData<String> mutableLiveData;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            FeedCommonLogger.LIZ.i("LongPressPanelDelegate", "HomeSideBar opened, close panel");
            LongPressPanelViewModel longPressPanelViewModelLIZLLL = this.a.LIZLLL();
            if (longPressPanelViewModelLIZLLL != null && (mutableLiveData = longPressPanelViewModelLIZLLL.a) != null) {
                mutableLiveData.postValue("direct_exit");
            }
        }
    }

    public LongPressPanelDelegate(LongPressPanelContext lppContext, LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppContext, "lppContext");
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        this.a = lppContext;
        this.b = lppParams;
        C1090680eNb c1090680eNb = new C1090680eNb(new QUIManager(), lppContext, lppParams);
        this.c = c1090680eNb;
        lppContext.getClass();
        lppContext.LJ = c1090680eNb;
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.View r24, android.os.Bundle r25) {
        /*
            Method dump skipped, instructions count: 1114
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.base.LongPressPanelDelegate.LIZ(android.view.View, android.os.Bundle):void");
    }
}
