package com.ss.android.ugc.aweme.discover.webview;

import android.view.MotionEvent;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.web.IWebViewDelegate;
import com.bytedance.ies.bullet.service.base.web.WebViewDelegateConfig;
import com.bytedance.ies.bullet.service.webkit.WebKitService;
import com.bytedance.ies.bullet.service.webkit.WebViewDelegate;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.webview.NestedScrollWebViewDelegate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes20.dex */
public final class NestedScrollWebViewDelegate extends WebViewDelegate {
    @Override // com.bytedance.ies.bullet.service.webkit.WebViewDelegate, com.bytedance.ies.bullet.service.base.web.IWebViewDelegate
    public final IWebViewDelegate setWebView(WebView webView) throws JSONException {
        Intrinsics.checkNotNullParameter(webView, "webView");
        super.setWebView(webView);
        if (webView instanceof SSWebView) {
            SSWebView sSWebView = (SSWebView) webView;
            sSWebView.setOverScrollMode(2);
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            sSWebView.setWebViewEventDelegate(new SSWebView.WebViewEventDelegate(webView, booleanRef, this) { // from class: com.ss.android.ugc.aweme.discover.webview.NestedScrollWebViewDelegate.setWebView.1
                public float LIZ;
                public float LIZIZ;
                public float LIZJ;
                public float LIZLLL;
                public final Lazy LJ;
                public final /* synthetic */ Ref.BooleanRef LJFF;
                public final /* synthetic */ NestedScrollWebViewDelegate LJI;

                @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebViewEventDelegate
                public final boolean hasClickInTimeInterval() {
                    return SSWebView.WebViewEventDelegate.DefaultImpls.hasClickInTimeInterval(this);
                }

                @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebViewEventDelegate
                public final boolean onTouchEvent(MotionEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    int action = event.getAction();
                    boolean z = true;
                    if (action != 0) {
                        if (action == 2) {
                            this.LIZ = this.LIZJ;
                            this.LIZIZ = this.LIZLLL;
                            this.LIZJ = event.getX();
                            this.LIZLLL = event.getY();
                            float fAbs = (float) Math.abs(this.LIZ - this.LIZJ);
                            float fAbs2 = (float) Math.abs(this.LIZIZ - this.LIZLLL);
                            if (this.LJFF.element && fAbs > fAbs2 * 1.73f) {
                                ViewGroup viewGroup = (ViewGroup) this.LJ.getValue();
                                if (viewGroup != null) {
                                    viewGroup.requestDisallowInterceptTouchEvent(false);
                                }
                            } else {
                                ViewGroup viewGroup2 = (ViewGroup) this.LJ.getValue();
                                if (viewGroup2 != null) {
                                    viewGroup2.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                            NestedScrollWebViewDelegate nestedScrollWebViewDelegate = this.LJI;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("event.action=");
                            sb.append(event.getAction());
                            sb.append(", allowParentScroll=");
                            sb.append(this.LJFF.element);
                            sb.append(", xRay=");
                            if (fAbs <= fAbs2 * 1.73f) {
                                z = false;
                            }
                            sb.append(z);
                            StringBuilderCache.release(sb);
                            nestedScrollWebViewDelegate.getClass();
                        }
                    } else {
                        this.LJFF.element = false;
                        this.LIZJ = event.getX();
                        this.LIZLLL = event.getY();
                        ViewGroup viewGroup3 = (ViewGroup) this.LJ.getValue();
                        if (viewGroup3 != null) {
                            viewGroup3.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    return SSWebView.WebViewEventDelegate.DefaultImpls.onTouchEvent(this, event);
                }

                @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebViewEventDelegate
                public final boolean canScrollVertically(int i, boolean z) {
                    return SSWebView.WebViewEventDelegate.DefaultImpls.canScrollVertically(this, i, z);
                }

                {
                    this.LJFF = booleanRef;
                    this.LJI = this;
                    this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS551S0200000_26(this, webView, 20));
                }
            });
            sSWebView.setWebViewScrollDelegate(new SSWebView.WebViewScrollDelegate() { // from class: X.0hV5
                @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebViewScrollDelegate
                public final void onOverScrolled(int i, int i2, boolean z, boolean z2) {
                    NestedScrollWebViewDelegate nestedScrollWebViewDelegate = this.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onOverScrolled: x=");
                    sb.append(i);
                    sb.append(", y=");
                    sb.append(i2);
                    sb.append(", clampedX=");
                    sb.append(z);
                    sb.append(", clampedY=");
                    sb.append(z2);
                    StringBuilderCache.release(sb);
                    nestedScrollWebViewDelegate.getClass();
                    booleanRef.element = z;
                    SSWebView.WebViewScrollDelegate.DefaultImpls.onOverScrolled(this, i, i2, z, z2);
                }
            });
        }
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedScrollWebViewDelegate(WebKitService webKitService, WebViewDelegateConfig config) {
        super(webKitService, config);
        Intrinsics.checkNotNullParameter(webKitService, "webKitService");
        Intrinsics.checkNotNullParameter(config, "config");
    }
}
