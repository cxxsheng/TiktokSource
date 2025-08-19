package com.bytedance.android.shopping.anchorv4.nav;

import X.InterfaceC327460Clp;
import android.view.View;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ShareComponent {
    public final AnchorV4VM LIZ;
    public final View LIZIZ;
    public final ShareMeta LIZJ;
    public final String LIZLLL;
    public final IDisposableScope LJ;
    public final InterfaceC327460Clp LJFF;
    public final Integer LJI;

    /* JADX WARN: Removed duplicated region for block: B:47:0x021a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 651
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.nav.ShareComponent.LIZ():void");
    }

    public /* synthetic */ ShareComponent(AnchorV4VM anchorV4VM, View view, ShareMeta shareMeta, String str, IDisposableScope iDisposableScope, InterfaceC327460Clp interfaceC327460Clp, int i) {
        this(anchorV4VM, view, shareMeta, (i & 8) != 0 ? "top" : str, (i & 16) != 0 ? null : iDisposableScope, (i & 32) == 0 ? interfaceC327460Clp : null, (Integer) null);
    }

    public ShareComponent(AnchorV4VM anchorV4VM, View shareView, ShareMeta shareMeta, String location, IDisposableScope iDisposableScope, InterfaceC327460Clp interfaceC327460Clp, Integer num) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        Intrinsics.checkNotNullParameter(shareView, "shareView");
        Intrinsics.checkNotNullParameter(shareMeta, "shareMeta");
        Intrinsics.checkNotNullParameter(location, "location");
        this.LIZ = anchorV4VM;
        this.LIZIZ = shareView;
        this.LIZJ = shareMeta;
        this.LIZLLL = location;
        this.LJ = iDisposableScope;
        this.LJFF = interfaceC327460Clp;
        this.LJI = num;
    }
}
