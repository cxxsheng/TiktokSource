package com.ss.android.ugc.aweme.openplatform.share.handler.media;

import X.C0LDA;
import X.C0LDK;
import X.C0LFF;
import X.C0LG1;
import X.C535900KtF;
import X.C543730LEa;
import X.InterfaceC544290LGe;
import X.InterfaceC544500LGz;
import Y.AFunctionS445S0100000_12;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.openplatform.share.Utils;
import com.ss.android.ugc.aweme.openplatform.share.handler.ShareHandlerImpl;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.Single;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.operators.flowable.FlowableTake;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS419S0000000_6;
import kotlin.jvm.internal.ALambdaS25S0500000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes5.dex */
public final class ShareImageHandler implements C0LDA {
    public static final /* synthetic */ int LIZIZ = 0;
    public final C0LDA LIZ;

    @Override // X.C0LDA
    public final Single<Boolean> LIZ(ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        return this.LIZ.LIZ(wrap);
    }

    @Override // X.C0LDA
    public final Single<ShareDataWrapService> LIZIZ(ShareDataWrapService wrap, InterfaceC544500LGz interfaceC544500LGz) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        return this.LIZ.LIZIZ(wrap, interfaceC544500LGz);
    }

    @Override // X.C0LDA
    public final void LIZJ(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        this.LIZ.LIZJ(shareData);
    }

    @Override // X.C0LDA
    public final boolean LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // X.C0LDA
    public final Single<C543730LEa> LJI(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        return this.LIZ.LJI(shareData);
    }

    @Override // X.C0LDA
    public final boolean LJII(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        return this.LIZ.LJII(shareData);
    }

    @Override // X.C0LDA
    public final boolean LJIIIIZZ(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        return this.LIZ.LJIIIIZZ(shareData);
    }

    @Override // X.C0LDA
    public final void LJIIIZ(int i, VideoComposer videoComposer, ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        this.LIZ.LJIIIZ(i, videoComposer, wrap);
    }

    @Override // X.C0LDA
    public final boolean LJIIJ() {
        return this.LIZ.LJIIJ();
    }

    @Override // X.C0LDA
    public final void LJIIJJI(Bundle extra, C0LFF shareData) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        this.LIZ.LJIIJJI(extra, shareData);
    }

    @Override // X.C0LDA
    public final Single<ShareDataWrapService> LJIIL(ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        return this.LIZ.LJIIL(wrap);
    }

    @Override // X.C0LDA
    public final void LJIILJJIL(int i, Creation creation, ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(creation, "creation");
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        this.LIZ.LJIILJJIL(i, creation, wrap);
    }

    @Override // X.C0LDA
    public final C0LG1 LJIILLIIL(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        return this.LIZ.LJIILLIIL(shareData);
    }

    @Override // X.C0LDA
    public final Single<ShareDataWrapService> LJIIZILJ(ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        return this.LIZ.LJIIZILJ(wrap);
    }

    public ShareImageHandler(ShareHandlerImpl delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZ = delegate;
    }

    @Override // X.C0LDA
    public final Single<Boolean> LJIILIIL(ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        if (wrap.LIZIZ(wrap)) {
            List<String> list = Utils.LIZ;
            C0LFF c0lff = wrap.LIZIZ;
            return Utils.LJ(c0lff.LJFF & 255, c0lff.LIZ, wrap.LJI());
        }
        return this.LIZ.LJIILIIL(wrap);
    }

    @Override // X.C0LDA
    public final Single<ShareDataWrapService> LJ(final ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        final C0LFF c0lff = wrap.LIZIZ;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.LongRef longRef = new Ref.LongRef();
        FlowableTake flowableTakeLJJIJLIJ = Flowable.LJI(new InterfaceC544290LGe() { // from class: X.0LF3
            /* JADX WARN: Removed duplicated region for block: B:32:0x009d  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x006e A[SYNTHETIC] */
            @Override // X.InterfaceC544290LGe
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(io.reactivex.FlowableEmitter<java.lang.Boolean> r19) {
                /*
                    r18 = this;
                    java.lang.String r0 = "emitter"
                    r8 = r19
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    r1 = r18
                    X.0LFF r7 = r1
                    java.util.List<android.net.Uri> r0 = r7.LJIIIIZZ
                    com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService r6 = r5
                    kotlin.jvm.internal.Ref$BooleanRef r5 = r2
                    kotlin.jvm.internal.Ref$IntRef r4 = r3
                    kotlin.jvm.internal.Ref$LongRef r3 = r4
                    java.util.ArrayList r0 = (java.util.ArrayList) r0
                    java.util.Iterator r17 = r0.iterator()
                    r10 = 0
                L1c:
                    boolean r0 = r17.hasNext()
                    if (r0 == 0) goto Ldf
                    java.lang.Object r9 = r17.next()
                    int r16 = r10 + 1
                    if (r10 >= 0) goto L2d
                    kotlin.collections.CollectionsKt.throwIndexOverflow()
                L2d:
                    android.net.Uri r9 = (android.net.Uri) r9
                    boolean r0 = r8.isCancelled()
                    if (r0 == 0) goto L36
                    return
                L36:
                    boolean r0 = r6.LIZ()
                    r13 = 1
                    if (r0 == 0) goto L98
                    long r14 = java.lang.System.currentTimeMillis()
                    X.0LDP r2 = r6.LIZLLL(r9)
                    r5.element = r13
                    if (r2 == 0) goto L5d
                    boolean r0 = r2.LIZJ
                    if (r0 != r13) goto L5d
                    int r0 = r4.element
                    int r0 = r0 + 1
                    r4.element = r0
                    long r0 = r3.element
                    long r11 = java.lang.System.currentTimeMillis()
                    long r11 = r11 - r14
                    long r0 = r0 + r11
                    r3.element = r0
                L5d:
                    if (r2 == 0) goto L96
                    java.lang.String r11 = r2.LIZ
                L61:
                    if (r11 == 0) goto L6a
                    int r0 = r11.length()
                    if (r0 == 0) goto L6a
                    r13 = 0
                L6a:
                    java.lang.String r2 = "SHARE_ShareImageHandler"
                    if (r13 == 0) goto L9d
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "convertUriToPath fail, path=null uri="
                    r1.append(r0)
                    r1.append(r9)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    X.C535900KtF.LJ(r2, r0)
                    r0 = 20017(0x4e31, float:2.805E-41)
                    r7.LJJIL = r0
                    io.reactivex.FlowableEmitter r2 = X.C0LF4.LIZ(r8)
                    if (r2 == 0) goto L95
                    com.ss.android.ugc.aweme.openplatform.share.ShareException r1 = new com.ss.android.ugc.aweme.openplatform.share.ShareException
                    r0 = 11
                    r1.<init>(r0, r7)
                    r2.onError(r1)
                L95:
                    return
                L96:
                    r11 = 0
                    goto L6a
                L98:
                    java.lang.String r11 = r6.LIZJ(r9)
                    goto L61
                L9d:
                    boolean r0 = X.C0LDK.LIZ(r6, r11)
                    if (r0 == 0) goto Lba
                    java.util.List r2 = r7.LJ()
                    X.0LF9 r1 = new X.0LF9
                    java.lang.String r0 = "image"
                    r1.<init>(r10, r9, r0, r11)
                    r2.add(r1)
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    r8.onNext(r0)
                Lb6:
                    r10 = r16
                    goto L1c
                Lba:
                    java.lang.String r0 = "image size not match rule"
                    X.C535900KtF.LJ(r2, r0)
                    r0 = 20008(0x4e28, float:2.8037E-41)
                    r7.LJJIL = r0
                    androidx.fragment.app.FragmentActivity r1 = r7.LIZ
                    r0 = 2131846487(0x7f116557, float:1.9326425E38)
                    java.lang.String r0 = r1.getString(r0)
                    r7.LJJIZ = r0
                    io.reactivex.FlowableEmitter r2 = X.C0LF4.LIZ(r8)
                    if (r2 == 0) goto Lb6
                    com.ss.android.ugc.aweme.openplatform.share.ShareException r1 = new com.ss.android.ugc.aweme.openplatform.share.ShareException
                    r0 = 12
                    r1.<init>(r0, r7)
                    r2.onError(r1)
                    goto Lb6
                Ldf:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0LF3.LIZ(io.reactivex.FlowableEmitter):void");
            }
        }, BackpressureStrategy.BUFFER).LJJIJLIJ(((ArrayList) c0lff.LJIIIIZZ).size());
        Boolean bool = Boolean.TRUE;
        final AFLambdaS419S0000000_6 aFLambdaS419S0000000_6 = AFLambdaS419S0000000_6.get$arr$(10);
        Single<ShareDataWrapService> map = flowableTakeLJJIJLIJ.LJJII(bool, new BiFunction(aFLambdaS419S0000000_6) { // from class: X.0LF5
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS419S0000000_6, "function");
                this.LIZ = aFLambdaS419S0000000_6;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.LIZ.invoke(obj, obj2);
            }
        }).map(new AFunctionS445S0100000_12((Function1) new ALambdaS25S0500000_12(c0lff, booleanRef, intRef, longRef, wrap, 2), 25));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.C0LDA
    public final boolean LJIILL(ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        int minItemCount = wrap.LIZ.albumService().getAlbumImportConfig().getMinItemCount();
        int maxItemCount = wrap.LIZ.albumService().getAlbumImportConfig().getMaxItemCount();
        int size = ((ArrayList) wrap.LIZIZ.LJIIIIZZ).size();
        if (minItemCount <= size && size <= maxItemCount) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("share image num=");
        sb.append(((ArrayList) wrap.LIZIZ.LJIIIIZZ).size());
        sb.append(" not in min=");
        sb.append(minItemCount);
        sb.append(" max=");
        sb.append(maxItemCount);
        C535900KtF.LJ("SHARE_ShareImageHandler", StringBuilderCache.release(sb));
        if (((ArrayList) wrap.LIZIZ.LJIIIIZZ).size() > maxItemCount) {
            C0LFF c0lff = wrap.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("请将文件数量限制在");
            sb2.append(maxItemCount);
            sb2.append("个以内后重试");
            c0lff.LJJIZ = StringBuilderCache.release(sb2);
            return false;
        }
        wrap.LIZIZ.LJJIZ = "图片数量不符合要求，分享失败";
        return false;
    }

    @Override // X.C0LDA
    public final void LIZLLL(FragmentActivity activity, ShareDataWrapService wrap, ShareContext shareModel, String creationId, AsyncAVService service, InterfaceC544500LGz interfaceC544500LGz, Function1 next, Function1 failedCallback) throws JSONException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        Intrinsics.checkNotNullParameter(shareModel, "shareModel");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(next, "next");
        Intrinsics.checkNotNullParameter(failedCallback, "failedCallback");
        C535900KtF.LJ("SHARE_ShareImageHandler", "doShare");
        C0LDK.LIZIZ(activity, wrap, creationId, wrap.LIZIZ, shareModel, interfaceC544500LGz, next, failedCallback);
    }
}
