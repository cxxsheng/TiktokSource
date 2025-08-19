package kotlin.jvm.internal;

import X.C0MXR;
import X.C0MZH;
import X.C1746200vQt;
import X.C577040MdP;
import android.graphics.drawable.Drawable;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.StoryVideoCoverCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.StoryVideoCoverState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public class ALambdaS1S0411000_13 extends Lambda implements Function1 {
    public final int $t;
    public int i5;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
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
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0411000_13 aLambdaS1S0411000_13, Object obj) {
        StoryVideoCoverState setState = (StoryVideoCoverState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Message currentMessage = ((StoryVideoCoverCellLogic) aLambdaS1S0411000_13.l3).getCurrentMessage();
        StoryVideoCoverCellLogic storyVideoCoverCellLogic = (StoryVideoCoverCellLogic) aLambdaS1S0411000_13.l3;
        return new StoryVideoCoverState(currentMessage, storyVideoCoverCellLogic.content, aLambdaS1S0411000_13.z4, (Pair) aLambdaS1S0411000_13.l0, null, null, Boolean.TRUE, (Drawable) aLambdaS1S0411000_13.l1, aLambdaS1S0411000_13.i5, storyVideoCoverCellLogic.contentClickListener, storyVideoCoverCellLogic.attachReportListener, (C0MZH) aLambdaS1S0411000_13.l2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0411000_13 aLambdaS1S0411000_13, Object obj) {
        StoryVideoCoverState setState = (StoryVideoCoverState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Message currentMessage = ((StoryVideoCoverCellLogic) aLambdaS1S0411000_13.l3).getCurrentMessage();
        StoryVideoCoverCellLogic storyVideoCoverCellLogic = (StoryVideoCoverCellLogic) aLambdaS1S0411000_13.l3;
        StoryVideoContent storyVideoContent = storyVideoCoverCellLogic.content;
        boolean z = aLambdaS1S0411000_13.z4;
        Pair pair = (Pair) aLambdaS1S0411000_13.l0;
        C0MXR<? extends BaseContent> splitData = storyVideoCoverCellLogic.getSplitData();
        Intrinsics.checkNotNull(splitData, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.StoryVideoData");
        List<C1746200vQt> listLJIIJJI = ((C577040MdP) splitData).LJIIJJI();
        C1746200vQt c1746200vQt = null;
        if (listLJIIJJI != null) {
            Iterator<T> it = listLJIIJJI.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((C1746200vQt) next).LJII, LiveAudienceAvatarConfig.DEFAULT)) {
                    c1746200vQt = next;
                    break;
                }
            }
            c1746200vQt = c1746200vQt;
        }
        Boolean bool = Boolean.TRUE;
        Drawable drawable = (Drawable) aLambdaS1S0411000_13.l1;
        int i = aLambdaS1S0411000_13.i5;
        StoryVideoCoverCellLogic storyVideoCoverCellLogic2 = (StoryVideoCoverCellLogic) aLambdaS1S0411000_13.l3;
        return new StoryVideoCoverState(currentMessage, storyVideoContent, z, pair, c1746200vQt, bool, bool, drawable, i, storyVideoCoverCellLogic2.contentClickListener, storyVideoCoverCellLogic2.attachReportListener, (C0MZH) aLambdaS1S0411000_13.l2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S0411000_13 aLambdaS1S0411000_13, Object obj) {
        StoryVideoCoverState setState = (StoryVideoCoverState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Message currentMessage = ((StoryVideoCoverCellLogic) aLambdaS1S0411000_13.l3).getCurrentMessage();
        StoryVideoCoverCellLogic storyVideoCoverCellLogic = (StoryVideoCoverCellLogic) aLambdaS1S0411000_13.l3;
        StoryVideoContent storyVideoContent = storyVideoCoverCellLogic.content;
        boolean z = aLambdaS1S0411000_13.z4;
        Pair pair = (Pair) aLambdaS1S0411000_13.l0;
        C0MXR<? extends BaseContent> splitData = storyVideoCoverCellLogic.getSplitData();
        Intrinsics.checkNotNull(splitData, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.StoryVideoData");
        List<C1746200vQt> listLJIIJJI = ((C577040MdP) splitData).LJIIJJI();
        C1746200vQt c1746200vQt = null;
        if (listLJIIJJI != null) {
            Iterator<T> it = listLJIIJJI.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((C1746200vQt) next).LJII, LiveAudienceAvatarConfig.DEFAULT)) {
                    c1746200vQt = next;
                    break;
                }
            }
            c1746200vQt = c1746200vQt;
        }
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = Boolean.TRUE;
        Drawable drawable = (Drawable) aLambdaS1S0411000_13.l1;
        int i = aLambdaS1S0411000_13.i5;
        StoryVideoCoverCellLogic storyVideoCoverCellLogic2 = (StoryVideoCoverCellLogic) aLambdaS1S0411000_13.l3;
        return new StoryVideoCoverState(currentMessage, storyVideoContent, z, pair, c1746200vQt, bool, bool2, drawable, i, storyVideoCoverCellLogic2.contentClickListener, storyVideoCoverCellLogic2.attachReportListener, (C0MZH) aLambdaS1S0411000_13.l2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1S0411000_13 aLambdaS1S0411000_13, Object obj) {
        StoryVideoCoverState setState = (StoryVideoCoverState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Message currentMessage = ((StoryVideoCoverCellLogic) aLambdaS1S0411000_13.l3).getCurrentMessage();
        StoryVideoCoverCellLogic storyVideoCoverCellLogic = (StoryVideoCoverCellLogic) aLambdaS1S0411000_13.l3;
        StoryVideoContent storyVideoContent = storyVideoCoverCellLogic.content;
        boolean z = aLambdaS1S0411000_13.z4;
        Pair pair = (Pair) aLambdaS1S0411000_13.l0;
        C0MXR<? extends BaseContent> splitData = storyVideoCoverCellLogic.getSplitData();
        Intrinsics.checkNotNull(splitData, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.StoryVideoData");
        List<C1746200vQt> listLJIIJJI = ((C577040MdP) splitData).LJIIJJI();
        C1746200vQt c1746200vQt = null;
        if (listLJIIJJI != null) {
            Iterator<T> it = listLJIIJJI.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((C1746200vQt) next).LJII, LiveAudienceAvatarConfig.DEFAULT)) {
                    c1746200vQt = next;
                    break;
                }
            }
            c1746200vQt = c1746200vQt;
        }
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = Boolean.TRUE;
        Drawable drawable = (Drawable) aLambdaS1S0411000_13.l1;
        int i = aLambdaS1S0411000_13.i5;
        StoryVideoCoverCellLogic storyVideoCoverCellLogic2 = (StoryVideoCoverCellLogic) aLambdaS1S0411000_13.l3;
        return new StoryVideoCoverState(currentMessage, storyVideoContent, z, pair, c1746200vQt, bool, bool2, drawable, i, storyVideoCoverCellLogic2.contentClickListener, storyVideoCoverCellLogic2.attachReportListener, (C0MZH) aLambdaS1S0411000_13.l2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S0411000_13(StoryVideoCoverCellLogic storyVideoCoverCellLogic, StoryVideoCoverCellLogic storyVideoCoverCellLogic2, boolean z, Pair<Integer, Integer> pair, Drawable drawable, int i, C0MZH c0mzh) {
        super(1);
        this.$t = c0mzh;
        this.l3 = storyVideoCoverCellLogic;
        this.z4 = storyVideoCoverCellLogic2;
        this.l0 = z;
        this.l1 = pair;
        this.i5 = drawable;
        this.l2 = i;
    }
}
