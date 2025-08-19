package com.ss.android.ugc.aweme.teen.albumfeed.ui.activity;

import X.C0M1M;
import X.C1233480i5v;
import X.InterfaceC1882210yyG;
import android.os.Bundle;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes22.dex */
public final class TeenAlbumFeedNetPreload implements InterfaceC1882210yyG<Object, Unit> {
    @Override // X.InterfaceC1882230yyI
    public boolean enable(Bundle bundle) {
        return true;
    }

    @Override // X.InterfaceC1882210yyG
    public C1233480i5v getPreloadStrategy() {
        return C0M1M.LIZ();
    }

    @Override // X.InterfaceC1882210yyG
    public boolean handleException(IOException iOException) throws IOException {
        throw iOException;
    }

    @Override // X.InterfaceC1882210yyG
    public /* bridge */ /* synthetic */ Unit preload(Bundle bundle, Function1<? super Class<Object>, ? extends Object> function1) {
        preload2(bundle, function1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x011a  */
    /* renamed from: preload, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void preload2(android.os.Bundle r24, kotlin.jvm.functions.Function1<? super java.lang.Class<java.lang.Object>, ? extends java.lang.Object> r25) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.albumfeed.ui.activity.TeenAlbumFeedNetPreload.preload2(android.os.Bundle, kotlin.jvm.functions.Function1):void");
    }
}
