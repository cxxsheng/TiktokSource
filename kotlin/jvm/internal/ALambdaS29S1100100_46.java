package kotlin.jvm.internal;

import X.C1G59;
import X.C418520GMl;
import Y.AConsumerS133S0100000_46;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.mime.TypedFile;
import com.ss.android.ugc.aweme.infoSticker.customsticker.EditPreviewStickerViewModel;
import com.ss.android.ugc.aweme.infoSticker.customsticker.api.CustomStickerApi;
import com.ss.android.ugc.aweme.infoSticker.customsticker.api.CutoutResponse;
import io.reactivex.Observable;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes42.dex */
public class ALambdaS29S1100100_46 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS29S1100100_46 aLambdaS29S1100100_46, Object obj) {
        final CutoutResponse cutoutResponse = (CutoutResponse) obj;
        EditPreviewStickerViewModel editPreviewStickerViewModel = (EditPreviewStickerViewModel) aLambdaS29S1100100_46.l1;
        final long j = aLambdaS29S1100100_46.j2;
        final String str = aLambdaS29S1100100_46.s0;
        editPreviewStickerViewModel.getClass();
        C1G59.LJIILIIL(C418520GMl.LIZIZ, "EditPreviewStickerViewModel # handleResponse");
        CompositeDisposable compositeDisposable = editPreviewStickerViewModel.a;
        if (compositeDisposable == null || !compositeDisposable.isDisposed()) {
            Disposable disposableSubscribe = Observable.create(new ObservableOnSubscribe() { // from class: X.1AR7
                /* JADX WARN: Removed duplicated region for block: B:22:0x00ab  */
                @Override // io.reactivex.ObservableOnSubscribe
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void subscribe(io.reactivex.ObservableEmitter<com.ss.android.ugc.aweme.infoSticker.customsticker.api.CutoutData> r10) {
                    /*
                        Method dump skipped, instructions count: 259
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1AR7.subscribe(io.reactivex.ObservableEmitter):void");
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(editPreviewStickerViewModel, 502), 76), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(editPreviewStickerViewModel, 503), 76));
            CompositeDisposable compositeDisposable2 = editPreviewStickerViewModel.a;
            if (compositeDisposable2 != null) {
                compositeDisposable2.add(disposableSubscribe);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS29S1100100_46 aLambdaS29S1100100_46, Object obj) {
        C418520GMl tag = C418520GMl.LIZIZ;
        C1G59.LJIILIIL(tag, "EditPreviewStickerViewModel # doRequest");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SaliencyCutout:saliencyCutoutSticker] studio prepared cost :");
        sb.append(System.currentTimeMillis() - aLambdaS29S1100100_46.j2);
        StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(tag, "tag");
        ((CustomStickerApi) ((EditPreviewStickerViewModel) aLambdaS29S1100100_46.l1).d.getValue()).cutoutSticker(new TypedFile("image/*", (File) obj)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS29S1100100_46((EditPreviewStickerViewModel) aLambdaS29S1100100_46.l1, aLambdaS29S1100100_46.j2, aLambdaS29S1100100_46.s0, 0), 76), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46((EditPreviewStickerViewModel) aLambdaS29S1100100_46.l1, 497), 76));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S1100100_46(long j, EditPreviewStickerViewModel editPreviewStickerViewModel, String str, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l1 = editPreviewStickerViewModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S1100100_46(EditPreviewStickerViewModel editPreviewStickerViewModel, long j, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = editPreviewStickerViewModel;
        this.j2 = j;
        this.s0 = str;
    }
}
