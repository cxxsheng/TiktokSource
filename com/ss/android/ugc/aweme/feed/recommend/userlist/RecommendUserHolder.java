package com.ss.android.ugc.aweme.feed.recommend.userlist;

import X.C1D24;
import X.C1D2C;
import X.C1D2D;
import X.C2253121D0p;
import X.InterfaceC2253341D1l;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.ugc.aweme.FriendRecommendLabelUserStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class RecommendUserHolder extends RecyclerView.ViewHolder implements InterfaceC2253341D1l<FriendRecommendLabelUserStruct> {
    public final C2253121D0p a;
    public final boolean b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final FrameLayout e;
    public final TextView f;
    public FriendRecommendLabelUserStruct g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;

    @Override // X.InterfaceC2253341D1l
    public final void LJLJJL() {
    }

    @Override // X.InterfaceC2253341D1l
    public final RecyclerView.ViewHolder LLZZJLIL() {
        return this;
    }

    @Override // X.InterfaceC2253341D1l
    public final void onAttachedToWindow() {
    }

    public final C1D2D h2() {
        return (C1D2D) this.k.getValue();
    }

    public static C1D2C i2(C2253121D0p c2253121D0p) {
        C1D2C userData;
        Object objInvoke = c2253121D0p.LJI.invoke(C1D24.class);
        if (!(objInvoke instanceof C1D24)) {
            objInvoke = null;
        }
        C1D24 c1d24 = (C1D24) objInvoke;
        if (c1d24 != null && (userData = c1d24.getUserData()) != null) {
            return userData;
        }
        throw new Exception("not register api IRecommendUserListApi");
    }

    public final void j2(String str, FriendRecommendLabelUserStruct friendRecommendLabelUserStruct) {
        C1D2C c1d2cI2 = i2(this.a);
        FamiliarRecommendMobUtils.LJIIIIZZ(c1d2cI2.LIZ, friendRecommendLabelUserStruct, null, str, c1d2cI2.LIZLLL, c1d2cI2.LIZJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01cc  */
    @Override // X.InterfaceC2253341D1l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLFFF(int r16, com.ss.ugc.aweme.FriendRecommendLabelUserStruct r17) {
        /*
            Method dump skipped, instructions count: 489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.recommend.userlist.RecommendUserHolder.LLFFF(int, java.lang.Object):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendUserHolder(View view, C2253121D0p socialTabContext, boolean z) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        this.a = socialTabContext;
        this.b = z;
        this.c = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ud__res_0x7f0a8608);
        this.d = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ib1);
        this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ob2);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.desc);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 257));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 255));
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 256));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS879S0100000_48(this, 146));
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        ViewExtensionFunctionsKt.onDebounceClick(500L, itemView, new ALambdaS932S0100000_48(this, 130));
    }
}
