package com.ttnet.org.chromium.base;

import com.ttnet.org.chromium.base.UnownedUserData;
import com.ttnet.org.chromium.build.BuildConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public final class UnownedUserDataKey<T extends UnownedUserData> {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public final Class<T> mClazz;
    public final Set<UnownedUserDataHost> mWeakHostAttachments = Collections.newSetFromMap(new WeakHashMap());

    public final Class<T> getValueClass() {
        return this.mClazz;
    }

    private void assertNoDestroyedAttachments() {
        if (BuildConfig.ENABLE_ASSERTS) {
            Iterator<UnownedUserDataHost> it = this.mWeakHostAttachments.iterator();
            while (it.hasNext()) {
                if (it.next().isDestroyed()) {
                    throw new IllegalStateException();
                }
            }
        }
    }

    private void removeHostAttachment(UnownedUserDataHost unownedUserDataHost) {
        unownedUserDataHost.remove(this);
        this.mWeakHostAttachments.remove(unownedUserDataHost);
    }

    public final boolean isAttachedToAnyHost(T t2) {
        if (getHostAttachmentCount(t2) > 0) {
            return true;
        }
        return false;
    }

    public final boolean isAttachedToHost(UnownedUserDataHost unownedUserDataHost) {
        if (retrieveDataFromHost(unownedUserDataHost) != null) {
            return true;
        }
        return false;
    }

    public UnownedUserDataKey(Class<T> cls) {
        this.mClazz = cls;
    }

    public final T retrieveDataFromHost(UnownedUserDataHost unownedUserDataHost) {
        assertNoDestroyedAttachments();
        Iterator<UnownedUserDataHost> it = this.mWeakHostAttachments.iterator();
        while (it.hasNext()) {
            if (unownedUserDataHost.equals(it.next())) {
                return (T) unownedUserDataHost.get(this);
            }
        }
        return null;
    }

    public final void detachFromAllHosts(T t2) {
        assertNoDestroyedAttachments();
        Iterator it = new ArrayList(this.mWeakHostAttachments).iterator();
        while (it.hasNext()) {
            UnownedUserDataHost unownedUserDataHost = (UnownedUserDataHost) it.next();
            if (t2.equals(unownedUserDataHost.get(this))) {
                removeHostAttachment(unownedUserDataHost);
            }
        }
    }

    public final void detachFromHost(UnownedUserDataHost unownedUserDataHost) {
        assertNoDestroyedAttachments();
        Iterator it = new ArrayList(this.mWeakHostAttachments).iterator();
        while (it.hasNext()) {
            UnownedUserDataHost unownedUserDataHost2 = (UnownedUserDataHost) it.next();
            if (unownedUserDataHost.equals(unownedUserDataHost2)) {
                removeHostAttachment(unownedUserDataHost2);
            }
        }
    }

    public int getHostAttachmentCount(T t2) {
        assertNoDestroyedAttachments();
        Iterator<UnownedUserDataHost> it = this.mWeakHostAttachments.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (t2.equals(it.next().get(this))) {
                i++;
            }
        }
        return i;
    }

    public final void attachToHost(UnownedUserDataHost unownedUserDataHost, T t2) {
        Objects.requireNonNull(t2);
        unownedUserDataHost.set(this, t2);
        if (!isAttachedToHost(unownedUserDataHost)) {
            this.mWeakHostAttachments.add(unownedUserDataHost);
        }
    }
}
