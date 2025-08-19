package com.ss.android.ugc.aweme.im.format.chatroom.single;

import X.C1708080uRP;
import X.C1708330uRo;
import X.InterfaceC1708010uRI;
import X.InterfaceC1728110uxi;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.format.chatroom.formatengine.FormatEngineServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.FormatLoadingUI;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public class FormatLoadingUI extends NestedRipsUI<FormatLoadingLogical, C1708080uRP> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty formatEngineServiceLogic$delegate;
    public final C1708330uRo formatLifecycleObserver;
    public DmtStatusView statusView;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d124a;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
    }

    private final FormatEngineServiceLogic getFormatEngineServiceLogic() {
        return (FormatEngineServiceLogic) this.formatEngineServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public FormatLoadingLogical provideLogic() {
        return new FormatLoadingLogical(getInjectionAware());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLoadingUI.class, "formatEngineServiceLogic", "getFormatEngineServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/formatengine/FormatEngineServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0uRo] */
    public FormatLoadingUI(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        TaskPriority taskPriority = TaskPriority.High;
        super(ripsContext, false, false, taskPriority, taskPriority, DisplayTiming.WithFirstFrame);
        this.formatEngineServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatEngineServiceLogic.class, null);
        this.formatLifecycleObserver = new InterfaceC1708010uRI() { // from class: X.0uRo
            @Override // X.InterfaceC1708010uRI
            public final void LIZ() {
            }

            @Override // X.InterfaceC1708010uRI
            public final void LJII(FormatRoom room) {
                Intrinsics.checkNotNullParameter(room, "room");
                View myView = this.a.getMyView();
                final FormatLoadingUI formatLoadingUI = this.a;
                TimonTransmit.android_view_View_postDelayed(myView, new Runnable() { // from class: X.0uRp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DmtStatusView dmtStatusView = formatLoadingUI.statusView;
                        if (dmtStatusView != null) {
                            dmtStatusView.reset();
                        }
                        formatLoadingUI.getMyView().setVisibility(8);
                    }
                }, 200L);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        ViewGroup.LayoutParams layoutParams = myView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = -1;
            layoutParams.width = -1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(myView, layoutParams);
            DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.jhu);
            this.statusView = dmtStatusView;
            if (dmtStatusView != null) {
                dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(myView.getContext()));
            }
            DmtStatusView dmtStatusView2 = this.statusView;
            if (dmtStatusView2 != null) {
                dmtStatusView2.showLoading();
            }
            getFormatEngineServiceLogic().LJIILLIIL(this.formatLifecycleObserver);
            if (ABIMExperienceOptPart1.LJIILJJIL()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.dp5).setBackgroundColor(ABIMExperienceOptPart1.LIZIZ());
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }
}
