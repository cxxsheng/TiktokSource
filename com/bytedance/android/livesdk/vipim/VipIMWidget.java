package com.bytedance.android.livesdk.vipim;

import X.C063P;
import X.C1633706Lc;
import X.C1797206u7;
import X.InterfaceC1538405tT;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.livesdk.WebDialogRecorder;
import io.reactivex.disposables.Disposable;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes34.dex */
public final class VipIMWidget extends LiveWidget implements ViewModelProvider.Factory, InterfaceC1538405tT {
    public C1797206u7 a;
    public Disposable b;
    public boolean c;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a137";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.InterfaceC1538405tT
    public final boolean pc0() {
        return this.c;
    }

    @Override // X.InterfaceC1538405tT
    public final String getSchema() {
        C1797206u7 c1797206u7 = this.a;
        if (c1797206u7 != null) {
            return c1797206u7.d;
        }
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        String strYk1;
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        WebDialogRecorder value = WebDialogRecorder.LIZJ.getValue();
        C1797206u7 c1797206u7 = this.a;
        if (c1797206u7 != null) {
            strYk1 = c1797206u7.Yk1(getSchema());
        } else {
            strYk1 = null;
        }
        value.getClass();
        if (!TextUtils.isEmpty(strYk1) && CollectionsKt___CollectionsKt.contains(value.LIZIZ, strYk1)) {
            TypeIntrinsics.asMutableCollection(value.LIZIZ).remove(strYk1);
        }
        C063P.LIZLLL(getComponentContext(), InterfaceC1538405tT.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00d8  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vipim.VipIMWidget.onCreate():void");
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new C1797206u7(this.dataCenter);
    }
}
