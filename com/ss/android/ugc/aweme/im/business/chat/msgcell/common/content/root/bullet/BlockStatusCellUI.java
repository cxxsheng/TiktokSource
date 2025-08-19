package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet;

import X.C05I4;
import X.InterfaceC1732500v4n;
import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class BlockStatusCellUI extends StubCellUI<BlockStatusState> implements InterfaceC1732500v4n {
    public LinearLayout blockMessageBtn;
    public ImageView blockMessageImageView;
    public TextView blockMessageTextView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.b04;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public int getStubLayoutRes() {
        return R.layout.__res_0x7f0d16a5;
    }

    public final LinearLayout getBlockMessageBtn() {
        return this.blockMessageBtn;
    }

    public final ImageView getBlockMessageImageView() {
        return this.blockMessageImageView;
    }

    public final TextView getBlockMessageTextView() {
        return this.blockMessageTextView;
    }

    @Override // X.InterfaceC1732500v4n
    public View getValidContent() {
        return getMMyView();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public void onStubViewCreated() {
        this.blockMessageBtn = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.b0__res_0x7f0a1134);
        this.blockMessageImageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.b0_);
        this.blockMessageTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.b0__res_0x7f0a1136);
        LinearLayout linearLayout = this.blockMessageBtn;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS40S0100000_2(this, 2423));
        }
    }

    public final void setBlockMessageBtn(LinearLayout linearLayout) {
        this.blockMessageBtn = linearLayout;
    }

    public final void setBlockMessageImageView(ImageView imageView) {
        this.blockMessageImageView = imageView;
    }

    public final void setBlockMessageTextView(TextView textView) {
        this.blockMessageTextView = textView;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((BlockStatusState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(BlockStatusState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.getShow()) {
            inflate();
            LinearLayout linearLayout = this.blockMessageBtn;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            ImageView imageView = this.blockMessageImageView;
            if (imageView != null) {
                imageView.setImageDrawable(state.getDrawable());
            }
            TextView textView = this.blockMessageTextView;
            if (textView != null) {
                textView.setText(state.getText());
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = this.blockMessageBtn;
        if (linearLayout2 == null) {
            return;
        }
        linearLayout2.setVisibility(8);
    }
}
