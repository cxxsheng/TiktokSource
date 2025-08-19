package com.ss.android.ugc.aweme.discover.ui.visionsearch;

import X.AbstractC897200Z1n;
import X.InterfaceC1334580kiz;
import X.InterfaceC411160FxX;
import X.InterfaceC411170FxY;
import Y.AConsumerS97S0100000_9;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.discover.model.SearchAwemeFeedList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS80S0110000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class VisionSearchAwemeModel extends AbstractC897200Z1n<Aweme, SearchAwemeFeedList> implements InterfaceC1334580kiz {
    public boolean a;
    public final InterfaceC411160FxX b;
    public final ArrayList<Aweme> c;
    public String d;

    @Override // X.AbstractC897200Z1n
    public final int LJJJJJ() {
        return 3;
    }

    @Override // X.AbstractC897200Z1n, X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        return this.c;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return this.a;
    }

    @Override // X.InterfaceC1334580kiz
    public final String LJIIIIZZ() {
        String str = this.d;
        if (str == null) {
            return "";
        }
        return str;
    }

    /* renamed from: com.ss.android.ugc.aweme.discover.ui.visionsearch.VisionSearchAwemeModel$loadLatestList$1, reason: invalid class name */
    public static final class AnonymousClass1 implements InterfaceC411170FxY {
        @Override // X.InterfaceC411170FxY
        public final void onFail() {
            Observable.just(0).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(VisionSearchAwemeModel.this, 143), 13));
        }

        public AnonymousClass1() {
        }

        @Override // X.InterfaceC411170FxY
        public final void LIZ(final List<String> data, boolean z) {
            Intrinsics.checkNotNullParameter(data, "data");
            Observable.create(new ObservableOnSubscribe() { // from class: X.0233
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<List<Aweme>> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = data.iterator();
                    while (it.hasNext()) {
                        Object objFromJson = GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), (String) it.next(), (Class<Object>) Aweme.class);
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        arrayList.add(objFromJson);
                    }
                    emitter.onNext(arrayList);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS80S0110000_9(VisionSearchAwemeModel.this, z, 3), 13));
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.discover.ui.visionsearch.VisionSearchAwemeModel$loadMoreList$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2430801 implements InterfaceC411170FxY {
        @Override // X.InterfaceC411170FxY
        public final void onFail() {
            Observable.just(0).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(VisionSearchAwemeModel.this, 144), 13));
        }

        public C2430801() {
        }

        @Override // X.InterfaceC411170FxY
        public final void LIZ(final List<String> data, boolean z) {
            Intrinsics.checkNotNullParameter(data, "data");
            Observable.create(new ObservableOnSubscribe() { // from class: X.0234
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<List<Aweme>> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = data.iterator();
                    while (it.hasNext()) {
                        Object objFromJson = GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), (String) it.next(), (Class<Object>) Aweme.class);
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        arrayList.add(objFromJson);
                    }
                    emitter.onNext(arrayList);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS80S0110000_9(VisionSearchAwemeModel.this, z, 4), 13));
        }
    }

    @Override // X.AbstractC897200Z1n
    public final void LJIL(String str) {
        this.c.clear();
    }

    @Override // X.AbstractC1023460cdB
    public final void loadLatestList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.b.LIZJ(new AnonymousClass1());
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.b.LIZIZ(new C2430801());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.discover.ui.visionsearch.VisionSearchAwemeModel$refreshList$1] */
    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.b.LIZ(new InterfaceC411170FxY() { // from class: com.ss.android.ugc.aweme.discover.ui.visionsearch.VisionSearchAwemeModel.refreshList.1
            @Override // X.InterfaceC411170FxY
            public final void onFail() {
                Observable.just(0).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(VisionSearchAwemeModel.this, 145), 13));
            }

            @Override // X.InterfaceC411170FxY
            public final void LIZ(final List<String> data, boolean z) {
                Intrinsics.checkNotNullParameter(data, "data");
                Observable.create(new ObservableOnSubscribe() { // from class: X.0235
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<List<Aweme>> emitter) {
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it = data.iterator();
                        while (it.hasNext()) {
                            Object objFromJson = GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), (String) it.next(), (Class<Object>) Aweme.class);
                            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                            arrayList.add(objFromJson);
                        }
                        emitter.onNext(arrayList);
                    }
                }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS80S0110000_9(VisionSearchAwemeModel.this, z, 5), 13));
            }
        });
    }

    public VisionSearchAwemeModel(InterfaceC411160FxX dataFetcher) {
        Intrinsics.checkNotNullParameter(dataFetcher, "dataFetcher");
        this.mIsLoading = false;
        this.b = dataFetcher;
        this.c = new ArrayList<>();
        this.d = "";
    }

    public final void LJJLL(List<? extends Aweme> list) {
        int size;
        int size2 = list.size();
        for (int i = 0; i < size2; i++) {
            Aweme aweme = list.get(i);
            ArrayList<Aweme> arrayList = this.c;
            if (arrayList == null) {
                size = 0;
            } else {
                size = arrayList.size();
            }
            if (aweme instanceof Aweme) {
                try {
                    aweme.setRequestId(aweme.getRequestId());
                    AwemeService.LJIJI().LLIIIZ(aweme);
                    IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(aweme.getAid());
                    sb.append('9');
                    iRequestIdServiceLJ.LIZJ(size + i, StringBuilderCache.release(sb), aweme.getRequestId());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.vis6.vis27", "areid", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }
}
