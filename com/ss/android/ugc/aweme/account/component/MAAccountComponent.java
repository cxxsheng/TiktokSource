package com.ss.android.ugc.aweme.account.component;

import X.C039G;
import X.C0O4K;
import X.C1232430i4E;
import X.C799640VIh;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class MAAccountComponent extends BaseComponent<ViewModel> implements WeakHandler.IHandler {
    public static final /* synthetic */ Collection e;
    public final String a = "logoutFrom";
    public final String b = "auth_third_app_info";
    public final String c = "login_ticket";
    public WeakHandler d;

    static {
        ArrayList arrayList = new ArrayList(4);
        e = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
        arrayList.add(new C0O4K(103, 0, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(104, 0, State.BEFORE_SUPER_ON_CREATE, false, "onBeforeOnCreate"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return e;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAAccountComponent";
    }

    @Subscribe
    public final void onVideoPageChangeEvent(C1232430i4E event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = event.LIZ;
        if (aweme == null) {
            return;
        }
        aweme.getAuthor();
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) throws JSONException {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Object obj = msg.obj;
        if (obj instanceof User) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
            User user = (User) obj;
            AccountProxyService.userService().updateCurUser(user, "LoginService_loginByTicket_onSuccess");
            AccountProxyService.loginService().LJJIII(user, user.getUid());
            Keva repo = Keva.getRepo("auth_third_app_info");
            String string = repo.getString("auth_third_bundle", "");
            String jsonStr = repo.getString("auth_bindle_extras_key", "");
            C799640VIh request = (C799640VIh) GsonProtectorUtils.fromJson(new Gson(), string, C799640VIh.class);
            Intrinsics.checkNotNull(request);
            Intrinsics.checkNotNull(jsonStr);
            Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
            String string2 = Keva.getRepo("auth_third_app_info").getString(jsonStr, "");
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(string2)) {
                try {
                    JSONObject jSONObject = new JSONObject(string2);
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Intrinsics.checkNotNull(next, "null cannot be cast to non-null type kotlin.String");
                        String str = next;
                        Object obj2 = jSONObject.get(str);
                        if (obj2 instanceof String) {
                            bundle.putString(str, (String) obj2);
                        } else if (obj2 instanceof Boolean) {
                            bundle.putBoolean(str, ((Boolean) obj2).booleanValue());
                        }
                    }
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ac.aut.aut27", "jtbun", "org/json/JSONException", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e2, "aweme-account-throwable");
                }
            }
            Intrinsics.checkNotNullParameter(request, "request");
            Bundle bundle2 = new Bundle();
            bundle2.putString("_bytedance_params_state", request.LJI());
            bundle2.putInt("_bytedance_params_type", 1);
            bundle2.putBundle("_bytedance_params_extra", bundle);
            bundle2.putString("_bytedance_params_scope", request.LJFF());
            bundle2.putString("_bytedance_params_optional_scope0", request.LIZLLL());
            bundle2.putString("_bytedance_params_optional_scope1", request.LJ());
            bundle2.putString("_bytedance_params_client_key", request.LIZJ());
            bundle2.putString("_bytedance_params_type_caller_package", request.LIZIZ());
            bundle2.putString("_bytedance_params_from_entry", request.LIZ());
            OpenPlatformServiceImpl.LJJIII().LJJI(getActivity(), bundle2);
            return;
        }
        DmtDialog.Builder builder = new DmtDialog.Builder(getActivity());
        builder.setNegativeButton(getActivity().getString(R.string.__res_0x7f112229), new DialogInterface.OnClickListener() { // from class: X.0VKP
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.setMessage(getActivity().getString(R.string.__res_0x7f11196d));
        builder.create().showDefaultDialog().setCanceledOnTouchOutside(true);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            EventBus.getDefault().register(this);
            return;
        }
        if (i == 102) {
            EventBus.getDefault().unregister(this);
            return;
        }
        if (i == 103) {
            FragmentActivity activity = getActivity();
            AccountProxyService.loginService().LJJJJIZL(0);
            if (activity.getIntent() != null && activity.getIntent().hasExtra("switch_account_toast")) {
                String stringExtra = activity.getIntent().getStringExtra("switch_account_toast");
                if (activity.getIntent().hasExtra("switch_account_opt")) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(activity, stringExtra, 1));
                } else {
                    DmtToast.makeNeutralToast(activity, stringExtra).show();
                }
                activity.getIntent().removeExtra("switch_account_toast");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("show switch_account_toast:");
                sb.append(stringExtra);
                sb.append(", curUid:");
                sb.append(AccountProxyService.userService().getCurUserId());
                AccountLog.LIZJ("MAAccountComponent", StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        if (i == 104) {
            WeakHandler weakHandler = new WeakHandler(this);
            QmiHandler.setName2(weakHandler, "MAAccountComponent_onBeforeOnCreate_mHandler");
            this.d = weakHandler;
            Bundle extras = getActivity().getIntent().getExtras();
            if (extras != null && TextUtils.equals(extras.getString(this.a, ""), "auth_bind_conflict_logout")) {
                String string = Keva.getRepo(this.b).getString(this.c, "");
                if (!TextUtils.isEmpty(string)) {
                    AccountProxyService.loginService().LIZLLL(string, getActivity(), this.d);
                }
            }
        }
    }
}
