package kotlin.jvm.internal;

import X.C1724700usD;
import X.C1754270vdu;
import X.C569790MGg;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.internal.ILegacyService;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.newshoottogether.NewShootTogetherCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.NewShootTogetherHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.view.IMNewShootTogetherDetailDialog;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.service.IExternalSTService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes6.dex */
public class ALambdaS142S1200000_13 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS142S1200000_13 aLambdaS142S1200000_13) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((Trigger) aLambdaS142S1200000_13.l2).getTag());
        sb.append(" is blocked because its blacklist trigger ");
        sb.append(((Trigger) aLambdaS142S1200000_13.l1).getTag());
        sb.append(" is running or blocked. The blacklist contains ");
        sb.append(aLambdaS142S1200000_13.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS142S1200000_13 aLambdaS142S1200000_13) {
        FragmentActivity fragmentActivity;
        Conversation conversation = (Conversation) aLambdaS142S1200000_13.l2;
        if (conversation != null) {
            Context context = (Context) aLambdaS142S1200000_13.l1;
            String str = aLambdaS142S1200000_13.s0;
            if (ConversationExtKt.LJI(context, conversation)) {
                ILegacyService iLegacyServiceLJFF = C1754270vdu.LJFF();
                FragmentManager supportFragmentManager = null;
                if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                    supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                }
                iLegacyServiceLJFF.LJJI(supportFragmentManager, conversation, true, str);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [T, com.ss.android.ugc.aweme.im.sdk.chat.view.IMNewShootTogetherDetailDialog] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS142S1200000_13 aLambdaS142S1200000_13) {
        FragmentActivity fragmentActivity;
        C1724700usD.LJIIL(((NewShootTogetherCellUI) aLambdaS142S1200000_13.l2).getCurrentMessage());
        Context context = ((NewShootTogetherCellUI) aLambdaS142S1200000_13.l2).getItemView().getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            Message currentMessage = ((NewShootTogetherCellUI) aLambdaS142S1200000_13.l2).getCurrentMessage();
            NewShootTogetherCellUI newShootTogetherCellUI = (NewShootTogetherCellUI) aLambdaS142S1200000_13.l2;
            IExternalSTService.AIPhotoDetailParticipateParams aIPhotoDetailParticipateParamsLIZ = NewShootTogetherHelper.LIZ(fragmentActivity, currentMessage, newShootTogetherCellUI.content, "chat", "click_group_photo_card", new ALambdaS844S0100000_13(newShootTogetherCellUI, 544), new ALambdaS182S1200000_13((NewShootTogetherCellUI) aLambdaS142S1200000_13.l2, (NewShootTogetherCellUI) aLambdaS142S1200000_13.s0, (String) aLambdaS142S1200000_13.l1, (Ref.ObjectRef<IMNewShootTogetherDetailDialog>) 0), new ALambdaS844S0100000_13((NewShootTogetherCellUI) aLambdaS142S1200000_13.l2, 545), null);
            if (aIPhotoDetailParticipateParamsLIZ != null) {
                Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS142S1200000_13.l1;
                IMNewShootTogetherDetailDialog.Companion.getClass();
                objectRef.element = C569790MGg.LIZ(fragmentActivity, aIPhotoDetailParticipateParamsLIZ);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1200000_13(Conversation conversation, Context context, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = conversation;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1200000_13(Trigger trigger, Trigger trigger2, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = trigger;
        this.l1 = trigger2;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS142S1200000_13(NewShootTogetherCellUI newShootTogetherCellUI, NewShootTogetherCellUI newShootTogetherCellUI2, Ref.ObjectRef<IMNewShootTogetherDetailDialog> objectRef, String str) {
        super(0);
        this.$t = str;
        this.l2 = newShootTogetherCellUI;
        this.l1 = newShootTogetherCellUI2;
        this.s0 = objectRef;
    }
}
