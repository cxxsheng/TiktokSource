package com.ss.android.ugc.aweme.storytab.ui.holder;

import X.C2227308hI;
import X.C2253121D0p;
import X.InterfaceC2253341D1l;
import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout;
import com.ss.android.ugc.aweme.feed.model.UserItem;
import com.ss.android.ugc.aweme.social.relation.Story24BlurStruct;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class SocialStoryPreviewHolder extends RecyclerView.ViewHolder implements InterfaceC2253341D1l<UserItem> {
    public final Lazy a;
    public final Lazy b;
    public IDuxToastOperation c;

    @Override // X.InterfaceC2253341D1l
    public final void LJLJJL() {
    }

    @Override // X.InterfaceC2253341D1l
    public final RecyclerView.ViewHolder LLZZJLIL() {
        return this;
    }

    @Override // X.InterfaceC2253341D1l
    public final void onAttachedToWindow() {
    }

    @Override // X.InterfaceC2253341D1l
    public final void LLFFF(int i, UserItem userItem) {
        UrlModel cover;
        UserItem data = userItem;
        Intrinsics.checkNotNullParameter(data, "data");
        ImageView imageView = (ImageView) this.a.getValue();
        Story24BlurStruct story24BlurStructLIZIZ = data.LIZIZ();
        if (story24BlurStructLIZIZ != null) {
            cover = story24BlurStructLIZIZ.getCover();
        } else {
            cover = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f085cb0);
        lightenImageRequestBuilderLoad.intoImageView(imageView);
        lightenImageRequestBuilderLoad.display();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialStoryPreviewHolder(View view, C2253121D0p socialTabContext) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(view, 580));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(view, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE));
        this.b = lazy;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS40S0100000_2(this, 4086));
        FixedRatioFrameLayout fixedRatioFrameLayout = (FixedRatioFrameLayout) lazy.getValue();
        if (fixedRatioFrameLayout != null) {
            fixedRatioFrameLayout.setWhRatio(1.0f);
        }
    }
}
