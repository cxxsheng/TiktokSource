package com.ss.android.ugc.aweme.lego.landing;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageMicroGameExperiment;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageOptExperimentV2710;
import com.ss.android.ugc.aweme.lego.landing.LandingPageFinder;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes21.dex */
public interface LandingPageFinder {
    public static final Schema.SchemaParser SEARCH_PARSER = new Schema.SchemaParser() { // from class: X.0ii0
        @Override // com.ss.android.ugc.aweme.lego.landing.LandingPageFinder.Schema.SchemaParser
        public final boolean parse(Uri uri) {
            return LandingPageFinder.CC.lambda$static$0(uri);
        }
    };
    public static final Schema.SchemaParser MAIN_NOTIFICATION_PARSER = new Schema.SchemaParser() { // from class: X.0ii1
        @Override // com.ss.android.ugc.aweme.lego.landing.LandingPageFinder.Schema.SchemaParser
        public final boolean parse(Uri uri) {
            return LandingPageFinder.CC.lambda$static$1(uri);
        }
    };
    public static final Schema.SchemaParser MAIN_NOTIFICATION_WEIGHT_PARSER = new Schema.SchemaParser() { // from class: X.0ii2
        @Override // com.ss.android.ugc.aweme.lego.landing.LandingPageFinder.Schema.SchemaParser
        public final boolean parse(Uri uri) {
            return LandingPageFinder.CC.lambda$static$2(uri);
        }
    };
    public static final Schema.SchemaParser EC_MALL_SUBSIDY_PARSER = new Schema.SchemaParser() { // from class: X.0ii3
        @Override // com.ss.android.ugc.aweme.lego.landing.LandingPageFinder.Schema.SchemaParser
        public final boolean parse(Uri uri) {
            return LandingPageFinder.CC.lambda$static$3(uri);
        }
    };
    public static final Schema.SchemaParser EC_MALL_SUBSIDY_SHORT_PARSER = new Schema.SchemaParser() { // from class: X.0ii4
        @Override // com.ss.android.ugc.aweme.lego.landing.LandingPageFinder.Schema.SchemaParser
        public final boolean parse(Uri uri) {
            return LandingPageFinder.CC.lambda$static$4(uri);
        }
    };
    public static final Schema.SchemaParser OPEN_PLAY_LET_VIDEO_PARSER = new Schema.SchemaParser() { // from class: X.0ii5
        @Override // com.ss.android.ugc.aweme.lego.landing.LandingPageFinder.Schema.SchemaParser
        public final boolean parse(Uri uri) {
            return LandingPageFinder.CC.lambda$static$5(uri);
        }
    };

    int find(Intent intent);

    int findBefore(Intent intent);

    int type();

    public enum Schema {
        DETAIL_1("aweme", "/detail"),
        DETAIL_2("tuwen", "/detail"),
        DETAIL_3("aweme", "/detaillist"),
        DETAIL_4("detail", ""),
        DETAIL_5("user", "/video"),
        NOTIFICATION_DETAIL_1("notification", ""),
        NOTIFICATION_DETAIL_2("oneday", "/message"),
        NOTIFICATION_DETAIL_3("user", "/imfans"),
        USER_PROFILE_1("user", "/profile"),
        MAIN_FAMILIAR_1("familiar", ""),
        MAIN_FAMILIAR_2("aweme", "/familiar"),
        SEARCH("search", "", LandingPageFinder.SEARCH_PARSER),
        SEARCH2("search", ""),
        CHATROOM("chat", "/center"),
        CHATROOM_2("chatting", "/message"),
        RECORD("openRecord", ""),
        LIVE_PLAY_1("webcast_room", ""),
        LIVE_PLAY_2("live", ""),
        LIVE_PLAY_3("webcast_room_draw", ""),
        MAIN_NOTIFICATION("land_tab", "", LandingPageFinder.MAIN_NOTIFICATION_PARSER),
        MAIN_NOTIFICATION_WEIGHT("notification", "", LandingPageFinder.MAIN_NOTIFICATION_WEIGHT_PARSER),
        EC_MALL_SUBSIDY("mall", "/xtab", LandingPageFinder.EC_MALL_SUBSIDY_PARSER),
        EC_MALL_SUBSIDY_SHORT("lynxview", "", LandingPageFinder.EC_MALL_SUBSIDY_SHORT_PARSER),
        MICRO_GAME("microgame", ""),
        OPEN_PLAY_LET_VIDEO("playlet", "", LandingPageFinder.OPEN_PLAY_LET_VIDEO_PARSER);

