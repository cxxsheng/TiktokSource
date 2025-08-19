package com.ss.android.ugc.aweme.tools.infini.compile;

import X.InterfaceC741680SwN;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.vesdk.VEUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes11.dex */
public final class InfiniComposerCompileHelper$mobCompileStatus$2 extends Lambda implements Function1<EventMapBuilder, Unit> {
    public final /* synthetic */ Function1<EventMapBuilder, Unit> $appendExtra;
    public final /* synthetic */ long $endTime;
    public final /* synthetic */ InterfaceC741680SwN $pack;
    public final /* synthetic */ long $startTime;
    public final /* synthetic */ boolean $status;
    public final /* synthetic */ VEUtils.VEVideoFileInfo $videoInfo;
    public final /* synthetic */ InfiniComposerCompileHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniComposerCompileHelper$mobCompileStatus$2(long j, long j2, InfiniComposerCompileHelper infiniComposerCompileHelper, InterfaceC741680SwN interfaceC741680SwN, VEUtils.VEVideoFileInfo vEVideoFileInfo, boolean z, Function1<? super EventMapBuilder, Unit> function1) {
        super(1);
        this.$endTime = j;
        this.$startTime = j2;
        this.this$0 = infiniComposerCompileHelper;
        this.$pack = interfaceC741680SwN;
        this.$videoInfo = vEVideoFileInfo;
        this.$status = z;
        this.$appendExtra = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
        int i;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        Integer numValueOf5;
        EventMapBuilder creativeMobEvent = eventMapBuilder;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("compile_duration", this.$endTime - this.$startTime);
        creativeMobEvent.appendParam("restore_cost", this.this$0.LJFF);
        List<InfiniClipOriginalData> originDataList = this.$pack.getData().getOriginDataList();
        int i2 = 0;
        if ((originDataList instanceof Collection) && originDataList.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = originDataList.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((InfiniClipOriginalData) it.next()).getType() == InfiniResourceMode.IMAGE && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        creativeMobEvent.appendParam("img_count", i);
        List<InfiniClipOriginalData> originDataList2 = this.$pack.getData().getOriginDataList();
        if (!(originDataList2 instanceof Collection) || !originDataList2.isEmpty()) {
            Iterator<T> it2 = originDataList2.iterator();
            i2 = 0;
            while (it2.hasNext()) {
                if (((InfiniClipOriginalData) it2.next()).getType() == InfiniResourceMode.VIDEO && (i2 = i2 + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        creativeMobEvent.appendParam("video_cnt", i2);
        VEUtils.VEVideoFileInfo vEVideoFileInfo = this.$videoInfo;
        Integer numValueOf6 = null;
        if (vEVideoFileInfo != null) {
            numValueOf = Integer.valueOf(vEVideoFileInfo.fps);
        } else {
            numValueOf = null;
        }
        creativeMobEvent.appendParam("fps", numValueOf);
        VEUtils.VEVideoFileInfo vEVideoFileInfo2 = this.$videoInfo;
        if (vEVideoFileInfo2 != null) {
            numValueOf2 = Integer.valueOf(vEVideoFileInfo2.bitrate);
        } else {
            numValueOf2 = null;
        }
        creativeMobEvent.appendParam("bite_rate", numValueOf2);
        VEUtils.VEVideoFileInfo vEVideoFileInfo3 = this.$videoInfo;
        if (vEVideoFileInfo3 != null) {
            numValueOf3 = Integer.valueOf(vEVideoFileInfo3.keyFrameCount);
        } else {
            numValueOf3 = null;
        }
        creativeMobEvent.appendParam("key_frame_count", numValueOf3);
        VEUtils.VEVideoFileInfo vEVideoFileInfo4 = this.$videoInfo;
        if (vEVideoFileInfo4 != null) {
            numValueOf4 = Integer.valueOf(vEVideoFileInfo4.duration);
        } else {
            numValueOf4 = null;
        }
        creativeMobEvent.appendParam("video_duration", numValueOf4);
        VEUtils.VEVideoFileInfo vEVideoFileInfo5 = this.$videoInfo;
        if (vEVideoFileInfo5 != null) {
            numValueOf5 = Integer.valueOf(vEVideoFileInfo5.width);
        } else {
            numValueOf5 = null;
        }
        creativeMobEvent.appendParam("video_width", numValueOf5);
        VEUtils.VEVideoFileInfo vEVideoFileInfo6 = this.$videoInfo;
        if (vEVideoFileInfo6 != null) {
            numValueOf6 = Integer.valueOf(vEVideoFileInfo6.height);
        }
        creativeMobEvent.appendParam("video_height", numValueOf6);
        creativeMobEvent.appendParam("is_success", this.$status ? 1 : 0);
        this.$appendExtra.invoke(creativeMobEvent);
        return Unit.INSTANCE;
    }
}
