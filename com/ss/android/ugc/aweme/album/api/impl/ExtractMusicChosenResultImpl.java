package com.ss.android.ugc.aweme.album.api.impl;

import X.C0QLQ;
import android.app.Activity;
import android.content.Intent;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes5.dex */
public final class ExtractMusicChosenResultImpl implements C0QLQ {
    public final Activity a;

    @Override // X.C0QLQ
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.C0QLQ
    public final void quit() {
    }

    public ExtractMusicChosenResultImpl(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
    }

    @Override // X.C0QLQ
    public final void LIZ(Intent data) {
        MediaModel mediaModel;
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("key_choose_media_data");
        if (parcelableArrayListExtra == null || (mediaModel = (MediaModel) CollectionsKt___CollectionsKt.firstOrNull((List) parcelableArrayListExtra)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new ExtractMusicChosenResultImpl$onChosenResult$1(mediaModel, this, data, -1, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(java.lang.String r7, kotlin.coroutines.Continuation<? super java.lang.String> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.album.api.impl.ExtractMusicChosenResultImpl$getFileName$1
            if (r0 == 0) goto L3e
            r5 = r8
            com.ss.android.ugc.aweme.album.api.impl.ExtractMusicChosenResultImpl$getFileName$1 r5 = (com.ss.android.ugc.aweme.album.api.impl.ExtractMusicChosenResultImpl$getFileName$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L3e
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L28
            if (r0 != r3) goto L44
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            java.lang.String r0 = "withContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L28:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.album.api.impl.ExtractMusicChosenResultImpl$getFileName$2 r1 = new com.ss.android.ugc.aweme.album.api.impl.ExtractMusicChosenResultImpl$getFileName$2
            r0 = 0
            r1.<init>(r7, r0)
            r5.label = r3
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r5)
            if (r1 != r4) goto L22
            return r4
        L3e:
            com.ss.android.ugc.aweme.album.api.impl.ExtractMusicChosenResultImpl$getFileName$1 r5 = new com.ss.android.ugc.aweme.album.api.impl.ExtractMusicChosenResultImpl$getFileName$1
            r5.<init>(r6, r8)
            goto L12
        L44:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.api.impl.ExtractMusicChosenResultImpl.LJ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
