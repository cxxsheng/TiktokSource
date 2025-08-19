package com.ss.android.ugc.aweme.teen.search.general.card.ip_album;

import X.C1310450k64;
import X.C1532060prV;
import X.C2203208dP;
import X.C2224908gu;
import X.InterfaceC1067450dm8;
import X.InterfaceC1310660k6P;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.bullet.core.event.UpdateDataEvent;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.base.model.TeenIPAlbumCard;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.track.TeenTrackMobHelper;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.UpdateIPAlbumCardDisplayEvent;
import com.ss.android.ugc.aweme.teen.search.general.TeenSearchGeneralViewModel;
import com.ss.android.ugc.aweme.teen.search.general.card.ip_album.IPAlbumBulletItemHelper;
import com.ss.android.ugc.aweme.teen.search.general.lynx.AbsTeenBulletItemHelper;
import com.ss.android.ugc.aweme.teen.search.general.lynx.TeenBulletItemContainerView;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public final class IPAlbumBulletItemHelper extends AbsTeenBulletItemHelper<TeenIPAlbumCard> implements ByteXGenericLifecycleObserver {
    public final C1310450k64 g;
    public final String h;
    public TeenIPAlbumCard i;
    public String j;
    public boolean k;
    public final Lazy l;

    @Override // com.ss.android.ugc.aweme.teen.search.general.lynx.AbsTeenBulletItemHelper
    public final InterfaceC1310660k6P<TeenIPAlbumCard> LIZJ(Context ctx, C1310450k64 c1310450k64) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return null;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    public static final class TeenIPAlbumCardWithParams {

        @SerializedName("ip_album_card")
        public final TeenIPAlbumCard ipAlbumCard;

        @SerializedName("mob_params")
        public final Map<String, String> mobParams;

        public final TeenIPAlbumCardWithParams copy(TeenIPAlbumCard teenIPAlbumCard, Map<String, String> map) {
            return new TeenIPAlbumCardWithParams(teenIPAlbumCard, map);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TeenIPAlbumCardWithParams)) {
                return false;
            }
            TeenIPAlbumCardWithParams teenIPAlbumCardWithParams = (TeenIPAlbumCardWithParams) obj;
            return Intrinsics.areEqual(this.ipAlbumCard, teenIPAlbumCardWithParams.ipAlbumCard) && Intrinsics.areEqual(this.mobParams, teenIPAlbumCardWithParams.mobParams);
        }

        public int hashCode() {
            TeenIPAlbumCard teenIPAlbumCard = this.ipAlbumCard;
            int iHashCode = (teenIPAlbumCard == null ? 0 : teenIPAlbumCard.hashCode()) * 31;
            Map<String, String> map = this.mobParams;
            return iHashCode + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TeenIPAlbumCardWithParams(ipAlbumCard=");
            sb.append(this.ipAlbumCard);
            sb.append(", mobParams=");
            sb.append(this.mobParams);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final TeenIPAlbumCard getIpAlbumCard() {
            return this.ipAlbumCard;
        }

        public final Map<String, String> getMobParams() {
            return this.mobParams;
        }

        public TeenIPAlbumCardWithParams() {
            this(null, null);
        }

        public TeenIPAlbumCardWithParams(TeenIPAlbumCard teenIPAlbumCard, Map<String, String> map) {
            this.ipAlbumCard = teenIPAlbumCard;
            this.mobParams = map;
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.search.general.lynx.AbsTeenBulletItemHelper
    public final String LJ() {
        return this.h;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void onResume() {
        if (this.k) {
            LJIIIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.search.general.lynx.AbsTeenBulletItemHelper
    public final String LJFF() {
        if (C1532060prV.LJFF()) {
            return "https://tosv.byted.org/obj/gecko-internal/ky/fe/lynx/ky_fe_original_film_lynx/lynx/kyApp/components/OriginalFilm/template.js";
        }
        return "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/ky/fe/lynx/ky_fe_original_film_lynx/lynx/kyApp/components/OriginalFilm/template.js";
    }

    public final void LJIIIZ() {
        TeenIPAlbumCard teenIPAlbumCard;
        TeenBulletItemContainerView teenBulletItemContainerView = this.c;
        if (teenBulletItemContainerView != null && (teenIPAlbumCard = this.i) != null) {
            final TeenAlbumInfo specificAlbum = teenIPAlbumCard.getSpecificAlbum();
            int i = 0;
            if (specificAlbum != null) {
                final int i2 = 0;
                final String str = "ip_card";
                C2203208dP.LIZIZ(teenBulletItemContainerView, new InterfaceC1067450dm8() { // from class: X.0k6K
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
                        C1310450k64 c1310450k64 = this.a.g;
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
                        String strAl1;
                        Intrinsics.checkNotNullParameter(params, "params");
                        String str2 = str;
                        IPAlbumBulletItemHelper iPAlbumBulletItemHelper = this.a;
                        Integer num = i2;
                        TeenAlbumInfo teenAlbumInfo = specificAlbum;
                        params.LIZJ(str2, "show_type", false, "default");
                        TeenSearchGeneralViewModel teenSearchGeneralViewModel = (TeenSearchGeneralViewModel) iPAlbumBulletItemHelper.l.getValue();
                        if (teenSearchGeneralViewModel != null) {
                            strAl1 = teenSearchGeneralViewModel.al1();
                        } else {
                            strAl1 = null;
                        }
                        params.LIZJ(strAl1, "query", false, "default");
                        params.LIZJ(num, "rank", false, "default");
                        if (teenAlbumInfo != null) {
                            TeenTrackMobHelper.LIZ.fillTrackParams(teenAlbumInfo, params);
                        }
                    }
                });
                C2224908gu.LIZIZ(teenBulletItemContainerView);
            }
            List<TeenAlbumInfo> seriesAlbumList = teenIPAlbumCard.getSeriesAlbumList();
            if (seriesAlbumList != null) {
                for (Object obj : seriesAlbumList) {
                    int i3 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    final TeenAlbumInfo teenAlbumInfo = (TeenAlbumInfo) obj;
                    final Integer numValueOf = Integer.valueOf(i);
                    final String str2 = "series_card";
                    C2203208dP.LIZIZ(teenBulletItemContainerView, new InterfaceC1067450dm8() { // from class: X.0k6K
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
                            C1310450k64 c1310450k64 = this.a.g;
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
                            String strAl1;
                            Intrinsics.checkNotNullParameter(params, "params");
                            String str22 = str2;
                            IPAlbumBulletItemHelper iPAlbumBulletItemHelper = this.a;
                            Integer num = numValueOf;
                            TeenAlbumInfo teenAlbumInfo2 = teenAlbumInfo;
                            params.LIZJ(str22, "show_type", false, "default");
                            TeenSearchGeneralViewModel teenSearchGeneralViewModel = (TeenSearchGeneralViewModel) iPAlbumBulletItemHelper.l.getValue();
                            if (teenSearchGeneralViewModel != null) {
                                strAl1 = teenSearchGeneralViewModel.al1();
                            } else {
                                strAl1 = null;
                            }
                            params.LIZJ(strAl1, "query", false, "default");
                            params.LIZJ(num, "rank", false, "default");
                            if (teenAlbumInfo2 != null) {
                                TeenTrackMobHelper.LIZ.fillTrackParams(teenAlbumInfo2, params);
                            }
                        }
                    });
                    C2224908gu.LIZIZ(teenBulletItemContainerView);
                    i = i3;
                }
            }
        }
    }

    public IPAlbumBulletItemHelper(C1310450k64 c1310450k64) {
        TeenAmeBaseFragment teenAmeBaseFragment;
        Lifecycle lifecycle;
        super(c1310450k64);
        this.g = c1310450k64;
        this.h = "teen_bullet_ip_album";
        if (c1310450k64 != null && (teenAmeBaseFragment = c1310450k64.LIZ) != null && (lifecycle = teenAmeBaseFragment.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        this.l = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 925));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSubscribeEvent(UpdateIPAlbumCardDisplayEvent event) {
        String albumId;
        BulletContainerView bulletContainerView;
        TeenAlbumInfo specificAlbum;
        TeenAlbumInfo specificAlbum2;
        Intrinsics.checkNotNullParameter(event, "event");
        String albumId2 = event.getAlbumInfo().getAlbumId();
        TeenIPAlbumCard teenIPAlbumCard = (TeenIPAlbumCard) this.e;
        if (teenIPAlbumCard != null && (specificAlbum2 = teenIPAlbumCard.getSpecificAlbum()) != null) {
            albumId = specificAlbum2.getAlbumId();
        } else {
            albumId = null;
        }
        if (Intrinsics.areEqual(albumId2, albumId)) {
            TeenIPAlbumCard teenIPAlbumCard2 = (TeenIPAlbumCard) this.e;
            if (teenIPAlbumCard2 != null && (specificAlbum = teenIPAlbumCard2.getSpecificAlbum()) != null) {
                specificAlbum.setStatus(event.getAlbumInfo().getStatus());
            }
            this.i = (TeenIPAlbumCard) this.e;
            TeenBulletItemContainerView teenBulletItemContainerView = this.c;
            if (teenBulletItemContainerView != null && (bulletContainerView = teenBulletItemContainerView.getBulletContainerView()) != null) {
                bulletContainerView.onEvent(new UpdateDataEvent(LIZLLL(this.i)));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.search.general.lynx.AbsTeenBulletItemHelper
    /* renamed from: LJIIIIZZ, reason: merged with bridge method [inline-methods] */
    public final Object LIZLLL(TeenIPAlbumCard teenIPAlbumCard) {
        String strAl1;
        String str;
        String str2;
        String str3;
        TeenIPAlbumCard teenIPAlbumCard2 = teenIPAlbumCard;
        Pair[] pairArr = new Pair[2];
        TeenSearchGeneralViewModel teenSearchGeneralViewModel = (TeenSearchGeneralViewModel) this.l.getValue();
        TeenIPAlbumCard teenIPAlbumCardCopy = null;
        if (teenSearchGeneralViewModel != null) {
            strAl1 = teenSearchGeneralViewModel.al1();
        } else {
            strAl1 = null;
        }
        pairArr[0] = TuplesKt.to("query", strAl1);
        TeenSearchGeneralViewModel teenSearchGeneralViewModel2 = (TeenSearchGeneralViewModel) this.l.getValue();
        if (teenSearchGeneralViewModel2 != null) {
            str = teenSearchGeneralViewModel2.i;
        } else {
            str = null;
        }
        pairArr[1] = TuplesKt.to("search_id", str);
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        String str4 = this.j;
        TeenSearchGeneralViewModel teenSearchGeneralViewModel3 = (TeenSearchGeneralViewModel) this.l.getValue();
        if (teenSearchGeneralViewModel3 != null) {
            str2 = teenSearchGeneralViewModel3.i;
        } else {
            str2 = null;
        }
        if (!Intrinsics.areEqual(str4, str2)) {
            TeenSearchGeneralViewModel teenSearchGeneralViewModel4 = (TeenSearchGeneralViewModel) this.l.getValue();
            if (teenSearchGeneralViewModel4 != null) {
                str3 = teenSearchGeneralViewModel4.i;
            } else {
                str3 = null;
            }
            this.j = str3;
            if (teenIPAlbumCard2 != null) {
                teenIPAlbumCardCopy = teenIPAlbumCard2.copy(teenIPAlbumCard2.specificAlbum, teenIPAlbumCard2.seriesAlbumList, teenIPAlbumCard2.seriesAlbumCount, teenIPAlbumCard2.alias, teenIPAlbumCard2.keyWord, teenIPAlbumCard2.keyWordAlias);
            }
            this.i = teenIPAlbumCardCopy;
        }
        TeenIPAlbumCard teenIPAlbumCard3 = this.i;
        if (teenIPAlbumCard3 != null) {
            teenIPAlbumCard2 = teenIPAlbumCard3;
        }
        return GsonUtil.toJson(new TeenIPAlbumCardWithParams(teenIPAlbumCard2, mapMapOf));
    }
}
