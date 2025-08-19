package com.tt.miniapp.jsbridge;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.TuplesKt;

/* loaded from: classes4.dex */
public class DataCacheQueue<K, T> {
    public static final Companion Companion = new Companion();
    public final ArrayList<Pair<K, T>> mCachedData = new ArrayList<>();
    public volatile boolean mEnableSend;

    public static final class Companion {
    }

    public boolean sendTask(K k, T t2) {
        return false;
    }

    public final void setEnableSend(boolean z) {
        synchronized (this.mCachedData) {
            this.mEnableSend = z;
            if (z) {
                Iterator<Pair<K, T>> it = this.mCachedData.iterator();
                while (it.hasNext()) {
                    Pair<K, T> next = it.next();
                    sendTask(next.getFirst(), next.getSecond());
                }
                this.mCachedData.clear();
            }
        }
    }

    public final boolean sendOrCacheData(K k, T t2) {
        synchronized (this.mCachedData) {
            if (this.mEnableSend) {
                Iterator<Pair<K, T>> it = this.mCachedData.iterator();
                while (it.hasNext()) {
                    Pair<K, T> next = it.next();
                    sendTask(next.getFirst(), next.getSecond());
                }
                this.mCachedData.clear();
                sendTask(k, t2);
                return true;
            }
            this.mCachedData.add(TuplesKt.to(k, t2));
            return false;
        }
    }
}
