package com.ss.android.ugc.aweme.im.format.rips.title;

import X.C03KD;
import X.C1707860uR3;
import X.C1708080uRP;
import X.C1711350uWg;
import X.C1711360uWh;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1728110uxi;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.NothingNestedLogical;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.rips.slot.BaseSlotRipsUI;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.ALambdaS257S0300000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class FormatTitleContentUI extends BaseSlotRipsUI<NothingNestedLogical, C1708080uRP> implements JsEventSubscriber {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty formatPlayServiceLogic$delegate;
    public TextView tvName;
    public TextView tvTopHint;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1255;
    }

    @Override // com.ss.android.ugc.aweme.im.rips.slot.BaseSlotRipsUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final TextView getTvName() {
        return this.tvName;
    }

    public final TextView getTvTopHint() {
        return this.tvTopHint;
    }

    public final FormatPlayServiceLogic getFormatPlayServiceLogic() {
        return (FormatPlayServiceLogic) this.formatPlayServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        EventCenter.registerJsEventSubscriber("avatar_status_change", this);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        EventCenter.unregisterJsEventSubscriber("avatar_status_change", this);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatTitleContentUI.class, "formatPlayServiceLogic", "getFormatPlayServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatPlayServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public final void setTvName(TextView textView) {
        this.tvName = textView;
    }

    public final void setTvTopHint(TextView textView) {
        this.tvTopHint = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatTitleContentUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.formatPlayServiceLogic$delegate = getInjectionAware().LJI(this, FormatPlayServiceLogic.class, null);
    }

    @Override // com.ss.android.ugc.aweme.im.rips.slot.BaseSlotRipsUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        MutableLiveData<C1707860uR3> mutableLiveData;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.tvName = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.jhq);
        this.tvTopHint = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._3gm_res_0x7f0abf62);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._3gn_res_0x7f0abf63);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FormatPlayServiceLogic formatPlayServiceLogic = getFormatPlayServiceLogic();
        if (formatPlayServiceLogic != null && (mutableLiveData = formatPlayServiceLogic.f) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C03KD(new ALambdaS257S0300000_34(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, myView, 23)));
        }
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        Integer numValueOf;
        boolean z;
        boolean z2;
        C1711350uWg c1711350uWg;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        C1711350uWg c1711350uWg2;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl1;
        FormatRoom value;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        if (Intrinsics.areEqual(jsEvent.getEventName(), "avatar_status_change")) {
            XReadableMap params = jsEvent.getParams();
            if (params != null) {
                numValueOf = Integer.valueOf(params.getInt("to_status"));
            } else {
                numValueOf = null;
            }
            TextView textView = this.tvTopHint;
            if (textView != null) {
                C1711360uWh c1711360uWh = C1711360uWh.LIZ;
                FormatPlayServiceLogic formatPlayServiceLogic = getFormatPlayServiceLogic();
                boolean z3 = false;
                if (formatPlayServiceLogic != null && (c1711350uWg2 = formatPlayServiceLogic.e) != null && (interfaceC1162704ZyKl1 = c1711350uWg2.kl1()) != null && (value = interfaceC1162704ZyKl1.getValue()) != null && value.isAssistant()) {
                    z = true;
                } else {
                    z = false;
                }
                FormatPlayServiceLogic formatPlayServiceLogic2 = getFormatPlayServiceLogic();
                if (formatPlayServiceLogic2 != null && (c1711350uWg = formatPlayServiceLogic2.e) != null && (interfaceC1162204ZtQl1 = c1711350uWg.ql1()) != null && interfaceC1162204ZtQl1.getValue().booleanValue()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (numValueOf != null && numValueOf.intValue() == 1) {
                    z3 = true;
                }
                c1711360uWh.getClass();
                String str = "24小时在线";
                if (!z && z2) {
                    str = z3 ? "公开·所有人可互动" : "私密·仅自己可互动";
                }
                textView.setText(str);
            }
        }
    }
}
