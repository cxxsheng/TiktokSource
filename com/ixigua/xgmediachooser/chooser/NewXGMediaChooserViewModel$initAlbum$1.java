package com.ixigua.xgmediachooser.chooser;

import X.C1775600wCJ;
import X.C1775630wCM;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$ImageInfo;
import com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$MediaInfo;
import com.ixigua.xgmediachooser.chooser.album.MediaChooserLoadHelper;
import com.ss.android.agilelogger.ALog;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ixigua.xgmediachooser.chooser.NewXGMediaChooserViewModel$initAlbum$1", f = "NewXGMediaChooserViewModel.kt", i = {}, l = {133}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class NewXGMediaChooserViewModel$initAlbum$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C1775630wCM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewXGMediaChooserViewModel$initAlbum$1(C1775630wCM c1775630wCM, Continuation<? super NewXGMediaChooserViewModel$initAlbum$1> continuation) {
        super(2, continuation);
        this.this$0 = c1775630wCM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewXGMediaChooserViewModel$initAlbum$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 1;
            if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ixigua.xgmediachooser.chooser.NewXGMediaChooserViewModel$initAlbum$1$1", f = "NewXGMediaChooserViewModel.kt", i = {0}, l = {136}, m = "invokeSuspend", n = {"mediaSize"}, s = {"L$0"})
    /* renamed from: com.ixigua.xgmediachooser.chooser.NewXGMediaChooserViewModel$initAlbum$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public Object L$0;
        public int label;
        public final /* synthetic */ C1775630wCM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C1775630wCM c1775630wCM, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = c1775630wCM;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final Ref.IntRef intRef;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    intRef = (Ref.IntRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Flow flowLIZIZ = MediaChooserLoadHelper.LIZIZ(this.this$0.n);
                intRef = new Ref.IntRef();
                final C1775630wCM c1775630wCM = this.this$0;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0Euu
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        List<AlbumInfoSet$MediaInfo> arrayList;
                        String path;
                        C1775630wCM c1775630wCM2 = c1775630wCM;
                        ArrayList arrayList2 = new ArrayList();
                        for (T t2 : (List) obj2) {
                            AlbumInfoSet$MediaInfo albumInfoSet$MediaInfo = (AlbumInfoSet$MediaInfo) t2;
                            if (C1775600wCJ.LIZJ(albumInfoSet$MediaInfo.getShowImagePath())) {
                                if (albumInfoSet$MediaInfo instanceof AlbumInfoSet$ImageInfo) {
                                    try {
                                        Uri showImagePath = ((AlbumInfoSet$ImageInfo) albumInfoSet$MediaInfo).getShowImagePath();
                                        if (showImagePath == null || (path = showImagePath.getPath()) == null) {
                                            path = "";
                                        }
                                        if (FileUtils.isGif(new File(path))) {
                                        }
                                    } catch (Exception e) {
                                        ALog.e("Mediachooser isGif", e.toString());
                                    }
                                }
                                if (c1775630wCM2.k.get("media_all_bucket") == null) {
                                    c1775630wCM2.k.put("media_all_bucket", new ArrayList());
                                    c1775630wCM2.l = C1775630wCM.Yk1(albumInfoSet$MediaInfo, Boxing.boxBoolean(true));
                                    List<C1775640wCN> list = c1775630wCM2.d;
                                    C1775640wCN c1775640wCN = c1775630wCM2.l;
                                    Intrinsics.checkNotNull(c1775640wCN);
                                    ((ArrayList) list).add(c1775640wCN);
                                }
                                List<AlbumInfoSet$MediaInfo> list2 = c1775630wCM2.k.get("media_all_bucket");
                                if (list2 != null) {
                                    Boxing.boxBoolean(list2.add(albumInfoSet$MediaInfo));
                                }
                                if (c1775630wCM2.k.get(albumInfoSet$MediaInfo.getParentPath()) == null) {
                                    ((ArrayList) c1775630wCM2.d).add(C1775630wCM.Yk1(albumInfoSet$MediaInfo, Boolean.FALSE));
                                    arrayList = new ArrayList<>();
                                    c1775630wCM2.k.put(albumInfoSet$MediaInfo.getParentPath(), arrayList);
                                } else {
                                    arrayList = c1775630wCM2.k.get(albumInfoSet$MediaInfo.getParentPath());
                                    if (arrayList != null) {
                                    }
                                    arrayList2.add(t2);
                                }
                                Boxing.boxBoolean(arrayList.add(albumInfoSet$MediaInfo));
                                arrayList2.add(t2);
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("file not valid ");
                            sb.append(albumInfoSet$MediaInfo.getShowImagePath());
                            ALog.w("MediaChooserUtils", StringBuilderCache.release(sb));
                        }
                        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
                        intRef.element += mutableList.size();
                        C1775600wCJ.LIZ(new ALambdaS533S0200000_8(c1775630wCM, (C1775630wCM) mutableList, (List<AlbumInfoSet$MediaInfo>) 23));
                        return Unit.INSTANCE;
                    }
                };
                this.L$0 = intRef;
                this.label = 1;
                if (flowLIZIZ.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (intRef.element == 0) {
                C1775600wCJ.LIZ(new ALambdaS839S0100000_8(this.this$0, 120));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initAlbum() called, mediaSize=");
            sb.append(intRef.element);
            ALog.d("MediaChooserUtils", StringBuilderCache.release(sb));
            return Unit.INSTANCE;
        }
    }
}
