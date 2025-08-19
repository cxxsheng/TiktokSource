package com.ss.android.ugc.aweme.dsp.bridge.music.chart;

import X.C1339190kqQ;
import X.C2199881AwZ;
import X.C2211381Ba1;
import X.C2281841EDb;
import X.C2281911EDi;
import Y.AConsumerS136S0100000_49;
import android.graphics.Typeface;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.dsp.IDspApiHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS58S2100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes46.dex */
public final class MusicChartDetailViewModel extends ViewModel {
    public String a;
    public C2211381Ba1 b;
    public final MutableLiveData<LinkedHashMap<String, C1339190kqQ>> c;
    public final MutableLiveData d;
    public final MutableLiveData<List<Aweme>> e;
    public final MutableLiveData f;
    public final MutableLiveData<Typeface> g;
    public final MutableLiveData h;
    public final MutableLiveData<Aweme> i;
    public final MutableLiveData j;
    public final MutableLiveData<C1339190kqQ> k;
    public final MutableLiveData l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<C1339190kqQ> f9582m;
    public final MutableLiveData n;
    public final MutableLiveData<Boolean> o;
    public final MutableLiveData p;
    public Disposable q;
    public IDetailFeedContext<DetailFeedParam> r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9583t;
    public final Lazy u;

    /* JADX WARN: Multi-variable type inference failed */
    public final Integer Yk1() {
        String aid;
        HashMap map = (HashMap) this.f9583t.getValue();
        Aweme aweme = (Aweme) this.j.getValue();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        return (Integer) map.get(aid);
    }

    public final void bl1() {
        String str;
        C2211381Ba1 c2211381Ba1;
        String str2;
        if (this.d.getValue() == 0) {
            Disposable disposable = this.q;
            if ((disposable != null && !disposable.isDisposed()) || (str = this.a) == null || (c2211381Ba1 = this.b) == null || (str2 = c2211381Ba1.LIZ) == null) {
                return;
            }
            cl1(this, str, str2);
        }
    }

