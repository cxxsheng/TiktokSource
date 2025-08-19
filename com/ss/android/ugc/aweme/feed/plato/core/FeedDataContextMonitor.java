package com.ss.android.ugc.aweme.feed.plato.core;

import X.C083V;
import X.C1963607fr;
import X.InterfaceC1021000cZD;
import X.InterfaceC1024010ce4;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.data.FeedDataContextHandleOptExperiment;
import com.ss.android.ugc.aweme.feed.data.FeedDataOperation;
import com.ss.android.ugc.aweme.feed.listener.DeleteParams;
import com.ss.android.ugc.aweme.feed.listener.InsertResult;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.FeedDataContextMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS166S1200000_40;
import kotlin.jvm.internal.ALambdaS39S1201000_40;
import kotlin.jvm.internal.ALambdaS3S1202000_40;
import kotlin.jvm.internal.ALambdaS78S2100000_40;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedDataContextMonitor {
    public static final /* synthetic */ int LIZ = 0;

    public static final class IFeedDataContextDelegate implements IFeedDataContext {
        public final String LIZ;
        public final IFeedDataContext LIZIZ;
        public final Lazy LIZJ;

        @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext
        public final Aweme LIZIZ(int i) {
            return this.LIZIZ.LIZIZ(i);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext
        public final boolean LIZJ() {
            return this.LIZIZ.LIZJ();
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext
        public final int LIZLLL() {
            return this.LIZIZ.LIZLLL();
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext
        public final void LJI(Aweme aweme, String str, boolean z) {
            this.LIZIZ.LJI(aweme, str, z);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext
        public final void LJII(InterfaceC1021000cZD interfaceC1021000cZD) {
            this.LIZIZ.LJII(interfaceC1021000cZD);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext
        public final int getAwemePosition(String str) {
            return this.LIZIZ.getAwemePosition(str);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext
        public final Aweme getCurrentItem() {
            return this.LIZIZ.getCurrentItem();
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext
        public final int getCurrentPosition() {
            return this.LIZIZ.getCurrentPosition();
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext
        public final Aweme getItem(int i) {
            return this.LIZIZ.getItem(i);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext
        public final int getItemCount() {
            return this.LIZIZ.getItemCount();
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext
        public final boolean hasMore() {
            return this.LIZIZ.hasMore();
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext
        public final List<Aweme> v3() {
            return this.LIZIZ.v3();
        }

        public static Object LJIILLIIL(final Function0 function0) {
            if (((Boolean) FeedDataContextHandleOptExperiment.LIZ.getValue()).booleanValue()) {
                if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                    return function0.invoke();
                }
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.07pZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        function0.invoke();
                    }
                });
                return null;
            }
            return function0.invoke();
        }

        public IFeedDataContextDelegate(String eventType, C1963607fr iFeedDataContext) {
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            Intrinsics.checkNotNullParameter(iFeedDataContext, "iFeedDataContext");
            this.LIZ = eventType;
            this.LIZIZ = iFeedDataContext;
            this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 375));
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext
        public final C083V LIZ(DeleteParams deleteParams, String business) {
            Intrinsics.checkNotNullParameter(deleteParams, "deleteParams");
            Intrinsics.checkNotNullParameter(business, "business");
            return (C083V) LJIILLIIL(new ALambdaS166S1200000_40(this, business, deleteParams, 3));
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext
        public final C083V LJIIJ(String str, String business) {
            Intrinsics.checkNotNullParameter(business, "business");
            return (C083V) LJIILLIIL(new ALambdaS78S2100000_40(this, business, str, 1));
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext
        public final C083V LJIILIIL(String str, String business) {
            Intrinsics.checkNotNullParameter(business, "business");
            return (C083V) LJIILLIIL(new ALambdaS78S2100000_40(this, business, str, 2));
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext
        public final InsertResult LJ(int i, String business, List itemList) {
            Intrinsics.checkNotNullParameter(itemList, "itemList");
            Intrinsics.checkNotNullParameter(business, "business");
            return (InsertResult) LJIILLIIL(new ALambdaS39S1201000_40(this, (IFeedDataContextDelegate) business, (String) itemList, (List<Aweme>) i, 2));
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext
        public final InsertResult LJIIJJI(String business, Aweme item, int i) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(business, "business");
            return (InsertResult) LJIILLIIL(new ALambdaS39S1201000_40(this, business, item, i, 1));
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext
        public final ReplaceResult LJIILJJIL(String business, Aweme item, int i) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(business, "business");
            return (ReplaceResult) LJIILLIIL(new ALambdaS39S1201000_40(this, business, item, i, 4));
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext
        public final InsertResult LJIILL(String business, Aweme item, int i) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(business, "business");
            return (InsertResult) LJIILLIIL(new ALambdaS39S1201000_40(this, business, item, i, 0));
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext
        public final boolean LJFF(String business, Aweme aweme, int i) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(business, "business");
            Boolean bool = (Boolean) LJIILLIIL(new ALambdaS39S1201000_40(this, business, aweme, i, 5));
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext
        public final boolean LJIIIIZZ(int i, String business, List itemList) {
            Intrinsics.checkNotNullParameter(itemList, "itemList");
            Intrinsics.checkNotNullParameter(business, "business");
            Boolean bool = (Boolean) LJIILLIIL(new ALambdaS39S1201000_40(this, (IFeedDataContextDelegate) business, (String) itemList, (List<Aweme>) i, 3));
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        public final <T> T LJIIZILJ(String str, String str2, Function1<? super FeedDataOperation, ? extends T> function1) {
            FeedDataOperation feedDataOperationLJI;
            InterfaceC1024010ce4 interfaceC1024010ce4 = (InterfaceC1024010ce4) this.LIZJ.getValue();
            if (interfaceC1024010ce4 != null) {
                feedDataOperationLJI = interfaceC1024010ce4.LJI(str, str2);
                if (feedDataOperationLJI != null) {
                    String name = ThreadMethodProxy.currentThread().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    feedDataOperationLJI.appendParam("thread", name);
                }
            } else {
                feedDataOperationLJI = null;
            }
            InterfaceC1024010ce4 interfaceC1024010ce42 = (InterfaceC1024010ce4) this.LIZJ.getValue();
            if (interfaceC1024010ce42 != null) {
                interfaceC1024010ce42.LJ(feedDataOperationLJI, this.LIZIZ);
            }
            T tInvoke = function1.invoke(feedDataOperationLJI);
            InterfaceC1024010ce4 interfaceC1024010ce43 = (InterfaceC1024010ce4) this.LIZJ.getValue();
            if (interfaceC1024010ce43 != null) {
                interfaceC1024010ce43.LIZLLL(feedDataOperationLJI, this.LIZIZ);
            }
            return tInvoke;
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext
        public final ReplaceResult LJIIIZ(int i, int i2, String business, List itemList) {
            Intrinsics.checkNotNullParameter(itemList, "itemList");
            Intrinsics.checkNotNullParameter(business, "business");
            return (ReplaceResult) LJIILLIIL(new ALambdaS3S1202000_40(this, (IFeedDataContextDelegate) business, (String) itemList, (List<Aweme>) i, i2, 0));
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext
        public final ReplaceResult LJIIL(final int i, final int i2, final String business, final boolean z, final List itemList) {
            Intrinsics.checkNotNullParameter(itemList, "itemList");
            Intrinsics.checkNotNullParameter(business, "business");
            return (ReplaceResult) LJIILLIIL(new Function0<ReplaceResult>() { // from class: com.ss.android.ugc.aweme.feed.plato.core.FeedDataContextMonitor$IFeedDataContextDelegate$replaceItems$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ ReplaceResult invoke() {
                    final FeedDataContextMonitor.IFeedDataContextDelegate iFeedDataContextDelegate = this.this$0;
                    final String str = business;
                    final List<Aweme> list = itemList;
                    final int i3 = i;
                    final int i4 = i2;
                    final boolean z2 = z;
                    return (ReplaceResult) iFeedDataContextDelegate.LJIIZILJ(str, "replaceItems", new Function1<FeedDataOperation, ReplaceResult>() { // from class: com.ss.android.ugc.aweme.feed.plato.core.FeedDataContextMonitor$IFeedDataContextDelegate$replaceItems$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ ReplaceResult invoke(FeedDataOperation feedDataOperation) {
                            String string;
                            FeedDataOperation feedDataOperation2 = feedDataOperation;
                            ReplaceResult replaceResultLJIIL = iFeedDataContextDelegate.LIZIZ.LJIIL(i3, i4, str, z2, list);
                            int i5 = i3;
                            List<Aweme> list2 = list;
                            if (feedDataOperation2 != null) {
                                if (replaceResultLJIIL == null || (string = Integer.valueOf(replaceResultLJIIL.LIZ).toString()) == null) {
                                    string = "-999";
                                }
                                feedDataOperation2.appendParam("status_code", string);
                                feedDataOperation2.appendParam("position", String.valueOf(i5));
                                feedDataOperation2.appendParam("size", String.valueOf(list2.size()));
                                ArrayList arrayList = new ArrayList(list2);
                                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    arrayList2.add(((Aweme) it.next()).getAid());
                                }
                                feedDataOperation2.appendParam("aid", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                            }
                            return replaceResultLJIIL;
                        }
                    });
                }
            });
        }
    }
}
