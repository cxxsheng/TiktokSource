package com.ss.android.ugc.aweme.requestcombine.request;

import X.AbstractC1294860jgv;
import X.C1276130jCi;
import X.C1277010jE8;
import X.C1295010jhA;
import X.C205075156g;
import X.C2065907wM;
import X.C461700Hwr;
import X.C800620VMb;
import X.C818850VxY;
import X.C851220XKr;
import android.content.Context;
import androidx.core.content.ContextCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.experiment.RedPointOptExperiment;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeList;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.requestcombine.model.BaseCombineMode;
import com.ss.android.ugc.aweme.requestcombine.model.NoticeCountCombineModel;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineDataModel;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineModel;
import com.ss.android.ugc.aweme.requesttask.normal.FetchNoticeCountRequest;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS203S1100000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class CombinedNoticeCountRequest extends AbstractC1294860jgv {
    public BaseCombineMode LIZ;

    @Override // X.AbstractC1294860jgv
    public final BaseCombineMode LIZLLL() {
        return this.LIZ;
    }

    @Override // X.AbstractC1294860jgv
    public final boolean LIZ() {
        return RedPointOptExperiment.LIZ();
    }

    @Override // X.AbstractC1294860jgv
    public final String LIZIZ() {
        if (AccountProxyService.userService().isLogin()) {
            return "/aweme/v1/notice/count/";
        }
        return null;
    }

    @Override // X.AbstractC1294860jgv
    public final void LJ(Lego.RequestTransaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        transaction.addRequest((LegoRequest) new FetchNoticeCountRequest());
    }

    @Override // X.AbstractC1294860jgv
    public final SettingCombineModel LJI(SettingCombineModel settingModel) {
        NoticeCountCombineModel noticeCountModel;
        Intrinsics.checkNotNullParameter(settingModel, "settingModel");
        if (!C461700Hwr.LIZJ()) {
            return settingModel;
        }
        SettingCombineDataModel data = settingModel.getData();
        if (data != null) {
            noticeCountModel = data.getNoticeCountModel();
        } else {
            noticeCountModel = null;
        }
        return new SettingCombineModel(new SettingCombineDataModel(null, null, null, null, null, null, null, null, null, noticeCountModel, null, null, null, null, null, null, null, null, null, null));
    }

    public static void LJII(NoticeCountCombineModel noticeCountCombineModel) {
        if (NunkiOptAB.LIZ()) {
            ALambdaS858S0100000_27 aLambdaS858S0100000_27 = new ALambdaS858S0100000_27(noticeCountCombineModel, 213);
            Nunki nunki = C818850VxY.LIZ;
            if (nunki.LJIIIIZZ && nunki.LJII) {
                if (!C800620VMb.LIZ()) {
                    aLambdaS858S0100000_27.invoke();
                    return;
                } else {
                    C1277010jE8.LIZLLL(aLambdaS858S0100000_27, new ALambdaS203S1100000_27("enable_tab_redpoint_degrade", (String) aLambdaS858S0100000_27, 19));
                    return;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("nunki is not working!!!hasInit:");
            sb.append(nunki.LJII);
            NunkiLog.LIZIZ(StringBuilderCache.release(sb));
            aLambdaS858S0100000_27.invoke();
            return;
        }
        ALambdaS858S0100000_27 aLambdaS858S0100000_272 = new ALambdaS858S0100000_27(noticeCountCombineModel, 214);
        long jLIZ = C2065907wM.LIZ("enable_tab_redpoint_degrade");
        if (jLIZ > 0) {
            BizDegradeStrategy.LIZIZ(jLIZ, "enable_tab_redpoint_degrade", aLambdaS858S0100000_272);
        } else {
            BizDegradeStrategy.LIZJ("enable_tab_redpoint_degrade", aLambdaS858S0100000_272);
        }
    }

    @Override // X.AbstractC1294860jgv
    public final Map<String, String> LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        HashMap map = new HashMap();
        String str = ProfileManager.VERSION;
        map.put("source", ProfileManager.VERSION);
        C1276130jCi.LIZ().getClass();
        map.put("is_new_notice", ProfileManager.VERSION);
        int i = 0;
        map.put("second_tab_type", String.valueOf(0));
        map.put("follow_tab_position", String.valueOf(1));
        if (C1295010jhA.LIZIZ != 0 && C1295010jhA.LIZ > 0) {
            i = 1;
        }
        map.put("need_social_count", String.valueOf(i));
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            if (ContextCompat.checkSelfPermission(AppContextManager.INSTANCE.getApplicationContext(), "android.permission.READ_CONTACTS") != 0) {
                str = "2";
            }
            map.put("address_book_access", str);
        }
        C851220XKr.LIZIZ.LJJ(map);
        return map;
    }

    @Override // X.AbstractC1294860jgv
    public final boolean LJFF(SettingCombineModel settingCombineModel) {
        NoticeCountCombineModel noticeCountModel;
        NoticeList noticeList;
        boolean z;
        boolean zIsEmpty;
        SettingCombineDataModel data;
        if (settingCombineModel != null && (data = settingCombineModel.getData()) != null) {
            noticeCountModel = data.getNoticeCountModel();
        } else {
            noticeCountModel = null;
        }
        if (noticeCountModel != null && (noticeList = noticeCountModel.getNoticeList()) != null && noticeList.status_code == 0) {
            this.LIZ = noticeCountModel;
            if (noticeCountModel != null && noticeCountModel.getHttpCode() == 200) {
                C205075156g.LIZJ(0);
                zIsEmpty = CollectionUtils.isEmpty(noticeCountModel.getNoticeList().getItems());
                LJII(noticeCountModel);
                z = true;
            } else {
                LJII(null);
                z = false;
                zIsEmpty = true;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, "combine_yellow_dot");
            eventMapBuilderNewBuilder.appendParam("is_success", Boolean.valueOf(z));
            eventMapBuilderNewBuilder.appendParam("is_empty", Boolean.valueOf(zIsEmpty));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_follow_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.requestcombine.request.CombinedNoticeCountRequest", "com.ss.android.ugc.aweme.requestcombine.request.CombinedNoticeCountRequest", "logCombineNoticeCount", "(ZZ)V", "0");
            if (noticeCountModel == null || noticeCountModel.getHttpCode() != 200) {
                return false;
            }
            return true;
        }
        LJII(null);
        return false;
    }
}
