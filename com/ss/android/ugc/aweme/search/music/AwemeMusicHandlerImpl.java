package com.ss.android.ugc.aweme.search.music;

import X.C885600Yhv;
import X.InterfaceC1344570kz6;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.music.model.IAwemeMusicHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class AwemeMusicHandlerImpl implements IAwemeMusicHandler {
    public static volatile AwemeMusicHandlerImpl LIZ;

    public static AwemeMusicHandlerImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (AwemeMusicHandlerImpl.class) {
                if (LIZ == null) {
                    LIZ = new AwemeMusicHandlerImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.music.model.IAwemeMusicHandler
    public final InterfaceC1344570kz6 LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return new C885600Yhv(fragment);
    }
}
