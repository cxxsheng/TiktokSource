package com.ss.android.ugc.aweme.im.sdk.share.videopublish;

import X.C08RH;
import X.C1749930vWu;
import X.C555440Ljf;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.proto.ConversationType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.FakeMoreIMContact;
import com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ImVideoPublishShareAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final SharePanelViewModel a;
    public final Lazy b;

    public final List<IMContact> getData() {
        return (List) this.b.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return getData().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (getData().get(i) instanceof FakeMoreIMContact) {
            return 2;
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        boolean z = holder instanceof ImVideoPublishShareViewNormalHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        boolean z = holder instanceof ImVideoPublishShareViewNormalHolder;
    }

    public ImVideoPublishShareAdapter(SharePanelViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = viewModel;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(271));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 2) {
            int i2 = C08RH.c;
            SharePanelViewModel viewModel = this.a;
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1caa, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C08RH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, viewModel);
        }
        int i3 = ImVideoPublishShareViewNormalHolder.h;
        SharePanelViewModel viewModel2 = this.a;
        Intrinsics.checkNotNullParameter(viewModel2, "viewModel");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1cab, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new ImVideoPublishShareViewNormalHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, viewModel2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        List<String> urlList;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof C08RH) {
            C08RH c08rh = (C08RH) viewHolder;
            IMContact imContact = getData().get(i);
            c08rh.getClass();
            Intrinsics.checkNotNullParameter(imContact, "imContact");
            c08rh.b = imContact;
            return;
        }
        if (!(viewHolder instanceof ImVideoPublishShareViewNormalHolder)) {
            return;
        }
        ImVideoPublishShareViewNormalHolder imVideoPublishShareViewNormalHolder = (ImVideoPublishShareViewNormalHolder) viewHolder;
        IMContact contact = getData().get(i);
        imVideoPublishShareViewNormalHolder.getClass();
        Intrinsics.checkNotNullParameter(contact, "contact");
        imVideoPublishShareViewNormalHolder.f = contact;
        imVideoPublishShareViewNormalHolder.i2();
        C1749930vWu.LJII(imVideoPublishShareViewNormalHolder.c, contact);
        if (contact instanceof IMUser) {
            imVideoPublishShareViewNormalHolder.b.setText(contact.getDisplayName());
            ImFrescoHelper.LIZ(imVideoPublishShareViewNormalHolder.c, contact.getDisplayAvatar(), "ImVideoPublishShareViewNormalHolder");
        } else if (contact instanceof IMConversation) {
            IMConversation iMConversation = (IMConversation) contact;
            imVideoPublishShareViewNormalHolder.b.setText(iMConversation.getDisplayName());
            if (ConversationType.CONSULT_CHAT.getValue() == iMConversation.getConversationType()) {
                ImFrescoHelper.LIZ(imVideoPublishShareViewNormalHolder.c, iMConversation.getDisplayAvatar(), "ImVideoPublishShareViewNormalHolder1");
            } else {
                UrlModel displayAvatar = iMConversation.getDisplayAvatar();
                if (displayAvatar != null && (urlList = displayAvatar.getUrlList()) != null && !urlList.isEmpty()) {
                    ImFrescoHelper.LIZ(imVideoPublishShareViewNormalHolder.c, displayAvatar, "ImVideoPublishShareViewNormalHolder2");
                } else {
                    C555440Ljf c555440Ljf = new C555440Ljf(imVideoPublishShareViewNormalHolder.c);
                    c555440Ljf.LIZ.LJ = R.drawable.im_ic_xplan_group_chat_default;
                    c555440Ljf.LIZ("cause_ImVideoPublishShareViewNormalHolder");
                    ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                }
            }
        }
        imVideoPublishShareViewNormalHolder.h2(i);
    }
}
