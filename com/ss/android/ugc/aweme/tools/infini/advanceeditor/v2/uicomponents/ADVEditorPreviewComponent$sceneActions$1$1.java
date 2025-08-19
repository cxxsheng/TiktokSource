package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import X.C730180Sdp;
import X.InterfaceC741230Sve;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.aweme.tools.infini.sticker.runtime.InfoStickerTouchLayer;
import com.ss.ugc.android.editor.preview.PreviewPanelViewModel;
import com.ss.ugc.android.editor.preview.material.gesture.GestureDispatcher;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class ADVEditorPreviewComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function2<FrameLayout, C730180Sdp, Unit> {
    public ADVEditorPreviewComponent$sceneActions$1$1(Object obj) {
        super(2, obj, ADVEditorPreviewComponent.class, "onUIInitFinish", "onUIInitFinish(Landroid/widget/FrameLayout;Lcom/ss/ugc/android/editor/preview/PreviewPanel;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(FrameLayout frameLayout, C730180Sdp c730180Sdp) {
        invoke2(frameLayout, c730180Sdp);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Sbo] */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(FrameLayout p0, final C730180Sdp p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        final ADVEditorPreviewComponent aDVEditorPreviewComponent = (ADVEditorPreviewComponent) this.receiver;
        aDVEditorPreviewComponent.B0().nu(p0, p1);
        if (aDVEditorPreviewComponent.x0().lm0()) {
            aDVEditorPreviewComponent.s = new InterfaceC741230Sve() { // from class: X.0Sbo
                @Override // X.InterfaceC741230Sve
                public final void LJJIJIL(InterfaceC741680SwN pack, C741170SvY target, InfoStickerTouchLayer touchLayer, float f, float f2, float f3, float f4) {
                    Intrinsics.checkNotNullParameter(pack, "pack");
                    Intrinsics.checkNotNullParameter(target, "target");
                    Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
                }

                @Override // X.InterfaceC741230Sve
                public final void LLIZ(InterfaceC741680SwN pack, MotionEvent ev) {
                    GestureDispatcher gestureDispatcher;
                    InterfaceC728950Sbq interfaceC728950SbqLIZLLL;
                    Intrinsics.checkNotNullParameter(pack, "pack");
                    Intrinsics.checkNotNullParameter(ev, "ev");
                    if (aDVEditorPreviewComponent.f13161t && (gestureDispatcher = p1.LJIIL) != null && (interfaceC728950SbqLIZLLL = gestureDispatcher.LIZLLL()) != null) {
                        interfaceC728950SbqLIZLLL.onUp(ev);
                    }
                }

                @Override // X.InterfaceC741230Sve
                public final void N(InterfaceC741680SwN pack, MotionEvent ev) {
                    GestureDispatcher gestureDispatcher;
                    InterfaceC728950Sbq interfaceC728950SbqLIZLLL;
                    Intrinsics.checkNotNullParameter(pack, "pack");
                    Intrinsics.checkNotNullParameter(ev, "ev");
                    if (aDVEditorPreviewComponent.f13161t && (gestureDispatcher = p1.LJIIL) != null && (interfaceC728950SbqLIZLLL = gestureDispatcher.LIZLLL()) != null) {
                        interfaceC728950SbqLIZLLL.onDown(ev);
                    }
                }

                @Override // X.InterfaceC741230Sve
                public final void LLJJLIIIJLLLLLLLZ(InterfaceC741680SwN pack, View touchLayer, float f, float f2, float f3, float f4, boolean z) {
                    float canvasWidthOnSurface;
                    float canvasHeightOnSurface;
                    InterfaceC728950Sbq interfaceC728950SbqLIZLLL;
                    MutableLiveData<Pair<Float, Float>> mutableLiveData;
                    Pair<Float, Float> value;
                    MutableLiveData<Pair<Float, Float>> mutableLiveData2;
                    Pair<Float, Float> value2;
                    Intrinsics.checkNotNullParameter(pack, "pack");
                    Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
                    if (!aDVEditorPreviewComponent.f13161t) {
                        return;
                    }
                    PreviewPanelViewModel previewPanelViewModel = p1.LJFF;
                    if (previewPanelViewModel != null && (mutableLiveData2 = previewPanelViewModel.d) != null && (value2 = mutableLiveData2.getValue()) != null) {
                        canvasWidthOnSurface = value2.getFirst().floatValue();
                    } else {
                        canvasWidthOnSurface = pack.getData().getSyntheticData().getCanvasWidthOnSurface();
                    }
                    PreviewPanelViewModel previewPanelViewModel2 = p1.LJFF;
                    if (previewPanelViewModel2 != null && (mutableLiveData = previewPanelViewModel2.d) != null && (value = mutableLiveData.getValue()) != null) {
                        canvasHeightOnSurface = value.getSecond().floatValue();
                    } else {
                        canvasHeightOnSurface = pack.getData().getSyntheticData().getCanvasHeightOnSurface();
                    }
                    GestureDispatcher gestureDispatcher = p1.LJIIL;
                    if (gestureDispatcher != null && (interfaceC728950SbqLIZLLL = gestureDispatcher.LIZLLL()) != null) {
                        interfaceC728950SbqLIZLLL.LJJIIZ(f3 * canvasWidthOnSurface, f4 * canvasHeightOnSurface, 1);
                    }
                }

                @Override // X.InterfaceC741230Sve
                public final void y(InterfaceC741680SwN pack, View touchLayer, float f, float f2, float f3, float f4, float f5, boolean z) {
                    float canvasWidthOnSurface;
                    float canvasHeightOnSurface;
                    InterfaceC728950Sbq interfaceC728950SbqLIZLLL;
                    GestureDispatcher gestureDispatcher;
                    InterfaceC728950Sbq interfaceC728950SbqLIZLLL2;
                    GestureDispatcher gestureDispatcher2;
                    InterfaceC728950Sbq interfaceC728950SbqLIZLLL3;
                    MutableLiveData<Pair<Float, Float>> mutableLiveData;
                    Pair<Float, Float> value;
                    MutableLiveData<Pair<Float, Float>> mutableLiveData2;
                    Pair<Float, Float> value2;
                    Intrinsics.checkNotNullParameter(pack, "pack");
                    Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
                    if (!aDVEditorPreviewComponent.f13161t) {
                        return;
                    }
                    PreviewPanelViewModel previewPanelViewModel = p1.LJFF;
                    if (previewPanelViewModel != null && (mutableLiveData2 = previewPanelViewModel.d) != null && (value2 = mutableLiveData2.getValue()) != null) {
                        canvasWidthOnSurface = value2.getFirst().floatValue();
                    } else {
                        canvasWidthOnSurface = pack.getData().getSyntheticData().getCanvasWidthOnSurface();
                    }
                    PreviewPanelViewModel previewPanelViewModel2 = p1.LJFF;
                    if (previewPanelViewModel2 != null && (mutableLiveData = previewPanelViewModel2.d) != null && (value = mutableLiveData.getValue()) != null) {
                        canvasHeightOnSurface = value.getSecond().floatValue();
                    } else {
                        canvasHeightOnSurface = pack.getData().getSyntheticData().getCanvasHeightOnSurface();
                    }
                    float f6 = f4 / f3;
                    if (f6 != 1.0f && (gestureDispatcher2 = p1.LJIIL) != null && (interfaceC728950SbqLIZLLL3 = gestureDispatcher2.LIZLLL()) != null) {
                        interfaceC728950SbqLIZLLL3.onScale(f6);
                    }
                    if (f5 != 0.0f && (gestureDispatcher = p1.LJIIL) != null && (interfaceC728950SbqLIZLLL2 = gestureDispatcher.LIZLLL()) != null) {
                        interfaceC728950SbqLIZLLL2.onRotation(f5);
                    }
                    GestureDispatcher gestureDispatcher3 = p1.LJIIL;
                    if (gestureDispatcher3 != null && (interfaceC728950SbqLIZLLL = gestureDispatcher3.LIZLLL()) != null) {
                        interfaceC728950SbqLIZLLL.LJJIIZ(f * canvasWidthOnSurface, f2 * canvasHeightOnSurface, 2);
                    }
                }
            };
            InfiniGesturesApi infiniGesturesApiA0 = aDVEditorPreviewComponent.A0();
            if (infiniGesturesApiA0 != null) {
                infiniGesturesApiA0.Bn0(aDVEditorPreviewComponent.s);
            }
        }
    }
}
