package com.bytedance.bdp.appbase.service.shortcut.dialog;

import X.C0BJM;
import X.C0JKC;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.keys.Settings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MicroApkConfirmPermissionDialog extends WindowAdapterDialog {
    public static final C0JKC Companion = new Object() { // from class: X.0JKC
    };
    public final BdpAppContext appContext;
    public final int desireHeight;

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final int getDesireHeight() {
        return this.desireHeight;
    }

    private final List<Pair<String, String>> getPermissionList() {
        JSONArray jSONArrayOptJSONArray;
        List<String> scopeList;
        AuthorizeManager authorizeManager = ((AuthorizationService) this.appContext.getService(AuthorizationService.class)).getAuthorizeManager();
        AuthorizeUIManager authorizeUIManager = ((AuthorizationService) this.appContext.getService(AuthorizationService.class)).getAuthorizeUIManager();
        ArrayList arrayList = new ArrayList();
        JSONObject settings = MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_AUTHORIZE_CONFIG});
        if (settings != null && (jSONArrayOptJSONArray = settings.optJSONArray("system_setting")) != null && (scopeList = toScopeList(jSONArrayOptJSONArray)) != null) {
            Iterator<T> it = scopeList.iterator();
            while (it.hasNext()) {
                BdpPermission permissionByScope = authorizeManager.getPermissionByScope((String) it.next());
                if (permissionByScope != null && authorizeManager.hasRequestedBefore(permissionByScope)) {
                    arrayList.add(TuplesKt.to(authorizeUIManager.getPermissionName(permissionByScope), authorizeUIManager.getPermissionDesc(permissionByScope)));
                }
            }
        }
        return CollectionsKt___CollectionsKt.toList(arrayList);
    }

    private final void initContent() {
        ((TextView) findViewById(R.id.q5o)).setTypeface(Typeface.defaultFromStyle(1));
        List<Pair<String, String>> permissionList = getPermissionList();
        if (permissionList.isEmpty()) {
            findViewById(R.id.q5m).setVisibility(0);
            return;
        }
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.q5l);
        recyclerView.setVisibility(0);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.appContext.getApplicationContext(), 1, false));
        ListAdapter<Pair<? extends String, ? extends String>, C0BJM> listAdapter = new ListAdapter<Pair<? extends String, ? extends String>, C0BJM>() { // from class: X.0BJL
            {
                new DiffUtil.ItemCallback<Pair<? extends String, ? extends String>>() { // from class: X.0AXr
                    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                    public final boolean areItemsTheSame(Pair<? extends String, ? extends String> pair, Pair<? extends String, ? extends String> pair2) {
                        Pair<? extends String, ? extends String> oldItem = pair;
                        Pair<? extends String, ? extends String> newItem = pair2;
                        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                        Intrinsics.checkNotNullParameter(newItem, "newItem");
                        return Intrinsics.areEqual(oldItem.getFirst(), newItem.getFirst());
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                    public final boolean areContentsTheSame(Pair<? extends String, ? extends String> pair, Pair<? extends String, ? extends String> pair2) {
                        Pair<? extends String, ? extends String> oldItem = pair;
                        Pair<? extends String, ? extends String> newItem = pair2;
                        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                        Intrinsics.checkNotNullParameter(newItem, "newItem");
                        if (Intrinsics.areEqual(oldItem.getFirst(), newItem.getFirst()) && Intrinsics.areEqual(oldItem.getSecond(), newItem.getSecond())) {
                            return true;
                        }
                        return false;
                    }
                };
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                final View view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0599, parent, false);
                Intrinsics.checkNotNullExpressionValue(view, "view");
                return new RecyclerView.ViewHolder(view) { // from class: X.0BJM
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(view);
                        Intrinsics.checkNotNullParameter(view, "itemView");
                    }
                };
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Pair<? extends String, ? extends String> item = getItem(i);
                Intrinsics.checkNotNullExpressionValue(item, "getItem(position)");
                Pair<? extends String, ? extends String> data = item;
                holder.getClass();
                Intrinsics.checkNotNullParameter(data, "data");
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.q5k)).setText(data.getFirst());
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.q5i)).setText(data.getSecond());
            }
        };
        listAdapter.submitList(permissionList);
        recyclerView.setAdapter(listAdapter);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog, android.app.Dialog
    public void onStart() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        INVOKESPECIAL_com_bytedance_bdp_appbase_service_shortcut_dialog_MicroApkConfirmPermissionDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = null;
        if (window != null) {
            window.setBackgroundDrawable(null);
        }
        Window window2 = getWindow();
        if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, MessageConstant.MessageType.MESSAGE_ALARM);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window3, 512);
        }
        Window window4 = getWindow();
        if (window4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window4, 67108864);
        }
        Window window5 = getWindow();
        if (window5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window5, 1024);
        }
        Window window6 = getWindow();
        if (window6 != null) {
            window6.setWindowAnimations(R.style.__res_0x7f120979);
        }
        Window window7 = getWindow();
        if (window7 != null) {
            window7.setBackgroundDrawableResource(R.drawable.__res_0x7f0809e5);
        }
        Window window8 = getWindow();
        if (window8 != null && (attributes = window8.getAttributes()) != null) {
            attributes.gravity = 80;
            attributes.width = WindowAdapterUtil.getScreenAvailableWidth(getContext());
            attributes.height = this.desireHeight;
        }
        Window window9 = getWindow();
        if (window9 != null) {
            window9.setAttributes(attributes);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_appbase_service_shortcut_dialog_MicroApkConfirmPermissionDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(WindowAdapterDialog windowAdapterDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(windowAdapterDialog);
        }
        super.onStart();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d0598);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.q5g), new ACListenerS40S0100000_2(this, 1037));
        setCanceledOnTouchOutside(true);
        initContent();
    }

    private final List<String> toScopeList(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            try {
                Object obj = jSONArray.get(i);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                String it = ((JSONObject) obj).optString("scope");
                Intrinsics.checkNotNullExpressionValue(it, "it");
                if (!(!StringsKt__StringsKt.isBlank(it))) {
                    it = null;
                }
                if (it != null) {
                    arrayList.add(it);
                }
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.app.se.sho2.di.mic17", "tsco1li", "java/lang/ClassCastException", ProfileManager.VERSION);
                BdpLogger.d("MicroApkConfirmPermissionDialog", "cast json fail");
            }
        }
        return arrayList;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MicroApkConfirmPermissionDialog(BdpAppContext appContext, int i) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Activity currentActivity = appContext.getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        super(currentActivity, R.style.__res_0x7f12067e);
        this.appContext = appContext;
        this.desireHeight = i;
    }
}
