package com.ss.android.ugc.aweme.album.als.search;

import X.C099G;
import X.C0QUG;
import X.C526040KdL;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ilasdk.jni.Face;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS8S2300000_16;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public /* synthetic */ class AlbumSearchComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function6<MyMediaModel, String, Integer, String, Face, C0QUG, Unit> {
    public AlbumSearchComponent$sceneActions$1$3(Object obj) {
        super(6, obj, AlbumSearchComponent.class, "recSearchTagClick", "recSearchTagClick(Lcom/ss/android/ugc/aweme/album/model/MyMediaModel;Ljava/lang/String;ILjava/lang/String;Lcom/bytedance/ilasdk/jni/Face;Lcom/ss/android/ugc/aweme/album/als/search/holder/AlbumSearchRecData;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function6
    public /* bridge */ /* synthetic */ Unit invoke(MyMediaModel myMediaModel, String str, Integer num, String str2, Face face, C0QUG c0qug) {
        invoke(myMediaModel, str, num.intValue(), str2, face, c0qug);
        return Unit.INSTANCE;
    }

    public final void invoke(MyMediaModel p0, String p1, int i, String p3, Face face, C0QUG p5) {
        MutableLiveData<List<C099G>> mutableLiveData;
        List<C099G> value;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p3, "p3");
        Intrinsics.checkNotNullParameter(p5, "p5");
        AlbumSearchComponent albumSearchComponent = (AlbumSearchComponent) this.receiver;
        albumSearchComponent.D0();
        albumSearchComponent.setState(new ALambdaS8S2300000_16(p3, p1, p0, face, p5, 0));
        if (!albumSearchComponent.w) {
            albumSearchComponent.postState(new ALambdaS8S2300000_16(p3, p1, p0, face, p5, 1));
            albumSearchComponent.w = true;
        }
        AvAlbumModel avAlbumModelZ0 = albumSearchComponent.z0();
        int size = albumSearchComponent.getState().LIZ.LIZ.size();
        String str = p5.LIZ;
        C526040KdL c526040KdL = (C526040KdL) albumSearchComponent.q.getValue(albumSearchComponent, AlbumSearchComponent.D[7]);
        C099G c099g = null;
        Object next = null;
        c099g = null;
        c099g = null;
        if (c526040KdL != null && (mutableLiveData = c526040KdL.a) != null && (value = mutableLiveData.getValue()) != null) {
            Iterator<T> it = value.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int size2 = ((ArrayList) ((C099G) next).LIZIZ).size();
                    do {
                        Object next2 = it.next();
                        int size3 = ((ArrayList) ((C099G) next2).LIZIZ).size();
                        if (size2 < size3) {
                            next = next2;
                            size2 = size3;
                        }
                    } while (it.hasNext());
                }
            }
            c099g = (C099G) next;
        }
        AvAlbumMobUtilsKt.LJIILJJIL(avAlbumModelZ0, size, 2, p3, str, c099g);
    }
}
