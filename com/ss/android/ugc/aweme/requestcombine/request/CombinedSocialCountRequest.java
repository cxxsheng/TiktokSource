package com.ss.android.ugc.aweme.requestcombine.request;

import X.AbstractC1294860jgv;
import X.C1276130jCi;
import X.C1295010jhA;
import X.C19362310iI;
import X.C1ISK;
import X.C2397141Ilx;
import X.C376701Rq;
import X.C461700Hwr;
import X.InterfaceC1658650t9g;
import X.InterfaceC205147159a;
import X.InterfaceC205148159b;
import Y.ACallableS389S0100000_1;
import android.content.Context;
import android.os.Message;
import androidx.core.content.ContextCompat;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.service.MomentVersionScene;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.dot.FollowFlowerYellowDotDowngrade;
import com.ss.android.ugc.aweme.dot.FollowNoticeType;
import com.ss.android.ugc.aweme.experiment.RedPointOptExperiment;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.familiar.story.exp.StoryExpService;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachTabType;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeList;
import com.ss.android.ugc.aweme.requestcombine.model.BaseCombineMode;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineDataModel;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineModel;
import com.ss.android.ugc.aweme.requestcombine.model.SocialCountCombineModel;
import com.ss.android.ugc.aweme.requesttask.normal.FetchSocialCountRequest;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CombinedSocialCountRequest extends AbstractC1294860jgv {
    public int LIZ;
    public BaseCombineMode LIZIZ;

    @Override // X.AbstractC1294860jgv
    public final BaseCombineMode LIZLLL() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC1294860jgv
    public final boolean LIZ() {
        return RedPointOptExperiment.LIZ();
    }

    @Override // X.AbstractC1294860jgv
    public final String LIZIZ() {
        if (AccountProxyService.userService().isLogin() && C1295010jhA.LIZ()) {
            return "/aweme/v1/social/count/";
        }
        return null;
    }

    @Override // X.AbstractC1294860jgv
    public final void LJ(Lego.RequestTransaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        transaction.addRequest((LegoRequest) new FetchSocialCountRequest());
    }

    @Override // X.AbstractC1294860jgv
    public final SettingCombineModel LJI(SettingCombineModel settingModel) {
        SocialCountCombineModel socialCountModel;
        Intrinsics.checkNotNullParameter(settingModel, "settingModel");
        if (!C461700Hwr.LIZJ()) {
            return settingModel;
        }
        SettingCombineDataModel data = settingModel.getData();
        if (data != null) {
            socialCountModel = data.getSocialCountModel();
        } else {
            socialCountModel = null;
        }
        return new SettingCombineModel(new SettingCombineDataModel(null, null, null, null, null, null, null, null, null, null, socialCountModel, null, null, null, null, null, null, null, null, null));
    }

    @Override // X.AbstractC1294860jgv
    public final boolean LJFF(SettingCombineModel settingCombineModel) {
        SocialCountCombineModel socialCountModel;
        NoticeList noticeList;
        SettingCombineDataModel data;
        FollowFlowerYellowDotDowngrade.LIZLLL();
        if (settingCombineModel != null && (data = settingCombineModel.getData()) != null) {
            socialCountModel = data.getSocialCountModel();
        } else {
            socialCountModel = null;
        }
        if (socialCountModel != null && (noticeList = socialCountModel.getNoticeList()) != null && noticeList.status_code == 0) {
            this.LIZIZ = socialCountModel;
            if (socialCountModel != null && socialCountModel.getHttpCode() == 200) {
                CollectionUtils.isEmpty(socialCountModel.getNoticeList().getItems());
                LJII(socialCountModel);
            } else {
                LJII(null);
                if (socialCountModel == null) {
                    return false;
                }
            }
            if (socialCountModel.getHttpCode() == 200) {
                return true;
            }
            return false;
        }
        LJII(null);
        return false;
    }

    public final void LJII(SocialCountCombineModel socialCountCombineModel) {
        NoticeList noticeList;
        Message messageObtain = Message.obtain();
        if (socialCountCombineModel != null && (noticeList = socialCountCombineModel.getNoticeList()) != null) {
            noticeList.setResponseFrom(1);
            noticeList.setPullType(this.LIZ);
            List<NoticeCount> items = noticeList.getItems();
            if (items != null) {
                Iterator<T> it = items.iterator();
                while (it.hasNext()) {
                    ((NoticeCount) it.next()).setNoticeCountPullType(1);
                }
            }
        } else {
            noticeList = null;
        }
        messageObtain.obj = noticeList;
        messageObtain.what = 1;
        Intrinsics.checkNotNull(messageObtain);
        Lazy lazy = NoticeManager.LIZ;
        NoticeManager.LIZJ().initNoticeCountFromCombine(messageObtain);
    }

    @Override // X.AbstractC1294860jgv
    public final Map<String, String> LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!C1295010jhA.LIZ()) {
            return null;
        }
        Task.call(new Callable() { // from class: X.158K
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return FollowFlowerYellowDotDowngrade.LIZ;
            }
        }, MobClickHelper.getExecutorService());
        HashMap map = new HashMap();
        C1276130jCi.LIZ().getClass();
        String str = ProfileManager.VERSION;
        map.put("source", ProfileManager.VERSION);
        map.put("is_new_notice", ProfileManager.VERSION);
        int i = 0;
        map.put("second_tab_type", String.valueOf(0));
        map.put("follow_tab_position", String.valueOf(1));
        C2397141Ilx c2397141Ilx = C2397141Ilx.LIZIZ;
        map.put("follow_group_id", String.valueOf(c2397141Ilx.LJJJJLL().LIZ().getId()));
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            if (ContextCompat.checkSelfPermission(AppContextManager.INSTANCE.getApplicationContext(), "android.permission.READ_CONTACTS") != 0) {
                str = "2";
            }
            map.put("address_book_access", str);
        }
        InterfaceC205147159a interfaceC205147159aLJJIL = c2397141Ilx.LJJIL();
        interfaceC205147159aLJJIL.LJFF(FollowNoticeType.DOT);
        map.put("item_need_author_info", String.valueOf(false));
        interfaceC205147159aLJJIL.LJFF(FollowNoticeType.LIVE);
        map.put("room_need_anchor_info", String.valueOf(false));
        FamiliarTabService familiarTabService = FamiliarTabService.INSTANCE;
        int iLIZIZ = familiarTabService.dotService().LIZIZ(1, false);
        this.LIZ = iLIZIZ;
        map.put("social_count_pull_type", String.valueOf(iLIZIZ));
        Long lLJI = familiarTabService.dotService().LJI(1);
        long onboardingTimeStamp = 0;
        if (lLJI != null && lLJI.longValue() != 0) {
            map.put("last_enter_familiar_feed_valid_time", lLJI.toString());
        }
        map.put("is_live_high_active", String.valueOf(c2397141Ilx.LJJLIIJ().LIZLLL()));
        C1ISK c1isk = C1ISK.LIZIZ;
        map.put("show_skii", String.valueOf(c1isk.LJIIJ().LIZ(MomentVersionScene.PATH_AWEME_V1_SOCIAL_COUNT)));
        InterfaceC1658650t9g interfaceC1658650t9gLJIILIIL = c1isk.LJIILIIL();
        if (interfaceC1658650t9gLJIILIIL != null) {
            onboardingTimeStamp = interfaceC1658650t9gLJIILIIL.getOnboardingTimeStamp();
        }
        map.put("boarding_timestamp", String.valueOf(onboardingTimeStamp));
        InterfaceC205148159b interfaceC205148159bLJJIII = c2397141Ilx.LJJIII();
        map.put("last_enter_follow_tab_time", interfaceC205148159bLJJIII.LJFF());
        map.put("follow_tab_activity_level_label", String.valueOf(c2397141Ilx.LJIIJ()));
        map.put("last_req_follow_red_point_time", String.valueOf(interfaceC205148159bLJJIII.LIZJ()));
        C376701Rq c376701Rq = MsgReachFrameConfigAB.LIZ;
        map.put("follow_social_count_version", String.valueOf(MsgReachFrameConfigAB.LIZIZ("homepage_follow", MsgReachTabType.TOP_TAB) ? 1 : 0));
        if (StoryExpService.INSTANCE.isNewStoryListEnable()) {
            i = 2;
        } else if (C19362310iI.LIZIZ.LJIIIIZZ()) {
            i = 1;
        }
        map.put("story2_style", String.valueOf(i));
        Task.call(new ACallableS389S0100000_1(this, 16), MobClickHelper.getExecutorService());
        return map;
    }
}
