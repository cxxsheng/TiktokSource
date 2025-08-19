package kotlin.jvm.internal;

import X.C426470Gh8;
import X.C429090GlM;
import X.C429110GlO;
import X.InterfaceC426510GhC;
import Y.AComparatorS63S0000000_9;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.tools.draft.repository.HandlerCenter;
import com.ss.android.ugc.aweme.tools.draft.repository.task.RestoreDraftTask;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt___ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes2.dex */
public class ALambdaS2S0220000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0220000_9 aLambdaS2S0220000_9, Object obj) {
        Object longOrNull;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((AwemeDraft) aLambdaS2S0220000_9.l0).LJJIJIIJI());
        creativeMobEvent.appendParam("draft_type", ((AwemeDraft) aLambdaS2S0220000_9.l0).LJJIJIL());
        String createAppVersion = ((AwemeDraft) aLambdaS2S0220000_9.l0).LJJIFFI().getCreateAppVersion();
        if (createAppVersion != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(createAppVersion);
        } else {
            longOrNull = null;
        }
        creativeMobEvent.appendParam("create_app_version", longOrNull);
        creativeMobEvent.appendParam("is_from_composer", ((AwemeDraft) aLambdaS2S0220000_9.l0).LJJIFFI().isVideoComposerCreation() ? 1 : 0);
        creativeMobEvent.appendParam("is_all_damaged", aLambdaS2S0220000_9.z3 ? 1 : 0);
        creativeMobEvent.appendParam("has_dcim_src", aLambdaS2S0220000_9.z2 ? 1 : 0);
        creativeMobEvent.appendParam("lost_paths", CollectionsKt___CollectionsKt.joinToString$default((ArrayList) aLambdaS2S0220000_9.l1, ", ", null, null, 0, null, null, 62, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0220000_9 aLambdaS2S0220000_9, Object obj) {
        C429090GlM it = (C429090GlM) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RestoreDraftTask restoreDraftTask = (RestoreDraftTask) aLambdaS2S0220000_9.l1;
        C429110GlO c429110GlO = (C429110GlO) aLambdaS2S0220000_9.l0;
        boolean z = aLambdaS2S0220000_9.z3;
        restoreDraftTask.getClass();
        C429090GlM c429090GlM = C429090GlM.LJI;
        if (c429110GlO.LIZJ.getEditDraftFrom() == 6) {
            List<C426470Gh8<InterfaceC426510GhC>> listLJ = HandlerCenter.LJ(c429110GlO.LIZIZ.LIZ);
            Intrinsics.checkNotNullParameter(listLJ, "<set-?>");
            c429110GlO.LIZLLL = listLJ;
        } else if (c429110GlO.LIZIZ.LIZ.LLJILLL()) {
            List<C426470Gh8<InterfaceC426510GhC>> listLIZ = HandlerCenter.LIZ(c429110GlO.LIZIZ.LIZ);
            Intrinsics.checkNotNullParameter(listLIZ, "<set-?>");
            c429110GlO.LIZLLL = listLIZ;
        } else {
            List<C426470Gh8<InterfaceC426510GhC>> listLIZIZ = HandlerCenter.LIZIZ(c429110GlO.LIZIZ.LIZ, z);
            Intrinsics.checkNotNullParameter(listLIZIZ, "<set-?>");
            c429110GlO.LIZLLL = listLIZIZ;
        }
        for (C426470Gh8<InterfaceC426510GhC> c426470Gh8 : c429110GlO.LIZLLL) {
            C429090GlM c429090GlMLJI = restoreDraftTask.LJI(c429110GlO, c426470Gh8, 0, new ALambdaS534S0200000_9((C426470Gh8) c426470Gh8, (C426470Gh8<InterfaceC426510GhC>) c429110GlO, (C429110GlO) 50));
            if (c429090GlMLJI.LIZ == 1) {
                c429110GlO.LJ.add(c426470Gh8);
                if (!c429090GlMLJI.LIZLLL && !c429110GlO.LJIIJ) {
                    c429110GlO.LJIIJ = true;
                }
            }
            RestoreDraftTask.LIZIZ(c429110GlO, c429090GlMLJI);
            c429090GlM = (C429090GlM) ComparisonsKt___ComparisonsKt.maxOf(c429090GlMLJI, c429090GlM, new AComparatorS63S0000000_9(17));
        }
        return c429090GlM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S0220000_9(AwemeDraft awemeDraft, AwemeDraft awemeDraft2, boolean z, boolean z2, ArrayList<String> arrayList) {
        super(1);
        this.$t = arrayList;
        this.l0 = awemeDraft;
        this.z3 = awemeDraft2;
        this.z2 = z;
        this.l1 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0220000_9(RestoreDraftTask restoreDraftTask, C429110GlO c429110GlO, boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.l1 = restoreDraftTask;
        this.l0 = c429110GlO;
        this.z3 = z;
        this.z2 = z2;
    }
}
