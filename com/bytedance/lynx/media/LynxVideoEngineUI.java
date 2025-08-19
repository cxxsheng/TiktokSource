package com.bytedance.lynx.media;

import X.C2343951GiM;
import X.InterfaceC2343931GiK;
import android.content.Context;
import androidx.core.view.ViewCompat;
import com.bytedance.lynx.media.playable.IVideoEnginePlayable;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.utils.BorderRadius;
import com.lynx.tasm.behavior.ui.utils.LynxBackground;
import com.lynx.tasm.utils.ContextUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes48.dex */
public final class LynxVideoEngineUI extends AbsMediaEngineView<C2343951GiM> {
    public final String TAG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxVideoEngineUI(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "LynxVideoEngineUI";
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public C2343951GiM createView(Context context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        TraceEvent.beginSection("LynxVideoEngineUI.createView");
        C2343951GiM c2343951GiM = new C2343951GiM(context);
        c2343951GiM.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        LynxContext lynxContext = ContextUtils.toLynxContext(context);
        if (lynxContext != null) {
            setMGenericResourceFetcher(lynxContext.getGenericResourceFetcher());
            if (getMGenericResourceFetcher() != null) {
                z = true;
            } else {
                z = false;
            }
            setMEnableGenericFetcher(z);
        }
        setMTag("x-video-engine");
        TraceEvent.endSection("LynxVideoEngineUI.createView");
        return c2343951GiM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onBorderRadiusUpdated(int i) {
        BorderRadius borderRadius;
        boolean z;
        super.onBorderRadiusUpdated(i);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        LynxBackground lynxBackground = getLynxBackground();
        if (lynxBackground != null && (borderRadius = lynxBackground.getBorderRadius()) != null) {
            int paddingLeft = this.mView.getPaddingLeft();
            int paddingRight = this.mView.getPaddingRight();
            int paddingTop = this.mView.getPaddingTop();
            int paddingBottom = this.mView.getPaddingBottom();
            borderRadius.updateSize(this.mView.getWidth() + paddingLeft + paddingRight, this.mView.getHeight() + paddingTop + paddingBottom);
            float[] array = borderRadius.getArray();
            T t2 = 0;
            t2 = 0;
            if (array != null) {
                int i2 = 0;
                if (array.length == 8) {
                    z = true;
                } else {
                    z = false;
                }
                if (Boolean.valueOf(z).booleanValue()) {
                    float f = paddingLeft;
                    float f2 = paddingTop;
                    float f3 = paddingRight;
                    float f4 = paddingBottom;
                    float[] fArr = {f, f2, f3, f2, f3, f4, f, f4};
                    do {
                        array[i2] = Math.max(0.0f, array[i2] - fArr[i2]);
                        i2++;
                    } while (i2 < 8);
                    t2 = array;
                }
            }
            objectRef.element = t2;
        }
        ((C2343951GiM) this.mView).setBorderRadius((float[]) objectRef.element);
    }

    @LynxUIMethod
    public final void exitFullScreen(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSign());
        sb.append(" invoke exitFullScreen");
        LLog.i(str, StringBuilderCache.release(sb));
        LynxMediaEngineBaseView lynxMediaEngineBaseView = (LynxMediaEngineBaseView) this.mView;
        InterfaceC2343931GiK interfaceC2343931GiKGenerateInvocationCallback = generateInvocationCallback(callback);
        IVideoEnginePlayable mediaView = lynxMediaEngineBaseView.getMediaView();
        if (mediaView != null) {
            LLog.i("LynxVideoEnginePlayableWrapperView", "invoke exitFullScreen");
            mediaView.LJIIJ(interfaceC2343931GiKGenerateInvocationCallback);
        }
    }

    @LynxUIMethod
    public final void requestFullScreen(ReadableMap params, Callback callback) {
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSign());
        sb.append(" invoke requestFullScreen");
        LLog.i(str, StringBuilderCache.release(sb));
        if (params.hasKey("landscape")) {
            z = params.getBoolean("landscape");
        } else {
            z = true;
        }
        LynxMediaEngineBaseView lynxMediaEngineBaseView = (LynxMediaEngineBaseView) this.mView;
        InterfaceC2343931GiK interfaceC2343931GiKGenerateInvocationCallback = generateInvocationCallback(callback);
        IVideoEnginePlayable mediaView = lynxMediaEngineBaseView.getMediaView();
        if (mediaView != null) {
            LLog.i("LynxVideoEnginePlayableWrapperView", "invoke enterFullScreen");
            if (z) {
                mediaView.LIZLLL(interfaceC2343931GiKGenerateInvocationCallback);
            } else {
                mediaView.LIZ(interfaceC2343931GiKGenerateInvocationCallback);
            }
        }
    }
}
