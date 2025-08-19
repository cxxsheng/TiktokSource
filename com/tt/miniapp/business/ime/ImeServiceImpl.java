package com.tt.miniapp.business.ime;

import android.os.IBinder;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.ime.ImeService;
import com.bytedance.bdp.appbase.service.protocol.ime.ResultCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.business.ime.KeyboardDialog;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS140S1200000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ImeServiceImpl extends ImeService {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public int hashCode() {
        return ImeServiceImpl.class.hashCode();
    }

    public final KeyboardDialog getKeyboardDialog() {
        return ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getKeyboardDialog();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImeServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (Intrinsics.areEqual(ImeServiceImpl.class, cls)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ime.ImeService
    public void hideGameIme(ResultCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getAppContext().getCurrentActivity() == null) {
            callback.onFailed("Can't get activity.");
        } else {
            BdpPool.runOnMain(new ALambdaS536S0200000_11(this, callback, 111));
        }
    }

    private final void hideKeyboardForMiniApp(ResultCallback resultCallback) {
        View view;
        BaseAppComponent focusedInputOrTextAreaComponent = ((NativeComponentService) getAppContext().getService(NativeComponentService.class)).getFocusedInputOrTextAreaComponent();
        if (focusedInputOrTextAreaComponent != null && (view = focusedInputOrTextAreaComponent.getView()) != null) {
            if (hideSoftInputFromWindow(view)) {
                resultCallback.onSucceed();
                return;
            } else {
                resultCallback.onFailed("Failed to hide soft input method from window.");
                return;
            }
        }
        resultCallback.onFailed("Can't get focused input.");
    }

    private final boolean hideSoftInputFromWindow(View view) {
        IBinder windowToken = view.getWindowToken();
        boolean zHideSoftInputFromWindow = false;
        if (windowToken == null) {
            return false;
        }
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) getAppContext().getApplicationContext().getSystemService("input_method");
            if (inputMethodManager != null) {
                zHideSoftInputFromWindow = inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
                return zHideSoftInputFromWindow;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.bu.ime1.ime4", "hisofinpfwi", "java/lang/Exception", ProfileManager.VERSION);
        }
        return zHideSoftInputFromWindow;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ime.ImeService
    public void hideIme(ResultCallback callback) {
        AppbrandSinglePage currentPage;
        BaseRenderView renderView;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getAppContext().getCurrentActivity() == null) {
            callback.onFailed("Can't get activity.");
            return;
        }
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null && (renderView = currentPage.getRenderView()) != null && renderView.interceptHideKeyBoard(callback)) {
            return;
        }
        hideKeyboardForMiniApp(callback);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ime.ImeService
    public void updateKeyboardValue(String value, ResultCallback callback) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.onFailed("Not supported.");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ime.ImeService
    public void updateGameKeyboardValue(String value, ResultCallback callback) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getAppContext().getCurrentActivity() == null) {
            callback.onFailed("Can't get activity.");
        } else {
            BdpPool.runOnMain(new ALambdaS140S1200000_11(this, value, callback, 19));
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ime.ImeService
    public void showIme(boolean z, String confirmType, String defaultValue, int i, boolean z2, ResultCallback callback) {
        Intrinsics.checkNotNullParameter(confirmType, "confirmType");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.onFailed("Not supported.");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ime.ImeService
    public void showGameIme(final boolean z, final String confirmType, final String defaultValue, final int i, final boolean z2, final ResultCallback callback) {
        Intrinsics.checkNotNullParameter(confirmType, "confirmType");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getAppContext().getCurrentActivity() == null) {
            callback.onFailed("Can't get activity.");
        } else {
            BdpPool.runOnMain(new Function0<Unit>() { // from class: com.tt.miniapp.business.ime.ImeServiceImpl.showGameIme.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    KeyboardDialog keyboardDialog = ImeServiceImpl.this.getKeyboardDialog();
                    boolean z3 = z;
                    String str = confirmType;
                    String str2 = defaultValue;
                    int i2 = i;
                    boolean z4 = z2;
                    final ResultCallback resultCallback = callback;
                    keyboardDialog.showKeyboard(z3, str, str2, i2, z4, new KeyboardDialog.ActionCallback() { // from class: com.tt.miniapp.business.ime.ImeServiceImpl.showGameIme.1.1
                        @Override // com.tt.miniapp.business.ime.KeyboardDialog.ActionCallback
                        public void onSucceed() {
                            resultCallback.onSucceed();
                        }

                        @Override // com.tt.miniapp.business.ime.KeyboardDialog.ActionCallback
                        public void onFailure(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            resultCallback.onFailed(msg);
                        }
                    });
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
