package com.tt.miniapp.debug.console;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import java.lang.ref.WeakReference;
import java.util.Objects;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ConsoleService extends ContextService<MiniAppContext> {
    public static final Companion Companion = new Companion();
    public boolean enable;
    public final MiniAppContext miniAppContext;
    public WeakReference<ConsoleLayout> weakConsoleLayout;

    public static final class Companion {
    }

    public static final class ConsoleInfo {
        public final int height;
        public final String msg;
        public final int width;
        public final float x;
        public final float y;

        private Object[] getObjects() {
            return new Object[]{this.msg, Integer.valueOf(this.height), Integer.valueOf(this.width), Float.valueOf(this.x), Float.valueOf(this.y)};
        }

        public final ConsoleInfo copy(String msg, int i, int i2, float f, float f2) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            return new ConsoleInfo(msg, i, i2, f, f2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ConsoleInfo) {
                return CheckNpe.checkEqual(((ConsoleInfo) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("ConsoleService$ConsoleInfo:%s,%s,%s,%s,%s", getObjects());
        }

        public final int getHeight() {
            return this.height;
        }

        public final String getMsg() {
            return this.msg;
        }

        public final int getWidth() {
            return this.width;
        }

        public final float getX() {
            return this.x;
        }

        public final float getY() {
            return this.y;
        }

        public ConsoleInfo(String msg, int i, int i2, float f, float f2) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.msg = msg;
            this.height = i;
            this.width = i2;
            this.x = f;
            this.y = f2;
        }
    }

    public final MiniAppContext getMiniAppContext() {
        return this.miniAppContext;
    }

    public final void onHideConsole() {
        ConsoleLayout consoleLayout;
        WeakReference<ConsoleLayout> weakReference = this.weakConsoleLayout;
        if (weakReference != null && (consoleLayout = weakReference.get()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(consoleLayout);
        }
        this.weakConsoleLayout = null;
    }

    public final boolean getEnable() {
        boolean z = SettingsDAO.getBoolean(this.miniAppContext.getApplicationContext(), true, Settings.BDP_COMPONENT_CONSOLE, Settings.BdpComponentConsole.GLOBAL);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable: ");
        sb.append(z);
        BdpLogger.d("ConsoleService", StringBuilderCache.release(sb));
        return z;
    }

    public final void onShowConsole() {
        Object obj = new Object();
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onMain();
        builder.runnable(new ALambdaS536S0200000_11(this, obj, 117));
        builder.start();
        synchronized (obj) {
            obj.wait();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConsoleService(MiniAppContext miniAppContext) {
        super(miniAppContext);
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
        this.miniAppContext = miniAppContext;
    }
}
