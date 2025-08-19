package com.ss.android.ugc.aweme.dsp.entrance;

import X.C14KG;
import X.C14R6;
import X.C1561810qdU;
import X.C19548211Th;
import X.C19548311Ti;
import X.C2189241AfP;
import X.C2189431Afi;
import X.C2189451Afk;
import X.C2191521Aj5;
import X.C2191621AjF;
import X.C2191631AjG;
import X.C2191661AjJ;
import X.C2191671AjK;
import X.C2191691AjM;
import X.C2191701AjN;
import X.C2197541Asn;
import X.C2197571Asq;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.hunter.service.IHunterPreActiveService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.dsp.IDspHelper;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.MusicDspActivity;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.anchor.FeedCreateMusicPlaylistActivity;
import com.ss.android.ugc.aweme.dsp.anchor.FeedMusicPlaylistDetailFragment;
import com.ss.android.ugc.aweme.dsp.download.ClearDownloadCacheInitTask;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.luna.AddSongToListenLaterUtils;
import com.ss.android.ugc.aweme.dsp.luna.DiversionDialogTechData;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.external.FeedAnchorPlaylistVideoCreatePageReportData;
import com.ss.android.ugc.aweme.miniluna.idl.media.MediaResourceType;
import com.ss.android.ugc.aweme.miniluna.repo.LunaRepositoryKt;
import com.ss.android.ugc.aweme.miniluna.util.VipQuitUtil;
import com.ss.android.ugc.aweme.miniluna.util.VipRefresher;
import com.ss.android.ugc.aweme.miniluna.vip.UpsellInfoReresher;
import com.ss.android.ugc.aweme.miniluna.wsservice.MiniLunaWsService;
import com.ss.android.ugc.aweme.minilunaplayer.views.infos.share.LunaShareDailyViewModel;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DspHelper implements IDspHelper {
    public static DspHelper LJIIJJI() {
        return new DspHelper();
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspHelper
    public final void LJIIIZ() {
        LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspHelper
    public final ClearDownloadCacheInitTask LJFF() {
        return new ClearDownloadCacheInitTask();
    }

    public static IDspHelper LJIIJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDspHelper.class, false);
        if (serviceFromMap != null) {
            return (IDspHelper) serviceFromMap;
        }
        return new DspHelper();
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspHelper
    public final boolean LJIIIIZZ(List<C19548211Th> list) {
        return C19548311Ti.LIZ(list);
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspHelper
    public final void LIZ(boolean z) {
        MiniLunaWsService.a.getClass();
        C2191691AjM.LIZ();
        Lazy<VipRefresher> lazy = VipRefresher.f;
        C2191661AjJ.LIZ().LJIIIZ();
        VipQuitUtil value = VipQuitUtil.d.getValue();
        value.LIZ(false);
        C2191661AjJ.LIZ().LIZJ(value);
        Lazy<UpsellInfoReresher> lazy2 = UpsellInfoReresher.c;
        C2191671AjK.LIZ().LIZIZ(1);
        IHunterPreActiveService.LIZ.getClass();
        C1561810qdU.LIZIZ.LIZ("music_entrance_show", "mini_entry", new ArrayList());
        if (z) {
            LunaRepositoryKt.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspHelper
    public final LunaShareDailyViewModel LJI(FragmentActivity context, String musicId, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        LunaShareDailyViewModel lunaShareDailyViewModel = (LunaShareDailyViewModel) ViewModelProviders.of(context).get(LunaShareDailyViewModel.class);
        lunaShareDailyViewModel.Yk1(musicId, new WeakReference<>(context), bundle);
        return lunaShareDailyViewModel;
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspHelper
    public final boolean LIZJ(Context context, C2197541Asn config, GuideUseLunaDialogScene scene, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(scene, "scene");
        C2197571Asq.LIZ.getClass();
        return C2197571Asq.LIZ(context, config, scene, function0);
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspHelper
    public final void LJ(FragmentActivity activity, List trackIdList, C14KG params, Function2 callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(trackIdList, "trackIdList");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AddSongToListenLaterUtils.LIZ.getClass();
        AddSongToListenLaterUtils.LIZ(activity, trackIdList, params, callback);
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspHelper
    public final void LJII(Context context, String str, String str2, int i, C2191701AjN c2191701AjN) {
        FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData;
        if (context != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(AccountProxyService.userService().getCurUserId());
            sb.append(str);
            sb.append(str2);
            String cacheKey = StringBuilderCache.release(sb);
            if (c2191701AjN != null) {
                feedAnchorPlaylistVideoCreatePageReportData = new FeedAnchorPlaylistVideoCreatePageReportData();
                feedAnchorPlaylistVideoCreatePageReportData.a = c2191701AjN.LIZ;
                feedAnchorPlaylistVideoCreatePageReportData.b = c2191701AjN.LIZIZ;
                feedAnchorPlaylistVideoCreatePageReportData.c = c2191701AjN.LIZJ;
                feedAnchorPlaylistVideoCreatePageReportData.d = c2191701AjN.LJIIIIZZ;
                feedAnchorPlaylistVideoCreatePageReportData.e = c2191701AjN.LJIIIZ;
                feedAnchorPlaylistVideoCreatePageReportData.f = c2191701AjN.LJIIJ;
                String str3 = c2191701AjN.LJIIJJI;
                if (str3 == null) {
                    str3 = "0";
                }
                feedAnchorPlaylistVideoCreatePageReportData.g = str3;
            } else {
                feedAnchorPlaylistVideoCreatePageReportData = null;
            }
            Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
            Intent intent = new Intent(context, (Class<?>) FeedCreateMusicPlaylistActivity.class);
            intent.putExtra("intent_key_is_root", true);
            intent.putExtra("EXTRA_KEY_CREATE_PLAYLIST_CACHE", cacheKey);
            intent.putExtra("EXTRA_KEY_PUBLISH_SHOOT_GUIDE", i);
            if (feedAnchorPlaylistVideoCreatePageReportData != null) {
                intent.putExtra("EXTRA_KEY_PLAYLIST_VIDEO_CREATE_INFO", feedAnchorPlaylistVideoCreatePageReportData);
            }
            boolean z = context instanceof Activity;
            if (!z) {
                intent.addFlags(268435456);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            if (z) {
                ((Activity) context).overridePendingTransition(R.anim.__res_0x7f010022, R.anim.__res_0x7f010024);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0094 A[PHI: r4
      0x0094: PHI (r4v15 java.lang.String) = (r4v13 java.lang.String), (r4v16 java.lang.String) binds: [B:27:0x0092, B:25:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.dsp.IDspHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void openDspPlayPage(android.content.Context r20, java.lang.String r21, X.InterfaceC2195991AqI r22, X.InterfaceC2188361Adz r23, com.ss.android.ugc.aweme.external.DspParam r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.entrance.DspHelper.openDspPlayPage(android.content.Context, java.lang.String, X.1AqI, X.1Adz, com.ss.android.ugc.aweme.external.DspParam, boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspHelper
    public final void LIZLLL(Context context, String str, String str2, String str3, TabInfo tabInfo, ArrayList<MDMediaStruct> arrayList, DspParam dspParam, boolean z, String str4, MediaResourceType mediaType, List<String> list) {
        boolean z2;
        Bundle sceneRelatedExtra;
        String string;
        Intent intentLIZ;
        Context context2 = context;
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        if (str2 != null && !TextUtils.equals(str2, AccountProxyService.userService().getCurSecUserId())) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z) {
            LIZ(z2);
            if (z2) {
                DspPageShowHelper.LIZ.getClass();
                if (list == null) {
                    context2 = context2;
                    intentLIZ = DspPageShowHelper.LIZIZ(context2, arrayList, dspParam, str4, mediaType, tabInfo);
                } else {
                    intentLIZ = DspPageShowHelper.LIZ(context2, dspParam, tabInfo, list);
                }
                EntranceUtils.LIZ.getClass();
                EntranceUtils.LJI(context2, intentLIZ);
                return;
            }
            DspPageShowHelper.LIZ.getClass();
            DspPageShowHelper.LJ(context2, str, str2, str3, arrayList, dspParam, true);
            return;
        }
        if (z2) {
            DspPageShowHelper.LIZ.getClass();
            MDPageKey mDPageKeyLIZ = C14R6.LIZ(context2.hashCode(), "my_music");
            C2189451Afk c2189451AfkLIZJ = C2191621AjF.LIZJ(mDPageKeyLIZ);
            if (c2189451AfkLIZJ != null) {
                c2189451AfkLIZJ.LIZ = arrayList;
            }
            Intent intent = new Intent(context2, (Class<?>) MusicDspActivity.class);
            intent.putExtra("KEY_USER_ID", AccountProxyService.userService().getCurUserId());
            intent.putExtra("KEY_SEC_USER_ID", AccountProxyService.userService().getCurSecUserId());
            intent.putExtra("KEY_COLLECT_PLAY_LIST_TYPE", C2189241AfP.LIZLLL.LIZ);
            intent.putExtra("KEY_PAGE_KEY_INFO", mDPageKeyLIZ);
            Bundle bundle = new Bundle();
            C2189431Afi.LJII(bundle, "EXTRA_KEY_DSP_PARAM", dspParam);
            intent.putExtras(bundle);
            intent.putExtra("KEY_TAB_NAME", TabInfo.DSP_MY_COLLECTION.getHybridPageType());
            intent.putExtra("KEY_FEED_AUTO_PLAY", false);
            intent.putExtra("KEY_AUTO_PLAY", true);
            C2191521Aj5.LIZIZ = SystemClock.uptimeMillis();
            if (dspParam != null && (sceneRelatedExtra = dspParam.getSceneRelatedExtra()) != null && (string = sceneRelatedExtra.getString("KEY_ENTER_SCENE")) != null && Intrinsics.areEqual(string, "video_anchor_music_playlist_detail_fragment")) {
                intent.putExtra("KEY_FEED_AUTO_PLAY", false);
                intent.putExtra("KEY_AUTO_PLAY", false);
                Intrinsics.checkNotNull(intent.putExtra("KEY_ENTER_SCENE_EXTRA_INFO", dspParam.getSceneRelatedExtra()));
            }
            EntranceUtils.LIZ.getClass();
            EntranceUtils.LIZ(mDPageKeyLIZ, str2);
            EntranceUtils.LJI(context2, intent);
            return;
        }
        DspPageShowHelper.LIZ.getClass();
        DspPageShowHelper.LJ(context2, str, str2, str3, arrayList, null, false);
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspHelper
    public final void LIZIZ(Context context, String playlistId, String page, String enterFrom, String previousPage, String queueName, String musicId, String groupId, String authorId, String isFromShootGuide, DiversionDialogTechData techData, Boolean bool, int i, String showSource) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(queueName, "queueName");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(isFromShootGuide, "isFromShootGuide");
        Intrinsics.checkNotNullParameter(techData, "techData");
        Intrinsics.checkNotNullParameter(showSource, "showSource");
        FeedMusicPlaylistDetailFragment.Companion.getClass();
        FeedMusicPlaylistDetailFragment feedMusicPlaylistDetailFragmentLIZ = C2191631AjG.LIZ(playlistId, page, enterFrom, previousPage, queueName, "playlist_anchor", musicId, groupId, authorId, isFromShootGuide, techData, bool, i, showSource);
        if (context instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            if (!fragmentActivity.getSupportFragmentManager().isDestroyed()) {
                feedMusicPlaylistDetailFragmentLIZ.show(fragmentActivity.getSupportFragmentManager(), (String) null);
            }
        }
    }
}
