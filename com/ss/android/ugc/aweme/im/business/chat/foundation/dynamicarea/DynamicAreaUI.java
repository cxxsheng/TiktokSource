package com.ss.android.ugc.aweme.im.business.chat.foundation.dynamicarea;

import X.AbstractC1722650uou;
import X.C1720910um6;
import X.C1720930um8;
import X.C1722640uot;
import X.C1754050vdY;
import X.C2247801Crf;
import X.C514780K0r;
import X.InterfaceC1720920um7;
import X.InterfaceC1722660uov;
import X.InterfaceC1728110uxi;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatUILogicStartOptExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.DynamicAreaInfoResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.zoom.MaxWidthFrameLayout;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.jvm.internal.ALambdaS610S0200000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes29.dex */
public final class DynamicAreaUI extends RipsUI<DynamicAreaLogical, C1722640uot> implements InterfaceC1720920um7, InterfaceC1722660uov {
    public AbstractC1722650uou currentDynamicAreaView;
    public final C1722640uot initial;
    public final SessionInfo sessionInfo;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d0c47;
    }

    @Override // X.InterfaceC1720920um7
    public void onHide() {
    }

    @Override // X.InterfaceC1720920um7
    public void onShow() {
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void doUILogicAfterFirstFrame() {
        observeChange();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1722640uot initialState() {
        return this.initial;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1722640uot provideInitialState() {
        return this.initial;
    }

    public void refreshSlot() {
        C1720930um8.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public boolean needDoFirstFrameOpt() {
        return ImEnterChatUILogicStartOptExp.LIZ();
    }

    @Override // X.InterfaceC1720920um7
    public C1720910um6 provideSize() {
        return new C1720910um6(-2, -2);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        AbstractC1722650uou abstractC1722650uou = this.currentDynamicAreaView;
        if (abstractC1722650uou != null) {
            abstractC1722650uou.LIZJ();
        }
    }

    @Override // X.InterfaceC1720920um7
    public boolean needShow() {
        C1722640uot value = getUiState().getValue();
        if (value == null) {
            value = this.initial;
        }
        return value.a;
    }

    private final void observeChange() {
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.foundation.dynamicarea.DynamicAreaUI.observeChange.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1722640uot) obj).a);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514780K0r(new ALambdaS918S0100000_34(this, LivePhotoEditExperiments.DEFAULT)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.foundation.dynamicarea.DynamicAreaUI.observeChange.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1722640uot) obj).b;
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514780K0r(new ALambdaS918S0100000_34(this, 501)));
    }

    @Override // X.InterfaceC1722660uov
    public View addCustomView(int i) {
        return doAddCustomView(i, 0, 0, null);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = (Context) getInjectionAware().LIZ(Context.class, "title_zoom_context");
        if (context != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), layoutResource(), parent, false)) != null) {
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return super.onCreateView(parent);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        if (ZoomUtils.LJIIIZ((Context) getInjectionAware().get(Context.class, null))) {
            ((MaxWidthFrameLayout) myView).setMaxWidth(ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 90));
        }
        observeChange();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreatedOpt(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreatedOpt(myView);
        if (ZoomUtils.LJIIIZ((Context) getInjectionAware().get(Context.class, null))) {
            ((MaxWidthFrameLayout) myView).setMaxWidth(ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 90));
        }
    }

    public final void showDynamicView(DynamicAreaInfoResponse dynamicAreaInfoResponse) {
        if (dynamicAreaInfoResponse == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the dynamic response is  ");
        sb.append(dynamicAreaInfoResponse);
        IMLog.i(StringBuilderCache.release(sb));
        C2247801Crf.LIZ(dynamicAreaInfoResponse, (SessionInfo) getInjectionAware().get(SessionInfo.class, null), new ALambdaS610S0200000_34(this, dynamicAreaInfoResponse, 21));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicAreaUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.sessionInfo = sessionInfo;
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        String conversationId = sessionInfo.getConversationId();
        Keva keva = c1754050vdYLJ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("has_dynamic_area");
        sb.append(conversationId);
        this.initial = new C1722640uot(keva.getBoolean(StringBuilderCache.release(sb), false), 2);
    }

    public View addCustomView(int i, int i2, int i3) {
        return doAddCustomView(i, i2, i3, null);
    }

    private final View doAddCustomView(int i, int i2, int i3, FrameLayout.LayoutParams layoutParams) throws Throwable {
        if (!getViewInstalled()) {
            return null;
        }
        View myView = getMyView();
        Intrinsics.checkNotNull(myView, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.zoom.MaxWidthFrameLayout");
        ViewGroup viewGroup = (ViewGroup) myView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), i, viewGroup, false);
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iLJI = ZoomUtils.LJI(context, i2);
        Context context2 = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        viewGroup.setPadding(iLJI, 0, ZoomUtils.LJI(context2, i3), 0);
        if (layoutParams == null) {
            viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.InterfaceC1722660uov
    public View addCustomView(int i, int i2, int i3, int i4, int i5) {
        if (i2 != -2 && i2 != -1) {
            if (i2 >= 0) {
                i2 = ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), i2);
            } else {
                i2 = -2;
            }
        }
        if (i3 != -2 && i3 != -1) {
            if (i3 >= 0) {
                i3 = ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), i3);
            } else {
                i3 = -2;
            }
        }
        return doAddCustomView(i, i4, i5, new FrameLayout.LayoutParams(i2, i3));
    }
}
