package com.bytedance.android.shopping.anchorv4.voavhs.baseinfo;

import android.view.View;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.MediaBoxElementView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes53.dex */
public final class AnchorV4BaseInfoView$BaseInfoLayoutOnHierarchyChangeListener$onChildViewRemoved$$inlined$cacheSimpleDraweeView$1 extends Lambda implements Function1<View, Boolean> {
    public AnchorV4BaseInfoView$BaseInfoLayoutOnHierarchyChangeListener$onChildViewRemoved$$inlined$cacheSimpleDraweeView$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(View view) {
        View it = view;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof MediaBoxElementView);
    }
}
