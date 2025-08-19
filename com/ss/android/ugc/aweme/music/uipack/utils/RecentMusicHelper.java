package com.ss.android.ugc.aweme.music.uipack.utils;

import X.C09E0;
import X.C1234190i74;
import X.InterfaceC2239781Cej;
import Y.AConsumerS135S0100000_48;
import Y.AFunctionS479S0100000_48;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.music.aimusic.IRecentMusicManager;
import com.ss.android.ugc.aweme.music.model.RecentMusicData;
import com.ss.android.ugc.aweme.music.network.MusicApiService;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS270S0300000_48;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class RecentMusicHelper implements InterfaceC2239781Cej {
    public int LIZ;
    public final IRecentMusicManager LIZIZ;
    public final List<RecentMusicData> LIZJ;
    public final CompositeDisposable LIZLLL;

    @Override // X.InterfaceC2239781Cej
    public final void LIZ() {
    }

    public RecentMusicHelper() {
        IRecentMusicManager iRecentMusicManagerLIZ = C1234190i74.LIZ.LIZ();
        this.LIZIZ = iRecentMusicManagerLIZ;
        this.LIZJ = iRecentMusicManagerLIZ.LIZJ();
        this.LIZLLL = new CompositeDisposable();
        iRecentMusicManagerLIZ.LIZ(this);
    }

    public final int LIZIZ(String str) {
        if (str == null || str.length() == 0) {
            return 0;
        }
        for (RecentMusicData recentMusicData : this.LIZJ) {
            if (Intrinsics.areEqual(recentMusicData.getMusicId(), str)) {
                return recentMusicData.getMusicRecType();
            }
        }
        return 0;
    }

    public static Observable LJ(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String musicId = ((RecentMusicData) it.next()).getMusicId();
            if (musicId != null) {
                arrayList.add(musicId);
            }
        }
        Lazy lazy = MusicApiService.LIZ;
        Observable observableObserveOn = MusicApiService.LIZJ().queryMusicList(MapsKt__MapsKt.mapOf(TuplesKt.to("music_ids", GsonProtectorUtils.toJson(C09E0.LIZ(), arrayList)), TuplesKt.to(Scene.SCENE_SERVICE, String.valueOf(301)))).map(new AFunctionS479S0100000_48((Function1) AFLambdaS405S0000000_46.get$arr$(241), 22)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    public final void LIZJ(Function0 onError, Function2 onSuccess) {
        List<RecentMusicData> listSubList;
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        if (this.LIZJ.isEmpty()) {
            onSuccess.invoke(new ArrayList(), Boolean.FALSE);
            return;
        }
        if (this.LIZJ.size() > 20) {
            listSubList = this.LIZJ.subList(0, 20);
        } else {
            listSubList = this.LIZJ;
        }
        this.LIZLLL.add(LJ(listSubList).doOnSubscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS520S0200000_48(this, (RecentMusicHelper) listSubList, (List<RecentMusicData>) 81), 61)).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS270S0300000_48(onSuccess, (Function2<? super List<MusicBuzModel>, ? super Boolean, Unit>) listSubList, (List<RecentMusicData>) this, (RecentMusicHelper) 16), 61), new AConsumerS135S0100000_48((Function1) new ALambdaS520S0200000_48(onError, (Function0<Unit>) this, (RecentMusicHelper) 82), 61)));
    }

    public final void LIZLLL(Function0 onError, Function2 onSuccess) {
        List<RecentMusicData> listSubList;
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        if (this.LIZ < this.LIZJ.size() && this.LIZ >= 0) {
            int size = this.LIZJ.size();
            int i = this.LIZ;
            int i2 = i + 20;
            if (size > i2) {
                listSubList = this.LIZJ.subList(i, i2);
            } else {
                List<RecentMusicData> list = this.LIZJ;
                listSubList = list.subList(i, list.size());
            }
            this.LIZLLL.add(LJ(listSubList).doOnSubscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS520S0200000_48(this, (RecentMusicHelper) listSubList, (List<RecentMusicData>) 83), 61)).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS270S0300000_48(onSuccess, (Function2<? super List<MusicBuzModel>, ? super Boolean, Unit>) listSubList, (List<RecentMusicData>) this, (RecentMusicHelper) 17), 61), new AConsumerS135S0100000_48((Function1) new ALambdaS520S0200000_48(onError, (Function0<Unit>) this, (RecentMusicHelper) 84), 61)));
            return;
        }
        onSuccess.invoke(new ArrayList(), Boolean.FALSE);
    }
}
