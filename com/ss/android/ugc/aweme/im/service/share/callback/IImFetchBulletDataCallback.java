package com.ss.android.ugc.aweme.im.service.share.callback;

import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public interface IImFetchBulletDataCallback {
    void onDataNotReady(SharePackage sharePackage, Function1<? super SharePackage, Unit> function1);
}
