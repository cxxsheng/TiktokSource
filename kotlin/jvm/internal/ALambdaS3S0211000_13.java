package kotlin.jvm.internal;

import X.C0MZH;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains.GroupChainsTextCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains.GroupChainsTextState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.StoryVideoCoverCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.StoryVideoCoverState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupChainsContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public class ALambdaS3S0211000_13 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S0211000_13 aLambdaS3S0211000_13, Object obj) {
        GroupChainsTextState setState = (GroupChainsTextState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new GroupChainsTextState(((GroupChainsTextCellLogic) aLambdaS3S0211000_13.l1).getCurrentMessage(), (GroupChainsContent) ((GroupChainsTextCellLogic) aLambdaS3S0211000_13.l1).getSplitData().LIZIZ, (CharSequence) aLambdaS3S0211000_13.l0, aLambdaS3S0211000_13.i3, ((GroupChainsTextCellLogic) aLambdaS3S0211000_13.l1).getCurrentMessage().isSelf(), aLambdaS3S0211000_13.z2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S0211000_13 aLambdaS3S0211000_13, Object obj) {
        StoryVideoCoverState setState = (StoryVideoCoverState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Message currentMessage = ((StoryVideoCoverCellLogic) aLambdaS3S0211000_13.l1).getCurrentMessage();
        StoryVideoCoverCellLogic storyVideoCoverCellLogic = (StoryVideoCoverCellLogic) aLambdaS3S0211000_13.l1;
        StoryVideoContent storyVideoContent = storyVideoCoverCellLogic.content;
        boolean z = aLambdaS3S0211000_13.z2;
        Boolean bool = Boolean.FALSE;
        Drawable drawable = ContextCompat.getDrawable(storyVideoCoverCellLogic.getContext(), R.drawable.im_ic_story_unplayable);
        int i = aLambdaS3S0211000_13.i3;
        StoryVideoCoverCellLogic storyVideoCoverCellLogic2 = (StoryVideoCoverCellLogic) aLambdaS3S0211000_13.l1;
        return new StoryVideoCoverState(currentMessage, storyVideoContent, z, null, null, null, bool, drawable, i, storyVideoCoverCellLogic2.contentClickListener, storyVideoCoverCellLogic2.attachReportListener, (C0MZH) aLambdaS3S0211000_13.l0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0211000_13(StoryVideoCoverCellLogic storyVideoCoverCellLogic, boolean z, int i, C0MZH c0mzh, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = storyVideoCoverCellLogic;
        this.z2 = z;
        this.i3 = i;
        this.l0 = c0mzh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0211000_13(GroupChainsTextCellLogic groupChainsTextCellLogic, CharSequence charSequence, int i, boolean z, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = groupChainsTextCellLogic;
        this.l0 = charSequence;
        this.i3 = i;
        this.z2 = z;
    }
}
