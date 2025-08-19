package com.ss.android.ugc.aweme.shortvideo.creation_jumper;

import X.C0GL0;
import X.C0GL4;
import X.C0GM9;
import X.C0GMA;
import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes2.dex */
public final class AIGCUgcFusionToEditPageJumper extends C0GL4<Unit> {
    public static final C0GM9 LJFF = new C0GM9();
    public final C0GMA LIZIZ;
    public final CoroutineScope LIZJ;
    public final Context LIZLLL;
    public final ShortVideoContext LJ;

    public final void LIZIZ() {
        if (this.LJ == null || !(this.LIZLLL instanceof Activity)) {
            return;
        }
        if (!NetworkStateManager.getInstance().LIZ()) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, this.LIZLLL);
        } else {
            CompositeDisposable compositeDisposable = new CompositeDisposable();
            BuildersKt__Builders_commonKt.launch$default(this.LIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AIGCUgcFusionToEditPageJumper$jump$1(this, compositeDisposable, null), 2, null).invokeOnCompletion(new ALambdaS893S0100000_9(compositeDisposable, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToEditPageJumper(C0GL0 commonData, C0GMA bizData) {
        super(commonData);
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        Intrinsics.checkNotNullParameter(bizData, "bizData");
        this.LIZIZ = bizData;
        this.LIZJ = bizData.LIZ;
        this.LIZLLL = commonData.LIZ;
        this.LJ = commonData.LIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c1 A[Catch: all -> 0x0175, TryCatch #0 {all -> 0x0175, blocks: (B:48:0x00ba, B:49:0x00bd, B:51:0x00c1, B:61:0x00ed, B:63:0x0102, B:70:0x0115, B:72:0x011b, B:73:0x015e, B:69:0x010e, B:59:0x00e8, B:60:0x00eb, B:17:0x0042, B:19:0x004c, B:27:0x0063, B:28:0x0069, B:30:0x0071, B:32:0x007b, B:34:0x0081, B:36:0x0087, B:37:0x008b, B:39:0x0091, B:41:0x00a6, B:42:0x00a8, B:53:0x00c8, B:55:0x00d2, B:56:0x00d8, B:26:0x005a), top: B:80:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0102 A[Catch: all -> 0x0175, TryCatch #0 {all -> 0x0175, blocks: (B:48:0x00ba, B:49:0x00bd, B:51:0x00c1, B:61:0x00ed, B:63:0x0102, B:70:0x0115, B:72:0x011b, B:73:0x015e, B:69:0x010e, B:59:0x00e8, B:60:0x00eb, B:17:0x0042, B:19:0x004c, B:27:0x0063, B:28:0x0069, B:30:0x0071, B:32:0x007b, B:34:0x0081, B:36:0x0087, B:37:0x008b, B:39:0x0091, B:41:0x00a6, B:42:0x00a8, B:53:0x00c8, B:55:0x00d2, B:56:0x00d8, B:26:0x005a), top: B:80:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010e A[Catch: all -> 0x0175, TryCatch #0 {all -> 0x0175, blocks: (B:48:0x00ba, B:49:0x00bd, B:51:0x00c1, B:61:0x00ed, B:63:0x0102, B:70:0x0115, B:72:0x011b, B:73:0x015e, B:69:0x010e, B:59:0x00e8, B:60:0x00eb, B:17:0x0042, B:19:0x004c, B:27:0x0063, B:28:0x0069, B:30:0x0071, B:32:0x007b, B:34:0x0081, B:36:0x0087, B:37:0x008b, B:39:0x0091, B:41:0x00a6, B:42:0x00a8, B:53:0x00c8, B:55:0x00d2, B:56:0x00d8, B:26:0x005a), top: B:80:0x001f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.lang.String r12, kotlin.coroutines.Continuation<? super java.lang.String> r13) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCUgcFusionToEditPageJumper.LIZ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
