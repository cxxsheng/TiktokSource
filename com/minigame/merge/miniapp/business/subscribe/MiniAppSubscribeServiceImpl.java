package com.minigame.merge.miniapp.business.subscribe;

import X.C0J9U;
import android.util.ArrayMap;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.MiniAppSubscribeMessageService;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.entity.SubscribeMsgError;
import com.minigame.merge.miniapp.subscribe.SubscribeMsgService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public final class MiniAppSubscribeServiceImpl extends MiniAppSubscribeMessageService {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppSubscribeServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.subscribe.MiniAppSubscribeMessageService
    public void requestSubScribeMessage(final JSONArray templateIdArray, final ExtendDataFetchListener<ArrayMap<String, String>, SubscribeMsgError> subScribeMessageCallback) {
        Intrinsics.checkNotNullParameter(templateIdArray, "templateIdArray");
        Intrinsics.checkNotNullParameter(subScribeMessageCallback, "subScribeMessageCallback");
        C0J9U.LJFF(new Runnable() { // from class: X.0JLc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final C494630JLe c494630JLe = new C494630JLe(this.a.getAppContext());
                JSONArray jSONArray = templateIdArray;
                ExtendDataFetchListener<ArrayMap<String, String>, SubscribeMsgError> extendDataFetchListener = subScribeMessageCallback;
                c494630JLe.LIZIZ = extendDataFetchListener;
                SubscribeMsgService subscribeMsgService = c494630JLe.LIZLLL;
                if (subscribeMsgService == null) {
                    if (extendDataFetchListener != null) {
                        extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createInternalError("service not found"));
                    }
                } else {
                    subscribeMsgService.initAuthShowInfo(jSONArray, new InterfaceC492220JBx() { // from class: X.0JLl
                        @Override // X.InterfaceC492220JBx
                        public final void LIZLLL(C0JC0 c0jc0, C492210JBw c492210JBw, ArrayMap<String, C492190JBu> arrayMap) {
                        }

                        @Override // X.InterfaceC492220JBx
                        public void LIZJ(String str) {
                            ExtendDataFetchListener<ArrayMap<String, String>, SubscribeMsgError> extendDataFetchListener2 = c494630JLe.LIZIZ;
                            if (extendDataFetchListener2 != null) {
                                extendDataFetchListener2.onCompleted(ExtendDataFetchResult.createCustomizeFail(SubscribeMsgError.NETWORK_ERROR));
                            }
                        }

                        @Override // X.InterfaceC492220JBx
                        public void onInternalError(String str) {
                            ExtendDataFetchListener<ArrayMap<String, String>, SubscribeMsgError> extendDataFetchListener2 = c494630JLe.LIZIZ;
                            if (extendDataFetchListener2 != null) {
                                extendDataFetchListener2.onCompleted(ExtendDataFetchResult.Companion.createInternalError(str));
                            }
                        }

                        @Override // X.InterfaceC492220JBx
                        public void LIZIZ(SubscribeMsgError subscribeMsgError, String str) {
                            ExtendDataFetchListener<ArrayMap<String, String>, SubscribeMsgError> extendDataFetchListener2 = c494630JLe.LIZIZ;
                            if (extendDataFetchListener2 != null) {
                                extendDataFetchListener2.onCompleted(ExtendDataFetchResult.createCustomizeFail(subscribeMsgError, str));
                            }
                        }
                    }, new C494620JLd(c494630JLe, jSONArray));
                }
            }
        }, ThreadPools.defaults(), true);
    }
}
