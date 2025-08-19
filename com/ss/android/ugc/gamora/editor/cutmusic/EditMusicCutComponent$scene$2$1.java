package com.ss.android.ugc.gamora.editor.cutmusic;

import X.C0S1H;
import X.C1776250wDM;
import X.C1G59;
import X.C701690RXo;
import X.C714510Rte;
import X.C715700RvZ;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.vesdk.VEEditor;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class EditMusicCutComponent$scene$2$1 extends FunctionReferenceImpl implements Function5<Integer, Integer, Boolean, Boolean, Boolean, Unit> {
    public EditMusicCutComponent$scene$2$1(Object obj) {
        super(5, obj, C715700RvZ.class, "playMusic", "playMusic(IIZZZ)V", 0);
    }

    @Override // kotlin.jvm.functions.Function5
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Boolean bool, Boolean bool2, Boolean bool3) {
        invoke(num.intValue(), num2.intValue(), bool.booleanValue(), bool2.booleanValue(), bool3.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i, int i2, boolean z, boolean z2, boolean z3) {
        int iMin;
        C715700RvZ c715700RvZ = (C715700RvZ) this.receiver;
        if (!c715700RvZ.E0().isImageEditMode() && !c715700RvZ.E0().isOriginTextMode()) {
            AVMusic aVMusic = C701690RXo.LJ().LIZ;
            C0S1H c0s1h = (C0S1H) c715700RvZ.D0().Ll().getValue();
            if (c0s1h != null) {
                if (aVMusic != null && aVMusic.getShootDuration() > 0) {
                    if (Math.abs(c0s1h.getDuration() - aVMusic.getShootDuration()) >= 1000) {
                        iMin = aVMusic.getShootDuration();
                    } else {
                        iMin = c0s1h.getDuration();
                    }
                } else {
                    iMin = Math.min(15000, c0s1h.getDuration());
                }
                c715700RvZ.D0().CE0(new C714510Rte(i, Math.min(iMin, c0s1h.getDuration()), z3));
                int iLLIZLLLIL = c0s1h.LLIZLLLIL(0, VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek, c715700RvZ.q);
                if (iLLIZLLLIL != 0) {
                    C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onPlayMusic seek error: ");
                    sb.append(iLLIZLLLIL);
                    C1G59.LJI(c1776250wDM, StringBuilderCache.release(sb));
                }
                if (z) {
                    CreativeMonitorExperiment.LJII("lyricsticker_clip_adjust", new ALambdaS490S0200000_17(c715700RvZ, aVMusic, 401));
                    return;
                }
                return;
            }
            return;
        }
        if (C701690RXo.LJ().LIZ == null) {
            return;
        }
        if (z2) {
            i = 0;
        }
        c715700RvZ.D0().CE0(new C714510Rte(i, i2, false));
    }
}
