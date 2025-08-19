package kotlin.jvm.internal;

import X.C0ZHL;
import X.C1055130dSG;
import X.C1055180dSL;
import android.content.DialogInterface;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.input.ContentModelTAG;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.ui.CommentDuxComponent;
import com.ss.android.ugc.aweme.discover.discuss.module.AbstractCommentBottomBarModule;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes18.dex */
public class ALambdaS187S1200000_24 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS187S1200000_24 aLambdaS187S1200000_24, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((Function0) aLambdaS187S1200000_24.l2).invoke();
        CommentDuxComponent.LJ((C1055130dSG) aLambdaS187S1200000_24.l1, aLambdaS187S1200000_24.s0, "confirm");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS187S1200000_24 aLambdaS187S1200000_24, Object obj, Object obj2) {
        InputContent inputContentZN;
        if (SettingsManager.getInstance().getIntValue("hashtag_on_keyboard_show_settings", 0) == 1 && ((AbstractCommentBottomBarModule) aLambdaS187S1200000_24.l2).N0()) {
            CommentService.LIZ.getClass();
            C1055180dSL c1055180dSLLJLL = CommentServiceImpl.LLLL().LJLL(((C0ZHL) aLambdaS187S1200000_24.l1).LIZJ, ContentModelTAG.DEFAULT);
            AbstractCommentBottomBarModule abstractCommentBottomBarModule = (AbstractCommentBottomBarModule) aLambdaS187S1200000_24.l2;
            if (c1055180dSLLJLL != null) {
                inputContentZN = c1055180dSLLJLL.ZN(aLambdaS187S1200000_24.s0, null, true);
            } else {
                inputContentZN = null;
            }
            abstractCommentBottomBarModule.k = inputContentZN;
            if (c1055180dSLLJLL != null) {
                c1055180dSLLJLL.Zk1(aLambdaS187S1200000_24.s0, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS187S1200000_24(AbstractCommentBottomBarModule abstractCommentBottomBarModule, C0ZHL c0zhl, String str, int i) {
        super(2);
        this.$t = i;
        this.l2 = abstractCommentBottomBarModule;
        this.l1 = c0zhl;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS187S1200000_24(Function0 function0, Function0<Unit> function02, C1055130dSG c1055130dSG, String str) {
        super(2);
        this.$t = str;
        this.l2 = function0;
        this.l1 = function02;
        this.s0 = c1055130dSG;
    }
}
