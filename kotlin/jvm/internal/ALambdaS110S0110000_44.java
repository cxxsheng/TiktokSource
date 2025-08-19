package kotlin.jvm.internal;

import X.C1540640q5L;
import X.C21426418mR;
import android.animation.Animator;
import android.view.View;
import com.bytedance.android.atm.api.model.trackconfig.AtpConfigResponse;
import com.ss.android.ugc.aweme.ad.feed.egg.Feed2025CNYFireWorksComponent;
import com.ss.android.ugc.aweme.ad.feed.egg.FeedCNYLikeEggComponent;
import com.ss.android.ugc.aweme.compliance.business.recommend.RecommendSwitchManager;
import com.ss.android.ugc.aweme.dsp.playlist.daily.DailyPlaylistViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes40.dex */
public class ALambdaS110S0110000_44 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS110S0110000_44 aLambdaS110S0110000_44, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS110S0110000_44.z1) {
            ((Feed2025CNYFireWorksComponent) aLambdaS110S0110000_44.l0).LJJLIIIJLLLLLLLZ(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS110S0110000_44 aLambdaS110S0110000_44, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS110S0110000_44.z1) {
            ((Feed2025CNYFireWorksComponent) aLambdaS110S0110000_44.l0).LJJLIIIJLLLLLLLZ(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS110S0110000_44 aLambdaS110S0110000_44, Object obj) {
        if (aLambdaS110S0110000_44.z1) {
            ((RecommendSwitchManager) aLambdaS110S0110000_44.l0).LJ(true);
        } else {
            ((RecommendSwitchManager) aLambdaS110S0110000_44.l0).LIZLLL(true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS110S0110000_44 aLambdaS110S0110000_44, Object obj) {
        Throwable th = (Throwable) obj;
        if (th != null) {
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            C21426418mR.LJ(new AtpConfigResponse(null, -99, message), true, Boolean.valueOf(!aLambdaS110S0110000_44.z1), null, null);
        }
        C1540640q5L c1540640q5L = (C1540640q5L) ((Ref.ObjectRef) aLambdaS110S0110000_44.l0).element;
        if (c1540640q5L != null) {
            c1540640q5L.LIZJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS110S0110000_44 aLambdaS110S0110000_44, Object obj) {
        if (aLambdaS110S0110000_44.z1) {
            ((DailyPlaylistViewModel) aLambdaS110S0110000_44.l0).e.postValue(-1);
        } else {
            ((DailyPlaylistViewModel) aLambdaS110S0110000_44.l0).g.postValue(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS110S0110000_44 aLambdaS110S0110000_44, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS110S0110000_44.z1) {
            View view = ((Feed2025CNYFireWorksComponent) aLambdaS110S0110000_44.l0).F;
            if (view != null) {
                view.setVisibility(4);
            }
            View view2 = ((Feed2025CNYFireWorksComponent) aLambdaS110S0110000_44.l0).G;
            if (view2 != null) {
                view2.setVisibility(4);
            }
        } else {
            View view3 = ((Feed2025CNYFireWorksComponent) aLambdaS110S0110000_44.l0).F;
            if (view3 != null) {
                view3.setAlpha(1.0f);
            }
            View view4 = ((Feed2025CNYFireWorksComponent) aLambdaS110S0110000_44.l0).F;
            if (view4 != null) {
                view4.setVisibility(0);
            }
            View view5 = ((Feed2025CNYFireWorksComponent) aLambdaS110S0110000_44.l0).G;
            if (view5 != null) {
                view5.setAlpha(1.0f);
            }
            View view6 = ((Feed2025CNYFireWorksComponent) aLambdaS110S0110000_44.l0).G;
            if (view6 != null) {
                view6.setVisibility(0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS110S0110000_44 aLambdaS110S0110000_44, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS110S0110000_44.z1) {
            View view = ((Feed2025CNYFireWorksComponent) aLambdaS110S0110000_44.l0).F;
            if (view != null) {
                view.setVisibility(4);
            }
            View view2 = ((Feed2025CNYFireWorksComponent) aLambdaS110S0110000_44.l0).G;
            if (view2 != null) {
                view2.setVisibility(4);
            }
        } else {
            View view3 = ((Feed2025CNYFireWorksComponent) aLambdaS110S0110000_44.l0).F;
            if (view3 != null) {
                view3.setAlpha(1.0f);
            }
            View view4 = ((Feed2025CNYFireWorksComponent) aLambdaS110S0110000_44.l0).F;
            if (view4 != null) {
                view4.setVisibility(0);
            }
            View view5 = ((Feed2025CNYFireWorksComponent) aLambdaS110S0110000_44.l0).G;
            if (view5 != null) {
                view5.setAlpha(1.0f);
            }
            View view6 = ((Feed2025CNYFireWorksComponent) aLambdaS110S0110000_44.l0).G;
            if (view6 != null) {
                view6.setVisibility(0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS110S0110000_44 aLambdaS110S0110000_44, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS110S0110000_44.z1) {
            View view = ((FeedCNYLikeEggComponent) aLambdaS110S0110000_44.l0).U;
            if (view != null) {
                view.setVisibility(4);
            }
            View view2 = ((FeedCNYLikeEggComponent) aLambdaS110S0110000_44.l0).V;
            if (view2 != null) {
                view2.setVisibility(4);
            }
        } else {
            View view3 = ((FeedCNYLikeEggComponent) aLambdaS110S0110000_44.l0).U;
            if (view3 != null) {
                view3.setAlpha(1.0f);
            }
            View view4 = ((FeedCNYLikeEggComponent) aLambdaS110S0110000_44.l0).U;
            if (view4 != null) {
                view4.setVisibility(0);
            }
            View view5 = ((FeedCNYLikeEggComponent) aLambdaS110S0110000_44.l0).V;
            if (view5 != null) {
                view5.setAlpha(1.0f);
            }
            View view6 = ((FeedCNYLikeEggComponent) aLambdaS110S0110000_44.l0).V;
            if (view6 != null) {
                view6.setVisibility(0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS110S0110000_44 aLambdaS110S0110000_44, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS110S0110000_44.z1) {
            View view = ((FeedCNYLikeEggComponent) aLambdaS110S0110000_44.l0).U;
            if (view != null) {
                view.setVisibility(4);
            }
            View view2 = ((FeedCNYLikeEggComponent) aLambdaS110S0110000_44.l0).V;
            if (view2 != null) {
                view2.setVisibility(4);
            }
        } else {
            View view3 = ((FeedCNYLikeEggComponent) aLambdaS110S0110000_44.l0).U;
            if (view3 != null) {
                view3.setAlpha(1.0f);
            }
            View view4 = ((FeedCNYLikeEggComponent) aLambdaS110S0110000_44.l0).U;
            if (view4 != null) {
                view4.setVisibility(0);
            }
            View view5 = ((FeedCNYLikeEggComponent) aLambdaS110S0110000_44.l0).V;
            if (view5 != null) {
                view5.setAlpha(1.0f);
            }
            View view6 = ((FeedCNYLikeEggComponent) aLambdaS110S0110000_44.l0).V;
            if (view6 != null) {
                view6.setVisibility(0);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S0110000_44(boolean z, DailyPlaylistViewModel dailyPlaylistViewModel, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = dailyPlaylistViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S0110000_44(boolean z, Ref.ObjectRef objectRef, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S0110000_44(boolean z, FeedCNYLikeEggComponent feedCNYLikeEggComponent, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = feedCNYLikeEggComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S0110000_44(boolean z, RecommendSwitchManager recommendSwitchManager, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = recommendSwitchManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S0110000_44(boolean z, Feed2025CNYFireWorksComponent feed2025CNYFireWorksComponent, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = feed2025CNYFireWorksComponent;
    }
}
