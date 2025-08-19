package com.ss.android.ugc.aweme.im.business.chat.feature.announcement;

import X.C03MX;
import X.C1720520ulT;
import X.C1753320vcN;
import X.InterfaceC1728110uxi;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.BackGroundType;
import com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import kotlin.Deprecated;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

@Deprecated(message = "server支持官方群浮条新框架后删除")
/* loaded from: classes29.dex */
public abstract class AnnouncementUI extends TopBarUI<AnnounceLogic, C1753320vcN> {
    public AnnouncementViewHolderRips mViewHolder;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1886;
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
    public C1753320vcN initialState() {
        return new C1753320vcN(null, false);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.announcement.AnnouncementUI.onAttach.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1753320vcN) obj).b);
            }
        }), AFLambdaS365S0000000_12.get$arr$(307)).observe(getLifecycleOwner(), new C03MX(new ALambdaS918S0100000_34(this, 85)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnouncementUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, DisplayTiming.Lazy);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.ple);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        this.mViewHolder = new AnnouncementViewHolderRips(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (AnnounceLogic) getLogic());
        myView.setVisibility(8);
        String str = C1720520ulT.LIZ;
        C1720520ulT.LIZJ(getRootView());
        setMyViewBg(myView.getBackground());
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.announcement.AnnouncementUI.onViewCreated.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1753320vcN) obj).b);
            }
        }).observe(getLifecycleOwner(), new C03MX(new ALambdaS903S0100000_19(myView, 486)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.announcement.AnnouncementUI.onViewCreated.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1753320vcN) obj).c;
            }
        }).observe(getLifecycleOwner(), new C03MX(new ALambdaS918S0100000_34(this, 86)));
    }
}
