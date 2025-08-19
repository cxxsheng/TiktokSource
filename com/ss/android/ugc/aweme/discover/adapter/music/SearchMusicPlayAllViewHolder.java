package com.ss.android.ugc.aweme.discover.adapter.music;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.adapter.music.SearchMusicPlayAllViewHolder;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import com.ss.android.ugc.aweme.discover.model.SearchMusic;
import com.ss.android.ugc.aweme.discover.model.SearchMusicHeaderInfoItem;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.music.MusicServiceController;
import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchMusicPlayAllViewHolder extends AbsSearchViewHolder {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f9338m = 0;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public SearchMusic l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchMusicPlayAllViewHolder(final View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 169));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 172));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 171));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 170));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new DebounceOnClickListener() { // from class: X.1Any
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) throws JSONException {
                FragmentActivity fragmentActivity;
                boolean z;
                String str;
                String str2;
                InterfaceC2192231AkE interfaceC2192231AkE;
                Context context = itemView.getContext();
                if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                    SearchMusicPlayAllViewHolder searchMusicPlayAllViewHolder = this;
                    C897110Z1e c897110Z1e = (C897110Z1e) searchMusicPlayAllViewHolder.k.getValue();
                    if (c897110Z1e != null && !c897110Z1e.isShow()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String namespace = C897100Z1d.LIZ(fragmentActivity, "music");
                    MusicPlayHelper musicPlayHelper = (MusicPlayHelper) searchMusicPlayAllViewHolder.j.getValue();
                    String str3 = "";
                    if (musicPlayHelper != null) {
                        String str4 = searchMusicPlayAllViewHolder.LJJJIL().LJIIL;
                        SearchMusic searchMusic = searchMusicPlayAllViewHolder.l;
                        if (searchMusic == null || (str2 = searchMusic.searchResultId) == null) {
                            str2 = "";
                        }
                        String str5 = searchMusicPlayAllViewHolder.LJJJIL().LJFF;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("log_pb", searchMusicPlayAllViewHolder.LJJJIL().LJIILLIIL);
                        jSONObject.put("rank", searchMusicPlayAllViewHolder.j2());
                        C1216400heN c1216400heN = new C1216400heN(0, "search_result", true, str4, str2, (String) null, "search_result", str5, jSONObject, 545);
                        Intrinsics.checkNotNullParameter(namespace, "namespace");
                        musicPlayHelper.d = null;
                        musicPlayHelper.l = true;
                        MusicServiceController musicServiceControllerTl1 = musicPlayHelper.tl1(namespace, true);
                        musicServiceControllerTl1.LIZIZ(c1216400heN);
                        musicServiceControllerTl1.LIZ(musicPlayHelper.x);
                        musicServiceControllerTl1.LJIIJ = true;
                        musicPlayHelper.fl1().LIZ = c1216400heN;
                        C1216110hdu c1216110hduFl1 = musicPlayHelper.fl1();
                        if (musicServiceControllerTl1.LIZIZ.LIZ && (interfaceC2192231AkE = musicServiceControllerTl1.LJIILJJIL) != null) {
                            interfaceC2192231AkE.LJJIJIIJI(c1216110hduFl1);
                        }
                        List<Track> tracks = musicPlayHelper.a;
                        Intrinsics.checkNotNullParameter(tracks, "tracks");
                        InterfaceC2194661Ao9 interfaceC2194661Ao9LJ = musicServiceControllerTl1.LJ();
                        if (interfaceC2194661Ao9LJ != null) {
                            interfaceC2194661Ao9LJ.stop(null);
                        }
                        InterfaceC2192231AkE interfaceC2192231AkE2 = musicServiceControllerTl1.LJIILJJIL;
                        if (interfaceC2192231AkE2 != null) {
                            ServiceCenter.LIZ.LIZIZ(musicServiceControllerTl1.LIZ, InterfaceC2192231AkE.class, interfaceC2192231AkE2);
                        }
                        InterfaceC2194211AnQ interfaceC2194211AnQ = musicServiceControllerTl1.LJIILL;
                        if (interfaceC2194211AnQ != null) {
                            ServiceCenter.LIZ.LIZIZ(musicServiceControllerTl1.LIZ, InterfaceC2194211AnQ.class, interfaceC2194211AnQ);
                        }
                        musicServiceControllerTl1.LJI(tracks);
                        if (musicServiceControllerTl1.LIZIZ.LIZ) {
                            musicPlayHelper.k = true;
                        }
                        fragmentActivity.getLifecycle().addObserver(musicPlayHelper.w);
                        EventBusWrapper.post(new C2197471Asg());
                        EventBusWrapper.post(new C897090Z1c(true, fragmentActivity.hashCode()));
                    }
                    if (z) {
                        MobParam mobParam = new MobParam();
                        mobParam.buildEnterFrom("music");
                        mobParam.buildPreviousPage("music");
                        MusicPlayHelper musicPlayHelper2 = (MusicPlayHelper) searchMusicPlayAllViewHolder.j.getValue();
                        if (musicPlayHelper2 != null) {
                            musicPlayHelper2.nl1(fragmentActivity, namespace, mobParam, false);
                        }
                    }
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    eventMapBuilder.appendParam("button_type", "click_more_button");
                    eventMapBuilder.appendParam("enter_from", "search_result");
                    eventMapBuilder.appendParam("impr_id", searchMusicPlayAllViewHolder.LJJJIL().LJIILJJIL);
                    eventMapBuilder.appendParam("is_aladdin", 0);
                    eventMapBuilder.appendParam("log_pb", searchMusicPlayAllViewHolder.LJJJIL().LJIILLIIL);
                    eventMapBuilder.appendParam("rank", searchMusicPlayAllViewHolder.j2());
                    eventMapBuilder.appendParam("search_id", searchMusicPlayAllViewHolder.LJJJIL().LJIIL);
                    eventMapBuilder.appendParam("search_keyword", searchMusicPlayAllViewHolder.LJJJIL().LJFF);
                    SearchMusic searchMusic2 = searchMusicPlayAllViewHolder.l;
                    if (searchMusic2 != null && (str = searchMusic2.searchResultId) != null) {
                        str3 = str;
                    }
                    eventMapBuilder.appendParam("search_result_id", str3);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("search_result_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.discover.adapter.music.SearchMusicPlayAllViewHolder", "com.ss.android.ugc.aweme.discover.adapter.music.SearchMusicPlayAllViewHolder", "mobClick", "()V", "0");
                }
            }
        });
    }

    public final void s2(SearchMusic data) {
        SearchMusicHeaderInfoItem searchMusicHeaderInfoItem;
        UrlModel iconLightUrl;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(data, "data");
        List<SearchMusicHeaderInfoItem> items = data.getItems();
        if (items != null && (searchMusicHeaderInfoItem = items.get(0)) != null) {
            this.l = data;
            String title = searchMusicHeaderInfoItem.getTitle();
            if (title != null) {
                ((TextView) this.i.getValue()).setText(title);
            }
            if (TiktokSkinHelper.isNightMode()) {
                iconLightUrl = searchMusicHeaderInfoItem.getIconDarkUrl();
            } else {
                iconLightUrl = searchMusicHeaderInfoItem.getIconLightUrl();
            }
            if (iconLightUrl == null || ((urlList = iconLightUrl.getUrlList()) != null && urlList.size() == 0)) {
                ((SimpleDraweeView) this.h.getValue()).setActualImageResource(R.drawable.__res_0x7f08566e);
            } else {
                FrescoHelper.LIZJ((SimpleDraweeView) this.h.getValue(), iconLightUrl);
            }
        }
    }
}
