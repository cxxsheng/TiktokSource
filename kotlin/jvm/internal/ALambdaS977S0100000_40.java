package kotlin.jvm.internal;

import X.AbstractC19892712le;
import X.AnonymousClass1417;
import X.C1341530kuC;
import X.C13QM;
import X.C14FR;
import X.C14IC;
import X.C14ID;
import X.C14KG;
import X.C19893712lo;
import X.C19893912lq;
import X.C19894012lr;
import X.C19918812pr;
import X.C1HOU;
import X.C20187213s3;
import X.C20188513sG;
import X.C20206113v6;
import X.C20234613zh;
import X.C20266114Bk;
import X.C20266714Bq;
import X.C2079207yV;
import X.C2079307yW;
import X.C2264731Dds;
import X.InterfaceC20045313Om;
import X.InterfaceC20137713k4;
import X.RunnableC20132313jC;
import android.content.DialogInterface;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.data.IDetailDataContext;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.OfflineModeCacheVideoManager;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineKevaUtils;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeSettingDialog;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeUIExt;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.feedinsert.OfflineModeFeedInsertManager;
import com.ss.android.ugc.aweme.feed.controller.PlayerControllerV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowPageSkylightComponent;
import com.ss.android.ugc.aweme.feed.plato.business.music.card.MusicCardKeva;
import com.ss.android.ugc.aweme.feed.plato.business.music.card.MusicCardListenLaterFrequencyControl;
import com.ss.android.ugc.aweme.feed.quick.component.digg.icondigg.IconDiggPresenter;
import com.ss.android.ugc.aweme.feed.tag.CommonFeedTagManager;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagView;
import com.ss.android.ugc.aweme.follow.monitor.FollowSkyLightLogger;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.InsertBizType;
import com.ss.android.ugc.aweme.openauthorize.AuthJumpThirdActivity;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.xigua.DownloadXiGuaHelper;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.android.ugc.playerkit.cache.CacheManagerV2;
import com.ss.android.ugc.playerkit.cache.ICacheManager;
import com.ss.ugc.aweme.LabelCandidate;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes36.dex */
public class ALambdaS977S0100000_40 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS977S0100000_40(C20266114Bk c20266114Bk, int i) {
        super(2);
        this.$t = i;
        this.l0 = c20266114Bk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS977S0100000_40(C20266714Bq c20266714Bq, int i) {
        super(2);
        this.$t = i;
        this.l0 = c20266714Bq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS977S0100000_40(OfflineModeUIExt offlineModeUIExt, int i) {
        super(2);
        this.$t = i;
        this.l0 = offlineModeUIExt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS977S0100000_40(FollowPageSkylightComponent followPageSkylightComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = followPageSkylightComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS977S0100000_40(IconDiggPresenter iconDiggPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = iconDiggPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS977S0100000_40(DownloadXiGuaHelper downloadXiGuaHelper, int i) {
        super(2);
        this.$t = i;
        this.l0 = downloadXiGuaHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS977S0100000_40(Function1 function1, Function1<? super Integer, Unit> function12) {
        super(2);
        this.$t = function12;
        this.l0 = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS977S0100000_40(C14IC c14ic, int i) {
        super(2);
        this.$t = i;
        this.l0 = c14ic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS977S0100000_40(InterfaceC20045313Om interfaceC20045313Om, InterfaceC20045313Om<String, C13QM> interfaceC20045313Om2) {
        super(2);
        this.$t = interfaceC20045313Om2;
        this.l0 = interfaceC20045313Om;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS977S0100000_40(PlayerControllerV2 playerControllerV2, int i) {
        super(2);
        this.$t = i;
        this.l0 = playerControllerV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS977S0100000_40(Aweme aweme, int i) {
        super(2);
        this.$t = i;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS977S0100000_40(CommonFeedTagManager commonFeedTagManager, int i) {
        super(2);
        this.$t = i;
        this.l0 = commonFeedTagManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS977S0100000_40(OfflineModeSettingDialog offlineModeSettingDialog, int i) {
        super(2);
        this.$t = i;
        this.l0 = offlineModeSettingDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS977S0100000_40(C14KG c14kg, int i) {
        super(2);
        this.$t = i;
        this.l0 = c14kg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS977S0100000_40(C1HOU c1hou, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1hou;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS977S0100000_40 aLambdaS977S0100000_40, Object obj, Object obj2) {
        C14FR invoke = (C14FR) obj;
        LabelCandidate it = (LabelCandidate) obj2;
        Intrinsics.checkNotNullParameter(invoke, "$this$invoke");
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = (Aweme) aLambdaS977S0100000_40.l0;
        if (aweme != null) {
            aweme.setFeedLabelCandidate(it);
        }
        return invoke.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS977S0100000_40 aLambdaS977S0100000_40, Object obj, Object obj2) {
        C14FR invoke = (C14FR) obj;
        LabelCandidate it = (LabelCandidate) obj2;
        Intrinsics.checkNotNullParameter(invoke, "$this$invoke");
        Intrinsics.checkNotNullParameter(it, "it");
        CommonFeedTagManager ability = (CommonFeedTagManager) aLambdaS977S0100000_40.l0;
        invoke.getClass();
        Intrinsics.checkNotNullParameter(ability, "ability");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS977S0100000_40 aLambdaS977S0100000_40, Object obj, Object obj2) {
        C14FR invoke = (C14FR) obj;
        LabelCandidate it = (LabelCandidate) obj2;
        Intrinsics.checkNotNullParameter(invoke, "$this$invoke");
        Intrinsics.checkNotNullParameter(it, "it");
        invoke.LJFF((CommonFeedTagManager) aLambdaS977S0100000_40.l0, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS977S0100000_40 aLambdaS977S0100000_40, Object obj, Object obj2) {
        C14FR invoke = (C14FR) obj;
        LabelCandidate it = (LabelCandidate) obj2;
        Intrinsics.checkNotNullParameter(invoke, "$this$invoke");
        Intrinsics.checkNotNullParameter(it, "it");
        invoke.LJI((CommonFeedTagManager) aLambdaS977S0100000_40.l0, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS977S0100000_40 aLambdaS977S0100000_40, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((InsertBizType) obj, "<unused var>");
        return Boolean.valueOf(!Intrinsics.areEqual((C14ID) obj2, (C14IC) aLambdaS977S0100000_40.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS977S0100000_40 aLambdaS977S0100000_40, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        ((Function1) aLambdaS977S0100000_40.l0).invoke(AuthJumpThirdActivity.STATUS.FAIL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS977S0100000_40 aLambdaS977S0100000_40, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        ((DownloadXiGuaHelper) aLambdaS977S0100000_40.l0).LIZLLL(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS977S0100000_40 aLambdaS977S0100000_40, Object obj, Object obj2) {
        DialogInterface dialogInterface = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        OfflineModeCacheVideoManager.LIZ().LIZLLL(true);
        PthreadTimer pthreadTimer = C20187213s3.LIZ;
        ((OfflineModeUIExt) aLambdaS977S0100000_40.l0).noAgreeLicense();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS977S0100000_40 aLambdaS977S0100000_40, Object obj, Object obj2) {
        DialogInterface dialogInterface = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        OfflineModeCacheVideoManager.LIZ().LIZLLL(true);
        PthreadTimer pthreadTimer = C20187213s3.LIZ;
        ((OfflineModeUIExt) aLambdaS977S0100000_40.l0).noAgreeLicense();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS977S0100000_40 aLambdaS977S0100000_40, Object obj, Object obj2) {
        AbstractC19892712le abstractC19892712le;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        PlayerControllerV2 playerControllerV2 = (PlayerControllerV2) aLambdaS977S0100000_40.l0;
        if (C19893712lo.LJI) {
            C19893712lo.LJI = false;
            abstractC19892712le = C19893912lq.LJII;
        } else {
            abstractC19892712le = C19894012lr.LJII;
        }
        playerControllerV2.LJJIJLIJ(abstractC19892712le, zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS977S0100000_40 aLambdaS977S0100000_40, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String msg = (String) obj2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1HOU c1hou = (C1HOU) aLambdaS977S0100000_40.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshComponent fail code:");
        sb.append(iIntValue);
        sb.append(" msg:");
        sb.append(msg);
        c1hou.LJIILJJIL(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS977S0100000_40 aLambdaS977S0100000_40, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String message = (String) obj2;
        Intrinsics.checkNotNullParameter(message, "message");
        C1341530kuC c1341530kuCV = ((IconDiggPresenter) aLambdaS977S0100000_40.l0).V();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unDigg callback: ");
        sb.append(zBooleanValue);
        sb.append(", message=");
        sb.append(message);
        C1341530kuC.LIZJ(c1341530kuCV, "IconDiggPresenter", StringBuilderCache.release(sb));
        ((IconDiggPresenter) aLambdaS977S0100000_40.l0).Z(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS977S0100000_40 aLambdaS977S0100000_40, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String message = (String) obj2;
        Intrinsics.checkNotNullParameter(message, "message");
        C1341530kuC c1341530kuCV = ((IconDiggPresenter) aLambdaS977S0100000_40.l0).V();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("digg callback: ");
        sb.append(zBooleanValue);
        sb.append(", message=");
        sb.append(message);
        C1341530kuC.LIZJ(c1341530kuCV, "IconDiggPresenter", StringBuilderCache.release(sb));
        ((IconDiggPresenter) aLambdaS977S0100000_40.l0).Z(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS977S0100000_40 aLambdaS977S0100000_40, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C19918812pr.LIZ.getClass();
        C19918812pr.LIZIZ(0);
        Function1 function1 = (Function1) aLambdaS977S0100000_40.l0;
        if (function1 != null) {
            function1.invoke(0);
        }
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS977S0100000_40 aLambdaS977S0100000_40, Object obj, Object obj2) {
        String cacheKey = (String) obj;
        long jLongValue = ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        C13QM c13qm = (C13QM) ((InterfaceC20045313Om) aLambdaS977S0100000_40.l0).apply(cacheKey);
        long j = c13qm.LIZJ;
        if (j > 0 && c13qm.LIZIZ <= 0 && jLongValue > 0) {
            c13qm.LIZIZ = jLongValue;
        }
        CacheManagerV2.LIZIZ.LIZ(c13qm.LIZ, c13qm.LIZIZ, j, ICacheManager.CacheFrom.Disk);
        return c13qm;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS977S0100000_40 aLambdaS977S0100000_40, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C19918812pr.LIZ.getClass();
        C19918812pr.LIZIZ(-1);
        Function1 function1 = (Function1) aLambdaS977S0100000_40.l0;
        if (function1 != null) {
            function1.invoke(-1);
        }
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS977S0100000_40 aLambdaS977S0100000_40, Object obj, Object obj2) {
        DialogInterface dialogInterface = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        dialogInterface.dismiss();
        ((OfflineModeUIExt) aLambdaS977S0100000_40.l0).refreshVideoList();
        ((Keva) OfflineKevaUtils.LIZIZ.getValue()).storeBoolean("offline_off_first_usr", false);
        OfflineReportEvent.LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS977S0100000_40 aLambdaS977S0100000_40, Object obj, Object obj2) {
        DialogInterface dialogInterface = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        dialogInterface.dismiss();
        ((OfflineModeUIExt) aLambdaS977S0100000_40.l0).refreshVideoList();
        ((Keva) OfflineKevaUtils.LIZIZ.getValue()).storeBoolean("offline_off_first_usr", false);
        OfflineReportEvent.LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS977S0100000_40 aLambdaS977S0100000_40, Object obj, Object obj2) {
        String str;
        C14KG c14kg = (C14KG) obj;
        if (c14kg != null) {
            String str2 = c14kg.LIZJ;
            Boolean bool = Boolean.TRUE;
            EventBusWrapper.post(new C2079207yV(0, bool, str2));
            EventBusWrapper.post(new C2079307yW(c14kg.LIZJ, bool));
        }
        Lazy lazy = MusicCardListenLaterFrequencyControl.LIZ;
        C14KG c14kg2 = (C14KG) aLambdaS977S0100000_40.l0;
        if (c14kg2 == null || (str = c14kg2.LIZJ) == null) {
            str = "";
        }
        if (str.length() > 0) {
            ((CopyOnWriteArraySet) MusicCardListenLaterFrequencyControl.LIZ.getValue()).add(str);
        }
        Lazy lazy2 = MusicCardKeva.LIZ;
        MusicCardKeva.LIZJ(0L, "listen_later_next_show_timestamp");
        MusicCardKeva.LIZJ(0L, "listen_later_last_record_timestamp");
        MusicCardKeva.LIZJ(0, "listen_later_show_not_click_count");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS977S0100000_40 aLambdaS977S0100000_40, Object obj, Object obj2) {
        InterfaceC20137713k4 interfaceC20137713k4LJIIZILJ;
        C20206113v6 c20206113v6LIZJ;
        C20234613zh c20234613zhLIZIZ;
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        boolean z = false;
        if (Math.abs(fFloatValue2) > Math.abs(fFloatValue) && (fFloatValue2 < 0.0f || (interfaceC20137713k4LJIIZILJ = ((FollowPageSkylightComponent) aLambdaS977S0100000_40.l0).LJIIZILJ()) == null || (c20206113v6LIZJ = interfaceC20137713k4LJIIZILJ.LIZJ()) == null || (c20234613zhLIZIZ = c20206113v6LIZJ.LIZIZ()) == null || c20234613zhLIZIZ.getCurIndex() != 0)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS977S0100000_40 aLambdaS977S0100000_40, Object obj, Object obj2) {
        Aweme aweme;
        boolean zLJIILJJIL;
        C14FR invoke = (C14FR) obj;
        LabelCandidate it = (LabelCandidate) obj2;
        Intrinsics.checkNotNullParameter(invoke, "$this$invoke");
        Intrinsics.checkNotNullParameter(it, "it");
        CommonFeedTagManager ability = (CommonFeedTagManager) aLambdaS977S0100000_40.l0;
        invoke.getClass();
        Intrinsics.checkNotNullParameter(ability, "ability");
        VideoItemParams videoItemParamsLIZIZ = ability.LIZIZ();
        String eventType = null;
        if (videoItemParamsLIZIZ != null) {
            aweme = videoItemParamsLIZIZ.getAweme();
        } else {
            aweme = null;
        }
        VideoItemParams videoItemParamsLIZIZ2 = ability.LIZIZ();
        if (videoItemParamsLIZIZ2 != null) {
            eventType = videoItemParamsLIZIZ2.getEventType();
        }
        if (invoke.LJIIL(aweme, eventType, it)) {
            TemplateTagView templateTagViewLJIIJ = invoke.LJIIJ(ability, it);
            if (templateTagViewLJIIJ == null) {
                ability.LJII();
                zLJIILJJIL = false;
            } else {
                zLJIILJJIL = ability.LJIILJJIL(templateTagViewLJIIJ);
                if (zLJIILJJIL) {
                    invoke.LJII(ability, it);
                }
            }
        } else {
            zLJIILJJIL = false;
        }
        return Boolean.valueOf(zLJIILJJIL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS977S0100000_40 aLambdaS977S0100000_40, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String message = (String) obj2;
        Intrinsics.checkNotNullParameter(message, "message");
        C1341530kuC c1341530kuCV = ((C20266714Bq) aLambdaS977S0100000_40.l0).V();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("digg callback: ");
        sb.append(zBooleanValue);
        sb.append(", message=");
        sb.append(message);
        C1341530kuC.LIZJ(c1341530kuCV, "FeedSocialDiggPresenter", StringBuilderCache.release(sb));
        C20266714Bq c20266714Bq = (C20266714Bq) aLambdaS977S0100000_40.l0;
        c20266714Bq.getClass();
        if (C2264731Dds.LIZJ()) {
            View view = c20266714Bq.getQuery().find(R.id.f55).view();
            view.setImportantForAccessibility(1);
            String string = c20266714Bq.getQContext().context().getString(R.string.__res_0x7f110dc8);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
            accessibilityEventObtain.setPackageName(view.getContext().getPackageName());
            accessibilityEventObtain.setClassName(view.getClass().getName());
            accessibilityEventObtain.setSource(view);
            accessibilityEventObtain.getText().add(string);
            view.getParent().requestSendAccessibilityEvent(view, accessibilityEventObtain);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS977S0100000_40 aLambdaS977S0100000_40, Object obj, Object obj2) {
        ((Number) obj).floatValue();
        ((Number) obj2).floatValue();
        AnonymousClass1417 anonymousClass1417 = null;
        if (((FollowPageSkylightComponent) aLambdaS977S0100000_40.l0).isViewValid()) {
            FollowPageSkylightComponent followPageSkylightComponent = (FollowPageSkylightComponent) aLambdaS977S0100000_40.l0;
            if (followPageSkylightComponent.f9921m != null && followPageSkylightComponent.isViewValid()) {
                AnonymousClass1417 anonymousClass14172 = followPageSkylightComponent.f9921m;
                if (anonymousClass14172 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSkyLightHelper");
                    anonymousClass14172 = null;
                }
                anonymousClass14172.LJIJ(true, true);
            } else {
                FollowSkyLightLogger followSkyLightLogger = FollowSkyLightLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("toggleLiveSkyLightBtn return, mSkyLightHelper=");
                AnonymousClass1417 anonymousClass14173 = followPageSkylightComponent.f9921m;
                if (anonymousClass14173 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSkyLightHelper");
                    anonymousClass14173 = null;
                }
                sb.append(anonymousClass14173);
                sb.append(",isViewValid= ");
                sb.append(followPageSkylightComponent.isViewValid());
                String strRelease = StringBuilderCache.release(sb);
                followSkyLightLogger.getClass();
                FollowSkyLightLogger.LIZ(strRelease);
            }
        }
        FollowPageSkylightComponent followPageSkylightComponent2 = (FollowPageSkylightComponent) aLambdaS977S0100000_40.l0;
        AnonymousClass1417 anonymousClass14174 = followPageSkylightComponent2.f9921m;
        if (anonymousClass14174 == null) {
            FollowSkyLightLogger followSkyLightLogger2 = FollowSkyLightLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("toggleLiveSkyLightTopContainer return, mSkyLightHelper=");
            AnonymousClass1417 anonymousClass14175 = followPageSkylightComponent2.f9921m;
            if (anonymousClass14175 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSkyLightHelper");
            } else {
                anonymousClass1417 = anonymousClass14175;
            }
            sb2.append(anonymousClass1417);
            String strRelease2 = StringBuilderCache.release(sb2);
            followSkyLightLogger2.getClass();
            FollowSkyLightLogger.LIZ(strRelease2);
        } else {
            anonymousClass14174.LJIJI(false, true, false, true, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS977S0100000_40 aLambdaS977S0100000_40, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String message = (String) obj2;
        Intrinsics.checkNotNullParameter(message, "message");
        C1341530kuC c1341530kuCV = ((C20266114Bk) aLambdaS977S0100000_40.l0).V();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("digg callback: ");
        sb.append(zBooleanValue);
        sb.append(", message=");
        sb.append(message);
        C1341530kuC.LIZJ(c1341530kuCV, "Story2DiggActionPresent", StringBuilderCache.release(sb));
        C20266114Bk c20266114Bk = (C20266114Bk) aLambdaS977S0100000_40.l0;
        c20266114Bk.getClass();
        if (C2264731Dds.LIZJ()) {
            View view = c20266114Bk.getQuery().find(R.id.f55).view();
            view.setImportantForAccessibility(1);
            String string = c20266114Bk.getQContext().context().getString(R.string.__res_0x7f110dc8);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
            accessibilityEventObtain.setPackageName(view.getContext().getPackageName());
            accessibilityEventObtain.setClassName(view.getClass().getName());
            accessibilityEventObtain.setSource(view);
            accessibilityEventObtain.getText().add(string);
            view.getParent().requestSendAccessibilityEvent(view, accessibilityEventObtain);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS977S0100000_40 aLambdaS977S0100000_40, Object obj, Object obj2) {
        FragmentActivity activity;
        NextLiveData<Boolean> nextLiveData;
        IDetailDataContext iDetailDataContextDataContext;
        DialogInterface dialogInterface = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        dialogInterface.dismiss();
        OfflineReportEvent.LIZJ(1);
        C20187213s3.LIZJ(false);
        IDetailFeedContext<FeedParam> iDetailFeedContext = ((OfflineModeSettingDialog) aLambdaS977S0100000_40.l0).feedDetailContext;
        if (iDetailFeedContext != null) {
            activity = iDetailFeedContext.getActivity();
        } else {
            activity = null;
        }
        DuxToast.showToast(activity, "清除成功", R.drawable.__res_0x7f081516);
        IDetailFeedContext<FeedParam> iDetailFeedContext2 = ((OfflineModeSettingDialog) aLambdaS977S0100000_40.l0).feedDetailContext;
        if (iDetailFeedContext2 != null && (iDetailDataContextDataContext = iDetailFeedContext2.dataContext()) != null) {
            iDetailDataContextDataContext.LLILZLL();
        }
        ((OfflineModeSettingDialog) aLambdaS977S0100000_40.l0).setBtnClearView(false);
        ((OfflineModeSettingDialog) aLambdaS977S0100000_40.l0).updateMemoryInfo(OfflineKevaUtils.LJ());
        ((OfflineModeSettingDialog) aLambdaS977S0100000_40.l0).updateBtnCacheView();
        ConstraintLayout constraintLayout = ((OfflineModeSettingDialog) aLambdaS977S0100000_40.l0).mProgressLayout;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        LinearLayout linearLayout = ((OfflineModeSettingDialog) aLambdaS977S0100000_40.l0).mListLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        OfflineModeFeedInsertManager.LIZLLL().clear();
        Schedulers.io().scheduleDirect(RunnableC20132313jC.a);
        Keva.getRepo("offline_mode_keva").storeBoolean("offline_auto_clean_cache", false);
        C20188513sG settingDialogVM = ((OfflineModeSettingDialog) aLambdaS977S0100000_40.l0).getSettingDialogVM();
        if (settingDialogVM != null && (nextLiveData = settingDialogVM.f) != null) {
            nextLiveData.setValue(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }
}
