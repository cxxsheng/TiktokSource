package com.ss.android.ugc.aweme.miniapp_impl.dependImpl;

import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.miniapp_api.listener.MpResultCallback;
import org.json.JSONException;

/* loaded from: classes38.dex */
public final class d<T> implements Callback {
    public final /* synthetic */ BaseLibDependImpl LIZ;
    public final /* synthetic */ IMUser LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ MpResultCallback LIZLLL;

    public d(BaseLibDependImpl baseLibDependImpl, IMUser iMUser, String str, MpResultCallback mpResultCallback) {
        this.LIZ = baseLibDependImpl;
        this.LIZIZ = iMUser;
        this.LIZJ = str;
        this.LIZLLL = mpResultCallback;
    }

    @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
    public final void run(Object obj) throws JSONException {
        BaseLibDependImpl baseLibDependImpl = this.LIZ;
        IMUser iMUser = this.LIZIZ;
        String str = this.LIZJ;
        baseLibDependImpl.getClass();
        BaseLibDependImpl.LJIIIZ(iMUser, str);
        if (!((Boolean) obj).booleanValue()) {
            BaseLibDependImpl baseLibDependImpl2 = this.LIZ;
            MpResultCallback mpResultCallback = this.LIZLLL;
            baseLibDependImpl2.getClass();
            BaseLibDependImpl.LJI(false, "send card message error", mpResultCallback);
            return;
        }
        BaseLibDependImpl baseLibDependImpl3 = this.LIZ;
        MpResultCallback mpResultCallback2 = this.LIZLLL;
        baseLibDependImpl3.getClass();
        BaseLibDependImpl.LJI(true, "send card message succeed!!", mpResultCallback2);
    }
}
