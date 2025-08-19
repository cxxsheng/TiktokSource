package com.bytedance.forest.pollyfill;

import X.C1530850ppY;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.utils.ThreadUtils;

/* loaded from: classes26.dex */
public abstract class FetchTask {
    public volatile State LIZ = State.PENDING;
    public volatile boolean LIZIZ;
    public String LIZJ;
    public Object LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final Response LJI;
    public final C1530850ppY LJII;

    public enum State {
        PENDING,
        SUCCESS,
        FAILURE,
        CANCEL,
        REDIRECTION,
        INTERCEPT
    }

    public void LIZJ() {
    }

    public void LIZ() {
        this.LIZ = State.CANCEL;
        this.LIZLLL = null;
    }

    public void LJ() {
        this.LJII.LIZIZ(null, new String[]{"cdn_finish"});
        this.LIZ = State.SUCCESS;
        this.LJI.LJIILL(true);
        this.LIZLLL = null;
    }

    public void LIZLLL(String str) {
        this.LIZJ = str;
        this.LIZ = State.REDIRECTION;
        this.LIZLLL = null;
    }

    public void LIZIZ(Throwable th, boolean z) {
        this.LJII.LIZIZ(null, new String[]{"cdn_finish"});
        this.LIZ = State.FAILURE;
        this.LIZLLL = null;
    }

    public FetchTask(Response response, C1530850ppY c1530850ppY) {
        boolean z;
        this.LJI = response;
        this.LJII = c1530850ppY;
        Request request = response.LJIILLIIL;
        boolean z2 = false;
        if (request.getOnlyLocal() || (ThreadUtils.LIZ() && !request.isASync())) {
            z = true;
        } else {
            z = false;
        }
        this.LJ = z;
        if (!z) {
            Request request2 = response.LJIILLIIL;
            if (request2.getOnlyOnline() || !request2.getEnableCDNCache()) {
                z2 = true;
            }
        }
        this.LJFF = z2;
    }
}
