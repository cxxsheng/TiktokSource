package com.ss.android.ugc.aweme.social.camera.text.flow;

import X.C0TSO;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C748690TIi;
import X.C748720TIl;
import X.InterfaceC680210QfQ;
import X.InterfaceC683920QlP;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class SocialTextPermissionController implements InterfaceC683920QlP, InterfaceC680210QfQ {
    public static final C748720TIl j;
    public static final /* synthetic */ KProperty<Object>[] k;
    public static final int l;

    /* renamed from: m, reason: collision with root package name */
    public static final List<Integer> f12705m;
    public final ViewGroup a;
    public final ObjectContainer b;
    public final C694510R5y<C748690TIi> c;
    public final Lazy d;
    public final Lazy e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public boolean i;

    @Override // X.InterfaceC683920QlP
    public final C694510R5y LIZIZ() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    public final FragmentActivity LIZJ() {
        return (FragmentActivity) this.f.getValue(this, k[0]);
    }

    public final CreationData LIZLLL() {
        return (CreationData) this.h.getValue(this, k[2]);
    }

    public final int LJ() {
        C748690TIi c748690TIiLIZLLL = this.c.LIZLLL();
        if (c748690TIiLIZLLL != null) {
            return c748690TIiLIZLLL.LIZ;
        }
        return l;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0TIl] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SocialTextPermissionController.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SocialTextPermissionController.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SocialTextPermissionController.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        j = new Object() { // from class: X.0TIl
        };
        l = C0TSO.LIZ(false);
        f12705m = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{164, 146});
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x01ca  */
    @Override // X.InterfaceC683920QlP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            Method dump skipped, instructions count: 551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.camera.text.flow.SocialTextPermissionController.LIZ():void");
    }

    public SocialTextPermissionController(ViewGroup viewGroup, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = viewGroup;
        this.b = diContainer;
        this.c = new C694510R5y<>();
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 319));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 320));
        this.f = C680170QfM.LIZIZ(diContainer, FragmentActivity.class);
        this.g = C680170QfM.LIZIZ(diContainer, ShortVideoContext.class);
        this.h = C680170QfM.LIZIZ(diContainer, CreationData.class);
        this.i = true;
    }
}
