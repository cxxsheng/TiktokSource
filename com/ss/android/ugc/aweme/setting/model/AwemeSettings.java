package com.ss.android.ugc.aweme.setting.model;

import X.C02TQ;
import android.util.SparseArray;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;

/* loaded from: classes49.dex */
public class AwemeSettings {
    public static AwemeSettings instance;

    public static class AwemeFEConfigs {

        @SerializedName("business_ec")
        public BusinessEC businessEC;

        @SerializedName("goods_report")
        public GoodsReport goodsReport;

        @SerializedName("link_plan")
        public LinkPlan linkPlan;

        @SerializedName("live")
        public ShopLiveConfig live;

        @SerializedName("mp_tab")
        public MpTab mpTab;

        @SerializedName("poi_error_report")
        public PoiConfig poiConfig;

        @SerializedName("seeding")
        public Seeding seeding;

        @SerializedName("star_atlas_order")
        public StarAtlasOrder starAtlasOrder;
    }

    public static class BusinessEC {

        @SerializedName("page_eshop_toolbox")
        public String pageEShopToolbox;

        @SerializedName("page_edit")
        public String pageEdit;

        @SerializedName("page_home")
        public String pageHome;
    }

    public static class DeviceInfo {

        @SerializedName(Constants.PHONE_BRAND)
        public String brand;

        @SerializedName("device")
        public String device;

        @SerializedName("model")
        public String model;
    }

    public static class FEConfig {

        @SerializedName("fallback_url")
        public String fallbackUrl;

        @SerializedName("schema")
        public String schema;
    }

    public static class FeConfigCollection {

        @SerializedName("billboard_fans")
        public FEConfig billboardFans;

        @SerializedName("billboard_star")
        public FEConfig billboardStar;

        @SerializedName("brand_rank")
        public FEConfig brandRank;

        @SerializedName("douyincard")
        public FEConfig douyincard;

        @SerializedName("guardian_child")
        public FEConfig guardianChild;

        @SerializedName("guardian_parent")
        public FEConfig guardianParent;

        @SerializedName("judgment_clause")
        public FEConfig judgementClause;

        @SerializedName("ringtone")
        public FEConfig ringtone;

        @SerializedName("teen_protection")
        public FEConfig teenageProtection;
    }

    public static class GeckoConfig {

        @SerializedName("initial_high_priority_channel")
        public List<String> initialHighPriorityChannels;

        @SerializedName("dyc_channel")
        public List<String> mDynamicChannels;

        @SerializedName("initial_channel")
        public List<String> mInitChannels;

        @SerializedName("rn_context_create_timeout")
        public int rnContextCreateTimeOut;

        @SerializedName("rn_preload_context")
        public boolean rnPreloadContextOn = true;

        @SerializedName("rn_use_snapshot")
        public boolean rnSnapShotOn = true;

        @SerializedName("use_new_package_now")
        public boolean useNewPackageNow;
    }

    public static class GoodsReport {

        @SerializedName("publish")
        public String publish;
    }

    /* loaded from: classes33.dex */
    public static class HonorLevel {

        @SerializedName("schema")
        public String schema;
    }

    public static class HotSearchDisplay {

        @SerializedName("one_display_intervals")
        public long normalGuideDisplayTimeIntervals;

        @SerializedName("most_display_times")
        public int normalGuideDisplayTimes;

        @SerializedName("op_one_display_intervals")
        public long operationGuideDisplayTimeIntervals;

        @SerializedName("op_most_display_times")
        public int operationGuideDisplayTimes;

        public Class getGsonSetClass() {
            return HotSearchDisplay.class;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
         */
        public void setGsonField(String str, Object obj) {
            switch (str.hashCode()) {
                case -1628665958:
                    if (str.equals("op_one_display_intervals")) {
                        this.operationGuideDisplayTimeIntervals = C02TQ.LJFF(obj);
                        break;
                    }
                    break;
                case -118732936:
                    if (str.equals("one_display_intervals")) {
                        this.normalGuideDisplayTimeIntervals = C02TQ.LJFF(obj);
                        break;
                    }
                    break;
                case 832673229:
                    if (str.equals("most_display_times")) {
                        this.normalGuideDisplayTimes = C02TQ.LIZLLL(obj);
                        break;
                    }
                    break;
                case 1358698731:
                    if (str.equals("op_most_display_times")) {
                        this.operationGuideDisplayTimes = C02TQ.LIZLLL(obj);
                        break;
                    }
                    break;
            }
        }
    }

    public static class HotSearchWitch {

