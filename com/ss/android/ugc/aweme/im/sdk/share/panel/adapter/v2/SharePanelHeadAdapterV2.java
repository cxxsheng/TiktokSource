package com.ss.android.ugc.aweme.im.sdk.share.panel.adapter.v2;

import X.AbstractC1081950e9W;
import X.C0FXC;
import X.C1032630cry;
import X.C1032640crz;
import X.C1033410ctE;
import X.C1744080vNT;
import X.C1749930vWu;
import X.C1754620veT;
import X.C555440Ljf;
import Y.ACListenerS61S0100000_24;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.share.panel.adapter.v2.viewholder.SharePanelHeadViewHolder;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.FakeAddWeChatFriendsContact;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.FakeMoreIMContact;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.ListEntrance;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.IMShareFlowContact;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SharePanelHeadAdapterV2 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C1033410ctE a;
    public final List<ListEntrance> b;
    public final Lazy c;
    public final Lazy d;

    public final List<IMContact> getData() {
        return (List) this.c.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return getData().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (getData().get(i) instanceof FakeAddWeChatFriendsContact) {
            return 2;
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        AbstractC1081950e9W abstractC1081950e9W;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof AbstractC1081950e9W) && (abstractC1081950e9W = (AbstractC1081950e9W) holder) != null) {
            abstractC1081950e9W.onAttachedToWindow();
        }
        PlatformAbility.LIZIZ.getRelation().LJFF(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        SharePanelHeadViewHolder sharePanelHeadViewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if ((holder instanceof SharePanelHeadViewHolder) && (sharePanelHeadViewHolder = (SharePanelHeadViewHolder) holder) != null) {
            sharePanelHeadViewHolder.j = false;
            EventBusWrapper.unregister(sharePanelHeadViewHolder);
        }
    }

    public SharePanelHeadAdapterV2(C1033410ctE sharePanelHeadContext) {
        Intrinsics.checkNotNullParameter(sharePanelHeadContext, "sharePanelHeadContext");
        this.a = sharePanelHeadContext;
        sharePanelHeadContext.LIZIZ.getClass();
        this.b = sharePanelHeadContext.LIZIZ.LIZ.LIZ;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(267));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(502));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 2) {
            if (i != 3) {
                int i2 = SharePanelHeadViewHolder.r;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1c3e, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                C1033410ctE sharePanelHeadContext = this.a;
                Intrinsics.checkNotNullParameter(sharePanelHeadContext, "sharePanelHeadContext");
                return new SharePanelHeadViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, sharePanelHeadContext);
            }
            int i3 = C1032630cry.f;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1c3b, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            C1033410ctE sharePanelHeadContext2 = this.a;
            Intrinsics.checkNotNullParameter(sharePanelHeadContext2, "sharePanelHeadContext");
            return new C1032630cry(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, sharePanelHeadContext2);
        }
        int i4 = C1032640crz.g;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1c3f, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
        C1033410ctE sharePanelHeadContext3 = this.a;
        Intrinsics.checkNotNullParameter(sharePanelHeadContext3, "sharePanelHeadContext");
        return new C1032640crz(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, sharePanelHeadContext3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LLLLIL(SharePanelHeadAdapterV2 sharePanelHeadAdapterV2, List list) {
        boolean z;
        List<ListEntrance> list2;
        List<IMContact> data = sharePanelHeadAdapterV2.getData();
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        Integer numValueOf = null;
        if (!z && data != 0) {
            data.clear();
            Intrinsics.checkNotNull(list);
            data.addAll(list);
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (platformAbility.getRelation().LJI() && platformAbility.getRelation().LJJJJJL(false) >= 0 && (list2 = sharePanelHeadAdapterV2.b) != null && list2.contains(ListEntrance.WEI_XIN)) {
                int iLJJJJJL = platformAbility.getRelation().LJJJJJL(false);
                if (iLJJJJJL >= 0) {
                    data.remove(sharePanelHeadAdapterV2.d.getValue());
                    if (iLJJJJJL < data.size()) {
                        data.add(iLJJJJJL, sharePanelHeadAdapterV2.d.getValue());
                    } else if (data.size() > 0 && (data.get(data.size() - 1) instanceof FakeMoreIMContact)) {
                        data.add(data.size() - 1, sharePanelHeadAdapterV2.d.getValue());
                    } else {
                        data.add(sharePanelHeadAdapterV2.d.getValue());
                    }
                } else {
                    data.remove(sharePanelHeadAdapterV2.d.getValue());
                }
            }
            sharePanelHeadAdapterV2.notifyDataSetChanged();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setData: ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        }
        sb.append(numValueOf);
        sb.append(", ");
        sb.append(sharePanelHeadAdapterV2.getData().size());
        StringBuilderCache.release(sb);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        List<String> urlList;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof C1032640crz) {
            C1032640crz c1032640crz = (C1032640crz) viewHolder;
            IMContact contact = getData().get(i);
            c1032640crz.getClass();
            Intrinsics.checkNotNullParameter(contact, "contact");
            c1032640crz.b = contact;
            RemoteImageView remoteImageView = c1032640crz.d;
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            remoteImageView.setActualImageResource(platformAbility.getRelation().LJIIL());
            c1032640crz.e.setText(platformAbility.getRelation().LJJJJIZL());
            String strLJJIIZI = platformAbility.getRelation().LJJIIZI();
            if (IMExtensionsKt.isNonNullOrEmpty(strLJJIIZI)) {
                c1032640crz.f.setVisibility(0);
                c1032640crz.f.setText(strLJJIIZI);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1032640crz.itemView, new ACListenerS61S0100000_24(c1032640crz, 99));
            return;
        }
        if (viewHolder instanceof C1032630cry) {
            C1032630cry c1032630cry = (C1032630cry) viewHolder;
            IMContact contact2 = getData().get(i);
            c1032630cry.getClass();
            Intrinsics.checkNotNullParameter(contact2, "contact");
            c1032630cry.b = contact2;
            DuxTextView duxTextView = c1032630cry.d;
            if (duxTextView != null) {
                duxTextView.setText(c1032630cry.itemView.getContext().getString(R.string.__res_0x7f118131));
            }
            SimpleDraweeView simpleDraweeView = c1032630cry.e;
            simpleDraweeView.setImageResource(R.drawable.__res_0x7f085a05);
            simpleDraweeView.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1032630cry.itemView, new ACListenerS61S0100000_24(c1032630cry, 98));
            return;
        }
        if (!(viewHolder instanceof SharePanelHeadViewHolder)) {
            return;
        }
        SharePanelHeadViewHolder sharePanelHeadViewHolder = (SharePanelHeadViewHolder) viewHolder;
        IMContact contact3 = getData().get(i);
        sharePanelHeadViewHolder.getClass();
        Intrinsics.checkNotNullParameter(contact3, "contact");
        sharePanelHeadViewHolder.b = contact3;
        UrlModel urlModelLIZIZ = null;
        sharePanelHeadViewHolder.k = null;
        sharePanelHeadViewHolder.s2();
        IMModuleTag iMModuleTag = IMModuleTag.PICKER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("totalSelectMember bindViewHolder selectContactListSize: ");
        sb.append(sharePanelHeadViewHolder.c.LIZJ().size());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        sharePanelHeadViewHolder.q2(sharePanelHeadViewHolder.c.LIZJ().contains(contact3));
        C1749930vWu.LJII(sharePanelHeadViewHolder.e, contact3);
        if (contact3 instanceof IMUser) {
            IMUser iMUser = (IMUser) contact3;
            sharePanelHeadViewHolder.j2(iMUser);
            if (iMUser.getDisplayAvatar() == null) {
                sharePanelHeadViewHolder.e.setActualImageResource(R.drawable.im_ic_img_signin_defaultavatar);
            } else {
                urlModelLIZIZ = C0FXC.LIZIZ(iMUser);
            }
            C1744080vNT.LIZJ(sharePanelHeadViewHolder.e, C1754620veT.LIZJ(iMUser.getUid()));
            ImFrescoHelper.LIZ(sharePanelHeadViewHolder.e, urlModelLIZIZ, "SharePanelHeadViewHolder");
        } else if (contact3 instanceof IMConversation) {
            IMConversation iMConversation = (IMConversation) contact3;
            sharePanelHeadViewHolder.i2(iMConversation);
            UrlModel displayAvatar = iMConversation.getDisplayAvatar();
            if (displayAvatar != null && (urlList = displayAvatar.getUrlList()) != null && !urlList.isEmpty() && displayAvatar != null) {
                ImFrescoHelper.LIZ(sharePanelHeadViewHolder.e, displayAvatar, "SharePanelHeadViewHolder1");
            } else {
                C555440Ljf c555440Ljf = new C555440Ljf(sharePanelHeadViewHolder.e);
                c555440Ljf.LIZ.LJ = R.drawable.im_ic_xplan_group_chat_default;
                c555440Ljf.LIZ("cause_SharePanelHeadViewHolder");
                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            }
            C1744080vNT.LIZJ(sharePanelHeadViewHolder.e, iMConversation.getConversationId());
        } else if (contact3 instanceof IMShareFlowContact) {
            sharePanelHeadViewHolder.d.setVisibility(0);
            sharePanelHeadViewHolder.d.setText(contact3.getDisplayName());
            ImFrescoHelper.LIZ(sharePanelHeadViewHolder.e, contact3.getDisplayAvatar(), "SharePanelHeadViewHolder");
        }
        sharePanelHeadViewHolder.l2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (Intrinsics.areEqual(CollectionsKt___CollectionsKt.firstOrNull((List) payloads), "select_payload") && (holder instanceof SharePanelHeadViewHolder)) {
            SharePanelHeadViewHolder sharePanelHeadViewHolder = (SharePanelHeadViewHolder) holder;
            IMContact contact = getData().get(i);
            sharePanelHeadViewHolder.getClass();
            Intrinsics.checkNotNullParameter(contact, "contact");
            sharePanelHeadViewHolder.q2(sharePanelHeadViewHolder.c.LIZJ().contains(contact));
            return;
        }
        onBindViewHolder(holder, i);
    }
}
