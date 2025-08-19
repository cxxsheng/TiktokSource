package com.loc;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes41.dex */
public abstract class cq {
    public cq c;

    public cq() {
    }

    public cq(cq cqVar) {
        this.c = cqVar;
    }

    public void a(int i) {
        cq cqVar = this.c;
        if (cqVar != null) {
            cqVar.a(i);
        }
    }

    public void a(boolean z) {
        cq cqVar = this.c;
        if (cqVar != null) {
            cqVar.a(z);
        }
    }

    public abstract boolean a();

    public int b() {
        cq cqVar = this.c;
        return Math.min(UserPublishActiveness.INVALID_VALUE, cqVar != null ? cqVar.b() : UserPublishActiveness.INVALID_VALUE);
    }

    public final boolean c() {
        cq cqVar = this.c;
        if (cqVar == null || cqVar.c()) {
            return a();
        }
        return false;
    }
}
