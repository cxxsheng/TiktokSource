package com.bytedance.ug.sdk.deeplink.interfaces;

import X.C462740HyX;
import android.content.ClipData;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes41.dex */
public abstract class AbstractClipboardObserver implements Comparable<AbstractClipboardObserver> {
    public int mPriority;
    public String mTag;

    public abstract boolean notifyClipboardContent(ClipData clipData);

    public int getPriority() {
        return this.mPriority;
    }

    public String getTag() {
        return this.mTag;
    }

    public String getClassName() {
        return getClass().getName();
    }

    public void setPriority(int i) {
        this.mPriority = i;
    }

    public void setTag(String str) {
        this.mTag = str;
    }

    @Override // java.lang.Comparable
    public int compareTo(AbstractClipboardObserver abstractClipboardObserver) {
        int i = this.mPriority;
        int i2 = abstractClipboardObserver.mPriority;
        if (i < i2) {
            return -1;
        }
        if (i == i2) {
            return 0;
        }
        return 1;
    }

    public final boolean process(ClipData clipData) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zNotifyClipboardContent = notifyClipboardContent(clipData);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClipboardObserver : ");
        sb.append(this.mTag);
        sb.append(" has consumed the clipData for ");
        sb.append(jCurrentTimeMillis2);
        sb.append("ms");
        C462740HyX.LIZ(this.mTag, StringBuilderCache.release(sb));
        return zNotifyClipboardContent;
    }

    public AbstractClipboardObserver(String str, int i) {
        this.mTag = str;
        this.mPriority = i;
    }
}
