package com.ss.android.ecom.pigeon.message.datasource.impl;

import X.C1100690edk;
import X.C1100720edn;
import android.os.SystemClock;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ecom.pigeon.base.utils.PigeonUtils;
import com.ss.android.ecom.pigeon.base.utils.TimeSyncHelper;
import com.ss.android.ecom.pigeon.conv.channel.IScopedPigeonMessageObserver;
import com.ss.android.ecom.pigeon.conv.model.IConversationModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyReceiveMsgExtra;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxySendMetrics;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import com.ss.android.ecom.pigeon.message.model.PigeonReceiveMsgExtra;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class AbsMessageDataSource$imProxyMessageObserver$1 implements IMProxyMessageObserver {
    public final /* synthetic */ AbsMessageDataSource<CONV_TYPE, MSG_TYPE> LIZ;

    public AbsMessageDataSource$imProxyMessageObserver$1(AbsMessageDataSource<CONV_TYPE, MSG_TYPE> absMessageDataSource) {
        this.LIZ = absMessageDataSource;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver
    public final void onDelMessage(IMProxyMessage iMProxyMessage) {
        if (iMProxyMessage == null) {
            return;
        }
        AbsMessageDataSource<CONV_TYPE, MSG_TYPE> absMessageDataSource = this.LIZ;
        absMessageDataSource.getClass();
        IMessageModel iMessageModelMapMessage = absMessageDataSource.LJ().mapMessage(iMProxyMessage);
        IScopedPigeonMessageObserver<CONV_TYPE, MSG_TYPE> iScopedPigeonMessageObserver = this.LIZ.LJI;
        if (iScopedPigeonMessageObserver != 0) {
            iScopedPigeonMessageObserver.onUpdateMessage(iMessageModelMapMessage, 10001);
        }
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver
    public final void onRecallMessage(IMProxyMessage iMProxyMessage) {
        if (iMProxyMessage == null) {
            return;
        }
        AbsMessageDataSource<CONV_TYPE, MSG_TYPE> absMessageDataSource = this.LIZ;
        absMessageDataSource.getClass();
        IMessageModel iMessageModelMapMessage = absMessageDataSource.LJ().mapMessage(iMProxyMessage);
        IScopedPigeonMessageObserver<CONV_TYPE, MSG_TYPE> iScopedPigeonMessageObserver = this.LIZ.LJI;
        if (iScopedPigeonMessageObserver != 0) {
            iScopedPigeonMessageObserver.onUpdateMessage(iMessageModelMapMessage, BuildConfig.VERSION_CODE);
        }
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver
    public final void onAddMessage(int i, IMProxyMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        AbsMessageDataSource<CONV_TYPE, MSG_TYPE> absMessageDataSource = this.LIZ;
        absMessageDataSource.getClass();
        IMessageModel iMessageModelMapMessage = absMessageDataSource.LJ().mapMessage(message);
        IScopedPigeonMessageObserver<CONV_TYPE, MSG_TYPE> iScopedPigeonMessageObserver = this.LIZ.LJI;
        if (iScopedPigeonMessageObserver != 0) {
            iScopedPigeonMessageObserver.onAddMessage(iMessageModelMapMessage);
        }
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver
    public final void onLoadNewer(List<? extends IMProxyMessage> list, boolean z) {
        if (z) {
            if (list == null) {
                IScopedPigeonMessageObserver<CONV_TYPE, MSG_TYPE> iScopedPigeonMessageObserver = this.LIZ.LJI;
                if (iScopedPigeonMessageObserver != 0) {
                    iScopedPigeonMessageObserver.onLoadHistoryNewerMessage(CollectionsKt__CollectionsKt.emptyList());
                    return;
                }
                return;
            }
            AbsMessageDataSource<CONV_TYPE, MSG_TYPE> absMessageDataSource = this.LIZ;
            absMessageDataSource.getClass();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(absMessageDataSource.LJ().mapMessage((IMProxyMessage) it.next()));
            }
            IScopedPigeonMessageObserver<CONV_TYPE, MSG_TYPE> iScopedPigeonMessageObserver2 = this.LIZ.LJI;
            if (iScopedPigeonMessageObserver2 != 0) {
                iScopedPigeonMessageObserver2.onLoadHistoryNewerMessage(arrayList);
                return;
            }
            return;
        }
        IScopedPigeonMessageObserver<CONV_TYPE, MSG_TYPE> iScopedPigeonMessageObserver3 = this.LIZ.LJI;
        if (iScopedPigeonMessageObserver3 != 0) {
            iScopedPigeonMessageObserver3.onLoadHistoryNewerMessage(CollectionsKt__CollectionsKt.emptyList());
        }
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver
    public final void onLoadOlder(List<? extends IMProxyMessage> list, boolean z) {
        IScopedPigeonMessageObserver<CONV_TYPE, MSG_TYPE> iScopedPigeonMessageObserver;
        AbsMessageDataSource<CONV_TYPE, MSG_TYPE> absMessageDataSource = this.LIZ;
        boolean z2 = false;
        if (absMessageDataSource.LJ && absMessageDataSource.LIZLLL.LIZIZ) {
            if (list == null) {
                list = CollectionsKt__CollectionsKt.emptyList();
            }
            this.LIZ.LJIILIIL(absMessageDataSource.LJIIJ(list));
            this.LIZ.LJ = false;
            return;
        }
        if (z) {
            if (list == null) {
                IScopedPigeonMessageObserver<CONV_TYPE, MSG_TYPE> iScopedPigeonMessageObserver2 = absMessageDataSource.LJI;
                if (iScopedPigeonMessageObserver2 != 0) {
                    iScopedPigeonMessageObserver2.onLoadHistoryMessage(CollectionsKt__CollectionsKt.emptyList(), false);
                    return;
                }
                return;
            }
            List listLJIIIZ = absMessageDataSource.LJIIIZ(list, z);
            IConversationModel currentConversation = this.LIZ.getCurrentConversation();
            if (currentConversation != null && (iScopedPigeonMessageObserver = this.LIZ.LJI) != 0) {
                if ((!list.isEmpty()) || currentConversation.getHasMore()) {
                    z2 = true;
                }
                iScopedPigeonMessageObserver.onLoadHistoryMessage(listLJIIIZ, z2);
                return;
            }
            return;
        }
        IScopedPigeonMessageObserver<CONV_TYPE, MSG_TYPE> iScopedPigeonMessageObserver3 = absMessageDataSource.LJI;
        if (iScopedPigeonMessageObserver3 != 0) {
            iScopedPigeonMessageObserver3.onLoadHistoryMessage(CollectionsKt__CollectionsKt.emptyList(), true);
        }
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver
    public final void onQueryMessage(List<? extends IMProxyMessage> list, int i, String str) {
        if (list == null) {
            return;
        }
        if (list.isEmpty()) {
            AbsMessageDataSource<CONV_TYPE, MSG_TYPE> absMessageDataSource = this.LIZ;
            if (absMessageDataSource.LIZLLL.LIZIZ) {
                absMessageDataSource.LJ = true;
                return;
            }
        }
        this.LIZ.LJIILIIL(this.LIZ.LJIIJ(list));
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver
    public final void onGetMessage(List<? extends IMProxyMessage> list, int i, IMProxyReceiveMsgExtra extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (list == null) {
            return;
        }
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        List<IMessageModel> listLJIIIIZZ = this.LIZ.LJIIIIZZ(i, list);
        AbsMessageDataSource<CONV_TYPE, MSG_TYPE> absMessageDataSource = this.LIZ;
        for (IMessageModel message : listLJIIIIZZ) {
            C1100690edk c1100690edk = new C1100690edk();
            c1100690edk.LIZJ = Integer.valueOf(i);
            Intrinsics.checkNotNullParameter(message, "message");
            c1100690edk.LIZIZ = message;
            c1100690edk.LIZLLL = extra;
            long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
            long serverTime = TimeSyncHelper.INSTANCE.getServerTime();
            c1100690edk.LJ = jElapsedRealtimeNanos;
            c1100690edk.LJFF = jElapsedRealtimeNanos2;
            c1100690edk.LJI = serverTime;
            IScopedPigeonMessageObserver<CONV_TYPE, MSG_TYPE> iScopedPigeonMessageObserver = absMessageDataSource.LJI;
            if (iScopedPigeonMessageObserver != 0) {
                PigeonReceiveMsgExtra pigeonReceiveMsgExtra = new PigeonReceiveMsgExtra(extra, c1100690edk.LIZ());
                pigeonReceiveMsgExtra.LIZJ = serverTime;
                iScopedPigeonMessageObserver.onGetMessage(message, i, pigeonReceiveMsgExtra);
            }
        }
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver
    public final void onUpdateMessage(List<? extends IMProxyMessage> list, Map<String, Map<String, String>> map, int i) {
        if (list == null) {
            return;
        }
        AbsMessageDataSource<CONV_TYPE, MSG_TYPE> absMessageDataSource = this.LIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((IMProxyMessage) obj).getSvrStatus() == 0) {
                arrayList.add(obj);
            }
        }
        absMessageDataSource.getClass();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(absMessageDataSource.LJ().mapMessage((IMProxyMessage) it.next()));
        }
        AbsMessageDataSource<CONV_TYPE, MSG_TYPE> absMessageDataSource2 = this.LIZ;
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            IMessageModel iMessageModel = (IMessageModel) it2.next();
            IScopedPigeonMessageObserver<CONV_TYPE, MSG_TYPE> iScopedPigeonMessageObserver = absMessageDataSource2.LJI;
            if (iScopedPigeonMessageObserver != 0) {
                PigeonUtils.INSTANCE.getClass();
                iScopedPigeonMessageObserver.onUpdateMessage(iMessageModel, PigeonUtils.LIZIZ(iMessageModel, map));
            }
        }
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver
    public final void onSendMessage(int i, IMProxyMessage message, IMProxySendMetrics proxyMetrics) throws JSONException {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(proxyMetrics, "proxyMetrics");
        AbsMessageDataSource<CONV_TYPE, MSG_TYPE> absMessageDataSource = this.LIZ;
        absMessageDataSource.getClass();
        IMessageModel iMessageModelMapMessage = absMessageDataSource.LJ().mapMessage(message);
        IScopedPigeonMessageObserver<CONV_TYPE, MSG_TYPE> iScopedPigeonMessageObserver = this.LIZ.LJI;
        if (iScopedPigeonMessageObserver != 0) {
            iScopedPigeonMessageObserver.onUpdateMessage(iMessageModelMapMessage, 10000);
        }
        if (proxyMetrics.getSdkCost() >= 0) {
            this.LIZ.LJII("im_online_message_send_event", message, proxyMetrics, false);
            this.LIZ.LJ().getPigeonOptions().getClass();
            String str = null;
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AbsMessageDataSource$imProxyMessageObserver$1$onSendMessage$1(this.LIZ, message, proxyMetrics, null), 3, null);
            this.LIZ.LJII("send_message_result", message, proxyMetrics, true);
            AbsMessageDataSource<CONV_TYPE, MSG_TYPE> absMessageDataSource2 = this.LIZ;
            absMessageDataSource2.getClass();
            int msgStatus = message.getMsgStatus();
            String str2 = ProfileManager.VERSION;
            if (msgStatus == 3) {
                absMessageDataSource2.LJFF++;
                str = "0";
            } else if (message.getMsgStatus() == 2) {
                absMessageDataSource2.LJFF = 0;
                str = ProfileManager.VERSION;
            }
            if (absMessageDataSource2.LJFF >= 5) {
                absMessageDataSource2.LJFF = 0;
                String uuid = message.getExt().get("message_client_id");
                String str3 = "";
                if (uuid == null && (uuid = message.getUUID()) == null) {
                    uuid = "";
                }
                C1100720edn c1100720edn = new C1100720edn(absMessageDataSource2.LJ().getDepContext(), "message_send_fails_continuously");
                if (!proxyMetrics.isWs()) {
                    str2 = "2";
                }
                c1100720edn.LIZ(str2, "via");
                c1100720edn.LIZ(str, "success");
                String str4 = message.getLocalExt().get("s:send_response_extra_code");
                if (str4 == null && (str4 = message.getLocalExt().get("s:err_code")) == null) {
                    str4 = "";
                }
                c1100720edn.LIZ(str4, "code");
                c1100720edn.LIZ(str4, "status");
                c1100720edn.LIZIZ(str4, "error_code");
                ((JSONObject) c1100720edn.LJ.getValue()).put("span", Long.valueOf(proxyMetrics.getSdkCost()));
                String str5 = message.getLocalExt().get("s:log_id");
                if (str5 == null) {
                    str5 = "";
                }
                c1100720edn.LIZIZ(str5, "m_log_id");
                c1100720edn.LIZIZ(uuid, "message_client_id");
                c1100720edn.LIZIZ(uuid, "client_message_id");
                String str6 = message.getLocalExt().get("s:send_response_check_code");
                if (str6 != null) {
                    str3 = str6;
                }
                c1100720edn.LIZIZ(str3, "check_code");
                c1100720edn.LIZJ();
            }
        }
    }
}
