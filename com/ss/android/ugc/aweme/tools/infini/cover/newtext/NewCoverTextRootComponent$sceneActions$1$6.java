package com.ss.android.ugc.aweme.tools.infini.cover.newtext;

import X.C1372660liP;
import X.C2274291DtI;
import X.C733600SjL;
import X.C734010Sk0;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class NewCoverTextRootComponent$sceneActions$1$6 extends FunctionReferenceImpl implements Function0<Unit> {
    public NewCoverTextRootComponent$sceneActions$1$6(Object obj) {
        super(0, obj, NewCoverTextRootComponent.class, "banTextTemplate", "banTextTemplate()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        String str;
        C734010Sk0 c734010Sk0E0;
        NewCoverTextRootComponent newCoverTextRootComponent = (NewCoverTextRootComponent) this.receiver;
        if (newCoverTextRootComponent.x != null && (c734010Sk0E0 = newCoverTextRootComponent.E0()) != null) {
            C733600SjL c733600SjL = newCoverTextRootComponent.x;
            Intrinsics.checkNotNull(c733600SjL);
            c734010Sk0E0.Cf1(c733600SjL);
        }
        C1372660liP c1372660liP = newCoverTextRootComponent.z;
        if (c1372660liP != null) {
            str = c1372660liP.LJ;
        } else {
            str = null;
        }
        newCoverTextRootComponent.y = newCoverTextRootComponent.x;
        if (!Intrinsics.areEqual(newCoverTextRootComponent.G, str) && !Intrinsics.areEqual(newCoverTextRootComponent.G, C2274291DtI.LJFF(newCoverTextRootComponent).getString(R.string.__res_0x7f11719a))) {
            newCoverTextRootComponent.x = null;
            newCoverTextRootComponent.z = null;
            String str2 = newCoverTextRootComponent.G;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            NewCoverTextRootScene newCoverTextRootSceneB0 = newCoverTextRootComponent.B0();
            String str4 = newCoverTextRootComponent.G;
            if (str4 != null) {
                str3 = str4;
            }
            newCoverTextRootComponent.Q0(null, null, str2, newCoverTextRootSceneB0.LLJLIL(str3));
            return;
        }
        newCoverTextRootComponent.Tc0(true, true);
    }
}
