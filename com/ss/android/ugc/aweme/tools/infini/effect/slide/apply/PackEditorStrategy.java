package com.ss.android.ugc.aweme.tools.infini.effect.slide.apply;

import X.C712700Rqj;
import X.InterfaceC432190GqM;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.bytedance.creationkit.jni.NPPreset;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes10.dex */
public final class PackEditorStrategy implements InterfaceC432190GqM {
    public final LifecycleCoroutineScope LIZ;
    public final PackEditor LIZIZ;

    @Override // X.InterfaceC432190GqM
    public final void Z4() {
        this.LIZIZ.LJI().Z4();
    }

    @Override // X.InterfaceC432190GqM
    public final Job LIZIZ(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return this.LIZ.launchWhenCreated(new PackEditorStrategy$launchCoroutine$1(block, null));
    }

    public PackEditorStrategy(LifecycleCoroutineScope lifecycleScope, PackEditorRuntime editor) {
        Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.LIZ = lifecycleScope;
        this.LIZIZ = editor;
    }

    @Override // X.InterfaceC432190GqM
    public final void LIZ(AVMusic aVMusic, NPPreset nPPreset) {
        C712700Rqj c712700Rqj;
        if (aVMusic == null) {
            c712700Rqj = null;
        } else {
            c712700Rqj = new C712700Rqj(aVMusic.path, aVMusic.musicName, aVMusic.mid, aVMusic.duration);
        }
        this.LIZIZ.LJI().p5(c712700Rqj, nPPreset);
    }
}
