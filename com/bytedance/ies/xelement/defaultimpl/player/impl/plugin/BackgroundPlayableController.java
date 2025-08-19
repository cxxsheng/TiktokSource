package com.bytedance.ies.xelement.defaultimpl.player.impl.plugin;

import X.AbstractC2200471AxW;
import X.C2200371AxM;
import X.C2200481AxX;
import X.C2349611GrU;
import X.C2349701Grd;
import X.InterfaceC2200331AxI;
import X.InterfaceC2200461AxV;
import X.InterfaceC2200501AxZ;
import X.InterfaceC2200551Axe;
import X.InterfaceC2201931Azs;
import X.InterfaceC2349761Grj;
import X.InterfaceC2349811Gro;
import X.InterfaceC2349971Gs4;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.PlaybackState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.queue.PlayMode;
import com.bytedance.ies.xelement.defaultimpl.player.impl.entity.XAudioSrc;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes42.dex */
public final class BackgroundPlayableController extends AbstractC2200471AxW implements InterfaceC2349971Gs4, InterfaceC2349811Gro, InterfaceC2201931Azs {
    public final InterfaceC2200551Axe b;
    public final Function0<Unit> c = new ALambdaS877S0100000_46(this, 138);

    @Override // X.InterfaceC2349811Gro
    public final InterfaceC2349761Grj LIZ(InterfaceC2349761Grj interfaceC2349761Grj) {
        return interfaceC2349761Grj;
    }

    @Override // X.InterfaceC2349971Gs4
    public final boolean LIZIZ(C2200371AxM c2200371AxM) {
        return false;
    }

    @Override // X.InterfaceC2349971Gs4
    public final boolean LIZJ(C2200371AxM c2200371AxM) {
        return false;
    }

    @Override // X.InterfaceC2349971Gs4
    public final C2349611GrU LJIIIZ(C2349611GrU c2349611GrU) {
        return c2349611GrU;
    }

    @Override // X.InterfaceC2201931Azs
    public final void onAppForeground() {
    }

    @Override // X.InterfaceC2349971Gs4
    public final boolean seek() {
        return false;
    }

    @Override // X.InterfaceC2349911Gry
    public final void onDetach() {
        C2200481AxX c2200481AxX = this.a;
        if (c2200481AxX != null) {
            c2200481AxX.LIZJ.LJIIIZ(this);
            c2200481AxX.LIZLLL.LJ(this);
        }
        InterfaceC2200551Axe interfaceC2200551Axe = this.b;
        if (interfaceC2200551Axe != null) {
            interfaceC2200551Axe.LIZJ(this);
        }
    }

    @Override // X.InterfaceC2201931Azs
    public final void onAppBackground() {
        InterfaceC2200501AxZ current;
        InterfaceC2200331AxI interfaceC2200331AxI;
        PlaybackState playbackStateLIZ;
        C2200481AxX c2200481AxX;
        InterfaceC2200331AxI interfaceC2200331AxI2;
        InterfaceC2200461AxV interfaceC2200461AxV;
        C2200481AxX c2200481AxX2 = this.a;
        if (c2200481AxX2 != null && (interfaceC2200461AxV = c2200481AxX2.LJFF) != null) {
            current = interfaceC2200461AxV.getCurrent();
        } else {
            current = null;
        }
        if (!LJIJ(current)) {
            C2200481AxX c2200481AxX3 = this.a;
            if (c2200481AxX3 != null && (interfaceC2200331AxI = c2200481AxX3.LJ) != null && (playbackStateLIZ = interfaceC2200331AxI.LIZ()) != null && playbackStateLIZ.isPlayingState()) {
                if (LJIJI(this) && (c2200481AxX = this.a) != null && (interfaceC2200331AxI2 = c2200481AxX.LJ) != null) {
                    interfaceC2200331AxI2.LJFF(null);
                    return;
                }
                return;
            }
            LJIJI(this);
        }
    }

    @Override // X.InterfaceC2349971Gs4
    public final boolean LIZLLL(C2200371AxM c2200371AxM) {
        return LJFF(null);
    }

