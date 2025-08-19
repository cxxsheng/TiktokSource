package com.ss.android.ugc.aweme.im.business.chat.feature.publish.check;

import X.AbstractC1832320xfn;
import Y.ACListenerS51S1000000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupMsgPublishCheckItemBlock extends AbstractC1832320xfn<GroupMsgPublishCheckItemBlock> {
    public final ValidateResult s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10473t;
    public final Lazy u;
    public final Lazy v;

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final ViewGroup.MarginLayoutParams LJIILIIL() {
        return new ViewGroup.MarginLayoutParams(-1, UExKt.LIZIZ(52));
    }

    public final DuxTextView LJJIIJZLJL() {
        return (DuxTextView) this.u.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void LJIIJJI() {
        ValidateResult validateResult = this.s;
        ((TextView) this.f10473t.getValue()).setText("");
        ViewExtensionsKt.makeGone(LJJIIJZLJL());
        ViewExtensionsKt.makeGone((View) this.v.getValue());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILJJIL(), null);
        ((TextView) this.f10473t.getValue()).setText(validateResult.LIZLLL());
        if (Intrinsics.areEqual(validateResult.LIZIZ(), Boolean.TRUE)) {
            ViewExtensionsKt.LJIIIIZZ((View) this.v.getValue());
            ViewExtensionsKt.makeGone(LJJIIJZLJL());
            LJJIIJZLJL().setText("");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJIIJZLJL(), null);
            return;
        }
        if (validateResult.LIZ() != null) {
            ViewExtensionsKt.makeGone((View) this.v.getValue());
            ViewExtensionsKt.LJIIIIZZ(LJJIIJZLJL());
            LJJIIJZLJL().setText(validateResult.LIZ().LIZ());
            String strLIZIZ = validateResult.LIZ().LIZIZ();
            if (!StringExtKt.isNotNullOrEmpty(strLIZIZ)) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJIIJZLJL(), new ACListenerS51S1000000_2(strLIZIZ, 0));
            return;
        }
        ViewExtensionsKt.makeGone((View) this.v.getValue());
        ViewExtensionsKt.makeGone(LJJIIJZLJL());
        LJJIIJZLJL().setText("");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJIIJZLJL(), null);
    }

    public GroupMsgPublishCheckItemBlock(ValidateResult data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.s = data;
        this.f10473t = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 274));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 272));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 273));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final View LJIIZILJ(Context context, ViewGroup.MarginLayoutParams layoutConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1649, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }
}
