package com.ttnet.org.chromium.base.lifetime;

/* loaded from: classes3.dex */
public class DestroyChecker implements Destroyable {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public boolean mIsDestroyed;

    public void checkNotDestroyed() {
    }

    public boolean isDestroyed() {
        return this.mIsDestroyed;
    }

    @Override // com.ttnet.org.chromium.base.lifetime.Destroyable
    public void destroy() {
        checkNotDestroyed();
        this.mIsDestroyed = true;
    }
}
