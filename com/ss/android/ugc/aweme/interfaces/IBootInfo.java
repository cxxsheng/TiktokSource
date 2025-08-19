package com.ss.android.ugc.aweme.interfaces;

/* loaded from: classes21.dex */
public interface IBootInfo {
    void addBootTypeChangeListener(IBootTypeChangeListener iBootTypeChangeListener);

    int getBootType();

    void removeBootTypeChangeListener(IBootTypeChangeListener iBootTypeChangeListener);

    void updateBootType(int i);
}
