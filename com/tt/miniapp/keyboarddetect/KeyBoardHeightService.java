package com.tt.miniapp.keyboarddetect;

import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.keyboarddetect.KeyboardHeightProvider;
import com.bytedance.bdp.serviceapi.defaults.keyboarddetect.IKeyboardObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.MiniAppContext;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public final class KeyBoardHeightService extends ContextService<MiniAppContext> {
    public static final Companion Companion = new Companion();
    public static final AtomicInteger ID = new AtomicInteger(0);
    public KeyboardHeightProvider keyboardHeightProvider;
    public int keyboardId;

    public final void unBind() {
        this.keyboardHeightProvider = null;
    }

    public final KeyboardHeightProvider getKeyboardHeightProvider() {
        return this.keyboardHeightProvider;
    }

    public final int getKeyboardId() {
        return this.keyboardId;
    }

    public static final class Companion {
        public final int create() {
            return KeyBoardHeightService.ID.incrementAndGet();
        }
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        KeyboardHeightProvider keyboardHeightProvider = this.keyboardHeightProvider;
        if (keyboardHeightProvider != null) {
            keyboardHeightProvider.close();
        }
    }

    public final int getKeyboardHeight() {
        KeyboardHeightProvider keyboardHeightProvider = this.keyboardHeightProvider;
        if (keyboardHeightProvider != null) {
            return keyboardHeightProvider.getKeyboardHeight();
        }
        return 0;
    }

    public final void setKeyboardId(int i) {
        this.keyboardId = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyBoardHeightService(MiniAppContext mAppContext) {
        super(mAppContext);
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
    }

    public final void addObserver(IKeyboardObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        KeyboardHeightProvider keyboardHeightProvider = this.keyboardHeightProvider;
        if (keyboardHeightProvider != null) {
            keyboardHeightProvider.addObserver(observer);
        }
    }

    public final void removeObserver(IKeyboardObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        KeyboardHeightProvider keyboardHeightProvider = this.keyboardHeightProvider;
        if (keyboardHeightProvider != null) {
            keyboardHeightProvider.removeObserver(observer);
        }
    }

    public final void bind(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.keyboardHeightProvider = new KeyboardHeightProvider(activity);
        TimonTransmit.android_view_View_post(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), new Runnable() { // from class: com.tt.miniapp.keyboarddetect.KeyBoardHeightService.bind.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                KeyboardHeightProvider keyboardHeightProvider = KeyBoardHeightService.this.getKeyboardHeightProvider();
                if (keyboardHeightProvider != null) {
                    keyboardHeightProvider.start();
                }
            }
        });
    }
}
