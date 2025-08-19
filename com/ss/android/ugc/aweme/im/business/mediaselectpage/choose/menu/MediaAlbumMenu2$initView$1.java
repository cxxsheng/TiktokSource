package com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.menu;

import X.C567100M5x;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final /* synthetic */ class MediaAlbumMenu2$initView$1 extends FunctionReferenceImpl implements Function1<MediaAlbum2, Unit> {
    public MediaAlbumMenu2$initView$1(Object obj) {
        super(1, obj, C567100M5x.class, "openAlbum", "openAlbum(Lcom/ss/android/ugc/aweme/im/business/mediaselectpage/choose/model/MediaAlbum2;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(MediaAlbum2 mediaAlbum2) {
        invoke2(mediaAlbum2);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(MediaAlbum2 p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((C567100M5x) this.receiver).LIZ(false, p0);
    }
}
