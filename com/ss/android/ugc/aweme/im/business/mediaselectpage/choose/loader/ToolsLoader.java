package com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader;

import X.C0M5U;
import X.C0M79;
import X.C0M7C;
import X.C0M7H;
import X.C0M7T;
import X.C0M7W;
import X.C439630H5q;
import X.C566920M5f;
import X.C567150M6c;
import X.C567170M6e;
import android.database.Cursor;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumDataUpdateExperiment;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumRefactorExp;
import com.ss.android.ugc.aweme.im.abtest.ImMediaDataSetting;
import com.ss.android.ugc.aweme.im.abtest.QueryMediaType;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.tools.ExtentionsKt;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS28S0200100_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ToolsLoader implements C0M79, C0M5U {
    public final FragmentActivity LIZ;
    public final boolean LIZIZ;
    public final MediaChooseViewModel2 LIZJ;
    public Disposable LIZLLL;
    public boolean LJ;

    @Override // X.C0M5U
    public final void LIZIZ() {
        LJII("initAlbumData", false);
    }

    @Override // X.C0M79
    public final void LIZJ() {
        C566920M5f.LIZ("onAlbumReset start");
    }

    @Override // X.C0M5U
    public final void LIZLLL() {
        C566920M5f.LIZ("releaseMediaCacheLightly start");
    }

    @Override // X.C0M5U
    public final void onAnimEnd() {
        C566920M5f.LIZ("onAnimEnd start");
    }

    @Override // X.C0M5U
    public final void LIZ() {
        if (ImMediaDataSetting.LIZIZ().LJ()) {
            C0M7W c0m7w = C0M7T.LIZ;
            C0M7T.LIZ("onMediaDataChange");
        } else {
            C0M7W c0m7w2 = C0M7T.LIZ;
            C0M7T.LJ();
        }
        LJII("onMediaDataChange", true);
    }

    @Override // X.C0M5U
    public final void onDestroy() {
        C566920M5f.LIZ("onDestroy start");
        this.LJ = true;
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        C0M7W c0m7w = C0M7T.LIZ;
        if (ImAlbumRefactorExp.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ImMediaDataManager");
            sb.append(" onImAlbumDestroy");
            C566920M5f.LIZ(StringBuilderCache.release(sb));
            if (((Boolean) ImAlbumDataUpdateExperiment.LIZ.getValue()).booleanValue()) {
                C567170M6e c567170M6e = C0M7T.LIZ.LIZ;
                c567170M6e.getClass();
                C566920M5f.LIZ("copyImAlbumDataToFastAlbum start");
                if (c567170M6e.LIZIZ.LJIIIIZZ()) {
                    c567170M6e.LIZ.LIZJ();
                    c567170M6e.LIZ.LIZJ = true;
                    List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.take(c567170M6e.LIZIZ.LJFF(QueryMediaType.All), ImMediaDataSetting.LIZ().LIZ()));
                    ConcurrentHashMap<MediaAlbum2, CopyOnWriteArrayList<MediaModel>> concurrentHashMap = new ConcurrentHashMap<>();
                    String str = MediaAlbum2.h;
                    concurrentHashMap.put(C439630H5q.LIZIZ(), new CopyOnWriteArrayList<>(mutableList));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("copyImAlbumDataToFastAlbum size ");
                    sb2.append(mutableList.size());
                    C566920M5f.LIZ(StringBuilderCache.release(sb2));
                    C567150M6c c567150M6c = c567170M6e.LIZ;
                    c567150M6c.getClass();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("setMediaMapList start size ");
                    sb3.append(concurrentHashMap.size());
                    C566920M5f.LIZ(StringBuilderCache.release(sb3));
                    c567150M6c.LIZ = concurrentHashMap;
                }
            }
            if (ImAlbumRefactorExp.LIZ()) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("ImMediaDataManager");
                sb4.append(" clearImAlbumData start");
                C566920M5f.LIZ(StringBuilderCache.release(sb4));
                C567170M6e c567170M6e2 = C0M7T.LIZ.LIZ;
                c567170M6e2.getClass();
                C566920M5f.LIZ("clearImAlbumData start");
                c567170M6e2.LIZIZ.LIZJ();
                synchronized (C0M7H.LIZ) {
                    ((ArrayList) C0M7H.LIZIZ).clear();
                }
            }
        }
    }

    @Override // X.C0M79
    public final void LJ(Cursor cursor, boolean z) {
        C566920M5f.LIZ("onAlbumLoad start");
    }

    @Override // X.C0M5U
    public final void LJFF(MediaAlbum2 album, int i) {
        Intrinsics.checkNotNullParameter(album, "album");
        C566920M5f.LIZ("loadMedia start");
    }

    @Override // X.C0M5U
    public final void LJI(MediaAlbum2 album, int i) {
        Intrinsics.checkNotNullParameter(album, "album");
        C566920M5f.LIZ("onAlbumSelected start");
    }

    public final void LJII(String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadAlbums start from ");
        sb.append(str);
        C566920M5f.LIZ(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0M7C c0m7c = new C0M7C(LivePhotoEditExperiments.DEFAULT, QueryMediaType.All, false, true);
        QueryMediaType queryMediaTypeLJ = ExtentionsKt.LJ(this.LIZJ.f);
        Intrinsics.checkNotNullParameter(queryMediaTypeLJ, "<set-?>");
        c0m7c.LIZIZ = queryMediaTypeLJ;
        c0m7c.LIZJ = z;
        c0m7c.LIZLLL = this.LIZJ.f.supportGif();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("loadMediaData start  ");
        sb2.append(c0m7c);
        C566920M5f.LIZ(StringBuilderCache.release(sb2));
        C0M7W c0m7w = C0M7T.LIZ;
        this.LIZLLL = C0M7T.LIZJ(this.LIZ, c0m7c, new ALambdaS28S0200100_13(this, c0m7c, jCurrentTimeMillis, 2));
    }

    public ToolsLoader(FragmentActivity fragmentActivity, boolean z, MediaChooseViewModel2 mediaChooseViewModel2) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(mediaChooseViewModel2, "mediaChooseViewModel2");
        this.LIZ = fragmentActivity;
        this.LIZIZ = z;
        this.LIZJ = mediaChooseViewModel2;
    }
}
