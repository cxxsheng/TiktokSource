package com.ss.android.ugc.aweme.im.internal;

import X.InterfaceC1840010xsC;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.ChooseMode;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.ShowType;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes18.dex */
public interface IContactSelectService {
    void enterChooseContactForFeedMore(Context context, SharePackage sharePackage, IImShareCallback iImShareCallback, String str, String str2, Callback callback, String str3, ShowType showType, ChooseMode chooseMode, boolean z, boolean z2, List list, EnterRelationParams.GroupTypeFilter groupTypeFilter, LinkedHashSet linkedHashSet, boolean z3, boolean z4, ChatEnterParams chatEnterParams, boolean z5, InterfaceC1840010xsC interfaceC1840010xsC, boolean z6, boolean z7);

    void showMultiChoosePanel(FragmentActivity fragmentActivity, Function1<? super List<String>, Unit> function1);
}