    @Override // X.InterfaceC2349811Gro
    public final PlayMode LJIIIIZZ(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        return playMode;
    }

    public BackgroundPlayableController(InterfaceC2200551Axe interfaceC2200551Axe) {
        this.b = interfaceC2200551Axe;
    }

    public static boolean LJIJ(InterfaceC2200501AxZ interfaceC2200501AxZ) {
        XAudioSrc xAudioSrc;
        Boolean mCanBackgroundPlay;
        if (interfaceC2200501AxZ instanceof XAudioSrc) {
            xAudioSrc = (XAudioSrc) interfaceC2200501AxZ;
        } else {
            xAudioSrc = null;
        }
        if (xAudioSrc == null || (mCanBackgroundPlay = xAudioSrc.getMCanBackgroundPlay()) == null) {
            return true;
        }
        return mCanBackgroundPlay.booleanValue();
    }

    @Override // X.AbstractC2200471AxW, X.InterfaceC2349911Gry
    public final void LJIILLIIL(C2200481AxX attachInfo) {
        Intrinsics.checkNotNullParameter(attachInfo, "attachInfo");
        this.a = attachInfo;
        attachInfo.LIZJ.LJIJI(this);
        attachInfo.LIZLLL.LJIIJJI(this);
        InterfaceC2200551Axe interfaceC2200551Axe = this.b;
        if (interfaceC2200551Axe != null) {
            interfaceC2200551Axe.LIZIZ(this);
        }
    }

    public static boolean LJIJI(BackgroundPlayableController backgroundPlayableController) {
        InterfaceC2200501AxZ current;
        InterfaceC2200461AxV interfaceC2200461AxV;
        InterfaceC2200461AxV interfaceC2200461AxV2;
        Function0<Unit> function0 = backgroundPlayableController.c;
        C2200481AxX c2200481AxX = backgroundPlayableController.a;
        if (c2200481AxX != null && (interfaceC2200461AxV2 = c2200481AxX.LJFF) != null) {
            current = interfaceC2200461AxV2.getCurrent();
        } else {
            current = null;
        }
        InterfaceC2200501AxZ interfaceC2200501AxZLJIIZILJ = backgroundPlayableController.LJIIZILJ(current, false);
        if (interfaceC2200501AxZLJIIZILJ == null) {
            function0.invoke();
            return false;
        }
        C2200481AxX c2200481AxX2 = backgroundPlayableController.a;
        if (c2200481AxX2 != null && (interfaceC2200461AxV = c2200481AxX2.LJFF) != null) {
            interfaceC2200461AxV.LJIILLIIL(interfaceC2200501AxZLJIIZILJ, null);
            return true;
        }
        return true;
    }

    @Override // X.InterfaceC2349971Gs4
    public final boolean LJFF(C2200371AxM c2200371AxM) {
        InterfaceC2200501AxZ current;
        InterfaceC2200461AxV interfaceC2200461AxV;
        C2200481AxX c2200481AxX = this.a;
        if (c2200481AxX != null && (interfaceC2200461AxV = c2200481AxX.LJFF) != null) {
            current = interfaceC2200461AxV.getCurrent();
        } else {
            current = null;
        }
        InterfaceC2200551Axe interfaceC2200551Axe = this.b;
        if (interfaceC2200551Axe == null || !interfaceC2200551Axe.isAppBackground() || !(!LJIJ(current))) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("This song ");
        sb.append(current);
        sb.append(" not support playing background.");
        StringBuilderCache.release(sb);
        C2349701Grd.LIZ("MusicActionBackgroundPlayableController");
        return true;
    }

    @Override // X.InterfaceC2349811Gro
    public final InterfaceC2200501AxZ LJIILL(InterfaceC2200501AxZ interfaceC2200501AxZ, C2200371AxM c2200371AxM) {
        String str;
        InterfaceC2200551Axe interfaceC2200551Axe = this.b;
        if (interfaceC2200551Axe != null && interfaceC2200551Axe.isAppBackground() && (!LJIJ(interfaceC2200501AxZ))) {
            if (c2200371AxM != null) {
                str = c2200371AxM.LIZ;
            } else {
                str = null;
            }
            return LJIIZILJ(interfaceC2200501AxZ, Intrinsics.areEqual(str, "operation_from_media_session_skip_to_prev"));
        }
        return interfaceC2200501AxZ;
    }

