package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.strangerbigcard;

import X.C05I4;
import X.C08VL;
import X.C1866710yZG;
import X.C576850Md6;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.StrangerLabelInfoContent;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.group.view.GroupTagLayout;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.views.InterceptTouchRelativeLayout;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StrangerLabelCardCellUI extends AbsCellUI<StrangerLabelCardState> implements Observer<ChatRoomState> {
    public CircleImageView avatarIv;
    public StrangerLabelInfoContent content;
    public Message currentMessage;
    public boolean isSelfMessage;
    public C576850Md6 itemData;
    public GroupTagLayout tagLayout;
    public DmtTextView userNameTv;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.hng;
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

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1866710yZG.LJFF("show_chat_tag_profile", new HashMap());
    }

    public final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(StrangerLabelCardCellLogic.class);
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

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(ChatRoomState t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        onChatRoomStateChange(t2);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    private final void onChatRoomStateChange(ChatRoomState chatRoomState) {
        InterceptTouchRelativeLayout interceptTouchRelativeLayout;
        boolean z;
        View mMyView = getMMyView();
        if ((mMyView instanceof InterceptTouchRelativeLayout) && (interceptTouchRelativeLayout = (InterceptTouchRelativeLayout) mMyView) != null) {
            if (chatRoomState != ChatRoomState.NORMAL) {
                z = true;
            } else {
                z = false;
            }
            interceptTouchRelativeLayout.setIntercept(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.avatarIv = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.c3_);
        this.userNameTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.zmn);
        ALambdaS897S0100000_13 aLambdaS897S0100000_13 = new ALambdaS897S0100000_13(this, 394);
        CircleImageView circleImageView = this.avatarIv;
        if (circleImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(circleImageView, new ACListenerS40S0100000_2(aLambdaS897S0100000_13, (Function1<? super View, Unit>) 2453));
        }
        GroupTagLayout groupTagLayout = (GroupTagLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.u7x);
        this.tagLayout = groupTagLayout;
        if (groupTagLayout != null) {
            groupTagLayout.setLeftMargin(2.0f);
        }
        GroupTagLayout groupTagLayout2 = this.tagLayout;
        if (groupTagLayout2 != null) {
            groupTagLayout2.setRightMargin(2.0f);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1c84, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((StrangerLabelCardState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(StrangerLabelCardState state, int i, List<? extends Object> payloads) {
        Object obj;
        boolean z;
        GroupTagLayout groupTagLayout;
        GroupTagLayout groupTagLayout2;
        GroupTagLayout groupTagLayout3;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        C576850Md6 c576850Md6 = null;
        if (cellInteractLIZ != null) {
            obj = cellInteractLIZ.b;
        } else {
            obj = null;
        }
        if (obj instanceof C576850Md6) {
            c576850Md6 = (C576850Md6) obj;
        }
        this.itemData = c576850Md6;
        Message msg$im_single_impl_release = state.getMsg$im_single_impl_release();
        Intrinsics.checkNotNull(msg$im_single_impl_release);
        setCurrentMessage(msg$im_single_impl_release);
        this.content = state.getContent$im_single_impl_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(getMHolderContext().getContext(), ChatRoomStateServiceLogic.class, RipsScene.ChatRoom);
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(this);
        }
        StrangerLabelInfoContent strangerLabelInfoContent = this.content;
        if (strangerLabelInfoContent != null) {
            GroupTagLayout groupTagLayout4 = this.tagLayout;
            if (groupTagLayout4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(groupTagLayout4);
            }
            ImFrescoHelper.LIZ(this.avatarIv, strangerLabelInfoContent.getAvatar(), "StrangerLabelCardViewHolder");
            DmtTextView dmtTextView = this.userNameTv;
            if (dmtTextView != null) {
                dmtTextView.setText(strangerLabelInfoContent.getNickname());
            }
            String relationTag = strangerLabelInfoContent.getRelationTag();
            if (relationTag != null && relationTag.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            String str = "";
            if (z && (groupTagLayout3 = this.tagLayout) != null) {
                String relationTag2 = strangerLabelInfoContent.getRelationTag();
                if (relationTag2 == null) {
                    relationTag2 = "";
                }
                groupTagLayout3.LIZIZ(new C08VL(relationTag2, R.color.__res_0x7f060103, R.drawable.im_user_label_bg, 1, 35, null));
            }
            if (strangerLabelInfoContent.getGender() > 0 && strangerLabelInfoContent.getAge() > 0) {
                if (strangerLabelInfoContent.getGender() == 1) {
                    GroupTagLayout groupTagLayout5 = this.tagLayout;
                    if (groupTagLayout5 != null) {
                        groupTagLayout5.LIZIZ(new C08VL(1, Integer.valueOf(R.drawable.im_male), String.valueOf(strangerLabelInfoContent.getAge())));
                    }
                } else if (strangerLabelInfoContent.getGender() == 2) {
                    GroupTagLayout groupTagLayout6 = this.tagLayout;
                    if (groupTagLayout6 != null) {
                        groupTagLayout6.LIZIZ(new C08VL(1, Integer.valueOf(R.drawable.im_female), String.valueOf(strangerLabelInfoContent.getAge())));
                    }
                } else {
                    GroupTagLayout groupTagLayout7 = this.tagLayout;
                    if (groupTagLayout7 != null) {
                        groupTagLayout7.LIZ(String.valueOf(strangerLabelInfoContent.getAge()));
                    }
                }
            } else if (strangerLabelInfoContent.getAge() > 0) {
                GroupTagLayout groupTagLayout8 = this.tagLayout;
                if (groupTagLayout8 != null) {
                    groupTagLayout8.LIZ(String.valueOf(strangerLabelInfoContent.getAge()));
                }
            } else if (strangerLabelInfoContent.getGender() > 0) {
                if (strangerLabelInfoContent.getGender() == 1) {
                    GroupTagLayout groupTagLayout9 = this.tagLayout;
                    if (groupTagLayout9 != null) {
                        groupTagLayout9.LIZIZ(new C08VL(0, Integer.valueOf(R.drawable.im_male), ""));
                    }
                } else if (strangerLabelInfoContent.getGender() == 2 && (groupTagLayout = this.tagLayout) != null) {
                    groupTagLayout.LIZIZ(new C08VL(0, Integer.valueOf(R.drawable.im_female), ""));
                }
            }
            String city = strangerLabelInfoContent.getCity();
            if (city != null && city.length() > 0 && (groupTagLayout2 = this.tagLayout) != null) {
                String city2 = strangerLabelInfoContent.getCity();
                if (city2 != null) {
                    str = city2;
                }
                groupTagLayout2.LIZ(str);
            }
        }
    }
}
