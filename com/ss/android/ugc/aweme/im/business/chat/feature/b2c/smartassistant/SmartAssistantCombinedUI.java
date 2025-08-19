package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.smartassistant;

import X.C1713150uZa;
import X.C1713180uZd;
import X.C1713190uZe;
import X.C1713210uZg;
import X.C2279631E4o;
import X.C514440Jzj;
import X.C558270LoE;
import X.C558280LoF;
import X.InterfaceC1713160uZb;
import X.InterfaceC1728110uxi;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic;
import com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.RecommendQuickReply;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class SmartAssistantCombinedUI extends PriorityOptionalUI<SmartAssistantCombinedLogic, C1713180uZd> implements SACombineApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1713190uZe Companion;
    public C1713210uZg adapter;
    public final ReadOnlyProperty chatScreenSizeLogic$delegate;
    public final ReadOnlyProperty inputApi$delegate;
    public final ReadOnlyProperty listLogicApi$delegate;
    public final ReadOnlyProperty rootApi$delegate;
    public RecyclerView rvItems;
    public final Lazy sessionInfo$delegate;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1c76;
    }

    @Override // com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final ChatScreenSizeLogic getChatScreenSizeLogic() {
        return (ChatScreenSizeLogic) this.chatScreenSizeLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final InputApi getInputApi() {
        return (InputApi) this.inputApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final ListLogicApi getListLogicApi() {
        return (ListLogicApi) this.listLogicApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final ChatRoomRootUIApi getRootApi() {
        return (ChatRoomRootUIApi) this.rootApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final SessionInfo getSessionInfo() {
        return (SessionInfo) this.sessionInfo$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1713180uZd initialState() {
        return new C1713180uZd(new C1713150uZa(false, false), 16);
    }

    @Override // com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalUI
    public InterfaceC1713160uZb onCreateAnim() {
        return new C2279631E4o(getMyView(), getChatScreenSizeLogic());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.b2c.smartassistant.SACombineApi
    public void onTouchTap() {
        ((SmartAssistantCombinedLogic) getLogic()).hide();
    }

    @Override // com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalUI
    public void onShow() {
        C1713180uZd c1713180uZd = (C1713180uZd) getUiState().getValue();
        if (c1713180uZd == null) {
            return;
        }
        bindState(c1713180uZd);
    }

    @Override // com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalUI, X.InterfaceC2279671E4s
    public void onShowDone() {
        super.onShowDone();
        ListLogicApi listLogicApi = getListLogicApi();
        if (listLogicApi != null) {
            listLogicApi.scrollToBottom("smart_combine", true, null, -1);
        }
    }

    private final void observeChatBgChange() {
        LiveData<C558270LoE> chatBgChange = getRootApi().getChatBgChange();
        if (chatBgChange != null) {
            chatBgChange.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514440Jzj(new ALambdaS918S0100000_34(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO)));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalUI
    public void observeUIState() {
        super.observeUIState();
        getUiState().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514440Jzj(new ALambdaS918S0100000_34(this, 148)));
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0uZe] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SmartAssistantCombinedUI.class, "rootApi", "getRootApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SmartAssistantCombinedUI.class, "inputApi", "getInputApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/old/InputApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SmartAssistantCombinedUI.class, "chatScreenSizeLogic", "getChatScreenSizeLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatScreenSizeLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SmartAssistantCombinedUI.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        Companion = new Object() { // from class: X.0uZe
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalUI
    public void initView() {
        getMyView().setBackgroundColor(C558280LoF.LIZIZ());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.wog);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.rvItems = recyclerView;
        C1713210uZg c1713210uZg = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvItems");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getMyView().getContext()));
        this.adapter = new C1713210uZg((SmartAssistantCombinedLogic) getLogic(), getInputApi(), getSessionInfo());
        RecyclerView recyclerView2 = this.rvItems;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvItems");
            recyclerView2 = null;
        }
        C1713210uZg c1713210uZg2 = this.adapter;
        if (c1713210uZg2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            c1713210uZg = c1713210uZg2;
        }
        recyclerView2.setAdapter(c1713210uZg);
        observeChatBgChange();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartAssistantCombinedUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, DisplayTiming.Lazy);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.rootApi$delegate = getInjectionAware().LJIIIZ(this, ChatRoomRootUIApi.class, null);
        this.inputApi$delegate = getInjectionAware().LJIIIZ(this, InputApi.class, null);
        this.chatScreenSizeLogic$delegate = getInjectionAware().LJIIIZ(this, ChatScreenSizeLogic.class, null);
        this.listLogicApi$delegate = getInjectionAware().LJI(this, ListLogicApi.class, null);
        this.sessionInfo$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 185));
    }

    public final void bindState(C1713180uZd c1713180uZd) {
        List<SuggestMsg> listEmptyList = c1713180uZd.b;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        List<RecommendQuickReply> listEmptyList2 = c1713180uZd.d;
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        CollectionsKt.filterNotNullTo(CollectionsKt___CollectionsKt.take(CollectionsKt___CollectionsKt.plus((Collection) listEmptyList, (Iterable) listEmptyList2), 2), arrayList);
        C1713210uZg c1713210uZg = this.adapter;
        C1713210uZg c1713210uZg2 = null;
        if (c1713210uZg == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c1713210uZg = null;
        }
        c1713210uZg.getClass();
        c1713210uZg.d = arrayList;
        C1713210uZg c1713210uZg3 = this.adapter;
        if (c1713210uZg3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c1713210uZg3 = null;
        }
        c1713210uZg3.e = c1713180uZd.c;
        C1713210uZg c1713210uZg4 = this.adapter;
        if (c1713210uZg4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            c1713210uZg2 = c1713210uZg4;
        }
        c1713210uZg2.notifyDataSetChanged();
    }
}
