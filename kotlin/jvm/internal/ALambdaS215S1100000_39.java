package kotlin.jvm.internal;

import X.AnonymousClass1231;
import X.AnonymousClass1258;
import X.C124W;
import X.C19522511Jk;
import X.C19633311ku;
import X.C19633411kv;
import X.C19640611m5;
import X.C19681911sk;
import X.C19682011sl;
import X.C197347123a;
import X.C197349123c;
import X.C19758012Bz;
import X.C1EWE;
import X.C1F0T;
import X.C826900WPd;
import X.InterfaceC19530911Mq;
import X.InterfaceC197421125w;
import X.InterfaceC197466127p;
import Y.ACListenerS25S1300000_39;
import Y.ACListenerS561S0100000_39;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.util.Log;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.impl.model.BcmPageInfo;
import com.bytedance.android.btm.api.model.BufferBtm;
import com.bytedance.android.btm.impl.page.lifecycle.PauseFuncOrigin;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFilterReason;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFuncOrigin;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseStatus;
import com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV5;
import com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV6;
import com.bytedance.android.gamecp.business.gamedetail.component.nav.NavBarWidget;
import com.bytedance.android.gamecp.business.gamedetail.page.root.GameDetailPreRequestUtil;
import com.bytedance.android.gamecp.business.gamedetail.view.NestedChildRecyclerView;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.ILiveActionHandleService;
import com.bytedance.caijing.sdk.biz.ccm.api.CJCcmApiService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.desktop.DesktopHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper;
import com.bytedance.gamecp.cloudgame_impl.instance.CGInstanceManagerV2;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGLauncherProvider;
import com.bytedance.ies.popviewmanager.CPopViewManagerTask;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.panel.digg.DoubleClickDiggResManagerKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public class ALambdaS215S1100000_39 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS215S1100000_39(Activity activity, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = activity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS215S1100000_39(PageInfo pageInfo, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = pageInfo;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS215S1100000_39(DesktopHelper desktopHelper, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = desktopHelper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS215S1100000_39(CGLauncherProvider cGLauncherProvider, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = cGLauncherProvider;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS215S1100000_39(String str, C19522511Jk c19522511Jk, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = c19522511Jk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS215S1100000_39(String str, C19633311ku c19633311ku, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = c19633311ku;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS215S1100000_39(String str, C1F0T c1f0t, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = c1f0t;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS215S1100000_39(String str, PauseFuncOrigin pauseFuncOrigin, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = pauseFuncOrigin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS215S1100000_39(String str, ResumeFilterReason resumeFilterReason, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = resumeFilterReason;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS215S1100000_39(String str, ResumeFuncOrigin resumeFuncOrigin, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = resumeFuncOrigin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS215S1100000_39(Function0 function0, Function0<Unit> function02, String str) {
        super(0);
        this.$t = str;
        this.l1 = function0;
        this.s0 = function02;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS215S1100000_39 aLambdaS215S1100000_39) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("activity", aLambdaS215S1100000_39.s0);
        jSONObject.put("resumeFuncOrigin", (ResumeFuncOrigin) aLambdaS215S1100000_39.l1);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS215S1100000_39 aLambdaS215S1100000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS215S1100000_39.s0);
        sb.append(", result is ");
        sb.append((ResumeFilterReason) aLambdaS215S1100000_39.l1);
        sb.append(" by super");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS215S1100000_39 aLambdaS215S1100000_39) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pageInfo", (PageInfo) aLambdaS215S1100000_39.l1);
        jSONObject.put("pausedInfo", aLambdaS215S1100000_39.s0);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS215S1100000_39 aLambdaS215S1100000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Get top buffer,buffer:");
        sb.append((BufferBtm) aLambdaS215S1100000_39.l1);
        sb.append(",path:");
        sb.append(aLambdaS215S1100000_39.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS215S1100000_39 aLambdaS215S1100000_39) {
        Context context = ((AudienceGameDetailInfoWidgetV5) aLambdaS215S1100000_39.l1).context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        C19640611m5.LIZLLL(context, aLambdaS215S1100000_39.s0, MapsKt__MapsKt.emptyMap());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS215S1100000_39 aLambdaS215S1100000_39) {
        Context context = ((AudienceGameDetailInfoWidgetV6) aLambdaS215S1100000_39.l1).context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        C19640611m5.LIZLLL(context, aLambdaS215S1100000_39.s0, MapsKt__MapsKt.emptyMap());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS215S1100000_39 aLambdaS215S1100000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS215S1100000_39.s0);
        sb.append(", result is ");
        sb.append((ResumeFilterReason) aLambdaS215S1100000_39.l1);
        sb.append(" by super");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS215S1100000_39 aLambdaS215S1100000_39) {
        CJCcmApiService cJCcmApiService = (CJCcmApiService) CJServiceManager.INSTANCE.getService(CJCcmApiService.class);
        if (cJCcmApiService != null) {
            cJCcmApiService.startCcmHomeActivity((Activity) aLambdaS215S1100000_39.l1, aLambdaS215S1100000_39.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS215S1100000_39 aLambdaS215S1100000_39) {
        DesktopHelper desktopHelper = (DesktopHelper) aLambdaS215S1100000_39.l1;
        C1EWE.LIZIZ(4, desktopHelper.c, "clearShortcutRequestRecord");
        desktopHelper.f = null;
        ((DesktopHelper) aLambdaS215S1100000_39.l1).LJIILJJIL(aLambdaS215S1100000_39.s0, "fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS215S1100000_39 aLambdaS215S1100000_39) {
        InterfaceC197421125w interfaceC197421125w = ((CloudGameDialogHelper) aLambdaS215S1100000_39.l1).a.LIZ;
        if (interfaceC197421125w != null) {
            interfaceC197421125w.LJJIIZ(CloudGameCloseReason.Companion.fromSuc(aLambdaS215S1100000_39.s0, CloudGameCloseStatus.USER_STOP));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS215S1100000_39 aLambdaS215S1100000_39) {
        InterfaceC197421125w interfaceC197421125w = ((CloudGameDialogHelper) aLambdaS215S1100000_39.l1).a.LIZ;
        if (interfaceC197421125w != null) {
            CloudGameCloseReason.Companion companion = CloudGameCloseReason.Companion;
            String str = aLambdaS215S1100000_39.s0;
            if (str == null) {
                str = "";
            }
            interfaceC197421125w.LJJIIZ(companion.fromSuc(str, CloudGameCloseStatus.USER_STOP));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS215S1100000_39 aLambdaS215S1100000_39) {
        InterfaceC197421125w interfaceC197421125w = ((CloudGameDialogHelper) aLambdaS215S1100000_39.l1).a.LIZ;
        if (interfaceC197421125w != null) {
            interfaceC197421125w.LJJIIZ(CloudGameCloseReason.Companion.fromFail("running_abnormal_quit", CloudGameCloseStatus.USER_STOP, aLambdaS215S1100000_39.s0, false));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS215S1100000_39 aLambdaS215S1100000_39) {
        C197347123a.LIZLLL(((CGLauncherProvider) aLambdaS215S1100000_39.l1).b, "txPreGameLogin fail");
        CGInstanceManagerV2.LJFF(aLambdaS215S1100000_39.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS215S1100000_39 aLambdaS215S1100000_39) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("obj", aLambdaS215S1100000_39.s0);
        jSONObject.put("pauseFuncOrigin", (PauseFuncOrigin) aLambdaS215S1100000_39.l1);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS215S1100000_39 aLambdaS215S1100000_39) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("obj", aLambdaS215S1100000_39.s0);
        jSONObject.put("resumeFuncOrigin", (ResumeFuncOrigin) aLambdaS215S1100000_39.l1);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS215S1100000_39 aLambdaS215S1100000_39) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("obj", aLambdaS215S1100000_39.s0);
        jSONObject.put("pageTree", ((C1F0T) aLambdaS215S1100000_39.l1).toString());
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS215S1100000_39 aLambdaS215S1100000_39) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("page", aLambdaS215S1100000_39.s0);
        jSONObject.put("pauseFuncOrigin", (PauseFuncOrigin) aLambdaS215S1100000_39.l1);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS215S1100000_39 aLambdaS215S1100000_39) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("obj", aLambdaS215S1100000_39.s0);
        jSONObject.put("resumeFuncOrigin", (ResumeFuncOrigin) aLambdaS215S1100000_39.l1);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS215S1100000_39 aLambdaS215S1100000_39) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("dialog", aLambdaS215S1100000_39.s0);
        jSONObject.put("resumeFuncOrigin", (ResumeFuncOrigin) aLambdaS215S1100000_39.l1);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS215S1100000_39 aLambdaS215S1100000_39) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fragment", aLambdaS215S1100000_39.s0);
        jSONObject.put("resumeFuncOrigin", (ResumeFuncOrigin) aLambdaS215S1100000_39.l1);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS215S1100000_39 aLambdaS215S1100000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageShowCallback ");
        sb.append(((PageInfo) aLambdaS215S1100000_39.l1) instanceof BcmPageInfo);
        sb.append(", pre=");
        sb.append(aLambdaS215S1100000_39.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS215S1100000_39 aLambdaS215S1100000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("oldShowId=");
        sb.append(aLambdaS215S1100000_39.s0);
        sb.append(", newShowId=");
        sb.append(((PageInfo) aLambdaS215S1100000_39.l1).getPageShowId());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS215S1100000_39 aLambdaS215S1100000_39) {
        final NavBarWidget navBarWidget = (NavBarWidget) aLambdaS215S1100000_39.l1;
        Integer numLh = navBarWidget.Lh(aLambdaS215S1100000_39.s0);
        if (numLh == null) {
            navBarWidget.B = false;
        } else {
            final int iIntValue = numLh.intValue();
            final NestedChildRecyclerView nestedChildRecyclerViewZb = navBarWidget.Zb();
            if (nestedChildRecyclerViewZb == null) {
                navBarWidget.B = false;
            } else {
                TimonTransmit.android_view_View_post(nestedChildRecyclerViewZb, new Runnable() { // from class: X.11uD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        RecyclerView.LayoutManager layoutManager = nestedChildRecyclerViewZb.getLayoutManager();
                        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                        final NavBarWidget navBarWidget2 = navBarWidget;
                        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(navBarWidget2.context) { // from class: X.11uC
                            @Override // androidx.recyclerview.widget.LinearSmoothScroller
                            public final int getVerticalSnapPreference() {
                                return -1;
                            }

                            @Override // androidx.recyclerview.widget.LinearSmoothScroller
                            public final int calculateDyToMakeVisible(View view, int i) {
                                int iLIZIZ;
                                int iCalculateDyToMakeVisible = super.calculateDyToMakeVisible(view, i);
                                C19626811jr c19626811jr = (C19626811jr) C19622511jA.LIZ(navBarWidget2, C19634111l2.LIZIZ);
                                if (c19626811jr != null && c19626811jr.LJII()) {
                                    iLIZIZ = C826900WPd.LIZIZ(12.0f);
                                } else {
                                    iLIZIZ = C826900WPd.LIZIZ(8.0f);
                                }
                                if (getTargetPosition() != 0) {
                                    iCalculateDyToMakeVisible -= iLIZIZ;
                                }
                                if (iCalculateDyToMakeVisible == 0) {
                                    navBarWidget2.B = false;
                                }
                                return iCalculateDyToMakeVisible;
                            }
                        };
                        linearSmoothScroller.setTargetPosition(iIntValue);
                        layoutManager.startSmoothScroll(linearSmoothScroller);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS215S1100000_39 aLambdaS215S1100000_39) {
        boolean z = GameDetailPreRequestUtil.LIZ;
        C19633411kv c19633411kvLJI = GameDetailPreRequestUtil.LJI(aLambdaS215S1100000_39.s0);
        if (c19633411kvLJI != null) {
            GameDetailPreRequestUtil.LJIIIZ("命中磁盘缓存");
            GameDetailPreRequestUtil.LJIILL(aLambdaS215S1100000_39.s0, c19633411kvLJI);
        }
        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS564S0200000_39(c19633411kvLJI, (C19633311ku) aLambdaS215S1100000_39.l1, 26));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS215S1100000_39 aLambdaS215S1100000_39) {
        C124W c124wLIZJ;
        ((DesktopHelper) aLambdaS215S1100000_39.l1).a.LJIIJ.LJIILIIL(aLambdaS215S1100000_39.s0, null, false);
        InterfaceC197421125w interfaceC197421125w = ((DesktopHelper) aLambdaS215S1100000_39.l1).a.LIZ;
        if (interfaceC197421125w != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w)) != null) {
            c124wLIZJ.LJLJI(aLambdaS215S1100000_39.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS215S1100000_39 aLambdaS215S1100000_39) {
        Context context;
        AnonymousClass1258 anonymousClass1258 = (AnonymousClass1258) aLambdaS215S1100000_39.l1;
        CloudGameDialogHelper cloudGameDialogHelper = anonymousClass1258.LJ;
        InterfaceC197421125w interfaceC197421125w = anonymousClass1258.LIZ;
        if (interfaceC197421125w != null) {
            context = interfaceC197421125w.context();
        } else {
            context = null;
        }
        cloudGameDialogHelper.LJIJI(context, aLambdaS215S1100000_39.s0, new ALambdaS870S0100000_39((AnonymousClass1258) aLambdaS215S1100000_39.l1, 230));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS215S1100000_39 aLambdaS215S1100000_39) {
        Context context;
        AnonymousClass1258 anonymousClass1258 = (AnonymousClass1258) aLambdaS215S1100000_39.l1;
        CloudGameDialogHelper cloudGameDialogHelper = anonymousClass1258.LJ;
        InterfaceC197421125w interfaceC197421125w = anonymousClass1258.LIZ;
        if (interfaceC197421125w != null) {
            context = interfaceC197421125w.context();
        } else {
            context = null;
        }
        cloudGameDialogHelper.LJIIZILJ(2104, context, aLambdaS215S1100000_39.s0, new ALambdaS870S0100000_39((AnonymousClass1258) aLambdaS215S1100000_39.l1, 233));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS215S1100000_39 aLambdaS215S1100000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopViewManagerTask queue paused by showing popview. state ");
        sb.append(((CPopViewManagerTask) aLambdaS215S1100000_39.l1).q.get());
        sb.append(" id ");
        sb.append(aLambdaS215S1100000_39.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS215S1100000_39 aLambdaS215S1100000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS215S1100000_39.s0);
        sb.append(" failed because of error: \r\n ");
        sb.append(Log.getStackTraceString(((C19522511Jk) aLambdaS215S1100000_39.l1).LIZ));
        sb.append('.');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS215S1100000_39 aLambdaS215S1100000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS215S1100000_39.s0);
        sb.append(" failed because of error: \r\n ");
        sb.append(Log.getStackTraceString(((C19522511Jk) aLambdaS215S1100000_39.l1).LIZ));
        sb.append('.');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS215S1100000_39 aLambdaS215S1100000_39) {
        ((Function0) aLambdaS215S1100000_39.l1).invoke();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download from gecko success: ");
        sb.append(aLambdaS215S1100000_39.s0);
        DoubleClickDiggResManagerKt.logI("DoubleClickDigg", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS215S1100000_39 aLambdaS215S1100000_39) {
        String str;
        InterfaceC19530911Mq hostRouteOutCertDataService = HostProxy.getHostService().getHostRouteOutCertDataService();
        if (hostRouteOutCertDataService != null) {
            hostRouteOutCertDataService.LJIJ(hostRouteOutCertDataService.LJJJI(((AudienceGameDetailInfoWidgetV5) aLambdaS215S1100000_39.l1).D), null);
        }
        ILiveActionHandleService actionHandleService = HostProxy.getHostService().getActionHandleService();
        if (actionHandleService != null) {
            Context context = ((AudienceGameDetailInfoWidgetV5) aLambdaS215S1100000_39.l1).context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            String str2 = aLambdaS215S1100000_39.s0;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            C19681911sk c19681911sk = (C19681911sk) ((AudienceGameDetailInfoWidgetV5) aLambdaS215S1100000_39.l1).props();
            if (c19681911sk != null && (str = c19681911sk.LIZIZ) != null) {
                str3 = str;
            }
            actionHandleService.openExternalBrowser(context, str2, str3);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS215S1100000_39 aLambdaS215S1100000_39) {
        String str;
        InterfaceC19530911Mq hostRouteOutCertDataService = HostProxy.getHostService().getHostRouteOutCertDataService();
        if (hostRouteOutCertDataService != null) {
            hostRouteOutCertDataService.LJIJ(hostRouteOutCertDataService.LJJJI(((AudienceGameDetailInfoWidgetV6) aLambdaS215S1100000_39.l1).D), null);
        }
        ILiveActionHandleService actionHandleService = HostProxy.getHostService().getActionHandleService();
        if (actionHandleService != null) {
            Context context = ((AudienceGameDetailInfoWidgetV6) aLambdaS215S1100000_39.l1).context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            String str2 = aLambdaS215S1100000_39.s0;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            C19682011sl c19682011sl = (C19682011sl) ((AudienceGameDetailInfoWidgetV6) aLambdaS215S1100000_39.l1).props();
            if (c19682011sl != null && (str = c19682011sl.LIZIZ) != null) {
                str3 = str;
            }
            actionHandleService.openExternalBrowser(context, str2, str3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS215S1100000_39 aLambdaS215S1100000_39) {
        FragmentActivity activity;
        C124W c124wLIZIZ;
        InterfaceC197466127p interfaceC197466127p;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        C19758012Bz c19758012Bz = ((AnonymousClass1231) aLambdaS215S1100000_39.l1).a;
        if (c19758012Bz != null && (interfaceC197466127p = c19758012Bz.LIZ) != null) {
            activity = interfaceC197466127p.getActivity();
        } else {
            activity = null;
        }
        Dialog dialogLJIIJJI = HostProxy.getHostService().getHostBusiness().LJIIJJI(activity, C826900WPd.LJIIJ(R.string.__res_0x7f1134fe), "", C826900WPd.LJIIJ(R.string.__res_0x7f1134fd), new ACListenerS25S1300000_39(aLambdaS215S1100000_39.s0, booleanRef, (AnonymousClass1231) aLambdaS215S1100000_39.l1, activity, 0), C826900WPd.LJIIJ(R.string.__res_0x7f1134fc), new ACListenerS561S0100000_39((AnonymousClass1231) aLambdaS215S1100000_39.l1, 6));
        if (dialogLJIIJJI != null) {
            final String str = aLambdaS215S1100000_39.s0;
            dialogLJIIJJI.setCanceledOnTouchOutside(true);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialogLJIIJJI, new DialogInterface.OnDismissListener() { // from class: com.bytedance.gamecp.cloudgame_impl.providerv2.CGMediaDownloadProvider$shareImage$1$3$1
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    if (!booleanRef.element) {
                        return;
                    }
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(str, null), 2, null);
                }

                @DebugMetadata(c = "com.bytedance.gamecp.cloudgame_impl.providerv2.CGMediaDownloadProvider$shareImage$1$3$1$1", f = "CGMediaDownloadProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.bytedance.gamecp.cloudgame_impl.providerv2.CGMediaDownloadProvider$shareImage$1$3$1$1, reason: invalid class name */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public final /* synthetic */ String $imagePath;
                    public int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.$imagePath = str;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass1(this.$imagePath, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                            ResultKt.throwOnFailure(obj);
                            try {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(this.$imagePath));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.g.cl.pro6.CGMediaDownloadProvider$shareImage$1$3$1$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                                C197347123a.LIZLLL("CGMediaDownloadProvider", "delete fail: " + e);
                            }
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialogLJIIJJI);
        }
        C19758012Bz c19758012Bz2 = ((AnonymousClass1231) aLambdaS215S1100000_39.l1).a;
        if (c19758012Bz2 != null && (c124wLIZIZ = C197349123c.LIZIZ(c19758012Bz2)) != null) {
            c124wLIZIZ.LJL("livesdk_cg_screenshot_window_show", MapsKt__MapsKt.emptyMap());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS215S1100000_39(AnonymousClass1258 anonymousClass1258, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = anonymousClass1258;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS215S1100000_39(CPopViewManagerTask cPopViewManagerTask, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = cPopViewManagerTask;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS215S1100000_39(AudienceGameDetailInfoWidgetV5 audienceGameDetailInfoWidgetV5, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = audienceGameDetailInfoWidgetV5;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS215S1100000_39(CloudGameDialogHelper cloudGameDialogHelper, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = cloudGameDialogHelper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS215S1100000_39(NavBarWidget navBarWidget, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = navBarWidget;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS215S1100000_39(BufferBtm bufferBtm, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = bufferBtm;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS215S1100000_39(AnonymousClass1231 anonymousClass1231, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = anonymousClass1231;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS215S1100000_39(AudienceGameDetailInfoWidgetV6 audienceGameDetailInfoWidgetV6, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = audienceGameDetailInfoWidgetV6;
        this.s0 = str;
    }
}
