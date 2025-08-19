package kotlin.jvm.internal;

import X.C1897830zNS;
import X.C1916020zqn;
import X.C1916030zqo;
import com.bytedance.als.ui.state.UIEvent;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterDetailEditScene;
import com.ss.ugc.aweme.creative.ChapterDetail;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes32.dex */
public class ALambdaS35S0000100_37 extends Lambda implements Function1 {
    public final int $t;
    public long j0;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0000100_37(long j, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS35S0000100_37 aLambdaS35S0000100_37, Object obj) {
        C1916020zqn getOrPutComponentTimingInfo = (C1916020zqn) obj;
        Intrinsics.checkNotNullParameter(getOrPutComponentTimingInfo, "$this$getOrPutComponentTimingInfo");
        getOrPutComponentTimingInfo.LJII(Long.valueOf(aLambdaS35S0000100_37.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS35S0000100_37 aLambdaS35S0000100_37, Object obj) {
        C1916030zqo getOrPutComponentTimingInfo = (C1916030zqo) obj;
        Intrinsics.checkNotNullParameter(getOrPutComponentTimingInfo, "$this$getOrPutComponentTimingInfo");
        getOrPutComponentTimingInfo.LJII(Long.valueOf(aLambdaS35S0000100_37.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS35S0000100_37 aLambdaS35S0000100_37, Object obj) {
        C1897830zNS setState = (C1897830zNS) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        ChapterDetail chapterDetail = new ChapterDetail(null, 0L, null, new ArrayList());
        chapterDetail.setTimestamp(aLambdaS35S0000100_37.j0);
        return C1897830zNS.LIZ(setState, ChapterDetailEditScene.EditType.CHAPTER_DETAIL, new UIEvent(chapterDetail), null, 10);
    }
}
