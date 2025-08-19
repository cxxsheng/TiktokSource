package kotlin.jvm.internal;

import X.C0LXO;
import X.C0LXR;
import X.C0M9E;
import X.C1350530l8i;
import X.C1722330uoO;
import X.C1723450uqC;
import X.C1745020vOz;
import X.C1754620veT;
import X.C1754720ved;
import X.C1838840xqJ;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C547220LRl;
import X.C560100LrB;
import X.C561310Lt8;
import X.C576240Mc7;
import X.C576590Mcg;
import X.InterfaceC576170Mc0;
import Y.AConsumerS100S0100000_13;
import android.app.Activity;
import androidx.core.view.MotionEventCompat;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.creativex.mediaimport.repository.api.IMediaItem;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import com.ss.android.ugc.aweme.commerce.sdk.share.view.MallDrainageLynxDialog;
import com.ss.android.ugc.aweme.commerce.sdk.share.view.ShareShoppingLynxDialog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.ecommerce.im.choosemedia.ECommerceIMMediaChooseActivity;
import com.ss.android.ugc.aweme.ecommerce.im.choosemedia.ECommerceImChooseMediaMobHelper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.touch.MFMsgReachComponent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupmuteguide.GroupMuteGuideCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.lightinteractivereply.CommentContentCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.lightinteractivereply.CommentContentState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.MessageTipsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.MessageTipsState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.group.GroupMuteGuideViewHolder;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeSettingViewModel;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.ChatWallpaperHelper;
import com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository;
import com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMWallpaperConfigSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.qrcode.data.QRStyleModel;
import com.ss.android.ugc.aweme.qrcode.userqr.vm.QRStyleManager;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes6.dex */
public class ALambdaS138S1100000_13 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1100000_13(C576590Mcg c576590Mcg, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c576590Mcg;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1100000_13(Activity activity, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = activity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1100000_13(ECommerceIMMediaChooseActivity eCommerceIMMediaChooseActivity, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCommerceIMMediaChooseActivity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1100000_13(MessageTipsCellLogic messageTipsCellLogic, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = messageTipsCellLogic;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1100000_13(ChatThemeSettingViewModel chatThemeSettingViewModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = chatThemeSettingViewModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS138S1100000_13(SegmentRepository segmentRepository, SegmentRepository<DataType> segmentRepository2, String str) {
        super(1);
        this.$t = str;
        this.l1 = segmentRepository;
        this.s0 = segmentRepository2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1100000_13(GroupNoticeContent groupNoticeContent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = groupNoticeContent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1100000_13(SystemContent systemContent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = systemContent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1100000_13(String str, C576240Mc7 c576240Mc7, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c576240Mc7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1100000_13(String str, GroupMuteGuideCellUI groupMuteGuideCellUI, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = groupMuteGuideCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1100000_13(String str, CommentContentCellLogic commentContentCellLogic, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = commentContentCellLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1100000_13(String str, GroupMuteGuideViewHolder groupMuteGuideViewHolder, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = groupMuteGuideViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1100000_13(String str, SessionInfo sessionInfo, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = sessionInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS138S1100000_13(String str, String str2, Ref.ObjectRef<Disposable> objectRef) {
        super(1);
        this.$t = objectRef;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS138S1100000_13(Function1 function1, Function1<? super Throwable, Unit> function12, String str) {
        super(1);
        this.$t = str;
        this.l1 = function1;
        this.s0 = function12;
    }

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
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS138S1100000_13 aLambdaS138S1100000_13, Object obj) {
        PickerRepository pickerRepository = (PickerRepository) aLambdaS138S1100000_13.l1;
        pickerRepository.LJIIJJI = (SegmentRepository) obj;
        pickerRepository.LJI = aLambdaS138S1100000_13.s0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS138S1100000_13 aLambdaS138S1100000_13, Object obj) {
        CommentContentState setState = (CommentContentState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new CommentContentState(aLambdaS138S1100000_13.s0, Boolean.valueOf(((CommentContentCellLogic) aLambdaS138S1100000_13.l1).isSelfMessage()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS138S1100000_13 aLambdaS138S1100000_13, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        SegmentRepository segmentRepository = (SegmentRepository) aLambdaS138S1100000_13.l1;
        segmentRepository.LJIJJ = jLongValue;
        segmentRepository.LJI = aLambdaS138S1100000_13.s0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS138S1100000_13 aLambdaS138S1100000_13, Object obj) {
        PublishSubject<C0LXR> publishSubject = C0LXO.LIZ;
        C0LXO.LIZ.onNext(new C0LXR((QRStyleModel) aLambdaS138S1100000_13.l1, aLambdaS138S1100000_13.s0));
        QRStyleManager.LJ((QRStyleModel) aLambdaS138S1100000_13.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS138S1100000_13 aLambdaS138S1100000_13, Object obj) {
        return ((MFMsgReachComponent) aLambdaS138S1100000_13.l1).LLFZ(aLambdaS138S1100000_13.s0, "recoverCache", ((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS138S1100000_13 aLambdaS138S1100000_13, Object obj) {
        DuxPopupNotice it = (DuxPopupNotice) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SmartRouter.buildRoute((Activity) aLambdaS138S1100000_13.l1, aLambdaS138S1100000_13.s0).open();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dihuo_snackbar_click_jump", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.lowmau.LowMauUserMobHelper", "com.bytedance.android.ug.expore.lowmau.LowMauUserMobHelper", "mobSnackBarClick", "(Ljava/lang/String;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS138S1100000_13 aLambdaS138S1100000_13, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (C0M9E.LIZLLL((IMediaItem) aLambdaS138S1100000_13.l1)) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "image";
        }
        creativeMobEvent.appendParam("mediaType", str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((IMediaItem) aLambdaS138S1100000_13.l1).getPath());
        sb.append(':');
        sb.append(aLambdaS138S1100000_13.s0);
        creativeMobEvent.appendParam("mediaPath", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS138S1100000_13 aLambdaS138S1100000_13, Object obj) {
        String str;
        SystemContent.Key[] template = ((GroupNoticeContent) aLambdaS138S1100000_13.l1).getTemplate();
        if (template != null) {
            String str2 = aLambdaS138S1100000_13.s0;
            for (SystemContent.Key key : template) {
                Map<String, String> extra = key.getExtra();
                if (extra != null && (str = extra.get("event_name")) != null && StringExtKt.isNotNullOrEmpty(str)) {
                    C1854550yFe.LLIFFJFJJ(str, str2, "show");
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS138S1100000_13 aLambdaS138S1100000_13, Object obj) {
        String str;
        SystemContent.Key[] template = ((SystemContent) aLambdaS138S1100000_13.l1).getTemplate();
        if (template != null) {
            String str2 = aLambdaS138S1100000_13.s0;
            for (SystemContent.Key key : template) {
                Map<String, String> extra = key.getExtra();
                if (extra != null && (str = extra.get("event_name")) != null && StringExtKt.isNotNullOrEmpty(str)) {
                    C1854550yFe.LLIFFJFJJ(str, str2, "show");
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS138S1100000_13 aLambdaS138S1100000_13, Object obj) {
        MessageTipsState setState = (MessageTipsState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        int iLJFF = C1722330uoO.LJFF(((MessageTipsCellLogic) aLambdaS138S1100000_13.l1).getContext(), ((MessageTipsCellLogic) aLambdaS138S1100000_13.l1).getSessionInfo());
        return new MessageTipsState(aLambdaS138S1100000_13.s0, 12.0f, Integer.valueOf(iLJFF), true, ((MessageTipsCellLogic) aLambdaS138S1100000_13.l1).isSelfMessage());
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS138S1100000_13 aLambdaS138S1100000_13, Object obj) {
        MessageTipsState setState = (MessageTipsState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        int iLJFF = C1722330uoO.LJFF(((MessageTipsCellLogic) aLambdaS138S1100000_13.l1).getContext(), ((MessageTipsCellLogic) aLambdaS138S1100000_13.l1).getSessionInfo());
        return new MessageTipsState(aLambdaS138S1100000_13.s0, 12.0f, Integer.valueOf(iLJFF), true, ((MessageTipsCellLogic) aLambdaS138S1100000_13.l1).isSelfMessage());
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS138S1100000_13 aLambdaS138S1100000_13, Object obj) {
        String string;
        Message currentMsg;
        String str = aLambdaS138S1100000_13.s0;
        InterfaceC576170Mc0 interfaceC576170Mc0 = ((C576240Mc7) aLambdaS138S1100000_13.l1).e;
        if (interfaceC576170Mc0 != null && (currentMsg = interfaceC576170Mc0.getCurrentMsg()) != null) {
            string = Long.valueOf(currentMsg.getRefMsgId()).toString();
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(str, string)) {
            IMLog2.LJIIJ(IMModuleTag.PETAI, "wwwww textSireCell get pet ai name success", null);
            ((C576240Mc7) aLambdaS138S1100000_13.l1).LJIJJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS138S1100000_13 aLambdaS138S1100000_13, Object obj) {
        String str;
        SystemContent.Key[] template = ((GroupNoticeContent) aLambdaS138S1100000_13.l1).getTemplate();
        if (template != null) {
            String str2 = aLambdaS138S1100000_13.s0;
            for (SystemContent.Key key : template) {
                Map<String, String> extra = key.getExtra();
                if (extra != null && (str = extra.get("event_name")) != null && StringExtKt.isNotNullOrEmpty(str)) {
                    C1854550yFe.LLIFFJFJJ(str, str2, "show");
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS138S1100000_13 aLambdaS138S1100000_13, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (((MediaModel) aLambdaS138S1100000_13.l1).isVideoType()) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "image";
        }
        creativeMobEvent.appendParam("mediaType", str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((MediaModel) aLambdaS138S1100000_13.l1).getFileLocalUriPath());
        sb.append(':');
        sb.append(aLambdaS138S1100000_13.s0);
        creativeMobEvent.appendParam("mediaPath", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS138S1100000_13 aLambdaS138S1100000_13, Object obj) {
        String str;
        SystemContent.Key[] template = ((SystemContent) aLambdaS138S1100000_13.l1).getTemplate();
        if (template != null) {
            String str2 = aLambdaS138S1100000_13.s0;
            for (SystemContent.Key key : template) {
                Map<String, String> extra = key.getExtra();
                if (extra != null && (str = extra.get("event_name")) != null && StringExtKt.isNotNullOrEmpty(str)) {
                    C1854550yFe.LLIFFJFJJ(str, str2, "show");
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS138S1100000_13 aLambdaS138S1100000_13, Object obj) {
        C547220LRl c547220LRl = (C547220LRl) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch success: ");
        sb.append(c547220LRl.LIZ);
        IMLog.i(StringBuilderCache.release(sb));
        ((ChatThemeSettingViewModel) aLambdaS138S1100000_13.l1).d.setValue(c547220LRl);
        ((ChatThemeSettingViewModel) aLambdaS138S1100000_13.l1).cl1(aLambdaS138S1100000_13.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS138S1100000_13 aLambdaS138S1100000_13, Object obj) {
        Throwable th = (Throwable) obj;
        Function1 function1 = (Function1) aLambdaS138S1100000_13.l1;
        if (function1 != null) {
            Intrinsics.checkNotNull(th);
            function1.invoke(th);
        }
        C561310Lt8 c561310Lt8 = C561310Lt8.LIZIZ;
        String str = aLambdaS138S1100000_13.s0;
        c561310Lt8.getClass();
        C561310Lt8.LIZIZ(str, -1L, false);
        IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "requestGroupDynamicConfig fail", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS138S1100000_13 aLambdaS138S1100000_13, Object obj) {
        String clickFrom = (String) obj;
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        ((MallDrainageLynxDialog) aLambdaS138S1100000_13.l1).reportClickEvent(clickFrom);
        ((MallDrainageLynxDialog) aLambdaS138S1100000_13.l1).unbindLynxDialog();
        MallDrainageLynxDialog mallDrainageLynxDialog = (MallDrainageLynxDialog) aLambdaS138S1100000_13.l1;
        C1350530l8i.LIZIZ("cross", mallDrainageLynxDialog.schema, aLambdaS138S1100000_13.s0, mallDrainageLynxDialog.type, null, "close");
        ((MallDrainageLynxDialog) aLambdaS138S1100000_13.l1).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS138S1100000_13 aLambdaS138S1100000_13, Object obj) {
        String clickFrom = (String) obj;
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        ((ShareShoppingLynxDialog) aLambdaS138S1100000_13.l1).unbindLynxDialog();
        ((ShareShoppingLynxDialog) aLambdaS138S1100000_13.l1).reportClickEvent(clickFrom);
        ShareShoppingLynxDialog shareShoppingLynxDialog = (ShareShoppingLynxDialog) aLambdaS138S1100000_13.l1;
        C1350530l8i.LIZIZ("cross", shareShoppingLynxDialog.schema, aLambdaS138S1100000_13.s0, shareShoppingLynxDialog.type, null, "close");
        ((ShareShoppingLynxDialog) aLambdaS138S1100000_13.l1).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS138S1100000_13 aLambdaS138S1100000_13, Object obj) {
        String clickFrom = (String) obj;
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        ((ShareShoppingLynxDialog) aLambdaS138S1100000_13.l1).unbindLynxDialog();
        ShareShoppingLynxDialog shareShoppingLynxDialog = (ShareShoppingLynxDialog) aLambdaS138S1100000_13.l1;
        C1350530l8i.LIZIZ("go", shareShoppingLynxDialog.schema, aLambdaS138S1100000_13.s0, shareShoppingLynxDialog.type, null, "open");
        ((ShareShoppingLynxDialog) aLambdaS138S1100000_13.l1).reportClickEvent(clickFrom);
        ((ShareShoppingLynxDialog) aLambdaS138S1100000_13.l1).goToAnchorV3(clickFrom);
        ((ShareShoppingLynxDialog) aLambdaS138S1100000_13.l1).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS138S1100000_13 aLambdaS138S1100000_13, Object obj) {
        ((Number) obj).intValue();
        ECommerceIMMediaChooseActivity eCommerceIMMediaChooseActivity = (ECommerceIMMediaChooseActivity) aLambdaS138S1100000_13.l1;
        CreativeStyleToastFactory.LIZJ(eCommerceIMMediaChooseActivity, eCommerceIMMediaChooseActivity.getResources().getString(R.string.__res_0x7f115b92));
        ECommerceImChooseMediaMobHelper.LIZ(aLambdaS138S1100000_13.s0, "最少选择 1 个素材");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$17(kotlin.jvm.internal.ALambdaS138S1100000_13 r5, java.lang.Object r6) {
        /*
            com.ss.android.ugc.aweme.im.service.model.IMUser r6 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r6
            r2 = 0
            if (r6 == 0) goto L4a
            java.lang.String r1 = r6.getUid()
        L9:
            boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r1)
            if (r0 == 0) goto L37
            java.lang.Object r0 = r5.l1
            X.0Mcg r0 = (X.C576590Mcg) r0
            com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint r0 = r0.g
            if (r0 == 0) goto L35
            java.lang.String r0 = r0.getRefMsgUid()
        L1b:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L37
            java.lang.Object r0 = r5.l1
            X.0Mcg r0 = (X.C576590Mcg) r0
            com.facebook.drawee.view.SimpleDraweeView r1 = r0.l
            if (r6 == 0) goto L2d
            com.ss.android.ugc.aweme.base.model.UrlModel r2 = r6.getAvatarThumb()
        L2d:
            java.lang.String r0 = r5.s0
            com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper.LIZ(r1, r2, r0)
        L32:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L35:
            r0 = r2
            goto L1b
        L37:
            com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper r4 = com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper.LIZ
            java.lang.Object r0 = r5.l1
            X.0Mcg r0 = (X.C576590Mcg) r0
            com.facebook.drawee.view.SimpleDraweeView r3 = r0.l
            java.lang.String r2 = r5.s0
            r1 = -1
            r0 = -1
            r4.getClass()
            com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper.LJI(r3, r2, r1, r0)
            goto L32
        L4a:
            r1 = r2
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS138S1100000_13.invoke$17(kotlin.jvm.internal.ALambdaS138S1100000_13, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS138S1100000_13 aLambdaS138S1100000_13, Object obj) {
        String uid;
        String str;
        IMUser singleChatFromUser;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("continued_chat_type", aLambdaS138S1100000_13.s0);
        c1849320y7D.LJJIFFI("notice_type", aLambdaS138S1100000_13.s0);
        c1849320y7D.LJJIFFI("params_for_special", "douyin_social_game");
        SessionInfo sessionInfo = (SessionInfo) aLambdaS138S1100000_13.l1;
        String conversationId = null;
        if (sessionInfo != null && (singleChatFromUser = sessionInfo.getSingleChatFromUser()) != null) {
            uid = singleChatFromUser.getUid();
        } else {
            uid = null;
        }
        c1849320y7D.LJJIFFI("to_user_id", uid);
        SessionInfo sessionInfo2 = (SessionInfo) aLambdaS138S1100000_13.l1;
        if (sessionInfo2 != null && sessionInfo2.isGroupChat()) {
            str = "group";
        } else {
            str = "private";
        }
        c1849320y7D.LJJIFFI("chat_type", str);
        SessionInfo sessionInfo3 = (SessionInfo) aLambdaS138S1100000_13.l1;
        if (sessionInfo3 != null) {
            conversationId = sessionInfo3.getConversationId();
        }
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("show_type", "card");
        C1866710yZG.LJFF("continued_chat_notice_show", c1849320y7D.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS138S1100000_13 aLambdaS138S1100000_13, Object obj) {
        IMLog.LIZIZ("ChatWallpaperHelper", "shareCardClick success");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(((ChatWallpaperHelper) aLambdaS138S1100000_13.l1).LIZIZ);
        if (conversationLJII != null && !ConversationExtKt.LLLIIIL(conversationLJII)) {
            ((CompositeDisposable) ((ChatWallpaperHelper) aLambdaS138S1100000_13.l1).LJIILIIL.getValue()).add(Observable.just(aLambdaS138S1100000_13.s0).delay(IMWallpaperConfigSetting.LIZ().LIZ(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13((ChatWallpaperHelper) aLambdaS138S1100000_13.l1, 446), 64), new AConsumerS100S0100000_13((Function1) AFLambdaS367S0000000_13.get$arr$(135), 64)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS138S1100000_13 aLambdaS138S1100000_13, Object obj) {
        IMLog.LIZIZ("ChatWallpaperHelper", "shareMsgClick success");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(((ChatWallpaperHelper) aLambdaS138S1100000_13.l1).LIZIZ);
        if (conversationLJII != null && !ConversationExtKt.LLLIIIL(conversationLJII)) {
            ((CompositeDisposable) ((ChatWallpaperHelper) aLambdaS138S1100000_13.l1).LJIILIIL.getValue()).add(Observable.just(aLambdaS138S1100000_13.s0).delay(IMWallpaperConfigSetting.LIZ().LIZ(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13((ChatWallpaperHelper) aLambdaS138S1100000_13.l1, 447), 64), new AConsumerS100S0100000_13((Function1) AFLambdaS367S0000000_13.get$arr$(137), 64)));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS138S1100000_13 r5, java.lang.Object r6) {
        /*
            java.lang.Integer r6 = (java.lang.Integer) r6
            java.lang.String r2 = "0"
            if (r6 == 0) goto L70
            int r1 = r6.intValue()
            r0 = -1
            if (r1 != r0) goto L61
            java.lang.String r0 = "forest not init"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
        L13:
            java.lang.Object r4 = r0.getFirst()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r3 = r0.getSecond()
            java.lang.String r3 = (java.lang.String) r3
            com.bytedance.caijing.sdk.infra.base.api.alog.ALogService r2 = com.ss.android.ugc.aweme.cjpay.helper.CJHelper.LIZJ()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "yuefu preload result code is "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", msg is "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "CreditPayTemplatePreload"
            r2.i(r0, r1)
            java.lang.String r1 = r5.s0
            java.lang.String r0 = "mainUrl"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "result"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.util.Map<java.lang.String, java.lang.String> r0 = X.C560100LrB.LIZ
            r0.put(r1, r4)
            java.lang.Object r0 = r5.l1
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            T r0 = r0.element
            io.reactivex.disposables.Disposable r0 = (io.reactivex.disposables.Disposable) r0
            if (r0 == 0) goto L5e
            r0.dispose()
        L5e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L61:
            int r0 = r6.intValue()
            if (r0 != 0) goto L70
            java.lang.String r1 = "1"
            java.lang.String r0 = ""
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            goto L13
        L70:
            java.lang.String r0 = "unknown case"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS138S1100000_13.invoke$3(kotlin.jvm.internal.ALambdaS138S1100000_13, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS138S1100000_13 aLambdaS138S1100000_13, Object obj) {
        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("yuefu preload result is error, msg is ");
        String message = ((Throwable) obj).getMessage();
        if (message == null) {
            message = "";
        }
        sb.append(message);
        aLogServiceLIZJ.i("CreditPayTemplatePreload", StringBuilderCache.release(sb));
        String mainUrl = aLambdaS138S1100000_13.s0;
        Intrinsics.checkNotNullParameter(mainUrl, "mainUrl");
        C560100LrB.LIZ.put(mainUrl, "0");
        Disposable disposable = (Disposable) ((Ref.ObjectRef) aLambdaS138S1100000_13.l1).element;
        if (disposable != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS138S1100000_13 aLambdaS138S1100000_13, Object obj) {
        boolean z;
        String str;
        String conversationId;
        final boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(aLambdaS138S1100000_13.s0);
        boolean z2 = true;
        if (conversationLJII != null && !conversationLJII.isMember()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1745020vOz.LJII(((GroupMuteGuideCellUI) aLambdaS138S1100000_13.l1).getMuteLayout().getContext(), R.string.__res_0x7f11488a, 0, 12);
        } else if (C1838840xqJ.LIZIZ.LIZJ().LJII(conversationLJII)) {
            C1745020vOz.LJII(((GroupMuteGuideCellUI) aLambdaS138S1100000_13.l1).getMuteLayout().getContext(), R.string.__res_0x7f1140b0, 0, 12);
        } else if (conversationLJII != null && conversationLJII.isDissolved()) {
            C1745020vOz.LJII(((GroupMuteGuideCellUI) aLambdaS138S1100000_13.l1).getMuteLayout().getContext(), R.string.__res_0x7f114133, 0, 12);
        } else {
            final GroupMuteGuideCellUI groupMuteGuideCellUI = (GroupMuteGuideCellUI) aLambdaS138S1100000_13.l1;
            IRequestListener<Conversation> iRequestListener = new IRequestListener<Conversation>() { // from class: X.0MWC
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    CrashlyticsWrapper.log("GroupMuteGuideCellHolder", "GroupMuteGuide set mute fail");
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation) {
                    groupMuteGuideCellUI.getMuteLayout().setIsChecked(zBooleanValue);
                }
            };
            if (conversationLJII != null) {
                String conversationId2 = conversationLJII.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                C1754620veT.LIZ(conversationId2).LJ(zBooleanValue, iRequestListener);
            }
            if (zBooleanValue) {
                str = "on";
            } else {
                str = "off";
            }
            new C1854550yFe();
            if (conversationLJII == null || (conversationId = conversationLJII.getConversationId()) == null) {
                conversationId = "";
            }
            C1854550yFe.LLILLJJLI(conversationId, "group", str, "chat_mute_click", "chat", "", ConversationExtKt.LJJJLZIJ(conversationLJII), new HashMap());
            return Boolean.valueOf(z2);
        }
        z2 = false;
        return Boolean.valueOf(z2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS138S1100000_13 aLambdaS138S1100000_13, Object obj) {
        boolean z;
        String str;
        String conversationId;
        String conversationId2;
        final boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(aLambdaS138S1100000_13.s0);
        boolean z2 = true;
        if (conversationLJII != null && !conversationLJII.isMember()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1745020vOz.LJII(((GroupMuteGuideViewHolder) aLambdaS138S1100000_13.l1).p4().getContext(), R.string.__res_0x7f11488a, 0, 12);
        } else if (C1838840xqJ.LIZIZ.LIZJ().LJII(conversationLJII)) {
            C1745020vOz.LJII(((GroupMuteGuideViewHolder) aLambdaS138S1100000_13.l1).p4().getContext(), R.string.__res_0x7f1140b0, 0, 12);
        } else if (conversationLJII != null && conversationLJII.isDissolved()) {
            C1745020vOz.LJII(((GroupMuteGuideViewHolder) aLambdaS138S1100000_13.l1).p4().getContext(), R.string.__res_0x7f114133, 0, 12);
        } else {
            final GroupMuteGuideViewHolder groupMuteGuideViewHolder = (GroupMuteGuideViewHolder) aLambdaS138S1100000_13.l1;
            IRequestListener<Conversation> iRequestListener = new IRequestListener<Conversation>() { // from class: X.0MWD
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    CrashlyticsWrapper.log("GroupMuteGuideViewHolder", "GroupMuteGuide set mute fail");
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation) {
                    groupMuteGuideViewHolder.p4().setIsChecked(zBooleanValue);
                }
            };
            if (conversationLJII != null) {
                String conversationId3 = conversationLJII.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId3, "getConversationId(...)");
                C1754620veT.LIZ(conversationId3).LJ(zBooleanValue, iRequestListener);
            }
            if (zBooleanValue) {
                str = "on";
            } else {
                str = "off";
            }
            String str2 = "";
            if (ImAbNewReportV2Experiment.LIZ()) {
                if (conversationLJII != null && (conversationId2 = conversationLJII.getConversationId()) != null) {
                    str2 = conversationId2;
                }
                C1754720ved c1754720ved = new C1754720ved(str2);
                c1754720ved.LJII();
                c1754720ved.LIZJ("to_status", str);
                c1754720ved.report();
            } else {
                new C1854550yFe();
                if (conversationLJII != null && (conversationId = conversationLJII.getConversationId()) != null) {
                    str2 = conversationId;
                }
                C1854550yFe.LLILLJJLI(str2, "group", str, "chat_mute_click", "chat", "", ConversationExtKt.LJJJLZIJ(conversationLJII), new HashMap());
            }
            return Boolean.valueOf(z2);
        }
        z2 = false;
        return Boolean.valueOf(z2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1100000_13(ShareShoppingLynxDialog shareShoppingLynxDialog, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = shareShoppingLynxDialog;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1100000_13(ChatWallpaperHelper chatWallpaperHelper, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = chatWallpaperHelper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1100000_13(PickerRepository pickerRepository, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = pickerRepository;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1100000_13(IMediaItem iMediaItem, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = iMediaItem;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1100000_13(MediaModel mediaModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = mediaModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1100000_13(MFMsgReachComponent mFMsgReachComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = mFMsgReachComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1100000_13(MallDrainageLynxDialog mallDrainageLynxDialog, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = mallDrainageLynxDialog;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1100000_13(QRStyleModel qRStyleModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = qRStyleModel;
        this.s0 = str;
    }
}
