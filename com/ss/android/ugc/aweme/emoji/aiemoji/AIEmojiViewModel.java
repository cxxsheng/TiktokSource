package com.ss.android.ugc.aweme.emoji.aiemoji;

import X.AbstractC2256321DCx;
import X.C1737470vCo;
import X.C1737480vCp;
import X.C1741550vJO;
import X.C1844710xzm;
import X.C1DD0;
import X.C1DD1;
import X.C1DD2;
import X.C1DD3;
import X.C1DD4;
import X.C1DD5;
import X.C1DD7;
import X.C1DD9;
import X.C1DDB;
import X.C2256331DCy;
import X.C2256341DCz;
import X.InterfaceC1866720yZH;
import Y.AComparatorS78S0000000_25;
import Y.AComparatorS820S0100000_44;
import Y.AConsumerS121S0100000_34;
import Y.AFunctionS476S0100000_44;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.aiemoji.generate.AIEmojiComposeActivity;
import com.ss.android.ugc.aweme.emoji.experiment.AIEmojiSetting;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApiUtil;
import com.ss.android.ugc.aweme.emoji.xemoji.model.AiEmoji;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.model.AIEmojiRouteParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.ALambdaS128S1200000_48;
import kotlin.jvm.internal.ALambdaS257S0300000_34;
import kotlin.jvm.internal.ALambdaS42S0200100_34;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS6S1500000_12;
import kotlin.jvm.internal.ALambdaS73S1300000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.ALambdaS984S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes44.dex */
public final class AIEmojiViewModel extends ViewModel {
    public static final /* synthetic */ int B = 0;
    public final Lazy A;
    public final long a;
    public final long b;
    public final long d;
    public final long e;
    public final float f;
    public AIEmojiRouteParam j;
    public final String n;
    public final C2256331DCy o;
    public volatile int p;
    public int q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public volatile boolean f9689t;
    public int u;
    public float v;
    public String w;
    public List<String> x;
    public final C1DD7 y;
    public final C1DD1 z;
    public final long c = AIEmojiSetting.LIZ().LIZIZ() * 1000;
    public final float g = AIEmojiSetting.LIZ().LJIIJJI() * 1000;
    public final CompositeDisposable h = new CompositeDisposable();
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(94));
    public final MutableLiveData<Boolean> k = new MutableLiveData<>();
    public final ConcurrentHashMap<String, AiEmoji> l = new ConcurrentHashMap<>();

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, Emoji> f9688m = new LinkedHashMap();

    public final MutableLiveData<AbstractC2256321DCx> dl1() {
        return (MutableLiveData) this.i.getValue();
    }

    public final C1DD9 el1() {
        return (C1DD9) this.A.getValue();
    }

    public final boolean fl1() {
        Boolean value = this.k.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return true;
    }

    public final List<AiEmoji> bl1() {
        Collection<AiEmoji> collectionValues = this.l.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((AiEmoji) obj).LJI) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS78S0000000_25(47)));
    }

    public final List<AiEmoji> cl1() {
        Collection<AiEmoji> collectionValues = this.l.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((AiEmoji) obj).LJFF) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }

    public final List<AiEmoji> gl1() {
        Collection<AiEmoji> collectionValues = this.l.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            AiEmoji aiEmoji = (AiEmoji) obj;
            if (aiEmoji.LJII || aiEmoji.LJI) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS78S0000000_25(48)));
    }

    public final void ml1() {
        boolean z;
        int size = bl1().size();
        Collection<AiEmoji> collectionValues = this.l.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionValues.iterator();
        while (true) {
            z = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (true ^ ((AiEmoji) next).LJII) {
                arrayList.add(next);
            }
        }
        if (size != arrayList.size()) {
            z = false;
        }
        if (z) {
            QmiHandler.removeMessages2(el1(), 3);
            IMLog.i("compile finish, remove message");
            C1DD1 c1dd1 = this.z;
            c1dd1.LIZ = 1.0f;
            ol1(c1dd1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update, ");
            sb.append(this.z.LIZ);
            IMLog.i(StringBuilderCache.release(sb));
            return;
        }
        el1().sendEmptyMessageDelayed(3, (long) this.g);
        IMLog.i("compile not finish, send update message");
    }

    public AIEmojiViewModel() {
        long jLJ = AIEmojiSetting.LIZ().LJ() * 1000;
        this.a = jLJ;
        long jLIZLLL = AIEmojiSetting.LIZ().LIZLLL() * 1000;
        this.b = jLIZLLL;
        this.d = (jLJ - (AIEmojiSetting.LIZ().LIZJ() * 1000)) / jLIZLLL;
        long jLIZ = AIEmojiSetting.LIZ().LIZ() * 1000;
        this.e = jLIZ;
        this.f = jLIZ * AIEmojiSetting.LIZ().LJIIIIZZ();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.n = string;
        this.o = new C2256331DCy();
        this.p = -1;
        this.y = new C1DD7(null);
        this.z = new C1DD1(0);
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 84));
    }

    public final void hl1() {
        int size;
        long jCurrentTimeMillis;
        Long lValueOf;
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        float f;
        float f2;
        Long l;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        C2256331DCy c2256331DCy = this.o;
        if (c2256331DCy.LJI == null) {
            c2256331DCy.LJI = Long.valueOf(jCurrentTimeMillis2);
        }
        C2256331DCy c2256331DCy2 = this.o;
        if (c2256331DCy2.LJ == null) {
            c2256331DCy2.LJ = Long.valueOf(jCurrentTimeMillis2);
        }
        C2256331DCy c2256331DCy3 = this.o;
        if (c2256331DCy3.LIZIZ == null) {
            c2256331DCy3.LIZIZ = Long.valueOf(jCurrentTimeMillis2);
        }
        C2256331DCy aiEmojiMobData = this.o;
        List<String> list = this.x;
        int i = 0;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        int size2 = this.l.size();
        int size3 = bl1().size();
        int size4 = cl1().size();
        Intrinsics.checkNotNullParameter(aiEmojiMobData, "aiEmojiMobData");
        if (size2 > 0 && size3 > 0) {
            i = 1;
        }
        try {
            InterfaceC1866720yZH mobEvent = PlatformAbility.LIZIZ.getMobEvent();
            HashMap map = new HashMap();
            map.put(Scene.SCENE_SERVICE, "generate_all");
            Long l2 = aiEmojiMobData.LIZIZ;
            if (l2 != null) {
                jCurrentTimeMillis = l2.longValue();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            map.put("process_duration", String.valueOf(jCurrentTimeMillis - aiEmojiMobData.LIZ));
            map.put("status", String.valueOf(i));
            map.put("gen_phase", String.valueOf(aiEmojiMobData.LJIIJJI));
            map.put("task_cnt", String.valueOf(size));
            map.put("render_status", String.valueOf(aiEmojiMobData.LIZJ));
            if (aiEmojiMobData.LIZLLL != null && (l = aiEmojiMobData.LJ) != null) {
                Intrinsics.checkNotNull(l);
                long jLongValue5 = l.longValue();
                Long l3 = aiEmojiMobData.LIZLLL;
                Intrinsics.checkNotNull(l3);
                lValueOf = Long.valueOf(jLongValue5 - l3.longValue());
            } else {
                lValueOf = null;
            }
            map.put("poll_duration", String.valueOf(lValueOf));
            map.put("render_cnt", String.valueOf(size2));
            map.put("img_download_cnt", String.valueOf(size4));
            Long l4 = aiEmojiMobData.LJIIIIZZ;
            if (l4 == null && (l4 = aiEmojiMobData.LIZIZ) == null) {
                jLongValue = System.currentTimeMillis();
            } else {
                jLongValue = l4.longValue();
            }
            Long l5 = aiEmojiMobData.LJII;
            if (l5 != null) {
                jLongValue2 = l5.longValue();
            } else {
                jLongValue2 = 0;
            }
            map.put("img_download_duration", String.valueOf(jLongValue - jLongValue2));
            map.put("img_blend_cnt", String.valueOf(size3));
            Long l6 = aiEmojiMobData.LJIIIZ;
            if (l6 == null && (l6 = aiEmojiMobData.LIZIZ) == null) {
                jLongValue3 = System.currentTimeMillis();
            } else {
                jLongValue3 = l6.longValue();
            }
            map.put("fisrt_sticker_data_duration", String.valueOf(jLongValue3 - aiEmojiMobData.LIZ));
            Long l7 = aiEmojiMobData.LJIIJ;
            if (l7 == null && (l7 = aiEmojiMobData.LIZIZ) == null) {
                jLongValue4 = System.currentTimeMillis();
            } else {
                jLongValue4 = l7.longValue();
            }
            map.put("fisrt_sticker_blend_duration", String.valueOf(jLongValue4 - aiEmojiMobData.LIZ));
            float f3 = 0.0f;
            if (size == 0) {
                f = 0.0f;
            } else {
                f = size2 / size;
            }
            map.put("poll_conversion", String.valueOf(f));
            if (size == 0) {
                f2 = 0.0f;
            } else {
                f2 = size4 / size;
            }
            map.put("download_conversion", String.valueOf(f2));
            if (size != 0) {
                f3 = size3 / size;
            }
            map.put("blend_conversion", String.valueOf(f3));
            mobEvent.onEventV3("im_aimoji_tech", map);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.aie.aie5", "mtecaieme", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZJ("mobTechAiEmojiEvent error " + e);
        }
    }

    public final void nl1() {
        this.v += this.g;
        if (!Intrinsics.areEqual(dl1().getValue(), C1DD4.LIZ) && !Intrinsics.areEqual(dl1().getValue(), C1DD3.LIZ) && !(dl1().getValue() instanceof C1DD7) && !(dl1().getValue() instanceof C1DD1) && !(dl1().getValue() instanceof C2256341DCz) && !(dl1().getValue() instanceof C1DD0) && !(dl1().getValue() instanceof C1DD2)) {
            if (dl1().getValue() instanceof C1DD5) {
                ml1();
                return;
            }
            QmiHandler.removeMessages2(el1(), 3);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update finish, ");
            sb.append(dl1().getValue());
            IMLog.i(StringBuilderCache.release(sb));
            C1DD1 c1dd1 = this.z;
            c1dd1.LIZ = 1.0f;
            ol1(c1dd1);
            return;
        }
        if (this.s) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("pollSuccess, ");
            sb2.append(dl1().getValue());
            IMLog.i(StringBuilderCache.release(sb2));
            ml1();
            return;
        }
        float f = this.v;
        if (f >= this.f) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("not update, ");
            sb3.append(this.v);
            sb3.append(' ');
            sb3.append(this.f);
            sb3.append(' ');
            sb3.append(dl1().getValue());
            IMLog.i(StringBuilderCache.release(sb3));
        } else {
            C1DD1 c1dd12 = this.z;
            c1dd12.LIZ = f / this.e;
            ol1(c1dd12);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("update, ");
            sb4.append(this.z.LIZ);
            sb4.append(' ');
            sb4.append(dl1().getValue());
            IMLog.i(StringBuilderCache.release(sb4));
        }
        el1().sendEmptyMessageDelayed(3, (long) this.g);
        IMLog.i("send update message");
    }

    public final void ol1(AbstractC2256321DCx state) {
        Intrinsics.checkNotNullParameter(state, "state");
        ToolsExtKt.runInUIThread(new ALambdaS573S0200000_48(state, this, 11));
    }

    public final void il1(Map<String, Emoji> stickers) {
        List<String> urlList;
        String str;
        Intrinsics.checkNotNullParameter(stickers, "stickers");
        this.o.LJIIJJI = 3;
        for (String str2 : stickers.keySet()) {
            Emoji emoji = stickers.get(str2);
            if (!this.l.containsKey(str2) && emoji != null) {
                AiEmoji aiEmoji = new AiEmoji(emoji, this.n, this.w);
                aiEmoji.LJIIIIZZ = str2;
                this.l.put(str2, aiEmoji);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ch.kb onAiEmojiGenerate add ");
                sb.append(str2);
                IMLog.i(StringBuilderCache.release(sb));
                UrlModel staticUrl = emoji.getStaticUrl();
                if (staticUrl != null && (urlList = staticUrl.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null) {
                    dl1().postValue(new C1DD2(true));
                    final ALambdaS128S1200000_48 aLambdaS128S1200000_48 = new ALambdaS128S1200000_48(this, str2, aiEmoji, 2);
                    C1737480vCp c1737480vCp = new C1737480vCp();
                    c1737480vCp.LIZ = "aigc";
                    c1737480vCp.LIZIZ = str;
                    c1737480vCp.LIZJ = (String) aiEmoji.LJIIJJI.getValue();
                    c1737480vCp.LIZLLL = (String) aiEmoji.LJIIJ.getValue();
                    c1737480vCp.LJ = AIEmojiSetting.LIZ().LJIIL();
                    c1737480vCp.LJII = new AbsDownloadListener() { // from class: X.05gD
                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onSuccessed(DownloadInfo downloadInfo) {
                            super.onSuccessed(downloadInfo);
                            aLambdaS128S1200000_48.invoke(Boolean.TRUE);
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                            super.onFailed(downloadInfo, baseException);
                            aLambdaS128S1200000_48.invoke(Boolean.FALSE);
                        }
                    };
                    C1737470vCo.LIZ(c1737480vCp, "aigc");
                }
            }
        }
    }

    public final void kl1(AIEmojiRouteParam aiParam) {
        Intrinsics.checkNotNullParameter(aiParam, "aiParam");
        this.q = 0;
        this.r = false;
        this.u = 0;
        this.s = false;
        this.f9689t = false;
        this.o.LIZ = System.currentTimeMillis();
        this.w = aiParam.getArtID();
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            ol1(new C1DDB(0));
            return;
        }
        int iLJIIJ = AIEmojiSetting.LIZ().LJIIJ();
        for (int i = 0; i < iLJIIJ; i++) {
            AiEmoji aiEmoji = new AiEmoji(new Emoji(), this.n, this.w);
            aiEmoji.LJII = true;
            aiEmoji.LIZLLL = i;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fake_id");
            sb.append('_');
            sb.append(i);
            this.l.put(StringBuilderCache.release(sb), aiEmoji);
        }
        dl1().postValue(new C2256341DCz(gl1()));
        ol1(C1DD4.LIZ);
        nl1();
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        AIEmojiModel aIEmojiModel = AIEmojiModel.LIZ;
        String imgPath = aiParam.getPhotoPath();
        Intrinsics.checkNotNull(imgPath);
        Intrinsics.checkNotNullParameter(imgPath, "imgPath");
        IIMInternalService.Companion.getClass();
        Disposable disposableSubscribe = C1844710xzm.LIZ().getEmojiService().LJI(imgPath).observeOn(Schedulers.io()).onErrorResumeNext(new AFunctionS476S0100000_44(new ALambdaS520S0200000_48(longRef, this, 14), 3)).flatMap(new AFunctionS476S0100000_44(new ALambdaS257S0300000_34(longRef, this, aiParam, 0), 3)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS520S0200000_48(this, longRef, 15), 3), new AConsumerS121S0100000_34(new ALambdaS520S0200000_48(longRef, this, 16), 3));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.h.add(disposableSubscribe);
    }

    public final boolean jl1(AiEmoji aiEmoji, String str) {
        if (TextUtils.isEmpty(str)) {
            String str2 = AiEmoji.LJIIL;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(aiEmoji.LIZIZ(null)));
            IOUtils.copyFile((String) aiEmoji.LJIIIZ.getValue(), aiEmoji.LIZIZ(str));
            aiEmoji.LJI = true;
            return true;
        }
        String str3 = (String) aiEmoji.LJIIIZ.getValue();
        String strLIZIZ = aiEmoji.LIZIZ(str);
        if (str == null) {
            str = "";
        }
        return Zk1(str3, strLIZIZ, str);
    }

    public final void Yk1(List<AiEmoji> aiEmojiList, Function1<? super C1741550vJO, Unit> callBack) {
        Intrinsics.checkNotNullParameter(aiEmojiList, "aiEmojiList");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.f9689t = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Observable observableFromIterable = Observable.fromIterable(aiEmojiList);
        final ALambdaS932S0100000_48 aLambdaS932S0100000_48 = new ALambdaS932S0100000_48(this, 77);
        Disposable disposableSubscribe = observableFromIterable.takeUntil(new Predicate(aLambdaS932S0100000_48) { // from class: X.1DDA
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS932S0100000_48, "function");
                this.a = aLambdaS932S0100000_48;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).subscribeOn(Schedulers.io()).flatMap(new AFunctionS476S0100000_44(AFLambdaS407S0000000_48.get$arr$(18), 3)).toSortedList(new AComparatorS820S0100000_44(new ALambdaS984S0100000_48(aiEmojiList, (List<AiEmoji>) 15), 3)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS42S0200100_34(this, (AIEmojiViewModel) callBack, (Function1<? super C1741550vJO, Unit>) jCurrentTimeMillis, 0L), 3), new AConsumerS121S0100000_34((AIEmojiViewModel$addAIEmoji$5) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.emoji.aiemoji.AIEmojiViewModel$addAIEmoji$5
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addAIEmoji Error: ");
                sb.append(th.getMessage());
                IMLog.LIZJ(StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }, 3));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.h.add(disposableSubscribe);
    }

    public final void al1(AiEmoji aiEmoji, String str, final Function1<? super Boolean, Unit> onEditCallback) {
        Intrinsics.checkNotNullParameter(aiEmoji, "aiEmoji");
        Intrinsics.checkNotNullParameter(onEditCallback, "onEditCallback");
        if (TextUtils.isEmpty(str)) {
            onEditCallback.invoke(Boolean.valueOf(jl1(aiEmoji, "")));
            return;
        }
        Disposable disposableSubscribe = EmojiApiUtil.LIZ.dirtyWordCheck(str, "aigc").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS73S1300000_48(this, (AIEmojiViewModel) aiEmoji, (AiEmoji) str, (String) onEditCallback, (Function1<? super Boolean, Unit>) 1), 3), new AConsumerS121S0100000_34(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.emoji.aiemoji.AIEmojiViewModel$editEmoji$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                onEditCallback.invoke(Boolean.FALSE);
                return Unit.INSTANCE;
            }
        }, 3));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.h.add(disposableSubscribe);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:8|(1:10)(1:18)|11|(1:13)(1:17)|14|(4:109|20|(1:19)|22)(0)|(4:113|28|(1:27)|30)(0)|33|(8:36|(1:38)|39|(2:47|(4:136|54|141|139)(2:138|53))(2:137|45)|46|140|139|34)|133|55|(2:127|56)|(2:129|57)|(4:131|58|117|59)|111|77|80|(5:121|82|(1:84)|85|(2:87|145)(1:144))(1:143)) */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0253, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0254, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.a.u.aw.em.aie.aie1", "docom4inn2bittpat", "java/io/IOException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x024f A[EXC_TOP_SPLITTER, PHI: r9
      0x024f: PHI (r9v6 java.io.FileOutputStream) = (r9v5 java.io.FileOutputStream), (r9v7 java.io.FileOutputStream), (r9v7 java.io.FileOutputStream) binds: [B:76:0x024d, B:61:0x022a, B:59:0x0225] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0242 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0268 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x029c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0053 A[Catch: Exception -> 0x006f, TRY_ENTER, TryCatch #0 {Exception -> 0x006f, blocks: (B:19:0x0053, B:22:0x006a, B:20:0x0064), top: B:109:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007c A[Catch: Exception -> 0x0095, TRY_ENTER, TryCatch #5 {Exception -> 0x0095, blocks: (B:27:0x007c, B:30:0x0090, B:28:0x0089), top: B:113:0x0089 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean Zk1(java.lang.String r24, java.lang.String r25, java.lang.String r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 696
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.emoji.aiemoji.AIEmojiViewModel.Zk1(java.lang.String, java.lang.String, java.lang.String):boolean");
    }

    public static void ll1(AIEmojiComposeActivity activity, AIEmojiRouteParam aIEmojiRouteParam, List pathList, PublishNoLandingStack publishNoLandingStack, Function1 onEnterEdit) {
        String strRelease;
        String activityVideoType;
        String enterFrom;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pathList, "pathList");
        Intrinsics.checkNotNullParameter(onEnterEdit, "onEnterEdit");
        if (aIEmojiRouteParam != null && (activityVideoType = aIEmojiRouteParam.getActivityVideoType()) != null && activityVideoType.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("im_ai_emoji_");
            if (aIEmojiRouteParam != null) {
                enterFrom = aIEmojiRouteParam.getEnterFrom();
            } else {
                enterFrom = null;
            }
            sb.append(enterFrom);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "im_ai_emoji";
        }
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new ALambdaS6S1500000_12(activity, (AIEmojiComposeActivity) strRelease, (String) pathList, (List<String>) aIEmojiRouteParam, (AIEmojiRouteParam) publishNoLandingStack, (PublishNoLandingStack) onEnterEdit, (Function1<? super Boolean, Unit>) 1));
    }
}
