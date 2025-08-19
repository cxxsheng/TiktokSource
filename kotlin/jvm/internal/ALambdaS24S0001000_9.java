package kotlin.jvm.internal;

import X.C0GK2;
import X.C0GO3;
import X.C0GOH;
import X.C0GU8;
import X.C2268221DjV;
import X.C2397761Imx;
import X.C411480Fy3;
import X.C418770GNk;
import X.C425440GfT;
import X.C706770RhA;
import X.InterfaceC411460Fy1;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.setting.repository.SecretAccountRepo;
import com.ss.android.ugc.aweme.setting.serverpush.api.PushSettingsApiManager;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS24S0001000_9 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0001000_9(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS24S0001000_9 aLambdaS24S0001000_9, Object obj) {
        C0GU8 it = (C0GU8) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.changeUILoading(aLambdaS24S0001000_9.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS24S0001000_9 aLambdaS24S0001000_9, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setImageTemplateSticker(Boolean.TRUE);
        boolean z = true;
        if (aLambdaS24S0001000_9.i0 <= 1) {
            z = false;
        }
        bizData.setMultiPixelTemplateFollow(z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS24S0001000_9 aLambdaS24S0001000_9, Object obj) {
        C0GOH setState = (C0GOH) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0GOH.LIZ(setState, null, null, null, aLambdaS24S0001000_9.i0, null, null, null, null, 8175);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS24S0001000_9 aLambdaS24S0001000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "draft_play_page");
        creativeMobEvent.appendParam("code", 4);
        creativeMobEvent.appendParam("error_code", aLambdaS24S0001000_9.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS24S0001000_9 aLambdaS24S0001000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "draft_play_page");
        creativeMobEvent.appendParam("code", 5);
        creativeMobEvent.appendParam("error_code", aLambdaS24S0001000_9.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS24S0001000_9 aLambdaS24S0001000_9, Object obj) {
        C0GO3 setState = (C0GO3) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Integer numValueOf = Integer.valueOf(aLambdaS24S0001000_9.i0);
        boolean z = setState.LIZIZ;
        setState.getClass();
        return new C0GO3(numValueOf, z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS24S0001000_9 aLambdaS24S0001000_9, Object obj) {
        C425440GfT setState = (C425440GfT) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C425440GfT.LIZ(setState, null, aLambdaS24S0001000_9.i0, 0, 0, null, null, 61);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS24S0001000_9 aLambdaS24S0001000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("pic_position", aLambdaS24S0001000_9.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS24S0001000_9 aLambdaS24S0001000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("account_type", "lora_finish_notice");
        creativeMobEvent.appendParam("action_type", "click");
        creativeMobEvent.appendParam("create_role_rank", aLambdaS24S0001000_9.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS24S0001000_9 aLambdaS24S0001000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("image_cnt", aLambdaS24S0001000_9.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS24S0001000_9 aLambdaS24S0001000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("role_cnt", aLambdaS24S0001000_9.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS24S0001000_9 aLambdaS24S0001000_9, Object obj) {
        int i;
        C0GK2 stepEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepEndAndReport, "$this$stepEndAndReport");
        stepEndAndReport.param("error_code", aLambdaS24S0001000_9.i0);
        if (aLambdaS24S0001000_9.i0 == 0) {
            i = 0;
        } else {
            i = 1;
        }
        stepEndAndReport.param("status", i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS24S0001000_9 aLambdaS24S0001000_9, Object obj) {
        AigcLivePhotoInfo setAIGCLivePhotoInfo = (AigcLivePhotoInfo) obj;
        Intrinsics.checkNotNullParameter(setAIGCLivePhotoInfo, "$this$setAIGCLivePhotoInfo");
        setAIGCLivePhotoInfo.setTaskStatus(aLambdaS24S0001000_9.i0);
        setAIGCLivePhotoInfo.setSyncToAsync(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS24S0001000_9 aLambdaS24S0001000_9, Object obj) throws Exception {
        Integer it = (Integer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            return PushSettingsApiManager.LJII("sync_bg_to_comment", aLambdaS24S0001000_9.i0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.the.CommentThemeSyncConfig$setSyncBgToCommentTypeAndRequest$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            throw e;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS24S0001000_9 aLambdaS24S0001000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("draft_cnt", aLambdaS24S0001000_9.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS24S0001000_9 aLambdaS24S0001000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("draft_cnt", aLambdaS24S0001000_9.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS24S0001000_9 aLambdaS24S0001000_9, Object obj) {
        C418770GNk setState = (C418770GNk) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C418770GNk.LIZ(setState, null, null, 0L, null, null, null, null, null, null, null, false, false, false, null, null, false, null, null, null, 0, null, false, aLambdaS24S0001000_9.i0, 4194303);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS24S0001000_9 aLambdaS24S0001000_9, Object obj) {
        C418770GNk postState = (C418770GNk) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C418770GNk.LIZ(postState, null, null, 0L, null, null, null, null, null, null, Integer.valueOf(aLambdaS24S0001000_9.i0), false, false, false, null, null, false, null, null, null, 0, null, false, 0, 8388095);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS24S0001000_9 aLambdaS24S0001000_9, Object obj) {
        View container = (View) obj;
        Intrinsics.checkNotNullParameter(container, "container");
        return TuplesKt.to(Integer.valueOf((C706770RhA.LJIIIZ(container.getContext()) - container.getMeasuredWidth()) / 2), Integer.valueOf(aLambdaS24S0001000_9.i0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS24S0001000_9 aLambdaS24S0001000_9, Object obj) {
        C418770GNk postState = (C418770GNk) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C418770GNk.LIZ(postState, null, null, 0L, null, null, null, null, null, null, Integer.valueOf(aLambdaS24S0001000_9.i0), false, false, false, null, null, false, null, null, null, 0, null, false, 0, 8388095);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS24S0001000_9 aLambdaS24S0001000_9, Object obj) {
        String str;
        SecretAccountRepo.SecretAccountRepoBaseResponse secretAccountRepoBaseResponse = (SecretAccountRepo.SecretAccountRepoBaseResponse) obj;
        if (secretAccountRepoBaseResponse != null && secretAccountRepoBaseResponse.status_code == 0) {
            InterfaceC411460Fy1 settingChecker = C2397761Imx.LIZIZ.setSettingChecker();
            String strValueOf = String.valueOf(aLambdaS24S0001000_9.i0);
            BaseResponse.ServerTimeExtra serverTimeExtra = secretAccountRepoBaseResponse.extra;
            if (serverTimeExtra != null) {
                str = serverTimeExtra.logid;
            } else {
                str = null;
            }
            settingChecker.LIZ(new C411480Fy3("secret", strValueOf, str));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS24S0001000_9 aLambdaS24S0001000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        long fileSize = IOUtils.getFileSize(C2268221DjV.LIZ().LIZ().getFileProvider().LIZJ(null));
        creativeMobEvent.appendParam("count", aLambdaS24S0001000_9.i0);
        creativeMobEvent.appendParam("storage_size", fileSize);
        creativeMobEvent.appendParam("enter_from", "draft_box");
        return Unit.INSTANCE;
    }
}
