package com.ss.android.ugc.aweme.commercialize.utils.adrouter.search;

import X.C0G0D;
import X.C1261570ipE;
import X.C19779812Kj;
import X.C818860VxZ;
import X.InterfaceC1504680p9L;
import X.InterfaceC1572150quA;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.Window;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerViewStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class SearchPersonProtectComplianceDialog extends Dialog {
    public final Aweme aweme;
    public ViewGroup mRifleContainer;
    public IRifleContainerViewHandler mRifleHandler;

    public void com_ss_android_ugc_aweme_commercialize_utils_adrouter_search_SearchPersonProtectComplianceDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_commercialize_utils_adrouter_search_SearchPersonProtectComplianceDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_commercialize_utils_adrouter_search_SearchPersonProtectComplianceDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_commercialize_utils_adrouter_search_SearchPersonProtectComplianceDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_commercialize_utils_adrouter_search_SearchPersonProtectComplianceDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_commercialize_utils_adrouter_search_SearchPersonProtectComplianceDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_commercialize_utils_adrouter_search_SearchPersonProtectComplianceDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    private final InterfaceC1504680p9L createUserSelectedReceiver() {
        return new InterfaceC1504680p9L() { // from class: X.0kfq
            @Override // X.InterfaceC1504680p9L
            public final void LIZ(int i) {
                this.LIZ.dismiss();
            }
        };
    }

    private final ContextProviderFactory createContextProvider() {
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        contextProviderFactory.registerHolder(InterfaceC1504680p9L.class, createUserSelectedReceiver());
        return contextProviderFactory;
    }

    private final Bundle getBundle() {
        AwemeRawAd awemeRawAdLIZIZ;
        String json;
        Gson gson;
        Bundle bundle = new Bundle();
        Aweme aweme = this.aweme;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            bundle.putLong("ad_id", C0G0D.LJII(awemeRawAdLIZIZ.getCreativeId()));
            if (awemeRawAdLIZIZ.getGroupId() != null) {
                bundle.putLong("aweme_group_id", C0G0D.LJII(awemeRawAdLIZIZ.getGroupId()));
            }
            bundle.putString("bundle_download_app_log_extra", awemeRawAdLIZIZ.getLogExtra());
            try {
                InterfaceC1572150quA interfaceC1572150quALIZ = C19779812Kj.LIZ.LIZ();
                if (interfaceC1572150quALIZ != null && (gson = interfaceC1572150quALIZ.getGson()) != null) {
                    json = gson.toJson(awemeRawAdLIZIZ);
                } else {
                    json = null;
                }
                bundle.putString("raw_ad_data", json);
                return bundle;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.adr.sea.sea249", "gbun", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return bundle;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commercialize_utils_adrouter_search_SearchPersonProtectComplianceDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_commercialize_utils_adrouter_search_SearchPersonProtectComplianceDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(SearchPersonProtectComplianceDialog searchPersonProtectComplianceDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(searchPersonProtectComplianceDialog, false);
        }
        searchPersonProtectComplianceDialog.com_ss_android_ugc_aweme_commercialize_utils_adrouter_search_SearchPersonProtectComplianceDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_commercialize_utils_adrouter_search_SearchPersonProtectComplianceDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(SearchPersonProtectComplianceDialog searchPersonProtectComplianceDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(searchPersonProtectComplianceDialog, true);
        }
        searchPersonProtectComplianceDialog.com_ss_android_ugc_aweme_commercialize_utils_adrouter_search_SearchPersonProtectComplianceDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_commercialize_utils_adrouter_search_SearchPersonProtectComplianceDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(SearchPersonProtectComplianceDialog searchPersonProtectComplianceDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(searchPersonProtectComplianceDialog, false);
        }
        searchPersonProtectComplianceDialog.com_ss_android_ugc_aweme_commercialize_utils_adrouter_search_SearchPersonProtectComplianceDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        String strOptString;
        JSONObject cardData;
        super.onCreate(bundle);
        Aweme aweme = this.aweme;
        if (aweme == null) {
            return;
        }
        CardStruct cardStructLJIJ = CommonAdDataBaseUtils.LJIJ(aweme);
        if (cardStructLJIJ != null && (cardData = cardStructLJIJ.getCardData()) != null) {
            strOptString = cardData.optString("agreement_url");
        } else {
            strOptString = null;
        }
        setContentView(R.layout.__res_0x7f0d0ba0);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        setCancelable(false);
        final ViewGroup viewGroup = (ViewGroup) findViewById(R.id.v9l);
        this.mRifleContainer = viewGroup;
        if (viewGroup != null) {
            Rifle.Companion companion = Rifle.Companion;
            if (strOptString == null) {
                strOptString = "";
            }
            RifleLoaderBuilder rifleLoaderBuilderWith = companion.with(strOptString, new ContainerViewStrategy() { // from class: X.0kfp
                @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                public final boolean needAutoReleaseWhenDetached() {
                    return true;
                }

                @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                public final ViewGroup getContainerView() {
                    return viewGroup;
                }

                @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                public final ViewGroup.LayoutParams getLayoutParams() {
                    return new ViewGroup.LayoutParams(-1, -1);
                }
            });
            rifleLoaderBuilderWith.params(getBundle());
            ContextProviderFactory contextProviderFactoryCreateContextProvider = createContextProvider();
            if (contextProviderFactoryCreateContextProvider == null) {
                rifleLoaderBuilderWith.getClass();
            } else {
                rifleLoaderBuilderWith.LJ = contextProviderFactoryCreateContextProvider;
            }
            rifleLoaderBuilderWith.uriLoadDelegate(new BaseUriLoadDelegate() { // from class: X.0kaQ
                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadFail(Uri uri, Throwable e) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                }
            });
            rifleLoaderBuilderWith.LJJIIJZLJL = "search_live_feed";
            IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
            if (iAdHybridServiceLIZ != null) {
                iAdHybridServiceLIZ.LIZ(rifleLoaderBuilderWith);
            }
            IRifleContainerHandler iRifleContainerHandlerLoad = rifleLoaderBuilderWith.load();
            Intrinsics.checkNotNull(iRifleContainerHandlerLoad, "null cannot be cast to non-null type com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler");
            this.mRifleHandler = (IRifleContainerViewHandler) iRifleContainerHandlerLoad;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchPersonProtectComplianceDialog(Context context, Aweme aweme) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.aweme = aweme;
    }
}
