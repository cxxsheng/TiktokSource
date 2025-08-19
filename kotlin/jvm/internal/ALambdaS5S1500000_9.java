package kotlin.jvm.internal;

import X.C418540GMn;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.inspire.detail.RecordInspireBottomPresenterLogic;
import com.ss.android.ugc.aweme.inspire.detail.model.TmpMaterialDetail;
import com.ss.android.ugc.aweme.rv.ICategory;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes2.dex */
public class ALambdaS5S1500000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S1500000_9 aLambdaS5S1500000_9, Object obj) {
        Effect downloadEffect = (Effect) obj;
        Intrinsics.checkNotNullParameter(downloadEffect, "downloadEffect");
        RecordInspireBottomPresenterLogic.LIZIZ((NewFaceStickerBean) aLambdaS5S1500000_9.l3, (ICategory) aLambdaS5S1500000_9.l1, (TmpMaterialDetail) aLambdaS5S1500000_9.l2, (FragmentActivity) aLambdaS5S1500000_9.l4, (RecordInspireBottomPresenterLogic) aLambdaS5S1500000_9.l5, aLambdaS5S1500000_9.s0, downloadEffect);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S1500000_9 aLambdaS5S1500000_9, Object obj) {
        String effectId;
        Integer numValueOf;
        String strLJJL;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((AwemeDraft) aLambdaS5S1500000_9.l1).LIZIZ());
        creativeMobEvent.appendParam("video_path", (String) ((Ref.ObjectRef) aLambdaS5S1500000_9.l5).element);
        creativeMobEvent.appendParam("cover_path", aLambdaS5S1500000_9.s0);
        Effect effect = ((EditPageSlideEffectMobModel) aLambdaS5S1500000_9.l3).getEffect();
        String nleString = null;
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        creativeMobEvent.appendParam("effect_id", effectId);
        Effect effect2 = ((EditPageSlideEffectMobModel) aLambdaS5S1500000_9.l3).getEffect();
        if (effect2 == null || (strLJJL = C418540GMn.LJIIJ(effect2)) == null) {
            AICreationTaskInfo aICreationTaskInfo = (AICreationTaskInfo) aLambdaS5S1500000_9.l4;
            if (aICreationTaskInfo != null) {
                numValueOf = Integer.valueOf(aICreationTaskInfo.getAigcType());
            } else {
                numValueOf = null;
            }
            strLJJL = C418540GMn.LJJL(numValueOf);
            if (strLJJL == null) {
                strLJJL = "lora_ai_ugc";
            }
        }
        creativeMobEvent.appendParam("aigc_type", strLJJL);
        creativeMobEvent.appendParam("shoot_way", ((AwemeDraft) aLambdaS5S1500000_9.l1).LJLZ());
        creativeMobEvent.appendParam("enter_from", "draft_box");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) ((InfiniProjectData) aLambdaS5S1500000_9.l2).getPackData());
        if (infiniPackData != null) {
            nleString = infiniPackData.getNleString();
        }
        creativeMobEvent.appendParam("nle_string", nleString);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS5S1500000_9(AwemeDraft awemeDraft, AwemeDraft awemeDraft2, Ref.ObjectRef<String> objectRef, String str, EditPageSlideEffectMobModel editPageSlideEffectMobModel, AICreationTaskInfo aICreationTaskInfo, InfiniProjectData infiniProjectData) {
        super(1);
        this.$t = infiniProjectData;
        this.l1 = awemeDraft;
        this.l5 = awemeDraft2;
        this.s0 = objectRef;
        this.l3 = str;
        this.l4 = editPageSlideEffectMobModel;
        this.l2 = aICreationTaskInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S1500000_9(NewFaceStickerBean newFaceStickerBean, ICategory iCategory, TmpMaterialDetail tmpMaterialDetail, FragmentActivity fragmentActivity, RecordInspireBottomPresenterLogic recordInspireBottomPresenterLogic, String str, int i) {
        super(1);
        this.$t = i;
        this.l3 = newFaceStickerBean;
        this.l1 = iCategory;
        this.l2 = tmpMaterialDetail;
        this.l4 = fragmentActivity;
        this.l5 = recordInspireBottomPresenterLogic;
        this.s0 = str;
    }
}
