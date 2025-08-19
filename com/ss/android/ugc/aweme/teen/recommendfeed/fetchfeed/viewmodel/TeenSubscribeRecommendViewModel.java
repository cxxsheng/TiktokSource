package com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.viewmodel;

import X.C1304650jwi;
import X.C1305620jyH;
import Y.AConsumerS115S0100000_28;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.TeenFeedApi;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.model.TeenRecommendAuthorAndWorks;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.model.TeenRecommendAuthorVideo;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenSubscribeRecommendViewModel extends C1304650jwi {
    public static final /* synthetic */ int A = 0;
    public final MutableLiveData<Integer> u = new MutableLiveData<>();
    public final MutableLiveData<Integer> v = new MutableLiveData<>();
    public final MutableLiveData<List<TeenRecommendAuthorAndWorks>> w = new MutableLiveData<>();
    public final CompositeDisposable x = new CompositeDisposable();
    public final Keva y = Keva.getRepo("keva_recommend_author");
    public boolean z = true;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.x.clear();
    }

    public static Pair Yk1() {
        Integer numValueOf;
        C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
        Integer numValueOf2 = null;
        if (c1305620jyH.hasLogin()) {
            TeenUserSelf curUser = c1305620jyH.getCurUser();
            if (curUser != null && curUser.getAge() != 0) {
                numValueOf = Integer.valueOf(curUser.getAge());
            } else {
                numValueOf = null;
                if (curUser != null) {
                }
                return new Pair(numValueOf, numValueOf2);
            }
            if (curUser.getGender() != 0) {
                numValueOf2 = Integer.valueOf(curUser.getGender());
            }
            return new Pair(numValueOf, numValueOf2);
        }
        return new Pair(null, null);
    }

    public final void loadMore() {
        if (!this.z) {
            this.v.setValue(-1);
            return;
        }
        Pair pairYk1 = Yk1();
        TeenFeedApi teenFeedApi = TeenFeedApi.LIZ;
        Integer num = (Integer) pairYk1.getFirst();
        Integer num2 = (Integer) pairYk1.getSecond();
        teenFeedApi.getClass();
        this.x.add(TeenFeedApi.LIZJ().getRecommendAuthor(1, num, num2, 8).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 552), BuildConfig.VERSION_CODE), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 553), BuildConfig.VERSION_CODE)));
    }

    public final void refresh() {
        Pair pairYk1 = Yk1();
        int i = 0;
        if (this.y.getBoolean("key_first_load_author", true)) {
            this.y.storeBoolean("key_first_load_author", false);
            i = 2;
        }
        TeenFeedApi teenFeedApi = TeenFeedApi.LIZ;
        Integer num = (Integer) pairYk1.getFirst();
        Integer num2 = (Integer) pairYk1.getSecond();
        teenFeedApi.getClass();
        this.x.add(TeenFeedApi.LIZJ().getRecommendAuthor(i, num, num2, 8).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 554), BuildConfig.VERSION_CODE), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 555), BuildConfig.VERSION_CODE)));
    }

    public final void Zk1(TeenRecommendAuthorAndWorks authorAndWorks) {
        Intrinsics.checkNotNullParameter(authorAndWorks, "authorAndWorks");
        ArrayList<TeenRecommendAuthorVideo> videoList = authorAndWorks.getVideoList();
        if (videoList != null) {
            StringBuilder sb = new StringBuilder();
            int size = videoList.size();
            ArrayList<TeenRecommendAuthorVideo> videoList2 = authorAndWorks.getVideoList();
            if (videoList2 != null) {
                Iterator<TeenRecommendAuthorVideo> it = videoList2.iterator();
                int i = 0;
                while (it.hasNext()) {
                    TeenRecommendAuthorVideo next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    sb.append(next.getAwemeId());
                    if (i != size - 1) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                    i = i2;
                }
            }
            TeenFeedApi teenFeedApi = TeenFeedApi.LIZ;
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            teenFeedApi.getClass();
            this.x.add(TeenFeedApi.LIZJ().getAwemeList(string).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(authorAndWorks, 551), BuildConfig.VERSION_CODE), new AConsumerS115S0100000_28((Function1) AFLambdaS383S0000000_25.get$arr$(569), BuildConfig.VERSION_CODE)));
        }
    }
}