        @SerializedName("hotsearch_aweme_billboard_switch")
        public boolean isHotSearchAwemeBillboardEnable;

        @SerializedName("hotsearch_billboard_switch")
        public boolean isHotSearchBillboardEnable;

        @SerializedName("hotsearch_music_billboard_switch")
        public boolean isHotSearchMusicBillboardEnable;

        @SerializedName("hotsearch_positive_energy_billboard_switch")
        public boolean isHotSearchPositiveEnergyBillboardEnable;

        @SerializedName("hotsearch_star_billboard_switch")
        public boolean isHotSearchStarBillboardEnable;

        public Class getGsonSetClass() {
            return HotSearchWitch.class;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
         */
        public void setGsonField(String str, Object obj) {
            switch (str.hashCode()) {
                case -1696466441:
                    if (str.equals("hotsearch_star_billboard_switch")) {
                        this.isHotSearchStarBillboardEnable = C02TQ.LIZ(obj);
                        break;
                    }
                    break;
                case -1269248113:
                    if (str.equals("hotsearch_positive_energy_billboard_switch")) {
                        this.isHotSearchPositiveEnergyBillboardEnable = C02TQ.LIZ(obj);
                        break;
                    }
                    break;
                case 498634494:
                    if (str.equals("hotsearch_billboard_switch")) {
                        this.isHotSearchBillboardEnable = C02TQ.LIZ(obj);
                        break;
                    }
                    break;
                case 1352757238:
                    if (str.equals("hotsearch_aweme_billboard_switch")) {
                        this.isHotSearchAwemeBillboardEnable = C02TQ.LIZ(obj);
                        break;
                    }
                    break;
                case 1891676760:
                    if (str.equals("hotsearch_music_billboard_switch")) {
                        this.isHotSearchMusicBillboardEnable = C02TQ.LIZ(obj);
                        break;
                    }
                    break;
            }
        }
    }

    /* loaded from: classes37.dex */
    public static class LinkPlan {

        @SerializedName("publish")
        public String publish;

        @SerializedName("settings")
        public String settings;
    }

    /* loaded from: classes33.dex */
    public static class LiveFEConfigs {

        @SerializedName("honor_level")
        public HonorLevel honorLevel;
    }

    public static class LiveLabelDisplaySettings {

        @SerializedName("display_duration")
        public long displayDuration;

        @SerializedName("display_intervals")
        public long displayIntervals;

        @SerializedName("most_display_times")
        public int mostDisplayTimes;

        public Class getGsonSetClass() {
            return LiveLabelDisplaySettings.class;
        }

        public void setGsonField(String str, Object obj) {
            int iHashCode = str.hashCode();
            if (iHashCode == -457949935) {
                if (str.equals("display_intervals")) {
                    this.displayIntervals = C02TQ.LJFF(obj);
                }
            } else if (iHashCode == 832673229) {
                if (str.equals("most_display_times")) {
                    this.mostDisplayTimes = C02TQ.LIZLLL(obj);
                }
            } else if (iHashCode == 1994858609 && str.equals("display_duration")) {
                this.displayDuration = C02TQ.LJFF(obj);
            }
        }
    }

    public static class MpTab {

        @SerializedName("publish")
        public String publish;
    }

    public static class PoiConfig {

        @SerializedName("poi_detail")
        public String poiDetail;
    }

    /* loaded from: classes33.dex */
    public static class PushPrePermissionView {

        @SerializedName("toast_text")
        public String toastText;

        @SerializedName("toast_title")
        public String toastTitle;

        public Class getGsonSetClass() {
            return PushPrePermissionView.class;
        }

        public void setGsonField(String str, Object obj) {
            int iHashCode = str.hashCode();
            if (iHashCode == -594435520) {
                if (str.equals("toast_title")) {
                    this.toastTitle = C02TQ.LJI(obj);
                }
            } else if (iHashCode == -434821051 && str.equals("toast_text")) {
                this.toastText = C02TQ.LJI(obj);
            }
        }
    }

    public static class Seeding {

        @SerializedName("shop_wish_list_url")
        public String shopWishListUrl;
    }

    public static class ShopLiveConfig {

        @SerializedName("merch_picker_url")
        public String merchPickerUrl;
    }

    public static class ShoppingConfig {

        @SerializedName("card_show_duration")
        public int cardShowDuration;

        @SerializedName("disable_card")
        public Boolean disableCard;

        @SerializedName("enable")
        public boolean enable;

        @SerializedName("enable_user")
        public boolean enableUser;

