package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.lightinteractivereply;

import X.C05I4;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CommentContentCellUI extends AbsCellUI<CommentContentState> {
    public DuxTextView commentTextView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.d_g;
    }

    private final void updateGravity(CommentContentState commentContentState) {
        DuxTextView duxTextView = this.commentTextView;
        DuxTextView duxTextView2 = null;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentTextView");
            duxTextView = null;
        }
        ViewGroup.LayoutParams layoutParams = duxTextView.getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            if (Intrinsics.areEqual(commentContentState.isSender(), Boolean.TRUE)) {
                ((LinearLayout.LayoutParams) layoutParams).gravity = 8388613;
            } else {
                ((LinearLayout.LayoutParams) layoutParams).gravity = 8388611;
            }
        }
        DuxTextView duxTextView3 = this.commentTextView;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentTextView");
        } else {
            duxTextView2 = duxTextView3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView2, layoutParams);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        this.commentTextView = duxTextView;
        duxTextView.setEllipsize(TextUtils.TruncateAt.END);
        DuxTextView duxTextView2 = this.commentTextView;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentTextView");
            duxTextView2 = null;
        }
        duxTextView2.setMaxLines(1);
        DuxTextView duxTextView3 = this.commentTextView;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentTextView");
            duxTextView3 = null;
        }
        duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
        DuxTextView duxTextView4 = this.commentTextView;
        if (duxTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentTextView");
            duxTextView4 = null;
        }
        duxTextView4.setTextSize(12.0f);
        DuxTextView duxTextView5 = this.commentTextView;
        if (duxTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentTextView");
            return null;
        }
        return duxTextView5;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((CommentContentState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(CommentContentState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        DuxTextView duxTextView = null;
        if (state.getComment() != null) {
            DuxTextView duxTextView2 = this.commentTextView;
            if (duxTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commentTextView");
                duxTextView2 = null;
            }
            ViewExtensionKt.LJI(duxTextView2);
            DuxTextView duxTextView3 = this.commentTextView;
            if (duxTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commentTextView");
                duxTextView3 = null;
            }
            duxTextView3.setText(state.getComment());
            DuxTextView duxTextView4 = this.commentTextView;
            if (duxTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commentTextView");
            } else {
                duxTextView = duxTextView4;
            }
            EmojiViewHelper.checkEmoji(duxTextView);
            updateGravity(state);
            return;
        }
        DuxTextView duxTextView5 = this.commentTextView;
        if (duxTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentTextView");
        } else {
            duxTextView = duxTextView5;
        }
        ViewExtensionKt.LJFF(duxTextView);
    }
}
