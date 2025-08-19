package com.ss.android.ugc.aweme.shortvideo.ui;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes2.dex */
public final class DraftFuncKt {
    public static final void LIZ(VideoPublishEditModel model, DraftSaveFrom draftSaveFrom, DraftVisibility draftVisibility, boolean z, Function1<? super AwemeDraft, Unit> onSuccess, Function1<? super Throwable, Unit> onFail, Function1<? super AwemeDraft, Unit> function1) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(draftSaveFrom, "draftSaveFrom");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new DraftFuncKt$saveDraft$1(model, draftVisibility, draftSaveFrom, z, function1, onSuccess, onFail, null), 2, null);
    }
}
