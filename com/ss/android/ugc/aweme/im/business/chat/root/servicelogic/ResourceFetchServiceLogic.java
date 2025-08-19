package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C1709880uUJ;
import X.C1709890uUK;
import X.C1712280uYB;
import X.C1736990vC2;
import X.C1737240vCR;
import X.InterfaceC1728110uxi;
import Y.ACallableS4S2200000_34;
import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.abtest.IMLazyDownloadResources;
import com.ss.android.ugc.aweme.im.commonresource.CommonResourceManager;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.resource.IMResourceManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ResourceFetchServiceLogic extends RipsServiceLogic {
    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        IMResourceManager iMResourceManager = IMResourceManager.LIZ;
        BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ResourceFetchServiceLogic.onCreate.1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        };
        iMResourceManager.getClass();
        IMResourceManager.LIZ(bDNetworkTagContextProviderAdapter, false, null, true);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onBootFinished() {
        super.onBootFinished();
        if (IMLazyDownloadResources.LIZ()) {
            C1736990vC2 c1736990vC2 = CommonResourceManager.LIZ;
            String scene = CommonResourceManager.SceneFrom.SCENE_STRATEGY.getValue();
            Intrinsics.checkNotNullParameter(scene, "scene");
            C1736990vC2 c1736990vC22 = CommonResourceManager.LIZ;
            c1736990vC22.getClass();
            List list = (List) ((LinkedHashMap) c1736990vC22.LIZIZ).get(scene);
            if (list != null && !list.isEmpty()) {
                ImTask.callInBackground("CommonResourceLoader_loadRemoteResourcesInner", new ACallableS4S2200000_34(CollectionsKt___CollectionsKt.toMutableList((Collection) list), "enter_chat", scene, c1736990vC22, 1));
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadRemoteCommonResourceEnterChat, isColdStartRequest ");
                sb.append(false);
                sb.append(" ,triggerType ");
                sb.append("enter_chat");
                sb.append(", remoteResources is empty");
                IMLog.i(StringBuilderCache.release(sb));
            }
            IMResourceManager.LJIIJ();
            EmojiServiceProxy.get().LJJIL();
            C1737240vCR.LIZ.LJIILLIIL();
        }
        final C1709890uUK c1709890uUKLIZ = C1712280uYB.LIZ();
        Map<String, C1709880uUJ> mapLIZ = c1709890uUKLIZ.LIZ();
        if (mapLIZ != null && !mapLIZ.isEmpty()) {
            ImThreadManager.LJFF().execute(new Runnable() { // from class: X.0uUI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    for (Map.Entry<String, C1709880uUJ> entry : c1709890uUKLIZ.LIZ().entrySet()) {
                        String strLIZ = entry.getValue().LIZ();
                        if (strLIZ != null && strLIZ.length() != 0) {
                            UrlModel urlModel = new UrlModel();
                            urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(strLIZ));
                            ImFrescoHelper.LJJIJIL(urlModel, Bitmap.Config.RGB_565, C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache(), C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache(), false, "ImFrescoHelper.loadUrlModelWithPreCache");
                        }
                        String strLIZIZ = entry.getValue().LIZIZ();
                        if (strLIZIZ != null && strLIZIZ.length() != 0) {
                            UrlModel urlModel2 = new UrlModel();
                            urlModel2.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(strLIZ));
                            ImFrescoHelper.LJJIJIL(urlModel2, Bitmap.Config.RGB_565, C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache(), C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache(), false, "ImFrescoHelper.loadUrlModelWithPreCache");
                        }
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResourceFetchServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        getInjectionAware().get(SessionInfo.class, null);
    }
}
