package kotlin.jvm.internal;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.adapter.DownloadedAdapter;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.adapter.DownloadingAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes23.dex */
public class ALambdaS138S0201000_2 extends Lambda implements Function2 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS138S0201000_2 aLambdaS138S0201000_2, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((DownloadedAdapter) aLambdaS138S0201000_2.l1).LLLLZIL(aLambdaS138S0201000_2.i2);
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        Context context = ((View) aLambdaS138S0201000_2.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DuxToastV2.makeShowSystemToast$default(duxToastV2, context, "已删除缓存视频", null, null, 0, false, null, false, 252, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS138S0201000_2 aLambdaS138S0201000_2, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((DownloadedAdapter) aLambdaS138S0201000_2.l1).notifyItemChanged(aLambdaS138S0201000_2.i2);
        Function0 function0 = (Function0) aLambdaS138S0201000_2.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS138S0201000_2 aLambdaS138S0201000_2, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((DownloadedAdapter) aLambdaS138S0201000_2.l1).notifyItemChanged(aLambdaS138S0201000_2.i2);
        Function0 function0 = (Function0) aLambdaS138S0201000_2.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS138S0201000_2 aLambdaS138S0201000_2, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((DownloadingAdapter) aLambdaS138S0201000_2.l1).notifyItemChanged(aLambdaS138S0201000_2.i2);
        Function0 function0 = (Function0) aLambdaS138S0201000_2.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS138S0201000_2(DownloadedAdapter downloadedAdapter, DownloadedAdapter downloadedAdapter2, int i, Function0<Unit> function0) {
        super(2);
        this.$t = function0;
        this.l1 = downloadedAdapter;
        this.i2 = downloadedAdapter2;
        this.l0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S0201000_2(DownloadedAdapter downloadedAdapter, int i, View view, int i2) {
        super(2);
        this.$t = i2;
        this.l1 = downloadedAdapter;
        this.i2 = i;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS138S0201000_2(DownloadingAdapter downloadingAdapter, DownloadingAdapter downloadingAdapter2, int i, Function0<Unit> function0) {
        super(2);
        this.$t = function0;
        this.l1 = downloadingAdapter;
        this.i2 = downloadingAdapter2;
        this.l0 = i;
    }
}
