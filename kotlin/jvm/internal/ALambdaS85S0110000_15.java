package kotlin.jvm.internal;

import X.C0PQD;
import X.C0PVZ;
import X.C0PWE;
import X.C2398061InR;
import X.C2398071InS;
import X.C291400BNn;
import X.C307980BvV;
import X.C311230C1u;
import X.C650160PVj;
import X.C660160PoB;
import X.InterfaceC650530PWu;
import X.InterfaceC651310PZu;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.tuningpanel.model.TuningButtonType;
import com.bytedance.android.live.ktv.common.tuningpanel.tuningbutton.view.TuningButtonListView;
import com.bytedance.android.live.liveinteract.revenue.game.mic.MicSeatStatusAnchorController;
import com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleBusinessWidget;
import com.bytedance.android.live.soloktv.tuningpanel.callback.SoloKtvTuningButtonOuterCallback;
import com.bytedance.android.live.soloktv.tuningpanel.manager.SoloKtvTuningDataContext;
import com.bytedance.android.live.soloktv.viewmodel.SoloKtvEditViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.callback.KSongTuningButtonOuterCallback;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.callback.KSongViceSingerTuningButtonOuterCallback;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.vm.KtvSingChallengeViewModel;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public class ALambdaS85S0110000_15 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS85S0110000_15 aLambdaS85S0110000_15, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AudioSubtitle] updatePublicScreenHeight, enterRoom=");
        sb.append(aLambdaS85S0110000_15.z1);
        ALogger.i("LinkmicSubtitleBusinessWidget", StringBuilderCache.release(sb));
        ((LinkmicSubtitleBusinessWidget) aLambdaS85S0110000_15.l0).dataCenter.lambda$put$1("data_adjust_public_screen_for_subtitle", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS85S0110000_15 aLambdaS85S0110000_15, Object obj) {
        C660160PoB setState = (C660160PoB) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C660160PoB.LIZ(setState, 0, 0, 0, 0.0f, 0L, null, new Pair(((SoloKtvEditViewModel) aLambdaS85S0110000_15.l0).i, Boolean.valueOf(aLambdaS85S0110000_15.z1)), null, 383);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS85S0110000_15 aLambdaS85S0110000_15, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("positionStashPop success, targetIsMicSeatFold: ");
        sb.append(aLambdaS85S0110000_15.z1);
        ALogger.i("MicSeatStatusController#Anchor", StringBuilderCache.release(sb));
        MicSeatStatusAnchorController micSeatStatusAnchorController = (MicSeatStatusAnchorController) aLambdaS85S0110000_15.l0;
        boolean z = micSeatStatusAnchorController.LIZJ;
        boolean z2 = aLambdaS85S0110000_15.z1;
        if (z != z2) {
            micSeatStatusAnchorController.LIZJ = z2;
            C307980BvV c307980BvV = C311230C1u.LIZ;
            if (c307980BvV != null) {
                c307980BvV.LJZ(Boolean.valueOf(z2), "is_mic_seat_fold");
            }
            MicSeatStatusAnchorController micSeatStatusAnchorController2 = (MicSeatStatusAnchorController) aLambdaS85S0110000_15.l0;
            boolean z3 = aLambdaS85S0110000_15.z1;
            micSeatStatusAnchorController2.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateSei, isMicSeatFold: ");
            sb2.append(z3);
            ALogger.i("MicSeatStatusController#Anchor", StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS85S0110000_15 aLambdaS85S0110000_15, Object obj) {
        TuningButtonType tuningButtonType;
        InterfaceC650530PWu interfaceC650530PWuLJ;
        C291400BNn c291400BNn = (C291400BNn) obj;
        if (c291400BNn != null) {
            tuningButtonType = c291400BNn.LIZ;
        } else {
            tuningButtonType = null;
        }
        if (tuningButtonType == TuningButtonType.ECHO_ITEM && (interfaceC650530PWuLJ = ((KSongViceSingerTuningButtonOuterCallback) aLambdaS85S0110000_15.l0).LJ()) != null && interfaceC650530PWuLJ.LJIIJJI(true)) {
            InterfaceC650530PWu interfaceC650530PWuLJ2 = ((KSongViceSingerTuningButtonOuterCallback) aLambdaS85S0110000_15.l0).LJ();
            if (interfaceC650530PWuLJ2 != null) {
                interfaceC650530PWuLJ2.LJJI(aLambdaS85S0110000_15.z1);
            }
            InterfaceC650530PWu interfaceC650530PWuLJ3 = ((KSongViceSingerTuningButtonOuterCallback) aLambdaS85S0110000_15.l0).LJ();
            if (interfaceC650530PWuLJ3 != null) {
                interfaceC650530PWuLJ3.LJJJJJ(aLambdaS85S0110000_15.z1);
            }
            c291400BNn.LIZJ = aLambdaS85S0110000_15.z1;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS85S0110000_15 aLambdaS85S0110000_15, Object obj) {
        if (((KtvSingChallengeViewModel) aLambdaS85S0110000_15.l0).isAnchor() && aLambdaS85S0110000_15.z1) {
            ((KtvSingChallengeViewModel) aLambdaS85S0110000_15.l0).wl1();
        } else {
            KtvSingChallengeViewModel ktvSingChallengeViewModel = (KtvSingChallengeViewModel) aLambdaS85S0110000_15.l0;
            ktvSingChallengeViewModel.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("transChallengeStatusWithSingState songState=");
            sb.append(KtvSingChallengeViewModel.fl1());
            sb.append(", challengeState=");
            sb.append(ktvSingChallengeViewModel.v.LIZIZ());
            ALogger.i("KtvSingChallengeViewModel", StringBuilderCache.release(sb));
            C0PVZ c0pvzFl1 = KtvSingChallengeViewModel.fl1();
            if (c0pvzFl1 instanceof C0PWE) {
                ktvSingChallengeViewModel.g = true;
                ktvSingChallengeViewModel.v.transition(C2398071InS.LIZIZ, null);
            } else if ((c0pvzFl1 instanceof C650160PVj) || c0pvzFl1 == null) {
                ktvSingChallengeViewModel.v.transition(C2398061InR.LIZIZ, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS85S0110000_15 aLambdaS85S0110000_15, Object obj) {
        TuningButtonType tuningButtonType;
        TuningButtonType tuningButtonType2;
        InterfaceC651310PZu interfaceC651310PZu;
        C291400BNn c291400BNn = (C291400BNn) obj;
        TuningButtonType tuningButtonType3 = null;
        if (c291400BNn != null) {
            tuningButtonType = c291400BNn.LIZ;
        } else {
            tuningButtonType = null;
        }
        if (tuningButtonType == TuningButtonType.ECHO_ITEM) {
            InterfaceC650530PWu interfaceC650530PWu = ((TuningButtonListView) aLambdaS85S0110000_15.l0).c;
            if (interfaceC650530PWu != null && interfaceC650530PWu.LJIIJJI(true)) {
                ((TuningButtonListView) aLambdaS85S0110000_15.l0).c.LJJI(aLambdaS85S0110000_15.z1);
                ((TuningButtonListView) aLambdaS85S0110000_15.l0).c.LJJJJJ(aLambdaS85S0110000_15.z1);
                c291400BNn.LIZJ = aLambdaS85S0110000_15.z1;
            }
        } else {
            if (c291400BNn != null) {
                tuningButtonType2 = c291400BNn.LIZ;
            } else {
                tuningButtonType2 = null;
            }
            if (tuningButtonType2 == TuningButtonType.ORIGIN_ITEM) {
                InterfaceC651310PZu interfaceC651310PZu2 = ((TuningButtonListView) aLambdaS85S0110000_15.l0).d;
                if (interfaceC651310PZu2 != null && interfaceC651310PZu2.LJIILJJIL()) {
                    InterfaceC650530PWu interfaceC650530PWu2 = ((TuningButtonListView) aLambdaS85S0110000_15.l0).c;
                    if (interfaceC650530PWu2 != null) {
                        interfaceC650530PWu2.LJJJLZIJ(aLambdaS85S0110000_15.z1);
                    }
                    c291400BNn.LIZJ = aLambdaS85S0110000_15.z1;
                }
            } else {
                if (c291400BNn != null) {
                    tuningButtonType3 = c291400BNn.LIZ;
                }
                if (tuningButtonType3 == TuningButtonType.SCORE_ITEM && (interfaceC651310PZu = ((TuningButtonListView) aLambdaS85S0110000_15.l0).d) != null && interfaceC651310PZu.LIZJ()) {
                    ((TuningButtonListView) aLambdaS85S0110000_15.l0).d.LJIILLIIL(aLambdaS85S0110000_15.z1);
                    c291400BNn.LIZJ = aLambdaS85S0110000_15.z1;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS85S0110000_15 aLambdaS85S0110000_15, Object obj) {
        TuningButtonType tuningButtonType;
        TuningButtonType tuningButtonType2;
        SoloKtvTuningDataContext soloKtvTuningDataContextLIZ;
        InterfaceC651310PZu interfaceC651310PZu;
        InterfaceC651310PZu interfaceC651310PZu2;
        InterfaceC651310PZu interfaceC651310PZu3;
        C291400BNn c291400BNn = (C291400BNn) obj;
        TuningButtonType tuningButtonType3 = null;
        if (c291400BNn != null) {
            tuningButtonType = c291400BNn.LIZ;
        } else {
            tuningButtonType = null;
        }
        if (tuningButtonType == TuningButtonType.ECHO_ITEM) {
            InterfaceC650530PWu interfaceC650530PWuLJFF = ((SoloKtvTuningButtonOuterCallback) aLambdaS85S0110000_15.l0).LJFF();
            if (interfaceC650530PWuLJFF != null && interfaceC650530PWuLJFF.LJIIJJI(true)) {
                InterfaceC650530PWu interfaceC650530PWuLJFF2 = ((SoloKtvTuningButtonOuterCallback) aLambdaS85S0110000_15.l0).LJFF();
                if (interfaceC650530PWuLJFF2 != null) {
                    interfaceC650530PWuLJFF2.LJJI(aLambdaS85S0110000_15.z1);
                }
                InterfaceC650530PWu interfaceC650530PWuLJFF3 = ((SoloKtvTuningButtonOuterCallback) aLambdaS85S0110000_15.l0).LJFF();
                if (interfaceC650530PWuLJFF3 != null) {
                    interfaceC650530PWuLJFF3.LJJJJJ(aLambdaS85S0110000_15.z1);
                }
                c291400BNn.LIZJ = aLambdaS85S0110000_15.z1;
            }
        } else {
            if (c291400BNn != null) {
                tuningButtonType2 = c291400BNn.LIZ;
            } else {
                tuningButtonType2 = null;
            }
            if (tuningButtonType2 == TuningButtonType.ORIGIN_ITEM) {
                SoloKtvTuningDataContext soloKtvTuningDataContextLIZ2 = SoloKtvTuningDataContext.Companion.LIZ();
                if (soloKtvTuningDataContextLIZ2 != null && (interfaceC651310PZu3 = soloKtvTuningDataContextLIZ2.c) != null && interfaceC651310PZu3.LJIILJJIL()) {
                    InterfaceC650530PWu interfaceC650530PWuLJFF4 = ((SoloKtvTuningButtonOuterCallback) aLambdaS85S0110000_15.l0).LJFF();
                    if (interfaceC650530PWuLJFF4 != null) {
                        interfaceC650530PWuLJFF4.LJJJLZIJ(aLambdaS85S0110000_15.z1);
                    }
                    c291400BNn.LIZJ = aLambdaS85S0110000_15.z1;
                }
            } else {
                if (c291400BNn != null) {
                    tuningButtonType3 = c291400BNn.LIZ;
                }
                if (tuningButtonType3 == TuningButtonType.SCORE_ITEM && (soloKtvTuningDataContextLIZ = SoloKtvTuningDataContext.Companion.LIZ()) != null && (interfaceC651310PZu = soloKtvTuningDataContextLIZ.c) != null && interfaceC651310PZu.LIZJ()) {
                    SoloKtvTuningDataContext soloKtvTuningDataContextLIZ3 = SoloKtvTuningDataContext.Companion.LIZ();
                    if (soloKtvTuningDataContextLIZ3 != null && (interfaceC651310PZu2 = soloKtvTuningDataContextLIZ3.c) != null) {
                        interfaceC651310PZu2.LJIILLIIL(aLambdaS85S0110000_15.z1);
                    }
                    c291400BNn.LIZJ = aLambdaS85S0110000_15.z1;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS85S0110000_15 aLambdaS85S0110000_15, Object obj) {
        TuningButtonType tuningButtonType;
        TuningButtonType tuningButtonType2;
        TuningButtonType tuningButtonType3;
        InterfaceC651310PZu interfaceC651310PZuLJFF;
        MusicPanel musicPanelLJIIJ;
        MusicPanel musicPanelLJIIJ2;
        MusicPanel musicPanelLJIIJ3;
        C291400BNn c291400BNn = (C291400BNn) obj;
        String title = null;
        if (c291400BNn != null) {
            tuningButtonType = c291400BNn.LIZ;
        } else {
            tuningButtonType = null;
        }
        if (tuningButtonType == TuningButtonType.ECHO_ITEM) {
            InterfaceC650530PWu interfaceC650530PWu = ((KSongTuningButtonOuterCallback) aLambdaS85S0110000_15.l0).LIZ;
            if (interfaceC650530PWu != null && interfaceC650530PWu.LJIIJJI(true)) {
                ((KSongTuningButtonOuterCallback) aLambdaS85S0110000_15.l0).LIZ.LJJI(aLambdaS85S0110000_15.z1);
                ((KSongTuningButtonOuterCallback) aLambdaS85S0110000_15.l0).LIZ.LJJJJJ(aLambdaS85S0110000_15.z1);
                boolean z = aLambdaS85S0110000_15.z1;
                c291400BNn.LIZJ = z;
                InterfaceC651310PZu interfaceC651310PZuLJFF2 = ((KSongTuningButtonOuterCallback) aLambdaS85S0110000_15.l0).LJFF();
                if (interfaceC651310PZuLJFF2 != null && (musicPanelLJIIJ3 = interfaceC651310PZuLJFF2.LJIIJ()) != null) {
                    title = musicPanelLJIIJ3.getTitle();
                }
                C0PQD.LIZ("echoSwitch", title, z);
            }
        } else {
            if (c291400BNn != null) {
                tuningButtonType2 = c291400BNn.LIZ;
            } else {
                tuningButtonType2 = null;
            }
            if (tuningButtonType2 == TuningButtonType.ORIGIN_ITEM) {
                InterfaceC651310PZu interfaceC651310PZuLJFF3 = ((KSongTuningButtonOuterCallback) aLambdaS85S0110000_15.l0).LJFF();
                if (interfaceC651310PZuLJFF3 != null && interfaceC651310PZuLJFF3.LJIILJJIL()) {
                    InterfaceC650530PWu interfaceC650530PWu2 = ((KSongTuningButtonOuterCallback) aLambdaS85S0110000_15.l0).LIZ;
                    if (interfaceC650530PWu2 != null) {
                        interfaceC650530PWu2.LJJJLZIJ(aLambdaS85S0110000_15.z1);
                    }
                    boolean z2 = aLambdaS85S0110000_15.z1;
                    c291400BNn.LIZJ = z2;
                    InterfaceC651310PZu interfaceC651310PZuLJFF4 = ((KSongTuningButtonOuterCallback) aLambdaS85S0110000_15.l0).LJFF();
                    if (interfaceC651310PZuLJFF4 != null && (musicPanelLJIIJ2 = interfaceC651310PZuLJFF4.LJIIJ()) != null) {
                        title = musicPanelLJIIJ2.getTitle();
                    }
                    C0PQD.LIZ("originalSwitch", title, z2);
                }
            } else {
                if (c291400BNn != null) {
                    tuningButtonType3 = c291400BNn.LIZ;
                } else {
                    tuningButtonType3 = null;
                }
                if (tuningButtonType3 == TuningButtonType.SCORE_ITEM && (interfaceC651310PZuLJFF = ((KSongTuningButtonOuterCallback) aLambdaS85S0110000_15.l0).LJFF()) != null && interfaceC651310PZuLJFF.LIZJ()) {
                    InterfaceC651310PZu interfaceC651310PZuLJFF5 = ((KSongTuningButtonOuterCallback) aLambdaS85S0110000_15.l0).LJFF();
                    if (interfaceC651310PZuLJFF5 != null) {
                        interfaceC651310PZuLJFF5.LJIILLIIL(aLambdaS85S0110000_15.z1);
                    }
                    boolean z3 = aLambdaS85S0110000_15.z1;
                    c291400BNn.LIZJ = z3;
                    InterfaceC651310PZu interfaceC651310PZuLJFF6 = ((KSongTuningButtonOuterCallback) aLambdaS85S0110000_15.l0).LJFF();
                    if (interfaceC651310PZuLJFF6 != null && (musicPanelLJIIJ = interfaceC651310PZuLJFF6.LJIIJ()) != null) {
                        title = musicPanelLJIIJ.getTitle();
                    }
                    C0PQD.LIZ("midiSwitch", title, z3);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S0110000_15(boolean z, LinkmicSubtitleBusinessWidget linkmicSubtitleBusinessWidget, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = linkmicSubtitleBusinessWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S0110000_15(boolean z, MicSeatStatusAnchorController micSeatStatusAnchorController, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = micSeatStatusAnchorController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S0110000_15(TuningButtonListView tuningButtonListView, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = tuningButtonListView;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S0110000_15(KSongViceSingerTuningButtonOuterCallback kSongViceSingerTuningButtonOuterCallback, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = kSongViceSingerTuningButtonOuterCallback;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S0110000_15(KtvSingChallengeViewModel ktvSingChallengeViewModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = ktvSingChallengeViewModel;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S0110000_15(SoloKtvTuningButtonOuterCallback soloKtvTuningButtonOuterCallback, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = soloKtvTuningButtonOuterCallback;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S0110000_15(KSongTuningButtonOuterCallback kSongTuningButtonOuterCallback, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = kSongTuningButtonOuterCallback;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S0110000_15(SoloKtvEditViewModel soloKtvEditViewModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = soloKtvEditViewModel;
        this.z1 = z;
    }
}
