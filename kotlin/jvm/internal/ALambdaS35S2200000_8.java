package kotlin.jvm.internal;

import X.C0RQX;
import X.C1G59;
import com.bytedance.kmp.live.bean.feed.FeedItem;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes54.dex */
public class ALambdaS35S2200000_8 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS35S2200000_8 aLambdaS35S2200000_8) {
        int iAnimateImageToPreview = ((RecordStickerLogicComponent) aLambdaS35S2200000_8.l3).N0().animateImageToPreview(aLambdaS35S2200000_8.s1, aLambdaS35S2200000_8.s0, C0RQX.LJJIJLIJ((Effect) aLambdaS35S2200000_8.l2));
        ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("animateImageToPreview ret: ");
        sb.append(iAnimateImageToPreview);
        C1G59.LJIILJJIL(aIGCSyncEffect, "Effect", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x02dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS35S2200000_8 r22) {
        /*
            Method dump skipped, instructions count: 763
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS35S2200000_8.invoke$0(kotlin.jvm.internal.ALambdaS35S2200000_8):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS35S2200000_8(List list, List<FeedItem> list2, LiveTabSkylightViewModel liveTabSkylightViewModel, String str, String str2) {
        super(0);
        this.$t = str2;
        this.l2 = list;
        this.l3 = list2;
        this.s1 = liveTabSkylightViewModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S2200000_8(RecordStickerLogicComponent recordStickerLogicComponent, String str, String str2, Effect effect, int i) {
        super(0);
        this.$t = i;
        this.l3 = recordStickerLogicComponent;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = effect;
    }
}
