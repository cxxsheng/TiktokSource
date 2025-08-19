package com.ss.android.ugc.aweme.im.sdk.share.landscapepanel.adapter;

import X.AbstractC396590Fa2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.uikit.textview.TextDrawable;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter;
import com.ss.android.ugc.aweme.im.sdk.relations.model.RelationMemberListViewModel;
import com.ss.android.ugc.aweme.im.service.model.AvatarAttachedType;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.ALambdaS76S0210000_8;
import kotlin.jvm.internal.ALambdaS996S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes54.dex */
public final class LandscapeRelationMemberSelectListAdapter extends BaseSelectListAdapter<IMContact> {
    public final EnterRelationParams F;
    public final Lazy G;
    public final Function3<? super Integer, ? super Integer, ? super View, Unit> H;
    public boolean I;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
    public final Function3<Integer, Integer, View, Unit> LLLZ() {
        return this.H;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        List<IMContact> currentList = getCurrentList();
        if (currentList != null && !currentList.isEmpty() && i >= LLLLZIL()) {
            Integer numValueOf = Integer.valueOf(i - LLLLZIL());
            int iIntValue = numValueOf.intValue();
            if (iIntValue >= 0 && iIntValue < currentList.size()) {
                numValueOf.intValue();
                return 0;
            }
            return super.getBasicItemViewType(i);
        }
        return super.getBasicItemViewType(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeRelationMemberSelectListAdapter(LifecycleOwner owner, EnterRelationParams enterRelationParams) {
        super(owner);
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.F = enterRelationParams;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(RelationMemberListViewModel.class);
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8(owner, orCreateKotlinClass, orCreateKotlinClass, 33));
        this.H = new ALambdaS996S0100000_8(this, 19);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
    public final AbstractC396590Fa2 LLLZI(int i, final ViewGroup parent, final LifecycleOwner owner) {
        final ListParams listParams;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(owner, "owner");
        final boolean z = this.I;
        EnterRelationParams enterRelationParams = this.F;
        final Fragment fragment = null;
        if (enterRelationParams != null) {
            listParams = enterRelationParams.a;
        } else {
            listParams = null;
        }
        if (owner instanceof Fragment) {
            fragment = (Fragment) owner;
        }
        return new AbstractC396590Fa2<IMContact>(owner, parent, z, listParams, fragment) { // from class: X.0FZw
            public final ListParams r;
            public final View s;

            /* renamed from: t, reason: collision with root package name */
            public final DmtTextView f1551t;
            public final int u;
            public final Lazy v;
            public final Lazy w;

            @Override // X.AbstractC396590Fa2
            public final void h2(int i2, Object obj, Object obj2) {
                List<IMContact> listEmptyList;
                String str;
                List<AvatarAttachedType> list;
                IMContact item = (IMContact) obj;
                IMContact iMContact = (IMContact) obj2;
                Intrinsics.checkNotNullParameter(item, "item");
                AvatarImageView avatarImageView = this.e;
                Intrinsics.checkNotNullExpressionValue(avatarImageView, "<get-mAvatarIv>(...)");
                C1749930vWu.LJII(avatarImageView, item);
                ImFrescoHelper.LIZ(this.e, item.getDisplayAvatar(), "LandscapeRelationMemberSelectViewHolder");
                View view = this.c;
                if (view != null) {
                    view.setBackground(this.itemView.getContext().getResources().getDrawable(R.drawable.__res_0x7f084279));
                }
                if (item instanceof IMConversation) {
                    TextDrawable textDrawable = new TextDrawable(this.itemView.getContext());
                    textDrawable.setTextSize(15.0f);
                    textDrawable.setTextColor(this.u);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(' ');
                    sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f11414d, Integer.valueOf(((IMConversation) item).getConversationMemberCount())));
                    textDrawable.setText(StringBuilderCache.release(sb));
                    textDrawable.setBounds(0, 0, textDrawable.getIntrinsicWidth(), textDrawable.getIntrinsicHeight());
                    this.h.setCompoundDrawables(null, null, textDrawable, null);
                } else {
                    this.h.setCompoundDrawables(null, null, null, null);
                }
                this.h.setText(item.getDisplayName());
                C1435805cv.LIZIZ(this.e, this.h.getText().toString());
                AbstractC397190Fb0 abstractC397190Fb0 = (AbstractC397190Fb0) this.v.getValue();
                if (abstractC397190Fb0 == null || (listEmptyList = abstractC397190Fb0.pl1()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                m2();
                ImageView imageView = this.k;
                if (imageView != null) {
                    imageView.setSelected(listEmptyList.contains(item));
                }
                l2();
                ListParams listParams2 = this.r;
                if (listParams2 != null && (list = listParams2.LJIIJ) != null) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (((AvatarAttachedType) it.next()).getType() == AvatarAttachedType.ONLINE.getType()) {
                            InterfaceC1082820eAv interfaceC1082820eAv = (InterfaceC1082820eAv) this.w.getValue();
                            if (interfaceC1082820eAv != null) {
                                interfaceC1082820eAv.LIZ(item, null);
                            }
                        } else {
                            this.l.setVisibility(8);
                            ImageView imageView2 = this.g;
                            if (imageView2 != null) {
                                imageView2.setVisibility(8);
                            }
                        }
                    }
                }
                if (item.getType() == 2) {
                    this.s.setVisibility(0);
                    this.f1551t.setText(R.string.__res_0x7f114738);
                } else if (item.getType() == 5) {
                    this.s.setVisibility(0);
                    this.f1551t.setText(this.itemView.getContext().getResources().getString(R.string.__res_0x7f113fef));
                } else if (item.getType() == 3) {
                    this.s.setVisibility(0);
                    this.f1551t.setText(this.itemView.getContext().getResources().getString(R.string.__res_0x7f114537));
                } else {
                    this.s.setVisibility(8);
                }
                IMUser iMUserLIZJ = C397360FbH.LIZJ(item, "LandscapeRelationMember");
                if (iMContact != null) {
                    C397360FbH.LIZJ(iMContact, "LandscapeRelationMember");
                }
                if (iMUserLIZJ != null) {
                    TextView textView = this.h;
                    Intrinsics.checkNotNullExpressionValue(textView, "<get-mNameTv>(...)");
                    C398590FdG.LJII(textView, iMUserLIZJ, "", false, false, null, Boolean.FALSE, null);
                }
                ListParams listParams3 = this.r;
                if (listParams3 == null || (str = listParams3.LJIILJJIL) == null) {
                    str = "more_share";
                }
                i2(item, str);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                Intrinsics.checkNotNullParameter(owner, "owner");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1929, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, true);
                this.r = listParams;
                this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zub);
                this.f1551t = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vz6);
                this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f062487);
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(RelationMemberListViewModel.class);
                this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8(owner, orCreateKotlinClass, orCreateKotlinClass, 35));
                this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS76S0210000_8(fragment, this, false, 5));
                if (z) {
                    AvatarImageView avatarImageView = this.e;
                    ViewGroup.LayoutParams layoutParams = avatarImageView.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    layoutParams2.height = UExKt.LIZIZ(48);
                    layoutParams2.width = UExKt.LIZIZ(48);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(avatarImageView, layoutParams2);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.iu2);
                    ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                    marginLayoutParams.setMarginStart(UExKt.LIZIZ(12));
                    marginLayoutParams.leftMargin = UExKt.LIZIZ(12);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
                    GenericDraweeHierarchy hierarchy = this.e.getHierarchy();
                    Context context = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    hierarchy.setPlaceholderImage(C1832570xgC.LIZJ(context, R.drawable.__res_0x7f080a52), ScalingUtils.ScaleType.CENTER_CROP);
                }
            }
        };
    }
}
