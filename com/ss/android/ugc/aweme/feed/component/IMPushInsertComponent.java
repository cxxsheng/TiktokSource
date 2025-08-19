package com.ss.android.ugc.aweme.feed.component;

import X.AnonymousClass1164;
import X.C1024700cfB;
import X.C1024730cfE;
import X.InterfaceC1024680cf9;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.presenter.InsertOutOfRangeException;
import com.ss.android.ugc.aweme.dislike.filter.RecommendFeedFilterHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.service.PrivacyServiceImpl;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes17.dex */
public final class IMPushInsertComponent extends AbsFeedComponent implements InterfaceC1024680cf9 {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "IMPushInsertComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMPushInsertComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Subscribe
    public final void onReceiveAwemePushEvent(C1024730cfE event) {
        Fragment fragment;
        Fragment parentFragment;
        Intrinsics.checkNotNullParameter(event, "event");
        Fragment fragment2 = getFragment();
        if (fragment2 != null && fragment2.getUserVisibleHint() && event.LIZ != null && Intrinsics.areEqual(event.LIZJ, "RECOMMEND") && (fragment = getFragment()) != null && (parentFragment = fragment.getParentFragment()) != null && parentFragment.isVisible()) {
            C1024700cfB.LIZ(this, event);
        }
    }

    @Override // X.InterfaceC1024680cf9
    public final void LJJJJIZL(Aweme aweme) {
        List<Aweme> listV3 = this.a.feedDataContext().v3();
        if (!listV3.isEmpty()) {
            int currentPosition = this.a.feedDataContext().getCurrentPosition();
            int size = listV3.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if (StringsKt__StringsJVMKt.equals$default(listV3.get(i).getAid(), aweme.getAid(), false, 2, null)) {
                    if (i != -1) {
                        if (i != currentPosition && i > currentPosition) {
                            this.a.feedDataContext().LJIIJ(aweme.getAid(), "none");
                        } else {
                            return;
                        }
                    }
                } else {
                    i++;
                }
            }
            int i2 = currentPosition + 1;
            if (i2 != -1) {
                ArrayList arrayList = new ArrayList();
                CommonFeedServiceImpl.LJJJ().LJJIJIL();
                if (!RecommendFeedFilterHelper.LIZ.LIZJ(aweme, "insert_aweme")) {
                    arrayList.add(aweme);
                    PrivacyServiceImpl.LJJII().LJII("", arrayList);
                    AnonymousClass1164.LIZIZ.LJIIIIZZ().LIZ(arrayList);
                    if (!arrayList.isEmpty() && IMProxy.get().getFeedService().a0(i2, "RECOMMEND")) {
                        try {
                            this.a.feedDataContext().LJIILL("im_push", aweme, i2);
                        } catch (InsertOutOfRangeException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.com3.imp35", "hinsimvi", "com/ss/android/ugc/aweme/common/presenter/InsertOutOfRangeException", ProfileManager.VERSION);
                            CrashlyticsWrapper.catchException(e);
                        }
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJJLZIJ(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        IMProxy.get().getFeedService().Z("RECOMMEND");
    }
}
