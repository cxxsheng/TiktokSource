package com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait;

import X.C0GMD;
import X.C0GMO;
import X.C0GMP;
import X.C2274291DtI;
import android.app.Activity;
import android.content.Intent;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCreatePortraitOnly;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.AICreationLoraPortraitManageParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class LoraMultiPortraitManagerUIComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public LoraMultiPortraitManagerUIComponent$sceneActions$1$3(Object obj) {
        super(1, obj, LoraMultiPortraitManagerUIComponent.class, "enterChoosePhotoPage", "enterChoosePhotoPage(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void invoke(boolean z) {
        ShortVideoContext shortVideoContext;
        String shootWay;
        EditReportModel editReportModel;
        ShortVideoContext shortVideoContext2;
        EditReportModel editReportModel2;
        String enterFrom;
        boolean zIsNightMode;
        String str;
        LoraMultiPortraitManagerUIComponent loraMultiPortraitManagerUIComponent = (LoraMultiPortraitManagerUIComponent) this.receiver;
        AICreationLoraPortraitManageParams aICreationLoraPortraitManageParamsT0 = loraMultiPortraitManagerUIComponent.t0();
        String str2 = "direct_shoot";
        if ((aICreationLoraPortraitManageParamsT0 == null || (shootWay = aICreationLoraPortraitManageParamsT0.e) == null) && ((shortVideoContext = (ShortVideoContext) loraMultiPortraitManagerUIComponent.i.getValue(loraMultiPortraitManagerUIComponent, LoraMultiPortraitManagerUIComponent.l[0])) == null || (editReportModel = shortVideoContext.getEditReportModel()) == null || (shootWay = editReportModel.getShootWay()) == null)) {
            shootWay = "direct_shoot";
        }
        AICreationLoraPortraitManageParams aICreationLoraPortraitManageParamsT02 = loraMultiPortraitManagerUIComponent.t0();
        if ((aICreationLoraPortraitManageParamsT02 != null && (enterFrom = aICreationLoraPortraitManageParamsT02.d) != null) || ((shortVideoContext2 = (ShortVideoContext) loraMultiPortraitManagerUIComponent.i.getValue(loraMultiPortraitManagerUIComponent, LoraMultiPortraitManagerUIComponent.l[0])) != null && (editReportModel2 = shortVideoContext2.getEditReportModel()) != null && (enterFrom = editReportModel2.getEnterFrom()) != null)) {
            str2 = enterFrom;
        }
        Intent intent = C2274291DtI.LJ(loraMultiPortraitManagerUIComponent).getIntent();
        if (intent != null) {
            zIsNightMode = intent.getBooleanExtra("force_dark", TiktokSkinHelper.isNightMode());
        } else {
            zIsNightMode = TiktokSkinHelper.isNightMode();
        }
        Activity activityLJ = C2274291DtI.LJ(loraMultiPortraitManagerUIComponent);
        ShortVideoContext shortVideoContext3 = (ShortVideoContext) loraMultiPortraitManagerUIComponent.i.getValue(loraMultiPortraitManagerUIComponent, LoraMultiPortraitManagerUIComponent.l[0]);
        AICreationLoraPortraitManageParams aICreationLoraPortraitManageParamsT03 = loraMultiPortraitManagerUIComponent.t0();
        if (aICreationLoraPortraitManageParamsT03 != null) {
            str = aICreationLoraPortraitManageParamsT03.g;
        } else {
            str = null;
        }
        new C0GMO(C0GMD.LIZ(activityLJ, shortVideoContext3, null, str, null, str2, 108), new C0GMP(new AICreationLoraCreatePortraitOnly(z, shootWay, (String) null, (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (IAIGCLoraService.Business) (0 == true ? 1 : 0), 120), 0, "create_role", null, zIsNightMode, 10)).LIZ();
    }
}
