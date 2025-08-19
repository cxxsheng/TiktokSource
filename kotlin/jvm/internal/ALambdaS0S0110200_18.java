package kotlin.jvm.internal;

import X.C0T70;
import X.C718210Rzc;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.publishprefmob.PublishPrefMobComponent;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS0S0110200_18 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public long j3;
    public Object l0;
    public boolean z1;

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

    /* JADX WARN: Removed duplicated region for block: B:18:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS0S0110200_18 r8, java.lang.Object r9) {
        /*
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r9 = (com.ss.android.ugc.aweme.shortvideo.infini.CreationData) r9
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.util.List r0 = X.C0SJ5.LIZ(r9)
            X.C0SJ5.LIZIZ(r9, r0)
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent r0 = (com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent) r0
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi$LeaveEditEvent> r1 = r0.e
            com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi$LeaveEditEvent r0 = com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi.LeaveEditEvent.TO_QUICK_PUBLISH
            r1.setValue(r0)
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent r0 = (com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getEditorData()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniTimeStampData r4 = r0.getTimeStamp()
            long r2 = r8.j2
            long r0 = java.lang.System.currentTimeMillis()
            r4.recordGoNextTime(r2, r0)
            android.content.Intent r5 = new android.content.Intent
            r5.<init>()
            boolean r0 = r8.z1
            r7 = 0
            if (r0 == 0) goto L65
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0TKB r1 = r0.LJIIJJI()
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent r0 = (com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.getCreationData()
            r1.LJIL(r0)
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent r0 = (com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r1 = r0.getEditContextModel()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setResetBizContext(r0)
            java.lang.String r0 = "new_comer_publish_story"
            r5.putExtra(r0, r7)
        L65:
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent r0 = (com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r1 = r0.getCreationData()
            java.lang.String r0 = "null cannot be cast to non-null type android.os.Parcelable"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            java.lang.String r0 = "extra_infini_publish_args"
            r5.putExtra(r0, r1)
            java.lang.Class<com.ss.android.ugc.aweme.services.IExternalService> r0 = com.ss.android.ugc.aweme.services.IExternalService.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            com.ss.android.ugc.aweme.framework.services.dyext.AsyncService r0 = com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt.asyncService(r0)
            java.lang.Object r0 = r0.ensureReady()
            com.ss.android.ugc.aweme.services.IExternalService r0 = (com.ss.android.ugc.aweme.services.IExternalService) r0
            com.ss.android.ugc.aweme.services.video.IAVPublishService r4 = r0.publishService()
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent r0 = (com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent) r0
            X.0TIo r0 = r0.u0()
            androidx.lifecycle.MutableLiveData r0 = r0.F51()
            r1 = 0
            if (r0 == 0) goto Lf0
            java.lang.Object r2 = r0.getValue()
        L9e:
            X.0TIr r0 = X.C748780TIr.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto Lee
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent r0 = (com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent) r0
            X.0TIo r0 = r0.u0()
            androidx.lifecycle.MutableLiveData r0 = r0.F51()
            if (r0 == 0) goto Lb8
            java.lang.Object r1 = r0.getValue()
        Lb8:
            X.0TIt r0 = X.C748800TIt.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Lee
            r6 = 1
        Lc1:
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent r0 = (com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r3 = r0.getCreationData()
            long r1 = r8.j3
            r0 = 3
            long r1 = X.C0TQY.LJ(r0, r7, r3, r1)
            java.lang.String r0 = "EXTRA_SHOW_DIALOG_WHEN_PUBLISH_INFINI"
            r5.putExtra(r0, r6)
            java.lang.String r0 = "EXTRA_STEP_PRE_ACTION_TIME_STAMP"
            r5.putExtra(r0, r1)
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent r0 = (com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent) r0
            android.app.Activity r2 = X.C2274291DtI.LJ(r0)
            androidx.fragment.app.FragmentActivity r2 = (androidx.fragment.app.FragmentActivity) r2
            com.ss.android.ugc.aweme.services.video.IAVPublishService$QuickPublishFrom r1 = com.ss.android.ugc.aweme.services.video.IAVPublishService.QuickPublishFrom.EDIT_PAGE
            java.lang.String r0 = "video_edit_page"
            r4.infiniQuickPublish(r2, r5, r1, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lee:
            r6 = 0
            goto Lc1
        Lf0:
            r2 = r1
            goto L9e
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS0S0110200_18.invoke$1(kotlin.jvm.internal.ALambdaS0S0110200_18, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0110200_18 aLambdaS0S0110200_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((PublishPrefMobComponent) aLambdaS0S0110200_18.l0).t0().getMobData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", ((PublishPrefMobComponent) aLambdaS0S0110200_18.l0).t0().getMobData().getEditReportModel().getEnterFrom());
        creativeMobEvent.appendParam("content_type", ((PublishPrefMobComponent) aLambdaS0S0110200_18.l0).t0().getMobData().getContentType());
        creativeMobEvent.appendParam("publish_content_type", ((PublishPrefMobComponent) aLambdaS0S0110200_18.l0).t0().getMobData().getContentType());
        creativeMobEvent.appendParam("content_source", ((PublishPrefMobComponent) aLambdaS0S0110200_18.l0).t0().getMobData().getContentSource());
        creativeMobEvent.appendParam("creation_id", ((PublishPrefMobComponent) aLambdaS0S0110200_18.l0).t0().getCreationId());
        creativeMobEvent.appendParam("pre_page", ((PublishPrefMobComponent) aLambdaS0S0110200_18.l0).s0().b.k);
        C0T70.LIZ(1, creativeMobEvent, "is_infini", C718210Rzc.LIZIZ(((PublishPrefMobComponent) aLambdaS0S0110200_18.l0).t0()));
        creativeMobEvent.appendParam("stable_duration", aLambdaS0S0110200_18.j3 - aLambdaS0S0110200_18.j2);
        PublishPrefMobComponent publishPrefMobComponent = (PublishPrefMobComponent) aLambdaS0S0110200_18.l0;
        creativeMobEvent.appendParam("anchor_load_pure_duration", publishPrefMobComponent.h - publishPrefMobComponent.g);
        PublishPrefMobComponent publishPrefMobComponent2 = (PublishPrefMobComponent) aLambdaS0S0110200_18.l0;
        creativeMobEvent.appendParam("hashtag_load_pure_duration", publishPrefMobComponent2.j - publishPrefMobComponent2.i);
        PublishPrefMobComponent publishPrefMobComponent3 = (PublishPrefMobComponent) aLambdaS0S0110200_18.l0;
        creativeMobEvent.appendParam("cover_load_pure_duration", publishPrefMobComponent3.l - publishPrefMobComponent3.k);
        PublishPrefMobComponent publishPrefMobComponent4 = (PublishPrefMobComponent) aLambdaS0S0110200_18.l0;
        creativeMobEvent.appendParam("poi_load_pure_duration", publishPrefMobComponent4.n - publishPrefMobComponent4.f12610m);
        creativeMobEvent.appendParam("anchor_load_duration_from_click_next", ((PublishPrefMobComponent) aLambdaS0S0110200_18.l0).h - aLambdaS0S0110200_18.j2);
        creativeMobEvent.appendParam("hashtag_load_duration_from_click_next", ((PublishPrefMobComponent) aLambdaS0S0110200_18.l0).j - aLambdaS0S0110200_18.j2);
        creativeMobEvent.appendParam("cover_load_duration_from_click_next", ((PublishPrefMobComponent) aLambdaS0S0110200_18.l0).l - aLambdaS0S0110200_18.j2);
        creativeMobEvent.appendParam("poi_load_duration_from_click_next", ((PublishPrefMobComponent) aLambdaS0S0110200_18.l0).n - aLambdaS0S0110200_18.j2);
        creativeMobEvent.appendParam("is_time_out", Boolean.valueOf(aLambdaS0S0110200_18.z1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0110200_18(InfiniNextComponent infiniNextComponent, long j, boolean z, long j2, int i) {
        super(1);
        this.$t = i;
        this.l0 = infiniNextComponent;
        this.j2 = j;
        this.z1 = z;
        this.j3 = j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0110200_18(PublishPrefMobComponent publishPrefMobComponent, long j, long j2, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = publishPrefMobComponent;
        this.j3 = j;
        this.j2 = j2;
        this.z1 = z;
    }
}
