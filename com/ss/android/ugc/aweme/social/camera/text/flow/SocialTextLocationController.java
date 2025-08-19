package com.ss.android.ugc.aweme.social.camera.text.flow;

import X.C1373670lk2;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC680210QfQ;
import X.InterfaceC683930QlQ;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class SocialTextLocationController implements InterfaceC683930QlQ, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ViewGroup a;
    public final ObjectContainer b;
    public final Lazy c;
    public final Lazy d;
    public final C680160QfL e;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    public final CreationData LIZIZ() {
        return (CreationData) this.e.getValue(this, f[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SocialTextLocationController.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC683930QlQ
    public final void LIZ() {
        Context context;
        boolean z;
        ViewGroup viewGroup = this.a;
        if (viewGroup != null && (context = viewGroup.getContext()) != null) {
            Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f082d75);
            if (drawable != null) {
                DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060095));
                View view = (View) this.c.getValue();
                if (view != null) {
                    view.setBackground(drawable);
                }
            }
            C1373670lk2.LIZLLL(this.a, new ALambdaS849S0100000_18(this, 318));
            CreationData creationDataLIZIZ = LIZIZ();
            if (creationDataLIZIZ != null && creationDataLIZIZ.getPOIModel() != null) {
                z = true;
            } else {
                z = false;
            }
            LIZJ(z);
        }
    }

    public final void LIZJ(boolean z) {
        if (z) {
            View view = (View) this.d.getValue();
            if (view != null) {
                ViewExtensionsKt.LJIIIIZZ(view);
                return;
            }
            return;
        }
        View view2 = (View) this.d.getValue();
        if (view2 == null) {
            return;
        }
        ViewExtensionsKt.makeGone(view2);
    }

    public SocialTextLocationController(ViewGroup viewGroup, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = viewGroup;
        this.b = diContainer;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, CameraPositionConfigMaxFrameSize.DEFAULT));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 767));
        this.e = C680170QfM.LIZIZ(diContainer, CreationData.class);
    }
}
