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

/* loaded from: classes18.dex */
public interface IBookService {
    Object createBookAnchor(Object obj, ViewGroup viewGroup, String str, Activity activity);

    void createBoolPublishExtension(ArrayList<Pair<Class<?>, IAVPublishExtension<?>>> arrayList);

    void openBookCommentInput(Context context, C10EG c10eg, Function0<Unit> function0);

    boolean openBookDetail(Context context, String str, Aweme aweme, String str2, boolean z, Function1<? super Boolean, Unit> function1);

    boolean openBookDetail(Context context, String str, String str2, boolean z);

    void openBookDetailVideo(Context context, Aweme aweme, String str, String str2);
}
