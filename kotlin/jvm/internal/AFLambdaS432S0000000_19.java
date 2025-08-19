package kotlin.jvm.internal;

import X.C197347123a;
import X.C780340UcX;
import X.InterfaceC792730UwW;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.dynamic.LiveDynamicPageFetchType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.io.OnErrorAction;
import kotlin.jvm.functions.Function2;

/* loaded from: classes13.dex */
public class AFLambdaS432S0000000_19 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(19);
    public final int $t;

    public static AFLambdaS432S0000000_19 get$arr$(int i) {
        AFLambdaS432S0000000_19 aFLambdaS432S0000000_19 = (AFLambdaS432S0000000_19) arr$.get(i);
        if (aFLambdaS432S0000000_19 != null) {
            return aFLambdaS432S0000000_19;
        }
        arr$.compareAndSet(i, null, new AFLambdaS432S0000000_19(i));
        return (AFLambdaS432S0000000_19) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS432S0000000_19(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS432S0000000_19 aFLambdaS432S0000000_19, Object obj, Object obj2) {
        LiveDynamicPageFetchType type = (LiveDynamicPageFetchType) obj;
        Intrinsics.checkNotNullParameter(type, "type");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS432S0000000_19 aFLambdaS432S0000000_19, Object obj, Object obj2) {
        LiveDynamicPageFetchType type = (LiveDynamicPageFetchType) obj;
        Intrinsics.checkNotNullParameter(type, "type");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS432S0000000_19 aFLambdaS432S0000000_19, Object obj, Object obj2) {
        Boolean b1 = (Boolean) obj;
        Boolean b2 = (Boolean) obj2;
        Intrinsics.checkNotNullParameter(b1, "b1");
        Intrinsics.checkNotNullParameter(b2, "b2");
        return b1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS432S0000000_19 aFLambdaS432S0000000_19, Object obj, Object obj2) {
        Boolean b1 = (Boolean) obj;
        Boolean b2 = (Boolean) obj2;
        Intrinsics.checkNotNullParameter(b1, "b1");
        Intrinsics.checkNotNullParameter(b2, "b2");
        return b1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS432S0000000_19 aFLambdaS432S0000000_19, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((MotionEvent) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((MotionEvent) obj2, "<unused var>");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS432S0000000_19 aFLambdaS432S0000000_19, Object obj, Object obj2) {
        ((Number) obj).longValue();
        ((Number) obj2).intValue();
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS432S0000000_19 aFLambdaS432S0000000_19, Object obj, Object obj2) {
        LiveDynamicPageFetchType type = (LiveDynamicPageFetchType) obj;
        Intrinsics.checkNotNullParameter(type, "type");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS432S0000000_19 aFLambdaS432S0000000_19, Object obj, Object obj2) {
        LiveDynamicPageFetchType type = (LiveDynamicPageFetchType) obj;
        Intrinsics.checkNotNullParameter(type, "type");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS432S0000000_19 aFLambdaS432S0000000_19, Object obj, Object obj2) {
        LiveDynamicPageFetchType type = (LiveDynamicPageFetchType) obj;
        Intrinsics.checkNotNullParameter(type, "type");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS432S0000000_19 aFLambdaS432S0000000_19, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        AccountMobHelper.LJIIJ("delete_second_mobile", "cancel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS432S0000000_19 aFLambdaS432S0000000_19, Object obj, Object obj2) {
        Object obj3 = (QUIModule) obj;
        Object obj4 = (QUIModule) obj2;
        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.quick.uimodule.IFeedPriorityModule");
        int iPriority = ((InterfaceC792730UwW) obj4).priority();
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.quick.uimodule.IFeedPriorityModule");
        return Integer.valueOf(iPriority - ((InterfaceC792730UwW) obj3).priority());
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS432S0000000_19 aFLambdaS432S0000000_19, Object obj, Object obj2) {
        C780340UcX index = (C780340UcX) obj;
        Integer state = (Integer) obj2;
        Intrinsics.checkNotNullParameter(index, "index");
        Intrinsics.checkNotNullParameter(state, "state");
        return TuplesKt.to(index, state);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS432S0000000_19 aFLambdaS432S0000000_19, Object obj, Object obj2) {
        Bitmap b1 = (Bitmap) obj;
        Bitmap b2 = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(b1, "b1");
        Intrinsics.checkNotNullParameter(b2, "b2");
        return new Pair(b1, b2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS432S0000000_19 aFLambdaS432S0000000_19, Object obj, Object obj2) {
        File noName_0 = (File) obj;
        IOException noName_1 = (IOException) obj2;
        Intrinsics.checkNotNullParameter(noName_0, "$noName_0");
        Intrinsics.checkNotNullParameter(noName_1, "$noName_1");
        return OnErrorAction.SKIP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS432S0000000_19 aFLambdaS432S0000000_19, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        AccountMobHelper.LJIIJ("bind_normal_mobile", "cancel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS432S0000000_19 aFLambdaS432S0000000_19, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        AccountMobHelper.LJIIJ("delete_second_mobile", "cancel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS432S0000000_19 aFLambdaS432S0000000_19, Object obj, Object obj2) {
        boolean z;
        Boolean b1 = (Boolean) obj;
        Boolean b2 = (Boolean) obj2;
        Intrinsics.checkNotNullParameter(b1, "b1");
        Intrinsics.checkNotNullParameter(b2, "b2");
        if (b1.booleanValue() && b2.booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS432S0000000_19 aFLambdaS432S0000000_19, Object obj, Object obj2) {
        List allList = (List) obj;
        List favList = (List) obj2;
        Intrinsics.checkNotNullParameter(allList, "allList");
        Intrinsics.checkNotNullParameter(favList, "favList");
        ArrayList arrayList = new ArrayList();
        if (!allList.isEmpty()) {
            arrayList.addAll(allList);
        }
        if (!favList.isEmpty()) {
            arrayList.addAll(favList);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS432S0000000_19 aFLambdaS432S0000000_19, Object obj, Object obj2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendMsgToSDK, result: success = ");
        sb.append((Boolean) obj);
        sb.append(", msgId = ");
        sb.append((String) obj2);
        C197347123a.LIZLLL("CGDouyinLoginProvider", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }
}
