package com.ss.android.ugc.aweme.tools.infini.music.edit;

import X.C0SG2;
import X.C680160QfL;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public /* synthetic */ class InfiniPublishMusicEntranceComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniPublishMusicEntranceComponent$sceneActions$1$2(Object obj) {
        super(0, obj, InfiniPublishMusicEntranceComponent.class, "onCloseMusic", "onCloseMusic()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniPublishMusicEntranceComponent infiniPublishMusicEntranceComponent = (InfiniPublishMusicEntranceComponent) this.receiver;
        C680160QfL c680160QfL = infiniPublishMusicEntranceComponent.c;
        KProperty<?>[] kPropertyArr = InfiniPublishMusicEntranceComponent.i;
        InfiniMusicPreloadApi infiniMusicPreloadApi = (InfiniMusicPreloadApi) c680160QfL.getValue(infiniPublishMusicEntranceComponent, kPropertyArr[1]);
        if (infiniMusicPreloadApi != null) {
            infiniMusicPreloadApi.m0();
        }
        ((InfiniMusicPanelComponentApi) infiniPublishMusicEntranceComponent.b.getValue(infiniPublishMusicEntranceComponent, kPropertyArr[0])).xV(null, C0SG2.LIZ, null);
        Pair[] pairArr = new Pair[10];
        pairArr[0] = TuplesKt.to("enter_from", "video_edit_page");
        pairArr[1] = TuplesKt.to("enter_method", "click_outer_cross");
        pairArr[2] = TuplesKt.to("content_source", CreationReviewerExtKt.LJJIJLIJ(infiniPublishMusicEntranceComponent.d));
        pairArr[3] = TuplesKt.to("content_type", CreationReviewerExtKt.LJJIL(infiniPublishMusicEntranceComponent.d));
        pairArr[4] = TuplesKt.to("creation_id", infiniPublishMusicEntranceComponent.d.getEditContextModel().getCreationId());
        pairArr[5] = TuplesKt.to("mix_type", "none");
        String musicId = infiniPublishMusicEntranceComponent.d.getEditorData().getAudioData().getMusicId();
        if (musicId == null) {
            musicId = "";
        }
        pairArr[6] = TuplesKt.to("music_id", musicId);
        pairArr[7] = TuplesKt.to("shoot_way", infiniPublishMusicEntranceComponent.d.getEditReportModel().getShootWay());
        pairArr[8] = TuplesKt.to("photo_source", infiniPublishMusicEntranceComponent.d.getEditReportModel().getPhotoSource());
        pairArr[9] = TuplesKt.to("music_selected_from", infiniPublishMusicEntranceComponent.d.getEditorData().getAudioData().getMusicModel().getSelectedFrom());
        final Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        int mMusicRecType = infiniPublishMusicEntranceComponent.d.getEditorData().getAudioData().getMusicModel().getMMusicRecType();
        if (mMusicRecType > -1) {
            mapMutableMapOf.put("music_rec_type", String.valueOf(mMusicRecType));
        }
        CreativeMonitorExperiment.LJII("unselect_music", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniPublishMusicEntranceComponent$mobUnselect$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(mapMutableMapOf);
                return Unit.INSTANCE;
            }
        });
    }
}
