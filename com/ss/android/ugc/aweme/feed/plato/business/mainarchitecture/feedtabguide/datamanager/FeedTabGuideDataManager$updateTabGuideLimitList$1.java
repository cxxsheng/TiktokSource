package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.datamanager;

import X.C0CW1;
import X.C1790490waK;
import X.C1AS2;
import X.InterfaceC1790950wb4;
import X.InterfaceC1791130wbM;
import com.ss.android.ugc.aweme.feed.api.FeedApi;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.Constants;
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
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.datamanager.FeedTabGuideDataManager$updateTabGuideLimitList$1", f = "FeedTabGuideDataManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class FeedTabGuideDataManager$updateTabGuideLimitList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC1791130wbM $pizzaEngine;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedTabGuideDataManager$updateTabGuideLimitList$1(InterfaceC1791130wbM interfaceC1791130wbM, Continuation<? super FeedTabGuideDataManager$updateTabGuideLimitList$1> continuation) {
        super(2, continuation);
        this.$pizzaEngine = interfaceC1791130wbM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedTabGuideDataManager$updateTabGuideLimitList$1(this.$pizzaEngine, continuation);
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
            long jCurrentTimeMillis = System.currentTimeMillis();
            List<C1790490waK> listLJII = this.$pizzaEngine.LJII("tab_guide_btn");
            ArrayList arrayList = new ArrayList();
            for (C1790490waK c1790490waK : listLJII) {
                InterfaceC1791130wbM interfaceC1791130wbM = FeedTabGuideDataManager.LIZ;
                InterfaceC1790950wb4 interfaceC1790950wb4LIZ = FeedTabGuideDataManager.LIZ(c1790490waK.LIZIZ());
                if (interfaceC1790950wb4LIZ != null) {
                    arrayList.add(interfaceC1790950wb4LIZ);
                }
            }
            List<C1790490waK> listLJII2 = this.$pizzaEngine.LJII("tab_guide_label");
            ArrayList arrayList2 = new ArrayList();
            for (C1790490waK c1790490waK2 : listLJII2) {
                InterfaceC1791130wbM interfaceC1791130wbM2 = FeedTabGuideDataManager.LIZ;
                InterfaceC1790950wb4 interfaceC1790950wb4LIZ2 = FeedTabGuideDataManager.LIZ(c1790490waK2.LIZIZ());
                if (interfaceC1790950wb4LIZ2 != null) {
                    arrayList2.add(interfaceC1790950wb4LIZ2);
                }
            }
            C1AS2 c1as2 = C1AS2.LIZIZ;
            StringBuilder sb = new StringBuilder("updateTabGuideLimitList buttonComponentList ");
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList3.add(((InterfaceC1790950wb4) it.next()).id());
            }
            sb.append(arrayList3);
            sb.append(", labelComponentList ");
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((InterfaceC1790950wb4) it2.next()).id());
            }
            sb.append(arrayList4);
            c1as2.LIZLLL("FeedTabGuideDataManager", sb.toString());
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            InterfaceC1791130wbM interfaceC1791130wbM3 = this.$pizzaEngine;
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                InterfaceC1790950wb4 interfaceC1790950wb4 = (InterfaceC1790950wb4) it3.next();
                if (interfaceC1791130wbM3.LJI(interfaceC1790950wb4).LIZ != 0) {
                    arrayList5.add(interfaceC1790950wb4.id());
                }
            }
            InterfaceC1791130wbM interfaceC1791130wbM4 = this.$pizzaEngine;
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                InterfaceC1790950wb4 interfaceC1790950wb42 = (InterfaceC1790950wb4) it4.next();
                if (interfaceC1791130wbM4.LJI(interfaceC1790950wb42).LIZ != 0) {
                    arrayList6.add(interfaceC1790950wb42.id());
                }
            }
            InterfaceC1791130wbM interfaceC1791130wbM5 = FeedTabGuideDataManager.LIZ;
            StringBuilder sb2 = new StringBuilder();
            Iterator it5 = arrayList5.iterator();
            int i = 0;
            int i2 = 0;
            while (it5.hasNext()) {
                Object next = it5.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                sb2.append((String) next);
                if (i2 != arrayList5.size() - 1) {
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                i2 = i3;
            }
            StringBuilder sb3 = new StringBuilder();
            Iterator it6 = arrayList6.iterator();
            while (it6.hasNext()) {
                Object next2 = it6.next();
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                sb3.append((String) next2);
                if (i != arrayList6.size() - 1) {
                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                i = i4;
            }
            String json = GsonUtil.toJson(new C0CW1(sb2.toString(), sb3.toString()));
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            C1AS2.LIZIZ.LIZLLL("FeedTabGuideDataManager", "updateTabGuideLimitList cost " + jCurrentTimeMillis2 + ", buttonLimitList " + arrayList5 + "， labelLimitList " + arrayList6 + " limitStr " + json);
            FeedApi.LJIIJJI = json;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
