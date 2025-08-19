package org.greenrobot.eventbus;

import android.os.Looper;
import com.bytedance.qmi.handler.base.QmiHandler;

/* loaded from: classes46.dex */
public interface MainThreadSupport {
    Poster createPoster(EventBus eventBus);

    boolean isMainThread();

    public static class AndroidHandlerMainThreadSupport implements MainThreadSupport {
        public final Looper looper;

        @Override // org.greenrobot.eventbus.MainThreadSupport
        public boolean isMainThread() {
            if (this.looper == Looper.myLooper()) {
                return true;
            }
            return false;
        }

        public AndroidHandlerMainThreadSupport(Looper looper) {
            this.looper = looper;
        }

        @Override // org.greenrobot.eventbus.MainThreadSupport
        public Poster createPoster(EventBus eventBus) {
            HandlerPoster handlerPoster = new HandlerPoster(eventBus, this.looper);
            QmiHandler.setName2(handlerPoster, "MainThreadSupport$AndroidHandlerMainThreadSupport_createPoster");
            return handlerPoster;
        }
    }
}
