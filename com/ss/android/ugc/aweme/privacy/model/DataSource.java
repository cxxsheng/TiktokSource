package com.ss.android.ugc.aweme.privacy.model;

import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes45.dex */
public interface DataSource {
    Object loadData(Continuation<? super List<? extends IMUser>> continuation);
}
