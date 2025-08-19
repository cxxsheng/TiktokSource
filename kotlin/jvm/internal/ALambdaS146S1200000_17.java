package kotlin.jvm.internal;

import X.C0S6T;
import X.C0SDM;
import X.C0SDQ;
import X.C0SRG;
import X.C0TWN;
import X.C1267390iyc;
import X.C1776250wDM;
import X.C1G59;
import X.C527300KfN;
import X.C712030Rpe;
import X.C720750S8w;
import X.C732290ShE;
import X.C733610SjM;
import X.C737240SpD;
import X.C739410Ssi;
import X.InterfaceC688630Qt0;
import X.InterfaceC732660Shp;
import X.InterfaceC734140SkD;
import X.InterfaceC737630Spq;
import X.InterfaceC737660Spt;
import X.InterfaceC738680SrX;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideoAnimation;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.ies.nle.editor_jni.NLEVideoAnimation;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerScene;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.model.CreationParamsConfig;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.MentionStruct;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.task.SyntheticImageTask;
import com.ss.android.ugc.aweme.teen.creation.edit.PublishPresenter;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorTrackPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi;
import com.ss.android.ugc.aweme.tools.infini.enhancehdr.InfiniEnhanceHDRComponent;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.v2.sticker.commerce.EditPageCommerceHelperKt;
import com.ss.android.ugc.gamora.editor.v2.sticker.info.InfoStickerEditComponent;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtag.restore.HashTagStickerRestoreComponent;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.mention.restore.MentionStickerRestoreComponent;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.ugc.aweme.social.SocialData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes10.dex */
public class ALambdaS146S1200000_17 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS146S1200000_17(NLEEditor nLEEditor, InfiniPackData infiniPackData, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = nLEEditor;
        this.l1 = infiniPackData;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS146S1200000_17(RecordFlashMobStickerScene recordFlashMobStickerScene, String str, InterfaceC688630Qt0 interfaceC688630Qt0, int i) {
        super(0);
        this.$t = i;
        this.l2 = recordFlashMobStickerScene;
        this.s0 = str;
        this.l1 = interfaceC688630Qt0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS146S1200000_17(SyntheticImageTask syntheticImageTask, String str, C0SDM c0sdm, int i) {
        super(0);
        this.$t = i;
        this.l2 = syntheticImageTask;
        this.s0 = str;
        this.l1 = c0sdm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS146S1200000_17(ADVEditorTrackPanelComponent aDVEditorTrackPanelComponent, UndoRedoApi.OperationType operationType, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = aDVEditorTrackPanelComponent;
        this.l1 = operationType;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS146S1200000_17(MentionStickerRestoreComponent mentionStickerRestoreComponent, Context context, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = mentionStickerRestoreComponent;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS146S1200000_17(String str, InfiniPackData infiniPackData, C0TWN c0twn, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = infiniPackData;
        this.l2 = c0twn;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS146S1200000_17 aLambdaS146S1200000_17) {
        ((RecordFlashMobStickerScene) aLambdaS146S1200000_17.l2).LLLLJ(aLambdaS146S1200000_17.s0, (InterfaceC688630Qt0) aLambdaS146S1200000_17.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS146S1200000_17 aLambdaS146S1200000_17) {
        PublishPresenter publishPresenter = (PublishPresenter) aLambdaS146S1200000_17.l2;
        Bitmap bitmap = (Bitmap) aLambdaS146S1200000_17.l1;
        String str = aLambdaS146S1200000_17.s0;
        KProperty<Object>[] kPropertyArr = PublishPresenter.B;
        publishPresenter.LIZIZ(bitmap, str, null, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS146S1200000_17 aLambdaS146S1200000_17) {
        Function1 function1 = (Function1) aLambdaS146S1200000_17.l2;
        Music music = (Music) aLambdaS146S1200000_17.l1;
        music.setPath(aLambdaS146S1200000_17.s0);
        function1.invoke(music);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS146S1200000_17 aLambdaS146S1200000_17) {
        SyntheticImageTask syntheticImageTask = (SyntheticImageTask) aLambdaS146S1200000_17.l2;
        Function1<C0SDQ, Unit> function1 = syntheticImageTask.f.LIZ;
        if (function1 != null) {
            String str = aLambdaS146S1200000_17.s0;
            C0SDM c0sdm = (C0SDM) aLambdaS146S1200000_17.l1;
            float f = c0sdm.LIZ;
            float f2 = c0sdm.LIZIZ;
            String editPath = syntheticImageTask.g.getEditPath();
            C0SDM c0sdm2 = (C0SDM) aLambdaS146S1200000_17.l1;
            function1.invoke(new C0SDQ(f, f2, c0sdm2.LIZJ, c0sdm2.LIZLLL, str, editPath));
        }
        Function1<String, Unit> function12 = ((SyntheticImageTask) aLambdaS146S1200000_17.l2).f.LIZIZ;
        if (function12 != null) {
            function12.invoke(aLambdaS146S1200000_17.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS146S1200000_17 aLambdaS146S1200000_17) {
        ((InfoStickerEditComponent) aLambdaS146S1200000_17.l2).D0().O40(((StickerItemModel) aLambdaS146S1200000_17.l1).uuid, aLambdaS146S1200000_17.s0);
        ((InfoStickerEditComponent) aLambdaS146S1200000_17.l2).D0().Zp(((StickerItemModel) aLambdaS146S1200000_17.l1).uuid, aLambdaS146S1200000_17.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS146S1200000_17 aLambdaS146S1200000_17) {
        SyntheticImageTask syntheticImageTask = (SyntheticImageTask) aLambdaS146S1200000_17.l2;
        Function2<Integer, C0SDQ, Unit> function2 = syntheticImageTask.f.LJ;
        if (function2 != null) {
            Integer numValueOf = Integer.valueOf(syntheticImageTask.h);
            String str = aLambdaS146S1200000_17.s0;
            C0SDM c0sdm = (C0SDM) aLambdaS146S1200000_17.l1;
            float f = c0sdm.LIZ;
            float f2 = c0sdm.LIZIZ;
            String editPath = ((SyntheticImageTask) aLambdaS146S1200000_17.l2).g.getEditPath();
            C0SDM c0sdm2 = (C0SDM) aLambdaS146S1200000_17.l1;
            function2.invoke(numValueOf, new C0SDQ(f, f2, c0sdm2.LIZJ, c0sdm2.LIZLLL, str, editPath));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS146S1200000_17 aLambdaS146S1200000_17) {
        try {
            boolean zLoad = ((IPluginService) aLambdaS146S1200000_17.l1).load(aLambdaS146S1200000_17.s0);
            ToolsLogUtil.e(ToolsLogBusiness.HDRSupport.INSTANCE, "bytevc1enc10b plugin loadResult:" + zLoad);
            if (zLoad) {
                C720750S8w c720750S8w = InfiniEnhanceHDRComponent.j;
                boolean zU0 = ((InfiniEnhanceHDRComponent) aLambdaS146S1200000_17.l2).u0((IPluginService) aLambdaS146S1200000_17.l1, aLambdaS146S1200000_17.s0);
                c720750S8w.getClass();
                InfiniEnhanceHDRComponent.l = zU0;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.enh.InfiniEnhanceHDRComponent$loadPluginAndLibrary$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ToolsLogUtil.e(ToolsLogBusiness.HDRSupport.INSTANCE, th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS146S1200000_17 aLambdaS146S1200000_17) {
        try {
            boolean zLoad = ((IPluginService) aLambdaS146S1200000_17.l1).load(aLambdaS146S1200000_17.s0);
            ToolsLogUtil.e(ToolsLogBusiness.HDRSupport.INSTANCE, "bytevc1enc10b plugin loadResult:" + zLoad);
            if (zLoad) {
                EditRootScene.L1 = ((EditRootScene) aLambdaS146S1200000_17.l2).LLLLLLLLLL((IPluginService) aLambdaS146S1200000_17.l1, aLambdaS146S1200000_17.s0);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.EditRootScene$loadPluginAndLibrary$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ToolsLogUtil.e(ToolsLogBusiness.HDRSupport.INSTANCE, th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS146S1200000_17 aLambdaS146S1200000_17) {
        TextTemplateStickerModel textTemplateStickerModel;
        INLEPlayer iNLEPlayerLJIIIIZZ = ((ADVEditorStickerComponent) aLambdaS146S1200000_17.l2).B0().r5().getEditor().LJIJJ.invoke().LJIIIIZZ();
        if (iNLEPlayerLJIIIIZZ != null) {
            iNLEPlayerLJIIIIZZ.LLIL();
        }
        C732290ShE c732290ShELLILL = ((C733610SjM) ((BaseSticker) aLambdaS146S1200000_17.l1)).LLILL(aLambdaS146S1200000_17.s0);
        if (c732290ShELLILL != null && (textTemplateStickerModel = c732290ShELLILL.LIZIZ) != null) {
            ((ADVEditorStickerComponent) aLambdaS146S1200000_17.l2).O0((C733610SjM) ((BaseSticker) aLambdaS146S1200000_17.l1), textTemplateStickerModel);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS146S1200000_17 aLambdaS146S1200000_17) {
        C1G59.LJIILIIL(C0S6T.LIZIZ, "replaceNlePathByClient");
        NLEEditor nLEEditorLIZ = (NLEEditor) aLambdaS146S1200000_17.l2;
        if (nLEEditorLIZ == null) {
            nLEEditorLIZ = C0SRG.LIZ();
        }
        InfiniPackData infiniPackData = (InfiniPackData) aLambdaS146S1200000_17.l1;
        String str = aLambdaS146S1200000_17.s0;
        nLEEditorLIZ.LJIILIIL(infiniPackData.getNleString());
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLEEditorLIZ.LJIIIZ().LJJJLL().LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
        Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
        while (it.hasNext()) {
            NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) it.next().LJJLIIIJILLIZJL());
            if (nLESegmentVideoDynamicCast != null) {
                NLEResourceAV aVFile = nLESegmentVideoDynamicCast.getAVFile();
                if (aVFile != null) {
                    aVFile.LJIILJJIL(str);
                }
                NLEResourceAV aVFile2 = nLESegmentVideoDynamicCast.getAVFile();
                if (aVFile2 != null) {
                    aVFile2.LJIILL(str);
                }
                Pair<Integer, Integer> pairLIZJ = C527300KfN.LIZJ(str);
                NLEResourceAV aVFile3 = nLESegmentVideoDynamicCast.getAVFile();
                if (aVFile3 != null) {
                    aVFile3.LJIJI(pairLIZJ.getFirst().intValue());
                }
                NLEResourceAV aVFile4 = nLESegmentVideoDynamicCast.getAVFile();
                if (aVFile4 != null) {
                    aVFile4.LJIILIIL(pairLIZJ.getSecond().intValue());
                }
            }
        }
        nLEEditorLIZ.LIZJ();
        nLEEditorLIZ.LJFF();
        nLEEditorLIZ.LJIJ(0L, 0L);
        ((InfiniPackData) aLambdaS146S1200000_17.l1).setNleString(nLEEditorLIZ.LJIIZILJ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS146S1200000_17 aLambdaS146S1200000_17) {
        ((MentionStickerRestoreComponent) aLambdaS146S1200000_17.l2).t0().LLLJ("1230232");
        MentionStickerRestoreComponent mentionStickerRestoreComponent = (MentionStickerRestoreComponent) aLambdaS146S1200000_17.l2;
        Context context = (Context) aLambdaS146S1200000_17.l1;
        String str = aLambdaS146S1200000_17.s0;
        if (mentionStickerRestoreComponent.jy().LIZLLL().LJLLILLLL().LJIIIIZZ()) {
            InterfaceC738680SrX interfaceC738680SrXT0 = mentionStickerRestoreComponent.t0();
            MentionStruct mentionStruct = new MentionStruct();
            String strLIZ = mentionStickerRestoreComponent.jy().LIZLLL().LJLLJ().LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            mentionStruct.setUsername(strLIZ);
            String strLJIILL = mentionStickerRestoreComponent.jy().LIZLLL().LJLLJ().LJIILL();
            if (strLJIILL == null) {
                strLJIILL = "";
            }
            mentionStruct.setUserId(strLJIILL);
            interfaceC738680SrXT0.mL(context, mentionStruct, null, str, new ALambdaS490S0200000_17(mentionStickerRestoreComponent, context, 464));
            VideoEditPageMobHelper.LJJI(mentionStickerRestoreComponent.jy().LIZLLL().LJZ().LIZIZ());
        }
        MentionStickerRestoreComponent mentionStickerRestoreComponent2 = (MentionStickerRestoreComponent) aLambdaS146S1200000_17.l2;
        Context context2 = (Context) aLambdaS146S1200000_17.l1;
        String str2 = aLambdaS146S1200000_17.s0;
        ArrayList<C739410Ssi> arrayListM0 = mentionStickerRestoreComponent2.jy().LIZLLL().LJLLLL().M0();
        if (arrayListM0 != null) {
            Iterator<C739410Ssi> it = arrayListM0.iterator();
            while (it.hasNext()) {
                C739410Ssi next = it.next();
                InterfaceC738680SrX interfaceC738680SrXT02 = mentionStickerRestoreComponent2.t0();
                MentionStruct mentionStruct2 = new MentionStruct();
                String nickname = next.LIZ.getNickname();
                if (nickname == null) {
                    nickname = "";
                }
                mentionStruct2.setUsername(nickname);
                String uid = next.LIZ.getUid();
                if (uid == null) {
                    uid = "";
                }
                mentionStruct2.setUserId(uid);
                String secUid = next.LIZ.getSecUid();
                if (secUid == null) {
                    secUid = "";
                }
                mentionStruct2.setSecUid(secUid);
                interfaceC738680SrXT02.mL(context2, mentionStruct2, null, str2, new ALambdaS490S0200000_17(context2, mentionStickerRestoreComponent2, 465));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS146S1200000_17 aLambdaS146S1200000_17) {
        ArrayList<C739410Ssi> arrayListLIZJ;
        ((MentionStickerRestoreComponent) aLambdaS146S1200000_17.l2).t0().LLLJ("1230232");
        MentionStickerRestoreComponent mentionStickerRestoreComponent = (MentionStickerRestoreComponent) aLambdaS146S1200000_17.l2;
        Context context = (Context) aLambdaS146S1200000_17.l1;
        String str = aLambdaS146S1200000_17.s0;
        if (Intrinsics.areEqual(mentionStickerRestoreComponent.jy().LIZLLL().getShortVideoContext().getEditContextModel().getAppliedPropAutoSticker(), Boolean.TRUE) && (arrayListLIZJ = mentionStickerRestoreComponent.jy().LIZLLL().LJLLLL().LIZJ()) != null) {
            Iterator<C739410Ssi> it = arrayListLIZJ.iterator();
            while (it.hasNext()) {
                C739410Ssi next = it.next();
                boolean z = true;
                if (next.LJFF == 1) {
                    if (next.LIZIZ != 0.0f || next.LIZJ != 0.0f) {
                        z = false;
                    }
                    InterfaceC738680SrX interfaceC738680SrXT0 = mentionStickerRestoreComponent.t0();
                    MentionStruct mentionStruct = new MentionStruct();
                    String nickname = next.LIZ.getNickname();
                    String str2 = "";
                    if (nickname == null) {
                        nickname = "";
                    }
                    mentionStruct.setUsername(nickname);
                    String uid = next.LIZ.getUid();
                    if (uid == null) {
                        uid = "";
                    }
                    mentionStruct.setUserId(uid);
                    String secUid = next.LIZ.getSecUid();
                    if (secUid != null) {
                        str2 = secUid;
                    }
                    mentionStruct.setSecUid(str2);
                    interfaceC738680SrXT0.mL(context, mentionStruct, null, str, new ALambdaS23S0310000_17(z, next, context, mentionStickerRestoreComponent, 4));
                }
            }
        }
        mentionStickerRestoreComponent.jy().LIZLLL().getShortVideoContext().getEditContextModel().setAppliedPropAutoSticker(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS146S1200000_17 aLambdaS146S1200000_17) {
        ArrayList<NLETrack> arrayListLJJLIIIJL;
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        NLESegmentAudio nLESegmentAudioDynamicCast;
        NLEResourceAV nLEResourceAVLJIJJ;
        NLEEditor nLEEditorLIZ = C0SRG.LIZ();
        nLEEditorLIZ.LJIILIIL(aLambdaS146S1200000_17.s0);
        NLEModel nLEModelLJIIIZ = nLEEditorLIZ.LJIIIZ();
        boolean z = false;
        if (nLEModelLJIIIZ != null && (arrayListLJJLIIIJL = nLEModelLJIIIZ.LJJLIIIJL()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                NLETrack next = it.next();
                NLETrack nLETrack = next;
                Intrinsics.checkNotNull(nLETrack);
                if (Intrinsics.areEqual(C712030Rpe.LIZ(nLETrack), "ORIGIN")) {
                    arrayList.add(next);
                }
            }
            C0TWN c0twn = (C0TWN) aLambdaS146S1200000_17.l2;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                NLETrack nLETrack2 = (NLETrack) it2.next();
                if (nLETrack2 != null && (arrayListLJJLIIIJLLLLLLLZ = nLETrack2.LJJLIIIJLLLLLLLZ()) != null) {
                    Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                    while (it3.hasNext()) {
                        NLESegment nLESegmentLJJLIIIJILLIZJL = it3.next().LJJLIIIJILLIZJL();
                        if (nLESegmentLJJLIIIJILLIZJL != null && (nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLESegmentLJJLIIIJILLIZJL)) != null && (nLEResourceAVLJIJJ = NLEResourceAV.LJIJJ(nLESegmentAudioDynamicCast.getAVFile())) != null && Intrinsics.areEqual(nLEResourceAVLJIJJ.LJFF(), c0twn.LIZ) && !Intrinsics.areEqual(nLEResourceAVLJIJJ.LJ(), c0twn.LIZJ)) {
                            nLEResourceAVLJIJJ.LJIILJJIL(c0twn.LIZJ);
                            nLEResourceAVLJIJJ.LJIILL(c0twn.LIZJ);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("InfiniDraftService [replaceModel]: 更新草稿目录 nle resourceFile: ");
                            sb.append(nLEResourceAVLJIJJ.LJ());
                            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                            z = true;
                        }
                    }
                }
            }
            if (z) {
                nLEEditorLIZ.LIZJ();
                nLEEditorLIZ.LJFF();
                nLEEditorLIZ.LJIJ(0L, 0L);
            }
        }
        ((InfiniPackData) aLambdaS146S1200000_17.l1).setNleString(nLEEditorLIZ.LJIIZILJ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS146S1200000_17 aLambdaS146S1200000_17) {
        ArrayList<NLETrack> arrayListLJJLIIIJL;
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        NLETrackSlot nLETrackSlot;
        ArrayList<NLEVideoAnimation> arrayListLJJLIL;
        NLEVideoAnimation nLEVideoAnimation;
        NLESegmentVideoAnimation nLESegmentVideoAnimationLJJJIL;
        String strLIZ;
        NLESegmentVideoAnimation nLESegmentVideoAnimationLJJJIL2;
        NLEEditor nLEEditorLIZ = C0SRG.LIZ();
        nLEEditorLIZ.LJIILIIL(aLambdaS146S1200000_17.s0);
        NLEModel nLEModelLJIIIZ = nLEEditorLIZ.LJIIIZ();
        if (nLEModelLJIIIZ != null && (arrayListLJJLIIIJL = nLEModelLJIIIZ.LJJLIIIJL()) != null && (!arrayListLJJLIIIJL.isEmpty())) {
            Map map = (Map) aLambdaS146S1200000_17.l1;
            NLETrack nLETrack = (NLETrack) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIIIJL);
            if (nLETrack != null && (arrayListLJJLIIIJLLLLLLLZ = nLETrack.LJJLIIIJLLLLLLLZ()) != null && (!arrayListLJJLIIIJLLLLLLLZ.isEmpty()) && (nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIIIJLLLLLLLZ)) != null && (arrayListLJJLIL = nLETrackSlot.LJJLIL()) != null && (!arrayListLJJLIL.isEmpty()) && (nLEVideoAnimation = (NLEVideoAnimation) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIL)) != null && (nLESegmentVideoAnimationLJJJIL = nLEVideoAnimation.LJJJIL()) != null && (strLIZ = nLESegmentVideoAnimationLJJJIL.LIZ()) != null && strLIZ.length() != 0) {
                String strLIZ2 = C1267390iyc.LIZ(strLIZ);
                for (Map.Entry entry : map.entrySet()) {
                    if (strLIZ2 != null) {
                        strLIZ2 = StringsKt__StringsJVMKt.replace$default(strLIZ2, (String) entry.getKey(), (String) entry.getValue(), false, 4, (Object) null);
                    } else {
                        strLIZ2 = null;
                    }
                }
                NLEVideoAnimation nLEVideoAnimation2 = (NLEVideoAnimation) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIL);
                if (nLEVideoAnimation2 != null && (nLESegmentVideoAnimationLJJJIL2 = nLEVideoAnimation2.LJJJIL()) != null) {
                    nLESegmentVideoAnimationLJJJIL2.LJ(strLIZ2);
                }
            }
        }
        nLEEditorLIZ.LIZJ();
        nLEEditorLIZ.LJFF();
        nLEEditorLIZ.LJIJ(0L, 0L);
        ((InfiniPackData) aLambdaS146S1200000_17.l2).setNleString(nLEEditorLIZ.LJIIZILJ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS146S1200000_17 aLambdaS146S1200000_17) {
        ArrayList<NLETrack> arrayListLJJLIIIJL;
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        NLESegmentVideo nLESegmentVideoDynamicCast;
        NLEResourceAV nLEResourceAVLJIJJ;
        NLEEditor nLEEditorLIZ = C0SRG.LIZ();
        nLEEditorLIZ.LJIILIIL(aLambdaS146S1200000_17.s0);
        NLEModel nLEModelLJIIIZ = nLEEditorLIZ.LJIIIZ();
        boolean z = false;
        if (nLEModelLJIIIZ != null && (arrayListLJJLIIIJL = nLEModelLJIIIZ.LJJLIIIJL()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                NLETrack next = it.next();
                NLETrack nLETrack = next;
                if (nLETrack.LJJLIIIJ() || nLETrack.LJJLJ() == NLETrackType.VIDEO) {
                    arrayList.add(next);
                }
            }
            C0TWN c0twn = (C0TWN) aLambdaS146S1200000_17.l2;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                NLETrack nLETrack2 = (NLETrack) it2.next();
                if (nLETrack2 != null && (arrayListLJJLIIIJLLLLLLLZ = nLETrack2.LJJLIIIJLLLLLLLZ()) != null) {
                    Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                    while (it3.hasNext()) {
                        NLESegment nLESegmentLJJLIIIJILLIZJL = it3.next().LJJLIIIJILLIZJL();
                        if (nLESegmentLJJLIIIJILLIZJL != null && (nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLESegmentLJJLIIIJILLIZJL)) != null && (nLEResourceAVLJIJJ = NLEResourceAV.LJIJJ(nLESegmentVideoDynamicCast.getAVFile())) != null && Intrinsics.areEqual(nLEResourceAVLJIJJ.LJFF(), c0twn.LIZ) && !Intrinsics.areEqual(nLEResourceAVLJIJJ.LJ(), c0twn.LIZJ)) {
                            nLEResourceAVLJIJJ.LJIILJJIL(c0twn.LIZJ);
                            nLEResourceAVLJIJJ.LJIILL(c0twn.LIZJ);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("InfiniDraftService [replaceModel]: 更新草稿目录 resourceFile: ");
                            sb.append(nLEResourceAVLJIJJ.LJ());
                            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                            z = true;
                        }
                    }
                }
            }
            if (z) {
                nLEEditorLIZ.LIZJ();
                nLEEditorLIZ.LJFF();
                nLEEditorLIZ.LJIJ(0L, 0L);
            }
        }
        ((InfiniPackData) aLambdaS146S1200000_17.l1).setNleString(nLEEditorLIZ.LJIIZILJ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS146S1200000_17 aLambdaS146S1200000_17) {
        ArrayList<NLETrack> arrayListLJJLIIIJL;
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        NLESegmentVideo nLESegmentVideoDynamicCast;
        NLEResourceAV nLEResourceAVLJIJJ;
        NLEEditor nLEEditorLIZ = C0SRG.LIZ();
        nLEEditorLIZ.LJIILIIL(aLambdaS146S1200000_17.s0);
        NLEModel nLEModelLJIIIZ = nLEEditorLIZ.LJIIIZ();
        boolean z = false;
        if (nLEModelLJIIIZ != null && (arrayListLJJLIIIJL = nLEModelLJIIIZ.LJJLIIIJL()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                NLETrack next = it.next();
                if (next.LJJLIIIJ()) {
                    arrayList.add(next);
                }
            }
            C0TWN c0twn = (C0TWN) aLambdaS146S1200000_17.l2;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                NLETrack nLETrack = (NLETrack) it2.next();
                if (nLETrack != null && (arrayListLJJLIIIJLLLLLLLZ = nLETrack.LJJLIIIJLLLLLLLZ()) != null) {
                    Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                    while (it3.hasNext()) {
                        NLESegment nLESegmentLJJLIIIJILLIZJL = it3.next().LJJLIIIJILLIZJL();
                        if (nLESegmentLJJLIIIJILLIZJL != null && (nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLESegmentLJJLIIIJILLIZJL)) != null && (nLEResourceAVLJIJJ = NLEResourceAV.LJIJJ(nLESegmentVideoDynamicCast.getAVFile())) != null && !TextUtils.isEmpty(c0twn.LIZIZ) && !Intrinsics.areEqual(nLEResourceAVLJIJJ.LJ(), c0twn.LIZIZ)) {
                            nLEResourceAVLJIJJ.LJIILJJIL(c0twn.LIZIZ);
                            nLEResourceAVLJIJJ.LJIILL(c0twn.LIZ);
                            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("replace nle model resourceFile : ");
                            sb.append(nLEResourceAVLJIJJ.LJ());
                            sb.append(" , resourceId : ");
                            sb.append(nLEResourceAVLJIJJ.LJ());
                            C1G59.LJIILJJIL(c1776250wDM, "InfiniCanvasStreamEditRestoreHandler", StringBuilderCache.release(sb));
                            z = true;
                        }
                    }
                }
            }
            if (z) {
                nLEEditorLIZ.LIZJ();
                nLEEditorLIZ.LJFF();
                nLEEditorLIZ.LJIJ(0L, 0L);
            }
        }
        ((InfiniPackData) aLambdaS146S1200000_17.l1).setNleString(nLEEditorLIZ.LJIIZILJ());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$10(kotlin.jvm.internal.ALambdaS146S1200000_17 r8) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS146S1200000_17.invoke$10(kotlin.jvm.internal.ALambdaS146S1200000_17):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS146S1200000_17 aLambdaS146S1200000_17) {
        ChallengeCenter challengeCenterLJJIIZ;
        ArrayList<AVChallenge> nonRedundantChallenges;
        SocialData socialData;
        CreationParamsConfig creationParamsConfigLIZ;
        CreationParamsConfig creationParamsConfigLIZ2;
        ((HashTagStickerRestoreComponent) aLambdaS146S1200000_17.l2).x0().LLLJ("1230236");
        HashTagStickerRestoreComponent hashTagStickerRestoreComponent = (HashTagStickerRestoreComponent) aLambdaS146S1200000_17.l2;
        Context context = (Context) aLambdaS146S1200000_17.l1;
        String str = aLambdaS146S1200000_17.s0;
        InterfaceC737660Spt interfaceC737660SptLJLJL = hashTagStickerRestoreComponent.u0().LJLJL();
        if (interfaceC737660SptLJLJL != null && (challengeCenterLJJIIZ = interfaceC737660SptLJLJL.LJJIIZ()) != null && (nonRedundantChallenges = challengeCenterLJJIIZ.getNonRedundantChallenges()) != null) {
            Iterator<AVChallenge> it = nonRedundantChallenges.iterator();
            while (it.hasNext()) {
                AVChallenge next = it.next();
                if (next.getWithStickerOnEditPage() == 1) {
                    IEditDataDelegate editData = hashTagStickerRestoreComponent.u0();
                    Intrinsics.checkNotNullParameter(editData, "editData");
                    if (editData.LJLLILLLL().Ai()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('#');
                        sb.append(next.challengeName);
                        C737240SpD.LIZ(StringBuilderCache.release(sb), next, (InterfaceC734140SkD) hashTagStickerRestoreComponent.c.getValue(), hashTagStickerRestoreComponent.u0(), hashTagStickerRestoreComponent.b, ((InterfaceC732660Shp) hashTagStickerRestoreComponent.g.getValue()).Xw0(), str);
                    } else {
                        hashTagStickerRestoreComponent.s0(context, next, str);
                    }
                    InterfaceC737660Spt interfaceC737660SptLJLJL2 = hashTagStickerRestoreComponent.u0().LJLJL();
                    if (interfaceC737660SptLJLJL2 != null) {
                        interfaceC737660SptLJLJL2.LIZLLL();
                    }
                } else {
                    InterfaceC737630Spq interfaceC737630SpqLJLZ = hashTagStickerRestoreComponent.u0().LJLZ();
                    if ((interfaceC737630SpqLJLZ != null && (creationParamsConfigLIZ2 = interfaceC737630SpqLJLZ.LIZ()) != null && creationParamsConfigLIZ2.getShouldDisplayHashSticker()) || ((socialData = hashTagStickerRestoreComponent.u0().getShortVideoContext().getSocialData()) != null && socialData.getExtraSocialExpressType() == 5)) {
                        InterfaceC737630Spq interfaceC737630SpqLJLZ2 = hashTagStickerRestoreComponent.u0().LJLZ();
                        if (interfaceC737630SpqLJLZ2 == null || (creationParamsConfigLIZ = interfaceC737630SpqLJLZ2.LIZ()) == null || !creationParamsConfigLIZ.getForceNotDisplayHashSticker()) {
                            if (!EditPageCommerceHelperKt.LIZJ(hashTagStickerRestoreComponent.u0())) {
                                IEditDataDelegate editData2 = hashTagStickerRestoreComponent.u0();
                                Intrinsics.checkNotNullParameter(editData2, "editData");
                                if (editData2.LJLLILLLL().Ai()) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append('#');
                                    sb2.append(next.challengeName);
                                    C737240SpD.LIZ(StringBuilderCache.release(sb2), null, (InterfaceC734140SkD) hashTagStickerRestoreComponent.c.getValue(), hashTagStickerRestoreComponent.u0(), hashTagStickerRestoreComponent.b, ((InterfaceC732660Shp) hashTagStickerRestoreComponent.g.getValue()).Xw0(), str);
                                } else {
                                    hashTagStickerRestoreComponent.s0(context, next, str);
                                }
                                InterfaceC737660Spt interfaceC737660SptLJLJL3 = hashTagStickerRestoreComponent.u0().LJLJL();
                                if (interfaceC737660SptLJLJL3 != null) {
                                    interfaceC737660SptLJLJL3.LIZLLL();
                                }
                            }
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS146S1200000_17(String str, String str2, InfiniPackData infiniPackData, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = infiniPackData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS146S1200000_17(IPluginService iPluginService, String str, InfiniEnhanceHDRComponent infiniEnhanceHDRComponent, int i) {
        super(0);
        this.$t = i;
        this.l1 = iPluginService;
        this.s0 = str;
        this.l2 = infiniEnhanceHDRComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS146S1200000_17(IPluginService iPluginService, String str, EditRootScene editRootScene, int i) {
        super(0);
        this.$t = i;
        this.l1 = iPluginService;
        this.s0 = str;
        this.l2 = editRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS146S1200000_17(Function1 function1, Function1<? super Music, Unit> function12, Music music, String str) {
        super(0);
        this.$t = str;
        this.l2 = function1;
        this.l1 = function12;
        this.s0 = music;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS146S1200000_17(PublishPresenter publishPresenter, Bitmap bitmap, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = publishPresenter;
        this.l1 = bitmap;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS146S1200000_17(HashTagStickerRestoreComponent hashTagStickerRestoreComponent, Context context, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = hashTagStickerRestoreComponent;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS146S1200000_17(ADVEditorStickerComponent aDVEditorStickerComponent, BaseSticker baseSticker, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = aDVEditorStickerComponent;
        this.l1 = baseSticker;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS146S1200000_17(InfoStickerEditComponent infoStickerEditComponent, StickerItemModel stickerItemModel, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = infoStickerEditComponent;
        this.l1 = stickerItemModel;
        this.s0 = str;
    }
}
