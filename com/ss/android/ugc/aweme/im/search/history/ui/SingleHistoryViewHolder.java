package com.ss.android.ugc.aweme.im.search.history.ui;

import X.C0FF8;
import X.C1857200yJv;
import X.C1857220yJx;
import X.C1857350yKA;
import X.InterfaceC1721510un4;
import android.view.View;
import com.ss.android.ugc.aweme.im.abtest.ImSearchColorRing;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.search.ui.ImSearchViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS50S2100000_36;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS87S1000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SingleHistoryViewHolder extends AbsHistoryViewHolder {
    public final Lazy f;
    public InterfaceC1721510un4 g;
    public C1857200yJv h;

    @Override // com.ss.android.ugc.aweme.im.search.history.ui.AbsHistoryViewHolder
    public final void l2() {
        String strLJI;
        C1857200yJv c1857200yJv = this.h;
        if (c1857200yJv != null && c1857200yJv.LJII == ((ImSearchViewModel) this.f.getValue()).f10885m) {
            return;
        }
        C1857200yJv c1857200yJv2 = this.h;
        if (c1857200yJv2 != null) {
            c1857200yJv2.LJII = ((ImSearchViewModel) this.f.getValue()).f10885m;
        }
        if (!ImSearchColorRing.LIZLLL) {
            return;
        }
        C1857200yJv c1857200yJv3 = this.h;
        String strLJFF = null;
        if (c1857200yJv3 != null) {
            strLJI = c1857200yJv3.LJI();
        } else {
            strLJI = null;
        }
        C1857200yJv c1857200yJv4 = this.h;
        if (c1857200yJv4 != null) {
            strLJFF = c1857200yJv4.LJFF();
        }
        if (strLJI == null) {
            return;
        }
        C1857350yKA.LIZ.getClass();
        if (!C1857350yKA.LIZIZ(strLJI)) {
            return;
        }
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = strLJI;
        userRequestParam.LIZIZ = strLJFF;
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "SearchResultContactVH-bindConversation-2";
        IMUserRepository.LJIILJJIL(userRequestParam2, new ALambdaS87S1000000_36(strLJI, 3));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleHistoryViewHolder(View itemView, C1857220yJx adapter) {
        super(itemView, adapter);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(itemView, 595));
    }

    public final void m2(String str, String str2, C1857200yJv data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.h = data;
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = str;
        userRequestParam.LIZIZ = str2;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "SingleHistoryViewHolder-bind";
        IMUserRepository.LJIILJJIL(userRequestParam2, new ALambdaS50S2100000_36(this, str2, str, 2));
    }
}