        public static volatile List<Schema> liveFastCheckList;
        public final String host;
        public final SchemaParser parser;
        public final String path;

        public interface SchemaParser {
            boolean parse(Uri uri);
        }

        public String host() {
            return this.host;
        }

        public String path() {
            return this.path;
        }

        public static List<Schema> getLiveFastCheckList() {
            if (liveFastCheckList == null) {
                synchronized (Schema.class) {
                    if (liveFastCheckList == null) {
                        liveFastCheckList = new ArrayList();
                        liveFastCheckList.add(DETAIL_1);
                        liveFastCheckList.add(DETAIL_2);
                        liveFastCheckList.add(DETAIL_3);
                        liveFastCheckList.add(DETAIL_4);
                        liveFastCheckList.add(DETAIL_5);
                        liveFastCheckList.add(NOTIFICATION_DETAIL_1);
                        liveFastCheckList.add(NOTIFICATION_DETAIL_2);
                        liveFastCheckList.add(NOTIFICATION_DETAIL_3);
                        liveFastCheckList.add(USER_PROFILE_1);
                        liveFastCheckList.add(MAIN_FAMILIAR_1);
                        liveFastCheckList.add(MAIN_FAMILIAR_2);
                        liveFastCheckList.add(CHATROOM);
                        liveFastCheckList.add(RECORD);
                        liveFastCheckList.add(MAIN_NOTIFICATION);
                        if (LandingPageOptExperimentV2710.INSTANCE.getLandingPageSearchShortCut()) {
                            liveFastCheckList.add(SEARCH);
                        }
                        if (LandingPageMicroGameExperiment.INSTANCE.getUseLiveFastCheck()) {
                            liveFastCheckList.add(MICRO_GAME);
                        }
                    }
                }
            }
            return liveFastCheckList;
        }

        private boolean parseCheck(Uri uri) {
            SchemaParser schemaParser = this.parser;
            if (schemaParser != null && uri != null) {
                return schemaParser.parse(uri);
            }
            return true;
        }

        public boolean isSame(String str, String str2) {
            return isSame(str, str2, null);
        }

        public boolean isSame(String str, String str2, Uri uri) {
            if (!TextUtils.equals(str, this.host)) {
                return false;
            }
            if (TextUtils.isEmpty(this.path)) {
                if (!TextUtils.isEmpty(str2)) {
                    return false;
                }
                return parseCheck(uri);
            }
            if (TextUtils.isEmpty(str2) || !str2.startsWith(this.path)) {
                return false;
            }
            return parseCheck(uri);
        }

        Schema(String str, String str2) {
            this(str, str2, null);
        }

