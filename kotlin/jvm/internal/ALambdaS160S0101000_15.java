package kotlin.jvm.internal;

import X.C0P9P;
import X.C0P9S;
import X.C0PWP;
import X.C183P;
import X.C269190Aa2;
import X.C650040PUx;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC642090P0i;
import X.InterfaceC642410P1o;
import X.InterfaceC642480P1v;
import com.bytedance.android.live.profit.format.voicechat.rtc.ProfitRTCService;
import com.bytedance.android.live.soloktv.viewmodel.PracticeSongViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.KtvControlWidget;
import com.bytedance.android.livesdk.ktvimpl.base.KtvControlWidget$onSceneChanged$1$1;
import com.bytedance.android.livesdk.ktvimpl.base.component.lyric.KaraokeLyricComponent;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.previewsongs.KtvPreviewSongsViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.subwidget.KtvRoomContainerWidget;
import com.bytedance.live.livelink.kmp.impl.core.audio.AndroidAudioManager;
import com.bytedance.live.livelink.kmp.impl.core.audio.CommonAudioManager;
import com.bytedance.live.livelink.kmp.impl.core.instance.AndroidClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.type.AudioScenarioType;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public class ALambdaS160S0101000_15 extends Lambda implements Function0 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS160S0101000_15 aLambdaS160S0101000_15) {
        ((PracticeSongViewModel) aLambdaS160S0101000_15.l0).b = aLambdaS160S0101000_15.i1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS160S0101000_15 aLambdaS160S0101000_15) {
        KaraokeLyricComponent karaokeLyricComponent = (KaraokeLyricComponent) aLambdaS160S0101000_15.l0;
        karaokeLyricComponent.h.setVisibility(aLambdaS160S0101000_15.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS160S0101000_15 aLambdaS160S0101000_15) {
        CopyOnWriteArrayList<C0P9P> copyOnWriteArrayList = ((ProfitRTCService) aLambdaS160S0101000_15.l0).b;
        int i = aLambdaS160S0101000_15.i1;
        Iterator<C0P9P> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL(i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS160S0101000_15 aLambdaS160S0101000_15) {
        KtvRoomContainerWidget ktvRoomContainerWidget = (KtvRoomContainerWidget) aLambdaS160S0101000_15.l0;
        return new KtvPreviewSongsViewModel(ktvRoomContainerWidget.x, aLambdaS160S0101000_15.i1, ktvRoomContainerWidget.y.getRoomEntity().getRoomId());
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS160S0101000_15 aLambdaS160S0101000_15) {
        InterfaceC642410P1o interfaceC642410P1oLIZ;
        InterfaceC642090P0i interfaceC642090P0iLJIIZILJ = ((CommonAudioManager) aLambdaS160S0101000_15.l0).LIZ.LJIIZILJ();
        if (interfaceC642090P0iLJIIZILJ != null && (interfaceC642410P1oLIZ = interfaceC642090P0iLJIIZILJ.LIZ()) != null) {
            interfaceC642410P1oLIZ.LJLIL(aLambdaS160S0101000_15.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS160S0101000_15 aLambdaS160S0101000_15) {
        InterfaceC642410P1o interfaceC642410P1oLIZ;
        InterfaceC642090P0i interfaceC642090P0iLJIIZILJ = ((CommonAudioManager) aLambdaS160S0101000_15.l0).LIZ.LJIIZILJ();
        if (interfaceC642090P0iLJIIZILJ != null && (interfaceC642410P1oLIZ = interfaceC642090P0iLJIIZILJ.LIZ()) != null) {
            interfaceC642410P1oLIZ.LJLILLLLZI(aLambdaS160S0101000_15.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS160S0101000_15 aLambdaS160S0101000_15) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPlayBackVolume volume ");
        sb.append(aLambdaS160S0101000_15.i1);
        C0P9S.LIZJ("AndroidClient", StringBuilderCache.release(sb));
        InterfaceC642480P1v interfaceC642480P1vLJIIJ = ((AndroidClient) aLambdaS160S0101000_15.l0).LIZ.LJIIJ();
        if (interfaceC642480P1vLJIIJ != null) {
            interfaceC642480P1vLJIIJ.LJIILIIL(aLambdaS160S0101000_15.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS160S0101000_15 aLambdaS160S0101000_15) {
        Disposable second;
        InterfaceC1162704Zy<KtvPreviewSongsViewModel> interfaceC1162704ZyDl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
        if (aLambdaS160S0101000_15.i1 == 9) {
            ((KtvControlWidget) aLambdaS160S0101000_15.l0).f = C183P.LIZ(KtvControlWidget$onSceneChanged$1$1.INSTANCE);
            KtvContext.L1.getClass();
            KtvContext ktvContextLJI = C0PWP.LJI();
            if (ktvContextLJI != null && (interfaceC1162204ZtHl1 = ktvContextLJI.Hl1()) != null) {
                interfaceC1162204ZtHl1.setValue(Boolean.TRUE);
            }
        } else {
            C650040PUx.o.getClass();
            C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
            if (c650040PUxLIZ != null && (interfaceC1162704ZyDl1 = c650040PUxLIZ.dl1()) != null) {
                interfaceC1162704ZyDl1.setValue(null);
            }
            Pair<C650040PUx, ? extends Disposable> pair = ((KtvControlWidget) aLambdaS160S0101000_15.l0).f;
            if (pair != null && (second = pair.getSecond()) != null) {
                second.dispose();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS160S0101000_15 aLambdaS160S0101000_15) {
        AudioScenarioType audioScenarioType;
        InterfaceC642410P1o interfaceC642410P1oLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioScenario scenario=");
        sb.append(aLambdaS160S0101000_15.i1);
        C0P9S.LIZJ("AndroidClient", StringBuilderCache.release(sb));
        int i = aLambdaS160S0101000_15.i1;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        audioScenarioType = AudioScenarioType.CHORUS;
                    }
                    return Unit.INSTANCE;
                }
                audioScenarioType = AudioScenarioType.GAMESTREAMING;
            } else {
                audioScenarioType = AudioScenarioType.CHATROOM;
            }
        } else {
            audioScenarioType = AudioScenarioType.DEFAULT;
        }
        InterfaceC642090P0i interfaceC642090P0iLJIIZILJ = ((AndroidAudioManager) aLambdaS160S0101000_15.l0).LIZ.LJIIZILJ();
        if (interfaceC642090P0iLJIIZILJ != null && (interfaceC642410P1oLIZ = interfaceC642090P0iLJIIZILJ.LIZ()) != null) {
            interfaceC642410P1oLIZ.LJIIJJI(audioScenarioType);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS160S0101000_15(int i, KtvControlWidget ktvControlWidget, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = ktvControlWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS160S0101000_15(int i, AndroidClient androidClient, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = androidClient;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS160S0101000_15(int i, AndroidAudioManager androidAudioManager, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = androidAudioManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS160S0101000_15(KtvRoomContainerWidget ktvRoomContainerWidget, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = ktvRoomContainerWidget;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS160S0101000_15(PracticeSongViewModel practiceSongViewModel, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = practiceSongViewModel;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS160S0101000_15(KaraokeLyricComponent karaokeLyricComponent, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = karaokeLyricComponent;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS160S0101000_15(CommonAudioManager commonAudioManager, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = commonAudioManager;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS160S0101000_15(ProfitRTCService profitRTCService, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = profitRTCService;
        this.i1 = i;
    }
}
