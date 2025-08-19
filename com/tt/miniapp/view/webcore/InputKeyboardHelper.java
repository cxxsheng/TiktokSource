package com.tt.miniapp.view.webcore;

import android.graphics.Rect;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.InputMethodUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.InputComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.input.InputNativeComponent;
import com.tt.miniapp.component.nativeview.textarea.TextAreaComponent;
import com.tt.miniapp.keyboarddetect.KeyBoardHeightService;
import com.tt.miniapp.view.webcore.BaseWebView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class InputKeyboardHelper {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public final BaseWebView baseWebView;
    public final boolean isRenderInBrowser;
    public int originTop;
    public float originY;

    public static final class Companion {
    }

    private final void registerHitTTWebCallback() {
        if (this.baseWebView.isEmbedModeEnabled()) {
            this.baseWebView.setWebHitSurfaceCallback(new BaseWebView.HitSurfaceCallback() { // from class: com.tt.miniapp.view.webcore.InputKeyboardHelper.registerHitTTWebCallback.1
                @Override // com.tt.miniapp.view.webcore.BaseWebView.HitSurfaceCallback
                public void callback(String embedId, int i, String tag) {
                    Integer numMapToViewId;
                    Intrinsics.checkNotNullParameter(embedId, "embedId");
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    NativeComponentService nativeComponentService = (NativeComponentService) InputKeyboardHelper.this.appContext.getService(NativeComponentService.class);
                    if (!TextUtils.isEmpty(embedId) && (numMapToViewId = nativeComponentService.mapToViewId(embedId)) != null) {
                        BaseAppComponent component = nativeComponentService.getComponent(numMapToViewId.intValue());
                        if ((component instanceof InputNativeComponent) || (component instanceof TextAreaComponent)) {
                            return;
                        }
                    }
                    if (i != -1 && (nativeComponentService.getComponent(i) instanceof TextAreaComponent)) {
                        return;
                    }
                    InputMethodUtil.hideSoftKeyboardIfNotShowAgain(InputKeyboardHelper.this.appContext.getCurrentActivity());
                }
            });
        }
    }

    private final boolean canHideKeyBoard(MotionEvent motionEvent) {
        if (!this.isRenderInBrowser || !isWebViewConsumeEventInRenderWithBrowser(motionEvent)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean shouldHideKeyboard(View view) {
        if (view instanceof InputComponent) {
            return ((InputComponent) view).isAutoBlur();
        }
        return !this.baseWebView.isFocused();
    }

    private final boolean isWebViewConsumeEventInRenderWithBrowser(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return true;
        }
        registerHitTTWebCallback();
        boolean zDispatchTouchEvent = this.baseWebView.dispatchTouchEvent(motionEvent);
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("webViewCanHandledDown: ");
            sb.append(zDispatchTouchEvent);
            BdpLogger.d("InputKeyboardHelper", StringBuilderCache.release(sb));
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.baseWebView.dispatchTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
        return this.baseWebView.isEmbedModeEnabled();
    }

    public final void onScreenTouch(MotionEvent event) {
        View view;
        View view2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (UIUtils.isKeyboardActive(((KeyBoardHeightService) this.appContext.getService(KeyBoardHeightService.class)).getKeyboardHeight())) {
            BaseAppComponent focusedInputOrTextAreaComponent = ((NativeComponentService) this.appContext.getService(NativeComponentService.class)).getFocusedInputOrTextAreaComponent();
            if (focusedInputOrTextAreaComponent != null) {
                view = focusedInputOrTextAreaComponent.getView();
            } else {
                view = null;
            }
            if (shouldHideKeyboard(view) && canHideKeyBoard(event)) {
                InputMethodUtil.hideSoftKeyboardIfNotShowAgain(this.appContext.getCurrentActivity());
            }
            if (focusedInputOrTextAreaComponent != null && (view2 = focusedInputOrTextAreaComponent.getView()) != null) {
                Rect rect = new Rect();
                int action = event.getAction();
                if (action != 0) {
                    if (action == 2 && Math.abs(event.getY() - this.originY) > 50.0f) {
                        view2.getGlobalVisibleRect(rect);
                        if (rect.top != this.originTop) {
                            InputMethodUtil.hideSoftKeyboardIfNotShowAgain(this.appContext.getCurrentActivity());
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.originY = event.getY();
                view2.getGlobalVisibleRect(rect);
                this.originTop = rect.top;
            }
        }
    }

    public InputKeyboardHelper(BdpAppContext appContext, BaseWebView baseWebView, boolean z) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(baseWebView, "baseWebView");
        this.appContext = appContext;
        this.baseWebView = baseWebView;
        this.isRenderInBrowser = z;
    }
}
