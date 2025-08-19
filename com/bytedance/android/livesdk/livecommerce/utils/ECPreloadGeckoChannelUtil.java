package com.bytedance.android.livesdk.livecommerce.utils;

import X.C624970OWm;
import X.C625010OWq;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoClientManager;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.LocalPackageModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes7.dex */
public final class ECPreloadGeckoChannelUtil {
    public static boolean LIZ;
    public static int LIZIZ;

    public static void LIZ() {
        Boolean boolLJIILJJIL;
        C625010OWq c625010OWq = C624970OWm.LIZ.LIZ;
        if (c625010OWq == null || (boolLJIILJJIL = c625010OWq.LJIILJJIL()) == null || !boolLJIILJJIL.booleanValue() || LIZ) {
            return;
        }
        LIZ = true;
        int ec_annie_preload_access_resource_enable_type = LiveSettingKeys.getEC_ANNIE_PRELOAD_ACCESS_RESOURCE_ENABLE_TYPE();
        LIZIZ = ec_annie_preload_access_resource_enable_type;
        if (ec_annie_preload_access_resource_enable_type == 0) {
            return;
        }
        List<String> ec_annie_preload_access_resource_channels_list = LiveSettingKeys.getEC_ANNIE_PRELOAD_ACCESS_RESOURCE_CHANNELS_LIST();
        if (ec_annie_preload_access_resource_channels_list.isEmpty()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new ECPreloadGeckoChannelUtil$startPreload$1(ec_annie_preload_access_resource_channels_list, null), 3, null);
    }

    public static boolean LIZIZ(int i, List channels) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(channels, "channels");
        if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            str = "36723dc3e85a23e701d1697d57de07ed";
        } else {
            str = "5fb33cde3ebff01c8433ddc22aac0816";
        }
        GeckoClient geckoClientFromRegister = GeckoClientManager.INSTANCE.getGeckoClientFromRegister(str);
        if (geckoClientFromRegister == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Map<String, String> accessKeyDirs = GeckoGlobalManager.inst().getAccessKeyDirs();
        if (accessKeyDirs != null) {
            str2 = accessKeyDirs.get(str);
        } else {
            str2 = null;
        }
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            Iterator it = channels.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                String channelPath = ResLoadUtils.getChannelPath(new File(str2), str, str3);
                if (channelPath == null || StringsKt__StringsKt.isBlank(channelPath)) {
                    arrayList.add(str3);
                }
            }
        } else {
            arrayList.addAll(channels);
        }
        if ((!arrayList.isEmpty()) && i == 2) {
            OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
            optionCheckUpdateParams.setListener(new GeckoUpdateListener() { // from class: X.02IJ
                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onLocalNewestVersion(LocalPackageModel localPackageModel) {
                    String channel;
                    super.onLocalNewestVersion(localPackageModel);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onLocalNewestVersion channel: ");
                    if (localPackageModel != null) {
                        channel = localPackageModel.getChannel();
                    } else {
                        channel = null;
                    }
                    sb.append(channel);
                    StringBuilderCache.release(sb);
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onUpdateFailed(UpdatePackage updatePackage, Throwable th) {
                    String channel;
                    super.onUpdateFailed(updatePackage, th);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onUpdateFailed channel: ");
                    if (updatePackage != null) {
                        channel = updatePackage.getChannel();
                    } else {
                        channel = null;
                    }
                    sb.append(channel);
                    StringBuilderCache.release(sb);
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onUpdateSuccess(UpdatePackage updatePackage, long j) {
                    String channel;
                    super.onUpdateSuccess(updatePackage, j);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onUpdateSuccess channel: ");
                    if (updatePackage != null) {
                        channel = updatePackage.getChannel();
                    } else {
                        channel = null;
                    }
                    sb.append(channel);
                    StringBuilderCache.release(sb);
                }
            });
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new CheckRequestBodyModel.TargetChannel((String) it2.next()));
            }
            geckoClientFromRegister.checkUpdateMulti((String) null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(str, arrayList2)), optionCheckUpdateParams);
        }
        return true;
    }
}
