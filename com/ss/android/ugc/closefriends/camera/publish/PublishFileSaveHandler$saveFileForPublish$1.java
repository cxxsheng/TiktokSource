package com.ss.android.ugc.closefriends.camera.publish;

import X.C0LBC;
import X.C1770760w4V;
import X.C1770950w4o;
import X.C1771850w6G;
import X.C1795780wir;
import X.C540660L2f;
import Y.AConsumerS122S0100000_35;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.camera.MomentShootInfo;
import com.ss.android.ugc.aweme.services.camera.PublishMediaType;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentEdit;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.closefriends.camera.publish.PublishFileSaveHandler$saveFileForPublish$1", f = "PublishFileSaveHandler.kt", i = {0, 0}, l = {48, 89}, m = "invokeSuspend", n = {AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "quality"}, s = {"L$3", "I$0"})
/* loaded from: classes30.dex */
public final class PublishFileSaveHandler$saveFileForPublish$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CompositeDisposable $compositeDisposable;
    public final /* synthetic */ IMomentEdit $iEdit;
    public final /* synthetic */ boolean $saveOrigin;
    public final /* synthetic */ MomentShootInfo $shootInfo;
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ C1770950w4o this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishFileSaveHandler$saveFileForPublish$1(MomentShootInfo momentShootInfo, IMomentEdit iMomentEdit, boolean z, C1770950w4o c1770950w4o, CompositeDisposable compositeDisposable, Continuation<? super PublishFileSaveHandler$saveFileForPublish$1> continuation) {
        super(2, continuation);
        this.$shootInfo = momentShootInfo;
        this.$iEdit = iMomentEdit;
        this.$saveOrigin = z;
        this.this$0 = c1770950w4o;
        this.$compositeDisposable = compositeDisposable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PublishFileSaveHandler$saveFileForPublish$1(this.$shootInfo, this.$iEdit, this.$saveOrigin, this.this$0, this.$compositeDisposable, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final int iLJIIJJI;
        Bitmap photoBitmap;
        String videoPath;
        IMomentEdit iMomentEdit;
        CompositeDisposable compositeDisposable;
        final MomentShootInfo momentShootInfo;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                iLJIIJJI = this.I$0;
                videoPath = (String) this.L$3;
                momentShootInfo = (MomentShootInfo) this.L$2;
                compositeDisposable = (CompositeDisposable) this.L$1;
                iMomentEdit = (IMomentEdit) this.L$0;
                ResultKt.throwOnFailure(obj);
                Disposable disposableSubscribe = iMomentEdit.getVideoCoverBitmap(videoPath).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS122S0100000_35(new Function1<Bitmap, Unit>() { // from class: com.ss.android.ugc.closefriends.camera.publish.PublishFileSaveHandler$saveFileForPublish$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                        Bitmap bitmap2 = bitmap;
                        String strLIZ = C1795780wir.LIZ().LIZ().LIZ(momentShootInfo.getCreationId());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(System.nanoTime());
                        sb.append(".png");
                        String absolutePath = new File(strLIZ, StringBuilderCache.release(sb)).getAbsolutePath();
                        File file = new File(absolutePath);
                        if (file.exists()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                        } else {
                            FileUtils.LJII(strLIZ, false);
                        }
                        if (C540660L2f.LJII(iLJIIJJI, Bitmap.CompressFormat.JPEG, bitmap2, new File(absolutePath))) {
                            momentShootInfo.setCoverPath(absolutePath);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("save cover path success -> ");
                            sb2.append(momentShootInfo.getCoverPath());
                            C1771850w6G.LJII(StringBuilderCache.release(sb2));
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("save cover path file fail -> ");
                            sb3.append(absolutePath);
                            C1771850w6G.LJII(StringBuilderCache.release(sb3));
                        }
                        if (!bitmap2.isRecycled()) {
                            bitmap2.recycle();
                        }
                        return Unit.INSTANCE;
                    }
                }, 23), new AConsumerS122S0100000_35(AFLambdaS356S0000000_4.get$arr$(631), 23));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                compositeDisposable.add(disposableSubscribe);
            }
        } else {
            ResultKt.throwOnFailure(obj);
            if (this.$shootInfo == null) {
                return Unit.INSTANCE;
            }
            C1771850w6G.LJII("preSaveFile");
            iLJIIJJI = new C1770760w4V().LJIIJJI();
            if (this.$shootInfo.getSourceType() == PublishMediaType.CONTENT_TYPE_NORMAL) {
                if (this.$iEdit == null) {
                    return Unit.INSTANCE;
                }
                videoPath = this.$shootInfo.getVideoPath();
                if (videoPath != null) {
                    C1770950w4o c1770950w4o = this.this$0;
                    iMomentEdit = this.$iEdit;
                    compositeDisposable = this.$compositeDisposable;
                    momentShootInfo = this.$shootInfo;
                    c1770950w4o.LIZJ = videoPath;
                    MutableSharedFlow<String> mutableSharedFlow = c1770950w4o.LIZIZ;
                    this.L$0 = iMomentEdit;
                    this.L$1 = compositeDisposable;
                    this.L$2 = momentShootInfo;
                    this.L$3 = videoPath;
                    this.I$0 = iLJIIJJI;
                    this.label = 1;
                    if (mutableSharedFlow.emit(videoPath, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Disposable disposableSubscribe2 = iMomentEdit.getVideoCoverBitmap(videoPath).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS122S0100000_35(new Function1<Bitmap, Unit>() { // from class: com.ss.android.ugc.closefriends.camera.publish.PublishFileSaveHandler$saveFileForPublish$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                            Bitmap bitmap2 = bitmap;
                            String strLIZ = C1795780wir.LIZ().LIZ().LIZ(momentShootInfo.getCreationId());
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(System.nanoTime());
                            sb.append(".png");
                            String absolutePath = new File(strLIZ, StringBuilderCache.release(sb)).getAbsolutePath();
                            File file = new File(absolutePath);
                            if (file.exists()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                            } else {
                                FileUtils.LJII(strLIZ, false);
                            }
                            if (C540660L2f.LJII(iLJIIJJI, Bitmap.CompressFormat.JPEG, bitmap2, new File(absolutePath))) {
                                momentShootInfo.setCoverPath(absolutePath);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("save cover path success -> ");
                                sb2.append(momentShootInfo.getCoverPath());
                                C1771850w6G.LJII(StringBuilderCache.release(sb2));
                            } else {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("save cover path file fail -> ");
                                sb3.append(absolutePath);
                                C1771850w6G.LJII(StringBuilderCache.release(sb3));
                            }
                            if (!bitmap2.isRecycled()) {
                                bitmap2.recycle();
                            }
                            return Unit.INSTANCE;
                        }
                    }, 23), new AConsumerS122S0100000_35(AFLambdaS356S0000000_4.get$arr$(631), 23));
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
                    compositeDisposable.add(disposableSubscribe2);
                }
            } else {
                if (this.$saveOrigin) {
                    photoBitmap = this.$shootInfo.getOriginPhotoBitmap();
                } else {
                    photoBitmap = this.$shootInfo.getPhotoBitmap();
                }
                if (photoBitmap != null) {
                    this.this$0.LIZJ = C0LBC.LIZLLL(photoBitmap, iLJIIJJI, true, this.$shootInfo.getCreationId(), 40);
                }
                C1770950w4o c1770950w4o2 = this.this$0;
                MutableSharedFlow<String> mutableSharedFlow2 = c1770950w4o2.LIZIZ;
                String str = c1770950w4o2.LIZJ;
                this.label = 2;
                if (mutableSharedFlow2.emit(str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
