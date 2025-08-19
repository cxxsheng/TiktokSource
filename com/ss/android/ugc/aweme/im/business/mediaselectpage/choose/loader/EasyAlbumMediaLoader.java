package com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader;

import X.C0M1J;
import X.C0M7B;
import X.C459910Hty;
import X.C560550Lru;
import X.C567250M6m;
import X.InterfaceC567260M6n;
import android.database.Cursor;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.IMExtKt$tryCatch$1;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class EasyAlbumMediaLoader implements C0M1J {
    public final MediaChooseViewModel2 a;
    public final FragmentActivity b;
    public C0M7B c;
    public volatile boolean d;
    public int e;
    public boolean f;
    public Uri g;

    public final void LIZIZ() {
        int i;
        if (this.a == null || this.b == null) {
            return;
        }
        int i2 = this.e;
        if (i2 > 0) {
            i = MediaAlbum2.k;
        } else {
            i = 0;
        }
        MediaAlbum2 mediaAlbum2 = new MediaAlbum2(i, MediaAlbum2.h, null, MediaAlbum2.i, 0L);
        mediaAlbum2.g = i2;
        LIZ(this.b, this.a, mediaAlbum2, false);
    }

    public final void LIZJ() {
        NextLiveData<Boolean> nextLiveData;
        boolean zBooleanValue;
        IMExtKt.LJIJJLI(new ALambdaS844S0100000_13(this, 461), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                Exception e = exc;
                Intrinsics.checkNotNullParameter(e, "e");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return Unit.INSTANCE;
            }
        });
        MediaChooseViewModel2 mediaChooseViewModel2 = this.a;
        if (mediaChooseViewModel2 != null && (nextLiveData = mediaChooseViewModel2.q) != null) {
            Boolean value = nextLiveData.getValue();
            if (value != null) {
                zBooleanValue = value.booleanValue();
            } else {
                zBooleanValue = false;
            }
            nextLiveData.setValue(Boolean.valueOf(!zBooleanValue));
        }
        MediaChooseViewModel2 mediaChooseViewModel22 = this.a;
        if (mediaChooseViewModel22 != null) {
            mediaChooseViewModel22.Al1();
        }
        LIZIZ();
    }

    @Override // X.C0M1J
    public final void sg(Uri uri) {
        NextLiveData<List<MediaModel>> nextLiveDataUl1;
        this.g = uri;
        MediaChooseViewModel2 mediaChooseViewModel2 = this.a;
        if (mediaChooseViewModel2 != null && (nextLiveDataUl1 = mediaChooseViewModel2.ul1()) != null) {
            nextLiveDataUl1.setValue(new ArrayList());
        }
        if (C459910Hty.LIZ()) {
            LIZJ();
        } else {
            this.f = true;
        }
    }

    public EasyAlbumMediaLoader(Fragment fragment, MediaChooseViewModel2 mediaChooseViewModel2) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.e = 1000;
        FragmentActivity activity = fragment.getActivity();
        this.b = activity;
        if (mediaChooseViewModel2 == null) {
            if (activity == null) {
                mediaChooseViewModel2 = null;
            } else {
                int i = MediaChooseViewModel2.z;
                mediaChooseViewModel2 = C560550Lru.LIZ(fragment);
            }
        }
        this.a = mediaChooseViewModel2;
    }

    public final void LIZ(FragmentActivity fragmentActivity, MediaChooseViewModel2 mediaChooseViewModel2, MediaAlbum2 mediaAlbum2, final boolean z) {
        int i;
        if (z) {
            i = 5;
        } else {
            i = 2;
        }
        final C567250M6m c567250M6m = new C567250M6m(mediaChooseViewModel2, i);
        c567250M6m.LJFF(fragmentActivity, new InterfaceC567260M6n() { // from class: X.0M74
            @Override // X.InterfaceC567260M6n
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC567260M6n
            public final void LIZ(Cursor cursor) {
                C0M7B c0m7b;
                if (z) {
                    if (this.d && (c0m7b = this.c) != null) {
                        c0m7b.LIZ(cursor);
                    }
                } else {
                    this.d = false;
                    C0M7B c0m7b2 = this.c;
                    if (c0m7b2 != null) {
                        c0m7b2.LIZ(cursor);
                    }
                }
                c567250M6m.LJI();
            }
        });
        c567250M6m.LJ(mediaAlbum2, mediaChooseViewModel2.f);
    }
}
