package com.ss.android.ugc.aweme.im.business.chat.feature.topmsgdeprecated;

import X.C0BDN;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1848800y6N;
import X.C20433414qf;
import X.C575160MaN;
import Y.AUListenerS218S0100000_34;
import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.aggregationbar.AggregationBarLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.aggregationbar.AggregationBarUIApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.group.GroupChatListApi;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

@Deprecated(message = "辐条闭环基建实验(新容器+新链路)，已迁移至新架构，全量后删除")
/* loaded from: classes29.dex */
public final class TopMsgViewHolder {
    public final LinearLayout LIZ;
    public final C0BDN LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public GroupChatListApi LJFF;
    public AggregationBarUIApi LJI;
    public AggregationBarLogicApi LJII;
    public Message LJIIIIZZ;

    public final TextView LIZJ() {
        Object value = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final TextView LIZLLL() {
        Object value = this.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final void LJFF(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = LIZJ().getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.setMarginEnd((int) UIUtils.dip2Px(C1740710vI2.LIZJ(), i));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LIZJ(), marginLayoutParams);
        }
    }

    public final void LIZIZ(final boolean z) {
        int i;
        final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LIZLLL().getContext(), R.color.__res_0x7f060280);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LIZLLL().getContext(), R.color.__res_0x7f060156);
        if (z) {
            i = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
        } else {
            i = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
        }
        ValueAnimator valueAnimatorOfObject = ObjectAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i), Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
        valueAnimatorOfObject.setDuration(200L);
        valueAnimatorOfObject.addUpdateListener(new AUListenerS218S0100000_34(this, 6));
        Intrinsics.checkNotNull(valueAnimatorOfObject);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfObject, new Animator.AnimatorListener() { // from class: X.0vc2
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                this.a.LIZLLL().setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                int i2;
                int i3;
                Intrinsics.checkNotNullParameter(animator, "animator");
                TextView textViewLIZLLL = this.a.LIZLLL();
                Context contextLIZJ = C1740710vI2.LIZJ();
                if (z) {
                    i2 = R.string.__res_0x7f114889;
                } else {
                    i2 = R.string.__res_0x7f11487f;
                }
                textViewLIZLLL.setText(contextLIZJ.getString(i2));
                if (z) {
                    i3 = 80;
                } else {
                    i3 = 54;
                }
                this.a.LJFF(i3);
            }
        });
        valueAnimatorOfObject.start();
    }

    public final void LJ(boolean z) {
        String conversationId;
        Integer numValueOf;
        String str;
        String str2;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        Message message = this.LJIIIIZZ;
        Long lValueOf = null;
        if (message != null) {
            conversationId = message.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        if (conversationLJII == null) {
            return;
        }
        Member member = conversationLJII.getMember();
        if (member != null) {
            numValueOf = Integer.valueOf(member.getRole());
        } else {
            numValueOf = null;
        }
        int value = GroupRole.OWNER.getValue();
        if (numValueOf != null && numValueOf.intValue() == value) {
            str = "owner";
        } else {
            int value2 = GroupRole.MANAGER.getValue();
            if (numValueOf != null && numValueOf.intValue() == value2) {
                str = "manager";
            } else {
                str = "member";
            }
        }
        if (z) {
            str2 = "close";
        } else {
            str2 = "read";
        }
        ConversationCoreInfo coreInfo = conversationLJII.getCoreInfo();
        if (coreInfo != null) {
            lValueOf = Long.valueOf(coreInfo.getOwner());
        }
        String strValueOf = String.valueOf(lValueOf);
        String conversationId2 = conversationLJII.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
        C1848800y6N.LJIL(strValueOf, conversationId2, "top_message", str2, ConversationExtKt.LJJJLZIJ(conversationLJII), str, null, null, null, null, null);
    }

    public TopMsgViewHolder(LinearLayout itemView, C0BDN clickInterceptor) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(clickInterceptor, "clickInterceptor");
        this.LIZ = itemView;
        this.LIZIZ = clickInterceptor;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 385));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 384));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 386));
    }

    public final void LIZ(String str, boolean z) {
        int i;
        Drawable drawableMutate;
        if (C575160MaN.LIZIZ(str) && z) {
            LIZLLL().setVisibility(0);
            Drawable background = LIZLLL().getBackground();
            if (background != null && (drawableMutate = background.mutate()) != null) {
                drawableMutate.setAlpha(255);
            }
            LIZLLL().setText(C1740710vI2.LIZJ().getString(R.string.__res_0x7f11487f));
            LIZLLL().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LIZLLL().getContext(), R.color.__res_0x7f060280));
            i = 54;
        } else {
            LIZLLL().setVisibility(8);
            i = 16;
        }
        LJFF(i);
    }

    public final void LJI(float f, int i) {
        if (this.LIZ.getVisibility() == 0) {
            LIZLLL().setAlpha(f);
            if (f == 0.0f && LIZLLL().getVisibility() != 8) {
                LIZLLL().setVisibility(8);
            }
            if (f > 0.0f && LIZLLL().getVisibility() != 0) {
                LIZLLL().setVisibility(0);
            }
            LJFF(i);
        }
    }
}
