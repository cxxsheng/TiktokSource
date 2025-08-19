package kotlin.jvm.internal;

import X.AbstractC748810TIu;
import X.C0TC6;
import X.C1G59;
import X.C698670RLy;
import X.InterfaceC679930Qey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.social.camera.publish.EditBottomBarStrategy;
import com.ss.android.ugc.aweme.tools.infini.photo.InfiniHDPhotoComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS7S0200200_18 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public long j3;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S0200200_18 aLambdaS7S0200200_18, Object obj) {
        long j;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        long startPlayTime = ((InfiniHDPhotoComponent) aLambdaS7S0200200_18.l1).getCreationData().getEditorData().getTimeStamp().getStartPlayTime();
        if (startPlayTime > 0) {
            j = aLambdaS7S0200200_18.j2 - startPlayTime;
        } else {
            j = aLambdaS7S0200200_18.j2 - ((C698670RLy) aLambdaS7S0200200_18.l0).LJFF;
        }
        creativeMobEvent.appendParam("replace_total_duration", j);
        creativeMobEvent.appendParam("replace_track_duration", aLambdaS7S0200200_18.j2 - aLambdaS7S0200200_18.j3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S0200200_18 aLambdaS7S0200200_18, Object obj) {
        AbstractC748810TIu abstractC748810TIu = (AbstractC748810TIu) obj;
        if (abstractC748810TIu.LIZ > -2) {
            CreativeMonitorExperiment.LJII("tarot_pre_copy_duration", new ALambdaS23S0000100_18(aLambdaS7S0200200_18.j2, 1));
            InterfaceC679930Qey interfaceC679930Qey = (InterfaceC679930Qey) aLambdaS7S0200200_18.l0;
            if (interfaceC679930Qey != null) {
                interfaceC679930Qey.dismiss();
            }
            C1G59.LJIILIIL(ToolsLogBusiness.InfiniFramework.LIZIZ, "realQuickPublish with copy");
            ((EditBottomBarStrategy) aLambdaS7S0200200_18.l1).LIZJ(aLambdaS7S0200200_18.j3);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EditBottomBarStrategy#publish status=");
            sb.append(abstractC748810TIu.LIZ);
            C0TC6.LIZ(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0200200_18(InfiniHDPhotoComponent infiniHDPhotoComponent, long j, C698670RLy c698670RLy, long j2, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniHDPhotoComponent;
        this.j2 = j;
        this.l0 = c698670RLy;
        this.j3 = j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0200200_18(InterfaceC679930Qey interfaceC679930Qey, EditBottomBarStrategy editBottomBarStrategy, long j, long j2, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC679930Qey;
        this.l1 = editBottomBarStrategy;
        this.j3 = j;
        this.j2 = j2;
    }
}
