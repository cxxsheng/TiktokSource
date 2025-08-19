package kotlin.jvm.internal;

import X.C0GJP;
import X.C418540GMn;
import com.ss.android.ttve.nativePort.TEImageFactory;
import com.ss.android.ugc.aweme.aicreation.AIType;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc.model.AICreationInfiniAvatar;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.services.composer.editor.AICreationComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUnifyToEditPageJumper;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationRetryContext;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS0S3600000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public Object l8;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S3600000_9 aLambdaS0S3600000_9, Object obj) {
        PackComposer pack = (PackComposer) obj;
        Intrinsics.checkNotNullParameter(pack, "$this$pack");
        pack.clip(new ALambdaS91S1200000_9(aLambdaS0S3600000_9.s1, (TEImageFactory.ImageInfo) aLambdaS0S3600000_9.l6, (CreationData) aLambdaS0S3600000_9.l3, 17));
        pack.setType(InfiniPackMode.SINGLE_IMAGE);
        pack.aiCreationComposer(new ALambdaS6S2400000_9((EditPageSlideEffectMobModel) aLambdaS0S3600000_9.l5, (EditPageSlideEffectMobModel) aLambdaS0S3600000_9.l4, (Effect) aLambdaS0S3600000_9.s2, aLambdaS0S3600000_9.s0, (String) aLambdaS0S3600000_9.l7, (List<String>) aLambdaS0S3600000_9.l8, (AIGCUGCLORAData) 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S3600000_9 aLambdaS0S3600000_9, Object obj) {
        String strLIZLLL;
        String value;
        String aigcCreateWay;
        String str;
        String json;
        AICreationRetryContext aICreationRetryContext;
        AICreationComposer aiCreationComposer = (AICreationComposer) obj;
        Intrinsics.checkNotNullParameter(aiCreationComposer, "$this$aiCreationComposer");
        if (!AIGCRetryConfig.LIZ() || (aICreationRetryContext = ((AIGCLoraUnifyToEditPageJumper) aLambdaS0S3600000_9.l8).LJ) == null || (strLIZLLL = aICreationRetryContext.getPublishModelId()) == null) {
            strLIZLLL = C0GJP.LIZLLL();
        }
        String str2 = aLambdaS0S3600000_9.s1;
        if (str2 == null) {
            str2 = "";
        }
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        Effect effect = (Effect) aLambdaS0S3600000_9.l5;
        if (effect == null || (value = C418540GMn.LJIIJ(effect)) == null) {
            value = AIType.AIUGCLora.getValue();
        }
        String str3 = aLambdaS0S3600000_9.s2;
        if (str3 == null) {
            str3 = aLambdaS0S3600000_9.s0;
        }
        List<AigcRefImageResource> list = ((AIGCLoraUnifyToEditPageJumper) aLambdaS0S3600000_9.l8).LJIILIIL;
        AIGCUGCLORAData aIGCUGCLORAData = (AIGCUGCLORAData) aLambdaS0S3600000_9.l4;
        AIGCUGCLORAData aIGCUGCLORADataCopy = aIGCUGCLORAData.copy(aIGCUGCLORAData.isLoraUGC, aIGCUGCLORAData.needGenerateSticker, aIGCUGCLORAData.ugcPrompts, aIGCUGCLORAData.queueBackground, aIGCUGCLORAData.draftCover, aIGCUGCLORAData.hasTriggeredAutoMusic, aIGCUGCLORAData.isCreateRole, aIGCUGCLORAData.inputWordCount, aIGCUGCLORAData.keywordCount, aIGCUGCLORAData.aigcGeneratedMode, aIGCUGCLORAData.aiTabName, aIGCUGCLORAData.originalPropId, aIGCUGCLORAData.lokiParamStr, aLambdaS0S3600000_9.s0, aIGCUGCLORAData.modelUserType, aIGCUGCLORAData.postProcessEffect, aIGCUGCLORAData.hasAppliedPostProcessEffect, aIGCUGCLORAData.fromCustomKeywords, aIGCUGCLORAData.originalUgcPrompts, aIGCUGCLORAData.hasRole, aIGCUGCLORAData.postResultPath, aIGCUGCLORAData.postWatermarkResultPath, list, aIGCUGCLORAData.originalParams, aIGCUGCLORAData.postFirstFramePath, aIGCUGCLORAData.postProcessEffectUuid, aIGCUGCLORAData.postProcessEffectRenderCacheString, aIGCUGCLORAData.isPostProcessEffectExtraValid);
        AIGCLoraUnifyToEditPageJumper aIGCLoraUnifyToEditPageJumper = (AIGCLoraUnifyToEditPageJumper) aLambdaS0S3600000_9.l8;
        String str4 = aIGCLoraUnifyToEditPageJumper.LJIIIZ;
        AICreationRetryContext aICreationRetryContext2 = aIGCLoraUnifyToEditPageJumper.LJ;
        if (aICreationRetryContext2 == null || (aigcCreateWay = aICreationRetryContext2.getAigcCreateWay()) == null) {
            aigcCreateWay = ((AIGCLoraUnifyToEditPageJumper) aLambdaS0S3600000_9.l8).LJIIJJI;
        }
        AIGCMobData aIGCMobData = (AIGCMobData) aLambdaS0S3600000_9.l3;
        if (aIGCMobData == null) {
            aIGCMobData = new AIGCMobData(null, null, null, "inspiration", null);
        }
        AIGCLoraUnifyToEditPageJumper aIGCLoraUnifyToEditPageJumper2 = (AIGCLoraUnifyToEditPageJumper) aLambdaS0S3600000_9.l8;
        ShortVideoContext shortVideoContext = aIGCLoraUnifyToEditPageJumper2.LJFF;
        if (shortVideoContext != null) {
            str = shortVideoContext.m5;
        } else {
            str = null;
        }
        AICreationRetryContext aICreationRetryContext3 = aIGCLoraUnifyToEditPageJumper2.LJ;
        String str5 = aIGCLoraUnifyToEditPageJumper2.LJIIJJI;
        String str6 = aIGCLoraUnifyToEditPageJumper2.LJIILL;
        String str7 = aLambdaS0S3600000_9.s2;
        if (str7 == null) {
            str7 = aLambdaS0S3600000_9.s0;
        }
        AIGCUgcFusionToolsData fusionToolsData = aIGCLoraUnifyToEditPageJumper2.LIZ.LIZJ.getFusionToolsData();
        Effect effect2 = (Effect) aLambdaS0S3600000_9.l5;
        List list2 = (List) aLambdaS0S3600000_9.l7;
        List list3 = (List) aLambdaS0S3600000_9.l6;
        if (effect2 != null) {
            json = GsonUtil.toJson(effect2);
        } else {
            json = null;
        }
        aiCreationComposer.setAiCreationModel(new AICreationModel(true, effect2, str2, listEmptyList, json, aigcCreateWay, str, null, str4, null, aIGCMobData, value, null, str3, null, null, null, aIGCUGCLORADataCopy, str5, null, null, null, null, null, null, null, null, null, null, list2, null, null, strLIZLLL, null, list3, str6, null, aICreationRetryContext3, null, str7, fusionToolsData));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S3600000_9(AIGCLoraUnifyToEditPageJumper aIGCLoraUnifyToEditPageJumper, AIGCLoraUnifyToEditPageJumper aIGCLoraUnifyToEditPageJumper2, String str, Effect effect, String str2, String str3, AIGCUGCLORAData aIGCUGCLORAData, AIGCMobData aIGCMobData, List<String> list, List<AICreationInfiniAvatar> list2) {
        super(1);
        this.$t = list2;
        this.l8 = aIGCLoraUnifyToEditPageJumper;
        this.s1 = aIGCLoraUnifyToEditPageJumper2;
        this.l5 = str;
        this.s2 = effect;
        this.s0 = str2;
        this.l4 = str3;
        this.l3 = aIGCUGCLORAData;
        this.l7 = aIGCMobData;
        this.l6 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S3600000_9(String str, String str2, TEImageFactory.ImageInfo imageInfo, CreationData creationData, EditPageSlideEffectMobModel editPageSlideEffectMobModel, Effect effect, String str3, String str4, List<String> list, AIGCUGCLORAData aIGCUGCLORAData) {
        super(1);
        this.$t = aIGCUGCLORAData;
        this.s1 = str;
        this.l6 = str2;
        this.l3 = imageInfo;
        this.l5 = creationData;
        this.l4 = editPageSlideEffectMobModel;
        this.s2 = effect;
        this.s0 = str3;
        this.l7 = str4;
        this.l8 = list;
    }
}
