package kotlin.jvm.internal;

import X.AbstractC716790RxK;
import X.AbstractC727990SaI;
import X.C086N;
import X.C0GFS;
import X.C0R30;
import X.C0RDW;
import X.C0S2K;
import X.C0S8V;
import X.C0S8W;
import X.C0SAC;
import X.C0SFR;
import X.C0SGH;
import X.C0SGL;
import X.C0SIB;
import X.C0SJL;
import X.C0SK6;
import X.C0SQX;
import X.C0SSD;
import X.C0SW0;
import X.C0SX8;
import X.C0SX9;
import X.C0SXA;
import X.C0SXB;
import X.C0SXC;
import X.C0SXD;
import X.C0SXF;
import X.C0T2Q;
import X.C0T35;
import X.C0T3S;
import X.C0U9W;
import X.C1371380lgL;
import X.C1989207jz;
import X.C1993707ki;
import X.C1995907l4;
import X.C1DWT;
import X.C1EHE;
import X.C1G59;
import X.C2079807yb;
import X.C2079907yc;
import X.C2274301DtJ;
import X.C541960L7f;
import X.C693630R2o;
import X.C693740R2z;
import X.C705580RfF;
import X.C709960RmJ;
import X.C712020Rpd;
import X.C712030Rpe;
import X.C712410RqG;
import X.C715470RvC;
import X.C716760RxH;
import X.C723090SHw;
import X.C723200SIh;
import X.C724810SOm;
import X.C724910SOw;
import X.C726560SVf;
import X.C726690SVs;
import X.C727290SYa;
import X.C727980SaH;
import X.C728000SaJ;
import X.C728010SaK;
import X.C728020SaL;
import X.C728030SaM;
import X.C728040SaN;
import X.C728050SaO;
import X.C728060SaP;
import X.C728070SaQ;
import X.C728080SaR;
import X.C728090SaS;
import X.C730480SeJ;
import X.C730490SeK;
import X.C732360ShL;
import X.C732650Sho;
import X.C733160Sid;
import X.C733290Siq;
import X.C733350Siw;
import X.C733480Sj9;
import X.C734680Sl5;
import X.C739450Ssm;
import X.C740200Stz;
import X.C741130SvU;
import X.C743850Szs;
import X.InterfaceC712560RqV;
import X.InterfaceC730710Seg;
import X.InterfaceC732660Shp;
import X.InterfaceC741090SvQ;
import X.InterfaceC741680SwN;
import android.util.TypedValue;
import android.view.MotionEvent;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLETextClip;
import com.bytedance.ies.nle.editor_jni.NLETextTemplateClip;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediIntEvent;
import com.bytedance.jedi.arch.JediTripeEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adjust.ImageAdjustState;
import com.ss.android.ugc.aweme.adjust.ImageAdjustViewModel;
import com.ss.android.ugc.aweme.adveditor.ADVEditorExtKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModelExtensionKt;
import com.ss.android.ugc.aweme.editSticker.text.EditTextStickerViewState;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.images.ImageAdjustInfo;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageStickerItemModel;
import com.ss.android.ugc.aweme.images.ImageTextStickerParam;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerState;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.log.ToolsLogger;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.data.pastmemory.LaunchMemoriesListConfig;
import com.ss.android.ugc.aweme.nativetext.NativeStylePanelTab;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.poi.content.PoiImageEditingActivity$registerComponent$2$1$1$3;
import com.ss.android.ugc.aweme.poi.content.PoiImageEditingActivity$registerComponent$2$1$1$4;
import com.ss.android.ugc.aweme.progressbar.ImagesProgressBarState;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.ImageEditingActivity$bindComponents$2$1$1$2;
import com.ss.android.ugc.aweme.shortvideo.edit.ImageEditingActivity$bindComponents$2$1$1$3;
import com.ss.android.ugc.aweme.shortvideo.edit.ImageEditingActivity$bindComponents$2$1$1$4;
import com.ss.android.ugc.aweme.shortvideo.edit.SimpleImageEditActivity$bindComponents$2$1$1$2;
import com.ss.android.ugc.aweme.shortvideo.edit.SimpleImageEditActivity$bindComponents$2$1$1$3;
import com.ss.android.ugc.aweme.shortvideo.edit.SimpleImageEditActivity$bindComponents$2$1$1$4;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectManager;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.EditAudioEffectState;
import com.ss.android.ugc.aweme.shortvideo.edit.model.SimpleTextStickerData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageAdvanceEditEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.preview.PreviewComponentConfigure;
import com.ss.android.ugc.aweme.shortvideo.subtitle.Utterance;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.MentionStruct;
import com.ss.android.ugc.aweme.sticker.text2.edit.DTextStickerEditStateV2;
import com.ss.android.ugc.aweme.tag.main.TagStickerState;
import com.ss.android.ugc.aweme.teen.creation.edit.sticker.EditStickerState;
import com.ss.android.ugc.aweme.teen.creation.edit.sticker.info.EditInfoStickerState;
import com.ss.android.ugc.aweme.test.ComponentTestActivity$registerComponent$2$1$1$4;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.tools.ktv.edit.tuning.KtvTuningState;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarState;
import com.ss.android.ugc.effectmanager.common.utils.FileUtils;
import com.ss.android.ugc.gamora.editor.cutsame.viewModel.CutSameShowViewModel;
import com.ss.android.ugc.gamora.editor.cutvideo.AdvancedEditViewModel;
import com.ss.android.ugc.gamora.editor.gesture.EditGestureState;
import com.ss.android.ugc.gamora.editor.image.imagesthumb.main.ImageEditingThumbsState;
import com.ss.android.ugc.gamora.editor.image.imagesthumb.main.ImageEditingThumbsViewModel;
import com.ss.android.ugc.gamora.editor.sticker.core.EditStickerViewModel;
import com.ss.android.ugc.gamora.editor.sticker.lyric.EditLyricStickerState;
import com.ss.android.ugc.gamora.editor.streamedit.StreamEditViewModel;
import com.ss.android.ugc.gamora.editor.subtitle.EditSubtitleState;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarViewModel;
import com.ss.android.ugc.gamora.editor.toolbar.TitleBarComponentConfigure;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerStateV2;
import com.ss.android.ugc.gamora.editor.v2.sticker.gesture.EditStickerGestureInterceptorApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobStickerEditState;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtag.edit.HashTagStickerEditState;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.network.HashtagNetworkState;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.mention.edit.MentionStickerEditState;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.poi.edit.PoiStickerEditState;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.poi.style.edit.PoiStickerStyleEditState;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.poi.style.edit.PoiStickerStyleEditViewModel;
import com.ss.android.ugc.gamora.editor.v2.sticker.mob.StickerRefactorMobUtils;
import com.ss.android.ugc.gamora.editor.v2.sticker.pin.StickerPinState;
import com.ss.android.ugc.gamora.editor.v2.sticker.pin.StickerPinViewModel;
import com.ss.android.ugc.gamora.editor.v2.sticker.timeedit.StickerSetTimeState;
import com.ss.android.ugc.gamora.editor.volume.EditVolumeState;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.TextInteractionStickerStruct;
import com.ss.ugc.aweme.creative.FilterModel;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import dmt.av.video.editorfactory.VideoEditorConfigure;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class AFLambdaS373S0000000_17 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(369);
    public final int $t;

    public static AFLambdaS373S0000000_17 get$arr$(int i) {
        AFLambdaS373S0000000_17 aFLambdaS373S0000000_17 = (AFLambdaS373S0000000_17) arr$.get(i);
        if (aFLambdaS373S0000000_17 != null) {
            return aFLambdaS373S0000000_17;
        }
        arr$.compareAndSet(i, null, new AFLambdaS373S0000000_17(i));
        return (AFLambdaS373S0000000_17) arr$.get(i);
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
            case 355:
                return invoke$355(this, obj);
            case 356:
                return invoke$356(this, obj);
            case 357:
                return invoke$357(this, obj);
            case 358:
                return invoke$358(this, obj);
            case 359:
                return invoke$359(this, obj);
            case 360:
                return invoke$360(this, obj);
            case 361:
                return invoke$361(this, obj);
            case 362:
                return invoke$362(this, obj);
            case 363:
                return invoke$363(this, obj);
            case 364:
                return invoke$364(this, obj);
            case 365:
                return invoke$365(this, obj);
            case 366:
                return invoke$366(this, obj);
            case 367:
                return invoke$367(this, obj);
            case 368:
                return invoke$368(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS373S0000000_17(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C733290Siq it = (C733290Siq) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C733290Siq it = (C733290Siq) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C733290Siq it = (C733290Siq) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C733290Siq it = (C733290Siq) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C733290Siq it = (C733290Siq) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C733290Siq it = (C733290Siq) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C733290Siq it = (C733290Siq) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C733290Siq it = (C733290Siq) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C733290Siq it = (C733290Siq) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C733290Siq it = (C733290Siq) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        return Boolean.valueOf(obj instanceof TextStickerV2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C733350Siw c733350Siw = (C733350Siw) obj;
        Intrinsics.checkNotNullParameter(c733350Siw, "<this>");
        return c733350Siw;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C733290Siq it = (C733290Siq) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        Lifecycle it = (Lifecycle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new ImageAdjustViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        AlsComponentBuilder attach = (AlsComponentBuilder) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        AlsComponentBuilder attach = (AlsComponentBuilder) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        InfiniClipOriginalData it = (InfiniClipOriginalData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String aigcEffectId = it.getAigcEffectId();
        Intrinsics.checkNotNull(aigcEffectId);
        return aigcEffectId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        InterfaceC741680SwN it = (InterfaceC741680SwN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        String strLIZIZ = ((NLETextTemplateClip) obj).LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getContent(...)");
        return strLIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        String strLIZLLL = ((NLETextClip) obj).LJ().LIZLLL();
        Intrinsics.checkNotNullExpressionValue(strLIZLLL, "getText(...)");
        return strLIZLLL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        NLETrack it = (NLETrack) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return TuplesKt.to(it, ADVEditorExtKt.LIZJ(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        AlsComponentBuilder attach = (AlsComponentBuilder) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) obj).LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
        return arrayListLJJLIIIJLLLLLLLZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        NLETrackSlot it = (NLETrackSlot) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJJIIJ(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        NLETrack it = (NLETrack) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.LJJLIIIJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EditStickerAdaptApi.StickerEnvironmentConfig InfiniEditStickerAdaptComponent = (EditStickerAdaptApi.StickerEnvironmentConfig) obj;
        Intrinsics.checkNotNullParameter(InfiniEditStickerAdaptComponent, "$this$InfiniEditStickerAdaptComponent");
        InfiniEditStickerAdaptComponent.LIZLLL(EditStickerAdaptApi.StickerEnvironmentConfig.PageType.INFINI_EDIT_PAGE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EditStickerAdaptApi.StickerEnvironmentConfig InfiniEditStickerAdaptComponent = (EditStickerAdaptApi.StickerEnvironmentConfig) obj;
        Intrinsics.checkNotNullParameter(InfiniEditStickerAdaptComponent, "$this$InfiniEditStickerAdaptComponent");
        InfiniEditStickerAdaptComponent.LIZLLL(EditStickerAdaptApi.StickerEnvironmentConfig.PageType.INFINI_PUBLISH_PREVIEW_PAGE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EditStickerAdaptApi.StickerEnvironmentConfig InfiniEditStickerAdaptComponent = (EditStickerAdaptApi.StickerEnvironmentConfig) obj;
        Intrinsics.checkNotNullParameter(InfiniEditStickerAdaptComponent, "$this$InfiniEditStickerAdaptComponent");
        InfiniEditStickerAdaptComponent.LIZLLL(EditStickerAdaptApi.StickerEnvironmentConfig.PageType.INFINI_EDIT_PAGE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EditStickerAdaptApi.StickerEnvironmentConfig InfiniEditStickerAdaptComponent = (EditStickerAdaptApi.StickerEnvironmentConfig) obj;
        Intrinsics.checkNotNullParameter(InfiniEditStickerAdaptComponent, "$this$InfiniEditStickerAdaptComponent");
        InfiniEditStickerAdaptComponent.LIZLLL(EditStickerAdaptApi.StickerEnvironmentConfig.PageType.INFINI_PUBLISH_PREVIEW_PAGE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        InterfaceC741090SvQ it = (InterfaceC741090SvQ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        InterfaceC741090SvQ it = (InterfaceC741090SvQ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        InterfaceC741090SvQ it = (InterfaceC741090SvQ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        InterfaceC741090SvQ it = (InterfaceC741090SvQ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EditStickerAdaptApi.StickerEnvironmentConfig InfiniEditStickerAdaptComponent = (EditStickerAdaptApi.StickerEnvironmentConfig) obj;
        Intrinsics.checkNotNullParameter(InfiniEditStickerAdaptComponent, "$this$InfiniEditStickerAdaptComponent");
        InfiniEditStickerAdaptComponent.LIZLLL(EditStickerAdaptApi.StickerEnvironmentConfig.PageType.COVER_CHANGE_PAGE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        String extra = ((StickerItemModel) obj).extra;
        Intrinsics.checkNotNullExpressionValue(extra, "extra");
        return extra;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        FilterModel it = (FilterModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getEditFilterId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        FilterModel it = (FilterModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getEditFilterLabel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        FilterModel it = (FilterModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getEditFilterId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        FilterModel it = (FilterModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getEditFilterLabel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C732360ShL setState = (C732360ShL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C732360ShL.LIZ(setState, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C732360ShL setState = (C732360ShL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C732360ShL.LIZ(setState, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EditStickerAdaptApi.StickerEnvironmentConfig InfiniEditStickerAdaptComponent = (EditStickerAdaptApi.StickerEnvironmentConfig) obj;
        Intrinsics.checkNotNullParameter(InfiniEditStickerAdaptComponent, "$this$InfiniEditStickerAdaptComponent");
        InfiniEditStickerAdaptComponent.LIZLLL(EditStickerAdaptApi.StickerEnvironmentConfig.PageType.INFINI_EDIT_PAGE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        InfiniMusicPanelComponentApi it = (InfiniMusicPanelComponentApi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.fv0(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        InfiniMusicPanelComponentApi infiniMusicPanelComponentApi = (InfiniMusicPanelComponentApi) obj;
        Intrinsics.checkNotNullParameter(infiniMusicPanelComponentApi, "infiniMusicPanelComponentApi");
        infiniMusicPanelComponentApi.showLoading(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        InfiniMusicPanelComponentApi infiniMusicPanelComponentApi = (InfiniMusicPanelComponentApi) obj;
        Intrinsics.checkNotNullParameter(infiniMusicPanelComponentApi, "infiniMusicPanelComponentApi");
        infiniMusicPanelComponentApi.showLoading(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C724910SOw setState = (C724910SOw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C724910SOw.LIZ(setState, 2, null, 25);
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C724910SOw setState = (C724910SOw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C724910SOw.LIZ(setState, 1, null, 29);
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C743850Szs.LIZJ.LJIILL("EditStickerAdapt", "registerWindowLifeCycleListener", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        Utterance it = (Utterance) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C740200Stz setState = (C740200Stz) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C740200Stz.LIZ(setState, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C740200Stz setState = (C740200Stz) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C740200Stz.LIZ(setState, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0RDW it = (C0RDW) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getOrdinal());
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0RDW it = (C0RDW) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getOrdinal());
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.appendParam("flash_mob_type", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C712410RqG it = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C733480Sj9 it = (C733480Sj9) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.L.LIZIZ.getStickerId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        VideoSegment it = (VideoSegment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.LJFF());
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EditStickerAdaptApi.StickerEnvironmentConfig RecordStickerAdaptComponent = (EditStickerAdaptApi.StickerEnvironmentConfig) obj;
        Intrinsics.checkNotNullParameter(RecordStickerAdaptComponent, "$this$RecordStickerAdaptComponent");
        RecordStickerAdaptComponent.LIZLLL(EditStickerAdaptApi.StickerEnvironmentConfig.PageType.VIDEO_RECORD_PAGE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C2274301DtJ config = (C2274301DtJ) obj;
        Intrinsics.checkNotNullParameter(config, "$this$config");
        config.getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        Intrinsics.checkNotNullParameter((Lifecycle) obj, "<unused var>");
        return new CutSameShowViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        Intrinsics.checkNotNullParameter((Lifecycle) obj, "<unused var>");
        return new AdvancedEditViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        Intrinsics.checkNotNullParameter((Lifecycle) obj, "<unused var>");
        return new ImageEditingThumbsViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        TitleBarComponentConfigure configure = (TitleBarComponentConfigure) obj;
        Intrinsics.checkNotNullParameter(configure, "configure");
        configure.LIZJ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        Intrinsics.checkNotNullParameter((Lifecycle) obj, "<unused var>");
        return new EditStickerViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        AlsComponentBuilder attach = (AlsComponentBuilder) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        ImageStickerItemModel model = (ImageStickerItemModel) obj;
        Intrinsics.checkNotNullParameter(model, "model");
        return model.getStickerId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        Intrinsics.checkNotNullParameter((Lifecycle) obj, "<unused var>");
        return new StreamEditViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        Intrinsics.checkNotNullParameter((Lifecycle) obj, "<unused var>");
        return new EditToolbarViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        Intrinsics.checkNotNullParameter((Lifecycle) obj, "<unused var>");
        return new EditToolbarViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        Intrinsics.checkNotNullParameter((Lifecycle) obj, "<unused var>");
        return new EditToolbarViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        Intrinsics.checkNotNullParameter((Lifecycle) obj, "<unused var>");
        return new EditToolbarViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.appendParam("flash_mob_type", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        Intrinsics.checkNotNullParameter((EditStickerAdaptApi.StickerEnvironmentConfig) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        Intrinsics.checkNotNullParameter((C732650Sho) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        StickerItemModel it = (StickerItemModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(StickerItemModelExtensionKt.LIZJ(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        StickerItemModel it = (StickerItemModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isTextSticker());
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        BaseSticker baseSticker = (BaseSticker) obj;
        Intrinsics.checkNotNull(baseSticker);
        VideoEditPageMobHelper.LJIILJJIL(baseSticker, "zoom_in");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        BaseSticker baseSticker = (BaseSticker) obj;
        Intrinsics.checkNotNull(baseSticker);
        VideoEditPageMobHelper.LJIILJJIL(baseSticker, "zoom_out");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        BaseSticker baseSticker = (BaseSticker) obj;
        Intrinsics.checkNotNull(baseSticker);
        VideoEditPageMobHelper.LJIILJJIL(baseSticker, "rotate");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        BaseSticker baseSticker = (BaseSticker) obj;
        Intrinsics.checkNotNull(baseSticker);
        VideoEditPageMobHelper.LJLI(baseSticker);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C2274301DtJ config = (C2274301DtJ) obj;
        Intrinsics.checkNotNullParameter(config, "$this$config");
        config.getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        Intrinsics.checkNotNullParameter((Lifecycle) obj, "<unused var>");
        return new PoiStickerStyleEditViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        Lifecycle it = (Lifecycle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new StickerPinViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        BaseSticker sticker = (BaseSticker) obj;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        AlsComponentBuilder attach = (AlsComponentBuilder) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C712410RqG editorPro = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        editorPro.LJIIJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C712410RqG editorPro = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        editorPro.LJIIJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        StickerItemModel it = (StickerItemModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        if (((StickerItemModel) obj).isPin()) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EditPageAdvanceEditEffectMobModel it = (EditPageAdvanceEditEffectMobModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String effectId = it.getEffectId();
        if (effectId == null) {
            return "";
        }
        return effectId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        AlsComponentBuilder attach = (AlsComponentBuilder) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        String hashtagName;
        HashtagStruct hashtagStruct = ((TextInteractionStickerStruct) obj).hashtagInfo;
        if (hashtagStruct != null && (hashtagName = hashtagStruct.getHashtagName()) != null) {
            return hashtagName;
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        String userId;
        MentionStruct mentionStruct = ((TextInteractionStickerStruct) obj).mentionInfo;
        if (mentionStruct != null && (userId = mentionStruct.getUserId()) != null) {
            return userId;
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        String effectId = (String) obj;
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C734680Sl5 it = (C734680Sl5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.LJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        TextStickerModel it = (TextStickerModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getStickerNleUuid();
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        Intrinsics.checkNotNullParameter((Lifecycle) obj, "<unused var>");
        return new com.ss.android.ugc.aweme.teen.creation.edit.sticker.EditStickerViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C2274301DtJ config = (C2274301DtJ) obj;
        Intrinsics.checkNotNullParameter(config, "$this$config");
        config.getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        RecordFlashMobStickerState setState = (RecordFlashMobStickerState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C0R30(), setState.enterEditPanel, new JediUnitEvent(), setState.showSticker, setState.createFlashMobById);
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        InterfaceC730710Seg editStickerApiV2 = (InterfaceC730710Seg) obj;
        Intrinsics.checkNotNullParameter(editStickerApiV2, "editStickerApiV2");
        editStickerApiV2.hf0().waitWhenReady(InterfaceC732660Shp.class, get$arr$(105));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C723200SIh setState = (C723200SIh) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C723200SIh.LIZ(setState, new UIEvent(new String[]{"type_cut_volume"}), null, null, null, null, 61);
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SQX setState = (C0SQX) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SQX.LIZ(setState, false, 0, 0, ToolsSeekBarState.Action.PAUSE, 7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SQX setState = (C0SQX) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SQX.LIZ(setState, false, 0, 0, ToolsSeekBarState.Action.RESUME, 7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SQX setState = (C0SQX) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SQX.LIZ(setState, false, 0, 0, null, 14);
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SQX setState = (C0SQX) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SQX.LIZ(setState, false, 0, 0, ToolsSeekBarState.Action.DRAG, 7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SQX setState = (C0SQX) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SQX.LIZ(setState, false, 0, 0, ToolsSeekBarState.Action.RELEASE, 7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        RecordFlashMobStickerState setState = (RecordFlashMobStickerState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C0R30(), new JediUnitEvent(), setState.initJoinMode, setState.showSticker, setState.createFlashMobById);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        LaunchMemoriesListConfig memoriesListConfig = (LaunchMemoriesListConfig) obj;
        Intrinsics.checkNotNullParameter(memoriesListConfig, "$this$memoriesListConfig");
        List<Aweme> list = MemoriesDataCenter.LIZ;
        memoriesListConfig.setInitialIndex(MemoriesDataCenter.LJ);
        memoriesListConfig.setMultiSelectionMode(true);
        memoriesListConfig.setPlayerConfig(MemoriesDataCenter.LJII);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SJL setState = (C0SJL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SJL.LIZ(setState, null, null, null, 10, 447);
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SJL setState = (C0SJL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SJL.LIZ(setState, null, null, null, 12, 447);
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SJL setState = (C0SJL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SJL.LIZ(setState, null, null, null, 11, 447);
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SJL setState = (C0SJL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SJL.LIZ(setState, null, new Pair(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList()), null, 0, 507);
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SJL setState = (C0SJL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SJL.LIZ(setState, Boolean.TRUE, null, null, 0, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR);
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        boolean z;
        NLETrack it = (NLETrack) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LJJLJ() == NLETrackType.VIDEO) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        boolean z;
        NLETrack it = (NLETrack) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.LJJLIIIJ() && it.LJJLJ() == NLETrackType.VIDEO) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("event_type", "show");
        creativeMobEvent.appendParam("enter_method", "gridview_more_button");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C541960L7f c541960L7f = C541960L7f.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observe | musicInfo: ");
        sb.append((C723090SHw) obj);
        C1G59.LJIILIIL(c541960L7f, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C541960L7f c541960L7f = C541960L7f.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observe | musicPlayInfoUpdated: ");
        sb.append((InfiniMusicPlayInfo) obj);
        C1G59.LJIILIIL(c541960L7f, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C541960L7f c541960L7f = C541960L7f.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observe | musicVolume: ");
        sb.append((C0SIB) obj);
        C1G59.LJIILIIL(c541960L7f, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C541960L7f c541960L7f = C541960L7f.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observe | originVolume: ");
        sb.append((C0SIB) obj);
        C1G59.LJIILIIL(c541960L7f, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("event_type", "click");
        creativeMobEvent.appendParam("enter_method", "gridview_more_button");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0U9W setState = (C0U9W) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U9W.LIZ(setState, 0, null, null, null, new C693630R2o(Boolean.TRUE), null, null, 111);
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0U9W setState = (C0U9W) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U9W.LIZ(setState, 0, null, null, null, null, new C693630R2o(Boolean.TRUE), null, 95);
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0U9W setState = (C0U9W) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U9W.LIZ(setState, 0, null, null, new C693630R2o(Boolean.TRUE), null, null, null, 119);
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0U9W setState = (C0U9W) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U9W.LIZ(setState, 0, null, null, null, null, null, new C693630R2o(Boolean.TRUE), 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0U9W setState = (C0U9W) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U9W.LIZ(setState, 0, null, new C693630R2o(Boolean.TRUE), null, null, null, null, 123);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("event_type", "show");
        creativeMobEvent.appendParam("enter_method", "gridview_more_button");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ToolsLogBusiness.FeatureAnalysis featureAnalysis = ToolsLogBusiness.FeatureAnalysis.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("协程恢复异常: ");
        sb.append(it);
        ToolsLogUtil.e(featureAnalysis, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        InterfaceC732660Shp editStickerServiceApi = (InterfaceC732660Shp) obj;
        Intrinsics.checkNotNullParameter(editStickerServiceApi, "editStickerServiceApi");
        editStickerServiceApi.Xw0().LJII();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        boolean z;
        NLETrack it = (NLETrack) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LJJLJ() == NLETrackType.VIDEO) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SAC setState = (C0SAC) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        JediUnitEvent jediUnitEvent = new JediUnitEvent();
        setState.getClass();
        return new C0SAC(jediUnitEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        boolean z;
        C741130SvU it = (C741130SvU) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZJ != null && it.LIZIZ != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        ImagesProgressBarState setStateImmediate = (ImagesProgressBarState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(new C693740R2z());
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        Intrinsics.checkNotNullExpressionValue(data.LIZLLL(Unit.class, null, new AbstractC716790RxK<Unit>() { // from class: X.0Rn2
            @Override // X.AbstractC716790RxK
            public final Unit LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return Unit.INSTANCE;
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        KtvTuningState setState = (KtvTuningState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.reverberations, new JediUnitEvent(), setState.onLoad);
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        NLETrack getTrack = (NLETrack) obj;
        Intrinsics.checkNotNullParameter(getTrack, "$this$getTrack");
        return Boolean.valueOf(Intrinsics.areEqual(C712030Rpe.LIZ(getTrack), "BGM"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        NLETrack getTrack = (NLETrack) obj;
        Intrinsics.checkNotNullParameter(getTrack, "$this$getTrack");
        return Boolean.valueOf(Intrinsics.areEqual(C712030Rpe.LIZ(getTrack), "KTV_ORIGIN"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        ImagesProgressBarState setStateImmediate = (ImagesProgressBarState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(new C0R30());
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        NLETrack getTrack = (NLETrack) obj;
        Intrinsics.checkNotNullParameter(getTrack, "$this$getTrack");
        return Boolean.valueOf(Intrinsics.areEqual(C712030Rpe.LIZ(getTrack), "KTV_AUDIO_TUNING"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Delay Disposable onError: ");
        sb.append(((Throwable) obj).getMessage());
        c705580RfF.logE(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        KtvTuningState setState = (KtvTuningState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.reverberations, setState.fetchError, new JediUnitEvent());
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        VideoPublishEditModel it = (VideoPublishEditModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.videoFps(false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        TitleBarComponentConfigure configure = (TitleBarComponentConfigure) obj;
        Intrinsics.checkNotNullParameter(configure, "configure");
        AFLambdaS315S0000000_17 aFLambdaS315S0000000_17 = AFLambdaS315S0000000_17.get$arr$(358);
        configure.getClass();
        Intrinsics.checkNotNullParameter(aFLambdaS315S0000000_17, "<set-?>");
        configure.LIZ = aFLambdaS315S0000000_17;
        configure.LIZIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EditGestureState setStateImmediate = (EditGestureState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.gestureEnable, setStateImmediate.gestureAnimEvent, setStateImmediate.gestureLayoutEvent, new C693740R2z());
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EditGestureState setStateImmediate = (EditGestureState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.gestureEnable, setStateImmediate.gestureAnimEvent, setStateImmediate.gestureLayoutEvent, new C0R30());
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        ImageEditingThumbsState setState = (ImageEditingThumbsState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C0R30());
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        ImageEditBean it = (ImageEditBean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String filterLabel = it.getFilterInfo().getFilterLabel();
        if (filterLabel == null) {
            return "";
        }
        return filterLabel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        StickerItemModel it = (StickerItemModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = true;
        if (it.type == 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "origin_text");
        creativeMobEvent.appendParam("enter_method", "");
        creativeMobEvent.appendParam("event_from", "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "origin_text");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EditStickerStateV2 setState = (EditStickerStateV2) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.onInit, setState.onStickerChooseEvent, setState.showTextSticker, new JediUnitEvent(), setState.showAdvEditorTextSticker, setState.enableTimeLineForTemplate);
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C733160Sid c733160Sid = (C733160Sid) obj;
        NoteMobUtils.LJIIIZ(c733160Sid.LIZ, c733160Sid.LIZIZ, c733160Sid.LIZJ, c733160Sid.LIZLLL, c733160Sid.LJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        FlashMobStickerEditState setState = (FlashMobStickerEditState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.clickEntrance, setState.showDynamicTipsView, new JediUnitEvent(), setState.hasReadTextAudio);
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        FlashMobStickerEditState setState = (FlashMobStickerEditState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C693740R2z(), setState.clickEntrance, setState.showDynamicTipsView, setState.cancelEditAutoRead, setState.hasReadTextAudio);
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        FlashMobStickerEditState setState = (FlashMobStickerEditState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C0R30(), setState.clickEntrance, new JediUnitEvent(), setState.cancelEditAutoRead, setState.hasReadTextAudio);
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        HashTagStickerEditState setState = (HashTagStickerEditState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C0R30(), setState.enterEditPanel);
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        HashTagStickerEditState setState = (HashTagStickerEditState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, new JediUnitEvent());
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        HashTagStickerEditState setState = (HashTagStickerEditState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C693740R2z(), setState.enterEditPanel);
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C739450Ssm setState = (C739450Ssm) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C739450Ssm.LIZ(setState, null, null, null, HashtagNetworkState.Default, 0, false, 54);
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        boolean z;
        InteractStickerStruct it = (InteractStickerStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getType() == 30) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        MentionStickerEditState setState = (MentionStickerEditState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C0R30(), setState.enterEditPanel);
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        MentionStickerEditState setState = (MentionStickerEditState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, new JediUnitEvent());
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        MentionStickerEditState setState = (MentionStickerEditState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C693740R2z(), setState.enterEditPanel);
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        PoiStickerEditState setState = (PoiStickerEditState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C0R30(), setState.enterEditPanel, setState.changePoiEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        PoiStickerEditState setState = (PoiStickerEditState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.enterEditPanel, new JediUnitEvent());
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        PoiStickerEditState setState = (PoiStickerEditState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C0R30(), setState.enterEditPanel, setState.changePoiEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        PoiStickerEditState setState = (PoiStickerEditState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, new JediUnitEvent(), setState.changePoiEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        PoiStickerEditState setState = (PoiStickerEditState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C693740R2z(), setState.enterEditPanel, setState.changePoiEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        PoiStickerStyleEditState setStateImmediate = (PoiStickerStyleEditState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.ui, new JediBooleanEvent(false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EditAudioEffectState setStateImmediate = (EditAudioEffectState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.clearAudioEffect, new C693740R2z());
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        PoiStickerStyleEditState setState = (PoiStickerStyleEditState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C693740R2z(), setState.enterEditPanel);
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        PoiStickerStyleEditState setState = (PoiStickerStyleEditState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C0R30(), new JediBooleanEvent(true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "enter_video_edit_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", System.currentTimeMillis() - StickerRefactorMobUtils.LIZIZ);
        creativeMobEvent.appendParam("event_type", "refactor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        StickerPinState setStateImmediate = (StickerPinState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.ui, null, new JediUnitEvent(), null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        StickerPinState setState = (StickerPinState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C693740R2z(), setState.registerGestureInterceptor, setState.unregisterGestureInterceptor, setState.infoSticker);
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        StickerSetTimeState setStateImmediate = (StickerSetTimeState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.ui, null, new JediUnitEvent(), null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        StickerSetTimeState setState = (StickerSetTimeState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C693740R2z(), setState.registerGestureInterceptor, setState.unregisterGestureInterceptor, setState.selectedView);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EditAudioEffectState setStateImmediate = (EditAudioEffectState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.clearAudioEffect, new C0R30());
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EditVolumeState setState = (EditVolumeState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.musicTitle, setState.voiceTitle, setState.musicVolume, new C0R30());
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("download_type", "icon");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("download_type", "prop");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C730490SeK postState = (C730490SeK) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C730490SeK.LIZ(postState, C730480SeJ.LIZ(postState.LIZ, Boolean.FALSE, 0.0f, 14), null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C730490SeK setState = (C730490SeK) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C730490SeK.LIZ(setState, null, new UIEvent(Boolean.TRUE), 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        FilterModel it = (FilterModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new Pair(it.getEditFilterId(), it.getEditFilterName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("cover_step", "destroy-1");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("cover_step", "destroy-0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("cover_step", "create");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("cover_step", "prepared");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("cover_step", "seek-done");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        int textColor;
        ImageStickerItemModel it = (ImageStickerItemModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ImageTextStickerParam textParam = it.getTextParam();
        if (textParam != null) {
            textColor = textParam.getTextColor();
        } else {
            textColor = -2;
        }
        String hexString = Integer.toHexString(textColor);
        Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
        return hexString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        String string;
        ImageStickerItemModel it = (ImageStickerItemModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ImageTextStickerParam textParam = it.getTextParam();
        if (textParam != null && (string = Integer.valueOf(textParam.getTextMode()).toString()) != null) {
            return string;
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        String string;
        ImageStickerItemModel it = (ImageStickerItemModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ImageTextStickerParam textParam = it.getTextParam();
        if (textParam != null && (string = Integer.valueOf(textParam.getAlignMode()).toString()) != null) {
            return string;
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        String str;
        C0T35 c0t35LIZIZ = C0T35.LIZIZ();
        String fontType = ((TextStickerData) obj).getFontType();
        c0t35LIZIZ.getClass();
        C1371380lgL c1371380lgLLIZ = C0T35.LIZ(fontType);
        if (c1371380lgLLIZ != null && (str = c1371380lgLLIZ.LIZIZ) != null) {
            return str;
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        String str;
        C0T35 c0t35LIZIZ = C0T35.LIZIZ();
        String fontType = ((TextStickerData) obj).getFontType();
        c0t35LIZIZ.getClass();
        C1371380lgL c1371380lgLLIZ = C0T35.LIZ(fontType);
        if (c1371380lgLLIZ != null && (str = c1371380lgLLIZ.LIZIZ) != null) {
            return str;
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C712410RqG it = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CukaieManifest.LJFF().d("ExtractFakeFrameLog , nle render, clearBitmapRender");
        ((InterfaceC712560RqV) it.LJII.getValue()).LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long j = 0;
        return new C715470RvC(it, j, j);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ToolsLogBusiness.FeatureAnalysis featureAnalysis = ToolsLogBusiness.FeatureAnalysis.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("协程恢复异常: ");
        sb.append(it);
        ToolsLogUtil.e(featureAnalysis, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C712410RqG editorPro = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        editorPro.LJII().LIZ().LJIJJ(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        boolean z;
        MotionEvent ev = (MotionEvent) obj;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 3) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        boolean z;
        MotionEvent ev = (MotionEvent) obj;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        boolean z;
        MotionEvent ev = (MotionEvent) obj;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        MotionEvent ev = (MotionEvent) obj;
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean z = true;
        if (ev.getAction() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new BubbleItemType[]{BubbleItemType.READ_TEXT, BubbleItemType.SET_TIME_RANGE, BubbleItemType.EDIT});
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        DTextStickerEditStateV2 setState = (DTextStickerEditStateV2) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C0R30(), setState.enterEditPanel, setState.updateSticker, setState.enterTextMentionEditPanel, setState.hasReadTextAudio, setState.exitEditPanel);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        DTextStickerEditStateV2 setState = (DTextStickerEditStateV2) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C0R30(), setState.enterEditPanel, setState.updateSticker, setState.enterTextMentionEditPanel, setState.hasReadTextAudio, setState.exitEditPanel);
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        DTextStickerEditStateV2 setStateImmediate = (DTextStickerEditStateV2) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.ui, setStateImmediate.enterEditPanel, setStateImmediate.updateSticker, setStateImmediate.enterTextMentionEditPanel, setStateImmediate.hasReadTextAudio, new JediBooleanEvent(true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        DTextStickerEditStateV2 setState = (DTextStickerEditStateV2) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C693740R2z(), setState.enterEditPanel, setState.updateSticker, setState.enterTextMentionEditPanel, setState.hasReadTextAudio, setState.exitEditPanel);
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        DTextStickerEditStateV2 setState = (DTextStickerEditStateV2) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.enterEditPanel, new JediUnitEvent(), setState.enterTextMentionEditPanel, setState.hasReadTextAudio, setState.exitEditPanel);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        RecordFlashMobStickerState setState = (RecordFlashMobStickerState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C0R30(), setState.enterEditPanel, setState.initJoinMode, setState.showSticker, setState.createFlashMobById);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        TagStickerState setState = (TagStickerState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C693740R2z(), setState.gestureService);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        TagStickerState setState = (TagStickerState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C0R30(), setState.gestureService);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        com.ss.android.ugc.aweme.teen.creation.edit.gesture.EditGestureState setStateImmediate = (com.ss.android.ugc.aweme.teen.creation.edit.gesture.EditGestureState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.gestureEnable, setStateImmediate.gestureAnimEvent, setStateImmediate.gestureLayoutEvent, new C0R30());
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        boolean z;
        NLETrack getTrack = (NLETrack) obj;
        Intrinsics.checkNotNullParameter(getTrack, "$this$getTrack");
        if (getTrack.LJJLJ() == NLETrackType.AUDIO && Intrinsics.areEqual(C712030Rpe.LIZ(getTrack), "ORIGIN")) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0GFS c0gfs = C0GFS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("generatePreviewImages error: ");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        sb.append(Unit.INSTANCE);
        C1G59.LIZLLL(c0gfs, "imagesPublishPreview", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        InterfaceC732660Shp editStickerServiceApi = (InterfaceC732660Shp) obj;
        Intrinsics.checkNotNullParameter(editStickerServiceApi, "editStickerServiceApi");
        Iterator<BaseSticker> it = editStickerServiceApi.Xw0().LJIIIZ().LIZLLL.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().a.LJJIJLIJ = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C723200SIh setState = (C723200SIh) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C723200SIh.LIZ(setState, null, new UIEvent(new String[]{"video_volume", "video_reverse", "video_normal_speed"}), null, null, null, 59);
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C723200SIh setState = (C723200SIh) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C723200SIh.LIZ(setState, new UIEvent(new String[]{"video_volume", "video_reverse", "video_normal_speed"}), null, null, null, null, 61);
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -2, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -513, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -257, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 1, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -2, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EditStickerGestureInterceptorApi editStickerGestureInterceptorApi;
        InterfaceC730710Seg editStickerApiV2 = (InterfaceC730710Seg) obj;
        Intrinsics.checkNotNullParameter(editStickerApiV2, "editStickerApiV2");
        if (C724810SOm.LIZ() && (editStickerGestureInterceptorApi = editStickerApiV2.hf0().getEditStickerGestureInterceptorApi()) != null) {
            editStickerGestureInterceptorApi.ty(true, EditStickerGestureInterceptorApi.GestureEventType.END, "adv_showed");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SSD setState = (C0SSD) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SSD.LIZ(setState, null, null, null, false, false, false, false, false, false, false, 0, false, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, 536870847);
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SSD setState = (C0SSD) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SSD.LIZ(setState, null, null, null, false, false, false, true, false, false, false, 0, false, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, 536870847);
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        Pair track = (Pair) obj;
        Intrinsics.checkNotNullParameter(track, "track");
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) track.getFirst()).LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListLJJLIIIJLLLLLLLZ, 10));
        Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
        while (it.hasNext()) {
            NLETrackSlot next = it.next();
            Object second = track.getSecond();
            Intrinsics.checkNotNull(second);
            arrayList.add(TuplesKt.to(next, second));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SSD setState = (C0SSD) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SSD.LIZ(setState, null, null, null, false, false, false, false, false, false, false, 4, false, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, 536867327);
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SSD setState = (C0SSD) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SSD.LIZ(setState, null, null, null, false, false, false, false, false, false, true, 0, true, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, 536867327);
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        boolean z;
        NLETrack nLETrack = (NLETrack) obj;
        Intrinsics.checkNotNull(nLETrack);
        String strLIZIZ = C712020Rpd.LIZIZ(nLETrack);
        if (!Intrinsics.areEqual(strLIZIZ, "EFFECT_MUSIC_PGC") && !Intrinsics.areEqual(strLIZIZ, "EFFECT_MUSIC_UGC")) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, new JediUnitEvent(), null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -8193, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 1.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -9, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, new JediUnitEvent(), -1, 47);
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -2, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, setState.LIZ | 16, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -2, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -513, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -257, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -268435457, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, new JediUnitEvent(), null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -16385, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -4194305, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -268435457, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -513, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, setState.LIZ ^ 16, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -2, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 1, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -2, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -268435457, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, new JediUnitEvent(), null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -8193, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -2, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, setState.LIZ | 16, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -2, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -513, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, setState.LIZIZ, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -3, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -513, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, setState.LIZ ^ 16, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -2, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 1, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -2, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C733290Siq config = (C733290Siq) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        return C733290Siq.LIZ(config, 0.5f, 0.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, false, false, false, false, false, false, null, false, false, false, -1898449284, 2045);
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0T2Q setState = (C0T2Q) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0T2Q.LIZ(setState, null, null, null, null, null, new C693630R2o(new Pair(-1, -1)), null, null, null, null, null, null, null, 8159);
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0T2Q setState = (C0T2Q) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0T2Q.LIZ(setState, null, null, null, null, null, null, null, new C693630R2o(Boolean.FALSE), null, null, null, null, null, 8063);
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0T2Q setState = (C0T2Q) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0T2Q.LIZ(setState, null, null, null, null, null, null, null, new C693630R2o(Boolean.TRUE), null, null, null, null, null, 8063);
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0T2Q setState = (C0T2Q) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0T2Q.LIZ(setState, null, null, null, null, null, new C693630R2o(new Pair(-1, -1)), null, null, null, null, null, new C693630R2o(Boolean.FALSE), null, 6111);
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0T2Q setState = (C0T2Q) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0T2Q.LIZ(setState, null, null, null, null, null, new C693630R2o(new Pair(-1, -1)), null, null, null, null, null, new C693630R2o(Boolean.FALSE), null, 6111);
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0T3S setState = (C0T3S) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0T3S.LIZ(setState, null, null, null, null, null, null, null, null, null, null, null, new C693630R2o(Unit.INSTANCE), null, null, null, null, null, null, null, null, null, 67092479);
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0T3S setState = (C0T3S) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0T3S.LIZ(setState, new C693630R2o(Boolean.FALSE), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108862);
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0T3S setState = (C0T3S) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0T3S.LIZ(setState, new C693630R2o(Boolean.TRUE), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108862);
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0T3S setState = (C0T3S) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0T3S.LIZ(setState, new C693630R2o(Boolean.TRUE), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108862);
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0T3S setState = (C0T3S) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0T3S.LIZ(setState, new C693630R2o(Boolean.TRUE), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108862);
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0T3S setState = (C0T3S) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0T3S.LIZ(setState, new C693630R2o(Boolean.TRUE), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108862);
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0T3S setState = (C0T3S) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Boolean bool = Boolean.TRUE;
        return C0T3S.LIZ(setState, null, null, null, bool, bool, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108823);
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0T3S setState = (C0T3S) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Boolean bool = Boolean.FALSE;
        return C0T3S.LIZ(setState, null, null, null, bool, bool, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108823);
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0T3S setState = (C0T3S) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0T3S.LIZ(setState, null, null, null, null, null, null, null, Boolean.FALSE, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108607);
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        boolean z;
        NLETrack getTrack = (NLETrack) obj;
        Intrinsics.checkNotNullParameter(getTrack, "$this$getTrack");
        if (getTrack.LJJLJ() == NLETrackType.AUDIO && (Intrinsics.areEqual(C712030Rpe.LIZ(getTrack), "KTV_VOICE") || Intrinsics.areEqual(C712030Rpe.LIZ(getTrack), "ORIGIN"))) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EditLyricStickerState setState = (EditLyricStickerState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.curColor, setState.curLyricEffect, setState.deleteLyric, setState.saveAudioTime, setState.cleanLyricSticker, setState.lyricSticker, setState.defaultColor, new JediIntEvent(0), setState.clickCutMusic, setState.startChooseMusicEvent, setState.inEditState, setState.show, setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EditLyricStickerState setState = (EditLyricStickerState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.curColor, setState.curLyricEffect, setState.deleteLyric, setState.saveAudioTime, setState.cleanLyricSticker, setState.lyricSticker, setState.defaultColor, setState.cleanSelected, new JediUnitEvent(), setState.startChooseMusicEvent, setState.inEditState, setState.show, setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EditLyricStickerState setState = (EditLyricStickerState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.curColor, setState.curLyricEffect, new JediUnitEvent(), setState.saveAudioTime, setState.cleanLyricSticker, setState.lyricSticker, setState.defaultColor, setState.cleanSelected, setState.clickCutMusic, setState.startChooseMusicEvent, setState.inEditState, setState.show, setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EditLyricStickerState setState = (EditLyricStickerState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.curColor, setState.curLyricEffect, setState.deleteLyric, new JediUnitEvent(), setState.cleanLyricSticker, setState.lyricSticker, setState.defaultColor, setState.cleanSelected, setState.clickCutMusic, setState.startChooseMusicEvent, setState.inEditState, setState.show, setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EditLyricStickerState setState = (EditLyricStickerState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.curColor, setState.curLyricEffect, setState.deleteLyric, setState.saveAudioTime, setState.cleanLyricSticker, setState.lyricSticker, setState.defaultColor, setState.cleanSelected, setState.clickCutMusic, setState.startChooseMusicEvent, setState.inEditState, new JediUnitEvent(), setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EditLyricStickerState setStateImmediate = (EditLyricStickerState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(setStateImmediate.curColor, setStateImmediate.curLyricEffect, setStateImmediate.deleteLyric, setStateImmediate.saveAudioTime, setStateImmediate.cleanLyricSticker, setStateImmediate.lyricSticker, setStateImmediate.defaultColor, setStateImmediate.cleanSelected, setStateImmediate.clickCutMusic, setStateImmediate.startChooseMusicEvent, setStateImmediate.inEditState, setStateImmediate.show, new C0R30());
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EditSubtitleState setState = (EditSubtitleState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C693740R2z(), setState.showExitUi, setState.showRetryUi, setState.requestUploadAuthKeyState, setState.uploadState, setState.submitState, setState.removeSubtitleEvent, setState.recognizeSuccess, setState.translateSuccess, setState.canTranslateIntoMandarin, setState.isUsingMandarin, setState.language);
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EditSubtitleState setState = (EditSubtitleState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C0R30(), setState.showExitUi, setState.showRetryUi, setState.requestUploadAuthKeyState, setState.uploadState, setState.submitState, setState.removeSubtitleEvent, setState.recognizeSuccess, setState.translateSuccess, setState.canTranslateIntoMandarin, setState.isUsingMandarin, setState.language);
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EditSubtitleState setState = (EditSubtitleState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, new JediUnitEvent(), setState.showRetryUi, setState.requestUploadAuthKeyState, setState.uploadState, setState.submitState, setState.removeSubtitleEvent, setState.recognizeSuccess, setState.translateSuccess, setState.canTranslateIntoMandarin, setState.isUsingMandarin, setState.language);
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EditStickerStateV2 setStateImmediate = (EditStickerStateV2) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(new C0R30(), new JediUnitEvent(), setStateImmediate.onStickerChooseEvent, setStateImmediate.showTextSticker, setStateImmediate.restoreSticker, setStateImmediate.showAdvEditorTextSticker, setStateImmediate.enableTimeLineForTemplate);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        Object objFromJson;
        int audioTrackDuration;
        StickerItemModel model = (StickerItemModel) obj;
        Intrinsics.checkNotNullParameter(model, "model");
        try {
            objFromJson = CukaieManifest.LJ().fromJson(model.extra, SimpleTextStickerData.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.inf.InfiniPackDataReviewerExtKt$getLongestReadTextTime$block$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objFromJson = null;
        }
        SimpleTextStickerData simpleTextStickerData = (SimpleTextStickerData) objFromJson;
        if (simpleTextStickerData != null) {
            audioTrackDuration = simpleTextStickerData.getAudioTrackDuration();
        } else {
            audioTrackDuration = 0;
        }
        return Integer.valueOf(audioTrackDuration);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        Object objFromJson;
        boolean z;
        StickerItemModel model = (StickerItemModel) obj;
        Intrinsics.checkNotNullParameter(model, "model");
        try {
            objFromJson = CukaieManifest.LJ().fromJson(model.extra, SimpleTextStickerData.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.inf.InfiniPackDataReviewerExtKt$hasReadTextAudio$block$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objFromJson = null;
        }
        SimpleTextStickerData simpleTextStickerData = (SimpleTextStickerData) objFromJson;
        if (simpleTextStickerData != null && simpleTextStickerData.getHasReadTextAudio()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        String fontType;
        String str;
        ImageStickerItemModel it = (ImageStickerItemModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0T35 c0t35LIZIZ = C0T35.LIZIZ();
        ImageTextStickerParam textParam = it.getTextParam();
        if (textParam == null || (fontType = textParam.getFontType()) == null) {
            fontType = "";
        }
        c0t35LIZIZ.getClass();
        C1371380lgL c1371380lgLLIZ = C0T35.LIZ(fontType);
        if (c1371380lgLLIZ == null || (str = c1371380lgLLIZ.LIZIZ) == null) {
            return "";
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C733290Siq config = (C733290Siq) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        return C733290Siq.LIZ(config, 0.0f, 0.7f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, false, false, false, false, false, false, null, false, false, false, -3, 2047);
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C733290Siq it = (C733290Siq) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LJIILIIL > 0) {
            return C733290Siq.LIZ(it, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, false, false, false, false, false, false, null, false, false, false, -8388609, 2047);
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        PreviewComponentConfigure configure = (PreviewComponentConfigure) obj;
        Intrinsics.checkNotNullParameter(configure, "configure");
        AFLambdaS315S0000000_17 aFLambdaS315S0000000_17 = AFLambdaS315S0000000_17.get$arr$(178);
        configure.getClass();
        Intrinsics.checkNotNullParameter(aFLambdaS315S0000000_17, "<set-?>");
        configure.LIZJ = aFLambdaS315S0000000_17;
        VideoEditorConfigure videoEditorConfigure = configure.LJFF;
        AFLambdaS315S0000000_17 aFLambdaS315S0000000_172 = AFLambdaS315S0000000_17.get$arr$(179);
        videoEditorConfigure.getClass();
        Intrinsics.checkNotNullParameter(aFLambdaS315S0000000_172, "<set-?>");
        videoEditorConfigure.LIZ = aFLambdaS315S0000000_172;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EditInfoStickerState setStateImmediate = (EditInfoStickerState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(new C0R30(), setStateImmediate.hideHelpBoxEvent, setStateImmediate.resetVideoLengthEvent, setStateImmediate.updateVideoLengthEvent, setStateImmediate.clickStickerItemEvent, setStateImmediate.editStickerItemEvent, setStateImmediate.effectStickerDoubleClickEvent, setStateImmediate.removeStickerItemEvent, setStateImmediate.editViewAnimEvent, setStateImmediate.editViewLayoutEvent, setStateImmediate.viewAlpha, setStateImmediate.rearrangeStickerLayerEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SSD setState = (C0SSD) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SSD.LIZ(setState, null, null, null, false, false, false, false, false, false, false, 0, false, null, null, null, null, null, null, null, null, new UIEvent(Unit.INSTANCE), null, null, null, false, false, null, 535822335);
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SSD setState = (C0SSD) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SSD.LIZ(setState, null, null, null, false, false, false, false, false, false, false, 0, false, null, new UIEvent(32768), null, null, null, null, null, null, null, null, null, null, false, false, null, 536862719);
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SSD setState = (C0SSD) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SSD.LIZ(setState, null, null, null, false, false, false, false, false, false, false, 0, false, null, null, null, null, new UIEvent(Unit.INSTANCE), null, null, null, null, null, null, null, false, false, null, 536805375);
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        NLEModel nleModel = (NLEModel) obj;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList arrayList = new ArrayList();
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            if (next.LJJLJ() == NLETrackType.AUDIO) {
                Intrinsics.checkNotNull(next);
                String strLIZIZ = C712020Rpd.LIZIZ(next);
                if (Intrinsics.areEqual(strLIZIZ, "ORIGIN") || Intrinsics.areEqual(strLIZIZ, "ORIGIN_VOICE_CONVERSION")) {
                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = next.LJJLIIIJLLLLLLLZ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                    arrayList.addAll(arrayListLJJLIIIJLLLLLLLZ);
                }
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, false, 0, false, null, 0.0f, null, 0, null, 0, 0, false, false, true, 0, 0, null, null, null, null, null, null, null, null, null, null, -1, 131047);
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, C0SGH.LIZ(setState.LIZIZ, false, null, false, 65011711), 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -4194307, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, C0SGH.LIZ(setState.LIZIZ, false, null, false, 65011711), 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -4194307, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, C0SGH.LIZ(setState.LIZIZ, false, null, true, 65011711), 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 1, false, null, false, null, false, false, false, false, false, null, -4194307, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, C0SGH.LIZ(setState.LIZIZ, false, null, false, 65011711), 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -4194307, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, C0SGH.LIZ(setState.LIZIZ, false, null, true, 65011711), 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -3, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, false, 0, false, null, 0.0f, null, 0, null, 0, 0, false, false, false, 0, 0, null, null, null, null, null, null, null, null, null, null, -1, 131055);
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, new JediIntEvent(0), false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -32769, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, C0SGH.LIZ(setState.LIZIZ, false, null, false, 65011711), 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -4194307, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        Object objPeekContent;
        ImageAdjustState setState = (ImageAdjustState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C0SFR c0sfr = C0SFR.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("end image crop, panel close params:");
        JediTripeEvent<Integer, String, ImageAdjustInfo> editParams = setState.getEditParams();
        if (editParams != null) {
            objPeekContent = editParams.peekContent();
        } else {
            objPeekContent = null;
        }
        sb.append(objPeekContent);
        c0sfr.LJIIJ(StringBuilderCache.release(sb));
        return setState.copy(new C693740R2z(), setState.exportParams, setState.editParams, setState.showPanelEvent, setState.clearAllStickersEvent, setState.creationId, setState.dispatchContainerLayoutParamsEvent, setState.containerLayoutParams);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, false, 0, false, null, 0.0f, null, 0, null, 0, 0, false, true, false, 0, 0, null, null, null, null, null, null, null, null, null, null, -1, 131047);
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, new JediIntEvent(2), false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -32769, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, new JediIntEvent(0), false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -32769, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, new JediIntEvent(2), false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -32769, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, new JediIntEvent(1), false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -32769, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, false, 0, false, null, 0.0f, null, 0, null, 0, 0, false, false, false, 0, 0, null, null, null, null, null, null, null, null, null, null, -1, 131063);
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, C0SGH.LIZ(setState.LIZIZ, false, null, false, 65011711), 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -4194307, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, C0SGH.LIZ(setState.LIZIZ, false, null, true, 65011711), 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 1, false, null, false, null, false, false, false, false, false, null, -4194307, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, new JediIntEvent(0), false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -32769, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, new JediIntEvent(2), false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -32769, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, false, 0, false, null, 0.0f, null, 0, null, 0, 0, false, false, false, 0, 0, new UIEvent(Unit.INSTANCE), null, null, null, null, null, null, null, null, null, -1, 130943);
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, new JediIntEvent(0), false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -32769, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, new JediIntEvent(2), false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -32769, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, new JediIntEvent(1), false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -32769, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, R.drawable.__res_0x7f0858af, -15329245, R.drawable.__res_0x7f0858ad, -15329245, 0, 0, null, 0, 0, 0, null, false, 0, false, null, 0.0f, null, 0, null, 0, 0, false, false, false, R.drawable.__res_0x7f0840a9, R.drawable.__res_0x7f0840a7, null, null, null, null, null, null, null, null, null, null, -15361, 130975);
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, R.drawable.__res_0x7f0858ae, -15329245, R.drawable.__res_0x7f0858ac, -1, 0, 0, null, 0, 0, 0, null, false, 0, false, null, 0.0f, null, 0, null, 0, 0, false, false, false, R.drawable.__res_0x7f0840a8, R.drawable.__res_0x7f0840a6, null, null, null, null, null, null, null, null, null, null, -15361, 130975);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        PreviewComponentConfigure configure = (PreviewComponentConfigure) obj;
        Intrinsics.checkNotNullParameter(configure, "configure");
        AFLambdaS315S0000000_17 aFLambdaS315S0000000_17 = AFLambdaS315S0000000_17.get$arr$(68);
        configure.getClass();
        Intrinsics.checkNotNullParameter(aFLambdaS315S0000000_17, "<set-?>");
        configure.LIZ = aFLambdaS315S0000000_17;
        AFLambdaS315S0000000_17 aFLambdaS315S0000000_172 = AFLambdaS315S0000000_17.get$arr$(69);
        Intrinsics.checkNotNullParameter(aFLambdaS315S0000000_172, "<set-?>");
        configure.LIZIZ = aFLambdaS315S0000000_172;
        PoiImageEditingActivity$registerComponent$2$1$1$3 poiImageEditingActivity$registerComponent$2$1$1$3 = new MutablePropertyReference0Impl() { // from class: com.ss.android.ugc.aweme.poi.content.PoiImageEditingActivity$registerComponent$2$1$1$3
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return VEVideoPublishEditActivity.V0;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj2) {
                VEVideoPublishEditActivity.V0 = (String) obj2;
            }
        };
        Intrinsics.checkNotNullParameter(poiImageEditingActivity$registerComponent$2$1$1$3, "<set-?>");
        configure.LIZLLL = poiImageEditingActivity$registerComponent$2$1$1$3;
        Lazy<AudioEffectManager> lazy = AudioEffectManager.LIZ;
        configure.LJ = new PoiImageEditingActivity$registerComponent$2$1$1$4(C0SK6.LIZ());
        VideoEditorConfigure videoEditorConfigure = configure.LJFF;
        videoEditorConfigure.getClass();
        videoEditorConfigure.LIZ(AFLambdaS315S0000000_17.get$arr$(70));
        videoEditorConfigure.LIZJ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, false, 0, false, null, 0.0f, null, 0, null, 0, 0, false, false, false, 0, 0, null, null, null, null, null, null, null, null, null, null, -16385, 131071);
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, 0, 0, 0, 0, 100, 0, null, 0, 0, 0, null, false, 0, false, null, 0.0f, null, 0, null, 0, 0, false, false, false, 0, 0, null, null, null, null, null, null, null, null, null, null, -16385, 131071);
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, false, 0, false, null, 0.0f, null, 0, null, 0, 0, false, false, false, 0, 0, null, null, null, null, null, null, null, null, null, null, -25, 131047);
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, false, 0, false, null, 0.0f, null, 0, null, 0, 0, false, false, false, 0, 0, null, null, null, null, null, null, null, null, null, null, -65537, 131071);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        ImageEditBean imageEditBean = (ImageEditBean) obj;
        Intrinsics.checkNotNullParameter(imageEditBean, "imageEditBean");
        ArrayList<ImageStickerItemModel> stickers = imageEditBean.getStickerInfo().getStickers();
        ArrayList arrayList = new ArrayList();
        Iterator<ImageStickerItemModel> it = stickers.iterator();
        while (it.hasNext()) {
            ImageStickerItemModel next = it.next();
            if (next.getType() != 2) {
                arrayList.add(next);
            }
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, get$arr$(30), 30, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        PreviewComponentConfigure configure = (PreviewComponentConfigure) obj;
        Intrinsics.checkNotNullParameter(configure, "configure");
        AFLambdaS315S0000000_17 aFLambdaS315S0000000_17 = AFLambdaS315S0000000_17.get$arr$(114);
        configure.getClass();
        Intrinsics.checkNotNullParameter(aFLambdaS315S0000000_17, "<set-?>");
        configure.LIZ = aFLambdaS315S0000000_17;
        configure.LIZIZ = new ImageEditingActivity$bindComponents$2$1$1$2(C0S2K.LIZ);
        ImageEditingActivity$bindComponents$2$1$1$3 imageEditingActivity$bindComponents$2$1$1$3 = new MutablePropertyReference0Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.ImageEditingActivity$bindComponents$2$1$1$3
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return VEVideoPublishEditActivity.V0;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj2) {
                VEVideoPublishEditActivity.V0 = (String) obj2;
            }
        };
        Intrinsics.checkNotNullParameter(imageEditingActivity$bindComponents$2$1$1$3, "<set-?>");
        configure.LIZLLL = imageEditingActivity$bindComponents$2$1$1$3;
        Lazy<AudioEffectManager> lazy = AudioEffectManager.LIZ;
        configure.LJ = new ImageEditingActivity$bindComponents$2$1$1$4(C0SK6.LIZ());
        VideoEditorConfigure videoEditorConfigure = configure.LJFF;
        videoEditorConfigure.getClass();
        videoEditorConfigure.LIZ(AFLambdaS315S0000000_17.get$arr$(115));
        videoEditorConfigure.LIZJ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        PreviewComponentConfigure configure = (PreviewComponentConfigure) obj;
        Intrinsics.checkNotNullParameter(configure, "configure");
        AFLambdaS315S0000000_17 aFLambdaS315S0000000_17 = AFLambdaS315S0000000_17.get$arr$(118);
        configure.getClass();
        Intrinsics.checkNotNullParameter(aFLambdaS315S0000000_17, "<set-?>");
        configure.LIZ = aFLambdaS315S0000000_17;
        configure.LIZIZ = new SimpleImageEditActivity$bindComponents$2$1$1$2(C0S2K.LIZ);
        SimpleImageEditActivity$bindComponents$2$1$1$3 simpleImageEditActivity$bindComponents$2$1$1$3 = new MutablePropertyReference0Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.SimpleImageEditActivity$bindComponents$2$1$1$3
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return VEVideoPublishEditActivity.V0;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj2) {
                VEVideoPublishEditActivity.V0 = (String) obj2;
            }
        };
        Intrinsics.checkNotNullParameter(simpleImageEditActivity$bindComponents$2$1$1$3, "<set-?>");
        configure.LIZLLL = simpleImageEditActivity$bindComponents$2$1$1$3;
        Lazy<AudioEffectManager> lazy = AudioEffectManager.LIZ;
        configure.LJ = new SimpleImageEditActivity$bindComponents$2$1$1$4(C0SK6.LIZ());
        VideoEditorConfigure videoEditorConfigure = configure.LJFF;
        videoEditorConfigure.getClass();
        videoEditorConfigure.LIZ(AFLambdaS315S0000000_17.get$arr$(119));
        videoEditorConfigure.LIZJ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        boolean z;
        Object objFromJson;
        StickerItemModel model = (StickerItemModel) obj;
        Intrinsics.checkNotNullParameter(model, "model");
        String str = model.extra;
        boolean z2 = false;
        if (str != null) {
            if (str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                try {
                    objFromJson = CukaieManifest.LJ().fromJson(model.extra, SimpleTextStickerData.class);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.inf.CreationReviewerExtKt$hasReadTextAudio$block$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objFromJson = null;
                }
                SimpleTextStickerData simpleTextStickerData = (SimpleTextStickerData) objFromJson;
                if (simpleTextStickerData != null && simpleTextStickerData.getHasReadTextAudio()) {
                    z2 = true;
                }
            }
        }
        return Boolean.valueOf(z2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        boolean z;
        Object objFromJson;
        StickerItemModel model = (StickerItemModel) obj;
        Intrinsics.checkNotNullParameter(model, "model");
        String str = model.extra;
        boolean z2 = false;
        if (str != null) {
            if (str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                try {
                    objFromJson = CukaieManifest.LJ().fromJson(model.extra, SimpleTextStickerData.class);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.inf.CreationReviewerExtKt$hasSelfToneAudio$block$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objFromJson = null;
                }
                SimpleTextStickerData simpleTextStickerData = (SimpleTextStickerData) objFromJson;
                if (simpleTextStickerData != null && simpleTextStickerData.getHasReadTextAudio() && Intrinsics.areEqual(simpleTextStickerData.isSelfTone(), Boolean.TRUE)) {
                    z2 = true;
                }
            }
        }
        return Boolean.valueOf(z2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EditTextStickerViewState setState = (EditTextStickerViewState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.inTimeEditView, setState.sticker2Top, new JediUnitEvent(), setState.addSticker, setState.guideListener, setState.reloadStickerEvent, setState.restoreReadTextEvent, setState.textStickerListener, setState.changeToTopListener, setState.textStickerEditListener, setState.timeClickListener, setState.readTextClickListener, setState.textStickerMob, setState.targetCanvasSize, setState.showInputView, setState.removeAllStickerEvent, setState.updateLayoutSizeEvent, setState.guideViewVisibility, setState.resetGuideViewVisibilityEvent, setState.initTextStickerData, setState.mediaWidth, setState.mediaHeight, setState.updateTextStickerTime, setState.initTextStickerDataList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EditTextStickerViewState setState = (EditTextStickerViewState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.inTimeEditView, setState.sticker2Top, new JediUnitEvent(), setState.addSticker, setState.guideListener, setState.reloadStickerEvent, setState.restoreReadTextEvent, setState.textStickerListener, setState.changeToTopListener, setState.textStickerEditListener, setState.timeClickListener, setState.readTextClickListener, setState.textStickerMob, setState.targetCanvasSize, setState.showInputView, setState.removeAllStickerEvent, setState.updateLayoutSizeEvent, setState.guideViewVisibility, setState.resetGuideViewVisibilityEvent, setState.initTextStickerData, setState.mediaWidth, setState.mediaHeight, setState.updateTextStickerTime, setState.initTextStickerDataList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EditTextStickerViewState setState = (EditTextStickerViewState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.inTimeEditView, setState.sticker2Top, new JediUnitEvent(), setState.addSticker, setState.guideListener, setState.reloadStickerEvent, setState.restoreReadTextEvent, setState.textStickerListener, setState.changeToTopListener, setState.textStickerEditListener, setState.timeClickListener, setState.readTextClickListener, setState.textStickerMob, setState.targetCanvasSize, setState.showInputView, setState.removeAllStickerEvent, setState.updateLayoutSizeEvent, setState.guideViewVisibility, setState.resetGuideViewVisibilityEvent, setState.initTextStickerData, setState.mediaWidth, setState.mediaHeight, setState.updateTextStickerTime, setState.initTextStickerDataList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        EditStickerState setStateImmediate = (EditStickerState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        return setStateImmediate.copy(new C0R30(), setStateImmediate.voteTextAnimEvent, setStateImmediate.voteTextLayoutEvent, setStateImmediate.dismissStickerHintText, setStateImmediate.commentStickerLayoutEvent, setStateImmediate.textStickerVisibility, setStateImmediate.updateTextStickerTime, setStateImmediate.cancelPinState, setStateImmediate.restoreReadTextEvent, setStateImmediate.removeInteractCache, setStateImmediate.reloadTextStickers, setStateImmediate.hideInteractionHelpBox, setStateImmediate.showTextSticker, setStateImmediate.clearStickers, setStateImmediate.clearInfoStickers, setStateImmediate.saveStickerBeforeChangingMode, setStateImmediate.updateTextStickerDuration, setStateImmediate.addOrUpdateTextSticker);
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        PreviewComponentConfigure configure = (PreviewComponentConfigure) obj;
        Intrinsics.checkNotNullParameter(configure, "configure");
        AFLambdaS315S0000000_17 aFLambdaS315S0000000_17 = AFLambdaS315S0000000_17.get$arr$(195);
        configure.getClass();
        Intrinsics.checkNotNullParameter(aFLambdaS315S0000000_17, "<set-?>");
        configure.LIZ = aFLambdaS315S0000000_17;
        AFLambdaS315S0000000_17 aFLambdaS315S0000000_172 = AFLambdaS315S0000000_17.get$arr$(196);
        Intrinsics.checkNotNullParameter(aFLambdaS315S0000000_172, "<set-?>");
        configure.LIZIZ = aFLambdaS315S0000000_172;
        AFLambdaS315S0000000_17 aFLambdaS315S0000000_173 = AFLambdaS315S0000000_17.get$arr$(197);
        Intrinsics.checkNotNullParameter(aFLambdaS315S0000000_173, "<set-?>");
        configure.LIZLLL = aFLambdaS315S0000000_173;
        Lazy<AudioEffectManager> lazy = AudioEffectManager.LIZ;
        configure.LJ = new ComponentTestActivity$registerComponent$2$1$1$4(C0SK6.LIZ());
        VideoEditorConfigure videoEditorConfigure = configure.LJFF;
        videoEditorConfigure.getClass();
        videoEditorConfigure.LIZ(AFLambdaS315S0000000_17.get$arr$(198));
        videoEditorConfigure.LIZJ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        int iRoundToInt;
        boolean z;
        boolean z2;
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        int i = setState.LJJ;
        if (i == 0 && setState.LJFF == NativeStylePanelTab.KEYBOARD) {
            iRoundToInt = 0;
            z = false;
            z2 = false;
        } else {
            iRoundToInt = i + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            z = setState.LIZLLL;
            z2 = setState.LJ;
        }
        return C1EHE.LIZ(setState, null, false, 0.0f, z, z2, null, iRoundToInt, false, 0.0f, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, false, 0, false, null, 0.0f, null, 0, null, 0, 0, false, false, false, 0, 0, null, null, null, null, null, null, null, null, null, null, -153, 131071);
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, false, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 365, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), false, "", 28.0f, null, 0, null, 0, 0, true, false, false, 0, 0, null, null, null, null, null, new UIEvent(TuplesKt.to("", CollectionsKt__CollectionsKt.emptyList())), null, null, null, null, -110100481, 126971);
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        Object objCreateFailure;
        boolean z;
        NLEModel nleModel = (NLEModel) obj;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = nleModel.LJJLIIIJL().iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            NLETrack next = it.next();
            Intrinsics.checkNotNull(next);
            C709960RmJ.LIZIZ(next);
            NLETrackType nLETrackTypeLJJLJ = next.LJJLJ();
            NLETrackType nLETrackType = NLETrackType.AUDIO;
            if (nLETrackTypeLJJLJ == nLETrackType) {
                if (!Intrinsics.areEqual(C712020Rpd.LIZIZ(next), "BGM")) {
                    if (C712020Rpd.LJIIL(next)) {
                        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = next.LJJLIIIJLLLLLLLZ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                        arrayList.addAll(arrayListLJJLIIIJLLLLLLLZ);
                    }
                }
            }
            if (nLETrackTypeLJJLJ == nLETrackType || nLETrackTypeLJJLJ == NLETrackType.VIDEO) {
                if (C712020Rpd.LJIILIIL(next)) {
                    Iterator<NLETrackSlot> it2 = next.LJJLIIIJLLLLLLLZ().iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        NLETrackSlot next2 = it2.next();
                        boolean zHasExtra = next2.hasExtra("recommend_material_id");
                        Intrinsics.checkNotNull(next2);
                        Object obj2 = null;
                        if (next2.hasExtra("tts_bind_id")) {
                            try {
                                objCreateFailure = next2.getExtra("tts_bind_id");
                                if (objCreateFailure == null) {
                                    objCreateFailure = null;
                                }
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ba.pac.NLEExtensionsKt", "getTTSBindId", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                                obj2 = objCreateFailure;
                            }
                        }
                        if (obj2 != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!zHasExtra && !z) {
                            arrayList.add(next2);
                            arrayList.addAll(C709960RmJ.LIZ(next2));
                        }
                        ToolsLogger toolsLogger = ToolsLogger.LIZ;
                        C1DWT c1dwt = C1DWT.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Slot:");
                        sb.append(next2.getUUID());
                        sb.append(" template:");
                        sb.append(C712020Rpd.LJIILIIL(next));
                        sb.append(" isChangeableSlot:");
                        sb.append(zHasExtra);
                        toolsLogger.LIZ(c1dwt, StringBuilderCache.release(sb));
                    }
                }
            }
        }
        ToolsLogger toolsLogger2 = ToolsLogger.LIZ;
        C1DWT c1dwt2 = C1DWT.LIZIZ;
        StringBuilder sb2 = new StringBuilder("musicSlotFilter doFilter ");
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList2.add(((NLENode) it3.next()).getUUID());
        }
        sb2.append(arrayList2);
        toolsLogger2.LIZ(c1dwt2, sb2.toString());
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        NLEModel nleModel = (NLEModel) obj;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = nleModel.LJJLIIIJL().iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            NLETrack next = it.next();
            Intrinsics.checkNotNull(next);
            C709960RmJ.LIZIZ(next);
            NLETrackType nLETrackTypeLJJLJ = next.LJJLJ();
            ToolsLogger toolsLogger = ToolsLogger.LIZ;
            C1DWT c1dwt = C1DWT.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GenericTemplateSoundClassifier addOriginSlots trackType:");
            sb.append(nLETrackTypeLJJLJ);
            toolsLogger.LIZ(c1dwt, StringBuilderCache.release(sb));
            NLETrackType nLETrackType = NLETrackType.AUDIO;
            if (nLETrackTypeLJJLJ == nLETrackType) {
                String strLIZIZ = C712020Rpd.LIZIZ(next);
                if (Intrinsics.areEqual(strLIZIZ, "ORIGIN")) {
                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = next.LJJLIIIJLLLLLLLZ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                    arrayList.addAll(arrayListLJJLIIIJLLLLLLLZ);
                    toolsLogger.LIZ(c1dwt, "GenericTemplateSoundClassifier slotsToModify addOriginSlots AudioParams.Type.ORIGIN return");
                } else if (Intrinsics.areEqual(strLIZIZ, "ORIGIN_VOICE_CONVERSION")) {
                    toolsLogger.LIZ(c1dwt, "GenericTemplateSoundClassifier AudioParams.Type.ORIGIN_VOICE_CONVERSION return");
                }
            }
            if (nLETrackTypeLJJLJ == nLETrackType || nLETrackTypeLJJLJ == NLETrackType.VIDEO) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("GenericTemplateSoundClassifier isGenericTemplateTrack:");
                sb2.append(C712020Rpd.LJIILIIL(next));
                toolsLogger.LIZ(c1dwt, StringBuilderCache.release(sb2));
                if (C712020Rpd.LJIILIIL(next)) {
                    Iterator<NLETrackSlot> it2 = next.LJJLIIIJLLLLLLLZ().iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        NLETrackSlot next2 = it2.next();
                        boolean zHasExtra = next2.hasExtra("recommend_material_id");
                        if (zHasExtra) {
                            ToolsLogger toolsLogger2 = ToolsLogger.LIZ;
                            C1DWT c1dwt2 = C1DWT.LIZIZ;
                            toolsLogger2.LIZ(c1dwt2, "GenericTemplateSoundClassifier slotsToModify add slot");
                            Intrinsics.checkNotNull(next2);
                            arrayList.add(next2);
                            List listLIZ = C709960RmJ.LIZ(next2);
                            toolsLogger2.LIZ(c1dwt2, "GenericTemplateSoundClassifier slotsToModify findKeyframe add all keyFrames");
                            arrayList.addAll(listLIZ);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("Slot:");
                            sb3.append(next2.getUUID());
                            sb3.append(" addKeyFrames:");
                            sb3.append(((ArrayList) listLIZ).size());
                            toolsLogger2.LIZ(c1dwt2, StringBuilderCache.release(sb3));
                        }
                        ToolsLogger toolsLogger3 = ToolsLogger.LIZ;
                        C1DWT c1dwt3 = C1DWT.LIZIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("Slot:");
                        sb4.append(next2.getUUID());
                        sb4.append(" isChangeableSlot:");
                        sb4.append(zHasExtra);
                        toolsLogger3.LIZ(c1dwt3, StringBuilderCache.release(sb4));
                    }
                }
            }
        }
        ToolsLogger toolsLogger4 = ToolsLogger.LIZ;
        C1DWT c1dwt4 = C1DWT.LIZIZ;
        StringBuilder sb5 = new StringBuilder("originalSlotFilter doFilter ");
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList2.add(((NLENode) it3.next()).getUUID());
        }
        sb5.append(arrayList2);
        toolsLogger4.LIZ(c1dwt4, sb5.toString());
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS373S0000000_17 aFLambdaS373S0000000_17, Object obj) {
        long length;
        AbstractC727990SaI abstractC727990SaI = (AbstractC727990SaI) obj;
        if (!(abstractC727990SaI instanceof C2079807yb)) {
            if (!(abstractC727990SaI instanceof C2079907yc)) {
                if (abstractC727990SaI instanceof C726690SVs) {
                    C726690SVs c726690SVs = (C726690SVs) abstractC727990SaI;
                    VideoEditPageMobHelper.LJL(c726690SVs.LIZ, c726690SVs.LIZIZ);
                } else if (abstractC727990SaI instanceof C0S8V) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("initSticker failed : ");
                        sb.append(((C0S8V) abstractC727990SaI).LIZ);
                        jSONObject.put("event", StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("initSticker size : ");
                        sb2.append(((C0S8V) abstractC727990SaI).LIZIZ);
                        jSONObject.put("user_info", StringBuilderCache.release(sb2));
                        TerminalMonitor.monitorDuration("info_sticker", new JSONObject().put("duration", 0), jSONObject);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.st.inf7.MobClickUtils$start$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                } else if (abstractC727990SaI instanceof C086N) {
                    FileUtils fileUtils = FileUtils.INSTANCE;
                    abstractC727990SaI.getClass();
                    boolean zCheckFileExists = fileUtils.checkFileExists(null);
                    if (zCheckFileExists) {
                        length = new File((String) null).length();
                    } else {
                        length = 0;
                    }
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("addFailed: ");
                        ((C086N) abstractC727990SaI).getClass();
                        sb3.append(0);
                        jSONObject2.put("event", StringBuilderCache.release(sb3));
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("path: ");
                        ((C086N) abstractC727990SaI).getClass();
                        sb4.append((String) null);
                        sb4.append(" file exist ");
                        sb4.append(zCheckFileExists);
                        sb4.append(" size: ");
                        sb4.append(length);
                        sb4.append(" extra: ");
                        ((C086N) abstractC727990SaI).getClass();
                        sb4.append((String) null);
                        jSONObject2.put("user_info", StringBuilderCache.release(sb4));
                        TerminalMonitor.monitorDuration("info_sticker", new JSONObject().put("duration", 0), jSONObject2);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.ga.ed.st.inf7.MobClickUtils$start$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                } else if (!(abstractC727990SaI instanceof C1989207jz)) {
                    if (abstractC727990SaI instanceof C0S8W) {
                        try {
                            JSONObject jSONObject3 = new JSONObject();
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("restore_failed: ");
                            sb5.append(((C0S8W) abstractC727990SaI).LIZ.getId());
                            jSONObject3.put("event", StringBuilderCache.release(sb5));
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("path: ");
                            sb6.append(((C0S8W) abstractC727990SaI).LIZIZ);
                            sb6.append(" extra: ");
                            sb6.append(((C0S8W) abstractC727990SaI).LIZ.extra);
                            jSONObject3.put("user_info", StringBuilderCache.release(sb6));
                            TerminalMonitor.monitorDuration("info_sticker", new JSONObject().put("duration", 0), jSONObject3);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.s.a.u.ga.ed.st.inf7.MobClickUtils$start$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th3));
                        }
                    } else if (abstractC727990SaI instanceof C0SXB) {
                        C0SXB c0sxb = (C0SXB) abstractC727990SaI;
                        VideoEditPageMobHelper.LJZI(c0sxb.LIZ, c0sxb.LIZIZ);
                    } else if (abstractC727990SaI instanceof C0SXC) {
                        C0SXC c0sxc = (C0SXC) abstractC727990SaI;
                        VideoEditPageMobHelper.LJZL(c0sxc.LIZ, c0sxc.LIZIZ);
                    } else if (abstractC727990SaI instanceof C726560SVf) {
                        VideoEditPageMobHelper.LLD(((C726560SVf) abstractC727990SaI).LIZ, "top_delete");
                    } else if (abstractC727990SaI instanceof C0SXD) {
                        VideoEditPageMobHelper.LLF(((C0SXD) abstractC727990SaI).LIZ);
                    } else if (abstractC727990SaI instanceof C0SXF) {
                        C0SXF c0sxf = (C0SXF) abstractC727990SaI;
                        VideoEditPageMobHelper.LJLL(c0sxf.LIZ, c0sxf.LIZJ, c0sxf.LIZIZ);
                    } else if (abstractC727990SaI instanceof C728000SaJ) {
                        C728000SaJ c728000SaJ = (C728000SaJ) abstractC727990SaI;
                        VideoEditPageMobHelper.LJLLL(c728000SaJ.LIZ, c728000SaJ.LIZIZ, c728000SaJ.LIZJ);
                    } else if (abstractC727990SaI instanceof C728050SaO) {
                        C728050SaO c728050SaO = (C728050SaO) abstractC727990SaI;
                        VideoEditPageMobHelper.LJLLLL(c728050SaO.LIZ, c728050SaO.LIZIZ);
                    } else if (abstractC727990SaI instanceof C728040SaN) {
                        C728040SaN c728040SaN = (C728040SaN) abstractC727990SaI;
                        VideoEditPageMobHelper.LJLLILLLL(c728040SaN.LIZ, c728040SaN.LIZIZ);
                    } else if (abstractC727990SaI instanceof C728030SaM) {
                        C728030SaM c728030SaM = (C728030SaM) abstractC727990SaI;
                        VideoEditPageMobHelper.LJLLI(c728030SaM.LIZ, c728030SaM.LIZIZ, c728030SaM.LIZJ);
                    } else if (abstractC727990SaI instanceof C728010SaK) {
                        C728010SaK c728010SaK = (C728010SaK) abstractC727990SaI;
                        VideoEditPageMobHelper.LJLLLLLL(c728010SaK.LIZ, c728010SaK.LIZIZ, c728010SaK.LIZJ);
                    } else if (abstractC727990SaI instanceof C728020SaL) {
                        C728020SaL c728020SaL = (C728020SaL) abstractC727990SaI;
                        VideoEditPageMobHelper.LJLZ(c728020SaL.LIZ, c728020SaL.LIZIZ, c728020SaL.LIZJ);
                    } else if (!(abstractC727990SaI instanceof C1995907l4)) {
                        if (abstractC727990SaI instanceof C0SX8) {
                            C0SX8 c0sx8 = (C0SX8) abstractC727990SaI;
                            VideoEditPageMobHelper.LJLJLJ(c0sx8.LIZ, c0sx8.LIZIZ);
                        } else if (abstractC727990SaI instanceof C727290SYa) {
                            C727290SYa c727290SYa = (C727290SYa) abstractC727990SaI;
                            VideoEditPageMobHelper.LJJLIIIIJ(c727290SYa.LIZ, c727290SYa.LIZIZ, c727290SYa.LIZJ, c727290SYa.LIZLLL);
                        } else if (abstractC727990SaI instanceof C0SX9) {
                            C0SX9 c0sx9 = (C0SX9) abstractC727990SaI;
                            VideoEditPageMobHelper.LJLJL(c0sx9.LIZ, c0sx9.LIZIZ, c0sx9.LIZJ);
                        } else if (abstractC727990SaI instanceof C0SW0) {
                            C0SW0 c0sw0 = (C0SW0) abstractC727990SaI;
                            VideoEditPageMobHelper.LJJLJLI(c0sw0.LIZ, c0sw0.LIZIZ, c0sw0.LIZJ, c0sw0.LIZLLL);
                        } else if (abstractC727990SaI instanceof C0SXA) {
                            C0SXA c0sxa = (C0SXA) abstractC727990SaI;
                            VideoEditPageMobHelper.LJJLIIIJJIZ(c0sxa.LIZIZ, c0sxa.LIZ, c0sxa.LIZJ, c0sxa.LIZLLL);
                        } else if (abstractC727990SaI instanceof C727980SaH) {
                            C727980SaH c727980SaH = (C727980SaH) abstractC727990SaI;
                            VideoEditPageMobHelper.LJLJLLL(c727980SaH.LIZIZ, c727980SaH.LIZ, c727980SaH.LIZJ, c727980SaH.LIZLLL, c727980SaH.LJ);
                        } else if (abstractC727990SaI instanceof C1993707ki) {
                            abstractC727990SaI.getClass();
                            Intrinsics.checkNotNullParameter(null, "str");
                            Intrinsics.checkNotNullParameter(null, "errStr");
                        } else if (abstractC727990SaI instanceof C728090SaS) {
                            VideoEditPageMobHelper.LLI(((C728090SaS) abstractC727990SaI).LIZ);
                        } else if (abstractC727990SaI instanceof C728070SaQ) {
                            VideoEditPageMobHelper.LJLJJLL(((C728070SaQ) abstractC727990SaI).LIZ);
                        } else if (abstractC727990SaI instanceof C728060SaP) {
                            VideoEditPageMobHelper.LJJIIJ(((C728060SaP) abstractC727990SaI).LIZ);
                        } else if (abstractC727990SaI instanceof C728080SaR) {
                            VideoEditPageMobHelper.LJJLIIJ(((C728080SaR) abstractC727990SaI).LIZ);
                        }
                    } else {
                        abstractC727990SaI.getClass();
                        VideoEditPageMobHelper.LJJLI();
                        throw null;
                    }
                } else {
                    try {
                        JSONObject jSONObject4 = new JSONObject();
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("subtitle initSticker failed : ");
                        ((C1989207jz) abstractC727990SaI).getClass();
                        sb7.append(0);
                        jSONObject4.put("event", StringBuilderCache.release(sb7));
                        StringBuilderCache.get().append("initSticker size : ");
                        ((C1989207jz) abstractC727990SaI).getClass();
                        throw null;
                    } catch (Throwable th4) {
                        CatcherTrace.reportThrowable(th4, "c.s.a.u.ga.ed.st.inf7.MobClickUtils$start$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th4));
                    }
                }
                return Unit.INSTANCE;
            }
            abstractC727990SaI.getClass();
            VideoEditPageMobHelper.LJJJJL();
            throw null;
        }
        abstractC727990SaI.getClass();
        VideoEditPageMobHelper.LLD(null, "click_menu");
        throw null;
    }
}
