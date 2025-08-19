package com.ss.android.ugc.aweme.sticker.channel;

import X.AbstractC533090Koi;
import X.InterfaceC690560Qw7;
import X.InterfaceC700130RRo;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EffectAsyncTaskResolver extends AbstractC533090Koi {
    public final ObjectContainer b;
    public final AppCompatActivity c;
    public final InterfaceC700130RRo d;
    public final ShortVideoContext e;
    public final Lazy f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0030 A[PHI: r7
      0x0030: PHI (r7v3 java.lang.String) = (r7v0 java.lang.String), (r7v4 java.lang.String) binds: [B:11:0x002e, B:9:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC8174031d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r11, int r12, org.json.JSONObject r13, com.ss.android.ugc.effectmanager.effect.model.Effect r14) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.channel.EffectAsyncTaskResolver.LIZ(java.lang.String, int, org.json.JSONObject, com.ss.android.ugc.effectmanager.effect.model.Effect):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectAsyncTaskResolver(ObjectContainer objectContainer, InterfaceC690560Qw7 cameraApiComponent, AppCompatActivity activity, InterfaceC700130RRo stickerDataManager, ShortVideoContext shortVideoContext) {
        super(cameraApiComponent);
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.b = objectContainer;
        this.c = activity;
        this.d = stickerDataManager;
        this.e = shortVideoContext;
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(459));
    }
}
