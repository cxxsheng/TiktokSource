package com.ss.android.ugc.aweme.keyword;

import X.InterfaceC1163760gHT;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.discover.model.input.KeyWordInputStatus;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SugKeywordPresenter implements InterfaceC1163760gHT, ByteXGenericLifecycleObserver {
    public final FragmentActivity a;
    public final Lazy b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final SugKeywordViewModel LJI() {
        return (SugKeywordViewModel) this.b.getValue();
    }

    @Override // X.InterfaceC1163760gHT
    public final String LIZ() {
        return String.valueOf(((LiveData) LJI().a.getValue()).getValue());
    }

    @Override // X.InterfaceC1163760gHT
    public final long LIZIZ() {
        KeyWordInputStatus keyWordInputStatus = (KeyWordInputStatus) ((LiveData) LJI().b.getValue()).getValue();
        if (keyWordInputStatus != null) {
            return keyWordInputStatus.LIZIZ();
        }
        return 0L;
    }

    @Override // X.InterfaceC1163760gHT
    public final String LJFF() {
        String strLIZ;
        KeyWordInputStatus keyWordInputStatus = (KeyWordInputStatus) ((LiveData) LJI().b.getValue()).getValue();
        if (keyWordInputStatus == null || (strLIZ = keyWordInputStatus.LIZ()) == null) {
            return "";
        }
        return strLIZ;
    }

    public SugKeywordPresenter(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 353));
    }

    @Override // X.InterfaceC1163760gHT
    public final void LIZJ(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        ((LiveData) LJI().a.getValue()).setValue(keyword);
    }

    @Override // X.InterfaceC1163760gHT
    public final void LIZLLL(long j) {
        KeyWordInputStatus keyWordInputStatus = (KeyWordInputStatus) ((LiveData) LJI().b.getValue()).getValue();
        if (keyWordInputStatus != null) {
            keyWordInputStatus.LJ(j);
        }
    }

    @Override // X.InterfaceC1163760gHT
    public final void LJ(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        KeyWordInputStatus keyWordInputStatus = (KeyWordInputStatus) ((LiveData) LJI().b.getValue()).getValue();
        if (keyWordInputStatus != null) {
            keyWordInputStatus.LIZLLL(status);
        }
    }
}
