package com.ss.android.ugc.aweme.album.als.search;

import X.C0M8Y;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes6.dex */
public /* synthetic */ class AlbumSearchComponent$sceneDependency$1$5 extends FunctionReferenceImpl implements Function0<Integer> {
    public AlbumSearchComponent$sceneDependency$1$5(Object obj) {
        super(0, obj, AlbumSearchComponent.class, "toMediaType", "toMediaType()I", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        int i = C0M8Y.LIZ[((AlbumSearchComponent) this.receiver).c.ordinal()];
        int i2 = 2;
        if (i != 1) {
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i2 = 1;
            }
        }
        return Integer.valueOf(i2);
    }
}
