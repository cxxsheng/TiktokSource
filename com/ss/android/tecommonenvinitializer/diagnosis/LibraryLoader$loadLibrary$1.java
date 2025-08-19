package com.ss.android.tecommonenvinitializer.diagnosis;

import X.C1104704Dq;
import com.GlobalProxyLancet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final /* synthetic */ class LibraryLoader$loadLibrary$1 extends FunctionReferenceImpl implements Function1<List<? extends String>, Boolean> {
    public static final LibraryLoader$loadLibrary$1 INSTANCE = new LibraryLoader$loadLibrary$1();

    public LibraryLoader$loadLibrary$1() {
        super(1, C1104704Dq.class, "systemLoader", "systemLoader(Ljava/util/List;)Z", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(List<? extends String> list) {
        return invoke2((List<String>) list);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Boolean invoke2(List<String> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Iterator<String> it = p0.iterator();
        while (it.hasNext()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(it.next());
        }
        return Boolean.TRUE;
    }
}
