package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.videoupdatetips;

import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MIK;
import X.C0MXR;
import X.C0MYS;
import X.C0MZ8;
import X.C1740710vI2;
import X.C555440Ljf;
import X.C570860MKj;
import X.InterfaceC1754250vds;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.update.VideoUpdateTipsContent;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.views.InterceptTouchFrameLayout;
import java.util.List;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class VideoUpdateTipsCellUI extends AbsCellUI<VideoUpdateTipsState> implements Observer<ChatRoomState> {
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public CircleOptions circleOptions;
    public VideoUpdateTipsContent content;
    public TextView contentTv;
    public RemoteImageView coverIv;
    public View coverTipsV;
    public Message currentMessage;
    public boolean isSelfMessage;
    public C570860MKj itemData;
    public TextView titleTv;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.hng;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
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

    public final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(VideoUpdateTipsCellLogic.class);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(getMHolderContext().getContext(), ChatRoomStateServiceLogic.class, RipsScene.ChatRoom);
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIJJLI(this);
        }
    }

    private final void setOnClickListener() {
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 54);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(ChatRoomState t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        onChatRoomStateChange(t2);
    }

    private final void onChatRoomStateChange(ChatRoomState chatRoomState) {
        InterceptTouchFrameLayout interceptTouchFrameLayout;
        boolean z;
        View mMyView = getMMyView();
        if ((mMyView instanceof InterceptTouchFrameLayout) && (interceptTouchFrameLayout = (InterceptTouchFrameLayout) mMyView) != null) {
            if (chatRoomState != ChatRoomState.NORMAL) {
                z = true;
            } else {
                z = false;
            }
            interceptTouchFrameLayout.setIntercept(z);
        }
    }

    private final void updateContentBg(Message message) {
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.isSelfMessage);
        View contentView = getMHolderContext().getContentView();
        if (contentView != null) {
            contentView.setBackgroundResource(c0mysLIZ.LJIIJ);
        }
        TextView textView = this.titleTv;
        if (textView != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), c0mysLIZ.LJIIJJI));
        }
        TextView textView2 = this.contentTv;
        if (textView2 != null) {
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView2.getContext(), c0mysLIZ.LJIIL));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.coverIv = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.fca);
        this.titleTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.vz6);
        this.contentTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.d_0_res_0x7f0a2066);
        this.coverTipsV = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.fde);
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.cornersRadius(C1740710vI2.LIZJ().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f07063f));
        this.circleOptions = builderNewBuilder.build();
        setOnClickListener();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19f2, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void enterDetailActivity(String str, String str2) {
        String str3;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            SessionInfo mSessionInfo = getMSessionInfo();
            if (mSessionInfo != null && mSessionInfo.getChatType() == 3) {
                str3 = "group";
            } else {
                str3 = "private";
            }
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1754250vds legacy = platformAbility.getLegacy();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://aweme/detail/");
            sb.append(str2);
            C0MIK c0mikLJJIJIIJIL = legacy.LJJIJIIJIL(StringBuilderCache.release(sb));
            c0mikLJJIJIIJIL.LIZ("refer", "chat");
            c0mikLJJIJIIJIL.LIZ.LIZIZ("video_from", "from_chat");
            c0mikLJJIJIIJIL.LIZ("extra_key_im_chat_type", str3);
            platformAbility.getLegacy().LJIIL(c0mikLJJIJIIJIL.LIZIZ());
            IMLog.i("im_video_play", "enter detail by enter method");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((VideoUpdateTipsState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(VideoUpdateTipsState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C570860MKj c570860MKj;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        UrlModel cover = null;
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C570860MKj) {
            c570860MKj = (C570860MKj) c0mxr;
        } else {
            c570860MKj = null;
        }
        this.itemData = c570860MKj;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        updateContentBg(getCurrentMessage());
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(getMHolderContext().getContext(), ChatRoomStateServiceLogic.class, RipsScene.ChatRoom);
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(this);
        }
        VideoUpdateTipsContent videoUpdateTipsContent = this.content;
        C555440Ljf c555440Ljf = new C555440Ljf(this.coverIv);
        if (videoUpdateTipsContent != null) {
            cover = videoUpdateTipsContent.getCover();
        }
        c555440Ljf.LIZ.setUrlModel(cover);
        c555440Ljf.LIZ.LJJ = this.circleOptions;
        c555440Ljf.LIZ("cause_VideoUpdateTipsViewHolder");
        if (videoUpdateTipsContent != null) {
            ImFrescoHelper.LJJIJIIJI(c555440Ljf.LIZ);
            String title = videoUpdateTipsContent.getTitle();
            if (title == null) {
                title = "";
            }
            if (TextUtils.isEmpty(title)) {
                TextView textView = this.titleTv;
                if (textView != null) {
                    textView.setText(C1740710vI2.LIZJ().getText(R.string.__res_0x7f113c8d));
                }
            } else {
                TextView textView2 = this.titleTv;
                if (textView2 != null) {
                    textView2.setText(title);
                }
            }
            View view = this.coverTipsV;
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }
}
