package com.ss.android.ugc.aweme.album.serviceimpl;

import X.C0QQO;
import X.C1898770zOy;
import X.C515720K4h;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoRepo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.serviceimpl.CreativeAlbumServiceImpl$encodeLivePhoto$$inlined$exec$2", f = "CreativeAlbumServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CreativeAlbumServiceImpl$encodeLivePhoto$$inlined$exec$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List $encodeResult$inlined;
    public final /* synthetic */ long $endTime$inlined;
    public final /* synthetic */ String $imagePath$inlined;
    public final /* synthetic */ String $outPath$inlined;
    public final /* synthetic */ String $realImage$inlined;
    public final /* synthetic */ C515720K4h $result$inlined;
    public final /* synthetic */ int $retCode$inlined;
    public final /* synthetic */ long $startTime$inlined;
    public final /* synthetic */ String $videoPath$inlined;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreativeAlbumServiceImpl$encodeLivePhoto$$inlined$exec$2(Continuation continuation, C515720K4h c515720K4h, List list, String str, String str2, long j, long j2, String str3, String str4, int i) {
        super(2, continuation);
        this.$result$inlined = c515720K4h;
        this.$encodeResult$inlined = list;
        this.$realImage$inlined = str;
        this.$imagePath$inlined = str2;
        this.$endTime$inlined = j;
        this.$startTime$inlined = j2;
        this.$outPath$inlined = str3;
        this.$videoPath$inlined = str4;
        this.$retCode$inlined = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CreativeAlbumServiceImpl$encodeLivePhoto$$inlined$exec$2(continuation, this.$result$inlined, this.$encodeResult$inlined, this.$realImage$inlined, this.$imagePath$inlined, this.$endTime$inlined, this.$startTime$inlined, this.$outPath$inlined, this.$videoPath$inlined, this.$retCode$inlined);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            final long j = this.$endTime$inlined;
            final long j2 = this.$startTime$inlined;
            final String str = this.$outPath$inlined;
            final String str2 = this.$imagePath$inlined;
            final String str3 = this.$videoPath$inlined;
            final int i = this.$retCode$inlined;
            final C515720K4h c515720K4h = this.$result$inlined;
            CreativeMonitorExperiment.LJII("tools_performance_encode_livephoto", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.album.serviceimpl.CreativeAlbumServiceImpl$encodeLivePhoto$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    String enterFrom;
                    EditReportModel editReportModel;
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("duration", j - j2);
                    creativeMobEvent.appendParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
                    creativeMobEvent.appendParam("shoot_way", C0QQO.LIZIZ);
                    creativeMobEvent.appendParam("choose_scene", C0QQO.LIZ);
                    ShortVideoContext shortVideoContext = C0QQO.LIZLLL;
                    if (shortVideoContext != null && (editReportModel = shortVideoContext.getEditReportModel()) != null) {
                        enterFrom = editReportModel.getEnterFrom();
                    } else {
                        enterFrom = null;
                    }
                    creativeMobEvent.appendParam("enter_from", enterFrom);
                    creativeMobEvent.appendParam("in_white_list_case", Boolean.valueOf(C0QQO.LIZIZ(C0QQO.LIZ)));
                    creativeMobEvent.appendParam("img_path", str2);
                    creativeMobEvent.appendParam("video_path", str3);
                    creativeMobEvent.appendParam("result", i);
                    creativeMobEvent.appendParam("error_msg", c515720K4h.LIZLLL);
                    return Unit.INSTANCE;
                }
            });
            if (this.$result$inlined.LIZJ == 0) {
                List list = this.$encodeResult$inlined;
                if ((list instanceof Collection) && list.isEmpty()) {
                    AlbumLivePhotoRepo.LJ().storeBoolean("has_aweme_live", true);
                } else {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        File fileLIZ = C1898770zOy.LIZ((String) it.next(), true);
                        if (!fileLIZ.exists() || fileLIZ.length() <= 0) {
                            break;
                        }
                    }
                    AlbumLivePhotoRepo.LJ().storeBoolean("has_aweme_live", true);
                }
            }
            String str4 = this.$realImage$inlined;
            if (str4 != null && !Intrinsics.areEqual(this.$imagePath$inlined, str4)) {
                File fileLIZ2 = C1898770zOy.LIZ(this.$realImage$inlined, true);
                if (fileLIZ2.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZ2);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
