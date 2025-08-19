package com.ss.android.ugc.aweme.feed.utils;

import X.C1502605nh;
import X.C19NJ;
import X.C19NM;
import X.C19NR;
import X.C19NX;
import X.C8298035x;
import X.InterfaceC1502805nj;
import android.content.Context;
import android.net.Uri;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.diversion.api.IDiversionAppService;
import com.ss.android.ugc.aweme.feed.experiment.AppMarketDownloadXiguaSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.CommentDiversionXiGuaHelper;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class CommentDiversionXiGuaHelper {
    public final Context LIZ;
    public final String LIZIZ;
    public final IDiversionAppService LIZJ;
    public Aweme LIZLLL;
    public int LJ;

    public final HashMap<String, String> LIZ() {
        String xiguaAuthorUid;
        HashMap<String, String> map = new HashMap<>();
        map.put("event_type", this.LIZIZ);
        Aweme aweme = this.LIZLLL;
        if (aweme == null || (xiguaAuthorUid = aweme.getXiguaAuthorUid()) == null) {
            xiguaAuthorUid = "";
        }
        map.put("author_id", xiguaAuthorUid);
        map.put("source", String.valueOf(this.LJ));
        return map;
    }

    public CommentDiversionXiGuaHelper(Context context, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = context;
        this.LIZIZ = enterFrom;
        IDiversionAppService.LIZ.getClass();
        this.LIZJ = C8298035x.LIZ();
        this.LJ = -1;
    }

    public final String LIZIZ(int i, Aweme aweme) {
        String str;
        String aid;
        String xiguaAuthorUid;
        try {
            if (Intrinsics.areEqual(this.LIZIZ, "general_search")) {
                str = "click_schema_lhft_xg_search_old";
            } else {
                str = "click_schema_lhft_xg_feed_old";
            }
            Uri.Builder builderBuildUpon = Uri.parse("snssdk32://detail").buildUpon();
            builderBuildUpon.appendQueryParameter("gd_label", str);
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            builderBuildUpon.appendQueryParameter("groupid", aid);
            builderBuildUpon.appendQueryParameter("did", TeaAgent.getServerDeviceId());
            builderBuildUpon.appendQueryParameter("showcomment", ProfileManager.VERSION);
            builderBuildUpon.appendQueryParameter("event_type", this.LIZIZ);
            if (aweme == null || (xiguaAuthorUid = aweme.getXiguaAuthorUid()) == null) {
                xiguaAuthorUid = "";
            }
            builderBuildUpon.appendQueryParameter("author_id", xiguaAuthorUid);
            builderBuildUpon.appendQueryParameter("source", String.valueOf(i));
            String string = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ut.com275", "jusc", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public final void openXigua(final Aweme aweme, final int i) {
        String str;
        String str2;
        String str3;
        String aid;
        String aid2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZLLL = aweme;
        this.LJ = i;
        final Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("xigua_feed_repo", 1);
        boolean zLIZ = AppMarketDownloadXiguaSettings.LIZ();
        final HashMap<String, String> mapLIZJ = C19NR.LIZJ(aweme, UGCMonitor.EVENT_COMMENT, "search");
        C8298035x c8298035x = IDiversionAppService.LIZ;
        c8298035x.getClass();
        if (C8298035x.LIZ().LIZIZ("com.ss.android.article.video")) {
            str = "bpea-related_video_download_xigua_app";
        } else if (zLIZ) {
            str = "bpea-related_video_download_xigua_jump_app_store";
        } else {
            str = "bpea-feed_download_xigua";
        }
        C19NX c19nx = new C19NX(str);
        String strLIZIZ = LIZIZ(i, aweme);
        Intrinsics.checkNotNullParameter(strLIZIZ, "<set-?>");
        c19nx.LIZJ = strLIZIZ;
        if (Intrinsics.areEqual("general_search", this.LIZIZ)) {
            str2 = "https://z.ixigua.com/e8ha";
        } else {
            str2 = "https://z.ixigua.com/84r9";
        }
        c19nx.LIZLLL = str2;
        c19nx.LJFF = this.LIZJ.LJI(this.LIZ, new C1502605nh("即将打开“西瓜视频”", "打开", "取消", null), true, true);
        c19nx.LJ = !kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getBoolean("xigua_not_notice", false);
        String str4 = "https://z.ixigua.com/ML3r";
        String str5 = "https://ugapk.com/JDwmx";
        if (!Process.is64Bit()) {
            str3 = "https://ugapk.com/JDwmx";
        } else if (Intrinsics.areEqual("general_search", this.LIZIZ)) {
            str3 = "https://z.ixigua.com/ML3r";
        } else {
            str3 = "https://z.ixigua.com/Mu9W";
        }
        c19nx.LJI = str3;
        c19nx.LJII = zLIZ;
        c19nx.LJIIIIZZ = C19NR.LIZ(this.LIZ);
        Context context = this.LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        c8298035x.getClass();
        c19nx.LJIIIZ = C8298035x.LIZ().LJFF(context);
        C19NJ c19nj = new C19NJ();
        String str6 = this.LIZIZ;
        Intrinsics.checkNotNullParameter(str6, "<set-?>");
        c19nj.LIZ = str6;
        Aweme aweme2 = this.LIZLLL;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        c19nj.LIZIZ = aid;
        c19nj.LIZJ = "xigua";
        HashMap<String, String> mapLIZ = LIZ();
        Intrinsics.checkNotNullParameter(mapLIZ, "<set-?>");
        c19nj.LJFF = mapLIZ;
        HashMap<String, String> mapLIZ2 = LIZ();
        String strLIZIZ2 = LIZIZ(this.LJ, this.LIZLLL);
        if (Process.is64Bit()) {
            if (!Intrinsics.areEqual("general_search", this.LIZIZ)) {
                str4 = "https://z.ixigua.com/Mu9W";
            }
            str5 = str4;
        }
        Aweme aweme3 = this.LIZLLL;
        if (aweme3 != null) {
            aid2 = aweme3.getAid();
        } else {
            aid2 = null;
        }
        mapLIZ2.put("scheme", C19NR.LIZIZ(str5, strLIZIZ2, aid2, null));
        c19nj.LJ = mapLIZ2;
        Intrinsics.checkNotNullParameter(mapLIZJ, "<set-?>");
        c19nj.LIZLLL = mapLIZJ;
        c19nx.LJIIJ = c19nj;
        c19nx.LJIIJJI = new C19NM() { // from class: X.19NS
            @Override // X.C05DI
            public final void LIZ() {
                CommentDiversionXiGuaHelper commentDiversionXiGuaHelper = this.LIZ;
                int i2 = i;
                String aid3 = aweme.getAid();
                if (aid3 == null) {
                    aid3 = "";
                }
                commentDiversionXiGuaHelper.LIZJ(i2, aid3, "open");
            }

            @Override // X.C19NM, X.C05DI
            public final void LIZIZ() {
                CommentDiversionXiGuaHelper commentDiversionXiGuaHelper = this.LIZ;
                int i2 = i;
                String aid3 = aweme.getAid();
                if (aid3 == null) {
                    aid3 = "";
                }
                commentDiversionXiGuaHelper.LIZJ(i2, aid3, "cancel");
            }

            @Override // X.C19NM, X.C05DI
            public final void onShow() {
                String str7;
                String curUserId;
                CommentDiversionXiGuaHelper commentDiversionXiGuaHelper = this.LIZ;
                int i2 = i;
                String aid3 = aweme.getAid();
                if (aid3 == null) {
                    aid3 = "";
                }
                commentDiversionXiGuaHelper.getClass();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("toast_show_from", i2);
                IDiversionAppService.LIZ.getClass();
                if (C8298035x.LIZ().LIZIZ("com.ss.android.article.video")) {
                    str7 = ProfileManager.VERSION;
                } else {
                    str7 = "0";
                }
                eventMapBuilderNewBuilder.appendParam("toast_name", str7);
                eventMapBuilderNewBuilder.appendParam("group_id", aid3);
                eventMapBuilderNewBuilder.appendParam("enter_from", commentDiversionXiGuaHelper.LIZIZ);
                IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                if (iAccountUserServiceUserService != null) {
                    curUserId = iAccountUserServiceUserService.getCurUserId();
                } else {
                    curUserId = null;
                }
                eventMapBuilderNewBuilder.appendParam("user_id", curUserId);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("open_xigua_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.utils.CommentDiversionXiGuaHelper", "com.ss.android.ugc.aweme.feed.utils.CommentDiversionXiGuaHelper", "mobDialogShow", "(ILjava/lang/String;)V", "0");
            }
        };
        c19nx.LJIIL = new InterfaceC1502805nj() { // from class: X.14QO
            @Override // X.InterfaceC1502805nj
            public final void LIZ(boolean z) {
                String str7;
                HashMap<String, String> map = mapLIZJ;
                if (z) {
                    str7 = ProfileManager.VERSION;
                } else {
                    str7 = "0";
                }
                map.put("if_remind_open", str7);
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeBoolean("xigua_not_notice", z);
            }
        };
        this.LIZJ.LJ(this.LIZ, c19nx);
    }

    public final void LIZJ(int i, String str, String str2) {
        String str3;
        String curUserId;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("toast_show_from", i);
        IDiversionAppService.LIZ.getClass();
        if (C8298035x.LIZ().LIZIZ("com.ss.android.article.video")) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("toast_name", str3);
        eventMapBuilderNewBuilder.appendParam("select_type", str2);
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZIZ);
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null) {
            curUserId = iAccountUserServiceUserService.getCurUserId();
        } else {
            curUserId = null;
        }
        eventMapBuilderNewBuilder.appendParam("user_id", curUserId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("select_open_xigua_toast", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.utils.CommentDiversionXiGuaHelper", "com.ss.android.ugc.aweme.feed.utils.CommentDiversionXiGuaHelper", "mobDialogClick", "(ILjava/lang/String;Ljava/lang/String;)V", "0");
    }
}
