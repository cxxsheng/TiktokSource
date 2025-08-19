package com.ss.android.ugc.aweme.feed.quick.uimodule.function;

import X.C791420UuP;
import X.C792680UwR;
import X.C816730Vu8;
import X.InterfaceC792690UwS;
import X.InterfaceC792700UwT;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import java.util.ArrayList;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class FeedCollectModule extends FeedBasicModeModule {
    public final int a;
    public final InterfaceC792700UwT b;
    public final Lazy c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        Object mainPresenter = this.c.getValue();
        Intrinsics.checkNotNullParameter(mainPresenter, "mainPresenter");
        ArrayList arrayList = new ArrayList();
        arrayList.add(mainPresenter);
        qGroupPresenter2.addAll(arrayList);
        return qGroupPresenter2;
    }

    public /* synthetic */ FeedCollectModule(int i) {
        this(R.id.d6d, i, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel instanceof VideoItemParams) {
            return C816730Vu8.LIZ((VideoItemParams) qModel);
        }
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        C792680UwR c792680UwR;
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC792700UwT interfaceC792700UwT = this.b;
        if (interfaceC792700UwT != null && interfaceC792700UwT.LIZ() != null && (c792680UwR = InterfaceC792690UwS.LIZ) != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c792680UwR.LIZ(context);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (FeedLargeScreenAdaption.LIZ() && (getUiManager().rootView() instanceof ViewGroup)) {
            View viewRootView = getUiManager().rootView();
            if (viewRootView instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) viewRootView;
            } else {
                viewGroup2 = null;
            }
            return C791420UuP.LIZ(context, viewGroup2);
        }
        return C791420UuP.LIZ(context, viewGroup);
    }

    @Deprecated(message = "replace with constructor(feedCollectConfig: IFeedQuickCollectModuleConfig)")
    public FeedCollectModule(int i, int i2, InterfaceC792700UwT interfaceC792700UwT) {
        super(i);
        this.a = i2;
        this.b = interfaceC792700UwT;
        this.c = CommonUtilsKt.LJJIIZ(new ALambdaS850S0100000_19(this, 476));
    }
}
