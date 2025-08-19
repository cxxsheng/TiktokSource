package com.ss.android.ugc.aweme.album.widget;

import X.C0QO7;
import X.InterfaceC675470QUs;
import X.InterfaceC675480QUt;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.composer.flow.result.CommentDurationCache;
import com.ss.android.ugc.aweme.services.composer.flow.result.DurationParam;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.AlbumVBoost;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class FastScrollDispatcher implements InterfaceC675470QUs {
    public final Function0<AvAlbumModel> LIZ;
    public final ArrayList<InterfaceC675470QUs> LIZIZ;

    @Override // X.InterfaceC675470QUs
    public final void LIZ() {
        AlbumVBoost.LIZ();
        Iterator<InterfaceC675470QUs> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        DurationParam durationParam = CommentDurationCache.INSTANCE.getDurationParam();
        if (durationParam != null) {
            durationParam.setSlide(1);
        }
    }

    public FastScrollDispatcher(Function0<AvAlbumModel> avAlbumModelProvider) {
        Intrinsics.checkNotNullParameter(avAlbumModelProvider, "avAlbumModelProvider");
        this.LIZ = avAlbumModelProvider;
        this.LIZIZ = new ArrayList<>();
    }

    @Override // X.InterfaceC675470QUs
    public final void LIZIZ(String str) {
        if (str != null) {
            CreativeMonitorExperiment.LJII("album_date_bar_press", new ALambdaS141S1100000_16(this, str, 7));
        }
        Iterator<InterfaceC675470QUs> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(str);
        }
    }

    @Override // X.InterfaceC675470QUs
    public final void LIZJ(String str) {
        if (str != null) {
            CreativeMonitorExperiment.LJII("album_date_bar_release", new ALambdaS141S1100000_16(this, str, 8));
        }
        Iterator<InterfaceC675470QUs> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZJ(str);
        }
    }

    @Override // X.InterfaceC675470QUs
    public final void LIZLLL(String str) {
        if (str != null) {
            CreativeMonitorExperiment.LJII("album_date_bar_show", new ALambdaS141S1100000_16(this, str, 9));
        }
        Iterator<InterfaceC675470QUs> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL(str);
        }
    }

    public final Map<String, String> LJFF(String str) {
        String str2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("shoot_way", this.LIZ.invoke().c);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZ.invoke().d);
        eventMapBuilderNewBuilder.appendParam("material_source", this.LIZ.invoke().b4);
        if (C0QO7.LIZ()) {
            str2 = "multiple";
        } else {
            str2 = "single";
        }
        eventMapBuilderNewBuilder.appendParam("album_mode", str2);
        eventMapBuilderNewBuilder.appendParam("date_text", str);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    @Override // X.InterfaceC675470QUs
    public final void LJ(RecyclerView recyclerView, boolean z) {
        ((InterfaceC675480QUt) AlbumVBoost.LIZ.getValue()).LIZ();
        Iterator<InterfaceC675470QUs> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJ(recyclerView, z);
        }
        AvAlbumMobUtilsKt.LJIIIZ(this.LIZ.invoke(), z);
    }

    @Override // X.InterfaceC675470QUs
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Iterator<InterfaceC675470QUs> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onScrolled(recyclerView, i, i2);
        }
    }
}
