package com.bytedance.minigame.merge.app.minigame.basic.util;

import android.R;
import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public class FixAndroidWebviewKeyBoard {
    public FrameLayout.LayoutParams frameLayoutParams;
    public View mChildOfContent;
    public int mScreenWithOutKeyboardHeightPrevious;
    public final WebView mWebview;

    private int computeScreenWithOutKeyboardHeight() {
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(this.mChildOfContent, rect);
        return rect.bottom - rect.top;
    }

    public void possiblyResizeChildOfContent() {
        int iComputeScreenWithOutKeyboardHeight;
        WebView webView = this.mWebview;
        if (webView != null && webView.getVisibility() == 0 && (iComputeScreenWithOutKeyboardHeight = computeScreenWithOutKeyboardHeight()) != this.mScreenWithOutKeyboardHeightPrevious) {
            int height = this.mChildOfContent.getRootView().getHeight();
            int i = height - iComputeScreenWithOutKeyboardHeight;
            if (i > height / 4) {
                this.frameLayoutParams.height = height - i;
            } else {
                this.frameLayoutParams.height = height;
            }
            this.mChildOfContent.requestLayout();
            this.mChildOfContent.invalidate();
            this.mScreenWithOutKeyboardHeightPrevious = iComputeScreenWithOutKeyboardHeight;
        }
    }

    public static void assistActivity(Activity activity, WebView webView) {
        new FixAndroidWebviewKeyBoard(activity, webView);
    }

    public FixAndroidWebviewKeyBoard(Activity activity, WebView webView) {
        this.mWebview = webView;
        final FrameLayout frameLayout = (FrameLayout) activity.findViewById(R.id.content);
        View childAt = frameLayout.getChildAt(0);
        this.mChildOfContent = childAt;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(childAt.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.minigame.merge.app.minigame.basic.util.FixAndroidWebviewKeyBoard.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                FixAndroidWebviewKeyBoard.this.possiblyResizeChildOfContent();
            }
        });
        frameLayout.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bytedance.minigame.merge.app.minigame.basic.util.FixAndroidWebviewKeyBoard.2
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i) {
                if (i != 0) {
                    FixAndroidWebviewKeyBoard.this.mScreenWithOutKeyboardHeightPrevious = 0;
                } else {
                    TimonTransmit.android_view_View_postDelayed(frameLayout, new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.basic.util.FixAndroidWebviewKeyBoard.2.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            FixAndroidWebviewKeyBoard.this.possiblyResizeChildOfContent();
                        }
                    }, 100L);
                }
            }
        });
        this.frameLayoutParams = (FrameLayout.LayoutParams) this.mChildOfContent.getLayoutParams();
    }
}
