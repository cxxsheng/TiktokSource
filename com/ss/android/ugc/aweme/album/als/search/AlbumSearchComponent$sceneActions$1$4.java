package com.ss.android.ugc.aweme.album.als.search;

import android.graphics.Bitmap;
import androidx.lifecycle.LifecycleKt;
import com.GlobalProxyLancet;
import com.bytedance.ilasdk.jni.Face;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes45.dex */
public /* synthetic */ class AlbumSearchComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function2<Face, Function1<? super Bitmap, ? extends Unit>, Unit> {
    public AlbumSearchComponent$sceneActions$1$4(Object obj) {
        super(2, obj, AlbumSearchComponent.class, "bindFaceBitmap", "bindFaceBitmap(Lcom/bytedance/ilasdk/jni/Face;Lkotlin/jvm/functions/Function1;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Face face, Function1<? super Bitmap, ? extends Unit> function1) {
        invoke2(face, (Function1<? super Bitmap, Unit>) function1);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Face p0, Function1<? super Bitmap, Unit> p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        AlbumSearchComponent albumSearchComponent = (AlbumSearchComponent) this.receiver;
        BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(albumSearchComponent.getLifecycle()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AlbumSearchComponent$bindFaceBitmap$1(albumSearchComponent, p0, p1, null), 2, null);
    }
}
