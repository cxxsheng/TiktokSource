package com.minigame.merge.miniapp.keyboarddetect;

import X.C0JSS;
import X.C0JSZ;
import X.C484670Iso;
import X.C490020J3l;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public final class KeyBoardHeightService extends ContextService<C484670Iso> {
    public static final C490020J3l Companion = new Object() { // from class: X.0J3l
    };
    public static final AtomicInteger ID = new AtomicInteger(0);
    public int a;
    public C0JSS b;

    public final C0JSS getKeyboardHeightProvider() {
        return this.b;
    }

    public final int getKeyboardId() {
        return this.a;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        C0JSS c0jss = this.b;
        if (c0jss != null) {
            ((ArrayList) c0jss.LIZ).clear();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c0jss);
        }
    }

    public final int getKeyboardHeight() {
        C0JSS c0jss = this.b;
        if (c0jss == null) {
            return 0;
        }
        int i = ResUtils.getResources().getConfiguration().orientation;
        if (i == 1) {
            return c0jss.LIZJ;
        }
        if (i != 2) {
            return 0;
        }
        return c0jss.LIZIZ;
    }

    public final void unBind() {
        C0JSS c0jss = this.b;
        if (c0jss != null) {
            ((ArrayList) c0jss.LIZ).clear();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c0jss);
        }
        this.b = null;
    }

    public final void setKeyboardId(int i) {
        this.a = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyBoardHeightService(C484670Iso mAppContext) {
        super(mAppContext);
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
    }

    public final void addObserver(C0JSZ observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        C0JSS c0jss = this.b;
        if (c0jss != null) {
            c0jss.LIZ(observer);
        }
    }

    public final void bind(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.b = new C0JSS(activity);
        TimonTransmit.android_view_View_post(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), new Runnable() { // from class: X.0J3k
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0JSS keyboardHeightProvider = this.a.getKeyboardHeightProvider();
                if (keyboardHeightProvider != null) {
                    keyboardHeightProvider.LIZJ();
                }
            }
        });
    }

    public final void removeObserver(C0JSZ observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        C0JSS c0jss = this.b;
        if (c0jss != null) {
            ((ArrayList) c0jss.LIZ).remove(observer);
        }
    }
}
