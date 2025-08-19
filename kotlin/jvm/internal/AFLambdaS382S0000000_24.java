package kotlin.jvm.internal;

import X.AbstractC1058070dX0;
import X.AbstractC1069140dor;
import X.C1032240crL;
import X.C1032260crN;
import X.C1034590cv8;
import X.C1036270cxq;
import X.C1037750d0E;
import X.C1037770d0G;
import X.C1037920d0V;
import X.C1040170d48;
import X.C1040210d4C;
import X.C1042140d7J;
import X.C1042430d7m;
import X.C1046810dEq;
import X.C1048200dH5;
import X.C1048250dHA;
import X.C1050070dK6;
import X.C1053070dOw;
import X.C1053110dP0;
import X.C1053810dQ8;
import X.C1055090dSC;
import X.C1056810dUy;
import X.C1057430dVy;
import X.C1057440dVz;
import X.C1058860dYH;
import X.C1059610dZU;
import X.C1060170daO;
import X.C1060720dbH;
import X.C1063050df2;
import X.C1063060df3;
import X.C1063160dfD;
import X.C1063290dfQ;
import X.C1063430dfe;
import X.C1063530dfo;
import X.C1063740dg9;
import X.C1063850dgK;
import X.C1086920eHX;
import X.C1091340eOf;
import X.C1091350eOg;
import X.C1091390eOk;
import X.C1093390eRy;
import X.C1289380jY5;
import X.C146D;
import X.C1615920s2l;
import X.C19353610gt;
import X.C2082707z4;
import X.InterfaceC1050200dKJ;
import X.InterfaceC1052210dNY;
import X.InterfaceC1071980dtR;
import X.InterfaceC1074930dyC;
import X.InterfaceC1403770mWa;
import X.InterfaceC549240LZf;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECALogService;
import com.bytedance.android.gamecp.host_api.service.hybrid.GamecpSubscriberJsEvent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotosFlowPageOpenOpt3AB;
import com.bytedance.ies.ugc.aweme.photos.detail.slides.utils.SlidesUtils;
import com.bytedance.ies.ugc.aweme.slides.minidetail.widget.AnchorStyleHelper;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPlayEntranceOptConfig;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CmtListImageProgressiveExp;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat.mention2group.ButtonState;
import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import com.ss.android.ugc.aweme.comment.model.ImageSource;
import com.ss.android.ugc.aweme.comment.model.TranslateStatus;
import com.ss.android.ugc.aweme.comment.model.WatermarkResponse;
import com.ss.android.ugc.aweme.comment.ui.page.watermark.CommentWatermarkHelper;
import com.ss.android.ugc.aweme.commerce.model.CommerceBaseResponse;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumDetailAutoPlay;
import com.ss.android.ugc.aweme.experiment.CommentPreviewEditSettings;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnShowResult;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPConfigSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPInteractiveSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPShareSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.LPPConfigManager;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.repo.LPPConfigTipsRepo;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.biz.JxChapterLabelTransform;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.keyboard.KeyboardFragment;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.composer.feature.album.AlbumColor;
import com.ss.android.ugc.aweme.services.composer.feature.album.FeatureAlbumDSL;
import com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbumDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.FeatureEditorToolbarDSL;
import com.ss.android.ugc.aweme.share.improve.action.DislikeAction;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.panelv2.base.DefaultChannel;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.videoshop.utils.GlobalHandler;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class AFLambdaS382S0000000_24 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(138);
    public final int $t;

    public static AFLambdaS382S0000000_24 get$arr$(int i) {
        AFLambdaS382S0000000_24 aFLambdaS382S0000000_24 = (AFLambdaS382S0000000_24) arr$.get(i);
        if (aFLambdaS382S0000000_24 != null) {
            return aFLambdaS382S0000000_24;
        }
        arr$.compareAndSet(i, null, new AFLambdaS382S0000000_24(i));
        return (AFLambdaS382S0000000_24) arr$.get(i);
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
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            case 58:
                return invoke$58(this, obj);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj);
            case 60:
                return invoke$60(this, obj);
            case 61:
                return invoke$61(this, obj);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj);
            case 64:
                return invoke$64(this, obj);
            case 65:
                return invoke$65(this, obj);
            case 66:
                return invoke$66(this, obj);
            case 67:
                return invoke$67(this, obj);
            case 68:
                return invoke$68(this, obj);
            case 69:
                return invoke$69(this, obj);
            case 70:
                return invoke$70(this, obj);
            case 71:
                return invoke$71(this, obj);
            case 72:
                return invoke$72(this, obj);
            case 73:
                return invoke$73(this, obj);
            case 74:
                return invoke$74(this, obj);
            case 75:
                return invoke$75(this, obj);
            case 76:
                return invoke$76(this, obj);
            case 77:
                return invoke$77(this, obj);
            case 78:
                return invoke$78(this, obj);
            case 79:
                return invoke$79(this, obj);
            case 80:
                return invoke$80(this, obj);
            case 81:
                return invoke$81(this, obj);
            case 82:
                return invoke$82(this, obj);
            case 83:
                return invoke$83(this, obj);
            case 84:
                return invoke$84(this, obj);
            case 85:
                return invoke$85(this, obj);
            case 86:
                return invoke$86(this, obj);
            case 87:
                return invoke$87(this, obj);
            case 88:
                return invoke$88(this, obj);
            case 89:
                return invoke$89(this, obj);
            case 90:
                return invoke$90(this, obj);
            case 91:
                return invoke$91(this, obj);
            case 92:
                return invoke$92(this, obj);
            case 93:
                return invoke$93(this, obj);
            case 94:
                return invoke$94(this, obj);
            case 95:
                return invoke$95(this, obj);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj);
            case 97:
                return invoke$97(this, obj);
            case 98:
                return invoke$98(this, obj);
            case 99:
                return invoke$99(this, obj);
            case 100:
                return invoke$100(this, obj);
            case 101:
                return invoke$101(this, obj);
            case 102:
                return invoke$102(this, obj);
            case 103:
                return invoke$103(this, obj);
            case 104:
                return invoke$104(this, obj);
            case 105:
                return invoke$105(this, obj);
            case 106:
                return invoke$106(this, obj);
            case 107:
                return invoke$107(this, obj);
            case 108:
                return invoke$108(this, obj);
            case 109:
                return invoke$109(this, obj);
            case 110:
                return invoke$110(this, obj);
            case 111:
                return invoke$111(this, obj);
            case 112:
                return invoke$112(this, obj);
            case 113:
                return invoke$113(this, obj);
            case 114:
                return invoke$114(this, obj);
            case 115:
                return invoke$115(this, obj);
            case 116:
                return invoke$116(this, obj);
            case 117:
                return invoke$117(this, obj);
            case 118:
                return invoke$118(this, obj);
            case 119:
                return invoke$119(this, obj);
            case 120:
                return invoke$120(this, obj);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this, obj);
            case 122:
                return invoke$122(this, obj);
            case 123:
                return invoke$123(this, obj);
            case 124:
                return invoke$124(this, obj);
            case 125:
                return invoke$125(this, obj);
            case 126:
                return invoke$126(this, obj);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this, obj);
            case 128:
                return invoke$128(this, obj);
            case 129:
                return invoke$129(this, obj);
            case 130:
                return invoke$130(this, obj);
            case 131:
                return invoke$131(this, obj);
            case 132:
                return invoke$132(this, obj);
            case 133:
                return invoke$133(this, obj);
            case 134:
                return invoke$134(this, obj);
            case 135:
                return invoke$135(this, obj);
            case 136:
                return invoke$136(this, obj);
            case 137:
                return invoke$137(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS382S0000000_24(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        CommentWatermarkHelper.LJ((WatermarkResponse) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        EnsureManager.ensureNotReachHere();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        EnsureManager.ensureNotReachHere();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        ((Boolean) obj).booleanValue();
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        InterfaceC1071980dtR eachComponent = (InterfaceC1071980dtR) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.onStart();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        BtnShowResult it = (BtnShowResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        EnsureManager.ensureNotReachHere("register luna user failed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        FeatureEditorToolbarDSL toolbar = (FeatureEditorToolbarDSL) obj;
        Intrinsics.checkNotNullParameter(toolbar, "$this$toolbar");
        toolbar.setNoteStyleMode(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        C1093390eRy it = (C1093390eRy) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.LIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        EnsureManager.ensureNotReachHere("mChecked failed, but foreground delayed skip action failed unexpectedly");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        InterfaceC1071980dtR eachComponent = (InterfaceC1071980dtR) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.onStop();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        FeatureAlbumDSL feature = (FeatureAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.setAlbumColor(AlbumColor.WHITE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        C1086920eHX it = (C1086920eHX) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ShareFeedImpl.LJJI().LIZLLL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        FeatureAlbumDSL feature = (FeatureAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        feature.setAlbumColor(AlbumColor.WHITE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        BtnShowResult it = (BtnShowResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        Dialog it = (Dialog) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        Dialog it = (Dialog) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        Dialog it = (Dialog) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        return Boolean.valueOf(SlidesUtils.LIZ((Aweme) obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        Dialog it = (Dialog) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        Dialog it = (Dialog) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        InterfaceC549240LZf it = (InterfaceC549240LZf) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof DislikeAction);
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        Intrinsics.checkNotNullParameter((DefaultChannel) obj, "<unused var>");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        return Boolean.valueOf(SlidesUtils.LIZIZ((Aweme) obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        ContextProviderFactory p = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(p, "p");
        return new C1032260crN(p);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        ContextProviderFactory p = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(p, "p");
        return new C1032240crL(p);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        InterfaceC1074930dyC eachComponent = (InterfaceC1074930dyC) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        Comment it = (Comment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String cid = it.getCid();
        if (cid == null) {
            return "";
        }
        return cid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        Comment it = (Comment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String cid = it.getCid();
        if (cid == null) {
            return "";
        }
        return cid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        ImageModel it = (ImageModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getSources().getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        ImageModel it = (ImageModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getSources().getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        InterfaceC1074930dyC eachComponent = (InterfaceC1074930dyC) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        C1037920d0V updateViewState = (C1037920d0V) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        return new C1037920d0V(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        boolean z = C1059610dZU.LIZ;
        C1059610dZU.LIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        InterfaceC1074930dyC eachComponent = (InterfaceC1074930dyC) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.onViewCreated();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        Comment it = (Comment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String cid = it.getCid();
        if (cid == null) {
            return "";
        }
        return cid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        C1050070dK6 it = (C1050070dK6) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!(it instanceof InterfaceC1050200dKJ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        InterfaceC1071980dtR eachComponent = (InterfaceC1071980dtR) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.onDestroy();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        C1053810dQ8 it = (C1053810dQ8) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1063530dfo.LIZLLL = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        C1057440dVz it = (C1057440dVz) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C19353610gt.LIZIZ("comment_list");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        C1056810dUy it = (C1056810dUy) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C19353610gt.LIZIZ("comment_list");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        C1057440dVz it = (C1057440dVz) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C19353610gt.LIZIZ("comment_list");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        InterfaceC1071980dtR eachComponent = (InterfaceC1071980dtR) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.onDestroyView();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        CommentActionParams it = (CommentActionParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJIJ = CommentActionParams.ShareDialogShowFrom.COMMENT_ASIDE_SHARE;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        InterfaceC1071980dtR eachComponent = (InterfaceC1071980dtR) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.onFinish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        LPPConfigSpace it = (LPPConfigSpace) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getToken();
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        LPPFeedbackAndControlSpace it = (LPPFeedbackAndControlSpace) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getToken();
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        LPPInteractiveSpace it = (LPPInteractiveSpace) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getToken();
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        LPPShareSpace it = (LPPShareSpace) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getToken();
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        InterfaceC1071980dtR eachComponent = (InterfaceC1071980dtR) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.onPause();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        FrescoHelper.bindDrawableResource((RemoteImageView) obj, R.drawable.__res_0x7f081402);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        Dialog it = (Dialog) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        BtnShowResult it = (BtnShowResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        InterfaceC1071980dtR eachComponent = (InterfaceC1071980dtR) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.onResume();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        BtnShowResult it = (BtnShowResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        BtnShowResult it = (BtnShowResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        BtnShowResult it = (BtnShowResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        BtnShowResult it = (BtnShowResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        BtnShowResult it = (BtnShowResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        Dialog it = (Dialog) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        SocialLog.LIZ.LIZLLL("CommentBottomAnimationPresenter", "subscribe failure");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        BtnShowResult it = (BtnShowResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        if (jLongValue <= 0) {
            return "";
        }
        return C1042430d7m.LIZ(jLongValue).toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        C1093390eRy it = (C1093390eRy) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.LIZJ, "learn_video_cover"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        C1093390eRy it = (C1093390eRy) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(ComplianceServiceProvider.teenModeService().isTeenModeON());
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Boolean bool = SearchAlbumDetailAutoPlay.LIZ;
        SearchAlbumDetailAutoPlay.LIZ = Boolean.valueOf(!zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(AFLambdaS396S0000000_38.get$arr$(477));
        album.feature(get$arr$(119));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        PageAlbumDSL album = (PageAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.basic(AFLambdaS396S0000000_38.get$arr$(492));
        album.feature(get$arr$(122));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        C1086920eHX it = (C1086920eHX) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ShareUtilImpl.LJJJLIIL().LJIJJ(it, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("download_type", "prop");
        creativeMobEvent.appendParam("to_status", "failed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("download_type", "placeholder");
        creativeMobEvent.appendParam("to_status", "failed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        ImageRequestBuilder requestBuilder = (ImageRequestBuilder) obj;
        Intrinsics.checkNotNullParameter(requestBuilder, "requestBuilder");
        requestBuilder.setProgressiveRenderingHeicEnabled(CmtListImageProgressiveExp.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        ImageRequestBuilder requestBuilder = (ImageRequestBuilder) obj;
        Intrinsics.checkNotNullParameter(requestBuilder, "requestBuilder");
        requestBuilder.setProgressiveRenderingHeicEnabled(CmtListImageProgressiveExp.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        C1040170d48 setState = (C1040170d48) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new C1040170d48(setState.LIZ, C1042140d7J.LJIILLIIL(setState.LIZJ), setState.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        C1040210d4C setState = (C1040210d4C) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        TranslateStatus state = C1042140d7J.LJIILLIIL(setState.LIZIZ);
        if (state == null) {
            state = TranslateStatus.NONE;
        }
        CommentItemViewState commentItemViewState = setState.LIZIZ;
        Intrinsics.checkNotNullParameter(state, "state");
        return new C1040210d4C(commentItemViewState, state);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        CommentListModuleState updateViewState = (CommentListModuleState) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        updateViewState.getClass();
        return CommentListModuleState.LIZ(listEmptyList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        C1037750d0E updateViewState = (C1037750d0E) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        return new C1037750d0E(new C1063160dfD(Boolean.TRUE));
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        C1037770d0G updateViewState = (C1037770d0G) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        return new C1037770d0G(new C1063160dfD(Boolean.TRUE));
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        C1048200dH5 updateViewState = (C1048200dH5) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        return C1048200dH5.LIZ(updateViewState, null, 0, new C1048250dHA(Constants.LJIIIZ, Constants.LJ), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        C1063050df2 updateViewState = (C1063050df2) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        return C1063050df2.LIZ(updateViewState, null, null, new C1063060df3((ButtonState) null, (List) (0 == true ? 1 : 0), 7), 3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        C1063290dfQ updateViewState = (C1063290dfQ) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        return new C1063290dfQ(null, new C1063430dfe(false, false), null, null, false, updateViewState.LJFF + 1, 29);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        C1063290dfQ updateViewState = (C1063290dfQ) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        return new C1063290dfQ(null, null, null, null, true, updateViewState.LJFF + 1, 15);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        C1063740dg9 updateViewState = (C1063740dg9) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        return new C1063740dg9(null, null == true ? 1 : 0, null == true ? 1 : 0, null == true ? 1 : 0, false, 2, null == true ? 1 : 0, updateViewState.LJII + 1, 94);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0dac] */
    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        C1060170daO updateViewState = (C1060170daO) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        return C1060170daO.LIZ(updateViewState, null, null, new Object() { // from class: X.0dac
        }, 0, 47);
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        FeatureAlbumDSL feature = (FeatureAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(feature, "$this$feature");
        Boolean bool = Boolean.TRUE;
        feature.setAddLivePhotoTab(bool);
        feature.setEnableLivePhoto(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        boolean z;
        ImageModel it = (ImageModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getSources() == ImageSource.PICTURE && !it.isEdited()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        C1058860dYH state = (C1058860dYH) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        C1046810dEq.LIZ("CommentListPageFragment onSaveInstanceState");
        state.LIZ.putBoolean("should_remove", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        C1060720dbH updateViewState = (C1060720dbH) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        return new C1060720dbH(updateViewState.LIZ, updateViewState.LJI, true, updateViewState.LIZIZ, updateViewState.LIZJ, updateViewState.LIZLLL, updateViewState.LJ, updateViewState.LJFF);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            Lego.TaskTransaction taskTransaction = Lego.INSTANCE.taskTransaction();
            taskTransaction.addTask(new LegoTask() { // from class: com.ss.android.ugc.aweme.commercialize.log.RawURLGetter$updateUa$1$1
                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
                public final /* synthetic */ Worker.Result doWork() {
                    return LegoTask.CC.$default$doWork(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ Condition getCondition() {
                    return LegoTask.CC.$default$getCondition(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ int getPriority() {
                    return LegoTask.CC.$default$getPriority(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ ResourceType getResourceType() {
                    return LegoTask.CC.$default$getResourceType(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ ScheduleType getScheduleType() {
                    return LegoTask.CC.$default$getScheduleType(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ int getState() {
                    return LegoTask.CC.$default$getState(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ Worker getWorker() {
                    LegoComponent.CC.$default$getWorker(this);
                    return this;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ String key() {
                    return getClass().getSimpleName();
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ ProcessType process() {
                    return ProcessType.MAIN;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ boolean serialExecute() {
                    return LegoTask.CC.$default$serialExecute(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ int targetProcess() {
                    return LegoComponent.CC.$default$targetProcess(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ TriggerType triggerType() {
                    return TriggerType.TASK_BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final WorkType type() {
                    return WorkType.IDLE;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                public final void run(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    CrashlyticsWrapper.log("AD_USER_AGENT_KEY");
                    ((SharedPreferences) RawURLGetter.LIZJ.getValue()).edit().putString("ad_user_agent_sp", (String) RawURLGetter.LIZIZ.getValue()).apply();
                }
            });
            taskTransaction.commit();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            Lego.TaskTransaction taskTransaction = Lego.INSTANCE.taskTransaction();
            taskTransaction.addTask(new LegoTask() { // from class: com.ss.android.ugc.aweme.commercialize.track.RawURLGetter$updateUa$1$1
                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
                public final /* synthetic */ Worker.Result doWork() {
                    return LegoTask.CC.$default$doWork(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ Condition getCondition() {
                    return LegoTask.CC.$default$getCondition(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ int getPriority() {
                    return LegoTask.CC.$default$getPriority(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ ResourceType getResourceType() {
                    return LegoTask.CC.$default$getResourceType(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ ScheduleType getScheduleType() {
                    return LegoTask.CC.$default$getScheduleType(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ int getState() {
                    return LegoTask.CC.$default$getState(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ Worker getWorker() {
                    LegoComponent.CC.$default$getWorker(this);
                    return this;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ String key() {
                    return getClass().getSimpleName();
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ ProcessType process() {
                    return ProcessType.MAIN;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ boolean serialExecute() {
                    return LegoTask.CC.$default$serialExecute(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ int targetProcess() {
                    return LegoComponent.CC.$default$targetProcess(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ TriggerType triggerType() {
                    return TriggerType.TASK_BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final WorkType type() {
                    return WorkType.IDLE;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                public final void run(Context context) {
                    SharedPreferences.Editor editorEdit;
                    SharedPreferences.Editor editorPutString;
                    Intrinsics.checkNotNullParameter(context, "context");
                    CrashlyticsWrapper.log("AD_USER_AGENT_KEY");
                    SharedPreferences sharedPreferences = (SharedPreferences) RawURLGetter.LIZJ.getValue();
                    if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutString = editorEdit.putString("ad_user_agent_sp", (String) RawURLGetter.LIZIZ.getValue())) != null) {
                        editorPutString.apply();
                    }
                }
            });
            taskTransaction.commit();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it, LPPConfigModuleId.UNKNOWN.getId()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it, LPPConfigModuleId.UNKNOWN.getId()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        String string;
        Object obj2;
        Map<String, Object> map = ((GamecpSubscriberJsEvent) obj).LIZIZ;
        if (map == null || (obj2 = map.get("gameID")) == null || (string = obj2.toString()) == null) {
            string = "";
        }
        C1034590cv8.LIZ.add(C1034590cv8.LIZ(string));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        String string;
        Object obj2;
        Map<String, Object> map = ((GamecpSubscriberJsEvent) obj).LIZIZ;
        if (map == null || (obj2 = map.get("gameID")) == null || (string = obj2.toString()) == null) {
            string = "";
        }
        C1034590cv8.LIZ.add(C1034590cv8.LIZ(string));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        boolean z;
        AbstractC1069140dor it = (AbstractC1069140dor) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(it.LJIIJ().getValue(), ChannelKey.chat_merge.getValue()) && !Intrinsics.areEqual(it.LJIIJ().getValue(), ChannelKey.editPageImChat.getValue())) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        Integer num = (Integer) obj;
        boolean z = false;
        if (!SchoolService.INSTANCE.getSchoolConfig().getNeedLocation() ? num == null || num.intValue() != 0 : num != null && num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        boolean z;
        ShareChannelModel it = (ShareChannelModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(it.LJIIJ().getValue(), ChannelKey.chat_merge.getValue()) && !Intrinsics.areEqual(it.LJIIJ().getValue(), ChannelKey.editPageImChat.getValue())) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        IExternalContactService contactService;
        User it = (User) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (contactService = iIMServiceCreateIIMServicebyMonsterPlugin.getContactService()) != null) {
            return contactService.getUser(it.getUid(), it.getSecUid(), "CloseFriends", true);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        if (((Number) obj).intValue() == 3002119) {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), "已超上限，设置为公开作品后继续").show();
        } else {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), "点赞失败").show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        CommentColorMode colorMode;
        InterfaceC1052210dNY interfaceC1052210dNY;
        KeyboardFragment it = (KeyboardFragment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1403770mWa interfaceC1403770mWa = it.k;
        if (!(interfaceC1403770mWa instanceof InterfaceC1052210dNY) || (interfaceC1052210dNY = (InterfaceC1052210dNY) interfaceC1403770mWa) == null || (colorMode = interfaceC1052210dNY.getColorMode()) == null) {
            colorMode = CommentColorMode.MODE_LIGHT;
        }
        return Boolean.valueOf(C1055090dSC.LIZ(colorMode));
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        if (((Number) obj).intValue() == 3002119) {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), "已超上限，设置为公开作品后继续").show();
        } else {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), "点赞失败").show();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        C1063740dg9 updateViewState = (C1063740dg9) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        return new C1063740dg9(null, null == true ? 1 : 0, null == true ? 1 : 0, new C1063850dgK(0, 31), false, null == true ? 1 : 0, null == true ? 1 : 0, updateViewState.LJII + 1, 118);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        C1063740dg9 updateViewState = (C1063740dg9) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        return new C1063740dg9(null, updateViewState.LIZIZ, updateViewState.LIZJ, updateViewState.LIZLLL, updateViewState.LJ, 2, updateViewState.LJI, updateViewState.LJII + 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        String strLIZIZ;
        WatermarkResponse response = (WatermarkResponse) obj;
        if (response != null && (strLIZIZ = response.LIZIZ()) != null && strLIZIZ.length() > 0) {
            Intrinsics.checkNotNullParameter(response, "response");
            C1615920s2l.LIZIZ(response.LIZIZ());
            C1615920s2l.LIZIZ(response.LIZ());
            CommentWatermarkHelper.LJ(response);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        AbstractC1058070dX0 it = (AbstractC1058070dX0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it, C1057440dVz.LIZ)) {
            C1289380jY5.LJ(0, UGCMonitor.EVENT_COMMENT, "info");
            C1289380jY5.LJ(0, UGCMonitor.EVENT_COMMENT, "publish");
        } else if (Intrinsics.areEqual(it, C1057430dVy.LIZ)) {
            C1053110dP0.LIZ = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request watermark url error message: ");
        sb.append(((Throwable) obj).getMessage());
        CommentLoggerBuilder commentLoggerBuilderLIZ = C1053070dOw.LIZ(StringBuilderCache.release(sb));
        commentLoggerBuilderLIZ.LJ("CommentWatermarkHelper", "fetchWatermarkUrl");
        commentLoggerBuilderLIZ.LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        String strLIZIZ;
        WatermarkResponse response = (WatermarkResponse) obj;
        if (response != null && (strLIZIZ = response.LIZIZ()) != null && strLIZIZ.length() > 0) {
            Intrinsics.checkNotNullParameter(response, "response");
            C1615920s2l.LIZIZ(response.LIZIZ());
            C1615920s2l.LIZIZ(response.LIZ());
            CommentWatermarkHelper.LJ(response);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        FeatureEditorToolbarDSL toolbar = (FeatureEditorToolbarDSL) obj;
        Intrinsics.checkNotNullParameter(toolbar, "$this$toolbar");
        toolbar.setNoteStyleMode(Boolean.TRUE);
        List<String> listLIZ = ((C1036270cxq) CommentPreviewEditSettings.LIZIZ.getValue()).LIZ();
        if (listLIZ == null) {
            listLIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"live_photo", "brush", "crop", "erase"});
        }
        toolbar.setPositionAndEnableList(listLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        CommerceBaseResponse commerceBaseResponse = (CommerceBaseResponse) obj;
        if (commerceBaseResponse.getStatusCode() == 0) {
            ECALogService.INSTANCE.logERROR("OrderSideBarRepository", "markOrderLogisticsRead, success");
        } else {
            ECALogService eCALogService = ECALogService.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("markOrderLogisticsRead, error, statusCode: ");
            sb.append(commerceBaseResponse.getStatusCode());
            eCALogService.logERROR("OrderSideBarRepository", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        final FragmentActivity fragmentActivity;
        final VideoItemParams videoItemParams;
        C2082707z4 it = (C2082707z4) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (JxChapterLabelTransform.c) {
            JxChapterLabelTransform.c = false;
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity == null) {
                currentActivity = ActivityStack.getValidTopActivity();
            }
            if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null && (videoItemParams = JxChapterLabelTransform.d) != null) {
                GlobalHandler.getMainHandler().post(new Runnable() { // from class: X.0dwu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        JxChapterLabelTransform jxChapterLabelTransform = JxChapterLabelTransform.b;
                        VideoItemParams videoItemParams2 = videoItemParams;
                        FragmentActivity fragmentActivity2 = fragmentActivity;
                        jxChapterLabelTransform.getClass();
                        JxChapterLabelTransform.LJII(videoItemParams2, fragmentActivity2);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        ILargeFontModeService iLargeFontModeServiceLIZ;
        FontMode fontMode;
        TextView textView = (TextView) obj;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setTextSize(1, 14.0f);
        if (BgPlayEntranceOptConfig.LIZ() && (iLargeFontModeServiceLIZ = LargeFontModeService.LIZ()) != null && (fontMode = iLargeFontModeServiceLIZ.getFontMode()) != null && fontMode.getFontScale() > 1.15f) {
            textView.setLineSpacing(0.0f, 1.3f);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        View view = (View) obj;
        if (view != null) {
            PhotosFlowPageOpenOpt3AB.Config config = PhotosFlowPageOpenOpt3AB.LIZ;
            if (PhotosFlowPageOpenOpt3AB.LIZ.getPoiAnchorLayoutOpt()) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f_b_res_0x7f0a2ce6);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    int i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().height;
                    int i2 = AnchorStyleHelper.LIZJ;
                    if (i != i2) {
                        ViewUtilsKt.LJIIJ(i2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    }
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f_9_res_0x7f0a2ce0);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    int i3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams().height;
                    int i4 = AnchorStyleHelper.LIZJ;
                    if (i3 != i4) {
                        ViewUtilsKt.LJIIJ(i4, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                    }
                }
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f_b_res_0x7f0a2ce6);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    ViewUtilsKt.LJIIJ(AnchorStyleHelper.LIZJ, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f_9_res_0x7f0a2ce0);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                    ViewUtilsKt.LJIIJ(AnchorStyleHelper.LIZJ, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS382S0000000_24 aFLambdaS382S0000000_24, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1091340eOf c1091340eOf = (C1091340eOf) LPPConfigManager.LIZIZ.getValue();
        c1091340eOf.LJ().clear();
        c1091340eOf.LIZ().clear();
        c1091340eOf.LJII().clear();
        c1091340eOf.LJII().erase("lpp_config_hash_all");
        c1091340eOf.LJIIZILJ().clear();
        c1091340eOf.LJIILL().clear();
        c1091340eOf.LJIILLIIL().clear();
        c1091340eOf.LJIILJJIL().clear();
        if (LPPConfigManager.LIZIZ()) {
            C1091350eOg c1091350eOg = (C1091350eOg) LPPConfigManager.LIZJ.getValue();
            c1091350eOg.LIZLLL().clear();
            c1091350eOg.LJIIJ().clear();
            c1091350eOg.LJIIIZ().clear();
            c1091350eOg.LJIIIZ().erase("lpp_config_hash_all_v2");
            c1091350eOg.LJIILLIIL().clear();
            c1091350eOg.LJIILJJIL().clear();
            c1091350eOg.LJIILL().clear();
            c1091350eOg.LJIILIIL().clear();
        }
        LPPConfigTipsRepo lPPConfigTipsRepoLIZ = LPPConfigManager.LIZ();
        lPPConfigTipsRepoLIZ.LIZJ().clear();
        lPPConfigTipsRepoLIZ.LIZJ.clear();
        lPPConfigTipsRepoLIZ.LIZIZ = false;
        Keva keva = C1091390eOk.LIZ;
        keva.clear();
        keva.erase("preload_lpp_config_common");
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "全部清空，请重新拉起面板！", null, null, 0, false, null, false, 252, null);
        return Unit.INSTANCE;
    }
}
