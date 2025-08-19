package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class MsgSelectBoxCellUI extends AbsCellUI<MsgSelectBoxState> {
    public ImageView mSelectMsgCheckBox;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c9o;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
        ImageView imageView = this.mSelectMsgCheckBox;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSelectMsgCheckBox");
            imageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2400));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ImageView imageView = new ImageView(context);
        this.mSelectMsgCheckBox = imageView;
        return imageView;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((MsgSelectBoxState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(MsgSelectBoxState state, int i, List<? extends Object> payloads) {
        int i2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        ImageView imageView = null;
        if (state.getShow()) {
            ImageView imageView2 = this.mSelectMsgCheckBox;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSelectMsgCheckBox");
                imageView2 = null;
            }
            imageView2.setVisibility(0);
            ImageView imageView3 = this.mSelectMsgCheckBox;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSelectMsgCheckBox");
                imageView3 = null;
            }
            if (state.isSelected()) {
                i2 = R.drawable.im_ic_im_select_msg_checked;
            } else {
                i2 = R.drawable.im_ic_im_select_msg_unchecked;
            }
            imageView3.setImageResource(i2);
            ImageView imageView4 = this.mSelectMsgCheckBox;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSelectMsgCheckBox");
                imageView4 = null;
            }
            ViewGroup.LayoutParams layoutParams = imageView4.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams != null) {
                    marginLayoutParams.topMargin = state.getTopMargin();
                }
            } else {
                marginLayoutParams = null;
            }
            ImageView imageView5 = this.mSelectMsgCheckBox;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSelectMsgCheckBox");
            } else {
                imageView = imageView5;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, marginLayoutParams);
            return;
        }
        ImageView imageView6 = this.mSelectMsgCheckBox;
        if (imageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSelectMsgCheckBox");
        } else {
            imageView = imageView6;
        }
        imageView.setVisibility(8);
    }
}
