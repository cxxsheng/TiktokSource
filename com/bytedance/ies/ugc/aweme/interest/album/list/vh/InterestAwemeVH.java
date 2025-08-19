package com.bytedance.ies.ugc.aweme.interest.album.list.vh;

import X.C1078580e45;
import X.C10K4;
import X.C21629419e5;
import X.C21629519e6;
import X.C2180391AEw;
import X.C2227308hI;
import X.InterfaceC2180351AEs;
import Y.ACListenerS26S0200000_13;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes6.dex */
public final class InterestAwemeVH extends RecyclerView.ViewHolder implements InterfaceC2180351AEs<Aweme> {
    public final C2180391AEw<Aweme, ?, ?> a;
    public final Context b;
    public final SmartImageView c;
    public final ImageView d;
    public final ImageView e;
    public final TextView f;
    public Aweme g;
    public final Lazy h;

    @Override // X.InterfaceC2180351AEs
    public final void unbind() {
        Intrinsics.checkNotNullParameter(this, "this");
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2() throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.g
            if (r0 == 0) goto L70
            com.ss.android.ugc.aweme.feed.model.AwemeStatistics r0 = r0.getStatistics()
            if (r0 == 0) goto L70
            long r0 = r0.getDiggCount()
        Le:
            java.lang.String r5 = X.C1HGI.LIZIZ(r0)
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.String"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.g
            if (r0 == 0) goto L6e
            int r1 = r0.getUserDigg()
            r0 = 1
            if (r1 != r0) goto L6e
        L22:
            r4 = 0
            if (r0 == 0) goto L62
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r3 = r0.getApplicationContext()
            android.content.Context r0 = r6.b
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131099676(0x7f06001c, float:1.7811712E38)
            int r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r1, r0)
            java.lang.String r0 = "ctx"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r0 = 2131242236(0x7f082cfc, float:1.8100858E38)
            android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r3, r0)
            if (r0 == 0) goto L60
            androidx.core.graphics.drawable.DrawableCompat.wrap(r0)
            android.graphics.drawable.Drawable r1 = r0.mutate()
            java.lang.String r0 = "mutate(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            androidx.core.graphics.drawable.DrawableCompat.setTint(r1, r2)
        L55:
            android.widget.TextView r0 = r6.f
            r0.setText(r5)
            android.widget.TextView r0 = r6.f
            r0.setCompoundDrawablesRelativeWithIntrinsicBounds(r1, r4, r4, r4)
            return
        L60:
            r1 = r4
            goto L55
        L62:
            android.app.Application r1 = com.bytedance.ies.ugc.aweme.dito.utils.ApplicationUtil.LIZ()
            r0 = 2131251387(0x7f0850bb, float:1.8119418E38)
            android.graphics.drawable.Drawable r1 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
            goto L55
        L6e:
            r0 = 0
            goto L22
        L70:
            r0 = 0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.interest.album.list.vh.InterestAwemeVH.h2():void");
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) throws Resources.NotFoundException {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 13 && (event.LIZIZ instanceof String)) {
            Aweme aweme = this.g;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid, event.LIZIZ)) {
                h2();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterestAwemeVH(View itemView, C2180391AEw<Aweme, ?, ?> fluentManager) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(fluentManager, "fluentManager");
        this.a = fluentManager;
        this.b = itemView.getContext();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mg__res_0x7f0a544d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mg0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mg_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1jx_res_0x7f0ab34d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.h = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS844S0100000_13(this, 59));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS26S0200000_13(itemView, this, 5));
    }

    @Override // X.InterfaceC2180351AEs
    public final void d(Aweme aweme, int i, C1078580e45 query, C2180391AEw<Aweme, ?, ?> manager) throws Resources.NotFoundException {
        UrlModel cover;
        Video video;
        Aweme data = aweme;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.g = data;
        ViewExtensionsKt.makeGone(this.d);
        Aweme aweme2 = this.g;
        if (aweme2 != null && (video = aweme2.getVideo()) != null) {
            cover = video.getCover();
        } else {
            cover = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(CameraPositionSearchWaitTime.DEFAULT));
        lightenImageRequestBuilderLoad.LJIILLIIL = 0;
        lightenImageRequestBuilderLoad.into(this.c);
        lightenImageRequestBuilderLoad.callerId("interest_album");
        lightenImageRequestBuilderLoad.display((ImageDisplayListener) this.h.getValue());
        h2();
        if (C21629519e6.LJJJIL(this.g)) {
            ImageView imageView = this.e;
            ViewExtentionKt.LIZIZ(imageView, PhotosService.LIZIZ.LJJIJL(imageView, this.g));
        } else {
            ViewExtensionsKt.makeGone(this.e);
        }
        EventBusWrapper.register(this);
    }
}
