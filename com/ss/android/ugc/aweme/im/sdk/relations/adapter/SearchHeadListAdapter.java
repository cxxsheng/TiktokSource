package com.ss.android.ugc.aweme.im.sdk.relations.adapter;

import X.AbstractC396590Fa2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS630S0200000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class SearchHeadListAdapter extends BaseSelectListAdapter<IMContact> {
    public final Function3<? super Integer, ? super Integer, ? super View, Unit> F;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
    public final void LLLLZLLLI(AbstractC396590Fa2<IMContact> holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
    public final Function3<Integer, Integer, View, Unit> LLLZ() {
        return this.F;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SearchHeadListAdapter(LifecycleOwner owner, Function1<? super IMContact, Unit> function1) {
        super(owner);
        Intrinsics.checkNotNullParameter(owner, "owner");
        UIUtils.dip2Px((Context) owner, 16.0f);
        this.F = new ALambdaS630S0200000_8(this, (SearchHeadListAdapter) function1, (Function1<? super IMContact, Unit>) 7);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
    public final AbstractC396590Fa2 LLLZI(int i, final ViewGroup parent, LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(owner, "owner");
        return new AbstractC396590Fa2<IMContact>(parent) { // from class: X.0FZf
            /* JADX WARN: Illegal instructions before constructor call */
            {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a17, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, new ACListenerS40S0100000_2(this, 2864));
            }

            @Override // X.AbstractC396590Fa2
            public final void h2(int i2, Object obj, Object obj2) {
                IMContact item = (IMContact) obj;
                Intrinsics.checkNotNullParameter(item, "item");
                AvatarImageView avatarImageView = this.e;
                Intrinsics.checkNotNullExpressionValue(avatarImageView, "<get-mAvatarIv>(...)");
                C1749930vWu.LJII(avatarImageView, item);
                ImFrescoHelper.LIZ(this.e, item.getDisplayAvatar(), "SearchViewHolder");
                View view = this.c;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(item.getDisplayName());
                sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114ba5));
                view.setContentDescription(StringBuilderCache.release(sb));
            }
        };
    }
}
