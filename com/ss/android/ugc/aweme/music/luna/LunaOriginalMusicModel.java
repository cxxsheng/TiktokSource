package com.ss.android.ugc.aweme.music.luna;

import X.AbstractC1023460cdB;
import X.C1008460cEz;
import X.C10W6;
import X.C1349350l6o;
import X.C1349360l6p;
import X.C2187981AdN;
import X.C960430azW;
import X.InterfaceC410620Fwf;
import Y.ACallableS10S2000000_40;
import Y.AConsumerS133S0100000_46;
import android.os.Message;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.dsp.ILunaExtService;
import com.ss.android.ugc.aweme.miniluna.LunaApiService;
import com.ss.android.ugc.aweme.miniluna.LunaExtService;
import com.ss.android.ugc.aweme.miniluna.idl.artist.ArtistTrackResponse;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMedia;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaStats;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMyTrackState;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrack;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.music.model.PerformanceInfoList;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS36S0310000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LunaOriginalMusicModel extends AbstractC1023460cdB<Track, ArtistTrackResponse> {
    public final MutableLiveData<PerformanceInfoList> a;
    public final MutableLiveData b;
    public final Lazy c;

    @Override // X.AbstractC1023460cdB
    public final boolean needCheckEmptyForQueryType() {
        return false;
    }

    @Override // X.C0G80
    public final Object getData() {
        return this.mData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        ArtistTrackResponse artistTrackResponse = (ArtistTrackResponse) this.mData;
        if (artistTrackResponse == null || !artistTrackResponse.getHasMore()) {
            return false;
        }
        return true;
    }

    @Override // X.C0G80
    public final void onUnbind() {
        super.onUnbind();
        ((CompositeDisposable) this.c.getValue()).dispose();
    }

    public LunaOriginalMusicModel() {
        MutableLiveData<PerformanceInfoList> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        this.b = mutableLiveData;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(498));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Track> getItems() {
        List<NetTrack> tracks;
        ArtistTrackResponse artistTrackResponse = (ArtistTrackResponse) this.mData;
        if (artistTrackResponse == null || (tracks = artistTrackResponse.getTracks()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(tracks, 10));
        Iterator<T> it = tracks.iterator();
        while (it.hasNext()) {
            arrayList.add(ILunaExtService.DefaultImpls.getTrack$default(LunaExtService.LIZLLL(), (NetTrack) it.next(), null, 2, null));
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        String nextCursor;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        ArtistTrackResponse artistTrackResponse = (ArtistTrackResponse) this.mData;
        if (artistTrackResponse == null || (nextCursor = artistTrackResponse.getNextCursor()) == null) {
            nextCursor = "0";
        }
        LJIILIIL(str, nextCursor);
    }

    @Override // X.C0G80, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Object obj;
        Object obj2;
        resetLoadingStatus(message);
        ArtistTrackResponse artistTrackResponse = null;
        if (message != null) {
            obj = message.obj;
        } else {
            obj = null;
        }
        if (obj instanceof Exception) {
            Object obj3 = message.obj;
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type java.lang.Exception");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj3);
            List<InterfaceC410620Fwf> list = this.mNotifyListeners;
            if (list != null) {
                for (InterfaceC410620Fwf interfaceC410620Fwf : list) {
                    Object obj4 = message.obj;
                    Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type java.lang.Exception");
                    interfaceC410620Fwf.onFailed((Exception) obj4);
                }
                return;
            }
            return;
        }
        if (!needInterceptHandleData()) {
            if (message != null) {
                obj2 = message.obj;
            } else {
                obj2 = null;
            }
            if (obj2 instanceof ArtistTrackResponse) {
                artistTrackResponse = (ArtistTrackResponse) obj2;
            }
            handleData(artistTrackResponse);
            List<InterfaceC410620Fwf> list2 = this.mNotifyListeners;
            if (list2 != null) {
                Iterator<InterfaceC410620Fwf> it = list2.iterator();
                while (it.hasNext()) {
                    it.next().onSuccess();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        String nextCursor;
        Intrinsics.checkNotNullParameter(params, "params");
        List<Track> items = getItems();
        boolean z = false;
        if (items != null && items.isEmpty()) {
            z = true;
        }
        String str = "0";
        if (z) {
            Object obj = params[1];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            String str2 = (String) obj;
            ArtistTrackResponse artistTrackResponse = (ArtistTrackResponse) this.mData;
            if (artistTrackResponse != null && (nextCursor = artistTrackResponse.getNextCursor()) != null) {
                str = nextCursor;
            }
            LJIILIIL(str2, str);
            return;
        }
        this.a.setValue(null);
        Object obj2 = params[1];
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
        LJIILIIL((String) obj2, "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1 */
    @Override // X.C0G80
    /* renamed from: LJIILL, reason: merged with bridge method [inline-methods] */
    public final void handleData(ArtistTrackResponse artistTrackResponse) {
        boolean z;
        T t2;
        List<NetTrack> tracks;
        if (artistTrackResponse == 0) {
            z = true;
        } else {
            z = false;
        }
        this.mIsNewDataEmpty = z;
        String str = "refresh";
        if (!z) {
            int i = this.mListQueryType;
            if (i != 1) {
                if (i == 4) {
                    C1349360l6p.LIZ();
                    C1349350l6o.LJIIIIZZ(true, "loadmore", new C960430azW(null, 3));
                    ArrayList arrayList = new ArrayList();
                    ArtistTrackResponse artistTrackResponse2 = (ArtistTrackResponse) this.mData;
                    if (artistTrackResponse2 != null && (tracks = artistTrackResponse2.getTracks()) != null) {
                        arrayList.addAll(tracks);
                    }
                    if (artistTrackResponse != 0) {
                        List<NetTrack> tracks2 = artistTrackResponse.getTracks();
                        if (tracks2 != null) {
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(tracks2, 10));
                            for (NetTrack netTrack : tracks2) {
                                LunaBaseResponse.Companion.getClass();
                                netTrack.setRequestId(C2187981AdN.LIZ(artistTrackResponse));
                                arrayList2.add(Unit.INSTANCE);
                            }
                            arrayList.addAll(tracks2);
                        }
                        artistTrackResponse.setTracks(arrayList);
                        t2 = artistTrackResponse;
                    } else {
                        t2 = 0;
                    }
                    this.mData = t2;
                    return;
                }
                return;
            }
            C1349360l6p.LIZ();
            C1349350l6o.LJIIIIZZ(true, "refresh", new C960430azW(null, 3));
            if (artistTrackResponse != 0) {
                List<NetTrack> tracks3 = artistTrackResponse.getTracks();
                if (tracks3 != null) {
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(tracks3, 10));
                    for (NetTrack netTrack2 : tracks3) {
                        LunaBaseResponse.Companion.getClass();
                        netTrack2.setRequestId(C2187981AdN.LIZ(artistTrackResponse));
                        arrayList3.add(Unit.INSTANCE);
                    }
                }
            } else {
                artistTrackResponse = 0;
            }
            this.mData = artistTrackResponse;
            return;
        }
        C1349360l6p.LIZ();
        if (this.mListQueryType != 1) {
            str = "loadmore";
        }
        C1349350l6o.LJIIIIZZ(false, str, new C960430azW("mediaList is null", 2));
    }

    public final void LJIILIIL(String str, String str2) {
        if (C10W6.LJIIIZ()) {
            return;
        }
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS10S2000000_40(str, str2, 0), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIJJ(String id, boolean z) {
        List<NetTrack> tracks;
        Object next;
        NetMyTrackState state;
        Intrinsics.checkNotNullParameter(id, "id");
        ArtistTrackResponse artistTrackResponse = (ArtistTrackResponse) this.mData;
        if (artistTrackResponse != null && (tracks = artistTrackResponse.getTracks()) != null) {
            Iterator<T> it = tracks.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((NetTrack) next).getId(), id)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            NetTrack netTrack = (NetTrack) next;
            if (netTrack != null && (state = netTrack.getState()) != null) {
                state.setCollected(Boolean.valueOf(z));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIZILJ(String id, boolean z) {
        List<NetTrack> tracks;
        Object next;
        NetMediaStats stats;
        int iIntValue;
        int i;
        Intrinsics.checkNotNullParameter(id, "id");
        ArtistTrackResponse artistTrackResponse = (ArtistTrackResponse) this.mData;
        if (artistTrackResponse != null && (tracks = artistTrackResponse.getTracks()) != null) {
            Iterator<T> it = tracks.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((NetTrack) next).getId(), id)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            NetTrack netTrack = (NetTrack) next;
            if (netTrack != null && (stats = netTrack.getStats()) != null) {
                NetMediaStats stats2 = netTrack.getStats();
                if (stats2 != null) {
                    int countCollected = stats2.getCountCollected();
                    if (z) {
                        i = countCollected + 1;
                    } else {
                        i = countCollected - 1;
                    }
                    iIntValue = Integer.valueOf(i).intValue();
                } else {
                    iIntValue = 0;
                }
                stats.setCountCollected(iIntValue);
            }
        }
    }

    public final void LJIIJJI(boolean z, NetMedia media, String enterFrom, final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(media, "media");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((CompositeDisposable) this.c.getValue()).add(LunaApiService.LIZLLL().LIZIZ(z, media, enterFrom).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS36S0310000_46(this, (LunaOriginalMusicModel) media, (NetMedia) z, (boolean) callback, (Function1<? super Boolean, Unit>) 3), 105), new AConsumerS133S0100000_46((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.music.luna.LunaOriginalMusicModel$collectLunaSong$dis$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                callback.invoke(Boolean.FALSE);
                return Unit.INSTANCE;
            }
        }, 105)));
    }
}
