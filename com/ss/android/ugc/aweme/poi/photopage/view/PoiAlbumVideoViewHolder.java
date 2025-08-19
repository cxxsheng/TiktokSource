package com.ss.android.ugc.aweme.poi.photopage.view;

import X.C0WRG;
import X.C0WZH;
import X.C0XNL;
import X.C16GY;
import X.C16H1;
import X.C20787716Ga;
import X.C20788216Gf;
import X.InterfaceC1319360kKR;
import X.InterfaceC811340VlR;
import Y.ACListenerS33S0200000_20;
import Y.ACListenerS57S0100000_20;
import Y.AObjectS158S0100000_20;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.photopage.fragment.PoiAlbumFragment;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageInfo;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageModel;
import com.ss.android.ugc.aweme.poi.photopage.model.PhotoData;
import com.ss.android.ugc.aweme.poi.photopage.model.TabInfo;
import com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumVideoViewHolder;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.video.PoiSimPlayerVideoView;
import com.ss.android.ugc.aweme.views.RoundedRelativeLayout;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PoiAlbumVideoViewHolder extends C0WZH {
    public final C16H1 a;
    public final int b;
    public final String c;
    public final PoiAlbumFragment d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final PoiSimPlayerVideoView h;
    public final SmartImageView i;
    public final DuxImageView j;
    public final DuxImageView k;
    public final PoiAlbumHighLightDetailView l;

    /* renamed from: m, reason: collision with root package name */
    public final C0WRG f11738m;

    @Override // X.C0WZH
    public final void h2() {
        this.h.LJII();
    }

    @Override // X.C0WZH
    public final void i2() {
        this.h.LJFF();
        this.h.LJIIIZ(this.f11738m);
    }

    @Override // X.C0WZH
    public final void k2() {
        this.e = false;
        if (Intrinsics.areEqual(this.h.LIZLLL(), Boolean.TRUE)) {
            this.h.LJFF();
        }
    }

    public final boolean p2() {
        if (this.e && !this.g && Intrinsics.areEqual(this.h.LIZLLL(), Boolean.FALSE)) {
            return true;
        }
        return false;
    }

    @Override // X.C0WZH
    public final void j2() {
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("poi_repo", 1).getBoolean("poi_head_video_play_mute_status", true);
        o2();
        this.h.setMute(this.f);
        if (p2()) {
            this.h.LJIIL();
        } else {
            if (Intrinsics.areEqual(this.h.LIZLLL(), Boolean.TRUE)) {
                return;
            }
            this.j.setVisibility(0);
            this.i.setVisibility(0);
        }
    }

    @Override // X.C0WZH
    public final void l2() {
        this.e = true;
        if (p2()) {
            this.h.LJIIJJI();
            this.j.setVisibility(4);
            this.i.setVisibility(4);
        } else {
            if (!Intrinsics.areEqual(this.h.LIZLLL(), Boolean.FALSE)) {
                return;
            }
            this.j.setVisibility(0);
            this.i.setVisibility(0);
        }
    }

    public final void o2() {
        if (this.f) {
            Drawable drawable = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f082edb);
            if (drawable != null) {
                DrawableCompat.wrap(drawable);
                Drawable drawableMutate = drawable.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                this.k.setImageDrawable(drawableMutate);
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
        this.k.setImageDrawable(drawableMutate2);
    }

    @Override // X.C0WZH
    public final void m2(boolean z) {
        if (z) {
            if (p2()) {
                this.h.LJIIL();
                return;
            } else {
                if (!Intrinsics.areEqual(this.h.LIZLLL(), Boolean.FALSE)) {
                    return;
                }
                this.j.setVisibility(0);
                this.i.setVisibility(0);
                return;
            }
        }
        this.h.LJFF();
    }

    @Override // X.C0WZH
    public final void bindData(final int i) {
        List<PhotoData> photoData;
        final PhotoData photoData2;
        MutableLiveData<String> mutableLiveData;
        AlbumPageInfo albumPageInfo = this.a.k.get(this.c);
        if (albumPageInfo != null && (photoData = albumPageInfo.getPhotoData()) != null && (photoData2 = photoData.get(i)) != null) {
            String videoId = photoData2.getVideoId();
            String videoUrl = photoData2.getVideoUrl();
            if (!TextUtils.isEmpty(videoId) && !TextUtils.isEmpty(videoUrl)) {
                PoiSimPlayerVideoView poiSimPlayerVideoView = this.h;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.a.a);
                Intrinsics.checkNotNull(videoId);
                sb.append(videoId);
                String strRelease = StringBuilderCache.release(sb);
                Intrinsics.checkNotNull(videoUrl);
                poiSimPlayerVideoView.LIZIZ(strRelease, videoId, videoUrl);
                this.h.LJIIIZ(this.f11738m);
                this.h.LIZ(this.f11738m);
                this.h.LJI();
                this.h.setMute(this.f);
            }
            o2();
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) photoData2.getVideoCoverUrl());
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.with(this.itemView.getContext());
            lightenImageRequestBuilderLoad.into(this.i);
            lightenImageRequestBuilderLoad.display();
            PoiAlbumFragment poiAlbumFragment = this.d;
            if (poiAlbumFragment != null && (mutableLiveData = this.a.o) != null) {
                mutableLiveData.observe(poiAlbumFragment, new AObjectS158S0100000_20(this, 73));
            }
            if (photoData2.getHighlight() != null) {
                this.l.setVisibility(0);
                this.l.D1(photoData2, true);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumVideoViewHolder.bindData.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass2.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass2 anonymousClass2, View view) {
                    String simpleName;
                    String tabName;
                    PhotoData photoData3;
                    String str;
                    int iIntValue;
                    String strValueOf;
                    TabInfo tabInfo;
                    String tabName2;
                    TabInfo tabInfo2;
                    PoiAlbumVideoViewHolder poiAlbumVideoViewHolder = PoiAlbumVideoViewHolder.this;
                    AlbumPageInfo albumPageInfo2 = poiAlbumVideoViewHolder.a.k.get(poiAlbumVideoViewHolder.c);
                    if (albumPageInfo2 != null) {
                        final PoiAlbumVideoViewHolder poiAlbumVideoViewHolder2 = PoiAlbumVideoViewHolder.this;
                        int i2 = i;
                        PhotoData photoData4 = photoData2;
                        PoiBundle poiBundle = poiAlbumVideoViewHolder2.a.j.getPoiBundle();
                        Integer numValueOf = Integer.valueOf(poiAlbumVideoViewHolder2.b);
                        List<TabInfo> value = poiAlbumVideoViewHolder2.a.l.getValue();
                        String str2 = "";
                        if (value == null || (tabInfo2 = value.get(poiAlbumVideoViewHolder2.b)) == null || (tabName = tabInfo2.getTabName()) == null) {
                            tabName = "";
                        }
                        List<PhotoData> photoData5 = albumPageInfo2.getPhotoData();
                        if (photoData5 != null) {
                            photoData3 = photoData5.get(i2);
                        } else {
                            photoData3 = null;
                        }
                        C20788216Gf.LJI(poiBundle, numValueOf, tabName, i2, photoData3, "album_page", "click_album_pic", poiAlbumVideoViewHolder2.a.j.getPoiPicMode(), poiAlbumVideoViewHolder2.a.j.getScreenMode(), null, null, null, Boolean.valueOf(poiAlbumVideoViewHolder2.a.j.isHomePoiStyle()), new ALambdaS493S0200000_20(photoData4, poiAlbumVideoViewHolder2, 73), 7680);
                        Context context = poiAlbumVideoViewHolder2.itemView.getContext();
                        PoiBundle poiBundle2 = poiAlbumVideoViewHolder2.a.j.getPoiBundle();
                        if (poiBundle2 != null) {
                            str = poiBundle2.sessionId;
                        } else {
                            str = null;
                        }
                        PoiBundle poiBundle3 = poiAlbumVideoViewHolder2.a.j.getPoiBundle();
                        boolean showUploadButton = poiAlbumVideoViewHolder2.a.j.getShowUploadButton();
                        Integer tabCount = albumPageInfo2.getTabCount();
                        if (tabCount != null) {
                            iIntValue = tabCount.intValue();
                        } else {
                            iIntValue = 20;
                        }
                        String str3 = poiAlbumVideoViewHolder2.c;
                        AlbumPageModel albumPageModel = poiAlbumVideoViewHolder2.a.e.get(str3);
                        if (albumPageModel == null) {
                            albumPageModel = new AlbumPageModel();
                        }
                        Pair[] pairArr = new Pair[4];
                        pairArr[0] = TuplesKt.to("75_full_flag", poiAlbumVideoViewHolder2.a.j.getScreenMode());
                        pairArr[1] = TuplesKt.to("poi_pic_mode", String.valueOf(poiAlbumVideoViewHolder2.a.j.getPoiPicMode()));
                        List<TabInfo> value2 = poiAlbumVideoViewHolder2.a.l.getValue();
                        if (value2 != null && (tabInfo = value2.get(poiAlbumVideoViewHolder2.b)) != null && (tabName2 = tabInfo.getTabName()) != null) {
                            str2 = tabName2;
                        }
                        pairArr[2] = TuplesKt.to("tab_name", str2);
                        if (poiAlbumVideoViewHolder2.a.C == 1) {
                            strValueOf = String.valueOf(poiAlbumVideoViewHolder2.b);
                        } else {
                            strValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
                        }
                        pairArr[3] = TuplesKt.to("tab_order", strValueOf);
                        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                        C16H1 c16h1 = poiAlbumVideoViewHolder2.a;
                        C16GY.LIZIZ(context, 0, new C20787716Ga(str, poiBundle3, null, null, null, i2, false, null, null, false, mapHashMapOf, 1, showUploadButton, iIntValue, albumPageInfo2, str3, albumPageModel, c16h1.B, c16h1.G, c16h1.F, c16h1.j.getPoiCoinLabel(), null, null, false, false, false, false, null, null, false, false, false, -4192324, 1), poiAlbumVideoViewHolder2.i, new InterfaceC811340VlR() { // from class: X.0WYp
                            @Override // X.InterfaceC811340VlR
                            public final void onDialogDismiss() {
                                PoiAlbumVideoViewHolder poiAlbumVideoViewHolder3 = poiAlbumVideoViewHolder2;
                                poiAlbumVideoViewHolder3.g = false;
                                poiAlbumVideoViewHolder3.h.LJI();
                                poiAlbumVideoViewHolder2.j2();
                            }

                            @Override // X.InterfaceC811340VlR
                            public final void onDialogShow() {
                                PoiAlbumVideoViewHolder poiAlbumVideoViewHolder3 = poiAlbumVideoViewHolder2;
                                poiAlbumVideoViewHolder3.g = true;
                                poiAlbumVideoViewHolder3.h.LJFF();
                            }
                        });
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(anonymousClass2.toString());
                            sb2.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho28.v.PoiAlbumVideoViewHolder$bindData$2", "com_ss_android_ugc_aweme_poi_photopage_view_PoiAlbumVideoViewHolder$bindData$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0WRG] */
    public PoiAlbumVideoViewHolder(View itemView, C16H1 viewModel, int i, String tabId, PoiAlbumFragment poiAlbumFragment) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.a = viewModel;
        this.b = i;
        this.c = tabId;
        this.d = poiAlbumFragment;
        this.e = true;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tsj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RoundedRelativeLayout roundedRelativeLayout = (RoundedRelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tso);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.h = (PoiSimPlayerVideoView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tsk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.i = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tsn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        DuxImageView duxImageView = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.j = duxImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tsm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        DuxImageView duxImageView2 = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.k = duxImageView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tse);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.l = (PoiAlbumHighLightDetailView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.f11738m = new InterfaceC1319360kKR() { // from class: X.0WRG
            @Override // X.InterfaceC1319360kKR
            public final void LJLIL(long j) {
            }

            @Override // X.InterfaceC1319360kKR
            public final void onComplete() {
            }

            @Override // X.InterfaceC1319360kKR
            public final void onPause() {
                this.a.j.setVisibility(0);
            }

            @Override // X.InterfaceC1319360kKR
            public final void onPlay() {
                this.a.j.setVisibility(4);
                this.a.i.setVisibility(4);
            }

            @Override // X.InterfaceC1319360kKR
            public final void onResume() {
                this.a.j.setVisibility(4);
                this.a.i.setVisibility(4);
            }
        };
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("poi_repo", 1).getBoolean("poi_head_video_play_mute_status", true);
        roundedRelativeLayout.setBorderRadius((int) UIUtils.dip2Px(itemView.getContext(), 4.0f));
        ViewGroup.LayoutParams layoutParams = roundedRelativeLayout.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = ((UIUtils.getScreenWidth(itemView.getContext()) - ((int) UIUtils.dip2Px(itemView.getContext(), 24.0f))) * 9) / 16;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(roundedRelativeLayout, layoutParams);
        duxImageView2.setBackground(DrawableDslKt.shapeDrawable(new ALambdaS891S0100000_7(itemView, 535)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS57S0100000_20(this, 141));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView2, new ACListenerS33S0200000_20(this, duxImageView2, 76));
    }
}
