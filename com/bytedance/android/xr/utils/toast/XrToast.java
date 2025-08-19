package com.bytedance.android.xr.utils.toast;

import X.C1817510xHu;
import X.C1818510xJW;
import X.C1822620xQ9;
import X.RunnableC1811330x7w;
import Y.AComparatorS87S0000000_36;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xferrari.toast.IXQToast;
import com.bytedance.android.xferrari.toast.IXQToastApi;
import com.bytedance.android.xferrari.toast.XQToastUtilsKt;
import com.bytedance.android.xr.impl.env.XrAppEnvImpl;
import com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrToast implements ByteXGenericLifecycleObserver {
    public static volatile boolean e;
    public static volatile IXQToast f;
    public static boolean g;
    public static final XrToast a = new XrToast();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy((XrToast$context$2) new Function0<Context>() { // from class: com.bytedance.android.xr.utils.toast.XrToast$context$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Context invoke() {
            return XQContext.INSTANCE.getContextSecurity();
        }
    });
    public static final Lazy c = LazyKt__LazyJVMKt.lazy((XrToast$uiHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.xr.utils.toast.XrToast$uiHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            return XQContext.INSTANCE.getMainHandler();
        }
    });
    public static final ArrayList<C1818510xJW> d = new ArrayList<>();
    public static final RunnableC1811330x7w h = RunnableC1811330x7w.a;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final Activity LIZIZ() {
        IXrAppEnvApi iXrAppEnvApiLIZ = XrAppEnvImpl.LIZ();
        if (iXrAppEnvApiLIZ != null) {
            return iXrAppEnvApiLIZ.LJIIIIZZ();
        }
        return null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        if (e) {
            g = true;
        } else {
            d.clear();
        }
    }

    public final void LIZ() {
        ArrayList<C1818510xJW> arrayList = d;
        if (arrayList.isEmpty()) {
            e = false;
            return;
        }
        if (arrayList.size() > 0) {
            if (arrayList.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS87S0000000_36(0));
            }
            if (arrayList.size() > 5) {
                arrayList.remove(CollectionsKt__CollectionsKt.getLastIndex(arrayList));
            }
            C1818510xJW c1818510xJWRemove = arrayList.remove(0);
            Intrinsics.checkNotNullExpressionValue(c1818510xJWRemove, "removeAt(...)");
            final C1818510xJW c1818510xJW = c1818510xJWRemove;
            String str = c1818510xJW.LIZ;
            C1817510xHu c1817510xHu = C1817510xHu.LIZ;
            if (!Intrinsics.areEqual(str, C1817510xHu.LIZIZ())) {
                LIZ();
            } else {
                e = true;
                C1822620xQ9.LIZLLL(new Function0<Unit>() { // from class: com.bytedance.android.xr.utils.toast.XrToast$checkTaskQueue$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        IXQToast iXQToastLIZIZ;
                        IXQToastApi iXQToastApiLIZ = XQToastUtilsKt.LIZ();
                        if (iXQToastApiLIZ != null) {
                            iXQToastLIZIZ = iXQToastApiLIZ.LIZIZ(this.$this_breaking.LIZIZ());
                        } else {
                            iXQToastLIZIZ = null;
                        }
                        XrToast.f = iXQToastLIZIZ;
                        IXQToast iXQToast = XrToast.f;
                        if (iXQToast != null) {
                            iXQToast.LIZ(c1818510xJW.LIZIZ, false, true);
                        }
                        this.$this_breaking.getClass();
                        ((Handler) XrToast.c.getValue()).postDelayed(XrToast.h, 2000L);
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0014 A[PHI: r3
      0x0014: PHI (r3v1 java.lang.String) = (r3v0 java.lang.String), (r3v2 java.lang.String) binds: [B:3:0x000a, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.lang.String r3, final java.lang.String r4, final com.bytedance.android.xr.utils.toast.ToastType r5, final java.lang.Integer r6) {
        /*
            java.lang.String r0 = "content"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            if (r3 != 0) goto L14
            X.0xHu r0 = X.C1817510xHu.LIZ
            java.lang.String r3 = X.C1817510xHu.LIZIZ()
            if (r3 == 0) goto L4e
        L14:
            kotlin.Lazy r0 = com.bytedance.android.xr.business.manager.xr.RoomInfoUtils.LIZ
            X.0xDv r0 = com.bytedance.android.xr.utils.toast.ToastType.Companion
            r0.getClass()
            com.bytedance.android.xr.utils.toast.ToastType r0 = com.bytedance.android.xr.utils.toast.ToastType.TYPE_NORMAL
            r2 = 1
            if (r5 == r0) goto L24
            com.bytedance.android.xr.utils.toast.ToastType r0 = com.bytedance.android.xr.utils.toast.ToastType.TYPE_INSTANT
            if (r5 != r0) goto L4e
        L24:
            boolean r0 = com.bytedance.android.xr.utils.toast.XrToast.e
            if (r0 != 0) goto L43
            java.util.ArrayList<X.0xJW> r1 = com.bytedance.android.xr.utils.toast.XrToast.d
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 != 0) goto L43
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L42
            com.bytedance.android.xr.utils.toast.XrToast.e = r2
            com.bytedance.android.xr.utils.toast.XrToast$toast$2 r0 = new com.bytedance.android.xr.utils.toast.XrToast$toast$2
            r0.<init>()
            X.C1822620xQ9.LIZLLL(r0)
        L42:
            return
        L43:
            java.util.ArrayList<X.0xJW> r1 = com.bytedance.android.xr.utils.toast.XrToast.d
            X.0xJW r0 = new X.0xJW
            r0.<init>(r3, r4, r5)
            r1.add(r0)
            return
        L4e:
            com.bytedance.android.xr.utils.toast.XrToast$toast$1 r0 = new com.bytedance.android.xr.utils.toast.XrToast$toast$1
            r0.<init>()
            X.C1822620xQ9.LIZLLL(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.utils.toast.XrToast.LIZJ(java.lang.String, java.lang.String, com.bytedance.android.xr.utils.toast.ToastType, java.lang.Integer):void");
    }

    public static void LIZLLL(XrToast xrToast, String str, int i, ToastType type, Integer num, int i2) {
        if ((i2 & 1) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            type = ToastType.TYPE_NORMAL;
        }
        if ((i2 & 8) != 0) {
            num = null;
        }
        xrToast.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        String string = ((Context) b.getValue()).getResources().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZJ(str, string, type, num);
    }
}
