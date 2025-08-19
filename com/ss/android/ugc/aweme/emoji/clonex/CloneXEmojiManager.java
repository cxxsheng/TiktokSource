package com.ss.android.ugc.aweme.emoji.clonex;

import X.C0LKU;
import X.C1734930v8i;
import X.C1739540vG9;
import X.C1739920vGl;
import X.C1740880vIJ;
import X.C1740900vIL;
import X.C1740930vIO;
import X.C1740940vIP;
import X.C1741160vIl;
import X.C1743230vM6;
import X.C1743240vM7;
import X.C1743250vM8;
import X.C1743260vM9;
import X.C1844710xzm;
import X.C1851200yAF;
import X.C2278808pb;
import X.InterfaceC1743320vMF;
import Y.ACallableS421S0100000_34;
import Y.AContinuationS314S0200000_34;
import Y.AContinuationS679S0100000_34;
import android.content.SharedPreferences;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.emoji.clonex.CloneXEmojiManager;
import com.ss.android.ugc.aweme.emoji.clonex.fetcher.ReplyCloneXNetFetcher;
import com.ss.android.ugc.aweme.emoji.clonex.fetcher.State;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXDataState;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXEmojiRawData;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXMultiEmojiRawData;
import com.ss.android.ugc.aweme.emoji.experiment.ImCloneXEmojiExperiment;
import com.ss.android.ugc.aweme.emoji.model.CloneXEmoji;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.service.IImMiscService;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public final class CloneXEmojiManager implements ByteXGenericLifecycleObserver {
    public static final CloneXEmojiManager a;
    public static boolean b;
    public static final int c;
    public static int d;
    public static final MutableLiveData<Integer> e;
    public static final MutableLiveData<Integer> f;
    public static final MutableLiveData<String> g;
    public static Map<String, CloneXEmoji> h;
    public static long i;
    public static final C1740900vIL j;
    public static final C1740880vIJ k;
    public static final C1740930vIO l;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        int i2 = d - 1;
        d = i2;
        if (i2 == 0) {
            C1740900vIL c1740900vIL = j;
            if (c1740900vIL == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selfPresenter");
                c1740900vIL = null;
            }
            c1740900vIL.LIZJ.getClass();
            C1743240vM7 c1743240vM7 = c1740900vIL.LIZLLL;
            if (c1743240vM7.LIZJ == State.RUNNING) {
                c1743240vM7.LIZJ = State.FINISH;
            }
            C1740880vIJ c1740880vIJ = k;
            if (c1740880vIJ == null) {
                Intrinsics.throwUninitializedPropertyAccessException("multiPresenter");
                c1740880vIJ = null;
            }
            c1740880vIJ.LJFF(null);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0vIM] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0vIO] */
    static {
        CloneXEmojiManager cloneXEmojiManager = new CloneXEmojiManager();
        a = cloneXEmojiManager;
        b = true;
        c = 3;
        e = new MutableLiveData<>(0);
        f = new MutableLiveData<>(0);
        g = new MutableLiveData<>();
        h = new LinkedHashMap();
        C0LKU.LIZ().getClass();
        ?? r2 = new InterfaceC1743320vMF<CloneXEmojiRawData>() { // from class: X.0vIO
            @Override // X.InterfaceC1743320vMF
            public final void LIZIZ(final CloneXEmojiRawData data) {
                Intrinsics.checkNotNullParameter(data, "data");
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0vHT
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        List<CloneXEmoji> allXEmojis = data.getAllXEmojis();
                        if (allXEmojis != null) {
                            for (CloneXEmoji cloneXEmoji : allXEmojis) {
                                String stickerId = cloneXEmoji.getStickerId();
                                if (stickerId != null && stickerId.length() != 0) {
                                    Map<String, CloneXEmoji> map = CloneXEmojiManager.h;
                                    String stickerId2 = cloneXEmoji.getStickerId();
                                    if (stickerId2 == null) {
                                        stickerId2 = "";
                                    }
                                    map.put(stickerId2, cloneXEmoji);
                                }
                            }
                        }
                    }
                });
            }

            @Override // X.InterfaceC1743320vMF
            public final void LIZLLL(final String data) {
                Intrinsics.checkNotNullParameter(data, "data");
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0vJ2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (IMExtensionsKt.isNonNullOrEmpty(data)) {
                            CloneXEmojiManager.g.setValue(data);
                        }
                    }
                });
            }

            @Override // X.InterfaceC1743320vMF
            public final String LIZJ(String str) {
                String eTag;
                C1740900vIL c1740900vIL = CloneXEmojiManager.j;
                if (c1740900vIL == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selfPresenter");
                    c1740900vIL = null;
                }
                CloneXEmojiRawData value = c1740900vIL.LIZIZ.getValue();
                if (value == null || (eTag = value.getETag()) == null) {
                    return "";
                }
                return eTag;
            }

            @Override // X.InterfaceC1743320vMF
            public final CloneXEmojiRawData LJ(String str) {
                C1740900vIL c1740900vIL = CloneXEmojiManager.j;
                if (c1740900vIL == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selfPresenter");
                    c1740900vIL = null;
                }
                return c1740900vIL.LIZIZ.getValue();
            }

            @Override // X.InterfaceC1743320vMF
            public final void LIZ(final CloneXEmojiRawData data, String str) {
                Intrinsics.checkNotNullParameter(data, "data");
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0vIN
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Object objFirstOrNull;
                        Integer numValueOf;
                        List<String> urlList;
                        UrlModel iconUrl = data.getIconUrl();
                        Integer numValueOf2 = null;
                        if (iconUrl != null && (urlList = iconUrl.getUrlList()) != null) {
                            objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList);
                        } else {
                            objFirstOrNull = null;
                        }
                        LiveData liveData = CloneXEmojiManager.g;
                        if (!Intrinsics.areEqual(liveData.getValue(), objFirstOrNull)) {
                            liveData.setValue(objFirstOrNull);
                        }
                        MutableLiveData<Integer> mutableLiveData = CloneXEmojiManager.e;
                        Integer value = mutableLiveData.getValue();
                        if (value != null) {
                            numValueOf = Integer.valueOf(value.intValue() + 1);
                        } else {
                            numValueOf = null;
                        }
                        mutableLiveData.setValue(numValueOf);
                        MutableLiveData<Integer> mutableLiveData2 = CloneXEmojiManager.f;
                        Integer value2 = mutableLiveData2.getValue();
                        if (value2 != null) {
                            numValueOf2 = Integer.valueOf(value2.intValue() + 1);
                        }
                        mutableLiveData2.setValue(numValueOf2);
                        if (data.getState() == CloneXDataState.NORMAL) {
                            IIMInternalService.Companion.getClass();
                            IImMiscService miscService = C1844710xzm.LIZ().getMiscService();
                            if (miscService != null) {
                                miscService.forceRefreshActionBar();
                            }
                        }
                        IMLog.i("CloneXEmojiManager 单人表情更新");
                    }
                });
            }
        };
        l = r2;
        ?? r1 = new InterfaceC1743320vMF<CloneXMultiEmojiRawData>() { // from class: X.0vIM
            @Override // X.InterfaceC1743320vMF
            public final void LIZLLL(String data) {
                Intrinsics.checkNotNullParameter(data, "data");
            }

            @Override // X.InterfaceC1743320vMF
            public final void LIZIZ(CloneXEmojiRawData data) {
                Intrinsics.checkNotNullParameter(data, "data");
            }

            @Override // X.InterfaceC1743320vMF
            public final String LIZJ(String str) {
                C1740880vIJ c1740880vIJ = CloneXEmojiManager.k;
                if (c1740880vIJ == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("multiPresenter");
                    c1740880vIJ = null;
                }
                return c1740880vIJ.LIZJ(str);
            }

            @Override // X.InterfaceC1743320vMF
            public final CloneXMultiEmojiRawData LJ(String str) {
                C1740880vIJ c1740880vIJ = CloneXEmojiManager.k;
                if (c1740880vIJ == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("multiPresenter");
                    c1740880vIJ = null;
                }
                return c1740880vIJ.LJ(str);
            }

            @Override // X.InterfaceC1743320vMF
            public final void LIZ(CloneXEmojiRawData data, String str) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(data, "data");
                MutableLiveData<Integer> mutableLiveData = CloneXEmojiManager.e;
                Integer value = mutableLiveData.getValue();
                if (value != null) {
                    numValueOf = Integer.valueOf(value.intValue() + 1);
                } else {
                    numValueOf = null;
                }
                mutableLiveData.setValue(numValueOf);
                IMLog.i("CloneXEmojiManager 多人表情更新");
            }
        };
        EventBusWrapper.register(cloneXEmojiManager);
        ThreadUtils.runOnUiThread(new Runnable() { // from class: com.ss.android.ugc.aweme.emoji.clonex.CloneXEmojiManager.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CloneXEmojiManager.g.observeForever(new C2278808pb(AFLambdaS378S0000000_20.get$arr$(90)));
            }
        });
        j = new C1740900vIL(r2);
        k = new C1740880vIJ(r1);
        new ReplyCloneXNetFetcher(r2);
    }

    public static void LIZ() {
        C1740900vIL c1740900vIL = j;
        if (c1740900vIL == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selfPresenter");
            c1740900vIL = null;
        }
        c1740900vIL.getClass();
        IMLog.i("EmoticonSourceManager", "仔仔表情数据清理");
        c1740900vIL.LIZJ.getClass();
        C1743240vM7 c1743240vM7 = c1740900vIL.LIZLLL;
        if (c1743240vM7.LIZJ == State.RUNNING) {
            c1743240vM7.LIZJ = State.FINISH;
        }
        c1740900vIL.LIZIZ.postValue(null);
        C1740880vIJ c1740880vIJ = k;
        if (c1740880vIJ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiPresenter");
            c1740880vIJ = null;
        }
        c1740880vIJ.LJFF(null);
        c1740880vIJ.LIZIZ.clear();
        e.postValue(-1);
        f.postValue(-1);
        g.postValue("");
        h = new LinkedHashMap();
        i = 0L;
    }

    public static boolean LIZJ(Long l2) {
        if (l2 != null) {
            l2.longValue();
            long jMax = Math.max(Math.max(PlatformAbility.LIZIZ.getProfile().LJJIJ(), l2.longValue()), i);
            i = jMax;
            if (jMax == l2.longValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVirtualAvatarGeneral(C1851200yAF event) {
        C1740900vIL c1740900vIL;
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ();
        C1740880vIJ c1740880vIJ = k;
        C1740900vIL c1740900vIL2 = null;
        if (c1740880vIJ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiPresenter");
            c1740880vIJ = null;
        }
        c1740880vIJ.LJFF(null);
        c1740880vIJ.LIZIZ.clear();
        FileUtils.clearDir(C1741160vIl.LIZ());
        C1740900vIL c1740900vIL3 = j;
        if (c1740900vIL3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selfPresenter");
            c1740900vIL = null;
        } else {
            c1740900vIL = c1740900vIL3;
        }
        c1740900vIL.LIZJ.getClass();
        C1743240vM7 c1743240vM7 = c1740900vIL.LIZLLL;
        if (c1743240vM7.LIZJ == State.RUNNING) {
            c1743240vM7.LIZJ = State.FINISH;
        }
        if (c1740900vIL3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selfPresenter");
        } else {
            c1740900vIL2 = c1740900vIL3;
        }
        c1740900vIL2.LJFF();
        b = false;
        IIMInternalService.Companion.getClass();
        IImMiscService miscService = C1844710xzm.LIZ().getMiscService();
        if (miscService != null) {
            miscService.forceRefreshActionBar();
        }
        EventBusWrapper.post(new Object() { // from class: X.0vI7
        });
    }

    public static List LIZIZ(String str) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        C1740900vIL c1740900vIL = null;
        if (!z) {
            C1740880vIJ c1740880vIJ = k;
            if (c1740880vIJ == null) {
                Intrinsics.throwUninitializedPropertyAccessException("multiPresenter");
                c1740880vIJ = null;
            }
            CloneXMultiEmojiRawData cloneXMultiEmojiRawDataLJIIIZ = c1740880vIJ.LJ(str);
            if (cloneXMultiEmojiRawDataLJIIIZ != null && cloneXMultiEmojiRawDataLJIIIZ.getState() != CloneXDataState.LOADING) {
                List<CloneXEmoji> allXEmojis = cloneXMultiEmojiRawDataLJIIIZ.getAllXEmojis();
                if (allXEmojis != null) {
                    Iterator<T> it = allXEmojis.iterator();
                    while (it.hasNext()) {
                        ((Emoji) it.next()).setStickerInfoSource("avatar");
                    }
                }
                List<CloneXEmoji> allXEmojis2 = cloneXMultiEmojiRawDataLJIIIZ.getAllXEmojis();
                if (allXEmojis2 == null) {
                    allXEmojis2 = CollectionsKt__CollectionsKt.emptyList();
                }
                arrayList.addAll(allXEmojis2);
            }
        }
        C1740900vIL c1740900vIL2 = j;
        if (c1740900vIL2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selfPresenter");
        } else {
            c1740900vIL = c1740900vIL2;
        }
        CloneXEmojiRawData value = c1740900vIL.LIZIZ.getValue();
        if (value != null && value.getState() != CloneXDataState.LOADING) {
            List<CloneXEmoji> allXEmojis3 = value.getAllXEmojis();
            if (allXEmojis3 != null) {
                Iterator<T> it2 = allXEmojis3.iterator();
                while (it2.hasNext()) {
                    ((Emoji) it2.next()).setStickerInfoSource("avatar");
                }
            }
            List<CloneXEmoji> allXEmojis4 = value.getAllXEmojis();
            if (allXEmojis4 == null) {
                allXEmojis4 = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList.addAll(allXEmojis4);
        }
        return arrayList;
    }

    public static void LIZLLL(String str, boolean z, boolean z2) {
        List<CloneXEmoji> allXEmojis;
        Pair pair;
        C1743230vM6 c1743230vM6;
        List<CloneXEmoji> allXEmojis2;
        if (((ImCloneXEmojiExperiment.LIZIZ && ImCloneXEmojiExperiment.LIZJ && ((Number) ImCloneXEmojiExperiment.LIZ.getValue()).intValue() > 0) || (C1739540vG9.LIZ && C1739540vG9.LIZIZ)) && C1734930v8i.LIZ()) {
            C1740880vIJ c1740880vIJ = null;
            if (z) {
                C1740900vIL c1740900vIL = j;
                if (c1740900vIL == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selfPresenter");
                    c1740900vIL = null;
                }
                c1740900vIL.LJFF();
                C1740880vIJ c1740880vIJ2 = k;
                if (c1740880vIJ2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("multiPresenter");
                } else {
                    c1740880vIJ = c1740880vIJ2;
                }
                c1740880vIJ.LJIIIIZZ(str);
                return;
            }
            if (z2) {
                C1740900vIL c1740900vIL2 = j;
                if (c1740900vIL2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selfPresenter");
                    c1740900vIL2 = null;
                }
                if (c1740900vIL2.LIZIZ.getValue() == null) {
                    C1743260vM9 c1743260vM9 = c1740900vIL2.LIZJ;
                    if ((c1743260vM9 instanceof C1743260vM9) && c1743260vM9 != null) {
                        Task.callInBackground(new ACallableS421S0100000_34(c1743260vM9, 2)).continueWith(new AContinuationS314S0200000_34(c1743260vM9, null, 1), Task.UI_THREAD_EXECUTOR);
                    }
                }
                C1740880vIJ c1740880vIJ3 = k;
                if (c1740880vIJ3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("multiPresenter");
                } else {
                    c1740880vIJ = c1740880vIJ3;
                }
                c1740880vIJ.getClass();
                if (str == null || str.length() == 0 || c1740880vIJ.LIZIZ.get(str) != null || !c1740880vIJ.LJII(str)) {
                    return;
                }
                C1743250vM8 first = c1740880vIJ.LJIIJ(str).getFirst();
                first.getClass();
                Task.callInBackground(new ACallableS421S0100000_34(first, 4)).continueWith(new AContinuationS679S0100000_34(first, 4), Task.UI_THREAD_EXECUTOR);
                return;
            }
            C1740900vIL c1740900vIL3 = j;
            if (c1740900vIL3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selfPresenter");
                c1740900vIL3 = null;
            }
            CloneXEmojiRawData value = c1740900vIL3.LIZIZ.getValue();
            if (value != null) {
                CloneXEmojiManager cloneXEmojiManager = a;
                Long avatarVersion = value.getAvatarVersion();
                cloneXEmojiManager.getClass();
                if (!LIZJ(avatarVersion) || System.currentTimeMillis() - C1739920vGl.LIZ().LIZ.getLong("key_clone_x_emoji_net_req_time", -1L) > C0LKU.LIZ().LJFF() * 1000 || (allXEmojis2 = value.getAllXEmojis()) == null || allXEmojis2.isEmpty() || c1740900vIL3.LIZLLL.LIZJ == State.FINISH) {
                    c1740900vIL3.LJFF();
                }
            } else if (c1740900vIL3.LIZIZ.getValue() == null) {
                c1740900vIL3.LIZJ.LIZIZ();
            }
            C1740880vIJ c1740880vIJ4 = k;
            if (c1740880vIJ4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("multiPresenter");
            } else {
                c1740880vIJ = c1740880vIJ4;
            }
            c1740880vIJ.getClass();
            if (str == null || str.length() == 0 || Intrinsics.areEqual(str, C1740940vIP.LIZIZ().getSecUid()) || !c1740880vIJ.LJII(str)) {
                return;
            }
            CloneXMultiEmojiRawData cloneXMultiEmojiRawDataLJIIIZ = c1740880vIJ.LJ(str);
            if (cloneXMultiEmojiRawDataLJIIIZ != null) {
                CloneXEmojiManager cloneXEmojiManager2 = a;
                Long avatarVersion2 = cloneXMultiEmojiRawDataLJIIIZ.getAvatarVersion();
                cloneXEmojiManager2.getClass();
                if (LIZJ(avatarVersion2)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    SharedPreferences sharedPreferences = C1739920vGl.LIZ().LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("key_clone_x_emoji_net_req_time_");
                    sb.append(str);
                    if (jCurrentTimeMillis - sharedPreferences.getLong(StringBuilderCache.release(sb), -1L) <= C0LKU.LIZ().LJFF() * 1000 && (allXEmojis = cloneXMultiEmojiRawDataLJIIIZ.getAllXEmojis()) != null && !allXEmojis.isEmpty() && ((pair = (Pair) ((HashMap) c1740880vIJ.LJ).get(str)) == null || (c1743230vM6 = (C1743230vM6) pair.getSecond()) == null || c1743230vM6.LIZLLL != State.FINISH)) {
                        return;
                    }
                }
                c1740880vIJ.LJIIIIZZ(str);
                return;
            }
            if (str == null || str.length() == 0 || c1740880vIJ.LIZIZ.get(str) != null || !c1740880vIJ.LJII(str)) {
                return;
            }
            c1740880vIJ.LJIIJ(str).getFirst().LIZIZ();
        }
    }
}
