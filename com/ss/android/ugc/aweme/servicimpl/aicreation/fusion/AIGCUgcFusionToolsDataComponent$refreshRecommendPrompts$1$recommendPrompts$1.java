package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import X.C0GII;
import X.C0GQY;
import X.C419480GQd;
import X.C419680GQx;
import X.C540660L2f;
import X.InterfaceC419550GQk;
import X.InterfaceC419640GQt;
import X.InterfaceC419650GQu;
import com.ss.android.ugc.aweme.aigc.model.AigcResourceExtraType;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsAlbumImageProcessor;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPageCreateObjectAlbumData;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$refreshRecommendPrompts$1$recommendPrompts$1", f = "AIGCUgcFusionToolsDataComponent.kt", i = {}, l = {356, 358}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsDataComponent$refreshRecommendPrompts$1$recommendPrompts$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends C419680GQx>>, Object> {
    public final /* synthetic */ InterfaceC419650GQu $creativeObject;
    public final /* synthetic */ List<C419680GQx> $requestTopPrompts;
    public int label;
    public final /* synthetic */ AIGCUgcFusionToolsDataComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsDataComponent$refreshRecommendPrompts$1$recommendPrompts$1(InterfaceC419650GQu interfaceC419650GQu, AIGCUgcFusionToolsDataComponent aIGCUgcFusionToolsDataComponent, List<C419680GQx> list, Continuation<? super AIGCUgcFusionToolsDataComponent$refreshRecommendPrompts$1$recommendPrompts$1> continuation) {
        super(2, continuation);
        this.$creativeObject = interfaceC419650GQu;
        this.this$0 = aIGCUgcFusionToolsDataComponent;
        this.$requestTopPrompts = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCUgcFusionToolsDataComponent$refreshRecommendPrompts$1$recommendPrompts$1(this.$creativeObject, this.this$0, this.$requestTopPrompts, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends C419680GQx>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<C419680GQx>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<C419680GQx>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strLIZIZ;
        int[] iArrLIZLLL;
        String strLJ;
        Object c0gqy = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ArrayList arrayList = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(c0gqy);
                    return c0gqy;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(c0gqy);
        } else {
            ResultKt.throwOnFailure(c0gqy);
            InterfaceC419650GQu interfaceC419650GQu = this.$creativeObject;
            AIGCUgcFusionToolsDataComponent aIGCUgcFusionToolsDataComponent = this.this$0;
            AIGCUgcFusionToolsAlbumImageProcessor aIGCUgcFusionToolsAlbumImageProcessorDv = ((InterfaceC419640GQt) aIGCUgcFusionToolsDataComponent.e.getValue(aIGCUgcFusionToolsDataComponent, AIGCUgcFusionToolsDataComponent.A[2])).Dv();
            this.label = 1;
            if (interfaceC419650GQu instanceof C419480GQd) {
                String modeIdImpl = ((C419480GQd) interfaceC419650GQu).a.getModeIdImpl();
                if (modeIdImpl != null && modeIdImpl.length() != 0) {
                    c0gqy = new C0GQY(modeIdImpl, null, null, 20);
                } else {
                    c0gqy = null;
                }
            } else if (interfaceC419650GQu instanceof AIGCUgcFusionToolsPageCreateObjectAlbumData) {
                AIGCUgcFusionToolsPageCreateObjectAlbumData aIGCUgcFusionToolsPageCreateObjectAlbumData = (AIGCUgcFusionToolsPageCreateObjectAlbumData) interfaceC419650GQu;
                String strLJFF = aIGCUgcFusionToolsPageCreateObjectAlbumData.LJFF();
                if (strLJFF != null && strLJFF.length() != 0 && (strLJ = aIGCUgcFusionToolsPageCreateObjectAlbumData.LJ()) != null && strLJ.length() != 0) {
                    iArrLIZLLL = C540660L2f.LIZLLL(aIGCUgcFusionToolsPageCreateObjectAlbumData.LJ());
                } else {
                    if (aIGCUgcFusionToolsAlbumImageProcessorDv != null) {
                        strLIZIZ = aIGCUgcFusionToolsAlbumImageProcessorDv.LIZIZ(aIGCUgcFusionToolsPageCreateObjectAlbumData.getPath());
                    } else {
                        strLIZIZ = null;
                    }
                    iArrLIZLLL = C540660L2f.LIZLLL(strLIZIZ);
                }
                c0gqy = new C0GQY(null, new AigcResource(Boxing.boxInt(1), Boxing.boxInt(1), (String) null, (UrlStruct) null, (UrlStruct) null, (String) null, ((C0GII) interfaceC419650GQu).generateResourceExtra(AigcResourceExtraType.OriginalImage, null, null, iArrLIZLLL), (String) null), null, 26);
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            } else {
                c0gqy = new C0GQY(null, null, null, 30);
            }
            if (c0gqy == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C0GQY c0gqy2 = (C0GQY) c0gqy;
        if (c0gqy2 != null) {
            List<C419680GQx> list = this.$requestTopPrompts;
            if (list != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C419680GQx) it.next()).LIZ);
                }
            }
            c0gqy2.LJ = arrayList;
        }
        InterfaceC419550GQk interfaceC419550GQk = (InterfaceC419550GQk) this.this$0.x.getValue();
        this.label = 2;
        c0gqy = interfaceC419550GQk.LIZIZ(c0gqy2, this);
        if (c0gqy != coroutine_suspended) {
            return c0gqy;
        }
        return coroutine_suspended;
    }
}
