package com.ss.android.ugc.aweme.music.v2;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MusicDetailListMonitor {
    public final FragmentActivity LIZ;
    public final MusicDetailFragmentData LIZIZ;
    public final ViewModelProvider LIZJ;
    public final Lazy LIZLLL;
    public long LJ;
    public int LJFF;
    public final Lazy LJI;

    public final Bundle LIZ(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("detail_id", str);
        bundle.putString("from_prop_id", this.LIZIZ.getStickerIds());
        bundle.putString("aweme_id", this.LIZIZ.getAwemeId());
        bundle.putString("enter_from", this.LIZIZ.getPreviousPage());
        return bundle;
    }

    public MusicDetailListMonitor(FragmentActivity activity, MusicDetailFragmentData pageData, ViewModelProvider viewModelProvider) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        this.LIZ = activity;
        this.LIZIZ = pageData;
        this.LIZJ = viewModelProvider;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 447));
        this.LJFF = 1;
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(424));
    }
}
