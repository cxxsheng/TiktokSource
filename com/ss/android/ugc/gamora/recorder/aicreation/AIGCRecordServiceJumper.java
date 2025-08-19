package com.ss.android.ugc.gamora.recorder.aicreation;

import X.C0G48;
import X.C0GHO;
import X.C0GL0;
import X.C0GL1;
import X.C0GL4;
import X.C0GME;
import X.C0GMF;
import X.C0GMG;
import X.C0GMI;
import X.C0GMS;
import X.C418540GMn;
import X.C8183031m;
import X.C893080Ytz;
import android.content.Context;
import androidx.activity.ComponentActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import com.ss.android.ugc.aweme.aicreation.AIType;
import com.ss.android.ugc.aweme.aicreation.MultiLoraTemplateItem;
import com.ss.android.ugc.aweme.aicreation.MultiLoraTemplateList;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.property.AICreationMultipleStyles;
import com.ss.android.ugc.aweme.property.AICreationPreloadSwitch;
import com.ss.android.ugc.aweme.property.AIGCShootSameDownloadEffect;
import com.ss.android.ugc.aweme.property.AIGCShootSameJumperAICreationComponentOpt;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraOldJumper;
import com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUgcJumper;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes2.dex */
public final class AIGCRecordServiceJumper extends C0GL4<Unit> {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final C0GMG LIZIZ;
    public final Context LIZJ;
    public final ShortVideoContext LIZLLL;
    public final AICreationModel LJ;
    public final boolean LJFF;
    public final String LJI;
    public final Effect LJII;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ() {
        boolean z;
        AIGCUgcFusionToolsData.Flow fusionFlow;
        int i;
        AIGCUgcFusionToolsData fusionToolsData;
        AiPortraitModelListResponse multiPortraitModel;
        List<AiPortraitModelStruct> listLIZJ;
        List<AiPortraitModelStruct> listLIZJ2;
        LoraUgcPrompt loraUgcPromptLJJIIZI;
        Effect effect;
        String effectId;
        boolean z2;
        boolean z3;
        boolean z4;
        AIGCUgcFusionToolsData fusionToolsData2;
        MultiLoraTemplateList multiLoraTemplateListLJIL;
        List<MultiLoraTemplateItem> list;
        CoroutineScope CoroutineScope;
        LoraUgcPrompt loraUgcPromptLJJIIZI2 = null;
        LoraUgcPrompt loraUgcPromptLJJIIZI3 = null;
        String strLJIJ = null;
        if (this.LJII == null && ((Boolean) AIGCShootSameDownloadEffect.LIZ.getValue()).booleanValue()) {
            C0GMF c0gmf = new C0GMF(this.LIZ, this.LIZIZ);
            if (StringsKt__StringsKt.isBlank(c0gmf.LIZ.LIZJ.getEffectList())) {
                Context context = c0gmf.LIZ.LIZ;
                CreativeStyleToastFactory.LIZJ(context, ContextCompat.getString(context, R.string.__res_0x7f112a8a));
                return;
            }
            Context context2 = c0gmf.LIZ.LIZ;
            if (context2 instanceof ComponentActivity) {
                CoroutineScope = LifecycleOwnerKt.getLifecycleScope(C893080Ytz.LIZJ((LifecycleOwner) context2, true));
            } else {
                CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()));
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScope, new C0GME(CoroutineExceptionHandler.Key, c0gmf), null, new AIGCEffectDownloadTask$jump$2(c0gmf, null), 2, null);
            return;
        }
        Effect effect2 = this.LJII;
        if (effect2 != null && (multiLoraTemplateListLJIL = C418540GMn.LJIL(effect2)) != null && (list = multiLoraTemplateListLJIL.a) != null) {
            z = !list.isEmpty();
        } else {
            z = false;
        }
        if ((AigcUgcFusionMainConfig.LIZ() || ((fusionToolsData2 = this.LJ.getFusionToolsData()) != null && fusionToolsData2.getFusionFlow() != null)) && (this.LIZ.LJFF || ((fusionToolsData = this.LJ.getFusionToolsData()) != null && fusionToolsData.getFusionFlow() != null))) {
            AIGCUgcFusionToolsData fusionToolsData3 = this.LJ.getFusionToolsData();
            if (fusionToolsData3 == null || (fusionFlow = fusionToolsData3.getFusionFlow()) == null || ((i = C0GMI.LIZ[fusionFlow.ordinal()]) != 1 && i != 2)) {
                new C0GMS(this.LIZ).LIZ();
                return;
            } else {
                this.LIZIZ.LJFF.invoke(new ALambdaS840S0100000_9(this, 526));
                return;
            }
        }
        String aiType = this.LJ.getAiType();
        AIType aIType = AIType.AILora;
        if ((Intrinsics.areEqual(aiType, aIType.getValue()) || Intrinsics.areEqual(this.LJ.getAiType(), AIType.AIUGCLora.getValue())) && z) {
            String aiType2 = this.LJ.getAiType();
            AIType aIType2 = AIType.AIUGCLora;
            if (Intrinsics.areEqual(aiType2, aIType2.getValue()) && this.LJ.getUgcLoraData() == null) {
                AICreationModel aICreationModel = this.LJ;
                Boolean boolValueOf = Boolean.valueOf(Intrinsics.areEqual(this.LJ.getAiType(), aIType2.getValue()));
                Boolean boolValueOf2 = Boolean.valueOf(this.LJFF);
                Effect effect3 = this.LJ.getEffect();
                if (effect3 != null) {
                    loraUgcPromptLJJIIZI = C418540GMn.LJJIIZI(effect3);
                } else {
                    loraUgcPromptLJJIIZI = null;
                }
                aICreationModel.setUgcLoraData(new AIGCUGCLORAData(boolValueOf, boolValueOf2, loraUgcPromptLJJIIZI, null, null, null, null, null, null, null, null, null, null, null, -1, null, null, null, null, null, null, null, null, null, null, null, null, null));
            }
            Context context3 = this.LIZJ;
            ShortVideoContext shortVideoContext = this.LIZLLL;
            AICreationModel aICreationModel2 = this.LJ;
            String string = shortVideoContext.F;
            if (string == null) {
                string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            AIGCLoraMultiParticipantsJumper aIGCLoraMultiParticipantsJumper = new AIGCLoraMultiParticipantsJumper(new C0GL0(context3, shortVideoContext, aICreationModel2, string, false, 112), new C8183031m(this.LIZIZ.LIZ));
            if (((Boolean) AIGCShootSameJumperAICreationComponentOpt.LIZ.getValue()).booleanValue()) {
                AiPortraitModelListResponse multiPortraitModel2 = aIGCLoraMultiParticipantsJumper.LIZLLL.getMultiPortraitModel();
                if (multiPortraitModel2 != null && (listLIZJ2 = C0GHO.LIZJ(multiPortraitModel2)) != null && !listLIZJ2.isEmpty() && (!(listLIZJ2 instanceof Collection) || !listLIZJ2.isEmpty())) {
                    Iterator<T> it = listLIZJ2.iterator();
                    while (it.hasNext()) {
                        if (((AiPortraitModelStruct) it.next()).getTaskStatusImpl() != AiPortraitTaskStatusEnum.AiPortraitFailed.getValue()) {
                            aIGCLoraMultiParticipantsJumper.LIZ(aIGCLoraMultiParticipantsJumper.LIZLLL.getMultiPortraitModel());
                            return;
                        }
                    }
                }
                AiPortraitModelListResponse multiPortraitModel3 = aIGCLoraMultiParticipantsJumper.LIZLLL.getMultiPortraitModel();
                if (multiPortraitModel3 != null && (C0GHO.LIZ(multiPortraitModel3) <= 0 || C0GHO.LJFF(multiPortraitModel3) <= 0)) {
                    aIGCLoraMultiParticipantsJumper.LIZJ();
                    return;
                } else {
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AIGCLoraMultiParticipantsJumper$fetchModelListFromNetwork$1(aIGCLoraMultiParticipantsJumper, null), 3, null);
                    return;
                }
            }
            AiPortraitModelListResponse multiPortraitModel4 = aIGCLoraMultiParticipantsJumper.LIZLLL.getMultiPortraitModel();
            if (multiPortraitModel4 != null && (listLIZJ = C0GHO.LIZJ(multiPortraitModel4)) != null && !listLIZJ.isEmpty()) {
                Iterator<AiPortraitModelStruct> it2 = listLIZJ.iterator();
                while (it2.hasNext()) {
                    if (it2.next().getTaskStatusImpl() != AiPortraitTaskStatusEnum.AiPortraitFailed.getValue()) {
                        aIGCLoraMultiParticipantsJumper.LIZ(aIGCLoraMultiParticipantsJumper.LIZLLL.getMultiPortraitModel());
                        return;
                    }
                }
            }
            if (aIGCLoraMultiParticipantsJumper.LIZLLL.getMultiPortraitModel() == null || ((multiPortraitModel = aIGCLoraMultiParticipantsJumper.LIZLLL.getMultiPortraitModel()) != null && (C0GHO.LIZ(multiPortraitModel) <= 0 || C0GHO.LJFF(multiPortraitModel) <= 0))) {
                aIGCLoraMultiParticipantsJumper.LIZJ();
                return;
            } else {
                aIGCLoraMultiParticipantsJumper.LIZIZ();
                return;
            }
        }
        if ((Intrinsics.areEqual(this.LJ.getAiType(), aIType.getValue()) || Intrinsics.areEqual(this.LJ.getAiType(), AIType.AIUGCLora.getValue())) && (effect = this.LJ.getEffect()) != null && C418540GMn.LJJIIJ(effect)) {
            UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
            Effect effect4 = this.LJ.getEffect();
            if (effect4 != null) {
                effectId = effect4.getEffectId();
            } else {
                effectId = null;
            }
            if (!UnifyAIGCEffectConfig.LJIILJJIL(effectId)) {
                if (this.LJ.getUgcLoraData() == null) {
                    AICreationModel aICreationModel3 = this.LJ;
                    Boolean boolValueOf3 = Boolean.valueOf(Intrinsics.areEqual(this.LJ.getAiType(), AIType.AIUGCLora.getValue()));
                    Boolean boolValueOf4 = Boolean.valueOf(this.LJFF);
                    Effect effect5 = this.LJ.getEffect();
                    if (effect5 != null) {
                        loraUgcPromptLJJIIZI2 = C418540GMn.LJJIIZI(effect5);
                    }
                    aICreationModel3.setUgcLoraData(new AIGCUGCLORAData(boolValueOf3, boolValueOf4, loraUgcPromptLJJIIZI2, null, null, null, null, null, null, null, null, null, null, null, -1, null, null, null, null, null, null, null, null, null, null, null, null, null));
                }
                C0GL0 c0gl0 = this.LIZ;
                if (AigcUgcFusionMainConfig.LIZ()) {
                    z2 = false;
                } else {
                    z2 = this.LIZ.LJFF;
                }
                new C0GL1(C0GL0.LIZJ(c0gl0, null, null, null, null, null, this.LJI, null, null, null, null, null, z2, this.LIZIZ.LIZIZ, -8193, 7)).LIZ();
                return;
            }
        }
        if (Intrinsics.areEqual(this.LJ.getAiType(), AIType.AIUGCLora.getValue())) {
            if (this.LJ.getUgcLoraData() == null) {
                AICreationModel aICreationModel4 = this.LJ;
                Boolean bool = Boolean.TRUE;
                Boolean boolValueOf5 = Boolean.valueOf(this.LJFF);
                Effect effect6 = this.LJ.getEffect();
                if (effect6 != null) {
                    loraUgcPromptLJJIIZI3 = C418540GMn.LJJIIZI(effect6);
                }
                aICreationModel4.setUgcLoraData(new AIGCUGCLORAData(bool, boolValueOf5, loraUgcPromptLJJIIZI3, null, null, null, null, null, null, null, null, null, null, null, -1, null, null, null, null, null, null, null, null, null, null, null, null, null));
            }
            C0GL0 c0gl02 = this.LIZ;
            if (AigcUgcFusionMainConfig.LIZ()) {
                z4 = false;
            } else {
                z4 = this.LIZ.LJFF;
            }
            new AIGCLoraUgcJumper(C0GL0.LIZJ(c0gl02, null, null, null, null, null, this.LJI, null, null, null, null, null, z4, "aigc_create_page", -8193, 7)).LIZ();
            return;
        }
        if (Intrinsics.areEqual(this.LJ.getAiType(), aIType.getValue())) {
            C0GL0 c0gl03 = this.LIZ;
            if (AigcUgcFusionMainConfig.LIZ()) {
                z3 = false;
            } else {
                z3 = this.LIZ.LJFF;
            }
            Effect effect7 = this.LJ.getEffect();
            if (effect7 != null) {
                strLJIJ = C418540GMn.LJIJ(effect7);
            }
            new AIGCLoraOldJumper(C0GL0.LIZJ(c0gl03, strLJIJ, null, null, null, null, this.LJI, null, null, null, null, null, z3, null, -8197, 23)).LIZ();
            return;
        }
        if (AICreationPreloadSwitch.LIZ()) {
            Effect effect8 = this.LJ.getEffect();
            if (effect8 != null) {
                AICreationEffectDownloader.LIZ.getClass();
                AICreationEffectDownloader.LJIIIIZZ(effect8);
            } else {
                AICreationEffectDownloader aICreationEffectDownloader = AICreationEffectDownloader.LIZ;
                String effectList = this.LJ.getEffectList();
                aICreationEffectDownloader.getClass();
                AICreationEffectDownloader.LIZ(effectList, null);
            }
        }
        if (AICreationMultipleStyles.LIZ()) {
            C0G48.LIZ(null);
            C0G48.LIZIZ(null);
        }
        this.LIZIZ.LJFF.invoke(new ALambdaS840S0100000_9(this, 527));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCRecordServiceJumper(C0GL0 commonData, C0GMG bizData) {
        boolean zAreEqual;
        String str;
        super(commonData);
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        Intrinsics.checkNotNullParameter(bizData, "bizData");
        this.LIZIZ = bizData;
        this.LIZJ = commonData.LIZ;
        ShortVideoContext shortVideoContext = commonData.LIZIZ;
        if (shortVideoContext != null) {
            this.LIZLLL = shortVideoContext;
            AICreationModel aICreationModel = commonData.LIZJ;
            this.LJ = aICreationModel;
            AIGCUGCLORAData ugcLoraData = aICreationModel.getUgcLoraData();
            if (ugcLoraData != null) {
                zAreEqual = Intrinsics.areEqual(ugcLoraData.getNeedGenerateSticker(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            this.LJFF = zAreEqual;
            Map<String, String> extra = aICreationModel.getExtra();
            if (extra != null) {
                str = extra.get("extra_inspire_category_name");
            } else {
                str = null;
            }
            this.LJI = str;
            this.LJII = aICreationModel.getEffect();
            return;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }
}
