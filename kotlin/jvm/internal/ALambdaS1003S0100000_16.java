package kotlin.jvm.internal;

import X.C0QNT;
import X.C0RBW;
import X.C0RGR;
import X.C0S1H;
import X.C1339120kqJ;
import X.C1359590lNK;
import X.C1DQS;
import X.C1G59;
import X.C2268221DjV;
import X.C2312531FXc;
import X.C2312561FXf;
import X.C2317371Fga;
import X.C639020OvB;
import X.C648760PPz;
import X.C692320Qyx;
import X.C697900RIz;
import X.C699670RPu;
import X.C699690RPw;
import X.C701160RVn;
import X.C701330RWe;
import X.C701580RXd;
import X.C701690RXo;
import X.C702290RZw;
import X.C721060SAb;
import X.InterfaceC419010GOi;
import X.InterfaceC688630Qt0;
import X.InterfaceC688730QtA;
import X.InterfaceC691210QxA;
import X.InterfaceC699930RQu;
import X.InterfaceC701260RVx;
import Y.ACListenerS53S0100000_16;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent;
import com.ss.android.ugc.aweme.livephoto.LivePhotoState;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicResult;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.property.EnableLivePhoto;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.audio.RecordAudioAlgorithmComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.AwemeRecordControlComponent;
import com.ss.android.ugc.aweme.shortvideo.shootmode.NewQuickShootTopTabScene;
import com.ss.android.ugc.aweme.shortvideo.sticker.AsyncAIEffectUtils;
import com.ss.android.ugc.aweme.shortvideo.ui.RecordPageUIComponent;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent;
import com.ss.android.ugc.aweme.sticker.panel.guide.DefaultStickerGuideFactory;
import com.ss.android.ugc.aweme.sticker.panel.guide.ExtraParams;
import com.ss.android.ugc.aweme.sticker.panel.guide.IStickerGuideMob;
import com.ss.android.ugc.aweme.sticker.types.DiyPropParser$effectBridge$1;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.data.UploadPicData;
import com.ss.android.ugc.aweme.tools.music.MusicExternalServiceImpl;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.music.EditMusicScene;
import com.ss.android.ugc.gamora.recorder.choosemusic.recommend.RecommendMusicComponent;
import com.ss.android.ugc.gamora.recorder.choosemusic.recommend.RecommendMusicModule;
import com.ss.android.ugc.gamora.recorder.musicpanel.RecordMusicPanelScene;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.VEInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class ALambdaS1003S0100000_16 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1003S0100000_16(C701160RVn c701160RVn, int i) {
        super(3);
        this.$t = i;
        this.l0 = c701160RVn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1003S0100000_16(RecordAudioAlgorithmComponent recordAudioAlgorithmComponent, int i) {
        super(3);
        this.$t = i;
        this.l0 = recordAudioAlgorithmComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1003S0100000_16(AwemeRecordControlComponent awemeRecordControlComponent, int i) {
        super(3);
        this.$t = i;
        this.l0 = awemeRecordControlComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1003S0100000_16(NewQuickShootTopTabScene newQuickShootTopTabScene, int i) {
        super(3);
        this.$t = i;
        this.l0 = newQuickShootTopTabScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1003S0100000_16(RecordStickerLogicComponent recordStickerLogicComponent, int i) {
        super(3);
        this.$t = i;
        this.l0 = recordStickerLogicComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1003S0100000_16(RecordMusicPanelScene recordMusicPanelScene, int i) {
        super(3);
        this.$t = i;
        this.l0 = recordMusicPanelScene;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            case 9:
                return invoke$9(this, obj, obj2, obj3);
            case 10:
                return invoke$10(this, obj, obj2, obj3);
            case 11:
                return invoke$11(this, obj, obj2, obj3);
            case 12:
                return invoke$12(this, obj, obj2, obj3);
            case 13:
                return invoke$13(this, obj, obj2, obj3);
            case 14:
                return invoke$14(this, obj, obj2, obj3);
            case 15:
                return invoke$15(this, obj, obj2, obj3);
            case 16:
                return invoke$16(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2, obj3);
            case 18:
                return invoke$18(this, obj, obj2, obj3);
            case 19:
                return invoke$19(this, obj, obj2, obj3);
            case 20:
                return invoke$20(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1003S0100000_16(RecordPageUIComponent recordPageUIComponent, int i) {
        super(3);
        this.$t = i;
        this.l0 = recordPageUIComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1003S0100000_16(BaseLivePhotoComponent baseLivePhotoComponent, BaseLivePhotoComponent<T> baseLivePhotoComponent2) {
        super(3);
        this.$t = baseLivePhotoComponent2;
        this.l0 = baseLivePhotoComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1003S0100000_16(EditMusicScene editMusicScene, int i) {
        super(3);
        this.$t = i;
        this.l0 = editMusicScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1003S0100000_16(ShortVideoContext shortVideoContext, int i) {
        super(3);
        this.$t = i;
        this.l0 = shortVideoContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1003S0100000_16(DefaultStickerGuideFactory defaultStickerGuideFactory, int i) {
        super(3);
        this.$t = i;
        this.l0 = defaultStickerGuideFactory;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1003S0100000_16(DiyPropParser$effectBridge$1 diyPropParser$effectBridge$1, int i) {
        super(3);
        this.$t = i;
        this.l0 = diyPropParser$effectBridge$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1003S0100000_16(C1359590lNK c1359590lNK, int i) {
        super(3);
        this.$t = i;
        this.l0 = c1359590lNK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1003S0100000_16(RecommendMusicComponent recommendMusicComponent, int i) {
        super(3);
        this.$t = i;
        this.l0 = recommendMusicComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1003S0100000_16 aLambdaS1003S0100000_16, Object obj, Object obj2, Object obj3) {
        AwemeRecordControlComponent awemeRecordControlComponent = (AwemeRecordControlComponent) aLambdaS1003S0100000_16.l0;
        awemeRecordControlComponent.getClass();
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS108S0201000_16(((Number) obj).intValue(), awemeRecordControlComponent, (Integer) obj2, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1003S0100000_16 aLambdaS1003S0100000_16, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        ((Number) obj2).intValue();
        if (iIntValue == VEInfo.TE_INFO_PREVIEW_FIRST_FAKE_FRAME) {
            ((RecordPageUIComponent) aLambdaS1003S0100000_16.l0).w = System.currentTimeMillis();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS1003S0100000_16 aLambdaS1003S0100000_16, Object obj, Object obj2, Object obj3) {
        String key = (String) obj2;
        String path = (String) obj3;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(path, "path");
        RecordStickerLogicComponent recordStickerLogicComponent = (RecordStickerLogicComponent) aLambdaS1003S0100000_16.l0;
        C697900RIz c697900RIz = RecordStickerLogicComponent.T4;
        recordStickerLogicComponent.n1(C699670RPu.LIZIZ, (Effect) obj, path);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS1003S0100000_16 aLambdaS1003S0100000_16, Object obj, Object obj2, Object obj3) {
        String key = (String) obj2;
        String path = (String) obj3;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(path, "path");
        ((RecordStickerLogicComponent) aLambdaS1003S0100000_16.l0).n1(C699690RPw.LIZIZ, (Effect) obj, path);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS1003S0100000_16 aLambdaS1003S0100000_16, Object obj, Object obj2, Object obj3) {
        ObjectContainer objectContainer;
        List list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        String str = (String) obj3;
        RecordPageUIComponent recordPageUIComponentX1 = ((RecordStickerLogicComponent) aLambdaS1003S0100000_16.l0).x1();
        if (recordPageUIComponentX1 != null && (objectContainer = recordPageUIComponentX1.getObjectContainer()) != null) {
            Object objLJII = objectContainer.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            C0RBW c0rbw = (C0RBW) ((InterfaceC419010GOi) objLJII).B41(C0RBW.class);
            if (c0rbw != null) {
                c0rbw.vm(str, list, zBooleanValue);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0Ra4] */
    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS1003S0100000_16 aLambdaS1003S0100000_16, Object obj, Object obj2, Object obj3) {
        Effect effect = (Effect) obj;
        ExtraParams extraParams = (ExtraParams) obj2;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter((Gson) obj3, "<unused var>");
        if (extraParams != null && extraParams.isGifValid()) {
            final DefaultStickerGuideFactory defaultStickerGuideFactory = (DefaultStickerGuideFactory) aLambdaS1003S0100000_16.l0;
            return new C2312531FXc(effect, extraParams, new IStickerGuideMob() { // from class: X.0Ra4
                @Override // com.ss.android.ugc.aweme.sticker.panel.guide.IStickerGuideMob
                public final void LIZ(IStickerGuideMob.StickerGuideType stickerType, Effect effect2, boolean z) {
                    Intrinsics.checkNotNullParameter(effect2, "effect");
                    Intrinsics.checkNotNullParameter(stickerType, "stickerType");
                    IStickerGuideMob iStickerGuideMob = defaultStickerGuideFactory.LJ;
                    if (iStickerGuideMob != null) {
                        iStickerGuideMob.LIZ(stickerType, effect2, z);
                    }
                }
            });
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0Ra5] */
    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS1003S0100000_16 aLambdaS1003S0100000_16, Object obj, Object obj2, Object obj3) {
        Effect effect = (Effect) obj;
        ExtraParams extraParams = (ExtraParams) obj2;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter((Gson) obj3, "<unused var>");
        if (extraParams != null && extraParams.isLottieValid()) {
            final DefaultStickerGuideFactory defaultStickerGuideFactory = (DefaultStickerGuideFactory) aLambdaS1003S0100000_16.l0;
            return new C2312561FXf(effect, extraParams, new IStickerGuideMob() { // from class: X.0Ra5
                @Override // com.ss.android.ugc.aweme.sticker.panel.guide.IStickerGuideMob
                public final void LIZ(IStickerGuideMob.StickerGuideType stickerType, Effect effect2, boolean z) {
                    Intrinsics.checkNotNullParameter(effect2, "effect");
                    Intrinsics.checkNotNullParameter(stickerType, "stickerType");
                    IStickerGuideMob iStickerGuideMob = defaultStickerGuideFactory.LJ;
                    if (iStickerGuideMob != null) {
                        iStickerGuideMob.LIZ(stickerType, effect2, z);
                    }
                }
            });
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS1003S0100000_16 aLambdaS1003S0100000_16, Object obj, Object obj2, Object obj3) {
        Effect effect = (Effect) obj;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter((Gson) obj3, "<unused var>");
        List<String> tags = effect.getTags();
        if (tags == null) {
            tags = new ArrayList<>();
        }
        if (tags.contains("strong_beat")) {
            return new C702290RZw((ShortVideoContext) aLambdaS1003S0100000_16.l0, effect);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS1003S0100000_16 aLambdaS1003S0100000_16, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        if (iIntValue == VEInfo.TE_MSG_EFFECT_EXPORT_RES_DONE) {
            if (iIntValue2 == 0) {
                ((DiyPropParser$effectBridge$1) aLambdaS1003S0100000_16.l0).LIZ.compareAndSet(0, 1);
            } else {
                ((DiyPropParser$effectBridge$1) aLambdaS1003S0100000_16.l0).LIZ.compareAndSet(0, 2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS1003S0100000_16 aLambdaS1003S0100000_16, Object obj, Object obj2, Object obj3) {
        TextView title = (TextView) obj;
        TextView desc = (TextView) obj2;
        TextView button = (TextView) obj3;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(button, "button");
        title.setText(R.string.__res_0x7f11b48d);
        desc.setText(R.string.__res_0x7f11b489);
        button.setText(R.string.__res_0x7f11b495);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS53S0100000_16((C1359590lNK) aLambdaS1003S0100000_16.l0, 152));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS1003S0100000_16 aLambdaS1003S0100000_16, Object obj, Object obj2, Object obj3) {
        Effect faceStickerBean = (Effect) obj;
        Handler handler = (Handler) obj2;
        DialogInterface.OnDismissListener onDismissListener = (DialogInterface.OnDismissListener) obj3;
        Intrinsics.checkNotNullParameter(faceStickerBean, "faceStickerBean");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(onDismissListener, "onDismissListener");
        return C2268221DjV.LIZ().LJJJIL().showGuideDialog(faceStickerBean, onDismissListener, handler, ((RecordStickerLogicComponent) aLambdaS1003S0100000_16.l0).b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1003S0100000_16 aLambdaS1003S0100000_16, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        String str = (String) obj3;
        if (iIntValue == VEInfo.TE_MSG_RECORD_ENOUGH_VIDEO_FRAME) {
            Object value = ((BaseLivePhotoComponent) aLambdaS1003S0100000_16.l0).e.LIZJ.getValue();
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("livephoto receive TE_MSG_RECORD_ENOUGH_VIDEO_FRAME ext:");
            sb.append(iIntValue2);
            sb.append(", msg:");
            sb.append(str);
            sb.append(" ,status:");
            sb.append(value);
            interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
            if (value == LivePhotoState.AFTER_RECORDING || value == LivePhotoState.PHOTO_TAKING || value == LivePhotoState.RETRY_PHOTO_TAKING_FROM_WAITING) {
                BaseLivePhotoComponent baseLivePhotoComponent = (BaseLivePhotoComponent) aLambdaS1003S0100000_16.l0;
                baseLivePhotoComponent.E0(new ALambdaS900S0100000_16(baseLivePhotoComponent, 299));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1003S0100000_16 aLambdaS1003S0100000_16, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        boolean z = false;
        if (iIntValue == VEInfo.TE_RECORD_INFO_MIC_AUDIO_DELAY_RET) {
            RecordAudioAlgorithmComponent recordAudioAlgorithmComponent = (RecordAudioAlgorithmComponent) aLambdaS1003S0100000_16.l0;
            if (iIntValue2 == 0) {
                z = true;
            }
            recordAudioAlgorithmComponent.k = z;
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("syz audio set delay ret=");
            sb.append(iIntValue2);
            C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
        } else if (iIntValue == VEInfo.TE_RECORD_INFO_MIC_AUDIO_DELAY) {
            RecordAudioAlgorithmComponent recordAudioAlgorithmComponent2 = (RecordAudioAlgorithmComponent) aLambdaS1003S0100000_16.l0;
            if (recordAudioAlgorithmComponent2.k) {
                recordAudioAlgorithmComponent2.getShortVideoContext().W5 = iIntValue2;
                C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("syz audio set delay=");
                sb2.append(iIntValue2);
                sb2.append(" ms");
                C1G59.LIZJ(c1339120kqJ2, StringBuilderCache.release(sb2));
                ((RecordAudioAlgorithmComponent) aLambdaS1003S0100000_16.l0).k = false;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS1003S0100000_16 aLambdaS1003S0100000_16, Object obj, Object obj2, Object obj3) {
        MediaData mediaData;
        String algorithmImgK;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        Intent intent = (Intent) obj3;
        if (iIntValue == 10002 && iIntValue2 == -1 && intent != null) {
            C701160RVn c701160RVn = (C701160RVn) aLambdaS1003S0100000_16.l0;
            List<MediaData> listLIZ = c701160RVn.c.LIZ(intent);
            if (listLIZ != null && (mediaData = (MediaData) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 0)) != null) {
                InterfaceC701260RVx interfaceC701260RVx = c701160RVn.d;
                UploadPicData uploadPicData = c701160RVn.f;
                if (uploadPicData == null || (algorithmImgK = uploadPicData.getAlgorithmImgK()) == null) {
                    algorithmImgK = "";
                }
                interfaceC701260RVx.LIZLLL(algorithmImgK, mediaData.LIZ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1003S0100000_16 aLambdaS1003S0100000_16, Object obj, Object obj2, Object obj3) {
        int iLIZ;
        Effect effect = (Effect) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        if (zBooleanValue) {
            AsyncAIEffectUtils asyncAIEffectUtils = AsyncAIEffectUtils.LIZ;
            RecordStickerLogicComponent recordStickerLogicComponent = (RecordStickerLogicComponent) aLambdaS1003S0100000_16.l0;
            iLIZ = AsyncAIEffectUtils.LIZ.LIZ(effect, recordStickerLogicComponent.b, recordStickerLogicComponent.M, null, true, false);
            if (iLIZ == 0) {
                AsyncAIEffectUtils.LJIIIIZZ = 1;
            }
        } else if (zBooleanValue2) {
            AsyncAIEffectUtils asyncAIEffectUtils2 = AsyncAIEffectUtils.LIZ;
            RecordStickerLogicComponent recordStickerLogicComponent2 = (RecordStickerLogicComponent) aLambdaS1003S0100000_16.l0;
            iLIZ = asyncAIEffectUtils2.LIZ(effect, recordStickerLogicComponent2.b, recordStickerLogicComponent2.M, recordStickerLogicComponent2.q1(), false, false);
        } else {
            AsyncAIEffectUtils asyncAIEffectUtils3 = AsyncAIEffectUtils.LIZ;
            RecordStickerLogicComponent recordStickerLogicComponent3 = (RecordStickerLogicComponent) aLambdaS1003S0100000_16.l0;
            iLIZ = AsyncAIEffectUtils.LIZ.LIZ(effect, recordStickerLogicComponent3.b, recordStickerLogicComponent3.M, recordStickerLogicComponent3.q1(), true, true);
        }
        return Integer.valueOf(iLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS1003S0100000_16 aLambdaS1003S0100000_16, Object obj, Object obj2, Object obj3) {
        Effect effect = (Effect) obj;
        String key = (String) obj2;
        MediaData mediaData = (MediaData) obj3;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(mediaData, "mediaData");
        RecordStickerLogicComponent recordStickerLogicComponent = (RecordStickerLogicComponent) aLambdaS1003S0100000_16.l0;
        Object objLJII = recordStickerLogicComponent.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        C0RBW c0rbw = (C0RBW) ((InterfaceC419010GOi) objLJII).B41(C0RBW.class);
        if (c0rbw != null && c0rbw.vU0() && LoaderUtil.INSTANCE.isNotNullOrEmpty(mediaData.LIZ)) {
            if (c0rbw != null) {
                c0rbw.uZ(new ALambdaS86S1300000_16(recordStickerLogicComponent, key, mediaData, effect, 1));
            }
        } else {
            recordStickerLogicComponent.d1(effect, key, mediaData);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS1003S0100000_16 aLambdaS1003S0100000_16, Object obj, Object obj2, Object obj3) {
        String string;
        String str;
        final String musicId = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        final String tabName = (String) obj3;
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        final VideoPublishEditModel videoPublishEditModelLLJLIL = ((EditMusicScene) aLambdaS1003S0100000_16.l0).LLJLIL();
        final EditMusicScene editMusicScene = (EditMusicScene) aLambdaS1003S0100000_16.l0;
        if (zBooleanValue) {
            AVMusic aVMusic = C701690RXo.LJ().LIZ;
            if (aVMusic != null) {
                str = aVMusic.path;
            } else {
                str = null;
            }
            C721060SAb.LIZ(C701690RXo.LJ().LIZ, str);
            C0S1H c0s1h = (C0S1H) editMusicScene.LLJJL().Ll().getValue();
            if (c0s1h != null) {
                c0s1h.getDuration();
            }
            AVMusic aVMusic2 = C701690RXo.LJ().LIZ;
            if (aVMusic2 != null) {
                aVMusic2.getChorus();
            }
            Long lValueOf = Long.valueOf(videoPublishEditModelLLJLIL.mMusicStart);
            AVMusic aVMusic3 = C701690RXo.LJ().LIZ;
            if (aVMusic3 != null) {
                aVMusic3.getPreviewStartTime();
            }
            Pair pairLIZ = C639020OvB.LIZ(lValueOf);
            final boolean zBooleanValue2 = ((Boolean) pairLIZ.getFirst()).booleanValue();
            final Double d = (Double) pairLIZ.getSecond();
            CreativeMonitorExperiment.LJII("unselect_music", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.editor.music.EditMusicScene$onActivityCreated$onMusicUncheckClick$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    Object obj4;
                    String mid;
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    Pair[] pairArr = new Pair[11];
                    pairArr[0] = TuplesKt.to("enter_method", "inverse_select");
                    pairArr[1] = TuplesKt.to("enter_from", "video_edit_page");
                    pairArr[2] = TuplesKt.to("content_source", VideoPublishEditModelExtKt.LJIJJ(videoPublishEditModelLLJLIL));
                    pairArr[3] = TuplesKt.to("content_type", VideoPublishEditModelExtKt.LJIL(videoPublishEditModelLLJLIL));
                    String creationId = videoPublishEditModelLLJLIL.getEditContextModel().getCreationId();
                    String str2 = "";
                    if (creationId == null) {
                        creationId = "";
                    }
                    pairArr[4] = TuplesKt.to("creation_id", creationId);
                    pairArr[5] = TuplesKt.to("mix_type", "none");
                    pairArr[6] = TuplesKt.to("music_id", musicId);
                    String shootWay = videoPublishEditModelLLJLIL.getEditReportModel().getShootWay();
                    if (shootWay == null) {
                        shootWay = "";
                    }
                    pairArr[7] = TuplesKt.to("shoot_way", shootWay);
                    pairArr[8] = TuplesKt.to("tab_name", tabName);
                    String selectedFrom = videoPublishEditModelLLJLIL.getEditMusicModel().getSelectedFrom();
                    if (selectedFrom != null) {
                        str2 = selectedFrom;
                    }
                    pairArr[9] = TuplesKt.to("music_selected_from", str2);
                    if (!zBooleanValue2) {
                        obj4 = "0";
                    } else {
                        obj4 = ProfileManager.VERSION;
                    }
                    pairArr[10] = TuplesKt.to("is_chorus", obj4);
                    Map<? extends String, ? extends String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                    if (zBooleanValue2) {
                        mapMutableMapOf.put("chorus_start_prob", String.valueOf(d));
                    }
                    if (!TextUtils.isEmpty(videoPublishEditModelLLJLIL.getEditReportModel().getPhotoSource())) {
                        mapMutableMapOf.put("photo_source", videoPublishEditModelLLJLIL.getEditReportModel().getPhotoSource());
                    }
                    if (videoPublishEditModelLLJLIL.getEditMusicModel().getMMusicRecType() > -1) {
                        mapMutableMapOf.put("music_rec_type", String.valueOf(videoPublishEditModelLLJLIL.getEditMusicModel().getMMusicRecType()));
                    }
                    if (videoPublishEditModelLLJLIL.getEditMusicModel().getMMusicShowRank() > 0) {
                        mapMutableMapOf.put("music_show_rank", String.valueOf(videoPublishEditModelLLJLIL.getEditMusicModel().getMMusicShowRank()));
                    }
                    String str3 = musicId;
                    Music singleSongMergedMusic = editMusicScene.LLJLIL().getEditMusicModel().getSingleSongMergedMusic();
                    if (singleSongMergedMusic != null) {
                        mid = singleSongMergedMusic.getMid();
                    } else {
                        mid = null;
                    }
                    if (Intrinsics.areEqual(str3, mid)) {
                        mapMutableMapOf.put("is_merge_show", ProfileManager.VERSION);
                        if (VideoPublishEditModelExtKt.LJJLIIIJILLIZJL(editMusicScene.LLJLIL())) {
                            mapMutableMapOf.put("merge_status", ProfileManager.VERSION);
                        } else {
                            mapMutableMapOf.put("merge_status", "0");
                        }
                    }
                    String stickers = editMusicScene.LLJLIL().getStickers();
                    if (stickers != null) {
                        mapMutableMapOf.put("prop_id", stickers);
                    }
                    creativeMobEvent.appendParam(mapMutableMapOf);
                    return Unit.INSTANCE;
                }
            });
        } else if (videoPublishEditModelLLJLIL.getEditContextModel().isPhotoMvMode() && !editMusicScene.LLJLIL().isSmartMovieType()) {
            Context applicationContext = editMusicScene.getApplicationContext();
            Context applicationContext2 = editMusicScene.getApplicationContext();
            if (applicationContext2 == null || (string = applicationContext2.getString(R.string.__res_0x7f112203)) == null) {
                string = "";
            }
            CreativeStyleToastFactory.LIZJ(applicationContext, string);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS1003S0100000_16 aLambdaS1003S0100000_16, Object obj, Object obj2, Object obj3) {
        Object obj4;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        long jLongValue = ((Number) obj2).longValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        ((RecordMusicPanelScene) aLambdaS1003S0100000_16.l0).LLJJL().show();
        C1DQS c1dqsLJIIJ = MusicExternalServiceImpl.LJIIJJI().LJIIJ();
        HashMap map = new HashMap();
        RecordMusicPanelScene recordMusicPanelScene = (RecordMusicPanelScene) aLambdaS1003S0100000_16.l0;
        map.put("enter_from", "video_shoot_page");
        MusicBuzModel musicBuzModelLLJJJIL = recordMusicPanelScene.LLJJJIL();
        Intrinsics.checkNotNull(musicBuzModelLLJJJIL);
        map.put("music_id", String.valueOf(musicBuzModelLLJJJIL.getMusic().getMid()));
        map.put("creation_id", recordMusicPanelScene.getShortVideoContext().F);
        map.put("music_edit_duration", String.valueOf(jLongValue));
        String str = ProfileManager.VERSION;
        if (!zBooleanValue) {
            obj4 = "0";
        } else {
            obj4 = ProfileManager.VERSION;
        }
        map.put("is_edit", obj4);
        map.put("shoot_way", String.valueOf(recordMusicPanelScene.getShortVideoContext().getEditReportModel().getShootWay()));
        if (!zBooleanValue2) {
            str = "0";
        }
        map.put("is_click_blank_space", str);
        c1dqsLJIIJ.onEventV3("cancel_music_clip", map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS1003S0100000_16 aLambdaS1003S0100000_16, Object obj, Object obj2, Object obj3) {
        String musicId;
        AVChallenge aVChallenge;
        String str;
        String str2 = (String) obj;
        MusicModel musicModel = (MusicModel) obj2;
        String str3 = ((RecommendMusicComponent) aLambdaS1003S0100000_16.l0).o;
        String musicId2 = null;
        if (musicModel != null) {
            musicId = musicModel.getMusicId();
        } else {
            musicId = null;
        }
        if (Intrinsics.areEqual(str3, musicId) && ((RecommendMusicComponent) aLambdaS1003S0100000_16.l0).getShortVideoContext().LJI().size() <= 0) {
            RecommendMusicComponent recommendMusicComponent = (RecommendMusicComponent) aLambdaS1003S0100000_16.l0;
            recommendMusicComponent.o = null;
            recommendMusicComponent.l0().getEffectController().LJJIJIIJIL(true);
            AVMusic aVMusicLJJIIJZLJL = C2317371Fga.LJII.LJJIIJZLJL(musicModel);
            if (aVMusicLJJIIJZLJL != null) {
                aVMusicLJJIIJZLJL.setMusicPriority(-10);
            }
            if (!TextUtils.isEmpty(str2)) {
                if (aVMusicLJJIIJZLJL != null) {
                    str = aVMusicLJJIIJZLJL.path;
                } else {
                    str = null;
                }
                if (TextUtils.isEmpty(str) && aVMusicLJJIIJZLJL != null) {
                    aVMusicLJJIIJZLJL.path = str2;
                }
            }
            C701690RXo c701690RXoLJ = C701690RXo.LJ();
            c701690RXoLJ.getClass();
            if (aVMusicLJJIIJZLJL != null && (aVChallenge = aVMusicLJJIIJZLJL.challenge) != null) {
                C701580RXd.LIZ = aVChallenge;
            } else {
                C701580RXd.LIZ = null;
            }
            c701690RXoLJ.LJI(aVMusicLJJIIJZLJL, false);
            C648760PPz.LIZ(str2);
            RecommendMusicModule recommendMusicModule = RecommendMusicModule.LIZ;
            ALambdaS953S0100000_16 aLambdaS953S0100000_16 = new ALambdaS953S0100000_16((RecommendMusicComponent) aLambdaS1003S0100000_16.l0, 119);
            recommendMusicModule.getClass();
            RecommendMusicModule.LIZIZ(musicModel, aLambdaS953S0100000_16);
            C0RGR c0rgrT0 = ((RecommendMusicComponent) aLambdaS1003S0100000_16.l0).t0();
            if (c0rgrT0 != null) {
                c0rgrT0.A7(false, "prop_music_recommended", aVMusicLJJIIJZLJL, str2);
            }
            C0RGR c0rgrT02 = ((RecommendMusicComponent) aLambdaS1003S0100000_16.l0).t0();
            if (c0rgrT02 != null) {
                AVChooseMusicResult.Companion companion = AVChooseMusicResult.Companion;
                Boolean bool = Boolean.FALSE;
                companion.getClass();
                c0rgrT02.xe(AVChooseMusicResult.Companion.LIZJ(bool, "prop_music_recommended", aVMusicLJJIIJZLJL, str2, 0, null, false));
            }
            RecommendMusicComponent recommendMusicComponent2 = (RecommendMusicComponent) aLambdaS1003S0100000_16.l0;
            InterfaceC691210QxA interfaceC691210QxA = (InterfaceC691210QxA) recommendMusicComponent2.findReadyComponent(recommendMusicComponent2, InterfaceC688730QtA.class);
            if (interfaceC691210QxA == null || !interfaceC691210QxA.sF() || !EnableLivePhoto.LIZIZ()) {
                ((RecommendMusicComponent) aLambdaS1003S0100000_16.l0).s.postValue(0);
                if (((RecommendMusicComponent) aLambdaS1003S0100000_16.l0).q) {
                    if (musicModel != null) {
                        musicId2 = musicModel.getMusicId();
                    }
                    String musicId3 = String.valueOf(musicId2);
                    String url = String.valueOf(str2);
                    boolean z = ((RecommendMusicComponent) aLambdaS1003S0100000_16.l0).q;
                    long jCurrentTimeMillis = System.currentTimeMillis() - ((RecommendMusicComponent) aLambdaS1003S0100000_16.l0).p;
                    Intrinsics.checkNotNullParameter(musicId3, "musicId");
                    Intrinsics.checkNotNullParameter(url, "url");
                    CreativeMonitorExperiment.LJII("music_panel_download_music_prop_page_stream", new ALambdaS0S2020100_16(musicId3, url, z, jCurrentTimeMillis, true, 6));
                } else {
                    if (musicModel != null) {
                        musicId2 = musicModel.getMusicId();
                    }
                    C0QNT.LIZ(System.currentTimeMillis() - ((RecommendMusicComponent) aLambdaS1003S0100000_16.l0).p, String.valueOf(musicId2), String.valueOf(str2), ((RecommendMusicComponent) aLambdaS1003S0100000_16.l0).q, true);
                }
            }
        } else {
            ((RecommendMusicComponent) aLambdaS1003S0100000_16.l0).o = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1003S0100000_16 aLambdaS1003S0100000_16, Object obj, Object obj2, Object obj3) {
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        Float f = (Float) obj3;
        NewQuickShootTopTabScene newQuickShootTopTabScene = (NewQuickShootTopTabScene) aLambdaS1003S0100000_16.l0;
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        Intrinsics.checkNotNull(num2);
        int iIntValue2 = num2.intValue();
        Intrinsics.checkNotNull(f);
        float fFloatValue = f.floatValue();
        newQuickShootTopTabScene.getClass();
        if (iIntValue >= 0 && iIntValue2 >= 0 && iIntValue < newQuickShootTopTabScene.a.size() && iIntValue2 < newQuickShootTopTabScene.a.size()) {
            String strLJ = newQuickShootTopTabScene.a.get(iIntValue2).LJ();
            String strLJ2 = newQuickShootTopTabScene.a.get(newQuickShootTopTabScene.h).LJ();
            String strLJ3 = newQuickShootTopTabScene.a.get(iIntValue).LJ();
            if (iIntValue != newQuickShootTopTabScene.h && !Intrinsics.areEqual(strLJ2, strLJ3)) {
                int i = newQuickShootTopTabScene.LLJJL().LIZJ;
                double d = (newQuickShootTopTabScene.q - newQuickShootTopTabScene.s) * 0.5d;
                if (strLJ2.length() >= strLJ3.length() && i < newQuickShootTopTabScene.q - d) {
                    newQuickShootTopTabScene.g = false;
                } else if (strLJ2.length() < strLJ3.length() && i > newQuickShootTopTabScene.s + d) {
                    newQuickShootTopTabScene.g = true;
                }
            }
            View view = null;
            if (strLJ.length() <= 2 && newQuickShootTopTabScene.g) {
                newQuickShootTopTabScene.LLJJL().LIZ(newQuickShootTopTabScene.q - ((int) ((r1 - newQuickShootTopTabScene.s) * fFloatValue)));
                View view2 = newQuickShootTopTabScene.f;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectedBg");
                } else {
                    view = view2;
                }
                view.invalidate();
                if (fFloatValue >= 0.99d) {
                    newQuickShootTopTabScene.g = false;
                }
            } else if (strLJ.length() > 2 && !newQuickShootTopTabScene.g) {
                int i2 = newQuickShootTopTabScene.q;
                newQuickShootTopTabScene.LLJJL().LIZ(newQuickShootTopTabScene.s + ((int) ((i2 - r1) * fFloatValue)));
                View view3 = newQuickShootTopTabScene.f;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectedBg");
                } else {
                    view = view3;
                }
                view.invalidate();
                if (fFloatValue >= 0.99d) {
                    newQuickShootTopTabScene.g = true;
                }
            }
            newQuickShootTopTabScene.h = iIntValue;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS1003S0100000_16 aLambdaS1003S0100000_16, Object obj, Object obj2, Object obj3) {
        String str;
        String shootWay;
        Object obj4;
        Effect currentEffect;
        String effectId;
        Effect currentEffect2;
        String effectId2;
        String musicId = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        String tabName = (String) obj3;
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        if (!zBooleanValue) {
            String string = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f11079a);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            CreativeStyleToastFactory.LIZJ(((RecordMusicPanelScene) aLambdaS1003S0100000_16.l0).getActivity(), string);
        } else {
            AVMusic aVMusic = C701690RXo.LJ().LIZ;
            String mid = null;
            if (aVMusic != null) {
                str = aVMusic.path;
            } else {
                str = null;
            }
            C721060SAb.LIZ(C701690RXo.LJ().LIZ, str);
            ((RecordMusicPanelScene) aLambdaS1003S0100000_16.l0).getShortVideoContext();
            AVMusic aVMusic2 = C701690RXo.LJ().LIZ;
            if (aVMusic2 != null) {
                aVMusic2.getChorus();
            }
            Long lValueOf = Long.valueOf(((RecordMusicPanelScene) aLambdaS1003S0100000_16.l0).getShortVideoContext().b.LJ());
            AVMusic aVMusic3 = C701690RXo.LJ().LIZ;
            if (aVMusic3 != null) {
                aVMusic3.getPreviewStartTime();
            }
            Pair pairLIZ = C639020OvB.LIZ(lValueOf);
            boolean zBooleanValue2 = ((Boolean) pairLIZ.getFirst()).booleanValue();
            Object second = pairLIZ.getSecond();
            Pair[] pairArr = new Pair[10];
            pairArr[0] = TuplesKt.to("enter_method", "inverse_select");
            pairArr[1] = TuplesKt.to("enter_from", "video_shoot_page");
            pairArr[2] = TuplesKt.to("creation_id", ((RecordMusicPanelScene) aLambdaS1003S0100000_16.l0).getShortVideoContext().F);
            pairArr[3] = TuplesKt.to("music_id", musicId);
            EditReportModel editReportModel = ((RecordMusicPanelScene) aLambdaS1003S0100000_16.l0).getShortVideoContext().getEditReportModel();
            String str2 = "";
            if (editReportModel == null || (shootWay = editReportModel.getShootWay()) == null) {
                shootWay = "";
            }
            pairArr[4] = TuplesKt.to("shoot_way", shootWay);
            pairArr[5] = TuplesKt.to("tab_name", tabName);
            pairArr[6] = TuplesKt.to("music_selected_from", ((RecordMusicPanelScene) aLambdaS1003S0100000_16.l0).getShortVideoContext().g);
            pairArr[7] = TuplesKt.to("music_rec_type", String.valueOf(((RecordMusicPanelScene) aLambdaS1003S0100000_16.l0).getShortVideoContext().l));
            pairArr[8] = TuplesKt.to("music_show_rank", String.valueOf(((RecordMusicPanelScene) aLambdaS1003S0100000_16.l0).getShortVideoContext().f12358m));
            String str3 = "0";
            if (!zBooleanValue2) {
                obj4 = "0";
            } else {
                obj4 = ProfileManager.VERSION;
            }
            pairArr[9] = TuplesKt.to("is_chorus", obj4);
            final Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            if (zBooleanValue2) {
                mapMutableMapOf.put("chorus_start_prob", String.valueOf(second));
            }
            if (((RecordMusicPanelScene) aLambdaS1003S0100000_16.l0).getShortVideoContext().l > -1) {
                mapMutableMapOf.put("music_rec_type", String.valueOf(((RecordMusicPanelScene) aLambdaS1003S0100000_16.l0).getShortVideoContext().l));
            }
            if (((RecordMusicPanelScene) aLambdaS1003S0100000_16.l0).getShortVideoContext().f12358m > 0) {
                mapMutableMapOf.put("music_show_rank", String.valueOf(((RecordMusicPanelScene) aLambdaS1003S0100000_16.l0).getShortVideoContext().f12358m));
            }
            InterfaceC688630Qt0 interfaceC688630Qt0LLJLLIL = ((RecordMusicPanelScene) aLambdaS1003S0100000_16.l0).LLJLLIL();
            if (interfaceC688630Qt0LLJLLIL != null && (currentEffect = interfaceC688630Qt0LLJLLIL.getCurrentEffect()) != null && (effectId = currentEffect.getEffectId()) != null && effectId.length() != 0) {
                InterfaceC688630Qt0 interfaceC688630Qt0LLJLLIL2 = ((RecordMusicPanelScene) aLambdaS1003S0100000_16.l0).LLJLLIL();
                if (interfaceC688630Qt0LLJLLIL2 != null && (currentEffect2 = interfaceC688630Qt0LLJLLIL2.getCurrentEffect()) != null && (effectId2 = currentEffect2.getEffectId()) != null) {
                    str2 = effectId2;
                }
                mapMutableMapOf.put("prop_id", str2);
            }
            Music music = ((RecordMusicPanelScene) aLambdaS1003S0100000_16.l0).getShortVideoContext().q;
            if (music != null) {
                mid = music.getMid();
            }
            if (Intrinsics.areEqual(musicId, mid)) {
                mapMutableMapOf.put("is_merge_show", ProfileManager.VERSION);
                if (C701330RWe.LJIJJLI(((RecordMusicPanelScene) aLambdaS1003S0100000_16.l0).getShortVideoContext())) {
                    mapMutableMapOf.put("merge_status", ProfileManager.VERSION);
                } else {
                    mapMutableMapOf.put("merge_status", "0");
                }
            }
            if (C692320Qyx.LIZ()) {
                str3 = ProfileManager.VERSION;
            }
            mapMutableMapOf.put("is_teen_mode", str3);
            CreativeMonitorExperiment.LJII("unselect_music", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.musicpanel.RecordMusicPanelScene$setupListeners$3$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam(mapMutableMapOf);
                    return Unit.INSTANCE;
                }
            });
        }
        return Unit.INSTANCE;
    }
}
