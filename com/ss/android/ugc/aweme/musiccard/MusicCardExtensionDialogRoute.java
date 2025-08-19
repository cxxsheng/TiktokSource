package com.ss.android.ugc.aweme.musiccard;

import X.C1AAA;
import X.C2196151AqY;
import X.C2196251Aqi;
import X.C2196271Aqk;
import X.C2196281Aql;
import X.C2196291Aqm;
import X.C2196391Aqw;
import X.C2196451Ar2;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.luna.MusicCardExtensionDialogContext;
import com.ss.android.ugc.aweme.musiccard.album.MusicCardAlbumFragment;
import com.ss.android.ugc.aweme.musiccard.dailyplaylist.MusicCardDailyPlaylistFragment;
import com.ss.android.ugc.aweme.musiccard.dailyplaylist.MusicCardDailyPlaylistInfo;
import com.ss.android.ugc.aweme.musiccard.listenlater.MusicCardListenLaterFragment;
import com.ss.android.ugc.aweme.musiccard.listenlater.MusicCardLunaFavouriteFragment;
import com.ss.android.ugc.aweme.musiccard.musicdetail.MusicDetailAppendPlaylistFragment;
import com.ss.android.ugc.aweme.musiccard.socialrelation.MusicSocialRelationFragment;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MusicCardExtensionDialogRoute implements IRouteAction {
    public static final C1AAA Companion = new Object() { // from class: X.1AAA
    };

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RouteResult {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RouteResult[] $VALUES;
        public static final RouteResult FAIL_ACTIVITY_INVALID;
        public static final RouteResult FAIL_ALBUM_ID_NULL;
        public static final RouteResult FAIL_DIALOG_TYPE_INVALID;
        public static final RouteResult FAIL_OPEN_DIALOG_EXCEPTION;
        public static final RouteResult FAIL_ROUTE_EXTRA_NULL;
        public static final RouteResult SUCCESS;
        public final int result;

        public static EnumEntries<RouteResult> getEntries() {
            return $ENTRIES;
        }

        public final int getResult() {
            return this.result;
        }

        public static RouteResult[] values() {
            return (RouteResult[]) $VALUES.clone();
        }

        static {
            RouteResult routeResult = new RouteResult("SUCCESS", 0, 0);
            SUCCESS = routeResult;
            RouteResult routeResult2 = new RouteResult("FAIL_ROUTE_EXTRA_NULL", 1, 1);
            FAIL_ROUTE_EXTRA_NULL = routeResult2;
            RouteResult routeResult3 = new RouteResult("FAIL_ACTIVITY_INVALID", 2, 2);
            FAIL_ACTIVITY_INVALID = routeResult3;
            RouteResult routeResult4 = new RouteResult("FAIL_DIALOG_TYPE_INVALID", 3, 3);
            FAIL_DIALOG_TYPE_INVALID = routeResult4;
            RouteResult routeResult5 = new RouteResult("FAIL_ALBUM_ID_NULL", 4, 4);
            FAIL_ALBUM_ID_NULL = routeResult5;
            RouteResult routeResult6 = new RouteResult("FAIL_OPEN_DIALOG_EXCEPTION", 5, 5);
            FAIL_OPEN_DIALOG_EXCEPTION = routeResult6;
            RouteResult[] routeResultArr = {routeResult, routeResult2, routeResult3, routeResult4, routeResult5, routeResult6};
            $VALUES = routeResultArr;
            $ENTRIES = EnumEntriesKt.enumEntries(routeResultArr);
        }

        public static RouteResult valueOf(String str) {
            return (RouteResult) Enum.valueOf(RouteResult.class, str);
        }

        public RouteResult(String str, int i, int i2) {
            this.result = i2;
        }
    }

    private final String getColorString(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    private final int getIntValue(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mus4.mus56", "gint3va", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return -1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x005b, code lost:
    
        if (r2 == r1.getType()) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.ss.android.ugc.aweme.musiccard.MusicCardExtensionDialogRoute.RouteResult handleOpenAction(android.os.Bundle r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L5
            com.ss.android.ugc.aweme.musiccard.MusicCardExtensionDialogRoute$RouteResult r0 = com.ss.android.ugc.aweme.musiccard.MusicCardExtensionDialogRoute.RouteResult.FAIL_ROUTE_EXTRA_NULL
            return r0
        L5:
            android.app.Activity r3 = com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity()
            r1 = 0
            if (r3 == 0) goto L5e
            boolean r0 = r3.isFinishing()
            r0 = r0 ^ 1
            if (r0 == 0) goto L5e
        L14:
            boolean r0 = r3 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L7c
            androidx.fragment.app.FragmentActivity r3 = (androidx.fragment.app.FragmentActivity) r3
            if (r3 == 0) goto L7c
            java.lang.String r0 = "type"
            java.lang.String r0 = r6.getString(r0)
            if (r0 == 0) goto L79
            int r2 = r5.getIntValue(r0)
            X.1Aro r0 = com.ss.android.ugc.aweme.musiccard.MusicCardExtensionDialogType.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.musiccard.MusicCardExtensionDialogType r1 = com.ss.android.ugc.aweme.musiccard.MusicCardExtensionDialogType.DAILY_PLAYLIST
            int r0 = r1.getType()
            if (r2 == r0) goto L60
            com.ss.android.ugc.aweme.musiccard.MusicCardExtensionDialogType r1 = com.ss.android.ugc.aweme.musiccard.MusicCardExtensionDialogType.ALBUM
            int r0 = r1.getType()
            if (r2 == r0) goto L60
            com.ss.android.ugc.aweme.musiccard.MusicCardExtensionDialogType r1 = com.ss.android.ugc.aweme.musiccard.MusicCardExtensionDialogType.LUNA_FAVOURITE
            int r0 = r1.getType()
            if (r2 == r0) goto L60
            com.ss.android.ugc.aweme.musiccard.MusicCardExtensionDialogType r1 = com.ss.android.ugc.aweme.musiccard.MusicCardExtensionDialogType.LISTEN_LATER
            int r0 = r1.getType()
            if (r2 == r0) goto L60
            com.ss.android.ugc.aweme.musiccard.MusicCardExtensionDialogType r1 = com.ss.android.ugc.aweme.musiccard.MusicCardExtensionDialogType.MUSIC_DETAIL_PLAYLIST
            int r0 = r1.getType()
            if (r2 == r0) goto L60
            com.ss.android.ugc.aweme.musiccard.MusicCardExtensionDialogType r1 = com.ss.android.ugc.aweme.musiccard.MusicCardExtensionDialogType.SOCIAL_RELATION
            int r0 = r1.getType()
            if (r2 != r0) goto L79
            goto L60
        L5e:
            r3 = r1
            goto L14
        L60:
            com.ss.android.ugc.aweme.musiccard.MusicCardExtensionDialogRoute$RouteResult r0 = r5.openDialog(r1, r3, r6)     // Catch: java.lang.Exception -> L65
            return r0
        L65:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.mus4.mus56"
            java.lang.String r0 = "hopact"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r0 = "MusicCardExtensionDialogRoute.handleOpenAction fail"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.catchException(r0, r4)
            com.ss.android.ugc.aweme.musiccard.MusicCardExtensionDialogRoute$RouteResult r0 = com.ss.android.ugc.aweme.musiccard.MusicCardExtensionDialogRoute.RouteResult.FAIL_OPEN_DIALOG_EXCEPTION
            return r0
        L79:
            com.ss.android.ugc.aweme.musiccard.MusicCardExtensionDialogRoute$RouteResult r0 = com.ss.android.ugc.aweme.musiccard.MusicCardExtensionDialogRoute.RouteResult.FAIL_DIALOG_TYPE_INVALID
            return r0
        L7c:
            com.ss.android.ugc.aweme.musiccard.MusicCardExtensionDialogRoute$RouteResult r0 = com.ss.android.ugc.aweme.musiccard.MusicCardExtensionDialogRoute.RouteResult.FAIL_ACTIVITY_INVALID
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.musiccard.MusicCardExtensionDialogRoute.handleOpenAction(android.os.Bundle):com.ss.android.ugc.aweme.musiccard.MusicCardExtensionDialogRoute$RouteResult");
    }

    private final MusicCardExtensionDialogContext parseDialogContext(Bundle bundle) {
        String string = bundle.getString("page");
        if (string == null) {
            string = "";
        }
        String string2 = bundle.getString("enter_from");
        if (string2 == null) {
            string2 = "";
        }
        String string3 = bundle.getString("track_id");
        if (string3 == null) {
            string3 = "";
        }
        String string4 = bundle.getString("group_id");
        if (string4 == null) {
            string4 = "";
        }
        String string5 = bundle.getString("author_id");
        if (string5 == null) {
            string5 = "";
        }
        String string6 = bundle.getString("playlist_id");
        if (string6 == null) {
            string6 = "";
        }
        String string7 = bundle.getString("popview_title");
        String string8 = bundle.getString("popview_default_title");
        String string9 = bundle.getString("popview_subtitle");
        if (string9 == null) {
            string9 = "";
        }
        return new MusicCardExtensionDialogContext(string, string2, string3, string4, string5, string6, string7, string8, string9, Long.valueOf(bundle.getLong("track_count")), bundle.getBoolean("is_collect", false), !Intrinsics.areEqual(bundle.getString("song_clickable", ProfileManager.VERSION), "0"), bundle.getString("from_action"), bundle.getString("campaign"));
    }

    private final void openFragment(FragmentActivity fragmentActivity, DialogFragment dialogFragment) {
        if (!fragmentActivity.getSupportFragmentManager().isDestroyed()) {
            dialogFragment.show(fragmentActivity.getSupportFragmentManager(), (String) null);
        }
    }

    private final RouteResult openListenLaterPlaylist(FragmentActivity fragmentActivity, Bundle bundle) {
        C2196271Aqk c2196271Aqk = MusicCardListenLaterFragment.Companion;
        MusicCardExtensionDialogContext pageContext = parseDialogContext(bundle);
        c2196271Aqk.getClass();
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        MusicCardListenLaterFragment musicCardListenLaterFragment = new MusicCardListenLaterFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("page_context", pageContext);
        musicCardListenLaterFragment.setArguments(bundle2);
        openFragment(fragmentActivity, musicCardListenLaterFragment);
        return RouteResult.SUCCESS;
    }

    private final RouteResult openLunaFavouritePlaylist(FragmentActivity fragmentActivity, Bundle bundle) {
        C2196151AqY c2196151AqY = MusicCardLunaFavouriteFragment.Companion;
        MusicCardExtensionDialogContext pageContext = parseDialogContext(bundle);
        c2196151AqY.getClass();
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        MusicCardLunaFavouriteFragment musicCardLunaFavouriteFragment = new MusicCardLunaFavouriteFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("page_context", pageContext);
        musicCardLunaFavouriteFragment.setArguments(bundle2);
        openFragment(fragmentActivity, musicCardLunaFavouriteFragment);
        return RouteResult.SUCCESS;
    }

    private final RouteResult openMusicDetailPlaylist(FragmentActivity fragmentActivity, Bundle bundle) {
        C2196281Aql c2196281Aql = MusicDetailAppendPlaylistFragment.Companion;
        MusicCardExtensionDialogContext pageContext = parseDialogContext(bundle);
        c2196281Aql.getClass();
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        MusicDetailAppendPlaylistFragment musicDetailAppendPlaylistFragment = new MusicDetailAppendPlaylistFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("page_context", pageContext);
        musicDetailAppendPlaylistFragment.setArguments(bundle2);
        openFragment(fragmentActivity, musicDetailAppendPlaylistFragment);
        return RouteResult.SUCCESS;
    }

    private final RouteResult openMusicCardAlbum(FragmentActivity fragmentActivity, Bundle bundle) {
        String colorString;
        String string = bundle.getString("album_id");
        if (string != null && string.length() > 0) {
            String string2 = bundle.getString("base_color_1");
            if (string2 == null || (colorString = getColorString(string2)) == null) {
                colorString = "";
            }
            C2196391Aqw c2196391Aqw = MusicCardAlbumFragment.Companion;
            MusicCardExtensionDialogContext pageInfo = parseDialogContext(bundle);
            c2196391Aqw.getClass();
            Intrinsics.checkNotNullParameter(pageInfo, "pageInfo");
            MusicCardAlbumFragment musicCardAlbumFragment = new MusicCardAlbumFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putString("album_id", string);
            bundle2.putString("mask_color", colorString);
            bundle2.putParcelable("page_context", pageInfo);
            musicCardAlbumFragment.setArguments(bundle2);
            openFragment(fragmentActivity, musicCardAlbumFragment);
            return RouteResult.SUCCESS;
        }
        return RouteResult.FAIL_ALBUM_ID_NULL;
    }

    private final RouteResult openSocialRelation(FragmentActivity fragmentActivity, Bundle bundle) {
        String colorString;
        String string = bundle.getString("friend_name");
        String str = "";
        if (string == null) {
            string = "";
        }
        String string2 = bundle.getString("friend_avatar_url");
        if (string2 == null) {
            string2 = "";
        }
        String string3 = bundle.getString("force_insert_anchor_type");
        if (string3 != null && string3.length() > 0) {
            str = string3;
        }
        String string4 = bundle.getString("base_color_1");
        if (string4 == null || (colorString = getColorString(string4)) == null) {
            colorString = "#EDFEF6";
        }
        MusicSocialRelationFragment.SocialRelationInfo socialRelationInfo = new MusicSocialRelationFragment.SocialRelationInfo(string, string2, str, colorString);
        C2196451Ar2 c2196451Ar2 = MusicSocialRelationFragment.Companion;
        MusicCardExtensionDialogContext dialogContext = parseDialogContext(bundle);
        c2196451Ar2.getClass();
        MusicSocialRelationFragment musicSocialRelationFragment = new MusicSocialRelationFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable(MusicSocialRelationFragment.SocialRelationInfo.class.getSimpleName(), socialRelationInfo);
        bundle2.putParcelable("page_context", dialogContext);
        musicSocialRelationFragment.setArguments(bundle2);
        openFragment(fragmentActivity, musicSocialRelationFragment);
        return RouteResult.SUCCESS;
    }

    private final RouteResult openMusicCardDailyPlaylist(FragmentActivity fragmentActivity, Bundle bundle) {
        String colorString;
        String colorString2;
        String colorString3;
        String string = bundle.getString("playlist_id");
        if (string == null || string.length() <= 0) {
            string = "10036";
        }
        String string2 = bundle.getString("base_color_1");
        String str = "";
        if (string2 == null || (colorString = getColorString(string2)) == null) {
            colorString = "";
        }
        String string3 = bundle.getString("base_color_2");
        if (string3 == null || (colorString2 = getColorString(string3)) == null) {
            colorString2 = "";
        }
        String string4 = bundle.getString("base_color_4");
        if (string4 == null || (colorString3 = getColorString(string4)) == null) {
            colorString3 = "";
        }
        String string5 = bundle.getString("date");
        if (string5 == null) {
            string5 = "";
        }
        String string6 = bundle.getString("popview_title");
        String string7 = bundle.getString("popview_subtitle");
        if (string7 != null) {
            str = string7;
        }
        MusicCardDailyPlaylistInfo musicCardDailyPlaylistInfo = new MusicCardDailyPlaylistInfo(string, colorString, colorString2, colorString3, string5, str, string6);
        C2196291Aqm c2196291Aqm = MusicCardDailyPlaylistFragment.Companion;
        MusicCardExtensionDialogContext pageInfo = parseDialogContext(bundle);
        c2196291Aqm.getClass();
        Intrinsics.checkNotNullParameter(pageInfo, "pageInfo");
        MusicCardDailyPlaylistFragment musicCardDailyPlaylistFragment = new MusicCardDailyPlaylistFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("playlist_info", musicCardDailyPlaylistInfo);
        bundle2.putParcelable("page_context", pageInfo);
        musicCardDailyPlaylistFragment.setArguments(bundle2);
        openFragment(fragmentActivity, musicCardDailyPlaylistFragment);
        return RouteResult.SUCCESS;
    }

    private final RouteResult openDialog(MusicCardExtensionDialogType musicCardExtensionDialogType, FragmentActivity fragmentActivity, Bundle bundle) {
        switch (C2196251Aqi.LIZ[musicCardExtensionDialogType.ordinal()]) {
            case 1:
                return openMusicCardDailyPlaylist(fragmentActivity, bundle);
            case 2:
                return openMusicCardAlbum(fragmentActivity, bundle);
            case 3:
                return openLunaFavouritePlaylist(fragmentActivity, bundle);
            case 4:
                return openListenLaterPlaylist(fragmentActivity, bundle);
            case 5:
                return openMusicDetailPlaylist(fragmentActivity, bundle);
            case 6:
                return openSocialRelation(fragmentActivity, bundle);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        boolean z;
        RouteResult routeResultHandleOpenAction = handleOpenAction(bundle);
        int result = routeResultHandleOpenAction.getResult();
        if (routeResultHandleOpenAction != RouteResult.SUCCESS) {
            z = true;
        } else {
            z = false;
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("result", result);
        if (z) {
            eventMapBuilder.appendParam("url", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("music_card_extension_dialog_route_result", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logMusicCardExtensionDialogRouteResult", "(IZLjava/lang/String;)V", "0");
        return routeResultHandleOpenAction;
    }
}
