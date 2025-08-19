package com.ss.android.ugc.aweme.requestcombine.request;

import X.AbstractC1294860jgv;
import X.C19512111Fk;
import X.C461700Hwr;
import X.InterfaceC5696023v;
import X.InterfaceC5697023w;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.profile.model.NeedPointStruct;
import com.ss.android.ugc.aweme.profile.model.YellowPointResponse;
import com.ss.android.ugc.aweme.requestcombine.model.BaseCombineMode;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineDataModel;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineModel;
import com.ss.android.ugc.aweme.requestcombine.model.YellowPointCombineModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class CombineYellowPointRequest extends AbstractC1294860jgv {
    public BaseCombineMode LIZ;

    @Override // X.AbstractC1294860jgv
    public final void LJ(Lego.RequestTransaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
    }

    @Override // X.AbstractC1294860jgv
    public final BaseCombineMode LIZLLL() {
        return this.LIZ;
    }

    @Override // X.AbstractC1294860jgv
    public final String LIZIZ() {
        if (AccountProxyService.userService().isLogin()) {
            return "/aweme/v1/user/yellow_point/";
        }
        return null;
    }

    @Override // X.AbstractC1294860jgv
    public final SettingCombineModel LJI(SettingCombineModel settingModel) {
        YellowPointCombineModel yellowPointModel;
        Intrinsics.checkNotNullParameter(settingModel, "settingModel");
        if (!C461700Hwr.LIZJ()) {
            return settingModel;
        }
        SettingCombineDataModel data = settingModel.getData();
        if (data != null) {
            yellowPointModel = data.getYellowPointModel();
        } else {
            yellowPointModel = null;
        }
        return new SettingCombineModel(new SettingCombineDataModel(null, null, null, null, null, null, null, null, null, null, null, null, null, yellowPointModel, null, null, null, null, null, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.023x] */
    @Override // X.AbstractC1294860jgv
    public final boolean LJFF(SettingCombineModel settingCombineModel) {
        YellowPointCombineModel yellowPointModel;
        YellowPointResponse yellowPoint;
        YellowPointResponse yellowPoint2;
        SettingCombineDataModel data;
        List<NeedPointStruct> needPoints = null;
        if (settingCombineModel != null && (data = settingCombineModel.getData()) != null) {
            yellowPointModel = data.getYellowPointModel();
        } else {
            yellowPointModel = null;
        }
        if (yellowPointModel == null || (yellowPoint = yellowPointModel.getYellowPoint()) == null || yellowPoint.status_code != 0) {
            return false;
        }
        this.LIZ = yellowPointModel;
        if (yellowPointModel != null && yellowPointModel.getHttpCode() == 200) {
            InterfaceC5697023w profileYellowPointUtils = C19512111Fk.LIZIZ.getProfileYellowPointUtils();
            if (yellowPointModel != null && (yellowPoint2 = yellowPointModel.getYellowPoint()) != null) {
                needPoints = yellowPoint2.getNeedPoints();
            }
            profileYellowPointUtils.LIZ(needPoints, new InterfaceC5696023v() { // from class: X.023x
                @Override // X.InterfaceC5696023v
                public final void LIZ() {
                    EventBusWrapper.post(new Object() { // from class: X.023y
                    });
                }
            });
            return true;
        }
        return false;
    }
}
