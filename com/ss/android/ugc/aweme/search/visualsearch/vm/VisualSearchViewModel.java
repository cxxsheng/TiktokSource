package com.ss.android.ugc.aweme.search.visualsearch.vm;

import X.C0ZJD;
import X.C1183050gma;
import X.C1183900gnx;
import X.C1194840h5b;
import X.C1194850h5c;
import X.C1194880h5f;
import X.C1194940h5l;
import X.C1195330h6O;
import Y.AContinuationS674S0100000_26;
import android.graphics.Bitmap;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.stream.MalformedJsonException;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.search.mob.visualsearch.VisionSearchFailMobEvent;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchResultTextBlackList;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchResultTextEnable;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.search.visualsearch.vm.ResponseCode;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public final class VisualSearchViewModel extends ViewModel implements IVisualSearchViewModel {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f12217t = 0;
    public VisualSearchQRCodeViewModel b;
    public volatile boolean c;
    public Bitmap e;
    public C1183050gma h;
    public String j;
    public long k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C1195330h6O f12218m;
    public Integer n;
    public String o;
    public boolean q;
    public final NextLiveData<Boolean> r;
    public final NextLiveData<String> s;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(961));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(963));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(960));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(959));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(962));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1055));

    public final NextLiveData<VisualResultState> Zk1() {
        return (NextLiveData) this.i.getValue();
    }

    public final NextLiveData<VisualSearchParams> al1() {
        return (NextLiveData) this.d.getValue();
    }

    public final String Yk1() {
        VisualSearchParams value = al1().getValue();
        if (value != null) {
            return value.getEnterFromSecond();
        }
        return null;
    }

    public final boolean el1() {
        String scanType;
        VisualSearchParams value = al1().getValue();
        if (value != null) {
            scanType = value.getScanType();
        } else {
            scanType = null;
        }
        return Intrinsics.areEqual(scanType, "question");
    }

    public final String getEnterFrom() {
        VisualSearchParams value = al1().getValue();
        if (value != null) {
            return value.getEnterFrom();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.visualsearch.vm.IVisualSearchViewModel
    public final String getTabType() {
        String scanType;
        VisualSearchParams value = al1().getValue();
        if (value != null) {
            scanType = value.getScanType();
        } else {
            scanType = null;
        }
        if (Intrinsics.areEqual(scanType, "question")) {
            return "vision_question";
        }
        return "vision_general";
    }

    public VisualSearchViewModel() {
        NextLiveData<Boolean> nextLiveData = new NextLiveData<>();
        nextLiveData.setValue(Boolean.FALSE);
        this.r = nextLiveData;
        this.s = new NextLiveData<>();
    }

    public final void bl1(C1194940h5l c1194940h5l) {
        if (this.c) {
            ((LinkedList) this.a.getValue()).offer(c1194940h5l);
        } else {
            ((LiveData) this.g.getValue()).setValue(c1194940h5l);
        }
    }

    public final void dl1(C1194840h5b c1194840h5b) {
        if (Zk1().getValue() == VisualResultState.TEXT_SEARCH || Zk1().getValue() == VisualResultState.OCR_SEARCH) {
            Zk1().setValue(VisualResultState.NORMAL);
            if (c1194840h5b != null) {
                c1194840h5b.LJJJLL(null);
            }
            this.j = null;
        }
    }

    public final void cl1(C1194840h5b request, final C0ZJD<ChunkDataStream<C1194880h5f>> requestingTask, final C1183050gma sceneKey, final boolean z, final String str) {
        String enterFromSecond;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(requestingTask, "requestingTask");
        Intrinsics.checkNotNullParameter(sceneKey, "sceneKey");
        this.h = sceneKey;
        final int iHashCode = request.hashCode();
        ChunkDataObserver<C1194880h5f> chunkDataObserver = new ChunkDataObserver<C1194880h5f>(this, sceneKey, iHashCode) { // from class: X.0h5X
            public final VisualSearchViewModel LIZ;
            public final C1183050gma LIZIZ;
            public final int LIZJ;
            public long LIZLLL;

            @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
            public final void onComplete() {
                C1182980gmT c1182980gmT = C1182980gmT.LIZ;
                C1182980gmT.LJIIIZ(this.LIZIZ).LJIJI(this.LIZLLL);
                final VisualSearchViewModel visualSearchViewModel = this.LIZ;
                final int i = this.LIZJ;
                visualSearchViewModel.getClass();
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0h5k
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1194940h5l c1194940h5l = new C1194940h5l(ResponseCode.COMPLETE, null, Integer.valueOf(i));
                        VisualSearchViewModel visualSearchViewModel2 = visualSearchViewModel;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("network onComplete : ");
                        sb.append(c1194940h5l.LIZ.name());
                        sb.append(", queue trigger = ");
                        sb.append(visualSearchViewModel2.c);
                        C0Y5L.LIZ("visual_qr_opt", StringBuilderCache.release(sb));
                        visualSearchViewModel2.bl1(c1194940h5l);
                    }
                });
            }

            @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
            public final void onFailed(Throwable th) {
                final VisualSearchViewModel visualSearchViewModel = this.LIZ;
                final int i = this.LIZJ;
                visualSearchViewModel.getClass();
                if (th != null) {
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0h5j
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1194940h5l c1194940h5l = new C1194940h5l(ResponseCode.FAILED, null, Integer.valueOf(i));
                            VisualSearchViewModel visualSearchViewModel2 = visualSearchViewModel;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("network onFailed : ");
                            sb.append(c1194940h5l.LIZ.name());
                            sb.append(", queue trigger = ");
                            sb.append(visualSearchViewModel2.c);
                            C0Y5L.LIZ("visual_qr_opt", StringBuilderCache.release(sb));
                            visualSearchViewModel2.bl1(c1194940h5l);
                        }
                    });
                }
            }

            @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
            public final void onNext(C1194880h5f c1194880h5f) {
                final C1194880h5f c1194880h5f2 = c1194880h5f;
                this.LIZLLL = System.currentTimeMillis();
                final VisualSearchViewModel visualSearchViewModel = this.LIZ;
                final int i = this.LIZJ;
                visualSearchViewModel.getClass();
                if (c1194880h5f2 != null) {
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0h5h
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (c1194880h5f2.getBusinessData() != null) {
                                C1182980gmT c1182980gmT = C1182980gmT.LIZ;
                                C1182980gmT.LJIIIZ(visualSearchViewModel.h).LJJJI();
                            }
                            C1194940h5l c1194940h5l = new C1194940h5l(ResponseCode.SUCCESS, c1194880h5f2, Integer.valueOf(i));
                            VisualSearchViewModel visualSearchViewModel2 = visualSearchViewModel;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("network onNext : ");
                            sb.append(c1194940h5l.LIZ.name());
                            sb.append(" , queue trigger = ");
                            sb.append(visualSearchViewModel2.c);
                            C0Y5L.LIZ("visual_qr_opt", StringBuilderCache.release(sb));
                            visualSearchViewModel2.bl1(c1194940h5l);
                        }
                    });
                }
            }

            {
                Intrinsics.checkNotNullParameter(this, "vm");
                Intrinsics.checkNotNullParameter(sceneKey, "sceneKey");
                this.LIZ = this;
                this.LIZIZ = sceneKey;
                this.LIZJ = iHashCode;
            }
        };
        if (!z) {
            C1183900gnx c1183900gnx = request.LJIIIIZZ;
            KProperty<?>[] kPropertyArr = C1194840h5b.LJJIZ;
            if (((Number) c1183900gnx.getValue(request, kPropertyArr[5])).intValue() == 1 && VSearchResultTextEnable.LIZ() && !this.l && this.q) {
                String[] strArr = VSearchResultTextBlackList.LIZ;
                VisualSearchParams value = al1().getValue();
                if (value != null) {
                    enterFromSecond = value.getEnterFromSecond();
                } else {
                    enterFromSecond = null;
                }
                if (VSearchResultTextBlackList.LIZ(enterFromSecond)) {
                    request.LJJIJIIJI.setValue(request, kPropertyArr[30], 1);
                }
            }
        }
        if (Zk1().getValue() == VisualResultState.OCR_SEARCH) {
            request.LJJIJIIJIL.setValue(request, C1194840h5b.LJJIZ[31], 1);
        } else {
            request.LJJIJIIJIL.setValue(request, C1194840h5b.LJJIZ[31], null);
        }
        this.f.getValue().getClass();
        C1194850h5c.LIZ(request).continueWithTask(requestingTask).continueWithTask(new AContinuationS674S0100000_26(chunkDataObserver, 14), Task.BACKGROUND_EXECUTOR).continueWithTask(new Continuation() { // from class: X.0h5a
            @Override // bolts.Continuation
            public final Object then(Task task) {
                Integer numValueOf;
                Class<?> cls;
                String message;
                int i;
                int cronetInternalErrorCode;
                int i2;
                CronetIOException cronetIOException;
                String message2 = null;
                int errorCode = 0;
                if (task.isCancelled()) {
                    C1194940h5l c1194940h5l = new C1194940h5l(ResponseCode.CANCEL, null, Integer.valueOf(iHashCode));
                    VisualSearchViewModel visualSearchViewModel = this;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("network do cache : ");
                    sb.append(c1194940h5l.LIZ.name());
                    sb.append(", queue trigger = ");
                    sb.append(visualSearchViewModel.c);
                    C0Y5L.LIZ("visual_qr_opt", StringBuilderCache.release(sb));
                    visualSearchViewModel.bl1(c1194940h5l);
                    C1182980gmT c1182980gmT = C1182980gmT.LIZ;
                    SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(sceneKey);
                    searchResultShowEventLJIIIZ.LJIJ();
                    searchResultShowEventLJIIIZ.LJIILIIL("VisualSearchViewModel#cancel");
                    searchResultShowEventLJIIIZ.LJI();
                    if (!Intrinsics.areEqual(requestingTask.c, "qrcode")) {
                        VisionSearchFailMobEvent visionSearchFailMobEvent = new VisionSearchFailMobEvent();
                        visionSearchFailMobEvent.LJLJL("request_cancel");
                        visionSearchFailMobEvent.LJLJLLL(this.al1().getValue());
                        visionSearchFailMobEvent.LJJJLZIJ(str);
                        visionSearchFailMobEvent.LJLL(this.getTabType());
                        visionSearchFailMobEvent.LJLJLJ(z);
                        String str2 = requestingTask.c;
                        if (str2 != null) {
                            int iHashCode2 = str2.hashCode();
                            if (iHashCode2 != -488352086) {
                                if (iHashCode2 != 108404047) {
                                    if (iHashCode2 == 1389383438 && str2.equals("load_more")) {
                                        visionSearchFailMobEvent.LJJI("error_code", "-2");
                                        visionSearchFailMobEvent.LJJI("error_msg", str2);
                                    }
                                } else if (str2.equals("reset")) {
                                    visionSearchFailMobEvent.LJJI("error_code", "-3");
                                    visionSearchFailMobEvent.LJJI("error_msg", str2);
                                }
                            } else if (str2.equals("detection_change")) {
                                visionSearchFailMobEvent.LJJI("error_code", GeckoXAdapter.INVALID_BUCKET_ID);
                                visionSearchFailMobEvent.LJJI("error_msg", str2);
                            }
                        }
                        visionSearchFailMobEvent.post();
                    }
                } else if (task.isFaulted()) {
                    Exception error = task.getError();
                    if ((error instanceof CronetIOException) && (cronetIOException = (CronetIOException) error) != null) {
                        numValueOf = Integer.valueOf(cronetIOException.getCronetInternalErrorCode());
                    } else {
                        numValueOf = null;
                    }
                    if (numValueOf != null && (numValueOf.intValue() == -192 || numValueOf.intValue() == -193 || numValueOf.intValue() == -194 || numValueOf.intValue() == -195)) {
                        C1194940h5l c1194940h5l2 = new C1194940h5l(ResponseCode.EMPTY, null, Integer.valueOf(iHashCode));
                        VisualSearchViewModel visualSearchViewModel2 = this;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("network do cache : ");
                        sb2.append(c1194940h5l2.LIZ.name());
                        sb2.append(" , queue trigger = ");
                        sb2.append(visualSearchViewModel2.c);
                        C0Y5L.LIZ("visual_qr_opt", StringBuilderCache.release(sb2));
                        visualSearchViewModel2.bl1(c1194940h5l2);
                    } else {
                        C1194940h5l c1194940h5l3 = new C1194940h5l(ResponseCode.FAILED, null, Integer.valueOf(iHashCode));
                        VisualSearchViewModel visualSearchViewModel3 = this;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("network do cache : ");
                        sb3.append(c1194940h5l3.LIZ.name());
                        sb3.append(" , queue trigger = ");
                        sb3.append(visualSearchViewModel3.c);
                        C0Y5L.LIZ("visual_qr_opt", StringBuilderCache.release(sb3));
                        visualSearchViewModel3.bl1(c1194940h5l3);
                    }
                    C1182980gmT c1182980gmT2 = C1182980gmT.LIZ;
                    SearchResultShowEvent searchResultShowEventLJIIIZ2 = C1182980gmT.LJIIIZ(sceneKey);
                    searchResultShowEventLJIIIZ2.LJIILLIIL(task.getError());
                    searchResultShowEventLJIIIZ2.LJIJ();
                    searchResultShowEventLJIIIZ2.LJI();
                    VisionSearchFailMobEvent visionSearchFailMobEvent2 = new VisionSearchFailMobEvent();
                    visionSearchFailMobEvent2.LJLJL("network_error");
                    visionSearchFailMobEvent2.LJLJLLL(this.al1().getValue());
                    visionSearchFailMobEvent2.LJLL(this.getTabType());
                    Exception error2 = task.getError();
                    int i3 = 2;
                    if (error2 instanceof NetworkNotAvailabeException) {
                        NetworkNotAvailabeException networkNotAvailabeException = (NetworkNotAvailabeException) error2;
                        errorCode = networkNotAvailabeException.getCronetInternalErrorCode();
                        message2 = networkNotAvailabeException.getMessage();
                    } else if (error2 instanceof CronetIOException) {
                        CronetIOException cronetIOException2 = (CronetIOException) error2;
                        int statusCode = cronetIOException2.getStatusCode();
                        if (statusCode > 0) {
                            cronetInternalErrorCode = cronetIOException2.getCronetInternalErrorCode();
                            i2 = 3;
                        } else {
                            cronetInternalErrorCode = cronetIOException2.getCronetInternalErrorCode();
                            i2 = 2;
                        }
                        String message3 = cronetIOException2.getMessage();
                        if (message3 != null) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append('(');
                            sb4.append(statusCode);
                            sb4.append(')');
                            String strSubstring = message3.substring(0, RangesKt___RangesKt.coerceAtMost(message3.length(), 100));
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            sb4.append(strSubstring);
                            String strRelease = StringBuilderCache.release(sb4);
                            if (!StringsKt__StringsKt.contains$default((CharSequence) message3, (CharSequence) "PROXY_CONNECTION_FAILED", false, 2, (Object) null)) {
                                if (StringsKt__StringsKt.contains$default((CharSequence) message3, (CharSequence) "HTTP2_PROTOCOL_ERROR", false, 2, (Object) null)) {
                                    i3 = 3;
                                } else if (StringsKt__StringsKt.contains$default((CharSequence) message3, (CharSequence) "TTNET_APP_TIMED_OUT", false, 2, (Object) null)) {
                                    i3 = 4;
                                } else {
                                    i3 = cronetInternalErrorCode;
                                }
                            }
                            message2 = strRelease;
                            errorCode = i3;
                        } else {
                            errorCode = cronetInternalErrorCode;
                        }
                        i3 = i2;
                    } else {
                        if (error2 != null) {
                            cls = error2.getClass();
                        } else {
                            cls = null;
                        }
                        if (Intrinsics.areEqual(cls, IOException.class)) {
                            String message4 = error2.getMessage();
                            if (message4 != null) {
                                if (StringsKt__StringsKt.contains$default((CharSequence) message4, (CharSequence) "missing CR", false, 2, (Object) null)) {
                                    errorCode = 4;
                                    i = 3;
                                } else if (StringsKt__StringsKt.contains$default((CharSequence) message4, (CharSequence) "Premature EOF", false, 2, (Object) null)) {
                                    i = 2;
                                    errorCode = 4;
                                } else {
                                    i = 101;
                                    errorCode = 2;
                                }
                            } else {
                                i = 0;
                            }
                            message2 = error2.getMessage();
                            i3 = errorCode;
                            errorCode = i;
                        } else if (error2 instanceof MalformedJsonException) {
                            message2 = error2.getMessage();
                            errorCode = 1;
                            i3 = 4;
                        } else if (error2 instanceof ApiServerException) {
                            ApiException apiException = (ApiException) error2;
                            errorCode = apiException.getErrorCode();
                            message2 = apiException.getMessage();
                            i3 = 5;
                        } else if (error2 != null && (message = error2.getMessage()) != null) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(error2.getClass().getName());
                            sb5.append('(');
                            String strSubstring2 = message.substring(0, RangesKt___RangesKt.coerceAtMost(message.length(), 100));
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            sb5.append(strSubstring2);
                            sb5.append(')');
                            String strRelease2 = StringBuilderCache.release(sb5);
                            if (StringsKt__StringsKt.contains$default((CharSequence) strRelease2, (CharSequence) "TTNET_APP_TIMED_OUT", false, 2, (Object) null)) {
                                message2 = strRelease2;
                                errorCode = 4;
                            } else {
                                message2 = strRelease2;
                            }
                        }
                    }
                    visionSearchFailMobEvent2.LJJI("status", String.valueOf(i3));
                    visionSearchFailMobEvent2.LJJI("error_code", String.valueOf(errorCode));
                    visionSearchFailMobEvent2.LJJI("error_msg", message2);
                    visionSearchFailMobEvent2.LJLJLJ(z);
                    visionSearchFailMobEvent2.LJJJLZIJ(str);
                    visionSearchFailMobEvent2.post();
                    return task;
                }
                return task;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }
}
