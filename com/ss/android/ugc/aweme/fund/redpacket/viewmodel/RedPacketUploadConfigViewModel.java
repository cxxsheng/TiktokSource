package com.ss.android.ugc.aweme.fund.redpacket.viewmodel;

import Y.AConsumerS131S0100000_44;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.fund.redpacket.api.RedPacketApi;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUploadManager;
import io.reactivex.Observable;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class RedPacketUploadConfigViewModel extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(584));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(464));

    public final void Yk1(final RedPacketUploadManager.UploadType uploadType) {
        Intrinsics.checkNotNullParameter(uploadType, "uploadType");
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.18oj
            /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
            @Override // io.reactivex.ObservableOnSubscribe
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void subscribe(io.reactivex.ObservableEmitter<com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverUploadConfig> r8) {
                /*
                    r7 = this;
                    java.lang.String r4 = "sp coverUploadConfig: "
                    java.lang.String r0 = "emitter"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverUploadConfig r1 = com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUploadManager.LIZ
                    java.lang.String r6 = "RedPacketUploadConfigViewModel"
                    if (r1 == 0) goto L37
                    com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUploadManager$UploadType r0 = r1
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                    boolean r0 = com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUploadManager.LIZ(r0, r1)
                    if (r0 != 0) goto L37
                    com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverUploadConfig r0 = com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUploadManager.LIZ
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    r8.onNext(r0)
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder
                    java.lang.String r0 = "local coverUploadConfig: "
                    r1.<init>(r0)
                    com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverUploadConfig r0 = com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUploadManager.LIZ
                    r1.append(r0)
                    java.lang.String r0 = r1.toString()
                    X.C0MRZ.LIZJ(r6, r0)
                L33:
                    r8.onComplete()
                    return
                L37:
                    X.1AYh r0 = X.C2185431AYg.LIZ()
                    com.bytedance.keva.Keva r2 = r0.LIZ
                    java.lang.String r1 = "key_cover_upload_config"
                    java.lang.String r0 = ""
                    java.lang.String r5 = r2.getString(r1, r0)
                    java.lang.String r0 = "getString(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
                    int r0 = r5.length()
                    if (r0 <= 0) goto L33
                    com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUploadManager$UploadType r3 = r1
                    com.google.gson.Gson r1 = X.C0WXH.LIZIZ()     // Catch: java.lang.Throwable -> L83
                    java.lang.Class<com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverUploadConfig> r0 = com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverUploadConfig.class
                    java.lang.Object r2 = r1.fromJson(r5, r0)     // Catch: java.lang.Throwable -> L83
                    com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverUploadConfig r2 = (com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverUploadConfig) r2     // Catch: java.lang.Throwable -> L83
                    r1 = 0
                    if (r2 == 0) goto L7f
                    boolean r0 = com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUploadManager.LIZ(r3, r2)     // Catch: java.lang.Throwable -> L83
                    r0 = r0 ^ 1
                    if (r0 == 0) goto L7f
                    com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUploadManager.LIZ = r2     // Catch: java.lang.Throwable -> L83
                    r8.onNext(r2)     // Catch: java.lang.Throwable -> L83
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L83
                    r0.<init>(r4)     // Catch: java.lang.Throwable -> L83
                    r0.append(r2)     // Catch: java.lang.Throwable -> L83
                    java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L83
                    X.C0MRZ.LIZ(r6, r0)     // Catch: java.lang.Throwable -> L83
                    kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L83
                L7f:
                    kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L83
                    goto L96
                L83:
                    r4 = move-exception
                    java.lang.String r3 = "c.s.a.u.aw.fun.red.vie1.RedPacketUploadConfigViewModel$getRedPacketUploadConfig$observable$1"
                    java.lang.String r2 = "sub1"
                    java.lang.String r1 = "java/lang/Throwable"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
                    kotlin.Result.m1866constructorimpl(r1)
                L96:
                    java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r1)
                    if (r0 == 0) goto L33
                    java.lang.String r0 = r0.getMessage()
                    if (r0 != 0) goto La8
                    java.lang.String r0 = "parse error "
                    java.lang.String r0 = r0.concat(r5)
                La8:
                    X.C0MRZ.LIZIZ(r6, r0)
                    goto L33
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C21440618oj.subscribe(io.reactivex.ObservableEmitter):void");
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        RedPacketApi.LIZ.getClass();
        Observable.concat(observableCreate, RedPacketApi.Companion.LIZ().getRedPacketCoverUploadConfig().doAfterNext(new AConsumerS131S0100000_44((Function1) AFLambdaS403S0000000_44.get$arr$(161), 50))).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).firstOrError().subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 138), 50), new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 139), 50));
    }
}
