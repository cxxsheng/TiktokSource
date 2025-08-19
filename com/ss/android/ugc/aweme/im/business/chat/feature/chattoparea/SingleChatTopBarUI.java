package com.ss.android.ugc.aweme.im.business.chat.feature.chattoparea;

import X.C1709270uTK;
import X.C1709280uTL;
import X.C1718990uj0;
import X.C514530Jzs;
import X.InterfaceC1708560uSB;
import X.InterfaceC1728110uxi;
import android.view.View;
import android.view.ViewParent;
import androidx.cardview.widget.CardView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarUI;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.DrawerStateEnum;
import com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes29.dex */
public final class SingleChatTopBarUI extends NestedRipsUI<SingleChatTopBarLogic, C1718990uj0> implements TopBarApi {
    public final MutableLiveData<Integer> expandStatus;
    public final MutableLiveData<Boolean> showStatus;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1710;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarApi
    public MutableLiveData<Integer> getExpandStatus() {
        return this.expandStatus;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarApi
    public MutableLiveData<Boolean> getShowStatus() {
        return this.showStatus;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1718990uj0 initialState() {
        return new C1718990uj0(false);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarApi
    public void initCardView() {
        setCardViewParams(new C1709270uTK(0), 0);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarApi
    public int topBarHeight() {
        return getMyView().getHeight();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarApi
    public CardView getCardView() {
        ViewParent parent = getMyView().getParent();
        if (parent instanceof CardView) {
            return (CardView) parent;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.chattoparea.SingleChatTopBarUI.onCreate.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1718990uj0) obj).b);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514530Jzs(new ALambdaS918S0100000_34(this, 182)));
        attach(new ALambdaS559S0200000_34(sessionInfo, this, 15));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initCardView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleChatTopBarUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.showStatus = new MutableLiveData<>(Boolean.FALSE);
        this.expandStatus = new MutableLiveData<>(Integer.valueOf(DrawerStateEnum.DrawerClose.getState()));
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI
    public void linkToParent(RipsUI<?, ?> ui) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        super.linkToParent(ui);
        if (!(ui instanceof InterfaceC1708560uSB) && !(ui instanceof ChatStickTopBarUI)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(ui);
            sb.append(" is not implement ITopBarApi");
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarApi
    public void setCardViewParams(C1709270uTK c1709270uTK, int i) {
        C1709280uTL.LIZ(this, c1709270uTK);
    }
}
