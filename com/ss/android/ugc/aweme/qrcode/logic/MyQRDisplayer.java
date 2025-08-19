package com.ss.android.ugc.aweme.qrcode.logic;

import X.C1295660jiD;
import X.C395630FWk;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes54.dex */
public final class MyQRDisplayer {
    public final FragmentActivity LIZ;
    public final boolean LIZIZ;
    public String LIZJ;
    public final String LIZLLL;

    public static void LIZIZ(int i, Exception exc) {
        C1295660jiD c1295660jiD = new C1295660jiD("awe_qrcode_img_load_result", i);
        c1295660jiD.LIZJ.addValuePair("type", TrackLoadSettingsAtom.TYPE);
        c1295660jiD.LIZ(exc);
        c1295660jiD.LIZIZ();
    }

    public final void LIZ(ImageView imageView, UrlModel urlModel, String cacheScene) {
        Intrinsics.checkNotNullParameter(cacheScene, "cacheScene");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new MyQRDisplayer$display$1(this, imageView, urlModel, cacheScene, null), 2, null);
    }

    public MyQRDisplayer(FragmentActivity fragmentActivity, String from, boolean z) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = fragmentActivity;
        this.LIZIZ = z;
        this.LIZJ = "";
        StringBuilder sb = StringBuilderCache.get();
        sb.append("qr_display_");
        sb.append(from);
        this.LIZLLL = StringBuilderCache.release(sb);
    }

    public final Object LIZJ(ImageView imageView, UrlModel urlModel, String str, Continuation<? super Unit> continuation) {
        if (imageView != null && urlModel != null) {
            if (Intrinsics.areEqual(this.LIZJ, urlModel.getUri())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZLLL);
                sb.append(", skip because imageView loaded uri=");
                sb.append(this.LIZJ);
                RelationLog.i("qr_log", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZLLL);
            sb2.append(", ");
            sb2.append(C395630FWk.LIZ(urlModel));
            RelationLog.i("qr_log", StringBuilderCache.release(sb2));
            Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new MyQRDisplayer$suspendDisplay$2(this, urlModel, str, imageView, null), continuation);
            if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objWithContext;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
