package com.ss.android.ugc.aweme.openplatform.serviceimpl;

import X.C0LEE;
import X.C0LGH;
import X.C2320431FlW;
import X.C535900KtF;
import X.C537740KwD;
import X.InterfaceC545250LJw;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.SharePublishServiceExtension;
import com.ss.android.ugc.aweme.openplatform.settings.OPShareFixConfig;
import com.ss.android.ugc.aweme.openplatform.settings.ShareConfigBean;
import com.ss.android.ugc.aweme.openplatform.share.Utils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.sticker.data.CreateAnchorInfo;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SharePublishServiceExtension implements InterfaceC545250LJw {
    public static void LIZIZ(LinkedHashMap linkedHashMap, ShareContext shareContext) {
        boolean z;
        Object obj;
        Bundle bundle;
        if (shareContext != null) {
            String str = shareContext.mClientKey;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            linkedHashMap.put("open_platform_key", str);
            String str3 = shareContext.mState;
            if (str3 == null) {
                str3 = "";
            }
            linkedHashMap.put("open_platform_share_id", str3);
            String str4 = shareContext.mExtras;
            if (str4 == null) {
                str4 = "";
            }
            linkedHashMap.put("open_platform_extra", str4);
            String str5 = shareContext.mOpenPlatformContent;
            if (str5 != null) {
                str2 = str5;
            }
            linkedHashMap.put("open_platform_content", str2);
            Bundle shareRequestBundle = shareContext.getShareRequestBundle();
            if (shareRequestBundle != null && (bundle = shareRequestBundle.getBundle("_bytedance_params_extra")) != null && bundle.containsKey("task_id")) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                ShareConfigBean shareConfigBean = C0LEE.LIZ;
                String str6 = shareContext.mClientKey;
                SettingsManager settingsManager = SettingsManager.getInstance();
                ShareConfigBean shareConfigBean2 = C0LEE.LIZ;
                ShareConfigBean shareConfigBean3 = (ShareConfigBean) settingsManager.getValueSafely("openplatform_share_config", ShareConfigBean.class, shareConfigBean2);
                if (shareConfigBean3 != null) {
                    shareConfigBean2 = shareConfigBean3;
                }
                List<String> removeOpenPlatformClientKeyList = shareConfigBean2.getRemoveOpenPlatformClientKeyList();
                if (removeOpenPlatformClientKeyList != null && CollectionsKt___CollectionsKt.contains(removeOpenPlatformClientKeyList, str6)) {
                    linkedHashMap.remove("open_platform_key");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("remove open_platform_key. client_key=");
                    sb.append(shareContext.mClientKey);
                    C535900KtF.LJ("SharePublishServiceExtension", StringBuilderCache.release(sb));
                }
            }
            int shareMobType = shareContext.getShareMobType() & 61440;
            String str7 = "3";
            if (TextUtils.isEmpty(shareContext.mClientKey)) {
                obj = "2";
            } else if (shareMobType == 12288) {
                obj = "3";
            } else {
                obj = ProfileManager.VERSION;
            }
            linkedHashMap.put("open_platform_share_from", obj);
            int i = shareContext.shareExtensionType & 15;
            int shareMobType2 = shareContext.getShareMobType() & 255;
            if (i == 1) {
                if (shareMobType2 != 5) {
                    if (shareMobType != 16384) {
                        str7 = "2";
                    } else {
                        str7 = "6";
                    }
                }
            } else {
                str7 = ProfileManager.VERSION;
            }
            linkedHashMap.put("open_platform_share_to_type", str7);
            String strLJFF = C0LGH.LIZ(shareContext.openShareExtra).LJFF();
            if (strLJFF != null) {
                linkedHashMap.put("open_platform_share_data", strLJFF);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("open_platform_key=");
            sb2.append((String) linkedHashMap.get("open_platform_share_data"));
            sb2.append(", open_platform_share_id=");
            sb2.append((String) linkedHashMap.get("open_platform_share_id"));
            sb2.append(", \nopen_platform_extra=");
            sb2.append((String) linkedHashMap.get("open_platform_extra"));
            sb2.append(", \nopen_platform_content=");
            sb2.append((String) linkedHashMap.get("open_platform_content"));
            sb2.append("\nopen_platform_share_from=");
            sb2.append((String) linkedHashMap.get("open_platform_share_from"));
            sb2.append("\nopen_platform_share_to_type=");
            sb2.append((String) linkedHashMap.get("open_platform_share_to_type"));
            sb2.append("\nopen_platform_share_data=");
            sb2.append((String) linkedHashMap.get("open_platform_share_data"));
            sb2.append('\n');
            C535900KtF.LJ("SharePublishServiceExtension", StringBuilderCache.release(sb2));
        }
    }

    @Override // X.InterfaceC545250LJw
    public final void LIZ(final BaseShortVideoContext videoContext, final LinkedHashMap<String, String> fieldMap, List<CreateAnchorInfo> list) {
        Intrinsics.checkNotNullParameter(videoContext, "videoContext");
        Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            OPShareFixConfig oPShareFixConfig = C537740KwD.LIZ;
            OPShareFixConfig oPShareFixConfig2 = (OPShareFixConfig) settingsManager.getValueSafely("openplatform_share_fix_config", OPShareFixConfig.class, oPShareFixConfig);
            if (oPShareFixConfig2 != null) {
                oPShareFixConfig = oPShareFixConfig2;
            }
            if (oPShareFixConfig.getWriteAwemeParamNotGetPlugin() == 1) {
                C535900KtF.LJ("SharePublishServiceExtension", "writeAwemeParamNotGetPlugin");
                final String name = ThreadMethodProxy.currentThread().getName();
                C2320431FlW c2320431FlWLIZIZ = Hive.INSTANCE.loadService(IExternalService.class).LIZIZ(true);
                c2320431FlWLIZIZ.addOnSuccess(new ServiceLoadSuccessCallback() { // from class: X.0LGV
                    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
                    public final void onSuccess(Object obj, String str) {
                        ShareContext shareContextShareContextInfo = ((IExternalService) obj).infoService().shareContextInfo(videoContext);
                        SharePublishServiceExtension sharePublishServiceExtension = this;
                        LinkedHashMap<String, String> linkedHashMap = fieldMap;
                        sharePublishServiceExtension.getClass();
                        SharePublishServiceExtension.LIZIZ(linkedHashMap, shareContextShareContextInfo);
                        if (name != ThreadMethodProxy.currentThread().getName()) {
                            this.getClass();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("threadName not equal, current=");
                            sb.append(ThreadMethodProxy.currentThread().getName());
                            sb.append(", origin=");
                            sb.append(name);
                            C535900KtF.LIZJ("SharePublishServiceExtension", StringBuilderCache.release(sb), null);
                        }
                    }
                });
                c2320431FlWLIZIZ.addOnFail(new PluginLoadFailCallback() { // from class: X.0LGW
                    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
                    public final /* synthetic */ void onInternalFail(String str, Integer num, Throwable th) {
                        PluginLoadFailCallback.CC.$default$onInternalFail(this, str, num, th);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
                    public final void onFail(String str, int i) {
                        this.LIZ.getClass();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("load service fail typeCode=");
                        sb.append(i);
                        sb.append(",track=");
                        sb.append(str);
                        C535900KtF.LIZJ("SharePublishServiceExtension", StringBuilderCache.release(sb), null);
                    }
                });
                c2320431FlWLIZIZ.justPrepare("open_platform_share_publish");
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ser3.sha169", "wrfiema", "java/lang/Exception", ProfileManager.VERSION);
            C535900KtF.LIZJ("SharePublishServiceExtension", "writeAwemeParamNotGetPlugin error", e);
        }
        List<String> list2 = Utils.LIZ;
        Utils.LIZLLL(AppContextManager.INSTANCE.getApplicationContext(), videoContext, new ALambdaS485S0200000_12(this, (SharePublishServiceExtension) fieldMap, (LinkedHashMap<String, String>) 196));
    }
}
