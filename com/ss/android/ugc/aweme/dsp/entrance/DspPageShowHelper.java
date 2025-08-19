package com.ss.android.ugc.aweme.dsp.entrance;

import X.C0TFK;
import X.C1103804Dh;
import X.C14R6;
import X.C2187561Ach;
import X.C2189241AfP;
import X.C2189431Afi;
import X.C2189451Afk;
import X.C2190121Agp;
import X.C2191441Aix;
import X.C2191521Aj5;
import X.C2191621AjF;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.collect.OtherCollectActivity;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName;
import com.ss.android.ugc.aweme.external.AggregatedParams;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.external.RequestParam;
import com.ss.android.ugc.aweme.external.RequestType;
import com.ss.android.ugc.aweme.miniluna.idl.media.MediaResourceType;
import com.ss.android.ugc.aweme.miniluna.idl.media.UgInfo;
import com.ss.android.ugc.aweme.player.player.PageContext;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DspPageShowHelper {
    public static final DspPageShowHelper LIZ = new DspPageShowHelper();

    public static UgInfo LIZJ(long j, String str) {
        Long lValueOf = Long.valueOf(j);
        MiniLunaSceneName.Companion.getClass();
        String sceneName = MiniLunaSceneName.AWEME_MANUAL.getSceneName();
        HashMap map = new HashMap();
        map.put("ug_guide_uid", AccountService.LIZLLL().userService().getCurUserId());
        map.put("ug_last_guide_uid", AccountService.LIZLLL().userService().getLastUid());
        return new UgInfo(str, null, lValueOf, sceneName, null, map);
    }

    public static Intent LIZ(Context context, DspParam dspParam, TabInfo tabInfo, List list) {
        Object obj;
        DspParam dspParam2 = dspParam;
        Intrinsics.checkNotNullParameter(context, "context");
        if (dspParam2 == null) {
            dspParam2 = new DspParam();
        }
        Intent intentLIZIZ = LIZIZ(context, null, dspParam2, null, MediaResourceType.TRACK, tabInfo);
        Bundle extras = intentLIZIZ.getExtras();
        MDPageKey mDPageKey = null;
        if (extras != null) {
            obj = extras.get("KEY_PAGE_KEY_INFO");
        } else {
            obj = null;
        }
        if (obj instanceof MDPageKey) {
            mDPageKey = (MDPageKey) obj;
        }
        if (list != null && (!list.isEmpty())) {
            RequestParam requestParam = dspParam2.getRequestParam();
            if (requestParam == null) {
                requestParam = new RequestParam();
                requestParam.buildLunaTrackIdList(list);
                requestParam.buildRequestType(RequestType.LunaTrackIdList);
                requestParam.setAggregatedParams(dspParam2.getAggregatedParams());
            }
            dspParam2.setLunaDetailRequestParam(requestParam);
            EntranceUtils entranceUtils = EntranceUtils.LIZ;
            AggregatedParams aggregatedParams = dspParam2.getAggregatedParams();
            entranceUtils.getClass();
            EntranceUtils.LIZJ(mDPageKey, list, aggregatedParams);
            String str = (String) CollectionsKt___CollectionsKt.firstOrNull(list);
            if (str != null) {
                C2191441Aix c2191441Aix = C2191441Aix.LIZ;
                DspPageShowHelper dspPageShowHelper = LIZ;
                long jLIZ = C0TFK.LIZ();
                dspPageShowHelper.getClass();
                UgInfo ugInfoLIZJ = LIZJ(jLIZ, str);
                c2191441Aix.getClass();
                C2191441Aix.LIZIZ(ugInfoLIZJ);
            }
        }
        return intentLIZIZ;
    }

    public static void LIZLLL(Context context, String playlistId, int i, DspParam dspParam, boolean z) {
        String curSecUserId;
        TabInfo tabInfo;
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        if (context != null) {
            MDPageKey mDPageKeyLIZ = C14R6.LIZ(context.hashCode(), "playlist_detail");
            PageContext pageContext = new PageContext(mDPageKeyLIZ, "playlist_detail");
            pageContext.c = dspParam.getMobParam();
            C2187561Ach.LIZ(context, playlistId, i, pageContext, null, null, 0, z, AFLambdaS405S0000000_46.get$arr$(120), 752);
            C2189451Afk c2189451AfkLIZJ = C2191621AjF.LIZJ(mDPageKeyLIZ);
            RequestParam requestParam = dspParam.getRequestParam();
            if (requestParam == null || (curSecUserId = requestParam.getSecUserId()) == null) {
                curSecUserId = AccountProxyService.userService().getCurSecUserId();
            }
            c2189451AfkLIZJ.LJ = curSecUserId;
            if (Intrinsics.areEqual(curSecUserId, AccountProxyService.userService().getCurSecUserId())) {
                tabInfo = TabInfo.DSP_MY_COLLECTION;
            } else {
                tabInfo = TabInfo.DSP_OTHER_COLLECTION;
            }
            c2189451AfkLIZJ.LJFF = tabInfo;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:
    
        if (r18 == null) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0085  */
    /* JADX WARN: Type inference failed for: r0v36, types: [T, io.reactivex.subjects.BehaviorSubject<com.ss.android.ugc.aweme.miniluna.idl.playlist.AutoPlaylistDetailResponse>] */
    /* JADX WARN: Type inference failed for: r1v8, types: [T, io.reactivex.subjects.BehaviorSubject, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.Intent LIZIZ(android.content.Context r16, java.util.ArrayList r17, com.ss.android.ugc.aweme.external.DspParam r18, java.lang.String r19, com.ss.android.ugc.aweme.miniluna.idl.media.MediaResourceType r20, com.ss.android.ugc.aweme.dsp.TabInfo r21) {
        /*
            Method dump skipped, instructions count: 631
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.entrance.DspPageShowHelper.LIZIZ(android.content.Context, java.util.ArrayList, com.ss.android.ugc.aweme.external.DspParam, java.lang.String, com.ss.android.ugc.aweme.miniluna.idl.media.MediaResourceType, com.ss.android.ugc.aweme.dsp.TabInfo):android.content.Intent");
    }

    public static void LJ(Context context, String str, String str2, String str3, ArrayList arrayList, DspParam dspParam, boolean z) {
        String str4;
        MDPageKey mDPageKeyLIZ = C14R6.LIZ(context.hashCode(), "my_music");
        C2191621AjF.LIZJ(mDPageKeyLIZ).LIZ = arrayList;
        if (!z) {
            EntranceUtils.LIZ.getClass();
            EntranceUtils.LIZ(mDPageKeyLIZ, str2);
        }
        Intent intent = new Intent(context, (Class<?>) OtherCollectActivity.class);
        if (C2190121Agp.LIZ()) {
            String string = context.getResources().getString(R.string.__res_0x7f11570c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String stringValue = SettingsManager.getInstance().getStringValue("music_app_display_name", "汽水");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            str4 = String.format(string, Arrays.copyOf(new Object[]{C1103804Dh.LIZ(context, str3, Float.valueOf(UIUtils.sp2px(context, 17.0f)), (int) UIUtils.dip2Px(context, 200.0f)), stringValue}, 2));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        } else {
            String string2 = context.getResources().getString(R.string.__res_0x7f11570d);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            str4 = String.format(string2, Arrays.copyOf(new Object[]{C1103804Dh.LIZ(context, str3, Float.valueOf(UIUtils.sp2px(context, 17.0f)), (int) UIUtils.dip2Px(context, 200.0f))}, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        }
        intent.putExtra("KEY_USER_ID", str);
        intent.putExtra("KEY_SEC_USER_ID", str2);
        intent.putExtra("KEY_PAGE_KEY_INFO", mDPageKeyLIZ);
        intent.putExtra("KEY_SINGLE_PLAYER_PAGE_TITLE", str4);
        intent.putExtra("KEY_COLLECT_PLAY_LIST_TYPE", C2189241AfP.LJFF.LIZ);
        intent.putExtra("KEY_AUTO_PLAY", true);
        intent.putExtra("KEY_AUTO_PLAY", true);
        if (dspParam != null) {
            Bundle bundle = new Bundle();
            C2189431Afi.LJII(bundle, "EXTRA_KEY_DSP_PARAM", dspParam);
            intent.putExtras(bundle);
        }
        intent.putExtra("mini_luna", z ? 1 : 0);
        C2191521Aj5.LIZIZ = SystemClock.uptimeMillis();
        EntranceUtils.LIZ.getClass();
        EntranceUtils.LJI(context, intent);
    }
}
