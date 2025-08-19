package com.ss.android.ugc.aweme.profile.adapter;

import X.C0X7S;
import X.C19270310Kk;
import Y.ACListenerS21S0300000_20;
import Y.AConsumerS107S0100000_20;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.favorites.impl.FavoritesServiceImpl;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS196S1100000_20;
import kotlin.jvm.internal.ALambdaS48S0100100_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes14.dex */
public final class CollectionTabFolderCoverViewHolder extends RecyclerView.ViewHolder {
    public Disposable a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public int e;
    public int f;
    public String g;
    public RecyclerView.Adapter<?> h;
    public final boolean i;

    public final void h2() {
        Disposable disposable;
        Disposable disposable2 = this.a;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.a) != null) {
            disposable.dispose();
        }
        this.a = C19270310Kk.LIZIZ.LJIIZILJ(1, 0L, null, null, null).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS48S0100100_20(this, SystemClock.elapsedRealtime(), 3), 48), new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 268), 48));
    }

    @Subscribe
    public final void onColFolderChange(C0X7S event) {
        Intrinsics.checkNotNullParameter(event, "event");
        h2();
    }

    public final void i2(String str) {
        ALambdaS196S1100000_20 aLambdaS196S1100000_20 = new ALambdaS196S1100000_20(this, str, 10);
        if (!Intrinsics.areEqual(this.g, str)) {
            aLambdaS196S1100000_20.invoke();
            this.g = str;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionTabFolderCoverViewHolder(ViewGroup parent) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2a48, parent, false));
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 592));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 593));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 594));
        this.f = -1;
        this.g = "";
        this.i = FavoritesServiceImpl.LIZ().LIZJ();
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS21S0300000_20(itemView, this, parent, 27));
    }
}
