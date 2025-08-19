package com.ss.android.ugc.aweme.plugin.xground.ground.api;

import X.InterfaceC1314000kBn;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public interface XGroundService {

    public static final class DefaultImpl implements XGroundService {
        @Override // com.ss.android.ugc.aweme.plugin.xground.ground.api.XGroundService
        public final void LIZ() {
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.ground.api.XGroundService
        public final void LIZJ() {
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.ground.api.XGroundService
        public final void LIZLLL(Aweme aweme, InterfaceC1314000kBn entranceHost) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(entranceHost, "entranceHost");
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.ground.api.XGroundService
        public final void onStart() {
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.ground.api.XGroundService
        public final void onStop() {
        }

        @Override // com.ss.android.ugc.aweme.plugin.xground.ground.api.XGroundService
        public final void unbind() {
        }
    }

    void LIZ();

    void LIZJ();

    void LIZLLL(Aweme aweme, InterfaceC1314000kBn interfaceC1314000kBn);

    void onStart();

    void onStop();

    void unbind();
}
