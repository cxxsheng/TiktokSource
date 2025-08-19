package com.ss.android.ugc.aweme.poi.player.impl;

import X.C15XM;
import X.C15XN;
import android.app.Activity;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.poi.player.api.IPlayerLayerFactoryService;
import com.ss.android.ugc.aweme.poi.player.entity.PoiVideoStyle;
import com.ss.android.ugc.aweme.poi.player.layer.AbsLynxLayer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PlayerLayerFactoryServiceImpl implements IPlayerLayerFactoryService {
    public static volatile PlayerLayerFactoryServiceImpl LIZ;

    public static PlayerLayerFactoryServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (PlayerLayerFactoryServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PlayerLayerFactoryServiceImpl();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.15XM] */
    @Override // com.ss.android.ugc.aweme.poi.player.api.IPlayerLayerFactoryService
    public final C15XM LIZ(final FragmentActivity activity, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (i == PoiVideoStyle.VIDEO_STYLE_LYNX.getStyle()) {
            return new C15XN(activity) { // from class: X.15XM
                public final Activity LIZ;

                /* JADX WARN: Type inference failed for: r1v0, types: [X.15XO] */
                @Override // X.C15XN
                public final C15XO LIZ() {
                    final Activity activity2 = this.LIZ;
                    return new AbsLynxLayer(activity2) { // from class: X.15XO
                        @Override // com.ss.android.ugc.aweme.poi.player.layer.AbsLynxLayer
                        public final void LJIIJJI() {
                        }

                        @Override // com.ss.android.ugc.aweme.poi.player.layer.AbsLynxLayer
                        public final void LJIIL() {
                        }

                        @Override // com.ss.android.ugc.aweme.poi.player.layer.AbsLynxLayer
                        public final void LJIILIIL() {
                        }

                        @Override // com.ss.android.ugc.aweme.poi.player.layer.AbsLynxLayer
                        public final void LJIILJJIL() {
                        }

                        @Override // com.ss.android.ugc.aweme.poi.player.layer.AbsLynxLayer
                        public final void LJIILL() {
                        }

                        @Override // com.ss.android.ugc.aweme.poi.player.layer.AbsLynxLayer
                        public final ViewGroup.LayoutParams LJIIJ() {
                            return new FrameLayout.LayoutParams(-1, -2);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(activity2);
                            Intrinsics.checkNotNullParameter(activity2, "activity");
                        }
                    };
                }

                /* JADX WARN: Type inference failed for: r1v0, types: [X.15XQ] */
                @Override // X.C15XN
                public final C15XQ LIZIZ() {
                    final Activity activity2 = this.LIZ;
                    return new AbsLynxLayer(activity2) { // from class: X.15XQ
                        @Override // com.ss.android.ugc.aweme.poi.player.layer.AbsLynxLayer
                        public final void LJIIJJI() {
                        }

                        @Override // com.ss.android.ugc.aweme.poi.player.layer.AbsLynxLayer
                        public final void LJIIL() {
                        }

                        @Override // com.ss.android.ugc.aweme.poi.player.layer.AbsLynxLayer
                        public final void LJIILIIL() {
                        }

                        @Override // com.ss.android.ugc.aweme.poi.player.layer.AbsLynxLayer
                        public final void LJIILJJIL() {
                        }

                        @Override // com.ss.android.ugc.aweme.poi.player.layer.AbsLynxLayer
                        public final void LJIILL() {
                        }

                        @Override // com.ss.android.ugc.aweme.poi.player.layer.AbsLynxLayer
                        public final ViewGroup.LayoutParams LJIIJ() {
                            return new ViewGroup.LayoutParams(-1, -2);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(activity2);
                            Intrinsics.checkNotNullParameter(activity2, "activity");
                        }
                    };
                }

                @Override // X.C15XN
                public final C15XG LIZJ() {
                    return new C15XG();
                }

                /* JADX WARN: Type inference failed for: r1v0, types: [X.15XL] */
                @Override // X.C15XN
                public final C15XL LIZLLL() {
                    return new AbsLynxLayer(this.LIZ) { // from class: X.15XL
                        @Override // com.ss.android.ugc.aweme.poi.player.layer.AbsLynxLayer
                        public final void LJIIJJI() {
                        }

                        @Override // com.ss.android.ugc.aweme.poi.player.layer.AbsLynxLayer
                        public final void LJIIL() {
                        }

                        @Override // com.ss.android.ugc.aweme.poi.player.layer.AbsLynxLayer
                        public final void LJIILJJIL() {
                        }

                        @Override // com.ss.android.ugc.aweme.poi.player.layer.AbsLynxLayer
                        public final void LJIILL() {
                        }

                        @Override // com.ss.android.ugc.aweme.poi.player.layer.AbsLynxLayer
                        public final ViewGroup.LayoutParams LJIIJ() {
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                            layoutParams.gravity = 80;
                            return layoutParams;
                        }

                        @Override // com.ss.android.ugc.aweme.poi.player.layer.AbsLynxLayer
                        public final void LJIILIIL() {
                            C0G00 c0g00LIZIZ;
                            C15X9 c15x9 = this.f;
                            if (c15x9 != null && (c0g00LIZIZ = c15x9.LIZIZ()) != null) {
                                LIZ(c0g00LIZIZ);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(activity);
                            Intrinsics.checkNotNullParameter(activity, "activity");
                        }
                    };
                }

                {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    this.LIZ = activity;
                }
            };
        }
        return null;
    }
}
