package com.ss.android.ugc.aweme.feed.screenshot_panel.ui;

import X.C1081700e97;
import X.C1081910e9S;
import X.C782390Ufq;
import X.C970203k1;
import X.InterfaceC781030Ude;
import Y.ACListenerS25S0300000_24;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelIMShareView;
import com.ss.android.ugc.aweme.feed.screenshot_panel.framework.ScreenshotPanelContext;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ScreenshotShareInsideItemAdapter extends RecyclerView.Adapter<C782390Ufq> {
    public final List<IMContact> a;
    public final ScreenshotPanelContext b;
    public final Lazy c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public ScreenshotShareInsideItemAdapter(List<IMContact> items, ScreenshotPanelContext sContext) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.a = items;
        this.b = sContext;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(122));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d09b6, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C782390Ufq(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        final C782390Ufq holder = (C782390Ufq) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        IMContact iMContact = this.a.get(i);
        holder.b.setText(iMContact.getDisplayName());
        SmartImageView smartImageView = holder.a;
        boolean z = iMContact instanceof IMConversation;
        if (z) {
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.cornersRadius(0.0f);
            smartImageView.setCircleOptions(builderNewBuilder.build());
        } else {
            CircleOptions.Builder builderNewBuilder2 = CircleOptions.newBuilder();
            LongPressPanelIMShareView.x.getClass();
            builderNewBuilder2.cornersRadius(C1081700e97.LIZIZ() / 2.0f);
            smartImageView.setCircleOptions(builderNewBuilder2.build());
        }
        ActiveStatusViewHolderHolder activeStatusViewHolderHolderLIZIZ = null;
        IMProxy.get().getShareService().LJJJLL(smartImageView, Boolean.TRUE, Boolean.FALSE);
        boolean z2 = iMContact instanceof IMUser;
        if (z2) {
            IMUser iMUser = (IMUser) iMContact;
            UrlModel avatarSmall = iMUser.getAvatarSmall();
            if (avatarSmall == null) {
                avatarSmall = iMUser.getDisplayAvatar();
            }
            FrescoHelper.LIZJ(smartImageView, avatarSmall);
        } else if (z) {
            FrescoHelper.LIZJ(smartImageView, iMContact.getDisplayAvatar());
        } else {
            FrescoHelper.LIZJ(smartImageView, iMContact.getDisplayAvatar());
        }
        holder.c.setBackground((Drawable) this.c.getValue());
        IImUserActiveService userActiveStatusService = IMProxy.get().getUserActiveStatusService();
        if (userActiveStatusService != null) {
            activeStatusViewHolderHolderLIZIZ = userActiveStatusService.LIZIZ(new ImageView(holder.c.getContext()), UserActiveFetchScene.LONG_PRESS_PULL, this.b.getFragment());
        }
        InterfaceC781030Ude interfaceC781030Ude = new InterfaceC781030Ude() { // from class: X.0Uer
            @Override // X.InterfaceC781030Ude
            public final void LIZ(Pair<Boolean, String> pair) {
                if (pair.getFirst().booleanValue()) {
                    holder.getClass();
                    holder.c.setVisibility(0);
                } else {
                    holder.c.setVisibility(8);
                }
            }
        };
        if (z2) {
            if (activeStatusViewHolderHolderLIZIZ != null) {
                activeStatusViewHolderHolderLIZIZ.LIZIZ(iMContact.getSecUid(), 0, interfaceC781030Ude);
            }
        } else if (z && activeStatusViewHolderHolderLIZIZ != null) {
            activeStatusViewHolderHolderLIZIZ.LIZIZ(((IMConversation) iMContact).getConversationId(), 1, interfaceC781030Ude);
        }
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS25S0300000_24(itemView, this, iMContact, 17));
        View itemView2 = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
        IMProxy.get().getShareService().LJIIL().LIZ(2, new C1081910e9S(iMContact, new C970203k1(itemView2, CollectionsKt__CollectionsJVMKt.listOf(holder.a)), null, "ScreenshotShareInsideItemAdapter", 4), AFLambdaS322S0000000_24.get$arr$(446), null, new ALambdaS961S0100000_24(this, 58));
    }
}
