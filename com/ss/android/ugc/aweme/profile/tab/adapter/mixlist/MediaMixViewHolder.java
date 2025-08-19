package com.ss.android.ugc.aweme.profile.tab.adapter.mixlist;

import X.C1699130uCy;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.profile.viewmodel.MediaMixListViewModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class MediaMixViewHolder extends JediSimpleViewHolder<MixStruct> {
    public static final /* synthetic */ int h = 0;
    public final MediaMixListViewModel a;
    public final String b;
    public final Integer c;
    public final TextView d;
    public final ImageView e;
    public final AppCompatImageView f;
    public final AppCompatTextView g;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0047  */
    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    /* renamed from: i2, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(final com.ss.android.ugc.aweme.feed.model.MixStruct r5) {
        /*
            r4 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            androidx.appcompat.widget.AppCompatTextView r0 = r4.g
            X.C550070Lb0.LIZ(r5, r0)
            int r1 = r5.mixType
            r2 = 12
            if (r1 == 0) goto L47
            r0 = 2
            if (r1 == r0) goto L1d
            if (r1 == r2) goto L47
        L15:
            com.ss.android.ugc.aweme.profile.viewmodel.MediaMixListViewModel r1 = r4.a
            java.lang.Integer r0 = r4.c
            r1.Zk1(r5, r0)
            return
        L1d:
            android.view.View r0 = r4.itemView
            android.content.Context r1 = r0.getContext()
            r0 = 2131251264(0x7f085040, float:1.8119169E38)
            android.graphics.drawable.Drawable r3 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
            android.view.View r0 = r4.itemView
            android.content.Context r1 = r0.getContext()
            r0 = 2131849107(0x7f116f93, float:1.9331739E38)
            java.lang.String r2 = r1.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            Y.ACListenerS26S0200000_13 r1 = new Y.ACListenerS26S0200000_13
            r0 = 81
            r1.<init>(r4, r5, r0)
            r4.h2(r3, r5, r2, r1)
            goto L15
        L47:
            android.view.View r0 = r4.itemView
            android.content.Context r1 = r0.getContext()
            int r0 = r5.mixType
            if (r0 != r2) goto L67
            r0 = 2131251265(0x7f085041, float:1.811917E38)
        L54:
            android.graphics.drawable.Drawable r2 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
            java.lang.String r1 = r5.mixName
            if (r1 != 0) goto L5e
            java.lang.String r1 = ""
        L5e:
            com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.MediaMixViewHolder$onBind$2 r0 = new com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.MediaMixViewHolder$onBind$2
            r0.<init>()
            r4.h2(r2, r5, r1, r0)
            goto L15
        L67:
            r0 = 2131251131(0x7f084fbb, float:1.81189E38)
            goto L54
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.MediaMixViewHolder.onBind(com.ss.android.ugc.aweme.feed.model.MixStruct):void");
    }

    public final void h2(Drawable drawable, MixStruct mixStruct, String str, View.OnClickListener onClickListener) {
        this.e.setImageDrawable(drawable);
        this.d.setText(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, onClickListener);
        if (C1699130uCy.LIZLLL(mixStruct)) {
            this.f.setVisibility(0);
        } else {
            this.f.setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaMixViewHolder(ViewGroup parent, MediaMixListViewModel mMediaMixListViewModel, String str, View view, Integer num) {
        super(view);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(mMediaMixListViewModel, "mMediaMixListViewModel");
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = mMediaMixListViewModel;
        this.b = str;
        this.c = num;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rev);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.p0o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.et0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.uzj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
    }
}
