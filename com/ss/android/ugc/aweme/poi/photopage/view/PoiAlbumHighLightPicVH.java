package com.ss.android.ugc.aweme.poi.photopage.view;

import X.C0WZH;
import X.C0XNL;
import X.C16GY;
import X.C16H1;
import X.C20787716Ga;
import X.C20788216Gf;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiCoinLabel;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageInfo;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageModel;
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
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PoiAlbumHighLightPicVH extends C0WZH {
    public final C16H1 a;
    public final int b;
    public final String c;
    public final SmartImageView d;
    public final DuxImageView e;
    public final PoiAlbumHighLightDetailView f;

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
        final PhotoData photoData2;
        boolean z;
        String url;
        AlbumPageInfo albumPageInfo = this.a.k.get(this.c);
        if (albumPageInfo != null && (photoData = albumPageInfo.getPhotoData()) != null && (photoData2 = photoData.get(i)) != null) {
            SmartImageView smartImageView = this.d;
            ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = ((UIUtils.getScreenWidth(this.itemView.getContext()) - ((int) UIUtils.dip2Px(this.itemView.getContext(), 24.0f))) * 9) / 16;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
            if (photoData2.getMediaType() == 1) {
                z = true;
                url = photoData2.getVideoCoverUrl();
            } else {
                z = false;
                url = photoData2.getUrl();
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) url);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.autoPlayAnimations(true);
            lightenImageRequestBuilderLoad.with(this.itemView.getContext());
            lightenImageRequestBuilderLoad.into(this.d);
            lightenImageRequestBuilderLoad.display();
            if (z) {
                this.e.setVisibility(0);
            } else {
                this.e.setVisibility(8);
            }
            this.f.D1(photoData2, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumHighLightPicVH.bindData.2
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
                    PoiAlbumHighLightPicVH poiAlbumHighLightPicVH = PoiAlbumHighLightPicVH.this;
                    AlbumPageInfo albumPageInfo2 = poiAlbumHighLightPicVH.a.k.get(poiAlbumHighLightPicVH.c);
                    if (albumPageInfo2 != null) {
                        PoiAlbumHighLightPicVH poiAlbumHighLightPicVH2 = PoiAlbumHighLightPicVH.this;
                        int i2 = i;
                        PhotoData photoData4 = photoData2;
                        PoiBundle poiBundle = poiAlbumHighLightPicVH2.a.j.getPoiBundle();
                        Integer numValueOf = Integer.valueOf(poiAlbumHighLightPicVH2.b);
                        List<TabInfo> value = poiAlbumHighLightPicVH2.a.l.getValue();
                        String str2 = "";
                        if (value == null || (tabInfo2 = value.get(poiAlbumHighLightPicVH2.b)) == null || (tabName = tabInfo2.getTabName()) == null) {
                            tabName = "";
                        }
                        List<PhotoData> photoData5 = albumPageInfo2.getPhotoData();
                        if (photoData5 != null) {
                            photoData3 = photoData5.get(i2);
                        } else {
                            photoData3 = null;
                        }
                        C20788216Gf.LJI(poiBundle, numValueOf, tabName, i2, photoData3, "album_page", "click_album_pic", poiAlbumHighLightPicVH2.a.j.getPoiPicMode(), poiAlbumHighLightPicVH2.a.j.getScreenMode(), null, null, null, Boolean.valueOf(poiAlbumHighLightPicVH2.a.j.isHomePoiStyle()), new ALambdaS493S0200000_20(photoData4, poiAlbumHighLightPicVH2, 72), 7680);
                        Context context = poiAlbumHighLightPicVH2.itemView.getContext();
                        PoiBundle poiBundle2 = poiAlbumHighLightPicVH2.a.j.getPoiBundle();
                        if (poiBundle2 != null) {
                            str = poiBundle2.sessionId;
                        } else {
                            str = null;
                        }
                        PoiBundle poiBundle3 = poiAlbumHighLightPicVH2.a.j.getPoiBundle();
                        boolean showUploadButton = poiAlbumHighLightPicVH2.a.j.getShowUploadButton();
                        Integer tabCount = albumPageInfo2.getTabCount();
                        if (tabCount != null) {
                            iIntValue = tabCount.intValue();
                        } else {
                            iIntValue = 20;
                        }
                        String str3 = poiAlbumHighLightPicVH2.c;
                        AlbumPageModel albumPageModel = poiAlbumHighLightPicVH2.a.e.get(str3);
                        if (albumPageModel == null) {
                            albumPageModel = new AlbumPageModel();
                        }
                        Pair[] pairArr = new Pair[4];
                        pairArr[0] = TuplesKt.to("75_full_flag", poiAlbumHighLightPicVH2.a.j.getScreenMode());
                        pairArr[1] = TuplesKt.to("poi_pic_mode", String.valueOf(poiAlbumHighLightPicVH2.a.j.getPoiPicMode()));
                        List<TabInfo> value2 = poiAlbumHighLightPicVH2.a.l.getValue();
                        if (value2 != null && (tabInfo = value2.get(poiAlbumHighLightPicVH2.b)) != null && (tabName2 = tabInfo.getTabName()) != null) {
                            str2 = tabName2;
                        }
                        pairArr[2] = TuplesKt.to("tab_name", str2);
                        if (poiAlbumHighLightPicVH2.a.C == 1) {
                            strValueOf = String.valueOf(poiAlbumHighLightPicVH2.b);
                        } else {
                            strValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
                        }
                        pairArr[3] = TuplesKt.to("tab_order", strValueOf);
                        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                        C16H1 c16h1 = poiAlbumHighLightPicVH2.a;
                        String str4 = c16h1.B;
                        String str5 = c16h1.F;
                        String str6 = c16h1.G;
                        PoiCoinLabel poiCoinLabel = c16h1.j.getPoiCoinLabel();
                        simpleName = null;
                        C16GY.LIZIZ(context, 0, new C20787716Ga(str, poiBundle3, null, null, null, i2, false, null, null, false, mapHashMapOf, 1, showUploadButton, iIntValue, albumPageInfo2, str3, albumPageModel, str4, str6, str5, poiCoinLabel, null, null, false, false, false, false, null, null, false, false, false, -4192324, 1), poiAlbumHighLightPicVH2.d, null);
                    } else {
                        simpleName = null;
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass2.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho28.v.PoiAlbumHighLightPicVH$bindData$2", "com_ss_android_ugc_aweme_poi_photopage_view_PoiAlbumHighLightPicVH$bindData$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiAlbumHighLightPicVH(View itemView, C16H1 viewModel, int i, String tabId) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.a = viewModel;
        this.b = i;
        this.c = tabId;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tsf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tsd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tsn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tse);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (PoiAlbumHighLightDetailView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        ((RoundedRelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setBorderRadius((int) UIUtils.dip2Px(itemView.getContext(), 4.0f));
    }
}
