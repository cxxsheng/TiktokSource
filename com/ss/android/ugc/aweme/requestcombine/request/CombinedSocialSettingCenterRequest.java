package com.ss.android.ugc.aweme.requestcombine.request;

import X.AbstractC1294860jgv;
import X.C19471010zp;
import X.C2397141Ilx;
import X.C461700Hwr;
import android.content.Context;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.homepage.api.data.ActiveHighFollowResultSettings;
import com.ss.android.ugc.aweme.homepage.api.data.BubbleNoticeSettings;
import com.ss.android.ugc.aweme.homepage.api.data.FollowLiveLabelDisplaySettings;
import com.ss.android.ugc.aweme.homepage.api.data.FollowNumberDotDisplaySettings;
import com.ss.android.ugc.aweme.homepage.api.data.FollowYellowPointDisplayExtendSettings;
import com.ss.android.ugc.aweme.homepage.api.data.InterestGroupNumberDisplaySettings;
import com.ss.android.ugc.aweme.homepage.api.data.SocialSettingCenterData;
import com.ss.android.ugc.aweme.homepage.api.data.YellowPointDemotionStatusSettings;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.requestcombine.model.BaseCombineMode;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineDataModel;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineModel;
import com.ss.android.ugc.aweme.requestcombine.model.SocialSettingCenterCombineModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CombinedSocialSettingCenterRequest extends AbstractC1294860jgv {
    public final String LIZ = "/aweme/v1/social/setting/center/";

    @Override // X.AbstractC1294860jgv
    public final BaseCombineMode LIZLLL() {
        return null;
    }

    @Override // X.AbstractC1294860jgv
    public final void LJ(Lego.RequestTransaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
    }

    @Override // X.AbstractC1294860jgv
    public final String LIZIZ() {
        return this.LIZ;
    }

    @Override // X.AbstractC1294860jgv
    public final Map<String, String> LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iLJIJI = C2397141Ilx.LIZIZ.LJIJI();
        boolean zLIZIZ = C19471010zp.LIZIZ.LJIILJJIL().LIZIZ();
        linkedHashMap.put("follow_page_visited_days", String.valueOf(iLJIJI));
        linkedHashMap.put("need_query_active_high_follow", String.valueOf(zLIZIZ));
        return linkedHashMap;
    }

    @Override // X.AbstractC1294860jgv
    public final SettingCombineModel LJI(SettingCombineModel settingModel) {
        SocialSettingCenterCombineModel socialSettingCenterCombineModel;
        Intrinsics.checkNotNullParameter(settingModel, "settingModel");
        if (!C461700Hwr.LIZJ()) {
            return settingModel;
        }
        SettingCombineDataModel data = settingModel.getData();
        if (data != null) {
            socialSettingCenterCombineModel = data.getSocialSettingCenterCombineModel();
        } else {
            socialSettingCenterCombineModel = null;
        }
        return new SettingCombineModel(new SettingCombineDataModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, socialSettingCenterCombineModel, null, null, null));
    }

    @Override // X.AbstractC1294860jgv
    public final boolean LJFF(SettingCombineModel settingCombineModel) {
        SettingCombineDataModel data;
        SocialSettingCenterCombineModel socialSettingCenterCombineModel;
        SocialSettingCenterData socialSettingData;
        FollowNumberDotDisplaySettings followNumberDotDisplaySettings;
        Integer numValueOf;
        FollowNumberDotDisplaySettings followNumberDotDisplaySettings2;
        Integer numValueOf2;
        FollowNumberDotDisplaySettings followNumberDotDisplaySettings3;
        Integer numValueOf3;
        Integer showNumberDot;
        Integer showNoticeBubble;
        Integer noticeBubbleDisplayDurationSeconds;
        Integer sameTypeFrequency;
        Integer diffTypeFrequency;
        Integer showLiveLabel;
        Integer liveLabelDisplayTimes;
        Integer liveLabelDowngradeSeconds;
        Integer liveLabelDisplayIntervalSeconds;
        Integer showNoticeBubble2;
        boolean needGuide;
        int numberDotDisplayTimes;
        boolean z;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        int iIntValue5;
        int iIntValue6;
        int iIntValue7;
        int iIntValue8;
        int iIntValue9;
        int iIntValue10;
        int iIntValue11;
        int iIntValue12;
        int iIntValue13;
        InterestGroupNumberDisplaySettings interestGroupSettings;
        FollowLiveLabelDisplaySettings followLiveLabelDisplaySettings;
        BubbleNoticeSettings bubbleNoticeSettings;
        FollowLiveLabelDisplaySettings followLiveLabelDisplaySettings2;
        BubbleNoticeSettings bubbleNoticeSettings2;
        FollowLiveLabelDisplaySettings followLiveLabelDisplaySettings3;
        FollowLiveLabelDisplaySettings followLiveLabelDisplaySettings4;
        FollowLiveLabelDisplaySettings followLiveLabelDisplaySettings5;
        FollowLiveLabelDisplaySettings followLiveLabelDisplaySettings6;
        FollowNumberDotDisplaySettings followNumberDotDisplaySettings4;
        BubbleNoticeSettings bubbleNoticeSettings3;
        FollowNumberDotDisplaySettings followNumberDotDisplaySettings5;
        BubbleNoticeSettings bubbleNoticeSettings4;
        FollowNumberDotDisplaySettings followNumberDotDisplaySettings6;
        BubbleNoticeSettings bubbleNoticeSettings5;
        FollowNumberDotDisplaySettings followNumberDotDisplaySettings7;
        BubbleNoticeSettings bubbleNoticeSettings6;
        FollowNumberDotDisplaySettings followNumberDotDisplaySettings8;
        if (settingCombineModel != null && (data = settingCombineModel.getData()) != null && (socialSettingCenterCombineModel = data.getSocialSettingCenterCombineModel()) != null && (socialSettingData = socialSettingCenterCombineModel.getSocialSettingData()) != null) {
            Keva repo = Keva.getRepo("follow_feed_cache");
            FollowYellowPointDisplayExtendSettings followYellowPointDisplayExtendSettings = socialSettingData.getFollowYellowPointDisplayExtendSettings();
            Integer noticeBubbleDisplayDurationSeconds2 = null;
            if ((followYellowPointDisplayExtendSettings != null && (followNumberDotDisplaySettings = followYellowPointDisplayExtendSettings.getFollowNumberDotDisplaySettings()) != null) || (followNumberDotDisplaySettings = socialSettingData.getFollowNumberDotDisplaySettings()) != null) {
                numValueOf = Integer.valueOf(followNumberDotDisplaySettings.getNumberDotDowngradeTime());
            } else {
                numValueOf = null;
            }
            FollowYellowPointDisplayExtendSettings followYellowPointDisplayExtendSettings2 = socialSettingData.getFollowYellowPointDisplayExtendSettings();
            if ((followYellowPointDisplayExtendSettings2 != null && (followNumberDotDisplaySettings2 = followYellowPointDisplayExtendSettings2.getFollowNumberDotDisplaySettings()) != null) || (followNumberDotDisplaySettings2 = socialSettingData.getFollowNumberDotDisplaySettings()) != null) {
                numValueOf2 = Integer.valueOf(followNumberDotDisplaySettings2.getNumberDotDisplayTimes());
            } else {
                numValueOf2 = null;
            }
            FollowYellowPointDisplayExtendSettings followYellowPointDisplayExtendSettings3 = socialSettingData.getFollowYellowPointDisplayExtendSettings();
            if ((followYellowPointDisplayExtendSettings3 != null && (followNumberDotDisplaySettings3 = followYellowPointDisplayExtendSettings3.getFollowNumberDotDisplaySettings()) != null) || (followNumberDotDisplaySettings3 = socialSettingData.getFollowNumberDotDisplaySettings()) != null) {
                numValueOf3 = Integer.valueOf(followNumberDotDisplaySettings3.getNumberDotValueMax());
            } else {
                numValueOf3 = null;
            }
            FollowYellowPointDisplayExtendSettings followYellowPointDisplayExtendSettings4 = socialSettingData.getFollowYellowPointDisplayExtendSettings();
            if (followYellowPointDisplayExtendSettings4 != null && (followNumberDotDisplaySettings8 = followYellowPointDisplayExtendSettings4.getFollowNumberDotDisplaySettings()) != null) {
                showNumberDot = followNumberDotDisplaySettings8.getShowNumberDot();
            } else {
                showNumberDot = null;
            }
            FollowYellowPointDisplayExtendSettings followYellowPointDisplayExtendSettings5 = socialSettingData.getFollowYellowPointDisplayExtendSettings();
            if (followYellowPointDisplayExtendSettings5 != null && (followNumberDotDisplaySettings7 = followYellowPointDisplayExtendSettings5.getFollowNumberDotDisplaySettings()) != null && (bubbleNoticeSettings6 = followNumberDotDisplaySettings7.getBubbleNoticeSettings()) != null) {
                showNoticeBubble = bubbleNoticeSettings6.getShowNoticeBubble();
            } else {
                showNoticeBubble = null;
            }
            FollowYellowPointDisplayExtendSettings followYellowPointDisplayExtendSettings6 = socialSettingData.getFollowYellowPointDisplayExtendSettings();
            if (followYellowPointDisplayExtendSettings6 != null && (followNumberDotDisplaySettings6 = followYellowPointDisplayExtendSettings6.getFollowNumberDotDisplaySettings()) != null && (bubbleNoticeSettings5 = followNumberDotDisplaySettings6.getBubbleNoticeSettings()) != null) {
                noticeBubbleDisplayDurationSeconds = bubbleNoticeSettings5.getNoticeBubbleDisplayDurationSeconds();
            } else {
                noticeBubbleDisplayDurationSeconds = null;
            }
            FollowYellowPointDisplayExtendSettings followYellowPointDisplayExtendSettings7 = socialSettingData.getFollowYellowPointDisplayExtendSettings();
            if (followYellowPointDisplayExtendSettings7 != null && (followNumberDotDisplaySettings5 = followYellowPointDisplayExtendSettings7.getFollowNumberDotDisplaySettings()) != null && (bubbleNoticeSettings4 = followNumberDotDisplaySettings5.getBubbleNoticeSettings()) != null) {
                sameTypeFrequency = bubbleNoticeSettings4.getSameTypeFrequency();
            } else {
                sameTypeFrequency = null;
            }
            FollowYellowPointDisplayExtendSettings followYellowPointDisplayExtendSettings8 = socialSettingData.getFollowYellowPointDisplayExtendSettings();
            if (followYellowPointDisplayExtendSettings8 != null && (followNumberDotDisplaySettings4 = followYellowPointDisplayExtendSettings8.getFollowNumberDotDisplaySettings()) != null && (bubbleNoticeSettings3 = followNumberDotDisplaySettings4.getBubbleNoticeSettings()) != null) {
                diffTypeFrequency = bubbleNoticeSettings3.getDiffTypeFrequency();
            } else {
                diffTypeFrequency = null;
            }
            FollowYellowPointDisplayExtendSettings followYellowPointDisplayExtendSettings9 = socialSettingData.getFollowYellowPointDisplayExtendSettings();
            if (followYellowPointDisplayExtendSettings9 != null && (followLiveLabelDisplaySettings6 = followYellowPointDisplayExtendSettings9.getFollowLiveLabelDisplaySettings()) != null) {
                showLiveLabel = followLiveLabelDisplaySettings6.getShowLiveLabel();
            } else {
                showLiveLabel = null;
            }
            FollowYellowPointDisplayExtendSettings followYellowPointDisplayExtendSettings10 = socialSettingData.getFollowYellowPointDisplayExtendSettings();
            if (followYellowPointDisplayExtendSettings10 != null && (followLiveLabelDisplaySettings5 = followYellowPointDisplayExtendSettings10.getFollowLiveLabelDisplaySettings()) != null) {
                liveLabelDisplayTimes = followLiveLabelDisplaySettings5.getLiveLabelDisplayTimes();
            } else {
                liveLabelDisplayTimes = null;
            }
            FollowYellowPointDisplayExtendSettings followYellowPointDisplayExtendSettings11 = socialSettingData.getFollowYellowPointDisplayExtendSettings();
            if (followYellowPointDisplayExtendSettings11 != null && (followLiveLabelDisplaySettings4 = followYellowPointDisplayExtendSettings11.getFollowLiveLabelDisplaySettings()) != null) {
                liveLabelDowngradeSeconds = followLiveLabelDisplaySettings4.getLiveLabelDowngradeSeconds();
            } else {
                liveLabelDowngradeSeconds = null;
            }
            FollowYellowPointDisplayExtendSettings followYellowPointDisplayExtendSettings12 = socialSettingData.getFollowYellowPointDisplayExtendSettings();
            if (followYellowPointDisplayExtendSettings12 != null && (followLiveLabelDisplaySettings3 = followYellowPointDisplayExtendSettings12.getFollowLiveLabelDisplaySettings()) != null) {
                liveLabelDisplayIntervalSeconds = followLiveLabelDisplaySettings3.getLiveLabelDisplayIntervalSeconds();
            } else {
                liveLabelDisplayIntervalSeconds = null;
            }
            FollowYellowPointDisplayExtendSettings followYellowPointDisplayExtendSettings13 = socialSettingData.getFollowYellowPointDisplayExtendSettings();
            if (followYellowPointDisplayExtendSettings13 != null && (followLiveLabelDisplaySettings2 = followYellowPointDisplayExtendSettings13.getFollowLiveLabelDisplaySettings()) != null && (bubbleNoticeSettings2 = followLiveLabelDisplaySettings2.getBubbleNoticeSettings()) != null) {
                showNoticeBubble2 = bubbleNoticeSettings2.getShowNoticeBubble();
            } else {
                showNoticeBubble2 = null;
            }
            FollowYellowPointDisplayExtendSettings followYellowPointDisplayExtendSettings14 = socialSettingData.getFollowYellowPointDisplayExtendSettings();
            if (followYellowPointDisplayExtendSettings14 != null && (followLiveLabelDisplaySettings = followYellowPointDisplayExtendSettings14.getFollowLiveLabelDisplaySettings()) != null && (bubbleNoticeSettings = followLiveLabelDisplaySettings.getBubbleNoticeSettings()) != null) {
                noticeBubbleDisplayDurationSeconds2 = bubbleNoticeSettings.getNoticeBubbleDisplayDurationSeconds();
            }
            ActiveHighFollowResultSettings activeHighFollowResultSettings = socialSettingData.getActiveHighFollowResultSettings();
            if (activeHighFollowResultSettings != null) {
                needGuide = activeHighFollowResultSettings.getNeedGuide();
            } else {
                needGuide = false;
            }
            FollowYellowPointDisplayExtendSettings followYellowPointDisplayExtendSettings15 = socialSettingData.getFollowYellowPointDisplayExtendSettings();
            if (followYellowPointDisplayExtendSettings15 != null && (interestGroupSettings = followYellowPointDisplayExtendSettings15.getInterestGroupSettings()) != null) {
                numberDotDisplayTimes = interestGroupSettings.getNumberDotDisplayTimes();
            } else {
                numberDotDisplayTimes = 0;
            }
            if (socialSettingData.getFollowYellowPointDisplayExtendSettings() != null) {
                z = true;
            } else {
                z = false;
            }
            repo.storeBoolean("follow_yellow_point_display_extra_open", z);
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 0;
            }
            repo.storeInt("number_dot_downgrade_to_dot_seconds", iIntValue);
            if (numValueOf2 != null) {
                iIntValue2 = numValueOf2.intValue();
            } else {
                iIntValue2 = 0;
            }
            repo.storeInt("number_dot_display_times", iIntValue2);
            if (numValueOf3 != null) {
                iIntValue3 = numValueOf3.intValue();
            } else {
                iIntValue3 = 0;
            }
            repo.storeInt("number_dot_value_max", iIntValue3);
            if (showNumberDot != null) {
                iIntValue4 = showNumberDot.intValue();
            } else {
                iIntValue4 = 1;
            }
            repo.storeInt("show_number_dot", iIntValue4);
            if (showNoticeBubble != null) {
                iIntValue5 = showNoticeBubble.intValue();
            } else {
                iIntValue5 = 1;
            }
            repo.storeInt("show_notice_bubble", iIntValue5);
            int iIntValue14 = 5;
            if (noticeBubbleDisplayDurationSeconds != null) {
                iIntValue6 = noticeBubbleDisplayDurationSeconds.intValue();
            } else {
                iIntValue6 = 5;
            }
            repo.storeInt("notice_bubble_display_duration_seconds", iIntValue6);
            if (sameTypeFrequency != null) {
                iIntValue7 = sameTypeFrequency.intValue();
            } else {
                iIntValue7 = 3600;
            }
            repo.storeInt("same_type_frequency", iIntValue7);
            if (diffTypeFrequency != null) {
                iIntValue8 = diffTypeFrequency.intValue();
            } else {
                iIntValue8 = 300;
            }
            repo.storeInt("diff_type_frequency", iIntValue8);
            if (showLiveLabel != null) {
                iIntValue9 = showLiveLabel.intValue();
            } else {
                iIntValue9 = 1;
            }
            repo.storeInt("show_live_label", iIntValue9);
            if (liveLabelDisplayTimes != null) {
                iIntValue10 = liveLabelDisplayTimes.intValue();
            } else {
                iIntValue10 = 0;
            }
            repo.storeInt("live_label_display_times", iIntValue10);
            if (liveLabelDowngradeSeconds != null) {
                iIntValue11 = liveLabelDowngradeSeconds.intValue();
            } else {
                iIntValue11 = 0;
            }
            repo.storeInt("live_label_downgrade_seconds", iIntValue11);
            if (liveLabelDisplayIntervalSeconds != null) {
                iIntValue12 = liveLabelDisplayIntervalSeconds.intValue();
            } else {
                iIntValue12 = 0;
            }
            repo.storeInt("live_label_display_interval_seconds", iIntValue12);
            if (showNoticeBubble2 != null) {
                iIntValue13 = showNoticeBubble2.intValue();
            } else {
                iIntValue13 = 1;
            }
            repo.storeInt("show_live_notice_bubble", iIntValue13);
            if (noticeBubbleDisplayDurationSeconds2 != null) {
                iIntValue14 = noticeBubbleDisplayDurationSeconds2.intValue();
            }
            repo.storeInt("live_notice_bubble_display_duration_seconds", iIntValue14);
            repo.storeInt("interest_group_dot_display_times_per_day", numberDotDisplayTimes);
            Intrinsics.checkNotNull(repo);
            YellowPointDemotionStatusSettings yellowDotDemotionStatusSettings = socialSettingData.getYellowDotDemotionStatusSettings();
            if (yellowDotDemotionStatusSettings != null) {
                LJII(repo, "yellow_dot_demotion_switch", yellowDotDemotionStatusSettings.getYellowDotDemotionSwitch());
                LJII(repo, "follow_yellow_dot_demotion_threshold", yellowDotDemotionStatusSettings.getFollowYellowDotDemotionThreshold());
                LJII(repo, "familiar_yellow_dot_demotion_threshold", yellowDotDemotionStatusSettings.getFamiliarYellowDotDemotionThreshold());
                LJII(repo, "yellow_dot_demotion_max_time", yellowDotDemotionStatusSettings.getYellowDotDemotionMaxTime());
            } else {
                repo.erase("yellow_dot_demotion_switch");
                repo.erase("follow_yellow_dot_demotion_threshold");
                repo.erase("familiar_yellow_dot_demotion_threshold");
                repo.erase("yellow_dot_demotion_max_time");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("follow_tab_landing_");
            sb.append(AccountProxyService.userService().getCurUserId());
            Keva.getRepo(StringBuilderCache.release(sb)).storeString("landing_follow_tab_settings", GsonUtil.toJson(socialSettingData.getLandingFollowTabSettings()));
            C19471010zp.LIZIZ.LJIILJJIL().LIZJ(needGuide);
            return true;
        }
        return false;
    }

    public static void LJII(Keva keva, String str, Integer num) {
        if (num != null) {
            keva.storeInt(str, num.intValue());
        } else {
            keva.erase(str);
        }
    }
}
