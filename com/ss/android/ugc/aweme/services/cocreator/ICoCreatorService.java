package com.ss.android.ugc.aweme.services.cocreator;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes54.dex */
public interface ICoCreatorService {
    Object fetchCoSettings(int i, String str, Continuation<? super Unit> continuation);

    FeedCoCreatorInfo getCoSettingsData();
}