        Schema(String str, String str2, SchemaParser schemaParser) {
            this.host = str;
            this.path = str2;
            this.parser = schemaParser;
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.lego.landing.LandingPageFinder$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static /* synthetic */ boolean lambda$static$1(Uri uri) {
            try {
                if (TextUtils.equals("homepage_notification", uri.getQueryParameter("tabid"))) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.lan2.lan8", "lam52", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        }

        public static /* synthetic */ boolean lambda$static$2(Uri uri) {
            try {
                if (TextUtils.equals("search_widget", uri.getQueryParameter("enter_from"))) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.lan2.lan8", "lam87", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        }

        public static /* synthetic */ boolean lambda$static$3(Uri uri) {
            try {
                return !TextUtils.isEmpty(uri.getQueryParameter("delivery_channel_tag"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.lan2.lan8", "lam86", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        }

        public static /* synthetic */ boolean lambda$static$4(Uri uri) {
            try {
                return uri.getBooleanQueryParameter("ec_mall_cf_short_link", false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.lan2.lan8", "lam40", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        }

        public static /* synthetic */ boolean lambda$static$5(Uri uri) {
            try {
                return !uri.getPath().toLowerCase(Locale.getDefault()).startsWith("/detail");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.lan2.lan8", "lambda$static$5", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0055, code lost:
        
            if (android.text.TextUtils.equals("search_widget", r1) != false) goto L21;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static /* synthetic */ boolean lambda$static$0(android.net.Uri r7) {
            /*
                java.lang.String r5 = "1"
                java.lang.String r4 = "java/lang/Throwable"
                java.lang.String r3 = "lam41"
                java.lang.String r2 = "c.s.a.u.aw.leg1.lan2.lan8"
                r6 = 1
                java.lang.String r0 = "enter_from"
                java.lang.String r1 = r7.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L58
                java.lang.String r0 = "search_order_center"
                boolean r0 = android.text.TextUtils.equals(r0, r1)     // Catch: java.lang.Throwable -> L58
                if (r0 != 0) goto L57
                java.lang.String r0 = "search_good_things"
                boolean r0 = android.text.TextUtils.equals(r0, r1)     // Catch: java.lang.Throwable -> L58
                if (r0 != 0) goto L57
                java.lang.String r0 = "xtab_homepage_video"
                boolean r0 = android.text.TextUtils.equals(r0, r1)     // Catch: java.lang.Throwable -> L58
                if (r0 != 0) goto L57
                java.lang.String r0 = "search_product_detail"
                boolean r0 = android.text.TextUtils.equals(r0, r1)     // Catch: java.lang.Throwable -> L58
                if (r0 != 0) goto L57
                java.lang.String r0 = "order_center_video"
                boolean r0 = android.text.TextUtils.equals(r0, r1)     // Catch: java.lang.Throwable -> L58
                if (r0 != 0) goto L57
                java.lang.String r0 = "hot_search_ecom_full_board"
                boolean r0 = android.text.TextUtils.equals(r0, r1)     // Catch: java.lang.Throwable -> L58
                if (r0 != 0) goto L57
                com.ss.android.ugc.aweme.lego.experiment.LandingPageOptExperimentV2710 r0 = com.ss.android.ugc.aweme.lego.experiment.LandingPageOptExperimentV2710.INSTANCE     // Catch: java.lang.Throwable -> L58
                boolean r0 = r0.getLandingPageSearchShortCut()     // Catch: java.lang.Throwable -> L58
                if (r0 == 0) goto L5c
                java.lang.String r0 = "search_shortcut"
                boolean r0 = android.text.TextUtils.equals(r0, r1)     // Catch: java.lang.Throwable -> L58
                if (r0 != 0) goto L57
                java.lang.String r0 = "search_widget"
                boolean r0 = android.text.TextUtils.equals(r0, r1)     // Catch: java.lang.Throwable -> L58
                if (r0 == 0) goto L5c
            L57:
                return r6
            L58:
                r0 = move-exception
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            L5c:
                java.lang.String r0 = "search_style"
                java.lang.String r1 = r7.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L6b
                java.lang.String r0 = "commodity_center"
                boolean r0 = android.text.TextUtils.equals(r0, r1)     // Catch: java.lang.Throwable -> L6b
                if (r0 == 0) goto L6f
                return r6
            L6b:
                r0 = move-exception
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            L6f:
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lego.landing.LandingPageFinder.CC.lambda$static$0(android.net.Uri):boolean");
        }
    }
}
