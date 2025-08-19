package com.ss.android.ugc.aweme.tools.infini.generictemplate.logic;

import X.C2082507z2;
import X.C772670UCo;
import X.InterfaceC1373650lk0;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.OneClickFilmSlidePreloadCount;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS10S1102000_37;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class AlbumAutoFilmPreload {
    public final CreationData LIZ;
    public final String LIZIZ;
    public C772670UCo LIZJ;
    public boolean LIZLLL;

    public final void LIZLLL(List<GenericTemplate> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ThreadExtensionKt.LIZIZ(new ALambdaS562S0200000_37((List) data, (List<GenericTemplate>) this, (AlbumAutoFilmPreload) BuildConfig.VERSION_CODE));
    }

    public final void LIZIZ(int i) {
        List<InterfaceC1373650lk0> list;
        int size;
        if (i <= 0) {
            return;
        }
        int i2 = (i + 1) - 1;
        C772670UCo c772670UCo = this.LIZJ;
        if (c772670UCo != null && (list = c772670UCo.LIZ) != null && i2 > (size = list.size() - 1)) {
            i2 = size;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadAllTask(");
        sb.append(i);
        sb.append(')');
        ThreadExtensionKt.LIZIZ(new ALambdaS10S1102000_37(1, i2, this, StringBuilderCache.release(sb), 1));
    }

    public final void LIZJ(int i) {
        List<InterfaceC1373650lk0> list;
        int size;
        if (i < 0) {
            return;
        }
        Lazy lazy = OneClickFilmSlidePreloadCount.LIZIZ;
        int iLIZ = i - ((C2082507z2) lazy.getValue()).LIZ();
        int iLIZJ = i + ((C2082507z2) lazy.getValue()).LIZJ();
        C772670UCo c772670UCo = this.LIZJ;
        if (c772670UCo != null && (list = c772670UCo.LIZ) != null && iLIZJ > list.size() - 1) {
            iLIZJ = size;
        }
        ThreadExtensionKt.LIZIZ(new ALambdaS10S1102000_37(iLIZ, iLIZJ, this, "preloadNearbyTask", 1));
    }

    public AlbumAutoFilmPreload(CreationData creationData, String scene) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = creationData;
        this.LIZIZ = scene;
    }

    public final void LIZ(final int i, final CKGenericTemplateModel model, final long j, final String error) {
        String str;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(error, "error");
        String str2 = this.LIZIZ;
        if (Intrinsics.areEqual(str2, "albumAutoFilm")) {
            str = "album_auto_film_list_preload";
        } else if (Intrinsics.areEqual(str2, "multiWithVideoFilm")) {
            str = "multi_with_video_film_list_preload";
        } else {
            str = "default_one_click_film_list_preload";
        }
        CreativeMonitorExperiment.LJII(str, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.logic.AlbumAutoFilmPreload$mob$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("shoot_way", this.this$0.LIZ.getEditReportModel().getShootWay());
                creativeMobEvent.appendParam("status", i);
                creativeMobEvent.appendParam("template_id", model.getTemplate_id());
                creativeMobEvent.appendParam("mv_type", (int) model.getType());
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("error_msg", error);
                return Unit.INSTANCE;
            }
        });
    }
}
