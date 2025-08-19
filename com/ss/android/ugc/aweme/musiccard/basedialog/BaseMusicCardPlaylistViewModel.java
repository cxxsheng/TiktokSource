package com.ss.android.ugc.aweme.musiccard.basedialog;

import X.AbstractC2194971Aoe;
import X.C2186041AaF;
import X.C2187981AdN;
import X.C2188401Ae3;
import X.C2189241AfP;
import X.C2189431Afi;
import X.C2190661Ahh;
import X.C2194301AnZ;
import X.C2194521Anv;
import X.C2194731AoG;
import X.C2194861AoT;
import X.C2195211Ap2;
import X.C2195261Ap7;
import Y.AActionS604S0100000_46;
import Y.AConsumerS133S0100000_46;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailResponse;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMedia;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaResource;
import com.ss.android.ugc.aweme.miniluna.playlist.PlayListDetailScene;
import com.ss.android.ugc.aweme.miniluna.repo.LunaRepository;
import com.ss.android.ugc.aweme.musiccard.basedialog.data.MusicCardExtensionDialogItemType;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS111S0110000_46;
import kotlin.jvm.internal.ALambdaS12S0120000_46;
import kotlin.jvm.internal.ALambdaS68S0210000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public abstract class BaseMusicCardPlaylistViewModel extends AbstractC2194971Aoe {
    public SongListInfo o;
    public final MutableLiveData<C2194301AnZ> p;
    public final MutableLiveData<Integer> q;
    public final MutableLiveData r;
    public final MutableLiveData s;

    /* renamed from: t, reason: collision with root package name */
    public long f11420t;
    public List<NetMedia> u;

    public abstract C2195261Ap7 Zk1(SongListInfo songListInfo);

    public List<NetMedia> cl1() {
        return null;
    }

    public String el1() {
        return null;
    }

    public abstract int gl1();

    public PlayListDetailScene dl1() {
        return PlayListDetailScene.Default;
    }

    @Override // X.AbstractC2194971Aoe
    public final void loadMore() {
        il1(true, true);
    }

    @Override // X.AbstractC2194971Aoe
    public void refresh() {
        il1(false, true);
    }

    public String fl1() {
        return AccountProxyService.userService().getCurSecUserId();
    }

    public BaseMusicCardPlaylistViewModel() {
        MutableLiveData<C2194301AnZ> mutableLiveData = new MutableLiveData<>();
        this.p = mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2 = new MutableLiveData<>();
        this.q = mutableLiveData2;
        this.r = mutableLiveData2;
        this.s = mutableLiveData;
    }

    @Override // X.AbstractC2194971Aoe
    public boolean Yk1() {
        List<C2195261Ap7> list;
        C2194301AnZ value = this.p.getValue();
        if (value == null || (list = value.LIZ) == null || list.size() <= 1) {
            return false;
        }
        return true;
    }

    public int bl1(ArrayList<C2195261Ap7> arrayList) {
        Object objLIZ;
        C2195261Ap7 c2195261Ap7Previous;
        C2194731AoG c2194731AoG;
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        ListIterator<C2195261Ap7> listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            objLIZ = null;
            if (listIterator.hasPrevious()) {
                c2195261Ap7Previous = listIterator.previous();
                if (c2195261Ap7Previous.LIZ == MusicCardExtensionDialogItemType.ITEM_PLAYLIST_MUSIC) {
                    break;
                }
            } else {
                c2195261Ap7Previous = null;
                break;
            }
        }
        C2195261Ap7 c2195261Ap7 = c2195261Ap7Previous;
        if (c2195261Ap7 != null) {
            objLIZ = c2195261Ap7.LIZ();
        }
        if (!(objLIZ instanceof C2194731AoG) || (c2194731AoG = (C2194731AoG) objLIZ) == null) {
            return 0;
        }
        return c2194731AoG.LIZIZ;
    }

    public C2195261Ap7 al1(C2194521Anv dataSource, int i) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        if (!(dataSource instanceof MDLunaDataSource)) {
            return null;
        }
        C2195211Ap2 c2195211Ap2 = new C2195211Ap2();
        c2195211Ap2.LIZIZ = new C2194731AoG((MDLunaDataSource) dataSource, i, null);
        return c2195211Ap2;
    }

    public final void il1(boolean z, boolean z2) {
        List<C2195261Ap7> list;
        int iLIZ;
        Boolean bool = this.j;
        Boolean bool2 = Boolean.FALSE;
        if (!Intrinsics.areEqual(bool, bool2) && !Intrinsics.areEqual(this.k.getValue(), bool2)) {
            Integer value = this.f.getValue();
            if ((value == null || value.intValue() != 1) && !Intrinsics.areEqual(this.c.getValue(), Boolean.TRUE)) {
                C2194301AnZ value2 = this.p.getValue();
                if (value2 != null) {
                    list = value2.LIZ;
                } else {
                    list = null;
                }
                if (!z) {
                    iLIZ = 30;
                } else {
                    iLIZ = C2188401Ae3.LIZ();
                }
                C2194861AoT c2194861AoT = LunaRepository.LIZ;
                String strEl1 = el1();
                int iGl1 = gl1();
                long j = this.f11420t;
                String strFl1 = fl1();
                Intrinsics.checkNotNullExpressionValue(strFl1, "getPlaylistSecUid(...)");
                Disposable disposableSubscribe = LunaRepository.LJFF(strEl1, iGl1, z, j, iLIZ, strFl1, this.u, dl1(), cl1()).subscribeOn(Schedulers.io()).doOnSubscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS12S0120000_46(z, this, z2, 4), 108)).doFinally(new AActionS604S0100000_46(this, 11)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS68S0210000_46(this, (BaseMusicCardPlaylistViewModel) list, (List<? extends C2195261Ap7>) z, true), 108), new AConsumerS133S0100000_46((Function1) new ALambdaS111S0110000_46(z, this, 16), 108));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                C2189431Afi.LIZ(disposableSubscribe, this);
            }
        }
    }

    public final List<C2195261Ap7> hl1(MusicPlaylistDetailResponse response, Integer num, List<String> idList, int i) {
        String id;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(idList, "idList");
        List<NetMediaResource> mediaResources = response.getMediaResources();
        if (mediaResources == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : mediaResources) {
            String id2 = ((NetMediaResource) obj).getId();
            if (!arrayList2.contains(id2)) {
                arrayList.add(obj);
                arrayList2.add(id2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            NetMediaResource netMediaResource = (NetMediaResource) it.next();
            C2189241AfP c2189241AfP = C2189241AfP.LJI;
            LunaBaseResponse.Companion.getClass();
            MDLunaDataSource mDLunaDataSourceLIZJ = C2190661Ahh.LIZJ(netMediaResource, c2189241AfP, num, C2187981AdN.LIZ(response));
            if (mDLunaDataSourceLIZJ != null) {
                HashMap<String, String> map = mDLunaDataSourceLIZJ.LJIJJLI;
                SongListInfo playlistInfo = response.getPlaylistInfo();
                if (playlistInfo == null || (id = playlistInfo.getId()) == null) {
                    id = "";
                }
                map.put("playlist_id", id);
                IPlayable lunaOriginData = mDLunaDataSourceLIZJ.getLunaOriginData();
                if (lunaOriginData != null) {
                    MiniLunaSceneName.Companion.getClass();
                    lunaOriginData.setSceneName(MiniLunaSceneName.SINGLE_PLAY_PAGE.getSceneName());
                }
                arrayList3.add(mDLunaDataSourceLIZJ);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList3.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C2195261Ap7 c2195261Ap7Al1 = al1((C2194521Anv) next, i2 + i + 1);
            if (c2195261Ap7Al1 != null) {
                arrayList4.add(c2195261Ap7Al1);
            }
            i2 = i3;
        }
        List<C2195261Ap7> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4);
        CollectionsKt__MutableCollectionsKt.removeAll((List) mutableList, (Function1) new ALambdaS930S0100000_46(idList, (List<C2186041AaF>) 679));
        return mutableList;
    }
}
