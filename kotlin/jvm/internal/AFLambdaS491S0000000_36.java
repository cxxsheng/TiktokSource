package kotlin.jvm.internal;

import X.AbstractC1840860xtZ;
import X.C1838840xqJ;
import X.C1839930xs4;
import X.C1840930xtg;
import X.C1859870yOE;
import X.InterfaceC1838970xqW;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.picker.ChainAction;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes31.dex */
public class AFLambdaS491S0000000_36 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(4);
    public final int $t;

    public static AFLambdaS491S0000000_36 get$arr$(int i) {
        AFLambdaS491S0000000_36 aFLambdaS491S0000000_36 = (AFLambdaS491S0000000_36) arr$.get(i);
        if (aFLambdaS491S0000000_36 != null) {
            return aFLambdaS491S0000000_36;
        }
        arr$.compareAndSet(i, null, new AFLambdaS491S0000000_36(i));
        return (AFLambdaS491S0000000_36) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS491S0000000_36(int i) {
        super(3);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS491S0000000_36 aFLambdaS491S0000000_36, Object obj, Object obj2, Object obj3) {
        IMConversation iMConversation;
        IMContact imContact = (IMContact) obj;
        Intrinsics.checkNotNullParameter(imContact, "imContact");
        if (!(imContact instanceof IMConversation) || (iMConversation = (IMConversation) imContact) == null) {
            return null;
        }
        return iMConversation.getGroupLimitDetail();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS491S0000000_36 aFLambdaS491S0000000_36, Object obj, Object obj2, Object obj3) {
        List items = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(items, "items");
        return new Triple(items, Boolean.valueOf(zBooleanValue), (C1859870yOE) obj3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS491S0000000_36 aFLambdaS491S0000000_36, Object obj, Object obj2, Object obj3) {
        Context context = (Context) obj;
        AbstractC1840860xtZ clickTitleType = (AbstractC1840860xtZ) obj2;
        InterfaceC1838970xqW interfaceC1838970xqW = (InterfaceC1838970xqW) obj3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clickTitleType, "clickTitleType");
        if (clickTitleType instanceof C1840930xtg) {
            C1838840xqJ.LIZIZ.LJI().LJ(context, interfaceC1838970xqW);
            C1839930xs4.LIZJ("click", interfaceC1838970xqW);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS491S0000000_36 aFLambdaS491S0000000_36, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        ChainAction chainAction = (ChainAction) obj2;
        if (!((Boolean) obj3).booleanValue()) {
            IMModuleTag iMModuleTag = IMModuleTag.CREATE_GROUP_SHARE_QR_CODE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ActionChain中断: [index=");
            sb.append(iIntValue);
            sb.append(", action=");
            sb.append(chainAction);
            sb.append(']');
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }
}
