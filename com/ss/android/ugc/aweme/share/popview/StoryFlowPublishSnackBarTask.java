package com.ss.android.ugc.aweme.share.popview;

import X.AbstractC19824012aZ;
import X.C112J;
import X.C16EX;
import X.C549160LYx;
import Y.AConsumerS125S0100000_38;
import android.widget.PopupWindow;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.familiar.service.FamiliarStoryFlowService;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.familiar.story.exp.StoryExpService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class StoryFlowPublishSnackBarTask extends AbstractC19824012aZ<PopupWindow> {
    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        Aweme awemeLIZJ;
        AbsActivity absActivityLIZIZ;
        Object objOriginImpl;
        Intrinsics.checkNotNullParameter(context, "context");
        C16EX c16exLIZLLL = PublishSuccessPopViewUtils.LIZLLL();
        if (c16exLIZLLL != null && (awemeLIZJ = PublishSuccessPopViewUtils.LIZJ(c16exLIZLLL)) != null && (absActivityLIZIZ = PublishSuccessPopViewUtils.LIZIZ(context)) != null && !PrivacyPermissionService.LIZIZ.LIZ(awemeLIZJ)) {
            ALog.i("StoryFlowPublishSnackBarTask", "StoryFlowPublishSnackBarTask showPopView call success");
            DuxPopupNotice publishSnackBar = FamiliarStoryFlowService.INSTANCE.getPublishSnackBar(absActivityLIZIZ, awemeLIZJ);
            if (publishSnackBar != null) {
                publishSnackBar.show();
                objOriginImpl = publishSnackBar.originImpl();
            } else {
                objOriginImpl = null;
            }
            if (objOriginImpl instanceof PopupWindow) {
                return objOriginImpl;
            }
        }
        return null;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C16EX c16exLIZLLL = PublishSuccessPopViewUtils.LIZLLL();
        boolean z = false;
        if (c16exLIZLLL == null || !StoryExpService.INSTANCE.isNewStoryListEnable()) {
            return false;
        }
        IExternalService.Companion companion = IExternalService.Companion;
        String str = null;
        if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).modelService().videoPublishEditModelService().isQuickShareToStory(c16exLIZLLL.LIZLLL) || !IExternalService.Companion.getOrDefault$default(companion, null, 1, null).storyService().isHasLandedToFamiliarAfterPublish() || IExternalService.Companion.getOrDefault$default(companion, null, 1, null).storyService().isMateObdRunningOrToShow()) {
            return false;
        }
        CreateBaseAwemeResponse createBaseAwemeResponse = c16exLIZLLL.LJI;
        if (createBaseAwemeResponse != null) {
            str = createBaseAwemeResponse.itemAwemeId;
        }
        String str2 = (String) PopViewManager.LIZLLL("InterestPopViewRegistry");
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2) && Intrinsics.areEqual(str2, str)) {
            z = true;
        }
        return PublishSuccessPopViewUtils.LJIIJ(context, !z, true);
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!FamiliarTabService.INSTANCE.baseService().LLIIL(context.LIZJ())) {
            C549160LYx.LIZ(this, true);
            return;
        }
        C16EX c16exLIZLLL = PublishSuccessPopViewUtils.LIZLLL();
        if (c16exLIZLLL == null) {
            C549160LYx.LIZ(this, true);
            return;
        }
        ALambdaS563S0200000_38 aLambdaS563S0200000_38 = new ALambdaS563S0200000_38(c16exLIZLLL, this, 113);
        ThreadExtensionKt.LIZ(AFLambdaS336S0000000_38.get$arr$(668));
        Observable.just("").delay(1000L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS896S0100000_12((Function0) aLambdaS563S0200000_38, (Function0<Unit>) 801), 142), new AConsumerS125S0100000_38((Function1) new ALambdaS888S0100000_4(aLambdaS563S0200000_38, (Function0<Unit>) 686), 142));
    }
}
