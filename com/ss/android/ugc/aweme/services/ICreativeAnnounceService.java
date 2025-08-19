package com.ss.android.ugc.aweme.services;

import io.reactivex.Observable;

/* loaded from: classes.dex */
public interface ICreativeAnnounceService {
    void fetchAnnouncement();

    Observable<Boolean> getAnnouncementObserver();
}
