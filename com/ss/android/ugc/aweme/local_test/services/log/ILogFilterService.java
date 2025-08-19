package com.ss.android.ugc.aweme.local_test.services.log;

/* loaded from: classes43.dex */
public interface ILogFilterService {
    void addBlockPrefix(String str);

    void addBlockTag(String str);

    void disableFilter();

    void enableFilter();

    void init();

    boolean isEnabled();
}
