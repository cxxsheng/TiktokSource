package com.ss.android.ugc.aweme.search.entrance.detailpage;

import X.C2002607m9;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* loaded from: classes45.dex */
public final class FeedSearchBarViewVisModel extends ViewModel {
    public static final /* synthetic */ int d = 0;
    public boolean b;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(881));

    public final MutableLiveData<List<C2002607m9>> Yk1() {
        return (MutableLiveData) this.c.getValue();
    }
}
