package com.ss.android.ugc.aweme.im.ecom.ui;

import X.C0UU7;
import X.C1708080uRP;
import X.C1708390uRu;
import X.C1865420yXB;
import X.InterfaceC1728110uxi;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.ecom.ui.title.EcomTitleBarLeftLogic;
import com.ss.android.ugc.aweme.im.ecom.ui.title.EcomTitleBarLeftUI;
import com.ss.android.ugc.aweme.im.ecom.ui.title.EcomTitleBarRightLogic;
import com.ss.android.ugc.aweme.im.ecom.ui.title.EcomTitleBarRightUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.title.SessionTitleLogic;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class EcomTitleBarUI extends NestedRipsUI<EcomTitleBarLogic, C1708390uRu> implements EcomTitleBarApi {
    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1850;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0uRu] */
    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708390uRu initialState() {
        return new State() { // from class: X.0uRu
        };
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        attach(new ALambdaS865S0100000_34(this, 726));
    }

    public void bindTitle() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindTitle ");
        sb.append(hashCode());
        IMLog.LIZ(StringBuilderCache.release(sb));
        EcomTitleBarCenterUI ecomTitleBarCenterUI = new EcomTitleBarCenterUI(getRipsContext());
        linkToParent(ecomTitleBarCenterUI);
        getRipsContext().bindInternal(ecomTitleBarCenterUI, R.id.bz8, EcomTitleBarCenterUI.class, SessionTitleLogic.class, C1865420yXB.class);
        EcomTitleBarLeftUI ecomTitleBarLeftUI = new EcomTitleBarLeftUI(getRipsContext());
        linkToParent(ecomTitleBarLeftUI);
        getRipsContext().bindInternal(ecomTitleBarLeftUI, R.id.lnf, EcomTitleBarLeftUI.class, EcomTitleBarLeftLogic.class, C1708080uRP.class);
        EcomTitleBarRightUI ecomTitleBarRightUI = new EcomTitleBarRightUI(getRipsContext());
        linkToParent(ecomTitleBarRightUI);
        getRipsContext().bindInternal(ecomTitleBarRightUI, R.id.r5__res_0x7f0a77b1, EcomTitleBarRightUI.class, EcomTitleBarRightLogic.class, C0UU7.class);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcomTitleBarUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
