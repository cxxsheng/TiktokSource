package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import X.C0FQE;
import X.C0LZM;
import X.C1286204tt;
import X.C1707880uR5;
import X.C1723450uqC;
import X.C1846890y3I;
import X.C1847060y3Z;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C399000Fdv;
import X.C548880LXv;
import X.C552350Leg;
import X.InterfaceC398260Fcj;
import X.InterfaceC559030LpS;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeNoticeMobSettings;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemePreviewFragment;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.Disposable;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes6.dex */
public final class ChatThemePreviewFragment extends BottomSheetDialogFragment implements InterfaceC398260Fcj, SceneInterface {
    public static final C0LZM Companion = new Object() { // from class: X.0LZM
    };
    public String conversationId;
    public ChatTheme data;
    public String enterFrom;
    public PopupToast loadingPopToast;
    public int position;
    public View rootView;
    public Conversation targetConversation;
    public Disposable updateDisposable;
    public final /* synthetic */ C1847060y3Z $$delegate_0 = new C1847060y3Z(0);
    public String mobResult = "cancel";
    public final Lazy chatThemeViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 444));
    public final Lazy fragmentHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 445));

    @Override // X.InterfaceC398260Fcj
    public int getDp(int i) {
        return this.$$delegate_0.getDp(i);
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/chatthemesettingpge/ChatThemePreviewFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ChatThemePreviewFragment";
    }

    public <T> T hookLayoutInflater(Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return (T) this.$$delegate_0.LIZ(block);
    }

    public final ChatThemeSettingViewModel getChatThemeViewModel() {
        return (ChatThemeSettingViewModel) this.chatThemeViewModel$delegate.getValue();
    }

    public final int getFragmentHeight() {
        return ((Number) this.fragmentHeight$delegate.getValue()).intValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        PopupToast popupToast = this.loadingPopToast;
        if (popupToast != null) {
            popupToast.hidePopupToast();
        }
        Disposable disposable = this.updateDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void clickShare() {
        boolean zIsGroupChat;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Context contextLJIILL = ZoomUtils.LJIILL(activity, C1846890y3I.LIZ, true);
            if (!NetworkStateManager.getInstance().LIZ()) {
                DuxToast.showText(contextLJIILL, R.string.__res_0x7f113cfb);
                return;
            }
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.conversationId);
            if (conversationLJII != null) {
                zIsGroupChat = conversationLJII.isGroupChat();
            } else {
                zIsGroupChat = false;
            }
            ChatThemeSettingUtils.LIZLLL(contextLJIILL, zIsGroupChat, new ALambdaS897S0100000_13(this, 419));
        }
    }

    public final void toastString(int i) {
        Context context = getContext();
        if (context != null) {
            DuxToast.showText(context, context.getString(i));
        }
    }

    private final InterfaceC559030LpS getBaseEventBuilder(String str) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", this.enterFrom);
        c1849320y7D.LJJIFFI("page", "double_confirm");
        c1849320y7D.LJJIFFI("action_type", str);
        ChatThemeSettingUtils.LIZIZ(c1849320y7D, this.conversationId);
        return c1849320y7D;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        EventBusWrapper.post(new C399000Fdv(false));
    }

    @Subscribe(priority = 1, threadMode = ThreadMode.MAIN)
    public final void onEvent(C1286204tt event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (getLifecycle().getCurrentState().compareTo(Lifecycle.State.DESTROYED) >= 0) {
            dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        Object objHookLayoutInflater = hookLayoutInflater(new ALambdaS538S0200000_13(this, bundle, 30));
        Intrinsics.checkNotNullExpressionValue(objHookLayoutInflater, "hookLayoutInflater(...)");
        return (LayoutInflater) objHookLayoutInflater;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        final Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0590
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                AppCompatDialog appCompatDialog;
                View viewFindViewById;
                ViewParent parent;
                Dialog dialog = dialogOnCreateDialog;
                View view = null;
                if ((dialog instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialog) != null && (viewFindViewById = appCompatDialog.findViewById(R.id.ehu)) != null) {
                    final ChatThemePreviewFragment chatThemePreviewFragment = this;
                    viewFindViewById.setBackground(ContextCompat.getDrawable(viewFindViewById.getContext(), R.drawable.__res_0x7f080ac8));
                    Object parent2 = viewFindViewById.getParent();
                    if (parent2 instanceof CoordinatorLayout) {
                        view = (View) parent2;
                    }
                    BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                    if (bottomSheetBehaviorFrom != null) {
                        bottomSheetBehaviorFrom.setPeekHeight(chatThemePreviewFragment.getFragmentHeight());
                        bottomSheetBehaviorFrom.setFitToContents(true);
                        bottomSheetBehaviorFrom.setSkipCollapsed(true);
                        bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.058z
                            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                            public final void onSlide(View bottomSheet, float f) {
                                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                            }

                            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                            public final void onStateChanged(View bottomSheet, int i) {
                                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                                if (i != 1) {
                                    if (i == 5) {
                                        chatThemePreviewFragment.dismissAllowingStateLoss();
                                        return;
                                    }
                                    return;
                                }
                                EventBusWrapper.post(new C399000Fdv(false));
                            }
                        });
                    }
                    if (view != null && (parent = view.getParent()) != null) {
                        parent.requestLayout();
                    }
                }
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, getFragmentHeight());
            window.setGravity(80);
            window.setSoftInputMode(16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0Lff
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4) {
                    if (keyEvent.getAction() == 1) {
                        this.a.dismissAllowingStateLoss();
                    }
                    return true;
                }
                return false;
            }
        });
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    public final void submit(boolean z) {
        String str;
        FragmentActivity activity;
        ChatTheme chatTheme = this.data;
        if (chatTheme == null) {
            return;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.conversationId);
        if (!NetworkStateManager.getInstance().LIZ() && (activity = getActivity()) != null) {
            DuxToast.showText(activity, R.string.__res_0x7f113cfb);
            return;
        }
        if (conversationLJII == null) {
            return;
        }
        String conversationId = conversationLJII.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        conversationLJII.getConversationShortId();
        if (z) {
            str = "together";
        } else {
            str = "oneself";
        }
        this.mobResult = str;
        Context context = getContext();
        if (context != null) {
            this.loadingPopToast = ChatThemeSettingUtils.LJ(context, new ALambdaS897S0100000_13(this, 420));
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass3(conversationId, z, chatTheme, null), 3, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemePreviewFragment$submit$3", f = "ChatThemePreviewFragment.kt", i = {}, l = {385}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemePreviewFragment$submit$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ ChatTheme $chatTheme;
        public final /* synthetic */ String $cid;
        public final /* synthetic */ boolean $share;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(String str, boolean z, ChatTheme chatTheme, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$cid = str;
            this.$share = z;
            this.$chatTheme = chatTheme;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatThemePreviewFragment.this.new AnonymousClass3(this.$cid, this.$share, this.$chatTheme, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objDl1;
            MutableLiveData<Boolean> mutableLiveData;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    objDl1 = ((Result) obj).m1875unboximpl();
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                ChatThemeSettingViewModel chatThemeViewModel = ChatThemePreviewFragment.this.getChatThemeViewModel();
                if (chatThemeViewModel != null) {
                    String str = this.$cid;
                    boolean z = this.$share;
                    ChatTheme chatTheme = this.$chatTheme;
                    this.label = 1;
                    objDl1 = chatThemeViewModel.dl1(str, z, chatTheme, this);
                    if (objDl1 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            ChatThemePreviewFragment chatThemePreviewFragment = ChatThemePreviewFragment.this;
            String str2 = this.$cid;
            if (Result.m1873isSuccessimpl(objDl1)) {
                BaseResponse baseResponse = (BaseResponse) objDl1;
                IMModuleTag iMModuleTag = IMModuleTag.CHAT_THEME;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("success frag ");
                sb.append(baseResponse);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (baseResponse != null) {
                    PopupToast popupToast = chatThemePreviewFragment.loadingPopToast;
                    if (popupToast != null) {
                        popupToast.hidePopupToast();
                    }
                    if (baseResponse.status_code == 0) {
                        chatThemePreviewFragment.dismissAllowingStateLoss();
                        if (IMChatThemeNoticeMobSettings.LIZ()) {
                            EventBusWrapper.post(new C548880LXv(str2));
                        }
                        ChatThemeSettingViewModel chatThemeViewModel2 = chatThemePreviewFragment.getChatThemeViewModel();
                        if (chatThemeViewModel2 != null && (mutableLiveData = chatThemeViewModel2.e) != null) {
                            mutableLiveData.postValue(Boxing.boxBoolean(true));
                        }
                    } else if (baseResponse.error_code == 10001) {
                        chatThemePreviewFragment.toastString(R.string.__res_0x7f113ce7);
                    } else {
                        chatThemePreviewFragment.toastString(R.string.__res_0x7f113cea);
                    }
                    if (baseResponse.status_code != 0) {
                    }
                } else {
                    PopupToast popupToast2 = chatThemePreviewFragment.loadingPopToast;
                    if (popupToast2 != null) {
                        popupToast2.hidePopupToast();
                    }
                }
                C552350Leg.LIZJ(2, str2);
            }
            ChatThemePreviewFragment chatThemePreviewFragment2 = ChatThemePreviewFragment.this;
            String str3 = this.$cid;
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objDl1);
            if (thM1869exceptionOrNullimpl != null) {
                IMModuleTag iMModuleTag2 = IMModuleTag.CHAT_THEME;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fail frag ");
                sb2.append(thM1869exceptionOrNullimpl);
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                if (thM1869exceptionOrNullimpl instanceof ApiServerException) {
                    if (((ApiException) thM1869exceptionOrNullimpl).getErrorCode() == 10001) {
                        chatThemePreviewFragment2.toastString(R.string.__res_0x7f113ce7);
                    } else {
                        chatThemePreviewFragment2.toastString(R.string.__res_0x7f113cea);
                    }
                    C552350Leg.LIZJ(2, str3);
                } else {
                    chatThemePreviewFragment2.toastString(R.string.__res_0x7f113cea);
                }
                PopupToast popupToast3 = chatThemePreviewFragment2.loadingPopToast;
                if (popupToast3 != null) {
                    popupToast3.hidePopupToast();
                }
            }
            Result.m1865boximpl(objDl1);
            return Unit.INSTANCE;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        ChatTheme chatTheme;
        super.onCreate(bundle);
        EventBusWrapper.register(this);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.conversationId = (String) arguments.getSerializable("key_conversationId");
            Serializable serializable = arguments.getSerializable("data");
            if (serializable instanceof ChatTheme) {
                chatTheme = (ChatTheme) serializable;
            } else {
                chatTheme = null;
            }
            this.data = chatTheme;
            this.enterFrom = (String) arguments.getSerializable("enter_from");
            this.position = arguments.getInt("position");
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.conversationId);
        this.targetConversation = conversationLJII;
        if (this.data != null && this.conversationId != null && conversationLJII != null) {
            C1866710yZG.LJFF("chat_topic_setting", getBaseEventBuilder("show").builder());
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate, illegal return. data=");
        sb.append(this.data);
        sb.append(",conversationId=");
        sb.append(this.conversationId);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        dismissAllowingStateLoss();
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0188  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initView(android.view.View r15) {
        /*
            Method dump skipped, instructions count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemePreviewFragment.initView(android.view.View):void");
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        IMViewExtKt.LIZIZ(this.rootView, getFragmentHeight());
    }

    public final void mobClickEvent(String str, String str2) {
        InterfaceC559030LpS baseEventBuilder = getBaseEventBuilder("click");
        baseEventBuilder.LJJIFFI("click_button", str);
        if (str2 != null) {
            baseEventBuilder.LJJIFFI("topic_type", str2);
            baseEventBuilder.LJIL(this.position, "topic_rank");
        }
        C1866710yZG.LJFF("chat_topic_setting", baseEventBuilder.builder());
    }

    private final void bindAvatar(Conversation conversation, View view) {
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bfx);
        ImFrescoHelper.LIZ((SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bf4), IMUser.Companion.fromUser(C0FQE.LIZIZ()).getAvatarThumb(), "ChatThemeSetting");
        if (conversation == null) {
            return;
        }
        if (conversation.isSingleChat()) {
            IMUser iMUserLJIJJLI = ConversationExtKt.LJIJJLI(conversation, "ChatThemeSetting");
            if (iMUserLJIJJLI != null) {
                ImFrescoHelper.LIZ(simpleDraweeView, iMUserLJIJJLI.getAvatarThumb(), "ChatThemeSetting");
                return;
            }
            return;
        }
        if (simpleDraweeView == null) {
            return;
        }
        simpleDraweeView.setActualImageResource(R.drawable.im_chat_theme_preview_default_avatar);
    }

    private final void hideWallpaper(RemoteImageView remoteImageView, View view, TextView textView) {
        C1707880uR5.LJFF(view);
        textView.setBackgroundResource(R.drawable.im_set_wallpaper_self_bg_default);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextPrimary));
        C1707880uR5.LIZLLL(remoteImageView);
    }

    private final void showWallpaper(RemoteImageView remoteImageView, View view, TextView textView) {
        C1707880uR5.LJFF(remoteImageView);
        C1707880uR5.LIZLLL(view);
        textView.setBackgroundResource(R.drawable.im_set_wallpaper_self_bg);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextReverse));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d17f9, viewGroup, false);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
