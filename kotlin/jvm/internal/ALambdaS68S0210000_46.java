package kotlin.jvm.internal;

import X.AbstractC2194381Anh;
import X.C1008830cFa;
import X.C18ED;
import X.C18RH;
import X.C21575419Oz;
import X.C2187151Ac2;
import X.C2187251AcC;
import X.C2188301Adt;
import X.C2189431Afi;
import X.C2191341Ain;
import X.C2192711Al0;
import X.C2194301AnZ;
import X.C2194341And;
import X.C2194581Ao1;
import X.C2194731AoG;
import X.C2195261Ap7;
import X.C2198431AuE;
import X.C2199101AvJ;
import X.InterfaceC2186531Ab2;
import X.InterfaceC2187131Ac0;
import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.logic.model.ProfileNaviTab;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.custom.CustomPlayerViewModel;
import com.ss.android.ugc.aweme.custom.LunaCustomPlayerViewModel;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.anchor.FeedMusicPlaylistDetailFragment;
import com.ss.android.ugc.aweme.dsp.anchor.PublishPlayListViewModel;
import com.ss.android.ugc.aweme.dsp.collect.MixCollectionInfo;
import com.ss.android.ugc.aweme.dsp.common.api.bean.MusicMixedCollectionsResponse;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.Type;
import com.ss.android.ugc.aweme.dsp.guider.background.BackgroundPlayableGuideLogicCenter;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaType;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playlist.daily.DailyPlaylistViewModel;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailResponse;
import com.ss.android.ugc.aweme.dsp.playpage.singlepage.subpage.SubPlayerViewModel;
import com.ss.android.ugc.aweme.miniluna.playpage.MDLunaMainPlayerViewModel;
import com.ss.android.ugc.aweme.miniluna.playpage.MDLunaSubPlayerViewModel;
import com.ss.android.ugc.aweme.miniluna.util.JSONUtil;
import com.ss.android.ugc.aweme.miniluna.viprefactor.CommerceInfoRepo;
import com.ss.android.ugc.aweme.miniluna.viprefactor.api.CommerceInfoResponse;
import com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel;
import com.ss.android.ugc.aweme.player.player.ttvideoengine.TTMediaPlayer;
import com.ss.android.ugc.aweme.playlet.tab.CacheType;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorState;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ttvideoengine.DataSource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public class ALambdaS68S0210000_46 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS68S0210000_46(DailyPlaylistViewModel dailyPlaylistViewModel, DailyPlaylistViewModel dailyPlaylistViewModel2, List<? extends C2195261Ap7> list, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l1 = dailyPlaylistViewModel;
        this.l0 = dailyPlaylistViewModel2;
        this.z2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0210000_46(MDLunaMainPlayerViewModel mDLunaMainPlayerViewModel, DspPlaylist dspPlaylist, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = mDLunaMainPlayerViewModel;
        this.l0 = dspPlaylist;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS68S0210000_46(BaseMusicCardPlaylistViewModel baseMusicCardPlaylistViewModel, BaseMusicCardPlaylistViewModel baseMusicCardPlaylistViewModel2, List<? extends C2195261Ap7> list, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l1 = baseMusicCardPlaylistViewModel;
        this.l0 = baseMusicCardPlaylistViewModel2;
        this.z2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0210000_46(ProfileNaviEditorViewModel profileNaviEditorViewModel, Effect effect, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = profileNaviEditorViewModel;
        this.l0 = effect;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS68S0210000_46(boolean z, boolean z2, PublishPlayListViewModel publishPlayListViewModel, ArrayList<SongListInfo> arrayList) {
        super(1);
        this.$t = arrayList;
        this.z2 = z;
        this.l1 = z2;
        this.l0 = publishPlayListViewModel;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS68S0210000_46 aLambdaS68S0210000_46, Object obj) {
        String str;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (!aLambdaS68S0210000_46.z2) {
            C2192711Al0 c2192711Al0 = (C2192711Al0) aLambdaS68S0210000_46.l0;
            String str2 = c2192711Al0.LIZJ;
            String str3 = c2192711Al0.LIZLLL;
            String str4 = c2192711Al0.LIZIZ;
            String str5 = c2192711Al0.LIZ;
            DirectToLunaType directToLunaType = DirectToLunaType.TOLUNA;
            String str6 = ((FeedMusicPlaylistDetailFragment) aLambdaS68S0210000_46.l1).isFromShootGuide;
            if (zBooleanValue) {
                str = "";
            } else {
                str = "no_application_market";
            }
            MusicLoggerUtil.LJJJJIZL(str2, str3, str4, str5, directToLunaType, str6, zBooleanValue ? 1 : 0, str, DirectToLunaClickArea.INSTALL, null, c2192711Al0.LJ, 512);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS68S0210000_46 aLambdaS68S0210000_46, Object obj) {
        ((CustomPlayerViewModel) aLambdaS68S0210000_46.l1).f.setValue(Boolean.FALSE);
        Intrinsics.checkNotNull((List) obj);
        if (!r5.isEmpty()) {
            if (aLambdaS68S0210000_46.z2) {
                AbstractC2194381Anh abstractC2194381AnhAl1 = ((CustomPlayerViewModel) aLambdaS68S0210000_46.l1).al1();
                if (abstractC2194381AnhAl1 != null) {
                    AbstractC2194381Anh.LJJIJ(abstractC2194381AnhAl1, (DspPlaylist) aLambdaS68S0210000_46.l0, null, 6);
                }
                AbstractC2194381Anh abstractC2194381AnhAl12 = ((CustomPlayerViewModel) aLambdaS68S0210000_46.l1).al1();
                if (abstractC2194381AnhAl12 != null) {
                    abstractC2194381AnhAl12.play(null);
                }
            } else {
                ((CustomPlayerViewModel) aLambdaS68S0210000_46.l1).h.setValue(new C18RH("FROM_LOAD_DATA"));
            }
        } else {
            ((CustomPlayerViewModel) aLambdaS68S0210000_46.l1).e.setValue(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11573c));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS68S0210000_46 aLambdaS68S0210000_46, Object obj) {
        BackgroundPlayableGuideLogicCenter backgroundPlayableGuideLogicCenter;
        ((SubPlayerViewModel) aLambdaS68S0210000_46.l1).f.setValue(Boolean.FALSE);
        Intrinsics.checkNotNull((List) obj);
        if (!r5.isEmpty()) {
            if (aLambdaS68S0210000_46.z2) {
                AbstractC2194381Anh abstractC2194381AnhAl1 = ((SubPlayerViewModel) aLambdaS68S0210000_46.l1).al1();
                if (abstractC2194381AnhAl1 != null) {
                    AbstractC2194381Anh.LJJIJ(abstractC2194381AnhAl1, (DspPlaylist) aLambdaS68S0210000_46.l0, null, 6);
                }
                AbstractC2194381Anh abstractC2194381AnhAl12 = ((SubPlayerViewModel) aLambdaS68S0210000_46.l1).al1();
                if (abstractC2194381AnhAl12 != null) {
                    abstractC2194381AnhAl12.play(null);
                }
            } else {
                ((SubPlayerViewModel) aLambdaS68S0210000_46.l1).h.setValue(new C18RH("FROM_LOAD_DATA"));
            }
            SubPlayerViewModel subPlayerViewModel = (SubPlayerViewModel) aLambdaS68S0210000_46.l1;
            TabInfo tabInfo = subPlayerViewModel.f9638t;
            if (tabInfo != null && (backgroundPlayableGuideLogicCenter = subPlayerViewModel.u) != null) {
                backgroundPlayableGuideLogicCenter.LJFF(tabInfo);
            }
        } else {
            ((SubPlayerViewModel) aLambdaS68S0210000_46.l1).e.setValue(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11573c));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS68S0210000_46 aLambdaS68S0210000_46, Object obj) {
        BackgroundPlayableGuideLogicCenter backgroundPlayableGuideLogicCenter;
        ((MDLunaSubPlayerViewModel) aLambdaS68S0210000_46.l1).f.setValue(Boolean.FALSE);
        Intrinsics.checkNotNull((List) obj);
        if (!r5.isEmpty()) {
            if (aLambdaS68S0210000_46.z2) {
                AbstractC2194381Anh abstractC2194381AnhAl1 = ((MDLunaSubPlayerViewModel) aLambdaS68S0210000_46.l1).al1();
                if (abstractC2194381AnhAl1 != null) {
                    AbstractC2194381Anh.LJJIJ(abstractC2194381AnhAl1, (DspPlaylist) aLambdaS68S0210000_46.l0, null, 6);
                }
                AbstractC2194381Anh abstractC2194381AnhAl12 = ((MDLunaSubPlayerViewModel) aLambdaS68S0210000_46.l1).al1();
                if (abstractC2194381AnhAl12 != null) {
                    abstractC2194381AnhAl12.play(null);
                }
            } else {
                ((MDLunaSubPlayerViewModel) aLambdaS68S0210000_46.l1).h.setValue(new C18RH("FROM_LOAD_DATA"));
            }
            MDLunaSubPlayerViewModel mDLunaSubPlayerViewModel = (MDLunaSubPlayerViewModel) aLambdaS68S0210000_46.l1;
            TabInfo tabInfo = mDLunaSubPlayerViewModel.E;
            if (tabInfo != null && (backgroundPlayableGuideLogicCenter = mDLunaSubPlayerViewModel.F) != null) {
                backgroundPlayableGuideLogicCenter.LJFF(tabInfo);
            }
        } else {
            ((MDLunaSubPlayerViewModel) aLambdaS68S0210000_46.l1).e.setValue(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11573c));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS68S0210000_46 r8, java.lang.Object r9) {
        /*
            java.util.List r9 = (java.util.List) r9
            java.lang.Object r0 = r8.l1
            com.ss.android.ugc.aweme.custom.LunaCustomPlayerViewModel r0 = (com.ss.android.ugc.aweme.custom.LunaCustomPlayerViewModel) r0
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.f
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setValue(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            boolean r0 = r9.isEmpty()
            r7 = 1
            r0 = r0 ^ 1
            if (r0 == 0) goto Lb6
            boolean r0 = r8.z2
            r6 = 0
            if (r0 == 0) goto L58
            java.lang.Object r0 = r8.l1
            com.ss.android.ugc.aweme.custom.LunaCustomPlayerViewModel r0 = (com.ss.android.ugc.aweme.custom.LunaCustomPlayerViewModel) r0
            X.1Anh r2 = r0.al1()
            if (r2 == 0) goto L30
            java.lang.Object r1 = r8.l0
            com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist r1 = (com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist) r1
            r0 = 6
            X.AbstractC2194381Anh.LJJIJ(r2, r1, r6, r0)
        L30:
            java.lang.Object r0 = r8.l1
            com.ss.android.ugc.aweme.custom.LunaCustomPlayerViewModel r0 = (com.ss.android.ugc.aweme.custom.LunaCustomPlayerViewModel) r0
            X.1Anh r0 = r0.al1()
            if (r0 == 0) goto L40
            X.1Ao1 r1 = r0.getCurrent()
            if (r1 != 0) goto L4e
        L40:
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist r0 = (com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist) r0
            java.util.List r0 = r0.LIZIZ()
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            X.1Ao1 r1 = (X.C2194581Ao1) r1
        L4e:
            java.lang.Object r0 = r8.l1
            com.ss.android.ugc.aweme.custom.LunaCustomPlayerViewModel r0 = (com.ss.android.ugc.aweme.custom.LunaCustomPlayerViewModel) r0
            r0.ml1(r1)
        L55:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L58:
            java.lang.Object r0 = r8.l1
            com.ss.android.ugc.aweme.custom.LunaCustomPlayerViewModel r0 = (com.ss.android.ugc.aweme.custom.LunaCustomPlayerViewModel) r0
            androidx.lifecycle.MutableLiveData<X.18RH> r2 = r0.h
            X.18RH r1 = new X.18RH
            java.lang.String r0 = "FROM_LOAD_DATA"
            r1.<init>(r0)
            r2.setValue(r1)
            java.lang.Object r5 = r8.l1
            com.ss.android.ugc.aweme.custom.LunaCustomPlayerViewModel r5 = (com.ss.android.ugc.aweme.custom.LunaCustomPlayerViewModel) r5
            X.1Anh r0 = r5.al1()
            if (r0 == 0) goto L76
            X.1Ao1 r6 = r0.getCurrent()
        L76:
            com.ss.android.ugc.aweme.player.player.PageContext r0 = r5.b
            r4 = 0
            if (r0 == 0) goto Lab
            com.ss.android.ugc.aweme.external.DiversionEntranceParam r0 = r0.e
            if (r0 == 0) goto Lab
            boolean r0 = r0.LJ()
            if (r0 != r7) goto Lab
            r3 = 1
            com.ss.android.ugc.aweme.player.player.PageContext r0 = r5.b
            if (r0 == 0) goto La6
            com.ss.android.ugc.aweme.external.DiversionEntranceParam r0 = r0.e
            if (r0 == 0) goto La6
            boolean r0 = r0.LIZLLL()
            if (r0 != r7) goto La6
            X.1Anh r2 = r5.al1()
            if (r2 == 0) goto La4
            X.18RH r1 = new X.18RH
            java.lang.String r0 = "PAUSE_BY_GUIDE_USE_DIALOG_INTERCEPT"
            r1.<init>(r0)
            r2.pause(r1)
        La4:
            if (r3 == 0) goto Lab
        La6:
            androidx.lifecycle.MutableLiveData<X.1Ao1> r0 = r5.v
            r0.postValue(r6)
        Lab:
            com.ss.android.ugc.aweme.player.player.PageContext r0 = r5.b
            if (r0 == 0) goto L55
            com.ss.android.ugc.aweme.external.DiversionEntranceParam r0 = r0.e
            if (r0 == 0) goto L55
            r0.h = r4
            goto L55
        Lb6:
            java.lang.Object r0 = r8.l1
            com.ss.android.ugc.aweme.custom.LunaCustomPlayerViewModel r0 = (com.ss.android.ugc.aweme.custom.LunaCustomPlayerViewModel) r0
            androidx.lifecycle.MutableLiveData<java.lang.String> r2 = r0.e
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r1 = r0.getApplicationContext()
            r0 = 2131842876(0x7f11573c, float:1.93191E38)
            java.lang.String r0 = r1.getString(r0)
            r2.setValue(r0)
            goto L55
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS68S0210000_46.invoke$1(kotlin.jvm.internal.ALambdaS68S0210000_46, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS68S0210000_46 aLambdaS68S0210000_46, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPlayInfoRequestDelegate error: ");
        sb.append(th.getMessage());
        C2198431AuE.LIZIZ("Dsp.TTMediaPlayer", StringBuilderCache.release(sb));
        Pair<String, String> vidAndUrlPlayerInfoDelegate = ((MDLunaDataSource) ((C2194581Ao1) aLambdaS68S0210000_46.l0)).getLunaOriginData().getVidAndUrlPlayerInfoDelegate();
        if (vidAndUrlPlayerInfoDelegate != null) {
            TTMediaPlayer tTMediaPlayer = (TTMediaPlayer) aLambdaS68S0210000_46.l1;
            C2194581Ao1 c2194581Ao1 = (C2194581Ao1) aLambdaS68S0210000_46.l0;
            boolean z = aLambdaS68S0210000_46.z2;
            if (vidAndUrlPlayerInfoDelegate.getFirst().length() > 0 && vidAndUrlPlayerInfoDelegate.getSecond().length() > 0) {
                MDLunaDataSource mDLunaDataSource = (MDLunaDataSource) c2194581Ao1;
                String id = mDLunaDataSource.getId();
                String first = vidAndUrlPlayerInfoDelegate.getFirst();
                tTMediaPlayer.getClass();
                TTMediaPlayer.LJJIII(id, "vid", first, ProfileManager.VERSION, ProfileManager.VERSION);
                final String vid = vidAndUrlPlayerInfoDelegate.getFirst();
                final String url = vidAndUrlPlayerInfoDelegate.getSecond();
                final String id2 = mDLunaDataSource.getId();
                boolean z2 = tTMediaPlayer.LJJIFFI().e;
                C2199101AvJ c2199101AvJLJJIFFI = tTMediaPlayer.LJJIFFI();
                c2199101AvJLJJIFFI.getClass();
                Intrinsics.checkNotNullParameter(vid, "vid");
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(id2, "id");
                c2199101AvJLJJIFFI.LJI();
                c2199101AvJLJJIFFI.LIZIZ().setPlayAPIVersion(2, null);
                c2199101AvJLJJIFFI.LIZIZ().setVideoID(vid);
                c2199101AvJLJJIFFI.LIZIZ().setDataSource(new DataSource() { // from class: X.02Zk
                    @Override // com.ss.ttvideoengine.DataSource
                    public final String apiForFetcher(Map<String, String> map, int i) {
                        String str;
                        if (i != 2) {
                            return null;
                        }
                        String str2 = url;
                        if (map != null) {
                            for (Map.Entry<String, String> entry : map.entrySet()) {
                                str2 = str2 + '&' + entry.getKey() + '=' + entry.getValue();
                            }
                        }
                        Pair[] pairArr = new Pair[4];
                        pairArr[0] = TuplesKt.to("id", id2);
                        pairArr[1] = TuplesKt.to("media_id", vid);
                        if (str2.length() > 0) {
                            str = str2;
                        } else {
                            str = "empty api string";
                        }
                        pairArr[2] = TuplesKt.to("url", str);
                        pairArr[3] = TuplesKt.to(Scene.SCENE_SERVICE, "vid_play");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("luna_api_fetcher", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.player.player.ttvideoengine.TTVideoEngineWrapper", "com.ss.android.ugc.aweme.player.player.ttvideoengine.TTVideoEngineWrapper$setVidAndUrl$dataSource$1", "apiForFetcher", "(Ljava/util/Map;I)Ljava/lang/String;", "0");
                        return str2;
                    }
                });
                c2199101AvJLJJIFFI.LIZIZ().prepare();
                tTMediaPlayer.b.onPlayerInfoSet(mDLunaDataSource.getLunaOriginData());
                if (z2) {
                    tTMediaPlayer.LJJIFFI().LJFF();
                }
            } else {
                tTMediaPlayer.LJJIIJZLJL(String.valueOf(th.getMessage()), z);
            }
        } else {
            ((TTMediaPlayer) aLambdaS68S0210000_46.l1).LJJIIJZLJL(String.valueOf(th.getMessage()), aLambdaS68S0210000_46.z2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS68S0210000_46 aLambdaS68S0210000_46, Object obj) {
        Object obj2;
        Object obj3;
        Throwable th = (Throwable) obj;
        boolean z = th instanceof ApiServerException;
        String str = "";
        String str2 = ProfileManager.VERSION;
        if (z) {
            String strValueOf = String.valueOf(((C1008830cFa) aLambdaS68S0210000_46.l1).LIZIZ());
            long jCurrentTimeMillis = System.currentTimeMillis() - ((C1008830cFa) aLambdaS68S0210000_46.l1).LJFF.getLong("start_request_time");
            ApiException apiException = (ApiException) th;
            String strValueOf2 = String.valueOf(apiException.getErrorCode());
            String message = apiException.getMessage();
            if (message != null) {
                str = message;
            }
            Pair[] pairArr = new Pair[2];
            if (!aLambdaS68S0210000_46.z2) {
                obj3 = "0";
            } else {
                obj3 = ProfileManager.VERSION;
            }
            pairArr[0] = TuplesKt.to("is_preload", obj3);
            if (((Ref.ObjectRef) aLambdaS68S0210000_46.l0).element == CacheType.NONE) {
                str2 = "0";
            }
            pairArr[1] = TuplesKt.to("is_cache", str2);
            C21575419Oz.LIZ("/aweme/v1/series/aweme/feed/", "homepage_playlet_stream", false, MapsKt__MapsKt.mutableMapOf(pairArr), 0, strValueOf, jCurrentTimeMillis, strValueOf2, str);
        } else {
            String strValueOf3 = String.valueOf(((C1008830cFa) aLambdaS68S0210000_46.l1).LIZIZ());
            long jCurrentTimeMillis2 = System.currentTimeMillis() - ((C1008830cFa) aLambdaS68S0210000_46.l1).LJFF.getLong("start_request_time");
            String message2 = th.getMessage();
            if (message2 != null) {
                str = message2;
            }
            Pair[] pairArr2 = new Pair[2];
            if (!aLambdaS68S0210000_46.z2) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            pairArr2[0] = TuplesKt.to("is_preload", obj2);
            if (((Ref.ObjectRef) aLambdaS68S0210000_46.l0).element == CacheType.NONE) {
                str2 = "0";
            }
            pairArr2[1] = TuplesKt.to("is_cache", str2);
            C21575419Oz.LIZ("/aweme/v1/series/aweme/feed/", "homepage_playlet_stream", false, MapsKt__MapsKt.mutableMapOf(pairArr2), 0, strValueOf3, jCurrentTimeMillis2, GeckoXAdapter.INVALID_BUCKET_ID, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS68S0210000_46 aLambdaS68S0210000_46, Object obj) throws JSONException {
        Collection arrayList;
        long jLongValue;
        int size;
        int size2;
        MusicMixedCollectionsResponse musicMixedCollectionsResponse = (MusicMixedCollectionsResponse) obj;
        boolean zBooleanValue = false;
        if (aLambdaS68S0210000_46.z2) {
            ArrayList<MixCollectionInfo> createdList = musicMixedCollectionsResponse.getCreatedList();
            if (createdList != null) {
                List<SongListInfo> listLJFF = C2189431Afi.LJFF(createdList);
                ArrayList arrayList2 = (ArrayList) aLambdaS68S0210000_46.l0;
                if (arrayList2 != null) {
                    arrayList2.addAll(listLJFF);
                }
            }
            MutableLiveData<ArrayList<SongListInfo>> mutableLiveData = ((PublishPlayListViewModel) aLambdaS68S0210000_46.l1).e;
            ArrayList<SongListInfo> arrayList3 = (ArrayList) aLambdaS68S0210000_46.l0;
            if (arrayList3 == null) {
                arrayList3 = new ArrayList<>();
            }
            mutableLiveData.setValue(arrayList3);
            ((PublishPlayListViewModel) aLambdaS68S0210000_46.l1).g.setValue(0);
        } else {
            MutableLiveData<Boolean> mutableLiveData2 = ((PublishPlayListViewModel) aLambdaS68S0210000_46.l1).i;
            Boolean bool = Boolean.FALSE;
            mutableLiveData2.setValue(bool);
            MutableLiveData<ArrayList<SongListInfo>> mutableLiveData3 = ((PublishPlayListViewModel) aLambdaS68S0210000_46.l1).e;
            ArrayList<MixCollectionInfo> createdList2 = musicMixedCollectionsResponse.getCreatedList();
            if (createdList2 != null) {
                arrayList = C2189431Afi.LJFF(createdList2);
            } else {
                arrayList = new ArrayList();
            }
            mutableLiveData3.setValue(new ArrayList<>(arrayList));
            ((PublishPlayListViewModel) aLambdaS68S0210000_46.l1).f.setValue(bool);
        }
        MutableLiveData<Boolean> mutableLiveData4 = ((PublishPlayListViewModel) aLambdaS68S0210000_46.l1).j;
        Boolean createdHasMore = musicMixedCollectionsResponse.getCreatedHasMore();
        if (createdHasMore == null) {
            createdHasMore = Boolean.FALSE;
        }
        mutableLiveData4.setValue(createdHasMore);
        PublishPlayListViewModel publishPlayListViewModel = (PublishPlayListViewModel) aLambdaS68S0210000_46.l1;
        Long createdCursor = musicMixedCollectionsResponse.getCreatedCursor();
        if (createdCursor != null) {
            jLongValue = createdCursor.longValue();
        } else {
            jLongValue = 0;
        }
        publishPlayListViewModel.d = jLongValue;
        ArrayList<MixCollectionInfo> createdList3 = musicMixedCollectionsResponse.getCreatedList();
        if (createdList3 != null) {
            size = ((ArrayList) C2189431Afi.LJFF(createdList3)).size();
        } else {
            size = 0;
        }
        C2188301Adt c2188301Adt = C2188301Adt.LIZIZ;
        ArrayList arrayList4 = (ArrayList) aLambdaS68S0210000_46.l0;
        if (arrayList4 != null) {
            size2 = arrayList4.size();
        } else {
            size2 = size;
        }
        Boolean createdHasMore2 = musicMixedCollectionsResponse.getCreatedHasMore();
        if (createdHasMore2 != null) {
            zBooleanValue = createdHasMore2.booleanValue();
        }
        c2188301Adt.LJFF("PublishPlayListVM", size2, zBooleanValue, true, null, size);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS68S0210000_46 aLambdaS68S0210000_46, Object obj) {
        List list = (List) obj;
        MDLunaMainPlayerViewModel mDLunaMainPlayerViewModel = (MDLunaMainPlayerViewModel) aLambdaS68S0210000_46.l1;
        Type type = Type.NET;
        int i = mDLunaMainPlayerViewModel.D;
        mDLunaMainPlayerViewModel.E = type;
        MusicLoggerUtil.LJJIIJ(type, i);
        C2191341Ain.LIZJ = SystemClock.uptimeMillis();
        ((MDLunaMainPlayerViewModel) aLambdaS68S0210000_46.l1).f.setValue(Boolean.FALSE);
        ((MDLunaMainPlayerViewModel) aLambdaS68S0210000_46.l1).F.setValue(null);
        Intrinsics.checkNotNull(list);
        if (!list.isEmpty()) {
            AbstractC2194381Anh abstractC2194381AnhAl1 = ((MDLunaMainPlayerViewModel) aLambdaS68S0210000_46.l1).al1();
            if (abstractC2194381AnhAl1 != null) {
                AbstractC2194381Anh.LJJIJ(abstractC2194381AnhAl1, (DspPlaylist) aLambdaS68S0210000_46.l0, new C18RH("FROM_CHANGE_PLAYLIST_AUTO_SET_DATA_SOURCE"), 4);
            }
            if (aLambdaS68S0210000_46.z2) {
                ((MDLunaMainPlayerViewModel) aLambdaS68S0210000_46.l1).ml1((C2194581Ao1) CollectionsKt___CollectionsKt.firstOrNull((List) ((DspPlaylist) aLambdaS68S0210000_46.l0).LIZIZ()));
            }
        } else {
            ((MDLunaMainPlayerViewModel) aLambdaS68S0210000_46.l1).e.setValue(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11573c));
        }
        MDLunaMainPlayerViewModel mDLunaMainPlayerViewModel2 = (MDLunaMainPlayerViewModel) aLambdaS68S0210000_46.l1;
        list.size();
        mDLunaMainPlayerViewModel2.getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS68S0210000_46 aLambdaS68S0210000_46, Object obj) throws JSONException {
        JSONObject jSONObject;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CommerceInfoRepo commerceInfoRepo = (CommerceInfoRepo) aLambdaS68S0210000_46.l1;
        boolean z = aLambdaS68S0210000_46.z2;
        List list = (List) aLambdaS68S0210000_46.l0;
        commerceInfoRepo.getClass();
        Lazy lazy = JSONUtil.LIZ;
        CommerceInfoResponse commerceInfoResponse = (CommerceInfoResponse) GsonProtectorUtils.fromJson(JSONUtil.LIZIZ(), it, CommerceInfoResponse.class);
        JSONObject jSONObject2 = new JSONObject(it);
        String str = commerceInfoRepo.LIZLLL;
        if (str != null) {
            jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.putOpt(next, jSONObject2.opt(next));
            }
            jSONObject.remove("rawResponse");
        } else {
            jSONObject = null;
        }
        if (z) {
            if (jSONObject != null) {
                jSONObject2 = jSONObject;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("data", jSONObject2);
            jSONObject3.put("includes", list);
            jSONObject3.put("logId", commerceInfoResponse.getLogId());
            EventCenter.enqueueEvent(new Event("app.onCommerceInfoUpdated", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject3)));
        }
        if (jSONObject != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) != null) {
            it = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
        commerceInfoResponse.setRawResponse(it);
        return commerceInfoResponse;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS68S0210000_46 aLambdaS68S0210000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        String pluginPath = setStateImmediate.getPluginPath();
        if (pluginPath != null && pluginPath.length() > 0 && ((ProfileNaviEditorViewModel) aLambdaS68S0210000_46.l1).a) {
            C2187251AcC c2187251AcCLIZLLL = C2187151Ac2.LIZLLL(0, (Effect) aLambdaS68S0210000_46.l0, true ^ aLambdaS68S0210000_46.z2);
            List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
            List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
            int i = setStateImmediate.curSecondTabIndex;
            int i2 = setStateImmediate.curHighTabIndex;
            List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
            String str = setStateImmediate.headStickerPath;
            String str2 = setStateImmediate.pluginPath;
            List<C18ED> list4 = setStateImmediate.prePluginPaths;
            String str3 = setStateImmediate.avatarPictureKey;
            String str4 = setStateImmediate.bodyPictureKey;
            setStateImmediate.getClass();
            return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcCLIZLLL, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
        }
        return setStateImmediate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS68S0210000_46 aLambdaS68S0210000_46, Object obj) {
        String str;
        C2187251AcC c2187251AcC;
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        String pluginPath = setStateImmediate.getPluginPath();
        if (pluginPath != null && pluginPath.length() > 0) {
            ProfileNaviEditorViewModel profileNaviEditorViewModel = (ProfileNaviEditorViewModel) aLambdaS68S0210000_46.l1;
            if (profileNaviEditorViewModel.a) {
                C2187251AcC c2187251AcC2 = profileNaviEditorViewModel.l;
                if (c2187251AcC2 != null) {
                    str = c2187251AcC2.LIZIZ;
                } else {
                    str = null;
                }
                if (!Intrinsics.areEqual(str, ((Effect) aLambdaS68S0210000_46.l0).getUnzipPath()) || (c2187251AcC = ((ProfileNaviEditorViewModel) aLambdaS68S0210000_46.l1).l) == null || c2187251AcC.LIZJ != aLambdaS68S0210000_46.z2) {
                    C2187251AcC c2187251AcCLIZLLL = C2187151Ac2.LIZLLL(0, (Effect) aLambdaS68S0210000_46.l0, aLambdaS68S0210000_46.z2);
                    ((ProfileNaviEditorViewModel) aLambdaS68S0210000_46.l1).l = c2187251AcCLIZLLL;
                    List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
                    List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
                    int i = setStateImmediate.curSecondTabIndex;
                    int i2 = setStateImmediate.curHighTabIndex;
                    List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
                    String str2 = setStateImmediate.headStickerPath;
                    String str3 = setStateImmediate.pluginPath;
                    List<C18ED> list4 = setStateImmediate.prePluginPaths;
                    String str4 = setStateImmediate.avatarPictureKey;
                    String str5 = setStateImmediate.bodyPictureKey;
                    setStateImmediate.getClass();
                    return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcCLIZLLL, str2, str3, list4, str4, str5, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
                }
            }
        }
        return setStateImmediate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [com.ss.android.ugc.aweme.dsp.playlist.daily.DailyPlaylistViewModel] */
    /* JADX WARN: Type inference failed for: r1v16, types: [com.ss.android.ugc.aweme.dsp.playlist.daily.DailyPlaylistViewModel] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.util.ArrayList] */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS68S0210000_46 aLambdaS68S0210000_46, Object obj) {
        ?? EmptyList;
        C2194731AoG c2194731AoG;
        MusicPlaylistDetailResponse musicPlaylistDetailResponse = (MusicPlaylistDetailResponse) obj;
        if (musicPlaylistDetailResponse.status_code == 0) {
            ((DailyPlaylistViewModel) aLambdaS68S0210000_46.l1).g.postValue(Boolean.FALSE);
            List list = (List) aLambdaS68S0210000_46.l0;
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (((C2195261Ap7) obj2).LIZ() instanceof C2194731AoG) {
                        arrayList.add(obj2);
                    }
                }
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object objLIZ = ((C2195261Ap7) it.next()).LIZ();
                    Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.musiccard.basedialog.LunaDataSourceWrapper");
                    EmptyList.add(((C2194731AoG) objLIZ).LIZ.getId());
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (aLambdaS68S0210000_46.z2) {
                ArrayList<C2195261Ap7> arrayList2 = new ArrayList<>();
                List list2 = (List) aLambdaS68S0210000_46.l0;
                if (list2 != null) {
                    arrayList2.addAll(list2);
                }
                ?? r1 = (DailyPlaylistViewModel) aLambdaS68S0210000_46.l1;
                Intrinsics.checkNotNull(musicPlaylistDetailResponse);
                List<C2195261Ap7> listBl1 = r1.bl1(musicPlaylistDetailResponse, EmptyList, ((DailyPlaylistViewModel) aLambdaS68S0210000_46.l1).al1(arrayList2));
                if (listBl1 != null) {
                    arrayList2.addAll(listBl1);
                }
                ((DailyPlaylistViewModel) aLambdaS68S0210000_46.l1).k = musicPlaylistDetailResponse.getHasMore();
                ((DailyPlaylistViewModel) aLambdaS68S0210000_46.l1).u.postValue(new C2194301AnZ(arrayList2, Intrinsics.areEqual(musicPlaylistDetailResponse.getHasMore(), Boolean.TRUE), false));
            } else {
                ArrayList arrayList3 = new ArrayList();
                if (musicPlaylistDetailResponse.getPlaylistInfo() == null) {
                    ((DailyPlaylistViewModel) aLambdaS68S0210000_46.l1).g.postValue(Boolean.TRUE);
                } else {
                    arrayList3.add(((DailyPlaylistViewModel) aLambdaS68S0210000_46.l1).Yk1());
                    ((DailyPlaylistViewModel) aLambdaS68S0210000_46.l1).f9610t = musicPlaylistDetailResponse.getPlaylistInfo();
                    ?? r0 = (DailyPlaylistViewModel) aLambdaS68S0210000_46.l1;
                    Intrinsics.checkNotNull(musicPlaylistDetailResponse);
                    List<C2195261Ap7> listBl12 = r0.bl1(musicPlaylistDetailResponse, EmptyList, 0);
                    if (listBl12 != null) {
                        arrayList3.addAll(listBl12);
                    }
                    ((DailyPlaylistViewModel) aLambdaS68S0210000_46.l1).k = musicPlaylistDetailResponse.getHasMore();
                    ((DailyPlaylistViewModel) aLambdaS68S0210000_46.l1).u.postValue(new C2194301AnZ(arrayList3, Intrinsics.areEqual(musicPlaylistDetailResponse.getHasMore(), Boolean.TRUE), false));
                    DailyPlaylistViewModel dailyPlaylistViewModel = (DailyPlaylistViewModel) aLambdaS68S0210000_46.l1;
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        if (next instanceof C2194341And) {
                            arrayList4.add(next);
                        }
                    }
                    ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                    Iterator it3 = arrayList4.iterator();
                    while (it3.hasNext()) {
                        Object obj3 = ((C2195261Ap7) it3.next()).LIZIZ;
                        MDLunaDataSource mDLunaDataSource = null;
                        if ((obj3 instanceof C2194731AoG) && (c2194731AoG = (C2194731AoG) obj3) != null) {
                            mDLunaDataSource = c2194731AoG.LIZ;
                        }
                        Intrinsics.checkNotNull(mDLunaDataSource, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDDataSource");
                        arrayList5.add(mDLunaDataSource);
                    }
                    dailyPlaylistViewModel.s = (C2194581Ao1) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList5);
                }
            }
            ((DailyPlaylistViewModel) aLambdaS68S0210000_46.l1).w = musicPlaylistDetailResponse.getCursor();
            ((DailyPlaylistViewModel) aLambdaS68S0210000_46.l1).e.postValue(0);
            DailyPlaylistViewModel dailyPlaylistViewModel2 = (DailyPlaylistViewModel) aLambdaS68S0210000_46.l1;
            dailyPlaylistViewModel2.l.postValue(dailyPlaylistViewModel2.k);
        } else if (aLambdaS68S0210000_46.z2) {
            ((DailyPlaylistViewModel) aLambdaS68S0210000_46.l1).e.postValue(-1);
        } else {
            ((DailyPlaylistViewModel) aLambdaS68S0210000_46.l1).g.postValue(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel] */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS68S0210000_46 aLambdaS68S0210000_46, Object obj) {
        ?? EmptyList;
        MusicPlaylistDetailResponse musicPlaylistDetailResponse = (MusicPlaylistDetailResponse) obj;
        if (musicPlaylistDetailResponse.status_code == 0) {
            ((BaseMusicCardPlaylistViewModel) aLambdaS68S0210000_46.l1).h.postValue(Boolean.FALSE);
            List list = (List) aLambdaS68S0210000_46.l0;
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (((C2195261Ap7) obj2).LIZ() instanceof C2194731AoG) {
                        arrayList.add(obj2);
                    }
                }
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object objLIZ = ((C2195261Ap7) it.next()).LIZ();
                    Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.musiccard.basedialog.LunaDataSourceWrapper");
                    EmptyList.add(((C2194731AoG) objLIZ).LIZ.getId());
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (aLambdaS68S0210000_46.z2) {
                ArrayList<C2195261Ap7> arrayList2 = new ArrayList<>();
                List list2 = (List) aLambdaS68S0210000_46.l0;
                if (list2 != null) {
                    arrayList2.addAll(list2);
                }
                ?? r3 = (BaseMusicCardPlaylistViewModel) aLambdaS68S0210000_46.l1;
                Intrinsics.checkNotNull(musicPlaylistDetailResponse);
                List<C2195261Ap7> listHl1 = r3.hl1(musicPlaylistDetailResponse, Integer.valueOf(((BaseMusicCardPlaylistViewModel) aLambdaS68S0210000_46.l1).gl1()), EmptyList, ((BaseMusicCardPlaylistViewModel) aLambdaS68S0210000_46.l1).bl1(arrayList2));
                if (listHl1 != null) {
                    arrayList2.addAll(listHl1);
                }
                ((BaseMusicCardPlaylistViewModel) aLambdaS68S0210000_46.l1).j = musicPlaylistDetailResponse.getHasMore();
                ((BaseMusicCardPlaylistViewModel) aLambdaS68S0210000_46.l1).p.postValue(new C2194301AnZ(arrayList2, Intrinsics.areEqual(musicPlaylistDetailResponse.getHasMore(), Boolean.TRUE), false));
            } else {
                ArrayList arrayList3 = new ArrayList();
                if (musicPlaylistDetailResponse.getPlaylistInfo() == null) {
                    ((BaseMusicCardPlaylistViewModel) aLambdaS68S0210000_46.l1).h.postValue(Boolean.TRUE);
                } else {
                    arrayList3.add(((BaseMusicCardPlaylistViewModel) aLambdaS68S0210000_46.l1).Zk1(musicPlaylistDetailResponse.getPlaylistInfo()));
                    ((BaseMusicCardPlaylistViewModel) aLambdaS68S0210000_46.l1).o = musicPlaylistDetailResponse.getPlaylistInfo();
                    ?? r1 = (BaseMusicCardPlaylistViewModel) aLambdaS68S0210000_46.l1;
                    Intrinsics.checkNotNull(musicPlaylistDetailResponse);
                    List<C2195261Ap7> listHl12 = r1.hl1(musicPlaylistDetailResponse, Integer.valueOf(((BaseMusicCardPlaylistViewModel) aLambdaS68S0210000_46.l1).gl1()), EmptyList, 0);
                    if (listHl12 != null) {
                        arrayList3.addAll(listHl12);
                    }
                    ((BaseMusicCardPlaylistViewModel) aLambdaS68S0210000_46.l1).j = musicPlaylistDetailResponse.getHasMore();
                    ((BaseMusicCardPlaylistViewModel) aLambdaS68S0210000_46.l1).p.postValue(new C2194301AnZ(arrayList3, Intrinsics.areEqual(musicPlaylistDetailResponse.getHasMore(), Boolean.TRUE), false));
                }
            }
            ((BaseMusicCardPlaylistViewModel) aLambdaS68S0210000_46.l1).f11420t = musicPlaylistDetailResponse.getCursor();
            ((BaseMusicCardPlaylistViewModel) aLambdaS68S0210000_46.l1).f.postValue(0);
            BaseMusicCardPlaylistViewModel baseMusicCardPlaylistViewModel = (BaseMusicCardPlaylistViewModel) aLambdaS68S0210000_46.l1;
            baseMusicCardPlaylistViewModel.k.postValue(baseMusicCardPlaylistViewModel.j);
        } else if (aLambdaS68S0210000_46.z2) {
            ((BaseMusicCardPlaylistViewModel) aLambdaS68S0210000_46.l1).f.postValue(-1);
        } else {
            ((BaseMusicCardPlaylistViewModel) aLambdaS68S0210000_46.l1).h.postValue(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0210000_46(C2194581Ao1 c2194581Ao1, TTMediaPlayer tTMediaPlayer, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2194581Ao1;
        this.l1 = tTMediaPlayer;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0210000_46(CustomPlayerViewModel customPlayerViewModel, boolean z, DspPlaylist dspPlaylist, int i) {
        super(1);
        this.$t = i;
        this.l1 = customPlayerViewModel;
        this.z2 = z;
        this.l0 = dspPlaylist;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS68S0210000_46(CommerceInfoRepo commerceInfoRepo, CommerceInfoRepo commerceInfoRepo2, boolean z, List<String> list) {
        super(1);
        this.$t = list;
        this.l1 = commerceInfoRepo;
        this.z2 = commerceInfoRepo2;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0210000_46(MDLunaSubPlayerViewModel mDLunaSubPlayerViewModel, boolean z, DspPlaylist dspPlaylist, int i) {
        super(1);
        this.$t = i;
        this.l1 = mDLunaSubPlayerViewModel;
        this.z2 = z;
        this.l0 = dspPlaylist;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0210000_46(SubPlayerViewModel subPlayerViewModel, boolean z, DspPlaylist dspPlaylist, int i) {
        super(1);
        this.$t = i;
        this.l1 = subPlayerViewModel;
        this.z2 = z;
        this.l0 = dspPlaylist;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS68S0210000_46(C1008830cFa c1008830cFa, C1008830cFa c1008830cFa2, boolean z, Ref.ObjectRef<CacheType> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = c1008830cFa;
        this.z2 = c1008830cFa2;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0210000_46(LunaCustomPlayerViewModel lunaCustomPlayerViewModel, boolean z, DspPlaylist dspPlaylist, int i) {
        super(1);
        this.$t = i;
        this.l1 = lunaCustomPlayerViewModel;
        this.z2 = z;
        this.l0 = dspPlaylist;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0210000_46(boolean z, C2192711Al0 c2192711Al0, FeedMusicPlaylistDetailFragment feedMusicPlaylistDetailFragment, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l0 = c2192711Al0;
        this.l1 = feedMusicPlaylistDetailFragment;
    }
}
