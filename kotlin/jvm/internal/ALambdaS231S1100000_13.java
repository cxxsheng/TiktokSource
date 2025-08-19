package kotlin.jvm.internal;

import X.C0MK6;
import X.C559020LpR;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.bytedance.im.core.model.Message;
import com.im.infra.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.homepage.touch.MFMsgReachComponent;
import com.ss.android.ugc.aweme.homepage.touch.MFMsgReachComponent$accountChangedListener$1$onUserLoginOrLogout$1$1;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachHandlerRecord;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.newshoottogether.NewShootTogetherCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes6.dex */
public class ALambdaS231S1100000_13 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS231S1100000_13(MFMsgReachComponent mFMsgReachComponent, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = mFMsgReachComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS231S1100000_13(NewShootTogetherCellUI newShootTogetherCellUI, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = newShootTogetherCellUI;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS231S1100000_13 aLambdaS231S1100000_13, Object obj, Object obj2) {
        String tabId = (String) obj;
        MsgReachHandlerRecord record = (MsgReachHandlerRecord) obj2;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(record, "record");
        LifecycleCoroutineScope lifecycleCoroutineScopeLLI = ((MFMsgReachComponent) aLambdaS231S1100000_13.l1).LLI();
        if (lifecycleCoroutineScopeLLI != null) {
            lifecycleCoroutineScopeLLI.launchWhenCreated(new MFMsgReachComponent$accountChangedListener$1$onUserLoginOrLogout$1$1(record, aLambdaS231S1100000_13.s0, null));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS231S1100000_13 aLambdaS231S1100000_13, Object obj, Object obj2) {
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (!NoDoubleClickUtils.isDoubleClick(it)) {
            C559020LpR.LJFF("new_year_group_ai_photo_maya_message_card");
            NewShootTogetherCellUI newShootTogetherCellUI = (NewShootTogetherCellUI) aLambdaS231S1100000_13.l1;
            C0MK6 c0mk6 = newShootTogetherCellUI.itemData;
            Intrinsics.checkNotNull(c0mk6);
            Message message = c0mk6.LIZ;
            C0MK6 c0mk62 = ((NewShootTogetherCellUI) aLambdaS231S1100000_13.l1).itemData;
            Intrinsics.checkNotNull(c0mk62);
            NewShootTogetherContent newShootTogetherContent = (NewShootTogetherContent) c0mk62.LIZIZ;
            View view = ((NewShootTogetherCellUI) aLambdaS231S1100000_13.l1).mainContentView;
            Intrinsics.checkNotNull(view);
            newShootTogetherCellUI.invokeClickListener(message, newShootTogetherContent, view, new ALambdaS189S1100000_13((NewShootTogetherCellUI) aLambdaS231S1100000_13.l1, aLambdaS231S1100000_13.s0, 8));
        }
        return Unit.INSTANCE;
    }
}
