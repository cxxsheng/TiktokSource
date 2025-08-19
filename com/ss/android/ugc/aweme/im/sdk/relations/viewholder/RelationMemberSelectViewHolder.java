package com.ss.android.ugc.aweme.im.sdk.relations.viewholder;

import X.AbstractC396590Fa2;
import X.C0FXC;
import X.C1435805cv;
import X.C1740710vI2;
import X.C1744080vNT;
import X.C1749930vWu;
import X.C1843530xxs;
import X.C194978119x;
import X.C396430FZm;
import X.C397360FbH;
import X.C398590FdG;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.uikit.textview.TextDrawable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ImUserActiveServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.sdk.relations.model.RelationMemberListViewModel;
import com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelTextConfigExp;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes54.dex */
public final class RelationMemberSelectViewHolder extends AbstractC396590Fa2<IMContact> {
    public final View r;
    public final DmtTextView s;

    /* renamed from: t, reason: collision with root package name */
    public final ImageView f10838t;
    public final int u;
    public final Lazy v;
    public final ActiveStatusViewHolderHolder w;

    public final RelationMemberListViewModel o2() {
        return (RelationMemberListViewModel) this.v.getValue();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RelationMemberSelectViewHolder(LifecycleOwner owner, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a12, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, false);
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zub);
        this.s = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vz6);
        this.f10838t = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lp__res_0x7f0a4f61);
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f062487);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(RelationMemberListViewModel.class);
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8(owner, orCreateKotlinClass, orCreateKotlinClass, 21));
        Lazy<ImUserActiveServiceImpl> lazy = ImUserActiveServiceImpl.LIZ;
        this.w = C396430FZm.LIZ().LJ(this.l, UserActiveFetchScene.SHARE_PULL, parent.getContext());
    }

    @Override // X.AbstractC396590Fa2
    public final void h2(int i, Object obj, Object obj2) throws Resources.NotFoundException {
        boolean zRl1;
        List<IMContact> listEmptyList;
        boolean zSl1;
        List arrayList;
        boolean zSl12;
        boolean zSl13;
        IMContact item = (IMContact) obj;
        IMContact iMContact = (IMContact) obj2;
        Intrinsics.checkNotNullParameter(item, "item");
        AvatarImageView avatarImageView = this.e;
        Intrinsics.checkNotNullExpressionValue(avatarImageView, "<get-mAvatarIv>(...)");
        C1749930vWu.LJII(avatarImageView, item);
        UrlModel urlModelLIZJ = C0FXC.LIZJ(item);
        if (urlModelLIZJ == null) {
            urlModelLIZJ = item.getDisplayAvatar();
        }
        ImFrescoHelper.LIZ(this.e, urlModelLIZJ, "RelationMemberSelectViewHolder");
        IMUser iMUserLIZJ = null;
        if (item instanceof IMConversation) {
            TextDrawable textDrawable = new TextDrawable(this.itemView.getContext());
            textDrawable.setTextSize(1, 15.0f);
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
        this.i.setVisibility(8);
        RelationMemberListViewModel relationMemberListViewModelO2 = o2();
        if (relationMemberListViewModelO2 != null) {
            zRl1 = relationMemberListViewModelO2.rl1();
        } else {
            zRl1 = false;
        }
        RelationMemberListViewModel relationMemberListViewModelO22 = o2();
        if (relationMemberListViewModelO22 == null || (listEmptyList = relationMemberListViewModelO22.pl1()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        RelationMemberListViewModel relationMemberListViewModelO23 = o2();
        if (relationMemberListViewModelO23 != null) {
            zSl1 = relationMemberListViewModelO23.sl1();
        } else {
            zSl1 = false;
        }
        if (zRl1) {
            m2();
            ImageView imageView = this.k;
            if (imageView != null) {
                imageView.setSelected(listEmptyList.contains(item));
            }
        } else {
            k2();
            ImageView imageView2 = this.k;
            if (imageView2 != null) {
                imageView2.setSelected(false);
            }
        }
        RelationMemberListViewModel relationMemberListViewModelO24 = o2();
        if (relationMemberListViewModelO24 == null || (arrayList = relationMemberListViewModelO24.K) == null) {
            arrayList = new ArrayList();
        }
        if (arrayList.contains(item)) {
            this.c.setEnabled(false);
            ImageView imageView3 = this.k;
            if (imageView3 != null) {
                imageView3.setSelected(true);
            }
            ImageView imageView4 = this.k;
            if (imageView4 != null) {
                imageView4.setEnabled(false);
            }
            this.e.setEnabled(false);
            this.c.setAlpha(0.34f);
        } else {
            this.c.setEnabled(true);
            ImageView imageView5 = this.k;
            if (imageView5 != null) {
                imageView5.setEnabled(true);
            }
            this.e.setEnabled(true);
            this.c.setAlpha(1.0f);
        }
        l2();
        if (!zSl1) {
            if (item.getType() == 2) {
                this.r.setVisibility(0);
                this.f10838t.setVisibility(8);
                this.s.setText(R.string.__res_0x7f114738);
            } else if (item.getType() == 5) {
                this.r.setVisibility(0);
                this.f10838t.setVisibility(8);
                DmtTextView dmtTextView = this.s;
                String string = this.itemView.getContext().getResources().getString(R.string.__res_0x7f113fef);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                dmtTextView.setText(ImSharePanelTextConfigExp.LIZIZ(string, ImSharePanelTextConfigExp.LIZ().LIZLLL()));
            } else if (item.getType() == 3) {
                this.r.setVisibility(0);
                this.f10838t.setVisibility(8);
                this.s.setText(this.itemView.getContext().getResources().getString(R.string.__res_0x7f114537));
            } else {
                this.r.setVisibility(8);
            }
        } else {
            this.r.setVisibility(8);
        }
        IMUser iMUserLIZJ2 = C397360FbH.LIZJ(item, "RelationMemberSelectViewHolder-bind");
        if (iMContact != null) {
            iMUserLIZJ = C397360FbH.LIZJ(iMContact, "RelationMemberSelectViewHolder-bind-fromIMContact");
        }
        String strNl1 = "";
        if (iMUserLIZJ2 != null) {
            RelationMemberListViewModel relationMemberListViewModelO25 = o2();
            if (relationMemberListViewModelO25 != null) {
                zSl13 = relationMemberListViewModelO25.sl1();
            } else {
                zSl13 = false;
            }
            RelationMemberListViewModel relationMemberListViewModelO26 = o2();
            if (relationMemberListViewModelO26 != null) {
                strNl1 = relationMemberListViewModelO26.nl1();
            }
            TextView textView = this.h;
            Intrinsics.checkNotNullExpressionValue(textView, "<get-mNameTv>(...)");
            C398590FdG.LJII(textView, iMUserLIZJ2, strNl1, false, false, null, Boolean.FALSE, null);
            View view = this.c;
            Intrinsics.checkNotNullExpressionValue(view, "<get-mContentView>(...)");
            C1744080vNT.LIZLLL(view, iMUserLIZJ2.getUid());
            if (!zSl13) {
                if ((iMUserLIZJ2.getType() == 3 || iMUserLIZJ2.getType() == 0) && (iMUserLIZJ == null || !Intrinsics.areEqual(iMUserLIZJ.getInitialLetter(), iMUserLIZJ2.getInitialLetter()))) {
                    this.j.setVisibility(0);
                    this.j.setText(iMUserLIZJ2.getInitialLetter());
                } else {
                    this.j.setVisibility(8);
                }
            } else {
                DmtTextView dmtTextView2 = this.i;
                Intrinsics.checkNotNullExpressionValue(dmtTextView2, "<get-mDetailTv>(...)");
                C398590FdG.LJI(dmtTextView2, iMUserLIZJ2, strNl1, false, null, 120);
                this.r.setVisibility(8);
                this.j.setVisibility(8);
            }
        } else if (item instanceof IMConversation) {
            IMConversation iMConversation = (IMConversation) item;
            RelationMemberListViewModel relationMemberListViewModelO27 = o2();
            if (relationMemberListViewModelO27 != null) {
                zSl12 = relationMemberListViewModelO27.sl1();
            } else {
                zSl12 = false;
            }
            RelationMemberListViewModel relationMemberListViewModelO28 = o2();
            if (relationMemberListViewModelO28 != null) {
                strNl1 = relationMemberListViewModelO28.nl1();
            }
            if (zSl12) {
                String conversationName = iMConversation.getConversationName();
                String strLJ = C194978119x.LJ(conversationName);
                Intrinsics.checkNotNullExpressionValue(strLJ, "hanziToPinyin(...)");
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String lowerCase = strLJ.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String strLJFF = C194978119x.LJFF(conversationName);
                Intrinsics.checkNotNullExpressionValue(strLJFF, "hanziToPinyinInitial(...)");
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                String lowerCase2 = strLJFF.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                String strLIZIZ = C194978119x.LIZIZ(conversationName, lowerCase, lowerCase2, strNl1);
                TextView textView2 = this.h;
                Intrinsics.checkNotNullExpressionValue(textView2, "<get-mNameTv>(...)");
                Intrinsics.checkNotNull(conversationName);
                Intrinsics.checkNotNull(strLIZIZ);
                C398590FdG.LJFF(textView2, conversationName, strLIZIZ, 0, false);
            }
            View view2 = this.c;
            Intrinsics.checkNotNullExpressionValue(view2, "<get-mContentView>(...)");
            C1744080vNT.LIZJ(view2, iMConversation.getConversationId());
        } else {
            this.j.setVisibility(8);
        }
        C1843530xxs.LIZ(this.g, iMUserLIZJ2);
        if (this.g.getVisibility() == 0) {
            this.l.setVisibility(8);
            return;
        }
        ActiveStatusViewHolderHolder activeStatusViewHolderHolder = this.w;
        if (activeStatusViewHolderHolder == null) {
            return;
        }
        activeStatusViewHolderHolder.LIZ(item, null);
    }
}
