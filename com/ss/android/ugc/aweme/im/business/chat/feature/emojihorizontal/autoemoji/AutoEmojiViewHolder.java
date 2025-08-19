package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji;

import X.C08TK;
import X.C1734760v8R;
import Y.ACListenerS26S0200000_13;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AutoEmojiViewHolder extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int e = 0;
    public final C08TK a;
    public final Lazy b;
    public C1734760v8R c;
    public AutoEmojiAdapter d;

    public final RemoteImageView h2() {
        return (RemoteImageView) this.b.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoEmojiViewHolder(View itemView, C08TK c08tk) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = c08tk;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(itemView, 288));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS26S0200000_13(itemView, this, 26));
    }
}
