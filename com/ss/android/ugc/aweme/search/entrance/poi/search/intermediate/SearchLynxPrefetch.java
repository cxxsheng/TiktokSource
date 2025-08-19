package com.ss.android.ugc.aweme.search.entrance.poi.search.intermediate;

import X.C1532150pre;
import android.app.Application;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoClientManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.utils.ThreadUtils;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS423S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class SearchLynxPrefetch {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        boolean zCheckIsExists;
        if (!TextUtils.isEmpty("search_transfer_family")) {
            zCheckIsExists = GeckoUtils.checkIsExists("search_transfer_family");
        } else {
            zCheckIsExists = false;
        }
        if (AwemeAdRankUtilsKt.isLocalTest()) {
            Application application = ApplicationUtil.INSTANCE.getApplication();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("生服中间页面Gecko包是否存在？");
            sb.append(zCheckIsExists);
            DmtToast.makeNeutralToast(application, StringBuilderCache.release(sb)).show();
        }
        if (zCheckIsExists) {
            return;
        }
        final AFLambdaS423S0000000_10 callback = AFLambdaS423S0000000_10.get$arr$(7);
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strLIZ = C1532150pre.LJ.LIZ();
        GeckoClient geckoClientFromRegister = GeckoClientManager.INSTANCE.getGeckoClientFromRegister(strLIZ);
        OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
        optionCheckUpdateParams.setChannelUpdatePriority(2);
        optionCheckUpdateParams.setListener(new GeckoUpdateListener() { // from class: X.01UT
            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onUpdateStart(UpdatePackage updatePackage) {
                super.onUpdateStart(updatePackage);
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onActivateFail(UpdatePackage updatePackage, final Throwable th) {
                super.onActivateFail(updatePackage, th);
                final Function2<Boolean, String, Unit> function2 = callback;
                ThreadUtils.LIZ(new Runnable() { // from class: X.01UP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String message;
                        Function2<Boolean, String, Unit> function22 = function2;
                        Boolean bool = Boolean.FALSE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("activate failed, ");
                        Throwable th2 = th;
                        if (th2 != null) {
                            message = th2.getMessage();
                        } else {
                            message = null;
                        }
                        sb2.append(message);
                        function22.invoke(bool, StringBuilderCache.release(sb2));
                    }
                });
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onCheckServerVersionFail(Map<String, List<Pair<String, Long>>> map, final Throwable th) {
                super.onCheckServerVersionFail(map, th);
                final Function2<Boolean, String, Unit> function2 = callback;
                ThreadUtils.LIZ(new Runnable() { // from class: X.01UQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String message;
                        Function2<Boolean, String, Unit> function22 = function2;
                        Boolean bool = Boolean.FALSE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("check version failed, ");
                        Throwable th2 = th;
                        if (th2 != null) {
                            message = th2.getMessage();
                        } else {
                            message = null;
                        }
                        sb2.append(message);
                        function22.invoke(bool, StringBuilderCache.release(sb2));
                    }
                });
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onDownloadFail(UpdatePackage updatePackage, final Throwable th) {
                super.onDownloadFail(updatePackage, th);
                final Function2<Boolean, String, Unit> function2 = callback;
                ThreadUtils.LIZ(new Runnable() { // from class: X.01UR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String message;
                        Function2<Boolean, String, Unit> function22 = function2;
                        Boolean bool = Boolean.FALSE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("download failed, ");
                        Throwable th2 = th;
                        if (th2 != null) {
                            message = th2.getMessage();
                        } else {
                            message = null;
                        }
                        sb2.append(message);
                        function22.invoke(bool, StringBuilderCache.release(sb2));
                    }
                });
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onUpdateFailed(UpdatePackage updatePackage, final Throwable th) {
                super.onUpdateFailed(updatePackage, th);
                final Function2<Boolean, String, Unit> function2 = callback;
                ThreadUtils.LIZ(new Runnable() { // from class: X.01US
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String message;
                        Function2<Boolean, String, Unit> function22 = function2;
                        Boolean bool = Boolean.FALSE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("update failed, ");
                        Throwable th2 = th;
                        if (th2 != null) {
                            message = th2.getMessage();
                        } else {
                            message = null;
                        }
                        sb2.append(message);
                        function22.invoke(bool, StringBuilderCache.release(sb2));
                    }
                });
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onUpdateSuccess(UpdatePackage updatePackage, long j) {
                super.onUpdateSuccess(updatePackage, j);
                final Function2<Boolean, String, Unit> function2 = callback;
                ThreadUtils.LIZ(new Runnable() { // from class: X.01U5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        function2.invoke(Boolean.TRUE, "");
                    }
                });
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onDownloadProgress(UpdatePackage updatePackage, long j, long j2) {
                super.onDownloadProgress(updatePackage, j, j2);
            }
        });
        if (geckoClientFromRegister != null) {
            geckoClientFromRegister.checkUpdateMulti("default", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(strLIZ, CollectionsKt__CollectionsJVMKt.listOf(new CheckRequestBodyModel.TargetChannel("search_transfer_family")))), optionCheckUpdateParams);
        }
    }
}
