package com.ss.android.ugc.aweme.choosemusic.searchmusic.impl;

import X.AbstractC1344790kzS;
import X.C0ZGB;
import X.C1333370kh2;
import X.C1333380kh3;
import X.C1333410kh6;
import X.C1344560kz5;
import X.C1344600kz9;
import X.C1344610kzA;
import X.C1344620kzB;
import X.C1344900kzd;
import X.C149700ay;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.choosemusic.bullet.helper.DataResponse;
import com.ss.android.ugc.aweme.choosemusic.bullet.utils.BulletUtils;
import com.ss.android.ugc.aweme.choosemusic.searchmusic.api.ISearchMusicService;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.music.network.bean.SearchMusic;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class SearchMusicServiceImpl implements ISearchMusicService {
    public WeakReference<C1344560kz5> LIZ;

    public static SearchMusicServiceImpl LJ() {
        return new SearchMusicServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.choosemusic.searchmusic.api.ISearchMusicService
    public final void LIZLLL() {
        C1344560kz5 c1344560kz5;
        WeakReference<C1344560kz5> weakReference = this.LIZ;
        if (weakReference != null && (c1344560kz5 = weakReference.get()) != null) {
            c1344560kz5.LJIILL(1, 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0kz9] */
    @Override // com.ss.android.ugc.aweme.choosemusic.searchmusic.api.ISearchMusicService
    public final void LIZ(Context context) {
        List<C1344610kzA> listLIZ;
        String strLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        int i = 0;
        if (C149700ay.LIZ) {
            System.currentTimeMillis();
            C1333410kh6 c1333410kh6 = C1333370kh2.LIZ;
            Iterator it = ((ArrayList) c1333410kh6.LIZ).iterator();
            while (it.hasNext()) {
                ((C1333380kh3) it.next()).LIZIZ.LIZ.release();
            }
            ((ArrayList) c1333410kh6.LIZ).clear();
            DataResponse dataResponse = new DataResponse();
            ?? r2 = new Object() { // from class: X.0kz9

                @SerializedName("lynx")
                public List<C1344610kzA> LIZ;

                public final List<C1344610kzA> LIZ() {
                    return this.LIZ;
                }

                public final void LIZIZ(List<C1344610kzA> list) {
                    this.LIZ = list;
                }
            };
            ArrayList arrayList = new ArrayList();
            do {
                arrayList.add(C1344620kzB.LIZ);
                i++;
            } while (i < 8);
            r2.LIZIZ(arrayList);
            dataResponse.LJJLIIIJLLLLLLLZ(r2);
            C1344600kz9 c1344600kz9LJJLIIIJLJLI = dataResponse.LJJLIIIJLJLI();
            if (c1344600kz9LJJLIIIJLJLI != null && (listLIZ = c1344600kz9LJJLIIIJLJLI.LIZ()) != null) {
                for (C1344610kzA c1344610kzA : listLIZ) {
                    if (TextUtils.isEmpty(c1344610kzA.LIZ())) {
                        strLIZ = c1344610kzA.LIZJ();
                    } else {
                        strLIZ = c1344610kzA.LIZ();
                    }
                    if (strLIZ != null) {
                        BulletUtils.LIZJ(context, strLIZ, c1344610kzA.LIZIZ());
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.choosemusic.searchmusic.api.ISearchMusicService
    public final AbstractC1344790kzS LIZIZ(Fragment fragment, C1344900kzd callback) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1344560kz5 c1344560kz5 = new C1344560kz5(fragment, callback);
        this.LIZ = new WeakReference<>(c1344560kz5);
        return c1344560kz5;
    }

    @Override // com.ss.android.ugc.aweme.choosemusic.searchmusic.api.ISearchMusicService
    public final C0ZGB LIZJ(SearchMusic searchMusic, LogPbBean logPb, String logPbStr) {
        boolean z;
        Intrinsics.checkNotNullParameter(searchMusic, "searchMusic");
        Intrinsics.checkNotNullParameter(logPb, "logPb");
        Intrinsics.checkNotNullParameter(logPbStr, "logPbStr");
        SearchMusicInfoEx searchMusicInfoEx = new SearchMusicInfoEx(searchMusic, logPb, logPbStr);
        if (searchMusicInfoEx.LIZ.getCardType() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        if (searchMusicInfoEx.LIZ.getCardType() != 999 && !searchMusicInfoEx.LIZIZ()) {
            return null;
        }
        return searchMusicInfoEx;
    }
}
