package kotlin.jvm.internal;

import X.C0LAF;
import X.C0T70;
import X.C0TEN;
import X.C0TYR;
import X.C2268221DjV;
import X.C704590Rde;
import X.C718210Rzc;
import X.InterfaceC744940T3x;
import android.app.Activity;
import android.app.Application;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.publishprefmob.PublishPrefMobComponent;
import com.ss.android.ugc.aweme.social.camera.publish.EditBottomBarStrategy;
import com.ss.android.ugc.gamora.editor.preview.AwemeEditPreviewComponent;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.social.SocialData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS8S0100200_18 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public long j2;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS8S0100200_18 aLambdaS8S0100200_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ((C0TYR) aLambdaS8S0100200_18.l0).getClass();
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        long jMin = Math.min(C0LAF.LIZJ(applicationLIZIZ), Long.MAX_VALUE);
        creativeMobEvent.appendParam("compile_need_size", aLambdaS8S0100200_18.j1);
        creativeMobEvent.appendParam("sd_available_size", aLambdaS8S0100200_18.j2);
        creativeMobEvent.appendParam("clean_size", jMin - aLambdaS8S0100200_18.j2);
        creativeMobEvent.appendParam("status", Boolean.valueOf(((C0TYR) aLambdaS8S0100200_18.l0).LIZLLL(aLambdaS8S0100200_18.j1, jMin)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS8S0100200_18 r8, java.lang.Object r9) {
        /*
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r9 = (com.ss.android.ugc.aweme.shortvideo.infini.CreationData) r9
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.util.List r0 = X.C0SJ5.LIZ(r9)
            X.C0SJ5.LIZIZ(r9, r0)
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.social.camera.publish.EditBottomBarStrategy r0 = (com.ss.android.ugc.aweme.social.camera.publish.EditBottomBarStrategy) r0
            X.0TCy r0 = r0.a
            kotlin.jvm.functions.Function1<X.0TD1, kotlin.Unit> r2 = r0.LIZLLL
            if (r2 == 0) goto L21
            X.0TD1 r1 = new X.0TD1
            r0 = 2
            r1.<init>(r0, r0)
            r2.invoke(r1)
        L21:
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.social.camera.publish.EditBottomBarStrategy r0 = (com.ss.android.ugc.aweme.social.camera.publish.EditBottomBarStrategy) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.LIZ()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getEditorData()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniTimeStampData r4 = r0.getTimeStamp()
            long r2 = r8.j1
            long r0 = java.lang.System.currentTimeMillis()
            r4.recordGoNextTime(r2, r0)
            android.content.Intent r5 = new android.content.Intent
            r5.<init>()
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.social.camera.publish.EditBottomBarStrategy r0 = (com.ss.android.ugc.aweme.social.camera.publish.EditBottomBarStrategy) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r1 = r0.LIZ()
            java.lang.String r0 = "null cannot be cast to non-null type android.os.Parcelable"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            java.lang.String r0 = "extra_infini_publish_args"
            r5.putExtra(r0, r1)
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.social.camera.publish.EditBottomBarStrategy r0 = (com.ss.android.ugc.aweme.social.camera.publish.EditBottomBarStrategy) r0
            X.0TIo r0 = r0.LIZIZ()
            androidx.lifecycle.MutableLiveData r0 = r0.F51()
            r4 = 0
            if (r0 == 0) goto Le5
            java.lang.Object r1 = r0.getValue()
        L64:
            X.0TIr r0 = X.C748780TIr.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r7 = 0
            if (r0 != 0) goto Le3
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.social.camera.publish.EditBottomBarStrategy r0 = (com.ss.android.ugc.aweme.social.camera.publish.EditBottomBarStrategy) r0
            X.0TIo r0 = r0.LIZIZ()
            androidx.lifecycle.MutableLiveData r0 = r0.F51()
            if (r0 == 0) goto Le1
            java.lang.Object r1 = r0.getValue()
        L7f:
            X.0TIt r0 = X.C748800TIt.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Le3
            r6 = 1
        L88:
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.social.camera.publish.EditBottomBarStrategy r0 = (com.ss.android.ugc.aweme.social.camera.publish.EditBottomBarStrategy) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r3 = r0.LIZ()
            long r1 = r8.j2
            r0 = 3
            long r1 = X.C0TQY.LJ(r0, r7, r3, r1)
            java.lang.String r0 = "EXTRA_SHOW_DIALOG_WHEN_PUBLISH_INFINI"
            r5.putExtra(r0, r6)
            java.lang.String r0 = "EXTRA_STEP_PRE_ACTION_TIME_STAMP"
            r5.putExtra(r0, r1)
            java.lang.String r0 = "EditBottomBarStrategy#realQuickPublish infiniQuickPublish"
            X.C0TC6.LIZ(r0)
            java.lang.Object r1 = r8.l0
            com.ss.android.ugc.aweme.social.camera.publish.EditBottomBarStrategy r1 = (com.ss.android.ugc.aweme.social.camera.publish.EditBottomBarStrategy) r1
            r1.getClass()
            X.0Tpu r0 = X.C763150Tpu.LIZIZ
            X.0m4a r3 = r0.LJ()
            if (r3 == 0) goto Lc8
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r1.LIZ()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r0.getEditReportModel()
            java.lang.String r2 = r0.getShootWay()
            java.lang.String r1 = "edit"
            java.lang.String r0 = "infini_quick_publich"
            r3.LIZLLL(r1, r0, r2)
        Lc8:
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.social.camera.publish.EditBottomBarStrategy r0 = (com.ss.android.ugc.aweme.social.camera.publish.EditBottomBarStrategy) r0
            android.app.Activity r1 = X.C0TC1.LIZ(r0)
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto Ld7
            r4 = r1
            androidx.fragment.app.FragmentActivity r4 = (androidx.fragment.app.FragmentActivity) r4
        Ld7:
            com.ss.android.ugc.aweme.services.video.IAVPublishService$QuickPublishFrom r1 = com.ss.android.ugc.aweme.services.video.IAVPublishService.QuickPublishFrom.EDIT_PAGE
            java.lang.String r0 = "video_edit_page"
            com.ss.android.ugc.aweme.social.camera.publish.basic.QuickStoryPublishManager.LIZ(r4, r5, r1, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Le1:
            r1 = r4
            goto L7f
        Le3:
            r6 = 0
            goto L88
        Le5:
            r1 = r4
            goto L64
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS8S0100200_18.invoke$1(kotlin.jvm.internal.ALambdaS8S0100200_18, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS8S0100200_18 aLambdaS8S0100200_18, Object obj) {
        int extraSocialExpressType;
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        VideoPublishEditModel model = ((AwemeEditPreviewComponent) aLambdaS8S0100200_18.l0).W0();
        Intrinsics.checkNotNullParameter(model, "model");
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL(model));
        VideoPublishEditModel model2 = ((AwemeEditPreviewComponent) aLambdaS8S0100200_18.l0).W0();
        Intrinsics.checkNotNullParameter(model2, "model");
        SocialData socialData = model2.getSocialData();
        if (socialData != null) {
            extraSocialExpressType = socialData.getExtraSocialExpressType();
        } else {
            extraSocialExpressType = 0;
        }
        creativeMobEvent.appendParam("social_express_type", extraSocialExpressType);
        creativeMobEvent.appendParam("filter_list", VideoPublishEditModelExtKt.LJJIJIL(((AwemeEditPreviewComponent) aLambdaS8S0100200_18.l0).W0()));
        creativeMobEvent.appendParam("filter_id_list", VideoPublishEditModelExtKt.LJJIJIIJIL(((AwemeEditPreviewComponent) aLambdaS8S0100200_18.l0).W0()));
        creativeMobEvent.appendParam("prop_list", ((AwemeEditPreviewComponent) aLambdaS8S0100200_18.l0).W0().getStickers());
        if (C704590Rde.LIZIZ()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("is_hardcode", str);
        creativeMobEvent.appendParam("bite_rate", String.valueOf(C704590Rde.LJIIIIZZ()));
        creativeMobEvent.appendParam("video_quality", C704590Rde.LJIIIZ());
        creativeMobEvent.appendParam("resolution", ((AwemeEditPreviewComponent) aLambdaS8S0100200_18.l0).W0().getVideoResolution());
        VideoPublishEditModel model3 = ((AwemeEditPreviewComponent) aLambdaS8S0100200_18.l0).W0();
        Intrinsics.checkNotNullParameter(model3, "model");
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ(model3));
        creativeMobEvent.appendParam("total_time", aLambdaS8S0100200_18.j2);
        creativeMobEvent.appendParam("compile_time", aLambdaS8S0100200_18.j1);
        creativeMobEvent.appendParam("is_fast_import", Boolean.valueOf(((AwemeEditPreviewComponent) aLambdaS8S0100200_18.l0).W0().getEditImportModel().isFastImportForLog()));
        creativeMobEvent.appendParam("segment_count", ((AwemeEditPreviewComponent) aLambdaS8S0100200_18.l0).W0().segmentCounts());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S0100200_18 aLambdaS8S0100200_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((PublishPrefMobComponent) aLambdaS8S0100200_18.l0).t0().getMobData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", ((PublishPrefMobComponent) aLambdaS8S0100200_18.l0).t0().getMobData().getEditReportModel().getEnterFrom());
        creativeMobEvent.appendParam("content_type", ((PublishPrefMobComponent) aLambdaS8S0100200_18.l0).t0().getMobData().getContentType());
        creativeMobEvent.appendParam("publish_content_type", ((PublishPrefMobComponent) aLambdaS8S0100200_18.l0).t0().getMobData().getContentType());
        creativeMobEvent.appendParam("content_source", ((PublishPrefMobComponent) aLambdaS8S0100200_18.l0).t0().getMobData().getContentSource());
        creativeMobEvent.appendParam("single_creation", Boolean.valueOf(C2268221DjV.LIZ().LJJLJLI().LIZLLL((Activity) ((PublishPrefMobComponent) aLambdaS8S0100200_18.l0).a.LJII(null, Activity.class))));
        creativeMobEvent.appendParam("creation_id", ((PublishPrefMobComponent) aLambdaS8S0100200_18.l0).t0().getCreationId());
        creativeMobEvent.appendParam("first_frame_duration", aLambdaS8S0100200_18.j1);
        creativeMobEvent.appendParam("jump_publish_pre_action_duration", aLambdaS8S0100200_18.j2);
        creativeMobEvent.appendParam("pre_page", ((PublishPrefMobComponent) aLambdaS8S0100200_18.l0).s0().b.k);
        C0T70.LIZ(1, creativeMobEvent, "is_infini", C718210Rzc.LIZIZ(((PublishPrefMobComponent) aLambdaS8S0100200_18.l0).t0()));
        InterfaceC744940T3x interfaceC744940T3xLIZJ = C0TEN.LIZJ(((PublishPrefMobComponent) aLambdaS8S0100200_18.l0).t0());
        MobUtilsKt.LJI(creativeMobEvent, interfaceC744940T3xLIZJ);
        creativeMobEvent.appendParam("text_sticker_count", interfaceC744940T3xLIZJ.yp());
        creativeMobEvent.appendParam("info_sticker_count", interfaceC744940T3xLIZJ.jj());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0100200_18(C0TYR c0tyr, long j, long j2, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0tyr;
        this.j1 = j;
        this.j2 = j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0100200_18(PublishPrefMobComponent publishPrefMobComponent, long j, long j2, int i) {
        super(1);
        this.$t = i;
        this.l0 = publishPrefMobComponent;
        this.j1 = j;
        this.j2 = j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0100200_18(EditBottomBarStrategy editBottomBarStrategy, long j, long j2, int i) {
        super(1);
        this.$t = i;
        this.l0 = editBottomBarStrategy;
        this.j1 = j;
        this.j2 = j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0100200_18(AwemeEditPreviewComponent awemeEditPreviewComponent, long j, long j2, int i) {
        super(1);
        this.$t = i;
        this.l0 = awemeEditPreviewComponent;
        this.j2 = j;
        this.j1 = j2;
    }
}
