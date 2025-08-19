package com.bytedance.android.shopping.store.tabkit.debug;

import X.C603250Nea;
import X.C603950Nfi;
import X.InterfaceC604450NgW;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.ViewGroup;
import java.util.List;
import kotlin.jvm.internal.ALambdaS288S0300000_14;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes7.dex */
public final class TabKitDebugger {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZLLL() {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        C603950Nfi.LIZ(new ALambdaS845S0100000_14(booleanRef, 537));
        return booleanRef.element;
    }

    public static void LJ(ViewGroup viewGroup) {
        C603950Nfi.LIZ(new ALambdaS845S0100000_14(viewGroup, 538));
    }

    public static void LJI(Context context) {
        C603950Nfi.LIZ(new ALambdaS845S0100000_14(context, 539));
    }

    public static void LIZIZ(Context context, Bundle bundle) {
        if (context != null && bundle != null) {
            C603950Nfi.LIZ(new ALambdaS545S0200000_20(bundle, context, 4));
        }
    }

    public static void LIZJ(List tasks, C603250Nea c603250Nea) {
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        C603950Nfi.LIZ(new ALambdaS539S0200000_14(tasks, (List<? extends InterfaceC604450NgW>) c603250Nea, (C603250Nea) 115));
    }

    public static void LIZ(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        C603950Nfi.LIZ(new ALambdaS532S0200000_7(uri, context, 205));
    }

    public static InterfaceC604450NgW LJFF(C603250Nea c603250Nea, ViewGroup viewGroup) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C603950Nfi.LIZ(new ALambdaS288S0300000_14(objectRef, (Ref.ObjectRef<InterfaceC604450NgW>) c603250Nea, (C603250Nea) viewGroup, (ViewGroup) 30));
        return (InterfaceC604450NgW) objectRef.element;
    }
}
