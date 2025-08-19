package com.ss.android.ugc.aweme.tools.mvtemplate.cutsame;

import X.C0LAZ;
import X.C1101160eeV;
import X.C1112560ewt;
import X.C776690USa;
import X.InterfaceC679930Qey;
import android.app.Activity;
import android.content.res.Resources;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.CusameLoopFillingSlotTemplate;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.cut_ui.MediaItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameController$serverProcess$4$1", f = "CutSameController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class CutSameController$serverProcess$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C776690USa $gamePlayResult;
    public final /* synthetic */ C1112560ewt $mediaData;
    public final /* synthetic */ Function1<C1112560ewt, Unit> $onFail;
    public final /* synthetic */ Function1<C1112560ewt, Unit> $onSuccess;
    public int label;
    public final /* synthetic */ CutSameController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CutSameController$serverProcess$4$1(CutSameController cutSameController, C1112560ewt c1112560ewt, C776690USa c776690USa, Function1<? super C1112560ewt, Unit> function1, Function1<? super C1112560ewt, Unit> function12, Continuation<? super CutSameController$serverProcess$4$1> continuation) {
        super(2, continuation);
        this.this$0 = cutSameController;
        this.$mediaData = c1112560ewt;
        this.$gamePlayResult = c776690USa;
        this.$onSuccess = function1;
        this.$onFail = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CutSameController$serverProcess$4$1(this.this$0, this.$mediaData, this.$gamePlayResult, this.$onSuccess, this.$onFail, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Resources resources;
        String string;
        String strSubstring;
        String str2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CutSameController cutSameController = this.this$0;
            if (CusameLoopFillingSlotTemplate.LIZ(cutSameController.LJ)) {
                InterfaceC679930Qey interfaceC679930Qey = cutSameController.LJIIIZ;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
            } else {
                C0LAZ.LIZ(cutSameController.LJIIIIZZ);
            }
            CutSameController cutSameController2 = this.this$0;
            ArrayList<MediaItem> arrayList = this.$mediaData.LIZ;
            Map<String, String> map = this.$gamePlayResult.LIZLLL;
            cutSameController2.getClass();
            Iterator<T> it = map.entrySet().iterator();
            while (true) {
                str = "";
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                Iterator<MediaItem> it2 = arrayList.iterator();
                int i = 0;
                while (it2.hasNext()) {
                    MediaItem next = it2.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    MediaItem mediaItem = next;
                    if ((mediaItem.g != 0 || mediaItem.h.length() > 0) && Intrinsics.areEqual(mediaItem.a, entry.getKey())) {
                        C1101160eeV c1101160eeV = C1101160eeV.LIZ;
                        String filePath = (String) entry.getValue();
                        c1101160eeV.getClass();
                        Intrinsics.checkNotNullParameter(filePath, "filePath");
                        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) filePath, ".", 0, false, 6, (Object) null);
                        if (iLastIndexOf$default <= 0) {
                            strSubstring = "";
                        } else {
                            strSubstring = filePath.substring(iLastIndexOf$default);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        }
                        if (Intrinsics.areEqual(strSubstring, ".mp4")) {
                            str2 = UGCMonitor.TYPE_VIDEO;
                        } else {
                            str2 = UGCMonitor.TYPE_PHOTO;
                        }
                        arrayList.set(i, MediaItem.LIZ(mediaItem, 0L, null, (String) entry.getValue(), 0L, null, str2, null, 1013759));
                    }
                    i = i2;
                }
            }
            C776690USa c776690USa = this.$gamePlayResult;
            if (c776690USa.LIZ) {
                Function1<C1112560ewt, Unit> function1 = this.$onSuccess;
                if (function1 != null) {
                    function1.invoke(this.$mediaData);
                    return Unit.INSTANCE;
                }
                return null;
            }
            if (c776690USa.LIZIZ.length() > 0) {
                str = this.$gamePlayResult.LIZIZ;
            } else {
                Activity activity = this.this$0.LIZ;
                if (activity != null && (resources = activity.getResources()) != null && (string = resources.getString(R.string.__res_0x7f112159, Boxing.boxInt(this.$gamePlayResult.LIZJ))) != null) {
                    str = string;
                }
            }
            CreativeStyleToastFactory.LIZJ(this.this$0.LIZ, str);
            Function1<C1112560ewt, Unit> function12 = this.$onFail;
            if (function12 != null) {
                function12.invoke(this.$mediaData);
                return Unit.INSTANCE;
            }
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
