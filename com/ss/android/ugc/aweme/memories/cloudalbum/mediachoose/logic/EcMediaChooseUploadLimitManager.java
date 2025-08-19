package com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.logic;

import X.C0GRD;
import X.C0LWV;
import X.C0M9E;
import X.InterfaceC547080LQx;
import X.InterfaceC568000M9j;
import android.net.Uri;
import com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.EcMediaChooseActivity;
import com.ss.android.ugc.aweme.memories.cloudalbum.settings.CloudAlbumConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class EcMediaChooseUploadLimitManager implements InterfaceC547080LQx<InterfaceC568000M9j> {
    public final /* synthetic */ C0LWV a;
    public final EcMediaChooseActivity b;
    public final CloudAlbumConfig c;
    public final int d;
    public final long e;
    public long f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    @Override // X.InterfaceC547080LQx
    public String R91(InterfaceC568000M9j interfaceC568000M9j) {
        InterfaceC568000M9j data = interfaceC568000M9j;
        Intrinsics.checkNotNullParameter(data, "data");
        return this.a.R91(data);
    }

    @Override // X.InterfaceC547080LQx
    public Uri Nq0(InterfaceC568000M9j interfaceC568000M9j) {
        InterfaceC568000M9j data = interfaceC568000M9j;
        Intrinsics.checkNotNullParameter(data, "data");
        this.a.getClass();
        return data.getUri();
    }

    @Override // X.InterfaceC547080LQx
    public String n71(InterfaceC568000M9j interfaceC568000M9j) {
        InterfaceC568000M9j data = interfaceC568000M9j;
        Intrinsics.checkNotNullParameter(data, "data");
        this.a.getClass();
        return data.getPath();
    }

    @Override // X.InterfaceC547080LQx
    public boolean nz0(InterfaceC568000M9j interfaceC568000M9j) {
        InterfaceC568000M9j data = interfaceC568000M9j;
        Intrinsics.checkNotNullParameter(data, "data");
        this.a.getClass();
        return C0M9E.LIZLLL(data);
    }

    @Override // X.InterfaceC547080LQx
    public C0GRD us0(InterfaceC568000M9j interfaceC568000M9j) {
        InterfaceC568000M9j data = interfaceC568000M9j;
        Intrinsics.checkNotNullParameter(data, "data");
        this.a.getClass();
        return data.getSourceType();
    }

    public EcMediaChooseUploadLimitManager(EcMediaChooseActivity mediaChooseActivity, CloudAlbumConfig uploadConfig) {
        Intrinsics.checkNotNullParameter(mediaChooseActivity, "mediaChooseActivity");
        Intrinsics.checkNotNullParameter(uploadConfig, "uploadConfig");
        this.a = InterfaceC547080LQx.LLLLIL;
        this.b = mediaChooseActivity;
        this.c = uploadConfig;
        this.d = uploadConfig.getMaxUploadCount();
        long j = 1024;
        this.e = uploadConfig.getMaxStorage() * j * j;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 608));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 609));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 610));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 606));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 607));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 611));
    }
}
