package com.bytedance.android.livesdk.widget;

import X.C1862907Bg;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.event.FollowStatusDataErrorEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class FollowStatusServiceWidget extends LiveRecyclableWidget {
    public final CompositeDisposable a = new CompositeDisposable();

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.a.clear();
    }

    /* renamed from: com.bytedance.android.livesdk.widget.FollowStatusServiceWidget$onLoad$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<FollowStatusDataErrorEvent, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, FollowStatusServiceWidget.class, "onEvent", "onEvent(Lcom/bytedance/android/livesdk/event/FollowStatusDataErrorEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FollowStatusDataErrorEvent followStatusDataErrorEvent) {
            invoke2(followStatusDataErrorEvent);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(FollowStatusDataErrorEvent p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((FollowStatusServiceWidget) this.receiver).onEvent(p0);
        }
    }

    public final void onEvent(FollowStatusDataErrorEvent event) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        String errorInfo = event.errorInfo;
        Intrinsics.checkNotNullExpressionValue(errorInfo, "errorInfo");
        C1862907Bg c1862907Bg = C1862907Bg.LIZ;
        String strLIZIZ = c1862907Bg.LIZIZ(event.followInfo);
        if (TextUtils.isEmpty(strLIZIZ)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        FollowStatusDataErrorEvent.FollowDataSource source = event.source;
        Intrinsics.checkNotNullExpressionValue(source, "source");
        c1862907Bg.LIZ(str, source, strLIZIZ, event.logId, event.anchorId, event.followInfo, event.adopterId);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011a A[PHI: r8 r9
      0x011a: PHI (r8v2 java.lang.String) = (r8v1 java.lang.String), (r8v4 java.lang.String) binds: [B:55:0x0116, B:17:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x011a: PHI (r9v1 java.lang.String) = (r9v0 java.lang.String), (r9v3 java.lang.String) binds: [B:55:0x0116, B:17:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r13) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.FollowStatusServiceWidget.onLoad(java.lang.Object[]):void");
    }
}
