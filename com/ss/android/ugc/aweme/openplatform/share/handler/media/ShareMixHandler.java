package com.ss.android.ugc.aweme.openplatform.share.handler.media;

import X.C0LDA;
import X.C0LDK;
import X.C0LDM;
import X.C0LDP;
import X.C0LF4;
import X.C0LF9;
import X.C0LFF;
import X.C0LG1;
import X.C535900KtF;
import X.C543730LEa;
import X.C543820LEj;
import X.InterfaceC544290LGe;
import X.InterfaceC544500LGz;
import Y.AFunctionS445S0100000_12;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.openplatform.share.ShareException;
import com.ss.android.ugc.aweme.openplatform.share.Utils;
import com.ss.android.ugc.aweme.openplatform.share.handler.ShareHandlerImpl;
import com.ss.android.ugc.aweme.openplatform.utils.MediaContentHelper;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.Single;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.operators.flowable.FlowableTake;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS419S0000000_6;
import kotlin.jvm.internal.ALambdaS25S0500000_12;
import kotlin.jvm.internal.ALambdaS8S1301000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes5.dex */
public final class ShareMixHandler implements C0LDA {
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

    public ShareMixHandler(ShareHandlerImpl delegate) {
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
        FlowableTake flowableTakeLJJIJLIJ = Flowable.LJI(new InterfaceC544290LGe() { // from class: com.ss.android.ugc.aweme.openplatform.share.handler.media.ShareMixHandler$checkMediaSupport$1
            @Override // X.InterfaceC544290LGe
            public final void LIZ(final FlowableEmitter<Boolean> emitter) {
                String strLIZJ;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                wrap.LIZ.abilityService().infoService();
                final C0LFF c0lff2 = c0lff;
                List<Uri> list = c0lff2.LJIIIIZZ;
                ShareDataWrapService shareDataWrapService = wrap;
                Ref.BooleanRef booleanRef2 = booleanRef;
                Ref.IntRef intRef2 = intRef;
                Ref.LongRef longRef2 = longRef;
                Iterator it = ((ArrayList) list).iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Uri uri = (Uri) next;
                    if (emitter.isCancelled()) {
                        return;
                    }
                    boolean z = true;
                    if (shareDataWrapService.LIZ()) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C0LDP c0ldpLIZLLL = shareDataWrapService.LIZLLL(uri);
                        booleanRef2.element = true;
                        if (c0ldpLIZLLL != null && c0ldpLIZLLL.LIZJ) {
                            intRef2.element++;
                            longRef2.element += System.currentTimeMillis() - jCurrentTimeMillis;
                        }
                        if (c0ldpLIZLLL != null) {
                            strLIZJ = c0ldpLIZLLL.LIZ;
                        } else {
                            strLIZJ = null;
                        }
                    } else {
                        strLIZJ = shareDataWrapService.LIZJ(uri);
                    }
                    if (strLIZJ != null && strLIZJ.length() != 0) {
                        z = false;
                    }
                    if (z) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("convertUriToPath fail, path=null uri=");
                        sb.append(uri);
                        C535900KtF.LJ("ShareMixHandler", StringBuilderCache.release(sb));
                        c0lff2.LJJIL = 20017;
                        FlowableEmitter flowableEmitterLIZ = C0LF4.LIZ(emitter);
                        if (flowableEmitterLIZ != null) {
                            flowableEmitterLIZ.onError(new ShareException(11, c0lff2));
                            return;
                        }
                        return;
                    }
                    Lazy<MediaContentHelper> lazy = MediaContentHelper.LIZJ;
                    if (C543820LEj.LIZ().LIZJ(c0lff2.LIZ, uri)) {
                        C0LDM.LIZ(c0lff2.LIZ, shareDataWrapService, strLIZJ, new ALambdaS8S1301000_12(c0lff2, uri, strLIZJ, i, emitter, 0), new Function4<String, Long, Integer, String, Unit>() { // from class: com.ss.android.ugc.aweme.openplatform.share.handler.media.ShareMixHandler$checkMediaSupport$1$1$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(4);
                            }

                            @Override // kotlin.jvm.functions.Function4
                            public /* bridge */ /* synthetic */ Unit invoke(String str, Long l, Integer num, String str2) {
                                String checkType = str;
                                long jLongValue = l.longValue();
                                int iIntValue = num.intValue();
                                String errorMsg = str2;
                                Intrinsics.checkNotNullParameter(checkType, "checkType");
                                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("video support fail: errCode=");
                                sb2.append(iIntValue);
                                sb2.append(" errMsg=");
                                sb2.append(errorMsg);
                                sb2.append(" costTime=");
                                sb2.append(jLongValue);
                                C535900KtF.LJ("ShareMixHandler", StringBuilderCache.release(sb2));
                                List<String> listLIZ = c0lff2.LIZ();
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("Video(");
                                sb3.append(iIntValue);
                                sb3.append(')');
                                listLIZ.add(StringBuilderCache.release(sb3));
                                C0LFF c0lff3 = c0lff2;
                                c0lff3.LJJIL = iIntValue;
                                c0lff3.LJJIZ = errorMsg;
                                FlowableEmitter<Boolean> flowableEmitter = emitter;
                                Intrinsics.checkNotNull(flowableEmitter);
                                FlowableEmitter flowableEmitterLIZ2 = C0LF4.LIZ(flowableEmitter);
                                if (flowableEmitterLIZ2 != null) {
                                    flowableEmitterLIZ2.onError(new ShareException(13, c0lff2));
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    } else if (C543820LEj.LIZ().LIZIZ(c0lff2.LIZ, uri)) {
                        if (C0LDK.LIZ(shareDataWrapService, strLIZJ)) {
                            c0lff2.LJ().add(new C0LF9(i, uri, "image", strLIZJ));
                            FlowableEmitter flowableEmitterLIZ2 = C0LF4.LIZ(emitter);
                            if (flowableEmitterLIZ2 != null) {
                                flowableEmitterLIZ2.onNext(Boolean.TRUE);
                            }
                        } else {
                            C535900KtF.LJ("ShareMixHandler", "image size not match rule");
                            c0lff2.LJJIL = 20008;
                            c0lff2.LJJIZ = c0lff2.LIZ.getString(R.string.__res_0x7f116557);
                            FlowableEmitter flowableEmitterLIZ3 = C0LF4.LIZ(emitter);
                            if (flowableEmitterLIZ3 != null) {
                                flowableEmitterLIZ3.onError(new ShareException(12, c0lff2));
                            }
                        }
                    } else {
                        C535900KtF.LJ("ShareMixHandler", "media type not match rule");
                        c0lff2.LJJIZ = c0lff2.LIZ.getString(R.string.__res_0x7f116550);
                        FlowableEmitter flowableEmitterLIZ4 = C0LF4.LIZ(emitter);
                        if (flowableEmitterLIZ4 != null) {
                            flowableEmitterLIZ4.onError(new ShareException(3, c0lff2));
                        }
                    }
                    i = i2;
                }
            }
        }, BackpressureStrategy.BUFFER).LJJIJLIJ(((ArrayList) c0lff.LJIIIIZZ).size());
        Boolean bool = Boolean.TRUE;
        final AFLambdaS419S0000000_6 aFLambdaS419S0000000_6 = AFLambdaS419S0000000_6.get$arr$(11);
        Single<ShareDataWrapService> map = flowableTakeLJJIJLIJ.LJJII(bool, new BiFunction(aFLambdaS419S0000000_6) { // from class: X.0LF6
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS419S0000000_6, "function");
                this.LIZ = aFLambdaS419S0000000_6;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.LIZ.invoke(obj, obj2);
            }
        }).map(new AFunctionS445S0100000_12((Function1) new ALambdaS25S0500000_12(c0lff, booleanRef, intRef, longRef, wrap, 3), 26));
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
        sb.append("share mix num=");
        sb.append(((ArrayList) wrap.LIZIZ.LJIIIIZZ).size());
        sb.append(" not in min=");
        sb.append(minItemCount);
        sb.append(" max=");
        sb.append(maxItemCount);
        C535900KtF.LJ("ShareMixHandler", StringBuilderCache.release(sb));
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
        C535900KtF.LJ("ShareMixHandler", "doShare");
        C0LFF c0lff = wrap.LIZIZ;
        if (c0lff.LJIIJJI) {
            C0LDM.LIZIZ(activity, shareModel, wrap, interfaceC544500LGz, creationId, next, failedCallback);
        } else {
            C0LDK.LIZIZ(activity, wrap, creationId, c0lff, shareModel, interfaceC544500LGz, next, failedCallback);
        }
    }
}
