package com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle;

import X.AbstractC765770Tu8;
import X.C765780Tu9;
import X.C765800TuB;
import X.C769620U0v;
import X.InterfaceC769530U0m;
import android.graphics.Bitmap;
import android.view.SurfaceView;
import com.bytedance.ies.nleimage.jni.NLEImage;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextManager;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.ugc.aweme.creative.CoverClipParams;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PreviewNleRenderCreator {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC769530U0m LIZ(AbstractC765770Tu8 config, C765800TuB inputNewCoverEditContext, PreviewNleResourceManager previewNleResourceManager, NewCoverMob newCoverMob) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputNewCoverEditContext, "inputNewCoverEditContext");
        Intrinsics.checkNotNullParameter(previewNleResourceManager, "previewNleResourceManager");
        Intrinsics.checkNotNullParameter(newCoverMob, "newCoverMob");
        if (Intrinsics.areEqual(config, C765780Tu9.LIZ)) {
            return new InterfaceC769530U0m() { // from class: X.0U1C
                @Override // X.InterfaceC769530U0m
                public final void LIZ(SurfaceView surfaceView) {
                    Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
                }

                @Override // X.InterfaceC769530U0m
                public final void LIZIZ(NLEImage coverTemplate, String coverTemplateId, String coverTemplateDir, boolean z, List<C1IGX> layerInfo) {
                    Intrinsics.checkNotNullParameter(coverTemplate, "coverTemplate");
                    Intrinsics.checkNotNullParameter(coverTemplateId, "coverTemplateId");
                    Intrinsics.checkNotNullParameter(coverTemplateDir, "coverTemplateDir");
                    Intrinsics.checkNotNullParameter(layerInfo, "layerInfo");
                }

                @Override // X.InterfaceC769530U0m
                public final void LIZJ(CoverClipParams coverClipParams, NleCoverEditDraftModel nleCoverEditDraftModel) {
                    Intrinsics.checkNotNullParameter(coverClipParams, "coverClipParams");
                    Intrinsics.checkNotNullParameter(nleCoverEditDraftModel, "nleCoverEditDraftModel");
                }

                @Override // X.InterfaceC769530U0m
                public final void LIZLLL(Function1<? super Boolean, Unit> action) {
                    Intrinsics.checkNotNullParameter(action, "action");
                }

                @Override // X.InterfaceC769530U0m
                public final void LJ(int i, int i2, String filePath, boolean z, boolean z2) {
                    Intrinsics.checkNotNullParameter(filePath, "filePath");
                }

                @Override // X.InterfaceC769530U0m
                public final void LJFF(C1H2L previewNLECallback) {
                    Intrinsics.checkNotNullParameter(previewNLECallback, "previewNLECallback");
                }

                @Override // X.InterfaceC769530U0m
                public final void LJI(Bitmap bitmap, boolean z, boolean z2) {
                    Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                }

                @Override // X.InterfaceC769530U0m
                public final void LJII(InterfaceC1371250lg8 listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                }

                @Override // X.InterfaceC769530U0m
                public final void LJIIIIZZ(NleCoverEditDraftModel nleCoverEditDraftModel, String newCoverPath, int i, int i2) {
                    Intrinsics.checkNotNullParameter(nleCoverEditDraftModel, "nleCoverEditDraftModel");
                    Intrinsics.checkNotNullParameter(newCoverPath, "newCoverPath");
                }

                @Override // X.InterfaceC769530U0m
                public final void LJIIIZ(String path) {
                    Intrinsics.checkNotNullParameter(path, "path");
                }

                @Override // X.InterfaceC769530U0m
                public final void LJIIJ() {
                }

                @Override // X.InterfaceC769530U0m
                public final void LJIIL() {
                }

                @Override // X.InterfaceC769530U0m
                public final void LJIILIIL(SurfaceView surfaceView) {
                    Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
                }

                @Override // X.InterfaceC769530U0m
                public final void LJIILJJIL(CoverClipParams coverClipParams, boolean z, boolean z2) {
                    Intrinsics.checkNotNullParameter(coverClipParams, "coverClipParams");
                }

                @Override // X.InterfaceC769530U0m
                public final void LJIILL(String coverPath, InterfaceC766050Tua nleImageRenderExportCallback) {
                    Intrinsics.checkNotNullParameter(coverPath, "coverPath");
                    Intrinsics.checkNotNullParameter(nleImageRenderExportCallback, "nleImageRenderExportCallback");
                }

                @Override // X.InterfaceC769530U0m
                public final void LJIILLIIL(C0U1B record) {
                    Intrinsics.checkNotNullParameter(record, "record");
                }

                @Override // X.InterfaceC769530U0m
                public final void LJIIZILJ(C1H2L previewNLECallback) {
                    Intrinsics.checkNotNullParameter(previewNLECallback, "previewNLECallback");
                }

                @Override // X.InterfaceC769530U0m
                public final boolean LJIJ() {
                    return false;
                }

                @Override // X.InterfaceC769530U0m
                public final void LJIJJ() {
                }

                @Override // X.InterfaceC769530U0m
                public final void release() {
                }

                @Override // X.InterfaceC769530U0m
                public final Map<String, Object> LJIIJJI() {
                    return MapsKt__MapsKt.emptyMap();
                }

                @Override // X.InterfaceC769530U0m
                public final C0U1U LJIJI() {
                    return new C0U1U() { // from class: X.0U1T
                        @Override // X.C0U1U
                        public final void LIZ(C0U1B modify) {
                            Intrinsics.checkNotNullParameter(modify, "modify");
                        }

                        @Override // X.C0U1U
                        public final AbstractC1371610lgi LIZIZ() {
                            return null;
                        }

                        @Override // X.C0U1U
                        public final boolean LIZJ(String layerID, float[] floatArray) {
                            Intrinsics.checkNotNullParameter(layerID, "layerID");
                            Intrinsics.checkNotNullParameter(floatArray, "floatArray");
                            return false;
                        }

                        @Override // X.C0U1U
                        public final boolean LIZLLL(float[] floatArray) {
                            Intrinsics.checkNotNullParameter(floatArray, "floatArray");
                            return false;
                        }

                        @Override // X.C0U1U
                        public final boolean LJFF() {
                            return false;
                        }

                        @Override // X.C0U1U
                        public final void LJI() {
                        }

                        @Override // X.C0U1U
                        public final void LJII(AbstractC1371610lgi nleBaseLayer, boolean z) {
                            Intrinsics.checkNotNullParameter(nleBaseLayer, "nleBaseLayer");
                        }

                        @Override // X.C0U1U
                        public final AbstractC1371610lgi LJIIIIZZ(String layerID) {
                            Intrinsics.checkNotNullParameter(layerID, "layerID");
                            return null;
                        }

                        @Override // X.C0U1U
                        public final void LJIIIZ(C1IGZ listener) {
                            Intrinsics.checkNotNullParameter(listener, "listener");
                        }

                        @Override // X.C0U1U
                        public final void LJIIJ(CoverClipParams coverClipParams) {
                        }

                        @Override // X.C0U1U
                        public final void LJIIJJI(EffectTextManager listener) {
                            Intrinsics.checkNotNullParameter(listener, "listener");
                        }

                        @Override // X.C0U1U
                        public final String LJIIL() {
                            return null;
                        }

                        @Override // X.C0U1U
                        public final void LJIILIIL(AbstractC714320RtL nleBaseLayer) {
                            Intrinsics.checkNotNullParameter(nleBaseLayer, "nleBaseLayer");
                        }

                        @Override // X.C0U1U
                        public final AbstractC1371610lgi LJIILJJIL(float f, float f2) {
                            return null;
                        }

                        @Override // X.C0U1U
                        public final boolean LJIILL(String layerID) {
                            Intrinsics.checkNotNullParameter(layerID, "layerID");
                            return false;
                        }

                        @Override // X.C0U1U
                        public final void LJIILLIIL(String layerID, boolean z) {
                            Intrinsics.checkNotNullParameter(layerID, "layerID");
                        }

                        @Override // X.C0U1U
                        public final boolean LJIIZILJ(String layerID) {
                            Intrinsics.checkNotNullParameter(layerID, "layerID");
                            return false;
                        }

                        @Override // X.C0U1U
                        public final float[] LJIJ(float f, float f2, float f3, float f4) {
                            return null;
                        }

                        @Override // X.C0U1U
                        public final void LJIJI(String layerID, float f, float f2, float f3, float f4, float f5, boolean z) {
                            Intrinsics.checkNotNullParameter(layerID, "layerID");
                        }

                        @Override // X.C0U1U
                        public final List<C1IGX> LJ() {
                            return CollectionsKt__CollectionsKt.emptyList();
                        }
                    };
                }
            };
        }
        ALambdaS241S0300000_18 aLambdaS241S0300000_18 = new ALambdaS241S0300000_18(previewNleResourceManager, inputNewCoverEditContext, newCoverMob, 32);
        C769620U0v c769620U0v = new C769620U0v();
        aLambdaS241S0300000_18.invoke(c769620U0v);
        return new PreviewNleImageRender(c769620U0v);
    }
}
