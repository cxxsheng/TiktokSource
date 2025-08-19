package com.ss.android.ugc.aweme.search.visualsearch.vm;

import X.C0UYS;
import Y.AConsumerS111S0100000_24;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ScanHistory;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class VisualSearchHistoryViewModel extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(586));
    public final MutableLiveData<C0UYS> b = new MutableLiveData<>();

    public final NextLiveData<HistoryState> Zk1() {
        return (NextLiveData) this.a.getValue();
    }

    public final void Yk1(List<String> ids, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Observable<Unit> observableDeleteScanHistory = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).scanService().deleteScanHistory(ids);
        if (observableDeleteScanHistory != null) {
            observableDeleteScanHistory.subscribe(new AConsumerS111S0100000_24(new ALambdaS497S0200000_24((Function0) function0, (Function0<Unit>) this, (VisualSearchHistoryViewModel) 135), 57), new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(this, 618), 57));
        }
    }

    public final void al1(Function1<? super List<ScanHistory>, Unit> showList, Function1<? super Integer, Unit> mobEvent) {
        Intrinsics.checkNotNullParameter(showList, "showList");
        Intrinsics.checkNotNullParameter(mobEvent, "mobEvent");
        Observable<List<ScanHistory>> scanHistory = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).scanService().getScanHistory();
        if (scanHistory != null) {
            scanHistory.subscribe(new AConsumerS111S0100000_24(new ALambdaS247S0300000_24((Function1) mobEvent, (Function1<? super Integer, Unit>) this, (VisualSearchHistoryViewModel) showList, (Function1<? super List<ScanHistory>, Unit>) 52), 57), new AConsumerS111S0100000_24(new ALambdaS497S0200000_24((Function1) mobEvent, (Function1<? super Integer, Unit>) this, (VisualSearchHistoryViewModel) 136), 57));
        }
    }
}
