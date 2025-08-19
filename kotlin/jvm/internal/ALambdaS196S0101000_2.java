package kotlin.jvm.internal;

import X.C1501005nR;
import android.content.DialogInterface;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.adapter.DownloadingAdapter;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes23.dex */
public class ALambdaS196S0101000_2 extends Lambda implements Function2 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS196S0101000_2(Function1 function1, Function1<? super Integer, Unit> function12, int i) {
        super(2);
        this.$t = i;
        this.l0 = function1;
        this.i1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS196S0101000_2(DownloadingAdapter downloadingAdapter, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = downloadingAdapter;
        this.i1 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS196S0101000_2 aLambdaS196S0101000_2, Object obj, Object obj2) {
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((Function1) aLambdaS196S0101000_2.l0).invoke(Integer.valueOf(aLambdaS196S0101000_2.i1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS196S0101000_2 aLambdaS196S0101000_2, Object obj, Object obj2) {
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((Function1) aLambdaS196S0101000_2.l0).invoke(Integer.valueOf(aLambdaS196S0101000_2.i1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS196S0101000_2 aLambdaS196S0101000_2, Object obj, Object obj2) {
        NextLiveData<Integer> nextLiveData;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        DownloadingAdapter downloadingAdapter = (DownloadingAdapter) aLambdaS196S0101000_2.l0;
        int i = aLambdaS196S0101000_2.i1;
        if (i >= 0) {
            if (i < downloadingAdapter.mItems.size()) {
                Aweme aweme = (Aweme) downloadingAdapter.mItems.remove(i);
                downloadingAdapter.notifyItemRemoved(i);
                OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
                Intrinsics.checkNotNull(aweme);
                OfflineActiveDownloadManager.LJJIIJZLJL(aweme, false);
                C1501005nR c1501005nR = (C1501005nR) downloadingAdapter.y.getValue();
                if (c1501005nR != null && (nextLiveData = c1501005nR.a) != null) {
                    nextLiveData.setValue(0);
                }
            }
        } else {
            downloadingAdapter.getClass();
        }
        return Unit.INSTANCE;
    }
}
