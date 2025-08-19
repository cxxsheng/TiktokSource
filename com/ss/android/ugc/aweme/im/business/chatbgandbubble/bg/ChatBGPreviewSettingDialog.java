package com.ss.android.ugc.aweme.im.business.chatbgandbubble.bg;

import X.C0FQE;
import X.C0MYS;
import X.C1252304oQ;
import X.C1707880uR5;
import X.C1723450uqC;
import X.C1754050vdY;
import X.C20433414qf;
import X.C548800LXn;
import X.C552350Leg;
import X.C552940Lfd;
import X.C555440Ljf;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeSettingUtils;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperFirstSyncTipDialogFragment;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperPreviewData;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes6.dex */
public final class ChatBGPreviewSettingDialog extends BaseBottomDialogFragment {
    public static final C552940Lfd Companion = new Object() { // from class: X.0Lfd
    };
    public EnterChatBGPreviewParams enterParams;
    public PopupToast loadingPopToast;
    public View rootView;
    public final boolean canSetHeight = true;
    public final Lazy fragmentHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 443));
    public String mobResult = "cancel";
    public final Lazy chatBGViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 442));

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public boolean getCanSetHeight() {
        return this.canSetHeight;
    }

    public final EnterChatBGPreviewParams getEnterParams() {
        return this.enterParams;
    }

    public final String getMobResult() {
        return this.mobResult;
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public int layoutResource() {
        return R.layout.__res_0x7f0d17f9;
    }

    public final ChatBGViewModel getChatBGViewModel() {
        return (ChatBGViewModel) this.chatBGViewModel$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public Integer getFragmentHeight() {
        return (Integer) this.fragmentHeight$delegate.getValue();
    }

    public final HashMap<String, String> getMobParams() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String conversationId;
        Map<String, String> mobext;
        Map<String, String> mobext2;
        Map<String, String> mobext3;
        Map<String, String> mobext4;
        Map<String, String> mobext5;
        Map<String, String> mobext6;
        HashMap<String, String> map = new HashMap<>();
        EnterChatBGPreviewParams enterChatBGPreviewParams = this.enterParams;
        String str7 = "";
        if (enterChatBGPreviewParams == null || (mobext6 = enterChatBGPreviewParams.getMobext()) == null || (str = mobext6.get("enter_from")) == null) {
            str = "";
        }
        map.put("enter_from", str);
        EnterChatBGPreviewParams enterChatBGPreviewParams2 = this.enterParams;
        if (enterChatBGPreviewParams2 == null || (mobext5 = enterChatBGPreviewParams2.getMobext()) == null || (str2 = mobext5.get("enter_method")) == null) {
            str2 = "";
        }
        map.put("enter_method", str2);
        EnterChatBGPreviewParams enterChatBGPreviewParams3 = this.enterParams;
        if (enterChatBGPreviewParams3 == null || (mobext4 = enterChatBGPreviewParams3.getMobext()) == null || (str3 = mobext4.get("page")) == null) {
            str3 = "";
        }
        map.put("page", str3);
        EnterChatBGPreviewParams enterChatBGPreviewParams4 = this.enterParams;
        if (enterChatBGPreviewParams4 == null || (mobext3 = enterChatBGPreviewParams4.getMobext()) == null || (str4 = mobext3.get("chat_type")) == null) {
            str4 = "";
        }
        map.put("chat_type", str4);
        EnterChatBGPreviewParams enterChatBGPreviewParams5 = this.enterParams;
        if (enterChatBGPreviewParams5 == null || (mobext2 = enterChatBGPreviewParams5.getMobext()) == null || (str5 = mobext2.get("to_user_id")) == null) {
            str5 = "";
        }
        map.put("to_user_id", str5);
        EnterChatBGPreviewParams enterChatBGPreviewParams6 = this.enterParams;
        if (enterChatBGPreviewParams6 == null || (mobext = enterChatBGPreviewParams6.getMobext()) == null || (str6 = mobext.get("relation_tag")) == null) {
            str6 = "";
        }
        map.put("relation_tag", str6);
        EnterChatBGPreviewParams enterChatBGPreviewParams7 = this.enterParams;
        if (enterChatBGPreviewParams7 != null && (conversationId = enterChatBGPreviewParams7.getConversationId()) != null) {
            str7 = conversationId;
        }
        map.put("conversation_id", str7);
        return map;
    }

    public final void setEnterParams(EnterChatBGPreviewParams enterChatBGPreviewParams) {
        this.enterParams = enterChatBGPreviewParams;
    }

    public final void setMobResult(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mobResult = str;
    }

    private final boolean isFollowEachOther(Conversation conversation) {
        IMUser iMUserLJIJJLI;
        if (conversation != null && conversation.isSingleChat() && (iMUserLJIJJLI = ConversationExtKt.LJIJJLI(conversation, "ChatThemeSetting")) != null && iMUserLJIJJLI.getFollowStatus() == 2) {
            return true;
        }
        return false;
    }

    private final void toastString(int i) {
        Context context = getContext();
        if (context != null) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, context.getString(i), null, null, 0, false, null, false, 252, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.rootView = rootView;
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = getFragmentHeight().intValue();
        }
        initBaseViewUI(rootView);
    }

    public final void onFail(Throwable th) {
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_BUBBLE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fail frag ");
        sb.append(th);
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        if ((th instanceof ApiServerException) && ((ApiException) th).getErrorCode() == 10001) {
            toastString(R.string.__res_0x7f113ce7);
        } else {
            toastString(R.string.__res_0x7f113cea);
        }
        PopupToast popupToast = this.loadingPopToast;
        if (popupToast != null) {
            popupToast.hidePopupToast();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chatbgandbubble.bg.ChatBGPreviewSettingDialog$submit$2", f = "ChatBGPreviewSettingDialog.kt", i = {}, l = {351}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chatbgandbubble.bg.ChatBGPreviewSettingDialog$submit$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $chatThemeKey;
        public final /* synthetic */ String $cid;
        public final /* synthetic */ WallpaperPreviewData $imgData;
        public final /* synthetic */ boolean $isSetBoth;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, boolean z, WallpaperPreviewData wallpaperPreviewData, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$cid = str;
            this.$isSetBoth = z;
            this.$imgData = wallpaperPreviewData;
            this.$chatThemeKey = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatBGPreviewSettingDialog.this.new AnonymousClass2(this.$cid, this.$isSetBoth, this.$imgData, this.$chatThemeKey, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objYk1;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    objYk1 = ((Result) obj).m1875unboximpl();
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                ChatBGViewModel chatBGViewModel = ChatBGPreviewSettingDialog.this.getChatBGViewModel();
                if (chatBGViewModel != null) {
                    String str = this.$cid;
                    Intrinsics.checkNotNull(str);
                    boolean z = this.$isSetBoth;
                    WallpaperPreviewData wallpaperPreviewData = this.$imgData;
                    String str2 = this.$chatThemeKey;
                    this.label = 1;
                    objYk1 = chatBGViewModel.Yk1(str, z, wallpaperPreviewData, str2, true, this);
                    if (objYk1 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            ChatBGPreviewSettingDialog chatBGPreviewSettingDialog = ChatBGPreviewSettingDialog.this;
            if (Result.m1873isSuccessimpl(objYk1)) {
                chatBGPreviewSettingDialog.onSuccess((BaseResponse) objYk1);
            }
            ChatBGPreviewSettingDialog chatBGPreviewSettingDialog2 = ChatBGPreviewSettingDialog.this;
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objYk1);
            if (thM1869exceptionOrNullimpl != null) {
                chatBGPreviewSettingDialog2.onFail(thM1869exceptionOrNullimpl);
            }
            Result.m1865boximpl(objYk1);
            return Unit.INSTANCE;
        }
    }

    private final void initBaseViewUI(View view) {
        String conversationId;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.asb);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.asb);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 2460));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cjk);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(this, 2461));
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title_bar)).setText("设置聊天背景");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rmn);
        if (textView != null) {
            textView.setText("我这个聊天背景好看吗");
        }
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        EnterChatBGPreviewParams enterChatBGPreviewParams = this.enterParams;
        WallpaperPreviewData chatBG = null;
        if (enterChatBGPreviewParams != null) {
            conversationId = enterChatBGPreviewParams.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        bindAvatar(view, conversationLJII);
        bindBottomInfo(view, conversationLJII);
        EnterChatBGPreviewParams enterChatBGPreviewParams2 = this.enterParams;
        if (enterChatBGPreviewParams2 != null) {
            chatBG = enterChatBGPreviewParams2.getChatBG();
        }
        bindChatBGPreview(view, chatBG);
    }

    public final void clickSetBoth(Conversation conversation) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        boolean zIsGroupChat;
        if (C1754050vdY.LJ().LIZ.getBoolean("key_first_sync_wallpaper", true)) {
            Context context = getContext();
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                C1252304oQ c1252304oQ = WallpaperFirstSyncTipDialogFragment.Companion;
                if (conversation != null) {
                    zIsGroupChat = conversation.isGroupChat();
                } else {
                    zIsGroupChat = false;
                }
                ALambdaS475S0200000_2 aLambdaS475S0200000_2 = new ALambdaS475S0200000_2(this, conversation, 34);
                ALambdaS475S0200000_2 aLambdaS475S0200000_22 = new ALambdaS475S0200000_2(this, conversation, 35);
                c1252304oQ.getClass();
                C1252304oQ.LIZ(supportFragmentManager, zIsGroupChat, aLambdaS475S0200000_2, aLambdaS475S0200000_22);
                return;
            }
            return;
        }
        submit(conversation, true);
    }

    public final void onSuccess(BaseResponse baseResponse) {
        MutableLiveData<Boolean> mutableLiveData;
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_BUBBLE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("success frag ");
        sb.append(baseResponse);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (baseResponse != null) {
            PopupToast popupToast = this.loadingPopToast;
            if (popupToast != null) {
                popupToast.hidePopupToast();
            }
            if (baseResponse.status_code == 0) {
                dismissAllowingStateLoss();
                ChatBGViewModel chatBGViewModel = getChatBGViewModel();
                if (chatBGViewModel != null && (mutableLiveData = chatBGViewModel.c) != null) {
                    mutableLiveData.setValue(Boolean.TRUE);
                    return;
                }
                return;
            }
            if (baseResponse.error_code == 10001) {
                toastString(R.string.__res_0x7f113ce7);
                return;
            } else {
                toastString(R.string.__res_0x7f113cea);
                return;
            }
        }
        PopupToast popupToast2 = this.loadingPopToast;
        if (popupToast2 == null) {
            return;
        }
        popupToast2.hidePopupToast();
    }

    private final void bindAvatar(View view, Conversation conversation) {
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

    private final void bindChatBGPreview(View view, WallpaperPreviewData wallpaperPreviewData) {
        String uri;
        EncryptUrlModel urlModel;
        String oid;
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nub);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fuj);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2_v_res_0x7f0abddb);
        Intrinsics.checkNotNull(remoteImageView);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        Intrinsics.checkNotNull(textView);
        showWallpaper(remoteImageView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, textView);
        if (wallpaperPreviewData != null) {
            if (wallpaperPreviewData.getUrlModel() != null) {
                if (wallpaperPreviewData.getScene() == 2 && ((urlModel = wallpaperPreviewData.getUrlModel()) == null || (oid = urlModel.getOid()) == null || oid.length() == 0)) {
                    hideWallpaper(remoteImageView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, textView);
                    return;
                } else {
                    bindWallpaperV1(remoteImageView, wallpaperPreviewData);
                    return;
                }
            }
            if (wallpaperPreviewData != null && wallpaperPreviewData.getScene() == 2 && ((uri = wallpaperPreviewData.getUri()) == null || uri.length() == 0)) {
                hideWallpaper(remoteImageView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, textView);
                return;
            }
        }
        bindWallpaper(remoteImageView, wallpaperPreviewData);
    }

    private final void bindWallpaper(RemoteImageView remoteImageView, WallpaperPreviewData wallpaperPreviewData) {
        String uri;
        if (wallpaperPreviewData == null) {
            return;
        }
        if (wallpaperPreviewData.getScene() == 2 && ((uri = wallpaperPreviewData.getUri()) == null || uri.length() == 0)) {
            C1707880uR5.LIZLLL(remoteImageView);
        } else {
            C1707880uR5.LJFF(remoteImageView);
        }
        C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
        c555440Ljf.LIZ("cause_WallpaperPreviewActivity");
        int scene = wallpaperPreviewData.getScene();
        if (scene != 1) {
            if (scene == 2 || scene == 3) {
                c555440Ljf.LIZ.LIZLLL = wallpaperPreviewData.getUrl();
            }
        } else {
            PhotoParam photoParam = wallpaperPreviewData.getPhotoParam();
            if (photoParam == null) {
                return;
            }
            MediaHelper.INSTANCE.getClass();
            String strLIZLLL = MediaHelper.LIZLLL(photoParam);
            c555440Ljf.LIZ.LJFF = photoParam.getWidth();
            int height = photoParam.getHeight();
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJI = height;
            frescoLoadParams.LIZLLL = strLIZLLL;
        }
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
    }

    private final void bindWallpaperV1(RemoteImageView remoteImageView, WallpaperPreviewData wallpaperPreviewData) {
        EncryptUrlModel urlModel;
        String oid;
        if (wallpaperPreviewData == null) {
            return;
        }
        if (wallpaperPreviewData.getScene() == 2 && ((urlModel = wallpaperPreviewData.getUrlModel()) == null || (oid = urlModel.getOid()) == null || oid.length() == 0)) {
            C1707880uR5.LIZLLL(remoteImageView);
        } else {
            C1707880uR5.LJFF(remoteImageView);
        }
        C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
        c555440Ljf.LIZ("cause_WallpaperPreviewActivity");
        int scene = wallpaperPreviewData.getScene();
        if (scene != 1) {
            if (scene != 2) {
                if (scene == 3) {
                    c555440Ljf.LIZ.LIZLLL = wallpaperPreviewData.getUrl();
                }
            } else {
                c555440Ljf.LIZJ(EncryptUrlModel.convert(wallpaperPreviewData.getUrlModel()));
            }
        } else {
            PhotoParam photoParam = wallpaperPreviewData.getPhotoParam();
            if (photoParam == null) {
                return;
            }
            MediaHelper.INSTANCE.getClass();
            String strLIZLLL = MediaHelper.LIZLLL(photoParam);
            c555440Ljf.LIZ.LJFF = photoParam.getWidth();
            int height = photoParam.getHeight();
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJI = height;
            frescoLoadParams.LIZLLL = strLIZLLL;
        }
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
    }

    public final void submit(Conversation conversation, boolean z) {
        WallpaperPreviewData chatBG;
        String str;
        if (conversation == null) {
            return;
        }
        EnterChatBGPreviewParams enterChatBGPreviewParams = this.enterParams;
        String str2 = null;
        if (enterChatBGPreviewParams != null && (chatBG = enterChatBGPreviewParams.getChatBG()) != null) {
            if (z) {
                str = "together";
            } else {
                str = "oneself";
            }
            this.mobResult = str;
            String conversationId = conversation.getConversationId();
            C548800LXn c548800LXnLIZ = C552350Leg.LIZ(conversation);
            if (c548800LXnLIZ != null) {
                str2 = c548800LXnLIZ.LIZIZ;
            }
            Context context = getContext();
            if (context != null) {
                this.loadingPopToast = ChatThemeSettingUtils.LJ(context, new ALambdaS897S0100000_13(this, 416));
            }
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass2(conversationId, z, chatBG, str2, null), 3, null);
        }
    }

    private final void bindBottomInfo(View view, Conversation conversation) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ptd);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            if (conversation != null && conversation.isGroupChat()) {
                float f = 8;
                ViewExtensionKt.setMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2_v_res_0x7f0abddb);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS16S0200000_2(this, conversation, 647));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2_c_res_0x7f0abdf0);
        if ((conversation != null && conversation.isGroupChat()) || !isFollowEachOther(conversation)) {
            textView.setVisibility(8);
        } else {
            textView.setText(R.string.__res_0x7f113cee);
        }
        Intrinsics.checkNotNull(textView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(this, conversation, 648));
    }

    private final void hideWallpaper(RemoteImageView remoteImageView, View view, TextView textView) {
        C1707880uR5.LJFF(view);
        C1707880uR5.LIZLLL(remoteImageView);
        textView.setBackgroundResource(R.drawable.im_set_wallpaper_self_bg_default);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextPrimary));
    }

    private final void showWallpaper(RemoteImageView remoteImageView, View view, TextView textView) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        C1707880uR5.LJFF(remoteImageView);
        C1707880uR5.LIZLLL(view);
        textView.setBackgroundResource(R.drawable.im_set_wallpaper_self_bg);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextReverse));
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(true);
        View view2 = this.rootView;
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.rms)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(c0mysLIZ.LIZ);
        }
        View view3 = this.rootView;
        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.rmn)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.im_bg_wallpaper_msg_text_bg_receive);
        }
    }
}
