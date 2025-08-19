package com.ss.android.ugc.aweme.im.format.chatroom;

import X.AbstractC1279750jIY;
import X.C0K1G;
import X.C0UWX;
import X.C1279760jIZ;
import X.C1279770jIa;
import X.C1279780jIb;
import X.C1707680uQl;
import X.C1707880uR5;
import X.C1708080uRP;
import X.C1709410uTY;
import X.C1709420uTZ;
import X.C1709430uTa;
import X.C1709620uTt;
import X.C1716330uei;
import X.C1716390ueo;
import X.C1719050uj6;
import X.C1719070uj8;
import X.C1719280ujT;
import X.C1720360ulD;
import X.C1720520ulT;
import X.C1721340umn;
import X.C1722330uoO;
import X.C1722370uoS;
import X.C1723450uqC;
import X.C1727070uw2;
import X.C1727080uw3;
import X.C1727870uxK;
import X.C1740710vI2;
import X.C1744220vNh;
import X.C1746930vS4;
import X.C1838840xqJ;
import X.C549810Laa;
import X.C553500LgX;
import X.C557600Ln9;
import X.C558270LoE;
import X.C558280LoF;
import X.C575160MaN;
import X.C970100bF7;
import X.InterfaceC1714660uc1;
import X.InterfaceC1728110uxi;
import X.ViewTreeObserverOnGlobalLayoutListenerC1216860hf7;
import Y.AObjectS151S0100000_13;
import Y.AObjectS157S0100000_19;
import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.info.ImageOriginListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.imagepipeline.common.Priority;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.ABFormatComponentReduceExp;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceSettings;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.logic.AudioTouchLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioTouchUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.ban.BanUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.InteractiveLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.localmsg.GroupLocalMessageUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.DisableInputActionLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.DisableInputActionUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.KeyboardHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.unread.UnreadTipsLogicNew;
import com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.unread.UnreadTipsUINew;
import com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.MultiChooseFuncLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipsUILazy;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.PopTipComponent;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatWallpaperServiceLogic;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModelKt$field$$inlined$map$1;
import com.ss.android.ugc.aweme.im.business.selectmsgpage.SelectChatMsgActivity;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.ChatWallpaperHelper;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatChatRoomRootUI;
import com.ss.android.ugc.aweme.im.format.chatroom.formatengine.FormatEngineServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.event.InterruptSource;
import com.ss.android.ugc.aweme.im.format.rips.audio.FormatAudioLogic;
import com.ss.android.ugc.aweme.im.format.rips.audio.FormatAudioUI;
import com.ss.android.ugc.aweme.im.format.rips.input.FormatInputLogic;
import com.ss.android.ugc.aweme.im.format.rips.input.FormatInputUI;
import com.ss.android.ugc.aweme.im.format.rips.interactive.FormatInteractiveUI;
import com.ss.android.ugc.aweme.im.format.rips.multichoose.FormatMultiChooseUI;
import com.ss.android.ugc.aweme.im.format.rips.publish.FormatBottomMsgPublishLogic;
import com.ss.android.ugc.aweme.im.format.rips.publish.FormatBottomMsgPublishUI;
import com.ss.android.ugc.aweme.im.format.utils.ConstValue$LeaveReason;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMDisableActionExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImChatRoomMultiInstanceSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatRipsOptExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatThemeBubble;
import com.ss.android.ugc.aweme.im.sdk.utils.ImResUtilKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.slardar.IMCrashReporter;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.NothingLogic;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RootUI;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public abstract class FormatChatRoomRootUI extends RootUI<FormatChatRoomRootLogic> implements ChatRoomRootUIApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final MutableLiveData<C558270LoE> chatBgChange;
    public View chatBgFullScreenTopMantle;
    public View chatRoomFragRootLayout;
    public final ReadOnlyProperty chatRoomStateLogic$delegate;
    public final Conversation conversation;
    public final Lazy crashReporter$delegate;
    public final ReadOnlyProperty formatEngineServiceLogic$delegate;
    public final ReadOnlyProperty formatPlayServiceLogic$delegate;
    public final Lazy iMVHBackgroundManager$delegate;
    public final ReadOnlyProperty inputApi$delegate;
    public final KeyboardHelper keyboardHelper;
    public final ReadOnlyProperty listApi$delegate;
    public final ReadOnlyProperty listUiApi$delegate;
    public ChatWallpaperHelper mChatWallpaperHelper;
    public final InputPanelParams mInputPanelParams;
    public View navigationView;
    public final ReadOnlyProperty panelApi$delegate;
    public final SessionInfo sessionInfo;
    public boolean skipFirstWallPageLoader;
    public View statusView;
    public View titleDivider;
    public View wallpaperBlackMantleView;
    public final ReadOnlyProperty wrapperServiceLogic$delegate;

    public abstract void bindLoadingView();

    public abstract void bindMessageList();

    public abstract void bindTitle();

    public void bindTopTips() {
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1801;
    }

    @Override // com.ss.android.ugc.aweme.rips.RootUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final void bindBulletDebugUI() {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi
    public MutableLiveData<C558270LoE> getChatBgChange() {
        return this.chatBgChange;
    }

    public final Conversation getConversation() {
        return this.conversation;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi
    public boolean onBackPressed() {
        exitRoom();
        return super.onBackPressed();
    }

    private final ChatRoomStateServiceLogic getChatRoomStateLogic() {
        return (ChatRoomStateServiceLogic) this.chatRoomStateLogic$delegate.getValue(this, $$delegatedProperties[4]);
    }

    private final IMCrashReporter getCrashReporter() {
        return (IMCrashReporter) this.crashReporter$delegate.getValue();
    }

    private final FormatEngineServiceLogic getFormatEngineServiceLogic() {
        return (FormatEngineServiceLogic) this.formatEngineServiceLogic$delegate.getValue(this, $$delegatedProperties[6]);
    }

    private final FormatPlayServiceLogic getFormatPlayServiceLogic() {
        return (FormatPlayServiceLogic) this.formatPlayServiceLogic$delegate.getValue(this, $$delegatedProperties[7]);
    }

    private final C1722370uoS getIMVHBackgroundManager() {
        return (C1722370uoS) this.iMVHBackgroundManager$delegate.getValue();
    }

    private final InputApi getInputApi() {
        return (InputApi) this.inputApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final ListApi getListUiApi() {
        return (ListApi) this.listUiApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final ChatWallpaperServiceLogic getWrapperServiceLogic() {
        return (ChatWallpaperServiceLogic) this.wrapperServiceLogic$delegate.getValue(this, $$delegatedProperties[5]);
    }

    private final void initSleepRemindHelper() {
        ListLogicApi listApi = getListApi();
        if (listApi != null) {
            listApi.registerMessageListener(new InterfaceC1714660uc1() { // from class: X.0MRN
                @Override // X.InterfaceC1714660uc1
                public final /* synthetic */ void onDelMessage(Message message) {
                }

                @Override // X.InterfaceC1714660uc1
                public final /* synthetic */ void onLoadOlderMessage(List list) {
                }

                @Override // X.InterfaceC1714660uc1
                public final /* synthetic */ void onLoading() {
                }

                @Override // X.InterfaceC1714660uc1
                public final /* synthetic */ void onRecallMessage(Message message) {
                }

                @Override // X.InterfaceC1714660uc1
                public final /* synthetic */ void onSendMessage(Message message) {
                }

                @Override // X.InterfaceC1714660uc1
                public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
                }

                @Override // X.InterfaceC1714660uc1
                public final /* synthetic */ void onUpdateMessage(List list) {
                }

                @Override // X.InterfaceC1714660uc1
                public final void newMessageArrive(List<Message> list, int i) {
                    if (list != null) {
                        C0MRL.LIZ(list);
                    }
                }

                @Override // X.InterfaceC1714660uc1
                public final void queryMessage(List<Message> list, String str) {
                    if (list != null) {
                        C0MRL.LIZ(list);
                    }
                }
            }, false);
        }
    }

    public final ListLogicApi getListApi() {
        return (ListLogicApi) this.listApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onBootFinished() {
        super.onBootFinished();
        logEnterChatSuccess();
        if (ImEnterChatRipsOptExp.LIZ()) {
            initKeyboardHelper();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public FormatChatRoomRootLogic provideLogic() {
        return new FormatChatRoomRootLogic(getInjectionAware());
    }

    private final void bindBan() {
        BanUI banUI = new BanUI(getRipsContext());
        linkToParent(banUI);
        getRipsContext().bindInternal(banUI, R.id.ss__res_0x7f0a7bfe, BanUI.class, NothingLogic.class, C1708080uRP.class);
    }

    private final boolean canShowUnreadTips() {
        Conversation conversation = this.conversation;
        if (conversation == null || conversation.getUnreadCount() <= 0) {
            return false;
        }
        return !this.conversation.isMute();
    }

    private final void exitRoom() {
        FormatEngineServiceLogic formatEngineServiceLogic = getFormatEngineServiceLogic();
        if (formatEngineServiceLogic != null) {
            formatEngineServiceLogic.LJIJ(ConstValue$LeaveReason.CLOSE_BY_USER);
        }
        EventBusWrapper.post(new C1707680uQl(InterruptSource.Exit));
    }

    public final void bindInput() {
        FormatInputUI formatInputUI = new FormatInputUI(getRipsContext());
        linkToParent(formatInputUI);
        getRipsContext().bindInternal(formatInputUI, R.id.jc__res_0x7f0a404f, FormatInputUI.class, FormatInputLogic.class, C0UWX.class);
    }

    public C1719280ujT buildRootComponentWrapper() {
        C1719280ujT c1719280ujT = new C1719280ujT(getInjectionAware());
        c1719280ujT.LJIIL(new PopTipComponent(this.sessionInfo));
        return c1719280ujT;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onPause() {
        super.onPause();
        this.keyboardHelper.LJ = true;
        C1744220vNh.LIZIZ(this.sessionInfo.getChatRoomId(), this.sessionInfo.getConversationId());
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onResume() {
        super.onResume();
        this.keyboardHelper.LIZLLL();
        C1744220vNh.LIZJ(this.sessionInfo.getChatRoomId(), this.sessionInfo.getConversationId());
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onStop() {
        super.onStop();
        ViewTreeObserverOnGlobalLayoutListenerC1216860hf7 viewTreeObserverOnGlobalLayoutListenerC1216860hf7 = this.keyboardHelper.LIZLLL;
        if (viewTreeObserverOnGlobalLayoutListenerC1216860hf7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC1216860hf7.getContentView().getViewTreeObserver(), viewTreeObserverOnGlobalLayoutListenerC1216860hf7);
        }
    }

    private final void bindMsgElevatorTipsUI() {
        if (canShowUnreadTips()) {
            UnreadTipsUINew unreadTipsUINew = new UnreadTipsUINew(getRipsContext());
            linkToParent(unreadTipsUINew);
            getRipsContext().bindInternal(unreadTipsUINew, R.id._3un_res_0x7f0ac19f, UnreadTipsUINew.class, UnreadTipsLogicNew.class, C1720360ulD.class);
        }
    }

    private final void initView() {
        this.statusView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.uje);
        this.navigationView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.rz1);
        this.titleDivider = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.dg0);
        this.wallpaperBlackMantleView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id._4m0_res_0x7f0ac6b3);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi
    public void resetTitleDividerColor() {
        if (getViewInstalled()) {
            if (!this.sessionInfo.getFromHalfScreen()) {
                if (C1722330uoO.LIZ(Boolean.FALSE, this.sessionInfo.getConversationId())) {
                    return;
                }
            }
            View view = this.titleDivider;
            if (view != null) {
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060f1a));
            }
        }
    }

    private final void initKeyboardHelper() {
        Window window;
        RipsChatRoomFragment ripsChatRoomFragment;
        Object obj = getInjectionAware().get(Fragment.class, null);
        if (!(obj instanceof RipsChatRoomFragment) || (ripsChatRoomFragment = (RipsChatRoomFragment) obj) == null || (window = ripsChatRoomFragment.getWindow()) == null) {
            window = ((Activity) getInjectionAware().get(FragmentActivity.class, null)).getWindow();
        }
        PanelApi panelApi = getPanelApi();
        if (panelApi != null) {
            KeyboardHelper keyboardHelper = this.keyboardHelper;
            Context context = ZoomUtils.LJIIIIZZ((Context) getInjectionAware().get(Context.class, null));
            Intrinsics.checkNotNull(context);
            keyboardHelper.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            keyboardHelper.LIZIZ = context;
            keyboardHelper.LJFF = panelApi;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.dgh);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            keyboardHelper.LIZ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, window);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void logEnterChatSuccess() {
        /*
            r5 = this;
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.ABIMIMExperienceOptTrack.LIZ()
            r4 = 0
            if (r0 == 0) goto L48
            com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi r0 = r5.getListUiApi()
            r3 = 0
            if (r0 == 0) goto L75
            int r0 = r0.findFirstVisibleItemPosition()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            int r0 = r2.intValue()
            if (r0 < 0) goto L75
        L1c:
            com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi r0 = r5.getListUiApi()
            if (r0 == 0) goto L31
            int r0 = r0.findLastVisibleItemPosition()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            if (r0 < 0) goto L31
            r4 = r1
        L31:
            if (r2 == 0) goto L44
            if (r4 == 0) goto L44
            int r1 = r2.intValue()
            int r0 = r4.intValue()
            int r1 = r1 - r0
            int r0 = java.lang.Math.abs(r1)
            int r3 = r0 + 1
        L44:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
        L48:
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r3 = r5.sessionInfo
            com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi r0 = r5.getInputApi()
            if (r0 == 0) goto L73
            androidx.lifecycle.LiveData r0 = r0.getInputStatus()
            if (r0 == 0) goto L73
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L73
            int r2 = r0.intValue()
        L62:
            android.view.View r0 = r5.getMyView()
            android.content.Context r1 = r0.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            X.C1722820upB.LIZ(r3, r2, r1, r4)
            return
        L73:
            r2 = -1
            goto L62
        L75:
            r2 = r4
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.format.chatroom.FormatChatRoomRootUI.logEnterChatSuccess():void");
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        RipsDslKt.scopedData(this, new ALambdaS918S0100000_34(this, 703));
        attach(new ALambdaS865S0100000_34(this, 732));
        IMCrashReporter crashReporter = getCrashReporter();
        AbstractC1279750jIY[] abstractC1279750jIYArr = new AbstractC1279750jIY[3];
        abstractC1279750jIYArr[0] = new C1279780jIb(this.sessionInfo.getConversationId());
        String enterFromForMob = this.sessionInfo.getEnterFromForMob();
        if (enterFromForMob == null) {
            enterFromForMob = "";
        }
        abstractC1279750jIYArr[1] = new C1279770jIa(enterFromForMob);
        abstractC1279750jIYArr[2] = new C1279760jIZ(this.sessionInfo.isSingleChat());
        crashReporter.LIZ(abstractC1279750jIYArr);
        if (!ABFormatComponentReduceExp.LIZIZ()) {
            C549810Laa.LIZ((Fragment) getInjectionAware().get(Fragment.class, null));
        }
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        RemoteImageView remoteImageView;
        super.onDestroy();
        ViewTreeObserverOnGlobalLayoutListenerC1216860hf7 viewTreeObserverOnGlobalLayoutListenerC1216860hf7 = this.keyboardHelper.LIZLLL;
        if (viewTreeObserverOnGlobalLayoutListenerC1216860hf7 != null) {
            viewTreeObserverOnGlobalLayoutListenerC1216860hf7.LIZJ();
        }
        C1744220vNh.LIZ(this.sessionInfo.getChatRoomId(), this.sessionInfo.getConversationId());
        getCrashReporter().removeAll();
        if (!ABFormatComponentReduceExp.LIZIZ()) {
            ChatWallpaperHelper chatWallpaperHelper = this.mChatWallpaperHelper;
            if (chatWallpaperHelper != null && (remoteImageView = chatWallpaperHelper.LIZLLL) != null) {
                remoteImageView.setActualImageResource(0);
            }
            C557600Ln9.LJIIIIZZ = false;
            C557600Ln9.LIZJ = 0L;
        }
        EventBusWrapper.unregister(this);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatChatRoomRootUI.class, "listApi", "getListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatChatRoomRootUI.class, "listUiApi", "getListUiApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatChatRoomRootUI.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(FormatChatRoomRootUI.class, "inputApi", "getInputApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/old/InputApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(FormatChatRoomRootUI.class, "chatRoomStateLogic", "getChatRoomStateLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(FormatChatRoomRootUI.class, "wrapperServiceLogic", "getWrapperServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatWallpaperServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(FormatChatRoomRootUI.class, "formatEngineServiceLogic", "getFormatEngineServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/formatengine/FormatEngineServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(FormatChatRoomRootUI.class, "formatPlayServiceLogic", "getFormatPlayServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatPlayServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl8);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    public void bindNormalUI() {
        if (PlatformAbility.LIZIZ.getAccount().LJI()) {
            bindTitle();
            bindMessageList();
            bindBan();
            return;
        }
        bindLoadingView();
        bindTitle();
        bindInput();
        InterfaceC1728110uxi ripsContext = getRipsContext();
        FormatMultiChooseUI formatMultiChooseUI = new FormatMultiChooseUI(ripsContext, new C1709430uTa(ripsContext, null, null, AFLambdaS392S0000000_34.get$arr$(213), 30));
        linkToParent(formatMultiChooseUI);
        getRipsContext().bindInternal(formatMultiChooseUI, R.id.rnr, FormatMultiChooseUI.class, MultiChooseFuncLogic.class, C1709420uTZ.class);
        InterfaceC1728110uxi ripsContext2 = getRipsContext();
        FormatBottomMsgPublishUI formatBottomMsgPublishUI = new FormatBottomMsgPublishUI(ripsContext2, new C1709620uTt(ripsContext2));
        linkToParent(formatBottomMsgPublishUI);
        getRipsContext().bindInternal(formatBottomMsgPublishUI, R.id.rmj, FormatBottomMsgPublishUI.class, FormatBottomMsgPublishLogic.class, C1709410uTY.class);
        bindMsgElevatorTipsUI();
        InputPanelUI inputPanelUI = new InputPanelUI(getRipsContext());
        linkToParent(inputPanelUI);
        getRipsContext().bindInternal(inputPanelUI, R.id.o2i, InputPanelUI.class, InputPanelLogic.class, C1719050uj6.class);
        NewMsgTipsUILazy newMsgTipsUILazy = new NewMsgTipsUILazy(getRipsContext(), new C1716330uei(getRipsContext(), null));
        linkToParent(newMsgTipsUILazy);
        getRipsContext().bindInternal(newMsgTipsUILazy, R.id.r5t, NewMsgTipsUILazy.class, NewMsgTipLogic.class, C1716390ueo.class);
        FormatInteractiveUI formatInteractiveUI = new FormatInteractiveUI(getRipsContext(), null);
        linkToParent(formatInteractiveUI);
        getRipsContext().bindInternal(formatInteractiveUI, R.id.k_q_res_0x7f0a4c4f, FormatInteractiveUI.class, InteractiveLogic.class, C1708080uRP.class);
        FormatAudioUI formatAudioUI = new FormatAudioUI(getRipsContext());
        linkToParent(formatAudioUI);
        getRipsContext().bindInternal(formatAudioUI, R.id.a79, FormatAudioUI.class, FormatAudioLogic.class, C1746930vS4.class);
        if (!ABFormatComponentReduceExp.LIZ()) {
            GroupLocalMessageUI groupLocalMessageUILIZ = C1838840xqJ.LIZIZ.LJ().LIZ(getRipsContext());
            linkToParent(groupLocalMessageUILIZ);
            getRipsContext().bindInternal(groupLocalMessageUILIZ, R.id.dey, NestedRipsUI.class, NestedRipsLogic.class, State.class);
        }
        bindTopTips();
        bindMessageList();
        AudioTouchUI audioTouchUI = new AudioTouchUI(getRipsContext());
        linkToParent(audioTouchUI);
        getRipsContext().bindInternal(audioTouchUI, R.id._03f_res_0x7f0ab01b, AudioTouchUI.class, AudioTouchLogic.class, C1708080uRP.class);
        bindBulletDebugUI();
        if (!ABIMDisableActionExp.LIZ() || !ImBanInfoManager.LIZIZ()) {
            return;
        }
        DisableInputActionUI disableInputActionUI = new DisableInputActionUI(getRipsContext());
        linkToParent(disableInputActionUI);
        getRipsContext().bindInternal(disableInputActionUI, R.id.osp, DisableInputActionUI.class, DisableInputActionLogic.class, C970100bF7.class);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi
    public void setBottomNavigationBarColor(int i) {
        View view = this.navigationView;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi
    public void setTopDividerVisible(int i) {
        View view = this.titleDivider;
        if (view != null) {
            view.setVisibility(i);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1719070uj8 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        exitRoom();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onHidden(boolean z) {
        super.onHidden(z);
        if (!z) {
            logEnterChatSuccess();
        }
    }

    private final void setupBlackMantleView(boolean z) {
        if (z && PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            View view = this.wallpaperBlackMantleView;
            if (view != null) {
                C1707880uR5.LJFF(view);
                return;
            }
            return;
        }
        View view2 = this.wallpaperBlackMantleView;
        if (view2 == null) {
            return;
        }
        C1707880uR5.LIZLLL(view2);
    }

    private final void tryInitViewBgByChatFullWallpaper(View view) {
        changeViewBgByChatFullWallpaperOrLoadByFragment(view, C1722330uoO.LIZ(Boolean.valueOf(this.sessionInfo.getFromHalfScreen()), this.sessionInfo.getConversationId()), this.sessionInfo.getLoadingByFragmentInFullScreen());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi
    public Animator getTitleDividerColorAnimator(boolean z) {
        if (getViewInstalled() && C575160MaN.LIZ(this.sessionInfo.getConversationId()) && this.sessionInfo.isGroupChat() && this.titleDivider != null) {
            if (!this.sessionInfo.getFromHalfScreen()) {
                if (C1722330uoO.LIZ(Boolean.FALSE, this.sessionInfo.getConversationId())) {
                    return null;
                }
            }
            return C1721340umn.LIZJ(this.titleDivider, z);
        }
        return null;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.format.chatroom.FormatChatRoomRootUI$initObserver$4", f = "FormatChatRoomRootUI.kt", i = {}, l = {445}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.format.chatroom.FormatChatRoomRootUI$initObserver$4, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ RemoteImageView $bgContainer;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(RemoteImageView remoteImageView, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$bgContainer = remoteImageView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FormatChatRoomRootUI.this.new AnonymousClass4(this.$bgContainer, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                IMLog2.LIZ(IMModuleTag.CHAT_THEME, "launchWhenCreated", null);
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                Object objYk1 = ((C1727080uw3) ViewModelProviders.of((Fragment) FormatChatRoomRootUI.this.getInjectionAware().get(Fragment.class, null)).get(C1727080uw3.class)).Yk1(ConvChatThemeViewModel.class);
                if (objYk1 != null) {
                    StateFlow<C553500LgX> stateFlow = ((ConvChatThemeViewModel) objYk1).e;
                    final FormatChatRoomRootUI formatChatRoomRootUI = FormatChatRoomRootUI.this;
                    final RemoteImageView remoteImageView = this.$bgContainer;
                    FlowCollector<? super C553500LgX> flowCollector = new FlowCollector() { // from class: X.0Ln6
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            Object objFirstOrNull;
                            Object objCreateFailure;
                            String str;
                            List<String> urlList;
                            C553500LgX c553500LgX = (C553500LgX) obj2;
                            ChatWallpaperHelper chatWallpaperHelper = formatChatRoomRootUI.mChatWallpaperHelper;
                            if (chatWallpaperHelper == null) {
                                return Unit.INSTANCE;
                            }
                            List<String> urlList2 = c553500LgX.LIZ.getUrlList();
                            if (urlList2 != null) {
                                objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList2);
                            } else {
                                objFirstOrNull = null;
                            }
                            if (objFirstOrNull == null) {
                                IMLog2.LIZ(IMModuleTag.CHAT_THEME, "ui state url list is empty", null);
                                RemoteImageView remoteImageView2 = remoteImageView;
                                Intrinsics.checkNotNull(remoteImageView2);
                                ViewExtensionKt.LIZIZ(remoteImageView2);
                                if (Fresco.hasBeenInitialized()) {
                                    IMLog.LIZJ("Fresco not Initialized");
                                    remoteImageView.setImageURI((Uri) null, (Object) null);
                                }
                                FormatChatRoomRootUI formatChatRoomRootUI2 = formatChatRoomRootUI;
                                formatChatRoomRootUI2.updateBackground(formatChatRoomRootUI2.getSessionInfo().getFromHalfScreen());
                                formatChatRoomRootUI.dispatchThemeChanged(false, false);
                            } else if (Intrinsics.areEqual(c553500LgX, C553500LgX.LIZJ)) {
                                IMLog2.LIZ(IMModuleTag.CHAT_THEME, "ui state is default", null);
                            } else {
                                if (formatChatRoomRootUI.getSessionInfo().getLoadingByFragmentInFullScreen()) {
                                    chatWallpaperHelper.LIZJ.setBackgroundColor(C558280LoF.LIZIZ());
                                }
                                RemoteImageView remoteImageView3 = remoteImageView;
                                Intrinsics.checkNotNull(remoteImageView3);
                                ViewExtensionKt.LJIIIZ(remoteImageView3);
                                SessionInfo sessionInfo = formatChatRoomRootUI.getSessionInfo();
                                if (sessionInfo != null) {
                                    sessionInfo.setChatWallpaperSet(true);
                                }
                                C557600Ln9.LIZ = Boxing.boxLong(System.currentTimeMillis());
                                Ref.ObjectRef<Job> objectRef3 = objectRef2;
                                RemoteImageView remoteImageView4 = remoteImageView;
                                Ref.ObjectRef<Bitmap> objectRef4 = objectRef;
                                FormatChatRoomRootUI formatChatRoomRootUI3 = formatChatRoomRootUI;
                                Ref.BooleanRef booleanRef2 = booleanRef;
                                try {
                                    Job job = objectRef3.element;
                                    if (job != null) {
                                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                                    }
                                    C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView4);
                                    c555440Ljf.LIZ("cause_theme_load");
                                    Priority priority = Priority.HIGH;
                                    Intrinsics.checkNotNullParameter(priority, "priority");
                                    FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                                    frescoLoadParams.LJIIIIZZ = priority;
                                    frescoLoadParams.setConfig(Bitmap.Config.RGB_565);
                                    c555440Ljf.LIZ.LJJIIJZLJL = ScalingUtils.ScaleType.CENTER_CROP;
                                    if (objectRef4.element != null) {
                                        c555440Ljf.LIZ.LJJIIJ = new BitmapDrawable(remoteImageView4.getResources(), objectRef4.element);
                                    }
                                    C557590Ln8 originListener = new ImageOriginListener() { // from class: X.0Ln8
                                        @Override // com.facebook.drawee.backends.pipeline.info.ImageOriginListener
                                        public final void onImageLoaded(String str2, int i2, boolean z) {
                                            C557600Ln9.LIZLLL = i2;
                                        }
                                    };
                                    Intrinsics.checkNotNullParameter(originListener, "originListener");
                                    c555440Ljf.LIZ.LIZIZ = originListener;
                                    c555440Ljf.LIZ.setFrescoDisplayListener(new C557490Lmy(objectRef3, formatChatRoomRootUI3, booleanRef2, objectRef4, c553500LgX, chatWallpaperHelper));
                                    c555440Ljf.LIZ.setUrlModel(c553500LgX.LIZ);
                                    ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                                    objCreateFailure = Unit.INSTANCE;
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.for.ch.FormatChatRoomRootUI$initObserver$4$1", "emit", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                                if (thM1869exceptionOrNullimpl != null) {
                                    C559630LqQ.LJI(thM1869exceptionOrNullimpl, false, false, 14);
                                    IMModuleTag iMModuleTag = IMModuleTag.CHAT_THEME;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("update bg fail ");
                                    sb.append(thM1869exceptionOrNullimpl);
                                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                                }
                                Result.m1865boximpl(objCreateFailure);
                            }
                            IMModuleTag iMModuleTag2 = IMModuleTag.CHAT_THEME;
                            StringBuilder sb2 = new StringBuilder("ui state ");
                            sb2.append(c553500LgX);
                            sb2.append(' ');
                            UrlModel urlModel = c553500LgX.LIZ;
                            if (urlModel != null && (urlList = urlModel.getUrlList()) != null) {
                                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
                            } else {
                                str = null;
                            }
                            sb2.append(str);
                            sb2.append(' ');
                            sb2.append(ThreadMethodProxy.currentThread());
                            IMLog2.LIZ(iMModuleTag2, sb2.toString(), null);
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (stateFlow.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel");
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.format.chatroom.FormatChatRoomRootUI$initObserver$5", f = "FormatChatRoomRootUI.kt", i = {}, l = {555}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.format.chatroom.FormatChatRoomRootUI$initObserver$5, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FormatChatRoomRootUI.this.new AnonymousClass5(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Object objYk1 = ((C1727080uw3) ViewModelProviders.of((Fragment) FormatChatRoomRootUI.this.getInjectionAware().get(Fragment.class, null)).get(C1727080uw3.class)).Yk1(ConvChatThemeViewModel.class);
                if (objYk1 != null) {
                    StateFlow<C553500LgX> stateFlow = ((ConvChatThemeViewModel) objYk1).e;
                    AnonymousClass1 field = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.format.chatroom.FormatChatRoomRootUI.initObserver.5.1
                        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                        public Object get(Object obj2) {
                            return ((C553500LgX) obj2).LIZIZ;
                        }
                    };
                    Intrinsics.checkNotNullParameter(stateFlow, "<this>");
                    Intrinsics.checkNotNullParameter(field, "field");
                    Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(new ConvChatThemeViewModelKt$field$$inlined$map$1(stateFlow, field));
                    final FormatChatRoomRootUI formatChatRoomRootUI = FormatChatRoomRootUI.this;
                    FlowCollector flowCollector = new FlowCollector() { // from class: X.0Ln3
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            IMModuleTag iMModuleTag = IMModuleTag.CHAT_THEME;
                            IMLog2.LIZ(iMModuleTag, "ui state bubble change", null);
                            ChatThemeBubble.Companion.getClass();
                            if (obj2 == ChatThemeBubble.DEFAULT) {
                                IMLog2.LIZ(iMModuleTag, "ui state bubble == default", null);
                            } else {
                                Handler handler = formatChatRoomRootUI.getHandler();
                                final FormatChatRoomRootUI formatChatRoomRootUI2 = formatChatRoomRootUI;
                                Boxing.boxBoolean(handler.post(new Runnable() { // from class: X.0LnI
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ListLogicApi listApi = formatChatRoomRootUI2.getListApi();
                                        if (listApi != null) {
                                            listApi.notifyDataSetChanged("ThemeScope change", false);
                                        }
                                    }
                                }));
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (flowDistinctUntilChanged.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel");
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void updateBackground(boolean z) {
        View rootView;
        GradientDrawable gradientDrawable;
        float fLJI;
        int iLIZIZ = C558280LoF.LIZIZ();
        if (this.sessionInfo.getFromHalfScreen()) {
            rootView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.dg5);
            Intrinsics.checkNotNull(rootView);
        } else {
            rootView = getRootView();
        }
        Drawable background = rootView.getBackground();
        if (!(background instanceof GradientDrawable) || (gradientDrawable = (GradientDrawable) background) == null) {
            gradientDrawable = new GradientDrawable();
        }
        gradientDrawable.mutate();
        gradientDrawable.setColor(iLIZIZ);
        if (z) {
            fLJI = ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 8);
        } else {
            fLJI = 0.0f;
        }
        gradientDrawable.setCornerRadii(new float[]{fLJI, fLJI, fLJI, fLJI, 0.0f, 0.0f, 0.0f, 0.0f});
        rootView.setBackground(gradientDrawable);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatChatRoomRootUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.sessionInfo = sessionInfo;
        this.mInputPanelParams = new InputPanelParams(sessionInfo);
        this.conversation = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
        this.chatBgChange = new MutableLiveData<>();
        this.listApi$delegate = getInjectionAware().LJI(this, ListLogicApi.class, null);
        this.listUiApi$delegate = getInjectionAware().LJI(this, ListApi.class, null);
        this.panelApi$delegate = getInjectionAware().LJI(this, PanelApi.class, null);
        this.inputApi$delegate = getInjectionAware().LJI(this, InputApi.class, null);
        this.keyboardHelper = new KeyboardHelper(sessionInfo.getConversationId());
        this.skipFirstWallPageLoader = true;
        this.chatRoomStateLogic$delegate = getInjectionAware().LJI(this, ChatRoomStateServiceLogic.class, null);
        this.wrapperServiceLogic$delegate = getInjectionAware().LJI(this, ChatWallpaperServiceLogic.class, null);
        this.formatEngineServiceLogic$delegate = getInjectionAware().LJI(this, FormatEngineServiceLogic.class, null);
        this.formatPlayServiceLogic$delegate = getInjectionAware().LJI(this, FormatPlayServiceLogic.class, null);
        this.iMVHBackgroundManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 731));
        this.crashReporter$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(947));
    }

    private final void initChatWallpaperHelper(View view) {
        View rootView;
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mqd);
        Fragment fragment = (Fragment) getInjectionAware().get(Fragment.class, null);
        String conversationId = this.sessionInfo.getConversationId();
        if (this.sessionInfo.getLoadingByHalfScreen()) {
            rootView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.dg5);
            Intrinsics.checkNotNull(rootView);
        } else {
            rootView = getRootView();
        }
        Intrinsics.checkNotNull(remoteImageView);
        final ChatWallpaperHelper chatWallpaperHelper = new ChatWallpaperHelper(fragment, conversationId, rootView, remoteImageView);
        SessionInfo sessionInfo = this.sessionInfo;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        chatWallpaperHelper.LJIIIZ = sessionInfo;
        if (!C558280LoF.LJFF(this.sessionInfo.getConversationId())) {
            this.skipFirstWallPageLoader = false;
        }
        chatWallpaperHelper.LJI((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new ALambdaS897S0100000_13(this, 460));
        if (this.conversation == null) {
            C1723450uqC.LIZ().LJIIIZ(this.sessionInfo.getConversationId(), false, new IRequestListener<Conversation>() { // from class: X.0Loe
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation) {
                    final Conversation conversation2 = conversation;
                    if (conversation2 != null) {
                        final ChatWallpaperHelper chatWallpaperHelper2 = chatWallpaperHelper;
                        final FormatChatRoomRootUI formatChatRoomRootUI = this;
                        C580930Mjg.LIZIZ(new Runnable() { // from class: X.0LoQ
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                chatWallpaperHelper2.LIZJ(conversation2, formatChatRoomRootUI.getSessionInfo().getLoadingByFragmentInFullScreen());
                            }
                        });
                    }
                }
            });
        }
        chatWallpaperHelper.LIZJ(this.conversation, this.sessionInfo.getLoadingByFragmentInFullScreen());
        this.mChatWallpaperHelper = chatWallpaperHelper;
        ChatWallpaperServiceLogic wrapperServiceLogic = getWrapperServiceLogic();
        if (wrapperServiceLogic != null) {
            wrapperServiceLogic.c = this.mChatWallpaperHelper;
        }
        Fragment fragment2 = (Fragment) getInjectionAware().get(Fragment.class, null);
        ChatWallpaperHelper chatWallpaperHelper2 = this.mChatWallpaperHelper;
        Intrinsics.checkNotNull(chatWallpaperHelper2);
        C1727070uw2.LIZ(fragment2, "chat_wallpaper_helper", chatWallpaperHelper2);
    }

    private final void initObserver(View view) {
        if (!ABFormatComponentReduceExp.LIZIZ()) {
            getChatBgChange().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K1G(new ALambdaS486S0200000_13(this, view, 91)));
        }
        ChatRoomStateServiceLogic chatRoomStateLogic = getChatRoomStateLogic();
        if (chatRoomStateLogic != null) {
            chatRoomStateLogic.LJIILLIIL(new AObjectS157S0100000_19(view, 69));
        }
        if (!ABFormatComponentReduceExp.LIZIZ() && IMChatThemeEntranceSettings.LIZ()) {
            RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mqd);
            Object objYk1 = ((C1727080uw3) ViewModelProviders.of((Fragment) getInjectionAware().get(Fragment.class, null)).get(C1727080uw3.class)).Yk1(ConvChatThemeViewModel.class);
            if (objYk1 != null) {
                RipsLiveDataDslKt.LIZ(((ConvChatThemeViewModel) objYk1).c).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K1G(new ALambdaS897S0100000_13(this, 461)));
                LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null)).launchWhenCreated(new AnonymousClass4(remoteImageView, null));
                LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null)).launchWhenCreated(new AnonymousClass5(null));
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel");
            }
        }
        FormatPlayServiceLogic formatPlayServiceLogic = getFormatPlayServiceLogic();
        if (formatPlayServiceLogic != null) {
            formatPlayServiceLogic.LJIILLIIL(new AObjectS151S0100000_13(this, 92));
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Activity activity;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initView();
        if (!ImEnterChatRipsOptExp.LIZ()) {
            initKeyboardHelper();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.ix9);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.ix8);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        }
        C1727070uw2.LIZ((Fragment) getInjectionAware().get(Fragment.class, null), "chatDiggLayout", viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        ((C1719280ujT) getInjectionAware().get(C1719280ujT.class, null)).LJIJJ();
        Context contextLJIIIIZZ = ZoomUtils.LJIIIIZZ((Context) getInjectionAware().get(Activity.class, null));
        if (contextLJIIIIZZ instanceof Activity) {
            activity = (Activity) contextLJIIIIZZ;
        } else {
            activity = null;
        }
        if (!(activity instanceof SelectChatMsgActivity)) {
            if (((SessionInfo) getInjectionAware().get(SessionInfo.class, null)).getClearOtherChatMode() == 1) {
                C1727870uxK.LIZJ(activity);
            } else if (!((SessionInfo) getInjectionAware().get(SessionInfo.class, null)).getMultiActivity() && !ImChatRoomMultiInstanceSetting.LIZ()) {
                C1727870uxK.LIZ(activity, this.sessionInfo.getLoadingByHalfScreen());
            }
        }
        if (!ABFormatComponentReduceExp.LIZIZ()) {
            initChatWallpaperHelper(myView);
            if (!this.sessionInfo.getFromHalfScreen()) {
                tryInitViewBgByChatFullWallpaper(myView);
            } else {
                updateBackground(true);
            }
            C557600Ln9.LJ = true;
            if (IMChatThemeEntranceSettings.LIZ()) {
                C557600Ln9.LIZIZ();
            }
            Object objYk1 = ((C1727080uw3) ViewModelProviders.of((Fragment) getInjectionAware().get(Fragment.class, null)).get(C1727080uw3.class)).Yk1(ConvChatThemeViewModel.class);
            if (objYk1 != null) {
                ConvChatThemeViewModel.cl1((ConvChatThemeViewModel) objYk1, this.conversation, null, 6);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel");
            }
        } else if (!this.sessionInfo.getFromHalfScreen()) {
            changeViewBgByChatFullWallpaperOrLoadByFragment(myView, false, this.sessionInfo.getLoadingByFragmentInFullScreen());
        } else {
            updateBackground(true);
        }
        if (!ABFormatComponentReduceExp.LIZ()) {
            initSleepRemindHelper();
        }
        initObserver(myView);
    }

    private final void setupChatBgFullScreenTopMantle(View view, boolean z) {
        int iDip2Px;
        View viewInflate;
        if (this.chatBgFullScreenTopMantle == null) {
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dex);
            if (viewStub != null) {
                viewInflate = viewStub.inflate();
            } else {
                viewInflate = null;
            }
            this.chatBgFullScreenTopMantle = viewInflate;
        }
        View view2 = this.chatBgFullScreenTopMantle;
        if (view2 != null) {
            view2.setBackground(C1722330uoO.LJI());
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if (z) {
                iDip2Px = (int) UIUtils.dip2Px((Context) getInjectionAware().get(Context.class, null), 150.0f);
            } else {
                iDip2Px = 0;
            }
            layoutParams.height = iDip2Px;
        }
    }

    private final void setupStatusView(boolean z, boolean z2) {
        View view = this.statusView;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = C1722330uoO.LJ(C1740710vI2.LIZJ());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            view.setVisibility(0);
            if (!z2) {
                if (ABIMExperienceOptPart1.LJIILJJIL()) {
                    View view2 = this.statusView;
                    if (view2 != null) {
                        view2.setBackgroundColor(ABIMExperienceOptPart1.LJIILL());
                        return;
                    }
                    return;
                }
                C1720520ulT.LIZ(ImResUtilKt.getColor((Context) getInjectionAware().get(Context.class, null), R.color.BGPrimary), this.statusView);
                return;
            }
            view.setBackgroundColor(0);
        }
    }

    public final void dispatchThemeChanged(boolean z, boolean z2) {
        String conversationId;
        ChatWallpaperHelper chatWallpaperHelper;
        NextLiveData<C558270LoE> nextLiveData;
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_THEME;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatch Changed imgset ");
        sb.append(z);
        sb.append(" isdrak ");
        sb.append(z2);
        sb.append(' ');
        sb.append(ThreadMethodProxy.currentThread());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1722330uoO.LIZ = z2;
        SessionInfo sessionInfo = this.sessionInfo;
        if (sessionInfo != null && (conversationId = sessionInfo.getConversationId()) != null && (chatWallpaperHelper = this.mChatWallpaperHelper) != null && (nextLiveData = chatWallpaperHelper.LJIIIIZZ) != null) {
            nextLiveData.postValue(new C558270LoE(conversationId, z, z2, false));
        }
    }

    public final void changeViewBgByChatFullWallpaperOrLoadByFragment(View view, boolean z, boolean z2) {
        this.sessionInfo.setChatWallpaperSet(z);
        setupBlackMantleView(z);
        if (z) {
            setupStatusView(true, true);
            setupChatBgFullScreenTopMantle(view, true);
            View view2 = this.titleDivider;
            if (view2 != null) {
                view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view2.getContext(), R.color.Transparent));
                return;
            }
            return;
        }
        if (z2) {
            setupStatusView(true, false);
            return;
        }
        setupStatusView(false, false);
        setupChatBgFullScreenTopMantle(view, false);
        View view3 = this.titleDivider;
        if (view3 == null) {
            return;
        }
        view3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view3.getContext(), R.color.__res_0x7f060f1a));
    }
}
