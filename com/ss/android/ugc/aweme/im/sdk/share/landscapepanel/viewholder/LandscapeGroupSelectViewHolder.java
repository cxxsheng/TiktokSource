package com.ss.android.ugc.aweme.im.sdk.share.landscapepanel.viewholder;

import O.O;
import X.AbstractC396590Fa2;
import X.AbstractC397190Fb0;
import X.C1435805cv;
import X.C1740710vI2;
import X.C1749930vWu;
import X.C1832570xgC;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.common.utils.UExKt;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupListViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes54.dex */
public final class LandscapeGroupSelectViewHolder extends AbstractC396590Fa2<IMContact> {
    public final LifecycleOwner r;
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10859t;
    public final DmtTextView u;
    public final View v;
    public final DmtTextView w;
    public final ImageView x;

    @Override // X.AbstractC396590Fa2
    public final void h2(int i, Object obj, Object obj2) {
        boolean zRl1;
        List<IMContact> listEmptyList;
        IMContact item = (IMContact) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        View view = this.c;
        if (view != null) {
            view.setBackground(this.itemView.getContext().getResources().getDrawable(R.drawable.__res_0x7f084279));
        }
        AvatarImageView avatarImageView = this.e;
        Intrinsics.checkNotNullExpressionValue(avatarImageView, "<get-mAvatarIv>(...)");
        C1749930vWu.LJII(avatarImageView, item);
        ImFrescoHelper.LIZ(this.e, item.getDisplayAvatar(), "LandscapeGroupSelectViewHolder");
        this.h.setText(item.getDisplayName());
        C1435805cv.LIZIZ(this.e, this.h.getText().toString());
        this.i.setVisibility(8);
        IMConversation iMConversation = (IMConversation) item;
        this.u.setText(O.C(" ", C1740710vI2.LIZJ().getString(R.string.__res_0x7f11414d, Integer.valueOf(iMConversation.getConversationMemberCount()))));
        AbstractC397190Fb0 abstractC397190Fb0 = (AbstractC397190Fb0) this.f10859t.getValue();
        if (abstractC397190Fb0 != null) {
            zRl1 = abstractC397190Fb0.rl1();
        } else {
            zRl1 = false;
        }
        AbstractC397190Fb0 abstractC397190Fb02 = (AbstractC397190Fb0) this.f10859t.getValue();
        if (abstractC397190Fb02 == null || (listEmptyList = abstractC397190Fb02.pl1()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (zRl1) {
            m2();
            ImageView imageView = this.k;
            if (imageView != null) {
                imageView.setSelected(listEmptyList.contains(iMConversation));
            }
        } else {
            k2();
            ImageView imageView2 = this.k;
            if (imageView2 != null) {
                imageView2.setSelected(false);
            }
        }
        l2();
        if (this.s) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tgh).setVisibility(0);
        }
        AbstractC397190Fb0 abstractC397190Fb03 = (AbstractC397190Fb0) this.f10859t.getValue();
        if (abstractC397190Fb03 != null && abstractC397190Fb03.f == 21) {
            if (iMConversation.getType() == 8) {
                this.v.setVisibility(0);
                this.x.setVisibility(8);
                this.w.setText(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114510));
            } else {
                if (iMConversation.getType() == 10) {
                    this.v.setVisibility(0);
                    this.x.setVisibility(8);
                    this.w.setText(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114513));
                    return;
                }
                this.v.setVisibility(8);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LandscapeGroupSelectViewHolder(LifecycleOwner owner, ViewGroup parent, boolean z, boolean z2) throws Throwable {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1927, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, false);
        this.r = owner;
        this.s = z;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(GroupListViewModel.class);
        this.f10859t = LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8(owner, orCreateKotlinClass, orCreateKotlinClass, 34));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.e90);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.u = dmtTextView;
        this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zub);
        this.w = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vz6);
        this.x = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lp__res_0x7f0a4f61);
        if (z2) {
            AvatarImageView avatarImageView = this.e;
            ViewGroup.LayoutParams layoutParams = avatarImageView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.height = UExKt.LIZIZ(48);
            layoutParams2.width = UExKt.LIZIZ(48);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(avatarImageView, layoutParams2);
            this.h.setTextSize(1, 17.0f);
            dmtTextView.setTextSize(1, 17.0f);
            GenericDraweeHierarchy hierarchy = this.e.getHierarchy();
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            hierarchy.setPlaceholderImage(C1832570xgC.LIZJ(context, R.drawable.__res_0x7f080a52), ScalingUtils.ScaleType.CENTER_CROP);
        }
    }
}
