package com.ss.android.ugc.aweme.shortvideo.scan.history;

import X.C0RLY;
import X.C0RN7;
import X.C698490RLg;
import X.InterfaceC698430RLa;
import Y.AConsumerS103S0100000_16;
import android.graphics.Bitmap;
import android.util.LongSparseArray;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ugc.aweme.shortvideo.scan.history.ScanHistoryModel;
import com.ss.android.ugc.aweme.shortvideo.scan.history.ScanHistoryRepo;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS44S0100100_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes9.dex */
public final class ScanHistoryRepo implements C0RLY {
    public final InterfaceC698430RLa LIZ;
    public final Lazy LIZIZ;
    public final LongSparseArray<Disposable> LIZJ;

    @Override // X.C0RLY
    public final Observable<List<ScanHistoryModel>> LIZ() {
        Observable<List<ScanHistoryModel>> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.02R6
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<List<ScanHistoryModel>> emitter) throws NumberFormatException {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                ArrayList arrayList = new ArrayList();
                File file = new File(this.LIZ.LJ());
                if (file.exists()) {
                    File[] fileArrListFiles = file.listFiles();
                    Intrinsics.checkNotNull(fileArrListFiles);
                    for (File file2 : fileArrListFiles) {
                        String name = file2.getName();
                        String name2 = file2.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        long j = Long.parseLong(name2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(file2.getAbsolutePath());
                        sb.append(File.separator);
                        sb.append("src_image.png");
                        arrayList.add(new ScanHistoryModel(name, j, StringBuilderCache.release(sb), CollectionsKt__CollectionsKt.emptyList()));
                    }
                    emitter.onNext(arrayList);
                    File file3 = new File(file.getParent());
                    if (file3.exists() && file3.isDirectory()) {
                        File[] fileArrListFiles2 = file3.listFiles();
                        Intrinsics.checkNotNullExpressionValue(fileArrListFiles2, "listFiles(...)");
                        for (File file4 : fileArrListFiles2) {
                            String name3 = file4.getName();
                            Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                            if (StringsKt__StringsJVMKt.startsWith$default(name3, "scan_history", false, 2, null) && !Intrinsics.areEqual(file4.getName(), file.getName())) {
                                Intrinsics.checkNotNull(file4);
                                FilesKt__UtilsKt.deleteRecursively(file4);
                            }
                        }
                    }
                    emitter.onComplete();
                    return;
                }
                emitter.tryOnError(new Throwable("file not exists"));
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public final String LJ() {
        this.LIZ.config();
        return C0RN7.LIZ.LJIJI();
    }

    public ScanHistoryRepo() {
        C698490RLg scanContext = C698490RLg.LIZ;
        Intrinsics.checkNotNullParameter(scanContext, "scanContext");
        this.LIZ = scanContext;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 586));
        this.LIZJ = new LongSparseArray<>();
    }

    @Override // X.C0RLY
    public final void clear() {
        int size = this.LIZJ.size();
        for (int i = 0; i < size; i++) {
            Disposable disposableValueAt = this.LIZJ.valueAt(i);
            if (!disposableValueAt.isDisposed()) {
                disposableValueAt.dispose();
            }
        }
        this.LIZJ.clear();
    }

    public final void LJFF() {
        File[] fileArrListFiles = new File(LJ()).listFiles();
        int length = fileArrListFiles.length;
        if (length <= ((Number) this.LIZIZ.getValue()).intValue()) {
            return;
        }
        int iIntValue = length - ((Number) this.LIZIZ.getValue()).intValue();
        Intrinsics.checkNotNull(fileArrListFiles);
        if (fileArrListFiles.length > 1) {
            ArraysKt___ArraysJvmKt.sortWith(fileArrListFiles, new Comparator() { // from class: X.02Qn
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues(((File) t2).getName(), ((File) t3).getName());
                }
            });
        }
        for (int i = 0; i < iIntValue; i++) {
            File file = fileArrListFiles[i];
            Intrinsics.checkNotNullExpressionValue(file, "get(...)");
            FilesKt__UtilsKt.deleteRecursively(file);
        }
    }

    @Override // X.C0RLY
    public final Observable<Unit> LIZIZ(final List<String> timeStamps) {
        Intrinsics.checkNotNullParameter(timeStamps, "timeStamps");
        Observable<Unit> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.02R5
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Unit> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                List<String> list = timeStamps;
                ScanHistoryRepo scanHistoryRepo = this;
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    File file = new File(scanHistoryRepo.LJ(), (String) it2.next());
                    if (file.exists()) {
                        FilesKt__UtilsKt.deleteRecursively(file);
                    }
                }
                it.onNext(Unit.INSTANCE);
                it.onComplete();
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // X.C0RLY
    public final Observable<String> LIZJ(final VEFrame veFrame) {
        Intrinsics.checkNotNullParameter(veFrame, "veFrame");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Observable<String> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.02iQ
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<String> emitter) {
                Bitmap.CompressFormat compressFormat;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                File file = new File(this.LIZ.LJ(), String.valueOf(jCurrentTimeMillis));
                if (file.exists()) {
                    FilesKt__UtilsKt.deleteRecursively(file);
                }
                file.mkdirs();
                String path = new File(file, "src_image.png").getAbsolutePath();
                VEFrame veFrame2 = veFrame;
                Intrinsics.checkNotNull(path);
                Intrinsics.checkNotNullParameter(veFrame2, "veFrame");
                Intrinsics.checkNotNullParameter(path, "path");
                Bitmap bitmap = veFrame2.toBitmap();
                if (bitmap != null) {
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(new File(path));
                        Throwable th = null;
                        try {
                            if (C00FC.LIZ) {
                                compressFormat = Bitmap.CompressFormat.JPEG;
                            } else {
                                compressFormat = Bitmap.CompressFormat.PNG;
                            }
                            bitmap.compress(compressFormat, 100, fileOutputStream);
                            CloseableKt.closeFinally(fileOutputStream, null);
                        } finally {
                        }
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.sca.ut.ima38", "wrlocpat", "java/io/IOException", ProfileManager.VERSION);
                    }
                }
                this.LIZ.LJFF();
                emitter.onNext(path);
                emitter.onComplete();
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // X.C0RLY
    public final void LIZLLL(final String srcImage) {
        Intrinsics.checkNotNullParameter(srcImage, "srcImage");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZJ.put(jCurrentTimeMillis, Observable.create(new ObservableOnSubscribe() { // from class: X.02R7
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Unit> emitter) throws Throwable {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                File file = new File(this.LIZ.LJ(), String.valueOf(jCurrentTimeMillis));
                if (file.exists()) {
                    FilesKt__UtilsKt.deleteRecursively(file);
                }
                file.mkdirs();
                String str = srcImage;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(file.getAbsolutePath());
                sb.append(File.separator);
                sb.append("src_image.png");
                FileAdapterUtils.LIZJ(str, StringBuilderCache.release(sb));
                this.LIZ.LJFF();
                emitter.onNext(Unit.INSTANCE);
                emitter.onComplete();
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS44S0100100_16(this, jCurrentTimeMillis, 3), 34), new AConsumerS103S0100000_16((Function1) new ALambdaS44S0100100_16(this, jCurrentTimeMillis, 4), 34)));
    }
}
