package com.ss.android.ugc.aweme.teen.search.general.card.album;

import X.AbstractC1309890k5A;
import X.C09ET;
import X.C1305870jyg;
import X.C1309780k4z;
import X.C1309810k52;
import X.C1310010k5M;
import X.C1310450k64;
import X.C1318760kJT;
import X.C1EAQ;
import X.C2203208dP;
import X.C2224908gu;
import X.C2227308hI;
import X.C874400YBv;
import X.InterfaceC1067450dm8;
import X.InterfaceC1309980k5J;
import X.InterfaceC1310170k5c;
import X.InterfaceC1310180k5d;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.app.ActivityOptionsCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenAlbumStatus;
import com.ss.android.ugc.aweme.teen.base.model.TeenAlbumCard;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.track.TeenTrackMobHelper;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.search.general.TeenSearchGeneralFeedOpenHelper;
import com.ss.android.ugc.aweme.teen.search.general.card.album.AlbumItemDelegate;
import com.ss.android.ugc.aweme.teen.search.general.player.SearchVideoPlayerViewHelper;
import com.ss.android.ugc.aweme.teen.search.general.recyclerview.viewholder.item.base.AbsFeedItemDelegateExtKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class AlbumItemDelegate extends AbstractC1309890k5A<TeenAlbumCard> implements InterfaceC1310180k5d, InterfaceC1310170k5c {
    public static final Lazy<CircleOptions> q = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(181));
    public final Lazy d;
    public final C1309780k4z e;
    public TeenAlbumCard f;
    public Aweme g;
    public Integer h;
    public TeenAlbumInfo i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13011m;
    public final Lazy n;
    public final List<AbstractC1309890k5A<Aweme>> o;
    public final Lazy p;

    @Override // X.AbstractC1309890k5A, X.AbstractC1309930k5E
    public final void LIZ() {
        super.LIZ();
        EventBusWrapper.register(this);
    }

    @Override // X.AbstractC1309890k5A, X.AbstractC1309930k5E
    public final void LIZJ() {
        super.LIZJ();
        EventBusWrapper.unregister(this);
    }

    @Override // X.AbstractC1309890k5A, X.AbstractC1309930k5E
    public final void LIZLLL() {
        C2203208dP.LIZIZ(this.a, this.e);
        LJI(this.o);
        super.LIZLLL();
    }

    @Override // X.InterfaceC1310180k5d
    public final InterfaceC1309980k5J W() {
        return (SearchVideoPlayerViewHelper) this.f13011m.getValue();
    }

    @Override // X.InterfaceC1310170k5c
    public final void a0() {
        C2224908gu.LIZIZ(this.a);
        C2224908gu.LJI(this.a);
    }

    @Override // X.InterfaceC1310170k5c
    public final List<View> getMobShowDetectViews() {
        return (List) this.p.getValue();
    }

    @Override // X.InterfaceC1310180k5d
    public final View getVideoPlayerView() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.z_d_res_0x7f0aaad2);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAlbumCollectEvent(C09ET event) {
        String albumId;
        Intrinsics.checkNotNullParameter(event, "event");
        TeenAlbumInfo teenAlbumInfo = this.i;
        if (teenAlbumInfo != null) {
            albumId = teenAlbumInfo.getAlbumId();
        } else {
            albumId = null;
        }
        if (Intrinsics.areEqual(albumId, event.LIZ.getAlbumId())) {
            this.i = event.LIZ;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0k4z] */
    public AlbumItemDelegate(View v) {
        super(v);
        Intrinsics.checkNotNullParameter(v, "v");
        this.d = AbsFeedItemDelegateExtKt.LIZ(this);
        this.e = new InterfaceC1067450dm8() { // from class: X.0k4z
            @Override // X.InterfaceC1067450dm8
            public final ITrackContext mh() {
                return null;
            }

            @Override // X.InterfaceC1067450dm8
            public final InterfaceC1067450dm8 referrerTrackNode() {
                return null;
            }

            @Override // X.InterfaceC1067450dm8
            public final InterfaceC1067450dm8 parentTrackNode() {
                TeenAmeBaseFragment teenAmeBaseFragment;
                C1310450k64 c1310450k64 = this.a.b;
                if (c1310450k64 != null) {
                    teenAmeBaseFragment = c1310450k64.LIZ;
                } else {
                    teenAmeBaseFragment = null;
                }
                if (!(teenAmeBaseFragment instanceof InterfaceC1067450dm8)) {
                    return null;
                }
                return (InterfaceC1067450dm8) teenAmeBaseFragment;
            }

            @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
            public final void w9(C03B7 params) {
                String strOptString;
                TeenAlbumInfo teenAlbumInfo;
                JSONObject mobData;
                Intrinsics.checkNotNullParameter(params, "params");
                AlbumItemDelegate albumItemDelegate = this.a;
                params.LIZJ("album_with_video", "show_type", false, "default");
                params.LIZJ(1, "can_auto_play", false, "default");
                TeenAlbumCard teenAlbumCard = albumItemDelegate.f;
                if (teenAlbumCard != null && (mobData = teenAlbumCard.getMobData()) != null) {
                    strOptString = mobData.optString("search_attach_info");
                } else {
                    strOptString = null;
                }
                params.LIZJ(strOptString, "search_attach_info", false, "default");
                Aweme aweme = albumItemDelegate.g;
                if (aweme != null) {
                    C2224908gu.LIZ(params, aweme);
                }
                Aweme aweme2 = albumItemDelegate.g;
                if (aweme2 != null && (teenAlbumInfo = aweme2.teenAlbumInfo) != null) {
                    TeenTrackMobHelper.LIZ.fillTrackParams(teenAlbumInfo, params);
                }
            }
        };
        this.j = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 920));
        this.k = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 922));
        this.l = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 921));
        Lazy lazyLJJI = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 919));
        this.f13011m = lazyLJJI;
        Lazy lazyLJJI2 = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 923));
        this.n = lazyLJJI2;
        this.o = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1309890k5A[]{lazyLJJI.getValue(), lazyLJJI2.getValue()});
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 918));
    }

    @Override // X.AbstractC1309890k5A, X.AbstractC1309930k5E
    public final void LIZIZ(int i, Object obj) {
        int iIntValue;
        long jLongValue;
        Long playTimes;
        Integer totalEpisode;
        TeenAlbumCard teenAlbumCard = (TeenAlbumCard) obj;
        super.LIZIZ(i, teenAlbumCard);
        if (teenAlbumCard != null) {
            this.f = teenAlbumCard;
            this.h = Integer.valueOf(i);
            this.i = teenAlbumCard.getAlbumInfo();
            Aweme awemeInfo = teenAlbumCard.getAwemeInfo();
            if (awemeInfo != null) {
                C1309810k52.LIZ((View) this.j.getValue(), (FrameLayout) this.k.getValue(), (SmartImageView) this.l.getValue(), awemeInfo);
            } else {
                awemeInfo = null;
            }
            this.g = awemeInfo;
            View view = this.a;
            TeenAlbumInfo albumInfo = teenAlbumCard.getAlbumInfo();
            if (albumInfo != null) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ain)).setText(albumInfo.getTitle());
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ag__res_0x7f0a07b4);
                String strLJIILJJIL = UiExtKt.LJIILJJIL(R.string.__res_0x7f118a00);
                Object[] objArr = new Object[2];
                TeenAlbumStatus status = albumInfo.getStatus();
                if (status != null && (totalEpisode = status.getTotalEpisode()) != null) {
                    iIntValue = totalEpisode.intValue();
                } else {
                    iIntValue = 1;
                }
                objArr[0] = Integer.valueOf(iIntValue);
                TeenAlbumStatus status2 = albumInfo.getStatus();
                if (status2 != null && (playTimes = status2.getPlayTimes()) != null) {
                    jLongValue = playTimes.longValue();
                } else {
                    jLongValue = 0;
                }
                objArr[1] = C874400YBv.LIZ(jLongValue);
                String str = String.format(strLJIILJJIL, Arrays.copyOf(objArr, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(albumInfo.getCoverUrlModel()));
                lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f085e8a);
                lightenImageRequestBuilderLoad.LJIJI = R.drawable.__res_0x7f085e8a;
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad.circle(q.getValue());
                lightenImageRequestBuilderLoad.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ahj));
                lightenImageRequestBuilderLoad.display();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.agc);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 4191));
                }
            }
        }
    }

    public final void LJIIIIZZ(View view, boolean z) {
        TeenSearchGeneralFeedOpenHelper teenSearchGeneralFeedOpenHelperLIZ;
        Context context;
        Bundle bundle;
        int iIntValue;
        Integer currentEpisode;
        C1EAQ c1eaqLIZ;
        C1318760kJT c1318760kJT = (C1318760kJT) this.d.getValue();
        if (c1318760kJT != null) {
            c1318760kJT.bl1(0, "general_search_try_pause");
        }
        C2224908gu.LJFF(view);
        Intrinsics.checkNotNullParameter(view, "view");
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"enter_from", "show_type", "album_id", "album_title", "source", "search_id", "search_attach_info"});
        TeenTrackMobHelper teenTrackMobHelper = TeenTrackMobHelper.LIZ;
        teenTrackMobHelper.trackEvent(view, "teen_album_click", listListOf);
        C1310450k64 c1310450k64 = this.b;
        if (c1310450k64 != null && (teenSearchGeneralFeedOpenHelperLIZ = C1310010k5M.LIZ(c1310450k64)) != null) {
            Aweme aweme = this.g;
            TeenAlbumInfo teenAlbumInfo = this.i;
            Integer num = this.h;
            Boolean boolLJIJ = UiExtKt.LJIJ();
            if (boolLJIJ != null) {
                boolLJIJ.booleanValue();
                if (num != null) {
                    num.intValue();
                    if (aweme != null && (context = view.getContext()) != null) {
                        C1305870jyg.LIZIZ = teenSearchGeneralFeedOpenHelperLIZ.LIZIZ(aweme);
                        num.intValue();
                        Bundle bundle2 = null;
                        if (teenAlbumInfo == null) {
                            bundle = null;
                        } else {
                            HashMap map = new HashMap(teenTrackMobHelper.read(view, teenSearchGeneralFeedOpenHelperLIZ.LJIIIZ));
                            bundle = new Bundle();
                            bundle.putSerializable("album_info", teenAlbumInfo);
                            TeenAlbumStatus status = teenAlbumInfo.getStatus();
                            if (status != null && (currentEpisode = status.getCurrentEpisode()) != null) {
                                iIntValue = currentEpisode.intValue();
                            } else {
                                iIntValue = -1;
                            }
                            bundle.putInt("entrance_episode", iIntValue);
                            bundle.putString("enter_from", "general_search");
                            bundle.putSerializable("mob_map", map);
                        }
                        if (z) {
                            c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight());
                        } else {
                            c1eaqLIZ = null;
                        }
                        teenSearchGeneralFeedOpenHelperLIZ.LIZ();
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//teen_mode_only/album_detail");
                        smartRouteBuildRoute.withParam(bundle);
                        smartRouteBuildRoute.withParam("show_panel", !z ? 1 : 0);
                        if (c1eaqLIZ != null) {
                            bundle2 = c1eaqLIZ.toBundle();
                        }
                        smartRouteBuildRoute.withBundleAnimation(bundle2);
                        smartRouteBuildRoute.open();
                    }
                }
            }
        }
    }
}
