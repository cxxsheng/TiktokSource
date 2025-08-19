package com.bytedance.bdp.appbase.keyboarddetect;

import android.R;
import android.app.Activity;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.keyboarddetect.KeyboardHeightProvider;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.keyboarddetect.IKeyboardHeightProvider;
import com.bytedance.bdp.serviceapi.defaults.keyboarddetect.IKeyboardObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class KeyboardHeightProvider extends PopupWindow implements IKeyboardHeightProvider {
    public final List<IKeyboardObserver> a;
    public int b;
    public int c;
    public View d;
    public final View e;
    public final Activity f;
    public long g;
    public boolean h;
    public int i;

    public void close() {
        ((ArrayList) this.a).clear();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.keyboarddetect.IKeyboardHeightProvider
    public int getKeyboardHeight() {
        int i = BdpBaseApp.getApplication().getResources().getConfiguration().orientation;
        if (i == 1) {
            return this.c;
        }
        if (i == 2) {
            return this.b;
        }
        return 0;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.keyboarddetect.IKeyboardHeightProvider
    public void start() throws InterruptedException {
        int i;
        Activity activity = this.f;
        if (activity != null && !activity.isFinishing() && !this.f.isDestroyed()) {
            try {
                LinearLayout linearLayout = new LinearLayout(this.f.getApplicationContext());
                linearLayout.setBackgroundColor(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -1));
                this.d = linearLayout;
                setContentView(linearLayout);
                i = 0;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.app.keyboarddetect.KeyboardHeightProvider", "st", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("sample_KeyboardHeightProvider", th);
                try {
                    BdpAppMonitor.event(null, null, "mp_start_error", new JSONObject().put("errCode", 5000).put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "KeyboardHeightProvider inflator fail"), null, new JSONObject().put("throwable", th.toString()));
                    Thread.sleep(200L);
                    this.f.finish();
                    i = 0;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.app.keyboarddetect.KeyboardHeightProvider", "st", "java/lang/Exception", ProfileManager.VERSION);
                    i = 0;
                    BdpLogger.e("sample_KeyboardHeightProvider", th);
                }
            }
            setSoftInputMode(21);
            setInputMethodMode(1);
            setWidth(i);
            setHeight(-1);
            View view = this.d;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0JSX
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        KeyboardHeightProvider keyboardHeightProvider = this.a;
                        if (keyboardHeightProvider.d != null) {
                            keyboardHeightProvider.LIZ();
                        }
                    }
                });
            }
            if (!isShowing() && this.e.getWindowToken() != null) {
                setBackgroundDrawable(new ColorDrawable(0));
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this, this.e, 0, 0, 0);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.bd.app.keyboarddetect.KeyboardHeightProvider", "st", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("sample_KeyboardHeightProvider", "start", e2);
                }
            }
            this.d.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: X.0JSU
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                    KeyboardHeightProvider keyboardHeightProvider = this.LIZ;
                    if (keyboardHeightProvider.h) {
                        keyboardHeightProvider.h = false;
                        if (DebugUtil.DEBUGLOG) {
                            BdpLogger.d("sample_KeyboardHeightProvider", "needHandleOnGlobalLayout");
                        }
                        this.LIZ.LIZ();
                    }
                    return view2.onApplyWindowInsets(windowInsets);
                }
            });
        }
    }

    public final void LIZ() {
        if (DevicesUtil.tryCheckNotchInScreenInTop(this.f) == DevicesUtil.NotchResult.RET_FAIL) {
            this.h = true;
            return;
        }
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(this.d, rect);
        int realScreenHeight = UIUtils.getRealScreenHeight(this.f);
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("sample_KeyboardHeightProvider", "popupView.getHeight() ", Integer.valueOf(this.d.getHeight()), " rect top", Integer.valueOf(rect.top), " rect bottom", Integer.valueOf(rect.bottom), " screenHeight ", Integer.valueOf(realScreenHeight));
        }
        int i = realScreenHeight - rect.bottom;
        if (Math.abs(i - this.i) < 20) {
            return;
        }
        if (i >= UIUtils.getDeviceHeight(this.f.getApplicationContext()) * 0.6f) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error height : ");
            sb.append(i);
            BdpLogger.e("sample_KeyboardHeightProvider", StringBuilderCache.release(sb));
            return;
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("sample_KeyboardHeightProvider", "keyboardHeight ", Integer.valueOf(i), " mLastChangeHeight ", Integer.valueOf(this.i));
        }
        if (this.i == Math.abs(i) && System.currentTimeMillis() - this.g < 100) {
            return;
        }
        this.i = Math.abs(i);
        int i2 = BdpBaseApp.getApplication().getResources().getConfiguration().orientation;
        if (i2 == 1) {
            this.c = i;
            Iterator it = ((ArrayList) this.a).iterator();
            while (it.hasNext()) {
                ((IKeyboardObserver) it.next()).onKeyboardHeightChanged(i, i2);
            }
        } else {
            this.b = i;
            Iterator it2 = ((ArrayList) this.a).iterator();
            while (it2.hasNext()) {
                ((IKeyboardObserver) it2.next()).onKeyboardHeightChanged(i, i2);
            }
        }
        this.g = System.currentTimeMillis();
    }

    public void removeObserver(IKeyboardObserver iKeyboardObserver) {
        ((ArrayList) this.a).remove(iKeyboardObserver);
    }

    public void addObserver(IKeyboardObserver iKeyboardObserver) {
        if (!((ArrayList) this.a).contains(iKeyboardObserver)) {
            ((ArrayList) this.a).add(iKeyboardObserver);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyboardHeightProvider(Activity activity) {
        super(activity);
        Window window = activity.getWindow();
        View viewFindViewById = (window == null || (viewFindViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) == null) ? activity.findViewById(R.id.content) : viewFindViewById;
        this.f = activity;
        this.e = viewFindViewById;
        this.a = new ArrayList();
    }
}
