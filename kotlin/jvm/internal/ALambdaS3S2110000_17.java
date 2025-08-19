package kotlin.jvm.internal;

import X.C0T70;
import X.InterfaceC744940T3x;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.creative.AISearchCoverModel;
import com.ss.ugc.aweme.creative.CoverImgModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS3S2110000_17 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S2110000_17 aLambdaS3S2110000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        AdvancedEditMobHelperKt.LIZJ((CreationData) aLambdaS3S2110000_17.l2, creativeMobEvent);
        creativeMobEvent.appendParam("feature_name", aLambdaS3S2110000_17.s1);
        creativeMobEvent.appendParam("enter_from", aLambdaS3S2110000_17.s0);
        if (Intrinsics.areEqual(aLambdaS3S2110000_17.s0, "clip_edit_page")) {
            creativeMobEvent.appendParam("is_segmented_edit", aLambdaS3S2110000_17.z3 ? 1 : 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S2110000_17 aLambdaS3S2110000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        AdvancedEditMobHelperKt.LIZJ((CreationData) aLambdaS3S2110000_17.l2, creativeMobEvent);
        creativeMobEvent.appendParam("tab_name", aLambdaS3S2110000_17.s1);
        creativeMobEvent.appendParam("enter_from", aLambdaS3S2110000_17.s0);
        if (Intrinsics.areEqual(aLambdaS3S2110000_17.s0, "clip_edit_page")) {
            creativeMobEvent.appendParam("is_segmented_edit", aLambdaS3S2110000_17.z3 ? 1 : 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS3S2110000_17 aLambdaS3S2110000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("action_type", aLambdaS3S2110000_17.s0);
        creativeMobEvent.appendParam("is_valid", Boolean.valueOf(aLambdaS3S2110000_17.z3));
        EventMapBuilder eventMapBuilderLIZIZ = ((NewCoverMob) aLambdaS3S2110000_17.l2).LIZIZ();
        eventMapBuilderLIZIZ.appendParam("video_cover_source", aLambdaS3S2110000_17.s1);
        creativeMobEvent.appendParam(eventMapBuilderLIZIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS3S2110000_17 aLambdaS3S2110000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZIZ = ((NewCoverMob) aLambdaS3S2110000_17.l2).LIZIZ();
        eventMapBuilderLIZIZ.appendParam("cover_template_id", aLambdaS3S2110000_17.s1);
        eventMapBuilderLIZIZ.appendParam("tab_name", aLambdaS3S2110000_17.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZIZ.builder());
        creativeMobEvent.appendParam("is_recommend_more", aLambdaS3S2110000_17.z3 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS3S2110000_17 aLambdaS3S2110000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = InfiniSubtitleMobKt.LIZ((CreationData) aLambdaS3S2110000_17.l2);
        String str = aLambdaS3S2110000_17.s0;
        C0T70.LIZIZ(eventMapBuilderLIZ, "enter_from", str, StringExtKt.isNotNullOrEmpty(str));
        String str2 = aLambdaS3S2110000_17.s1;
        C0T70.LIZIZ(eventMapBuilderLIZ, "enter_method", str2, StringExtKt.isNotNullOrEmpty(str2));
        eventMapBuilderLIZ.appendParam("is_subtitle", aLambdaS3S2110000_17.z3 ? 1 : 0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS3S2110000_17 aLambdaS3S2110000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = InfiniSubtitleMobKt.LIZ((CreationData) aLambdaS3S2110000_17.l2);
        String str = aLambdaS3S2110000_17.s0;
        C0T70.LIZIZ(eventMapBuilderLIZ, "enter_from", str, StringExtKt.isNotNullOrEmpty(str));
        eventMapBuilderLIZ.appendParam("is_batch_edit_panel", aLambdaS3S2110000_17.z3 ? 1 : 0);
        eventMapBuilderLIZ.appendParam("enter_method", aLambdaS3S2110000_17.s1);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S2110000_17 aLambdaS3S2110000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "graffiti");
        creativeMobEvent.appendParam("content_type", ((InterfaceC744940T3x) aLambdaS3S2110000_17.l2).getContentType());
        creativeMobEvent.appendParam("content_source", ((InterfaceC744940T3x) aLambdaS3S2110000_17.l2).getContentSource());
        creativeMobEvent.appendParam("creation_id", ((InterfaceC744940T3x) aLambdaS3S2110000_17.l2).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((InterfaceC744940T3x) aLambdaS3S2110000_17.l2).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("brush_id", aLambdaS3S2110000_17.s0);
        creativeMobEvent.appendParam("brush_name", aLambdaS3S2110000_17.s1);
        if (aLambdaS3S2110000_17.z3) {
            str = "auto";
        } else {
            str = "click";
        }
        creativeMobEvent.appendParam("enter_method", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS3S2110000_17 aLambdaS3S2110000_17, Object obj) {
        String str;
        AISearchCoverModel aiSearchCoverModel;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJIIIIZZ = NoteMobUtils.LJIIIIZZ((CreationData) aLambdaS3S2110000_17.l2);
        eventMapBuilderLJIIIIZZ.appendParam("cover_template_id", aLambdaS3S2110000_17.s1);
        eventMapBuilderLJIIIIZZ.appendParam("tab_name", aLambdaS3S2110000_17.s0);
        eventMapBuilderLJIIIIZZ.appendParam("is_recommend_more", Boolean.valueOf(aLambdaS3S2110000_17.z3));
        CoverImgModel coverImgModel = ((CreationData) aLambdaS3S2110000_17.l2).getPublishModel().getCoverImgModel();
        if (coverImgModel != null && (aiSearchCoverModel = coverImgModel.getAiSearchCoverModel()) != null && Intrinsics.areEqual(aiSearchCoverModel.getHasAllResources(), Boolean.TRUE)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderLJIIIIZZ.appendParam("is_ai_cover", str);
        creativeMobEvent.appendParam(eventMapBuilderLJIIIIZZ.builder());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S2110000_17(CreationData creationData, String str, boolean z, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = creationData;
        this.s0 = str;
        this.z3 = z;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S2110000_17(InterfaceC744940T3x interfaceC744940T3x, String str, String str2, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l2 = interfaceC744940T3x;
        this.s0 = str;
        this.s1 = str2;
        this.z3 = z;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS3S2110000_17(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r3, java.lang.String r4, java.lang.String r5, boolean r6, int r7) {
        /*
            r2 = this;
            r2.$t = r7
            switch(r7) {
                case 1: goto L13;
                case 2: goto L13;
                case 3: goto L13;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.l2 = r3
            r1.s0 = r4
            r1.s1 = r5
            r1.z3 = r6
            r0 = 1
        Lf:
            r1.<init>(r0)
            return
        L13:
            r1 = r2
            r1.l2 = r3
            r1.s1 = r4
            r1.s0 = r5
            r1.z3 = r6
            r0 = 1
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS3S2110000_17.<init>(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, java.lang.String, java.lang.String, boolean, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S2110000_17(NewCoverMob newCoverMob, String str, String str2, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l2 = newCoverMob;
        this.s1 = str;
        this.s0 = str2;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S2110000_17(String str, boolean z, NewCoverMob newCoverMob, String str2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.z3 = z;
        this.l2 = newCoverMob;
        this.s1 = str2;
    }
}
