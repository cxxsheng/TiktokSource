package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.gifcollect;

import X.C05I4;
import X.C0FXG;
import X.C1741480vJH;
import X.C1754620veT;
import X.C20456814uR;
import Y.ACListenerS50S0100000_13;
import Y.AObjectS151S0100000_13;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABEmojiCollectIconSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes6.dex */
public final class CollectCellUI extends StubCellUI<CollectState> {
    public boolean canShowEmojiCollectBtn;
    public EmojiContent content;
    public Message currentMessage;
    public final Lazy collectEmojiBtnMap$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(589));
    public final Observer<Boolean> gifCollectShowObserver = new AObjectS151S0100000_13(this, 66);
    public final Observer<Long> gifSenderLastEmojiCollectBtnShow = new AObjectS151S0100000_13(this, 67);
    public final Lazy gifCollectService$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 405));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.k67;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public int getStubLayoutRes() {
        return R.layout.__res_0x7f0d17c9;
    }

    public final boolean getCanShowEmojiCollectBtn() {
        return this.canShowEmojiCollectBtn;
    }

    private final ConcurrentHashMap<String, Boolean> getCollectEmojiBtnMap() {
        return (ConcurrentHashMap) this.collectEmojiBtnMap$delegate.getValue();
    }

    public final GifCollectServiceLogic getGifCollectService() {
        return (GifCollectServiceLogic) this.gifCollectService$delegate.getValue();
    }

    public final void requestsShowCollectBtn() {
        if (canShowCollectBtn()) {
            inflate();
            showGifCollectBtn();
        } else {
            setCollectBtnVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public void onStubViewCreated() {
        View mMyView = getMMyView();
        Intrinsics.checkNotNull(mMyView, "null cannot be cast to non-null type android.widget.FrameLayout");
        IMExtKt.LJIIL((int) UExKt.dp(12), mMyView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMMyView(), new ACListenerS50S0100000_13(this, NitaOptAB.OPEN_ALL));
    }

    public final void showGifCollectBtn() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currentMsgId = ");
        Message message = this.currentMessage;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        sb.append(message.getMsgId());
        IMLog.LIZ(StringBuilderCache.release(sb));
        boolean zIsWallpaperFinalSet = false;
        setCollectBtnVisibility(0);
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            zIsWallpaperFinalSet = cellInteractLIZ.isWallpaperFinalSet();
        }
        adaptWallpaperBg(zIsWallpaperFinalSet);
        mobOnShow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        MutableLiveData<Long> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        super.unBind();
        GifCollectServiceLogic gifCollectService = getGifCollectService();
        if (gifCollectService != null && (mutableLiveData2 = gifCollectService.h) != null) {
            mutableLiveData2.removeObserver(this.gifCollectShowObserver);
        }
        GifCollectServiceLogic gifCollectService2 = getGifCollectService();
        if (gifCollectService2 != null && (mutableLiveData = gifCollectService2.i) != null) {
            mutableLiveData.removeObserver(this.gifSenderLastEmojiCollectBtnShow);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean canShowCollectBtn() {
        GifCollectServiceLogic gifCollectService;
        CollectState collectState = (CollectState) getMState();
        if (collectState == null || !collectState.getShow() || !this.canShowEmojiCollectBtn || (gifCollectService = getGifCollectService()) == null) {
            return false;
        }
        EmojiContent emojiContent = this.content;
        Message message = this.currentMessage;
        String uri = null;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        Intrinsics.checkNotNullParameter(message, "message");
        if (gifCollectService.d.isConsultChat() || gifCollectService.d.isThreadChat() || emojiContent == null || emojiContent.getType() == 514 || message.getMsgType() != 5 || !ArraysKt___ArraysKt.contains((String[]) ABEmojiCollectIconSetting.LIZIZ.getValue(), emojiContent.emojiFrom) || !message.isSelf()) {
            return false;
        }
        long imageId = emojiContent.getImageId();
        UrlModel url = emojiContent.getUrl();
        if (url != null) {
            uri = url.getUri();
        }
        EmojiServiceProxy.get().LJIILLIIL();
        if (C1741480vJH.LIZ.LJIILJJIL(imageId, uri)) {
            return false;
        }
        return true;
    }

    private final void mobOnShow() {
        String str;
        String str2;
        String str3;
        ConcurrentHashMap<String, Boolean> collectEmojiBtnMap = getCollectEmojiBtnMap();
        Message message = this.currentMessage;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        Boolean bool = collectEmojiBtnMap.get(String.valueOf(message.getMsgId()));
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            return;
        }
        ConcurrentHashMap<String, Boolean> collectEmojiBtnMap2 = getCollectEmojiBtnMap();
        Message message2 = this.currentMessage;
        if (message2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message2 = null;
        }
        collectEmojiBtnMap2.put(String.valueOf(message2.getMsgId()), bool2);
        HashMap map = new HashMap();
        Message message3 = this.currentMessage;
        if (message3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message3 = null;
        }
        String conversationId = message3.getConversationId();
        Message message4 = this.currentMessage;
        if (message4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message4 = null;
        }
        if (C20456814uR.LIZIZ(message4)) {
            str = "group";
        } else {
            str = "private";
        }
        map.put("chat_type", str);
        map.put("enter_from", "chat");
        EmojiContent emojiContent = this.content;
        String str4 = "";
        if (emojiContent == null || (str2 = emojiContent.emojiType) == null) {
            str2 = "";
        }
        map.put("emoji_type", str2);
        map.put("to_user_id", String.valueOf(C1754620veT.LJ(conversationId)));
        if (conversationId == null) {
            conversationId = "";
        }
        map.put("conversation_id", conversationId);
        Message message5 = this.currentMessage;
        if (message5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message5 = null;
        }
        String strValueOf = String.valueOf(message5.getMsgId());
        if (strValueOf != null) {
            str4 = strValueOf;
        }
        map.put("message_id", str4);
        Message message6 = this.currentMessage;
        if (message6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message6 = null;
        }
        if (message6.isSelf()) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        map.put("is_self_send", str3);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AnonymousClass1(map, null), 3, null);
    }

    public final void setCanShowEmojiCollectBtn(boolean z) {
        this.canShowEmojiCollectBtn = z;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.gifcollect.CollectCellUI$mobOnShow$1", f = "CollectCellLogic.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.gifcollect.CollectCellUI$mobOnShow$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ HashMap<String, String> $mobParams;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(HashMap<String, String> map, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$mobParams = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$mobParams, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Lazy lazy = EmojiBusinessMobHelper.LIZ;
                EmojiBusinessMobHelper.LJIJJLI(this.$mobParams);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void setCollectBtnVisibility(int i) {
        if (getMMyView().getVisibility() != i) {
            getMMyView().setVisibility(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void adaptWallpaperBg(boolean z) {
        Integer commonBgRes;
        Drawable drawable;
        Drawable drawableMutate;
        GradientDrawable gradientDrawable;
        Integer wallPaperBgRes;
        View mMyView = getMMyView();
        Drawable drawable2 = null;
        if (z) {
            CollectState collectState = (CollectState) getMState();
            if (collectState != null && (wallPaperBgRes = collectState.getWallPaperBgRes()) != null) {
                drawable2 = ContextCompat.getDrawable(getMHolderContext().getContext(), wallPaperBgRes.intValue());
            }
        } else {
            CollectState collectState2 = (CollectState) getMState();
            if (collectState2 != null && (commonBgRes = collectState2.getCommonBgRes()) != null) {
                int iIntValue = commonBgRes.intValue();
                if (ABIMExperienceOptPart1.LJIILJJIL()) {
                    Drawable drawable3 = ContextCompat.getDrawable(getMHolderContext().getContext(), iIntValue);
                    if (drawable3 != null) {
                        drawableMutate = drawable3.mutate();
                    } else {
                        drawableMutate = null;
                    }
                    if ((drawableMutate instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate) != null) {
                        gradientDrawable.setColor(ABIMExperienceOptPart1.LJIIIZ());
                        drawable = gradientDrawable;
                    }
                } else {
                    drawable = ContextCompat.getDrawable(getMHolderContext().getContext(), iIntValue);
                }
                drawable2 = drawable;
            }
        }
        mMyView.setBackground(drawable2);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((CollectState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(CollectState state, int i, List<? extends Object> payloads) {
        boolean z;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        setCollectBtnVisibility(8);
        Message message = state.getMessage();
        if (message == null) {
            return;
        }
        this.currentMessage = message;
        this.content = state.getEmojiContent();
        try {
            GifCollectServiceLogic gifCollectService = getGifCollectService();
            if (gifCollectService != null) {
                Context context = getMMyView().getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                LifecycleOwner lifecycleOwnerLJIIIZ = CommonExtKt.LJIIIZ((FragmentActivity) context);
                C0FXG.LIZLLL(gifCollectService.h, lifecycleOwnerLJIIIZ, this.gifCollectShowObserver);
                C0FXG.LIZLLL(gifCollectService.i, lifecycleOwnerLJIIIZ, this.gifSenderLastEmojiCollectBtnShow);
                Long value = gifCollectService.i.getValue();
                Message message2 = this.currentMessage;
                if (message2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                    message2 = null;
                }
                long index = message2.getIndex();
                if (value != null && value.longValue() == index) {
                    z = true;
                } else {
                    z = false;
                }
                this.canShowEmojiCollectBtn = z;
                requestsShowCollectBtn();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.gif3.gifcollect.CollectCellUI", "obista1", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZJ(IMModuleTag.CHAT_PROFILE_CELL, "crash!!!!!!!!!!!!");
        }
    }
}
