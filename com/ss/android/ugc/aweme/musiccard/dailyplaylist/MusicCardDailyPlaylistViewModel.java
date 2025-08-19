package com.ss.android.ugc.aweme.musiccard.dailyplaylist;

import X.C2194301AnZ;
import X.C2194351Ane;
import X.C2194361Anf;
import X.C2194521Anv;
import X.C2194731AoG;
import X.C2195261Ap7;
import androidx.lifecycle.Transformations;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel;
import com.ss.android.ugc.aweme.musiccard.basedialog.data.MusicCardExtensionDialogItemType;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MusicCardDailyPlaylistViewModel extends BaseMusicCardPlaylistViewModel {
    public final int v = 6;
    public MusicCardDailyPlaylistInfo w;
    public C2194351Ane x;

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel
    public final int gl1() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel
    public final String el1() {
        MusicCardDailyPlaylistInfo musicCardDailyPlaylistInfo = this.w;
        if (musicCardDailyPlaylistInfo != null) {
            return musicCardDailyPlaylistInfo.a;
        }
        return null;
    }

    public MusicCardDailyPlaylistViewModel() {
        Transformations.map(this.p, AFLambdaS405S0000000_46.get$arr$(242));
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel, X.AbstractC2194971Aoe
    public final boolean Yk1() {
        List<C2195261Ap7> list;
        C2194301AnZ value = this.p.getValue();
        if (value == null || (list = value.LIZ) == null || list.size() <= 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel, X.AbstractC2194971Aoe
    public final void refresh() {
        ArrayList arrayList = new ArrayList();
        C2195261Ap7 c2195261Ap7Zk1 = this.x;
        if (c2195261Ap7Zk1 == null) {
            c2195261Ap7Zk1 = Zk1(null);
        }
        arrayList.add(c2195261Ap7Zk1);
        int i = 1;
        do {
            C2194361Anf c2194361Anf = new C2194361Anf();
            c2194361Anf.LIZIZ = Integer.valueOf(i);
            arrayList.add(c2194361Anf);
            i++;
        } while (i < 11);
        this.p.postValue(new C2194301AnZ(arrayList, true, true));
        il1(false, false);
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel
    public final C2195261Ap7 Zk1(SongListInfo songListInfo) {
        C2194351Ane c2194351Ane = new C2194351Ane();
        MusicCardDailyPlaylistInfo musicCardDailyPlaylistInfo = this.w;
        if (musicCardDailyPlaylistInfo == null) {
            musicCardDailyPlaylistInfo = new MusicCardDailyPlaylistInfo(null, null, null, null, null, NitaOptAB.OPEN_ALL);
        }
        c2194351Ane.LIZIZ = musicCardDailyPlaylistInfo;
        this.x = c2194351Ane;
        return c2194351Ane;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel
    public final int bl1(ArrayList<C2195261Ap7> arrayList) {
        Object objLIZ;
        C2195261Ap7 c2195261Ap7Previous;
        C2194731AoG c2194731AoG;
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        ListIterator<C2195261Ap7> listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            objLIZ = null;
            if (listIterator.hasPrevious()) {
                c2195261Ap7Previous = listIterator.previous();
                if (c2195261Ap7Previous.LIZ == MusicCardExtensionDialogItemType.ITEM_DAILY_PLAYLIST_MUSIC) {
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

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel
    public final C2195261Ap7 al1(C2194521Anv dataSource, int i) {
        MDLunaDataSource mDLunaDataSource;
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        if (!(dataSource instanceof MDLunaDataSource) || (mDLunaDataSource = (MDLunaDataSource) dataSource) == null) {
            return null;
        }
        C2195261Ap7 c2195261Ap7 = new C2195261Ap7() { // from class: X.1Ap3
            {
                MusicCardExtensionDialogItemType musicCardExtensionDialogItemType = MusicCardExtensionDialogItemType.ITEM_DAILY_PLAYLIST_MUSIC;
            }
        };
        c2195261Ap7.LIZIZ = new C2194731AoG(mDLunaDataSource, i, null);
        return c2195261Ap7;
    }
}
