package com.ss.android.ugc.aweme.album.als.search;

import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModelKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public /* synthetic */ class AlbumSearchEntranceComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public AlbumSearchEntranceComponent$sceneActions$1$3(Object obj) {
        super(1, obj, AlbumSearchEntranceComponent.class, "goSearchPageWithTag", "goSearchPageWithTag(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str) {
        AlbumSearchEntranceComponent albumSearchEntranceComponent = (AlbumSearchEntranceComponent) this.receiver;
        if (AlbumSearchTagModelKt.LIZ(albumSearchEntranceComponent.u0().LIZ.invoke().g5) && str != null && !StringsKt__StringsKt.isBlank(str)) {
            AlbumSearchEntranceComponent.s0(albumSearchEntranceComponent, str, null, 2);
        } else {
            AlbumSearchEntranceComponent.s0(albumSearchEntranceComponent, null, null, 3);
        }
    }
}
