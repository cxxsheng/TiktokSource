package com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share;

import X.ViewOnClickListenerC2244461CmH;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes44.dex */
public final class a extends BaseAdapter {
    public final List<User> x = new ArrayList();
    public final List<IMUser> y = new ArrayList();
    public final SharePackage z;

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return ((ArrayList) this.y).size() + ((ArrayList) this.x).size() + 2;
    }

    public a(SharePackage sharePackage) {
        this.z = sharePackage;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (i == 0) {
            return 0;
        }
        if (i > 0) {
            if (i < ((ArrayList) this.y).size() + 1) {
                return 1;
            }
            if (i == ((ArrayList) this.y).size() + 1) {
                return 2;
            }
            return 3;
        }
        return 3;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        if (i == 0) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e06, viewGroup, false);
            return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.1CmE
            };
        }
        if (i == 1) {
            return new ViewOnClickListenerC2244461CmH(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e07, viewGroup, false), 1, this.z);
        }
        if (i == 2) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e05, viewGroup, false);
            return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.1CmE
            };
        }
        return new ViewOnClickListenerC2244461CmH(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e07, viewGroup, false), 3, this.z);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (i == 0) {
            viewHolder.getClass();
            return;
        }
        if (i > 0) {
            if (i < ((ArrayList) this.y).size() + 1) {
                ViewOnClickListenerC2244461CmH viewOnClickListenerC2244461CmH = (ViewOnClickListenerC2244461CmH) viewHolder;
                IMUser iMUser = (IMUser) ((ArrayList) this.y).get(i - 1);
                viewOnClickListenerC2244461CmH.getClass();
                UrlModel avatarThumb = iMUser.getAvatarThumb();
                viewOnClickListenerC2244461CmH.h = iMUser.getUid();
                viewOnClickListenerC2244461CmH.h2();
                viewOnClickListenerC2244461CmH.g = iMUser;
                viewOnClickListenerC2244461CmH.k = false;
                if (avatarThumb != null && avatarThumb.getUrlList() != null && avatarThumb.getUrlList().size() != 0) {
                    FrescoHelper.LJIIJJI(avatarThumb, viewOnClickListenerC2244461CmH.a);
                } else {
                    FrescoHelper.bindDrawableResource(viewOnClickListenerC2244461CmH.a, R.drawable.ic_img_signin_defaultavatar);
                }
                viewOnClickListenerC2244461CmH.b.setText(iMUser.getDisplayName());
                if (viewOnClickListenerC2244461CmH.f != 1) {
                    return;
                }
                viewOnClickListenerC2244461CmH.c.setVisibility(8);
                return;
            }
            if (i == ((ArrayList) this.y).size() + 1) {
                viewHolder.getClass();
                return;
            }
        }
        int size = i - (((ArrayList) this.y).size() + 2);
        if (size < 0 || size > ((ArrayList) this.x).size()) {
            return;
        }
        ViewOnClickListenerC2244461CmH viewOnClickListenerC2244461CmH2 = (ViewOnClickListenerC2244461CmH) viewHolder;
        User user = (User) ((ArrayList) this.x).get(size);
        viewOnClickListenerC2244461CmH2.getClass();
        if (user == null) {
            return;
        }
        UrlModel avatarThumb2 = user.getAvatarThumb();
        viewOnClickListenerC2244461CmH2.h = user.getUid();
        viewOnClickListenerC2244461CmH2.i = user.getSecUid();
        viewOnClickListenerC2244461CmH2.h2();
        viewOnClickListenerC2244461CmH2.g = IMUser.fromUser(user);
        viewOnClickListenerC2244461CmH2.k = true;
        if (avatarThumb2 != null && !CollectionUtils.isEmpty(avatarThumb2.getUrlList())) {
            FrescoHelper.LJIIJJI(avatarThumb2, viewOnClickListenerC2244461CmH2.a);
        } else {
            FrescoHelper.bindDrawableResource(viewOnClickListenerC2244461CmH2.a, R.drawable.ic_img_signin_defaultavatar);
        }
        viewOnClickListenerC2244461CmH2.b.setText(user.getNickname());
        if (viewOnClickListenerC2244461CmH2.f != 3) {
            return;
        }
        viewOnClickListenerC2244461CmH2.c.setVisibility(0);
        viewOnClickListenerC2244461CmH2.c.setText(user.getRecommendReason());
    }
}
