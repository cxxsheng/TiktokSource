package com.ss.android.ugc.aweme.tools.mvtemplate.cutsame;

import X.C1112560ewt;
import X.C1112570ewu;
import X.C432630Gr4;
import X.C434090GtQ;
import X.InterfaceC432780GrJ;
import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.album.extra.CutSameCompressExtraData;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo;
import com.ss.android.ugc.cut_ui.MediaItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameController$handleCutSameCompressIntent$1", f = "CutSameController.kt", i = {}, l = {352}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class CutSameController$handleCutSameCompressIntent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ CutSameCompressExtraData $compressExtraData;
    public final /* synthetic */ Intent $intent;
    public final /* synthetic */ List<MediaModel> $originMedias;
    public final /* synthetic */ int $requestCode;
    public final /* synthetic */ int $resultCode;
    public int label;
    public final /* synthetic */ CutSameController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CutSameController$handleCutSameCompressIntent$1(Intent intent, CutSameController cutSameController, Activity activity, int i, int i2, CutSameCompressExtraData cutSameCompressExtraData, List<? extends MediaModel> list, Continuation<? super CutSameController$handleCutSameCompressIntent$1> continuation) {
        super(2, continuation);
        this.$intent = intent;
        this.this$0 = cutSameController;
        this.$activity = activity;
        this.$requestCode = i;
        this.$resultCode = i2;
        this.$compressExtraData = cutSameCompressExtraData;
        this.$originMedias = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CutSameController$handleCutSameCompressIntent$1(this.$intent, this.this$0, this.$activity, this.$requestCode, this.$resultCode, this.$compressExtraData, this.$originMedias, continuation);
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
            final Intent intent = this.$intent;
            if (intent != null) {
                CutSameController cutSameController = this.this$0;
                final Activity activity = this.$activity;
                final int i2 = this.$requestCode;
                final int i3 = this.$resultCode;
                final CutSameCompressExtraData cutSameCompressExtraData = this.$compressExtraData;
                final List<MediaModel> list = this.$originMedias;
                C1112560ewt c1112560ewtLIZ = C1112570ewu.LIZ(intent);
                Function1<C1112560ewt, Unit> function1 = new Function1<C1112560ewt, Unit>() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameController$handleCutSameCompressIntent$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C1112560ewt c1112560ewt) {
                        ArrayList<? extends Parcelable> arrayList;
                        ArrayList<MediaItem> arrayList2;
                        MediaModel mediaModel;
                        int[] displayResolution;
                        int i4;
                        Object next;
                        C1112560ewt c1112560ewt2 = c1112560ewt;
                        if (c1112560ewt2 != null) {
                            c1112560ewt2.LIZ(intent);
                        }
                        if (c1112560ewt2 != null && (arrayList2 = c1112560ewt2.LIZ) != null) {
                            List<MediaModel> list2 = list;
                            arrayList = new ArrayList<>(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                            Iterator<MediaItem> it = arrayList2.iterator();
                            int i5 = 0;
                            while (it.hasNext()) {
                                MediaItem next2 = it.next();
                                int i6 = i5 + 1;
                                if (i5 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                MediaItem mediaItem = next2;
                                if (list2 != null) {
                                    Iterator<T> it2 = list2.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            next = it2.next();
                                            if (Intrinsics.areEqual(((MediaModel) next).getFileLocalUriPath(), mediaItem.q)) {
                                                break;
                                            }
                                        } else {
                                            next = null;
                                            break;
                                        }
                                    }
                                    mediaModel = (MediaModel) next;
                                } else {
                                    mediaModel = null;
                                }
                                if (mediaModel == null || (displayResolution = mediaModel.getDisplayResolution()) == null) {
                                    displayResolution = new int[]{mediaItem.i, mediaItem.j};
                                }
                                int i7 = displayResolution[0];
                                int i8 = displayResolution[1];
                                String strValueOf = String.valueOf(i5);
                                long j = mediaItem.k;
                                long j2 = j - mediaItem.f13791m;
                                String str = mediaItem.l;
                                if (Intrinsics.areEqual(mediaItem.p, UGCMonitor.TYPE_VIDEO)) {
                                    i4 = 28;
                                } else {
                                    i4 = -1;
                                }
                                arrayList.add(new ImportVideoInfo(i7, i8, 0, i4, strValueOf, j, j2, null, null, null, null, 0, 1.0f, str, mediaItem.q, false));
                                i5 = i6;
                            }
                        } else {
                            arrayList = null;
                        }
                        if ((arrayList instanceof ArrayList) && arrayList != null) {
                            intent.putParcelableArrayListExtra("extra_import_video_info_list", arrayList);
                        }
                        InterfaceC432780GrJ interfaceC432780GrJ = C432630Gr4.LIZIZ;
                        if (interfaceC432780GrJ == null) {
                            CutSameThemeUtils cutSameThemeUtils = CutSameThemeUtils.LIZ;
                            Activity activity2 = activity;
                            int i9 = i2;
                            int i10 = i3;
                            Intent intent2 = intent;
                            cutSameThemeUtils.getClass();
                            CutSameThemeUtils.LIZIZ(activity2, i9, i10, intent2);
                        } else {
                            C434090GtQ c434090GtQLJI = interfaceC432780GrJ.LJI();
                            if (c434090GtQLJI != null) {
                                c434090GtQLJI.LIZ(activity, i2, i3, intent);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                AFLambdaS375S0000000_18 aFLambdaS375S0000000_18 = AFLambdaS375S0000000_18.get$arr$(323);
                this.label = 1;
                if (cutSameController.LJIIIZ(c1112560ewtLIZ, function1, aFLambdaS375S0000000_18, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
