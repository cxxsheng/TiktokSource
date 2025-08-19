package com.ss.android.ugc.aweme.following.ui.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.following.ui.adapter.CommonFollowingSearchAdapter;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;

/* loaded from: classes33.dex */
public final class CommonFollowingSearchAdapterViewHolderViewBinding implements Unbinder {
    public CommonFollowingSearchAdapter.ViewHolder LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        CommonFollowingSearchAdapter.ViewHolder viewHolder = this.LIZ;
        if (viewHolder != null) {
            this.LIZ = null;
            viewHolder.b = null;
            viewHolder.c = null;
            viewHolder.d = null;
            viewHolder.e = null;
            viewHolder.g = null;
            viewHolder.h = null;
            viewHolder.i = null;
            viewHolder.j = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public CommonFollowingSearchAdapterViewHolderViewBinding(CommonFollowingSearchAdapter.ViewHolder viewHolder, View view) {
        this.LIZ = viewHolder;
        viewHolder.b = (AvatarImageWithVerify) Utils.findOptionalViewAsType(view, R.id.iv_avatar, "field 'ivAvatar'", AvatarImageWithVerify.class);
        viewHolder.c = (TextView) Utils.findOptionalViewAsType(view, R.id._3pz_res_0x7f0ac0e0, "field 'txtUserName'", TextView.class);
        viewHolder.d = (TextView) Utils.findOptionalViewAsType(view, R.id.txt_desc, "field 'txtDesc'", TextView.class);
        viewHolder.e = (FollowUserButton) Utils.findOptionalViewAsType(view, R.id._3o9_res_0x7f0ac0c0, "field 'txtFollow'", FollowUserButton.class);
        viewHolder.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mxc);
        viewHolder.g = (ImageView) Utils.findOptionalViewAsType(view, R.id._4l4_res_0x7f0ac68f, "field 'activeStatus'", ImageView.class);
        viewHolder.h = (ImageView) Utils.findOptionalViewAsType(view, R.id.lnb, "field 'imgVerify'", ImageView.class);
        viewHolder.i = (ImageView) Utils.findOptionalViewAsType(view, R.id.n3t, "field 'mMoreOptionImageView'", ImageView.class);
        viewHolder.j = (RelativeLayout) Utils.findOptionalViewAsType(view, R.id.wcl, "field 'mMoreOptionImageViewWrapper'", RelativeLayout.class);
        viewHolder.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root_layout);
    }
}
