package com.ss.android.ugc.aweme.im.sdk.relations.newpanel;

import X.C0MYV;
import X.C1707880uR5;
import X.C1740710vI2;
import X.C1839570xrU;
import X.C1843660xy5;
import X.C1855070yGU;
import X.C397650Fbk;
import X.C559630LqQ;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.group.api.exp.IMCreateGroupPanelDataConfigExp;
import com.ss.android.ugc.aweme.im.group.api.exp.ImSafeGroupBigFontSetting;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.IncentiveAvatarDecorView;
import com.ss.android.ugc.aweme.im.service.model.ChooseMode;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.IPanelEventListener;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.exview.ImImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ContactSelectHighViewHolder extends ContactSelectBaseViewHolder {
    public final ViewGroup D;
    public final ViewGroup E;
    public final ViewGroup F;
    public final DuxTextView G;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectBaseViewHolder
    public final void m2(IMContact item) {
        Intrinsics.checkNotNullParameter(item, "item");
        SimpleDraweeView simpleDraweeView = this.q;
        if (simpleDraweeView != null) {
            C1707880uR5.LIZLLL(simpleDraweeView);
        }
        AppImageUri appImageUriLJ = C1855070yGU.LIZIZ.ui().LJ(item);
        SimpleDraweeView simpleDraweeView2 = this.q;
        if (simpleDraweeView2 != null && appImageUriLJ != null) {
            C1707880uR5.LJFF(simpleDraweeView2);
            ImFrescoHelper.LJJIIZ(this.q, appImageUriLJ, "ContactSelectHighViewHolder");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectBaseViewHolder
    public final boolean p2(IMContact item) {
        ContactSelectListViewModelWithRecentShare contactSelectListViewModelWithRecentShare;
        Intrinsics.checkNotNullParameter(item, "item");
        if (this.a.LJJ) {
            ContactSelectListViewModel contactSelectListViewModel = this.b;
            if ((contactSelectListViewModel instanceof ContactSelectListViewModelWithRecentShare) && (contactSelectListViewModelWithRecentShare = (ContactSelectListViewModelWithRecentShare) contactSelectListViewModel) != null) {
                List<IMContact> listAl1 = contactSelectListViewModelWithRecentShare.Al1();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listAl1, 10));
                Iterator it = ((ArrayList) listAl1).iterator();
                while (it.hasNext()) {
                    arrayList.add(((IMContact) it.next()).getSingleId());
                }
                return arrayList.contains(item.getSingleId());
            }
            C559630LqQ.LJFF("when listParams.shouldShowRecentShareList = true, viewmodel shhould be ContactSelectListViewModelWithRecentShare", false, false, false, 14);
            return false;
        }
        return super.p2(item);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01a2  */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectBaseViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k2(com.ss.android.ugc.aweme.im.service.model.IMConversation r14) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectHighViewHolder.k2(com.ss.android.ugc.aweme.im.service.model.IMConversation):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bc  */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectBaseViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l2(com.ss.android.ugc.aweme.im.service.model.IMUser r20, com.ss.android.ugc.aweme.im.service.model.IMUser r21) throws android.content.res.Resources.NotFoundException {
        /*
            r19 = this;
            java.lang.String r0 = "user"
            r8 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r0 = r19
            com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r0.s
            r1 = 8
            if (r2 == 0) goto L12
            r2.setVisibility(r1)
        L12:
            com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectListViewModel r2 = r0.b
            boolean r6 = r2.ol1()
            com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectListViewModel r2 = r0.b
            java.lang.String r9 = r2.e
            if (r9 != 0) goto L20
            java.lang.String r9 = ""
        L20:
            com.ss.android.ugc.aweme.im.service.model.ContactParams r2 = r2.k
            if (r2 == 0) goto Le0
            java.lang.String r12 = r2.LJIILJJIL
        L26:
            boolean r5 = X.C962630b34.LIZLLL
            r14 = 0
            if (r5 == 0) goto Lc7
            int r2 = r9.length()
            if (r2 <= 0) goto Lc7
            java.lang.String r13 = r8.getDisplayName()
            r16 = 2147483647(0x7fffffff, float:NaN)
            r18 = 96
            r15 = r9
            r17 = r14
            android.text.SpannableStringBuilder r4 = com.ss.android.ugc.aweme.im.search.utils.SearchUtils.LJIIIIZZ(r13, r14, r15, r16, r17, r18)
            if (r4 == 0) goto Lc7
            r3 = 0
            com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r0.l
            r2.setText(r4)
        L49:
            if (r6 != 0) goto L87
            int r4 = r8.getType()
            r2 = 5
            if (r4 == r2) goto L59
            int r4 = r8.getType()
            r2 = 6
            if (r4 != r2) goto L7f
        L59:
            if (r21 == 0) goto L69
            java.lang.String r4 = r21.getInitialLetter()
            java.lang.String r2 = r8.getInitialLetter()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r2)
            if (r2 != 0) goto L7f
        L69:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r0.r
            if (r1 == 0) goto L70
            r1.setVisibility(r3)
        L70:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r0.r
            if (r2 == 0) goto L7b
            java.lang.String r1 = r8.getInitialLetter()
            r2.setText(r1)
        L7b:
            r0.o2(r8)
        L7e:
            return
        L7f:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r0.r
            if (r2 == 0) goto L7b
            r2.setVisibility(r1)
            goto L7b
        L87:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r6 = r0.s
            if (r6 == 0) goto Lb4
            if (r5 == 0) goto Lbc
            int r2 = r9.length()
            if (r2 <= 0) goto Lbc
            android.content.Context r5 = r6.getContext()
            java.lang.String r2 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r2)
            android.view.View r2 = r0.itemView
            android.content.Context r4 = r2.getContext()
            r2 = 2131099990(0x7f060156, float:1.7812349E38)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r4, r2)
            java.lang.CharSequence r2 = X.C398590FdG.LIZLLL(r5, r8, r9)
            if (r2 == 0) goto Lbc
            r6.setVisibility(r3)
            r6.setText(r2)
        Lb4:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r0.r
            if (r0 == 0) goto L7e
            r0.setVisibility(r1)
            return
        Lbc:
            r10 = 0
            r11 = 120(0x78, float:1.68E-43)
            r6 = r6
            r7 = r8
            r8 = r9
            r9 = r3
            X.C398590FdG.LJI(r6, r7, r8, r9, r10, r11)
            goto Lb4
        Lc7:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r7 = r0.l
            java.lang.String r2 = "<get-mNameTv>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r2)
            com.ss.android.ugc.aweme.im.service.model.ListParams r2 = r0.a
            boolean r2 = r2.LJJI
            com.bytedance.ies.dmt.ui.widget.DmtTextView r14 = r0.f10820m
            r10 = 0
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r2)
            r3 = 0
            r11 = 1
            X.C398590FdG.LJII(r7, r8, r9, r10, r11, r12, r13, r14)
            goto L49
        Le0:
            r12 = 0
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectHighViewHolder.l2(com.ss.android.ugc.aweme.im.service.model.IMUser, com.ss.android.ugc.aweme.im.service.model.IMUser):void");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectBaseViewHolder
    public final void h2(IMContact item, IMContact iMContact, int i) {
        IMContact iMContact2;
        String string;
        ImImageView imImageView;
        Intrinsics.checkNotNullParameter(item, "item");
        super.h2(item, iMContact, i);
        ChooseMode chooseMode = this.a.LIZJ;
        if (!(chooseMode instanceof ChooseMode.Button) && !(chooseMode instanceof C1843660xy5)) {
            String string2 = this.l.getText().toString();
            DmtTextView dmtTextView = this.s;
            if (dmtTextView != null && dmtTextView.getVisibility() == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(string2);
                sb.append((Object) this.s.getText());
                string2 = StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(string2);
            if (this.f.isSelected() || ((imImageView = this.g) != null && imImageView.isSelected())) {
                string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114930);
            } else {
                string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11455e);
            }
            sb2.append(string);
            this.u.setContentDescription(StringBuilderCache.release(sb2));
        }
        if (!this.C) {
            if (item instanceof IMUser) {
                iMContact2 = item;
            } else {
                iMContact2 = null;
            }
            this.b.y.getValue();
            i2(iMContact2, "create_group");
        }
        DuxTextView duxTextView = this.G;
        if (duxTextView != null) {
            duxTextView.setVisibility(8);
        }
        if ((item instanceof IMUser) && IMCreateGroupPanelDataConfigExp.LIZ()) {
            C397650Fbk.LIZ((IMUser) item, this.G, false);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ContactSelectHighViewHolder(ContactSelectFragmentAdapter adapter, ContactSelectListViewModel viewModel, ViewGroup parent, ListParams listParams, Set<? extends IPanelEventListener> panelEventListenerSet, boolean z, Fragment fragment) throws Throwable {
        C1839570xrU c1839570xrU;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(listParams, "listParams");
        Intrinsics.checkNotNullParameter(panelEventListenerSet, "panelEventListenerSet");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d174f, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, listParams, viewModel, panelEventListenerSet, z, fragment, adapter);
        this.D = parent;
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.be5);
        this.E = viewGroup;
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zub);
        this.F = viewGroup2;
        this.G = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.jk__res_0x7f0a4195);
        if (listParams.LJJ || listParams.LJJIFFI) {
            AvatarImageView avatarImageView = this.k;
            Intrinsics.checkNotNullExpressionValue(avatarImageView, "<get-mAvatarIv>(...)");
            C0MYV.LIZJ(avatarImageView, AFLambdaS392S0000000_34.get$arr$(257));
            this.l.setTextSize(16.0f);
            DmtTextView dmtTextView = this.s;
            if (dmtTextView != null) {
                dmtTextView.setTextSize(14.0f);
            }
            IUserActiveViewModel iUserActiveViewModel = (IUserActiveViewModel) this.y.getValue();
            if (iUserActiveViewModel != null) {
                iUserActiveViewModel.ei1(R.drawable.im_bg_contact_select_user_active);
                iUserActiveViewModel.Fi1();
            }
        }
        ContactParams contactParams = this.b.k;
        if (contactParams != null && (c1839570xrU = contactParams.LIZ) != null && c1839570xrU.LJ && ImSafeGroupBigFontSetting.LIZ()) {
            this.u.setPadding(0, UExKt.LIZIZ(8), 0, UExKt.LIZIZ(8));
            IMViewExtKt.LIZJ(viewGroup, UExKt.LIZIZ(16));
            IMViewExtKt.LJIIIIZZ(viewGroup, UExKt.LIZIZ(12));
            IMViewExtKt.LJIIIIZZ(viewGroup2, UExKt.LIZIZ(8));
            IMViewExtKt.LJIIIIZZ(this.f, UExKt.LIZIZ(16));
        }
        IncentiveAvatarDecorView incentiveAvatarDecorView = this.f10821t;
        if (incentiveAvatarDecorView != null) {
            incentiveAvatarDecorView.LIZ(false);
        }
    }
}
