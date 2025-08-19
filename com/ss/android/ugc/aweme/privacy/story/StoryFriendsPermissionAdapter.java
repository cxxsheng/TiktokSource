package com.ss.android.ugc.aweme.privacy.story;

import X.C097Q;
import X.C1388705Ow;
import X.InterfaceC1082820eAv;
import X.InterfaceC781030Ude;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.privacy.model.PermissionDialogConfig;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS996S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class StoryFriendsPermissionAdapter extends BaseAdapter<C097Q> {
    public final Function3<Integer, C097Q, Boolean, Unit> A;
    public final Fragment x;
    public final PermissionDialogConfig y;
    public final Map<String, Boolean> z;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
        boolean z;
        Fragment fragment = this.x;
        PermissionDialogConfig permissionDialogConfig = this.y;
        if (permissionDialogConfig != null) {
            z = permissionDialogConfig.LJIILJJIL;
        } else {
            z = true;
        }
        return new C1388705Ow(fragment, viewGroup, z, this.z, new ALambdaS996S0100000_8(this, 21));
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        final C1388705Ow c1388705Ow;
        int i2;
        String str;
        IMUser iMUser;
        ActiveStatusViewHolderHolder activeStatusViewHolderHolderLIZIZ;
        IImUserActiveService userActiveStatusService;
        final C097Q c097q = (C097Q) this.mItems.get(i);
        UrlModel avatarThumb = null;
        if ((viewHolder instanceof C1388705Ow) && (c1388705Ow = (C1388705Ow) viewHolder) != null) {
            PermissionDialogConfig permissionDialogConfig = this.y;
            boolean zBooleanValue = false;
            if (c1388705Ow.d == null) {
                IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (userActiveStatusService = iIMServiceCreateIIMServicebyMonsterPlugin.getUserActiveStatusService()) != null) {
                    activeStatusViewHolderHolderLIZIZ = userActiveStatusService.LIZIZ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1388705Ow.itemView, R.id._4l4_res_0x7f0ac68f), UserActiveFetchScene.FOLLOWING_LIST_PULL, c1388705Ow.a);
                } else {
                    activeStatusViewHolderHolderLIZIZ = null;
                }
                c1388705Ow.d = activeStatusViewHolderHolderLIZIZ;
            }
            if (c097q != null) {
                InterfaceC1082820eAv interfaceC1082820eAv = c1388705Ow.d;
                if (interfaceC1082820eAv != null) {
                    interfaceC1082820eAv.LIZIZ(c097q.LIZ.getSecUid(), 0, new InterfaceC781030Ude() { // from class: X.0Etv
                        @Override // X.InterfaceC781030Ude
                        public final void LIZ(Pair<Boolean, String> pair) {
                            ImageView imageView;
                            IMUser iMUser2 = c097q.LIZ;
                            if ((iMUser2 != null && iMUser2.getFollowStatus() == 2) || (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1388705Ow.itemView, R.id._4l4_res_0x7f0ac68f)) == null) {
                                return;
                            }
                            imageView.setVisibility(8);
                        }
                    });
                }
                c1388705Ow.e = c097q;
                SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1388705Ow.itemView, R.id.iv_avatar);
                C097Q c097q2 = c1388705Ow.e;
                if (c097q2 != null && (iMUser = c097q2.LIZ) != null) {
                    avatarThumb = iMUser.getAvatarThumb();
                }
                FrescoHelper.LIZJ(simpleDraweeView, avatarThumb);
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1388705Ow.itemView, R.id.s33);
                if (permissionDialogConfig != null && permissionDialogConfig.LJIIJJI) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
                ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1388705Ow.itemView, R.id.s33);
                Map<String, Boolean> map = c1388705Ow.b;
                if (map != null) {
                    String uid = c097q.LIZ.getUid();
                    if (uid == null) {
                        uid = "";
                    }
                    Boolean bool = map.get(uid);
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    }
                }
                imageView2.setSelected(zBooleanValue);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1388705Ow.itemView, R.id.s33);
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1388705Ow.itemView, R.id.s33).isSelected()) {
                    str = "已选中";
                } else {
                    str = "未选中";
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setContentDescription(str);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1388705Ow.itemView, R.id.tv_title)).setText(UserNameUtils.LIZIZ(c097q.LIZ, ""));
            }
        }
    }

    public StoryFriendsPermissionAdapter(StoryFriendsPermissionDialog fragment, PermissionDialogConfig permissionDialogConfig, Map map, Function3 function3) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.x = fragment;
        this.y = permissionDialogConfig;
        this.z = map;
        this.A = function3;
    }
}
