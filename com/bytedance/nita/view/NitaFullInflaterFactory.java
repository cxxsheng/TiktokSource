package com.bytedance.nita.view;

import X.C1BXK;
import X.C1HNH;
import X.InterfaceC2305581F6j;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.nita.view.NitaViewFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class NitaFullInflaterFactory implements InterfaceC2305581F6j {
    public static final NitaFullInflaterFactory INSTANCE = new NitaFullInflaterFactory();
    public static volatile LayoutInflater LIZ;

    @Override // com.bytedance.nita.view.NitaViewFactory
    public final String name() {
        return NitaViewFactory.DefaultImpls.name(this);
    }

    @Override // X.InterfaceC2305581F6j
    public final View LIZ(int i, int i2) {
        Object obj = LIZ;
        if (obj != null && (obj instanceof C1BXK)) {
            return ((C1BXK) obj).LIZ(i, i2);
        }
        return null;
    }

    @Override // com.bytedance.nita.view.NitaViewFactory
    public final View inflate(Context context, ViewGroup viewGroup, int i) throws Throwable {
        LayoutInflater layoutInflaterLIZ = C1HNH.LIZ(context, LayoutInflater.from(context));
        LIZ = layoutInflaterLIZ;
        View v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterLIZ, i, viewGroup, false);
        LIZ = null;
        Intrinsics.checkExpressionValueIsNotNull(v, "v");
        return v;
    }

    @Override // X.InterfaceC2305581F6j
    public final View LIZIZ(Context context, int i, ViewGroup viewGroup, View view) {
        Object objLIZ = C1HNH.LIZ(context, LayoutInflater.from(context));
        if (objLIZ instanceof C1BXK) {
            return ((C1BXK) objLIZ).LIZJ(i, view, viewGroup);
        }
        return null;
    }
}
