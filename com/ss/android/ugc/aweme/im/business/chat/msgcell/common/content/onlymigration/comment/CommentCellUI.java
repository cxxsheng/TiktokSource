package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.comment;

import X.C05I4;
import X.C0FEA;
import X.C0FF8;
import X.C0FQE;
import X.C0MFG;
import X.C0MFH;
import X.C0MIN;
import X.C0MK5;
import X.C0MXR;
import X.C0MYS;
import X.C0MZ8;
import X.C1740710vI2;
import X.C1746200vQt;
import X.C1754620veT;
import X.C555440Ljf;
import X.C579200Mgt;
import X.InterfaceC1747250vSa;
import X.InterfaceC581950MlK;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.util.UriUtil;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.comment.CommentState;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.widget.EnableEndEllipsizeTextView;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CommentCellUI extends AbsCellUI<CommentState> {
    public CircleOptions circleOptions;
    public CommentContent content;
    public RemoteImageView coverView;
    public Message currentMessage;
    public boolean isSelfMessage;
    public C0MK5 itemData;
    public C0MIN textClickSpan;
    public EnableEndEllipsizeTextView titleView;
    public final int NAME_MAX_LENGTH = 4;
    public final String TAG = "CommentViewHolder";
    public String uid = "";
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final String getUid() {
        return this.uid;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    private final C0MK5 getItem() {
        C0MXR<?> c0mxr;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.comment.CommentData");
        return (C0MK5) c0mxr;
    }

    public final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(CommentCellLogic.class);
        }
        return null;
    }

    private final void setOnClickListener() {
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 24);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    public final void setUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uid = str;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    private final void obtainTextClickSpan(Context context) {
        int i;
        if (this.textClickSpan == null) {
            C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.isSelfMessage);
            if (c0mysLIZ != null) {
                i = c0mysLIZ.LJIIJJI;
            } else {
                i = R.color.__res_0x7f0601c4;
            }
            this.textClickSpan = new C0MIN(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
        }
    }

    private final void initViewRefs(View view) {
        this.coverView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tc8);
        this.titleView = (EnableEndEllipsizeTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vz6);
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.cornersRadius(C1740710vI2.LIZJ().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f07063f));
        this.circleOptions = builderNewBuilder.build();
    }

    private final void updateContentBg(Message message) {
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.isSelfMessage);
        View contentView = getMHolderContext().getContentView();
        if (contentView != null) {
            contentView.setBackgroundResource(c0mysLIZ.LJIIJ);
        }
        EnableEndEllipsizeTextView enableEndEllipsizeTextView = this.titleView;
        if (enableEndEllipsizeTextView != null) {
            enableEndEllipsizeTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(enableEndEllipsizeTextView.getContext(), c0mysLIZ.LJIIJJI));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        Context context = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        obtainTextClickSpan(context);
        View contentView = getMHolderContext().getContentView();
        if (contentView == null) {
            contentView = getItemView();
        }
        initViewRefs(contentView);
        setOnClickListener();
    }

    private final void bindInner(Message message) {
        CommentState mState = getMState();
        if (mState != null && !mState.getValidate$im_chatroom_base_release()) {
            EnableEndEllipsizeTextView enableEndEllipsizeTextView = this.titleView;
            if (enableEndEllipsizeTextView != null) {
                enableEndEllipsizeTextView.setText(C0FEA.LIZ(R.string.__res_0x7f113d38));
                return;
            }
            return;
        }
        if (this.isSelfMessage) {
            long jLJ = C1754620veT.LJ(message.getConversationId());
            String strLJIJI = ConversationExtKt.LJIJI(message.getConversationId());
            C0FF8 c0ff8 = new C0FF8();
            String strValueOf = String.valueOf(jLJ);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZ = strValueOf;
            userRequestParam.LIZIZ = strLJIJI;
            UserRequestParam userRequestParam2 = c0ff8.LIZ;
            userRequestParam2.LJ = "CommentViewHolder-bindUser";
            IMUserRepository.LJIILJJIL(userRequestParam2, new ALambdaS897S0100000_13(this, 251));
            return;
        }
        User userLIZIZ = C0FQE.LIZIZ();
        IMUser.Companion companion = IMUser.Companion;
        if (userLIZIZ == null) {
            userLIZIZ = new User();
        }
        bindUser(companion.fromUser(userLIZIZ));
    }

    public final void bindUser(IMUser iMUser) {
        String conversationId;
        if (iMUser == null) {
            iMUser = new IMUser();
        }
        SessionInfo mSessionInfo = getMSessionInfo();
        if (mSessionInfo == null || (conversationId = mSessionInfo.getConversationId()) == null) {
            conversationId = getCurrentMessage().getConversationId();
        }
        String strLJII = C579200Mgt.LJII("message.content.comment_reply", iMUser, conversationId);
        if (strLJII == null) {
            strLJII = "";
        } else if (strLJII.length() > this.NAME_MAX_LENGTH) {
            StringBuilder sb = StringBuilderCache.get();
            String strSubstring = strLJII.substring(0, this.NAME_MAX_LENGTH);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append("...");
            strLJII = StringBuilderCache.release(sb);
        }
        C0MIN c0min = this.textClickSpan;
        if (c0min != null) {
            c0min.b = iMUser.getUid();
        }
        Resources resources = C1740710vI2.LIZJ().getResources();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(resources.getString(R.string.__res_0x7f113b46));
        sb2.append(strLJII);
        String strRelease = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(resources.getString(R.string.__res_0x7f1144c2, strRelease));
        CommentContent commentContent = this.content;
        Intrinsics.checkNotNull(commentContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.CommentContent");
        sb3.append(commentContent.getComment());
        MessageViewHelper.LJIILLIIL(this.titleView, StringBuilderCache.release(sb3), strRelease, this.textClickSpan, new InterfaceC1747250vSa() { // from class: X.0MIL
            @Override // X.InterfaceC1747250vSa
            public final void LIZIZ() {
                String str;
                CommentState mState = this.LIZ.getMState();
                if (mState != null && !mState.getValidate$im_chatroom_base_release()) {
                    return;
                }
                if (this.LIZ.getCurrentMessage().getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
                    str = "group";
                } else {
                    str = "private";
                }
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                InterfaceC1754250vds legacy = platformAbility.getLegacy();
                Context context = this.LIZ.getItemView().getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                InterfaceC1754250vds legacy2 = platformAbility.getLegacy();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("aweme://aweme/detail/");
                CommentContent commentContent2 = this.LIZ.content;
                Intrinsics.checkNotNull(commentContent2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.CommentContent");
                sb4.append(commentContent2.getAwemeId());
                C0MIK c0mikLJJIJIIJIL = legacy2.LJJIJIIJIL(StringBuilderCache.release(sb4));
                c0mikLJJIJIIJIL.LIZ.LIZIZ("refer", "chat");
                c0mikLJJIJIIJIL.LIZ.LIZIZ("video_from", "from_chat");
                CommentContent commentContent3 = this.LIZ.content;
                Intrinsics.checkNotNull(commentContent3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.CommentContent");
                c0mikLJJIJIIJIL.LIZ.LIZIZ("cid", commentContent3.getCommentId());
                c0mikLJJIJIIJIL.LIZ.LIZIZ("extra_key_im_chat_type", str);
                legacy.LJJIL((Activity) context, c0mikLJJIJIIJIL.LIZIZ());
            }

            @Override // X.InterfaceC1747250vSa
            public final void LIZ(View widget) {
                String str;
                Intrinsics.checkNotNullParameter(widget, "widget");
                C1748700vUv c1748700vUv = C1748700vUv.LIZ;
                C0MIN c0min2 = this.LIZ.textClickSpan;
                if (c0min2 != null) {
                    str = c0min2.b;
                } else {
                    str = null;
                }
                C1748700vUv.LJ(c1748700vUv, str);
            }

            @Override // X.InterfaceC1747250vSa
            public final void onLongClick(View widget) {
                View contentView;
                Intrinsics.checkNotNullParameter(widget, "widget");
                InterfaceC581950MlK mHolderContext = this.LIZ.getMHolderContext();
                if (mHolderContext != null && (contentView = mHolderContext.getContentView()) != null) {
                    contentView.performLongClick();
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1947, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((CommentState) c05i4, i, (List<? extends Object>) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindState(CommentState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C0MK5 c0mk5;
        List<C1746200vQt> listLJIIJJI;
        C1746200vQt c1746200vQt;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        UrlModel coverUrl = null;
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C0MK5) {
            c0mk5 = (C0MK5) c0mxr;
        } else {
            c0mk5 = null;
        }
        this.itemData = c0mk5;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        this.uid = String.valueOf(getCurrentMessage().getSender());
        updateContentBg(getCurrentMessage());
        bindInner(getCurrentMessage());
        if (state.getValidate$im_chatroom_base_release()) {
            C0MK5 c0mk52 = this.itemData;
            if (c0mk52 != null && (listLJIIJJI = c0mk52.LJIIJJI()) != null && (c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI)) != null) {
                ImFrescoHelper.LJJJJ(this.coverView, this.circleOptions);
                ImFrescoHelper.LJIIIZ(c1746200vQt, this.coverView, null, null, null, false);
                return;
            }
            C555440Ljf c555440Ljf = new C555440Ljf(this.coverView);
            CommentContent commentContent = (CommentContent) getItem().LIZIZ;
            if (commentContent != null) {
                coverUrl = commentContent.getCoverUrl();
            }
            c555440Ljf.LIZ.setUrlModel(coverUrl);
            c555440Ljf.LIZ("cause_CommentViewHolder");
            CircleOptions circleOptions = this.circleOptions;
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJJ = circleOptions;
            ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
            return;
        }
        ImFrescoHelper.LJJJJ(this.coverView, this.circleOptions);
        RemoteImageView remoteImageView = this.coverView;
        if (remoteImageView == null) {
            return;
        }
        remoteImageView.setImageURI(UriUtil.getUriForResourceId(R.drawable.im_ic_rip_media_card));
    }
}
