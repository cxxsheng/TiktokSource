package kotlin.jvm.internal;

import X.C0GP8;
import X.C2345451Gkm;
import X.C417350GHy;
import X.C417920GKd;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitRootComponent;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.gamora.recorder.inspire.InspireUIComponent;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes2.dex */
public class ALambdaS361S0300000_9 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS361S0300000_9(C2345451Gkm c2345451Gkm, C2345451Gkm c2345451Gkm2, Function2<? super Integer, ? super C2345451Gkm, Unit> function2, Function0<Unit> function0) {
        super(3);
        this.$t = function0;
        this.l2 = c2345451Gkm;
        this.l1 = c2345451Gkm2;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS361S0300000_9(C0GP8 c0gp8, C0GP8 c0gp82, AIProfilePortraitRootComponent aIProfilePortraitRootComponent, List<String> list) {
        super(3);
        this.$t = list;
        this.l0 = c0gp8;
        this.l2 = c0gp82;
        this.l1 = aIProfilePortraitRootComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS361S0300000_9(AwemeDraft awemeDraft, Context context, AICreationTaskInfo aICreationTaskInfo, int i) {
        super(3);
        this.$t = i;
        this.l1 = awemeDraft;
        this.l0 = context;
        this.l2 = aICreationTaskInfo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS361S0300000_9 aLambdaS361S0300000_9, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        C2345451Gkm c2345451Gkm = (C2345451Gkm) obj3;
        if (zBooleanValue) {
            ((C2345451Gkm) aLambdaS361S0300000_9.l2).LJJIFFI(c2345451Gkm);
            Function2 function2 = (Function2) aLambdaS361S0300000_9.l1;
            Integer numValueOf = Integer.valueOf(iIntValue);
            C2345451Gkm c2345451Gkm2 = (C2345451Gkm) aLambdaS361S0300000_9.l2;
            Intrinsics.checkNotNull(c2345451Gkm2);
            function2.invoke(numValueOf, c2345451Gkm2);
        } else {
            ((Function0) aLambdaS361S0300000_9.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS361S0300000_9(C0GP8 c0gp8, C0GP8 c0gp82, InspireUIComponent inspireUIComponent, List<String> list) {
        super(3);
        this.$t = list;
        this.l0 = c0gp8;
        this.l2 = c0gp82;
        this.l1 = inspireUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS361S0300000_9 aLambdaS361S0300000_9, Object obj, Object obj2, Object obj3) {
        int size;
        Set setKeySet;
        List list;
        Map linkedHashMap = (Map) obj;
        List list2 = (List) obj2;
        List listEmptyList = (List) obj3;
        if (list2 != null) {
            size = list2.size();
        } else {
            size = 0;
        }
        if (linkedHashMap != null && (setKeySet = linkedHashMap.keySet()) != null && (list = CollectionsKt___CollectionsKt.toList(setKeySet)) != null) {
            ((List) aLambdaS361S0300000_9.l1).addAll(list);
        }
        C0GP8 c0gp8 = (C0GP8) aLambdaS361S0300000_9.l0;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        c0gp8.LIZLLL(listEmptyList, linkedHashMap);
        ((AIProfilePortraitRootComponent) aLambdaS361S0300000_9.l2).k.postValue((List) aLambdaS361S0300000_9.l1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryAiUnreadRecordListTask success, unreadCompleteCount: ");
        sb.append(((List) aLambdaS361S0300000_9.l1).size());
        sb.append(", processingCount: ");
        sb.append(size);
        C417920GKd.LJI("AIProfilePortraitRootComponent", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS361S0300000_9 aLambdaS361S0300000_9, Object obj, Object obj2, Object obj3) {
        int size;
        Set setKeySet;
        List list;
        Map linkedHashMap = (Map) obj;
        List list2 = (List) obj2;
        List listEmptyList = (List) obj3;
        if (list2 != null) {
            size = list2.size();
        } else {
            size = 0;
        }
        if (linkedHashMap != null && (setKeySet = linkedHashMap.keySet()) != null && (list = CollectionsKt___CollectionsKt.toList(setKeySet)) != null) {
            ((List) aLambdaS361S0300000_9.l1).addAll(list);
        }
        C0GP8 c0gp8 = (C0GP8) aLambdaS361S0300000_9.l0;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        c0gp8.LIZLLL(listEmptyList, linkedHashMap);
        ((InspireUIComponent) aLambdaS361S0300000_9.l2).u0(size, null, (List) aLambdaS361S0300000_9.l1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryAiUnreadRecordListTask success, unreadCompleteCount: ");
        sb.append(((List) aLambdaS361S0300000_9.l1).size());
        sb.append(", processingCount: ");
        sb.append(size);
        C417920GKd.LJI("Record_Inspire", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS361S0300000_9 aLambdaS361S0300000_9, Object obj, Object obj2, Object obj3) {
        InfiniProjectData infiniProjectData;
        List<InfiniPackData> packData;
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        AICreationQueueInfo aiCreationQueueInfo;
        InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = ((AwemeDraft) aLambdaS361S0300000_9.l1).LJJLIIIIJ();
        List<AigcMedia> asyncGeneratedResult = null;
        if ((infiniProjectDraftDataLJJLIIIIJ instanceof InfiniProjectData) && (infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ) != null && (packData = infiniProjectData.getPackData()) != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null && (aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo()) != null) {
            asyncGeneratedResult = aiCreationQueueInfo.getAsyncGeneratedResult();
        }
        if (asyncGeneratedResult != null && !asyncGeneratedResult.isEmpty()) {
            IAICreationQueueService.DefaultImpls.openDraft$default(AICreationQueueServiceImpl.LIZ, (Context) aLambdaS361S0300000_9.l0, null, ((AICreationTaskInfo) aLambdaS361S0300000_9.l2).getDraftId(), null, "generate_push", 10, null);
        } else {
            int i = C417350GHy.LIZ[((AICreationTaskInfo) aLambdaS361S0300000_9.l2).getMediaType().ordinal()];
            if (i == 1 || i == 2 || i == 3) {
                IAICreationQueueService.DefaultImpls.openDraft$default(AICreationQueueServiceImpl.LIZ, (Context) aLambdaS361S0300000_9.l0, null, ((AICreationTaskInfo) aLambdaS361S0300000_9.l2).getDraftId(), null, "generate_push", 10, null);
            }
        }
        return Unit.INSTANCE;
    }
}
