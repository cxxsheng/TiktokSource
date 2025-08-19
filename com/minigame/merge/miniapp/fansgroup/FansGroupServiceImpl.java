package com.minigame.merge.miniapp.fansgroup;

import X.C0J9U;
import X.C472780IZd;
import X.C475880Ied;
import X.C482310Ip0;
import X.InterfaceC1797370wlQ;
import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.CheckGroupInfoCallBack;
import com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.CreateGroupInfoCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.FansGroupService;
import com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.JoinGroupCallBack;
import com.bytedance.minigame.merge.netapi.apt.miniGame.service.AbsFansGroupRequester;
import com.minigame.merge.miniapp.game.health.ui.AbsDialog;
import com.minigame.merge.miniapp.game.health.ui.dialog.PromptDialog;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import kotlin.jvm.internal.ALambdaS172S0400000_11;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class FansGroupServiceImpl extends FansGroupService {
    public C475880Ied a;

    public final C475880Ied getFansGroupRequester() {
        return this.a;
    }

    public final void setFansGroupRequester(C475880Ied c475880Ied) {
        Intrinsics.checkNotNullParameter(c475880Ied, "<set-?>");
        this.a = c475880Ied;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Ied] */
    public FansGroupServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = new AbsFansGroupRequester(appContext) { // from class: X.0Ied
            public static final /* synthetic */ int LIZ = 0;

            @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
            public final String getPlatformSessionParam() throws ReqParamError {
                String strLIZJ = C483820IrR.LIZJ(getAppIdParam());
                if (strLIZJ != null) {
                    return strLIZJ;
                }
                throw new ReqParamError("platform session is empty");
            }

            @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
            public final String getHostSessionParam() throws ReqParamError {
                String str = ((UserInfoManager) ((AbsFansGroupRequester) this).appContext.getService(UserInfoManager.class)).getHostClientUserInfo().LJIIIIZZ;
                if (str != null && str.length() > 0) {
                    return str;
                }
                throw new ReqParamError("host session is empty");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(appContext);
                Intrinsics.checkNotNullParameter(appContext, "appContext");
            }
        };
    }

    public final void showAuth(final BdpAwemeService.AuthResultCallBack authResultCallBack) {
        String string;
        String string2;
        String string3;
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null || (string = currentActivity.getString(R.string.__res_0x7f1157ea)) == null) {
            string = "%s";
        }
        String str = String.format(string, Arrays.copyOf(new Object[]{getAppContext().getAppInfo().getAppName()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Activity currentActivity2 = getAppContext().getCurrentActivity();
        if (currentActivity2 == null || (string2 = currentActivity2.getString(R.string.__res_0x7f1157e8)) == null) {
            string2 = "";
        }
        Activity currentActivity3 = getAppContext().getCurrentActivity();
        if (currentActivity3 == null || (string3 = currentActivity3.getString(R.string.__res_0x7f1157e9)) == null) {
            string3 = "";
        }
        final Activity currentActivity4 = getAppContext().getCurrentActivity();
        if (currentActivity4 == null) {
            return;
        }
        final PromptDialog promptDialogNewInst = PromptDialog.newInst("", str, string2, string3, (byte) 0);
        promptDialogNewInst.clickLeft(new InterfaceC1797370wlQ() { // from class: X.0IpW
            @Override // X.InterfaceC1797370wlQ
            public final void LIZ(AbsDialog absDialog) {
                authResultCallBack.onUserDenied(true);
                promptDialogNewInst.dismissAllowingStateLoss();
                BdpAppContext appContext = this.getAppContext();
                int i = C482310Ip0.LIZIZ;
                C0J9U.LJFF(new RunnableC482450IpE(appContext, "cancel"), ThreadPools.defaults(), true);
            }
        });
        promptDialogNewInst.clickRight(new InterfaceC1797370wlQ() { // from class: X.0IpX
            @Override // X.InterfaceC1797370wlQ
            public final void LIZ(AbsDialog absDialog) {
                BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
                Activity activity = currentActivity4;
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                bdpAwemeService.requestAuth((FragmentActivity) activity, this.getAppContext().getAppInfo().getAppId(), authResultCallBack);
                promptDialogNewInst.dismissAllowingStateLoss();
                BdpAppContext appContext = this.getAppContext();
                int i = C482310Ip0.LIZIZ;
                C0J9U.LJFF(new RunnableC482450IpE(appContext, "authorize"), ThreadPools.defaults(), true);
            }
        });
        promptDialogNewInst.show((FragmentActivity) currentActivity4);
        final BdpAppContext appContext = getAppContext();
        int i = C482310Ip0.LIZIZ;
        C0J9U.LJFF(new Runnable() { // from class: X.0IpD
            public CallbackRunnable _d_p;
            public final /* synthetic */ String b = "create_fans_group";

            @Override // java.lang.Runnable
            public final void run() {
                C473260IaP c473260IaP = new C473260IaP("mp_auth_apply_pop_show", appContext, null, null);
                c473260IaP.LIZIZ(this.b, "auth_name");
                c473260IaP.LIZ();
            }
        }, ThreadPools.defaults(), true);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.FansGroupService
    public void joinGroup(Bundle bundle, JoinGroupCallBack callBack) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).requestOpenIdAsync().map(new ALambdaS331S0300000_11(this, bundle, callBack, 146)).start(null);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.FansGroupService
    public void checkGroupInfo(Bundle bundle, CheckGroupInfoCallBack callBack) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).requestOpenIdAsync().map(new ALambdaS948S0100000_11(objectRef, (Ref.ObjectRef<MiniAppFileDao>) 360)).map(new ALambdaS587S0200000_11(this, bundle, BalanceExecutionNormalLow.ID)).join(new ALambdaS948S0100000_11(this, 361)).map(new ALambdaS172S0400000_11(callBack, (CheckGroupInfoCallBack) objectRef, (Ref.ObjectRef<String>) bundle, (Bundle) this, (FansGroupServiceImpl) 25)).start();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.FansGroupService
    public void createGroupInfo(Bundle bundle, CreateGroupInfoCallback callback) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AbsFansGroupRequester.CreateGroupInfoParams createGroupInfoParams = new AbsFansGroupRequester.CreateGroupInfoParams();
        createGroupInfoParams.mp_id = getAppContext().getAppInfo().getAppId();
        createGroupInfoParams.group_name = bundle.getString("groupName", "");
        createGroupInfoParams.group_desc = bundle.getString("groupDesc", "");
        createGroupInfoParams.code = bundle.getString("code", "");
        requestCreateGroupInfo(createGroupInfoParams).map(new ALambdaS331S0300000_11(callback, bundle, this, 145)).start();
    }

    public final void awemeJoinGroup(String str, String str2, final JoinGroupCallBack joinGroupCallBack) {
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL("mgl_join_group_config");
        final boolean zOptBoolean = true;
        if (jSONObjectLIZLLL != null) {
            zOptBoolean = jSONObjectLIZLLL.optBoolean("enable_transfer", true);
        }
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).joinFansGroup(zOptBoolean, getAppContext().getAppInfo().getAppId(), str2, str, false, new BdpAwemeService.JoinFansGroupListener() { // from class: X.0IpT
            /* JADX WARN: Removed duplicated region for block: B:12:0x0043  */
            @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.JoinFansGroupListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSuccess(java.lang.String r7) {
                /*
                    r6 = this;
                    boolean r0 = r1
                    if (r0 != 0) goto La
                    com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.JoinGroupCallBack r0 = r2
                    r0.onSuccess()
                    return
                La:
                    boolean r0 = android.text.TextUtils.isEmpty(r7)
                    r4 = 21001(0x5209, float:2.9429E-41)
                    if (r0 != 0) goto L50
                    com.minigame.merge.miniapp.fansgroup.FansGroupServiceImpl r0 = r3
                    com.bytedance.bdp.appbase.context.BdpAppContext r0 = r0.getAppContext()
                    android.app.Activity r5 = r0.getCurrentActivity()
                    if (r5 == 0) goto L43
                    com.minigame.merge.miniapp.fansgroup.FansGroupServiceImpl r3 = r3
                    com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
                    java.lang.Class<com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService> r0 = com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService.class
                    com.bytedance.bdp.bdpbase.service.IBdpService r2 = r1.getService(r0)
                    com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService r2 = (com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService) r2
                    com.bytedance.bdp.appbase.context.BdpAppContext r0 = r3.getAppContext()
                    com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
                    java.lang.String r1 = r0.getAppId()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
                    r0 = 0
                    r2.joinGroup(r5, r1, r0, r7)
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    if (r0 != 0) goto L4a
                L43:
                    com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.JoinGroupCallBack r1 = r2
                    java.lang.String r0 = "currentActivity is null"
                    r1.onFailure(r4, r0)
                L4a:
                    com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.JoinGroupCallBack r0 = r2
                    r0.onSuccess()
                    return
                L50:
                    com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.JoinGroupCallBack r1 = r2
                    java.lang.String r0 = "joinGroup schema is null"
                    r1.onFailure(r4, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C482600IpT.onSuccess(java.lang.String):void");
            }

            @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.JoinFansGroupListener
            public final void onError(int i, String str3) {
                JoinGroupCallBack joinGroupCallBack2 = joinGroupCallBack;
                if (str3 == null) {
                    str3 = "";
                }
                joinGroupCallBack2.onFailure(i, str3);
            }
        });
    }
}
