package com.ss.android.ugc.aweme.poi.photodraweeview.viewholder;

import X.C1002310c54;
import X.C207593165c;
import X.C207595165e;
import X.InterfaceC1319360kKR;
import Y.ACListenerS57S0100000_20;
import Y.ATListenerS647S0100000_42;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarConfigHolder;
import com.ss.android.ugc.aweme.o.oseekbar.model.SeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.TotalSeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.view.OSeekBar;
import com.ss.android.ugc.aweme.poi.photodraweeview.CustomRelativeLayout;
import com.ss.android.ugc.aweme.poi.photodraweeview.viewholder.PoiVideoVH;
import com.ss.android.ugc.aweme.video.PoiSimPlayerVideoView;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiVideoVH extends C207593165c implements InterfaceC1319360kKR {
    public C207595165e a;
    public Map<String, String> b;
    public final Activity c;
    public boolean d;
    public long e;
    public boolean f;
    public final CustomRelativeLayout g;
    public final FrameLayout h;
    public final PoiSimPlayerVideoView i;
    public final SmartImageView j;
    public final DuxImageView k;
    public final LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public final DuxImageView f11733m;
    public final OSeekBar n;
    public final DuxImageView o;

    @Override // X.InterfaceC1319360kKR
    public final void onComplete() {
    }

    @Override // X.C207593165c
    public final void k2() {
        this.i.LJFF();
    }

    @Override // X.InterfaceC1319360kKR
    public final void onPause() {
        this.k.setVisibility(0);
    }

    @Override // X.C207593165c
    public final void onDestroy() {
        this.i.LJFF();
        this.i.LJIIIZ(this);
        this.i.LJII();
    }

    @Override // X.InterfaceC1319360kKR
    public final void onPlay() {
        this.k.setVisibility(4);
        this.j.setVisibility(4);
    }

    @Override // X.InterfaceC1319360kKR
    public final void onResume() {
        this.k.setVisibility(4);
        this.j.setVisibility(4);
    }

    @Override // X.C207593165c
    public final void h2() {
        this.l.setVisibility(8);
        this.f11733m.setVisibility(0);
        this.g.setDisallowInterceptTouchEvent(true);
    }

    @Override // X.C207593165c
    public final void i2() {
        this.l.setVisibility(0);
        this.f11733m.setVisibility(4);
        this.g.setDisallowInterceptTouchEvent(false);
    }

    @Override // X.C207593165c
    public final void j2() {
        if (Intrinsics.areEqual(this.i.LIZJ(), Boolean.TRUE)) {
            this.i.LJIIJJI();
        }
    }

    public final void m2() {
        if (this.f) {
            Drawable drawable = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f082edb);
            if (drawable != null) {
                DrawableCompat.wrap(drawable);
                Drawable drawableMutate = drawable.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                this.o.setImageDrawable(drawableMutate);
                return;
            }
            return;
        }
        Drawable drawable2 = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f082ee6);
        if (drawable2 == null) {
            return;
        }
        DrawableCompat.wrap(drawable2);
        Drawable drawableMutate2 = drawable2.mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate2, "mutate(...)");
        this.o.setImageDrawable(drawableMutate2);
    }

    @Override // X.InterfaceC1319360kKR
    public final void LJLIL(long j) {
        if (this.e > 0) {
            this.n.setProgress((int) (((j * 100) / r3) + 1.0f));
        }
    }

    public final void l2(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("page_type", "album_video_play_page");
        eventMapBuilderNewBuilder.appendParam("is_video", ProfileManager.VERSION);
        eventMapBuilderNewBuilder.appendParam("section_type", UGCMonitor.TYPE_VIDEO);
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        Map<String, String> map = this.b;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
            }
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("poi_pic_operation", mapBuilder);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiVideoVH(View itemView) {
        Activity activity;
        super(itemView, 3);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Context context = itemView.getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        this.c = activity;
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("poi_repo", 1).getBoolean("poi_head_video_play_mute_status", true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t13);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.g = (CustomRelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t1v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.h = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t15);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.i = (PoiSimPlayerVideoView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t1x);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.j = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t12);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.k = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t1z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.l = linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t10);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.f11733m = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t14);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        OSeekBar oSeekBar = (OSeekBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.n = oSeekBar;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t11);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        DuxImageView duxImageView = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.o = duxImageView;
        m2();
        linearLayout.setBackground(DrawableDslKt.shapeDrawable(new ALambdaS891S0100000_7(itemView, 530)));
        oSeekBar.setMax(100);
        Lazy lazy = OSeekbarConfigHolder.LIZ;
        oSeekBar.setDefaultStyleConfig(new SeekbarConfig().LIZ());
        oSeekBar.setActiveStyleConfig(OSeekbarConfigHolder.LIZIZ());
        oSeekBar.setDragStyleConfig(OSeekbarConfigHolder.LIZJ());
        TotalSeekbarConfig totalSeekbarConfig = new TotalSeekbarConfig();
        totalSeekbarConfig.LJIJ = oSeekBar.getDefaultStyleConfig();
        totalSeekbarConfig.LJIJI = oSeekBar.getActiveStyleConfig();
        totalSeekbarConfig.LJIJJ = oSeekBar.getDragStyleConfig();
        oSeekBar.LIZJ(totalSeekbarConfig);
        oSeekBar.LIZIZ(new SeekBar.OnSeekBarChangeListener() { // from class: X.0WEU
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
                this.a.d = false;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
                PoiVideoVH poiVideoVH = this.a;
                poiVideoVH.d = true;
                poiVideoVH.l2("pull");
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                PoiVideoVH poiVideoVH = this.a;
                if (poiVideoVH.d) {
                    poiVideoVH.i.LJIIJ(i);
                }
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(oSeekBar, new ATListenerS647S0100000_42(this, 9));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS57S0100000_20(this, 140));
    }
}
