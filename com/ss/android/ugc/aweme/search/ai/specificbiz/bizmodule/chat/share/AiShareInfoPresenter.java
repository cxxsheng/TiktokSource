package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share;

import X.C1207820hQX;
import X.C1211450hWO;
import android.content.Context;
import com.bytedance.dux.toast.DuxToastV2;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes20.dex */
public final class AiShareInfoPresenter {
    public C1207820hQX LIZ;

    /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlinx.coroutines.Job] */
    public final Job LIZ(Context context, String selectedResult, Map<String, String> map, boolean z, Function1<? super C1211450hWO, Unit> callback) {
        boolean z2;
        String str;
        C1207820hQX c1207820hQX;
        C1211450hWO c1211450hWO;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(selectedResult, "selectedResult");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (selectedResult.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            callback.invoke(null);
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, "请选择分享内容", null, null, 0, true, null, false, 220, null);
            return JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C1207820hQX c1207820hQX2 = this.LIZ;
        if (c1207820hQX2 != null) {
            str = c1207820hQX2.LIZIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, selectedResult) && (c1207820hQX = this.LIZ) != null && c1207820hQX.LIZ != null) {
            if (c1207820hQX != null) {
                c1211450hWO = c1207820hQX.LIZ;
            } else {
                c1211450hWO = null;
            }
            callback.invoke(c1211450hWO);
            return JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        }
        ?? Launch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AiShareInfoPresenter$requestShareInfo$1(z, context, map, this, callback, objectRef, selectedResult, null), 3, null);
        objectRef.element = Launch$default;
        return Launch$default;
    }
}
