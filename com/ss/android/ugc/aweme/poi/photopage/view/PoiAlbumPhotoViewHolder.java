package com.ss.android.ugc.aweme.poi.photopage.view;

import X.C0WZ6;
import X.C0WZH;
import X.C0XNL;
import X.C16GY;
import X.C16H1;
import X.C20787716Ga;
import X.C20788216Gf;
import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.base.Strings;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiCoinLabel;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageInfo;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageModel;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageStatus;
import com.ss.android.ugc.aweme.poi.photopage.model.PhotoData;
import com.ss.android.ugc.aweme.poi.photopage.model.TabInfo;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.views.RoundedRelativeLayout;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PoiAlbumPhotoViewHolder extends C0WZH {
    public final C16H1 a;
    public final int b;
    public final String c;
    public final RoundedRelativeLayout d;
    public final SmartImageView e;
    public final DuxTextView f;
    public final LinearLayout g;
    public final AppCompatImageView h;
    public final View i;

    @Override // X.C0WZH
    public final void h2() {
    }

    @Override // X.C0WZH
    public final void i2() {
    }

    @Override // X.C0WZH
    public final void j2() {
    }

    @Override // X.C0WZH
    public final void k2() {
    }

    @Override // X.C0WZH
    public final void l2() {
    }

    @Override // X.C0WZH
    public final void m2(boolean z) {
    }

    @Override // X.C0WZH
    public final void bindData(final int i) {
        List<PhotoData> photoData;
        PhotoData photoData2;
        String tabName;
        int i2;
        AlbumPageInfo albumPageInfo = this.a.k.get(this.c);
        if (albumPageInfo != null && (photoData = albumPageInfo.getPhotoData()) != null && (photoData2 = photoData.get(i)) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) photoData2.getUrl());
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.autoPlayAnimations(true);
            lightenImageRequestBuilderLoad.with(this.itemView.getContext());
            lightenImageRequestBuilderLoad.into(this.e);
            lightenImageRequestBuilderLoad.display();
            DuxTextView duxTextView = this.f;
            if (!Strings.isNullOrEmpty(photoData2.getNameForShow())) {
                tabName = photoData2.getNameForShow();
            } else {
                tabName = photoData2.getTabName();
            }
            duxTextView.setText(tabName);
            this.d.setBorderRadius((int) UIUtils.dip2Px(this.itemView.getContext(), 4.0f));
            photoData2.setTabId(this.c);
            photoData2.setIndex(Integer.valueOf(i));
            AlbumPageStatus value = this.a.i.getValue();
            if (value != null) {
                int i3 = C0WZ6.LIZ[value.ordinal()];
                if (i3 != 1) {
                    if (i3 == 2) {
                        this.g.setVisibility(0);
                        AppCompatImageView appCompatImageView = this.h;
                        if (photoData2.getSelected()) {
                            i2 = R.drawable.__res_0x7f084c5d;
                        } else {
                            i2 = R.drawable.__res_0x7f084c5f;
                        }
                        appCompatImageView.setBackgroundResource(i2);
                        if (this.a.y.size() >= 5 && !photoData2.getSelected()) {
                            this.i.setVisibility(0);
                        } else {
                            this.i.setVisibility(4);
                        }
                    }
                } else {
                    this.g.setVisibility(4);
                    this.i.setVisibility(4);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumPhotoViewHolder.bindData.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                    String simpleName;
                    String tabName2;
                    PhotoData photoData3;
                    String str;
                    int iIntValue;
                    String strValueOf;
                    TabInfo tabInfo;
                    String tabName3;
                    TabInfo tabInfo2;
                    PoiAlbumPhotoViewHolder poiAlbumPhotoViewHolder = PoiAlbumPhotoViewHolder.this;
                    AlbumPageInfo albumPageInfo2 = poiAlbumPhotoViewHolder.a.k.get(poiAlbumPhotoViewHolder.c);
                    if (albumPageInfo2 != null) {
                        PoiAlbumPhotoViewHolder poiAlbumPhotoViewHolder2 = PoiAlbumPhotoViewHolder.this;
                        int i4 = i;
                        PoiBundle poiBundle = poiAlbumPhotoViewHolder2.a.j.getPoiBundle();
                        Integer numValueOf = Integer.valueOf(poiAlbumPhotoViewHolder2.b);
                        List<TabInfo> value2 = poiAlbumPhotoViewHolder2.a.l.getValue();
                        String str2 = "";
                        if (value2 == null || (tabInfo2 = value2.get(poiAlbumPhotoViewHolder2.b)) == null || (tabName2 = tabInfo2.getTabName()) == null) {
                            tabName2 = "";
                        }
                        List<PhotoData> photoData4 = albumPageInfo2.getPhotoData();
                        if (photoData4 != null) {
                            photoData3 = photoData4.get(i4);
                        } else {
                            photoData3 = null;
                        }
                        C20788216Gf.LJI(poiBundle, numValueOf, tabName2, i4, photoData3, "album_page", "click_album_pic", poiAlbumPhotoViewHolder2.a.j.getPoiPicMode(), poiAlbumPhotoViewHolder2.a.j.getScreenMode(), null, null, null, Boolean.valueOf(poiAlbumPhotoViewHolder2.a.j.isHomePoiStyle()), new ALambdaS904S0100000_20(poiAlbumPhotoViewHolder2, 264), 7680);
                        Context context = poiAlbumPhotoViewHolder2.itemView.getContext();
                        PoiBundle poiBundle2 = poiAlbumPhotoViewHolder2.a.j.getPoiBundle();
                        if (poiBundle2 != null) {
                            str = poiBundle2.sessionId;
                        } else {
                            str = null;
                        }
                        PoiBundle poiBundle3 = poiAlbumPhotoViewHolder2.a.j.getPoiBundle();
                        boolean showUploadButton = poiAlbumPhotoViewHolder2.a.j.getShowUploadButton();
                        Integer tabCount = albumPageInfo2.getTabCount();
                        if (tabCount != null) {
                            iIntValue = tabCount.intValue();
                        } else {
                            iIntValue = 20;
                        }
                        String str3 = poiAlbumPhotoViewHolder2.c;
                        AlbumPageModel albumPageModel = poiAlbumPhotoViewHolder2.a.e.get(str3);
                        if (albumPageModel == null) {
                            albumPageModel = new AlbumPageModel();
                        }
                        Pair[] pairArr = new Pair[4];
                        pairArr[0] = TuplesKt.to("75_full_flag", poiAlbumPhotoViewHolder2.a.j.getScreenMode());
                        pairArr[1] = TuplesKt.to("poi_pic_mode", String.valueOf(poiAlbumPhotoViewHolder2.a.j.getPoiPicMode()));
                        List<TabInfo> value3 = poiAlbumPhotoViewHolder2.a.l.getValue();
                        if (value3 != null && (tabInfo = value3.get(poiAlbumPhotoViewHolder2.b)) != null && (tabName3 = tabInfo.getTabName()) != null) {
                            str2 = tabName3;
                        }
                        pairArr[2] = TuplesKt.to("tab_name", str2);
                        if (poiAlbumPhotoViewHolder2.a.C == 1) {
                            strValueOf = String.valueOf(poiAlbumPhotoViewHolder2.b);
                        } else {
                            strValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
                        }
                        pairArr[3] = TuplesKt.to("tab_order", strValueOf);
                        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                        C16H1 c16h1 = poiAlbumPhotoViewHolder2.a;
                        String str4 = c16h1.B;
                        String str5 = c16h1.F;
                        String str6 = c16h1.G;
                        PoiCoinLabel poiCoinLabel = c16h1.j.getPoiCoinLabel();
                        simpleName = null;
                        C16GY.LIZIZ(context, 0, new C20787716Ga(str, poiBundle3, null, null, null, i4, false, null, null, false, mapHashMapOf, 1, showUploadButton, iIntValue, albumPageInfo2, str3, albumPageModel, str4, str6, str5, poiCoinLabel, null, null, false, false, false, false, null, null, false, false, false, -4192324, 1), poiAlbumPhotoViewHolder2.e, null);
                    } else {
                        simpleName = null;
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass1.toString());
                            sb.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho28.v.PoiAlbumPhotoViewHolder$bindData$1", "com_ss_android_ugc_aweme_poi_photopage_view_PoiAlbumPhotoViewHolder$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, new ACListenerS18S0200000_4(this, photoData2, 294));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiAlbumPhotoViewHolder(View itemView, C16H1 viewModel, int i, String tabId) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.a = viewModel;
        this.b = i;
        this.c = tabId;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pqt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (RoundedRelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.s_8_res_0x7f0a7f25);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ta7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xoy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xox);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.h = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hvs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
    }
}
