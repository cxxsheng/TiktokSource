package kotlin.jvm.internal;

import X.C0T70;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS1S2121000_17 extends Lambda implements Function1 {
    public final int $t;
    public int i5;
    public Object l2;
    public String s0;
    public String s1;
    public boolean z3;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S2121000_17 aLambdaS1S2121000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = InfiniSubtitleMobKt.LIZ((CreationData) aLambdaS1S2121000_17.l2);
        String str = aLambdaS1S2121000_17.s0;
        C0T70.LIZIZ(eventMapBuilderLIZ, "enter_from", str, StringExtKt.isNotNullOrEmpty(str));
        eventMapBuilderLIZ.appendParam("subtitle_cnt", aLambdaS1S2121000_17.i5);
        String str2 = aLambdaS1S2121000_17.s1;
        boolean z = aLambdaS1S2121000_17.z4;
        boolean z2 = aLambdaS1S2121000_17.z3;
        eventMapBuilderLIZ.appendParam("language", str2);
        eventMapBuilderLIZ.appendParam("is_edited", z ? 1 : 0);
        eventMapBuilderLIZ.appendParam("is_batch_edit_panel", z2 ? 1 : 0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S2121000_17 aLambdaS1S2121000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = InfiniSubtitleMobKt.LIZ((CreationData) aLambdaS1S2121000_17.l2);
        eventMapBuilderLIZ.appendParam("language", aLambdaS1S2121000_17.s1);
        eventMapBuilderLIZ.appendParam("subtitle_cnt", aLambdaS1S2121000_17.i5);
        eventMapBuilderLIZ.appendParam("status", aLambdaS1S2121000_17.z4 ? 1 : 0);
        String str = aLambdaS1S2121000_17.s0;
        C0T70.LIZIZ(eventMapBuilderLIZ, "enter_from", str, StringExtKt.isNotNullOrEmpty(str));
        eventMapBuilderLIZ.appendParam("is_batch_edit_panel", aLambdaS1S2121000_17.z3 ? 1 : 0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S2121000_17 aLambdaS1S2121000_17, Object obj) {
        int i;
        FlashMobInfoStruct flashMobInfoStruct;
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.appendParam("flash_mob_title", aLambdaS1S2121000_17.s1);
        it.appendParam("flash_mob_invite_num", aLambdaS1S2121000_17.i5);
        it.appendParam("shoot_enter_from", ((IEditDataDelegate) aLambdaS1S2121000_17.l2).getShortVideoContext().getEditReportModel().getShootEnterFrom());
        InteractStickerStruct interactStickerStructLJ = ((IEditDataDelegate) aLambdaS1S2121000_17.l2).LJZ().LJ();
        if (interactStickerStructLJ != null && (flashMobInfoStruct = interactStickerStructLJ.flashMobInfo) != null) {
            i = flashMobInfoStruct.type;
        } else {
            i = 0;
        }
        it.appendParam("flash_mob_type", i);
        it.appendParam("flash_mob_title_from", aLambdaS1S2121000_17.s0);
        it.appendParam("is_title_merged", aLambdaS1S2121000_17.z4 ? 1 : 0);
        it.appendParam("is_flash_mob_reading", aLambdaS1S2121000_17.z3 ? 1 : 0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S2121000_17(CreationData creationData, String str, int i, String str2, boolean z, boolean z2, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = creationData;
        this.s0 = str;
        this.i5 = i;
        this.s1 = str2;
        this.z4 = z;
        this.z3 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S2121000_17(CreationData creationData, String str, int i, boolean z, String str2, boolean z2, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = creationData;
        this.s1 = str;
        this.i5 = i;
        this.z4 = z;
        this.s0 = str2;
        this.z3 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S2121000_17(String str, int i, IEditDataDelegate iEditDataDelegate, String str2, boolean z, boolean z2, int i2) {
        super(1);
        this.$t = i2;
        this.s1 = str;
        this.i5 = i;
        this.l2 = iEditDataDelegate;
        this.s0 = str2;
        this.z4 = z;
        this.z3 = z2;
    }
}
