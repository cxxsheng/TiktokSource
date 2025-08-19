package com.ss.android.ugc.aweme.publish.dataprefetch.task;

import X.AbstractC758520TiR;
import X.AbstractC758560TiV;
import X.C0SG4;
import X.C1783510wP4;
import X.C758240Thz;
import X.C758370TiC;
import X.C758580TiX;
import X.C758590TiY;
import X.C758600TiZ;
import X.C758640Tid;
import Y.AConsumerS105S0100000_18;
import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.port.in.edit.DataDiff$Stage;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PackCoverFramePrefetchTask extends AbstractC758560TiV<C758580TiX> {
    public final C758580TiX LJ;
    public final C758370TiC LJFF;

    @Override // X.AbstractC758560TiV
    public final boolean LIZ() {
        return false;
    }

    @Override // X.AbstractC758560TiV
    public final Set<String> LJ() {
        return SetsKt__SetsKt.hashSetOf("PACK_URL_SAVE");
    }

    public PackCoverFramePrefetchTask() {
        Map mapSynchronizedMap = Collections.synchronizedMap(new HashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        this.LJ = new C758580TiX(mapSynchronizedMap);
        C1783510wP4 c1783510wP4 = C758640Tid.LIZ;
        this.LJFF = new C758370TiC("PackCoverFramePrefetchTask");
    }

    @Override // X.AbstractC758560TiV
    public final Disposable LIZLLL(final CreationData creationData, AbstractC758520TiR event) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(event, "event");
        C758590TiY c758590TiY = (C758590TiY) event;
        final InfiniPackData infiniPackData = c758590TiY.LIZJ;
        final Bitmap bitmap = c758590TiY.LIZIZ;
        final C0SG4 c0sg4 = c758590TiY.LIZLLL;
        Disposable disposableSubscribe = Observable.create(new ObservableOnSubscribe() { // from class: X.0TiE
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<C758580TiX> emitter) {
                Boolean boolValueOf;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                C0SG4 c0sg42 = c0sg4;
                String second = null;
                if (c0sg42 != null) {
                    boolValueOf = Boolean.valueOf(c0sg42.LIZIZ(infiniPackData, DataDiff$Stage.COVER_COMPILE_OPT, C756760Tfb.LIZIZ));
                } else {
                    boolValueOf = null;
                }
                if (C759160TjT.LIZLLL(boolValueOf)) {
                    C758240Thz c758240Thz = this.LJ.LIZ.get(infiniPackData.getUuid());
                    if (c758240Thz == null) {
                        c758240Thz = new C758240Thz(false, 3);
                        this.LJ.LIZ.put(infiniPackData.getUuid(), c758240Thz);
                    }
                    C758370TiC c758370TiC = this.LJFF;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("start extract pack cover, ");
                    sb.append(infiniPackData.getUuid());
                    c758370TiC.LIZ(StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    InterfaceC753170TZo interfaceC753170TZoLJJIIJ = C2268221DjV.LIZ().LJJIIJ();
                    String creationId = creationData.getEditContextModel().getCreationId();
                    if (creationId == null) {
                        creationId = C500380Jd3.LIZ();
                    }
                    sb2.append(interfaceC753170TZoLJJIIJ.LJIIL(creationId));
                    sb2.append(UUID.randomUUID());
                    String strRelease = StringBuilderCache.release(sb2);
                    C2293861Ejl.LJIIJ(60, Bitmap.CompressFormat.JPEG, bitmap, new File(strRelease));
                    if (FileUtils.LIZJ(strRelease)) {
                        C0SG4 c0sg43 = c0sg4;
                        if (c0sg43 != null) {
                            c0sg43.LIZ(infiniPackData, DataDiff$Stage.COVER_COMPILE_OPT);
                        }
                        C758370TiC c758370TiC2 = this.LJFF;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("extract pack cover ");
                        sb3.append(infiniPackData.getUuid());
                        sb3.append(", ");
                        sb3.append(strRelease);
                        sb3.append(' ');
                        sb3.append(c0sg4);
                        c758370TiC2.LIZ(StringBuilderCache.release(sb3));
                        Pair<Boolean, String> pairLIZ = c758240Thz.LIZ.LIZ();
                        if (pairLIZ != null) {
                            second = pairLIZ.getSecond();
                        }
                        if (!Intrinsics.areEqual(second, creationData.getPublishModel().getCoverImagePath())) {
                            FileUtils.LJIJI(second);
                        }
                        c758240Thz.LIZ.LIZIZ(TuplesKt.to(Boolean.TRUE, strRelease));
                    }
                    C758400TiF.LIZ(emitter, this.LJ);
                }
                if (!emitter.isDisposed()) {
                    emitter.onComplete();
                }
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 76), 12), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 77), 12));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    @Override // X.AbstractC758560TiV
    public final void LIZIZ(CreationData creationData, List<String> changedPacks, List<String> nleChangedPacks) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(changedPacks, "changedPacks");
        Intrinsics.checkNotNullParameter(nleChangedPacks, "nleChangedPacks");
        for (String str : nleChangedPacks) {
            C758240Thz c758240Thz = this.LJ.LIZ.get(str);
            if (c758240Thz == null) {
                this.LJ.LIZ.put(str, new C758240Thz(true, 1));
            } else {
                c758240Thz.LIZIZ = true;
            }
            C758370TiC c758370TiC = this.LJFF;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mark ");
            sb.append(str);
            sb.append(" dirty");
            c758370TiC.LIZ(StringBuilderCache.release(sb));
        }
        LIZJ(new C758600TiZ(this.LJ));
    }
}
