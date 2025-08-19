package com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.bottomcard;

import X.C1729940v0f;
import X.C1730280v1D;
import X.C408110Fsc;
import X.InterfaceC1734660v8H;
import android.view.View;
import com.bytedance.im.core.proto.LocationType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.IdleTipsApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.bottomcard.BottomCardLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatUILogicStartOptExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.PriorityLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class BottomCardLogic extends PriorityLogic<C1730280v1D> implements BottomCardApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty idleTipsApi$delegate;
    public boolean isPanelOpen;
    public final ReadOnlyProperty panelApi$delegate;
    public final SessionInfo sessionInfo;

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public boolean canBlockCheck() {
        return false;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onCreateOpt() {
        super.onCreateOpt();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void doLogicAfterFirstFrame() {
        observeOnPanelChange();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public boolean needFirstFrameOpt() {
        return ImEnterChatUILogicStartOptExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    public final void updateInputPanelHeight() {
        getIdleTipsApi().onStripShow();
    }

    private final IdleTipsApi getIdleTipsApi() {
        return (IdleTipsApi) this.idleTipsApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final void observeOnPanelChange() {
        getPanelApi().addOnPanelChangeListener(new InterfaceC1734660v8H() { // from class: X.0v1C
            @Override // X.InterfaceC1734660v8H
            public final /* synthetic */ void resetToTextPanel() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1734660v8H
            public final void onPanelChange(int i, View view) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPanelChange:panelType:");
                sb.append(i);
                sb.append(", panelView:");
                sb.append(view);
                IMLog.LIZJ(StringBuilderCache.release(sb));
                if (i != -2 && i != 1 && i != 2) {
                    BottomCardLogic bottomCardLogic = this.a;
                    bottomCardLogic.isPanelOpen = false;
                    C1730280v1D c1730280v1D = (C1730280v1D) bottomCardLogic.getState();
                    if (c1730280v1D == null || !Intrinsics.areEqual(c1730280v1D.c, Boolean.FALSE)) {
                        this.a.requestToHide();
                        return;
                    }
                    return;
                }
                BottomCardLogic bottomCardLogic2 = this.a;
                bottomCardLogic2.isPanelOpen = true;
                bottomCardLogic2.requestToHide();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic
    public String getPriorityTag() {
        String name = BottomCardLogic.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        observeOnPanelChange();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        setState(new ALambdaS918S0100000_34(this, 339));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        setState(AFLambdaS392S0000000_34.get$arr$(77));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BottomCardLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(BottomCardLogic.class, "idleTipsApi", "getIdleTipsApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/inputtips/idletips/IdleTipsApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomCardLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.idleTipsApi$delegate = getInjectionAware().LJIIIZ(this, IdleTipsApi.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void onCloseEvent(C408110Fsc event) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == LocationType.FloatBottom.getValue()) {
            String str2 = event.LIZIZ;
            C1730280v1D c1730280v1D = (C1730280v1D) getState();
            if (c1730280v1D != null) {
                str = c1730280v1D.b;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str2, str)) {
                requestToHide();
            }
        }
    }

    @Subscribe
    public final void onVisibilityNotified(C1729940v0f event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ.a != null && !this.isPanelOpen) {
            if (!event.LIZJ && this.sessionInfo.getLoadingByHalfScreen()) {
                return;
            }
            setState(new ALambdaS918S0100000_34(event, 338));
            if (Intrinsics.areEqual(event.LIZ, "show")) {
                requestToShow();
            } else {
                if (!Intrinsics.areEqual(event.LIZ, "close")) {
                    return;
                }
                requestToHide();
            }
        }
    }
}
