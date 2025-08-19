package kotlin.jvm.internal;

import X.C0F8F;
import X.C0FLS;
import androidx.compose.ui.semantics.SemanticsProperties;
import com.bytedance.dux.searchbar.DuxSearchBar;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;

/* loaded from: classes54.dex */
public class ALambdaS59S1000000_8 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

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
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS59S1000000_8(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS59S1000000_8 aLambdaS59S1000000_8, Object obj) {
        DuxSearchBar.Config updateSearchBarConfig = (DuxSearchBar.Config) obj;
        Intrinsics.checkNotNullParameter(updateSearchBarConfig, "$this$updateSearchBarConfig");
        updateSearchBarConfig.LJIILIIL = aLambdaS59S1000000_8.s0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS59S1000000_8 aLambdaS59S1000000_8, Object obj) {
        C0F8F c0f8f = (C0F8F) obj;
        String str = aLambdaS59S1000000_8.s0;
        KProperty<Object>[] kPropertyArr = C0FLS.LIZ;
        c0f8f.LIZ(SemanticsProperties.LIZIZ, CollectionsKt__CollectionsJVMKt.listOf(str));
        C0FLS.LIZJ(c0f8f, 5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS59S1000000_8 aLambdaS59S1000000_8, Object obj) {
        String str = aLambdaS59S1000000_8.s0;
        KProperty<Object>[] kPropertyArr = C0FLS.LIZ;
        ((C0F8F) obj).LIZ(SemanticsProperties.LIZIZ, CollectionsKt__CollectionsJVMKt.listOf(str));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS59S1000000_8 aLambdaS59S1000000_8, Object obj) {
        Conversation it = (Conversation) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(aLambdaS59S1000000_8.s0, it.getConversationId()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS59S1000000_8 aLambdaS59S1000000_8, Object obj) {
        if (Intrinsics.areEqual(aLambdaS59S1000000_8.s0, AccountProxyService.userService().getCurUserId())) {
            return Unit.INSTANCE;
        }
        RelationLog.i("friend_list_log", "error: uid change after familiar_list resp");
        throw new RuntimeException("error: uid change after familiar_list resp");
    }
}
