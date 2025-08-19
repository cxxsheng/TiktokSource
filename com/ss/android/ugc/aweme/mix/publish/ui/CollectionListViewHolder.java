package com.ss.android.ugc.aweme.mix.publish.ui;

import X.C20840716aA;
import X.InterfaceC20843616ad;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mix.publish.AddCompilationViewModel;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CollectionListViewHolder extends RecyclerView.ViewHolder {
    public static boolean n;
    public final View a;
    public final Fragment b;
    public final InterfaceC20843616ad c;
    public final String d;
    public final Aweme e;
    public final boolean f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11300m;

    public final LottieAnimationView h2() {
        return (LottieAnimationView) this.l.getValue();
    }

    public final AddCompilationViewModel i2() {
        return (AddCompilationViewModel) this.f11300m.getValue();
    }

    public final void j2(String str) {
        String aid;
        String str2 = this.d;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("toast_content", str);
        Aweme aweme = this.e;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            str3 = aid;
        }
        linkedHashMap.put("group_id", str3);
        C20840716aA.LIZIZ(str2, linkedHashMap, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionListViewHolder(View root, Fragment fragment, InterfaceC20843616ad interfaceC20843616ad, String str, Aweme aweme, boolean z) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = root;
        this.b = fragment;
        this.c = interfaceC20843616ad;
        this.d = str;
        this.e = aweme;
        this.f = z;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 410));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 409));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 411));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 407));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 408));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 406));
        this.f11300m = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 412));
    }
}
