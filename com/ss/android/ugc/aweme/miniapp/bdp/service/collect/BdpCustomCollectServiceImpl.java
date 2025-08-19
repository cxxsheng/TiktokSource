package com.ss.android.ugc.aweme.miniapp.bdp.service.collect;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.hostimpl.collect.BdpCollectService;
import com.bytedance.bdp.serviceapi.hostimpl.collect.BdpCollectShowInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniapp.views.collect.OldCollectedDialog;
import com.ss.android.ugc.aweme.miniapp_api.depend.ISettingsDepend;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.tt.miniapp.settings.util.SettingsUtil;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpCustomCollectServiceImpl implements BdpCollectService {
    public WeakReference<OldCollectedDialog> a;

    @Override // com.bytedance.bdp.serviceapi.hostimpl.collect.BdpCollectService
    public final BdpCollectShowInfo getBdpCollectShowInfo(Context context, boolean z) {
        boolean zEnableDisplayFavoriteMiniapp;
        BdpCollectShowInfo.Builder builder = new BdpCollectShowInfo.Builder();
        builder.setCollectText(UIUtils.getString(context, R.string.__res_0x7f112a5a));
        builder.setCollectSuccessText(UIUtils.getString(context, R.string.__res_0x7f112a59));
        builder.setCollectFailText(UIUtils.getString(context, R.string.__res_0x7f112a58));
        builder.setRemoveCollectText(UIUtils.getString(context, R.string.__res_0x7f116242));
        builder.setRemoveSuccessText(UIUtils.getString(context, R.string.__res_0x7f116240));
        builder.setRemoveFailText(UIUtils.getString(context, R.string.__res_0x7f11623f));
        builder.setLoginHintText(UIUtils.getString(context, R.string.bdpapp_m_favorite_miniapp_need_after_login));
        ISettingsDepend settingsDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getSettingsDepend();
        if (settingsDepend == null) {
            BdpCollectShowInfo bdpCollectShowInfoBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(bdpCollectShowInfoBuild, "build(...)");
            return bdpCollectShowInfoBuild;
        }
        if (z) {
            zEnableDisplayFavoriteMiniapp = settingsDepend.enableDisplayFavoriteMinigame();
        } else {
            zEnableDisplayFavoriteMiniapp = settingsDepend.enableDisplayFavoriteMiniapp();
        }
        builder.setEntranceVisible(zEnableDisplayFavoriteMiniapp);
        BdpCollectShowInfo bdpCollectShowInfoBuild2 = builder.build();
        Intrinsics.checkNotNullExpressionValue(bdpCollectShowInfoBuild2, "build(...)");
        return bdpCollectShowInfoBuild2;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.collect.BdpCollectService
    public final boolean handleCollectResult(boolean z, boolean z2, String str, boolean z3, Activity activity, String str2, String str3, String str4, String source, JSONObject extra) throws ExecutionException, InterruptedException, TimeoutException {
        OldCollectedDialog oldCollectedDialog;
        Dialog dialog;
        String str5 = str3;
        String str6 = str2;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(extra, "extra");
        JSONObject jsonHostFirst = SettingsUtil.getJsonHostFirst("bdp_show_favorite_guide");
        if (jsonHostFirst == null || jsonHostFirst.optInt("enable", 0) == 0 || activity == null) {
            return false;
        }
        JSONObject jsonHostFirst2 = SettingsUtil.getJsonHostFirst("bdp_timor_revisit_guide_ab");
        if (jsonHostFirst2 != null && jsonHostFirst2.optBoolean("enable_guide", false)) {
            return false;
        }
        WeakReference<OldCollectedDialog> weakReference = this.a;
        if (weakReference != null && (oldCollectedDialog = weakReference.get()) != null && (dialog = oldCollectedDialog.getDialog()) != null && dialog.isShowing()) {
            return true;
        }
        OldCollectedDialog.Companion companion = OldCollectedDialog.Companion;
        String str7 = "";
        if (str6 == null) {
            str6 = "";
        }
        if (str5 == null) {
            str5 = "";
        }
        if (str4 != null) {
            str7 = str4;
        }
        companion.getClass();
        OldCollectedDialog oldCollectedDialogLIZIZ = OldCollectedDialog.Companion.LIZIZ(str6, str5, str7, str, source, extra);
        if (oldCollectedDialogLIZIZ != null && (activity instanceof FragmentActivity)) {
            this.a = new WeakReference<>(oldCollectedDialogLIZIZ);
            oldCollectedDialogLIZIZ.show((FragmentActivity) activity);
            return true;
        }
        return false;
    }
}