    public MusicChartDetailViewModel() {
        MutableLiveData<LinkedHashMap<String, C1339190kqQ>> mutableLiveData = new MutableLiveData<>();
        this.c = mutableLiveData;
        this.d = mutableLiveData;
        MutableLiveData<List<Aweme>> mutableLiveData2 = new MutableLiveData<>();
        this.e = mutableLiveData2;
        this.f = mutableLiveData2;
        MutableLiveData<Typeface> mutableLiveData3 = new MutableLiveData<>();
        this.g = mutableLiveData3;
        this.h = mutableLiveData3;
        MutableLiveData<Aweme> mutableLiveData4 = new MutableLiveData<>();
        this.i = mutableLiveData4;
        this.j = mutableLiveData4;
        MutableLiveData<C1339190kqQ> mutableLiveData5 = new MutableLiveData<>();
        this.k = mutableLiveData5;
        this.l = mutableLiveData5;
        MutableLiveData<C1339190kqQ> mutableLiveData6 = new MutableLiveData<>();
        this.f9582m = mutableLiveData6;
        this.n = mutableLiveData6;
        MutableLiveData<Boolean> mutableLiveData7 = new MutableLiveData<>();
        this.o = mutableLiveData7;
        this.p = mutableLiveData7;
        this.f9583t = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(201));
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(284));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void al1() {
        C1339190kqQ c1339190kqQ;
        String str;
        String enterFrom;
        Music music;
        Integer num;
        Long lValueOf;
        String musicName;
        String uid;
        User author;
        FeedParam feedParamLJJIL;
        FeedParam feedParamLJJIL2;
        HashMap<String, String> map;
        String string;
        Music music2;
        if (this.d.getValue() != 0) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.d.getValue();
            String aid = null;
            if (linkedHashMap != null) {
                C1339190kqQ c1339190kqQ2 = (C1339190kqQ) this.l.getValue();
                if (c1339190kqQ2 != null && (music2 = c1339190kqQ2.LIZ) != null) {
                    string = Long.valueOf(music2.getId()).toString();
                } else {
                    string = null;
                }
                c1339190kqQ = (C1339190kqQ) linkedHashMap.get(string);
            } else {
                c1339190kqQ = null;
            }
            IDetailFeedContext<DetailFeedParam> iDetailFeedContext = this.r;
            if (iDetailFeedContext != null && (feedParamLJJIL2 = iDetailFeedContext.LJJIL()) != null && (map = feedParamLJJIL2.logExtra) != null) {
                str = map.get("page");
            } else {
                str = null;
            }
            IDetailFeedContext<DetailFeedParam> iDetailFeedContext2 = this.r;
            if (iDetailFeedContext2 != null && (feedParamLJJIL = iDetailFeedContext2.LJJIL()) != null) {
                enterFrom = feedParamLJJIL.getEnterFrom();
            } else {
                enterFrom = null;
            }
            if (c1339190kqQ != null) {
                music = c1339190kqQ.LIZ;
            } else {
                music = null;
            }
            Aweme aweme = (Aweme) this.j.getValue();
            if (c1339190kqQ != null) {
                num = c1339190kqQ.LIZJ;
            } else {
                num = null;
            }
            Integer numYk1 = Yk1();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("page", str);
            if (music != null) {
                lValueOf = Long.valueOf(music.getId());
            } else {
                lValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("music_id", lValueOf);
            if (music != null) {
                musicName = music.getMusicName();
            } else {
                musicName = null;
            }
            eventMapBuilderNewBuilder.appendParam("music_name", musicName);
            if (aweme != null && (author = aweme.getAuthor()) != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", uid);
            if (aweme != null) {
                aid = aweme.getAid();
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            eventMapBuilderNewBuilder.appendParam("song_order", num);
            eventMapBuilderNewBuilder.appendParam("video_order", numYk1);
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_music_list_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartLogUtil", "com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartLogUtil", "logShowMusicListEntrance", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/music/model/Music;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Integer;Ljava/lang/Integer;)V", "0");
        }
    }

    public final synchronized void el1(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.e.setValue(list);
    }

    public final void dl1(String str) {
        if (str != null && !((HashMap) this.f9583t.getValue()).containsKey(str)) {
            ((HashMap) this.f9583t.getValue()).put(str, Integer.valueOf(((HashMap) this.f9583t.getValue()).size()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String Zk1(String musicId) {
        Collection collectionValues;
        List list;
        Music music;
        String string;
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.d.getValue();
        if (linkedHashMap == null || (collectionValues = linkedHashMap.values()) == null || (list = CollectionsKt___CollectionsKt.toList(collectionValues)) == null) {
            return null;
        }
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                Music music2 = ((C1339190kqQ) it.next()).LIZ;
                if (music2 != null) {
                    string = Long.valueOf(music2.getId()).toString();
                } else {
                    string = null;
                }
                if (Intrinsics.areEqual(string, musicId)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= list.size() - 1 || (music = ((C1339190kqQ) list.get(i + 1)).LIZ) == null) {
            return null;
        }
        return Long.valueOf(music.getId()).toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void cl1(MusicChartDetailViewModel musicChartDetailViewModel, String sessionId, String str) {
        String string;
        LinkedHashMap<String, C1339190kqQ> linkedHashMapLIZJ;
        IDspApiHelper iDspApiHelper;
        Music music;
        musicChartDetailViewModel.getClass();
        synchronized (MusicChartManager.LIZ) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            C2281911EDi c2281911EDi = (C2281911EDi) MusicChartManager.LJI().get(sessionId);
            string = null;
            if (c2281911EDi != null) {
                linkedHashMapLIZJ = c2281911EDi.LIZJ();
            } else {
                linkedHashMapLIZJ = null;
            }
        }
        if (linkedHashMapLIZJ != null) {
            C1339190kqQ c1339190kqQ = (C1339190kqQ) musicChartDetailViewModel.l.getValue();
            if (c1339190kqQ != null && (music = c1339190kqQ.LIZ) != null) {
                string = Long.valueOf(music.getId()).toString();
            }
            C1339190kqQ c1339190kqQ2 = linkedHashMapLIZJ.get(string);
            if (c1339190kqQ2 != null) {
                musicChartDetailViewModel.k.postValue(c1339190kqQ2);
            }
            musicChartDetailViewModel.c.setValue(linkedHashMapLIZJ);
            musicChartDetailViewModel.al1();
            return;
        }
        Disposable disposable = musicChartDetailViewModel.q;
        if ((disposable != null && !disposable.isDisposed()) || (iDspApiHelper = (IDspApiHelper) C2199881AwZ.LIZ(Reflection.getOrCreateKotlinClass(IDspApiHelper.class))) == null) {
            return;
        }
        musicChartDetailViewModel.q = RxExtKt.io2main(iDspApiHelper.LJFF(C2281841EDb.LIZ().LIZJ(), str, null, false)).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS58S2100000_49(musicChartDetailViewModel, str, sessionId, 1), 80), new AConsumerS136S0100000_49((Function1) AFLambdaS383S0000000_25.get$arr$(299), 80));
    }
}
