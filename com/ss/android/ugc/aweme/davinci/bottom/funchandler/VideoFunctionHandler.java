package com.ss.android.ugc.aweme.davinci.bottom.funchandler;

import X.C0SIV;
import X.C724500SNh;
import X.InterfaceC720320S7f;
import X.InterfaceC721220SAr;
import X.InterfaceC744940T3x;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class VideoFunctionHandler extends C0SIV {
    public final InterfaceC720320S7f LIZLLL;
    public final InterfaceC721220SAr LJ;
    public ViewGroup LJFF;
    public boolean LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final List<String> LJIIJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:316:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0170 A[PHI: r5
      0x0170: PHI (r5v5 boolean) = (r5v10 boolean), (r5v6 boolean) binds: [B:168:0x0538, B:52:0x016e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0364  */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v4, types: [boolean, int] */
    @Override // X.C0SIY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C724500SNh r19) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 2122
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.davinci.bottom.funchandler.VideoFunctionHandler.LIZIZ(X.0SNh):void");
    }

    public final NLEEditorContext LIZLLL() {
        return (NLEEditorContext) this.LJII.getValue();
    }

    public final InterfaceC744940T3x LJ() {
        return (InterfaceC744940T3x) this.LJIIIZ.getValue();
    }

    @Override // X.C0SIY
    public final boolean LIZ(C724500SNh funcItem) {
        Intrinsics.checkNotNullParameter(funcItem, "funcItem");
        return this.LJIIJ.contains(funcItem.LIZLLL);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoFunctionHandler(FragmentActivity activity, InterfaceC720320S7f interfaceC720320S7f, InterfaceC721220SAr interfaceC721220SAr) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZLLL = interfaceC720320S7f;
        this.LJ = interfaceC721220SAr;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(activity, 35));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(activity, 34));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(activity, 36));
        this.LJIIJ = CollectionsKt__CollectionsKt.mutableListOf("music_sync", "video_range", "video_spilt", "video_normal_speed", "video_volume", "video_rotate", "video_reverse", "video_delete", "video_transaction", "video_reshoot");
    }
}