    public final InterfaceC2200501AxZ LJIIZILJ(InterfaceC2200501AxZ interfaceC2200501AxZ, boolean z) {
        InterfaceC2200461AxV interfaceC2200461AxV;
        InterfaceC2349761Grj interfaceC2349761GrjLJIILIIL;
        String id;
        C2200481AxX c2200481AxX = this.a;
        if (c2200481AxX != null && (interfaceC2200461AxV = c2200481AxX.LJFF) != null && (interfaceC2349761GrjLJIILIIL = interfaceC2200461AxV.LJIILIIL()) != null) {
            List<InterfaceC2200501AxZ> listLIZIZ = interfaceC2349761GrjLJIILIIL.LIZIZ();
            Iterator<InterfaceC2200501AxZ> it = listLIZIZ.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    String id2 = it.next().getId();
                    if (interfaceC2200501AxZ != null) {
                        id = interfaceC2200501AxZ.getId();
                    } else {
                        id = null;
                    }
                    if (Intrinsics.areEqual(id2, id)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (z) {
                IntProgression intProgressionDownTo = RangesKt___RangesKt.downTo(i - 1, 0);
                int first = intProgressionDownTo.getFirst();
                int last = intProgressionDownTo.getLast();
                int step = intProgressionDownTo.getStep();
                if (step <= 0 ? !(step >= 0 || last > first) : first <= last) {
                    while (true) {
                        InterfaceC2200501AxZ interfaceC2200501AxZ2 = (InterfaceC2200501AxZ) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, first);
                        if (LJIJ(interfaceC2200501AxZ2)) {
                            return interfaceC2200501AxZ2;
                        }
                        if (first == last) {
                            break;
                        }
                        first += step;
                    }
                }
                IntProgression intProgressionDownTo2 = RangesKt___RangesKt.downTo(listLIZIZ.size() - 1, i + 1);
                int first2 = intProgressionDownTo2.getFirst();
                int last2 = intProgressionDownTo2.getLast();
                int step2 = intProgressionDownTo2.getStep();
                if (step2 > 0) {
                    if (first2 > last2) {
                        return null;
                    }
                } else if (step2 < 0 && last2 <= first2) {
                }
                while (true) {
                    InterfaceC2200501AxZ interfaceC2200501AxZ3 = (InterfaceC2200501AxZ) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, first2);
                    if (LJIJ(interfaceC2200501AxZ3)) {
                        return interfaceC2200501AxZ3;
                    }
                    if (first2 == last2) {
                        break;
                    }
                    first2 += step2;
                }
            } else {
                IntRange intRangeUntil = RangesKt___RangesKt.until(i + 1, listLIZIZ.size());
                int first3 = intRangeUntil.getFirst();
                int last3 = intRangeUntil.getLast();
                if (first3 <= last3) {
                    while (true) {
                        InterfaceC2200501AxZ interfaceC2200501AxZ4 = (InterfaceC2200501AxZ) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, first3);
                        if (LJIJ(interfaceC2200501AxZ4)) {
                            return interfaceC2200501AxZ4;
                        }
                        if (first3 == last3) {
                            break;
                        }
                        first3++;
                    }
                }
                IntRange intRangeUntil2 = RangesKt___RangesKt.until(0, i);
                int first4 = intRangeUntil2.getFirst();
                int last4 = intRangeUntil2.getLast();
                if (first4 <= last4) {
                    while (true) {
                        InterfaceC2200501AxZ interfaceC2200501AxZ5 = (InterfaceC2200501AxZ) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, first4);
                        if (LJIJ(interfaceC2200501AxZ5)) {
                            return interfaceC2200501AxZ5;
                        }
                        if (first4 == last4) {
                            break;
                        }
                        first4++;
                    }
                }
            }
        }
        return null;
    }
}