        @SerializedName("law_window")
        public boolean lawWindow;

        @SerializedName("live")
        public ShoppingLiveConfig liveConfig;

        @SerializedName("newbie_help")
        public ShoppingNewbieHelp newbieHelp;

        @SerializedName("order_share_intro_url")
        public String orderShareIntroUrl;

        @SerializedName("enable_float_video")
        public boolean enableFloatVideo = true;

        @SerializedName("preload_data_wait_duration")
        public int preloadDataWaitDuration = 3;
    }

    public static class ShoppingLiveConfig {

        @SerializedName("compatible_with_old_version")
        public boolean commerceLiveCompatibleOld;

        @SerializedName("disable_taobao")
        public int disableTaobao;
    }

    public static class ShoppingNewbieHelp {

        @SerializedName("shop_url")
        public String shopUrl;
    }

    public static class ShowCreatorLicense {

        @SerializedName("click_type")
        public int clickType;

        @SerializedName("popup_content")
        public String content;

        @SerializedName("popup_interval")
        public int interval;

        @SerializedName("popup_linkText")
        public String linkText;

        @SerializedName("popup_msg")
        public String msg;

        @SerializedName("show")
        public int show;

        @SerializedName("popup_times_limit")
        public int timeLimit;

        @SerializedName("popup_title")
        public String title;

        @SerializedName("popup_url")
        public String url;
    }

    public static class StarAtlasOrder {

        @SerializedName("publish")
        public String publish;
    }

    public static class StarAtlasSetting {

        @SerializedName("star_atlas_enable")
        public boolean starAtlasEnable = true;

        @SerializedName("star_atlas_redirect_url")
        public String starAtlasRedirectUrl;

        @SerializedName("star_atlas_url")
        public String starAtlasUrl;

        public Class getGsonSetClass() {
            return StarAtlasSetting.class;
        }

        public void setGsonField(String str, Object obj) {
            int iHashCode = str.hashCode();
            if (iHashCode == -1501053426) {
                if (str.equals("star_atlas_url")) {
                    this.starAtlasUrl = C02TQ.LJI(obj);
                }
            } else if (iHashCode == -150935347) {
                if (str.equals("star_atlas_redirect_url")) {
                    this.starAtlasRedirectUrl = C02TQ.LJI(obj);
                }
            } else if (iHashCode == 854881412 && str.equals("star_atlas_enable")) {
                this.starAtlasEnable = C02TQ.LIZ(obj);
            }
        }
    }

    public static class UpdateUserConfig {

        @SerializedName("wx_toast_enable")
        public boolean enableUpdateUserDialog;

        @SerializedName("wx_toast_frequence")
        public int updateUserFrequency;

        @SerializedName("wx_toast_content")
        public String updateUserPolicyContent;

        @SerializedName("wx_toast_position")
        public int updateUserPosition = -1;

        public Class getGsonSetClass() {
            return UpdateUserConfig.class;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
         */
        public void setGsonField(String str, Object obj) {
            switch (str.hashCode()) {
                case -1008995527:
                    if (str.equals("wx_toast_enable")) {
                        this.enableUpdateUserDialog = C02TQ.LIZ(obj);
                        break;
                    }
                    break;
                case 123523423:
                    if (str.equals("wx_toast_position")) {
                        this.updateUserPosition = C02TQ.LIZLLL(obj);
                        break;
                    }
                    break;
                case 1347034499:
                    if (str.equals("wx_toast_content")) {
                        this.updateUserPolicyContent = C02TQ.LJI(obj);
                        break;
                    }
                    break;
                case 2052084690:
                    if (str.equals("wx_toast_frequence")) {
                        this.updateUserFrequency = C02TQ.LIZLLL(obj);
                        break;
                    }
                    break;
            }
        }
    }

    public static class UserCacheSetting {

        @SerializedName("enable_ru_insert")
        public int enableCacheUserInsert;

        @SerializedName("enable_ru_cache")
        public int enableUserCache;

        @SerializedName("ru_cache_intervals")
        public long fetchUserCacheIntervals;

        public Class getGsonSetClass() {
            return UserCacheSetting.class;
        }

        public void setGsonField(String str, Object obj) {
            int iHashCode = str.hashCode();
            if (iHashCode == -38336391) {
                if (str.equals("enable_ru_insert")) {
                    this.enableCacheUserInsert = C02TQ.LIZLLL(obj);
                }
            } else if (iHashCode == 547008962) {
                if (str.equals("enable_ru_cache")) {
                    this.enableUserCache = C02TQ.LIZLLL(obj);
                }
            } else if (iHashCode == 1357701589 && str.equals("ru_cache_intervals")) {
                this.fetchUserCacheIntervals = C02TQ.LJFF(obj);
            }
        }
    }

