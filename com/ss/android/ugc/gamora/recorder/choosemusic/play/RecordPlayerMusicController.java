package com.ss.android.ugc.gamora.recorder.choosemusic.play;

import X.C0RGE;
import X.InterfaceC2199731AwK;
import X.InterfaceC2199741AwL;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordPlayerMusicController implements InterfaceC2199731AwK {
    public final FragmentActivity LIZ;
    public final Function3<? super String, ? super MusicModel, ? super String, Unit> LIZIZ;
    public final Function2<? super MusicModel, ? super Exception, Unit> LIZJ;
    public boolean LIZLLL;
    public InterfaceC2199741AwL LJ;
    public final Lazy LJFF;

    @Override // X.InterfaceC2199731AwK
    public final void LLILLIZIL() {
    }

    @Override // X.InterfaceC2199731AwK
    public final void getModel() {
    }

    @Override // X.InterfaceC2199731AwK
    public final FragmentActivity getCurActivity() {
        return this.LIZ;
    }

    public final C0RGE LIZ() {
        return (C0RGE) this.LJFF.getValue();
    }

    @Override // X.InterfaceC2199731AwK
    public final void LLILLJJLI(String str, MusicModel musicModel, String str2) {
        Function3<? super String, ? super MusicModel, ? super String, Unit> function3 = this.LIZIZ;
        if (function3 != null) {
            function3.invoke(str, musicModel, str2);
        }
    }

    public RecordPlayerMusicController(FragmentActivity activity, Function3<? super String, ? super MusicModel, ? super String, Unit> function3, Function2<? super MusicModel, ? super Exception, Unit> function2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = function3;
        this.LIZJ = function2;
        this.LJFF = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS847S0100000_16(this, 1209));
    }
}
