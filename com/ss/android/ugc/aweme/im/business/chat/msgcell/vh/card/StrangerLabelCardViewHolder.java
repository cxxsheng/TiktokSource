package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card;

import X.C08VL;
import X.C1866710yZG;
import X.C576850Md6;
import Y.ACListenerS40S0100000_2;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.StrangerLabelInfoContent;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.group.view.GroupTagLayout;
import com.ss.android.ugc.aweme.views.InterceptTouchRelativeLayout;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StrangerLabelCardViewHolder extends BasicViewHolder<C576850Md6> {
    public DmtTextView M4;
    public InterceptTouchRelativeLayout N4;
    public CircleImageView O4;
    public GroupTagLayout P4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1866710yZG.LJFF("show_chat_tag_profile", new HashMap());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        this.O4 = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.c3_);
        this.N4 = (InterceptTouchRelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.root_view);
        this.M4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zmn);
        ALambdaS897S0100000_13 aLambdaS897S0100000_13 = new ALambdaS897S0100000_13(this, 377);
        CircleImageView circleImageView = this.O4;
        if (circleImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(circleImageView, new ACListenerS40S0100000_2(aLambdaS897S0100000_13, (Function1<? super View, Unit>) 2434));
        }
        GroupTagLayout groupTagLayout = (GroupTagLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.u7x);
        this.P4 = groupTagLayout;
        if (groupTagLayout != null) {
            groupTagLayout.setLeftMargin(2.0f);
        }
        GroupTagLayout groupTagLayout2 = this.P4;
        if (groupTagLayout2 != null) {
            groupTagLayout2.setRightMargin(2.0f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StrangerLabelCardViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void L3(ChatRoomState chatRoomState) {
        boolean z;
        Intrinsics.checkNotNullParameter(chatRoomState, "chatRoomState");
        super.L3(chatRoomState);
        InterceptTouchRelativeLayout interceptTouchRelativeLayout = this.N4;
        if (interceptTouchRelativeLayout != null) {
            if (chatRoomState != ChatRoomState.NORMAL) {
                z = true;
            } else {
                z = false;
            }
            interceptTouchRelativeLayout.setIntercept(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        boolean z;
        GroupTagLayout groupTagLayout;
        GroupTagLayout groupTagLayout2;
        GroupTagLayout groupTagLayout3;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        StrangerLabelInfoContent strangerLabelInfoContent = (StrangerLabelInfoContent) item.LIZIZ;
        if (strangerLabelInfoContent != null) {
            GroupTagLayout groupTagLayout4 = this.P4;
            if (groupTagLayout4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(groupTagLayout4);
            }
            ImFrescoHelper.LIZ(this.O4, strangerLabelInfoContent.getAvatar(), "StrangerLabelCardViewHolder");
            DmtTextView dmtTextView = this.M4;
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
            if (z && (groupTagLayout3 = this.P4) != null) {
                String relationTag2 = strangerLabelInfoContent.getRelationTag();
                if (relationTag2 == null) {
                    relationTag2 = "";
                }
                groupTagLayout3.LIZIZ(new C08VL(relationTag2, R.color.__res_0x7f060103, R.drawable.im_user_label_bg, 1, 35, null));
            }
            if (strangerLabelInfoContent.getGender() > 0 && strangerLabelInfoContent.getAge() > 0) {
                if (strangerLabelInfoContent.getGender() == 1) {
                    GroupTagLayout groupTagLayout5 = this.P4;
                    if (groupTagLayout5 != null) {
                        groupTagLayout5.LIZIZ(new C08VL(1, Integer.valueOf(R.drawable.im_male), String.valueOf(strangerLabelInfoContent.getAge())));
                    }
                } else if (strangerLabelInfoContent.getGender() == 2) {
                    GroupTagLayout groupTagLayout6 = this.P4;
                    if (groupTagLayout6 != null) {
                        groupTagLayout6.LIZIZ(new C08VL(1, Integer.valueOf(R.drawable.im_female), String.valueOf(strangerLabelInfoContent.getAge())));
                    }
                } else {
                    GroupTagLayout groupTagLayout7 = this.P4;
                    if (groupTagLayout7 != null) {
                        groupTagLayout7.LIZ(String.valueOf(strangerLabelInfoContent.getAge()));
                    }
                }
            } else if (strangerLabelInfoContent.getAge() > 0) {
                GroupTagLayout groupTagLayout8 = this.P4;
                if (groupTagLayout8 != null) {
                    groupTagLayout8.LIZ(String.valueOf(strangerLabelInfoContent.getAge()));
                }
            } else if (strangerLabelInfoContent.getGender() > 0) {
                if (strangerLabelInfoContent.getGender() == 1) {
                    GroupTagLayout groupTagLayout9 = this.P4;
                    if (groupTagLayout9 != null) {
                        groupTagLayout9.LIZIZ(new C08VL(0, Integer.valueOf(R.drawable.im_male), ""));
                    }
                } else if (strangerLabelInfoContent.getGender() == 2 && (groupTagLayout = this.P4) != null) {
                    groupTagLayout.LIZIZ(new C08VL(0, Integer.valueOf(R.drawable.im_female), ""));
                }
            }
            String city = strangerLabelInfoContent.getCity();
            if (city != null && city.length() > 0 && (groupTagLayout2 = this.P4) != null) {
                String city2 = strangerLabelInfoContent.getCity();
                if (city2 != null) {
                    str = city2;
                }
                groupTagLayout2.LIZ(str);
            }
        }
    }
}
