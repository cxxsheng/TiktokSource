package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewholder.other;

import X.C0FQE;
import X.C1435605ct;
import X.C1836580xmf;
import X.C1866710yZG;
import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.group.api.model.join.OtherPublicGroup;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.RecommendFansGroupViewModel;
import com.ss.ttm.player.MediaPlayer;
import java.util.HashMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class NewRecommendGroupViewHolder extends C1435605ct {
    public static final /* synthetic */ int k = 0;
    public final LinearLayout d;
    public final RemoteImageView e;
    public final DuxTextView f;
    public final DuxTextView g;
    public final DuxTextView h;
    public final DuxButton i;
    public final Lazy j;

    @Override // X.C1435605ct
    public final void l2() {
        OtherPublicGroup otherPublicGroup;
        Long lLJIIIIZZ;
        if (this.j.getValue() != null) {
            Object obj = this.a;
            if ((obj instanceof OtherPublicGroup) && (otherPublicGroup = (OtherPublicGroup) obj) != null && (lLJIIIIZZ = otherPublicGroup.LJIIIIZZ()) != null) {
                lLJIIIIZZ.longValue();
            }
        }
    }

    @Override // X.C1435605ct
    public final void onAttachedToWindow() {
        OtherPublicGroup otherPublicGroup;
        Long lLJIIIIZZ;
        RecommendFansGroupViewModel recommendFansGroupViewModel = (RecommendFansGroupViewModel) this.j.getValue();
        if (recommendFansGroupViewModel != null) {
            Object obj = this.a;
            if (obj instanceof OtherPublicGroup) {
                otherPublicGroup = (OtherPublicGroup) obj;
            } else {
                otherPublicGroup = null;
            }
            if ((otherPublicGroup instanceof C1836580xmf) && otherPublicGroup != null && (lLJIIIIZZ = otherPublicGroup.LJIIIIZZ()) != null) {
                lLJIIIIZZ.longValue();
                if (!CollectionsKt___CollectionsKt.contains((Set) recommendFansGroupViewModel.p.getValue(), otherPublicGroup.LJIIIIZZ())) {
                    String uid = C0FQE.LIZIZ().getUid();
                    String strValueOf = String.valueOf(otherPublicGroup.LJIIIZ());
                    String strValueOf2 = String.valueOf(otherPublicGroup.LJIIIIZZ());
                    HashMap map = new HashMap();
                    map.put("user_id", uid);
                    map.put("event_type", "direct");
                    map.put("author_id", strValueOf);
                    map.put("group_id", strValueOf2);
                    C1866710yZG.LJFF("recommend_fans_group_card_show", map);
                    Set set = (Set) recommendFansGroupViewModel.p.getValue();
                    Long lLJIIIIZZ2 = otherPublicGroup.LJIIIIZZ();
                    Intrinsics.checkNotNull(lLJIIIIZZ2);
                    set.add(lLJIIIIZZ2);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewRecommendGroupViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.title);
        this.e = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.j9z);
        this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.w5u);
        this.g = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2dw_res_0x7f0ab8a5);
        this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2dq_res_0x7f0ab89f);
        this.i = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nu4);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
    }

    @Override // X.C1435605ct
    public final void h2(int i, OtherPublicGroup otherPublicGroup) {
        this.a = otherPublicGroup;
        this.b = i;
        DuxButton joinBtn = this.i;
        Intrinsics.checkNotNullExpressionValue(joinBtn, "joinBtn");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(joinBtn, new ACListenerS40S0100000_2(this, 2770));
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS40S0100000_2(this, 2771));
        if (otherPublicGroup instanceof C1836580xmf) {
            this.e.setTag(67108864, otherPublicGroup);
            C1836580xmf c1836580xmf = (C1836580xmf) otherPublicGroup;
            if (c1836580xmf != null && c1836580xmf.LJIJJ) {
                this.d.setVisibility(0);
            } else {
                this.d.setVisibility(8);
            }
            String strLJIIL = c1836580xmf.LJIIL();
            RemoteImageView avatar = this.e;
            Intrinsics.checkNotNullExpressionValue(avatar, "avatar");
            C1435605ct.j2(avatar, strLJIIL);
            DuxTextView duxTextView = this.f;
            String strLJIILLIIL = c1836580xmf.LJIILLIIL();
            if (strLJIILLIIL == null) {
                strLJIILLIIL = "";
            }
            duxTextView.setText(strLJIILLIIL);
            this.g.setText(this.itemView.getContext().getString(R.string.__res_0x7f11414d, c1836580xmf.LJIIZILJ()));
            this.h.setText(this.itemView.getContext().getString(R.string.__res_0x7f113e02, c1836580xmf.LJJ()));
            DuxButton joinBtn2 = this.i;
            Intrinsics.checkNotNullExpressionValue(joinBtn2, "joinBtn");
            k2(otherPublicGroup, joinBtn2);
        }
    }
}
