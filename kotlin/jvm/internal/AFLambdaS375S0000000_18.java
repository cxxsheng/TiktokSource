package kotlin.jvm.internal;

import X.AbstractC772710UCs;
import X.C0INE;
import X.C0RIS;
import X.C0SDQ;
import X.C0T4R;
import X.C0TGL;
import X.C0TJX;
import X.C0TM1;
import X.C0TM3;
import X.C0TQ7;
import X.C0TS6;
import X.C0TVZ;
import X.C0U0Y;
import X.C0U2P;
import X.C0U3P;
import X.C0U9R;
import X.C0UCJ;
import X.C1373030lj0;
import X.C1373060lj3;
import X.C1373170ljE;
import X.C1373530ljo;
import X.C1381040lvv;
import X.C1381050lvw;
import X.C1395560mJL;
import X.C1EKF;
import X.C1FEY;
import X.C1G59;
import X.C1I2B;
import X.C20969083g;
import X.C2268221DjV;
import X.C2306291F9c;
import X.C2317371Fga;
import X.C2325508x8;
import X.C23659098s;
import X.C521030KOs;
import X.C531260Kll;
import X.C545480LKt;
import X.C545560LLb;
import X.C693630R2o;
import X.C701690RXo;
import X.C716760RxH;
import X.C733480Sj9;
import X.C739410Ssi;
import X.C746050T8e;
import X.C746070T8g;
import X.C748320TGx;
import X.C749530TLo;
import X.C751060TRl;
import X.C751240TSd;
import X.C756200Teh;
import X.C757050Tg4;
import X.C758990TjC;
import X.C759010TjE;
import X.C759080TjL;
import X.C759220TjZ;
import X.C760290TlI;
import X.C762300ToX;
import X.C763000Tpf;
import X.C763830Tr0;
import X.C765500Tth;
import X.C766240Tut;
import X.C766730Tvg;
import X.C766740Tvh;
import X.C767720TxH;
import X.C767930Txc;
import X.C768020Txl;
import X.C768970TzI;
import X.C769420U0b;
import X.C770100U2r;
import X.C771820U9h;
import X.C771890U9o;
import X.C771900U9p;
import X.C772170UAq;
import X.C772730UCu;
import X.C772740UCv;
import X.C786800Umx;
import X.InterfaceC1900670zS2;
import X.InterfaceC428940Gl7;
import X.InterfaceC741680SwN;
import X.InterfaceC753490TaK;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.applet.publish.XiguaPublishFragment;
import com.ss.android.ugc.aweme.autoretry.AutoRetryController;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.globalconfig.CreationGlobalConfig;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.infini.LivePhotoSaveLocalSwitch;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.memories.utils.CommonUtilsKt;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.newmoment.NewMomentKV;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.property.CoverAutoCutFrameExp;
import com.ss.android.ugc.aweme.property.EnableVideoTemplateProceedEditOfOneClickFilmFix3250;
import com.ss.android.ugc.aweme.publish.PublishPagePrePublishStartDelaySwitch;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.closefriends.IMomentPublishStateService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.editor.Audio;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import com.ss.android.ugc.aweme.services.composer.feature.publish.FeaturePublishSettingsDSL;
import com.ss.android.ugc.aweme.services.composer.feature.publish.PublishPermissionConfigDSL;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautyMetadata;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.manager.AutoCutManager;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniUploadException;
import com.ss.android.ugc.aweme.shortvideo.infini.utils.NewBeautyModel;
import com.ss.android.ugc.aweme.shortvideo.model.PublishImageModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCheck;
import com.ss.android.ugc.aweme.shortvideo.publish.RealStartPublishServiceFrom;
import com.ss.android.ugc.aweme.shortvideo.ui.RecordPermissionMob;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorState;
import com.ss.android.ugc.aweme.shortvideo.ui.common.eventdata.FocusEditor;
import com.ss.android.ugc.aweme.shortvideo.util.UploadInfoHelper;
import com.ss.android.ugc.aweme.shortvideo.util.UploadMediaInfo;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.util.NoteTemplateExtKt;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackFrameMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.draft.database.core.DraftQueryComponent;
import com.ss.android.ugc.aweme.tools.draft.database.tables.DraftEntity;
import com.ss.android.ugc.aweme.tools.draft.database.tables.base.BaseTableEntity;
import com.ss.android.ugc.aweme.tools.draft.database.tables.basic.field.DBBaseField;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.EcgTraceSpans;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.aweme.tools.infini.core.project.InfiniPack;
import com.ss.android.ugc.aweme.tools.infini.cover.selector.views.ScrollDirection;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.filter.InsertEffectFilter;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.ToolThemeVideoSupportTemplate;
import com.ss.android.ugc.aweme.tools.infini.moment.bottom.InfiniMomentEditBottomBarComponent;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarState;
import com.ss.android.ugc.aweme.ui.ToastOpt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.creative.FilterModel;
import com.ss.ugc.aweme.creative.InfiniFilterData;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Single;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.Regex;

