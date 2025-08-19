package com.ss.android.ugc.aweme.widget.genericbtn.school;

import X.C1080710e7W;
import X.C1HHM;
import X.C8244033v;
import X.C8339037m;
import X.InterfaceC816630Vty;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionRemoteModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedBottomSchoolButtonModule extends FeedBottomActionRemoteModule {
    public final C1080710e7W c = new C1080710e7W();

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule, X.InterfaceC816750VuA
    public final int LJIILL() {
        return 12;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomSchoolButtonModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public final QIPresenter LJJIIZI() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final int LJJ(QModel qModel) {
        VideoItemParams videoItemParams;
        if (C8244033v.LIZ() && (qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && C8339037m.LIZ(videoItemParams)) {
            return 8;
        }
        return super.LJJ(qModel);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionRemoteModule
    public final float LJJIJIIJI(QModel qModel) {
        VideoItemParams videoItemParams;
        Pair<FeedSchoolBottomBtnType, C1HHM> pairV;
        C1HHM second;
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        if (videoItemParams == null || (pairV = this.c.V(videoItemParams)) == null || (second = pairV.getSecond()) == null) {
            return 0.0f;
        }
        return second.LJI();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Resources.NotFoundException {
        int dimensionPixelSize;
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        Resources resources = context.getResources();
        int dimensionPixelSize2 = 0;
        if (resources != null) {
            dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.__res_0x7f070313);
        } else {
            dimensionPixelSize = 0;
        }
        Resources resources2 = context.getResources();
        if (resources2 != null) {
            dimensionPixelSize2 = resources2.getDimensionPixelSize(R.dimen.__res_0x7f070314);
        }
        layoutParams.setMarginStart(dimensionPixelSize);
        layoutParams.setMarginEnd(dimensionPixelSize2);
        layoutParams.topMargin = (int) UIUtils.dip2Px(context, 12.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        return frameLayout;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedActionPriorityModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule, com.ss.android.ugc.aweme.feed.quick.uimodule.FeedPriorityModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QUIAction handleConflict(ArrayList<QUIModule> conflictModule, QModel qModel) {
        VideoItemParams videoItemParams;
        Intrinsics.checkNotNullParameter(conflictModule, "conflictModule");
        QUIAction qUIActionHandleConflict = super.handleConflict(conflictModule, qModel);
        if (qUIActionHandleConflict == QUIAction.HIDE || qUIActionHandleConflict == QUIAction.REPLACE) {
            Float fValueOf = null;
            if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("group_id", videoItemParams.getAweme().getGroupId());
                pairArr[1] = TuplesKt.to("enter_from", videoItemParams.getEventType());
                ArrayList arrayList = new ArrayList();
                Iterator<QUIModule> it = conflictModule.iterator();
                while (it.hasNext()) {
                    QUIModule next = it.next();
                    if (next instanceof InterfaceC816630Vty) {
                        arrayList.add(next);
                    }
                }
                Iterator it2 = arrayList.iterator();
                if (it2.hasNext()) {
                    float fLIZLLL = ((InterfaceC816630Vty) it2.next()).LIZLLL(qModel);
                    while (it2.hasNext()) {
                        fLIZLLL = Math.max(fLIZLLL, ((InterfaceC816630Vty) it2.next()).LIZLLL(qModel));
                    }
                    fValueOf = Float.valueOf(fLIZLLL);
                }
                pairArr[2] = TuplesKt.to("occupy_reason", String.valueOf(fValueOf));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("campus_circle_button_occupy", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.widget.genericbtn.school.FeedBottomSchoolButtonModule", "com.ss.android.ugc.aweme.widget.genericbtn.school.FeedBottomSchoolButtonModule", "handleConflict", "(Ljava/util/ArrayList;Lcom/ss/android/ugc/aweme/kiwi/model/QModel;)Lcom/ss/android/ugc/aweme/kiwi/ui/QUIAction;", "0");
            } else {
                return qUIActionHandleConflict;
            }
        }
        return qUIActionHandleConflict;
    }
}
