package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply;

import X.C0FQE;
import X.C0K00;
import X.C0M19;
import X.C1382170lxk;
import X.C1708870uSg;
import X.C1713250uZk;
import X.C1713300uZp;
import X.C1722030unu;
import X.C1722040unv;
import X.C1722910upK;
import X.C1727070uw2;
import X.C1730050v0q;
import X.C1731290v2q;
import X.C1734260v7d;
import X.C1734270v7e;
import X.C1734300v7h;
import X.C1734370v7o;
import X.C1734970v8m;
import X.C1735050v8u;
import X.C1735060v8v;
import X.C1736770vBg;
import X.C1740330vHQ;
import X.C1744080vNT;
import X.C1AZ8;
import X.C20433714qi;
import X.C20456814uR;
import X.C568800MCl;
import X.C576640Mcl;
import X.InterfaceC1714660uc1;
import X.InterfaceC1734660v8H;
import Y.AConsumerS121S0100000_34;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.model.GifReplyBean;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.IdleTipsApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendApi;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApi;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatRipsOptExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.lightcamera.LightCameraInteractiveHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CloneXEmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.BasicPriorityLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.AFLambdaS447S0000000_34;
import kotlin.jvm.internal.ALambdaS41S0010000_34;
import kotlin.jvm.internal.ALambdaS58S0210000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.ALambdaS971S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class GifRecomReplyLogic extends BasicPriorityLogic<C1734270v7e> implements GifRecomReplyApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1722910upK Companion;
    public final ReadOnlyProperty actionBarApi$delegate;
    public final ReadOnlyProperty autoEmojiApi$delegate;
    public boolean canShow;
    public final ReadOnlyProperty chatListApi$delegate;
    public Message currentReplyMsg;
    public final MutableLiveData<C1734370v7o> dataChangeEvent;
    public boolean firstQueryMessage;
    public boolean firstQueryMessageLiveData;
    public final FragmentActivity fragmentActivity;
    public final ReadOnlyProperty idleTipsApi$delegate;
    public boolean isAutoShowFirst;
    public C1722040unv lightInteractionMsgReplyHelper;
    public final ReadOnlyProperty panelApi$delegate;
    public boolean panelShow;
    public final MutableLiveData<Boolean> panelShowLiveData;
    public final ReadOnlyProperty quickAlbumApi$delegate;
    public long ripsCreateTime;
    public Message scrollCloseMsg;
    public final MutableLiveData<Integer> scrollPositionEvent;
    public final SessionInfo sessionInfo;
    public final MutableLiveData<Long> showBtnMsgIndexLivedata;
    public final Lazy viewModel$delegate;
    public boolean withAnim;

    public final boolean getCanShow() {
        return this.canShow;
    }

    public final Message getCurrentReplyMsg() {
        return this.currentReplyMsg;
    }

    public final MutableLiveData<C1734370v7o> getDataChangeEvent() {
        return this.dataChangeEvent;
    }

    public final boolean getFirstQueryMessage() {
        return this.firstQueryMessage;
    }

    public final boolean getFirstQueryMessageLiveData() {
        return this.firstQueryMessageLiveData;
    }

    public final boolean getPanelShow() {
        return this.panelShow;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyApi
    public MutableLiveData<Boolean> getPanelShowLiveData() {
        return this.panelShowLiveData;
    }

    public final Message getScrollCloseMsg() {
        return this.scrollCloseMsg;
    }

    public final MutableLiveData<Integer> getScrollPositionEvent() {
        return this.scrollPositionEvent;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyApi
    public MutableLiveData<Long> getShowBtnMsgIndexLivedata() {
        return this.showBtnMsgIndexLivedata;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public boolean needFirstFrameOpt() {
        return ImEnterChatRipsOptExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void observerDataAfterBootFinish() {
        observeViewModel();
        observePanelApi();
    }

    public final void updateInputPanelHeight() {
        getIdleTipsApi().onStripShow();
    }

    private final ActionBarApi getActionBarApi() {
        return (ActionBarApi) this.actionBarApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final AutoEmojiApi getAutoEmojiApi() {
        return (AutoEmojiApi) this.autoEmojiApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final IdleTipsApi getIdleTipsApi() {
        return (IdleTipsApi) this.idleTipsApi$delegate.getValue(this, $$delegatedProperties[4]);
    }

    private final AlbumQuickSendApi getQuickAlbumApi() {
        return (AlbumQuickSendApi) this.quickAlbumApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public int checkPriorityState() {
        if (this.currentReplyMsg != null && this.canShow) {
            return 1;
        }
        return 0;
    }

    public final ListLogicApi getChatListApi() {
        return (ListLogicApi) this.chatListApi$delegate.getValue(this, $$delegatedProperties[5]);
    }

    public final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final GifRecomReplyViewModel getViewModel() {
        return (GifRecomReplyViewModel) this.viewModel$delegate.getValue();
    }

    public final boolean isShowCoverHolderViewPanel() {
        if (getPanelApi().getPanelType() == -1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onCreateOpt() {
        observeChatList();
        this.ripsCreateTime = getServerTime();
        initState();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        setState(new ALambdaS918S0100000_34(this, 218));
    }

    private final void initState() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initialState.firstVisible=");
        sb.append(false);
        IMLog.i("GifRecomReplyUI", StringBuilderCache.release(sb));
        setState(new ALambdaS41S0010000_34(false, 6));
    }

    public final long getServerTime() {
        long jLongValue;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lLIZIZ = ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = 0;
        }
        return jCurrentTimeMillis + jLongValue;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        IMLog.LIZIZ("GifRecomReplyLogic", "performShow() called");
        if (this.currentReplyMsg != null) {
            AutoEmojiApi autoEmojiApi = getAutoEmojiApi();
            if (autoEmojiApi != null) {
                autoEmojiApi.forceClose();
            }
            setState(new ALambdaS918S0100000_34(this, 219));
        }
    }

    private final void observeChatList() {
        getChatListApi().getQueryMessageLiveData().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K00(new ALambdaS918S0100000_34(this, 214)));
        getChatListApi().registerMessageListener(new InterfaceC1714660uc1() { // from class: X.0uUz
            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onLoadOlderMessage(List list) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onLoading() {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onUpdateMessage(List list) {
            }

            @Override // X.InterfaceC1714660uc1
            public final void onDelMessage(Message message) {
                if (message == null || message.getMsgType() != 5) {
                    return;
                }
                GifRecomReplyLogic gifRecomReplyLogic = this.a;
                gifRecomReplyLogic.updateShowIndex(CollectionsKt___CollectionsKt.toMutableList((Collection) gifRecomReplyLogic.getChatListApi().getMessageList()), "onDelMessage");
            }

            @Override // X.InterfaceC1714660uc1
            public final void onRecallMessage(Message message) {
                if (message == null || message.getMsgType() != 5) {
                    return;
                }
                GifRecomReplyLogic gifRecomReplyLogic = this.a;
                gifRecomReplyLogic.updateShowIndex(CollectionsKt___CollectionsKt.toMutableList((Collection) gifRecomReplyLogic.getChatListApi().getMessageList()), "onRecallMessage");
            }

            @Override // X.InterfaceC1714660uc1
            public final void onSendMessage(Message message) {
                if (message == null) {
                    return;
                }
                GifRecomReplyLogic gifRecomReplyLogic = this.a;
                gifRecomReplyLogic.updateShowIndex(CollectionsKt___CollectionsKt.toMutableList((Collection) gifRecomReplyLogic.getChatListApi().getMessageList()), "onSendMessage");
            }

            @Override // X.InterfaceC1714660uc1
            public final void newMessageArrive(List<Message> list, int i) {
                GifRecomReplyLogic gifRecomReplyLogic = this.a;
                gifRecomReplyLogic.updateShowIndex(CollectionsKt___CollectionsKt.toMutableList((Collection) gifRecomReplyLogic.getChatListApi().getMessageList()), "newMessageArrive");
            }

            @Override // X.InterfaceC1714660uc1
            public final void queryMessage(List<Message> list, String from) {
                Intrinsics.checkNotNullParameter(from, "from");
                if (!this.a.getFirstQueryMessage()) {
                    C1866710yZG.LJFF("update_show_index", MapsKt__MapsKt.mapOf(TuplesKt.to("from", "queryMessage"), TuplesKt.to("chat_type", String.valueOf(this.a.getSessionInfo().getChatType()))));
                    this.a.setFirstQueryMessage(true);
                }
                GifRecomReplyLogic gifRecomReplyLogic = this.a;
                gifRecomReplyLogic.updateShowIndex(CollectionsKt___CollectionsKt.toMutableList((Collection) gifRecomReplyLogic.getChatListApi().getMessageList()), "queryMessage");
            }
        }, false);
    }

    private final void observePanelApi() {
        getPanelApi().addOnPanelChangeListener(new InterfaceC1734660v8H() { // from class: X.0v7g
            @Override // X.InterfaceC1734660v8H
            public final /* synthetic */ void resetToTextPanel() {
            }

            @Override // X.InterfaceC1734660v8H
            public final void onPanelChange(int i, View view) {
                this.a.setCanShow(false);
                this.a.switchVisible(false, false);
            }
        });
        getPanelApi().getSendEmojiEvent().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K00(new ALambdaS918S0100000_34(this, 215)));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        this.lightInteractionMsgReplyHelper = new C1722040unv();
        C1727070uw2.LIZ((Fragment) getInjectionAware().get(Fragment.class, null), "gif_recomm_reply_api", this);
        observeViewModel();
        observeChatList();
        observePanelApi();
        this.ripsCreateTime = getServerTime();
        initState();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GifRecomReplyLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GifRecomReplyLogic.class, "quickAlbumApi", "getQuickAlbumApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/quickalbum/AlbumQuickSendApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GifRecomReplyLogic.class, "autoEmojiApi", "getAutoEmojiApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/emojihorizontal/autoemoji/AutoEmojiApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GifRecomReplyLogic.class, "actionBarApi", "getActionBarApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/actionbar/ActionBarApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(GifRecomReplyLogic.class, "idleTipsApi", "getIdleTipsApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/inputtips/idletips/IdleTipsApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(GifRecomReplyLogic.class, "chatListApi", "getChatListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
        Companion = new C1722910upK();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void closeByScroll() {
        IMLog iMLog = IMLog.LIZ;
        C1734270v7e c1734270v7e = (C1734270v7e) getState();
        if (c1734270v7e != null && c1734270v7e.a) {
            GifRecomReplyViewModel viewModel = getViewModel();
            Message message = this.currentReplyMsg;
            viewModel.getClass();
            if (message != null) {
                GifRecomReplyViewModel.o.getValue().remove(Long.valueOf(message.getMsgId()));
            }
            this.scrollCloseMsg = this.currentReplyMsg;
            this.currentReplyMsg = null;
            setState(AFLambdaS392S0000000_34.get$arr$(57));
            ThreadUtils.LIZJ(100L, new Runnable() { // from class: X.0v7f
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.switchVisible(false, true);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        this.firstQueryMessage = false;
        this.firstQueryMessageLiveData = false;
        GifRecomReplyViewModel viewModel = getViewModel();
        FragmentActivity ctx = this.fragmentActivity;
        viewModel.getClass();
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ((CompositeDisposable) viewModel.l.getValue()).clear();
        C1AZ8<GifReplyBean> c1az8Bl1 = viewModel.bl1();
        c1az8Bl1.getClass();
        c1az8Bl1.LIZIZ.removeObservers(ctx);
        C1AZ8<GifReplyBean> c1az8Al1 = viewModel.al1();
        c1az8Al1.getClass();
        c1az8Al1.LIZIZ.removeObservers(ctx);
        C1AZ8 c1az8 = (C1AZ8) viewModel.c.getValue();
        c1az8.getClass();
        c1az8.LIZIZ.removeObservers(ctx);
    }

    private final void observeViewModel() {
        GifRecomReplyViewModel viewModel = getViewModel();
        SessionInfo sessionInfo = this.sessionInfo;
        viewModel.getClass();
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        viewModel.g = sessionInfo;
        GifRecomReplyViewModel viewModel2 = getViewModel();
        LifecycleOwner lifecycleOwner = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
        ALambdaS971S0100000_34 aLambdaS971S0100000_34 = new ALambdaS971S0100000_34(this, 18);
        viewModel2.cl1(lifecycleOwner, C0M19.LIZ(AFLambdaS310S0000000_13.get$arr$(329), new ALambdaS918S0100000_34(this, 216), aLambdaS971S0100000_34), C0M19.LIZ(AFLambdaS310S0000000_13.get$arr$(329), AFLambdaS367S0000000_13.get$arr$(161), AFLambdaS447S0000000_34.get$arr$(0)), null);
        ((LiveData) getViewModel().i.getValue()).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K00(new ALambdaS918S0100000_34(this, 217)));
    }

    public final void setCanShow(boolean z) {
        this.canShow = z;
    }

    public final void setCurrentReplyMsg(Message message) {
        this.currentReplyMsg = message;
    }

    public final void setFirstQueryMessage(boolean z) {
        this.firstQueryMessage = z;
    }

    public final void setFirstQueryMessageLiveData(boolean z) {
        this.firstQueryMessageLiveData = z;
    }

    public final void setScrollCloseMsg(Message message) {
        this.scrollCloseMsg = message;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyApi
    public void closePanel(boolean z) {
        this.canShow = false;
        switchVisible(false, z);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onHidden(boolean z) {
        super.onHidden(z);
        if (z) {
            closePanel(false);
        }
    }

    public final void setPanelShow(boolean z) {
        getPanelShowLiveData().setValue(Boolean.valueOf(z));
        this.panelShow = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GifRecomReplyLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.viewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 246));
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.quickAlbumApi$delegate = getInjectionAware().LJI(this, AlbumQuickSendApi.class, null);
        this.autoEmojiApi$delegate = getInjectionAware().LJI(this, AutoEmojiApi.class, null);
        this.actionBarApi$delegate = getInjectionAware().LJI(this, ActionBarApi.class, null);
        this.idleTipsApi$delegate = getInjectionAware().LJIIIZ(this, IdleTipsApi.class, null);
        this.fragmentActivity = (FragmentActivity) getInjectionAware().get(FragmentActivity.class, null);
        this.chatListApi$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.scrollPositionEvent = new MutableLiveData<>();
        this.dataChangeEvent = new MutableLiveData<>();
        this.showBtnMsgIndexLivedata = new MutableLiveData<>();
        this.panelShowLiveData = new MutableLiveData<>();
        this.withAnim = true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyApi
    public void logDirectLightInteractionBtnEvent(String actionType, Message message) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        if (this.lightInteractionMsgReplyHelper == null) {
            this.lightInteractionMsgReplyHelper = new C1722040unv();
        }
        C1722040unv c1722040unv = this.lightInteractionMsgReplyHelper;
        if (c1722040unv != null) {
            c1722040unv.LIZ(message, actionType);
        }
    }

    public final void switchVisible(boolean z, boolean z2) {
        if (z) {
            if (this.currentReplyMsg == null) {
                IMLog.LIZJ("switchVisible but  currentReplyMsg is null");
                return;
            }
            this.canShow = true;
        }
        this.withAnim = z2;
        requestCheckPriority();
    }

    public final void updateShowIndex(List<Message> list, String str) {
        if (list == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateShowIndex() called with: list = ");
        sb.append(list.size());
        sb.append(", source=");
        sb.append(str);
        IMLog.LIZIZ("GifRecomReplyLogic", StringBuilderCache.release(sb));
        for (Message message : list) {
            if (message.getMsgType() == 5 || message.getMsgType() == 51) {
                if (!LightCameraInteractiveHelper.LJIIIIZZ(message) && !message.isRecalled() && !message.isDeleted() && !CommonExtKt.LJJJLL(message) && !C1731290v2q.LJIIL(message) && !C1708870uSg.LIZJ(message, this.sessionInfo)) {
                    if (message.isSelf()) {
                        if (getShowBtnMsgIndexLivedata().getValue() != null) {
                            getShowBtnMsgIndexLivedata().setValue(null);
                            return;
                        }
                        return;
                    } else {
                        long index = message.getIndex();
                        getShowBtnMsgIndexLivedata().setValue(Long.valueOf(index));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("updatelivedata,index=");
                        sb2.append(index);
                        IMLog.LIZIZ("GifRecomReplyLogic", StringBuilderCache.release(sb2));
                        return;
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyApi
    public void clickReply(Message msg, View view) {
        EmojiContent emojiContent;
        String singleChatFromUserId;
        String singleChatFromUserId2;
        String cloneXEmojiId;
        String str;
        String uri;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(view, "view");
        long index = msg.getIndex();
        Long value = getShowBtnMsgIndexLivedata().getValue();
        if (value != null && index == value.longValue()) {
            String str2 = null;
            String str3 = "chat";
            if (C1722030unu.LIZ(msg)) {
                if (this.lightInteractionMsgReplyHelper == null) {
                    this.lightInteractionMsgReplyHelper = new C1722040unv();
                }
                C1722040unv c1722040unv = this.lightInteractionMsgReplyHelper;
                if (c1722040unv != null) {
                    LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
                    Boolean bool = Boolean.TRUE;
                    lightInteractionService.getClass();
                    String strLJIIJJI = LightInteractionService.LJIIJJI(bool, null, msg);
                    if (strLJIIJJI != null && strLJIIJJI.length() != 0) {
                        C1735060v8v c1735060v8v = new C1735060v8v();
                        c1735060v8v.LJ(msg.getConversationId());
                        c1735060v8v.LJIILIIL(String.valueOf(msg.getSender()));
                        c1735060v8v.LIZJ(strLJIIJJI);
                        C1734970v8m c1734970v8m = new C1734970v8m((String) null, (String) null, 7);
                        c1734970v8m.LIZ = "lite_interaction_quick_reply";
                        c1734970v8m.LJI = true;
                        c1734970v8m.LJ = "chat";
                        c1735060v8v.LJI(c1734970v8m);
                        c1735060v8v.LJII(new C1382170lxk(false, 2));
                        C1735050v8u c1735050v8uLIZ = c1735060v8v.LIZ();
                        C1744080vNT.LJI(view, c1735050v8uLIZ, LinkScene.LIGHT_INTERACT);
                        lightInteractionService.getClass();
                        LightInteractionService.LJIILLIIL(c1735050v8uLIZ);
                    }
                    c1722040unv.LIZ(msg, "click");
                    UpdateMessageParam.LJIIIIZZ.getClass();
                    UpdateMessageParam.Builder builder = new UpdateMessageParam.Builder();
                    builder.LIZIZ = true;
                    builder.LIZJ = true;
                    builder.LIZLLL = true;
                    C1736770vBg.LJJIFFI(msg, builder.LIZ());
                    return;
                }
                return;
            }
            int i = DanmuEmojiUtil.LIZ;
            if (DanmuEmojiUtil.LIZJ(msg, this.sessionInfo.getConversationId())) {
                IMLog.i("Mango_Danmu", "onDanmuEntranceClick clickReply");
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.fragmentActivity, "//im/edit_danmaku_emoji");
                smartRouteBuildRoute.withParam("conversation_id", this.sessionInfo.getConversationId());
                if (this.sessionInfo.getFromHalfScreen()) {
                    str3 = "chat_half";
                }
                smartRouteBuildRoute.withParam("enter_from", str3);
                smartRouteBuildRoute.withParam("enter_method", "click_quick_reply_bullet_comment");
                smartRouteBuildRoute.open();
                return;
            }
            if (getViewModel().isLoading()) {
                IMLog iMLog = IMLog.LIZ;
            }
            Message message = this.currentReplyMsg;
            if (message != null && message.getMsgId() == msg.getMsgId() && this.panelShow) {
                IMLog iMLog2 = IMLog.LIZ;
                return;
            }
            AlbumQuickSendApi quickAlbumApi = getQuickAlbumApi();
            if (quickAlbumApi != null) {
                quickAlbumApi.forceClose();
            }
            AutoEmojiApi autoEmojiApi = getAutoEmojiApi();
            if (autoEmojiApi != null) {
                autoEmojiApi.forceClose();
            }
            ActionBarApi actionBarApi = getActionBarApi();
            if (actionBarApi != null) {
                actionBarApi.forceClose();
            }
            this.currentReplyMsg = msg;
            GifRecomReplyViewModel viewModel = getViewModel();
            viewModel.getClass();
            BaseContent baseContentLIZ = C576640Mcl.LIZ(msg);
            if ((baseContentLIZ instanceof EmojiContent) && (emojiContent = (EmojiContent) baseContentLIZ) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestRecomData() called with: msg = ");
                sb.append(msg);
                sb.append(", enterType = ");
                sb.append(0);
                IMLog.i("GifRecomReplyViewModel", StringBuilderCache.release(sb));
                ((List) viewModel.j.getValue()).clear();
                ((List) viewModel.k.getValue()).clear();
                viewModel.e = msg;
                List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                SessionInfo sessionInfo = viewModel.g;
                if (sessionInfo != null) {
                    singleChatFromUserId = sessionInfo.getSingleChatFromUserId();
                } else {
                    singleChatFromUserId = null;
                }
                EventBusWrapper.post(new C1713250uZk(listEmptyList, null, singleChatFromUserId, true));
                List listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                SessionInfo sessionInfo2 = viewModel.g;
                if (sessionInfo2 != null) {
                    singleChatFromUserId2 = sessionInfo2.getSingleChatFromUserId();
                } else {
                    singleChatFromUserId2 = null;
                }
                EventBusWrapper.post(new C1713300uZp(null, singleChatFromUserId2, listEmptyList2, CollectionsKt__CollectionsKt.emptyList()));
                long jLIZLLL = C568800MCl.LIZLLL();
                Long l = GifRecomReplyViewModel.n;
                if (l != null && l.longValue() != jLIZLLL) {
                    IMLog.LIZIZ("GifRecomReplyViewModel", "clearAllCache");
                    GifRecomReplyViewModel.o.getValue().evictAll();
                    GifRecomReplyViewModel.n = Long.valueOf(jLIZLLL);
                } else {
                    GifRecomReplyViewModel.n = Long.valueOf(jLIZLLL);
                    C1734260v7d c1734260v7d = GifRecomReplyViewModel.o.getValue().get(Long.valueOf(msg.getMsgId()));
                    if (c1734260v7d != null) {
                        viewModel.f10458m = c1734260v7d.LIZJ;
                        viewModel.f = c1734260v7d.LIZ;
                        viewModel.kl1().LIZJ();
                        C1734300v7h c1734300v7hKl1 = viewModel.kl1();
                        int size = c1734260v7d.LIZIZ.size();
                        c1734300v7hKl1.getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        c1734300v7hKl1.LIZ = jCurrentTimeMillis;
                        c1734300v7hKl1.LJIIIIZZ = 0;
                        c1734300v7hKl1.LJI = size;
                        c1734300v7hKl1.LJII = size;
                        c1734300v7hKl1.LIZIZ = jCurrentTimeMillis;
                        c1734300v7hKl1.LJ = true;
                        viewModel.jl1(c1734260v7d.LIZIZ, false);
                        return;
                    }
                }
                ArrayList arrayList = new ArrayList();
                int i2 = 1;
                do {
                    GifReplyBean gifReplyBean = new GifReplyBean();
                    gifReplyBean.setLoadingData(true);
                    arrayList.add(gifReplyBean);
                    i2++;
                } while (i2 < 6);
                viewModel.jl1(arrayList, false);
                int i3 = emojiContent.stickerType;
                if (i3 != 15 && i3 != 16) {
                    if (emojiContent.getImageId() != 0) {
                        cloneXEmojiId = String.valueOf(emojiContent.getImageId());
                    } else {
                        cloneXEmojiId = emojiContent.getEmojiId();
                    }
                } else {
                    CloneXEmojiContent cloneXEmojiContent = (CloneXEmojiContent) CommonExtKt.LJJJZ(msg, CloneXEmojiContent.class, false);
                    if (cloneXEmojiContent != null) {
                        cloneXEmojiId = cloneXEmojiContent.getCloneXEmojiId();
                    } else {
                        cloneXEmojiId = null;
                    }
                }
                viewModel.f = cloneXEmojiId;
                viewModel.kl1().LIZJ();
                EmojiServiceProxy.get().LIZLLL();
                boolean zLIZJ = C1740330vHQ.LIZ.LIZJ();
                if (C20456814uR.LIZIZ(msg)) {
                    str = "im_group";
                } else {
                    str = "im";
                }
                int gender = C0FQE.LIZIZ().getGender();
                C1734300v7h c1734300v7hKl12 = viewModel.kl1();
                c1734300v7hKl12.getClass();
                c1734300v7hKl12.LIZ = System.currentTimeMillis();
                c1734300v7hKl12.LJIIIIZZ = 0;
                long sender = msg.getSender();
                UrlModel url = emojiContent.getUrl();
                if (url != null) {
                    uri = url.getUri();
                } else {
                    uri = null;
                }
                int i4 = emojiContent.stickerType;
                String displayName = emojiContent.getDisplayName();
                UrlModel url2 = emojiContent.getUrl();
                if (url2 != null && (urlList = url2.getUrlList()) != null) {
                    str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
                }
                Boolean boolValueOf = Boolean.valueOf(zLIZJ);
                ChatRoomApi chatRoomApi = ChatRoomApiUtil.LIZ;
                ((CompositeDisposable) viewModel.l.getValue()).add(ChatRoomApiUtil.LIZ.getGifRecomReplyResponse(sender, uri, i4, 50, displayName, str, str2, boolValueOf.booleanValue() ? 1 : 0, gender, C0FQE.LIZIZ().recommendAgeStage).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS58S0210000_34(viewModel, msg, zLIZJ, 1), 32), new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(viewModel, 224), 32)));
                return;
            }
            IMLog.LIZJ("requestRecomData  haven't emojiContent");
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("clickReply error, index error, msg.index=");
        sb2.append(msg.getIndex());
        sb2.append(", showBtnMsgIndexLivedata.index=");
        sb2.append(getShowBtnMsgIndexLivedata().getValue());
        IMLog.LIZJ(StringBuilderCache.release(sb2));
    }
}
