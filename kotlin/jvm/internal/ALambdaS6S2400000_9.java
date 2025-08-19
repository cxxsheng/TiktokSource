package kotlin.jvm.internal;

import X.C0GJP;
import X.C418540GMn;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.editor.AICreationComposer;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCNewPipelineData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS6S2400000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S2400000_9 aLambdaS6S2400000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setBizData(CreationDslKt.bizData(new ALambdaS6S2300000_9(aLambdaS6S2400000_9.s0, (String) aLambdaS6S2400000_9.l4, (MusicDetailFragmentData) aLambdaS6S2400000_9.l5, (Map<String, String>) aLambdaS6S2400000_9.l2, (HashMap<String, Object>) aLambdaS6S2400000_9.s1, (String) 0)));
        creation.setDataConfig(CreationDslKt.dataConfig(new ALambdaS893S0100000_9((List) aLambdaS6S2400000_9.l3, 244)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S2400000_9 aLambdaS6S2400000_9, Object obj) {
        String fromPropId;
        String aigcCreateWay;
        String aigcGeneratedMode;
        String aiCreatePage;
        AICreationQueueInfo aiCreationQueueInfo;
        AIGCNewPipelineData newPipelineData;
        List<String> modelIdList;
        String aigcGeneratedMode2;
        AICreationEditModel aiCreationEditModel;
        AICreationEditModel aiCreationEditModel2;
        AICreationEditModel aiCreationEditModel3;
        AICreationEditModel aiCreationEditModel4;
        AICreationEditModel aiCreationEditModel5;
        AICreationEditModel aiCreationEditModel6;
        AICreationEditModel aiCreationEditModel7;
        AICreationComposer aiCreationComposer = (AICreationComposer) obj;
        Intrinsics.checkNotNullParameter(aiCreationComposer, "$this$aiCreationComposer");
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        EditPageSlideEffectMobModel editPageSlideEffectMobModel = (EditPageSlideEffectMobModel) aLambdaS6S2400000_9.l3;
        AIGCUgcFusionToolsData fusionToolsData = null;
        if (editPageSlideEffectMobModel != null) {
            fromPropId = editPageSlideEffectMobModel.getFromPropId();
        } else {
            fromPropId = null;
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2 = (EditPageSlideEffectMobModel) aLambdaS6S2400000_9.l3;
        if (editPageSlideEffectMobModel2 != null) {
            aigcCreateWay = editPageSlideEffectMobModel2.getAigcCreateWay();
        } else {
            aigcCreateWay = null;
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModel3 = (EditPageSlideEffectMobModel) aLambdaS6S2400000_9.l3;
        if (editPageSlideEffectMobModel3 != null && (aiCreationEditModel7 = editPageSlideEffectMobModel3.getAiCreationEditModel()) != null) {
            aigcGeneratedMode = aiCreationEditModel7.getAigcGeneratedMode();
        } else {
            aigcGeneratedMode = null;
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModel4 = (EditPageSlideEffectMobModel) aLambdaS6S2400000_9.l3;
        if (editPageSlideEffectMobModel4 != null && (aiCreationEditModel6 = editPageSlideEffectMobModel4.getAiCreationEditModel()) != null) {
            aiCreatePage = aiCreationEditModel6.getAiCreatePage();
        } else {
            aiCreatePage = null;
        }
        HashMap map = null;
        AIGCMobData aIGCMobData = new AIGCMobData(null, null, aigcGeneratedMode, aiCreatePage, null);
        String strLJIIJ = C418540GMn.LJIIJ((Effect) aLambdaS6S2400000_9.l2);
        EditPageSlideEffectMobModel editPageSlideEffectMobModel5 = (EditPageSlideEffectMobModel) aLambdaS6S2400000_9.l3;
        if (editPageSlideEffectMobModel5 != null && (aiCreationEditModel5 = editPageSlideEffectMobModel5.getAiCreationEditModel()) != null) {
            aiCreationQueueInfo = aiCreationEditModel5.getAiCreationQueueInfo();
        } else {
            aiCreationQueueInfo = null;
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModel6 = (EditPageSlideEffectMobModel) aLambdaS6S2400000_9.l3;
        if (editPageSlideEffectMobModel6 != null && (aiCreationEditModel4 = editPageSlideEffectMobModel6.getAiCreationEditModel()) != null) {
            newPipelineData = aiCreationEditModel4.getNewPipelineData();
        } else {
            newPipelineData = null;
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModel7 = (EditPageSlideEffectMobModel) aLambdaS6S2400000_9.l3;
        if (editPageSlideEffectMobModel7 != null && (aiCreationEditModel3 = editPageSlideEffectMobModel7.getAiCreationEditModel()) != null) {
            modelIdList = aiCreationEditModel3.getModelIdList();
        } else {
            modelIdList = null;
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModel8 = (EditPageSlideEffectMobModel) aLambdaS6S2400000_9.l3;
        if (editPageSlideEffectMobModel8 != null && (aiCreationEditModel2 = editPageSlideEffectMobModel8.getAiCreationEditModel()) != null) {
            aigcGeneratedMode2 = aiCreationEditModel2.getAigcGeneratedMode();
        } else {
            aigcGeneratedMode2 = null;
        }
        String strLIZLLL = aLambdaS6S2400000_9.s1;
        if (strLIZLLL == null) {
            strLIZLLL = C0GJP.LIZLLL();
        }
        if (StringExtKt.isNotNullOrEmpty(aLambdaS6S2400000_9.s0)) {
            map = new HashMap();
            String str = aLambdaS6S2400000_9.s0;
            Intrinsics.checkNotNull(str);
            map.put("effect_extra", str);
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModel9 = (EditPageSlideEffectMobModel) aLambdaS6S2400000_9.l3;
        if (editPageSlideEffectMobModel9 != null && (aiCreationEditModel = editPageSlideEffectMobModel9.getAiCreationEditModel()) != null) {
            fusionToolsData = aiCreationEditModel.getFusionToolsData();
        }
        aiCreationComposer.setAiCreationModel(new AICreationModel(false, null, "", listEmptyList, null, aigcCreateWay, fromPropId, null, null, null, aIGCMobData, strLJIIJ, (List) aLambdaS6S2400000_9.l4, null, map, null, null, (AIGCUGCLORAData) aLambdaS6S2400000_9.l5, null, null, null, null, null, aiCreationQueueInfo, newPipelineData, null, null, null, null, modelIdList, (Effect) aLambdaS6S2400000_9.l2, aigcGeneratedMode2, strLIZLLL, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, fusionToolsData));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S2400000_9(EditPageSlideEffectMobModel editPageSlideEffectMobModel, EditPageSlideEffectMobModel editPageSlideEffectMobModel2, Effect effect, String str, String str2, List<String> list, AIGCUGCLORAData aIGCUGCLORAData) {
        super(1);
        this.$t = aIGCUGCLORAData;
        this.l3 = editPageSlideEffectMobModel;
        this.l2 = editPageSlideEffectMobModel2;
        this.s1 = effect;
        this.s0 = str;
        this.l4 = str2;
        this.l5 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S2400000_9(String str, String str2, MusicDetailFragmentData musicDetailFragmentData, Map<String, String> map, HashMap<String, Object> map2, String str3, List<String> list) {
        super(1);
        this.$t = list;
        this.s0 = str;
        this.l4 = str2;
        this.l5 = musicDetailFragmentData;
        this.l2 = map;
        this.s1 = map2;
        this.l3 = str3;
    }
}
