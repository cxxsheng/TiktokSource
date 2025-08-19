package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet;

import X.C05I4;
import X.C0XNL;
import X.C1299040jnf;
import X.C1707580uQb;
import X.C1708270uRi;
import X.C1729010uzA;
import X.C1736770vBg;
import X.C1740710vI2;
import X.C1745830vQI;
import X.C1745870vQM;
import X.C1745880vQN;
import X.C1745950vQU;
import X.C1849320y7D;
import X.C1865690yXc;
import X.C1866710yZG;
import X.C405650Foe;
import X.C518620KFl;
import X.C559630LqQ;
import X.C853520XTn;
import X.InterfaceC1702770uIq;
import X.InterfaceC1732500v4n;
import X.InterfaceC1745860vQL;
import X.InterfaceC1745940vQT;
import X.InterfaceC20453814tx;
import X.InterfaceC2323371FqG;
import X.InterfaceC2334901GLd;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.ies.hunter.model.HunterBindParams;
import com.bytedance.ies.hunter.model.HunterCreateViewParams;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ImDynamicPatch;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.ImFixLeakSetting;
import com.ss.android.ugc.aweme.im.bullet.IMBulletService;
import com.ss.android.ugc.aweme.im.bullet.abmock.ABImBulletHunterRefactorExp;
import com.ss.android.ugc.aweme.im.bullet.abmock.IMBulletScrollFpsOptimize;
import com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle;
import com.ss.android.ugc.aweme.im.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.im.bullet.api.IContainerView;
import com.ss.android.ugc.aweme.im.bullet.bean.ClientData;
import com.ss.android.ugc.aweme.im.bullet.bean.MessageInfo;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.KeyboardHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardState;
import com.ss.android.ugc.aweme.im.scheduler.fluency.FluencyTaskType;
import com.ss.android.ugc.aweme.im.scheduler.fluency.IMFluencyTaskPoolMgr;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.im.fps.ActionType;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class BulletCardCellUI extends AbsCellUI<BulletCardState> implements IBulletLifeCycle, InterfaceC1732500v4n, InterfaceC20453814tx, InterfaceC1702770uIq {
    public static final C1745950vQU Companion = new Object() { // from class: X.0vQU
    };
    public FrameLayout bubbleBgContainer;
    public InterfaceC1745860vQL bulletContainer;
    public C1745870vQM bulletParams;
    public String chatSessionId;
    public ImBulletViewContent content;
    public Message currentMessage;
    public boolean eventNeedDelaySend;
    public boolean inSampleLoad;
    public boolean isOnShow;
    public Long lastBindMsgId;
    public InterfaceC1745940vQT liveStateManager;
    public ILynxClientDelegate lynxClient;
    public BulletRoundedCardLayout viewContainer;
    public final IBulletService bulletService = IMBulletService.LJIILIIL();
    public String channel = "";
    public String bundle = "";
    public HashMap<String, String> timingInfo = new HashMap<>();
    public InterfaceC2323371FqG businessLoadLifeCycle = new InterfaceC2323371FqG() { // from class: X.1Fq8
        public HunterContext a;

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final IAnnieXLifeCycle getAnnieXLifecycle() {
            return null;
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onDestroy() {
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        @Deprecated(message = "废弃，不建议使用")
        public final void onHunterProcessContextProviderFactory(ContextProviderFactory contextProviderFactory) {
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterProcessTemplateData(LynxInitDataWrapper lynxInitDataWrapper) {
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterProcessUri(IHunterUri iHunterUri) {
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onJSRuntimeReady() {
        }

        @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
        public final void onLoadBulletStart(String str) {
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onLoadFail(Throwable th) {
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onLoadSuccess(String str) {
        }

        @Override // X.InterfaceC2323091Fpo
        public final HunterContext getHunterContext() {
            return this.a;
        }

        @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
        public final void onLoadClientDataParseEnd() {
            IMLog iMLog = IMLog.LIZ;
        }

        @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
        public final void onLoadClientDataParseStart() {
            IMLog iMLog = IMLog.LIZ;
        }

        @Override // com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
        public final void onLoadLynxEnd() {
            IMLog iMLog = IMLog.LIZ;
        }

        @Override // com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
        public final void onLoadLynxStart() {
            IMLog iMLog = IMLog.LIZ;
        }

        @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
        public final void onLoadRawDataParseEnd() {
            IMLog iMLog = IMLog.LIZ;
        }

        @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
        public final void onLoadRawDataParseStart() {
            IMLog iMLog = IMLog.LIZ;
        }

        @Override // com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
        public final void onPageUpdate() {
            IMLog iMLog = IMLog.LIZ;
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterAbility
        public final String getAbilityId() {
            return IHunterAbility.DefaultImpls.getAbilityId(this);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final IBulletLifeCycle getBulletLifecycle() {
            return new C2323061Fpl(this);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final IBulletPerfClient getBulletPerfClient() {
            return new C2323101Fpp();
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterAbility
        public final List<View> getChildViews() {
            return IHunterAbility.DefaultImpls.getChildViews(this);
        }

        @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
        public final void onFirstScreenCallBack() {
            View view;
            View view2;
            ViewGroup.LayoutParams layoutParams;
            Object obj = this.b.bulletContainer;
            if ((obj instanceof FrameLayout) && (view2 = (View) obj) != null && (layoutParams = view2.getLayoutParams()) != null) {
                layoutParams.width = -2;
                layoutParams.height = -2;
            }
            Object obj2 = this.b.bulletContainer;
            if ((obj2 instanceof FrameLayout) && (view = (View) obj2) != null) {
                view.requestLayout();
            }
        }

        public final void LIZ(HunterContext hunterContext) {
            this.a = hunterContext;
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterBind(HunterContext hunterContext) {
            LIZ(hunterContext);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterAbility
        public final boolean matchRules(HunterContext hunterContext) {
            return IHunterAbility.DefaultImpls.matchRules(this, hunterContext);
        }

        @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
        public final void onContainerIdCallBack(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        @Deprecated(message = "废弃，不建议使用")
        public final void LLIZ(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            C2323051Fpk.LJI(bundle);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterBindEnd(HunterBindParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
            C2323051Fpk.LIZ(params);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterBindStart(HunterBindParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
            C2323051Fpk.LIZIZ(this, params);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterCreateViewEnd(HunterCreateViewParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
            C2323051Fpk.LIZJ(params);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterCreateViewStart(HunterCreateViewParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
            C2323051Fpk.LIZLLL(params);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterLoadEnd(HunterLoadParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
            C2323051Fpk.LJ(params);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterLoadStart(HunterLoadParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
            C2323051Fpk.LJFF(this, params);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterProcessEnd(HunterProcessParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
            C2323051Fpk.LJII(params);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterProcessStart(HunterProcessParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
            C2323051Fpk.LJIIIIZZ(params);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterAbility
        public final void processRawSchema(IHunterUri rawUri) {
            Intrinsics.checkNotNullParameter(rawUri, "rawUri");
            IHunterAbility.DefaultImpls.processRawSchema(this, rawUri);
        }

        @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
        public final void onLoadBusinessStart(ImDynamicPatch imDynamicPatch) {
            if (!ABImBulletHunterRefactorExp.LIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLoadBusinessStart:");
                sb.append(imDynamicPatch);
                IMLog.LIZ(StringBuilderCache.release(sb));
            }
        }

        @Override // com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
        public final void onTimingInfoBack(Map<String, Object> map) {
            Object obj;
            Object obj2;
            Long l;
            long jLongValue;
            Long longOrNull;
            Long longOrNull2;
            Map map2;
            Message message = null;
            if (map != null) {
                obj = map.get("setup_timing");
            } else {
                obj = null;
            }
            if ((obj instanceof Map) && (map2 = (Map) obj) != null) {
                obj2 = map2.get("draw_end");
            } else {
                obj2 = null;
            }
            if (obj2 instanceof Long) {
                l = (Long) obj2;
            } else {
                l = null;
            }
            long jLongValue2 = 0;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            String str = this.b.timingInfo.get("msg_id");
            Message message2 = this.b.currentMessage;
            if (message2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            } else {
                message = message2;
            }
            if (Intrinsics.areEqual(str, String.valueOf(message.getMsgId()))) {
                String str2 = this.b.timingInfo.get("bind_begin_ts");
                if (str2 != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
                    jLongValue2 = longOrNull2.longValue();
                }
                String str3 = this.b.timingInfo.get("bind_end_ts");
                if (str3 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str3)) != null) {
                    longOrNull.longValue();
                }
                this.b.timingInfo.put("duration_drawend", String.valueOf(jLongValue - jLongValue2));
                C1866710yZG.LJFF("im_msg_card_bind", this.b.timingInfo);
            }
        }

        @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
        public final void onLoadBulletStart(String str, Uri uri) {
            IMLog iMLog = IMLog.LIZ;
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x007a  */
        /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
        @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onMeasureUpdate(int r9, int r10) {
            /*
                r8 = this;
                com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellUI r0 = r8.b
                com.bytedance.im.core.model.Message r0 = r0.currentMessage
                java.lang.String r7 = "currentMessage"
                r6 = 0
                if (r0 != 0) goto Ld
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
                r0 = r6
            Ld:
                java.lang.String r2 = "a:width_px"
                java.lang.String r0 = r0.getLocalExtValue(r2)
                r3 = 0
                if (r0 == 0) goto Lc5
                java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
                if (r0 == 0) goto Lc5
                int r5 = r0.intValue()
            L20:
                if (r5 == r9) goto Lc2
                com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellUI r0 = r8.b
                com.bytedance.im.core.model.Message r1 = r0.currentMessage
                if (r1 != 0) goto L2c
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
                r1 = r6
            L2c:
                java.lang.String r0 = java.lang.String.valueOf(r9)
                r1.addLocalExt(r2, r0)
                r1 = 1
            L34:
                com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellUI r0 = r8.b
                com.bytedance.im.core.model.Message r0 = r0.currentMessage
                if (r0 != 0) goto L3e
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
                r0 = r6
            L3e:
                java.lang.String r2 = "a:height_px"
                java.lang.String r0 = r0.getLocalExtValue(r2)
                if (r0 == 0) goto Lc0
                java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
                if (r0 == 0) goto Lc0
                int r4 = r0.intValue()
            L50:
                if (r4 == r10) goto Lbd
                com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellUI r0 = r8.b
                com.bytedance.im.core.model.Message r1 = r0.currentMessage
                if (r1 != 0) goto L5c
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
                r1 = r6
            L5c:
                java.lang.String r0 = java.lang.String.valueOf(r10)
                r1.addLocalExt(r2, r0)
            L63:
                com.bytedance.ies.im.core.client.MessageOperatorImpl r1 = X.C1745320vPT.LIZ()
                com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellUI r0 = r8.b
                com.bytedance.im.core.model.Message r0 = r0.currentMessage
                if (r0 != 0) goto L71
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
                r0 = r6
            L71:
                r1.LJIIL(r0, r3)
            L74:
                com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellUI r0 = r8.b
                com.ss.android.ugc.aweme.im.bullet.api.IBulletService r3 = r0.bulletService
                if (r3 == 0) goto Lba
                java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "onMeasureUpdate: msgId:"
                r2.append(r0)
                com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellUI r0 = r8.b
                com.bytedance.im.core.model.Message r0 = r0.currentMessage
                if (r0 != 0) goto Lbb
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
            L8c:
                long r0 = r6.getMsgId()
                r2.append(r0)
                java.lang.String r0 = ",input_width:"
                r2.append(r0)
                r2.append(r9)
                java.lang.String r0 = ",input_height:"
                r2.append(r0)
                r2.append(r10)
                java.lang.String r0 = ", recordWidth:"
                r2.append(r0)
                r2.append(r5)
                java.lang.String r0 = ", recordHeight:"
                r2.append(r0)
                r2.append(r4)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                r3.LJIIL(r0)
            Lba:
                return
            Lbb:
                r6 = r0
                goto L8c
            Lbd:
                if (r1 == 0) goto L74
                goto L63
            Lc0:
                r4 = 0
                goto L50
            Lc2:
                r1 = 0
                goto L34
            Lc5:
                r5 = 0
                goto L20
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C2323291Fq8.onMeasureUpdate(int, int):void");
        }
    };

    public static void android_view_View_fork_by_sceneContext_setId(View view, int i) {
        view.setId(i);
        SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellUI.onBindState()");
    }

    @Override // X.InterfaceC20453814tx
    public void destroy() {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710670uVa
    public String getCellType() {
        return "bullet";
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.b_p_res_0x7f0a12b7;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710750uVi
    public boolean isContentCell() {
        return true;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public void onBulletViewRelease() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public void onClose() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public ILynxClientDelegate getLynxClient() {
        return this.lynxClient;
    }

    @Override // X.InterfaceC1732500v4n
    public View getValidContent() {
        return getMMyView();
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public void onOpen() {
        IMLog.i("onOpen");
    }

    @Override // X.InterfaceC20453814tx
    public void stop() throws JSONException {
        sendPlayEventToFe(false);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public void onBulletViewCreate() {
        IMBulletService.LJIILIIL().LJIIL("onBulletViewCreate");
    }

    @Override // X.InterfaceC1702770uIq
    public Map<String, String> mobExt() {
        String cacheFrom;
        InterfaceC1745860vQL interfaceC1745860vQL = this.bulletContainer;
        if (interfaceC1745860vQL != null) {
            cacheFrom = interfaceC1745860vQL.getCacheFrom();
        } else {
            cacheFrom = null;
        }
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cache_from", String.valueOf(cacheFrom)));
    }

    @Override // X.InterfaceC20453814tx
    public void play() throws JSONException {
        Message message = this.currentMessage;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        if (message.getMsgId() == 0) {
            this.eventNeedDelaySend = true;
        } else {
            sendPlayEventToFe(true);
        }
    }

    private final void setClickListener() {
        BulletRoundedCardLayout bulletRoundedCardLayout = this.viewContainer;
        if (bulletRoundedCardLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(bulletRoundedCardLayout, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellUI.setClickListener.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC2431761.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC2431761 viewOnClickListenerC2431761, View view) {
                    NoticeSessionUtilsKt.LIZJ("bulletMob", new ALambdaS844S0100000_13(BulletCardCellUI.this, 404), true);
                    Message message = BulletCardCellUI.this.currentMessage;
                    String simpleName = null;
                    if (message == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                        message = null;
                    }
                    EventBusWrapper.post(new C1707580uQb(message, "chat", null));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC2431761.toString());
                            sb.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.bul.BulletCardCellUI$setClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_root_bullet_BulletCardCellUI$setClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        BulletRoundedCardLayout bulletRoundedCardLayout2 = this.viewContainer;
        if (bulletRoundedCardLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(bulletRoundedCardLayout2, new View.OnLongClickListener() { // from class: X.0BDd
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, ViewOnLongClickListenerC288700BDd.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(ViewOnLongClickListenerC288700BDd viewOnLongClickListenerC288700BDd, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC288700BDd.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.bul.BulletCardCellUI$setClickListener$2", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_root_bullet_BulletCardCellUI$setClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    CellInteract cellInteractLIZ = viewOnLongClickListenerC288700BDd.a.getMHolderContext().LIZ();
                    if (cellInteractLIZ != null) {
                        Intrinsics.checkNotNull(view);
                        cellInteractLIZ.LJJJJJ(view);
                    }
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        BulletRoundedCardLayout bulletRoundedCardLayout3 = this.viewContainer;
        if (bulletRoundedCardLayout3 != null) {
            bulletRoundedCardLayout3.setOnDoubleTapListener(new ALambdaS918S0100000_34(this, 586));
        }
    }

    private final void setContainerSizeFlag() {
        int cacheViewWidth;
        BulletCardState mState = getMState();
        int cacheViewHeight = 0;
        if (mState != null) {
            cacheViewWidth = mState.getCacheViewWidth();
        } else {
            cacheViewWidth = 0;
        }
        BulletCardState mState2 = getMState();
        if (mState2 != null) {
            cacheViewHeight = mState2.getCacheViewHeight();
        }
        InterfaceC1745860vQL interfaceC1745860vQL = this.bulletContainer;
        if (interfaceC1745860vQL != null) {
            interfaceC1745860vQL.setContainerSizeFlag(cacheViewWidth, cacheViewHeight);
        }
    }

    @Override // X.InterfaceC20453814tx
    public Rect getLocation() {
        View view;
        int[] iArr = new int[2];
        Rect rect = new Rect();
        Object obj = this.bulletContainer;
        if ((obj instanceof FrameLayout) && (view = (View) obj) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            int i = iArr[0];
            rect.set(i, iArr[1], view.getWidth() + i, iArr[1] + view.getHeight());
        }
        return rect;
    }

    @Override // X.InterfaceC20453814tx
    public String getRoomOwnerId() {
        String str;
        ImDynamicPatch imDynamicPatch;
        C1745950vQU c1745950vQU = Companion;
        ImBulletViewContent imBulletViewContent = this.content;
        Message message = null;
        if (imBulletViewContent != null && (imDynamicPatch = imBulletViewContent.getImDynamicPatch()) != null) {
            str = imDynamicPatch.card_key;
        } else {
            str = null;
        }
        c1745950vQU.getClass();
        if (Intrinsics.areEqual(str, "msg_live")) {
            Message message2 = this.currentMessage;
            if (message2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            } else {
                message = message2;
            }
            String uuid = message.getUuid();
            Intrinsics.checkNotNull(uuid);
            return uuid;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        String str;
        InterfaceC1745940vQT interfaceC1745940vQT;
        ImDynamicPatch imDynamicPatch;
        String messageId;
        ClientData clientData;
        MessageInfo messageInfo;
        super.onDetachedFromWindow();
        NoticeSessionUtilsKt.LIZJ("bulletMob", new ALambdaS865S0100000_34(this, 473), true);
        IBulletService iBulletService = this.bulletService;
        if (iBulletService != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("vh-onDetachedFromWindow:msgId:");
            C1745870vQM c1745870vQM = this.bulletParams;
            if (c1745870vQM == null || (clientData = c1745870vQM.LIZIZ) == null || (messageInfo = clientData.getMessageInfo()) == null || (messageId = messageInfo.getMessageId()) == null) {
                messageId = "";
            }
            sb.append(messageId);
            iBulletService.LJIIL(StringBuilderCache.release(sb));
        }
        EventBusWrapper.unregister(this);
        C1745950vQU c1745950vQU = Companion;
        ImBulletViewContent imBulletViewContent = this.content;
        if (imBulletViewContent != null && (imDynamicPatch = imBulletViewContent.getImDynamicPatch()) != null) {
            str = imDynamicPatch.card_key;
        } else {
            str = null;
        }
        c1745950vQU.getClass();
        if (Intrinsics.areEqual(str, "msg_live") && (interfaceC1745940vQT = this.liveStateManager) != null) {
            interfaceC1745940vQT.LIZIZ(this);
        }
        this.isOnShow = false;
        InterfaceC1745860vQL interfaceC1745860vQL = this.bulletContainer;
        if (interfaceC1745860vQL != null) {
            interfaceC1745860vQL.setMBulletLifeCycle(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() throws JSONException {
        String str;
        ImDynamicPatch imDynamicPatch;
        String messageId;
        ClientData clientData;
        MessageInfo messageInfo;
        super.onAttachedToWindow();
        IBulletService iBulletService = this.bulletService;
        String str2 = "";
        if (iBulletService != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("vh-onAttachedToWindow:msgId:");
            C1745870vQM c1745870vQM = this.bulletParams;
            if (c1745870vQM == null || (clientData = c1745870vQM.LIZIZ) == null || (messageInfo = clientData.getMessageInfo()) == null || (messageId = messageInfo.getMessageId()) == null) {
                messageId = "";
            }
            sb.append(messageId);
            iBulletService.LJIIL(StringBuilderCache.release(sb));
        }
        EventBusWrapper.register(this);
        IBulletService iBulletService2 = this.bulletService;
        if (iBulletService2 != null) {
            String str3 = this.channel;
            String str4 = this.bundle;
            String str5 = this.chatSessionId;
            if (str5 != null) {
                str2 = str5;
            }
            iBulletService2.LJIIIIZZ(str3, str4, str2);
            String str6 = this.chatSessionId;
            if (str6 != null) {
                iBulletService2.getBulletCacheData(str6).getClass();
            }
        }
        C1745950vQU c1745950vQU = Companion;
        ImBulletViewContent imBulletViewContent = this.content;
        if (imBulletViewContent != null && (imDynamicPatch = imBulletViewContent.getImDynamicPatch()) != null) {
            str = imDynamicPatch.card_key;
        } else {
            str = null;
        }
        c1745950vQU.getClass();
        if (Intrinsics.areEqual(str, "msg_live")) {
            InterfaceC1745940vQT interfaceC1745940vQT = this.liveStateManager;
            if (interfaceC1745940vQT != null) {
                interfaceC1745940vQT.LJ();
            }
            InterfaceC1745940vQT interfaceC1745940vQT2 = this.liveStateManager;
            if (interfaceC1745940vQT2 != null) {
                interfaceC1745940vQT2.LIZJ(this);
            }
            sendPlayEventToFe(false);
        }
        NoticeSessionUtilsKt.LIZJ("bulletMob", new ALambdaS865S0100000_34(this, 468), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        InterfaceC1745860vQL interfaceC1745860vQLCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String str;
        IBulletService iBulletService;
        InterfaceC1745860vQL interfaceC1745860vQL;
        super.unBind();
        IMBulletScrollFpsOptimize.LIZ.getClass();
        if (IMBulletScrollFpsOptimize.LIZ()) {
            Object obj = this.bulletContainer;
            if (obj instanceof View) {
                interfaceC1745860vQLCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) obj;
            } else {
                interfaceC1745860vQLCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = 0;
            }
        } else {
            interfaceC1745860vQLCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.cr__res_0x7f0a166e);
        }
        BulletRoundedCardLayout bulletRoundedCardLayout = this.viewContainer;
        if ((bulletRoundedCardLayout instanceof ViewGroup) && bulletRoundedCardLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(bulletRoundedCardLayout, interfaceC1745860vQLCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        if (ImFixLeakSetting.LIZ()) {
            IBulletService iBulletService2 = this.bulletService;
            if (iBulletService2 != null) {
                iBulletService2.LJIIL("removeView and clear mBulletLifeCycle and mBusinessLoadLifecycle 3");
            }
            if (interfaceC1745860vQLCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof InterfaceC1745860vQL) {
                interfaceC1745860vQL = interfaceC1745860vQLCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            } else {
                interfaceC1745860vQL = null;
            }
            clearBulletContainerLifecycle(interfaceC1745860vQL, "3");
        }
        if ((interfaceC1745860vQLCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof InterfaceC1745860vQL) && interfaceC1745860vQLCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != 0) {
            interfaceC1745860vQLCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setCacheFrom("recycle");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.bundle);
            sb.append('_');
            sb.append(this.channel);
            String strRelease = StringBuilderCache.release(sb);
            if (strRelease != null && (str = this.chatSessionId) != null && (iBulletService = this.bulletService) != null) {
                Context context = getItemView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Intrinsics.checkNotNull(interfaceC1745860vQLCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.bullet.api.IIMContainerView");
                iBulletService.LJIIIZ(context, strRelease, interfaceC1745860vQLCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, str);
            }
        }
        if (IMBulletScrollFpsOptimize.LIZ()) {
            this.bulletContainer = null;
            this.inSampleLoad = false;
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
        this.lynxClient = iLynxClientDelegate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
        setClickListener();
    }

    private final void tryLightLoad(C1745870vQM c1745870vQM) {
        Message message = this.currentMessage;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        final long msgId = message.getMsgId();
        IMFluencyTaskPoolMgr.LIZLLL("chat_room").LIZJ(new InterfaceC2334901GLd() { // from class: X.0vQH
            @Override // X.InterfaceC2334901GLd
            public final boolean LIZ() {
                return true;
            }

            @Override // X.InterfaceC2334901GLd
            public final FluencyTaskType getScheduleType() {
                return FluencyTaskType.THROTTLE;
            }

            @Override // X.InterfaceC2334901GLd
            public final String getKey() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bullet_");
                sb.append(msgId);
                return StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC2334901GLd
            public final void LIZIZ() {
                Message message2 = this.currentMessage;
                C1745880vQN imBulletParams = null;
                if (message2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                    message2 = null;
                }
                if (message2.getMsgId() != msgId) {
                    return;
                }
                this.markSampleLoad(false);
                BulletCardCellUI bulletCardCellUI = this;
                InterfaceC1745860vQL interfaceC1745860vQL = bulletCardCellUI.bulletContainer;
                if (interfaceC1745860vQL != null) {
                    BulletCardState mState = bulletCardCellUI.getMState();
                    if (mState != null) {
                        imBulletParams = mState.getImBulletParams();
                    }
                    interfaceC1745860vQL.LIZIZ(imBulletParams, this.getMHolderContext().getLifecycleOwner(), this.getItemView().getContext());
                }
            }

            @Override // X.InterfaceC2334901GLd
            public final void doResume() {
                Message message2 = this.currentMessage;
                C1745880vQN imBulletParams = null;
                if (message2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                    message2 = null;
                }
                if (message2.getMsgId() == msgId) {
                    BulletCardCellUI bulletCardCellUI = this;
                    if (bulletCardCellUI.inSampleLoad) {
                        bulletCardCellUI.markSampleLoad(false);
                        IMModuleTag iMModuleTag = IMModuleTag.FLUENCY;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("do resume light load ");
                        Message message3 = this.currentMessage;
                        if (message3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                            message3 = null;
                        }
                        sb.append(message3.getMsgId());
                        sb.append("  container ");
                        sb.append(this.bulletContainer);
                        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                        BulletCardCellUI bulletCardCellUI2 = this;
                        InterfaceC1745860vQL interfaceC1745860vQL = bulletCardCellUI2.bulletContainer;
                        if (interfaceC1745860vQL != null) {
                            BulletCardState mState = bulletCardCellUI2.getMState();
                            if (mState != null) {
                                imBulletParams = mState.getImBulletParams();
                            }
                            interfaceC1745860vQL.LIZIZ(imBulletParams, this.getMHolderContext().getLifecycleOwner(), this.getItemView().getContext());
                        }
                    }
                }
            }

            @Override // X.InterfaceC2334901GLd
            public final void doPause() {
                C1745880vQN imBulletParams;
                String bundle;
                String str;
                String channel;
                String str2;
                InterfaceC1745860vQL interfaceC1745860vQL;
                IMModuleTag iMModuleTag = IMModuleTag.FLUENCY;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("do light load ");
                Message message2 = this.currentMessage;
                C1745880vQN imBulletParams2 = null;
                if (message2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                    message2 = null;
                }
                sb.append(message2.getMsgId());
                sb.append(" container ");
                sb.append(this.bulletContainer);
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                BulletCardState mState = this.getMState();
                if (mState != null) {
                    imBulletParams = mState.getImBulletParams();
                } else {
                    imBulletParams = null;
                }
                this.markSampleLoad(true);
                InterfaceC1745860vQL interfaceC1745860vQL2 = this.bulletContainer;
                if (interfaceC1745860vQL2 != null) {
                    bundle = interfaceC1745860vQL2.getBundle();
                } else {
                    bundle = null;
                }
                if (imBulletParams != null) {
                    str = imBulletParams.LJ;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(bundle, str)) {
                    InterfaceC1745860vQL interfaceC1745860vQL3 = this.bulletContainer;
                    if (interfaceC1745860vQL3 != null) {
                        channel = interfaceC1745860vQL3.getChannel();
                    } else {
                        channel = null;
                    }
                    if (imBulletParams != null) {
                        str2 = imBulletParams.LJFF;
                    } else {
                        str2 = null;
                    }
                    if (Intrinsics.areEqual(channel, str2) && (interfaceC1745860vQL = this.bulletContainer) != null && interfaceC1745860vQL.getMSampleLoad()) {
                        return;
                    }
                }
                BulletCardCellUI bulletCardCellUI = this;
                InterfaceC1745860vQL interfaceC1745860vQL4 = bulletCardCellUI.bulletContainer;
                if (interfaceC1745860vQL4 != null) {
                    BulletCardState mState2 = bulletCardCellUI.getMState();
                    if (mState2 != null) {
                        imBulletParams2 = mState2.getImBulletParams();
                    }
                    interfaceC1745860vQL4.LIZIZ(imBulletParams2, this.getMHolderContext().getLifecycleOwner(), this.getItemView().getContext());
                }
            }
        });
    }

    public final void markSampleLoad(boolean z) {
        C1745880vQN imBulletParams;
        this.inSampleLoad = z;
        BulletCardState mState = getMState();
        if (mState != null && (imBulletParams = mState.getImBulletParams()) != null) {
            imBulletParams.LJII = z;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC1745860vQL generateBulletView(android.content.Context r4) {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.im.bullet.api.IBulletService r1 = r3.bulletService
            r2 = 0
            if (r1 == 0) goto L2c
            java.lang.String r0 = "IMCard"
            com.ss.android.ugc.aweme.im.bullet.api.IContainerView r1 = r1.generateBulletContainerView(r4, r0)
            if (r1 == 0) goto L2c
            boolean r0 = com.ss.android.ugc.aweme.im.zoom.IMViewZoomHelper.LIZJ()
            if (r0 == 0) goto L2a
            X.0y3O r0 = X.C1846950y3O.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.im.zoom.IMLargeFontModeOpt.LIZ()
            if (r0 == 0) goto L2a
            r0 = 1
        L1f:
            r1.setZoom(r0)
        L22:
            boolean r0 = r1 instanceof X.InterfaceC1745860vQL
            if (r0 == 0) goto L29
            r2 = r1
            X.0vQL r2 = (X.InterfaceC1745860vQL) r2
        L29:
            return r2
        L2a:
            r0 = 0
            goto L1f
        L2c:
            r1 = r2
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellUI.generateBulletView(android.content.Context):X.0vQL");
    }

    @Subscribe
    public final void onDeleteBullet(C405650Foe event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Message message = this.currentMessage;
        Message message2 = null;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        if (message.getMsgId() == event.LIZ) {
            Message message3 = this.currentMessage;
            if (message3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            } else {
                message2 = message3;
            }
            C1736770vBg.LIZIZ(message2);
        }
    }

    private final void adjustBgIfNeed(BulletCardState bulletCardState) {
        boolean z;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        boolean z2 = false;
        if (cellInteractLIZ != null) {
            CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
            if (cellInteractLIZ2 != null && cellInteractLIZ2.isWallpaperFinalSet()) {
                z = true;
            } else {
                z = false;
            }
            if (cellInteractLIZ.LJII(z)) {
                z2 = true;
            }
        }
        if (z2) {
            FrameLayout frameLayout = this.bubbleBgContainer;
            if (frameLayout != null) {
                frameLayout.setBackgroundResource(R.drawable.im_bg_msg_card_wallpaper_mask);
            }
        } else {
            FrameLayout frameLayout2 = this.bubbleBgContainer;
            if (frameLayout2 != null) {
                frameLayout2.setBackgroundResource(R.color.transparent);
            }
        }
        if (bulletCardState.isTransparentBg()) {
            BulletRoundedCardLayout bulletRoundedCardLayout = this.viewContainer;
            if (bulletRoundedCardLayout != null) {
                bulletRoundedCardLayout.setBackgroundResource(R.color.transparent);
            }
            FrameLayout frameLayout3 = this.bubbleBgContainer;
            if (frameLayout3 != null) {
                frameLayout3.setBackgroundResource(R.color.transparent);
            }
            View contentView = getMHolderContext().getContentView();
            if (contentView != null) {
                contentView.setBackgroundResource(R.color.transparent);
            }
        }
    }

    private final void doNormalCreateAndBind(C1745870vQM c1745870vQM) {
        IBulletService iBulletService = this.bulletService;
        if (iBulletService != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("走托底逻辑doNormalCreateAndBind（），创建view并且bind，msgId=");
            Message message = this.currentMessage;
            if (message == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                message = null;
            }
            sb.append(message.getMsgId());
            iBulletService.LJIIL(StringBuilderCache.release(sb));
        }
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJFF(ActionType.BULLET_BIND, new ALambdaS865S0100000_34(this, 466), (AnonymousClass2) new Function0<Map<String, ? extends String>>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellUI.doNormalCreateAndBind.2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, ? extends String> invoke() {
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "create_view"));
            }
        });
        NoticeSessionUtilsKt.LIZJ("bulletMob", new ALambdaS865S0100000_34(c1745870vQM, 467), true);
        bindForView(c1745870vQM);
    }

    private final void sendPlayEventToFe(boolean z) throws JSONException {
        String str;
        IBulletService iBulletService = this.bulletService;
        if (iBulletService != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendPlayEventToFe(), id = ");
            sb.append(getRoomOwnerId());
            sb.append(", isPlay = ");
            sb.append(z);
            iBulletService.LJIIL(StringBuilderCache.release(sb));
        }
        if (z) {
            str = "play";
        } else {
            str = "stop";
        }
        InterfaceC1745860vQL interfaceC1745860vQL = this.bulletContainer;
        if (interfaceC1745860vQL != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("type", str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.bul.BulletCardCellUI", "senpletfe", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
            }
            interfaceC1745860vQL.LJIJJLI("cardPlayStatus", jSONObject);
        }
    }

    private final InterfaceC1745860vQL tryGetPrefetch(C1745870vQM c1745870vQM) {
        IContainerView iContainerViewLJFF;
        ClientData clientData;
        Message message = this.currentMessage;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        String uuid = message.getUuid();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
        Message message2 = this.currentMessage;
        if (message2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message2 = null;
        }
        long msgId = message2.getMsgId();
        Message message3 = this.currentMessage;
        if (message3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message3 = null;
        }
        long orderIndex = message3.getOrderIndex();
        Message message4 = this.currentMessage;
        if (message4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message4 = null;
        }
        C1708270uRi c1708270uRi = new C1708270uRi(uuid, msgId, orderIndex, message4.getContent());
        IBulletService iBulletService = this.bulletService;
        if (iBulletService != null) {
            Context context = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String str = this.channel;
            String str2 = this.bundle;
            if (c1745870vQM != null) {
                clientData = c1745870vQM.LIZIZ;
            } else {
                clientData = null;
            }
            String str3 = this.chatSessionId;
            if (str3 == null) {
                str3 = "";
            }
            iContainerViewLJFF = iBulletService.LJFF(context, clientData, c1708270uRi, str, str2, str3);
        } else {
            iContainerViewLJFF = null;
        }
        if (!(iContainerViewLJFF instanceof InterfaceC1745860vQL)) {
            return null;
        }
        return (InterfaceC1745860vQL) iContainerViewLJFF;
    }

    private final void bindForView(C1745870vQM c1745870vQM) {
        int cacheViewWidth;
        Integer numValueOf;
        Integer numValueOf2;
        Message message = this.currentMessage;
        C1745880vQN imBulletParams = null;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        this.lastBindMsgId = Long.valueOf(message.getMsgId());
        BulletCardState mState = getMState();
        int cacheViewHeight = -1;
        if (mState != null) {
            cacheViewWidth = mState.getCacheViewWidth();
        } else {
            cacheViewWidth = -1;
        }
        BulletCardState mState2 = getMState();
        if (mState2 != null) {
            cacheViewHeight = mState2.getCacheViewHeight();
        }
        IBulletService iBulletService = this.bulletService;
        if (iBulletService != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#bindForView,msgId:");
            Message message2 = this.currentMessage;
            if (message2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                message2 = null;
            }
            sb.append(message2.getMsgId());
            sb.append(", containerHeight:");
            InterfaceC1745860vQL interfaceC1745860vQL = this.bulletContainer;
            if (interfaceC1745860vQL != null) {
                numValueOf = Integer.valueOf(interfaceC1745860vQL.getMHeight());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", containerWidth:");
            InterfaceC1745860vQL interfaceC1745860vQL2 = this.bulletContainer;
            if (interfaceC1745860vQL2 != null) {
                numValueOf2 = Integer.valueOf(interfaceC1745860vQL2.getMWidth());
            } else {
                numValueOf2 = null;
            }
            sb.append(numValueOf2);
            sb.append(",所以，container.setContainerSizeFlag(");
            sb.append(cacheViewWidth);
            sb.append(',');
            sb.append(cacheViewHeight);
            sb.append(')');
            iBulletService.LJIIL(StringBuilderCache.release(sb));
        }
        InterfaceC1745860vQL interfaceC1745860vQL3 = this.bulletContainer;
        if (interfaceC1745860vQL3 != null) {
            interfaceC1745860vQL3.setContainerSizeFlag(cacheViewWidth, cacheViewHeight);
        }
        BulletCardState mState3 = getMState();
        if (mState3 != null && mState3.getSupportLightLoad()) {
            if (tryBindImmediate(c1745870vQM)) {
                return;
            }
            tryLightLoad(c1745870vQM);
            return;
        }
        markSampleLoad(false);
        InterfaceC1745860vQL interfaceC1745860vQL4 = this.bulletContainer;
        if (interfaceC1745860vQL4 != null) {
            BulletCardState mState4 = getMState();
            if (mState4 != null) {
                imBulletParams = mState4.getImBulletParams();
            }
            interfaceC1745860vQL4.LIZIZ(imBulletParams, getMHolderContext().getLifecycleOwner(), getItemView().getContext());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0024, code lost:
    
        if (r4.LJII(r2, r1, r0) != false) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean tryBindImmediate(X.C1745870vQM r7) {
        /*
            r6 = this;
            X.0vQL r4 = r6.bulletContainer
            r5 = 0
            r3 = 0
            if (r4 == 0) goto L14
            if (r7 == 0) goto L7f
            com.bytedance.im.core.proto.ImDynamicPatch r2 = r7.LIZ
            com.ss.android.ugc.aweme.im.bullet.bean.ClientData r1 = r7.LIZIZ
            java.util.Map<java.lang.String, java.lang.String> r0 = r7.LIZJ
        Le:
            boolean r0 = r4.LJIILIIL(r2, r1, r0)
            if (r0 != 0) goto L26
        L14:
            X.0vQL r4 = r6.bulletContainer
            if (r4 == 0) goto L83
            if (r7 == 0) goto L7b
            com.bytedance.im.core.proto.ImDynamicPatch r2 = r7.LIZ
            com.ss.android.ugc.aweme.im.bullet.bean.ClientData r1 = r7.LIZIZ
            java.util.Map<java.lang.String, java.lang.String> r0 = r7.LIZJ
        L20:
            boolean r0 = r4.LJII(r2, r1, r0)
            if (r0 == 0) goto L83
        L26:
            r6.markSampleLoad(r5)
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r4 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.FLUENCY
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "cache on show "
            r2.append(r0)
            com.bytedance.im.core.model.Message r0 = r6.currentMessage
            if (r0 != 0) goto L3e
            java.lang.String r0 = "currentMessage"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r3
        L3e:
            long r0 = r0.getMsgId()
            r2.append(r0)
            java.lang.String r0 = " container "
            r2.append(r0)
            X.0vQL r0 = r6.bulletContainer
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZ(r4, r0, r3)
            X.0vQL r2 = r6.bulletContainer
            if (r2 == 0) goto L79
            X.05I4 r0 = r6.getMState()
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardState r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardState) r0
            if (r0 == 0) goto L66
            X.0vQN r3 = r0.getImBulletParams()
        L66:
            X.0MlK r0 = r6.getMHolderContext()
            androidx.lifecycle.LifecycleOwner r1 = r0.getLifecycleOwner()
            android.view.View r0 = r6.getItemView()
            android.content.Context r0 = r0.getContext()
            r2.LIZIZ(r3, r1, r0)
        L79:
            r0 = 1
            return r0
        L7b:
            r2 = r3
            r1 = r3
            r0 = r3
            goto L20
        L7f:
            r2 = r3
            r1 = r3
            r0 = r3
            goto Le
        L83:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellUI.tryBindImmediate(X.0vQM):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Object systemService;
        WindowManager windowManager;
        BulletRoundedCardLayout bulletRoundedCardLayout;
        Display defaultDisplay;
        View view;
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.bubbleBgContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.rl5);
        IMBulletScrollFpsOptimize.LIZ.getClass();
        if (!IMBulletScrollFpsOptimize.LIZ()) {
            InterfaceC1745860vQL interfaceC1745860vQL = (InterfaceC1745860vQL) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.cr__res_0x7f0a166e);
            this.bulletContainer = interfaceC1745860vQL;
            if ((interfaceC1745860vQL instanceof FrameLayout) && (view = (View) interfaceC1745860vQL) != null) {
                view.setVisibility(0);
            }
        }
        this.viewContainer = (BulletRoundedCardLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.b_p_res_0x7f0a12b7);
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ != null) {
            systemService = activityLJ.getSystemService("window");
        } else {
            systemService = null;
        }
        if (systemService instanceof WindowManager) {
            windowManager = (WindowManager) systemService;
        } else {
            windowManager = null;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            defaultDisplay.getRealMetrics(displayMetrics);
        }
        bindLoadListenerAndLifeCycle(this.bulletContainer, true);
        Context context = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.liveStateManager = (InterfaceC1745940vQT) InjectionViewModelKt.LIZIZ(context, "live_state_manager");
        if (ABIMExperienceOptPart1.LJFF() && (bulletRoundedCardLayout = this.viewContainer) != null) {
            bulletRoundedCardLayout.setRadius(MathKt__MathJVMKt.roundToInt(ABIMExperienceOptPart1.LJIIL()));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCardToKeyboardSafeDistance(C518620KFl event) {
        String messageId;
        ImDynamicPatch imDynamicPatch;
        String str;
        ClientData clientData;
        MessageInfo messageInfo;
        View view;
        String messageId2;
        ImDynamicPatch imDynamicPatch2;
        String str2;
        ClientData clientData2;
        MessageInfo messageInfo2;
        String messageId3;
        ImDynamicPatch imDynamicPatch3;
        String str3;
        ClientData clientData3;
        MessageInfo messageInfo3;
        Intrinsics.checkNotNullParameter(event, "event");
        long j = event.LIZ;
        Message message = this.currentMessage;
        Message message2 = null;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        String str4 = "";
        if (j != message.getMsgId()) {
            IBulletService iBulletService = this.bulletService;
            if (iBulletService != null) {
                C1745870vQM c1745870vQM = this.bulletParams;
                if (c1745870vQM == null || (clientData3 = c1745870vQM.LIZIZ) == null || (messageInfo3 = clientData3.getMessageInfo()) == null || (messageId3 = messageInfo3.getMessageId()) == null) {
                    messageId3 = "";
                }
                C1745870vQM c1745870vQM2 = this.bulletParams;
                if (c1745870vQM2 != null && (imDynamicPatch3 = c1745870vQM2.LIZ) != null && (str3 = imDynamicPatch3.card_type) != null) {
                    str4 = str3;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(",event.messageId != currentMessage.msgId:");
                sb.append(event.LIZ);
                sb.append(" != ");
                Message message3 = this.currentMessage;
                if (message3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                } else {
                    message2 = message3;
                }
                sb.append(message2.getMsgId());
                iBulletService.LJI(messageId3, str4, "onCardToKeyboardSafeDistance", "msgId not same", StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        Object obj = this.bulletContainer;
        if (obj == null) {
            IBulletService iBulletService2 = this.bulletService;
            if (iBulletService2 != null) {
                C1745870vQM c1745870vQM3 = this.bulletParams;
                if (c1745870vQM3 == null || (clientData2 = c1745870vQM3.LIZIZ) == null || (messageInfo2 = clientData2.getMessageInfo()) == null || (messageId2 = messageInfo2.getMessageId()) == null) {
                    messageId2 = "";
                }
                C1745870vQM c1745870vQM4 = this.bulletParams;
                if (c1745870vQM4 != null && (imDynamicPatch2 = c1745870vQM4.LIZ) != null && (str2 = imDynamicPatch2.card_type) != null) {
                    str4 = str2;
                }
                iBulletService2.LJI(messageId2, str4, "onCardToKeyboardSafeDistance", "bulletContainer is null", "onCardToKeyboardSafeDistance() :bulletContainer=null");
                return;
            }
            return;
        }
        int[] iArr = new int[2];
        if ((obj instanceof FrameLayout) && (view = (View) obj) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        }
        int i = iArr[1];
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ == null) {
            IBulletService iBulletService3 = this.bulletService;
            if (iBulletService3 != null) {
                C1745870vQM c1745870vQM5 = this.bulletParams;
                if (c1745870vQM5 == null || (clientData = c1745870vQM5.LIZIZ) == null || (messageInfo = clientData.getMessageInfo()) == null || (messageId = messageInfo.getMessageId()) == null) {
                    messageId = "";
                }
                C1745870vQM c1745870vQM6 = this.bulletParams;
                if (c1745870vQM6 != null && (imDynamicPatch = c1745870vQM6.LIZ) != null && (str = imDynamicPatch.card_type) != null) {
                    str4 = str;
                }
                iBulletService3.LJI(messageId, str4, "onCardToKeyboardSafeDistance", "activity is null", "activity=null");
                return;
            }
            return;
        }
        AhaUtil.Companion.getClass();
        int screenHeight = (UIUtils.getScreenHeight(activityLJ) + C853520XTn.LIZLLL(activityLJ)) - i;
        KeyboardHelper.Companion companion = KeyboardHelper.Companion;
        int keyboardHeight = screenHeight - companion.getKeyboardHeight();
        int iLIZ = C1865690yXc.LIZ(event.LIZIZ);
        IBulletService iBulletService4 = this.bulletService;
        if (iBulletService4 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onCardToKeyboardSafeDistance():keyboardHeight=");
            sb2.append(companion.getKeyboardHeight());
            sb2.append(", currentDistance=");
            sb2.append(keyboardHeight);
            sb2.append(", targetDistance=");
            sb2.append(iLIZ);
            iBulletService4.LJIIL(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("keyboardHeight=");
        sb3.append(companion.getKeyboardHeight());
        sb3.append(", currentDistance=");
        sb3.append(keyboardHeight);
        sb3.append(", targetDistance=");
        sb3.append(iLIZ);
        IMLog.i("cardToKeyboardSafeDistance", StringBuilderCache.release(sb3));
        if (keyboardHeight < iLIZ) {
            int i2 = iLIZ - keyboardHeight;
            Message message4 = this.currentMessage;
            if (message4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            } else {
                message2 = message4;
            }
            EventBusWrapper.post(new C1299040jnf(i2, message2.getConversationId()));
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        C1745830vQI.LIZ(uri);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadFail(Uri uri, Throwable th) {
        C1745830vQI.LIZJ(uri, th);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onFallback(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        IMLog.i("onRuntimeReady");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d197e, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final void clearBulletContainerLifecycle(InterfaceC1745860vQL interfaceC1745860vQL, String str) {
        IBulletService iBulletService = this.bulletService;
        if (iBulletService != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeView and clear mBulletLifeCycle and mBusinessLoadLifecycle ");
            sb.append(str);
            iBulletService.LJIIL(StringBuilderCache.release(sb));
        }
        if (interfaceC1745860vQL != null) {
            interfaceC1745860vQL.setMBulletLifeCycle(null);
            if (interfaceC1745860vQL != null) {
                interfaceC1745860vQL.setMBusinessLoadLifecycle(null);
            }
        }
    }

    public final void bindLoadListenerAndLifeCycle(InterfaceC1745860vQL interfaceC1745860vQL, boolean z) {
        IBulletLifeCycle mBulletLifeCycle;
        if (z && interfaceC1745860vQL != null) {
            interfaceC1745860vQL.setContainerSizeFlag(-1, -1);
        }
        BusinessLoadLifecycle mBusinessLoadLifecycle = null;
        if (interfaceC1745860vQL != null) {
            mBulletLifeCycle = interfaceC1745860vQL.getMBulletLifeCycle();
        } else {
            mBulletLifeCycle = null;
        }
        if (!Intrinsics.areEqual(mBulletLifeCycle, this)) {
            if (interfaceC1745860vQL != null) {
                interfaceC1745860vQL.setMBulletLifeCycle(this);
                mBusinessLoadLifecycle = interfaceC1745860vQL.getMBusinessLoadLifecycle();
            }
        } else if (interfaceC1745860vQL != null) {
            mBusinessLoadLifecycle = interfaceC1745860vQL.getMBusinessLoadLifecycle();
        }
        if (!Intrinsics.areEqual(mBusinessLoadLifecycle, this.businessLoadLifeCycle) && interfaceC1745860vQL != null) {
            interfaceC1745860vQL.setMBusinessLoadLifecycle(this.businessLoadLifeCycle);
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) throws JSONException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        C1745830vQI.LJ(uri);
        if (this.eventNeedDelaySend) {
            Message message = this.currentMessage;
            if (message == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                message = null;
            }
            if (message.getMsgId() != 0) {
                this.eventNeedDelaySend = false;
                sendPlayEventToFe(true);
            }
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
        C1745830vQI.LIZIZ(uri);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        C1745830vQI.LIZLLL(uri, schemaModelUnion);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((BulletCardState) c05i4, i, (List<? extends Object>) list);
    }

    private final void mobBindDuration(final long j, final String str, final String str2) {
        NoticeSessionUtilsKt.LIZJ("bulletMob", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellUI.mobBindDuration.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJIJJLI(System.currentTimeMillis() - j, "duration");
                c1849320y7D.LJJIFFI("channel", str);
                c1849320y7D.LJJIFFI("bundle", str2);
                C1866710yZG.LJFF("bullet_card_show", c1849320y7D.builder());
                return Unit.INSTANCE;
            }
        }, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardState r13, int r14, java.util.List<? extends java.lang.Object> r15) {
        /*
            Method dump skipped, instructions count: 774
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellUI.onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardState, int, java.util.List):void");
    }

    @Override // X.InterfaceC1702770uIq
    public void mobBindTime(long j, long j2, int i, int i2, Boolean bool, Message msg) {
        String string;
        String string2;
        String cacheFrom;
        String str;
        ImDynamicPatch imDynamicPatch;
        String str2;
        Object objLJ;
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            this.timingInfo.clear();
            HashMap<String, String> map = this.timingInfo;
            Message message = this.currentMessage;
            if (message == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                message = null;
            }
            map.put("msg_id", String.valueOf(message.getMsgId()));
            this.timingInfo.put(PushMessageHelper.MESSAGE_TYPE, "110");
            HashMap<String, String> map2 = this.timingInfo;
            ImBulletViewContent imBulletViewContent = this.content;
            String str3 = "";
            if (imBulletViewContent == null || (string = Integer.valueOf(imBulletViewContent.getType()).toString()) == null) {
                string = "";
            }
            map2.put("awe_type", string);
            this.timingInfo.put("duration_bind", String.valueOf(i));
            this.timingInfo.put("duration_create", String.valueOf(i2));
            this.timingInfo.put("channel", this.channel);
            this.timingInfo.put("bundle", this.bundle);
            HashMap<String, String> map3 = this.timingInfo;
            InterfaceC1745860vQL interfaceC1745860vQL = this.bulletContainer;
            if (interfaceC1745860vQL == null || (objLJ = interfaceC1745860vQL.LJ()) == null || (string2 = objLJ.toString()) == null) {
                string2 = "";
            }
            map3.put("from_type", string2);
            HashMap<String, String> map4 = this.timingInfo;
            InterfaceC1745860vQL interfaceC1745860vQL2 = this.bulletContainer;
            if (interfaceC1745860vQL2 == null || (cacheFrom = interfaceC1745860vQL2.getCacheFrom()) == null) {
                cacheFrom = "";
            }
            map4.put("cache_from", cacheFrom);
            HashMap<String, String> map5 = this.timingInfo;
            ImBulletViewContent imBulletViewContent2 = this.content;
            if (imBulletViewContent2 != null && (imDynamicPatch = imBulletViewContent2.getImDynamicPatch()) != null && (str2 = imDynamicPatch.card_type) != null) {
                str3 = str2;
            }
            map5.put("card_type", str3);
            this.timingInfo.put("bind_begin_ts", String.valueOf(j));
            this.timingInfo.put("bind_end_ts", String.valueOf(j2));
            HashMap<String, String> map6 = this.timingInfo;
            String str4 = "0";
            if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            map6.put("is_first_frame", str);
            this.timingInfo.put("duration_drawend", String.valueOf(i));
            HashMap<String, String> map7 = this.timingInfo;
            if (C1729010uzA.LIZLLL) {
                str4 = ProfileManager.VERSION;
            }
            map7.put("has_scrolled", str4);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.bul.BulletCardCellUI", "mobBindTime", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
