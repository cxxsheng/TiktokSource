package com.ss.android.ugc.gamora.editor.cutmusic;

import X.C701690RXo;
import X.C714510Rte;
import X.C715700RvZ;
import X.InterfaceC716520Rwt;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class EditMusicCutComponent$scene$2$3 extends FunctionReferenceImpl implements Function2<Boolean, Integer, Unit> {
    public EditMusicCutComponent$scene$2$3(Object obj) {
        super(2, obj, C715700RvZ.class, "onApplyWholeMusic", "onApplyWholeMusic(ZI)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Integer num) {
        invoke(bool.booleanValue(), num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, int i) {
        int iMin;
        C715700RvZ c715700RvZ = (C715700RvZ) this.receiver;
        c715700RvZ.getClass();
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        if (aVMusic != null) {
            if (z) {
                iMin = aVMusic.duration;
                i = 0;
            } else {
                iMin = Math.min(c715700RvZ.o, aVMusic.getDuration());
            }
            InterfaceC716520Rwt interfaceC716520RwtD0 = c715700RvZ.D0();
            C714510Rte c714510Rte = new C714510Rte(i, iMin, c715700RvZ.E0().getEditMusicModel().getEnableMusicLoop());
            c714510Rte.LIZLLL = true;
            interfaceC716520RwtD0.CE0(c714510Rte);
        }
    }
}
