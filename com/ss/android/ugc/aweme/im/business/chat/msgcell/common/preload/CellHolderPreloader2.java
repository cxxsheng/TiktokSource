package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.preload;

import X.C1710780uVl;
import X.C1715460udJ;
import android.content.Context;
import com.bytedance.im.core.utils.IImHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.ContainerFactory;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.preload.CellHolderPreloader2;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.loader.NitaPreloader;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class CellHolderPreloader2 {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(387));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(388));
    public static final ConcurrentHashMap<Integer, LinkedBlockingQueue<C1710780uVl>> LIZJ = new ConcurrentHashMap<>();

    public static void LIZ(final int i, final int i2) {
        NitaPreloader.LIZIZ.getClass();
        C1715460udJ.LIZ(NitaPreloader.LIZJ, null, new Function1<Context, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.preload.CellHolderPreloader2$callPreloadCell$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Context context) {
                final Context context2 = context;
                if (context2 != null) {
                    Lazy lazy = CellHolderPreloader2.LIZ;
                    final int i3 = i;
                    final int i4 = i2;
                    ((IImHandler) CellHolderPreloader2.LIZIZ.getValue()).post(new Runnable() { // from class: X.0uVm
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1710780uVl c1710780uVl;
                            C1712500uYX.LIZIZ.getClass();
                            if (C01G3.LIZ(2) && C1712500uYX.LIZLLL == null) {
                                return;
                            }
                            ConcurrentHashMap<Integer, LinkedBlockingQueue<C1710780uVl>> concurrentHashMap = CellHolderPreloader2.LIZJ;
                            LinkedBlockingQueue<C1710780uVl> linkedBlockingQueue = concurrentHashMap.get(Integer.valueOf(i3));
                            if (linkedBlockingQueue == null) {
                                int i5 = i3;
                                synchronized (concurrentHashMap) {
                                    linkedBlockingQueue = concurrentHashMap.get(Integer.valueOf(i5));
                                    if (linkedBlockingQueue == null) {
                                        linkedBlockingQueue = new LinkedBlockingQueue<>();
                                    }
                                    Integer numValueOf = Integer.valueOf(i5);
                                    Intrinsics.checkNotNull(linkedBlockingQueue);
                                    concurrentHashMap.put(numValueOf, linkedBlockingQueue);
                                }
                            }
                            Context context3 = context2;
                            int i6 = i3;
                            int i7 = i4;
                            List listLIZ = C632220OkD.LIZ(i6);
                            if (listLIZ.isEmpty()) {
                                c1710780uVl = null;
                            } else {
                                List listLIZ2 = ContainerFactory.LIZ(i6);
                                C1710830uVq c1710830uVq = C1710830uVq.LIZ;
                                c1710780uVl = new C1710780uVl(C1710830uVq.LIZIZ(context3), new C1710650uVY(i7), listLIZ, listLIZ2, new LinkedBlockingQueue());
                                c1710780uVl.LJ.add(new ALambdaS918S0100000_34(c1710780uVl, 624));
                                Iterator<T> it = c1710780uVl.LIZJ.iterator();
                                while (it.hasNext()) {
                                    c1710780uVl.LJ.add(new ALambdaS507S0200000_34((InterfaceC1710670uVa) it.next(), (InterfaceC1710670uVa<?>) c1710780uVl, (C1710780uVl) 76));
                                }
                                Iterator<T> it2 = c1710780uVl.LIZLLL.iterator();
                                while (it2.hasNext()) {
                                    c1710780uVl.LJ.add(new ALambdaS507S0200000_34((InterfaceC1710680uVb) it2.next(), c1710780uVl, 77));
                                }
                                C1710830uVq c1710830uVq2 = C1710830uVq.LIZ;
                                Context context4 = c1710780uVl.LIZ.getContext();
                                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                                Context contextLIZJ = c1710830uVq2.LIZJ(context4);
                                while (!c1710780uVl.LJ.isEmpty()) {
                                    Function1<Context, Unit> function1Poll = c1710780uVl.LJ.poll();
                                    if (function1Poll != null) {
                                        function1Poll.invoke(contextLIZJ);
                                    }
                                }
                            }
                            IMModuleTag iMModuleTag = IMModuleTag.CHAT_PROFILE_CELL;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("缓存 viewType = ");
                            sb.append(i3);
                            sb.append(", rootViewType = ");
                            sb.append(i4);
                            sb.append(", cache = ");
                            sb.append(c1710780uVl);
                            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                            if (c1710780uVl != null) {
                                linkedBlockingQueue.add(c1710780uVl);
                            }
                            C1712500uYX.LIZIZ.getClass();
                            C01G3.LIZ(2);
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        });
    }
}
