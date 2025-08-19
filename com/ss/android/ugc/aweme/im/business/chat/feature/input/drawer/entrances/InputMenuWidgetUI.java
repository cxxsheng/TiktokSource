package com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances;

import X.AbstractC1718440ui7;
import X.C1717500ugb;
import X.C1718600uiN;
import X.C1723450uqC;
import X.C777170UTw;
import X.C871803Mb;
import X.InterfaceC1728110uxi;
import Y.ACallableS127S0200000_34;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.menu.InputMenuApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsEnterChatRequestServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ServiceComponentConf;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ServiceComponentSingleConf;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.EnterChatResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InputMenuStyle;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class InputMenuWidgetUI extends AbsWidgetUI<MenuWidgetLogic, C777170UTw> implements InputMenuWidgetApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty inputMenuAPi$delegate;
    public final InputPanelParams inputPanelParams;
    public final SessionInfo sessionInfo;
    public final ReadOnlyProperty singleEnterChatRequestServiceLogic$delegate;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI
    public void listenDrawerExposure() {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, X.InterfaceC1717760uh1
    public boolean canSelfShow() {
        return checkChannelShow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, X.InterfaceC1717760uh1
    public AbstractC1718440ui7 exposureChannel() {
        return getChannel();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C777170UTw initialState() {
        return new C777170UTw(null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.InputMenuWidgetApi
    public boolean isShowing() {
        return canSelfShow();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C777170UTw provideInitialState() {
        return new C777170UTw(null);
    }

    private final InputMenuApi getInputMenuAPi() {
        return (InputMenuApi) this.inputMenuAPi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final AbsEnterChatRequestServiceLogic getSingleEnterChatRequestServiceLogic() {
        return (AbsEnterChatRequestServiceLogic) this.singleEnterChatRequestServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public MenuWidgetLogic provideLogic() {
        return new MenuWidgetLogic(getInjectionAware());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InputMenuWidgetUI.class, "inputMenuAPi", "getInputMenuAPi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/menu/InputMenuApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InputMenuWidgetUI.class, "singleEnterChatRequestServiceLogic", "getSingleEnterChatRequestServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsEnterChatRequestServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI
    public AbstractC1718440ui7 generateChannel() {
        AbstractC1718440ui7 abstractC1718440ui7 = new AbstractC1718440ui7(this.inputPanelParams) { // from class: X.0uiC
            public final int LJIIJ;

            @Override // X.AbstractC1722200uoB
            public final boolean LJII(Context context, Fragment fragment) {
                Intrinsics.checkNotNullParameter(context, "context");
                return true;
            }

            @Override // X.AbstractC1718440ui7
            public final int LJIIJ() {
                return R.drawable.im_input_menu_switch;
            }

            @Override // X.AbstractC1722200uoB
            public final int LIZLLL() {
                return this.LJIIJ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(params);
                Intrinsics.checkNotNullParameter(params, "params");
                this.LJIIJ = 55;
            }

            @Override // X.AbstractC1718440ui7
            public final C1718500uiD LJIIIZ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                if (ImInputDrawerExp.LIZ(Integer.valueOf(this.LIZ.LIZ.getChatType()))) {
                    return new C1718500uiD(ZoomUtils.LJI(context, 44), ZoomUtils.LJI(context, 44), ZoomUtils.LJI(context, 8));
                }
                return new C1718500uiD(ZoomUtils.LJI(context, 44), ZoomUtils.LJI(context, 44), ZoomUtils.LJI(context, 5));
            }
        };
        Lazy lazy = ImInputDrawerExp.LIZ;
        if (ImInputDrawerExp.LIZIZ(Integer.valueOf(this.inputPanelParams.LIZ.getChatType()))) {
            Context context = (Context) getInjectionAware().get(Context.class, null);
            String name = InputMenuWidgetUI.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            ImTask.callInBackground(name, new ACallableS127S0200000_34(abstractC1718440ui7, context, 14));
        }
        return abstractC1718440ui7;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI
    public void listenCurSelectedChannel() {
        LiveData liveDataLIZIZ;
        LiveData<C1717500ugb> exposureState = getDrawerApi().getExposureState();
        if (exposureState != null && (liveDataLIZIZ = RipsLiveDataDslKt.LIZIZ(exposureState, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.InputMenuWidgetUI.listenCurSelectedChannel.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1717500ugb) obj).LIZLLL;
            }
        })) != null) {
            liveDataLIZIZ.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C871803Mb(new ALambdaS918S0100000_34(this, 290)));
        }
    }

    private final boolean checkChannelShow() {
        List<ServiceComponentSingleConf> listLIZLLL;
        Integer numValueOf;
        ServiceComponentConf value;
        LiveData<ServiceComponentConf> liveDataMenuDataExpose = getInputMenuAPi().menuDataExpose();
        if (liveDataMenuDataExpose != null && (value = liveDataMenuDataExpose.getValue()) != null) {
            listLIZLLL = value.LIZLLL();
        } else {
            listLIZLLL = null;
        }
        int inputStyleFromEnterChat = getInputStyleFromEnterChat();
        IMModuleTag iMModuleTag = IMModuleTag.InputMenu;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkChannelShow:menuData.size=");
        if (listLIZLLL != null) {
            numValueOf = Integer.valueOf(listLIZLLL.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(",inputStyle=");
        sb.append(inputStyleFromEnterChat);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (listLIZLLL == null || listLIZLLL.isEmpty() || inputStyleFromEnterChat == InputMenuStyle.SHOW_INPUT_NOT_USE_MENU.getStyle() || inputStyleFromEnterChat == InputMenuStyle.SHOW_INPUT_NOT_EMOJI_VOICE.getStyle()) {
            return false;
        }
        return true;
    }

    private final int getInputStyleFromEnterChat() {
        String localKV;
        Map<Integer, EnterChatResponse> mapLJIILLIIL;
        EnterChatResponse enterChatResponse;
        AbsEnterChatRequestServiceLogic singleEnterChatRequestServiceLogic = getSingleEnterChatRequestServiceLogic();
        if (singleEnterChatRequestServiceLogic != null && (mapLJIILLIIL = singleEnterChatRequestServiceLogic.LJIILLIIL()) != null && (enterChatResponse = mapLJIILLIIL.get(1)) != null) {
            C1718600uiN c1718600uiNLJJLJ = enterChatResponse.LJJLJ();
            if (c1718600uiNLJJLJ != null) {
                return c1718600uiNLJJLJ.LIZ();
            }
            return 0;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        if (conversationLJII != null && (localKV = conversationLJII.getLocalKV("menu_input_style")) != null) {
            return Integer.parseInt(localKV);
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI
    public void onChannelClicked(View view, AbstractC1718440ui7 abstractC1718440ui7) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((MenuWidgetLogic) getLogic()).onChannelClick(view, abstractC1718440ui7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public InputMenuWidgetUI(InterfaceC1728110uxi ripsContext, DisplayTiming displayTiming) {
        DisplayTiming displayTiming2 = displayTiming;
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        super(ripsContext, false, true, TaskPriority.Low, TaskPriority.Low, displayTiming2 == null ? DisplayTiming.Lazy : displayTiming2);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.inputPanelParams = (InputPanelParams) getInjectionAware().get(InputPanelParams.class, null);
        this.inputMenuAPi$delegate = getInjectionAware().LJIIIZ(this, InputMenuApi.class, null);
        this.singleEnterChatRequestServiceLogic$delegate = getInjectionAware().LJI(this, AbsEnterChatRequestServiceLogic.class, null);
    }
}
