package kotlin.jvm.internal;

import X.C1GSV;
import X.C428260Gk1;
import X.C505260Jkv;
import X.C520490KMq;
import X.C520610KNc;
import X.C527930KgO;
import X.C529570Kj2;
import X.C688270QsQ;
import X.C765500Tth;
import X.C779860Ubl;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.comment.settings.PoiCommentFlowOptExperiment;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.creation.ComposerExt;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.business.sharemergepage.util.ShareMergeDownloader;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper$handleMessageInfoOtherResponse$1;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupPFPBatchResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.bizCell.stickTop.BusinessSessionStickTopManager;
import com.ss.android.ugc.aweme.im.sdk.utils.bizCell.stickTop.ExternalSessionStickTopManager;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.composer.camera.CameraComposerDsl;
import com.ss.android.ugc.aweme.services.composer.camera.CameraStickerDSL;
import com.ss.android.ugc.aweme.services.composer.camera.EffectDsl;
import com.ss.android.ugc.aweme.services.composer.common.ActivityDsl;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.ChallengeDsl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.common.LandingStrategyDsl;
import com.ss.android.ugc.aweme.services.composer.common.PublishHotSpotDsl;
import com.ss.android.ugc.aweme.services.composer.common.StartPageDsl;
import com.ss.android.ugc.aweme.services.composer.common.TextDsl;
import com.ss.android.ugc.aweme.services.composer.common.TextExtraDsl;
import com.ss.android.ugc.aweme.services.composer.edit.BasicInfoDsl;
import com.ss.android.ugc.aweme.services.composer.edit.EditorEffectDSL;
import com.ss.android.ugc.aweme.services.composer.edit.EditorInstanceDSL;
import com.ss.android.ugc.aweme.services.composer.edit.EditorResourceDSL;
import com.ss.android.ugc.aweme.services.composer.edit.GlobalStickersConfigDSL;
import com.ss.android.ugc.aweme.services.composer.edit.ImageAlbumDsl;
import com.ss.android.ugc.aweme.services.composer.edit.ImageDsl;
import com.ss.android.ugc.aweme.services.composer.edit.ImportDsl;
import com.ss.android.ugc.aweme.services.composer.edit.ImportModelDsl;
import com.ss.android.ugc.aweme.services.composer.edit.InfiniComposerDSL;
import com.ss.android.ugc.aweme.services.composer.edit.MusicDsl;
import com.ss.android.ugc.aweme.services.composer.edit.QuickFlashStickerConfigDSL;
import com.ss.android.ugc.aweme.services.composer.edit.RichTextDsl;
import com.ss.android.ugc.aweme.services.composer.flow.FlowAlbumDSL;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfigDSL;
import com.ss.android.ugc.aweme.services.composer.flow.FlowControlDSL;
import com.ss.android.ugc.aweme.services.composer.flow.FlowEditorDSL;
import com.ss.android.ugc.aweme.services.composer.publish.AnchorDsl;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerDsl;
import com.ss.android.ugc.aweme.services.external.IEffectFetchService;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Canvas;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Image;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Import;
import com.ss.android.ugc.aweme.services.social.composer.slabs.ImportModel;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Mob;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Music;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Segment;
import com.ss.android.ugc.aweme.services.social.composer.slabs.TextSticker;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.aweme.virgo.tasker.utils.TaskerTrackManager;
import com.ss.android.ugc.dynamic.network.api.ActivityInfoApi;
import com.ss.android.ugc.dynamic.network.api.PreloadImageApi;
import com.ss.android.ugc.dynamic.preload.ResourcePreloader;
import com.ss.android.ugc.dynamic.utils.DynamicToolsHelperKt;
import com.ss.android.ugc.dynamic.utils.StatusCodeException;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.aweme.EditorResourceFileType;
import com.ss.ugc.aweme.creation.publish.AnchorInteractionType;
import com.ss.ugc.aweme.music.MusicConfigStrategy;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.net.URI;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ALambdaS63S1000000_12 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        return aLambdaS63S1000000_12.s0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        return aLambdaS63S1000000_12.s0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        return aLambdaS63S1000000_12.s0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        return aLambdaS63S1000000_12.s0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        return aLambdaS63S1000000_12.s0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        return aLambdaS63S1000000_12.s0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        return aLambdaS63S1000000_12.s0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS63S1000000_12(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EffectDsl effect = (EffectDsl) obj;
        Intrinsics.checkNotNullParameter(effect, "$this$effect");
        effect.setId(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        ImportModel image = (ImportModel) obj;
        Intrinsics.checkNotNullParameter(image, "$this$image");
        image.setPath(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        ImportModel video = (ImportModel) obj;
        Intrinsics.checkNotNullParameter(video, "$this$video");
        video.setPath(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        BasicInfoDsl basic = (BasicInfoDsl) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.setCreationId(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        ImageDsl image = (ImageDsl) obj;
        Intrinsics.checkNotNullParameter(image, "$this$image");
        image.setPath(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        MusicDsl music = (MusicDsl) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setMusicId(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorEffectDSL effect = (EditorEffectDSL) obj;
        Intrinsics.checkNotNullParameter(effect, "$this$effect");
        effect.setEffectId(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        ImportModel video = (ImportModel) obj;
        Intrinsics.checkNotNullParameter(video, "$this$video");
        video.setPath(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        Segment segment = (Segment) obj;
        Intrinsics.checkNotNullParameter(segment, "$this$segment");
        segment.setPath(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        ImportModel video = (ImportModel) obj;
        Intrinsics.checkNotNullParameter(video, "$this$video");
        video.setPath(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        ImportModel image = (ImportModel) obj;
        Intrinsics.checkNotNullParameter(image, "$this$image");
        image.setPath(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        ImportModel video = (ImportModel) obj;
        Intrinsics.checkNotNullParameter(video, "$this$video");
        video.setPath(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        ImportModel image = (ImportModel) obj;
        Intrinsics.checkNotNullParameter(image, "$this$image");
        image.setPath(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        Music music = (Music) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setId(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        MusicDsl music = (MusicDsl) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setMusicId(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        Segment segment = (Segment) obj;
        Intrinsics.checkNotNullParameter(segment, "$this$segment");
        segment.setPath(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        Segment segment = (Segment) obj;
        Intrinsics.checkNotNullParameter(segment, "$this$segment");
        segment.setPath(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        ImportModel video = (ImportModel) obj;
        Intrinsics.checkNotNullParameter(video, "$this$video");
        video.setPath(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        ImportModelDsl video = (ImportModelDsl) obj;
        Intrinsics.checkNotNullParameter(video, "$this$video");
        video.setPath(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        TextDsl text = (TextDsl) obj;
        Intrinsics.checkNotNullParameter(text, "$this$text");
        text.setBody(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        TextDsl text = (TextDsl) obj;
        Intrinsics.checkNotNullParameter(text, "$this$text");
        text.setBody(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        MusicDsl music = (MusicDsl) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setMusicId(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        QuickFlashStickerConfigDSL quickFlashSticker = (QuickFlashStickerConfigDSL) obj;
        Intrinsics.checkNotNullParameter(quickFlashSticker, "$this$quickFlashSticker");
        quickFlashSticker.setTextInfo(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        BasicInfoDsl basic = (BasicInfoDsl) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.setCreationId(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        ImageDsl image = (ImageDsl) obj;
        Intrinsics.checkNotNullParameter(image, "$this$image");
        image.setPath(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        Image image = (Image) obj;
        Intrinsics.checkNotNullParameter(image, "$this$image");
        image.setPath(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        ImportModel video = (ImportModel) obj;
        Intrinsics.checkNotNullParameter(video, "$this$video");
        video.setPath(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        ImportModel image = (ImportModel) obj;
        Intrinsics.checkNotNullParameter(image, "$this$image");
        image.setPath(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        ActivityDsl activity = (ActivityDsl) obj;
        Intrinsics.checkNotNullParameter(activity, "$this$activity");
        activity.setActivityExtraJson(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        CancellableContinuation it = (CancellableContinuation) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerExt.LIZLLL(aLambdaS63S1000000_12.s0, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        CancellableContinuation it = (CancellableContinuation) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerExt.LIZLLL(aLambdaS63S1000000_12.s0, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        QuickFlashStickerConfigDSL quickFlashSticker = (QuickFlashStickerConfigDSL) obj;
        Intrinsics.checkNotNullParameter(quickFlashSticker, "$this$quickFlashSticker");
        quickFlashSticker.setTextInfo(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorEffectDSL effect = (EditorEffectDSL) obj;
        Intrinsics.checkNotNullParameter(effect, "$this$effect");
        effect.setEffectId(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        QuickFlashStickerConfigDSL quickFlashSticker = (QuickFlashStickerConfigDSL) obj;
        Intrinsics.checkNotNullParameter(quickFlashSticker, "$this$quickFlashSticker");
        quickFlashSticker.setTextInfo(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        PublishHotSpotDsl hotspot = (PublishHotSpotDsl) obj;
        Intrinsics.checkNotNullParameter(hotspot, "$this$hotspot");
        hotspot.setKeyword(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        ImportModelDsl image = (ImportModelDsl) obj;
        Intrinsics.checkNotNullParameter(image, "$this$image");
        image.setPath(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        ImportModelDsl video = (ImportModelDsl) obj;
        Intrinsics.checkNotNullParameter(video, "$this$video");
        video.setPath(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        Image image = (Image) obj;
        Intrinsics.checkNotNullParameter(image, "$this$image");
        image.setPath(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        ImportModel video = (ImportModel) obj;
        Intrinsics.checkNotNullParameter(video, "$this$video");
        video.setPath(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        ImportModel image = (ImportModel) obj;
        Intrinsics.checkNotNullParameter(image, "$this$image");
        image.setPath(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        Image image = (Image) obj;
        Intrinsics.checkNotNullParameter(image, "$this$image");
        image.setPath(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        ImportModel video = (ImportModel) obj;
        Intrinsics.checkNotNullParameter(video, "$this$video");
        video.setPath(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        StartPageDsl startPage = (StartPageDsl) obj;
        Intrinsics.checkNotNullParameter(startPage, "$this$startPage");
        startPage.setPage(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        QuickFlashStickerConfigDSL quickFlashSticker = (QuickFlashStickerConfigDSL) obj;
        Intrinsics.checkNotNullParameter(quickFlashSticker, "$this$quickFlashSticker");
        quickFlashSticker.setTextInfo(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        QuickFlashStickerConfigDSL quickFlashSticker = (QuickFlashStickerConfigDSL) obj;
        Intrinsics.checkNotNullParameter(quickFlashSticker, "$this$quickFlashSticker");
        quickFlashSticker.setTextInfo(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        com.ss.android.ugc.aweme.services.composer.camera.MusicDsl music = (com.ss.android.ugc.aweme.services.composer.camera.MusicDsl) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        music.setId(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        ShareMergeDownloader.LIZJ.remove(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        ShareMergeDownloader.LIZJ.remove(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorEffectDSL effect = (EditorEffectDSL) obj;
        Intrinsics.checkNotNullParameter(effect, "$this$effect");
        String str = aLambdaS63S1000000_12.s0;
        if (str == null) {
            str = "";
        }
        effect.setEffectId(str);
        Boolean bool = Boolean.TRUE;
        effect.setAutoApply(bool);
        effect.setAutoOpenPanel(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        Segment segment = (Segment) obj;
        Intrinsics.checkNotNullParameter(segment, "$this$segment");
        String str = aLambdaS63S1000000_12.s0;
        Intrinsics.checkNotNull(str);
        segment.setPath(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        ImageAlbumDsl images = (ImageAlbumDsl) obj;
        Intrinsics.checkNotNullParameter(images, "$this$images");
        images.setCurrentIndex(0);
        images.image(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 107));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorResourceDSL resource = (EditorResourceDSL) obj;
        Intrinsics.checkNotNullParameter(resource, "$this$resource");
        resource.setUrl(aLambdaS63S1000000_12.s0);
        resource.setLocal(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        instance.resource(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 110));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorResourceDSL resource = (EditorResourceDSL) obj;
        Intrinsics.checkNotNullParameter(resource, "$this$resource");
        resource.setUrl(aLambdaS63S1000000_12.s0);
        resource.setLocal(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        instance.resource(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 112));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        C520490KMq it = (C520490KMq) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(TextUtils.equals(it.LIZIZ, aLambdaS63S1000000_12.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        FlowAlbumDSL album = (FlowAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.next(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 115));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setActionTag(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        FlowEditorDSL editor = (FlowEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.next(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 117));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        RichTextDsl richText = (RichTextDsl) obj;
        Intrinsics.checkNotNullParameter(richText, "$this$richText");
        richText.setSignatureContent(aLambdaS63S1000000_12.s0);
        richText.setDefaultShowKeyboard(Boolean.FALSE);
        richText.setResumeMusic(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(aLambdaS63S1000000_12.s0, it.getId()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorResourceDSL resource = (EditorResourceDSL) obj;
        Intrinsics.checkNotNullParameter(resource, "$this$resource");
        resource.setUrl(aLambdaS63S1000000_12.s0);
        resource.setLocal(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        instance.resource(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 124));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorEffectDSL effect = (EditorEffectDSL) obj;
        Intrinsics.checkNotNullParameter(effect, "$this$effect");
        effect.setEffectId(aLambdaS63S1000000_12.s0);
        effect.setAutoApply(Boolean.TRUE);
        effect.setAutoOpenPanel(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        Import r4 = (Import) obj;
        Intrinsics.checkNotNullParameter(r4, "$this$import");
        r4.video(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, NitaOptAB.OPEN_ALL));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        TextExtraDsl hashtagMarker = (TextExtraDsl) obj;
        Intrinsics.checkNotNullParameter(hashtagMarker, "$this$hashtagMarker");
        hashtagMarker.setStart(0);
        hashtagMarker.setEnd(aLambdaS63S1000000_12.s0.length());
        hashtagMarker.setHashtag(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        ChallengeDsl challenge = (ChallengeDsl) obj;
        Intrinsics.checkNotNullParameter(challenge, "$this$challenge");
        challenge.setChallengeIdList(CollectionsKt__CollectionsKt.mutableListOf(aLambdaS63S1000000_12.s0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        TextExtraDsl hashtagMarker = (TextExtraDsl) obj;
        Intrinsics.checkNotNullParameter(hashtagMarker, "$this$hashtagMarker");
        hashtagMarker.setStart(0);
        hashtagMarker.setEnd(aLambdaS63S1000000_12.s0.length());
        hashtagMarker.setHashtag(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setCreationId(aLambdaS63S1000000_12.s0);
        bizData.setContentType(UGCMonitor.TYPE_VIDEO);
        bizData.setShootWay("crbt");
        bizData.setEnterFrom("web");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        LandingStrategyDsl landingStrategy = (LandingStrategyDsl) obj;
        Intrinsics.checkNotNullParameter(landingStrategy, "$this$landingStrategy");
        landingStrategy.setNoLanding(true);
        landingStrategy.setScheme(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorResourceDSL resource = (EditorResourceDSL) obj;
        Intrinsics.checkNotNullParameter(resource, "$this$resource");
        resource.setUrl(aLambdaS63S1000000_12.s0);
        resource.setCache(aLambdaS63S1000000_12.s0);
        resource.setLocal(Boolean.TRUE);
        resource.setFileType(EditorResourceFileType.EDITORRESOURCEFILETYPE_PIC);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        LandingStrategyDsl landingStrategy = (LandingStrategyDsl) obj;
        Intrinsics.checkNotNullParameter(landingStrategy, "$this$landingStrategy");
        landingStrategy.setNoLanding(true);
        landingStrategy.setScheme(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorResourceDSL resource = (EditorResourceDSL) obj;
        Intrinsics.checkNotNullParameter(resource, "$this$resource");
        resource.setUrl(aLambdaS63S1000000_12.s0);
        resource.setLocal(Boolean.TRUE);
        resource.setFileType(EditorResourceFileType.EDITORRESOURCEFILETYPE_PIC);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorResourceDSL resource = (EditorResourceDSL) obj;
        Intrinsics.checkNotNullParameter(resource, "$this$resource");
        resource.setUrl(aLambdaS63S1000000_12.s0);
        resource.setLocal(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        instance.resource(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 14));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.dynamicRecordService().preload(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.dynamicRecordService().preload(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        FlowControlDSL back = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(back, "$this$back");
        back.setEnable(Boolean.TRUE);
        back.setActionTag(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorResourceDSL resource = (EditorResourceDSL) obj;
        Intrinsics.checkNotNullParameter(resource, "$this$resource");
        resource.setUrl(aLambdaS63S1000000_12.s0);
        resource.setLocal(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        instance.resource(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 153));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setUiTag("IMEmojiEditFlowControlUIEditor");
        next.setActionTag(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        FlowEditorDSL editor = (FlowEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.next(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 156));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.editor(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 157));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorResourceDSL resource = (EditorResourceDSL) obj;
        Intrinsics.checkNotNullParameter(resource, "$this$resource");
        resource.setUrl(aLambdaS63S1000000_12.s0);
        resource.setLocal(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorResourceDSL resource = (EditorResourceDSL) obj;
        Intrinsics.checkNotNullParameter(resource, "$this$resource");
        resource.setUrl(aLambdaS63S1000000_12.s0);
        resource.setCache(aLambdaS63S1000000_12.s0);
        resource.setLocal(Boolean.TRUE);
        resource.setFileType(EditorResourceFileType.EDITORRESOURCEFILETYPE_PIC);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        instance.resource(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 159));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        Import r4 = (Import) obj;
        Intrinsics.checkNotNullParameter(r4, "$this$import");
        r4.video(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 161));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorResourceDSL resource = (EditorResourceDSL) obj;
        Intrinsics.checkNotNullParameter(resource, "$this$resource");
        resource.setUrl(aLambdaS63S1000000_12.s0);
        resource.setLocal(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        CameraStickerDSL stickerConfig = (CameraStickerDSL) obj;
        Intrinsics.checkNotNullParameter(stickerConfig, "$this$stickerConfig");
        stickerConfig.quickFlashSticker(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 168));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        instance.resource(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 16));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        TextExtraDsl hashtagMarker = (TextExtraDsl) obj;
        Intrinsics.checkNotNullParameter(hashtagMarker, "$this$hashtagMarker");
        hashtagMarker.setStart(0);
        hashtagMarker.setEnd(aLambdaS63S1000000_12.s0.length());
        hashtagMarker.setHashtag(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        BasicInfoDsl basic = (BasicInfoDsl) obj;
        Intrinsics.checkNotNullParameter(basic, "$this$basic");
        basic.setCover(aLambdaS63S1000000_12.s0);
        basic.setNotSaveDraft(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        LandingStrategyDsl landingStrategy = (LandingStrategyDsl) obj;
        Intrinsics.checkNotNullParameter(landingStrategy, "$this$landingStrategy");
        landingStrategy.setNoLanding(true);
        landingStrategy.setScheme(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorResourceDSL resource = (EditorResourceDSL) obj;
        Intrinsics.checkNotNullParameter(resource, "$this$resource");
        resource.setLocal(Boolean.TRUE);
        resource.setUrl(aLambdaS63S1000000_12.s0);
        resource.setFileType(EditorResourceFileType.EDITORRESOURCEFILETYPE_PIC);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        instance.resource(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 174));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorResourceDSL resource = (EditorResourceDSL) obj;
        Intrinsics.checkNotNullParameter(resource, "$this$resource");
        resource.setLocal(Boolean.TRUE);
        resource.setUrl(aLambdaS63S1000000_12.s0);
        resource.setFileType(EditorResourceFileType.EDITORRESOURCEFILETYPE_VIDEO);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        instance.resource(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 176));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorResourceDSL resource = (EditorResourceDSL) obj;
        Intrinsics.checkNotNullParameter(resource, "$this$resource");
        resource.setUrl(aLambdaS63S1000000_12.s0);
        resource.setLocal(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        instance.resource(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 187));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        infiniEditor.instance(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 188));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        ImportModel video = (ImportModel) obj;
        Intrinsics.checkNotNullParameter(video, "$this$video");
        String str = aLambdaS63S1000000_12.s0;
        Intrinsics.checkNotNull(str);
        video.setPath(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        Import r4 = (Import) obj;
        Intrinsics.checkNotNullParameter(r4, "$this$import");
        r4.video(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        VideoComposer videoComposer = (VideoComposer) obj;
        Intrinsics.checkNotNullParameter(videoComposer, "$this$videoComposer");
        videoComposer.m963import(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 191));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.getId(), aLambdaS63S1000000_12.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("download_type", aLambdaS63S1000000_12.s0);
        creativeMobEvent.appendParam("to_status", "failed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("download_type", aLambdaS63S1000000_12.s0);
        creativeMobEvent.appendParam("to_status", "successful");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        infiniEditor.effect(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        ImageAlbumDsl images = (ImageAlbumDsl) obj;
        Intrinsics.checkNotNullParameter(images, "$this$images");
        images.image(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 19));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorResourceDSL resource = (EditorResourceDSL) obj;
        Intrinsics.checkNotNullParameter(resource, "$this$resource");
        resource.setUrl(aLambdaS63S1000000_12.s0);
        resource.setLocal(Boolean.TRUE);
        resource.setFileType(EditorResourceFileType.EDITORRESOURCEFILETYPE_VIDEO);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        instance.resource(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 21));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorResourceDSL resource = (EditorResourceDSL) obj;
        Intrinsics.checkNotNullParameter(resource, "$this$resource");
        resource.setUrl(aLambdaS63S1000000_12.s0);
        resource.setLocal(Boolean.TRUE);
        resource.setFileType(EditorResourceFileType.EDITORRESOURCEFILETYPE_PIC);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        instance.resource(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 23));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorResourceDSL resource = (EditorResourceDSL) obj;
        Intrinsics.checkNotNullParameter(resource, "$this$resource");
        resource.setUrl(aLambdaS63S1000000_12.s0);
        resource.setLocal(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        instance.resource(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 28));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorResourceDSL resource = (EditorResourceDSL) obj;
        Intrinsics.checkNotNullParameter(resource, "$this$resource");
        resource.setUrl(aLambdaS63S1000000_12.s0);
        resource.setLocal(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        instance.resource(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 30));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        com.ss.android.ugc.aweme.services.composer.camera.MusicDsl music = (com.ss.android.ugc.aweme.services.composer.camera.MusicDsl) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        String str = aLambdaS63S1000000_12.s0;
        if (str != null) {
            music.setId(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorEffectDSL effect = (EditorEffectDSL) obj;
        Intrinsics.checkNotNullParameter(effect, "$this$effect");
        String str = aLambdaS63S1000000_12.s0;
        if (str == null) {
            str = "";
        }
        effect.setEffectId(str);
        Boolean bool = Boolean.TRUE;
        effect.setAutoApply(bool);
        effect.setAutoOpenPanel(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        GlobalStickersConfigDSL globalStickers = (GlobalStickersConfigDSL) obj;
        Intrinsics.checkNotNullParameter(globalStickers, "$this$globalStickers");
        globalStickers.quickFlashSticker(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 39));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        infiniEditor.globalStickers(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 40));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        PublishComposerDsl publish = (PublishComposerDsl) obj;
        Intrinsics.checkNotNullParameter(publish, "$this$publish");
        publish.hotspot(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 42));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        ImportDsl importDsl = (ImportDsl) obj;
        Intrinsics.checkNotNullParameter(importDsl, "$this$import");
        importDsl.image(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 46));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        ImportDsl importDsl = (ImportDsl) obj;
        Intrinsics.checkNotNullParameter(importDsl, "$this$import");
        importDsl.video(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 48));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorResourceDSL resource = (EditorResourceDSL) obj;
        Intrinsics.checkNotNullParameter(resource, "$this$resource");
        resource.setUrl(aLambdaS63S1000000_12.s0);
        resource.setLocal(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        instance.resource(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 50));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        final IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IEffectFetchService effectFetchService = execute.getEffectFetchService();
        final String str = aLambdaS63S1000000_12.s0;
        effectFetchService.fetchAndDownloadEffectById(str, new IEffectDownloadProgressListener() { // from class: X.0JgC
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
            public final void onProgress(Effect effect, int i, long j) {
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect) {
                String effect_id;
                Effect effect2 = effect;
                if (effect2 != null && (effect_id = effect2.getEffect_id()) != null && !StringsKt__StringsKt.isBlank(effect_id)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetchSticker onSuccess stickerId:");
                    sb.append(str);
                    CreativeMonitorExperiment.LIZIZ(4, "SubscribeDownloadEventTask", StringBuilderCache.release(sb));
                    IEffectFetchService effectFetchService2 = execute.getEffectFetchService();
                    Intrinsics.checkNotNull(effect2);
                    final String str2 = str;
                    effectFetchService2.fetchEffect(effect2, new IFetchEffectListener() { // from class: X.0JgD
                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                        public final void onStart(Effect effect3) {
                        }

                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(Effect effect3) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("fetchSticker resources success stickerId:");
                            sb2.append(str2);
                            CreativeMonitorExperiment.LIZIZ(4, "SubscribeDownloadEventTask", StringBuilderCache.release(sb2));
                        }

                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                        public final void onFail(Effect effect3, ExceptionResult e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("fetchSticker resources failed stickerId:");
                            sb2.append(str2);
                            sb2.append(", err:");
                            sb2.append(e.getMsg());
                            CreativeMonitorExperiment.LIZIZ(4, "SubscribeDownloadEventTask", StringBuilderCache.release(sb2));
                        }
                    });
                    return;
                }
                onFail(effect2, new ExceptionResult(2002));
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetchSticker onFail stickerId:");
                sb.append(str);
                sb.append(", err:");
                sb.append(e.getMsg());
                CreativeMonitorExperiment.LIZIZ(4, "SubscribeDownloadEventTask", StringBuilderCache.release(sb));
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        TextExtraDsl hashtagMarker = (TextExtraDsl) obj;
        Intrinsics.checkNotNullParameter(hashtagMarker, "$this$hashtagMarker");
        hashtagMarker.setStart(0);
        hashtagMarker.setEnd(aLambdaS63S1000000_12.s0.length());
        hashtagMarker.setHashtag(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        Mob mob = (Mob) obj;
        Intrinsics.checkNotNullParameter(mob, "$this$mob");
        mob.setEnterFrom("profile_photo_page");
        mob.setContentType("profile_info");
        String str = aLambdaS63S1000000_12.s0;
        if (str != null) {
            mob.setShootWay(str);
        }
        mob.setContentSource("upload");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IEffectFetchService effectFetchService = execute.getEffectFetchService();
        final String str = aLambdaS63S1000000_12.s0;
        effectFetchService.fetchAndDownloadEffectById(str, new IEffectDownloadProgressListener() { // from class: X.0Jco
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
            public final void onProgress(Effect effect, int i, long j) {
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect) {
                String name;
                Effect effect2 = effect;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("道具");
                if (effect2 != null) {
                    name = effect2.getName();
                } else {
                    name = null;
                }
                sb.append(name);
                sb.append(" ,id:");
                sb.append(str);
                sb.append(" 预加载成功");
                StringBuilderCache.release(sb);
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult e) {
                String name;
                Intrinsics.checkNotNullParameter(e, "e");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("道具");
                if (effect != null) {
                    name = effect.getName();
                } else {
                    name = null;
                }
                sb.append(name);
                sb.append(" ,id:");
                sb.append(str);
                sb.append(" 预加载失败, due to ");
                sb.append(e);
                StringBuilderCache.release(sb);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorResourceDSL resource = (EditorResourceDSL) obj;
        Intrinsics.checkNotNullParameter(resource, "$this$resource");
        resource.setUrl(aLambdaS63S1000000_12.s0);
        resource.setLocal(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        instance.resource(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 62));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        infiniEditor.instance(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 63));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorResourceDSL resource = (EditorResourceDSL) obj;
        Intrinsics.checkNotNullParameter(resource, "$this$resource");
        resource.setFileType(EditorResourceFileType.EDITORRESOURCEFILETYPE_VIDEO);
        resource.setLocal(Boolean.TRUE);
        resource.setUrl(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        instance.resource(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 65));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        infiniEditor.instance(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 66));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EffectDsl effect = (EffectDsl) obj;
        Intrinsics.checkNotNullParameter(effect, "$this$effect");
        effect.setId(aLambdaS63S1000000_12.s0);
        Boolean bool = Boolean.TRUE;
        effect.setAutoApply(bool);
        effect.setAutoOpenSlideSlipPanel(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.effect(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 68));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        instance.resource(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 71));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        infiniEditor.instance(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 72));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        instance.resource(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 74));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        infiniEditor.instance(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 75));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        QuickFlashStickerConfigDSL quickFlashSticker = (QuickFlashStickerConfigDSL) obj;
        Intrinsics.checkNotNullParameter(quickFlashSticker, "$this$quickFlashSticker");
        String str = aLambdaS63S1000000_12.s0;
        if (str == null) {
            str = "";
        }
        quickFlashSticker.setTextInfo(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        GlobalStickersConfigDSL globalStickers = (GlobalStickersConfigDSL) obj;
        Intrinsics.checkNotNullParameter(globalStickers, "$this$globalStickers");
        globalStickers.quickFlashSticker(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 77));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        infiniEditor.globalStickers(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 78));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        CameraStickerDSL stickerConfig = (CameraStickerDSL) obj;
        Intrinsics.checkNotNullParameter(stickerConfig, "$this$stickerConfig");
        stickerConfig.quickFlashSticker(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 82));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        GlobalStickersConfigDSL globalStickers = (GlobalStickersConfigDSL) obj;
        Intrinsics.checkNotNullParameter(globalStickers, "$this$globalStickers");
        globalStickers.quickFlashSticker(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 84));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        GlobalStickersConfigDSL globalStickers = (GlobalStickersConfigDSL) obj;
        Intrinsics.checkNotNullParameter(globalStickers, "$this$globalStickers");
        globalStickers.quickFlashSticker(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 86));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        TextExtraDsl hashtagMarker = (TextExtraDsl) obj;
        Intrinsics.checkNotNullParameter(hashtagMarker, "$this$hashtagMarker");
        hashtagMarker.setStart(0);
        hashtagMarker.setEnd(aLambdaS63S1000000_12.s0.length());
        hashtagMarker.setHashtag(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        C529570Kj2 it = (C529570Kj2) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.LIZJ(), aLambdaS63S1000000_12.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorResourceDSL resource = (EditorResourceDSL) obj;
        Intrinsics.checkNotNullParameter(resource, "$this$resource");
        resource.setUrl(aLambdaS63S1000000_12.s0);
        resource.setLocal(Boolean.TRUE);
        resource.setFileType(EditorResourceFileType.EDITORRESOURCEFILETYPE_PIC);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        instance.resource(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 93));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null && baseResponse.status_code == 0) {
            boolean z = BusinessSessionStickTopManager.LIZ;
            BusinessSessionStickTopManager.LIZLLL(CollectionsKt__CollectionsJVMKt.listOf(aLambdaS63S1000000_12.s0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null && baseResponse.status_code == 0) {
            boolean z = ExternalSessionStickTopManager.LIZ;
            ExternalSessionStickTopManager.LIZJ(CollectionsKt__CollectionsJVMKt.listOf(aLambdaS63S1000000_12.s0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        instance.resource(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 97));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        TextSticker textSticker = (TextSticker) obj;
        Intrinsics.checkNotNullParameter(textSticker, "$this$textSticker");
        textSticker.setText(aLambdaS63S1000000_12.s0);
        textSticker.setFontSize(18);
        textSticker.setEndTime(3600000);
        textSticker.setOffset(new Pair<>(Float.valueOf(0.0f), Float.valueOf(0.835f)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        ImportModel image = (ImportModel) obj;
        Intrinsics.checkNotNullParameter(image, "$this$image");
        String absolutePath = new File(new URI(aLambdaS63S1000000_12.s0)).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        image.setPath(absolutePath);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        MusicDsl music = (MusicDsl) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        if (Intrinsics.areEqual(aLambdaS63S1000000_12.s0, "none")) {
            Boolean bool = Boolean.FALSE;
            music.setEnable(bool);
            music.setShowMusicCapsule(bool);
            music.setAuto(false);
            music.setStrategy(MusicConfigStrategy.NoneMusic);
            music.setShowMusicCapsule(bool);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        String str;
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        C428260Gk1 c428260Gk1LIZLLL = C520610KNc.LIZLLL();
        if (c428260Gk1LIZLLL != null && c428260Gk1LIZLLL.LIZ() == 0 && PoiCommentFlowOptExperiment.LIZ()) {
            str = "PoiFlowControlUIAlbum";
        } else {
            str = "IMFlowControlUIAlbum";
        }
        next.setUiTag(str);
        next.setActionTag(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        Canvas canvas = (Canvas) obj;
        Intrinsics.checkNotNullParameter(canvas, "$this$canvas");
        canvas.setDuration(5000);
        canvas.setDurationChangeWithMusic(true);
        canvas.segment(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 131));
        canvas.gesture(AFLambdaS365S0000000_12.get$arr$(700));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        Canvas canvas = (Canvas) obj;
        Intrinsics.checkNotNullParameter(canvas, "$this$canvas");
        canvas.setDuration(10000);
        canvas.segment(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 142));
        canvas.gesture(AFLambdaS365S0000000_12.get$arr$(776));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        instance.resource(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 144));
        instance.canvas(AFLambdaS365S0000000_12.get$arr$(779));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        infiniEditor.instance(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 145));
        infiniEditor.music(AFLambdaS365S0000000_12.get$arr$(780));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        infiniEditor.music(AFLambdaS365S0000000_12.get$arr$(832));
        infiniEditor.instance(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 154));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        TextDsl text = (TextDsl) obj;
        Intrinsics.checkNotNullParameter(text, "$this$text");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        sb.append(aLambdaS63S1000000_12.s0);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(' ');
        text.setBody(StringBuilderCache.release(sb2));
        text.hashtagMarker(new ALambdaS63S1000000_12(strRelease, 170));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setBizData(CreationDslKt.bizData(AFLambdaS365S0000000_12.get$arr$(BuildConfig.VERSION_CODE)));
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS63S1000000_12(aLambdaS63S1000000_12.s0, 2)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        TextExtraDsl hashtagMarker = (TextExtraDsl) obj;
        Intrinsics.checkNotNullParameter(hashtagMarker, "$this$hashtagMarker");
        hashtagMarker.setStart(0);
        hashtagMarker.setEnd(hashtagMarker.getStart() + aLambdaS63S1000000_12.s0.length());
        hashtagMarker.setHashtag(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        ChallengeDsl challenge = (ChallengeDsl) obj;
        Intrinsics.checkNotNullParameter(challenge, "$this$challenge");
        challenge.setChallengeIdList(CollectionsKt___CollectionsKt.toMutableList((Collection) new Regex(Constants.ACCEPT_TIME_SEPARATOR_SP).split(aLambdaS63S1000000_12.s0, 0)));
        challenge.setChallengeId((String) CollectionsKt___CollectionsKt.firstOrNull((List) challenge.getChallengeIdList()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch music model failed musicId:");
        sb.append(aLambdaS63S1000000_12.s0);
        sb.append('\n');
        sb.append(Log.getStackTraceString((Throwable) obj));
        CreativeMonitorExperiment.LIZIZ(4, "SubscribeDownloadEventTask", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        final IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IEffectFetchService effectFetchService = execute.getEffectFetchService();
        Context contextLIZIZ = C765500Tth.LIZIZ();
        final String str = aLambdaS63S1000000_12.s0;
        effectFetchService.fetchMvById(contextLIZIZ, str, new IFetchEffectListByIdsListener() { // from class: X.0JgF
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
            public final void onFail(ExceptionResult exceptionResult) {
                String msg;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetchMv model onFailed mvId:");
                sb.append(str);
                sb.append(", err:");
                if (exceptionResult != null) {
                    msg = exceptionResult.getMsg();
                } else {
                    msg = null;
                }
                sb.append(msg);
                CreativeMonitorExperiment.LIZIZ(4, "SubscribeDownloadEventTask", StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectListResponse effectListResponse) {
                List<Effect> data;
                EffectListResponse effectListResponse2 = effectListResponse;
                if (effectListResponse2 != null && (data = effectListResponse2.getData()) != null && !data.isEmpty()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetchMv model onSuccess mvId:");
                    sb.append(str);
                    CreativeMonitorExperiment.LIZIZ(4, "SubscribeDownloadEventTask", StringBuilderCache.release(sb));
                    IEffectFetchService effectFetchService2 = execute.getEffectFetchService();
                    Context contextLIZIZ2 = C765500Tth.LIZIZ();
                    Effect effect = effectListResponse2.getData().get(0);
                    final String str2 = str;
                    effectFetchService2.downloadMvEffect(contextLIZIZ2, effect, new IEffectDownloadProgressListener() { // from class: X.0JgE
                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
                        public final void onProgress(Effect effect2, int i, long j) {
                        }

                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                        public final void onStart(Effect effect2) {
                        }

                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(Effect effect2) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("download mv file onSuccess mvId:");
                            sb2.append(str2);
                            CreativeMonitorExperiment.LIZIZ(4, "SubscribeDownloadEventTask", StringBuilderCache.release(sb2));
                        }

                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                        public final void onFail(Effect effect2, ExceptionResult e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("download mv file onFailed mvId:");
                            sb2.append(str2);
                            sb2.append(", err:");
                            sb2.append(e.getMsg());
                            CreativeMonitorExperiment.LIZIZ(4, "SubscribeDownloadEventTask", StringBuilderCache.release(sb2));
                        }
                    });
                    return;
                }
                onFail(new ExceptionResult(2002));
            }
        });
        execute.downloadVideoService().downloadLoadingResources();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        TextDsl text = (TextDsl) obj;
        Intrinsics.checkNotNullParameter(text, "$this$text");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        sb.append(aLambdaS63S1000000_12.s0);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(' ');
        text.setBody(StringBuilderCache.release(sb2));
        text.hashtagMarker(new ALambdaS63S1000000_12(strRelease, 6));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadUrl ");
        sb.append(aLambdaS63S1000000_12.s0);
        sb.append(" e:");
        sb.append((Throwable) obj);
        C779860Ubl.LIZIZ("IconPicPreload", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorResourceDSL resource = (EditorResourceDSL) obj;
        Intrinsics.checkNotNullParameter(resource, "$this$resource");
        resource.setUrl(aLambdaS63S1000000_12.s0);
        boolean z = true;
        if (StringsKt__StringsJVMKt.startsWith(aLambdaS63S1000000_12.s0, "http", true) || StringsKt__StringsJVMKt.startsWith(aLambdaS63S1000000_12.s0, "https", true)) {
            z = false;
        }
        resource.setLocal(Boolean.valueOf(z));
        resource.setFileType(EditorResourceFileType.EDITORRESOURCEFILETYPE_PIC);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorResourceDSL resource = (EditorResourceDSL) obj;
        Intrinsics.checkNotNullParameter(resource, "$this$resource");
        resource.setUrl(aLambdaS63S1000000_12.s0);
        boolean z = true;
        if (StringsKt__StringsJVMKt.startsWith(aLambdaS63S1000000_12.s0, "http", true) || StringsKt__StringsJVMKt.startsWith(aLambdaS63S1000000_12.s0, "https", true)) {
            z = false;
        }
        resource.setLocal(Boolean.valueOf(z));
        resource.setFileType(EditorResourceFileType.EDITORRESOURCEFILETYPE_VIDEO);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        TextExtraDsl hashtagMarker = (TextExtraDsl) obj;
        Intrinsics.checkNotNullParameter(hashtagMarker, "$this$hashtagMarker");
        hashtagMarker.setStart(0);
        hashtagMarker.setEnd(hashtagMarker.getStart() + aLambdaS63S1000000_12.s0.length());
        hashtagMarker.setHashtag(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        TextDsl text = (TextDsl) obj;
        Intrinsics.checkNotNullParameter(text, "$this$text");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        sb.append(aLambdaS63S1000000_12.s0);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(' ');
        text.setBody(StringBuilderCache.release(sb2));
        text.hashtagMarker(new ALambdaS63S1000000_12(strRelease, 80));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        QuickFlashStickerConfigDSL quickFlashSticker = (QuickFlashStickerConfigDSL) obj;
        Intrinsics.checkNotNullParameter(quickFlashSticker, "$this$quickFlashSticker");
        quickFlashSticker.setStickerId((String) CollectionsKt___CollectionsKt.firstOrNull(StringsKt__StringsKt.split$default((CharSequence) aLambdaS63S1000000_12.s0, new char[]{','}, false, 0, 6, (Object) null)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        GroupPFPBatchResponse it = (GroupPFPBatchResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
        String str = aLambdaS63S1000000_12.s0;
        if (str != null && str.length() != 0) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new GroupPFPHelper$handleMessageInfoOtherResponse$1(it, str, null), 2, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        EditorResourceDSL resource = (EditorResourceDSL) obj;
        Intrinsics.checkNotNullParameter(resource, "$this$resource");
        if (FileAdapterUtils.LJIJ(aLambdaS63S1000000_12.s0, true)) {
            resource.setFileType(EditorResourceFileType.EDITORRESOURCEFILETYPE_PIC);
        } else {
            resource.setFileType(EditorResourceFileType.EDITORRESOURCEFILETYPE_VIDEO);
        }
        resource.setLocal(Boolean.TRUE);
        resource.setUrl(aLambdaS63S1000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        AnchorDsl anchor = (AnchorDsl) obj;
        Intrinsics.checkNotNullParameter(anchor, "$this$anchor");
        anchor.setTitle(aLambdaS63S1000000_12.s0);
        AnchorBusinessType anchorBusinessType = AnchorBusinessType.DOUYIN_INTEREST;
        anchor.setType(anchorBusinessType.getTYPE());
        anchor.setId(C527930KgO.LIZ);
        anchor.setSource(0);
        anchor.setInteractionType(AnchorInteractionType.ANCHOR_INTERACTION_TYPE_DELETABLE);
        anchor.setAnchorTrackParams(C527930KgO.LIZJ);
        anchor.setContent(FormatExtensionKtKt.toJSONString(MapsKt__MapsKt.mapOf(TuplesKt.to("type", String.valueOf(anchorBusinessType.getTYPE())), TuplesKt.to("anchor_title", aLambdaS63S1000000_12.s0), TuplesKt.to("anchor_id", C527930KgO.LIZ))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        Mob mob = (Mob) obj;
        Intrinsics.checkNotNullParameter(mob, "$this$mob");
        String str = aLambdaS63S1000000_12.s0;
        if (Intrinsics.areEqual(str, "pgc_info")) {
            mob.setContentType("share");
            mob.setShootWay("music_share");
            mob.setContentSource("upload");
        } else if (Intrinsics.areEqual(str, "homepage_familiar")) {
            mob.setEnterFrom(aLambdaS63S1000000_12.s0);
            mob.setContentType("share");
            mob.setShootWay("music_share");
            mob.setContentSource("upload");
            mob.setShootEnterFrom("click_music_template");
        } else {
            mob.setEnterFrom(C688270QsQ.LIZ);
            mob.setContentType("share");
            mob.setShootWay("music_share");
            mob.setContentSource("upload");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        Map map;
        Map factorMap = (Map) obj;
        Intrinsics.checkNotNullParameter(factorMap, "factorMap");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update key: ");
        sb.append(aLambdaS63S1000000_12.s0);
        sb.append(" -- value: ");
        sb.append(factorMap);
        TaskerTrackManager.LIZ("virgo_parse_module", StringBuilderCache.release(sb), null);
        try {
            Object obj2 = factorMap.get(aLambdaS63S1000000_12.s0);
            if (obj2 != null) {
                String str = aLambdaS63S1000000_12.s0;
                if (TypeIntrinsics.isMutableMap(obj2) && (map = (Map) obj2) != null) {
                    C1GSV.LIZJ(str, map, false);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vir.biz.VirgoPlayground$proceed$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) throws StatusCodeException {
        String str;
        com.ss.android.ugc.dynamic.network.BaseResponse baseResponse = (com.ss.android.ugc.dynamic.network.BaseResponse) obj;
        if (baseResponse.getCode() != 0) {
            int code = baseResponse.getCode();
            String message = baseResponse.getMessage();
            if (message == null) {
                message = "empty message";
            }
            throw new StatusCodeException(code, message);
        }
        PreloadImageApi.PreloadInfo preloadInfo = (PreloadImageApi.PreloadInfo) baseResponse.getData();
        if (preloadInfo != null) {
            PreloadImageApi.Resource resource = preloadInfo.getResource();
            List<String> urlPrefix = preloadInfo.getUrlPrefix();
            if (urlPrefix != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlPrefix);
            } else {
                str = null;
            }
            ResourcePreloader.LIZ(resource, str);
            C505260Jkv.LIZIZ(0, aLambdaS63S1000000_12.s0, null);
            return Unit.INSTANCE;
        }
        throw new StatusCodeException(-1, "response data is null");
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        Pair pair;
        Throwable th = (Throwable) obj;
        if (th instanceof StatusCodeException) {
            StatusCodeException statusCodeException = (StatusCodeException) th;
            pair = new Pair(Integer.valueOf(statusCodeException.getCode()), statusCodeException.getMessage());
        } else {
            Intrinsics.checkNotNull(th);
            pair = new Pair(-1, ExceptionsKt__ExceptionsKt.stackTraceToString(th));
        }
        C505260Jkv.LIZIZ(((Number) pair.getFirst()).intValue(), aLambdaS63S1000000_12.s0, (String) pair.getSecond());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) throws StatusCodeException {
        com.ss.android.ugc.dynamic.network.BaseResponse response = (com.ss.android.ugc.dynamic.network.BaseResponse) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.getCode() == 0) {
            DynamicToolsHelperKt.LIZLLL(0, aLambdaS63S1000000_12.s0, null);
            Bundle bundle = new Bundle();
            bundle.putString("dynamic_activity_info", String.valueOf(response.getData()));
            Object data = response.getData();
            Intrinsics.checkNotNull(data);
            bundle.putString("dynamic_sticker_id", ((JsonObject) data).get("effect_id").getAsString());
            return CollectionsKt__CollectionsJVMKt.listOf(bundle);
        }
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS843S0100000_12(response, (com.ss.android.ugc.dynamic.network.BaseResponse<JsonObject>) 371));
        int code = response.getCode();
        String message = response.getMessage();
        if (message == null) {
            message = "empty message";
        }
        throw new StatusCodeException(code, message);
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        Pair pair;
        Throwable th = (Throwable) obj;
        if (th instanceof StatusCodeException) {
            StatusCodeException statusCodeException = (StatusCodeException) th;
            pair = new Pair(Integer.valueOf(statusCodeException.getCode()), statusCodeException.getMessage());
        } else {
            Intrinsics.checkNotNull(th);
            pair = new Pair(-1, ExceptionsKt__ExceptionsKt.stackTraceToString(th));
        }
        DynamicToolsHelperKt.LIZLLL(((Number) pair.getFirst()).intValue(), aLambdaS63S1000000_12.s0, (String) pair.getSecond());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) throws StatusCodeException {
        String activityConfig;
        com.ss.android.ugc.dynamic.network.BaseResponse response = (com.ss.android.ugc.dynamic.network.BaseResponse) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.getCode() == 0) {
            DynamicToolsHelperKt.LJ(0, aLambdaS63S1000000_12.s0, response.getMessage());
            Bundle bundle = new Bundle();
            bundle.putParcelable("activity_info", (Parcelable) response.getData());
            ActivityInfoApi.ActivityInfo activityInfo = (ActivityInfoApi.ActivityInfo) response.getData();
            String string = null;
            if (activityInfo != null && (activityConfig = activityInfo.getActivityConfig()) != null) {
                JSONObject jSONObject = new JSONObject(activityConfig);
                if (jSONObject.has("effect_id")) {
                    string = JSONObjectProtectorUtils.getString(jSONObject, "effect_id");
                }
            }
            bundle.putString("dynamic_sticker_id", string);
            return CollectionsKt__CollectionsJVMKt.listOf(bundle);
        }
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS843S0100000_12(response, (com.ss.android.ugc.dynamic.network.BaseResponse<JsonObject>) 372));
        int code = response.getCode();
        String message = response.getMessage();
        if (message == null) {
            message = "empty message";
        }
        throw new StatusCodeException(code, message);
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(ALambdaS63S1000000_12 aLambdaS63S1000000_12, Object obj) {
        Pair pair;
        Throwable th = (Throwable) obj;
        if (th instanceof StatusCodeException) {
            StatusCodeException statusCodeException = (StatusCodeException) th;
            pair = new Pair(Integer.valueOf(statusCodeException.getCode()), statusCodeException.getMessage());
        } else {
            Intrinsics.checkNotNull(th);
            pair = new Pair(-1, ExceptionsKt__ExceptionsKt.stackTraceToString(th));
        }
        DynamicToolsHelperKt.LJ(((Number) pair.getFirst()).intValue(), aLambdaS63S1000000_12.s0, (String) pair.getSecond());
        return Unit.INSTANCE;
    }
}
