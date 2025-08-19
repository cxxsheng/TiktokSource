package com.bytedance.xbridge.cn.gen;

import X.AbstractC886360Yj9;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes15.dex */
public class xbridge2_Creator_refreshAwemeList {
    public static IDLXBridgeMethod create() {
        return new AbstractC886360Yj9() { // from class: X.0YjA
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) throws NumberFormatException {
                InterfaceC886380YjB params = (InterfaceC886380YjB) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String sessionId = params.getSessionId();
                final List<Object> awemeList = params.getAwemeList();
                if (sessionId == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "sessionId is null", null, 4, null);
                    return;
                }
                if (awemeList == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "awemeList is null", null, 4, null);
                    return;
                }
                try {
                    final int i = Integer.parseInt(sessionId);
                    final Gson gson = GsonUtil.getGson();
                    Task.callInBackground(new Callable() { // from class: X.01S3
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            List<Object> list = awemeList;
                            Gson gson2 = gson;
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add(GsonProtectorUtils.fromJson(gson2, GsonProtectorUtils.toJson(gson2, it.next()), Aweme.class));
                            }
                            return new Pair(arrayList, C404380Fmb.LIZ(arrayList));
                        }
                    }).continueWith(new Continuation() { // from class: X.0Yj8
                        @Override // bolts.Continuation
                        public final Object then(Task task) {
                            Pair pair = (Pair) task.getResult();
                            List list = (List) pair.getFirst();
                            List<?> list2 = (List) pair.getSecond();
                            if (!task.isCancelled() && !task.isFaulted()) {
                                C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(i);
                                if (c0yd0LIZIZ == null) {
                                    CompletionBlock<InterfaceC886390YjC> completionBlock = callback;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("can not find lynx data by sessionId: ");
                                    sb.append(i);
                                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, StringBuilderCache.release(sb), null, 4, null);
                                } else {
                                    List<Aweme> awemeList2 = c0yd0LIZIZ.LIZ.getAwemeList();
                                    if (awemeList2 != null) {
                                        awemeList2.clear();
                                    }
                                    List<Aweme> awemeList3 = c0yd0LIZIZ.LIZ.getAwemeList();
                                    if (awemeList3 != null) {
                                        awemeList3.addAll(list);
                                    }
                                    c0yd0LIZIZ.LIZ.setAwemeListRaw(list2);
                                    C0Z5S c0z5s = new C0Z5S();
                                    c0z5s.LJJLIIIJ(null, c0yd0LIZIZ.LIZ.getAwemeList());
                                    C562600LvD.LIZ = c0z5s;
                                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC886390YjC.class)), null, 2, null);
                                }
                            } else {
                                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "illegal awemeList", null, 4, null);
                            }
                            return Unit.INSTANCE;
                        }
                    }, Task.UI_THREAD_EXECUTOR);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xre7", "h", "java/lang/Exception", ProfileManager.VERSION);
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "illegal sessionId", null, 4, null);
                }
            }
        };
    }
}
