package com.ss.android.ugc.aweme.im.sdk.chat.rips.title.report;

import X.C1720800ulv;
import X.C872703Mk;
import X.InterfaceC1728110uxi;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.title.ConsultTitleLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.title.ConsultTitleUI;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class ConsultReportTitleUI extends ConsultTitleUI {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty reportChatLogicApi$delegate;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.title.ConsultTitleUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final ListLogicApi getReportChatLogicApi() {
        return (ListLogicApi) this.reportChatLogicApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public ConsultTitleLogic provideLogic() {
        return new ConsultReportTitleLogic(getInjectionAware());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ConsultReportTitleUI.class, "reportChatLogicApi", "getReportChatLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConsultReportTitleUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.reportChatLogicApi$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.title.ConsultTitleUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        getTitleBar().setRightTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) getInjectionAware().get(Context.class, null), R.color.__res_0x7f060156));
        getTitleBar().setLeftIcon(R.drawable.im_icon_titlebar_close);
        getTitleBar().setRightText(R.string.__res_0x7f113d5f);
        getReportChatLogicApi().getSelectedData().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C872703Mk(new ALambdaS918S0100000_34(this, 825)));
    }

    public final void updateSelectMsgState(Set<Message> set) {
        if (set != null && !set.isEmpty()) {
            ViewGroup rightView = getTitleBar().getRightView();
            if (rightView != null) {
                rightView.setAlpha(1.0f);
            }
            C1720800ulv.LIZIZ(getTitleBar().getRightView());
            return;
        }
        ViewGroup rightView2 = getTitleBar().getRightView();
        if (rightView2 != null) {
            rightView2.setAlpha(0.34f);
        }
        ViewGroup rightView3 = getTitleBar().getRightView();
        int i = C1720800ulv.LIZ;
        if (rightView3 == null) {
            return;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(rightView3, null);
    }
}
