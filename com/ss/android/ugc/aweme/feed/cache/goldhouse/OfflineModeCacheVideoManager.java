package com.ss.android.ugc.aweme.feed.cache.goldhouse;

import X.AnonymousClass0178;
import X.C0G0D;
import X.C0G4M;
import X.C1049360dIx;
import X.C13J7;
import X.C13RX;
import X.C13S7;
import X.C13U1;
import X.C13WO;
import X.C169600eB;
import X.C19873712ia;
import X.C20123313hk;
import X.C20134013jT;
import X.C20166313og;
import X.C20187213s3;
import X.C20191913so;
import X.C2227308hI;
import X.C223900mw;
import X.InterfaceC19892912lg;
import X.InterfaceC20069313Xs;
import X.InterfaceC20188013sB;
import X.InterfaceC20188313sE;
import Y.ACallableS427S0100000_40;
import Y.AConsumerS127S0100000_40;
import Y.AFunctionS472S0100000_40;
import Y.AObjectS92S0200000_40;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.comment.model.CommentVerifyResponse;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.experiment.OfflineModeExperiment;
import com.ss.android.ugc.aweme.experiment.OfflineModeLiteExp;
import com.ss.android.ugc.aweme.experiment.OfflinePBDecodeOptAB;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.DataManager;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.OfflineModeCacheVideoManager;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineKevaUtils;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.comment.OfflineCommentKeva;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.aweme.video.preload.PreloadType;
import com.ss.android.ugc.aweme.video.preload.model.PreloadTaskInfo;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.android.ugc.effectmanager.common.ConcurrentHashSet;
import com.ss.android.ugc.playerkit.model.ExCacheDir;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class OfflineModeCacheVideoManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS338S0000000_40.get$arr$(346));

    public static final class CacheLoader implements InterfaceC20188313sE {
        public FeedItemList LIZ;
        public FeedItemList LIZIZ;
        public boolean LJII;
        public long LJIIIIZZ;
        public int LJIIIZ;
        public FeedItemList LJIIL;
        public int LJIILIIL;
        public boolean LJIILJJIL;
        public boolean LJIIZILJ;
        public int LJIJ;
        public boolean LJIJI;
        public boolean LJIJJ;
        public boolean LJJI;
        public boolean LJJIFFI;
        public int LJJII;
        public boolean LJJIII;
        public int LJJIIZI;
        public final AtomicBoolean LIZJ = new AtomicBoolean(false);
        public final ConcurrentHashSet<String> LIZLLL = new ConcurrentHashSet<>();
        public final ConcurrentHashSet<String> LJ = new ConcurrentHashSet<>();
        public final ConcurrentHashSet<String> LJFF = new ConcurrentHashSet<>();
        public final NextLiveData<Integer> LJI = new NextLiveData<>();
        public int LJIIJ = -1;
        public int LJIIJJI = 100;
        public boolean LJIILL = true;
        public boolean LJIILLIIL = true;
        public final ConcurrentHashSet<String> LJIJJLI = new ConcurrentHashSet<>();
        public final PthreadTimer LJIL = new PthreadTimer("OfflineModeCacheVideoManager$CacheLoader");
        public final Set<TimerTask> LJJ = new LinkedHashSet();
        public int LJJIIJ = 1;
        public JSONObject LJJIIJZLJL = new JSONObject();
        public String LJJIIZ = "";
        public final AtomicBoolean LJJIJ = new AtomicBoolean(false);
        public final List<Aweme> LJJIJIIJI = new ArrayList();

        @Override // X.InterfaceC20188313sE
        public final void LIZ() {
        }

        @Override // X.InterfaceC20188313sE
        public final int LJII() {
            return 0;
        }

        @Override // X.InterfaceC20188313sE
        public final void LJIILLIIL() {
            this.LJII = false;
        }

        @Override // X.InterfaceC20188313sE
        public final long LJIJ() {
            return -1L;
        }

        @Override // X.InterfaceC20188313sE
        public final boolean LJIL(String str) {
            return false;
        }

        @Override // X.InterfaceC20188313sE
        public final void LJJI() {
            this.LJIILL = false;
        }

        @Override // X.InterfaceC20188313sE
        public final void LJJIII() {
        }

        @Override // X.InterfaceC20188313sE
        public final void init() {
        }

        @Override // X.InterfaceC20188313sE
        public final void onRenderFirstFrame() {
        }

        @Override // X.InterfaceC20188313sE
        public final boolean LJ() {
            return this.LJII;
        }

        @Override // X.InterfaceC20188313sE
        public final boolean LJI() {
            return this.LJIILL;
        }

        @Override // X.InterfaceC20188313sE
        public final void LJIIJJI() {
            LJJ();
        }

        @Override // X.InterfaceC20188313sE
        public final boolean LJIIL() {
            return this.LJIJJ;
        }

        @Override // X.InterfaceC20188313sE
        public final int LJIILJJIL() {
            return this.LJIIJ;
        }

        @Override // X.InterfaceC20188313sE
        public final boolean LJJIFFI() {
            return this.LJIILJJIL;
        }

        @Override // X.InterfaceC20188313sE
        public final boolean LJJII() {
            return this.LJIIZILJ;
        }

        @Override // X.InterfaceC20188313sE
        public final long getCacheSize() {
            return this.LJIIIIZZ;
        }

        @Override // X.InterfaceC20188313sE
        public final void LJIILIIL() {
            this.LJIIIIZZ = 0L;
            OfflineKevaUtils.LJIIZILJ(0L);
        }

        @Override // X.InterfaceC20188313sE
        public final InterfaceC19892912lg LJJIIZ() {
            return new C19873712ia();
        }

        @Override // X.InterfaceC20188313sE
        public final void LJJ() {
            this.LJIJJ = false;
            FeedItemList feedItemList = this.LIZ;
            if (feedItemList != null) {
                this.LJIILIIL = 2;
                if (C169600eB.LIZ) {
                    Intrinsics.checkNotNull(feedItemList);
                    LJJIIZI(feedItemList, false);
                } else {
                    Intrinsics.checkNotNull(feedItemList);
                    LJJIJ(feedItemList);
                }
            }
        }

        @Override // X.InterfaceC20188313sE
        public final int LJIJI() {
            if (this.LJI.getValue() == null || this.LJIIJJI == 0) {
                return 0;
            }
            Integer value = this.LJI.getValue();
            int i = this.LJIIJJI;
            if (value != null && value.intValue() == i) {
                this.LJII = false;
            }
            Integer value2 = this.LJI.getValue();
            Intrinsics.checkNotNull(value2);
            return (value2.intValue() * 100) / this.LJIIJJI;
        }

        @Override // X.InterfaceC20188313sE
        public final String getUpdateTime() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            Lazy lazy = OfflineKevaUtils.LIZ;
            String str = simpleDateFormat.format(new Date(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).getLong("cache_time", 0L)));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        @Override // X.InterfaceC20188313sE
        public final void LJIJJ() {
            LIZLLL(true);
            this.LJII = false;
            this.LJI.postValue(0);
            this.LIZJ.set(false);
            this.LJFF.clear();
            this.LJ.clear();
            this.LJIJJLI.clear();
            this.LJIIIZ = 0;
            FeedItemList feedItemListLJI = C20187213s3.LJI();
            this.LIZ = feedItemListLJI;
            if (feedItemListLJI != null) {
                DataManager dataManager = DataManager.LIZ;
                Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.13SL
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<Unit> it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        DataManager dataManager2 = DataManager.LIZ;
                        C13U1.LIZ().LJIIJJI(ExCacheDir.OfflineMode, 1);
                        it.onNext(Unit.INSTANCE);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                observableCreate.observeOn(Schedulers.io()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 52), 21));
            }
            DataManager dataManager2 = DataManager.LIZ;
            Observable observableCreate2 = Observable.create(C0G4M.LIZ);
            Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
            observableCreate2.observeOn(Schedulers.io()).subscribe();
            OfflineKevaUtils.LJIJJ(0);
            this.LIZLLL.clear();
            this.LJIJJ = false;
            this.LJJIIJ = 1;
            this.LJJIJ.set(false);
        }

        public final boolean LJJIL() {
            List<Aweme> items;
            if (!C20134013jT.LIZ(this.LIZ) || this.LJFF.size() == 0) {
                return false;
            }
            FeedItemList feedItemList = this.LIZ;
            if (feedItemList != null && (items = feedItemList.getItems()) != null) {
                for (Aweme aweme : items) {
                    Intrinsics.checkNotNullExpressionValue(this.LJFF.iterator(), "iterator(...)");
                    if (!this.LJFF.contains(aweme.getAid())) {
                        return false;
                    }
                }
            }
            Lazy lazy = OfflineKevaUtils.LIZ;
            OfflineKevaUtils.LJIJ(System.currentTimeMillis());
            if (this.LJIILIIL == 1) {
                C20187213s3.LJIIJ(this.LJIIL, -1);
            } else {
                C20187213s3.LJIIJ(this.LIZ, -1);
            }
            DataManager dataManager = DataManager.LIZ;
            DataManager.LJFF(false, true);
            if (OfflineKevaUtils.LJIIIIZZ() == OfflineKevaUtils.LJIIIZ()) {
                this.LIZJ.set(false);
            }
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object, java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v7, types: [T, java.lang.Object, java.lang.String] */
        @Override // X.InterfaceC20188313sE
        public final void LJIIIIZZ() {
            Observable<CommentVerifyResponse> observableSubscribeOn;
            Observable<CommentVerifyResponse> observableObserveOn;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LJJIIJZLJL);
            Intrinsics.checkNotNullExpressionValue(Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            objectRef.element = Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            JSONObject jSONObject = this.LJJIIJZLJL;
            if (jSONObject != null && jSONObject.length() == 0) {
                ?? string = ((Keva) OfflineCommentKeva.LIZIZ.getValue()).getString("offline_comment_cids", "");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                objectRef.element = string;
            }
            if (((CharSequence) objectRef.element).length() > 0) {
                CommentService.LIZ.getClass();
                Observable<CommentVerifyResponse> observableLJLJJLL = CommentServiceImpl.LLLL().LJLJJLL((String) objectRef.element);
                if (observableLJLJJLL != null && (observableSubscribeOn = observableLJLJJLL.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(Schedulers.io())) != null) {
                    observableObserveOn.subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS908S0100000_24(objectRef, (Ref.ObjectRef<String>) 384), 21), new AConsumerS127S0100000_40((Function1) AFLambdaS383S0000000_25.get$arr$(326), 21));
                }
            }
        }

        public final void LJJIJIL() {
            int size;
            int i = this.LJIIJJI;
            FeedItemList feedItemList = this.LIZ;
            if (feedItemList != null) {
                size = feedItemList.size();
            } else {
                size = 0;
            }
            if (i - size > 0) {
                DataManager dataManager = DataManager.LIZ;
                DataManager.LJ(10).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).doOnError(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(28), 21)).onErrorReturn(new AFunctionS472S0100000_40(new ALambdaS924S0100000_40(this, 53), 8)).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 54), 21));
                return;
            }
            int i2 = this.LJJIIJ - 1;
            this.LJJIIJ = i2;
            int i3 = this.LJIIJJI - (i2 * 10);
            if (i3 <= 0) {
                return;
            }
            DataManager dataManager2 = DataManager.LIZ;
            DataManager.LJ(i3).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).doOnError(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(29), 21)).onErrorReturn(new AFunctionS472S0100000_40(new ALambdaS924S0100000_40(this, 55), 8)).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 56), 21));
        }

        public final void LJJIJLIJ() {
            FeedItemList feedItemListM841clone;
            FeedItemList feedItemList;
            List<Aweme> items;
            FeedItemList feedItemList2;
            List<Aweme> items2;
            if (NetworkUtils.isWifi(AppContextManager.INSTANCE.getApplicationContext()) && C20166313og.LIZ() && !this.LJII) {
                if ((OfflineKevaUtils.LJIIJJI() != 0 || this.LIZLLL.size() > 0) && !this.LIZJ.get()) {
                    boolean z = false;
                    if (OfflineKevaUtils.LJIIJJI() != 0) {
                        if (OfflineKevaUtils.LJIIIIZZ() > 0) {
                            C20187213s3.LIZLLL(true);
                        }
                        if (OfflineKevaUtils.LJIIIIZZ() == 0 && OfflineKevaUtils.LIZLLL() > 0) {
                            DataManager dataManager = DataManager.LIZ;
                            Observable observableCreate = Observable.create(C0G4M.LIZ);
                            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                            observableCreate.observeOn(Schedulers.io()).subscribe();
                            LJFF(false, false);
                            if (OfflineKevaUtils.LJIIIIZZ() > 0) {
                                OfflineKevaUtils.LJIL(0);
                                return;
                            }
                            return;
                        }
                    }
                    if (this.LIZLLL.size() > 0) {
                        FeedItemList feedItemListLJI = C20187213s3.LJI();
                        if (feedItemListLJI != null) {
                            feedItemListM841clone = feedItemListLJI.m841clone();
                        } else {
                            feedItemListM841clone = null;
                        }
                        this.LIZ = feedItemListM841clone;
                        if (feedItemListM841clone != null) {
                            if (this.LJIJJLI.size() == 0 && (feedItemList2 = this.LIZ) != null && (items2 = feedItemList2.getItems()) != null) {
                                for (Aweme aweme : items2) {
                                    if (aweme.getAid() != null) {
                                        this.LJIJJLI.add(aweme.getAid());
                                    }
                                }
                            }
                            if (this.LJFF.size() == 0 && (feedItemList = this.LIZ) != null && (items = feedItemList.getItems()) != null) {
                                for (Aweme aweme2 : items) {
                                    if (aweme2.getAid() != null) {
                                        this.LJFF.add(aweme2.getAid());
                                    }
                                }
                            }
                            this.LJJII = -1;
                            Iterator<String> it = this.LIZLLL.iterator();
                            while (it.hasNext()) {
                                String next = it.next();
                                if (this.LJIJJLI.contains(next)) {
                                    LJJIJL(next);
                                    z = true;
                                }
                            }
                            if (!z) {
                                LJJIJL(null);
                            }
                            int i = this.LJJII;
                            if (i != -1) {
                                C20187213s3.LJIIJ(this.LIZ, i);
                                this.LJJII = -1;
                            }
                        }
                        this.LIZLLL.clear();
                    }
                }
            }
        }

        @Override // X.InterfaceC20188313sE
        public final void LJIIIZ(boolean z) {
            this.LJJIFFI = z;
        }

        @Override // X.InterfaceC20188313sE
        public final void LJIIJ(int i) {
            this.LJIIJ = i;
        }

        @Override // X.InterfaceC20188313sE
        public final void LJIJJLI(boolean z) {
            this.LJIIZILJ = z;
        }

        @Override // X.InterfaceC20188313sE
        public final void LIZLLL(boolean z) {
            this.LJIILLIIL = z;
            this.LJJIJ.set(false);
            if (!z) {
                this.LJIJJ = true;
            }
            C13U1.LIZ().LJJLJ();
        }

        public final void LJJIJIIJI(final Aweme aweme) {
            if (this.LJIJJ || this.LJIIIZ > this.LJIIJJI) {
                return;
            }
            final SimVideoUrlModel simVideoUrlModelLIZJ = C13S7.LIZJ(null, aweme);
            if (simVideoUrlModelLIZJ != null) {
                simVideoUrlModelLIZJ.setSubTag("offline_mode");
            }
            this.LJJIJ.set(true);
            Intrinsics.checkNotNull(simVideoUrlModelLIZJ);
            C13J7.LIZ().LJJLIIIJILLIZJL(simVideoUrlModelLIZJ, Long.MAX_VALUE, new PreloadType() { // from class: X.13SC
                {
                    ExCacheDir exCacheDir = ExCacheDir.OfflineMode;
                }
            }, new InterfaceC20069313Xs() { // from class: X.13s9
                @Override // X.InterfaceC20069313Xs
                public final /* synthetic */ void LIZIZ(int i, String str, String str2, long j, long j2, int i2, int i3) {
                }

                @Override // X.InterfaceC20069313Xs
                public final void LIZ(int i, long j, long j2, String str) {
                    Integer numValueOf;
                    List<Aweme> items;
                    List<Aweme> items2;
                    List<Aweme> items3;
                    int i2;
                    List<Aweme> items4;
                    if (i != 2) {
                        if (i != 7 && i != 8) {
                            if (i == 3) {
                                C20123313hk.LJI("加载缓存预加载结束，失败");
                                this.LIZ.getClass();
                                return;
                            } else {
                                if (i != 5) {
                                    return;
                                }
                                C20123313hk.LJI("加载缓存操作结束，被取消");
                                return;
                            }
                        }
                        return;
                    }
                    OfflineModeCacheVideoManager.CacheLoader cacheLoader = this.LIZ;
                    if (cacheLoader.LJIILLIIL) {
                        return;
                    }
                    if (cacheLoader.LJIJJ) {
                        cacheLoader.LIZLLL(false);
                        return;
                    }
                    if (j2 >= j) {
                        String sourceId = simVideoUrlModelLIZJ.getSourceId();
                        if (TextUtils.isEmpty(sourceId)) {
                            return;
                        }
                        OfflineModeCacheVideoManager.CacheLoader cacheLoader2 = this.LIZ;
                        cacheLoader2.LJJIIZI++;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.LIZ.LJJIIZ);
                        sb.append(sourceId);
                        String strRelease = StringBuilderCache.release(sb);
                        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
                        cacheLoader2.LJJIIZ = strRelease;
                        OfflineModeCacheVideoManager.CacheLoader cacheLoader3 = this.LIZ;
                        int i3 = cacheLoader3.LJJIIZI;
                        if (i3 >= 10) {
                            OfflineReportEvent.LJIIIZ(i3, cacheLoader3.LJJIIZ);
                            OfflineModeCacheVideoManager.CacheLoader cacheLoader4 = this.LIZ;
                            cacheLoader4.LJJIIZI = 0;
                            cacheLoader4.LJJIIZ = "";
                        }
                        if (this.LIZ.LJ.contains(sourceId)) {
                            return;
                        }
                        this.LIZ.LJ.add(sourceId);
                        this.LIZ.LJFF.add(sourceId);
                        this.LIZ.LJIJJLI.add(sourceId);
                        OfflineModeCacheVideoManager.CacheLoader cacheLoader5 = this.LIZ;
                        int i4 = cacheLoader5.LJIIIZ + 1;
                        cacheLoader5.LJIIIZ = i4;
                        int i5 = cacheLoader5.LJIIJJI;
                        if (i4 > i5) {
                            i4 = i5;
                        }
                        cacheLoader5.LJIIIZ = i4;
                        FeedItemList feedItemList = cacheLoader5.LJIIL;
                        if (feedItemList != null && (i2 = cacheLoader5.LJIILIIL) != 2) {
                            if (i2 == 1) {
                                Aweme aweme2 = aweme;
                                FeedItemList feedItemList2 = cacheLoader5.LIZ;
                                if (feedItemList2 != null) {
                                    feedItemList2.getItems();
                                }
                                if (sourceId.equals(aweme2.getAid()) && (items4 = feedItemList.getItems()) != null) {
                                    items4.add(aweme2);
                                }
                                C20187213s3.LJIIJ(this.LIZ.LJIIL, -1);
                                Lazy lazy = OfflineKevaUtils.LIZ;
                                OfflineKevaUtils.LJIJ(System.currentTimeMillis());
                            }
                        } else {
                            FeedItemList feedItemList3 = cacheLoader5.LIZIZ;
                            if (feedItemList3 != null) {
                                Aweme aweme3 = aweme;
                                FeedItemList feedItemList4 = cacheLoader5.LIZ;
                                if (feedItemList4 != null) {
                                    feedItemList4.getItems();
                                }
                                if (sourceId.equals(aweme3.getAid()) && (items3 = feedItemList3.getItems()) != null) {
                                    items3.add(aweme3);
                                }
                            }
                            Lazy lazy2 = OfflineModeCacheVideoManager.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("cacheVideos已经下载过视频 总数 ===== ");
                            FeedItemList feedItemList5 = this.LIZ.LIZIZ;
                            Integer numValueOf2 = null;
                            if (feedItemList5 != null && (items2 = feedItemList5.getItems()) != null) {
                                numValueOf = Integer.valueOf(items2.size());
                            } else {
                                numValueOf = null;
                            }
                            sb2.append(numValueOf);
                            sb2.append("， mFeedItemList size = ");
                            FeedItemList feedItemList6 = this.LIZ.LIZ;
                            if (feedItemList6 != null && (items = feedItemList6.getItems()) != null) {
                                numValueOf2 = Integer.valueOf(items.size());
                            }
                            sb2.append(numValueOf2);
                            StringBuilderCache.release(sb2);
                            C20187213s3.LJIIJ(this.LIZ.LIZIZ, -1);
                            Lazy lazy3 = OfflineKevaUtils.LIZ;
                            OfflineKevaUtils.LJIJ(System.currentTimeMillis());
                        }
                        OfflineModeCacheVideoManager.CacheLoader cacheLoader6 = this.LIZ;
                        long j3 = cacheLoader6.LJIIIIZZ + j2;
                        cacheLoader6.LJIIIIZZ = j3;
                        OfflineKevaUtils.LJIIZILJ(j3);
                        OfflineModeCacheVideoManager.CacheLoader cacheLoader7 = this.LIZ;
                        cacheLoader7.LJI.postValue(Integer.valueOf(cacheLoader7.LJIIIZ));
                        if (AnonymousClass0178.LIZ()) {
                            this.LIZ.LIZIZ(aweme, false);
                        }
                        if (this.LIZ.LJJIL()) {
                            C20123313hk.LJI("加载缓存完成(useStrategyCenter)");
                        }
                        this.LIZ.LJJIJ.set(false);
                        Aweme aweme4 = (Aweme) CollectionsKt__MutableCollectionsKt.removeFirstOrNull(this.LIZ.LJJIJIIJI);
                        if (aweme4 == null) {
                            return;
                        }
                        OfflineModeCacheVideoManager.CacheLoader cacheLoader8 = this.LIZ;
                        if (cacheLoader8.LJ.contains(aweme4.getAid())) {
                            return;
                        }
                        cacheLoader8.LJJIJIIJI(aweme4);
                        return;
                    }
                    C20123313hk.LJI("加载缓存完成，但不完整");
                }
            });
        }

        @Override // X.InterfaceC20188313sE
        public final void LIZJ(int i) {
            Integer numValueOf;
            List<Aweme> items;
            FeedItemList feedItemListLJI = C20187213s3.LJI();
            this.LJIIL = feedItemListLJI;
            if (feedItemListLJI != null && feedItemListLJI.getItems() != null) {
                FeedItemList feedItemList = this.LJIIL;
                if (feedItemList != null && (items = feedItemList.getItems()) != null) {
                    numValueOf = Integer.valueOf(items.size());
                } else {
                    numValueOf = null;
                }
                Intrinsics.checkNotNull(numValueOf);
                this.LJIJ = numValueOf.intValue();
            }
            if (OfflineKevaUtils.LJIIIZ() != OfflineKevaUtils.LJIIIIZZ() && OfflineKevaUtils.LJIIIIZZ() != 0 && this.LJIIL != null) {
                if (i > OfflineKevaUtils.LJIIIIZZ()) {
                    this.LJIIJJI = i - OfflineKevaUtils.LJIIIIZZ();
                    this.LJIILIIL = 1;
                    return;
                } else {
                    if (i >= OfflineKevaUtils.LJIIIIZZ()) {
                        return;
                    }
                    this.LJIIJJI = 0;
                    this.LJIILIIL = 0;
                    return;
                }
            }
            this.LJIIJJI = i;
            this.LJIILIIL = 2;
        }

        public final void LJJIJ(FeedItemList feedItemList) {
            if (this.LJIJJ || this.LJIIIZ > this.LJIIJJI) {
                return;
            }
            if (C223900mw.LIZ && !this.LIZJ.get()) {
                return;
            }
            this.LJIIIIZZ = OfflineKevaUtils.LJ();
            List<Aweme> items = feedItemList.getItems();
            if (items != null) {
                for (final Aweme aweme : items) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aweme = ");
                    sb.append(aweme);
                    C20123313hk.LIZIZ(StringBuilderCache.release(sb));
                    SimVideoUrlModel simVideoUrlModelLIZJ = C13S7.LIZJ(null, aweme);
                    if (simVideoUrlModelLIZJ != null) {
                        simVideoUrlModelLIZJ.setSubTag("offline_mode");
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("VideoUrlModel = ");
                    sb2.append(simVideoUrlModelLIZJ);
                    C20123313hk.LIZIZ(StringBuilderCache.release(sb2));
                    IVideoPreloadManager iVideoPreloadManagerLIZ = C13U1.LIZ();
                    PreloadTaskInfo.Priority priority = PreloadTaskInfo.Priority.PRELOAD_TASK_PRIORITY_LOW;
                    ExCacheDir exCacheDir = ExCacheDir.OfflineMode;
                    String str = "offline_mode." + simVideoUrlModelLIZJ.getSourceId();
                    Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
                    iVideoPreloadManagerLIZ.LIZIZ(simVideoUrlModelLIZJ, new PreloadTaskInfo(Long.MAX_VALUE, priority, new C13RX(exCacheDir, str), new InterfaceC20069313Xs() { // from class: X.13s8
                        @Override // X.InterfaceC20069313Xs
                        public final /* synthetic */ void LIZIZ(int i, String str2, String str3, long j, long j2, int i2, int i3) {
                        }

                        @Override // X.InterfaceC20069313Xs
                        public final void LIZ(int i, long j, long j2, String str2) {
                            Integer numValueOf;
                            List<Aweme> items2;
                            List<Aweme> items3;
                            List<Aweme> items4;
                            int i2;
                            List<Aweme> items5;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("on preload callback keyEvent = ");
                            sb3.append(i);
                            sb3.append(",context = ");
                            sb3.append(str2);
                            sb3.append(" fileSize = ");
                            sb3.append(j);
                            sb3.append(", cacheSize = ");
                            sb3.append(j2);
                            C20123313hk.LIZIZ(StringBuilderCache.release(sb3));
                            if (!TextUtils.isEmpty(str2)) {
                                Intrinsics.checkNotNull(str2);
                                Integer numValueOf2 = null;
                                if (StringsKt__StringsJVMKt.startsWith$default(str2, "offline_mode.", false, 2, null)) {
                                    if (i != 2) {
                                        if (i != 7 && i != 8) {
                                            if (i == 3) {
                                                C20123313hk.LJI("加载缓存预加载结束，失败");
                                                this.LIZ.getClass();
                                                return;
                                            } else {
                                                if (i != 5) {
                                                    return;
                                                }
                                                C20123313hk.LJI("加载缓存操作结束，被取消");
                                                return;
                                            }
                                        }
                                        return;
                                    }
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("on preload callback: download success context = ");
                                    sb4.append(str2);
                                    sb4.append(' ');
                                    C20123313hk.LIZIZ(StringBuilderCache.release(sb4));
                                    OfflineModeCacheVideoManager.CacheLoader cacheLoader = this.LIZ;
                                    if (cacheLoader.LJIILLIIL) {
                                        return;
                                    }
                                    if (cacheLoader.LJIJJ) {
                                        cacheLoader.LIZLLL(false);
                                        return;
                                    }
                                    if (j2 >= j) {
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("real download success context = ");
                                        sb5.append(str2);
                                        sb5.append(' ');
                                        C20123313hk.LIZIZ(StringBuilderCache.release(sb5));
                                        String strSubstring = str2.substring(13);
                                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                        if (TextUtils.isEmpty(strSubstring)) {
                                            return;
                                        }
                                        OfflineModeCacheVideoManager.CacheLoader cacheLoader2 = this.LIZ;
                                        cacheLoader2.LJJIIZI++;
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append(this.LIZ.LJJIIZ);
                                        sb6.append(strSubstring);
                                        String strRelease = StringBuilderCache.release(sb6);
                                        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
                                        cacheLoader2.LJJIIZ = strRelease;
                                        OfflineModeCacheVideoManager.CacheLoader cacheLoader3 = this.LIZ;
                                        int i3 = cacheLoader3.LJJIIZI;
                                        if (i3 >= 10) {
                                            OfflineReportEvent.LJIIIZ(i3, cacheLoader3.LJJIIZ);
                                            OfflineModeCacheVideoManager.CacheLoader cacheLoader4 = this.LIZ;
                                            cacheLoader4.LJJIIZI = 0;
                                            cacheLoader4.LJJIIZ = "";
                                        }
                                        if (this.LIZ.LJ.contains(strSubstring)) {
                                            return;
                                        }
                                        this.LIZ.LJ.add(strSubstring);
                                        this.LIZ.LJFF.add(strSubstring);
                                        this.LIZ.LJIJJLI.add(strSubstring);
                                        OfflineModeCacheVideoManager.CacheLoader cacheLoader5 = this.LIZ;
                                        int i4 = cacheLoader5.LJIIIZ + 1;
                                        cacheLoader5.LJIIIZ = i4;
                                        int i5 = cacheLoader5.LJIIJJI;
                                        if (i4 > i5) {
                                            i4 = i5;
                                        }
                                        cacheLoader5.LJIIIZ = i4;
                                        FeedItemList feedItemList2 = cacheLoader5.LJIIL;
                                        if (feedItemList2 != null && (i2 = cacheLoader5.LJIILIIL) != 2) {
                                            if (i2 == 1) {
                                                Aweme aweme2 = aweme;
                                                FeedItemList feedItemList3 = cacheLoader5.LIZ;
                                                if (feedItemList3 != null) {
                                                    feedItemList3.getItems();
                                                }
                                                if (strSubstring.equals(aweme2.getAid()) && (items5 = feedItemList2.getItems()) != null) {
                                                    items5.add(aweme2);
                                                }
                                                C20187213s3.LJIIJ(this.LIZ.LJIIL, -1);
                                                Lazy lazy = OfflineKevaUtils.LIZ;
                                                OfflineKevaUtils.LJIJ(System.currentTimeMillis());
                                            }
                                        } else {
                                            FeedItemList feedItemList4 = cacheLoader5.LIZIZ;
                                            if (feedItemList4 != null) {
                                                Aweme aweme3 = aweme;
                                                FeedItemList feedItemList5 = cacheLoader5.LIZ;
                                                if (feedItemList5 != null) {
                                                    feedItemList5.getItems();
                                                }
                                                if (strSubstring.equals(aweme3.getAid()) && (items4 = feedItemList4.getItems()) != null) {
                                                    items4.add(aweme3);
                                                }
                                            }
                                            StringBuilder sb7 = StringBuilderCache.get();
                                            sb7.append("cacheVideos已经下载过视频 总数 ===== ");
                                            FeedItemList feedItemList6 = this.LIZ.LIZIZ;
                                            if (feedItemList6 != null && (items3 = feedItemList6.getItems()) != null) {
                                                numValueOf = Integer.valueOf(items3.size());
                                            } else {
                                                numValueOf = null;
                                            }
                                            sb7.append(numValueOf);
                                            sb7.append("， mFeedItemList size = ");
                                            FeedItemList feedItemList7 = this.LIZ.LIZ;
                                            if (feedItemList7 != null && (items2 = feedItemList7.getItems()) != null) {
                                                numValueOf2 = Integer.valueOf(items2.size());
                                            }
                                            sb7.append(numValueOf2);
                                            StringBuilderCache.release(sb7);
                                            C20187213s3.LJIIJ(this.LIZ.LIZIZ, -1);
                                            Lazy lazy2 = OfflineKevaUtils.LIZ;
                                            OfflineKevaUtils.LJIJ(System.currentTimeMillis());
                                        }
                                        OfflineModeCacheVideoManager.CacheLoader cacheLoader6 = this.LIZ;
                                        long j3 = cacheLoader6.LJIIIIZZ + j2;
                                        cacheLoader6.LJIIIIZZ = j3;
                                        OfflineKevaUtils.LJIIZILJ(j3);
                                        OfflineModeCacheVideoManager.CacheLoader cacheLoader7 = this.LIZ;
                                        cacheLoader7.LJI.postValue(Integer.valueOf(cacheLoader7.LJIIIZ));
                                        if (AnonymousClass0178.LIZ()) {
                                            OfflineModeCacheVideoManager.CacheLoader cacheLoader8 = this.LIZ;
                                            Aweme aweme4 = aweme;
                                            Intrinsics.checkNotNull(aweme4);
                                            cacheLoader8.LIZIZ(aweme4, false);
                                        }
                                        if (!this.LIZ.LJJIL()) {
                                            return;
                                        }
                                        C13WO.LIZ("Cache-videos-finished(useStrategyCenter)");
                                        C20123313hk.LJI("加载缓存完成(useStrategyCenter)");
                                        return;
                                    }
                                    C20123313hk.LJI("加载缓存完成，但不完整");
                                }
                            }
                        }
                    }));
                }
            }
        }

        public final void LJJIJL(String str) {
            boolean z;
            Integer numValueOf;
            List<Aweme> items;
            List<Aweme> items2;
            List<Aweme> items3;
            FeedItemList feedItemList;
            if (str != null && (feedItemList = this.LIZ) != null) {
                Iterator it = C0G0D.LIZIZ(feedItemList.getItems()).iterator();
                int i = -1;
                while (it.hasNext()) {
                    Aweme aweme = (Aweme) it.next();
                    i++;
                    if (Intrinsics.areEqual(aweme.getAid(), str)) {
                        try {
                            Intrinsics.checkNotNull(aweme);
                            C13WO.LIZJ(aweme);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.gol2.off11", "filpla6vi", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        it.remove();
                        if (this.LJJII == -1) {
                            this.LJJII = i;
                        }
                        C20134013jT.LIZ(this.LIZ);
                        int i2 = this.LJIIIZ;
                        if (i2 > 0) {
                            this.LJIIIZ = i2 - 1;
                            OfflineKevaUtils.LJIJJ(OfflineKevaUtils.LJIIIIZZ() - 1);
                            OfflineKevaUtils.LJIJJLI(OfflineKevaUtils.LJIIIZ() - 1);
                        }
                    }
                }
            }
            FeedItemList feedItemList2 = this.LIZ;
            if (feedItemList2 != null && (items3 = feedItemList2.getItems()) != null && items3.size() == 0) {
                z = true;
            } else {
                z = false;
            }
            Integer numValueOf2 = null;
            if (z) {
                this.LIZ = null;
                DataManager dataManager = DataManager.LIZ;
                Observable observableCreate = Observable.create(C0G4M.LIZ);
                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                observableCreate.observeOn(Schedulers.io()).subscribe();
                LJFF(false, false);
                return;
            }
            FeedItemList feedItemList3 = this.LIZ;
            if (feedItemList3 != null && (items2 = feedItemList3.getItems()) != null) {
                numValueOf = Integer.valueOf(items2.size());
            } else {
                numValueOf = null;
            }
            Intrinsics.checkNotNull(numValueOf);
            if (numValueOf.intValue() < OfflineKevaUtils.LIZLLL()) {
                if (!this.LIZJ.compareAndSet(false, true)) {
                    return;
                }
                DataManager dataManager2 = DataManager.LIZ;
                final FeedItemList feedItemList4 = this.LIZ;
                final int iLIZLLL = OfflineKevaUtils.LIZLLL();
                Observable observableCreate2 = Observable.create(new ObservableOnSubscribe() { // from class: X.0G4K
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<FeedItemList> it2) {
                        Intrinsics.checkNotNullParameter(it2, "it");
                        try {
                            it2.onNext(DataManager.LIZ.LIZJ(iLIZLLL, feedItemList4, false));
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.ca.gol2.DataManager$appendRemoteFeedOb$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                            it2.onError(e2);
                        }
                    }
                });
                Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
                observableCreate2.subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).doOnError(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(27), 21)).onErrorReturn(new AFunctionS472S0100000_40(new ALambdaS924S0100000_40(this, 50), 8)).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 51), 21));
                return;
            }
            FeedItemList feedItemList5 = this.LIZ;
            if (feedItemList5 != null && (items = feedItemList5.getItems()) != null) {
                numValueOf2 = Integer.valueOf(items.size());
            }
            Intrinsics.checkNotNull(numValueOf2);
            numValueOf2.intValue();
            ABConfig.LIZ.getClass();
            ABConfig.LIZIZ();
        }

        @Override // X.InterfaceC20188313sE
        public final void LJIIZILJ(LifecycleOwner lifecycleOwner, C20191913so houseOpenListener) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            Intrinsics.checkNotNullParameter(houseOpenListener, "houseOpenListener");
        }

        @Override // X.InterfaceC20188313sE
        public final void LJJIIJZLJL(String str, String str2) {
            if (str != null && !"offline_mode".equals(str2)) {
                this.LIZLLL.add(str);
            }
        }

        @Override // X.InterfaceC20188313sE
        public final void LJIILL(FragmentActivity lifecycleOwner, InterfaceC20188013sB offlineModeCacheListener) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            Intrinsics.checkNotNullParameter(offlineModeCacheListener, "offlineModeCacheListener");
            this.LJI.observe(lifecycleOwner, new AObjectS92S0200000_40(this, offlineModeCacheListener, 7), false);
        }

        public final void LJJIIZI(FeedItemList feedItemList, boolean z) {
            Aweme aweme;
            ((ArrayList) this.LJJIJIIJI).addAll(C0G0D.LIZIZ(feedItemList.getItems()));
            if (this.LJIJJ) {
                return;
            }
            this.LJIIIIZZ = OfflineKevaUtils.LJ();
            if (!this.LJJIJ.get() && (aweme = (Aweme) CollectionsKt__MutableCollectionsKt.removeFirstOrNull(this.LJJIJIIJI)) != null && !this.LJ.contains(aweme.getAid())) {
                LJJIJIIJI(aweme);
            }
        }

        public final void LIZIZ(Aweme aweme, boolean z) {
            List<? extends Comment> list;
            int i;
            List<Comment> replyComments;
            User user;
            UrlModel avatarThumb;
            User user2;
            UrlModel avatarThumb2;
            List<CommentImageStruct> imageList;
            List<CommentImageStruct> imageList2;
            CommentImageStruct commentImageStruct;
            UrlModel mediumUrl;
            CommentService.LIZ.getClass();
            Task<CommentItemList> taskLJLJLLL = CommentServiceImpl.LLLL().LJLJLLL(new C1049360dIx(aweme, "", "offline_mode_comment"));
            String aid = aweme.getAid();
            if (aid != null) {
                JSONArray jSONArray = new JSONArray();
                if (taskLJLJLLL != null) {
                    taskLJLJLLL.waitForCompletion();
                    if (taskLJLJLLL.getError() == null) {
                        PthreadTimer pthreadTimer = C20187213s3.LIZ;
                        String data = GsonProtectorUtils.toJson(new Gson(), taskLJLJLLL.getResult());
                        Lazy lazy = OfflineCommentKeva.LIZ;
                        Intrinsics.checkNotNull(data);
                        Intrinsics.checkNotNullParameter(data, "data");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_comment_keva", 1).storeString(aid, data);
                        CommentItemList result = taskLJLJLLL.getResult();
                        if (result != null && (list = result.items) != null) {
                            Iterator<T> it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Comment comment = (Comment) it.next();
                                if (comment != null && (imageList = comment.getImageList()) != null && imageList.size() == 1 && comment != null && (imageList2 = comment.getImageList()) != null && (commentImageStruct = (CommentImageStruct) CollectionsKt___CollectionsKt.getOrNull(imageList2, 0)) != null && (mediumUrl = commentImageStruct.getMediumUrl()) != null) {
                                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(mediumUrl));
                                    lightenImageRequestBuilderLoad.LJJIJ = CacheChoice.CUSTOM;
                                    lightenImageRequestBuilderLoad.LJJJJI = "offline_comment_image";
                                    lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.0WRW
                                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                        public final void onCanceled() {
                                        }

                                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                        public final void onFailed(Throwable th) {
                                        }

                                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                        public final void onProgress(float f) {
                                        }

                                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                        public final void onCompleted(Bitmap bitmap) {
                                            C1275970jCS.LIZ(bitmap);
                                        }
                                    });
                                }
                            }
                            for (Comment comment2 : list) {
                                if (comment2 != null && (user2 = comment2.getUser()) != null && (avatarThumb2 = user2.getAvatarThumb()) != null) {
                                    LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(avatarThumb2));
                                    lightenImageRequestBuilderLoad2.LJJIJ = CacheChoice.CUSTOM;
                                    lightenImageRequestBuilderLoad2.LJJJJI = "offline_comment_image";
                                    lightenImageRequestBuilderLoad2.loadBitmap(new ImageLoadListener() { // from class: X.0WRV
                                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                        public final void onCanceled() {
                                        }

                                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                        public final void onFailed(Throwable th) {
                                        }

                                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                        public final void onProgress(float f) {
                                        }

                                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                        public final void onCompleted(Bitmap bitmap) {
                                            C1275970jCS.LIZ(bitmap);
                                        }
                                    });
                                }
                                if (comment2.getReplyComments() != null && (replyComments = comment2.getReplyComments()) != null) {
                                    for (Comment comment3 : replyComments) {
                                        User user3 = comment3.getUser();
                                        if (user3 != null && user3.getAvatarThumb() != null && (user = comment3.getUser()) != null && (avatarThumb = user.getAvatarThumb()) != null) {
                                            LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(C2227308hI.LIZ(avatarThumb));
                                            lightenImageRequestBuilderLoad3.LJJIJ = CacheChoice.CUSTOM;
                                            lightenImageRequestBuilderLoad3.LJJJJI = "offline_comment_image";
                                            lightenImageRequestBuilderLoad3.loadBitmap(new ImageLoadListener() { // from class: X.0WRV
                                                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                                public final void onCanceled() {
                                                }

                                                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                                public final void onFailed(Throwable th) {
                                                }

                                                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                                public final void onProgress(float f) {
                                                }

                                                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                                public final void onCompleted(Bitmap bitmap) {
                                                    C1275970jCS.LIZ(bitmap);
                                                }
                                            });
                                        }
                                    }
                                }
                            }
                            Iterator<T> it2 = list.iterator();
                            while (it2.hasNext()) {
                                jSONArray.put(((Comment) it2.next()).getCid());
                            }
                            if (z) {
                                String string = ((Keva) OfflineCommentKeva.LIZIZ.getValue()).getString("offline_update_aids", "");
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                String[] strArr = (String[]) StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).toArray(new String[0]);
                                ArrayList arrayList = new ArrayList();
                                for (String str : strArr) {
                                    if (!Intrinsics.areEqual(str, aid)) {
                                        arrayList.add(str);
                                    }
                                }
                                Lazy lazy2 = OfflineCommentKeva.LIZ;
                                String data2 = strArr.toString();
                                Intrinsics.checkNotNullParameter(data2, "data");
                                ((Keva) OfflineCommentKeva.LIZIZ.getValue()).storeString("offline_update_aids", data2);
                            }
                        }
                    } else {
                        throw taskLJLJLLL.getError();
                    }
                }
                JSONObject jSONObject = this.LJJIIJZLJL;
                if (jSONObject != null) {
                    jSONObject.put(aid, jSONArray);
                }
            }
            Lazy lazy3 = OfflineCommentKeva.LIZ;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LJJIIJZLJL);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            ((Keva) OfflineCommentKeva.LIZIZ.getValue()).storeString("offline_comment_cids", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }

        @Override // X.InterfaceC20188313sE
        public final void LJJIIJ(int i, Aweme aweme) {
            File[] fileArrListFiles;
            if (i == 1 && !this.LJJIII) {
                Task.callInBackground(new ACallableS427S0100000_40(this, 3));
            }
            if (AnonymousClass0178.LIZ() && i == 1 && OfflineKevaUtils.LJIIIIZZ() == 0) {
                File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(UGFileUtilsKt.getContext()), "keva/repo/offline_comment_keva");
                Lazy lazy = OfflineCommentKeva.LIZ;
                Context context = UGFileUtilsKt.getContext();
                Intrinsics.checkNotNullParameter(context, "context");
                try {
                    if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                        if (fileArrListFiles.length != 0) {
                            for (File file2 : fileArrListFiles) {
                                if (file2.isDirectory()) {
                                    OfflineCommentKeva.LIZ(context, file2);
                                } else {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.com4.off15", "remcom1alfil3", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            if (OfflineModeLiteExp.LIZ() || OfflineModeExperiment.LIZIZ()) {
                ABConfig.LIZ.getClass();
                if (((Number) ABConfig.LIZJ.getValue()).intValue() == i % 10) {
                    if (((Boolean) OfflinePBDecodeOptAB.LIZ.getValue()).booleanValue()) {
                        Task.callInBackground(new ACallableS427S0100000_40(this, 5));
                    } else {
                        LJJIJLIJ();
                    }
                    Task.callInBackground(new ACallableS427S0100000_40(this, 4));
                }
            }
            if (!C20187213s3.LJII && (OfflineModeLiteExp.LIZ() || OfflineModeExperiment.LIZIZ())) {
                ABConfig.LIZ.getClass();
                if (((Number) ABConfig.LJIJJLI.getValue()).intValue() == i) {
                    Task.callInBackground(new ACallableS427S0100000_40(new TransmitTimerTask() { // from class: X.13s6
                        public CallbackRunnable _d_p;

                        @Override // java.util.TimerTask, java.lang.Runnable
                        public final void run() {
                            try {
                                StackCarrier.replay(this);
                                C20187213s3.LIZ();
                            } finally {
                                StackCarrier.restore(this);
                            }
                        }
                    }, 8));
                }
            }
            if (AnonymousClass0178.LIZ()) {
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                if ((appContextManager.isDouyinLite() && OfflineModeLiteExp.LIZ()) || (!appContextManager.isDouyinLite() && OfflineModeExperiment.LIZIZ())) {
                    ABConfig.LIZ.getClass();
                    if (((Number) ABConfig.LJJ.getValue()).intValue() == i) {
                        LJIIIIZZ();
                    }
                }
            }
        }

        @Override // X.InterfaceC20188313sE
        public final void LJFF(boolean z, boolean z2) {
            JSONObject jSONObject;
            Integer numValueOf;
            FeedItemList feedItemList;
            if (this.LIZJ.get()) {
                return;
            }
            LIZJ(OfflineKevaUtils.LIZLLL());
            if (this.LJIILIIL == 2) {
                C20187213s3.LIZJ(true);
            }
            if (this.LJIIJJI == 0) {
                int iLJIIIIZZ = OfflineKevaUtils.LJIIIIZZ() - OfflineKevaUtils.LIZLLL();
                FeedItemList feedItemList2 = this.LJIIL;
                if (feedItemList2 != null) {
                    List<Aweme> items = feedItemList2.getItems();
                    List<Aweme> listSubList = null;
                    Integer numValueOf2 = null;
                    if (items != null) {
                        numValueOf = Integer.valueOf(items.size());
                    } else {
                        numValueOf = null;
                    }
                    Intrinsics.checkNotNull(numValueOf);
                    if (numValueOf.intValue() > iLJIIIIZZ && (feedItemList = this.LJIIL) != null) {
                        List<Aweme> items2 = feedItemList.getItems();
                        if (items2 != null) {
                            List<Aweme> items3 = feedItemList.getItems();
                            if (items3 != null) {
                                numValueOf2 = Integer.valueOf(items3.size());
                            }
                            Intrinsics.checkNotNull(numValueOf2);
                            listSubList = items2.subList(iLJIIIIZZ, numValueOf2.intValue());
                        }
                        feedItemList.setItems(listSubList);
                    }
                }
                C20187213s3.LJIIJ(this.LJIIL, -1);
                return;
            }
            if (this.LJIILIIL == 2) {
                LJIILIIL();
            }
            if (!z) {
                this.LJII = true;
            }
            this.LJIILLIIL = false;
            this.LJI.postValue(0);
            if (AnonymousClass0178.LIZ() && (jSONObject = this.LJJIIJZLJL) != null && jSONObject.length() == 0) {
                String string = ((Keva) OfflineCommentKeva.LIZIZ.getValue()).getString("offline_comment_cids", "");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (string.length() > 0) {
                    this.LJJIIJZLJL = new JSONObject(string);
                }
            }
            if (AnonymousClass0178.LIZ()) {
                Lazy lazy = OfflineCommentKeva.LIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_comment_keva", 1).storeString("tmp", "begin");
            }
            if (ABManager.getInstance().getBooleanValue(true, "offline_mode_segment_download_exp", 31744, false)) {
                try {
                    this.LJIJI = false;
                    if (this.LIZJ.compareAndSet(false, true)) {
                        C13WO.LIZ("preloadData-start");
                        int i = this.LJIIJJI;
                        if (i - 10 > 0) {
                            LJJIJIL();
                        } else {
                            DataManager dataManager = DataManager.LIZ;
                            DataManager.LJ(i).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).doOnError(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(30), 21)).onErrorReturn(new AFunctionS472S0100000_40(new ALambdaS924S0100000_40(this, 57), 8)).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 58), 21));
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.gol2.off11", "predne", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else {
                try {
                    this.LJIJI = false;
                    if (this.LIZJ.compareAndSet(false, true)) {
                        C13WO.LIZ("preloadData-start");
                        int i2 = this.LJIIJJI;
                        if (i2 - 10 > 0) {
                            DataManager dataManager2 = DataManager.LIZ;
                            DataManager.LJ(10).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).doOnError(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(31), 21)).onErrorReturn(new AFunctionS472S0100000_40(new ALambdaS924S0100000_40(this, 59), 8)).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 60), 21));
                            DataManager.LJ(this.LJIIJJI - 10).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).doOnError(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(32), 21)).onErrorReturn(new AFunctionS472S0100000_40(new ALambdaS924S0100000_40(this, 61), 8)).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 62), 21));
                        } else {
                            DataManager dataManager3 = DataManager.LIZ;
                            DataManager.LJ(i2).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).doOnError(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(33), 21)).onErrorReturn(new AFunctionS472S0100000_40(new ALambdaS924S0100000_40(this, 63), 8)).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 64), 21));
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.ca.gol2.off11", "predol", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            this.LJFF.clear();
            this.LJIJJLI.clear();
            this.LJIIIZ = 0;
            this.LJIILJJIL = z;
            this.LJIILL = z2;
        }

        public final void LJJIJIIJIL(FeedItemList feedItemList, boolean z, boolean z2) {
            List<Aweme> items;
            List<Aweme> items2;
            List<Aweme> items3;
            Integer numValueOf;
            List<Aweme> items4;
            List<Aweme> items5;
            List<Aweme> items6;
            List<Aweme> items7;
            this.LJIILLIIL = false;
            if (C20134013jT.LIZ(feedItemList)) {
                DataManager dataManager = DataManager.LIZ;
                DataManager.LJFF = 0;
                DataManager.LJFF(false, true);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("caching:");
                sb.append(feedItemList.size());
                C13WO.LIZ(StringBuilderCache.release(sb));
                FeedItemList feedItemListM841clone = null;
                Integer numValueOf2 = null;
                if (z) {
                    FeedItemList feedItemList2 = this.LIZ;
                    if (feedItemList2 != null && (items7 = feedItemList2.getItems()) != null) {
                        Iterator<T> it = items7.iterator();
                        while (it.hasNext()) {
                            String aid = ((Aweme) it.next()).getAid();
                            Iterator it2 = C0G0D.LIZIZ(feedItemList.getItems()).iterator();
                            while (it2.hasNext()) {
                                if (Intrinsics.areEqual(((Aweme) it2.next()).getAid(), aid)) {
                                    it2.remove();
                                }
                            }
                        }
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("mFeedItemList size =");
                    FeedItemList feedItemList3 = this.LIZ;
                    if (feedItemList3 != null && (items6 = feedItemList3.getItems()) != null) {
                        numValueOf = Integer.valueOf(items6.size());
                    } else {
                        numValueOf = null;
                    }
                    sb2.append(numValueOf);
                    sb2.append(", 下载的feedItemList size = ");
                    List<Aweme> items8 = feedItemList.getItems();
                    if (items8 != null) {
                        numValueOf2 = Integer.valueOf(items8.size());
                    }
                    sb2.append(numValueOf2);
                    StringBuilderCache.release(sb2);
                    FeedItemList feedItemList4 = this.LIZ;
                    if (feedItemList4 != null && (items5 = feedItemList4.getItems()) != null) {
                        items5.addAll(C0G0D.LIZIZ(feedItemList.getItems()));
                    }
                    FeedItemList feedItemList5 = this.LIZ;
                    if (feedItemList5 != null && (items4 = feedItemList5.getItems()) != null) {
                        int size = items4.size();
                        OfflineKevaUtils.LJIJJLI(size);
                        if (this.LJIILIIL == 1) {
                            OfflineKevaUtils.LJIJJLI(this.LJIJ + size);
                        }
                        if (!ABManager.getInstance().getBooleanValue(true, "offline_mode_segment_download_exp", 31744, false)) {
                            this.LJIIJJI = size;
                        }
                    }
                } else {
                    this.LIZ = feedItemList;
                    if (this.LJIJI && (items3 = feedItemList.getItems()) != null) {
                        OfflineKevaUtils.LJIJJLI(items3.size());
                    }
                    FeedItemList feedItemList6 = this.LIZ;
                    Intrinsics.checkNotNull(feedItemList6);
                    FeedItemList feedItemListM841clone2 = feedItemList6.m841clone();
                    this.LIZIZ = feedItemListM841clone2;
                    if (feedItemListM841clone2 != null && (items2 = feedItemListM841clone2.getItems()) != null) {
                        items2.clear();
                    }
                    if (z2) {
                        FeedItemList feedItemListLJI = C20187213s3.LJI();
                        if (feedItemListLJI != null) {
                            feedItemListM841clone = feedItemListLJI.m841clone();
                        }
                        this.LIZIZ = feedItemListM841clone;
                        if (feedItemListM841clone != null && (items = feedItemListM841clone.getItems()) != null) {
                            for (Aweme aweme : items) {
                                if (aweme.getAid() != null) {
                                    this.LJ.add(aweme.getAid());
                                }
                            }
                        }
                    }
                }
                if (C169600eB.LIZ) {
                    LJJIIZI(feedItemList, true);
                } else {
                    LJJIJ(feedItemList);
                }
                C13WO.LIZ("preloadData-finished");
            }
        }
    }

    @JvmStatic
    public static final InterfaceC20188313sE LIZ() {
        return (InterfaceC20188313sE) LIZ.getValue();
    }
}
