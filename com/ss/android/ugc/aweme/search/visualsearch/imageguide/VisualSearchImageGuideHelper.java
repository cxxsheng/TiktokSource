package com.ss.android.ugc.aweme.search.visualsearch.imageguide;

import X.C1162580gFZ;
import X.C1162860gG1;
import X.C1162870gG2;
import X.C1166740gMH;
import X.C1166790gMM;
import X.InterfaceC413600G3n;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import bytedance.io.BdMediaFileSystem;
import bytedance.io.BdMediaItem;
import bytedance.util.BdFileUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.search.visualsearch.helper.VisualSearchAlbumHelper;
import com.ss.android.ugc.aweme.search.visualsearch.imageguide.VisualSearchImageGuideHelper;
import com.ss.android.ugc.aweme.search.visualsearch.imageguide.VisualSearchImageGuideHideEvent;
import com.ss.android.ugc.aweme.search.visualsearch.imageguide.VisualSearchRouteOpt;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS28S0600000_26;
import kotlin.jvm.internal.ALambdaS963S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class VisualSearchImageGuideHelper {
    public static volatile Boolean LJIILIIL;
    public static final Lazy<Keva> LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(949));
    public static final Lazy<IAccountUserService> LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(950));
    public DuxPopover LIZ;
    public ImageView LIZIZ;
    public WeakReference<Bitmap> LIZJ;
    public long LIZLLL;
    public boolean LJFF;
    public String LJII;
    public boolean LJIIIZ;
    public C1162870gG2 LJIIJJI;
    public final C1162580gFZ LJIIL;
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(393));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(835));
    public boolean LJIIIIZZ = true;
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(951));

    public final Keva LIZIZ() {
        return (Keva) this.LJIIJ.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.0gFZ] */
    public VisualSearchImageGuideHelper() {
        C1162870gG2 c1162870gG2 = C1162860gG1.LIZ;
        this.LJIIJJI = C1162860gG1.LIZ;
        this.LJIIL = new DuxPopover.OnBubbleDismissListener() { // from class: X.0gFZ
            @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
            public final void bubbleDismiss() {
                VisualSearchImageGuideHelper visualSearchImageGuideHelper = this.LIZ;
                visualSearchImageGuideHelper.LJIIIZ = false;
                if (visualSearchImageGuideHelper.LJIIIIZZ) {
                    VisualSearchImageGuideHideEvent visualSearchImageGuideHideEvent = new VisualSearchImageGuideHideEvent();
                    VisualSearchImageGuideHelper visualSearchImageGuideHelper2 = this.LIZ;
                    visualSearchImageGuideHideEvent.LJLLI(visualSearchImageGuideHelper2.LJIIJJI.LIZLLL());
                    visualSearchImageGuideHideEvent.LJLJLLL(visualSearchImageGuideHelper2.LJII);
                    int iLIZ = visualSearchImageGuideHelper2.LJIIJJI.LIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("hide_");
                    sb.append(iLIZ);
                    sb.append("_s");
                    visualSearchImageGuideHideEvent.LJJI("hide_type", StringBuilderCache.release(sb));
                    visualSearchImageGuideHideEvent.LJLL(Long.valueOf(visualSearchImageGuideHelper2.LIZLLL));
                    visualSearchImageGuideHideEvent.LJLJLJ(visualSearchImageGuideHelper2.LJIIJJI.LJII);
                    visualSearchImageGuideHideEvent.post();
                }
            }
        };
    }

    public final boolean LIZ(C1166740gMH c1166740gMH) {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis() - (c1166740gMH.LIZIZ * 1000);
        this.LIZLLL = jCurrentTimeMillis / 1000;
        if (jCurrentTimeMillis >= 0 && jCurrentTimeMillis <= this.LJIIJJI.LJFF() * 1000) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            VisualSearchImageGuideFailEvent visualSearchImageGuideFailEvent = new VisualSearchImageGuideFailEvent();
            visualSearchImageGuideFailEvent.LJLLI(this.LJIIJJI.LIZLLL());
            visualSearchImageGuideFailEvent.LJJI("fail_type", "time_not_expected");
            visualSearchImageGuideFailEvent.LJLJLLL(C1166790gMM.LIZ(c1166740gMH.LIZ));
            visualSearchImageGuideFailEvent.LJLL(Long.valueOf(this.LIZLLL));
            visualSearchImageGuideFailEvent.LJLJLJ(this.LJIIJJI.LJII);
            visualSearchImageGuideFailEvent.post();
            return false;
        }
        if (!Intrinsics.areEqual(LIZIZ().getString("last_showed_image_path", ""), c1166740gMH.LIZ)) {
            return true;
        }
        VisualSearchImageGuideFailEvent visualSearchImageGuideFailEvent2 = new VisualSearchImageGuideFailEvent();
        visualSearchImageGuideFailEvent2.LJLLI(this.LJIIJJI.LIZLLL());
        visualSearchImageGuideFailEvent2.LJJI("fail_type", "has_show");
        visualSearchImageGuideFailEvent2.LJLJLLL(C1166790gMM.LIZ(c1166740gMH.LIZ));
        visualSearchImageGuideFailEvent2.LJLL(Long.valueOf(this.LIZLLL));
        visualSearchImageGuideFailEvent2.LJLJLJ(this.LJIIJJI.LJII);
        visualSearchImageGuideFailEvent2.post();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(final View view, final FragmentActivity activity, final Function0<Boolean> function0, final Function1<? super Boolean, Unit> function1) throws Throwable {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (view == null || view.getVisibility() != 0) {
            return;
        }
        this.LJII = null;
        Lazy lazy = VisualSearchAlbumHelper.LIZ;
        final ALambdaS963S0100000_26 aLambdaS963S0100000_26 = new ALambdaS963S0100000_26(this, 45);
        final InterfaceC413600G3n interfaceC413600G3n = new InterfaceC413600G3n() { // from class: X.0gMI
            @Override // X.InterfaceC413600G3n
            public final void LIZ(boolean z, Pair<? extends List<? extends BdMediaItem>, ? extends List<Bitmap>> pair) throws Throwable {
                List<? extends BdMediaItem> first;
                List<Bitmap> second;
                C1166740gMH c1166740gMH;
                String string;
                Bitmap bitmap;
                String str = null;
                if (pair != null) {
                    first = pair.getFirst();
                    second = pair.getSecond();
                } else {
                    first = null;
                    second = null;
                }
                VisualSearchImageGuideHelper visualSearchImageGuideHelper = this.LIZ;
                View view2 = view;
                FragmentActivity fragmentActivity = activity;
                Function0<Boolean> function02 = function0;
                Function1<Boolean, Unit> function12 = function1;
                visualSearchImageGuideHelper.getClass();
                if (z && first != null && !first.isEmpty()) {
                    Object obj = first.get(0);
                    if (obj instanceof BdMediaItem) {
                        if (VisualSearchRouteOpt.LIZIZ) {
                            Lazy lazy2 = VisualSearchAlbumHelper.LIZ;
                            BdMediaItem bdMediaItem = (BdMediaItem) obj;
                            Intrinsics.checkNotNullParameter(bdMediaItem, "bdMediaItem");
                            if (bdMediaItem.getUri() == null) {
                                string = "";
                            } else {
                                MediaModel mediaModel = new MediaModel(bdMediaItem.a);
                                mediaModel.setFileLocalUriPath(bdMediaItem.getUri().toString());
                                mediaModel.setRelativePath(bdMediaItem.getRelativePath());
                                mediaModel.setFileName(bdMediaItem.b);
                                string = FileAdapterUtils.LJIIJ(mediaModel);
                            }
                            if (!FileUtils.LIZJ(string)) {
                                string = BdFileUtils.convertUriToPath(fragmentActivity, FileAdapterUtils.LJII(bdMediaItem.getUri().toString()));
                                Intrinsics.checkNotNullExpressionValue(string, "convertUriToPath(...)");
                            }
                            if (!FileUtils.LIZJ(string)) {
                                return;
                            }
                        } else {
                            string = ((BdMediaItem) obj).getUri().toString();
                            Intrinsics.checkNotNull(string);
                        }
                        BdMediaItem bdMediaItem2 = (BdMediaItem) obj;
                        long dateAdded = bdMediaItem2.getDateAdded();
                        if (second != null) {
                            bitmap = second.get(0);
                        } else {
                            bitmap = null;
                        }
                        c1166740gMH = new C1166740gMH(string, dateAdded, bitmap, Integer.valueOf(bdMediaItem2.n));
                    } else if (obj instanceof MediaModel) {
                        MediaModel mediaModel2 = (MediaModel) obj;
                        String fileLocalUriPath = mediaModel2.getFileLocalUriPath();
                        Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
                        c1166740gMH = new C1166740gMH(fileLocalUriPath, mediaModel2.getDate(), Integer.valueOf(mediaModel2.getOrientation()), 4);
                    } else {
                        str = null;
                        c1166740gMH = new C1166740gMH((String) null, 0L, (Integer) null, 15);
                    }
                    String strConvertUriToPath = BdFileUtils.convertUriToPath(AppContextManager.INSTANCE.getApplicationContext(), Uri.parse(c1166740gMH.LIZ));
                    Intrinsics.checkNotNullExpressionValue(strConvertUriToPath, "convertUriToPath(...)");
                    c1166740gMH.LIZ = strConvertUriToPath;
                    Boolean bool = VisualSearchImageGuideHelper.LJIILIIL;
                    C1166790gMM.LIZLLL(c1166740gMH.LIZIZ, C1166790gMM.LIZ(strConvertUriToPath), str);
                    if (!visualSearchImageGuideHelper.LIZ(c1166740gMH)) {
                        if (function12 == null) {
                            return;
                        }
                        function12.invoke(Boolean.FALSE);
                        return;
                    }
                    ALambdaS28S0600000_26 aLambdaS28S0600000_26 = new ALambdaS28S0600000_26((Function0) function02, (Function0<Boolean>) function12, (Function1<? super Boolean, Unit>) visualSearchImageGuideHelper, (VisualSearchImageGuideHelper) view2, (View) fragmentActivity, (FragmentActivity) c1166740gMH, (C1166740gMH) 2);
                    Bitmap bitmapLIZ = c1166740gMH.LIZJ;
                    if (bitmapLIZ == null) {
                        String str2 = c1166740gMH.LIZ;
                        Lazy lazy3 = VisualSearchAlbumHelper.LIZ;
                        Uri uri = Uri.parse(str2);
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                        bitmapLIZ = VisualSearchAlbumHelper.LIZ(uri);
                    }
                    visualSearchImageGuideHelper.LIZJ = new WeakReference<>(bitmapLIZ);
                    aLambdaS28S0600000_26.invoke(bitmapLIZ);
                    return;
                }
                if (function12 == null) {
                    return;
                }
                function12.invoke(Boolean.FALSE);
            }
        };
        final String str = null;
        final String str2 = "_id DESC";
        final int i = 1;
        final int i2 = 0;
        final Object[] objArr = 0 == true ? 1 : 0;
        Single.create(new SingleOnSubscribe() { // from class: X.0LDj
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Pair<List<BdMediaItem>, List<Bitmap>>> emitter) throws Throwable {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                List<BdMediaItem> images = BdMediaFileSystem.getImages(AppContextManager.INSTANCE.getApplicationContext(), str, objArr, str2, i, i2);
                Intrinsics.checkNotNull(images);
                if (!images.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    Function2<String, Long, Boolean> function2 = aLambdaS963S0100000_26;
                    boolean z = false;
                    for (BdMediaItem bdMediaItem : images) {
                        String string = bdMediaItem.getUri().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        if (function2 != null && function2.invoke(string, Long.valueOf(bdMediaItem.getDateAdded())).booleanValue()) {
                            Lazy lazy2 = VisualSearchAlbumHelper.LIZ;
                            Uri uri = bdMediaItem.getUri();
                            Intrinsics.checkNotNullExpressionValue(uri, "getUri(...)");
                            Bitmap bitmapLIZ = VisualSearchAlbumHelper.LIZ(uri);
                            if (bitmapLIZ != null) {
                                arrayList.add(bitmapLIZ);
                                z = true;
                            }
                        } else {
                            arrayList.add(null);
                        }
                    }
                    if (z) {
                        if (arrayList.isEmpty()) {
                            arrayList = null;
                        }
                        emitter.onSuccess(new Pair<>(images, arrayList));
                        return;
                    }
                    emitter.onError(new IllegalStateException("can't show"));
                    return;
                }
                emitter.onError(new IllegalStateException("query image failed"));
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<Pair<? extends List<? extends BdMediaItem>, ? extends List<? extends Bitmap>>>() { // from class: X.0G3m
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                InterfaceC413600G3n interfaceC413600G3n2 = interfaceC413600G3n;
                if (interfaceC413600G3n2 != null) {
                    interfaceC413600G3n2.LIZ(false, null);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.reactivex.SingleObserver
            public final void onSuccess(Pair<? extends List<? extends BdMediaItem>, ? extends List<? extends Bitmap>> pair) {
                Pair<? extends List<? extends BdMediaItem>, ? extends List<? extends Bitmap>> t2 = pair;
                Intrinsics.checkNotNullParameter(t2, "t");
                InterfaceC413600G3n interfaceC413600G3n2 = interfaceC413600G3n;
                if (interfaceC413600G3n2 != 0) {
                    interfaceC413600G3n2.LIZ(true, t2);
                }
            }
        });
    }
}
