package com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit;

import X.C1373670lk2;
import X.C1897560zN1;
import X.C1897960zNf;
import X.C1898110zNu;
import X.C1898120zNv;
import X.C1898140zNx;
import X.C1EKQ;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC680210QfQ;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.VideoChapterManager;
import com.ss.ugc.aweme.creative.ChapterDetail;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class ChapterListScene extends UIScene<C1898110zNu, C1898120zNv> implements InterfaceC680210QfQ {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f12427m;
    public final ObjectContainer a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public View f;
    public TextView g;
    public View h;
    public View i;
    public final C680150QfK j;
    public C1898140zNx k;
    public int l;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final RecyclerView LLJJIJIIJIL() {
        return (RecyclerView) this.e.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChapterListScene.class, "chapterManager", "getChapterManager()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoChapterManager;", 0);
        Reflection.property1(propertyReference1Impl);
        f12427m = new KProperty[]{propertyReference1Impl};
    }

    public ChapterListScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 404));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 405));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 841));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 840));
        this.j = C680170QfM.LIZ(diContainer, VideoChapterManager.class);
        this.l = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewInflate = LayoutInflater.from(getSceneContext()).inflate(R.layout.__res_0x7f0d1f05, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.f = viewInflate;
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.p9);
        View view2 = this.f;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.p__res_0x7f0a02f0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view3 = this.f;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.p_);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        RecyclerView recyclerViewLLJJIJIIJIL = LLJJIJIIJIL();
        if (recyclerViewLLJJIJIIJIL != null) {
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            SmoothToCenterLinearLayoutManager smoothToCenterLinearLayoutManager = new SmoothToCenterLinearLayoutManager(activity);
            smoothToCenterLinearLayoutManager.setOrientation(1);
            recyclerViewLLJJIJIIJIL.setLayoutManager(smoothToCenterLinearLayoutManager);
        }
        RecyclerView recyclerViewLLJJIJIIJIL2 = LLJJIJIIJIL();
        if (recyclerViewLLJJIJIIJIL2 != null) {
            List<ChapterDetail> list = ((VideoChapterManager) this.j.getValue(this, f12427m[0])).g;
            Intrinsics.checkNotNullParameter(list, "<this>");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = ((ArrayList) list).iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                arrayList.add(new C1897960zNf((ChapterDetail) next, false));
                i = i2;
            }
            C1898140zNx c1898140zNx = new C1898140zNx(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList), getUiActions());
            this.k = c1898140zNx;
            recyclerViewLLJJIJIIJIL2.setAdapter(new C1EKQ(c1898140zNx));
        }
        RecyclerView recyclerViewLLJJIJIIJIL3 = LLJJIJIIJIL();
        if (recyclerViewLLJJIJIIJIL3 != null) {
            recyclerViewLLJJIJIIJIL3.setItemAnimator(null);
        }
        Object value = this.c.getValue();
        if (value != null) {
            C1897560zN1.LIZ(value);
        }
        View view4 = (View) this.b.getValue();
        if (view4 != null) {
            C1897560zN1.LIZ(view4);
            C1373670lk2.LIZLLL(view4, new ALambdaS868S0100000_37(this, 406));
        }
        View view5 = this.h;
        if (view5 != null) {
            C1373670lk2.LIZLLL(view5, new ALambdaS868S0100000_37(this, 407));
        }
        View view6 = this.i;
        if (view6 != null) {
            C1373670lk2.LIZLLL(view6, new ALambdaS868S0100000_37(this, 408));
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterListScene$initState$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1898110zNu) obj).LIZ);
            }
        }, null, new ALambdaS920S0100000_36(this, 474), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterListScene$initState$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1898110zNu) obj).LJII;
            }
        }, null, new ALambdaS921S0100000_37(this, 477), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterListScene$initState$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1898110zNu) obj).LIZIZ;
            }
        }, null, new ALambdaS920S0100000_36(this, 475), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterListScene$initState$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1898110zNu) obj).LIZJ;
            }
        }, null, new ALambdaS921S0100000_37(this, 478), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterListScene$initState$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1898110zNu) obj).LIZLLL;
            }
        }, null, new ALambdaS921S0100000_37(this, 473), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterListScene$initState$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1898110zNu) obj).LJ;
            }
        }, null, new ALambdaS921S0100000_37(this, 474), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterListScene$initState$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1898110zNu) obj).LJFF;
            }
        }, null, new ALambdaS921S0100000_37(this, 475), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterListScene$initState$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1898110zNu) obj).LJI;
            }
        }, null, new ALambdaS921S0100000_37(this, 476), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1f08, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
