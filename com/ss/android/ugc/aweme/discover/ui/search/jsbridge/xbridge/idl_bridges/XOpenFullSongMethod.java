package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges;

import X.C1216110hdu;
import X.C1216400heN;
import X.C18ID;
import X.C18IE;
import X.C18O7;
import X.C2189241AfP;
import X.C2193291Alw;
import X.C2194521Anv;
import X.C2194541Anx;
import X.C2197471Asg;
import X.C524630Kb4;
import X.C600602Ft;
import X.C892520Yt5;
import X.C897090Z1c;
import X.C897100Z1d;
import X.C897110Z1e;
import X.InterfaceC2192231AkE;
import X.InterfaceC2194211AnQ;
import X.InterfaceC2194661Ao9;
import X.InterfaceC2194801AoN;
import X.InterfaceC2195061Aon;
import X.InterfaceC2195411ApM;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import com.ss.android.ugc.aweme.dsp.IDspHelper;
import com.ss.android.ugc.aweme.dsp.ILunaExtService;
import com.ss.android.ugc.aweme.dsp.entrance.DspHelper;
import com.ss.android.ugc.aweme.dsp.playerservice.SongListProvider;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playerservice.playlist.RecommendPlaylist;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.external.PageParam;
import com.ss.android.ugc.aweme.external.RequestParam;
import com.ss.android.ugc.aweme.external.RequestType;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.miniluna.LunaExtService;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrack;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.music.MusicServiceController;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musiclist.ISongListProvider;
import com.ss.android.ugc.aweme.musiclist.PlaylistProvider;
import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class XOpenFullSongMethod extends C18ID implements StatefulMethod {
    public final String c = "openFullSong";
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 207));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 208));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 209));

    @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod
    public final String getName() {
        return this.c;
    }

    public final Context LIZJ() {
        return (Context) this.d.getValue();
    }

    public final MusicPlayHelper LIZLLL() {
        return (MusicPlayHelper) this.e.getValue();
    }

    public final String LJ() {
        C892520Yt5 c892520Yt5 = (C892520Yt5) C524630Kb4.LIZ(getContextProviderFactory(), C892520Yt5.class);
        if (c892520Yt5 != null) {
            String str = c892520Yt5.LIZJ;
            if (str != null) {
                Context contextLIZJ = LIZJ();
                if (contextLIZJ != null) {
                    return C897100Z1d.LIZ(contextLIZJ, str);
                }
                throw new Error("Context is null");
            }
            throw new Error("cannot find lynx scene");
        }
        throw new Error("LynxDataCenter is null");
    }

    public final void LJI(C18O7 c18o7, CompletionBlock<C18IE> completionBlock) {
        String strOptString = c18o7.toJSON().optString("media");
        Intrinsics.checkNotNull(strOptString);
        Object objFromJson = GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), strOptString, new TypeToken<NetTrack>() { // from class: X.101K
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        LJIIIIZZ(ILunaExtService.DefaultImpls.getTrack$default(LunaExtService.LIZLLL(), (NetTrack) objFromJson, null, 2, null), false, c18o7, completionBlock);
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C18IE.class)), null, 2, null);
    }

    public final void LJFF(C18O7 c18o7, CompletionBlock<C18IE> completionBlock) throws NumberFormatException {
        String string;
        String string2;
        String string3;
        Object objLIZ;
        Boolean bool;
        boolean zBooleanValue;
        FragmentActivity fragmentActivity;
        MusicPlayHelper musicPlayHelperLIZLLL;
        String str;
        MusicPlayHelper musicPlayHelperLIZLLL2;
        InterfaceC2194801AoN interfaceC2194801AoNLJFF;
        InterfaceC2195061Aon interfaceC2195061AonLJIILIIL;
        Object objLIZ2;
        Object objLIZ3;
        Object objLIZ4;
        String strOptString = c18o7.toJSON().optString("media");
        String music_id = c18o7.getMusic_id();
        Map<String, Object> music_extra = c18o7.getMusic_extra();
        String str2 = "";
        if (music_extra == null || (objLIZ4 = C600602Ft.LIZ(music_extra, "enter_from")) == null || (string = objLIZ4.toString()) == null) {
            string = "";
        }
        if (music_extra == null || (objLIZ3 = C600602Ft.LIZ(music_extra, "search_id")) == null || (string2 = objLIZ3.toString()) == null) {
            string2 = "";
        }
        if (music_extra == null || (objLIZ2 = C600602Ft.LIZ(music_extra, "search_result_id")) == null || (string3 = objLIZ2.toString()) == null) {
            string3 = "";
        }
        MobParam mobParam = new MobParam();
        mobParam.buildEnterFrom("w_song_detail");
        mobParam.buildQueueName("recommend");
        mobParam.buildPageName("w_song_detail");
        mobParam.buildPreviousPage(string);
        HashMap<String, String> map = new HashMap<>();
        map.put("sub_page", string);
        try {
            if (!TextUtils.isEmpty(string2) || !TextUtils.isEmpty(string3)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("search_id", string2);
                jSONObject.put("search_result_id", string3);
                map.put("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.sea.j.xb.id.xop1", "hdefmu", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        mobParam.buildExtra(map);
        if (music_extra != null) {
            objLIZ = C600602Ft.LIZ(music_extra, "playBackground");
        } else {
            objLIZ = null;
        }
        if (objLIZ instanceof Boolean) {
            bool = (Boolean) objLIZ;
        } else {
            bool = null;
        }
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        if (music_id != null) {
            mobParam.setEnterMethod("full_song_link");
            IDspHelper iDspHelperLJIIJ = DspHelper.LJIIJ();
            Context contextLIZJ = LIZJ();
            if (contextLIZJ != null) {
                String string4 = contextLIZJ.getString(R.string.__res_0x7f117939);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                RequestParam requestParam = new RequestParam();
                requestParam.buildMusicId(music_id);
                requestParam.buildRequestType(RequestType.SearchMusic);
                requestParam.buildScene(3);
                PageParam pageParam = new PageParam();
                pageParam.buildPageTitle(string4);
                pageParam.buildEnablePreload(true);
                pageParam.buildEnableDialogSplit(true);
                pageParam.buildReleaseWhenExit(true);
                String string5 = contextLIZJ.getString(R.string.__res_0x7f117935);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                pageParam.buildCollectionSucceedToastString(string5);
                DspParam.CREATOR.getClass();
                C2193291Alw c2193291Alw = new C2193291Alw();
                c2193291Alw.LIZIZ(pageParam);
                c2193291Alw.LIZJ(requestParam);
                c2193291Alw.LIZ = mobParam;
                DspParam dspParam = new DspParam(c2193291Alw);
                MusicPlayHelper musicPlayHelperLIZLLL3 = LIZLLL();
                if (musicPlayHelperLIZLLL3 != null) {
                    musicPlayHelperLIZLLL3.vl1(new C1216400heN(0, mobParam.getEnterFrom(), true, string2, string3, mobParam.getEnterMethod(), mobParam.getPreviousPage(), (String) null, (JSONObject) null, 896));
                }
                IDspHelper.DefaultImpls.openDspPlayPage$default(iDspHelperLJIIJ, contextLIZJ, null, null, null, dspParam, false, 32, null);
            }
        } else if (strOptString != null) {
            mobParam.setEnterMethod("full_song_player");
            Object objFromJson = GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), strOptString, new TypeToken<MDMediaStruct>() { // from class: X.1ApA
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            MDMediaStruct mDMediaStruct = (MDMediaStruct) objFromJson;
            mDMediaStruct.getId();
            IDspHelper iDspHelperLJIIJ2 = DspHelper.LJIIJ();
            Context contextLIZJ2 = LIZJ();
            if ((contextLIZJ2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) contextLIZJ2) != null && (musicPlayHelperLIZLLL = LIZLLL()) != null && (str = musicPlayHelperLIZLLL.g.LIZ) != null) {
                String string6 = fragmentActivity.getString(R.string.__res_0x7f117939);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                PageParam pageParam2 = new PageParam();
                pageParam2.buildPageTitle(string6);
                pageParam2.buildReleaseWhenExit(false);
                pageParam2.buildEnablePreload(false);
                pageParam2.buildEnableDialogSplit(true);
                pageParam2.buildRemoveNoOriginDataSet(true);
                String string7 = fragmentActivity.getString(R.string.__res_0x7f117935);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                pageParam2.buildCollectionSucceedToastString(string7);
                DspParam.CREATOR.getClass();
                C2193291Alw c2193291Alw2 = new C2193291Alw();
                c2193291Alw2.LIZIZ(pageParam2);
                c2193291Alw2.LIZ = mobParam;
                DspParam dspParam2 = new DspParam(c2193291Alw2);
                String id = mDMediaStruct.getId();
                if (id != null) {
                    long j = Long.parseLong(id);
                    MusicPlayHelper musicPlayHelperLIZLLL4 = LIZLLL();
                    if ((musicPlayHelperLIZLLL4 == null || musicPlayHelperLIZLLL4.dl1() != j) && (musicPlayHelperLIZLLL2 = LIZLLL()) != null) {
                        musicPlayHelperLIZLLL2.ul1(false, false);
                    }
                    MusicPlayHelper musicPlayHelperLIZLLL5 = LIZLLL();
                    if (musicPlayHelperLIZLLL5 != null) {
                        String id2 = mDMediaStruct.getId();
                        if (id2 != null) {
                            str2 = id2;
                        }
                        musicPlayHelperLIZLLL5.q = str2;
                    }
                    MusicPlayHelper musicPlayHelperLIZLLL6 = LIZLLL();
                    if (musicPlayHelperLIZLLL6 != null) {
                        musicPlayHelperLIZLLL6.o = true;
                    }
                    MusicPlayHelper musicPlayHelperLIZLLL7 = LIZLLL();
                    if (musicPlayHelperLIZLLL7 != null) {
                        musicPlayHelperLIZLLL7.tl1("search", false).LJII();
                    }
                    MusicPlayHelper musicPlayHelperLIZLLL8 = LIZLLL();
                    if (musicPlayHelperLIZLLL8 != null && musicPlayHelperLIZLLL8.dl1() == j) {
                        MusicPlayHelper musicPlayHelperLIZLLL9 = LIZLLL();
                        if (musicPlayHelperLIZLLL9 != null) {
                            musicPlayHelperLIZLLL9.vl1(new C1216400heN(0, mobParam.getEnterFrom(), true, string2, string3, mobParam.getEnterMethod(), mobParam.getPreviousPage(), (String) null, (JSONObject) null, 896));
                        }
                    } else {
                        C2194521Anv c2194521AnvLIZ = C2194541Anx.LIZ(mDMediaStruct, C2189241AfP.LJIIIIZZ);
                        if (c2194521AnvLIZ != null) {
                            c2194521AnvLIZ.setSourceQueue("single");
                            MusicPlayHelper musicPlayHelperLIZLLL10 = LIZLLL();
                            if (musicPlayHelperLIZLLL10 != null) {
                                RecommendPlaylist playlist = PlaylistProvider.LIZJ().LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(c2194521AnvLIZ));
                                Intrinsics.checkNotNullParameter(playlist, "playlist");
                                MusicServiceController musicServiceController = musicPlayHelperLIZLLL10.g;
                                musicServiceController.getClass();
                                InterfaceC2194801AoN interfaceC2194801AoNLJFF2 = musicServiceController.LJFF();
                                if (interfaceC2194801AoNLJFF2 != null) {
                                    interfaceC2194801AoNLJFF2.LJJJJZI(playlist);
                                }
                            }
                            MusicPlayHelper musicPlayHelperLIZLLL11 = LIZLLL();
                            if (musicPlayHelperLIZLLL11 != null) {
                                MusicPlayHelper.pl1(musicPlayHelperLIZLLL11, fragmentActivity, mDMediaStruct, zBooleanValue, new C1216400heN(0, mobParam.getEnterFrom(), true, string2, string3, mobParam.getEnterMethod(), mobParam.getPreviousPage(), (String) null, (JSONObject) null, 896));
                            }
                        }
                    }
                    MusicPlayHelper musicPlayHelperLIZLLL12 = LIZLLL();
                    if (musicPlayHelperLIZLLL12 != null && (interfaceC2194801AoNLJFF = musicPlayHelperLIZLLL12.g.LJFF()) != null && (interfaceC2195061AonLJIILIIL = interfaceC2194801AoNLJFF.LJIILIIL()) != null) {
                        interfaceC2195061AonLJIILIIL.setHasMore(true);
                    }
                    IDspHelper.DefaultImpls.openDspPlayPage$default(iDspHelperLJIIJ2, fragmentActivity, str, null, null, dspParam2, false, 32, null);
                }
            }
        }
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C18IE.class)), null, 2, null);
    }

    public final void LJII(C18O7 c18o7, CompletionBlock<C18IE> completionBlock) {
        int iIntValue;
        FragmentActivity fragmentActivity;
        JSONObject jSONObject;
        String str;
        boolean z;
        boolean z2;
        MusicPlayHelper musicPlayHelperLIZLLL;
        ISongListProvider songListProvider;
        String str2;
        String str3;
        String str4;
        String str5;
        InterfaceC2192231AkE interfaceC2192231AkE;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Object objLIZ;
        String strOptString = c18o7.toJSON().optString("playlist_media");
        String playlistId = c18o7.getPlaylistId();
        Object objFromJson = GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), strOptString, new TypeToken<List<? extends NetTrack>>() { // from class: X.101J
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) objFromJson).iterator();
        while (it.hasNext()) {
            arrayList.add(ILunaExtService.DefaultImpls.getTrack$default(LunaExtService.LIZLLL(), (NetTrack) it.next(), null, 2, null));
        }
        String str6 = "";
        if (playlistId == null) {
            playlistId = "";
        }
        Number initialIndex = c18o7.getInitialIndex();
        if (initialIndex != null) {
            iIntValue = initialIndex.intValue();
        } else {
            iIntValue = 0;
        }
        Context contextLIZJ = LIZJ();
        if ((contextLIZJ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) contextLIZJ) != null) {
            String namespace = LJ();
            Map<String, Object> music_extra = c18o7.getMusic_extra();
            if (music_extra == null || (objLIZ = C600602Ft.LIZ(music_extra, "search_track")) == null || (jSONObject = FormatExtensionKtKt.toJSONObject(objLIZ)) == null) {
                jSONObject = new JSONObject();
            }
            String strOptString2 = jSONObject.optString("enter_from");
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            String strOptString3 = jSONObject.optString("search_id");
            if (strOptString3 == null) {
                strOptString3 = "";
            }
            String strOptString4 = jSONObject.optString("search_result_id");
            if (strOptString4 == null) {
                strOptString4 = "";
            }
            String strOptString5 = jSONObject.optString("search_keyword");
            if (strOptString5 == null) {
                strOptString5 = "";
            }
            int iOptInt = jSONObject.optInt("rank");
            MobParam mobParam = new MobParam();
            mobParam.buildEnterFrom(strOptString2);
            mobParam.buildPreviousPage(strOptString2);
            HashMap<String, String> map = new HashMap<>();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("search_params");
            if (jSONObjectOptJSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) == null) {
                str = "";
            } else {
                str = "";
                str6 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            }
            map.put("search_params", str6);
            mobParam.buildExtra(map);
            C1216400heN c1216400heN = new C1216400heN(0, mobParam.getEnterFrom(), true, strOptString3, strOptString4, mobParam.getEnterMethod(), strOptString2, strOptString5, jSONObject, Integer.valueOf(iOptInt));
            C897110Z1e c897110Z1e = (C897110Z1e) this.f.getValue();
            if (c897110Z1e != null && !c897110Z1e.isShow()) {
                z = true;
            } else {
                z = false;
            }
            MusicPlayHelper musicPlayHelperLIZLLL2 = LIZLLL();
            if (musicPlayHelperLIZLLL2 != null) {
                Intrinsics.checkNotNullParameter(namespace, "namespace");
                Track track = (Track) arrayList.get(iIntValue);
                musicPlayHelperLIZLLL2.d = null;
                musicPlayHelperLIZLLL2.l = true;
                MusicServiceController musicServiceControllerTl1 = musicPlayHelperLIZLLL2.tl1(namespace, true);
                musicServiceControllerTl1.LIZIZ(c1216400heN);
                musicServiceControllerTl1.LIZ(musicPlayHelperLIZLLL2.x);
                track.getId();
                musicPlayHelperLIZLLL2.b.setValue(new Pair<>(1, Long.valueOf(Long.parseLong(track.getId()))));
                musicPlayHelperLIZLLL2.fl1().LIZ = c1216400heN;
                C1216110hdu c1216110hduFl1 = musicPlayHelperLIZLLL2.fl1();
                if (musicServiceControllerTl1.LIZIZ.LIZ && (interfaceC2192231AkE = musicServiceControllerTl1.LJIILJJIL) != null) {
                    interfaceC2192231AkE.LJJIJIIJI(c1216110hduFl1);
                }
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
                ILunaExtService iLunaExtService = (ILunaExtService) ServiceManagerExt.getOrNull(ILunaExtService.class);
                if (iLunaExtService != null) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Track track2 = (Track) it2.next();
                        track2.setMediaType(NetMediaType.TRACK);
                        MDLunaDataSource mDLunaDataSource = iLunaExtService.getMDLunaDataSource(track2);
                        if (mDLunaDataSource != null) {
                            arrayList2.add(mDLunaDataSource);
                        }
                    }
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        C2194521Anv c2194521Anv = (C2194521Anv) it3.next();
                        c2194521Anv.setSourceQueue("single");
                        try {
                            C1216400heN c1216400heN2 = musicServiceControllerTl1.LIZLLL;
                            if (c1216400heN2 != null) {
                                str2 = c1216400heN2.LIZLLL;
                                str3 = c1216400heN2.LJ;
                            } else {
                                str2 = null;
                                str3 = null;
                            }
                            if (!TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str3)) {
                                JSONObject jSONObject2 = new JSONObject();
                                try {
                                    jSONObject2.put("search_id", str2);
                                    jSONObject2.put("search_result_id", str3);
                                    C1216400heN c1216400heN3 = musicServiceControllerTl1.LIZLLL;
                                    if (c1216400heN3 == null || (str4 = c1216400heN3.LJII) == null) {
                                        str4 = str;
                                    }
                                    try {
                                        jSONObject2.put("search_keyword", str4);
                                        C1216400heN c1216400heN4 = musicServiceControllerTl1.LIZLLL;
                                        if (c1216400heN4 == null || (str5 = c1216400heN4.LIZIZ) == null) {
                                            str5 = str;
                                        }
                                        try {
                                            jSONObject2.put("enter_from", str5);
                                            c2194521Anv.LJIJJLI.put("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                                        } catch (Throwable th) {
                                            th = th;
                                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mu.mus12", "innpl", "java/lang/Throwable", ProfileManager.VERSION);
                                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mu.mus12", "innpl", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            }
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    }
                    InterfaceC2194801AoN interfaceC2194801AoNLJFF = musicServiceControllerTl1.LJFF();
                    if (interfaceC2194801AoNLJFF != null) {
                        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISongListProvider.class, false);
                        if (serviceFromMap != null) {
                            songListProvider = (ISongListProvider) serviceFromMap;
                        } else {
                            songListProvider = new SongListProvider();
                        }
                        DspPlaylist dspPlaylistCreateLunaSongListPlaylist = songListProvider.createLunaSongListPlaylist(playlistId);
                        dspPlaylistCreateLunaSongListPlaylist.setMQueueType("search");
                        Iterator it4 = arrayList2.iterator();
                        while (it4.hasNext()) {
                            ((MDLunaDataSource) it4.next()).getLunaOriginData().setSceneName("search_track_reco");
                        }
                        dspPlaylistCreateLunaSongListPlaylist.filter2AddPlayListSong(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2), false);
                        dspPlaylistCreateLunaSongListPlaylist.LIZ(iIntValue);
                        dspPlaylistCreateLunaSongListPlaylist.setHasMore(true);
                        interfaceC2194801AoNLJFF.LJJJJZI(dspPlaylistCreateLunaSongListPlaylist);
                        PlayMode playMode = PlayMode.LIST_LOOP;
                        musicServiceControllerTl1.LJIILIIL = playMode;
                        interfaceC2194801AoNLJFF.LJJIZ(playMode);
                    }
                    InterfaceC2194661Ao9 interfaceC2194661Ao9LJ2 = musicServiceControllerTl1.LJ();
                    if (interfaceC2194661Ao9LJ2 != null) {
                        interfaceC2194661Ao9LJ2.play(null);
                    }
                    InterfaceC2195411ApM interfaceC2195411ApMLIZLLL = musicServiceControllerTl1.LIZLLL();
                    if (interfaceC2195411ApMLIZLLL != null) {
                        interfaceC2195411ApMLIZLLL.LJJIII(musicServiceControllerTl1.LJIIJJI);
                    }
                } else {
                    EnsureManager.ensureNotReachHere("get ILunaExtService failed");
                }
                z2 = true;
                if (musicServiceControllerTl1.LIZIZ.LIZ) {
                    musicPlayHelperLIZLLL2.k = true;
                }
                fragmentActivity.getLifecycle().addObserver(musicPlayHelperLIZLLL2.w);
                EventBusWrapper.post(new C2197471Asg());
                EventBusWrapper.post(new C897090Z1c(true, fragmentActivity.hashCode()));
            } else {
                z2 = true;
            }
            if (z && (musicPlayHelperLIZLLL = LIZLLL()) != null) {
                musicPlayHelperLIZLLL.nl1(fragmentActivity, namespace, mobParam, z2);
            }
        } else {
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "context is null", null, 4, null);
        }
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C18IE.class)), null, 2, null);
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        Integer numValueOf;
        Track trackIl1;
        C18O7 params = (C18O7) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            Number musicType = params.getMusicType();
            if (musicType != null && (numValueOf = Integer.valueOf(musicType.intValue())) != null) {
                if (numValueOf.intValue() == 0) {
                    LJFF(params, callback);
                    return;
                }
                if (numValueOf != null) {
                    if (numValueOf.intValue() == 1) {
                        if (TextUtils.isEmpty(params.getPlaylistId())) {
                            LJI(params, callback);
                            return;
                        } else {
                            LJII(params, callback);
                            return;
                        }
                    }
                    if (numValueOf.intValue() == 2) {
                        String openWithMusicId = params.getOpenWithMusicId();
                        if (openWithMusicId == null) {
                            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "open_with_music_id is null", null, 4, null);
                            return;
                        }
                        MusicPlayHelper musicPlayHelperLIZLLL = LIZLLL();
                        if (musicPlayHelperLIZLLL != null && (trackIl1 = musicPlayHelperLIZLLL.il1(openWithMusicId)) != null) {
                            LJIIIIZZ(trackIl1, true, params, callback);
                            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C18IE.class)), null, 2, null);
                            return;
                        } else {
                            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "track not found", null, 4, null);
                            return;
                        }
                    }
                }
            }
            LJFF(params, callback);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.sea.j.xb.id.xop1", "h", "java/lang/Throwable", ProfileManager.VERSION);
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
        }
    }

    public final void LJIIIIZZ(Track track, boolean z, C18O7 c18o7, CompletionBlock<C18IE> completionBlock) {
        FragmentActivity fragmentActivity;
        Object objLIZ;
        boolean zBooleanValue;
        JSONObject jSONObject;
        Long lValueOf;
        PlaybackState playbackStateEl1;
        Long lValueOf2;
        boolean z2;
        MusicPlayHelper musicPlayHelperLIZLLL;
        InterfaceC2192231AkE interfaceC2192231AkE;
        C897110Z1e c897110Z1e;
        MusicPlayHelper musicPlayHelperLIZLLL2;
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJ;
        MusicPlayHelper musicPlayHelperLIZLLL3;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Object objLIZ2;
        Boolean bool;
        Context contextLIZJ = LIZJ();
        if ((contextLIZJ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) contextLIZJ) != null) {
            String namespace = LJ();
            Map<String, Object> music_extra = c18o7.getMusic_extra();
            if (music_extra != null) {
                objLIZ = C600602Ft.LIZ(music_extra, "playBackground");
            } else {
                objLIZ = null;
            }
            if ((objLIZ instanceof Boolean) && (bool = (Boolean) objLIZ) != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = true;
            }
            if (music_extra == null || (objLIZ2 = C600602Ft.LIZ(music_extra, "search_track")) == null || (jSONObject = FormatExtensionKtKt.toJSONObject(objLIZ2)) == null) {
                jSONObject = new JSONObject();
            }
            String strOptString = jSONObject.optString("enter_from");
            String str = "";
            if (strOptString == null) {
                strOptString = "";
            }
            String strOptString2 = jSONObject.optString("search_id");
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            String strOptString3 = jSONObject.optString("search_result_id");
            if (strOptString3 == null) {
                strOptString3 = "";
            }
            String strOptString4 = jSONObject.optString("search_keyword");
            if (strOptString4 == null) {
                strOptString4 = "";
            }
            MobParam mobParam = new MobParam();
            mobParam.buildEnterFrom(strOptString);
            mobParam.buildPreviousPage(strOptString);
            HashMap<String, String> map = new HashMap<>();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("search_params");
            if (jSONObjectOptJSONObject != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) != null) {
                str = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            }
            map.put("search_params", str);
            mobParam.buildExtra(map);
            MusicPlayHelper musicPlayHelperLIZLLL4 = LIZLLL();
            if (musicPlayHelperLIZLLL4 != null) {
                lValueOf = Long.valueOf(musicPlayHelperLIZLLL4.dl1());
            } else {
                lValueOf = null;
            }
            if (!Intrinsics.areEqual(String.valueOf(lValueOf), track.getId()) && (musicPlayHelperLIZLLL3 = LIZLLL()) != null) {
                musicPlayHelperLIZLLL3.ul1(false, false);
            }
            C1216400heN c1216400heN = new C1216400heN(0, mobParam.getEnterFrom(), true, strOptString2, strOptString3, mobParam.getEnterMethod(), strOptString, strOptString4, jSONObject, 512);
            MusicPlayHelper musicPlayHelperLIZLLL5 = LIZLLL();
            if (musicPlayHelperLIZLLL5 != null) {
                playbackStateEl1 = musicPlayHelperLIZLLL5.el1();
            } else {
                playbackStateEl1 = null;
            }
            MusicPlayHelper musicPlayHelperLIZLLL6 = LIZLLL();
            if (musicPlayHelperLIZLLL6 != null) {
                lValueOf2 = Long.valueOf(musicPlayHelperLIZLLL6.dl1());
            } else {
                lValueOf2 = null;
            }
            if (Intrinsics.areEqual(String.valueOf(lValueOf2), track.getId()) && (playbackStateEl1 == PlaybackState.PLAYBACK_STATE_PLAYING || playbackStateEl1 == PlaybackState.PLAYBACK_STATE_PAUSED || playbackStateEl1 == PlaybackState.PLAYBACK_STATE_START || playbackStateEl1 == PlaybackState.PLAYBACK_STATE_ERROR)) {
                MusicPlayHelper musicPlayHelperLIZLLL7 = LIZLLL();
                if (musicPlayHelperLIZLLL7 != null) {
                    musicPlayHelperLIZLLL7.vl1(c1216400heN);
                }
                if (playbackStateEl1 == PlaybackState.PLAYBACK_STATE_PAUSED && (musicPlayHelperLIZLLL2 = LIZLLL()) != null && (interfaceC2194661Ao9LJ = musicPlayHelperLIZLLL2.g.LJ()) != null) {
                    interfaceC2194661Ao9LJ.resume(null);
                }
                MusicPlayHelper musicPlayHelperLIZLLL8 = LIZLLL();
                if (musicPlayHelperLIZLLL8 != null) {
                    musicPlayHelperLIZLLL8.nl1(fragmentActivity, namespace, mobParam, !z);
                    return;
                }
                return;
            }
            if (!z || ((c897110Z1e = (C897110Z1e) this.f.getValue()) != null && !c897110Z1e.isShow())) {
                z2 = true;
            } else {
                z2 = false;
            }
            MusicPlayHelper musicPlayHelperLIZLLL9 = LIZLLL();
            if (musicPlayHelperLIZLLL9 != null) {
                Intrinsics.checkNotNullParameter(namespace, "namespace");
                musicPlayHelperLIZLLL9.d = null;
                musicPlayHelperLIZLLL9.l = zBooleanValue;
                MusicServiceController musicServiceControllerTl1 = musicPlayHelperLIZLLL9.tl1(namespace, true);
                musicServiceControllerTl1.LIZIZ(c1216400heN);
                musicServiceControllerTl1.LIZ(musicPlayHelperLIZLLL9.x);
                musicServiceControllerTl1.LJIIJ = z;
                track.getId();
                musicPlayHelperLIZLLL9.b.setValue(new Pair<>(1, Long.valueOf(Long.parseLong(track.getId()))));
                musicPlayHelperLIZLLL9.fl1().LIZ = c1216400heN;
                C1216110hdu c1216110hduFl1 = musicPlayHelperLIZLLL9.fl1();
                if (musicServiceControllerTl1.LIZIZ.LIZ && (interfaceC2192231AkE = musicServiceControllerTl1.LJIILJJIL) != null) {
                    interfaceC2192231AkE.LJJIJIIJI(c1216110hduFl1);
                }
                InterfaceC2194661Ao9 interfaceC2194661Ao9LJ2 = musicServiceControllerTl1.LJ();
                if (interfaceC2194661Ao9LJ2 != null) {
                    interfaceC2194661Ao9LJ2.stop(null);
                }
                InterfaceC2192231AkE interfaceC2192231AkE2 = musicServiceControllerTl1.LJIILJJIL;
                if (interfaceC2192231AkE2 != null) {
                    ServiceCenter.LIZ.LIZIZ(musicServiceControllerTl1.LIZ, InterfaceC2192231AkE.class, interfaceC2192231AkE2);
                }
                InterfaceC2194211AnQ interfaceC2194211AnQ = musicServiceControllerTl1.LJIILL;
                if (interfaceC2194211AnQ != null) {
                    ServiceCenter.LIZ.LIZIZ(musicServiceControllerTl1.LIZ, InterfaceC2194211AnQ.class, interfaceC2194211AnQ);
                }
                musicServiceControllerTl1.LJI(CollectionsKt__CollectionsJVMKt.listOf(track));
                if (musicServiceControllerTl1.LIZIZ.LIZ) {
                    musicPlayHelperLIZLLL9.k = true;
                }
                fragmentActivity.getLifecycle().addObserver(musicPlayHelperLIZLLL9.w);
                EventBusWrapper.post(new C2197471Asg());
                if (z) {
                    EventBusWrapper.post(new C897090Z1c(true, fragmentActivity.hashCode()));
                }
            }
            if (!z2 || (musicPlayHelperLIZLLL = LIZLLL()) == null) {
                return;
            }
            musicPlayHelperLIZLLL.nl1(fragmentActivity, namespace, mobParam, !z);
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "context is null", null, 4, null);
    }
}
