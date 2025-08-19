package kotlin.jvm.internal;

import X.C1439060nRV;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.model.api.GroupInfo;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvGroupViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes51.dex */
public class ALambdaS87S1200000_5 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS87S1200000_5 aLambdaS87S1200000_5, Object obj) {
        GroupInfo groupInfo = (GroupInfo) obj;
        if (groupInfo != null) {
            KtvGroupViewModel ktvGroupViewModel = (KtvGroupViewModel) aLambdaS87S1200000_5.l2;
            Context context = (Context) aLambdaS87S1200000_5.l1;
            String str = aLambdaS87S1200000_5.s0;
            String strValueOf = String.valueOf(groupInfo.getId());
            ktvGroupViewModel.getClass();
            KtvGroupViewModel.dl1(context, strValueOf, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS87S1200000_5 aLambdaS87S1200000_5, Object obj) {
        ((C1439060nRV) aLambdaS87S1200000_5.l2).getClass();
        C1439060nRV.LIZ("error");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("metadata error = ");
        sb.append(aLambdaS87S1200000_5.s0);
        sb.append(' ');
        sb.append((Throwable) obj);
        ALogger.e("FileMetadataUtils", StringBuilderCache.release(sb));
        ((Function2) aLambdaS87S1200000_5.l1).invoke(aLambdaS87S1200000_5.s0, Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS87S1200000_5 aLambdaS87S1200000_5, Object obj) {
        String str = (String) obj;
        if (str != null) {
            KtvGroupViewModel ktvGroupViewModel = (KtvGroupViewModel) aLambdaS87S1200000_5.l2;
            Context context = (Context) aLambdaS87S1200000_5.l1;
            String str2 = aLambdaS87S1200000_5.s0;
            ktvGroupViewModel.getClass();
            KtvGroupViewModel.dl1(context, str, str2);
            KtvLoggerHelper.LJJJJLI("livesdk_ktv_friends_group_create_success", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("page", str2)));
            UtilityKotlinExtentionsKt.LJIIZILJ(800L, false, false, AFLambdaS301S0000000_5.get$arr$(1154));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS87S1200000_5 aLambdaS87S1200000_5, Object obj) {
        boolean z;
        String str = (String) obj;
        Intrinsics.checkNotNull(str);
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("metadata success = ");
            sb.append(str);
            ALogger.i("FileMetadataUtils", StringBuilderCache.release(sb));
            ((C1439060nRV) aLambdaS87S1200000_5.l2).getClass();
            C1439060nRV.LIZ("success");
            ((Function2) aLambdaS87S1200000_5.l1).invoke(str, Boolean.TRUE);
        } else {
            ((C1439060nRV) aLambdaS87S1200000_5.l2).getClass();
            C1439060nRV.LIZ("none");
            ALogger.i("FileMetadataUtils", "no metadata");
            ((Function2) aLambdaS87S1200000_5.l1).invoke(aLambdaS87S1200000_5.s0, Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS87S1200000_5(KtvGroupViewModel ktvGroupViewModel, Context context, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = ktvGroupViewModel;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS87S1200000_5(C1439060nRV c1439060nRV, C1439060nRV c1439060nRV2, Function2<? super String, ? super Boolean, Unit> function2, String str) {
        super(1);
        this.$t = str;
        this.l2 = c1439060nRV;
        this.l1 = c1439060nRV2;
        this.s0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS87S1200000_5(C1439060nRV c1439060nRV, C1439060nRV c1439060nRV2, String str, Function2<? super String, ? super Boolean, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l2 = c1439060nRV;
        this.s0 = c1439060nRV2;
        this.l1 = str;
    }
}
