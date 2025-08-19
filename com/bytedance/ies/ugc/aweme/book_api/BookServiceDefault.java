package com.bytedance.ies.ugc.aweme.book_api;

import X.C10EG;
import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import androidx.core.util.Pair;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class BookServiceDefault implements IBookService {
    @Override // com.bytedance.ies.ugc.aweme.book_api.IBookService
    public final Object createBookAnchor(Object obj, ViewGroup parent, String eventType, Activity activity) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.book_api.IBookService
    public final void createBoolPublishExtension(ArrayList<Pair<Class<?>, IAVPublishExtension<?>>> extensions) {
        Intrinsics.checkNotNullParameter(extensions, "extensions");
    }

    @Override // com.bytedance.ies.ugc.aweme.book_api.IBookService
    public final void openBookCommentInput(Context context, C10EG commentParams, Function0<Unit> successCallback) {
        Intrinsics.checkNotNullParameter(commentParams, "commentParams");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
    }

    @Override // com.bytedance.ies.ugc.aweme.book_api.IBookService
    public final boolean openBookDetail(Context context, String str, Aweme aweme, String str2, boolean z, Function1<? super Boolean, Unit> function1) {
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.book_api.IBookService
    public final boolean openBookDetail(Context context, String str, String str2, boolean z) {
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.book_api.IBookService
    public final void openBookDetailVideo(Context context, Aweme aweme, String schema, String str) {
        Intrinsics.checkNotNullParameter(schema, "schema");
    }
}
