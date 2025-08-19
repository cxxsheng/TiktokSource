package kotlin.jvm.internal;

import X.AbstractC2357911HBq;
import X.BlockingQueueC2357841HBj;
import X.C1830410xci;
import X.C21453918qs;
import X.C2340941GdV;
import X.C2340951GdW;
import X.C2340981GdZ;
import X.C2340991Gda;
import X.C2342301Gfh;
import X.C2343671Ghu;
import X.C2343681Ghv;
import X.C2350161GsN;
import X.C2351041Gtn;
import X.C2357821HBh;
import X.C952350amU;
import X.InterfaceC2351151Gty;
import com.bytedance.android.livesdk.chatroom.model.T01RoleInfo;
import com.bytedance.android.livesdk.gamesticker.t01.T01GameStickerView;
import com.bytedance.android.livesdk.gamesticker.t01.T01GameViewController;
import com.bytedance.android.livesdk.gamesticker.t01.anim.ShowInfoTask;
import com.bytedance.android.livesdk.livecommerce.iron.ui.ECPromotionListHintBannerView;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListPagingDataSource;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.TTVideoPlayerManager;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class ALambdaS193S0101000_51 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS193S0101000_51 aLambdaS193S0101000_51) {
        C2351041Gtn c2351041Gtn = ((C21453918qs) aLambdaS193S0101000_51.l0).LIZJ;
        if (c2351041Gtn != null) {
            c2351041Gtn.onBufferEnd(aLambdaS193S0101000_51.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS193S0101000_51 aLambdaS193S0101000_51) {
        C2351041Gtn c2351041Gtn = ((C21453918qs) aLambdaS193S0101000_51.l0).LIZJ;
        if (c2351041Gtn != null) {
            c2351041Gtn.onVideoStatusException(aLambdaS193S0101000_51.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS193S0101000_51 aLambdaS193S0101000_51) {
        ((ECPromotionListHintBannerView) aLambdaS193S0101000_51.l0).LJFF(aLambdaS193S0101000_51.i1);
        ((ECPromotionListHintBannerView) aLambdaS193S0101000_51.l0).setVisibility(0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1HBU] */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS193S0101000_51 aLambdaS193S0101000_51) {
        final int i = aLambdaS193S0101000_51.i1;
        final C2357821HBh c2357821HBh = (C2357821HBh) aLambdaS193S0101000_51.l0;
        return new BlockingQueueC2357841HBj(new AbstractC2357911HBq() { // from class: X.1HBU
            @Override // X.AbstractC2357911HBq
            public final void LIZIZ() {
            }

            @Override // X.AbstractC2357911HBq
            public final int LIZ(BdpTask.TaskType taskType) {
                Intrinsics.checkNotNullParameter(taskType, "taskType");
                int i2 = C1HBS.LIZ[taskType.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        return c2357821HBh.LJ;
                    }
                    return i;
                }
                return i;
            }

            @Override // X.AbstractC2357911HBq
            public final int LIZJ(BdpTask.TaskType taskType) {
                Intrinsics.checkNotNullParameter(taskType, "taskType");
                int i2 = C1HBS.LIZ[taskType.ordinal()];
                if (i2 == 1) {
                    return 2;
                }
                if (i2 != 2) {
                    return 0;
                }
                return 1;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS193S0101000_51 aLambdaS193S0101000_51) {
        C2350161GsN c2350161GsN = ((TTVideoPlayerManager) aLambdaS193S0101000_51.l0).c;
        c2350161GsN.a.setIntOption(4, aLambdaS193S0101000_51.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS193S0101000_51 aLambdaS193S0101000_51) {
        C2350161GsN c2350161GsN = ((TTVideoPlayerManager) aLambdaS193S0101000_51.l0).c;
        c2350161GsN.a.setIntOption(4, aLambdaS193S0101000_51.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS193S0101000_51 aLambdaS193S0101000_51) {
        long jLIZIZ;
        LiveLocalLifeViewModel liveLocalLifeViewModel = (LiveLocalLifeViewModel) aLambdaS193S0101000_51.l0;
        liveLocalLifeViewModel.L = new C2340941GdV(new C2340991Gda(liveLocalLifeViewModel.a, aLambdaS193S0101000_51.i1));
        final LiveLocalLifeViewModel liveLocalLifeViewModel2 = (LiveLocalLifeViewModel) aLambdaS193S0101000_51.l0;
        Runnable runnable = new Runnable() { // from class: X.1GdS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2340941GdV c2340941GdV = liveLocalLifeViewModel2.L;
                if (c2340941GdV != null) {
                    EventBusWrapper.post(c2340941GdV.LIZ);
                }
                liveLocalLifeViewModel2.L = null;
            }
        };
        C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
        if (c2343671Ghu != null) {
            jLIZIZ = c2343671Ghu.LIZIZ();
        } else {
            jLIZIZ = 1000;
        }
        ThreadUtils.LIZJ(jLIZIZ, runnable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS193S0101000_51 aLambdaS193S0101000_51) {
        if (EComABUtils.isArsEnable()) {
            ((LivePromotionListPagingDataSource) aLambdaS193S0101000_51.l0).LJIJJLI(-1001, null, "isOnPageRequesting, PageRequestOnError");
        }
        ((LivePromotionListPagingDataSource) aLambdaS193S0101000_51.l0).LJIILL(aLambdaS193S0101000_51.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS193S0101000_51 aLambdaS193S0101000_51) {
        long jLIZIZ;
        com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel liveLocalLifeViewModel = (com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel) aLambdaS193S0101000_51.l0;
        liveLocalLifeViewModel.L = new C2340951GdW(new C2340981GdZ(liveLocalLifeViewModel.a, aLambdaS193S0101000_51.i1));
        final com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel liveLocalLifeViewModel2 = (com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel) aLambdaS193S0101000_51.l0;
        Runnable runnable = new Runnable() { // from class: X.1GdX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2340951GdW c2340951GdW = liveLocalLifeViewModel2.L;
                if (c2340951GdW != null) {
                    C207611165u.LIZ(c2340951GdW.LIZ);
                }
                liveLocalLifeViewModel2.L = null;
            }
        };
        C2343681Ghv c2343681GhvLJFF = C2342301Gfh.LJFF();
        if (c2343681GhvLJFF != null) {
            jLIZIZ = c2343681GhvLJFF.LIZIZ();
        } else {
            jLIZIZ = 1000;
        }
        C952350amU.LIZJ(runnable, jLIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS193S0101000_51 aLambdaS193S0101000_51) {
        InterfaceC2351151Gty interfaceC2351151Gty;
        int i = aLambdaS193S0101000_51.i1;
        if (i != 1) {
            if (i == 2 && (interfaceC2351151Gty = ((TTVideoPlayerManager) aLambdaS193S0101000_51.l0).d) != null) {
                interfaceC2351151Gty.LLD(true);
            }
        } else {
            InterfaceC2351151Gty interfaceC2351151Gty2 = ((TTVideoPlayerManager) aLambdaS193S0101000_51.l0).d;
            if (interfaceC2351151Gty2 != null) {
                interfaceC2351151Gty2.LLD(false);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS193S0101000_51 aLambdaS193S0101000_51) {
        T01GameViewController t01GameViewController = (T01GameViewController) aLambdaS193S0101000_51.l0;
        T01RoleInfo t01RoleInfo = t01GameViewController.LIZIZ;
        if (t01RoleInfo != null) {
            int i = aLambdaS193S0101000_51.i1;
            List<C1830410xci> list = t01GameViewController.LIZJ;
            if (list != null && i < list.size()) {
                T01GameStickerView t01GameStickerView = t01GameViewController.LIZ;
                C1830410xci liveInfo = list.get(i);
                t01GameStickerView.getClass();
                Intrinsics.checkNotNullParameter(liveInfo, "liveInfo");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showView liveInfo index:");
                sb.append(liveInfo.LIZ());
                StringBuilderCache.release(sb);
                t01GameStickerView.j.LIZ(new ShowInfoTask(t01RoleInfo, liveInfo));
                t01GameStickerView.LIZIZ();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS193S0101000_51(int i, C2357821HBh c2357821HBh, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = c2357821HBh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS193S0101000_51(int i, TTVideoPlayerManager tTVideoPlayerManager, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = tTVideoPlayerManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS193S0101000_51(T01GameViewController t01GameViewController, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = t01GameViewController;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS193S0101000_51(ECPromotionListHintBannerView eCPromotionListHintBannerView, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = eCPromotionListHintBannerView;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS193S0101000_51(LiveLocalLifeViewModel liveLocalLifeViewModel, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = liveLocalLifeViewModel;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS193S0101000_51(C21453918qs c21453918qs, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = c21453918qs;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS193S0101000_51(TTVideoPlayerManager tTVideoPlayerManager, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = tTVideoPlayerManager;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS193S0101000_51(LivePromotionListPagingDataSource livePromotionListPagingDataSource, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = livePromotionListPagingDataSource;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS193S0101000_51(com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel liveLocalLifeViewModel, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = liveLocalLifeViewModel;
        this.i1 = i;
    }
}
