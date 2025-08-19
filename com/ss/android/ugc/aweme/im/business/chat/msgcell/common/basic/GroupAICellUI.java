package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import X.C1705250uMq;
import X.C1705260uMr;
import X.C1723450uqC;
import X.C1749990vX0;
import X.C1866710yZG;
import X.C555440Ljf;
import X.C831780WdJ;
import Y.ACListenerS50S0100000_13;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.im.abtest.IMGroupAIMsgQuickReplyBtnUrl;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes6.dex */
public final class GroupAICellUI extends StubCellUI<GroupAIAtState> {
    public View btnLayout;
    public RemoteImageView iconView;
    public long lastFixMsgId = -1;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.e5k;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public int getStubLayoutRes() {
        return R.layout.__res_0x7f0d1bbf;
    }

    public final View getBtnLayout() {
        return this.btnLayout;
    }

    public final RemoteImageView getIconView() {
        return this.iconView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Message getCurrentMessage() {
        GroupAIAtState groupAIAtState = (GroupAIAtState) getMState();
        if (groupAIAtState != null) {
            return groupAIAtState.getMessage();
        }
        return null;
    }

    private final void hide() {
        if (getMMyView().getVisibility() == 8) {
            return;
        }
        IMExtKt.LJI(getMMyView());
    }

    public final void fixPosition() {
        AbsCellUI absCellUI;
        View cellView;
        long msgId;
        View cellView2;
        Message currentMessage = getCurrentMessage();
        if (currentMessage != null && currentMessage.getMsgId() == this.lastFixMsgId) {
            return;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(getCellView(), iArr);
        int width = iArr[0] + getCellView().getWidth();
        int screenWidth = ScreenUtils.getScreenWidth(getMHolderContext().getContext());
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_AI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fixPosition xxx, ");
        sb.append(iArr[1]);
        sb.append(' ');
        sb.append(screenWidth);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (width > screenWidth && (absCellUI = (AbsCellUI) getMHolderContext().LIZJ(RefCellUI.class)) != null && (cellView = absCellUI.getCellView()) != null) {
            int width2 = cellView.getWidth();
            int iLJ = ((width2 - width) + screenWidth) - ((int) DuxUnitExtensionKt.LJ(10));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fixPosition, optWidth=");
            sb2.append(iLJ);
            sb2.append(", ");
            sb2.append(width2);
            sb2.append(' ');
            sb2.append(iArr[1]);
            sb2.append(' ');
            sb2.append(screenWidth);
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb2), null);
            AbsCellUI absCellUI2 = (AbsCellUI) getMHolderContext().LIZJ(RefCellUI.class);
            if (absCellUI2 != null && (cellView2 = absCellUI2.getCellView()) != null) {
                IndicatorExternalsKt.LIZ(cellView2, iLJ);
            }
            Message currentMessage2 = getCurrentMessage();
            if (currentMessage2 != null) {
                msgId = currentMessage2.getMsgId();
            } else {
                msgId = -1;
            }
            this.lastFixMsgId = msgId;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public void onStubViewCreated() {
        boolean z;
        View mMyView = getMMyView();
        this.btnLayout = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mMyView, R.id.k_0_res_0x7f0a4cd1);
        this.iconView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mMyView, R.id.v1__res_0x7f0a9042);
        String str = (String) IMGroupAIMsgQuickReplyBtnUrl.LIZ.getValue();
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mMyView.getContext(), R.color.TextPrimary);
                RemoteImageView remoteImageView = this.iconView;
                if (remoteImageView != null) {
                    remoteImageView.setImageDrawable(C831780WdJ.LIZ(mMyView.getContext(), R.drawable.im_ic_petai_quick_at, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
                }
            } else {
                RemoteImageView remoteImageView2 = this.iconView;
                if (remoteImageView2 != null) {
                    remoteImageView2.setImageResource(R.drawable.im_ic_petai_quick_at);
                }
            }
        } else {
            C555440Ljf c555440Ljf = new C555440Ljf(this.iconView);
            c555440Ljf.LIZ.LIZLLL = str;
            c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(mMyView.getContext(), R.drawable.im_ic_petai_quick_at);
            c555440Ljf.LIZ("cause_GroupAICellUI");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mMyView.getContext(), R.color.TextPrimary);
                RemoteImageView remoteImageView3 = this.iconView;
                if (remoteImageView3 != null) {
                    remoteImageView3.setColorFilter(new PorterDuffColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22, PorterDuff.Mode.SRC_IN));
                }
            }
        }
        View view = this.btnLayout;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS50S0100000_13(this, 113));
        }
        getMMyView().addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0Mjw
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (this.a.getMMyView().getVisibility() == 0) {
                    this.a.fixPosition();
                }
            }
        });
    }

    public final void setBtnLayout(View view) {
        this.btnLayout = view;
    }

    public final void setIconView(RemoteImageView remoteImageView) {
        this.iconView = remoteImageView;
    }

    public final void onClick(String str) {
        IMGrowthAsyncExtKt.LIZ(EmptyCoroutineContext.INSTANCE, new AnonymousClass1(str, null));
    }

    private final void performShow(String str) {
        if (getMMyView().getVisibility() == 0) {
            return;
        }
        onShow(str);
        IMExtKt.LJJ(getMMyView());
    }

    private final void showBtn(String str) {
        boolean zIsWallpaperFinalSet;
        performShow(str);
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            zIsWallpaperFinalSet = cellInteractLIZ.isWallpaperFinalSet();
        } else {
            zIsWallpaperFinalSet = false;
        }
        adaptWallpaperBg(zIsWallpaperFinalSet);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.GroupAICellUI$onClick$1", f = "GroupAIQuickAtCellLogic.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.GroupAICellUI$onClick$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $enterFrom;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$enterFrom = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GroupAICellUI.this.new AnonymousClass1(this.$enterFrom, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String conversationId;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                GroupAICellUI groupAICellUI = GroupAICellUI.this;
                Message currentMessage = groupAICellUI.getCurrentMessage();
                if (currentMessage != null) {
                    conversationId = currentMessage.getConversationId();
                } else {
                    conversationId = null;
                }
                C1866710yZG.LJFF("ai_reply_button_click", groupAICellUI.getCommonMobParams(conversationId, this.$enterFrom));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.GroupAICellUI$onShow$1", f = "GroupAIQuickAtCellLogic.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.GroupAICellUI$onShow$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes54.dex */
    public static final class C2431741 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $enterFrom;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2431741(String str, Continuation<? super C2431741> continuation) {
            super(2, continuation);
            this.$enterFrom = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GroupAICellUI.this.new C2431741(this.$enterFrom, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String conversationId;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                GroupAICellUI groupAICellUI = GroupAICellUI.this;
                Message currentMessage = groupAICellUI.getCurrentMessage();
                if (currentMessage != null) {
                    conversationId = currentMessage.getConversationId();
                } else {
                    conversationId = null;
                }
                C1866710yZG.LJFF("ai_reply_button_show", groupAICellUI.getCommonMobParams(conversationId, this.$enterFrom));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void adaptWallpaperBg(boolean z) {
        Integer commonBgRes;
        Integer wallPaperBgRes;
        View view = this.btnLayout;
        if (view != null) {
            Drawable drawable = null;
            if (z) {
                GroupAIAtState groupAIAtState = (GroupAIAtState) getMState();
                if (groupAIAtState != null && (wallPaperBgRes = groupAIAtState.getWallPaperBgRes()) != null) {
                    drawable = ContextCompat.getDrawable(getMHolderContext().getContext(), wallPaperBgRes.intValue());
                }
            } else {
                GroupAIAtState groupAIAtState2 = (GroupAIAtState) getMState();
                if (groupAIAtState2 != null && (commonBgRes = groupAIAtState2.getCommonBgRes()) != null) {
                    drawable = ContextCompat.getDrawable(getMHolderContext().getContext(), commonBgRes.intValue());
                }
            }
            view.setBackground(drawable);
        }
    }

    private final void onShow(String str) {
        String conversationId;
        Long lValueOf;
        Long lValueOf2;
        Map<String, C1705260uMr> map = C1705250uMq.LIZ;
        Message currentMessage = getCurrentMessage();
        if (currentMessage == null || (conversationId = currentMessage.getConversationId()) == null) {
            conversationId = "";
        }
        HashSet<String> hashSet = C1705250uMq.LIZ(conversationId).LJIIL;
        Message currentMessage2 = getCurrentMessage();
        if (currentMessage2 != null) {
            lValueOf = Long.valueOf(currentMessage2.getMsgId());
        } else {
            lValueOf = null;
        }
        if (hashSet.contains(C1749990vX0.LJ(lValueOf))) {
            return;
        }
        Message currentMessage3 = getCurrentMessage();
        if (currentMessage3 != null) {
            lValueOf2 = Long.valueOf(currentMessage3.getMsgId());
        } else {
            lValueOf2 = null;
        }
        hashSet.add(C1749990vX0.LJ(lValueOf2));
        IMGrowthAsyncExtKt.LIZ(EmptyCoroutineContext.INSTANCE, new C2431741(str, null));
    }

    public final Map<String, String> getCommonMobParams(String str, String str2) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("page_name", "chat");
        pairArr[1] = TuplesKt.to("enter_from", str2);
        pairArr[2] = TuplesKt.to("group_category", ConversationExtKt.LJJJIL(conversationLJII));
        String str3 = "";
        if (str == null) {
            str = "";
        }
        pairArr[3] = TuplesKt.to("conversation_id", str);
        pairArr[4] = TuplesKt.to("chat_type", ConversationExtKt.LJJLIIIJJIZ(conversationLJII));
        pairArr[5] = TuplesKt.to("group_user_cnt", String.valueOf(conversationLJII.getMemberCount()));
        String strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII);
        if (strLJJLIIIJLLLLLLLZ != null) {
            str3 = strLJJLIIIJLLLLLLLZ;
        }
        pairArr[6] = TuplesKt.to("group_create_type_new", str3);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((GroupAIAtState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(GroupAIAtState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.getShow()) {
            inflate();
            IMExtKt.LJI(getMMyView());
            showBtn(state.getEnterFrom());
            return;
        }
        hide();
    }
}