/* loaded from: classes11.dex */
public class AFLambdaS375S0000000_18 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(355);
    public final int $t;

    public static AFLambdaS375S0000000_18 get$arr$(int i) {
        AFLambdaS375S0000000_18 aFLambdaS375S0000000_18 = (AFLambdaS375S0000000_18) arr$.get(i);
        if (aFLambdaS375S0000000_18 != null) {
            return aFLambdaS375S0000000_18;
        }
        arr$.compareAndSet(i, null, new AFLambdaS375S0000000_18(i));
        return (AFLambdaS375S0000000_18) arr$.get(i);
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
            case 138:
                return invoke$138(this, obj);
            case 139:
                return invoke$139(this, obj);
            case 140:
                return invoke$140(this, obj);
            case 141:
                return invoke$141(this, obj);
            case 142:
                return invoke$142(this, obj);
            case 143:
                return invoke$143(this, obj);
            case 144:
                return invoke$144(this, obj);
            case 145:
                return invoke$145(this, obj);
            case 146:
                return invoke$146(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this, obj);
            case 148:
                return invoke$148(this, obj);
            case 149:
                return invoke$149(this, obj);
            case 150:
                return invoke$150(this, obj);
            case 151:
                return invoke$151(this, obj);
            case 152:
                return invoke$152(this, obj);
            case 153:
                return invoke$153(this, obj);
            case 154:
                return invoke$154(this, obj);
            case 155:
                return invoke$155(this, obj);
            case 156:
                return invoke$156(this, obj);
            case 157:
                return invoke$157(this, obj);
            case 158:
                return invoke$158(this, obj);
            case 159:
                return invoke$159(this, obj);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this, obj);
            case 161:
                return invoke$161(this, obj);
            case 162:
                return invoke$162(this, obj);
            case 163:
                return invoke$163(this, obj);
            case 164:
                return invoke$164(this, obj);
            case 165:
                return invoke$165(this, obj);
            case 166:
                return invoke$166(this, obj);
            case 167:
                return invoke$167(this, obj);
            case 168:
                return invoke$168(this, obj);
            case 169:
                return invoke$169(this, obj);
            case 170:
                return invoke$170(this, obj);
            case 171:
                return invoke$171(this, obj);
            case 172:
                return invoke$172(this, obj);
            case 173:
                return invoke$173(this, obj);
            case 174:
                return invoke$174(this, obj);
            case 175:
                return invoke$175(this, obj);
            case 176:
                return invoke$176(this, obj);
            case 177:
                return invoke$177(this, obj);
            case 178:
                return invoke$178(this, obj);
            case 179:
                return invoke$179(this, obj);
            case 180:
                return invoke$180(this, obj);
            case 181:
                return invoke$181(this, obj);
            case 182:
                return invoke$182(this, obj);
            case 183:
                return invoke$183(this, obj);
            case 184:
                return invoke$184(this, obj);
            case 185:
                return invoke$185(this, obj);
            case 186:
                return invoke$186(this, obj);
            case 187:
                return invoke$187(this, obj);
            case 188:
                return invoke$188(this, obj);
            case 189:
                return invoke$189(this, obj);
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                return invoke$190(this, obj);
            case 191:
                return invoke$191(this, obj);
            case 192:
                return invoke$192(this, obj);
            case 193:
                return invoke$193(this, obj);
            case 194:
                return invoke$194(this, obj);
            case 195:
                return invoke$195(this, obj);
            case 196:
                return invoke$196(this, obj);
            case 197:
                return invoke$197(this, obj);
            case 198:
                return invoke$198(this, obj);
            case 199:
                return invoke$199(this, obj);
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return invoke$200(this, obj);
            case 201:
                return invoke$201(this, obj);
            case 202:
                return invoke$202(this, obj);
            case 203:
                return invoke$203(this, obj);
            case 204:
                return invoke$204(this, obj);
            case 205:
                return invoke$205(this, obj);
            case 206:
                return invoke$206(this, obj);
            case 207:
                return invoke$207(this, obj);
            case 208:
                return invoke$208(this, obj);
            case 209:
                return invoke$209(this, obj);
            case 210:
                return invoke$210(this, obj);
            case 211:
                return invoke$211(this, obj);
            case 212:
                return invoke$212(this, obj);
            case 213:
                return invoke$213(this, obj);
            case 214:
                return invoke$214(this, obj);
            case 215:
                return invoke$215(this, obj);
            case 216:
                return invoke$216(this, obj);
            case 217:
                return invoke$217(this, obj);
            case 218:
                return invoke$218(this, obj);
            case 219:
                return invoke$219(this, obj);
            case 220:
                return invoke$220(this, obj);
            case 221:
                return invoke$221(this, obj);
            case 222:
                return invoke$222(this, obj);
            case 223:
                return invoke$223(this, obj);
            case 224:
                return invoke$224(this, obj);
            case 225:
                return invoke$225(this, obj);
            case 226:
                return invoke$226(this, obj);
            case 227:
                return invoke$227(this, obj);
            case 228:
                return invoke$228(this, obj);
            case 229:
                return invoke$229(this, obj);
            case 230:
                return invoke$230(this, obj);
            case 231:
                return invoke$231(this, obj);
            case 232:
                return invoke$232(this, obj);
            case 233:
                return invoke$233(this, obj);
            case 234:
                return invoke$234(this, obj);
            case 235:
                return invoke$235(this, obj);
            case 236:
                return invoke$236(this, obj);
            case 237:
                return invoke$237(this, obj);
            case 238:
                return invoke$238(this, obj);
            case 239:
                return invoke$239(this, obj);
            case ReportExperiment.MASK_REPORT /* 240 */:
                return invoke$240(this, obj);
            case 241:
                return invoke$241(this, obj);
            case 242:
                return invoke$242(this, obj);
            case 243:
                return invoke$243(this, obj);
            case 244:
                return invoke$244(this, obj);
            case 245:
                return invoke$245(this, obj);
            case 246:
                return invoke$246(this, obj);
            case 247:
                return invoke$247(this, obj);
            case 248:
                return invoke$248(this, obj);
            case 249:
                return invoke$249(this, obj);
            case 250:
                return invoke$250(this, obj);
            case 251:
                return invoke$251(this, obj);
            case 252:
                return invoke$252(this, obj);
            case 253:
                return invoke$253(this, obj);
            case 254:
                return invoke$254(this, obj);
            case 255:
                return invoke$255(this, obj);
            case 256:
                return invoke$256(this, obj);
            case 257:
                return invoke$257(this, obj);
            case 258:
                return invoke$258(this, obj);
            case 259:
                return invoke$259(this, obj);
            case 260:
                return invoke$260(this, obj);
            case 261:
                return invoke$261(this, obj);
            case 262:
                return invoke$262(this, obj);
            case 263:
                return invoke$263(this, obj);
            case 264:
                return invoke$264(this, obj);
            case 265:
                return invoke$265(this, obj);
            case 266:
                return invoke$266(this, obj);
            case 267:
                return invoke$267(this, obj);
            case 268:
                return invoke$268(this, obj);
            case 269:
                return invoke$269(this, obj);
            case 270:
                return invoke$270(this, obj);
            case 271:
                return invoke$271(this, obj);
            case 272:
                return invoke$272(this, obj);
            case 273:
                return invoke$273(this, obj);
            case 274:
                return invoke$274(this, obj);
            case 275:
                return invoke$275(this, obj);
            case 276:
                return invoke$276(this, obj);
            case 277:
                return invoke$277(this, obj);
            case 278:
                return invoke$278(this, obj);
            case 279:
                return invoke$279(this, obj);
            case 280:
                return invoke$280(this, obj);
            case 281:
                return invoke$281(this, obj);
            case 282:
                return invoke$282(this, obj);
            case 283:
                return invoke$283(this, obj);
            case 284:
                return invoke$284(this, obj);
            case 285:
                return invoke$285(this, obj);
            case 286:
                return invoke$286(this, obj);
            case 287:
                return invoke$287(this, obj);
            case 288:
                return invoke$288(this, obj);
            case 289:
                return invoke$289(this, obj);
            case 290:
                return invoke$290(this, obj);
            case 291:
                return invoke$291(this, obj);
            case 292:
                return invoke$292(this, obj);
            case 293:
                return invoke$293(this, obj);
            case 294:
                return invoke$294(this, obj);
            case 295:
                return invoke$295(this, obj);
            case 296:
                return invoke$296(this, obj);
            case 297:
                return invoke$297(this, obj);
            case 298:
                return invoke$298(this, obj);
            case 299:
                return invoke$299(this, obj);
            case 300:
                return invoke$300(this, obj);
            case 301:
                return invoke$301(this, obj);
            case 302:
                return invoke$302(this, obj);
            case 303:
                return invoke$303(this, obj);
            case 304:
                return invoke$304(this, obj);
            case 305:
                return invoke$305(this, obj);
            case 306:
                return invoke$306(this, obj);
            case 307:
                return invoke$307(this, obj);
            case 308:
                return invoke$308(this, obj);
            case 309:
                return invoke$309(this, obj);
            case 310:
                return invoke$310(this, obj);
            case 311:
                return invoke$311(this, obj);
            case 312:
                return invoke$312(this, obj);
            case 313:
                return invoke$313(this, obj);
            case 314:
                return invoke$314(this, obj);
            case 315:
                return invoke$315(this, obj);
            case 316:
                return invoke$316(this, obj);
            case 317:
                return invoke$317(this, obj);
            case 318:
                return invoke$318(this, obj);
            case 319:
                return invoke$319(this, obj);
            case 320:
                return invoke$320(this, obj);
            case 321:
                return invoke$321(this, obj);
            case 322:
                return invoke$322(this, obj);
            case 323:
                return invoke$323(this, obj);
            case 324:
                return invoke$324(this, obj);
            case 325:
                return invoke$325(this, obj);
            case 326:
                return invoke$326(this, obj);
            case 327:
                return invoke$327(this, obj);
            case 328:
                return invoke$328(this, obj);
            case 329:
                return invoke$329(this, obj);
            case 330:
                return invoke$330(this, obj);
            case 331:
                return invoke$331(this, obj);
            case 332:
                return invoke$332(this, obj);
            case 333:
                return invoke$333(this, obj);
            case 334:
                return invoke$334(this, obj);
            case 335:
                return invoke$335(this, obj);
            case 336:
                return invoke$336(this, obj);
            case 337:
                return invoke$337(this, obj);
            case 338:
                return invoke$338(this, obj);
            case 339:
                return invoke$339(this, obj);
            case 340:
                return invoke$340(this, obj);
            case 341:
                return invoke$341(this, obj);
            case 342:
                return invoke$342(this, obj);
            case 343:
                return invoke$343(this, obj);
            case 344:
                return invoke$344(this, obj);
            case 345:
                return invoke$345(this, obj);
            case 346:
                return invoke$346(this, obj);
            case 347:
                return invoke$347(this, obj);
            case 348:
                return invoke$348(this, obj);
            case 349:
                return invoke$349(this, obj);
            case 350:
                return invoke$350(this, obj);
            case 351:
                return invoke$351(this, obj);
            case 352:
                return invoke$352(this, obj);
            case 353:
                return invoke$353(this, obj);
            case 354:
                return invoke$354(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS375S0000000_18(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        Object[] responseList = (Object[]) obj;
        Intrinsics.checkNotNullParameter(responseList, "responseList");
        return responseList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        ((Number) obj).intValue();
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        ((Number) obj).intValue();
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EnsureManager.ensureNotReachHere((Throwable) obj, "GrouponTabUpdateManager");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C759220TjZ setState = (C759220TjZ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C759220TjZ.LIZ(setState, false, false, false, 23);
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C759220TjZ setState = (C759220TjZ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C759220TjZ.LIZ(setState, false, false, true, 15);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EnsureManager.ensureNotReachHere((Throwable) obj, "CloseFriends_MomentListAdapter setData");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C759220TjZ setState = (C759220TjZ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C759220TjZ.LIZ(setState, false, true, false, 23);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        PrivacyPermissionService.LIZIZ.LJJLI((View) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        TextExtraStruct it = (TextExtraStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String hashTagName = it.getHashTagName();
        if (hashTagName == null) {
            return "";
        }
        return hashTagName;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        TextExtraStruct it = (TextExtraStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String hashTagName = it.getHashTagName();
        if (hashTagName == null) {
            return "";
        }
        return hashTagName;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        Intrinsics.checkNotNullParameter((EventMapBuilder) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        PublishPermissionConfigDSL permission = (PublishPermissionConfigDSL) obj;
        Intrinsics.checkNotNullParameter(permission, "$this$permission");
        permission.setEnableOnlySocialPermission(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        PublishPermissionConfigDSL permission = (PublishPermissionConfigDSL) obj;
        Intrinsics.checkNotNullParameter(permission, "$this$permission");
        permission.setEnableOnlySocialPermission(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        IAVPublishExtension it = (IAVPublishExtension) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onDestroy();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        Intrinsics.checkNotNullParameter((EventMapBuilder) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        IAVPublishExtension it = (IAVPublishExtension) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onResume();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        DBBaseField it = (DBBaseField) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.buildCreateSQL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C545480LKt(null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C545480LKt(null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EditVideoSegment editVideoSegment = (EditVideoSegment) obj;
        if (editVideoSegment != null) {
            return C751060TRl.LIZ(editVideoSegment);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EditVideoSegment editVideoSegment = (EditVideoSegment) obj;
        if (editVideoSegment != null) {
            return C751060TRl.LIZ(editVideoSegment);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        String hashTagName = ((TextExtraStruct) obj).getHashTagName();
        if (hashTagName == null) {
            return "";
        }
        return hashTagName;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        InterfaceC741680SwN it = (InterfaceC741680SwN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        Intrinsics.checkNotNullParameter((EventMapBuilder) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        InfiniPack pack = (InfiniPack) obj;
        Intrinsics.checkNotNullParameter(pack, "pack");
        return new C760290TlI(pack);
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1G59.LIZJ(ToolsLogBusiness.InfiniFramework.LIZIZ, "InfiniPreviewBitmap: get bitmap when onPlayerPrepared");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EnsureManager.ensureNotReachHere((Throwable) obj, "clickTopBannerReqNodeRefreshTask");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        ScrollDirection it = (ScrollDirection) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("event_status", 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C772170UAq setState = (C772170UAq) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C772170UAq.LIZ(setState, false, null, null, 6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C772170UAq setState = (C772170UAq) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C772170UAq.LIZ(setState, false, null, null, 6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C772170UAq setState = (C772170UAq) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C772170UAq.LIZ(setState, true, null, null, 6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C763000Tpf setState = (C763000Tpf) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C763000Tpf.LIZ(setState, false, null, 5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        AlsComponentBuilder attach = (AlsComponentBuilder) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C763000Tpf setState = (C763000Tpf) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C763000Tpf.LIZ(setState, false, null, 6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C763000Tpf setState = (C763000Tpf) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C763000Tpf.LIZ(setState, true, null, 5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        String msg = (String) obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C762300ToX setState = (C762300ToX) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new C762300ToX(null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setAutoLoadMusicId("");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        AlsComponentBuilder attach = (AlsComponentBuilder) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        InterfaceC428940Gl7 updateClipList = (InterfaceC428940Gl7) obj;
        Intrinsics.checkNotNullParameter(updateClipList, "$this$updateClipList");
        updateClipList.LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C767720TxH setState = (C767720TxH) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C767720TxH.LIZ(setState, false, 0, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C767720TxH setState = (C767720TxH) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C767720TxH.LIZ(setState, true, 0, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setAutoLoadMusicId("AUTO_LOAD_FIRST");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C767930Txc setState = (C767930Txc) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C767930Txc.LIZ(setState, false, null, null, 6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C767930Txc setState = (C767930Txc) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C767930Txc.LIZ(setState, true, null, null, 6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        BeautyMetadata it = (BeautyMetadata) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getBeautyName();
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        BeautyMetadata it = (BeautyMetadata) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getBeautyStrength();
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        BeautyMetadata it = (BeautyMetadata) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getBeautyId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        BeautyMetadata it = (BeautyMetadata) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getBeautyRes();
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C531260Kll it = (C531260Kll) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        BeautyMetadata it = (BeautyMetadata) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getBeautyValid();
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1I2B preStrategy = (C1I2B) obj;
        Intrinsics.checkNotNullParameter(preStrategy, "preStrategy");
        return new C757050Tg4(preStrategy);
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1I2B preStrategy = (C1I2B) obj;
        Intrinsics.checkNotNullParameter(preStrategy, "preStrategy");
        return new C757050Tg4(preStrategy);
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C733480Sj9 it = (C733480Sj9) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ProfileManager.VERSION;
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EditVideoSegment it = (EditVideoSegment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getVideoFileInfo().getResolution();
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        VideoFileInfo it = (VideoFileInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getResolution();
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        VideoFileInfo it = (VideoFileInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.getBitrate());
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        VideoFileInfo it = (VideoFileInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.getFps());
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        InfiniPackData pack = (InfiniPackData) obj;
        Intrinsics.checkNotNullParameter(pack, "pack");
        return C749530TLo.LIZ(pack).LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        InfiniPackData pack = (InfiniPackData) obj;
        Intrinsics.checkNotNullParameter(pack, "pack");
        return C749530TLo.LIZ(pack).LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        InfiniPackData pack = (InfiniPackData) obj;
        Intrinsics.checkNotNullParameter(pack, "pack");
        return C749530TLo.LIZIZ(pack).LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        InterfaceC753490TaK it = (InterfaceC753490TaK) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJ(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        BaseResponse it = (BaseResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("event_status", 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        Intrinsics.checkNotNullParameter((EventMapBuilder) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        InfiniFilterData it = (InfiniFilterData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getFilters();
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        AlsComponentBuilder attach = (AlsComponentBuilder) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        InfiniPackData it = (InfiniPackData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getFilterModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        NewBeautyModel it = (NewBeautyModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String effectId = it.getEffectId();
        if (effectId == null) {
            return "";
        }
        return effectId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        InfiniPackData it = (InfiniPackData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(InfiniPackDataReviewerExtKt.LJJLIIJ(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        InfiniPackData it = (InfiniPackData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getFilterData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        InfiniPackData it = (InfiniPackData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getFilterData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        String hexString = Integer.toHexString(((TextStickerData) obj).getColor());
        Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
        return hexString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return String.valueOf(((TextStickerData) obj).getBgMode());
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return String.valueOf(((TextStickerData) obj).getAlign());
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        String hexString = Integer.toHexString(((TextStickerData) obj).getColor());
        Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
        return hexString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return String.valueOf(((TextStickerData) obj).getBgMode());
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        return String.valueOf(((TextStickerData) obj).getAlign());
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return VideoPublishEditModel.assembleUser(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C0SDQ it = (C0SDQ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        Intent it = (Intent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C0TJX.LIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        boolean z;
        List events = (List) obj;
        Intrinsics.checkNotNullParameter(events, "events");
        if (events.size() >= 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1395560mJL setState = (C1395560mJL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1395560mJL.LIZ(setState, false, false, true, false, 1023);
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1395560mJL setState = (C1395560mJL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1395560mJL.LIZ(setState, false, false, false, false, 4031);
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1395560mJL setState = (C1395560mJL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1395560mJL.LIZ(setState, true, false, false, false, 4031);
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C0U3P setState = (C0U3P) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U3P.LIZ(setState, true, null, null, null, null, 4087);
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C0U3P setState = (C0U3P) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U3P.LIZ(setState, false, null, new UIEvent(0), null, null, 3583);
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C0U3P setState = (C0U3P) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U3P.LIZ(setState, false, null, new UIEvent(0), null, null, 3583);
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Single.timer(((Number) PublishPagePrePublishStartDelaySwitch.LIZ.getValue()).longValue(), TimeUnit.MILLISECONDS);
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C770100U2r setState = (C770100U2r) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C770100U2r.LIZ(setState, false, false, false, false, null, null, null, 251);
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C770100U2r setState = (C770100U2r) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C770100U2r.LIZ(setState, true, false, false, false, null, null, null, 253);
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C770100U2r setState = (C770100U2r) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C770100U2r.LIZ(setState, false, false, false, false, null, null, null, 243);
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C770100U2r setState = (C770100U2r) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C770100U2r.LIZ(setState, false, true, false, false, null, null, null, 251);
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C770100U2r setState = (C770100U2r) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C770100U2r.LIZ(setState, false, false, false, false, null, null, null, 253);
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        boolean z;
        Anchor it = (Anchor) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getType() != AnchorBusinessType.NO_TYPE.getTYPE()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        ToastOpt.LIZJ(R.string.__res_0x7f110769, AFLambdaS417S0000000_4.get$arr$(44), C765500Tth.LIZIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RecordPermissionMob.LIZIZ(ProfileManager.VERSION);
        RecordPermissionMob.LIZJ("deny");
        RecordPermissionMob.LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RecordPermissionMob.LIZIZ("2");
        RecordPermissionMob.LIZJ("deny");
        RecordPermissionMob.LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C545560LLb.LIZJ.LJFF("VideoSyncSettingItemV2", it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_post_page");
        creativeMobEvent.appendParam("enter_method", "privacy_setting");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        FeaturePublishSettingsDSL settings = (FeaturePublishSettingsDSL) obj;
        Intrinsics.checkNotNullParameter(settings, "$this$settings");
        settings.permission(get$arr$(165));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        if (((Boolean) ((Pair) obj).getSecond()).booleanValue()) {
            PublishScheduler.cancelPrePublish("tansfer_data", null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "origin_text");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "origin_text");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        SlipEffect it = (SlipEffect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof SlipEffect.SlipUnusableEffect) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        String str = (String) obj;
        if (str != null) {
            return new Regex("/data/user/0/").replaceFirst(str, "/data/data/");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        String str = (String) obj;
        if (str != null) {
            return new Regex("/data/data/").replaceFirst(str, "/data/user/0/");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setPreparedMusic(C701690RXo.LJ().LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C763830Tr0 setState = (C763830Tr0) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C763830Tr0.LIZ(setState, false, false, false, false, false, new UIEvent(Unit.INSTANCE), false, false, 447);
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C0U2P setState = (C0U2P) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U2P.LIZ(setState, false, false, false, false, false, 1021);
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C0U2P setState = (C0U2P) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U2P.LIZ(setState, true, false, false, false, false, 1021);
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C0U2P setState = (C0U2P) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U2P.LIZ(setState, false, false, true, false, false, 991);
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C766240Tut setState = (C766240Tut) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C766240Tut.LIZ(setState, null, null, null, 0.0f, null, 111);
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C766240Tut setState = (C766240Tut) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C766240Tut.LIZ(setState, null, null, null, -1.0f, null, 111);
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C766240Tut setState = (C766240Tut) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C766240Tut.LIZ(setState, null, null, null, 0.0f, null, 95);
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C766240Tut setState = (C766240Tut) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C766240Tut.LIZ(setState, null, null, null, -1.0f, null, 111);
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C0U9R setState = (C0U9R) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U9R.LIZ(setState, null, null, null, null, null, null, new C693630R2o(1), NitaOptAB.OPEN_ALL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C0U9R setState = (C0U9R) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U9R.LIZ(setState, null, new C693630R2o(Unit.INSTANCE), null, null, null, null, null, 253);
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C0U9R setState = (C0U9R) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U9R.LIZ(setState, null, new C693630R2o(Unit.INSTANCE), null, null, null, null, null, 253);
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        Effect effect = (Effect) obj;
        Intrinsics.checkNotNullParameter(effect, "effect");
        return Boolean.valueOf(!NoteTemplateExtKt.isNoteTemplate(effect));
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C772170UAq setState = (C772170UAq) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C772170UAq.LIZ(setState, false, null, new C693630R2o(Boolean.TRUE), 3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        SlipEffect it = (SlipEffect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof SlipEffect.SlipUnusableEffect) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!CreativeLoginDSLKt.LJIIIIZZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C0UCJ setState = (C0UCJ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0UCJ.LIZ(setState, false, false, null, false, false, null, 62);
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C0UCJ setState = (C0UCJ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0UCJ.LIZ(setState, true, false, null, false, false, null, 62);
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C0UCJ setState = (C0UCJ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0UCJ.LIZ(setState, false, false, null, false, false, null, 62);
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C0UCJ setState = (C0UCJ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0UCJ.LIZ(setState, true, false, null, false, false, null, 62);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        clip.setType(InfiniResourceMode.IMAGE);
        clip.setFileUrl("place_holder_download_image");
        clip.setFileUri("place_holder_download_image");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        if (!ToolThemeVideoSupportTemplate.LIZ()) {
            audio.setAutoLoadMusicId("");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        boolean z;
        Anchor it = (Anchor) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getType() == 13006) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        InfiniComposer infini = (InfiniComposer) obj;
        Intrinsics.checkNotNullParameter(infini, "$this$infini");
        infini.getPacks().add(CommonUtilsKt.LIZIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C766730Tvg postState = (C766730Tvg) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C766730Tvg.LIZ(postState, 0L, 0L, true, 3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C766740Tvh setState = (C766740Tvh) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        long j = setState.LIZIZ;
        boolean z = setState.LIZJ;
        setState.getClass();
        return new C766740Tvh(true, j, z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1381040lvv setState = (C1381040lvv) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1381040lvv.LIZ(setState, null, false, false, new C693630R2o(Unit.INSTANCE), 0.0f, null, null, 479);
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1381040lvv setState = (C1381040lvv) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1381040lvv.LIZ(setState, null, false, false, null, 0.0f, new JediUnitEvent(), null, 383);
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1381040lvv setState = (C1381040lvv) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1381040lvv.LIZ(setState, null, false, false, null, 0.0f, null, new JediUnitEvent(), 255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1381040lvv setState = (C1381040lvv) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1381040lvv.LIZ(setState, null, false, false, new C693630R2o(Unit.INSTANCE), 0.0f, null, null, 479);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        clip.setType(InfiniResourceMode.IMAGE);
        clip.setFileUrl("place_holder_aweme");
        clip.setFileUri("place_holder_aweme");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1381050lvw setState = (C1381050lvw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1381050lvw.LIZ(setState, null, false, false, false, 0, false, false, null, 0.0f, false, new JediUnitEvent(), null, 393215);
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1381050lvw setState = (C1381050lvw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1381050lvw.LIZ(setState, null, false, false, false, 0, false, false, null, 0.0f, true, null, null, 458751);
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1381050lvw setState = (C1381050lvw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1381050lvw.LIZ(setState, null, false, false, false, 0, false, false, null, 0.0f, false, null, null, 524283);
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1381050lvw setState = (C1381050lvw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1381050lvw.LIZ(setState, null, false, false, true, 0, false, false, null, 0.0f, false, null, null, 524271);
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1381050lvw setState = (C1381050lvw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1381050lvw.LIZ(setState, null, false, false, false, 0, false, false, null, 0.0f, false, null, new JediUnitEvent(), 262143);
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1381050lvw setState = (C1381050lvw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1381050lvw.LIZ(setState, null, false, false, false, 0, false, false, null, 0.0f, false, null, new JediUnitEvent(), 262143);
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1381050lvw setState = (C1381050lvw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1381050lvw.LIZ(setState, null, false, false, false, 0, false, false, null, 0.0f, false, null, null, 458751);
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1381050lvw setState = (C1381050lvw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1381050lvw.LIZ(setState, null, false, false, false, 0, false, false, null, 0.0f, true, null, null, 458751);
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C768020Txl setState = (C768020Txl) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C768020Txl.LIZ(setState, 2, false, false, false, false, null, null, null, 1022);
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C768020Txl setState = (C768020Txl) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C768020Txl.LIZ(setState, 2, false, false, false, false, null, null, null, 1022);
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C768020Txl setState = (C768020Txl) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C768020Txl.LIZ(setState, 1, false, false, false, false, null, null, null, 1022);
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C768020Txl setState = (C768020Txl) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C768020Txl.LIZ(setState, 2, false, false, false, false, null, null, null, 1022);
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C768020Txl setState = (C768020Txl) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C768020Txl.LIZ(setState, 2, false, false, false, false, null, null, null, 1022);
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C768970TzI setState = (C768970TzI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C768970TzI.LIZ(setState, null, null, 0, 0, null, false, false, null, null, null, null, null, null, false, false, 24575);
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C768970TzI setState = (C768970TzI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C768970TzI.LIZ(setState, null, null, 0, 0, null, false, false, null, null, null, null, null, null, false, true, 16383);
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C768970TzI setState = (C768970TzI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C768970TzI.LIZ(setState, null, null, 0, 0, null, false, false, null, null, null, null, null, null, false, false, 16383);
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C768970TzI setState = (C768970TzI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C768970TzI.LIZ(setState, null, null, 0, 0, null, false, false, null, null, null, null, null, null, true, false, 24575);
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        InterfaceC753490TaK it = (InterfaceC753490TaK) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0INE c0ineLJIIIIZZ = it.LJIIIIZZ();
        if (c0ineLJIIIIZZ != null) {
            c0ineLJIIIIZZ.LIZ(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "origin_text");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "origin_text");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishBroadcastReceiver ");
        sb.append(((Throwable) obj).getMessage());
        PublishScheduler.reportError(StringBuilderCache.release(sb), true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("invoke_type", "realStopPublish");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        InfiniPackData it = (InfiniPackData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InfiniEditEffectData editPageEffectData = it.getEditPageEffectData();
        if (editPageEffectData != null) {
            return editPageEffectData.getSlideGenericTemplateModel();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        InfiniPackData it = (InfiniPackData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FilterModel filterModel = it.getFilterModel();
        if (filterModel != null) {
            return filterModel.getEditFilterId();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        boolean z;
        InfiniPackData it = (InfiniPackData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getMode() == InfiniPackMode.MULTI) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = PublishCheck.LJ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("creation_id", str);
        String str3 = PublishCheck.LIZJ;
        if (str3 != null) {
            str2 = str3;
        }
        creativeMobEvent.appendParam("zip_url", str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C739410Ssi it = (C739410Ssi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String uid = it.LIZ.getUid();
        if (uid == null) {
            return "";
        }
        return uid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_method", "published");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_method", "published");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RecordPermissionMob.LIZIZ("2");
        RecordPermissionMob.LIZJ("deny");
        RecordPermissionMob.LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1395560mJL setState = (C1395560mJL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1395560mJL.LIZ(setState, false, false, false, true, 1023);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("xigua_uid", XiguaPublishFragment.E);
        creativeMobEvent.appendParam("douyin_uid", XiguaPublishFragment.F);
        creativeMobEvent.appendParam("is_exclusive", XiguaPublishFragment.G);
        creativeMobEvent.appendParam("tab_name", XiguaPublishFragment.H);
        creativeMobEvent.appendParam("incentive_user", XiguaPublishFragment.I);
        creativeMobEvent.appendParam("button", "comfirm");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("xigua_uid", XiguaPublishFragment.E);
        creativeMobEvent.appendParam("douyin_uid", XiguaPublishFragment.F);
        creativeMobEvent.appendParam("is_exclusive", XiguaPublishFragment.G);
        creativeMobEvent.appendParam("tab_name", XiguaPublishFragment.H);
        creativeMobEvent.appendParam("incentive_user", XiguaPublishFragment.I);
        creativeMobEvent.appendParam("button", "cancel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C759080TjL setState = (C759080TjL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C759080TjL.LIZ(setState, 0, null, false, false, false, false, false, null, null, new UIEvent(new C758990TjC(FocusEditor.CONTENT)), null, null, 0, false, false, false, -268435457, 255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C759080TjL setState = (C759080TjL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C759080TjL.LIZ(setState, 0, null, false, false, false, false, false, null, null, new UIEvent(new C758990TjC(FocusEditor.CONTENT)), null, null, 0, false, false, false, -268435457, 255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C759080TjL setState = (C759080TjL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C759080TjL.LIZ(setState, 0, null, false, false, false, false, false, null, null, null, null, null, 0, false, false, false, -1, 223);
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C759080TjL setState = (C759080TjL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C759080TjL.LIZ(setState, 0, null, false, false, false, false, false, null, null, null, null, null, 0, false, true, false, -1, 239);
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C759080TjL setState = (C759080TjL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C759080TjL.LIZ(setState, 0, null, false, false, false, false, false, null, null, new UIEvent(new C758990TjC(FocusEditor.CONTENT)), null, null, 0, false, false, false, -268435457, 255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C759080TjL setState = (C759080TjL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C759080TjL.LIZ(setState, 0, null, false, false, false, false, false, null, null, new UIEvent(new C758990TjC(FocusEditor.CONTENT)), null, null, 0, false, false, false, -268435457, 255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C759080TjL setState = (C759080TjL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C759080TjL.LIZ(setState, 0, null, false, false, false, false, false, null, null, null, null, null, 0, false, false, false, -32769, 255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("xigua_uid", XiguaPublishFragment.E);
        creativeMobEvent.appendParam("douyin_uid", XiguaPublishFragment.F);
        creativeMobEvent.appendParam("is_exclusive", XiguaPublishFragment.G);
        creativeMobEvent.appendParam("tab_name", XiguaPublishFragment.H);
        creativeMobEvent.appendParam("incentive_user", XiguaPublishFragment.I);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C759080TjL setState = (C759080TjL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C759080TjL.LIZ(setState, 0, null, false, false, false, false, false, null, TitleEditorState.DEFAULT, null, null, null, 0, false, false, false, -134742017, 255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C759080TjL setState = (C759080TjL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C759080TjL.LIZ(setState, 0, null, false, false, false, false, false, null, null, null, new UIEvent(Unit.INSTANCE), null, 0, false, false, false, -536870913, 255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C759080TjL setState = (C759080TjL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C759080TjL.LIZ(setState, 0, null, true, false, false, false, false, null, null, null, null, null, 0, false, false, false, -32769, 255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C759080TjL setState = (C759080TjL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C759080TjL.LIZ(setState, 0, null, false, false, false, false, true, null, null, null, null, null, 0, false, false, false, -524289, 255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C759080TjL setState = (C759080TjL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C759080TjL.LIZ(setState, 0, null, false, false, false, false, false, null, null, new UIEvent(new C758990TjC(FocusEditor.CONTENT)), null, null, 0, false, false, false, -268435457, 255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C759080TjL setState = (C759080TjL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C759080TjL.LIZ(setState, 0, null, false, false, false, false, false, null, null, new UIEvent(C759010TjE.LIZ), null, null, 0, false, false, false, -268435457, 255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C759080TjL setState = (C759080TjL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C759080TjL.LIZ(setState, 0, null, false, false, false, false, false, null, null, new UIEvent(new C758990TjC(FocusEditor.CONTENT)), null, null, 0, false, false, false, -268435457, 255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C759080TjL setState = (C759080TjL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C759080TjL.LIZ(setState, 0, null, true, false, false, false, false, null, TitleEditorState.EXPAND, new UIEvent(new C758990TjC(FocusEditor.AUTO)), null, null, 0, false, false, false, -402685953, 255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C759080TjL setState = (C759080TjL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C759080TjL.LIZ(setState, 0, null, false, false, false, false, false, null, TitleEditorState.DEFAULT, new UIEvent(C759010TjE.LIZ), null, null, 0, false, false, false, -402685953, 255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C759080TjL setState = (C759080TjL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C759080TjL.LIZ(setState, 0, null, false, false, false, false, false, null, TitleEditorState.DEFAULT, new UIEvent(C759010TjE.LIZ), null, null, 0, false, false, false, -402685953, 255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C759080TjL setState = (C759080TjL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C759080TjL.LIZ(setState, 0, null, false, false, false, false, false, null, TitleEditorState.DEFAULT, null, null, null, 0, false, false, false, -134250497, 255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C759080TjL setState = (C759080TjL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C759080TjL.LIZ(setState, 0, null, true, false, false, false, false, null, TitleEditorState.EXPAND, new UIEvent(new C758990TjC(FocusEditor.AUTO)), null, null, 0, false, false, false, -402685953, 255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C759080TjL setState = (C759080TjL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C759080TjL.LIZ(setState, 0, null, false, false, false, false, false, null, TitleEditorState.EXPAND_SMALL, null, null, null, 0, false, false, false, -134217729, 255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C759080TjL setState = (C759080TjL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C759080TjL.LIZ(setState, 0, null, false, false, false, false, false, null, TitleEditorState.FLOAT_SMALL, null, null, null, 0, false, false, false, -134217729, 255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C759080TjL setState = (C759080TjL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C759080TjL.LIZ(setState, 0, null, false, false, false, false, false, null, TitleEditorState.EXPAND, null, null, null, 0, false, false, false, -134217729, 255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C759080TjL setState = (C759080TjL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C759080TjL.LIZ(setState, 0, null, false, false, false, false, false, null, TitleEditorState.FLOAT, null, null, null, 0, false, false, false, -134217729, 255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C759080TjL setState = (C759080TjL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C759080TjL.LIZ(setState, 0, null, false, false, false, false, false, null, null, null, null, new UIEvent(Unit.INSTANCE), 0, false, false, false, UserPublishActiveness.INVALID_VALUE, 255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C759080TjL setState = (C759080TjL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C759080TjL.LIZ(setState, 0, null, false, false, false, false, false, null, null, null, null, null, 0, false, false, true, -1, 223);
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        String originResourcePath;
        InfiniPackData packData = (InfiniPackData) obj;
        Intrinsics.checkNotNullParameter(packData, "packData");
        InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) packData.getOriginDataList());
        if (infiniClipOriginalData != null && (originResourcePath = infiniClipOriginalData.getOriginResourcePath()) != null && originResourcePath.length() != 0) {
            if (FileAdapterUtils.LJIJ(originResourcePath, true)) {
                return C0TM1.LIZIZ(originResourcePath);
            }
            return C0TM1.LIZJ(originResourcePath);
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        InfiniPackData packData = (InfiniPackData) obj;
        Intrinsics.checkNotNullParameter(packData, "packData");
        UploadMediaInfo uploadMediaInfo = new UploadMediaInfo("", 0L, 0L, "");
        String originResourcePath = ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) packData.getOriginDataList())).getOriginResourcePath();
        if (FileAdapterUtils.LJIJ(originResourcePath, true)) {
            uploadMediaInfo.setUploadOrigin(UploadInfoHelper.LJIIIIZZ(originResourcePath));
        } else {
            uploadMediaInfo.setUploadOrigin(UploadInfoHelper.LJIILLIIL(originResourcePath));
        }
        uploadMediaInfo.setCreateTimestamp(-1L);
        uploadMediaInfo.setModifyTimestamp(-1L);
        return uploadMediaInfo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" report storyTab moment migration banner error:");
        sb.append(((Throwable) obj).getMessage());
        sb.append(", but ignore it");
        socialLog.LIZIZ("StoryTabCFMigrationStatusManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        CreationGlobalConfig.RequestApi.Response response = (CreationGlobalConfig.RequestApi.Response) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        C746050T8e c746050T8e = response.c;
        C746070T8g c746070T8g = null;
        if (c746050T8e != null) {
            Integer numLIZ = c746050T8e.LIZ();
            String strLIZIZ = c746050T8e.LIZIZ();
            if (numLIZ != null && numLIZ.intValue() > 0 && strLIZIZ != null && strLIZIZ.length() != 0) {
                c746070T8g = new C746070T8g(numLIZ.intValue(), strLIZIZ);
            }
        }
        return new C0T4R(c746070T8g);
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C0U9R setState = (C0U9R) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U9R.LIZ(setState, null, null, null, null, new Pair(-1, -1), new C693630R2o(Unit.INSTANCE), null, 207);
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C0U9R setState = (C0U9R) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U9R.LIZ(setState, null, null, null, null, new Pair(-1, -1), new C693630R2o(Unit.INSTANCE), null, 207);
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C0U9R setState = (C0U9R) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U9R.LIZ(setState, null, null, null, null, new Pair(-1, -1), new C693630R2o(Unit.INSTANCE), null, 207);
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C0U9R setState = (C0U9R) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U9R.LIZ(setState, null, null, null, null, new Pair(-1, -1), new C693630R2o(Unit.INSTANCE), null, 207);
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1373530ljo setState = (C1373530ljo) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373530ljo.LIZ(setState, false, null, false, false, C772740UCv.LIZ, false, null, null, null, null, null, false, false, 0, 0, null, false, 0, 0, 2097135);
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1373530ljo setState = (C1373530ljo) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373530ljo.LIZ(setState, false, null, false, false, new AbstractC772710UCs() { // from class: X.0UCt
        }, false, null, null, null, null, null, false, false, 0, 0, null, false, 0, 0, 2097135);
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1373530ljo setState = (C1373530ljo) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373530ljo.LIZ(setState, false, null, false, false, C772740UCv.LIZ, false, null, null, null, null, null, false, false, 0, 0, null, false, 0, 0, 2097135);
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1373530ljo setState = (C1373530ljo) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373530ljo.LIZ(setState, false, null, false, false, C772730UCu.LIZ, false, null, null, null, null, null, false, false, 0, 0, null, false, 0, 0, 2097135);
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1373530ljo setState = (C1373530ljo) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373530ljo.LIZ(setState, false, null, false, false, C772740UCv.LIZ, false, null, null, null, null, null, false, false, 0, 0, null, false, 0, 0, 2097135);
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1373530ljo setState = (C1373530ljo) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373530ljo.LIZ(setState, false, null, false, false, null, false, null, null, null, null, null, false, false, 0, 0, null, false, 0, 0, 2097150);
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1373530ljo setState = (C1373530ljo) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373530ljo.LIZ(setState, false, null, false, false, null, false, null, null, null, null, new C693630R2o(Boolean.FALSE), false, false, 0, 0, null, false, 0, 0, 2095103);
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1373530ljo setState = (C1373530ljo) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373530ljo.LIZ(setState, false, null, false, false, null, false, null, null, null, null, null, false, false, 0, 0, null, false, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 1835007);
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1373530ljo setState = (C1373530ljo) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373530ljo.LIZ(setState, false, null, false, false, null, false, null, null, new UIEvent(Boolean.TRUE), null, null, false, false, 0, 0, null, false, 0, 0, 2096639);
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1373530ljo setState = (C1373530ljo) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373530ljo.LIZ(setState, false, null, false, false, null, false, null, null, new UIEvent(Boolean.FALSE), null, null, false, false, 0, 0, null, false, 0, 0, 2096639);
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1373530ljo setState = (C1373530ljo) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373530ljo.LIZ(setState, false, null, false, false, null, false, null, null, null, null, null, false, false, 0, 0, ToolsSeekBarState.Action.DRAG, true, 0, 0, 1900543);
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1373530ljo setState = (C1373530ljo) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373530ljo.LIZ(setState, false, null, false, false, null, false, null, null, null, null, null, false, false, 0, 0, ToolsSeekBarState.Action.RELEASE, false, 0, 0, 1900543);
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1373530ljo setState = (C1373530ljo) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373530ljo.LIZ(setState, true, null, false, false, null, false, null, null, null, null, null, false, false, 0, 0, null, false, 0, 0, 2097150);
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1373530ljo setState = (C1373530ljo) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373530ljo.LIZ(setState, false, null, false, false, null, false, null, null, null, null, new C693630R2o(Boolean.TRUE), false, false, 0, 0, null, false, 0, 0, 2095103);
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C771820U9h setState = (C771820U9h) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C771820U9h.LIZ(setState, null, null, null, null, null, null, null, null, null, null, new C693630R2o(Boolean.FALSE), null, null, 28671);
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C771820U9h setState = (C771820U9h) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C771820U9h.LIZ(setState, null, null, null, null, null, null, null, null, null, null, null, null, new C693630R2o(Boolean.FALSE), 16383);
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C771820U9h setState = (C771820U9h) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C771820U9h.LIZ(setState, null, null, null, null, null, null, null, null, new C693630R2o(C771890U9o.LIZ), null, null, null, null, 31743);
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C771820U9h setState = (C771820U9h) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C771820U9h.LIZ(setState, null, null, null, null, null, null, null, null, new C693630R2o(C771890U9o.LIZ), null, null, null, null, 31743);
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C771820U9h setState = (C771820U9h) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C771820U9h.LIZ(setState, null, null, null, null, null, null, null, null, new C693630R2o(C771900U9p.LIZ), null, null, null, null, 31743);
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C771820U9h setState = (C771820U9h) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C771820U9h.LIZ(setState, null, null, null, null, null, null, null, null, null, null, null, null, new C693630R2o(Boolean.TRUE), 16383);
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        boolean z;
        Anchor it = (Anchor) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getType() == AnchorBusinessType.DUET.getTYPE() && Intrinsics.areEqual(it.isSilentAdd(), Boolean.TRUE)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        boolean z;
        Anchor it = (Anchor) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getType() == AnchorBusinessType.STICKER.getTYPE() && Intrinsics.areEqual(it.isSilentAdd(), Boolean.TRUE)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        boolean z;
        Anchor it = (Anchor) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getType() == AnchorBusinessType.MV.getTYPE() && Intrinsics.areEqual(it.isSilentAdd(), Boolean.TRUE)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        boolean z;
        Anchor it = (Anchor) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getType() == AnchorBusinessType.STICKER.getTYPE() && Intrinsics.areEqual(it.isSilentAdd(), Boolean.TRUE)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        boolean z;
        Anchor it = (Anchor) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getType() == AnchorBusinessType.MV.getTYPE() && Intrinsics.areEqual(it.isSilentAdd(), Boolean.TRUE)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        boolean z;
        Anchor it = (Anchor) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it.getType() == AnchorBusinessType.DUET.getTYPE() || it.getType() == AnchorBusinessType.STICKER.getTYPE() || it.getType() == AnchorBusinessType.MV.getTYPE()) && Intrinsics.areEqual(it.isSilentAdd(), Boolean.TRUE)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        List events = (List) obj;
        Intrinsics.checkNotNullParameter(events, "events");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : events) {
            if (obj2 instanceof C786800Umx) {
                arrayList.add(obj2);
            }
        }
        return Boolean.valueOf(!arrayList.isEmpty());
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1EKF setState = (C1EKF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EKF.LIZ(setState, "edit_clip_duration", 0, 0, null, false, false, false, null, null, null, null, null, null, false, null, 0, 0, 262142);
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1EKF setState = (C1EKF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EKF.LIZ(setState, null, 0, 0, null, false, false, false, null, null, null, null, null, new UIEvent(Unit.INSTANCE), false, null, 0, 0, 253951);
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1EKF setState = (C1EKF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EKF.LIZ(setState, "edit_choose", setState.LIZIZ, setState.LIZJ, null, false, false, false, null, null, null, null, null, null, false, null, 0, 0, 262136);
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1EKF setState = (C1EKF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EKF.LIZ(setState, "edit_clip", 0, 0, null, false, false, false, null, null, null, null, null, null, false, null, 0, 0, 262142);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("xigua_uid", XiguaPublishFragment.E);
        creativeMobEvent.appendParam("douyin_uid", XiguaPublishFragment.F);
        creativeMobEvent.appendParam("is_exclusive", XiguaPublishFragment.G);
        creativeMobEvent.appendParam("tab_name", XiguaPublishFragment.H);
        creativeMobEvent.appendParam("incentive_user", XiguaPublishFragment.I);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1EKF setState = (C1EKF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EKF.LIZ(setState, null, 0, 0, "PAUSE", false, false, false, null, null, null, null, null, null, false, null, 0, 0, 262135);
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1EKF setState = (C1EKF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EKF.LIZ(setState, null, 0, 0, "PLAYING", false, false, false, null, null, null, null, null, null, false, null, 0, 0, 262135);
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1EKF setState = (C1EKF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EKF.LIZ(setState, "edit_clip_duration", 0, 0, null, false, false, false, null, null, null, null, null, null, false, null, 0, 0, 262142);
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1EKF setState = (C1EKF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EKF.LIZ(setState, null, 0, 0, null, false, false, false, null, null, null, null, null, new UIEvent(Unit.INSTANCE), false, null, 0, 0, 253951);
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1EKF setState = (C1EKF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EKF.LIZ(setState, null, 0, 0, "PAUSE", false, false, false, null, null, null, null, null, null, false, null, 0, 0, 262135);
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1EKF setState = (C1EKF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EKF.LIZ(setState, null, 0, 0, "PLAYING", false, false, false, null, null, null, null, null, null, false, null, 0, 0, 262135);
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1EKF setState = (C1EKF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EKF.LIZ(setState, null, 0, 0, null, false, false, false, null, null, null, null, null, new UIEvent(Unit.INSTANCE), false, null, 0, 0, 253951);
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1EKF setState = (C1EKF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EKF.LIZ(setState, null, 0, 0, null, false, false, false, null, null, null, null, null, null, false, null, 0, 0, 245759);
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1EKF setState = (C1EKF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EKF.LIZ(setState, null, 0, 0, null, false, false, false, null, null, null, null, null, null, false, new UIEvent(Unit.INSTANCE), 0, 0, 229375);
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1EKF setState = (C1EKF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EKF.LIZ(setState, null, 0, 0, null, false, false, false, null, null, null, null, null, new UIEvent(Unit.INSTANCE), false, null, 0, 0, 253951);
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C1EKF setState = (C1EKF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EKF.LIZ(setState, null, 0, 0, null, false, false, false, null, null, null, null, null, null, false, null, 0, 0, 245759);
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C768970TzI setState = (C768970TzI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C768970TzI.LIZ(setState, null, null, 0, 0, null, false, false, null, null, new UIEvent(Unit.INSTANCE), null, null, null, false, false, 32255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C768970TzI setState = (C768970TzI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C768970TzI.LIZ(setState, null, null, 0, 0, null, false, false, null, new UIEvent(Unit.INSTANCE), null, null, null, null, false, false, 32511);
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C768970TzI setState = (C768970TzI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C768970TzI.LIZ(setState, null, null, 0, 0, ToolsSeekBarState.Action.DRAG, true, false, null, null, null, null, null, null, false, false, 32719);
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C768970TzI setState = (C768970TzI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C768970TzI.LIZ(setState, null, null, 0, 0, ToolsSeekBarState.Action.RELEASE, false, false, null, null, null, null, null, null, false, false, 32719);
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C768970TzI setState = (C768970TzI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C768970TzI.LIZ(setState, null, null, 0, 0, ToolsSeekBarState.Action.PAUSE, false, false, null, null, null, null, null, null, false, false, 32751);
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C768970TzI setState = (C768970TzI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C768970TzI.LIZ(setState, null, null, 0, 0, ToolsSeekBarState.Action.RESUME, false, false, null, null, null, null, null, null, false, false, 32751);
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        BeautyMetadata beautyMetadataCopy = (BeautyMetadata) obj;
        Intrinsics.checkNotNullParameter(beautyMetadataCopy, "beautyMetadataCopy");
        BeautyMetadata beautyMetadata = new BeautyMetadata();
        beautyMetadata.setBeautyId(beautyMetadataCopy.getBeautyId());
        beautyMetadata.setBeautyName(beautyMetadataCopy.getBeautyName());
        beautyMetadata.setBeautyRes(beautyMetadataCopy.getBeautyRes());
        beautyMetadata.setBeautyStrength(beautyMetadataCopy.getBeautyStrength());
        beautyMetadata.setBeautyValid(beautyMetadataCopy.getBeautyValid());
        return beautyMetadata;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        AwemeDraft it = (AwemeDraft) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AutoRetryController.LJIIIIZZ(it.LJJIII());
        AutoRetryController.LIZLLL.LIZIZ = null;
        C2317371Fga.LJIILLIIL.getClass();
        EventBusWrapper.post(new C0TS6());
        C748320TGx.LIZ.LIZJ(RealStartPublishServiceFrom.NOTIFICATION_AUTO_RETRY, it, ActivityStack.getTopActivity(), "notification", false, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("xigua_uid", XiguaPublishFragment.E);
        creativeMobEvent.appendParam("douyin_uid", XiguaPublishFragment.F);
        creativeMobEvent.appendParam("is_exclusive", XiguaPublishFragment.G);
        creativeMobEvent.appendParam("tab_name", XiguaPublishFragment.H);
        creativeMobEvent.appendParam("incentive_user", XiguaPublishFragment.I);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        BeautyMetadata beautyMetadataCopy = (BeautyMetadata) obj;
        Intrinsics.checkNotNullParameter(beautyMetadataCopy, "beautyMetadataCopy");
        BeautyMetadata beautyMetadata = new BeautyMetadata();
        beautyMetadata.setBeautyId(beautyMetadataCopy.getBeautyId());
        beautyMetadata.setBeautyName(beautyMetadataCopy.getBeautyName());
        beautyMetadata.setBeautyRes(beautyMetadataCopy.getBeautyRes());
        beautyMetadata.setBeautyStrength(beautyMetadataCopy.getBeautyStrength());
        beautyMetadata.setBeautyValid(beautyMetadataCopy.getBeautyValid());
        return beautyMetadata;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("xigua_uid", XiguaPublishFragment.E);
        creativeMobEvent.appendParam("douyin_uid", XiguaPublishFragment.F);
        creativeMobEvent.appendParam("is_exclusive", XiguaPublishFragment.G);
        creativeMobEvent.appendParam("tab_name", XiguaPublishFragment.H);
        creativeMobEvent.appendParam("incentive_user", XiguaPublishFragment.I);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        InfiniUploadException infiniUploadException;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("slides_upload_task_tag task fail errorCode ");
        Integer numValueOf = null;
        if ((th instanceof InfiniUploadException) && (infiniUploadException = (InfiniUploadException) th) != null) {
            numValueOf = Integer.valueOf(infiniUploadException.getErrorCode());
        }
        sb.append(numValueOf);
        sb.append(", msg ");
        sb.append(th.getMessage());
        UploadFrameMonitorHelper.LIZJ(StringBuilderCache.release(sb), true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("xigua_uid", XiguaPublishFragment.E);
        creativeMobEvent.appendParam("douyin_uid", XiguaPublishFragment.F);
        creativeMobEvent.appendParam("is_exclusive", XiguaPublishFragment.G);
        creativeMobEvent.appendParam("tab_name", XiguaPublishFragment.H);
        creativeMobEvent.appendParam("incentive_user", XiguaPublishFragment.I);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        String str;
        InfiniPackFrameMode it = (InfiniPackFrameMode) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('\"');
        int i = C0TM3.LIZ[it.ordinal()];
        if (i != 1) {
            if (i != 2) {
                str = "none";
            } else {
                str = "f_h";
            }
        } else {
            str = "f_w";
        }
        sb.append(str);
        sb.append('\"');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("xigua_uid", XiguaPublishFragment.E);
        creativeMobEvent.appendParam("douyin_uid", XiguaPublishFragment.F);
        creativeMobEvent.appendParam("is_exclusive", XiguaPublishFragment.G);
        creativeMobEvent.appendParam("tab_name", XiguaPublishFragment.H);
        creativeMobEvent.appendParam("type", "change");
        creativeMobEvent.appendParam("incentive_user", XiguaPublishFragment.I);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = PublishCheck.LJ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("creation_id", str);
        String str3 = PublishCheck.LIZJ;
        if (str3 != null) {
            str2 = str3;
        }
        creativeMobEvent.appendParam("zip_url", str2);
        PublishCheck.LIZ.getClass();
        creativeMobEvent.appendParam("hit_models", PublishCheck.LJ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = PublishCheck.LJ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("creation_id", str);
        String str3 = PublishCheck.LIZJ;
        if (str3 != null) {
            str2 = str3;
        }
        creativeMobEvent.appendParam("zip_url", str2);
        PublishCheck.LIZ.getClass();
        creativeMobEvent.appendParam("hit_models", PublishCheck.LJ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = PublishCheck.LJ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("creation_id", str);
        String str3 = PublishCheck.LIZJ;
        if (str3 != null) {
            str2 = str3;
        }
        creativeMobEvent.appendParam("zip_url", str2);
        PublishCheck.LIZ.getClass();
        creativeMobEvent.appendParam("hit_models", PublishCheck.LJ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = PublishCheck.LJ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("creation_id", str);
        String str3 = PublishCheck.LIZJ;
        if (str3 != null) {
            str2 = str3;
        }
        creativeMobEvent.appendParam("zip_url", str2);
        PublishCheck.LIZ.getClass();
        creativeMobEvent.appendParam("hit_models", PublishCheck.LJ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("xigua_uid", XiguaPublishFragment.E);
        creativeMobEvent.appendParam("douyin_uid", XiguaPublishFragment.F);
        creativeMobEvent.appendParam("is_exclusive", XiguaPublishFragment.G);
        creativeMobEvent.appendParam("tab_name", XiguaPublishFragment.H);
        creativeMobEvent.appendParam("incentive_user", XiguaPublishFragment.I);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        FeaturePublishSettingsDSL settings = (FeaturePublishSettingsDSL) obj;
        Intrinsics.checkNotNullParameter(settings, "$this$settings");
        settings.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        settings.setEnableWhiteList(Boolean.TRUE);
        settings.setWhiteList(CollectionsKt__CollectionsKt.listOf((Object[]) new PublishSettingName[]{PublishSettingName.ANCHORS, PublishSettingName.PERMISSION, PublishSettingName.SOCIAL_LAST_SELECT_PERMISSION}));
        settings.extension(AFLambdaS365S0000000_12.get$arr$(750));
        settings.permission(get$arr$(163));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        Object objCreateFailure;
        CreationGlobalConfig.RequestApi.Response response = (CreationGlobalConfig.RequestApi.Response) obj;
        if (Intrinsics.areEqual(response.LJJLIIIJLLLLLLLZ(), Boolean.TRUE) && !TextUtils.isEmpty(response.LJJLIIIJLJLI())) {
            try {
                objCreateFailure = (C746050T8e) C2325508x8.LIZIZ().fromJson(response.LJJLIIIJLJLI(), C746050T8e.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.globalconfig.CreationGlobalConfig$RequestApi$Companion$getConfig$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            response.c = (C746050T8e) objCreateFailure;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        SlipEffect it = (SlipEffect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InsertEffectFilter insertEffectFilter = new InsertEffectFilter();
        Effect effect = C2306291F9c.LIZ(it);
        Intrinsics.checkNotNullParameter(effect, "effect");
        while (true) {
            boolean z = false;
            for (InsertEffectFilter.FilterLogic filterLogic : (List) insertEffectFilter.LIZ.getValue()) {
                if (z || filterLogic.LIZ.invoke(effect).booleanValue()) {
                    z = true;
                }
            }
            return Boolean.valueOf(!z);
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        Pair pair = (Pair) obj;
        if ((!Intrinsics.areEqual(pair.getFirst(), C1373170ljE.LIZIZ) || ((Boolean) pair.getSecond()).booleanValue()) && ((!Intrinsics.areEqual(pair.getFirst(), C1373060lj3.LIZIZ) || ((Boolean) pair.getSecond()).booleanValue() || !ExtensionKt.LJIIJ()) && Intrinsics.areEqual(pair.getFirst(), C1373030lj0.LIZIZ))) {
            EnableVideoTemplateProceedEditOfOneClickFilmFix3250.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        Integer numValueOf;
        AwemeDraft it = (AwemeDraft) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InfiniMomentEditBottomBarComponent.f13414m.getClass();
        String strLJJIJIIJI = it.LJJIJIIJI();
        Intrinsics.checkNotNullExpressionValue(strLJJIJIIJI, "getDraftPrimaryKey(...)");
        Set setLIZ = C756200Teh.LIZ();
        if (setLIZ != null) {
            setLIZ.add(strLJJIJIIJI);
        }
        C521030KOs c521030KOs = C521030KOs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update draft key: ");
        sb.append(strLJJIJIIJI);
        sb.append(", size: ");
        Set setLIZ2 = C756200Teh.LIZ();
        if (setLIZ2 != null) {
            numValueOf = Integer.valueOf(setLIZ2.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C1G59.LJIILJJIL(c521030KOs, "moment_draft", StringBuilderCache.release(sb));
        Keva keva = NewMomentKV.LIZ;
        NewMomentKV.LIZ((String[]) C756200Teh.LIZIZ().toArray(new String[0]));
        IMomentPublishStateService.DefaultImpls.addPublishStateTask$default(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).closeFriendsExternalService().getMomentPublishStateService(), 0, it, null, 4, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        RectF it = (RectF) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.bottom < 0.0f) {
            EventBusWrapper.post(new C769420U0b(false));
        } else {
            float f = it.left;
            float f2 = it.top;
            RectF rectF = new RectF(f, f2, it.right + f, it.bottom + f2);
            RectF rectF2 = AutoCutManager.LJII;
            rectF2.set(rectF);
            AutoCutManager autoCutManager = AutoCutManager.LIZ;
            PreviewApiComponent previewApiComponentLIZJ = AutoCutManager.LIZJ();
            if (previewApiComponentLIZJ != null) {
                previewApiComponentLIZJ.O30(rectF2, true);
            }
            EventBusWrapper.post(new C769420U0b(true));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        RectF it = (RectF) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.bottom < 0.0f) {
            EventBusWrapper.post(new C0U0Y());
        } else {
            float f = it.left;
            float f2 = it.top;
            AutoCutManager.LJII.set(new RectF(f, f2, it.right + f, it.bottom + f2));
            EventBusWrapper.post(new C0U0Y());
            if (((Number) CoverAutoCutFrameExp.LIZ.getValue()).intValue() == 1) {
                AutoCutManager autoCutManager = AutoCutManager.LIZ;
                AutoCutManager.LJ = false;
                AutoCutManager.LIZ(autoCutManager, false, 3);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        InfiniPackData it = (InfiniPackData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = false;
        if (it.getSecurityData().getExtractFramesModel() == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("slides_upload_task_tag ignore mode:");
            sb.append(it.getMode());
            sb.append(" , uuid:");
            sb.append(it.getUuid());
            UploadFrameMonitorHelper.LIZJ(StringBuilderCache.release(sb), false);
        }
        if (it.getSecurityData().getExtractFramesModel() != null) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        C20969083g c20969083g;
        C0TVZ it = (C0TVZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("slides_upload_task_tag upload success type ");
        sb.append(it.LJII);
        sb.append(" , uri ");
        sb.append(it.LIZJ);
        UploadFrameMonitorHelper.LIZJ(StringBuilderCache.release(sb), false);
        if (it.LJII == 1) {
            final String str = it.LIZIZ;
            final String str2 = null;
            final String str3 = it.LIZJ;
            final int i = 1;
            c20969083g = new Object(str, i, str2, str3, str2) { // from class: X.083g

                @SerializedName("tos_uri")
                public final String LIZ;

                @SerializedName("type")
                public final int LIZIZ;

                @SerializedName("video_zip_uri")
                public final String LIZJ;

                @SerializedName("image_uris")
                public final String LIZLLL;

                @SerializedName("record_effect_info")
                public String LJ;

                public final boolean equals(Object obj2) {
                    if (this == obj2) {
                        return true;
                    }
                    if (!(obj2 instanceof C20969083g)) {
                        return false;
                    }
                    C20969083g c20969083g2 = (C20969083g) obj2;
                    return Intrinsics.areEqual(this.LIZ, c20969083g2.LIZ) && this.LIZIZ == c20969083g2.LIZIZ && Intrinsics.areEqual(this.LIZJ, c20969083g2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20969083g2.LIZLLL) && Intrinsics.areEqual(this.LJ, c20969083g2.LJ);
                }

                public final int hashCode() {
                    String str4 = this.LIZ;
                    int iHashCode = (((str4 == null ? 0 : str4.hashCode()) * 31) + this.LIZIZ) * 31;
                    String str5 = this.LIZJ;
                    int iHashCode2 = (iHashCode + (str5 == null ? 0 : str5.hashCode())) * 31;
                    String str6 = this.LIZLLL;
                    int iHashCode3 = (iHashCode2 + (str6 == null ? 0 : str6.hashCode())) * 31;
                    String str7 = this.LJ;
                    return iHashCode3 + (str7 != null ? str7.hashCode() : 0);
                }

                public final String toString() {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SlidesVframeItem(tosUri=");
                    sb2.append(this.LIZ);
                    sb2.append(", type=");
                    sb2.append(this.LIZIZ);
                    sb2.append(", videoZipUri=");
                    sb2.append(this.LIZJ);
                    sb2.append(", imageUris=");
                    sb2.append(this.LIZLLL);
                    sb2.append(", recordEffectInfo=");
                    sb2.append(this.LJ);
                    sb2.append(')');
                    return StringBuilderCache.release(sb2);
                }

                public final void LIZ(String str4) {
                    this.LJ = str4;
                }

                {
                    this.LIZ = str;
                    this.LIZIZ = i;
                    this.LIZJ = str2;
                    this.LIZLLL = str3;
                    this.LJ = str2;
                }
            };
        } else {
            final String str4 = it.LIZIZ;
            final int i2 = 0;
            final String str5 = it.LIZJ;
            final String str6 = null;
            c20969083g = new Object(str4, i2, str5, str6, str6) { // from class: X.083g

                @SerializedName("tos_uri")
                public final String LIZ;

                @SerializedName("type")
                public final int LIZIZ;

                @SerializedName("video_zip_uri")
                public final String LIZJ;

                @SerializedName("image_uris")
                public final String LIZLLL;

                @SerializedName("record_effect_info")
                public String LJ;

                public final boolean equals(Object obj2) {
                    if (this == obj2) {
                        return true;
                    }
                    if (!(obj2 instanceof C20969083g)) {
                        return false;
                    }
                    C20969083g c20969083g2 = (C20969083g) obj2;
                    return Intrinsics.areEqual(this.LIZ, c20969083g2.LIZ) && this.LIZIZ == c20969083g2.LIZIZ && Intrinsics.areEqual(this.LIZJ, c20969083g2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20969083g2.LIZLLL) && Intrinsics.areEqual(this.LJ, c20969083g2.LJ);
                }

                public final int hashCode() {
                    String str42 = this.LIZ;
                    int iHashCode = (((str42 == null ? 0 : str42.hashCode()) * 31) + this.LIZIZ) * 31;
                    String str52 = this.LIZJ;
                    int iHashCode2 = (iHashCode + (str52 == null ? 0 : str52.hashCode())) * 31;
                    String str62 = this.LIZLLL;
                    int iHashCode3 = (iHashCode2 + (str62 == null ? 0 : str62.hashCode())) * 31;
                    String str7 = this.LJ;
                    return iHashCode3 + (str7 != null ? str7.hashCode() : 0);
                }

                public final String toString() {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SlidesVframeItem(tosUri=");
                    sb2.append(this.LIZ);
                    sb2.append(", type=");
                    sb2.append(this.LIZIZ);
                    sb2.append(", videoZipUri=");
                    sb2.append(this.LIZJ);
                    sb2.append(", imageUris=");
                    sb2.append(this.LIZLLL);
                    sb2.append(", recordEffectInfo=");
                    sb2.append(this.LJ);
                    sb2.append(')');
                    return StringBuilderCache.release(sb2);
                }

                public final void LIZ(String str42) {
                    this.LJ = str42;
                }

                {
                    this.LIZ = str4;
                    this.LIZIZ = i2;
                    this.LIZJ = str5;
                    this.LIZLLL = str6;
                    this.LJ = str6;
                }
            };
        }
        if (!TextUtils.isEmpty(it.LJ.getStickerIds())) {
            c20969083g.LIZ(it.LJ.getStickerIds());
        }
        return c20969083g;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        Object objCreateFailure;
        SQLiteDatabase readDB = (SQLiteDatabase) obj;
        Intrinsics.checkNotNullParameter(readDB, "$this$readDB");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n                SELECT * FROM ");
        DraftQueryComponent draftQueryComponent = DraftQueryComponent.LJFF;
        sb.append(draftQueryComponent.LJ().getTableName());
        sb.append(" \n                WHERE video_path LIKE '%creation%' OR video_path LIKE '%check_point%' \n                ORDER BY time DESC\n            ");
        Object obj2 = null;
        try {
            Cursor cursorRawQuery = readDB.rawQuery(StringBuilderCache.release(sb), null);
            try {
                Intrinsics.checkNotNull(cursorRawQuery);
                if (C751240TSd.LIZIZ(cursorRawQuery) > 0 && C751240TSd.LIZJ(cursorRawQuery)) {
                    Intrinsics.checkNotNullParameter(cursorRawQuery, "<this>");
                    Object objNewInstance = draftQueryComponent.LJ.newInstance();
                    Intrinsics.checkNotNullExpressionValue(objNewInstance, "newInstance(...)");
                    BaseTableEntity baseTableEntity = (BaseTableEntity) objNewInstance;
                    baseTableEntity.resetByCursor(cursorRawQuery);
                    objCreateFailure = C0TQ7.LIZ((DraftEntity) baseTableEntity);
                } else {
                    objCreateFailure = null;
                }
                CloseableKt.closeFinally(cursorRawQuery, null);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.dat1.co.DraftQueryComponent$queryCheckPointDraft$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        th = th2;
                        CloseableKt.closeFinally(cursorRawQuery, th);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = null;
                }
            }
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.t.dr.dat1.co.DraftQueryComponent$queryCheckPointDraft$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th4);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1873isSuccessimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EcgTraceSpans.LIZ.LIZJ("check_point", "数据库v2", "查询CheckPoint", thM1869exceptionOrNullimpl);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj2 = objCreateFailure;
        }
        return (AwemeDraft) obj2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        SlideGenericTemplateModel slideGenericTemplateModel;
        InfiniPackData it = (InfiniPackData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String name = null;
        if (InfiniPackDataReviewerExtKt.LJIIZILJ(it)) {
            InfiniEditEffectData editPageEffectData = it.getEditPageEffectData();
            if (editPageEffectData != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null && StringExtKt.isNotNullOrEmpty(slideGenericTemplateModel.getTemplateId())) {
                return new Pair(slideGenericTemplateModel.getTemplateId(), slideGenericTemplateModel.getTemplateName());
            }
            InfiniEditEffectData editPageEffectData2 = it.getEditPageEffectData();
            if (editPageEffectData2 == null || !StringExtKt.isNotNullOrEmpty(editPageEffectData2.getMStickerID())) {
                return null;
            }
            String mStickerID = editPageEffectData2.getMStickerID();
            Effect effect = editPageEffectData2.getImageTemplateModel().getEffect();
            if (effect != null) {
                name = effect.getName();
            }
            return new Pair(mStickerID, name);
        }
        InfiniEditEffectData editPageEffectData3 = it.getEditPageEffectData();
        if (editPageEffectData3 == null || !StringExtKt.isNotNullOrEmpty(editPageEffectData3.getMStickerID())) {
            return null;
        }
        String mStickerID2 = editPageEffectData3.getMStickerID();
        Effect effect2 = editPageEffectData3.getImageTemplateModel().getEffect();
        if (effect2 != null) {
            name = effect2.getName();
        }
        return new Pair(mStickerID2, name);
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        long fileSize;
        long fileSize2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2268221DjV.LIZIZ());
        Intrinsics.checkNotNullExpressionValue(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "getFilesDir(...)");
        File fileLIZLLL = fileProvider.LIZLLL(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "effect");
        InterfaceC1900670zS2 fileProvider2 = C2268221DjV.LIZ().LIZ().getFileProvider();
        String sFilterDir = C1FEY.LJIILL;
        Intrinsics.checkNotNullExpressionValue(sFilterDir, "sFilterDir");
        File file = fileProvider2.getFile(sFilterDir);
        File file2 = C2268221DjV.LIZ().LIZ().getFileProvider().getFile(C2268221DjV.LIZ().LJLJL().LIZJ().LIZLLL());
        long fileSize3 = 0;
        if (fileLIZLLL.exists()) {
            Keva keva = C0RIS.LIZ;
            fileSize = IOUtils.getFileSize(fileLIZLLL.getAbsolutePath());
        } else {
            fileSize = 0;
        }
        if (file.exists()) {
            Keva keva2 = C0RIS.LIZ;
            fileSize2 = IOUtils.getFileSize(file.getAbsolutePath());
        } else {
            fileSize2 = 0;
        }
        if (file2.exists()) {
            Keva keva3 = C0RIS.LIZ;
            fileSize3 = IOUtils.getFileSize(file2.getAbsolutePath());
        }
        creativeMobEvent.appendParam("effect_size", fileSize);
        creativeMobEvent.appendParam("filter_size", fileSize2);
        creativeMobEvent.appendParam("mv_size", fileSize3);
        creativeMobEvent.appendParam("storage_size", fileSize + fileSize2 + fileSize3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS375S0000000_18 aFLambdaS375S0000000_18, Object obj) {
        boolean z;
        InfiniPackData it = (InfiniPackData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((LivePhotoSaveLocalSwitch.LIZ() & 8) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!InfiniPackDataReviewerExtKt.LJJJLL(it) && !InfiniPackDataReviewerExtKt.LJJL(it)) {
            if (it.getMode() == InfiniPackMode.SINGLE_VIDEO) {
                PublishImageModel publishImageModel = new PublishImageModel(it.getUuid(), C0TGL.LIZIZ(it).getOutputPath(), C0TGL.LIZIZ(it).getHeight(), C0TGL.LIZIZ(it).getWidth(), ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) it.getOriginDataList())).getDraftDirFilePath());
                publishImageModel.setUri(C0TGL.LIZIZ(it).getUploadTosKey());
                publishImageModel.setVideoId(C0TGL.LIZJ(it).getVideoId());
                publishImageModel.setReadText(InfiniPackDataReviewerExtKt.LJJI(it));
                return publishImageModel;
            }
            if (it.getMode() == InfiniPackMode.SINGLE_IMAGE) {
                PublishImageModel publishImageModel2 = new PublishImageModel(it.getUuid(), C0TGL.LIZ(it).getOutputPath(), C0TGL.LIZ(it).getHeight(), C0TGL.LIZ(it).getWidth(), ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) it.getOriginDataList())).getDraftDirFilePath());
                publishImageModel2.setUri(C0TGL.LIZ(it).getUploadTosKey());
                return publishImageModel2;
            }
            throw new IllegalArgumentException("unsupported pack mode");
        }
        String uuid = it.getUuid();
        Object objLIZ = C23659098s.LIZ(Boolean.valueOf(z), C0TGL.LIZ(it).getOutputPath());
        String outputPath = C0TGL.LIZIZ(it).getOutputPath();
        if (objLIZ == null) {
            objLIZ = outputPath;
        }
        PublishImageModel publishImageModel3 = new PublishImageModel(uuid, (String) objLIZ, C0TGL.LIZ(it).getHeight(), C0TGL.LIZ(it).getWidth(), ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) it.getOriginDataList())).getDraftDirFilePath());
        publishImageModel3.setUri(C0TGL.LIZ(it).getUploadTosKey());
        Object objLIZ2 = C23659098s.LIZ(Boolean.valueOf(z), C0TGL.LIZ(it).getUploadTosKey());
        String uploadTosKey = C0TGL.LIZIZ(it).getUploadTosKey();
        if (objLIZ2 == null) {
            objLIZ2 = uploadTosKey;
        }
        publishImageModel3.setVideoCoverUri((String) objLIZ2);
        publishImageModel3.setVideoId(C0TGL.LIZJ(it).getVideoId());
        if (!InfiniPackDataReviewerExtKt.LJJLIIIJLJLI(it)) {
            publishImageModel3.setClipType(5);
            publishImageModel3.setLivePhotoType(InfiniPackDataReviewerExtKt.LIZ(it, publishImageModel3.getClipType()));
        } else {
            publishImageModel3.setClipType(4);
        }
        publishImageModel3.setReadText(InfiniPackDataReviewerExtKt.LJJI(it));
        return publishImageModel3;
    }
}
