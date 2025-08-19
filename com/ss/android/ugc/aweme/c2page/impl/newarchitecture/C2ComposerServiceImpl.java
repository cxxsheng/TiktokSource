package com.ss.android.ugc.aweme.c2page.impl.newarchitecture;

import X.C0ME3;
import X.InterfaceC2205021BBp;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.assemble.IC2ComposerService;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.C2FeedArguments;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class C2ComposerServiceImpl implements IC2ComposerService {
    public static volatile C2ComposerServiceImpl LIZ;

    public static C2ComposerServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (C2ComposerServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new C2ComposerServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.assemble.IC2ComposerService
    public final C2ComposerImpl LIZ(C2Scene scene, Function3 arguments) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        return new C2ComposerImpl(2, scene, (Function3<? super C2FeedArguments.Builder, ? super C0ME3, ? super InterfaceC2205021BBp, Unit>) arguments);
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.assemble.IC2ComposerService
    public final C2ComposerImpl LIZJ(C2Scene scene, Function3 arguments) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        return new C2ComposerImpl(1, scene, (Function3<? super C2FeedArguments.Builder, ? super C0ME3, ? super InterfaceC2205021BBp, Unit>) arguments);
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.assemble.IC2ComposerService
    public final C2ComposerImpl LIZIZ(Fragment fragment, C2Scene scene, Function3 arguments) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        return new C2ComposerImpl(fragment, scene, (Function3<? super C2FeedArguments.Builder, ? super C0ME3, ? super InterfaceC2205021BBp, Unit>) arguments);
    }
}
