package com.ss.android.ugc.aweme.emoji.store.view;

import X.InterfaceC1642106Oi;
import Y.ACListenerS41S0100000_3;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class EmojiMoreDialog extends EmojiBottomSheetDialog {
    public DmtTextView addTv;
    public DmtTextView cancelTv;
    public DmtTextView forwardTv;
    public final Boolean isAdd;
    public final InterfaceC1642106Oi listener;

    @Override // com.ss.android.ugc.aweme.emoji.store.view.EmojiBottomSheetDialog
    public int getLayouId() {
        return R.layout.__res_0x7f0d0f87;
    }

    @Override // com.ss.android.ugc.aweme.emoji.store.view.EmojiBottomSheetDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final InterfaceC1642106Oi getListener() {
        return this.listener;
    }

    public final Boolean isAdd() {
        return this.isAdd;
    }

    @Override // com.ss.android.ugc.aweme.emoji.store.view.EmojiBottomSheetDialog
    public void initView() {
        this.addTv = (DmtTextView) findViewById(R.id._6v_res_0x7f0a0576);
        this.forwardTv = (DmtTextView) findViewById(R.id.jie);
        this.cancelTv = (DmtTextView) findViewById(R.id.bz6);
        if (Intrinsics.areEqual(this.isAdd, Boolean.TRUE)) {
            DmtTextView dmtTextView = this.addTv;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(8);
            }
        } else {
            DmtTextView dmtTextView2 = this.addTv;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(0);
            }
        }
        DmtTextView dmtTextView3 = this.addTv;
        if (dmtTextView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView3, new ACListenerS41S0100000_3(this, 321));
        }
        DmtTextView dmtTextView4 = this.forwardTv;
        if (dmtTextView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView4, new ACListenerS41S0100000_3(this, 322));
        }
        DmtTextView dmtTextView5 = this.cancelTv;
        if (dmtTextView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView5, new ACListenerS41S0100000_3(this, 323));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiMoreDialog(Context context, Boolean bool, InterfaceC1642106Oi listener) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.isAdd = bool;
        this.listener = listener;
    }
}
