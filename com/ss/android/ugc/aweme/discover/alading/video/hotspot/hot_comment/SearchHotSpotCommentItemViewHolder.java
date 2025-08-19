package com.ss.android.ugc.aweme.discover.alading.video.hotspot.hot_comment;

import X.C865630Xqo;
import Y.ACListenerS61S0100000_24;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SearchHotSpotCommentItemViewHolder extends AbsSearchViewHolder {
    public static final /* synthetic */ int o = 0;
    public String h;
    public final LinearLayout i;
    public final TextView j;
    public final ImageView k;
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9342m;
    public Comment n;

    public final void s2() {
        boolean z;
        int diggCount;
        CharSequence charSequenceLIZ;
        int diggCount2;
        CharSequence charSequenceLIZ2;
        Comment comment = this.n;
        if (comment != null && comment.getUserDigged() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            this.k.setImageDrawable(this.itemView.getContext().getResources().getDrawable(R.drawable.__res_0x7f0854e9));
            this.l.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f060156));
            Comment comment2 = this.n;
            if (comment2 != null) {
                comment2.setUserDigged(1);
            }
            Comment comment3 = this.n;
            if (comment3 != null) {
                diggCount2 = comment3.getDiggCount();
            } else {
                diggCount2 = 0;
            }
            Comment comment4 = this.n;
            if (comment4 != null) {
                comment4.setDiggCount(diggCount2 + 1);
            }
            TextView textView = this.l;
            Comment comment5 = this.n;
            if (comment5 != null && comment5.getDiggCount() == 0) {
                charSequenceLIZ2 = getContext().getText(R.string.__res_0x7f1101cb);
            } else {
                charSequenceLIZ2 = C865630Xqo.LIZ(diggCount2 + 1);
            }
            textView.setText(charSequenceLIZ2);
            return;
        }
        this.k.setImageDrawable(this.itemView.getContext().getResources().getDrawable(R.drawable.__res_0x7f0854ea));
        this.l.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f060198));
        Comment comment6 = this.n;
        if (comment6 != null) {
            comment6.setUserDigged(0);
        }
        Comment comment7 = this.n;
        if (comment7 != null) {
            diggCount = comment7.getDiggCount();
        } else {
            diggCount = 1;
        }
        Comment comment8 = this.n;
        if (comment8 != null) {
            comment8.setDiggCount(diggCount - 1);
        }
        TextView textView2 = this.l;
        Comment comment9 = this.n;
        if (comment9 != null && comment9.getDiggCount() == 0) {
            charSequenceLIZ = getContext().getText(R.string.__res_0x7f1101cb);
        } else {
            charSequenceLIZ = C865630Xqo.LIZ(diggCount - 1);
        }
        textView2.setText(charSequenceLIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchHotSpotCommentItemViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.h = "";
        this.i = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w_i_res_0x7f0a97e2);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.eea);
        this.k = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m5e);
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2ks_res_0x7f0ab9be);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pgt);
        this.f9342m = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(itemView, 446));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS61S0100000_24(this, 76));
    }
}
