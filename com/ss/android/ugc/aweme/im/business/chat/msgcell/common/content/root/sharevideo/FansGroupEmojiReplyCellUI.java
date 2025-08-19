package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo;

import X.C05I4;
import Y.ACListenerS7S0101000_2;
import Y.AUListenerS198S0100000_13;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class FansGroupEmojiReplyCellUI extends AbsCellUI<FansGroupEmojiReplyState> {
    public final List<RemoteImageView> emojiList = new ArrayList();
    public ViewStub mStub;
    public View mView;
    public DmtTextView titleTv;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.v1k;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710750uVi
    public boolean isContentCell() {
        return true;
    }

    private final void hideEmojiPanel(final View view) {
        if (view == null) {
            return;
        }
        if (view.getVisibility() == 8) {
            view.setVisibility(8);
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt((int) UIUtils.dip2Px(view.getContext(), 58.0f), 0);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS198S0100000_13(view, 11));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.07o1
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view.setVisibility(8);
            }
        });
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.start();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ViewStub viewStub = new ViewStub(context);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d1bec);
        this.mStub = viewStub;
        return viewStub;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((FansGroupEmojiReplyState) c05i4, i, (List<? extends Object>) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindState(FansGroupEmojiReplyState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FansGroupEmojiReplyCell onBindState pos = ");
        sb.append(i);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (state.getShow() && state.getEmojiList().size() == 3) {
            DmtTextView dmtTextView = null;
            if (this.emojiList.isEmpty()) {
                ViewStub viewStub = this.mStub;
                if (viewStub == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mStub");
                    viewStub = null;
                }
                View viewInflate = viewStub.inflate();
                this.mView = viewInflate;
                List<RemoteImageView> list = this.emojiList;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iad);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                list.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                List<RemoteImageView> list2 = this.emojiList;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iae);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                list2.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                List<RemoteImageView> list3 = this.emojiList;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iaf);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                list3.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.hmo);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                this.titleTv = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            }
            int i2 = 0;
            do {
                EmojiServiceProxy.get().getSmartAdapter().bindBaseEmoji(this.emojiList.get(i2), state.getEmojiList().get(i2));
                this.emojiList.get(i2).setBackgroundResource(state.getBgRes());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.emojiList.get(i2), new ACListenerS7S0101000_2(i2, state, 31));
                i2++;
            } while (i2 < 3);
            DmtTextView dmtTextView2 = this.titleTv;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleTv");
            } else {
                dmtTextView = dmtTextView2;
            }
            dmtTextView.setText(getMHolderContext().getContext().getString(R.string.__res_0x7f113b8d));
            View view = this.mView;
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        hideEmojiPanel(this.mView);
    }
}
