package com.ss.android.ugc.aweme.im.group.impl.business.join.router;

import X.C1740710vI2;
import X.C1833230xhG;
import X.C1837050xnQ;
import X.C1837060xnR;
import X.C522410KUa;
import X.C607002If;
import X.C817760Vvn;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.route.ICustomIntentRoute;
import com.bytedance.router.route.IRouteAction;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.CommandEnterGroupDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.OpenPlatformEnterGroupDialog;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.config.ActiveGroupOpenSchemaList;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.OpenGroupSchemaAction;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupInviteDialogRouteAction implements IRouteAction, ICustomIntentRoute {
    private final boolean isFirstOpenOrTaskRoot(Context context) {
        Activity activity;
        if (PlatformAbility.LIZIZ.getApplication().LJIIJ() || ((context instanceof Activity) && (activity = (Activity) context) != null && activity.isTaskRoot())) {
            return true;
        }
        return false;
    }

    private final Map<String, Object> parseParamsFromUri(Uri uri) {
        if (uri == null) {
            return new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        safelyPutValue(linkedHashMap, "enter_from", C607002If.LIZ(uri, "enter_from"));
        safelyPutValue(linkedHashMap, "secret_type", C607002If.LIZ(uri, "secret_type"));
        safelyPutValue(linkedHashMap, "cid", C607002If.LIZ(uri, "cid"));
        safelyPutValue(linkedHashMap, "ticket", C607002If.LIZ(uri, "ticket"));
        safelyPutValue(linkedHashMap, "source_type", C607002If.LIZ(uri, "source_type"));
        safelyPutValue(linkedHashMap, "need_float_mode", C607002If.LIZ(uri, "need_float_mode"));
        safelyPutValue(linkedHashMap, "client_key", C607002If.LIZ(uri, "client_key"));
        safelyPutValue(linkedHashMap, "open_id", C607002If.LIZ(uri, "open_id"));
        safelyPutValue(linkedHashMap, "finish_activity", C607002If.LIZ(uri, "finish_activity"));
        safelyPutValue(linkedHashMap, "show_dialog_type", C607002If.LIZ(uri, "show_dialog_type"));
        safelyPutValue(linkedHashMap, "inflow_type", C607002If.LIZ(uri, "inflow_type"));
        safelyPutValue(linkedHashMap, "sec_uid", C607002If.LIZ(uri, "sec_uid"));
        return linkedHashMap;
    }

    private final void safelyPutValue(Map<String, Object> map, String str, Object obj) {
        if (obj == null) {
            return;
        }
        map.put(str, obj);
    }

    @Override // com.bytedance.router.route.ICustomIntentRoute
    public Intent getIntent(Context context, String str, Bundle bundle) {
        if (str == null) {
            return null;
        }
        try {
            Map<String, Object> paramsFromUri = parseParamsFromUri(Uri.parse(str));
            if (paramsFromUri.isEmpty()) {
                return null;
            }
            if (isFirstOpenOrTaskRoot(context)) {
                Intent mainActivityIntent = PlatformAbility.LIZIZ.getAwemeMain().getMainActivityIntent(context);
                mainActivityIntent.addFlags(268435456);
                if (context != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, mainActivityIntent);
                }
            }
            if (context == null) {
                context = PlatformAbility.LIZIZ.getApplication().getApplicationContext();
            }
            Intent intent = new Intent(context, (Class<?>) GroupJoinDialogActivity.class);
            for (Map.Entry<String, Object> entry : paramsFromUri.entrySet()) {
                intent.putExtra(entry.getKey(), entry.getValue().toString());
            }
            return intent;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.jo.ro.gro40", "gint2", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) throws NumberFormatException {
        int i;
        int i2;
        int i3;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        FragmentActivity fragmentActivity2;
        FragmentManager supportFragmentManager2;
        int i4;
        if (context != null && str != null && bundle != null) {
            String string = bundle.getString("enter_from");
            String string2 = bundle.getString("secret_type");
            if (string2 != null) {
                i = Integer.parseInt(string2);
            } else {
                i = -1;
            }
            String string3 = bundle.getString("cid");
            String string4 = bundle.getString("ticket");
            String string5 = bundle.getString("source_type");
            if (string5 != null) {
                i2 = Integer.parseInt(string5);
            } else {
                i2 = 0;
            }
            String string6 = bundle.getString("group_apply_enter_from");
            if (string6 == null) {
                string6 = string;
            }
            String string7 = bundle.getString("group_apply_enter_method");
            if (string7 == null) {
                string7 = bundle.getString("enter_method");
            }
            String string8 = bundle.getString("group_id");
            String string9 = bundle.getString("send_xbridge_join_group_result_event");
            if (string9 != null) {
                i3 = Integer.parseInt(string9);
            } else {
                i3 = 0;
            }
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string3) && i != -1) {
                C1833230xhG c1833230xhG = C1833230xhG.LIZ;
                if (c1833230xhG.LIZLLL(bundle)) {
                    if (ActiveGroupOpenSchemaList.LIZ("join_group")) {
                        bundle.putString("target", "join_group");
                        if (!bundle.containsKey("enter_from")) {
                            bundle.putString("enter_from", "default_enter_from");
                        }
                        if (!bundle.containsKey("enter_method")) {
                            bundle.putString("enter_method", "default_enter_method");
                        }
                        bundle.putString("conversation_id", bundle.getString("cid"));
                        if (bundle.containsKey("need_float_mode")) {
                            bundle.putInt("open_chat_in_float_mode", C522410KUa.LIZIZ(-1, bundle.getString("need_float_mode")));
                        }
                        new OpenGroupSchemaAction().open(context, str, bundle);
                        return Boolean.TRUE;
                    }
                    if (!c1833230xhG.LIZLLL(bundle) || (StringExtKt.isNotNullOrEmpty(bundle.getString("biz_scene")) && StringExtKt.isNotNullOrEmpty(bundle.getString("cid")) && C1833230xhG.LIZJ(c1833230xhG, bundle, "source_type") > 0 && StringExtKt.isNotNullOrEmpty(bundle.getString("secret_type")) && StringExtKt.isNotNullOrEmpty(bundle.getString("enter_from")))) {
                        i4 = 1;
                    } else {
                        i4 = 0;
                    }
                    C1833230xhG.LJ(C1833230xhG.LIZJ(c1833230xhG, bundle, "biz_line"), i4, "open_join_group_dialog", bundle.getString("biz_scene"), null);
                    if (i4 == 0) {
                        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, C1740710vI2.LIZJ(), C817760Vvn.LJFF(R.string.__res_0x7f1141b4), null, null, 0, false, null, false, 252, null);
                        return Boolean.FALSE;
                    }
                }
                Map<String, String> mapLIZIZ = C1833230xhG.LIZIZ(bundle.getString("mob_ext"));
                if (TextUtils.equals(string, "dy_open_client")) {
                    String string10 = bundle.getString("ticket");
                    if (string10 == null) {
                        string10 = string3;
                    }
                    String string11 = bundle.getString("need_float_mode", "0");
                    String string12 = bundle.getString("client_key", "");
                    String string13 = bundle.getString("open_id", "");
                    String string14 = bundle.getString("finish_activity", "");
                    C1837060xnR c1837060xnR = new C1837060xnR();
                    C1837050xnQ c1837050xnQ = c1837060xnR.LIZ;
                    c1837050xnQ.LJIIIZ = mapLIZIZ;
                    c1837050xnQ.LIZ = string3;
                    Integer numValueOf = Integer.valueOf(i);
                    C1837050xnQ c1837050xnQ2 = c1837060xnR.LIZ;
                    c1837050xnQ2.LIZJ = numValueOf;
                    c1837050xnQ2.LJIIZILJ = string;
                    c1837050xnQ2.LIZLLL = string10;
                    c1837060xnR.LIZ.LJJIII = Intrinsics.areEqual(string11, ProfileManager.VERSION);
                    boolean zAreEqual = Intrinsics.areEqual(string14, ProfileManager.VERSION);
                    C1837050xnQ c1837050xnQ3 = c1837060xnR.LIZ;
                    c1837050xnQ3.LJJ = zAreEqual;
                    c1837050xnQ3.LJJIIJ = string12;
                    c1837050xnQ3.LJJIIJZLJL = string13;
                    c1837050xnQ3.LJIL = i3;
                    OpenPlatformEnterGroupDialog.Companion.getClass();
                    OpenPlatformEnterGroupDialog openPlatformEnterGroupDialog = new OpenPlatformEnterGroupDialog();
                    if (context instanceof FragmentActivity) {
                        fragmentActivity2 = (FragmentActivity) context;
                    } else {
                        fragmentActivity2 = null;
                    }
                    if (fragmentActivity2 != null && (supportFragmentManager2 = fragmentActivity2.getSupportFragmentManager()) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("the activity  is ");
                        sb.append(supportFragmentManager2);
                        IMLog.i(StringBuilderCache.release(sb));
                        openPlatformEnterGroupDialog.showDialog(supportFragmentManager2, "OpenPlatformEnterGroupDialog", c1837050xnQ3);
                    } else {
                        IMLog.i("the context is not fragmentActivity try get topActivity");
                        Activity topActivity = ActivityStack.getTopActivity();
                        if (topActivity instanceof FragmentActivity) {
                            FragmentManager supportFragmentManager3 = ((FragmentActivity) topActivity).getSupportFragmentManager();
                            Intrinsics.checkNotNull(supportFragmentManager3);
                            openPlatformEnterGroupDialog.showDialog(supportFragmentManager3, "OpenPlatformEnterGroupDialog", c1837050xnQ3);
                        } else {
                            IMLog.LIZJ("the topActivity is not fragmentActivity");
                        }
                    }
                } else {
                    String string15 = bundle.getString("need_float_mode", "0");
                    C1837060xnR c1837060xnR2 = new C1837060xnR();
                    C1837050xnQ c1837050xnQ4 = c1837060xnR2.LIZ;
                    c1837050xnQ4.LJIIIZ = mapLIZIZ;
                    c1837050xnQ4.LIZLLL = string4;
                    Integer numValueOf2 = Integer.valueOf(i);
                    C1837050xnQ c1837050xnQ5 = c1837060xnR2.LIZ;
                    c1837050xnQ5.LIZJ = numValueOf2;
                    c1837050xnQ5.LJJI = i2;
                    c1837050xnQ5.LIZ = string3;
                    c1837050xnQ5.LJIIZILJ = string;
                    boolean zAreEqual2 = Intrinsics.areEqual(string15, ProfileManager.VERSION);
                    C1837050xnQ c1837050xnQ6 = c1837060xnR2.LIZ;
                    c1837050xnQ6.LJJIII = zAreEqual2;
                    c1837050xnQ6.LJJJ = string6;
                    c1837050xnQ6.LJJIZ = string7;
                    c1837050xnQ6.LJJJJ = string8;
                    c1837050xnQ6.LJIL = i3;
                    c1837050xnQ6.LJIJJ = AFLambdaS334S0000000_36.get$arr$(362);
                    CommandEnterGroupDialog.Companion.getClass();
                    CommandEnterGroupDialog commandEnterGroupDialog = new CommandEnterGroupDialog();
                    if (context instanceof FragmentActivity) {
                        fragmentActivity = (FragmentActivity) context;
                    } else {
                        fragmentActivity = null;
                    }
                    if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                        commandEnterGroupDialog.showDialog(supportFragmentManager, "CommandEnterGroupDialog", c1837050xnQ6);
                    } else {
                        IMLog.i("the context is not fragmentActivity try get topActivity");
                        Activity topActivity2 = ActivityStack.getTopActivity();
                        if (topActivity2 instanceof FragmentActivity) {
                            FragmentManager supportFragmentManager4 = ((FragmentActivity) topActivity2).getSupportFragmentManager();
                            Intrinsics.checkNotNullExpressionValue(supportFragmentManager4, "getSupportFragmentManager(...)");
                            commandEnterGroupDialog.showDialog(supportFragmentManager4, "CommandEnterGroupDialog", c1837050xnQ6);
                        } else {
                            IMLog.LIZJ("the topActivity is not fragmentActivity");
                        }
                    }
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("the enterFrom ");
                sb2.append(string);
                sb2.append(" conversationId  ");
                sb2.append(string3);
                sb2.append(" secretType ");
                sb2.append(i);
                IMLog.LIZJ(StringBuilderCache.release(sb2));
                return Boolean.FALSE;
            }
        }
        return Boolean.TRUE;
    }
}
