package com.ss.android.ugc.aweme.openplatform.share.handler.media;

import X.C0LDA;
import X.C0LDI;
import X.C0LDK;
import X.C0LDM;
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
import com.ss.android.ugc.aweme.common.BaseShareContext;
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
public final class ShareVideoHandler implements C0LDA {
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

    public ShareVideoHandler(ShareHandlerImpl delegate) {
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
        FlowableTake flowableTakeLJJIJLIJ = Flowable.LJI(new InterfaceC544290LGe() { // from class: com.ss.android.ugc.aweme.openplatform.share.handler.media.ShareVideoHandler$checkMediaSupport$1
            /* JADX WARN: Removed duplicated region for block: B:27:0x00ac  */
            /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
            @Override // X.InterfaceC544290LGe
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(final io.reactivex.FlowableEmitter<java.lang.Boolean> r24) {
                /*
                    r23 = this;
                    java.lang.String r0 = "emitter"
                    r4 = r24
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    r1 = r23
                    X.0LFF r3 = r1
                    java.util.List<android.net.Uri> r0 = r3.LJIIIIZZ
                    com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService r9 = r5
                    kotlin.jvm.internal.Ref$BooleanRef r8 = r2
                    kotlin.jvm.internal.Ref$IntRef r7 = r3
                    kotlin.jvm.internal.Ref$LongRef r6 = r4
                    java.util.ArrayList r0 = (java.util.ArrayList) r0
                    java.util.Iterator r15 = r0.iterator()
                    r20 = 0
                L1d:
                    boolean r0 = r15.hasNext()
                    if (r0 == 0) goto Lb7
                    java.lang.Object r5 = r15.next()
                    int r14 = r20 + 1
                    if (r20 >= 0) goto L2e
                    kotlin.collections.CollectionsKt.throwIndexOverflow()
                L2e:
                    android.net.Uri r5 = (android.net.Uri) r5
                    boolean r0 = r4.isCancelled()
                    if (r0 == 0) goto L37
                    return
                L37:
                    boolean r0 = r9.LIZ()
                    r1 = 1
                    if (r0 == 0) goto L88
                    long r12 = java.lang.System.currentTimeMillis()
                    X.0LDP r2 = r9.LIZLLL(r5)
                    r8.element = r1
                    if (r2 == 0) goto L8d
                    boolean r0 = r2.LIZJ
                    if (r0 != r1) goto L5e
                    int r0 = r7.element
                    int r0 = r0 + 1
                    r7.element = r0
                    long r0 = r6.element
                    long r10 = java.lang.System.currentTimeMillis()
                    long r10 = r10 - r12
                    long r0 = r0 + r10
                    r6.element = r0
                L5e:
                    if (r2 == 0) goto L8d
                    java.lang.String r10 = r2.LIZ
                L62:
                    if (r10 == 0) goto L8d
                    int r0 = r10.length()
                    if (r0 == 0) goto L8d
                    androidx.fragment.app.FragmentActivity r2 = r3.LIZ
                    kotlin.jvm.internal.ALambdaS8S1301000_12 r16 = new kotlin.jvm.internal.ALambdaS8S1301000_12
                    r1 = r16
                    r22 = 1
                    r19 = r10
                    r21 = r4
                    r18 = r5
                    r17 = r3
                    r16.<init>(r17, r18, r19, r20, r21, r22)
                    com.ss.android.ugc.aweme.openplatform.share.handler.media.ShareVideoHandler$checkMediaSupport$1$1$2 r0 = new com.ss.android.ugc.aweme.openplatform.share.handler.media.ShareVideoHandler$checkMediaSupport$1$1$2
                    r0.<init>()
                    X.C0LDM.LIZ(r2, r9, r10, r1, r0)
                    r20 = r14
                    goto L1d
                L88:
                    java.lang.String r10 = r9.LIZJ(r5)
                    goto L62
                L8d:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "convertUriToPath fail, path=null uri="
                    r1.append(r0)
                    r1.append(r5)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "SHARE_ShareVideoHandler"
                    X.C535900KtF.LJ(r0, r1)
                    r0 = 20017(0x4e31, float:2.805E-41)
                    r3.LJJIL = r0
                    io.reactivex.FlowableEmitter r2 = X.C0LF4.LIZ(r4)
                    if (r2 == 0) goto Lb6
                    com.ss.android.ugc.aweme.openplatform.share.ShareException r1 = new com.ss.android.ugc.aweme.openplatform.share.ShareException
                    r0 = 11
                    r1.<init>(r0, r3)
                    r2.onError(r1)
                Lb6:
                    return
                Lb7:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.share.handler.media.ShareVideoHandler$checkMediaSupport$1.LIZ(io.reactivex.FlowableEmitter):void");
            }
        }, BackpressureStrategy.BUFFER).LJJIJLIJ(((ArrayList) c0lff.LJIIIIZZ).size());
        Boolean bool = Boolean.TRUE;
        final AFLambdaS419S0000000_6 aFLambdaS419S0000000_6 = AFLambdaS419S0000000_6.get$arr$(12);
        Single<ShareDataWrapService> map = flowableTakeLJJIJLIJ.LJJII(bool, new BiFunction(aFLambdaS419S0000000_6) { // from class: X.0LF7
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS419S0000000_6, "function");
                this.LIZ = aFLambdaS419S0000000_6;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.LIZ.invoke(obj, obj2);
            }
        }).map(new AFunctionS445S0100000_12((Function1) new ALambdaS25S0500000_12(c0lff, booleanRef, intRef, longRef, wrap, 4), 27));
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
        sb.append("share video num=");
        sb.append(((ArrayList) wrap.LIZIZ.LJIIIIZZ).size());
        sb.append(" not in min=");
        sb.append(minItemCount);
        sb.append(" max=");
        sb.append(maxItemCount);
        C535900KtF.LJ("SHARE_ShareVideoHandler", StringBuilderCache.release(sb));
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
        C535900KtF.LJ("SHARE_ShareVideoHandler", "doShare");
        C0LFF c0lff = wrap.LIZIZ;
        if (shareModel.mTargetSceneType == 2) {
            shareModel.setEnterIntoType(BaseShareContext.EnterIntoType.ENTER_INTO_PUBLISH);
            C0LDI.LIZIZ(activity, wrap, shareModel, creationId, false, interfaceC544500LGz, next, failedCallback);
        } else if (c0lff.LJIIJJI) {
            C0LDM.LIZIZ(activity, shareModel, wrap, interfaceC544500LGz, creationId, next, failedCallback);
        } else {
            C0LDK.LIZIZ(activity, wrap, creationId, c0lff, shareModel, interfaceC544500LGz, next, failedCallback);
        }
    }
}
