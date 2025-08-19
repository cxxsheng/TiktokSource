package com.ss.android.ugc.aweme.feed.component;

import X.C03IG;
import X.InterfaceC1671830tUw;
import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes28.dex */
public final /* synthetic */ class BlackDetectorSlideComponent$beginCheckSurfaceBitmap$1 extends FunctionReferenceImpl implements Function1<Bitmap, Unit> {
    public BlackDetectorSlideComponent$beginCheckSurfaceBitmap$1(Object obj) {
        super(1, obj, BlackDetectorSlideComponent.class, "blackDetectorBitmap", "blackDetectorBitmap(Landroid/graphics/Bitmap;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
        invoke2(bitmap);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Bitmap bitmap) {
        Object objInvoke;
        this.receiver.getClass();
        if (bitmap != null) {
            bitmap.getWidth();
            bitmap.getHeight();
        }
        try {
            Function0<Object> function0 = C03IG.LIZ.get(InterfaceC1671830tUw.class);
            if (function0 != null) {
                objInvoke = function0.invoke();
            } else {
                objInvoke = null;
            }
            if (!(objInvoke instanceof InterfaceC1671830tUw)) {
                objInvoke = null;
            }
            InterfaceC1671830tUw interfaceC1671830tUw = (InterfaceC1671830tUw) objInvoke;
            if (interfaceC1671830tUw != null) {
                interfaceC1671830tUw.checkBlackBitmap(bitmap, 1);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.com3.BlackDetectorSlideComponent", "blackDetectorBitmap", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
