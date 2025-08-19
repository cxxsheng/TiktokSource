package com.bytedance.creativex.mediaimport.view.internal.bindhandler;

import X.C1CYG;
import X.C1FV6;
import X.C1FVA;
import X.InterfaceC547080LQx;
import X.InterfaceC568000M9j;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public abstract class SelectionViewHolderThumbnailLoader<DATA, VIEW extends View> implements C1FV6<DATA, C1CYG>, InterfaceC547080LQx<DATA> {
    public final View a;
    public final Function1<RoundingParams, Unit> b;
    public final Lazy c;
    public DATA d;

    /* JADX WARN: Multi-variable type inference failed */
    public SelectionViewHolderThumbnailLoader(View itemView, Function1<? super RoundingParams, Unit> function1) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
        this.b = function1;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29((SelectionViewHolderThumbnailLoader) this, 56));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1FV6
    public final void LIZ(int i, InterfaceC568000M9j data, Object obj) {
        String strN71;
        C1CYG state = (C1CYG) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        if (!state.LIZ()) {
            DATA data2 = this.d;
            if (data2 != null) {
                strN71 = ((C1FVA) this).n71(data2);
            } else {
                strN71 = null;
            }
            C1FVA c1fva = (C1FVA) this;
            if (!Intrinsics.areEqual(strN71, c1fva.n71(data))) {
                Intrinsics.checkNotNullParameter(data, "data");
                c1fva.e.getClass();
                Uri uri = data.getUri();
                Context context = c1fva.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                int iDip2Px = (int) UIUtils.dip2Px(context, 56.0f);
                AVFrescoHelper.bindImage((SimpleDraweeView) ((View) c1fva.c.getValue()), uri, iDip2Px, iDip2Px);
            }
        }
        this.d = data;
    }
}
