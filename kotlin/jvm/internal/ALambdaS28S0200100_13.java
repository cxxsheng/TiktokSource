package kotlin.jvm.internal;

import X.C0M7C;
import X.C0M7U;
import X.C0M7V;
import X.C0M9T;
import X.C0M9U;
import X.C1740710vI2;
import X.C566920M5f;
import X.C567150M6c;
import X.C683590Qks;
import X.InterfaceC568000M9j;
import Y.AConsumerS100S0100000_13;
import cn.ever.cloud.android.services.download.DownloadMedia;
import cn.ever.cloud.android.services.task.entity.ItemProgress;
import com.bytedance.creativex.mediaimport.repository.internal.publisher.DefaultMaterialPublisher;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumDataUpdateExperiment;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.ToolsLoader;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public class ALambdaS28S0200100_13 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS28S0200100_13 aLambdaS28S0200100_13, Object obj) {
        ((Number) obj).longValue();
        ((Function1) aLambdaS28S0200100_13.l1).invoke(new ItemProgress(((DownloadMedia) aLambdaS28S0200100_13.l0).getSize(), aLambdaS28S0200100_13.j2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS28S0200100_13 aLambdaS28S0200100_13, Object obj) {
        List list = (List) obj;
        DefaultMaterialPublisher defaultMaterialPublisher = (DefaultMaterialPublisher) aLambdaS28S0200100_13.l1;
        Intrinsics.checkNotNull(list);
        C0M9U c0m9u = ((DefaultMaterialPublisher) aLambdaS28S0200100_13.l1).LJFF;
        C0M9T c0m9t = null;
        if (c0m9u == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fixedIterator");
            c0m9u = null;
        }
        DefaultMaterialPublisher.LJFF(defaultMaterialPublisher, list, c0m9u.hasNext());
        if (list.isEmpty()) {
            DefaultMaterialPublisher defaultMaterialPublisher2 = (DefaultMaterialPublisher) aLambdaS28S0200100_13.l1;
            defaultMaterialPublisher2.LJIIL.compareAndSet(true, false);
            if (defaultMaterialPublisher2.LJIIJJI.compareAndSet(true, false)) {
                defaultMaterialPublisher2.LIZJ(true);
                defaultMaterialPublisher2.LJII();
            }
        } else if (!((CopyOnWriteArrayList) ((DefaultMaterialPublisher) aLambdaS28S0200100_13.l1).LJIIIIZZ).isEmpty()) {
            DefaultMaterialPublisher defaultMaterialPublisher3 = (DefaultMaterialPublisher) aLambdaS28S0200100_13.l1;
            if (defaultMaterialPublisher3.LJIIJ.compareAndSet(true, false)) {
                List<? extends InterfaceC568000M9j> list2 = CollectionsKt___CollectionsKt.toList(defaultMaterialPublisher3.LJIIIIZZ);
                ((CopyOnWriteArrayList) defaultMaterialPublisher3.LJIIIIZZ).clear();
                C0M9T c0m9t2 = defaultMaterialPublisher3.LJFF;
                if (c0m9t2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fixedIterator");
                } else {
                    c0m9t = c0m9t2;
                }
                Disposable disposableSubscribe = c0m9t.LIZIZ(list2).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(defaultMaterialPublisher3, 36), 10), new AConsumerS100S0100000_13((Function1) AFLambdaS367S0000000_13.get$arr$(23), 10));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                defaultMaterialPublisher3.LIZJ.add(disposableSubscribe);
            }
        } else {
            ((Function0) aLambdaS28S0200100_13.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS28S0200100_13 aLambdaS28S0200100_13, Object obj) {
        C567150M6c it = (C567150M6c) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((ToolsLoader) aLambdaS28S0200100_13.l1).LIZJ.k.postValue(it);
        MediaChooseViewModel2 mediaChooseViewModel2 = ((ToolsLoader) aLambdaS28S0200100_13.l1).LIZJ;
        it.LJIIIIZZ();
        mediaChooseViewModel2.getClass();
        C0M7V c0m7v = it.LIZLLL;
        if (c0m7v != null) {
            c0m7v.LJIILIIL = ((ToolsLoader) aLambdaS28S0200100_13.l1).LIZJ.f.getScene();
        }
        C0M7V c0m7v2 = it.LIZLLL;
        if (c0m7v2 != null) {
            c0m7v2.LJIILJJIL = ((ToolsLoader) aLambdaS28S0200100_13.l1).LJ;
            C0M7U.LIZIZ(c0m7v2, "im_album");
        }
        boolean zLIZIZ = C683590Qks.LIZIZ(C1740710vI2.LIZJ());
        int size = it.LIZ.keySet().size();
        List<MediaModel> listLJFF = it.LJFF(((C0M7C) aLambdaS28S0200100_13.l0).LIZIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initAlbumData cost ");
        sb.append(System.currentTimeMillis() - aLambdaS28S0200100_13.j2);
        sb.append(" hasInputVm ");
        sb.append(((ToolsLoader) aLambdaS28S0200100_13.l1).LIZIZ);
        sb.append(", query all album media size ");
        sb.append(listLJFF.size());
        sb.append(" folder size ");
        sb.append(size);
        sb.append(" partialMediaAccess ");
        sb.append(zLIZIZ);
        C566920M5f.LIZ(StringBuilderCache.release(sb));
        if (((ToolsLoader) aLambdaS28S0200100_13.l1).LIZJ.sl1() && zLIZIZ) {
            ((ToolsLoader) aLambdaS28S0200100_13.l1).getClass();
            if (((Boolean) ImAlbumDataUpdateExperiment.LIZ.getValue()).booleanValue() && it.LJIIIIZZ()) {
                EventBusWrapper.post(new Object() { // from class: X.0M7G
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S0200100_13(Function1 function1, DownloadMedia downloadMedia, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = function1;
        this.l0 = downloadMedia;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S0200100_13(ToolsLoader toolsLoader, C0M7C c0m7c, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = toolsLoader;
        this.l0 = c0m7c;
        this.j2 = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS28S0200100_13) (LINE:67371011) kotlin.jvm.internal.ALambdaS28S0200100_13.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS28S0200100_13) (LINE:67371013) kotlin.jvm.internal.ALambdaS28S0200100_13.l1 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS28S0200100_13, kotlin.jvm.internal.Lambda] */
    public ALambdaS28S0200100_13(long j, long j2, DefaultMaterialPublisher<Object, Object> defaultMaterialPublisher, Function0<Unit> function0) {
        long j3;
        Object obj;
        lambda.$t = function0;
        lambda.j2 = j3;
        lambda.l1 = obj;
        lambda.l0 = defaultMaterialPublisher;
        ?? lambda = new Lambda(1);
    }
}
