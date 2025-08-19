package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.manager.VEImageBufferManager;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS1S1120000_17 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1120000_17 aLambdaS1S1120000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        VEImageBufferManager vEImageBufferManager = VEImageBufferManager.LIZ;
        creativeMobEvent.appendParam("is_change_tone", aLambdaS1S1120000_17.z2 ? 1 : 0);
        creativeMobEvent.appendParam("is_auto", !aLambdaS1S1120000_17.z3 ? 1 : 0);
        creativeMobEvent.appendParam("tab_name", aLambdaS1S1120000_17.s0);
        VideoEditPageMobHelper.LIZIZ(creativeMobEvent, (IEditDataDelegate) aLambdaS1S1120000_17.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1120000_17 aLambdaS1S1120000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("prop_id", aLambdaS1S1120000_17.s0);
        creativeMobEvent.appendParam("creation_id", ((EditInfoStickerConfigure) aLambdaS1S1120000_17.l1).LIZ);
        creativeMobEvent.appendParam("draft_id", ((EditInfoStickerConfigure) aLambdaS1S1120000_17.l1).LIZIZ);
        creativeMobEvent.appendParam("content_source", ((EditInfoStickerConfigure) aLambdaS1S1120000_17.l1).LJFF);
        creativeMobEvent.appendParam("shoot_entrance", ((EditInfoStickerConfigure) aLambdaS1S1120000_17.l1).LIZJ);
        if (aLambdaS1S1120000_17.z3) {
            str = "edit_post_page";
        } else {
            str = "video_edit_page";
        }
        creativeMobEvent.appendParam("enter_from", str);
        creativeMobEvent.appendParam("is_diy_prop", aLambdaS1S1120000_17.z2 ? 1 : 0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1120000_17(String str, EditInfoStickerConfigure editInfoStickerConfigure, boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = editInfoStickerConfigure;
        this.z3 = z;
        this.z2 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1120000_17(boolean z, boolean z2, String str, IEditDataDelegate iEditDataDelegate, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.z3 = z2;
        this.s0 = str;
        this.l1 = iEditDataDelegate;
    }
}
