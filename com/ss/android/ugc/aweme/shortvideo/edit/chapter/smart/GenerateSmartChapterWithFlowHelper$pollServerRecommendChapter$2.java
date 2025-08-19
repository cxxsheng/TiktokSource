package com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart;

import X.C2268221DjV;
import X.C407540Frh;
import X.C409800FvL;
import X.C548050LUq;
import X.InterfaceC548090LUu;
import X.InterfaceC548100LUv;
import android.animation.ValueAnimator;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.VideoChapterManager;
import com.ss.ugc.aweme.creative.ChapterBarColorModel;
import com.ss.ugc.aweme.creative.ChapterDetail;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$pollServerRecommendChapter$2", f = "GenerateSmartChapterWithFlowHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class GenerateSmartChapterWithFlowHelper$pollServerRecommendChapter$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C407540Frh $chapterResponse;
    public int label;
    public final /* synthetic */ GenerateSmartChapterWithFlowHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenerateSmartChapterWithFlowHelper$pollServerRecommendChapter$2(GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper, C407540Frh c407540Frh, Continuation<? super GenerateSmartChapterWithFlowHelper$pollServerRecommendChapter$2> continuation) {
        super(2, continuation);
        this.this$0 = generateSmartChapterWithFlowHelper;
        this.$chapterResponse = c407540Frh;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GenerateSmartChapterWithFlowHelper$pollServerRecommendChapter$2(this.this$0, this.$chapterResponse, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws NumberFormatException {
        String string;
        List<ChapterDetail> list;
        String strLIZ;
        long j;
        String strLIZ2;
        VideoChapterManager videoChapterManager;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC548090LUu interfaceC548090LUu = this.this$0.LIZJ;
            if (interfaceC548090LUu != null) {
                interfaceC548090LUu.T1(100);
            }
            GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper = this.this$0;
            InterfaceC548090LUu interfaceC548090LUu2 = generateSmartChapterWithFlowHelper.LIZJ;
            if (interfaceC548090LUu2 != null) {
                interfaceC548090LUu2.OP0(generateSmartChapterWithFlowHelper.LJJ);
            }
            if (!SmartChapterOptExperiment.LIZIZ() && !SmartChapterOptExperiment.LIZ() && (strLIZ2 = this.$chapterResponse.LIZ()) != null && (videoChapterManager = this.this$0.LIZ) != null) {
                videoChapterManager.LJIJJLI(strLIZ2);
            }
            ValueAnimator valueAnimator = this.this$0.LJJII;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            C548050LUq c548050LUq = GenerateSmartChapterWithFlowHelper.LJJIIJ;
            C548050LUq.LIZJ("success");
            GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper2 = this.this$0;
            List<C409800FvL> listLIZJ = this.$chapterResponse.LIZJ();
            generateSmartChapterWithFlowHelper2.getClass();
            if (listLIZJ != null && !listLIZJ.isEmpty()) {
                VideoChapterManager videoChapterManager2 = generateSmartChapterWithFlowHelper2.LIZ;
                if (videoChapterManager2 != null) {
                    videoChapterManager2.LJIILJJIL();
                }
                ArrayList arrayList = new ArrayList();
                for (C409800FvL c409800FvL : listLIZJ) {
                    if (!SmartChapterOptExperiment.LIZIZ() && !SmartChapterOptExperiment.LIZ()) {
                        strLIZ = c409800FvL.LIZ();
                    } else {
                        strLIZ = null;
                    }
                    String strLIZIZ = c409800FvL.LIZIZ();
                    String strLIZJ = c409800FvL.LIZJ();
                    if (strLIZJ != null) {
                        j = Long.parseLong(strLIZJ);
                    } else {
                        j = 0;
                    }
                    ChapterDetail chapterDetail = new ChapterDetail(strLIZIZ, j, strLIZ, new ArrayList());
                    VideoChapterManager videoChapterManager3 = generateSmartChapterWithFlowHelper2.LIZ;
                    if (videoChapterManager3 != null) {
                        videoChapterManager3.LJIIL(chapterDetail, false);
                    }
                    arrayList.add(chapterDetail);
                }
                VideoChapterManager videoChapterManager4 = generateSmartChapterWithFlowHelper2.LIZ;
                if (videoChapterManager4 != null) {
                    videoChapterManager4.n = arrayList;
                    videoChapterManager4.o = ProfileManager.VERSION;
                }
                InterfaceC548090LUu interfaceC548090LUu3 = generateSmartChapterWithFlowHelper2.LIZJ;
                if (interfaceC548090LUu3 != null) {
                    interfaceC548090LUu3.sL();
                }
                InterfaceC548100LUv interfaceC548100LUv = generateSmartChapterWithFlowHelper2.LIZLLL;
                if (interfaceC548100LUv != null) {
                    interfaceC548100LUv.YX0();
                }
                VideoChapterManager videoChapterManager5 = generateSmartChapterWithFlowHelper2.LIZ;
                if (videoChapterManager5 == null || (list = videoChapterManager5.g) == null || (string = Integer.valueOf(((ArrayList) list).size()).toString()) == null) {
                    string = "";
                }
                String string2 = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f1111ee, string);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                InterfaceC548100LUv interfaceC548100LUv2 = generateSmartChapterWithFlowHelper2.LIZLLL;
                if (interfaceC548100LUv2 != null) {
                    interfaceC548100LUv2.aF0(string2);
                }
                InterfaceC548100LUv interfaceC548100LUv3 = generateSmartChapterWithFlowHelper2.LIZLLL;
                if (interfaceC548100LUv3 != null) {
                    interfaceC548100LUv3.Dx0(0);
                }
                Function1<? super Boolean, Unit> function1 = generateSmartChapterWithFlowHelper2.LJFF;
                if (function1 != null) {
                    function1.invoke(Boolean.TRUE);
                }
            }
            GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper3 = this.this$0;
            List<ChapterBarColorModel> listLIZIZ = this.$chapterResponse.LIZIZ();
            generateSmartChapterWithFlowHelper3.getClass();
            if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
                VideoChapterManager videoChapterManager6 = generateSmartChapterWithFlowHelper3.LIZ;
                if (videoChapterManager6 != null) {
                    videoChapterManager6.l.clear();
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it = listLIZIZ.iterator();
                while (it.hasNext()) {
                    arrayList2.add(it.next());
                }
                VideoChapterManager videoChapterManager7 = generateSmartChapterWithFlowHelper3.LIZ;
                if (videoChapterManager7 != null) {
                    videoChapterManager7.l = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
