package com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder;

import X.C1717240ugB;
import X.C1754270vdu;
import X.C581720Mkx;
import X.InterfaceC20555715Ou;
import Y.AUListenerS3S0102000_4;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommonLinkCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupAnnouncementContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupChainsContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LiveAdvancedNoticeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMiniAppContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder.OwnerMsgTextViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public class OwnerMsgTextViewHolder extends OwnerMsgBaseViewHolder {
    public static final Lazy<Integer> j = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(618));
    public final RecyclerView f;
    public final Lazy g;
    public final Lazy h;
    public int i;

    public final FrameLayout j2() {
        return (FrameLayout) this.h.getValue();
    }

    public final ImExpandableTextView k2() {
        return (ImExpandableTextView) this.g.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder.OwnerMsgBaseViewHolder
    public void h2(Message msg) {
        float f;
        long jLongValue;
        String announcement;
        String text;
        Intrinsics.checkNotNullParameter(msg, "msg");
        super.h2(msg);
        ImExpandableTextView imExpandableTextViewK2 = k2();
        if (C1717240ugB.LIZIZ(msg)) {
            f = 24.0f;
        } else {
            f = 15.0f;
        }
        imExpandableTextViewK2.setTextSize(f);
        Object contentObj = msg.getContentObj();
        BaseContent baseContent = null;
        if (contentObj == null) {
            contentObj = msg.getContentObj();
            if (contentObj == null) {
                contentObj = C1754270vdu.LIZIZ().LJLIL(msg, true);
            }
            if (!(contentObj instanceof BaseContent)) {
                contentObj = null;
            }
        }
        if (contentObj instanceof BaseContent) {
            baseContent = (BaseContent) contentObj;
        }
        if (baseContent instanceof TextContent) {
            if (msg.getMsgType() == 104) {
                text = this.itemView.getContext().getString(R.string.__res_0x7f1145ad);
            } else {
                text = ((TextContent) baseContent).getText();
            }
            k2().setOriginText(new SpannableString(EmojiViewHelper.LJIIIZ(this.itemView.getContext(), text, k2().getLineHeight(), "OwnerMsgTextViewHolder.bind", "chat_room_msg")));
            return;
        }
        if (baseContent instanceof GroupAnnouncementContent) {
            GroupAnnouncementContent groupAnnouncementContent = (GroupAnnouncementContent) baseContent;
            CommonLinkCardContent linkContent = groupAnnouncementContent.getLinkContent();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[群公告] ");
            if (linkContent != null) {
                announcement = linkContent.content;
            } else {
                announcement = groupAnnouncementContent.getAnnouncement();
            }
            sb.append(announcement);
            k2().setOriginText(new SpannableString(StringBuilderCache.release(sb)));
            return;
        }
        if (baseContent instanceof LiveAdvancedNoticeContent) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[直播公告] ");
            LiveAdvancedNoticeContent.Companion companion = LiveAdvancedNoticeContent.Companion;
            LiveAdvancedNoticeContent liveAdvancedNoticeContent = (LiveAdvancedNoticeContent) baseContent;
            Long scheduleTime = liveAdvancedNoticeContent.getScheduleTime();
            if (scheduleTime != null) {
                jLongValue = scheduleTime.longValue();
            } else {
                jLongValue = 0;
            }
            sb2.append(companion.toDisplayTime(Long.valueOf(jLongValue)));
            sb2.append(" \n");
            sb2.append(liveAdvancedNoticeContent.getContent());
            k2().setOriginText(new SpannableString(StringBuilderCache.release(sb2)));
            return;
        }
        if (baseContent instanceof GroupChainsContent) {
            k2().setOriginText(new SpannableString(C581720Mkx.LJFF((GroupChainsContent) baseContent)));
            return;
        }
        if (baseContent instanceof ShareMiniAppContent) {
            ImExpandableTextView imExpandableTextViewK22 = k2();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[小程序] ");
            sb3.append(((ShareMiniAppContent) baseContent).getTitle());
            imExpandableTextViewK22.setOriginText(new SpannableString(StringBuilderCache.release(sb3)));
            return;
        }
        String str = "";
        if (baseContent != null) {
            String strLJJI = C1754270vdu.LJI().LJJI(msg.getConversationId(), baseContent, msg);
            if (strLJJI != null) {
                str = strLJJI;
            }
            k2().setOriginText(new SpannableString(str));
            return;
        }
        k2().setOriginText(new SpannableString(""));
    }

    public final void i2(int i, boolean z) {
        if (this.i <= 0) {
            this.i = j2().getLayoutParams().height;
        }
        if (z && k2().getOriginTextHeight() > j.getValue().intValue()) {
            int i2 = this.i - i;
            RecyclerView recyclerView = this.f;
            if (recyclerView != null) {
                recyclerView.scrollBy(0, -i2);
            }
        }
        this.i = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OwnerMsgTextViewHolder(View view, RecyclerView recyclerView) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.f = recyclerView;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 593));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 592));
        this.i = -1;
        k2().setHeightChangeListener(new InterfaceC20555715Ou() { // from class: X.07ux
            @Override // X.InterfaceC20555715Ou
            public final void LIZ(int i, boolean z, final Function0 function0) {
                OwnerMsgTextViewHolder ownerMsgTextViewHolder = this.LIZ;
                if (z) {
                    int i2 = ownerMsgTextViewHolder.j2().getLayoutParams().height;
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i2, i);
                    valueAnimatorOfInt.setDuration(200L);
                    valueAnimatorOfInt.addUpdateListener(new AUListenerS3S0102000_4(ownerMsgTextViewHolder, i, i2, 0));
                    Intrinsics.checkNotNull(valueAnimatorOfInt);
                    Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: X.07uw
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
                        public final void onAnimationStart(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            Function0 function02 = function0;
                            if (function02 != null) {
                                function02.invoke();
                            }
                        }
                    };
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, animatorListener);
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, animatorListener);
                    valueAnimatorOfInt.start();
                    return;
                }
                ViewGroup.LayoutParams layoutParams = ownerMsgTextViewHolder.j2().getLayoutParams();
                layoutParams.height = i;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(ownerMsgTextViewHolder.j2(), layoutParams);
                if (function0 != null) {
                    function0.invoke();
                }
                ownerMsgTextViewHolder.i2(i, false);
            }
        });
        k2().setOutAreaClickListener(new ALambdaS897S0100000_13(this, 534));
    }
}
