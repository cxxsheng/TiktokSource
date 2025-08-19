package kotlin.jvm.internal;

import X.AbstractC737950SqM;
import X.C0SJ8;
import X.C2268221DjV;
import X.C620802Nn;
import X.C701690RXo;
import X.C715310Ruw;
import X.C730780Sen;
import X.InterfaceC709600Rlj;
import X.InterfaceC716300RwX;
import X.InterfaceC716890RxU;
import X.InterfaceC730810Seq;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.musicStream.MusicDownloadUseUrlKey;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.VEVoiceEffectLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.VCOriginalAudioLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3;
import com.ss.android.ugc.aweme.tools.draft.service.DraftMobService;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniVCOriginalAudioLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniVEVoiceEffectComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.gamora.editor.music.EditMusicViewModel;
import dmt.av.video.editorfactory.VEVideoEditor;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS291S0300000_17;
import kotlin.jvm.internal.ALambdaS38S1400000_17;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes10.dex */
public class ALambdaS174S0400000_17 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS174S0400000_17 aLambdaS174S0400000_17, Object obj, Object obj2) {
        Effect effect = (Effect) obj;
        C0SJ8 component = (C0SJ8) obj2;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(component, "component");
        Function1 function1 = (Function1) aLambdaS174S0400000_17.l0;
        if (function1 != null) {
            function1.invoke(effect);
        }
        ((VEVoiceEffectLogicComponent) aLambdaS174S0400000_17.l3).s0((FragmentActivity) aLambdaS174S0400000_17.l1, effect);
        ((Function2) aLambdaS174S0400000_17.l2).invoke(effect, component);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS174S0400000_17 aLambdaS174S0400000_17, Object obj, Object obj2) {
        Effect effect = (Effect) obj;
        C0SJ8 component = (C0SJ8) obj2;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(component, "component");
        Function1 function1 = (Function1) aLambdaS174S0400000_17.l0;
        if (function1 != null) {
            function1.invoke(effect);
        }
        ((VCOriginalAudioLogicComponent) aLambdaS174S0400000_17.l3).s0((FragmentActivity) aLambdaS174S0400000_17.l1, effect);
        ((Function2) aLambdaS174S0400000_17.l2).invoke(effect, component);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS174S0400000_17 aLambdaS174S0400000_17, Object obj, Object obj2) {
        Effect successEffect = (Effect) obj;
        C0SJ8 component = (C0SJ8) obj2;
        Intrinsics.checkNotNullParameter(successEffect, "successEffect");
        Intrinsics.checkNotNullParameter(component, "component");
        Function1 function1 = (Function1) aLambdaS174S0400000_17.l0;
        if (function1 != null) {
            function1.invoke(successEffect);
        }
        ((InfiniVCOriginalAudioLogicComponent) aLambdaS174S0400000_17.l3).s0((FragmentActivity) aLambdaS174S0400000_17.l1, successEffect);
        ((Function2) aLambdaS174S0400000_17.l2).invoke(successEffect, component);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS174S0400000_17 aLambdaS174S0400000_17, Object obj, Object obj2) {
        Effect successEffect = (Effect) obj;
        C0SJ8 component = (C0SJ8) obj2;
        Intrinsics.checkNotNullParameter(successEffect, "successEffect");
        Intrinsics.checkNotNullParameter(component, "component");
        Function1 function1 = (Function1) aLambdaS174S0400000_17.l0;
        if (function1 != null) {
            function1.invoke(successEffect);
        }
        ((InfiniVEVoiceEffectComponent) aLambdaS174S0400000_17.l3).s0((FragmentActivity) aLambdaS174S0400000_17.l1, successEffect);
        ((Function2) aLambdaS174S0400000_17.l2).invoke(successEffect, component);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS174S0400000_17 aLambdaS174S0400000_17, Object obj, Object obj2) {
        String urlKey;
        UrlModel urlModel;
        UrlModel urlModel2;
        final AVMusic aVMusic = (AVMusic) obj;
        String str = (String) obj2;
        C730780Sen c730780Sen = C730780Sen.LIZ;
        String urlKey2 = null;
        if (aVMusic != null && (urlModel2 = aVMusic.playUrl) != null) {
            urlKey = urlModel2.getUrlKey();
        } else {
            urlKey = null;
        }
        String strLJFF = c730780Sen.LJFF(str, urlKey);
        if ((strLJFF == null || StringsKt__StringsKt.isBlank(strLJFF)) && str != null && !StringsKt__StringsKt.isBlank(str)) {
            if (MusicDownloadUseUrlKey.LIZ() && aVMusic != null && (urlModel = aVMusic.playUrl) != null) {
                urlKey2 = urlModel.getUrlKey();
            }
            final VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aLambdaS174S0400000_17.l2;
            final InterfaceC716300RwX interfaceC716300RwX = (InterfaceC716300RwX) aLambdaS174S0400000_17.l1;
            final EditMusicViewModel editMusicViewModel = (EditMusicViewModel) aLambdaS174S0400000_17.l0;
            final InterfaceC716890RxU interfaceC716890RxU = (InterfaceC716890RxU) aLambdaS174S0400000_17.l3;
            c730780Sen.LJI(new InterfaceC730810Seq() { // from class: com.ss.android.ugc.gamora.editor.music.MusicCheckHelper$restoreDraftMusic$3$1
                @Override // X.InterfaceC730810Seq
                public final void onConnected(String str2) {
                }

                @Override // X.InterfaceC730810Seq
                public final void onFinished(String str2) {
                }

                @Override // X.InterfaceC730810Seq
                public final void onProgress(String str2, float f) {
                }

                @Override // X.InterfaceC730810Seq
                public final void onOpenResult(String str2, boolean z) {
                    C620802Nn.LIZ(new ALambdaS38S1400000_17(videoPublishEditModel, str2, interfaceC716300RwX, editMusicViewModel, aVMusic, 0));
                }

                @Override // X.InterfaceC730810Seq
                public final void onError(String str2, int i, int i2, String str3) {
                    C620802Nn.LIZ(new ALambdaS291S0300000_17(videoPublishEditModel, interfaceC716890RxU, interfaceC716300RwX, 27));
                }
            }, str, urlKey2);
        } else {
            C620802Nn.LIZ(new ALambdaS38S1400000_17((VideoPublishEditModel) aLambdaS174S0400000_17.l2, str, aVMusic, (InterfaceC716300RwX) aLambdaS174S0400000_17.l1, (EditMusicViewModel) aLambdaS174S0400000_17.l0, 1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS174S0400000_17 aLambdaS174S0400000_17, Object obj, Object obj2) {
        InterfaceC716300RwX interfaceC716300RwX;
        EditMusicViewModel editMusicViewModel;
        VEVideoEditor vEVideoEditorSA;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        C2268221DjV.LIZ().LJJJZ();
        DraftMobService.LIZ.LIZIZ(((VideoPublishEditModel) aLambdaS174S0400000_17.l2).getEditContextModel().getCreationId());
        if (zBooleanValue && (interfaceC716300RwX = (InterfaceC716300RwX) aLambdaS174S0400000_17.l1) != null && (editMusicViewModel = (EditMusicViewModel) aLambdaS174S0400000_17.l0) != null) {
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aLambdaS174S0400000_17.l2;
            InterfaceC716890RxU interfaceC716890RxU = (InterfaceC716890RxU) aLambdaS174S0400000_17.l3;
            if (!TextUtils.isEmpty(videoPublishEditModel.getNleData()) && (vEVideoEditorSA = interfaceC716300RwX.sA()) != null) {
                C715310Ruw.LIZLLL("", vEVideoEditorSA.LJJ(), new ALambdaS49S1300000_17(str, interfaceC716890RxU, videoPublishEditModel, editMusicViewModel, 5));
            }
        } else {
            C701690RXo.LJ().LJI(null, false);
            C620802Nn.LIZ(new ALambdaS291S0300000_17((InterfaceC716890RxU) aLambdaS174S0400000_17.l3, (VideoPublishEditModel) aLambdaS174S0400000_17.l2, (InterfaceC716300RwX) aLambdaS174S0400000_17.l1, 28));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS174S0400000_17 aLambdaS174S0400000_17, Object obj, Object obj2) {
        String str;
        String msg = (String) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        ((TextStickerInputLayoutV3) aLambdaS174S0400000_17.l2).LJJJI(0, (Effect) aLambdaS174S0400000_17.l1);
        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f118afc, ((AbstractC737950SqM) aLambdaS174S0400000_17.l3).LIZIZ);
        AbstractC737950SqM abstractC737950SqM = (AbstractC737950SqM) aLambdaS174S0400000_17.l3;
        InterfaceC709600Rlj interfaceC709600Rlj = abstractC737950SqM.LJFF;
        if (interfaceC709600Rlj != null) {
            Effect effect = (Effect) aLambdaS174S0400000_17.l1;
            EffectCategoryModel effectCategoryModel = (EffectCategoryModel) aLambdaS174S0400000_17.l0;
            if (Intrinsics.areEqual(abstractC737950SqM.LJFF(), Boolean.TRUE)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            interfaceC709600Rlj.onTextTemplateEvent("click_text_template", effect, effectCategoryModel, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_multi_lines_template", str)), null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS174S0400000_17(Function1 function1, Function1<? super Effect, Unit> function12, InfiniVCOriginalAudioLogicComponent infiniVCOriginalAudioLogicComponent, FragmentActivity fragmentActivity, Function2<? super Effect, ? super C0SJ8, Unit> function2) {
        super(2);
        this.$t = function2;
        this.l0 = function1;
        this.l3 = function12;
        this.l1 = infiniVCOriginalAudioLogicComponent;
        this.l2 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S0400000_17(VideoPublishEditModel videoPublishEditModel, InterfaceC716300RwX interfaceC716300RwX, EditMusicViewModel editMusicViewModel, InterfaceC716890RxU interfaceC716890RxU, int i) {
        super(2);
        this.$t = i;
        this.l2 = videoPublishEditModel;
        this.l1 = interfaceC716300RwX;
        this.l0 = editMusicViewModel;
        this.l3 = interfaceC716890RxU;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS174S0400000_17(Function1 function1, Function1<? super Effect, Unit> function12, VEVoiceEffectLogicComponent vEVoiceEffectLogicComponent, FragmentActivity fragmentActivity, Function2<? super Effect, ? super C0SJ8, Unit> function2) {
        super(2);
        this.$t = function2;
        this.l0 = function1;
        this.l3 = function12;
        this.l1 = vEVoiceEffectLogicComponent;
        this.l2 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS174S0400000_17(Function1 function1, Function1<? super Effect, Unit> function12, VCOriginalAudioLogicComponent vCOriginalAudioLogicComponent, FragmentActivity fragmentActivity, Function2<? super Effect, ? super C0SJ8, Unit> function2) {
        super(2);
        this.$t = function2;
        this.l0 = function1;
        this.l3 = function12;
        this.l1 = vCOriginalAudioLogicComponent;
        this.l2 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS174S0400000_17(Function1 function1, Function1<? super Effect, Unit> function12, InfiniVEVoiceEffectComponent infiniVEVoiceEffectComponent, FragmentActivity fragmentActivity, Function2<? super Effect, ? super C0SJ8, Unit> function2) {
        super(2);
        this.$t = function2;
        this.l0 = function1;
        this.l3 = function12;
        this.l1 = infiniVEVoiceEffectComponent;
        this.l2 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S0400000_17(TextStickerInputLayoutV3 textStickerInputLayoutV3, Effect effect, AbstractC737950SqM abstractC737950SqM, EffectCategoryModel effectCategoryModel, int i) {
        super(2);
        this.$t = i;
        this.l2 = textStickerInputLayoutV3;
        this.l1 = effect;
        this.l3 = abstractC737950SqM;
        this.l0 = effectCategoryModel;
    }
}
