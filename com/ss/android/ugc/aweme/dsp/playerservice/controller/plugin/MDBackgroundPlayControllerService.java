package com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin;

import X.C18RH;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C2195731Aps;
import X.InterfaceC2194661Ao9;
import X.InterfaceC2194751AoI;
import X.InterfaceC2194801AoN;
import X.InterfaceC2195061Aon;
import X.InterfaceC2195501ApV;
import X.InterfaceC2195621Aph;
import X.InterfaceC2195771Apw;
import X.InterfaceC2197421Asb;
import X.InterfaceC2199991Awk;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.PlayBackgroundRightStatus;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.utils.ActivityStack;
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
public final class MDBackgroundPlayControllerService extends C2195731Aps implements InterfaceC2197421Asb, InterfaceC2199991Awk, InterfaceC2195621Aph, ActivityStack.OnAppBackGroundListener {
    public final Function0<Unit> a = new ALambdaS877S0100000_46(this, 374);

    @Override // X.InterfaceC2195621Aph
    public final InterfaceC2195061Aon LJJIL(InterfaceC2195061Aon interfaceC2195061Aon) {
        return interfaceC2195061Aon;
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean pause(C18RH c18rh) {
        return false;
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean seek() {
        return false;
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean stop(C18RH c18rh) {
        return false;
    }

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public final void onUnRegister() {
        super.onUnRegister();
        InterfaceC2195501ApV interfaceC2195501ApV = (InterfaceC2195501ApV) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2195501ApV != null) {
            interfaceC2195501ApV.LJJ(this);
        }
        InterfaceC2195771Apw interfaceC2195771Apw = (InterfaceC2195771Apw) getService(InterfaceC2194801AoN.class);
        if (interfaceC2195771Apw != null) {
            interfaceC2195771Apw.LJIILLIIL(this);
        }
        ActivityStack.removeAppBackGroundListener(this);
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        C2194581Ao1 current;
        PlaybackState playbackStateLIZ;
        InterfaceC2194661Ao9 interfaceC2194661Ao9;
        InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) getService(InterfaceC2194801AoN.class);
        if (interfaceC2194751AoI != null) {
            current = interfaceC2194751AoI.getCurrent();
        } else {
            current = null;
        }
        if (!LJJJLL(current)) {
            InterfaceC2194661Ao9 interfaceC2194661Ao92 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class);
            if (interfaceC2194661Ao92 != null && (playbackStateLIZ = interfaceC2194661Ao92.LIZ()) != null && playbackStateLIZ.isPlayingState()) {
                if (LJJJLZIJ(this) && (interfaceC2194661Ao9 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class)) != null) {
                    interfaceC2194661Ao9.play(null);
                    return;
                }
                return;
            }
            LJJJLZIJ(this);
        }
    }

    @Override // X.InterfaceC2195621Aph
    public final PlayMode LJIL(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        return playMode;
    }

    @Override // X.InterfaceC2199991Awk
    public final C2194581Ao1 processPlayable(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
        return playable;
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean resume(C18RH c18rh) {
        return play(null);
    }

    public final boolean LJJJLL(C2194581Ao1 c2194581Ao1) {
        C2194521Anv c2194521Anv;
        if ((c2194581Ao1 instanceof C2194521Anv) && (c2194521Anv = (C2194521Anv) c2194581Ao1) != null) {
            PlayBackgroundRightStatus playBackgroundRightStatus = c2194521Anv.LJIJI;
            if (playBackgroundRightStatus != null) {
                return playBackgroundRightStatus.canPlayBackground();
            }
            return false;
        }
        return true;
    }

    public static boolean LJJJLZIJ(MDBackgroundPlayControllerService mDBackgroundPlayControllerService) {
        C2194581Ao1 current;
        Function0<Unit> function0 = mDBackgroundPlayControllerService.a;
        mDBackgroundPlayControllerService.getClass();
        InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) mDBackgroundPlayControllerService.getService(InterfaceC2194801AoN.class);
        if (interfaceC2194751AoI != null) {
            current = interfaceC2194751AoI.getCurrent();
        } else {
            current = null;
        }
        C2194581Ao1 c2194581Ao1LJJJLIIL = mDBackgroundPlayControllerService.LJJJLIIL(current, false);
        if (c2194581Ao1LJJJLIIL == null) {
            function0.invoke();
            return false;
        }
        InterfaceC2194801AoN interfaceC2194801AoN = (InterfaceC2194801AoN) mDBackgroundPlayControllerService.getService(InterfaceC2194801AoN.class);
        if (interfaceC2194801AoN != null) {
            interfaceC2194801AoN.LJJIJ(c2194581Ao1LJJJLIIL);
            return true;
        }
        return true;
    }

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public final void onRegister(String namespace) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        super.onRegister(namespace);
        InterfaceC2195501ApV interfaceC2195501ApV = (InterfaceC2195501ApV) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2195501ApV != null) {
            interfaceC2195501ApV.LJJJIL(this);
        }
        InterfaceC2195771Apw interfaceC2195771Apw = (InterfaceC2195771Apw) getService(InterfaceC2194801AoN.class);
        if (interfaceC2195771Apw != null) {
            interfaceC2195771Apw.LJJIIZI(this);
        }
        ActivityStack.addAppBackGroundListener(this);
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean play(C18RH c18rh) {
        C2194581Ao1 current;
        InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) getService(InterfaceC2194801AoN.class);
        if (interfaceC2194751AoI != null) {
            current = interfaceC2194751AoI.getCurrent();
        } else {
            current = null;
        }
        if (ActivityStack.isAppBackGround() && (!LJJJLL(current))) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2195621Aph
    public final C2194581Ao1 LJJIJIIJIL(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
        String str;
        if (ActivityStack.isAppBackGround()) {
            boolean z = true;
            if (!LJJJLL(c2194581Ao1)) {
                String str2 = null;
                if (c18rh != null) {
                    str = c18rh.LIZ;
                } else {
                    str = null;
                }
                if (!Intrinsics.areEqual(str, "operation_from_media_session_skip_to_prev")) {
                    if (c18rh != null) {
                        str2 = c18rh.LIZ;
                    }
                    if (!Intrinsics.areEqual(str2, "operation_from_notification_skip_to_prev")) {
                        z = false;
                    }
                }
                return LJJJLIIL(c2194581Ao1, z);
            }
            return c2194581Ao1;
        }
        return c2194581Ao1;
    }

    public final C2194581Ao1 LJJJLIIL(C2194581Ao1 c2194581Ao1, boolean z) {
        InterfaceC2195061Aon interfaceC2195061AonLJIILIIL;
        String id;
        InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) getService(InterfaceC2194801AoN.class);
        if (interfaceC2194751AoI != null && (interfaceC2195061AonLJIILIIL = interfaceC2194751AoI.LJIILIIL()) != null) {
            List<C2194581Ao1> listLIZIZ = interfaceC2195061AonLJIILIIL.LIZIZ();
            Iterator<C2194581Ao1> it = listLIZIZ.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    String id2 = it.next().getId();
                    if (c2194581Ao1 != null) {
                        id = c2194581Ao1.getId();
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
                        C2194581Ao1 c2194581Ao12 = (C2194581Ao1) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, first);
                        if (LJJJLL(c2194581Ao12)) {
                            return c2194581Ao12;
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
                    C2194581Ao1 c2194581Ao13 = (C2194581Ao1) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, first2);
                    if (LJJJLL(c2194581Ao13)) {
                        return c2194581Ao13;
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
                        C2194581Ao1 c2194581Ao14 = (C2194581Ao1) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, first3);
                        if (LJJJLL(c2194581Ao14)) {
                            return c2194581Ao14;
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
                        C2194581Ao1 c2194581Ao15 = (C2194581Ao1) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, first4);
                        if (LJJJLL(c2194581Ao15)) {
                            return c2194581Ao15;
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
