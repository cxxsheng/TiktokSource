package kotlin.jvm.internal;

import X.C0QQL;
import X.C0QQM;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterUIComponent;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel.InfiniPixelTemplateComponent;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.navigation.UnifyEditorTopNavigationComponent;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewComponent;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS7S0100200_16 extends Lambda implements Function1 {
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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S0100200_16 aLambdaS7S0100200_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("te_onstop_time", ((C0QQL) aLambdaS7S0100200_16.l0).a);
        creativeMobEvent.appendParam("te_call_func_cost", aLambdaS7S0100200_16.j1);
        creativeMobEvent.appendParam("te_closed_cost", aLambdaS7S0100200_16.j2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS7S0100200_16 aLambdaS7S0100200_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("te_onstop_time", ((C0QQM) aLambdaS7S0100200_16.l0).a);
        creativeMobEvent.appendParam("te_call_func_cost", aLambdaS7S0100200_16.j1);
        creativeMobEvent.appendParam("te_closed_cost", aLambdaS7S0100200_16.j2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S0100200_16 aLambdaS7S0100200_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = ((AvAlbumModel) aLambdaS7S0100200_16.l0).c;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("shoot_way", str);
        creativeMobEvent.appendParam("enter_from", ((AvAlbumModel) aLambdaS7S0100200_16.l0).d);
        creativeMobEvent.appendParam("first_selection_duration", System.currentTimeMillis() - aLambdaS7S0100200_16.j2);
        creativeMobEvent.appendParam("page_stay_duration", System.currentTimeMillis() - aLambdaS7S0100200_16.j1);
        String str3 = ((AvAlbumModel) aLambdaS7S0100200_16.l0).z;
        if (str3 != null) {
            str2 = str3;
        }
        creativeMobEvent.appendParam("mv_id", str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS7S0100200_16 aLambdaS7S0100200_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS7S0100200_16.j1 - aLambdaS7S0100200_16.j2);
        creativeMobEvent.appendParam("ts_click_entrance", aLambdaS7S0100200_16.j2);
        creativeMobEvent.appendParam("ts_show", aLambdaS7S0100200_16.j1);
        creativeMobEvent.appendParam("is_first_enter", ObjectExtKt.toInt(((InfiniFilterUIComponent) aLambdaS7S0100200_16.l0).f13336t));
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((InfiniFilterUIComponent) aLambdaS7S0100200_16.l0).getCreationData()));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((InfiniFilterUIComponent) aLambdaS7S0100200_16.l0).getCreationData()));
        creativeMobEvent.appendParam("shoot_way", ((InfiniFilterUIComponent) aLambdaS7S0100200_16.l0).getCreationData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", ((InfiniFilterUIComponent) aLambdaS7S0100200_16.l0).getCreationData().getEditReportModel().getEnterFrom());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS7S0100200_16 aLambdaS7S0100200_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS7S0100200_16.j2 - aLambdaS7S0100200_16.j1);
        creativeMobEvent.appendParam("ts_click_entrance", aLambdaS7S0100200_16.j1);
        creativeMobEvent.appendParam("ts_show", aLambdaS7S0100200_16.j2);
        creativeMobEvent.appendParam("is_first_enter", ObjectExtKt.toInt(((InfiniPixelTemplateComponent) aLambdaS7S0100200_16.l0).L));
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((InfiniPixelTemplateComponent) aLambdaS7S0100200_16.l0).getCreationData()));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((InfiniPixelTemplateComponent) aLambdaS7S0100200_16.l0).getCreationData()));
        creativeMobEvent.appendParam("shoot_way", ((InfiniPixelTemplateComponent) aLambdaS7S0100200_16.l0).getCreationData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", ((InfiniPixelTemplateComponent) aLambdaS7S0100200_16.l0).getCreationData().getEditReportModel().getEnterFrom());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS7S0100200_16 aLambdaS7S0100200_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS7S0100200_16.j1 - aLambdaS7S0100200_16.j2);
        creativeMobEvent.appendParam("ts_click_entrance", aLambdaS7S0100200_16.j2);
        creativeMobEvent.appendParam("ts_show", aLambdaS7S0100200_16.j1);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((UnifyEditorTopNavigationComponent) aLambdaS7S0100200_16.l0).getCreationData()));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((UnifyEditorTopNavigationComponent) aLambdaS7S0100200_16.l0).getCreationData()));
        creativeMobEvent.appendParam("shoot_way", ((UnifyEditorTopNavigationComponent) aLambdaS7S0100200_16.l0).getCreationData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", ((UnifyEditorTopNavigationComponent) aLambdaS7S0100200_16.l0).getCreationData().getEditReportModel().getEnterFrom());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS7S0100200_16 aLambdaS7S0100200_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS7S0100200_16.j1 - aLambdaS7S0100200_16.j2);
        creativeMobEvent.appendParam("ts_click_entrance", aLambdaS7S0100200_16.j2);
        creativeMobEvent.appendParam("ts_show", aLambdaS7S0100200_16.j1);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((UnifyEditorCropPreviewComponent) aLambdaS7S0100200_16.l0).getCreationData()));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((UnifyEditorCropPreviewComponent) aLambdaS7S0100200_16.l0).getCreationData()));
        creativeMobEvent.appendParam("shoot_way", ((UnifyEditorCropPreviewComponent) aLambdaS7S0100200_16.l0).getCreationData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", ((UnifyEditorCropPreviewComponent) aLambdaS7S0100200_16.l0).getCreationData().getEditReportModel().getEnterFrom());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS7S0100200_16 aLambdaS7S0100200_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS7S0100200_16.j2 - aLambdaS7S0100200_16.j1);
        creativeMobEvent.appendParam("ts_click_entrance", aLambdaS7S0100200_16.j1);
        creativeMobEvent.appendParam("ts_show", aLambdaS7S0100200_16.j2);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((UnifyEditorCropPreviewComponent) aLambdaS7S0100200_16.l0).getCreationData()));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((UnifyEditorCropPreviewComponent) aLambdaS7S0100200_16.l0).getCreationData()));
        creativeMobEvent.appendParam("shoot_way", ((UnifyEditorCropPreviewComponent) aLambdaS7S0100200_16.l0).getCreationData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", ((UnifyEditorCropPreviewComponent) aLambdaS7S0100200_16.l0).getCreationData().getEditReportModel().getEnterFrom());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0100200_16(long j, long j2, InfiniFilterUIComponent infiniFilterUIComponent, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.j2 = j2;
        this.l0 = infiniFilterUIComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0100200_16(long j, long j2, InfiniPixelTemplateComponent infiniPixelTemplateComponent, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.j1 = j2;
        this.l0 = infiniPixelTemplateComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0100200_16(long j, long j2, UnifyEditorTopNavigationComponent unifyEditorTopNavigationComponent, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.j2 = j2;
        this.l0 = unifyEditorTopNavigationComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0100200_16(C0QQM c0qqm, long j, long j2, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0qqm;
        this.j1 = j;
        this.j2 = j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0100200_16(AvAlbumModel avAlbumModel, long j, long j2, int i) {
        super(1);
        this.$t = i;
        this.l0 = avAlbumModel;
        this.j2 = j;
        this.j1 = j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0100200_16(C0QQL c0qql, long j, long j2, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0qql;
        this.j1 = j;
        this.j2 = j2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS7S0100200_16(long r3, long r5, com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewComponent r7, int r8) {
        /*
            r2 = this;
            r2.$t = r8
            int r8 = 6 - r8
            if (r8 == 0) goto L12
            r1 = r2
            r1.j2 = r3
            r1.j1 = r5
            r1.l0 = r7
            r0 = 1
        Le:
            r1.<init>(r0)
            return
        L12:
            r1 = r2
            r1.j1 = r3
            r1.j2 = r5
            r1.l0 = r7
            r0 = 1
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS7S0100200_16.<init>(long, long, com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewComponent, int):void");
    }
}
