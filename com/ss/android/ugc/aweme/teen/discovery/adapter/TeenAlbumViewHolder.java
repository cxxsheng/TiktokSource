package com.ss.android.ugc.aweme.teen.discovery.adapter;

import X.AbstractC1306360jzT;
import X.C10K4;
import X.C1295300jhd;
import X.C1298460jmj;
import X.C1306370jzU;
import X.C1309370k4K;
import X.C2227308hI;
import X.C555670Lk2;
import X.C874400YBv;
import X.InterfaceC1304990jxG;
import X.InterfaceC1306350jzS;
import android.content.res.Resources;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.app.ActivityOptionsCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.IconStruct;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenAlbumStatus;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.discovery.adapter.TeenAlbumViewHolder;
import com.ss.android.ugc.aweme.teen.discovery.api.ITeenAlbumViewHolder;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenAlbumViewHolder extends AbstractC1306360jzT implements InterfaceC1304990jxG, ITeenAlbumViewHolder {
    public static final Lazy<int[]> q = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(569));
    public final View d;
    public final Function1<String, Boolean> e;
    public final boolean f;
    public final TextView g;
    public final TextView h;
    public final SmartImageView i;
    public final LinearLayout j;
    public final TextView k;
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public TeenAlbumInfo f12955m;
    public LightenImageRequestBuilder n;
    public boolean o;
    public int p;

    @Override // com.ss.android.ugc.aweme.teen.discovery.api.ITeenAlbumViewHolder
    public final void stopGif() {
    }

    @Override // X.AbstractC1306360jzT
    public final void LJJIL() {
        C1298460jmj.LIZ.onEvent("teen_album_show", h2());
    }

    @Override // X.AbstractC1306360jzT, X.InterfaceC1306300jzN
    public final void LLJILJIL() {
        super.LLJILJIL();
        this.i.setAttached(true);
        this.i.setUserVisibleHint(true);
    }

    @Override // X.AbstractC1306360jzT, X.InterfaceC1306300jzN
    public final void onDetached() {
        this.b = false;
        this.i.setAttached(false);
        this.i.setUserVisibleHint(false);
    }

    @Override // com.ss.android.ugc.aweme.teen.discovery.api.ITeenAlbumViewHolder
    public final void showGif() {
        C1298460jmj.LIZ.onEvent("teen_album_cover_play", h2());
    }

    public final Map<String, String> h2() {
        String albumId;
        String title;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        TeenAlbumInfo teenAlbumInfo = this.f12955m;
        String strLJIIIIZZ = null;
        if (teenAlbumInfo != null) {
            albumId = teenAlbumInfo.getAlbumId();
        } else {
            albumId = null;
        }
        eventMapBuilderNewBuilder.appendParam("album_id", albumId);
        TeenAlbumInfo teenAlbumInfo2 = this.f12955m;
        if (teenAlbumInfo2 != null) {
            title = teenAlbumInfo2.getTitle();
        } else {
            title = null;
        }
        eventMapBuilderNewBuilder.appendParam("album_title", title);
        eventMapBuilderNewBuilder.appendParam("show_type", "");
        TeenAlbumInfo teenAlbumInfo3 = this.f12955m;
        if (teenAlbumInfo3 != null) {
            strLJIIIIZZ = C1309370k4K.LJIIIIZZ(teenAlbumInfo3);
        }
        eventMapBuilderNewBuilder.appendParam("source", strLJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("rank", this.p);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        TeenAlbumInfo teenAlbumInfo4 = this.f12955m;
        if (teenAlbumInfo4 != null) {
            Intrinsics.checkNotNull(mapBuilder);
            mapBuilder.put("album_cover_type", C1306370jzU.LIZ(teenAlbumInfo4));
            mapBuilder.put("album_label_type", C1306370jzU.LIZIZ(teenAlbumInfo4));
        }
        mapBuilder.putAll(this.a.LLIIZ());
        if (this.a.getEnterMethod().length() > 0) {
            Intrinsics.checkNotNull(mapBuilder);
            mapBuilder.put("enter_method", this.a.getEnterMethod());
        }
        Intrinsics.checkNotNull(mapBuilder);
        return mapBuilder;
    }

    @Override // X.InterfaceC1304990jxG
    public final void p(TeenAlbumInfo album) {
        Intrinsics.checkNotNullParameter(album, "album");
        this.f12955m = album;
    }

    @Override // com.ss.android.ugc.aweme.teen.discovery.api.ITeenAlbumViewHolder
    public final void bind(TeenAlbumInfo albumInfo, final int i) throws Resources.NotFoundException {
        int iIntValue;
        long jLongValue;
        Long playTimes;
        Integer totalEpisode;
        LightenImageRequestBuilder lightenImageRequestBuilder;
        Intrinsics.checkNotNullParameter(albumInfo, "albumInfo");
        this.o = true;
        this.f12955m = albumInfo;
        this.p = i;
        UrlModel clipCover = albumInfo.getClipCover();
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = this.n;
        if (lightenImageRequestBuilderLoad == null || this.o) {
            lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(clipCover));
        }
        this.n = lightenImageRequestBuilderLoad;
        int[] iArrLIZ = C10K4.LIZ(201);
        if (iArrLIZ != null && (lightenImageRequestBuilder = this.n) != null) {
            lightenImageRequestBuilder.LIZLLL(iArrLIZ);
        }
        LightenImageRequestBuilder lightenImageRequestBuilder2 = this.n;
        if (lightenImageRequestBuilder2 != null) {
            lightenImageRequestBuilder2.into(this.i);
            lightenImageRequestBuilder2.callerId("Vertical");
            lightenImageRequestBuilder2.actualImageScaleType(ScaleType.FIT_XY);
            lightenImageRequestBuilder2.display(new C555670Lk2("teen_album"));
        }
        if (this.a.VI()) {
            if (albumInfo.getIcon() == null) {
                this.j.setVisibility(8);
            } else {
                IconStruct icon = albumInfo.getIcon();
                if (icon != null) {
                    Integer iconType = icon.getIconType();
                    if (iconType != null && iconType.intValue() == 1) {
                        this.j.setVisibility(0);
                        String iconText = icon.getIconText();
                        if (iconText != null && iconText.length() != 0) {
                            this.k.setText(icon.getIconText());
                        } else {
                            this.k.setText(this.d.getContext().getString(R.string.__res_0x7f118839));
                        }
                    } else {
                        this.j.setVisibility(8);
                    }
                }
            }
        }
        TextView textView = this.l;
        Resources resources = this.d.getContext().getResources();
        Object[] objArr = new Object[1];
        TeenAlbumStatus status = albumInfo.getStatus();
        if (status != null && (totalEpisode = status.getTotalEpisode()) != null) {
            iIntValue = totalEpisode.intValue();
        } else {
            iIntValue = 1;
        }
        objArr[0] = Integer.valueOf(iIntValue);
        textView.setText(resources.getString(R.string.__res_0x7f118838, objArr));
        this.g.setText(albumInfo.getTitle());
        if (C1295300jhd.LIZ()) {
            this.g.setHeight(UnitUtils.dp2px(40));
        }
        TeenAlbumStatus status2 = albumInfo.getStatus();
        if (status2 != null && (playTimes = status2.getPlayTimes()) != null) {
            jLongValue = playTimes.longValue();
        } else {
            jLongValue = 0;
        }
        String string = this.d.getContext().getResources().getString(R.string.__res_0x7f11883a, C874400YBv.LIZ(jLongValue));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.h.setText(string);
        final String str = this.a.LLIIZ().get("enter_from");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, new View.OnClickListener() { // from class: X.0jzQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1306330jzQ.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1306330jzQ viewOnClickListenerC1306330jzQ, View view) {
                String str2;
                String albumId;
                String str3;
                viewOnClickListenerC1306330jzQ.getClass();
                Boolean boolLIZIZ = UiExtKt.LIZIZ(view);
                String simpleName = null;
                if (boolLIZIZ != null) {
                    boolLIZIZ.booleanValue();
                    TeenAlbumViewHolder teenAlbumViewHolder = viewOnClickListenerC1306330jzQ.a;
                    C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(teenAlbumViewHolder.i, teenAlbumViewHolder.d.getWidth(), viewOnClickListenerC1306330jzQ.a.d.getHeight());
                    Intrinsics.checkNotNullExpressionValue(c1eaqLIZ, "makeClipRevealAnimation(...)");
                    C1311270k7O c1311270k7OLJFF = C1311260k7N.LJFF();
                    c1311270k7OLJFF.LIZIZ = "Feed";
                    c1311270k7OLJFF.LIZJ = "Album";
                    c1311270k7OLJFF.LJIIJJI = 0;
                    Pair[] pairArr = new Pair[4];
                    pairArr[0] = TuplesKt.to("enter_from", viewOnClickListenerC1306330jzQ.a.a.LLIIZ().get("enter_from"));
                    pairArr[1] = TuplesKt.to("channel_id", viewOnClickListenerC1306330jzQ.a.a.LLIIZ().get("channel_id"));
                    pairArr[2] = TuplesKt.to("channel_title", viewOnClickListenerC1306330jzQ.a.a.LLIIZ().get("channel_title"));
                    String str4 = "";
                    if (!Intrinsics.areEqual(str, "personal_homepage_favourite")) {
                        str2 = "";
                    } else {
                        str2 = "favourite_video";
                    }
                    pairArr[3] = TuplesKt.to("enter_position", str2);
                    HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                    if (viewOnClickListenerC1306330jzQ.a.f) {
                        mapHashMapOf.put("personal_homepage_tab", "collect");
                    }
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(viewOnClickListenerC1306330jzQ.a.a.getActivityContext(), "//teen_mode_only/album_detail");
                    smartRouteBuildRoute.withParam("album_info", (Serializable) viewOnClickListenerC1306330jzQ.a.f12955m);
                    smartRouteBuildRoute.withParam("enter_from", viewOnClickListenerC1306330jzQ.a.a.LLIIZ().get("enter_from"));
                    smartRouteBuildRoute.withParam("rank", i);
                    smartRouteBuildRoute.withParam("enter_quality_session_id", c1311270k7OLJFF.LIZ);
                    smartRouteBuildRoute.withParam("mob_map", mapHashMapOf);
                    smartRouteBuildRoute.withBundleAnimation(c1eaqLIZ.toBundle());
                    HashMap map = new HashMap();
                    String str5 = viewOnClickListenerC1306330jzQ.a.a.LLIIZ().get("previous_page");
                    if (str5 == null) {
                        str5 = "";
                    }
                    map.put("previous_page", str5);
                    if (viewOnClickListenerC1306330jzQ.a.a.qk()) {
                        smartRouteBuildRoute.withParam("isFromBallSquare", true);
                        Map<String, String> mapLLIIZ = viewOnClickListenerC1306330jzQ.a.a.LLIIZ();
                        String str6 = mapLLIIZ.get("album_index_id");
                        if (str6 == null) {
                            str6 = "";
                        }
                        map.put("album_index_id", str6);
                        String str7 = mapLLIIZ.get("album_index_name");
                        if (str7 != null) {
                            str4 = str7;
                        }
                        map.put("album_index_name", str4);
                    }
                    smartRouteBuildRoute.withParam("pass_through_mob_map", map);
                    smartRouteBuildRoute.open();
                    TeenAlbumViewHolder teenAlbumViewHolder2 = viewOnClickListenerC1306330jzQ.a;
                    Map<String, String> mapH2 = teenAlbumViewHolder2.h2();
                    Function1<String, Boolean> function1 = teenAlbumViewHolder2.e;
                    TeenAlbumInfo teenAlbumInfo = teenAlbumViewHolder2.f12955m;
                    if (teenAlbumInfo != null) {
                        albumId = teenAlbumInfo.getAlbumId();
                    } else {
                        albumId = null;
                    }
                    if (function1.invoke(albumId).booleanValue()) {
                        str3 = ProfileManager.VERSION;
                    } else {
                        str3 = "0";
                    }
                    mapH2.put("is_album_cover_played", str3);
                    C1298460jmj.LIZ.onEvent("teen_album_click", mapH2);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1306330jzQ.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.dis.ada.TeenAlbumViewHolder$bind$1", "com_ss_android_ugc_aweme_teen_discovery_adapter_TeenAlbumViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TeenAlbumViewHolder(View view, Function1<? super String, Boolean> isItemHaveRunGif, InterfaceC1306350jzS fragmentContext, boolean z) {
        super(view, fragmentContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(isItemHaveRunGif, "isItemHaveRunGif");
        Intrinsics.checkNotNullParameter(fragmentContext, "fragmentContext");
        this.d = view;
        this.e = isItemHaveRunGif;
        this.f = z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.aim);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.aig);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e5__res_0x7f0a257a), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.agi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.i = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pj5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.j = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0b0_res_0x7f0aabb2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.k = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ahe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.l = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.o = true;
        this.p = -1;
    }
}
