package kotlin.jvm.internal;

import X.C1361070lPi;
import X.C1376620lon;
import X.InterfaceC1380650lvI;
import android.content.Context;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.effectmanager.common.model.BaseNetResponse;
import com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerRepositoryImpl;
import com.ss.android.ugc.gamora.editor.sticker.panel.data.UploadCustomStickerApi;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class ALambdaS157S1200000_29 extends Lambda implements Function0 {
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS157S1200000_29 aLambdaS157S1200000_29) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("btm=");
        sb.append(aLambdaS157S1200000_29.s0);
        sb.append("pageFinder=");
        sb.append((PageFinder) aLambdaS157S1200000_29.l2);
        sb.append(", extKeys=");
        sb.append((Set) aLambdaS157S1200000_29.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS157S1200000_29 aLambdaS157S1200000_29) {
        C1361070lPi c1361070lPi = C1361070lPi.LIZ;
        Context context = (Context) aLambdaS157S1200000_29.l1;
        String str = aLambdaS157S1200000_29.s0;
        HashMap map = (HashMap) aLambdaS157S1200000_29.l2;
        c1361070lPi.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        C1376620lon.LIZ(IMProxy.get().getF2fService(), context, null, str, str, str, map, 32);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS157S1200000_29 aLambdaS157S1200000_29) {
        Observable<BaseNetResponse> observableObserveOn = ((UploadCustomStickerApi) ((InfoStickerRepositoryImpl) aLambdaS157S1200000_29.l2).LJFF.getValue()).deleteCustomSticker(aLambdaS157S1200000_29.s0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final InterfaceC1380650lvI interfaceC1380650lvI = (InterfaceC1380650lvI) aLambdaS157S1200000_29.l1;
        observableObserveOn.subscribe(new Observer<BaseNetResponse>() { // from class: X.0lvD
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                InterfaceC1380650lvI interfaceC1380650lvI2 = interfaceC1380650lvI;
                e.getMessage();
                interfaceC1380650lvI2.onFail();
            }

            @Override // io.reactivex.Observer
            public final void onNext(BaseNetResponse baseNetResponse) {
                BaseNetResponse result = baseNetResponse;
                Intrinsics.checkNotNullParameter(result, "result");
                if (result.getStatus_code() == 0) {
                    interfaceC1380650lvI.onSuccess();
                    return;
                }
                InterfaceC1380650lvI interfaceC1380650lvI2 = interfaceC1380650lvI;
                result.getStatus_code();
                result.getMessage();
                interfaceC1380650lvI2.onFail();
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS157S1200000_29(Context context, Context context2, String str, HashMap<String, String> map) {
        super(0);
        this.$t = map;
        this.l1 = context;
        this.s0 = context2;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS157S1200000_29(String str, PageFinder pageFinder, Set set, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = pageFinder;
        this.l1 = set;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS157S1200000_29(InfoStickerRepositoryImpl infoStickerRepositoryImpl, String str, InterfaceC1380650lvI interfaceC1380650lvI, int i) {
        super(0);
        this.$t = i;
        this.l2 = infoStickerRepositoryImpl;
        this.s0 = str;
        this.l1 = interfaceC1380650lvI;
    }
}