    public static class CompleteProfilePolicy {
        public int interval;
        public int times;

        public Class getGsonSetClass() {
            return CompleteProfilePolicy.class;
        }

        public void setGsonField(String str, Object obj) {
            int iHashCode = str.hashCode();
            if (iHashCode == 110364486) {
                if (str.equals("times")) {
                    this.times = C02TQ.LIZLLL(obj);
                }
            } else if (iHashCode == 570418373 && str.equals("interval")) {
                this.interval = C02TQ.LIZLLL(obj);
            }
        }

        public int getInterval() {
            return this.interval;
        }

        public int getTimes() {
            return this.times;
        }

        public void setInterval(int i) {
            this.interval = i;
        }

        public void setTimes(int i) {
            this.times = i;
        }
    }

    public static class GlobalTips {
        public String not_comment = "";
        public String share_fail = "";
        public String not_share = "";
        public String draft_publish = "";
        public String at_too_more = "";
        public String net_weak = "";
        public String not_has_more = "";
        public String search_tips = "";
        public String self_see_not_share = "";

        public Class getGsonSetClass() {
            return GlobalTips.class;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
         */
        public void setGsonField(String str, Object obj) {
            switch (str.hashCode()) {
                case -1788390530:
                    if (str.equals("share_fail")) {
                        this.share_fail = C02TQ.LJI(obj);
                        break;
                    }
                    break;
                case -1668483642:
                    if (str.equals("not_has_more")) {
                        this.not_has_more = C02TQ.LJI(obj);
                        break;
                    }
                    break;
                case -631980813:
                    if (str.equals("not_comment")) {
                        this.not_comment = C02TQ.LJI(obj);
                        break;
                    }
                    break;
                case -583185708:
                    if (str.equals("self_see_not_share")) {
                        this.self_see_not_share = C02TQ.LJI(obj);
                        break;
                    }
                    break;
                case -539234449:
                    if (str.equals("search_tips")) {
                        this.search_tips = C02TQ.LJI(obj);
                        break;
                    }
                    break;
                case -435677716:
                    if (str.equals("at_too_more")) {
                        this.at_too_more = C02TQ.LJI(obj);
                        break;
                    }
                    break;
                case 96439409:
                    if (str.equals("draft_publish")) {
                        this.draft_publish = C02TQ.LJI(obj);
                        break;
                    }
                    break;
                case 1291528410:
                    if (str.equals("net_weak")) {
                        this.net_weak = C02TQ.LJI(obj);
                        break;
                    }
                    break;
                case 1627304819:
                    if (str.equals("not_share")) {
                        this.not_share = C02TQ.LJI(obj);
                        break;
                    }
                    break;
            }
        }

        public String getAt_too_more() {
            return this.at_too_more;
        }

        public String getDraft_publish() {
            return this.draft_publish;
        }

        public String getNet_weak() {
            return this.net_weak;
        }

        public String getNot_comment() {
            return this.not_comment;
        }

        public String getNot_has_more() {
            return this.not_has_more;
        }

        public String getNot_share() {
            return this.not_share;
        }

        public String getSearch_tips() {
            return this.search_tips;
        }

        public String getSelf_see_not_share() {
            return this.self_see_not_share;
        }

        public String getShare_fail() {
            return this.share_fail;
        }

        public void setAt_too_more(String str) {
            this.at_too_more = str;
        }

        public void setDraft_publish(String str) {
            this.draft_publish = str;
        }

        public void setNet_weak(String str) {
            this.net_weak = str;
        }

        public void setNot_comment(String str) {
            this.not_comment = str;
        }

        public void setNot_has_more(String str) {
            this.not_has_more = str;
        }

        public void setNot_share(String str) {
            this.not_share = str;
        }

        public void setSearch_tips(String str) {
            this.search_tips = str;
        }

        public void setSelf_see_not_share(String str) {
            this.self_see_not_share = str;
        }

        public void setShare_fail(String str) {
            this.share_fail = str;
        }

        public static SparseArray<String> buildGlobalTipsMap(GlobalTips globalTips) {
            SparseArray<String> sparseArray = new SparseArray<>();
            sparseArray.put(R.string.__res_0x7f1156d0, globalTips.getAt_too_more());
            sparseArray.put(R.string.__res_0x7f110f8a, globalTips.getNot_comment());
            sparseArray.put(R.string.__res_0x7f110f92, globalTips.getNot_share());
            sparseArray.put(R.string.__res_0x7f117741, globalTips.getDraft_publish());
            sparseArray.put(R.string.__res_0x7f11622c, globalTips.getNet_weak());
            sparseArray.put(R.string.__res_0x7f117aa8, globalTips.getSelf_see_not_share());
            return sparseArray;
        }
    }

