package com.ss.android.ugc.aweme.emoji.store.view;

import X.InterfaceC1642706Oo;
import Y.ACListenerS41S0100000_3;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class EmojiBottomSheetDeleteDialog extends EmojiBottomSheetDialog {
    public DmtTextView cancelTv;
    public DmtTextView confirmTv;
    public InterfaceC1642706Oo listener;

    @Override // com.ss.android.ugc.aweme.emoji.store.view.EmojiBottomSheetDialog
    public int getLayouId() {
        return R.layout.__res_0x7f0d0f67;
    }

    @Override // com.ss.android.ugc.aweme.emoji.store.view.EmojiBottomSheetDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final InterfaceC1642706Oo getListener() {
        return this.listener;
    }

    @Override // com.ss.android.ugc.aweme.emoji.store.view.EmojiBottomSheetDialog
    public void initView() {
        this.confirmTv = (DmtTextView) findViewById(R.id.edp);
        this.cancelTv = (DmtTextView) findViewById(R.id.bz6);
        DmtTextView dmtTextView = this.confirmTv;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS41S0100000_3(this, 319));
        }
        DmtTextView dmtTextView2 = this.cancelTv;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS41S0100000_3(this, 320));
        }
    }

    public final void setListener(InterfaceC1642706Oo interfaceC1642706Oo) {
        Intrinsics.checkNotNullParameter(interfaceC1642706Oo, "<set-?>");
        this.listener = interfaceC1642706Oo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiBottomSheetDeleteDialog(Context context, InterfaceC1642706Oo listener) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }
}
