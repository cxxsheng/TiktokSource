package com.minigame.merge.miniapp.follow;

import X.C0J9U;
import X.C1801430wry;
import X.C1801440wrz;
import X.C1801490ws4;
import X.C1801500ws5;
import X.C473260IaP;
import X.C476210IfA;
import X.C488240IyZ;
import X.RunnableC1228304kY;
import X.RunnableC1801450ws0;
import X.RunnableC1801620wsH;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.Button;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.FollowService;
import com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.callback.FollowResult;
import com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.entity.CreateFollowButtonEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.entity.ResultType;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnClickFollowButtonApiInvokeParamBuilder;
import com.minigame.merge.miniapp.component.game.GameButton;
import com.minigame.merge.miniapp.component.game.GameButtonManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class FollowServiceImpl extends FollowService {
    public final int ERROR_CODE_NETWORK_ERROR;
    public final int ERROR_CODE_NONETWORK;
    public final String a;
    public final String b;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public final String getOperateFollowButtonTAG() {
        return this.a;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.FollowService
    public Chain<NetResult<Boolean>> checkFollowState() {
        return new C476210IfA(getAppContext()).requestState().map(new ALambdaS948S0100000_11(this, 366));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "FollowServiceImpl";
        this.ERROR_CODE_NETWORK_ERROR = 2;
        this.ERROR_CODE_NONETWORK = 3;
        this.b = "CheckFollowState";
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.FollowService
    public void followOfficialAccount(final FollowService.FollowOfficialAccountListener followOfficialAccountListener) {
        Intrinsics.checkNotNullParameter(followOfficialAccountListener, "followOfficialAccountListener");
        AppBrandLogger.d(this.b, "ApiFollowOfficialAccount");
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            followOfficialAccountListener.onInternalError("activity is null");
        } else {
            new C488240IyZ(new FollowResult() { // from class: X.0wsI
                @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.callback.FollowResult
                public final void callBackResult(int i, String errMsg) {
                    Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                    if (i == 0) {
                        followOfficialAccountListener.onSuccess(i, errMsg);
                    } else {
                        followOfficialAccountListener.followOfficialAccountFail(errMsg, i);
                    }
                }
            }).LIZJ(currentActivity, getAppContext());
        }
    }

    public final void startFollowProcedure(Activity activity, final int i) {
        new C488240IyZ(new FollowResult(i) { // from class: X.0wsG
            public final String LIZ;

            {
                this.LIZ = String.valueOf(i);
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.callback.FollowResult
            public final void callBackResult(int i2, String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                OnClickFollowButtonApiInvokeParamBuilder onClickFollowButtonApiInvokeParamBuilderCreate = OnClickFollowButtonApiInvokeParamBuilder.create();
                onClickFollowButtonApiInvokeParamBuilderCreate.buttonId(this.LIZ);
                onClickFollowButtonApiInvokeParamBuilderCreate.errCode(Integer.valueOf(i2));
                onClickFollowButtonApiInvokeParamBuilderCreate.errMsg(errMsg);
                ((JsRuntimeService) this.LIZIZ.getAppContext().getService(JsRuntimeService.class)).sendMsgToJsCore("onClickFollowButton", onClickFollowButtonApiInvokeParamBuilderCreate.build().toJson().toString());
            }
        }).LIZJ(activity, getAppContext());
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0070  */
    @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.FollowService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void operateFollowButton(java.lang.String r7, java.lang.String r8, com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.FollowService.OperateFollowButtonListener r9) throws java.lang.NumberFormatException {
        /*
            r6 = this;
            java.lang.String r0 = "buttonId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "operateFollowButtonListener"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r3 = r6.a
            r5 = 1
            java.lang.Object[] r2 = new java.lang.Object[r5]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "id:"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " type:"
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4 = 0
            r2[r4] = r0
            com.tt.miniapphost.AppBrandLogger.d(r3, r2)
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r6.getAppContext()
            java.lang.Class<com.minigame.merge.miniapp.component.game.GameButtonManager> r0 = com.minigame.merge.miniapp.component.game.GameButtonManager.class
            com.bytedance.bdp.appbase.context.service.ContextService r3 = r1.getService(r0)
            com.minigame.merge.miniapp.component.game.GameButtonManager r3 = (com.minigame.merge.miniapp.component.game.GameButtonManager) r3
            boolean r0 = r3.isRendered()
            if (r0 != 0) goto L4b
            java.lang.String r0 = "render activity not found"
            r9.onInternalError(r0)
            return
        L4b:
            int r2 = java.lang.Integer.parseInt(r7)     // Catch: java.lang.NumberFormatException -> L92
            int r1 = r8.hashCode()
            r0 = 3202370(0x30dd42, float:4.487476E-39)
            if (r1 == r0) goto L81
            r0 = 3529469(0x35dafd, float:4.94584E-39)
            if (r1 == r0) goto L74
            r0 = 1557372922(0x5cd39ffa, float:4.76536929E17)
            if (r1 != r0) goto L8e
            java.lang.String r0 = "destroy"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L8e
            boolean r0 = r3.removeButton(r2)
        L6e:
            if (r0 == 0) goto L8e
            r9.onSuccess()
            return
        L74:
            java.lang.String r0 = "show"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L8e
            boolean r0 = r3.setVisible(r2, r5)
            goto L6e
        L81:
            java.lang.String r0 = "hide"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L8e
            boolean r0 = r3.setVisible(r2, r4)
            goto L6e
        L8e:
            r9.nativeViewNotFound()
            return
        L92:
            r4 = move-exception
            java.lang.String r3 = "java/lang/NumberFormatException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.mi.me.m.fo.fol74"
            java.lang.String r0 = "opefolbut"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            r9.illegalButtonId()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.follow.FollowServiceImpl.operateFollowButton(java.lang.String, java.lang.String, com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.FollowService$OperateFollowButtonListener):void");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.FollowService
    public CreateFollowButtonEntity.Result createFollowButton(String type, String str, String str2, JSONObject style) {
        GameButton c1801500ws5;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(style, "style");
        final Activity currentActivity = getAppContext().getCurrentActivity();
        GameButtonManager gameButtonManager = (GameButtonManager) getAppContext().getService(GameButtonManager.class);
        if (gameButtonManager.isRendered() && currentActivity != null) {
            if (TextUtils.equals(type, "image")) {
                StringBuilder sb = new StringBuilder();
                String strLIZJ = C1801430wry.LIZJ(getAppContext(), false, str, sb);
                if (TextUtils.isEmpty(strLIZJ)) {
                    ResultType resultType = ResultType.IMAGEERROR;
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "errMsg.toString()");
                    return new CreateFollowButtonEntity.Result(resultType, null, string);
                }
                C1801440wrz c1801440wrzLIZJ = C1801440wrz.LIZJ(null, currentActivity, strLIZJ, style);
                RoundedImageView roundedImageView = new RoundedImageView(currentActivity);
                C0J9U.LIZLLL(new RunnableC1801450ws0(roundedImageView, c1801440wrzLIZJ), true);
                c1801500ws5 = new C1801490ws4(roundedImageView, c1801440wrzLIZJ);
            } else {
                C1801440wrz c1801440wrzLIZJ2 = C1801440wrz.LIZJ(null, currentActivity, str2, style);
                Button button = new Button(currentActivity);
                C0J9U.LIZLLL(new RunnableC1801620wsH(button, c1801440wrzLIZJ2), true);
                c1801500ws5 = new C1801500ws5(button, c1801440wrzLIZJ2);
            }
            final int iAddToParentView = gameButtonManager.addToParentView(c1801500ws5);
            C0J9U.LIZLLL(new RunnableC1228304kY(c1801500ws5, new Runnable() { // from class: X.0wsF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.startFollowProcedure(currentActivity, iAddToParentView);
                    C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_btn_click", this.a.getAppContext(), null, null);
                    c473260IaPLIZ.LIZ.kv("btn_name", "follow_toutiaohao");
                    c473260IaPLIZ.LIZ();
                }
            }), true);
            C473260IaP c473260IaP = new C473260IaP("mp_btn_show", getAppContext(), null, null);
            c473260IaP.LIZ.kv("btn_name", "follow_toutiaohao");
            c473260IaP.LIZ();
            return new CreateFollowButtonEntity.Result(ResultType.SUCCESS, String.valueOf(iAddToParentView), "ok");
        }
        return new CreateFollowButtonEntity.Result(ResultType.IMAGEERROR, null, "render activity not found");
    }
}