    public static class ProfilePerfection {
        public float avatar;
        public float birthday;
        public float gender;
        public float hometown;
        public float location;
        public float nickname;
        public float school;

        @SerializedName("short_id")
        public float shortId;
        public float signature;

        public final float LIZ() {
            return this.avatar;
        }

        public final float LIZIZ() {
            return this.birthday;
        }

        public final float LIZJ() {
            return this.gender;
        }

        public final float LIZLLL() {
            return this.hometown;
        }

        public final float LJ() {
            return this.location;
        }

        public final float LJFF() {
            return this.nickname;
        }

        public final float LJI() {
            return this.school;
        }

        public final float LJII() {
            return this.shortId;
        }

        public final float LJIIIIZZ() {
            return this.signature;
        }
    }

    public static AwemeSettings LIZ() {
        if (instance == null) {
            instance = new AwemeSettings();
        }
        return instance;
    }

    public static LiveLabelDisplaySettings LIZIZ() {
        try {
            return (LiveLabelDisplaySettings) SettingsManager.getInstance().getValue("live_label_display_settings", LiveLabelDisplaySettings.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.mo.awe2", "glivlabdis1set1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static ShoppingConfig LIZJ() {
        try {
            return (ShoppingConfig) SettingsManager.getInstance().getValue("shopping", ShoppingConfig.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.mo.awe2", "gsho9con", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static StarAtlasSetting LIZLLL() {
        try {
            return (StarAtlasSetting) SettingsManager.getInstance().getValue("star_atlas_setting", StarAtlasSetting.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.mo.awe2", "gsta11atlset", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    /* loaded from: classes33.dex */
    public static class FreeFlowCard {

        @SerializedName("toast_slogan")
        public String dialogSlogan;

        @SerializedName("toast_type")
        public int dialogType;

        @SerializedName("toast_url")
        public String dialogUrl = "";

        @SerializedName("entry_url_text")
        public String settingsTitle = "";

        @SerializedName("entry_url")
        public String settingsUrl = "";

        @SerializedName("toast_title")
        public String dialogTitle = "";

        @SerializedName("toast_url_text")
        public String dialogContent = "";

        public Class getGsonSetClass() {
            return FreeFlowCard.class;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
         */
        public void setGsonField(String str, Object obj) {
            switch (str.hashCode()) {
                case -1519661270:
                    if (str.equals("entry_url_text")) {
                        this.settingsTitle = C02TQ.LJI(obj);
                        break;
                    }
                    break;
                case -1273644298:
                    if (str.equals("toast_slogan")) {
                        this.dialogSlogan = C02TQ.LJI(obj);
                        break;
                    }
                    break;
                case -594435520:
                    if (str.equals("toast_title")) {
                        this.dialogTitle = C02TQ.LJI(obj);
                        break;
                    }
                    break;
                case -479038430:
                    if (str.equals("entry_url")) {
                        this.settingsUrl = C02TQ.LJI(obj);
                        break;
                    }
                    break;
                case -434802094:
                    if (str.equals("toast_type")) {
                        this.dialogType = C02TQ.LIZLLL(obj);
                        break;
                    }
                    break;
                case 221502741:
                    if (str.equals("toast_url_text")) {
                        this.dialogContent = C02TQ.LJI(obj);
                        break;
                    }
                    break;
                case 263069527:
                    if (str.equals("toast_url")) {
                        this.dialogUrl = C02TQ.LJI(obj);
                        break;
                    }
                    break;
            }
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FreeFlowCard{dialogUrl='");
            sb.append(this.dialogUrl);
            sb.append('\'');
            sb.append(", settingsTitle='");
            sb.append(this.settingsTitle);
            sb.append('\'');
            sb.append(", settingsUrl='");
            sb.append(this.settingsUrl);
            sb.append('\'');
            sb.append(", dialogTitle='");
            sb.append(this.dialogTitle);
            sb.append('\'');
            sb.append(", dialogContent='");
            sb.append(this.dialogContent);
            sb.append('\'');
            sb.append(", dialogType=");
            sb.append(this.dialogType);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }
}
