package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.voice;

import X.C1723670uqY;
import X.C2234501CQz;
import X.InterfaceC581890MlE;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.IMMsgSupportBubbleExp;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper;
import com.ss.android.ugc.aweme.im.setting.ImCellUseOpt2Settings;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class VoiceContainerUI extends AbsContainerUI implements Observer<ChatRoomState> {
    public LinearLayout rootContainer;
    public ConstraintLayout voiceAndTextContainer;
    public FrameLayout voiceToTextContainer;

    @Override // X.InterfaceC1710680uVb
    public int getContainerId() {
        ImCellUseOpt2Settings.LIZ();
        return R.id.c_b_res_0x7f0a1945;
    }

    public View getContainerView() {
        LinearLayout linearLayout = this.rootContainer;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            return null;
        }
        return linearLayout;
    }

    public final void resetItemViewLayoutParams() {
        ConstraintLayout constraintLayout;
        if (IMMsgSupportBubbleExp.LIZIZ() && (constraintLayout = this.voiceAndTextContainer) != null) {
            constraintLayout.setPadding(0, 0, 0, 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public void unBind() {
        Context context;
        ChatRoomStateServiceLogic chatRoomStateServiceLogic;
        super.unBind();
        FrameLayout frameLayout = this.voiceToTextContainer;
        if (frameLayout != null && (context = frameLayout.getContext()) != null && (chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(context, ChatRoomStateServiceLogic.class, RipsScene.ChatRoom)) != null) {
            chatRoomStateServiceLogic.LJIJJLI(this);
        }
    }

    public final Pair<Integer, Integer> getContentLayout() {
        int width;
        ConstraintLayout constraintLayout = this.voiceAndTextContainer;
        int height = 0;
        if (constraintLayout != null) {
            width = constraintLayout.getWidth();
        } else {
            width = 0;
        }
        Integer numValueOf = Integer.valueOf(width);
        ConstraintLayout constraintLayout2 = this.voiceAndTextContainer;
        if (constraintLayout2 != null) {
            height = constraintLayout2.getHeight();
        }
        return new Pair<>(numValueOf, Integer.valueOf(height));
    }

    public final Rect getPaddingInfo() {
        int paddingLeft;
        int paddingTop;
        int paddingRight;
        ConstraintLayout constraintLayout = this.voiceAndTextContainer;
        int paddingBottom = 0;
        if (constraintLayout != null) {
            paddingLeft = constraintLayout.getPaddingLeft();
        } else {
            paddingLeft = 0;
        }
        ConstraintLayout constraintLayout2 = this.voiceAndTextContainer;
        if (constraintLayout2 != null) {
            paddingTop = constraintLayout2.getPaddingTop();
        } else {
            paddingTop = 0;
        }
        ConstraintLayout constraintLayout3 = this.voiceAndTextContainer;
        if (constraintLayout3 != null) {
            paddingRight = constraintLayout3.getPaddingRight();
        } else {
            paddingRight = 0;
        }
        ConstraintLayout constraintLayout4 = this.voiceAndTextContainer;
        if (constraintLayout4 != null) {
            paddingBottom = constraintLayout4.getPaddingBottom();
        }
        return new Rect(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(ChatRoomState chatRoomState) {
        int i;
        FrameLayout frameLayout = this.voiceToTextContainer;
        if (frameLayout != null) {
            if (chatRoomState == ChatRoomState.NORMAL) {
                i = 0;
            } else {
                i = 8;
            }
            frameLayout.setVisibility(i);
        }
    }

    private final void renderBubble(InterfaceC581890MlE interfaceC581890MlE) {
        Message messageLIZLLL = interfaceC581890MlE.LIZLLL();
        String strLJFF = ChatBubbleHelper.LJFF(messageLIZLLL);
        if (strLJFF != null && strLJFF.length() != 0 && messageLIZLLL != null) {
            boolean zIsSelf = messageLIZLLL.isSelf();
            ConstraintLayout constraintLayout = this.voiceAndTextContainer;
            if (constraintLayout != null) {
                ChatBubbleHelper.LJIILJJIL(constraintLayout, ChatBubbleHelper.LJII(messageLIZLLL), new ALambdaS950S0100000_13(this, 20), zIsSelf);
            }
        }
    }

    public final void changeContentLayout(int i, int i2) {
        ViewGroup.LayoutParams layoutParams;
        ConstraintLayout constraintLayout = this.voiceAndTextContainer;
        if (constraintLayout != null) {
            layoutParams = constraintLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = i;
                layoutParams.height = i2;
            }
        } else {
            layoutParams = null;
        }
        ConstraintLayout constraintLayout2 = this.voiceAndTextContainer;
        if (constraintLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, layoutParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public View onCreateView(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d1989, parent, false, -1);
        Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewLIZIZ;
        this.rootContainer = linearLayout;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            return null;
        }
        return linearLayout;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public void onViewCreated(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.voiceAndTextContainer = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._4yk_res_0x7f0ac887);
        this.voiceToTextContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.joo);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public void onBindState(InterfaceC581890MlE state, int i) {
        Context context;
        ChatRoomStateServiceLogic chatRoomStateServiceLogic;
        Intrinsics.checkNotNullParameter(state, "state");
        resetItemViewLayoutParams();
        if (state.isWallpaperFinalSet()) {
            ConstraintLayout constraintLayout = this.voiceAndTextContainer;
            if (constraintLayout != null) {
                constraintLayout.setBackgroundResource(R.drawable.im_bg_msg_card_wallpaper_mask);
            }
            C1723670uqY c1723670uqY = ABIMExperienceOptPart1.LIZ;
            ABIMExperienceOptPart1.LJIJ(this.voiceAndTextContainer);
        } else {
            ConstraintLayout constraintLayout2 = this.voiceAndTextContainer;
            if (constraintLayout2 != null) {
                constraintLayout2.setBackgroundResource(0);
            }
        }
        renderBubble(state);
        FrameLayout frameLayout = this.voiceToTextContainer;
        if (frameLayout != null && (context = frameLayout.getContext()) != null && (chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(context, ChatRoomStateServiceLogic.class, RipsScene.ChatRoom)) != null) {
            chatRoomStateServiceLogic.LJIILLIIL(this);
        }
    }
}
