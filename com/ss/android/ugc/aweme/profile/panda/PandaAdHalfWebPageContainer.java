package com.ss.android.ugc.aweme.profile.panda;

import X.AnonymousClass1955;
import X.C10TV;
import X.C10VM;
import X.C1566580qlB;
import Y.AObjectS181S0100000_44;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes40.dex */
public final class PandaAdHalfWebPageContainer extends C10TV {
    public ViewGroup e;
    public C10VM h;
    public final String d = "PandaAdHalfWebPageContainer";
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 515));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));

    @Override // X.C10TV
    public final void LJJIIZI() {
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.C10TV
    public final boolean LJJLIIIJ() {
        return true;
    }

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.d;
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.e;
    }

    @Subscribe
    public final void onFeedAdClickFormEvent(C1566580qlB feedAdClickFormEvent) {
        C10VM c10vm;
        Intrinsics.checkNotNullParameter(feedAdClickFormEvent, "feedAdClickFormEvent");
        Aweme aweme = feedAdClickFormEvent.LIZ;
        int i = feedAdClickFormEvent.LIZIZ;
        CardStruct cardStructLJIJJ = CommonAdDataBaseUtils.LJIJJ(aweme);
        if (cardStructLJIJJ != null && cardStructLJIJJ.getCardType() == 1 && i == 8 && (c10vm = this.h) != null) {
            Intrinsics.checkNotNull(c10vm);
            ((AnonymousClass1955) c10vm).LIZ();
        }
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.e = viewGroup;
        LJJLIIJ(new AObjectS181S0100000_44(this, 227));
        return this.e;
    }
}
