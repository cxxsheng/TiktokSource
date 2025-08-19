package kotlin.jvm.internal;

import X.C0KNM;
import X.C0SDQ;
import X.C505110Jkg;
import X.C709450RlU;
import X.InterfaceC679930Qey;
import Y.AContinuationS663S0100000_12;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import bolts.Task;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.content.settings.PoiContentSetting;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.poi.content.component.PoiEditBottomBarLogicComponent;
import com.ss.android.ugc.aweme.poi.content.manager.PoiCommentDraftManager;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.poi.content.ILocalLifeService;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS12S1110000_9;

/* loaded from: classes5.dex */
public class ALambdaS0S0600200_12 extends Lambda implements Function1 {
    public final int $t;
    public long j6;
    public long j7;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0600200_12 aLambdaS0S0600200_12, Object obj) {
        String str;
        List syntheticResultList = (List) obj;
        Intrinsics.checkNotNullParameter(syntheticResultList, "syntheticResultList");
        Iterator it = ((ArrayList) aLambdaS0S0600200_12.l3).iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C0KNM c0knm = (C0KNM) next;
            C0SDQ c0sdq = (C0SDQ) CollectionsKt___CollectionsKt.getOrNull(syntheticResultList, i);
            if (c0sdq != null) {
                str = c0sdq.LIZ;
            } else {
                str = null;
            }
            c0knm.LIZ = str;
            i = i2;
        }
        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS0S0600200_12((ArrayList) aLambdaS0S0600200_12.l3, (Intent) aLambdaS0S0600200_12.l2, (VideoPublishEditModel) aLambdaS0S0600200_12.l1, aLambdaS0S0600200_12.j6, (Context) aLambdaS0S0600200_12.l0, (PoiEditBottomBarLogicComponent) aLambdaS0S0600200_12.l5, (Activity) aLambdaS0S0600200_12.l4, aLambdaS0S0600200_12.j7, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0600200_12 aLambdaS0S0600200_12, Object obj) {
        String creationId;
        Task taskContinueWith;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        PoiContentSetting.LIZ.getClass();
        if (!PoiContentSetting.LIZLLL()) {
            ILocalLifeService iLocalLifeServiceLocalLifeService = execute.localLifeService();
            ArrayList arrayList = (ArrayList) aLambdaS0S0600200_12.l3;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = ((C0KNM) it.next()).LIZ;
                if (str == null) {
                    str = "";
                }
                arrayList2.add(str);
            }
            Task taskWhenAllResult = Task.whenAllResult(ILocalLifeService.DefaultImpls.getCompressAndGetBase64Tasks$default(iLocalLifeServiceLocalLifeService, new ArrayList(arrayList2), 0, 0, 6, null));
            if (taskWhenAllResult != null && (taskContinueWith = taskWhenAllResult.continueWith(new AContinuationS663S0100000_12((ArrayList) aLambdaS0S0600200_12.l3, 22))) != null) {
                taskContinueWith.waitForCompletion();
            }
        }
        ((Intent) aLambdaS0S0600200_12.l2).putExtra("key.poicomment.image.edited.result", (ArrayList) aLambdaS0S0600200_12.l3);
        Intent intent = (Intent) aLambdaS0S0600200_12.l2;
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aLambdaS0S0600200_12.l1;
        Intrinsics.checkNotNull(videoPublishEditModel, "null cannot be cast to non-null type java.io.Serializable");
        intent.putExtra("key.poicomment.video.result", (Serializable) videoPublishEditModel);
        Intent intent2 = (Intent) aLambdaS0S0600200_12.l2;
        EditContextModel editContextModel = ((VideoPublishEditModel) aLambdaS0S0600200_12.l1).getEditContextModel();
        if (editContextModel != null) {
            creationId = editContextModel.getCreationId();
        } else {
            creationId = null;
        }
        intent2.putExtra("creation_id", creationId);
        ((Intent) aLambdaS0S0600200_12.l2).putExtra("key.poi.comment.save.edit.start.time", aLambdaS0S0600200_12.j6);
        ((Intent) aLambdaS0S0600200_12.l2).putExtra("enter_from", ((VideoPublishEditModel) aLambdaS0S0600200_12.l1).getEditReportModel().getEnterFrom());
        final String strLIZ = C505110Jkg.LIZ((Intent) aLambdaS0S0600200_12.l2);
        final Intent intent3 = new Intent();
        intent3.putExtra("key.poicomment.uuid", strLIZ);
        Context context = (Context) aLambdaS0S0600200_12.l0;
        VideoPublishEditModel videoPublishEditModel2 = (VideoPublishEditModel) aLambdaS0S0600200_12.l1;
        PoiEditBottomBarLogicComponent poiEditBottomBarLogicComponent = (PoiEditBottomBarLogicComponent) aLambdaS0S0600200_12.l5;
        List<String> list = ((C709450RlU) poiEditBottomBarLogicComponent.c.getValue(poiEditBottomBarLogicComponent, PoiEditBottomBarLogicComponent.e[0])).LIZLLL;
        final PoiEditBottomBarLogicComponent poiEditBottomBarLogicComponent2 = (PoiEditBottomBarLogicComponent) aLambdaS0S0600200_12.l5;
        final VideoPublishEditModel videoPublishEditModel3 = (VideoPublishEditModel) aLambdaS0S0600200_12.l1;
        final Activity activity = (Activity) aLambdaS0S0600200_12.l4;
        final long j = aLambdaS0S0600200_12.j7;
        PoiCommentDraftManager.LJFF(context, videoPublishEditModel2, list, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.poi.content.component.PoiEditBottomBarLogicComponent$saveEditing$1$3$2$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                String creationId2;
                boolean zBooleanValue = bool.booleanValue();
                InterfaceC679930Qey interfaceC679930Qey = poiEditBottomBarLogicComponent2.d;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                EditContextModel editContextModel2 = videoPublishEditModel3.getEditContextModel();
                if (editContextModel2 != null && (creationId2 = editContextModel2.getCreationId()) != null) {
                    Keva.getRepo("poi_repo").storeString(creationId2, strLIZ);
                }
                activity.setResult(-1, intent3);
                activity.finish();
                VideoPublishEditModel videoPublishEditModel4 = videoPublishEditModel3;
                CreativeMonitorExperiment.LJII("life_comment_image_edit_save_time", new PoiEditBottomBarLogicComponent$saveEditing$1$mobResult$1(System.currentTimeMillis() - j, videoPublishEditModel4, zBooleanValue, null));
                CreativeMonitorExperiment.LJII("poi_comment_draft_pic_action", new ALambdaS12S1110000_9(zBooleanValue, videoPublishEditModel4, (String) null, 1));
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0000: IPUT (r13 I:int), (r2 I:kotlin.jvm.internal.ALambdaS0S0600200_12) (LINE:151191552) kotlin.jvm.internal.ALambdaS0S0600200_12.$t int, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x000b: IPUT (r8 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS0S0600200_12) (LINE:151191563) kotlin.jvm.internal.ALambdaS0S0600200_12.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS0S0600200_12(ArrayList arrayList, ArrayList<C0KNM> arrayList2, Intent intent, VideoPublishEditModel videoPublishEditModel, long j, Context context, PoiEditBottomBarLogicComponent poiEditBottomBarLogicComponent, Activity activity, long j2) {
        int i;
        Object obj;
        super(1);
        this.$t = i;
        this.l3 = arrayList;
        this.l2 = arrayList2;
        this.l1 = intent;
        this.j6 = videoPublishEditModel;
        this.l0 = obj;
        this.l5 = context;
        this.l4 = poiEditBottomBarLogicComponent;
        this.j7 = activity;
    }
}
