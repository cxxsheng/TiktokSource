package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.module.longvideo;

import X.C098F;
import X.C098S;
import X.C1225190hsY;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import defpackage.IPDetailPageCacheManager;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class DPPLongVideoEntInfoModule extends DetailPagePanelAbsModule {
    public final int b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DPPLongVideoEntInfoModule";
    }

    public DPPLongVideoEntInfoModule() {
        super(R.id.gg7);
        this.b = R.id.gg7;
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new C098F());
        qGroupPresenter.add(new C1225190hsY() { // from class: X.098G
            public DuxButton s;

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJIJIL() {
                IPDetailPageCacheManager.LIZLLL(LJJIJLIJ(), "recommend_page_ip_title_info", LJJIZ().getEventType(), null, "ysz_ip_detail_page_from_video_profile");
            }

            @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJJJL(QModel qModel) throws Resources.NotFoundException {
                String str;
                String str2;
                String str3;
                String str4;
                AlbumInfoStruct albumInfoStruct;
                AlbumInfoStruct albumInfoStruct2;
                AlbumInfoStruct albumInfoStruct3;
                AlbumInfoStruct albumInfoStruct4;
                EpisodeInfoStructNew episodeInfoStructNew;
                super.LJJJJJL(qModel);
                DuxButton duxButton = (DuxButton) LJJJJLI(R.id.ggc);
                this.s = duxButton;
                if (duxButton != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS42S0100000_4(this, 259));
                }
                DuxButton duxButton2 = this.s;
                if (duxButton2 != null) {
                    duxButton2.setText("详情");
                }
                DuxButton duxButton3 = this.s;
                if (duxButton3 != null) {
                    duxButton3.LIZ(C2369521HiV.LIZJ.LJ());
                }
                Aweme aweme = LJJIZ().getAweme();
                if (aweme != null) {
                    HashMap map = new HashMap();
                    map.put("enter_from", "recommend_page");
                    map.put("block_type", "ip_title_info");
                    LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
                    String str5 = null;
                    if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
                        str = episodeInfoStructNew.episodeId;
                    } else {
                        str = null;
                    }
                    map.put("episode_id", String.valueOf(str));
                    LVideoBriefStruct lVideoBriefStruct2 = aweme.lvideoBrief;
                    if (lVideoBriefStruct2 != null && (albumInfoStruct4 = lVideoBriefStruct2.albumInfo) != null) {
                        str2 = albumInfoStruct4.albumId;
                    } else {
                        str2 = null;
                    }
                    map.put("album_id", String.valueOf(str2));
                    map.put("group_source", String.valueOf(C1695730u7U.LJJIFFI(aweme)));
                    LVideoBriefStruct lVideoBriefStruct3 = aweme.lvideoBrief;
                    if (lVideoBriefStruct3 != null && (albumInfoStruct3 = lVideoBriefStruct3.albumInfo) != null) {
                        str3 = albumInfoStruct3.compassId;
                    } else {
                        str3 = null;
                    }
                    map.put("ysz_cid", String.valueOf(str3));
                    LVideoBriefStruct lVideoBriefStruct4 = aweme.lvideoBrief;
                    if (lVideoBriefStruct4 != null && (albumInfoStruct2 = lVideoBriefStruct4.albumInfo) != null) {
                        str4 = albumInfoStruct2.title;
                    } else {
                        str4 = null;
                    }
                    map.put("ysz_name", String.valueOf(str4));
                    LVideoBriefStruct lVideoBriefStruct5 = aweme.lvideoBrief;
                    if (lVideoBriefStruct5 != null && (albumInfoStruct = lVideoBriefStruct5.albumInfo) != null) {
                        str5 = albumInfoStruct.albumType;
                    }
                    map.put("ysz_type", String.valueOf(str5));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("lvideo_info_show", map, "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.longvideo.DPPLongVideoEntDetailBntPresenter", "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.longvideo.DPPLongVideoEntDetailBntPresenter", "mobShow", "()V", "0");
                }
            }
        });
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule
    public final int LJIIZILJ(DetailPagePanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (C098S.LIZ(Boolean.valueOf(params.f9845m))) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        ViewStub viewStub;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, this.b);
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewStub) && (viewStub = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            viewStub.setLayoutResource(R.layout.__res_0x7f0d085c);
            return viewStub;
        }
        return new View(context);
    }
}
