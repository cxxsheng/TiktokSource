package kotlin.jvm.internal;

import X.C0S6X;
import X.C0SG4;
import X.C2317371Fga;
import X.C725310SQk;
import X.C744490T2e;
import X.InterfaceC719760S5b;
import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.davinci.bottom.panel.AudioDesalinationFragment;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.editSticker.model.EffectTextModel;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.port.in.edit.DataDiff$Stage;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.edit.EditPerfMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.InfiniAdvanceEditorComponentV2;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorPreviewComponent;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.InfiniSubtitleViewComponent;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance.InfiniSubtitleViewComponentV2;
import com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene;
import com.ss.android.ugc.gamora.recorder.text.RecordTextInputUIComponent;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes10.dex */
public class ALambdaS130S0110000_17 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S0110000_17(AudioDesalinationFragment audioDesalinationFragment, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = audioDesalinationFragment;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S0110000_17(InfiniSubtitleViewComponentV2 infiniSubtitleViewComponentV2, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = infiniSubtitleViewComponentV2;
        this.z1 = z;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS130S0110000_17 aLambdaS130S0110000_17) {
        ((RecordTextInputUIComponent) aLambdaS130S0110000_17.l0).p1(aLambdaS130S0110000_17.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS130S0110000_17 aLambdaS130S0110000_17) {
        return Float.valueOf(((AudioDesalinationFragment) aLambdaS130S0110000_17.l0).HV().getCurDuration(aLambdaS130S0110000_17.z1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS130S0110000_17 aLambdaS130S0110000_17) {
        RecordTextInputUIComponent recordTextInputUIComponent = (RecordTextInputUIComponent) aLambdaS130S0110000_17.l0;
        recordTextInputUIComponent.getClass();
        recordTextInputUIComponent.setState(AFLambdaS373S0000000_17.get$arr$(362));
        ((RecordTextInputUIComponent) aLambdaS130S0110000_17.l0).p1(aLambdaS130S0110000_17.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS130S0110000_17 aLambdaS130S0110000_17) {
        if (aLambdaS130S0110000_17.z1) {
            ((ADVEditorPreviewComponent) aLambdaS130S0110000_17.l0).ik().LLIL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS130S0110000_17 aLambdaS130S0110000_17) {
        boolean z;
        CoverPublishModel coverPublishModelLJJII;
        EffectTextModel effectTextModel;
        C2317371Fga.LJJIII.LJJIIZ();
        if (!DraftServiceOld.LIZ.LJIIJJI(Boolean.valueOf(aLambdaS130S0110000_17.z1)) && (coverPublishModelLJJII = ((AwemeDraft) aLambdaS130S0110000_17.l0).LJJII()) != null && (effectTextModel = coverPublishModelLJJII.getEffectTextModel()) != null && effectTextModel.getTextSticker() != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS130S0110000_17 aLambdaS130S0110000_17) {
        ADVEditorLegacyApi.QuitFrom quitFrom;
        ADVEditorLegacyLogicComponent aDVEditorLegacyLogicComponent = ((InfiniAdvanceEditorComponentV2) aLambdaS130S0110000_17.l0).E;
        if (aDVEditorLegacyLogicComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legacyApi");
            aDVEditorLegacyLogicComponent = null;
        }
        if (aLambdaS130S0110000_17.z1) {
            quitFrom = ADVEditorLegacyApi.QuitFrom.CANCEL;
        } else {
            quitFrom = ADVEditorLegacyApi.QuitFrom.SAVE;
        }
        aDVEditorLegacyLogicComponent.dF0(quitFrom);
        ((InfiniAdvanceEditorComponentV2) aLambdaS130S0110000_17.l0).clear();
        ((InfiniAdvanceEditorComponentV2) aLambdaS130S0110000_17.l0).Q0(aLambdaS130S0110000_17.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS130S0110000_17 aLambdaS130S0110000_17) {
        if (!aLambdaS130S0110000_17.z1) {
            InfiniAdvanceEditorComponentV2 infiniAdvanceEditorComponentV2 = (InfiniAdvanceEditorComponentV2) aLambdaS130S0110000_17.l0;
            C0SG4 c0sg4 = (C0SG4) infiniAdvanceEditorComponentV2.w.getValue(infiniAdvanceEditorComponentV2, InfiniAdvanceEditorComponentV2.S[7]);
            if (c0sg4 != null) {
                c0sg4.LIZIZ(((InfiniAdvanceEditorComponentV2) aLambdaS130S0110000_17.l0).F0().r5().getData(), DataDiff$Stage.ADVANCE_EDITOR_ENTER, C725310SQk.LIZIZ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS130S0110000_17 aLambdaS130S0110000_17) {
        if (((InfiniSubtitleViewComponent) aLambdaS130S0110000_17.l0).getState().LIZIZ && !aLambdaS130S0110000_17.z1) {
            InfiniSubtitleViewComponent infiniSubtitleViewComponent = (InfiniSubtitleViewComponent) aLambdaS130S0110000_17.l0;
            ((InfiniMusicPanelComponentApi) infiniSubtitleViewComponent.q.getValue(infiniSubtitleViewComponent, InfiniSubtitleViewComponent.I[10])).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS130S0110000_17 aLambdaS130S0110000_17) {
        if (((InfiniSubtitleViewComponentV2) aLambdaS130S0110000_17.l0).getState().LIZIZ && !aLambdaS130S0110000_17.z1) {
            InfiniSubtitleViewComponentV2 infiniSubtitleViewComponentV2 = (InfiniSubtitleViewComponentV2) aLambdaS130S0110000_17.l0;
            ((InfiniMusicPanelComponentApi) infiniSubtitleViewComponentV2.n.getValue(infiniSubtitleViewComponentV2, InfiniSubtitleViewComponentV2.L[9])).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS130S0110000_17 aLambdaS130S0110000_17) {
        if (aLambdaS130S0110000_17.z1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("淡入：");
            String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(((AudioDesalinationFragment) aLambdaS130S0110000_17.l0).HV().getCurDuration(aLambdaS130S0110000_17.z1))}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
            sb.append((char) 31186);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("淡出：");
        String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(((AudioDesalinationFragment) aLambdaS130S0110000_17.l0).HV().getCurDuration(aLambdaS130S0110000_17.z1))}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        sb2.append(str2);
        sb2.append((char) 31186);
        return StringBuilderCache.release(sb2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS130S0110000_17 aLambdaS130S0110000_17) {
        boolean z;
        InfoStickerModel infoStickerModelLJJLIIIJ;
        List<StickerItemModel> list;
        C2317371Fga.LJJIII.LJJIIZ();
        if (!DraftServiceOld.LIZ.LJIIJJI(Boolean.valueOf(aLambdaS130S0110000_17.z1)) && (infoStickerModelLJJLIIIJ = ((AwemeDraft) aLambdaS130S0110000_17.l0).LJJLIIIJ()) != null && (list = infoStickerModelLJJLIIIJ.stickers) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((StickerItemModel) next).isLocalHashTagSticker()) {
                    if (next != null) {
                        z = true;
                    }
                }
            }
            z = false;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS130S0110000_17 aLambdaS130S0110000_17) {
        boolean z;
        InfoStickerModel infoStickerModelLJJLIIIJ;
        List<StickerItemModel> list;
        C2317371Fga.LJJIII.LJJIIZ();
        if (!DraftServiceOld.LIZ.LJIIJJI(Boolean.valueOf(aLambdaS130S0110000_17.z1)) && (infoStickerModelLJJLIIIJ = ((AwemeDraft) aLambdaS130S0110000_17.l0).LJJLIIIJ()) != null && (list = infoStickerModelLJJLIIIJ.stickers) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                StickerItemModel stickerItemModel = (StickerItemModel) next;
                Intrinsics.checkNotNull(stickerItemModel);
                if (C744490T2e.LIZIZ(stickerItemModel)) {
                    if (next != null) {
                        z = true;
                    }
                }
            }
            z = false;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS130S0110000_17 aLambdaS130S0110000_17) {
        Integer numValueOf;
        ImageEditingRootScene imageEditingRootScene = (ImageEditingRootScene) aLambdaS130S0110000_17.l0;
        boolean z = aLambdaS130S0110000_17.z1;
        InterfaceC719760S5b interfaceC719760S5bLLLII = imageEditingRootScene.LLLII();
        if (interfaceC719760S5bLLLII != null) {
            interfaceC719760S5bLLLII.stop();
        }
        imageEditingRootScene.LLLIIL().setVideoEditorType(12);
        Intent intent = new Intent();
        intent.putExtra("new_comer_publish_story", z);
        VideoPublishEditModel videoPublishEditModelLLLIIL = imageEditingRootScene.LLLIIL();
        Intrinsics.checkNotNull(videoPublishEditModelLLLIIL, "null cannot be cast to non-null type java.io.Serializable");
        intent.putExtra("args", (Serializable) videoPublishEditModelLLLIIL);
        if (imageEditingRootScene.LLLIIL().isEditPageIMShare()) {
            InterfaceC719760S5b interfaceC719760S5bLLLII2 = imageEditingRootScene.LLLII();
            if (interfaceC719760S5bLLLII2 != null) {
                numValueOf = Integer.valueOf(interfaceC719760S5bLLLII2.getCurrentIndex());
            } else {
                numValueOf = null;
            }
            C0S6X c0s6x = (C0S6X) ServiceManager.get().getService(C0S6X.class);
            Activity activityRequireActivity = imageEditingRootScene.requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            c0s6x.LJFF(activityRequireActivity, new ALambdaS949S0100000_12(numValueOf, 57), imageEditingRootScene.LLLIIL(), null);
        } else {
            ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService().quickPublish((FragmentActivity) imageEditingRootScene.getActivity(), intent, "video_edit_page");
        }
        ((EditPerfMobHelper) ((ImageEditingRootScene) aLambdaS130S0110000_17.l0).f13843t.getValue()).LIZIZ("image_story_publish");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S0110000_17(boolean z, InfiniAdvanceEditorComponentV2 infiniAdvanceEditorComponentV2, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = infiniAdvanceEditorComponentV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S0110000_17(boolean z, AudioDesalinationFragment audioDesalinationFragment, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = audioDesalinationFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S0110000_17(boolean z, AwemeDraft awemeDraft, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = awemeDraft;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S0110000_17(boolean z, ADVEditorPreviewComponent aDVEditorPreviewComponent, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = aDVEditorPreviewComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S0110000_17(InfiniSubtitleViewComponent infiniSubtitleViewComponent, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = infiniSubtitleViewComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S0110000_17(RecordTextInputUIComponent recordTextInputUIComponent, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = recordTextInputUIComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S0110000_17(InfiniAdvanceEditorComponentV2 infiniAdvanceEditorComponentV2, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = infiniAdvanceEditorComponentV2;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S0110000_17(ImageEditingRootScene imageEditingRootScene, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = imageEditingRootScene;
        this.z1 = z;
    }
}
