package kotlin.jvm.internal;

import X.C0MZL;
import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.StoryMediaSireCell;
import com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.OpenShootTogetherCardDetailDialog;
import com.ss.android.ugc.aweme.im.sdk.chat.view.IMNewShootTogetherDetailDialog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes6.dex */
public class ALambdaS23S1500000_13 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS23S1500000_13 aLambdaS23S1500000_13, Object obj, Object obj2) {
        Triple<AiPortraitModelStruct, AiProfileModelResponse, AiPortraitModelListResponse> cacheResponseTriple;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Function0<Unit> callback = (Function0) obj2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        OpenShootTogetherCardDetailDialog openShootTogetherCardDetailDialog = (OpenShootTogetherCardDetailDialog) aLambdaS23S1500000_13.l5;
        Context context = (Context) aLambdaS23S1500000_13.l1;
        Message message = (Message) aLambdaS23S1500000_13.l4;
        NewShootTogetherContent newShootTogetherContent = (NewShootTogetherContent) aLambdaS23S1500000_13.l3;
        String str = aLambdaS23S1500000_13.s0;
        IMNewShootTogetherDetailDialog iMNewShootTogetherDetailDialog = (IMNewShootTogetherDetailDialog) ((Ref.ObjectRef) aLambdaS23S1500000_13.l2).element;
        if (iMNewShootTogetherDetailDialog != null) {
            cacheResponseTriple = iMNewShootTogetherDetailDialog.getCacheResponseTriple();
        } else {
            cacheResponseTriple = null;
        }
        openShootTogetherCardDetailDialog.joinShoot(context, message, newShootTogetherContent, callback, zBooleanValue, str, cacheResponseTriple);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS23S1500000_13 aLambdaS23S1500000_13, Object obj, Object obj2) {
        boolean z;
        long jLongValue = ((Number) obj).longValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        if (jLongValue == ((RefMsgHint) aLambdaS23S1500000_13.l2).getRefMsgId() && !zBooleanValue) {
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("引用消息查询到对应消息后 重新bind msgid = ");
            sb.append(((Message) aLambdaS23S1500000_13.l1).getMsgId());
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
            z = false;
        } else {
            z = true;
        }
        StoryMediaSireCell storyMediaSireCell = (StoryMediaSireCell) aLambdaS23S1500000_13.l5;
        if (z != storyMediaSireCell.o) {
            storyMediaSireCell.o = z;
            C0MZL c0mzl = (C0MZL) aLambdaS23S1500000_13.l4;
            c0mzl.LJFF = z;
            storyMediaSireCell.LJIJJLI(c0mzl, aLambdaS23S1500000_13.s0, (Pair) aLambdaS23S1500000_13.l3, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS23S1500000_13(OpenShootTogetherCardDetailDialog openShootTogetherCardDetailDialog, OpenShootTogetherCardDetailDialog openShootTogetherCardDetailDialog2, Context context, Message message, NewShootTogetherContent newShootTogetherContent, String str, Ref.ObjectRef<IMNewShootTogetherDetailDialog> objectRef) {
        super(2);
        this.$t = objectRef;
        this.l5 = openShootTogetherCardDetailDialog;
        this.l1 = openShootTogetherCardDetailDialog2;
        this.l4 = context;
        this.l3 = message;
        this.s0 = newShootTogetherContent;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS23S1500000_13(RefMsgHint refMsgHint, RefMsgHint refMsgHint2, Message message, StoryMediaSireCell storyMediaSireCell, C0MZL c0mzl, String str, Pair<Integer, Integer> pair) {
        super(2);
        this.$t = pair;
        this.l2 = refMsgHint;
        this.l1 = refMsgHint2;
        this.l5 = message;
        this.l4 = storyMediaSireCell;
        this.s0 = c0mzl;
        this.l3 = str;
    }
}
