package com.ss.android.ugc.aweme.im.business.chat.feature.punish;

import X.C1179704ci;
import X.C1750500vXp;
import X.InterfaceC1728110uxi;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.BackGroundType;
import com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes29.dex */
public final class GroupPunishUI extends TopBarUI<GroupPunishLogic, C1750500vXp> {
    public FrameLayout flGroupPunish;
    public Drawable flGroupPunishBg;
    public TextView tv;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1ccf;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI
    public int getBgResourceType() {
        return BackGroundType.RESOURCE.getValue();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1750500vXp initialState() {
        return new C1750500vXp(2);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.punish.GroupPunishUI.onAttach.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1750500vXp) obj).b);
            }
        }), AFLambdaS365S0000000_12.get$arr$(333)).observe(getLifecycleOwner(), new C1179704ci(new ALambdaS918S0100000_34(this, 394)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupPunishUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, DisplayTiming.Lazy);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Drawable background;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.flGroupPunish = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.iz7);
        this.tv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._2ds_res_0x7f0ab8a1);
        FrameLayout frameLayout = this.flGroupPunish;
        if (frameLayout != null) {
            background = frameLayout.getBackground();
        } else {
            background = null;
        }
        this.flGroupPunishBg = background;
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.punish.GroupPunishUI.onViewCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1750500vXp) obj).b);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1179704ci(new ALambdaS892S0100000_8(myView, 181)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.punish.GroupPunishUI.onViewCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1750500vXp) obj).c;
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1179704ci(new ALambdaS913S0100000_29(this, 359)));
    }
}
