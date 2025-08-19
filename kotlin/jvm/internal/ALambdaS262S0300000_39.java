package kotlin.jvm.internal;

import X.AbstractC19782212Lh;
import X.AnonymousClass1222;
import X.C0A9T;
import X.C124M;
import X.C12DW;
import X.C12HI;
import X.C12HR;
import X.C12HT;
import X.C12HV;
import X.C1753206n1;
import X.C19545011Sb;
import X.C19610911hI;
import X.C19619511ig;
import X.C19625711jg;
import X.C19630811kV;
import X.C19630911kW;
import X.C19631211kZ;
import X.C19631311ka;
import X.C19648311nK;
import X.C19661311pQ;
import X.C19662011pX;
import X.C19664911q0;
import X.C19672811rH;
import X.C19674411rX;
import X.C19681911sk;
import X.C19699111vW;
import X.C197301121g;
import X.C197318121x;
import X.C19759412Cn;
import X.C19769412Gj;
import X.C19770212Gr;
import X.C19802412Tb;
import X.C1EWE;
import X.C2431009Xt;
import X.C646030PFm;
import X.C826900WPd;
import X.C962330b2a;
import X.InterfaceC19548411Tj;
import X.InterfaceC19548511Tk;
import X.InterfaceC19608711gw;
import X.InterfaceC19618611iX;
import X.InterfaceC19626311jm;
import X.InterfaceC197421125w;
import X.InterfaceC673990QPa;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.Surface;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Interpolator;
import android.view.animation.ScaleAnimation;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.card.GamePromoteCardV2;
import com.bytedance.android.gamecp.business.comment.CommentReplyListView;
import com.bytedance.android.gamecp.business.comment.adapter.CommentReplyListAdapter;
import com.bytedance.android.gamecp.business.comment.data.CommentReplyDetail;
import com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV5;
import com.bytedance.android.gamecp.business.gamedetail.component.cloudplaybutton.CloudPlayButtonWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.cloudgameplaybutton.NewCloudPlayWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.orderbutton.AudienceOrderEffect;
import com.bytedance.android.gamecp.business.gamedetail.page.PageBuilder;
import com.bytedance.android.gamecp.business.gamedetail.page.detail.GameDetailTabPage;
import com.bytedance.android.gamecp.business.gamedetail.page.detail.GameDetailTabPageV4;
import com.bytedance.android.gamecp.business.orderdownload.GameOrderDownloadManager;
import com.bytedance.android.gamecp.business.props.PropDetailPresenter;
import com.bytedance.android.gamecp.business.props.info.PropDetailInfo;
import com.bytedance.android.gamecp.common.ui.FlowLayout;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.ICloseClickCallback;
import com.bytedance.android.gamecp.host_api.service.hybrid.GamecpSubscriberJsEvent;
import com.bytedance.android.gamecp.hybrid_impl.lynx.HybridCardRecyclePool;
import com.bytedance.android.gamecp.live_impl.animation.CardAnimationEvent;
import com.bytedance.android.gamecp.live_impl.animation.task.ShowCardAnimationActionTask;
import com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.UrlBuilder;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameFloatViewHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGamePayHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameToastController;
import com.bytedance.ies.sve_core.PureViewImplDelegate;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_core.WidgetEffect;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.live.dynamicresource.producer.GeckoResProducer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scx.engine.sc.SCGameEngineProxy;
import com.bytedance.scx.engine.sc.ipc.impl.SCXRenderProcessIpcProviderImpl;
import com.bytedance.scx.engine.sc.unity.UnityNativeEngine;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.common.UnslidableTaskExecutor;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.utils.UnslidableAppUtilsKt;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ALambdaS262S0300000_39 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS262S0300000_39(C19631311ka c19631311ka, NewCloudPlayWidget newCloudPlayWidget, C19630911kW c19630911kW, int i) {
        super(1);
        this.$t = i;
        this.l1 = c19631311ka;
        this.l2 = newCloudPlayWidget;
        this.l0 = c19630911kW;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS262S0300000_39(C19681911sk c19681911sk, AudienceGameDetailInfoWidgetV5 audienceGameDetailInfoWidgetV5, Ref.BooleanRef booleanRef, int i) {
        super(1);
        this.$t = i;
        this.l1 = c19681911sk;
        this.l2 = audienceGameDetailInfoWidgetV5;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS262S0300000_39(C12HI c12hi, JSONObject jSONObject, CallContext callContext, int i) {
        super(1);
        this.$t = i;
        this.l2 = c12hi;
        this.l1 = jSONObject;
        this.l0 = callContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS262S0300000_39(C12HR c12hr, JSONObject jSONObject, CallContext callContext, int i) {
        super(1);
        this.$t = i;
        this.l2 = c12hr;
        this.l1 = jSONObject;
        this.l0 = callContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS262S0300000_39(Context context, C19545011Sb c19545011Sb, InterfaceC19548511Tk interfaceC19548511Tk, int i) {
        super(1);
        this.$t = i;
        this.l1 = context;
        this.l2 = c19545011Sb;
        this.l0 = interfaceC19548511Tk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS262S0300000_39(View view, C19699111vW c19699111vW, CardAnimationEvent cardAnimationEvent, int i) {
        super(1);
        this.$t = i;
        this.l1 = view;
        this.l2 = c19699111vW;
        this.l0 = cardAnimationEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS262S0300000_39(CloudPlayButtonWidget cloudPlayButtonWidget, C19630811kV c19630811kV, C19630911kW c19630911kW, int i) {
        super(1);
        this.$t = i;
        this.l2 = cloudPlayButtonWidget;
        this.l1 = c19630811kV;
        this.l0 = c19630911kW;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS262S0300000_39(PageBuilder pageBuilder, PageBuilder<P> pageBuilder2, C19661311pQ c19661311pQ, C19674411rX<C19661311pQ> c19674411rX) {
        super(1);
        this.$t = c19674411rX;
        this.l2 = pageBuilder;
        this.l1 = pageBuilder2;
        this.l0 = c19661311pQ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS262S0300000_39(GameDetailTabPage gameDetailTabPage, C19664911q0 c19664911q0, FragmentManager fragmentManager, int i) {
        super(1);
        this.$t = i;
        this.l2 = gameDetailTabPage;
        this.l1 = c19664911q0;
        this.l0 = fragmentManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS262S0300000_39(GameDetailTabPageV4 gameDetailTabPageV4, C19664911q0 c19664911q0, FragmentManager fragmentManager, int i) {
        super(1);
        this.$t = i;
        this.l2 = gameDetailTabPageV4;
        this.l1 = c19664911q0;
        this.l0 = fragmentManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS262S0300000_39(PropDetailPresenter propDetailPresenter, C0A9T c0a9t, Boolean bool, int i) {
        super(1);
        this.$t = i;
        this.l2 = propDetailPresenter;
        this.l1 = c0a9t;
        this.l0 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS262S0300000_39(ShowCardAnimationActionTask showCardAnimationActionTask, View view, CardAnimationControllerPreView cardAnimationControllerPreView, int i) {
        super(1);
        this.$t = i;
        this.l2 = showCardAnimationActionTask;
        this.l1 = view;
        this.l0 = cardAnimationControllerPreView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS262S0300000_39(CloudGamePayHelper cloudGamePayHelper, Long l, Context context, int i) {
        super(1);
        this.$t = i;
        this.l2 = cloudGamePayHelper;
        this.l1 = l;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS262S0300000_39(PureViewImplDelegate pureViewImplDelegate, Function3 function3, InterfaceC19618611iX interfaceC19618611iX, int i) {
        super(1);
        this.$t = i;
        this.l2 = pureViewImplDelegate;
        this.l1 = function3;
        this.l0 = interfaceC19618611iX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS262S0300000_39(GeckoResProducer geckoResProducer, GeckoResProducer<Object, Object, Object> geckoResProducer2, Object obj, Function1<Object, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = geckoResProducer;
        this.l1 = geckoResProducer2;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS262S0300000_39(SCXRenderProcessIpcProviderImpl sCXRenderProcessIpcProviderImpl, SCXRenderProcessIpcProviderImpl sCXRenderProcessIpcProviderImpl2, Surface surface, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = sCXRenderProcessIpcProviderImpl;
        this.l1 = sCXRenderProcessIpcProviderImpl2;
        this.l0 = surface;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS262S0300000_39(Long l, Long l2, CommentReplyListView commentReplyListView, ArrayList<CommentReplyDetail> arrayList) {
        super(1);
        this.$t = arrayList;
        this.l1 = l;
        this.l2 = l2;
        this.l0 = commentReplyListView;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS262S0300000_39 aLambdaS262S0300000_39, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((GeckoResProducer) aLambdaS262S0300000_39.l2).LIZJ.put(aLambdaS262S0300000_39.l1, it);
        ((Function1) aLambdaS262S0300000_39.l0).invoke(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS262S0300000_39 aLambdaS262S0300000_39, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        GameDetailComponent<DetailPageViewItemProps> gameDetailComponentLJ = ((GameDetailTabPage) aLambdaS262S0300000_39.l2).LJI().LJ(it);
        if (gameDetailComponentLJ == null) {
            return null;
        }
        return gameDetailComponentLJ.LIZ((C19664911q0) aLambdaS262S0300000_39.l1, null, (FragmentManager) aLambdaS262S0300000_39.l0, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS262S0300000_39 aLambdaS262S0300000_39, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        GameDetailComponent<DetailPageViewItemProps> gameDetailComponentLJ = ((GameDetailTabPageV4) aLambdaS262S0300000_39.l2).LJI().LJ(it);
        if (gameDetailComponentLJ == null) {
            return null;
        }
        return gameDetailComponentLJ.LIZ((C19664911q0) aLambdaS262S0300000_39.l1, null, (FragmentManager) aLambdaS262S0300000_39.l0, AFLambdaS397S0000000_39.get$arr$(132));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$20(kotlin.jvm.internal.ALambdaS262S0300000_39 r5, java.lang.Object r6) throws org.json.JSONException {
        /*
            org.json.JSONObject r6 = (org.json.JSONObject) r6
            java.lang.Object r0 = r5.l1
            org.json.JSONObject r0 = (org.json.JSONObject) r0
            java.lang.String r4 = "scheme"
            java.lang.String r3 = r0.optString(r4)
            java.lang.Object r0 = r5.l2
            X.12HR r0 = (X.C12HR) r0
            X.12HV r2 = r0.a
            if (r2 == 0) goto L33
            java.lang.Object r0 = r5.l0
            com.bytedance.ies.web.jsbridge2.CallContext r0 = (com.bytedance.ies.web.jsbridge2.CallContext) r0
            android.content.Context r1 = r0.getContext()
            java.lang.String r0 = "context.context"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r3, r4)
            boolean r0 = r2.openScheme(r1, r3)
            r1 = 1
            if (r0 != r1) goto L33
        L2b:
            java.lang.String r0 = "code"
            r6.put(r0, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L33:
            r1 = 0
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS262S0300000_39.invoke$20(kotlin.jvm.internal.ALambdaS262S0300000_39, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS262S0300000_39 aLambdaS262S0300000_39, Object obj) {
        InterfaceC673990QPa interfaceC673990QPa;
        InterfaceC19626311jm interfaceC19626311jm = (InterfaceC19626311jm) obj;
        if (interfaceC19626311jm != null && (interfaceC673990QPa = (InterfaceC673990QPa) ((Function3) aLambdaS262S0300000_39.l1).invoke(interfaceC19626311jm, (InterfaceC19618611iX) aLambdaS262S0300000_39.l0, ((PureViewImplDelegate) aLambdaS262S0300000_39.l2).b)) != null) {
            ((PureViewImplDelegate) aLambdaS262S0300000_39.l2).update(interfaceC673990QPa);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS262S0300000_39 aLambdaS262S0300000_39, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ((SCGameEngineProxy) aLambdaS262S0300000_39.l2).LJIILIIL.LIZIZ((JSONObject) aLambdaS262S0300000_39.l0);
            C12DW c12dw = (C12DW) aLambdaS262S0300000_39.l1;
            if (c12dw != null) {
                c12dw.onSendResult(true, 0, "", "");
            }
        } else {
            C12DW c12dw2 = (C12DW) aLambdaS262S0300000_39.l1;
            if (c12dw2 != null) {
                c12dw2.onSendResult(true, 0, "", "");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS262S0300000_39 aLambdaS262S0300000_39, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS262S0300000_39.l0;
        if (!booleanRef.element) {
            booleanRef.element = true;
            Map<Integer, Runnable> map = UnslidableTaskExecutor.LIZ;
            Runnable runnable = (Runnable) aLambdaS262S0300000_39.l2;
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            ((HashMap) UnslidableTaskExecutor.LIZ).remove(Integer.valueOf(UnslidableAppUtilsKt.identityCode(runnable)));
            ((Function1) aLambdaS262S0300000_39.l1).invoke(it);
            C197301121g.LIZ = 1;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS262S0300000_39 aLambdaS262S0300000_39, Object obj) {
        List list = (List) obj;
        List<C962330b2a> list2 = ((C19681911sk) aLambdaS262S0300000_39.l1).LJIIL;
        if (list2 == null || list2.isEmpty()) {
            FlowLayout flowLayout = ((AudienceGameDetailInfoWidgetV5) aLambdaS262S0300000_39.l2).w;
            if (flowLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(flowLayout);
            }
            ((Ref.BooleanRef) aLambdaS262S0300000_39.l0).element = true;
            if (list != null && !list.isEmpty()) {
                ((AudienceGameDetailInfoWidgetV5) aLambdaS262S0300000_39.l2).Mh(((C19681911sk) aLambdaS262S0300000_39.l1).LJII);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS262S0300000_39 aLambdaS262S0300000_39, Object obj) throws JSONException {
        String strLJII;
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        CloudPlayButtonWidget cloudPlayButtonWidget = (CloudPlayButtonWidget) aLambdaS262S0300000_39.l2;
        C19630911kW c19630911kW = ((C19630811kV) aLambdaS262S0300000_39.l1).LIZIZ;
        if (c19630911kW != null) {
            strLJII = c19630911kW.LJII();
        } else {
            strLJII = null;
        }
        String strKh = cloudPlayButtonWidget.Kh(strLJII, (C19630911kW) aLambdaS262S0300000_39.l0);
        if (strKh == null) {
            strKh = "";
        }
        cloudPlayButtonWidget.sendIntent(new C19631211kZ(strKh));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS262S0300000_39 aLambdaS262S0300000_39, Object obj) {
        PureWidget createWidget = (PureWidget) obj;
        Intrinsics.checkNotNullParameter(createWidget, "$this$createWidget");
        Function1 function1 = (Function1) aLambdaS262S0300000_39.l0;
        if (function1 != null) {
            function1.invoke(createWidget);
        }
        GameDetailComponent gameDetailComponent = (GameDetailComponent) aLambdaS262S0300000_39.l2;
        JSONObject jSONObject = gameDetailComponent.LIZLLL;
        if (jSONObject != null && !gameDetailComponent.LJFF) {
            gameDetailComponent.LJFF = true;
            gameDetailComponent.LJFF(createWidget, jSONObject);
        } else {
            PureWidget pureWidget = (PureWidget) aLambdaS262S0300000_39.l1;
            if (pureWidget != null && jSONObject != null && !Intrinsics.areEqual(pureWidget.getClass(), createWidget.getClass())) {
                GameDetailComponent gameDetailComponent2 = (GameDetailComponent) aLambdaS262S0300000_39.l2;
                gameDetailComponent2.LJFF = true;
                gameDetailComponent2.LJFF(createWidget, gameDetailComponent2.LIZLLL);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS262S0300000_39 aLambdaS262S0300000_39, Object obj) {
        PureWidget createWidgetInternal = (PureWidget) obj;
        Intrinsics.checkNotNullParameter(createWidgetInternal, "$this$createWidgetInternal");
        PageBuilder pageBuilder = (PageBuilder) aLambdaS262S0300000_39.l2;
        C19672811rH<C19619511ig> c19672811rH = pageBuilder.LIZLLL;
        if (c19672811rH != null) {
            C19661311pQ c19661311pQ = (C19661311pQ) aLambdaS262S0300000_39.l1;
            C19674411rX c19674411rX = (C19674411rX) aLambdaS262S0300000_39.l0;
            C19619511ig c19619511ig = pageBuilder.LJ;
            if (c19619511ig != null) {
                PureViewImplDelegate pureViewImplDelegate = createWidgetInternal.b;
                ((ArrayList) pureViewImplDelegate.h).add(c19672811rH);
                pureViewImplDelegate.LIZJ().bl1(c19672811rH, c19619511ig);
            }
            if (c19661311pQ != null) {
                Function2<? super C19661311pQ, ?, C19661311pQ> function2 = pageBuilder.LIZJ;
                if (function2 != null) {
                    Intrinsics.checkNotNull(function2);
                    createWidgetInternal.Ig(c19674411rX, function2, c19661311pQ);
                } else {
                    createWidgetInternal.bindState(c19674411rX, c19661311pQ);
                }
            }
            Iterator it = ((ArrayList) pageBuilder.LJIIIIZZ).iterator();
            while (it.hasNext()) {
                createWidgetInternal.a1((WidgetEffect) it.next(), AFLambdaS397S0000000_39.get$arr$(187));
            }
            createWidgetInternal.Jg(c19674411rX, c19672811rH, pageBuilder.LJIIIZ, new ALambdaS645S0200000_39(createWidgetInternal, pageBuilder, 1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS262S0300000_39 aLambdaS262S0300000_39, Object obj) throws JSONException {
        ((PropDetailPresenter) aLambdaS262S0300000_39.l2).LJ();
        PropDetailPresenter propDetailPresenter = (PropDetailPresenter) aLambdaS262S0300000_39.l2;
        PropDetailInfo propDetailInfo = propDetailPresenter.LJIIIIZZ;
        if (propDetailInfo != null) {
            propDetailInfo.f = (C0A9T) aLambdaS262S0300000_39.l1;
        }
        InterfaceC19608711gw interfaceC19608711gw = propDetailPresenter.LIZIZ;
        if (interfaceC19608711gw != null) {
            interfaceC19608711gw.onGameAccountInfoBind((C0A9T) aLambdaS262S0300000_39.l1);
        }
        if (Intrinsics.areEqual((Boolean) aLambdaS262S0300000_39.l0, Boolean.TRUE)) {
            ToastUtil.LIZ(R.string.__res_0x7f1198b3);
        }
        JSONObject jSONObjectLIZLLL = ((PropDetailPresenter) aLambdaS262S0300000_39.l2).LIZLLL();
        jSONObjectLIZLLL.put("error_code", 0);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("guid", ((C0A9T) aLambdaS262S0300000_39.l1).b);
        C19610911hI.LIZJ(1325, jSONObjectLIZLLL, jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS262S0300000_39 aLambdaS262S0300000_39, Object obj) {
        Activity activity;
        Disposable disposable = ((HybridCardRecyclePool) aLambdaS262S0300000_39.l2).LJI;
        if (disposable != null) {
            disposable.dispose();
        }
        Context context = (Context) aLambdaS262S0300000_39.l0;
        if (!(context instanceof AppCompatActivity) || (activity = (Activity) context) == null || (!activity.isFinishing() && !activity.isDestroyed())) {
            HybridCardRecyclePool hybridCardRecyclePool = (HybridCardRecyclePool) aLambdaS262S0300000_39.l2;
            if (hybridCardRecyclePool.LIZIZ == null) {
                hybridCardRecyclePool.LIZ((Context) aLambdaS262S0300000_39.l0, (Map) aLambdaS262S0300000_39.l1, HybridCardRecyclePool.LIZJ(), null, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS262S0300000_39 aLambdaS262S0300000_39, Object obj) {
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        final Boolean bool = (Boolean) obj;
        if (bool == null) {
            ((Function0) aLambdaS262S0300000_39.l0).invoke();
            CloudGameToastController cloudGameToastController = ((CloudGameFloatViewHelper) aLambdaS262S0300000_39.l2).a.LJIJJLI;
            String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f113481);
            Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
            cloudGameToastController.LJIIL(PageSessionHandleDelay.DEFAULT, strLJIIJ);
        } else {
            InterfaceC197421125w interfaceC197421125w = ((CloudGameFloatViewHelper) aLambdaS262S0300000_39.l2).a.LIZ;
            if (interfaceC197421125w != null && (iXPlayApiForLiveLJFF = interfaceC197421125w.LJFF()) != null) {
                boolean z = !bool.booleanValue();
                final Function0 function0 = (Function0) aLambdaS262S0300000_39.l1;
                final CloudGameFloatViewHelper cloudGameFloatViewHelper = (CloudGameFloatViewHelper) aLambdaS262S0300000_39.l2;
                final Function0 function02 = (Function0) aLambdaS262S0300000_39.l0;
                iXPlayApiForLiveLJFF.collect(z, new IXPlayApiForLive.DependCallBack() { // from class: X.122Y
                    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.DependCallBack
                    public final void onResult(int i, String str, Map<String, String> map) {
                        if (i == 0) {
                            function0.invoke();
                            String str2 = cloudGameFloatViewHelper.d;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("collect success, status: ");
                            sb.append(!bool.booleanValue());
                            C197347123a.LIZLLL(str2, StringBuilderCache.release(sb));
                            if (!bool.booleanValue()) {
                                CloudGameToastController cloudGameToastController2 = cloudGameFloatViewHelper.a.LJIJJLI;
                                String strLJIIJ2 = C826900WPd.LJIIJ(R.string.__res_0x7f113482);
                                Intrinsics.checkNotNullExpressionValue(strLJIIJ2, "getString(...)");
                                cloudGameToastController2.LJIIL(PageSessionHandleDelay.DEFAULT, strLJIIJ2);
                                return;
                            }
                            CloudGameToastController cloudGameToastController3 = cloudGameFloatViewHelper.a.LJIJJLI;
                            String strLJIIJ3 = C826900WPd.LJIIJ(R.string.__res_0x7f113480);
                            Intrinsics.checkNotNullExpressionValue(strLJIIJ3, "getString(...)");
                            cloudGameToastController3.LJIIL(PageSessionHandleDelay.DEFAULT, strLJIIJ3);
                            return;
                        }
                        function02.invoke();
                        String str3 = cloudGameFloatViewHelper.d;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("collect failed, status: ");
                        sb2.append(!bool.booleanValue());
                        C197347123a.LIZ(str3, StringBuilderCache.release(sb2));
                        CloudGameToastController cloudGameToastController4 = cloudGameFloatViewHelper.a.LJIJJLI;
                        String strLJIIJ4 = C826900WPd.LJIIJ(R.string.__res_0x7f113481);
                        Intrinsics.checkNotNullExpressionValue(strLJIIJ4, "getString(...)");
                        cloudGameToastController4.LJIIL(PageSessionHandleDelay.DEFAULT, strLJIIJ4);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS262S0300000_39 aLambdaS262S0300000_39, Object obj) {
        Long l = (Long) aLambdaS262S0300000_39.l1;
        if (l == null || ((int) l.longValue()) == 1) {
            CommentReplyListView commentReplyListView = (CommentReplyListView) aLambdaS262S0300000_39.l2;
            commentReplyListView.p = false;
            if (commentReplyListView.f5376m == 0 && ((ArrayList) aLambdaS262S0300000_39.l0).size() > 0) {
                ArrayList arrayList = (ArrayList) aLambdaS262S0300000_39.l0;
                ((CommentReplyDetail) arrayList.get(arrayList.size() - 1)).d = false;
                CommentReplyListAdapter commentReplyListAdapter = ((CommentReplyListView) aLambdaS262S0300000_39.l2).d;
                if (commentReplyListAdapter != null) {
                    commentReplyListAdapter.LLLLLJIL((ArrayList) aLambdaS262S0300000_39.l0);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS262S0300000_39 aLambdaS262S0300000_39, Object obj) throws JSONException {
        int i;
        JSONObject jSONObject = (JSONObject) obj;
        try {
            String text = JSONObjectProtectorUtils.getString((JSONObject) aLambdaS262S0300000_39.l1, "text");
            C12HV c12hv = ((C12HI) aLambdaS262S0300000_39.l2).a;
            if (c12hv != null) {
                Context context = ((CallContext) aLambdaS262S0300000_39.l0).getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "context.context");
                Intrinsics.checkExpressionValueIsNotNull(text, "text");
                c12hv.showToast(context, text);
            }
            String name = ((C12HI) aLambdaS262S0300000_39.l2).getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "name");
            HashMap map = new HashMap();
            C19770212Gr.LIZ(map, new ALambdaS55S1000000_4(text, 2));
            C19769412Gj.LIZJ(name, map);
            i = 1;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.out.web.met.ToastMethod$invoke$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C12HT.LIZ(e);
            i = 0;
        }
        jSONObject.put("code", i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS262S0300000_39 aLambdaS262S0300000_39, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = ((SCXRenderProcessIpcProviderImpl) aLambdaS262S0300000_39.l2).LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindSurface startUnity result:");
        sb.append(zBooleanValue);
        C19802412Tb.LIZ(str, StringBuilderCache.release(sb));
        UnityNativeEngine unityNativeEngine = ((SCXRenderProcessIpcProviderImpl) aLambdaS262S0300000_39.l2).LJ;
        if (unityNativeEngine != null) {
            unityNativeEngine.LIZ((Surface) aLambdaS262S0300000_39.l1);
        }
        if (((Surface) aLambdaS262S0300000_39.l1) != null) {
            ((SCXRenderProcessIpcProviderImpl) aLambdaS262S0300000_39.l2).dispatchSuccess("bind_surface_success");
        }
        Function1 function1 = (Function1) aLambdaS262S0300000_39.l0;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(zBooleanValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS262S0300000_39 aLambdaS262S0300000_39, Object obj) {
        List<C962330b2a> list;
        List<String> list2 = ((C19681911sk) aLambdaS262S0300000_39.l1).LJII;
        if ((list2 == null || list2.isEmpty()) && ((list = ((C19681911sk) aLambdaS262S0300000_39.l1).LJIIL) == null || list.isEmpty())) {
            FlowLayout flowLayout = ((AudienceGameDetailInfoWidgetV5) aLambdaS262S0300000_39.l2).w;
            if (flowLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(flowLayout);
            }
            ((Ref.BooleanRef) aLambdaS262S0300000_39.l0).element = true;
            String str = ((C19681911sk) aLambdaS262S0300000_39.l1).LJI;
            if (str != null && str.length() != 0) {
                ((AudienceGameDetailInfoWidgetV5) aLambdaS262S0300000_39.l2).Mh(CollectionsKt__CollectionsJVMKt.listOf(((C19681911sk) aLambdaS262S0300000_39.l1).LJI));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS262S0300000_39 aLambdaS262S0300000_39, Object obj) {
        String strAppendOrReplaceData;
        String strLJII;
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        IGameCpCloudGameService iGameCpCloudGameService = (IGameCpCloudGameService) C646030PFm.LIZ(IGameCpCloudGameService.class);
        String strAppendOrReplaceData2 = null;
        if (iGameCpCloudGameService != null) {
            C19630911kW c19630911kW = ((C19631311ka) aLambdaS262S0300000_39.l1).LIZIZ;
            if (c19630911kW != null) {
                strLJII = c19630911kW.LJII();
            } else {
                strLJII = null;
            }
            strAppendOrReplaceData = iGameCpCloudGameService.appendOrReplaceData(strLJII, "anchor_data", ((NewCloudPlayWidget) aLambdaS262S0300000_39.l2).Jh((C19630911kW) aLambdaS262S0300000_39.l0));
        } else {
            strAppendOrReplaceData = null;
        }
        IGameCpCloudGameService iGameCpCloudGameService2 = (IGameCpCloudGameService) C646030PFm.LIZ(IGameCpCloudGameService.class);
        if (iGameCpCloudGameService2 != null) {
            strAppendOrReplaceData2 = iGameCpCloudGameService2.appendOrReplaceData(strAppendOrReplaceData, "enter_method", "promote_detail");
        }
        NewCloudPlayWidget newCloudPlayWidget = (NewCloudPlayWidget) aLambdaS262S0300000_39.l2;
        if (strAppendOrReplaceData2 == null) {
            strAppendOrReplaceData2 = "";
        }
        newCloudPlayWidget.sendIntent(new C19631211kZ(strAppendOrReplaceData2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS262S0300000_39 aLambdaS262S0300000_39, Object obj) {
        String strLJII;
        String strAppendOrReplaceData;
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        C19630911kW c19630911kW = ((C19631311ka) aLambdaS262S0300000_39.l1).LIZIZ;
        String strAppendOrReplaceData2 = null;
        if (c19630911kW != null) {
            strLJII = c19630911kW.LJII();
        } else {
            strLJII = null;
        }
        IGameCpCloudGameService iGameCpCloudGameService = (IGameCpCloudGameService) C646030PFm.LIZ(IGameCpCloudGameService.class);
        if (iGameCpCloudGameService != null) {
            strAppendOrReplaceData = iGameCpCloudGameService.appendOrReplaceData(strLJII, "anchor_data", ((NewCloudPlayWidget) aLambdaS262S0300000_39.l2).Jh((C19630911kW) aLambdaS262S0300000_39.l0));
        } else {
            strAppendOrReplaceData = null;
        }
        IGameCpCloudGameService iGameCpCloudGameService2 = (IGameCpCloudGameService) C646030PFm.LIZ(IGameCpCloudGameService.class);
        if (iGameCpCloudGameService2 != null) {
            strAppendOrReplaceData2 = iGameCpCloudGameService2.appendOrReplaceData(strAppendOrReplaceData, "enter_method", "promote_detail");
        }
        NewCloudPlayWidget newCloudPlayWidget = (NewCloudPlayWidget) aLambdaS262S0300000_39.l2;
        if (strAppendOrReplaceData2 == null) {
            strAppendOrReplaceData2 = "";
        }
        newCloudPlayWidget.sendIntent(new C19631211kZ(strAppendOrReplaceData2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS262S0300000_39 aLambdaS262S0300000_39, Object obj) throws JSONException {
        C1EWE.LIZIZ(3, "GameOrder-AudienceOrder", "自动下载请求成功");
        if (HostProxy.getHostService().getHostDownloadService().LJFF()) {
            Context context = (Context) aLambdaS262S0300000_39.l1;
            JSONObject params = ((C19545011Sb) aLambdaS262S0300000_39.l2).LIZ();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(params, "params");
            ((InterfaceC19548411Tj) GameOrderDownloadManager.LIZ.getValue()).LIZ(context, params);
        } else {
            HostProxy.getHostService().getHostDownloadService().orderGame((Context) aLambdaS262S0300000_39.l1, ((C19545011Sb) aLambdaS262S0300000_39.l2).LIZ());
        }
        InterfaceC19548511Tk interfaceC19548511Tk = (InterfaceC19548511Tk) aLambdaS262S0300000_39.l0;
        if (interfaceC19548511Tk != null) {
            interfaceC19548511Tk.onSuccess();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS262S0300000_39 aLambdaS262S0300000_39, Object obj) {
        Object obj2;
        Object obj3;
        GamecpSubscriberJsEvent it = (GamecpSubscriberJsEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gamecpCloseExplainCard-- params=");
        sb.append(it.LIZIZ);
        sb.append(",uniqueKey=");
        sb.append(((GamePromoteCardV2) aLambdaS262S0300000_39.l2).d);
        sb.append('-');
        sb.append(((GamePromoteCardV2) aLambdaS262S0300000_39.l2).e);
        sb.append(' ');
        C1EWE.LIZIZ(4, "game-promote-close", StringBuilderCache.release(sb));
        Map<String, ? extends Object> map = it.LIZIZ;
        if (map != null) {
            GamePromoteCardV2 gamePromoteCardV2 = (GamePromoteCardV2) aLambdaS262S0300000_39.l2;
            ICloseClickCallback iCloseClickCallback = (ICloseClickCallback) aLambdaS262S0300000_39.l0;
            GameIntroduceCardItem gameIntroduceCardItem = (GameIntroduceCardItem) aLambdaS262S0300000_39.l1;
            if (gamePromoteCardV2.LJI(map)) {
                Map<String, Object> map2 = it.LIZIZ;
                Object obj4 = "";
                if (map2 == null || (obj2 = map2.get("download_status")) == null) {
                    obj2 = "";
                }
                String string = obj2.toString();
                Map<String, Object> map3 = it.LIZIZ;
                if (map3 != null && (obj3 = map3.get(MiPushCommandMessage.KEY_REASON)) != null) {
                    obj4 = obj3;
                }
                iCloseClickCallback.onReceiveLynxCloseEvent(string, obj4.toString(), gameIntroduceCardItem.e);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS262S0300000_39 aLambdaS262S0300000_39, Object obj) {
        ScaleAnimation scaleAnimation;
        AnimationSet animationSet;
        ((Number) obj).intValue();
        ILiveRoomControllerProvider.ProviderSource providerSource = ((ShowCardAnimationActionTask) aLambdaS262S0300000_39.l2).LIZJ.LIZJ;
        ILiveRoomControllerProvider.ProviderSource providerSource2 = ILiveRoomControllerProvider.ProviderSource.DEFAULT;
        if (providerSource == providerSource2) {
            scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.0f, 1, 1.0f);
        } else {
            scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 1.0f, 1, 1.0f);
        }
        ((ShowCardAnimationActionTask) aLambdaS262S0300000_39.l2).getClass();
        scaleAnimation.setInterpolator(new Interpolator() { // from class: X.11wB
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                return f > 0.5714286f ? 1.03f - (((f - 0.5714286f) * 0.03f) / (1 - 0.5714286f)) : (f * 1.03f) / 0.5714286f;
            }
        });
        scaleAnimation.setFillAfter(true);
        scaleAnimation.setDuration(280L);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(230L);
        ((ShowCardAnimationActionTask) aLambdaS262S0300000_39.l2).LJII = new AnimationSet(false);
        AnimationSet animationSet2 = ((ShowCardAnimationActionTask) aLambdaS262S0300000_39.l2).LJII;
        if (animationSet2 != null) {
            animationSet2.addAnimation(scaleAnimation);
        }
        ShowCardAnimationActionTask showCardAnimationActionTask = (ShowCardAnimationActionTask) aLambdaS262S0300000_39.l2;
        if (showCardAnimationActionTask.LIZJ.LIZJ == providerSource2 && (animationSet = showCardAnimationActionTask.LJII) != null) {
            animationSet.addAnimation(alphaAnimation);
        }
        final ShowCardAnimationActionTask showCardAnimationActionTask2 = (ShowCardAnimationActionTask) aLambdaS262S0300000_39.l2;
        AnimationSet animationSet3 = showCardAnimationActionTask2.LJII;
        if (animationSet3 != null) {
            animationSet3.setAnimationListener(new Animation.AnimationListener() { // from class: X.11w2
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    showCardAnimationActionTask2.LIZIZ();
                }
            });
        }
        AnimationSet animationSet4 = ((ShowCardAnimationActionTask) aLambdaS262S0300000_39.l2).LJII;
        if (animationSet4 != null) {
            ((View) aLambdaS262S0300000_39.l1).startAnimation(animationSet4);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x018f  */
    /* JADX WARN: Type inference failed for: r5v3, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$16(kotlin.jvm.internal.ALambdaS262S0300000_39 r22, java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS262S0300000_39.invoke$16(kotlin.jvm.internal.ALambdaS262S0300000_39, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS262S0300000_39 aLambdaS262S0300000_39, Object obj) throws JSONException {
        AbstractC19782212Lh abstractC19782212Lh = (AbstractC19782212Lh) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("orderPay接口：");
        sb.append(abstractC19782212Lh.logId);
        sb.append("  ");
        sb.append(abstractC19782212Lh.LIZ);
        C1EWE.LIZIZ(4, "LiveCloudGamePay", StringBuilderCache.release(sb));
        String str = ((C2431009Xt) abstractC19782212Lh.LIZ).a;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            CloudGamePayHelper cloudGamePayHelper = (CloudGamePayHelper) aLambdaS262S0300000_39.l2;
            Context context = (Context) aLambdaS262S0300000_39.l0;
            String str2 = ((C2431009Xt) abstractC19782212Lh.LIZ).a;
            cloudGamePayHelper.getClass();
            UrlBuilder urlBuilder = new UrlBuilder(str2);
            urlBuilder.addParam("game_id", cloudGamePayHelper.LIZIZ);
            urlBuilder.addParam("game_type", "cloud");
            urlBuilder.addParam("game_name", cloudGamePayHelper.LIZJ);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("promote_scene", cloudGamePayHelper.LJIIIIZZ);
            urlBuilder.addParam("bdp_log", C1753206n1.LIZ(jSONObject));
            urlBuilder.addParam("gamecp_detail_page_pad_adapt", "0");
            if (C19662011pX.LIZ()) {
                urlBuilder.addParam("type", "popup");
                urlBuilder.addParam("gravity", "bottom");
                urlBuilder.addParam("width", "375");
                urlBuilder.addParam("height", "522");
                urlBuilder.addParam("horizontal_width", "375");
                urlBuilder.addParam("horizontal_height", "522");
                urlBuilder.addParam("margin_bottom", "20");
                urlBuilder.addParam("margin_right", "20");
                urlBuilder.addParam("is_already_adaptation_ui", ProfileManager.VERSION);
                urlBuilder.addParam("fixed_height", ProfileManager.VERSION);
            }
            Uri uri = Uri.parse(urlBuilder.build());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("open wallet cashier schema: ");
            sb2.append(uri);
            C1EWE.LIZIZ(4, "LiveCloudGamePay", StringBuilderCache.release(sb2));
            HostProxy.getHostService().getActionHandleService().handle(context, uri);
            C124M c124m = cloudGamePayHelper.LIZLLL;
            if (c124m != null) {
                c124m.LIZLLL("wallet.order.game_pay", cloudGamePayHelper.LIZ());
            }
        } else {
            C124M c124m2 = ((CloudGamePayHelper) aLambdaS262S0300000_39.l2).LIZLLL;
            if (c124m2 != null) {
                c124m2.LJIJJLI(((Long) aLambdaS262S0300000_39.l1).toString(), 0, "livePaymentSdkParam异常", ((CloudGamePayHelper) aLambdaS262S0300000_39.l2).LIZ(), false);
            }
            ((CloudGamePayHelper) aLambdaS262S0300000_39.l2).LJFF(((Long) aLambdaS262S0300000_39.l1).toString(), CloudGamePayHelper.PayErrorCode.ERROR_REQUEST_PARAMETER);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS262S0300000_39 aLambdaS262S0300000_39, Object obj) throws JSONException {
        String asString;
        boolean asBoolean;
        String asString2;
        String asString3;
        String asString4;
        C19759412Cn c19759412Cn = (C19759412Cn) obj;
        C1EWE.LIZIZ(3, "GameOrder-AudienceOrder", "预约请求成功");
        ((AudienceOrderEffect) aLambdaS262S0300000_39.l2).c.Yk1(C19625711jg.LIZ(), new C19648311nK(false));
        C19619511ig c19619511ig = (C19619511ig) aLambdaS262S0300000_39.l0;
        String str = c19619511ig.LIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = c19619511ig.LIZLLL;
        if (str3 == null) {
            str3 = "";
        }
        AudienceOrderEffect.Companion.LJI(1, str, str3, true, true, null);
        try {
            String json = new Gson().toJson((JsonElement) c19759412Cn.LIZIZ);
            if (!((JsonObject) c19759412Cn.LIZIZ).has("dialog_tips")) {
                asString = "";
            } else {
                asString = ((JsonObject) c19759412Cn.LIZIZ).get("dialog_tips").getAsString();
                Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
            }
            if (((JsonObject) c19759412Cn.LIZIZ).has("is_select_wifi_auto_download")) {
                asBoolean = ((JsonObject) c19759412Cn.LIZIZ).get("is_select_wifi_auto_download").getAsBoolean();
            } else {
                asBoolean = true;
            }
            if (!((JsonObject) c19759412Cn.LIZIZ).has("order_id")) {
                asString2 = "";
            } else {
                asString2 = ((JsonObject) c19759412Cn.LIZIZ).get("order_id").getAsString();
                Intrinsics.checkNotNullExpressionValue(asString2, "getAsString(...)");
            }
            if (!((JsonObject) c19759412Cn.LIZIZ).has("reserve_id")) {
                asString3 = "";
            } else {
                asString3 = ((JsonObject) c19759412Cn.LIZIZ).get("reserve_id").getAsString();
                Intrinsics.checkNotNullExpressionValue(asString3, "getAsString(...)");
            }
            if (!((JsonObject) c19759412Cn.LIZIZ).has("dialog_schema")) {
                asString4 = "";
            } else {
                asString4 = ((JsonObject) c19759412Cn.LIZIZ).get("dialog_schema").getAsString();
                Intrinsics.checkNotNullExpressionValue(asString4, "getAsString(...)");
            }
            ((JSONObject) aLambdaS262S0300000_39.l1).put("dialog_tips", asString);
            ((JSONObject) aLambdaS262S0300000_39.l1).put("is_select_wifi_auto_download", asBoolean);
            String str4 = ((C19619511ig) aLambdaS262S0300000_39.l0).LIZ;
            if (str4 == null) {
                str4 = "";
            }
            AudienceOrderEffect.Companion.LJ(str4, asString3, false, (JSONObject) aLambdaS262S0300000_39.l1);
            AudienceOrderEffect audienceOrderEffect = (AudienceOrderEffect) aLambdaS262S0300000_39.l2;
            Context context = audienceOrderEffect.f;
            String str5 = ((C19619511ig) aLambdaS262S0300000_39.l0).LIZ;
            if (str5 == null) {
                str5 = "";
            }
            String str6 = audienceOrderEffect.e;
            JSONObject jSONObject = new JSONObject();
            String strValueOf = String.valueOf(((C19619511ig) aLambdaS262S0300000_39.l0).LJIIJ);
            C19619511ig c19619511ig2 = (C19619511ig) aLambdaS262S0300000_39.l0;
            String str7 = c19619511ig2.LJIIL;
            if (str7 != null) {
                str2 = str7;
            }
            C19545011Sb c19545011Sb = new C19545011Sb(asString2, str5, str6, jSONObject, strValueOf, str2, c19619511ig2.LIZLLL, 0, null, null, 1920);
            Intrinsics.checkNotNull(json);
            AudienceOrderEffect.Companion.LJIILIIL(context, c19545011Sb, asString4, json, 1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.ord7.AudienceOrderEffect$receiveAction$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("e = ");
            sb.append(e);
            GameCPLogger.LIZIZ("GameOrder-AudienceOrder", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c5  */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.121w] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$19(kotlin.jvm.internal.ALambdaS262S0300000_39 r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 604
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS262S0300000_39.invoke$19(kotlin.jvm.internal.ALambdaS262S0300000_39, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS262S0300000_39(C197318121x c197318121x, C197318121x c197318121x2, Ref.ObjectRef<Disposable> objectRef, AnonymousClass1222 anonymousClass1222) {
        super(1);
        this.$t = anonymousClass1222;
        this.l2 = c197318121x;
        this.l0 = c197318121x2;
        this.l1 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS262S0300000_39(HybridCardRecyclePool hybridCardRecyclePool, HybridCardRecyclePool hybridCardRecyclePool2, Context context, Map<String, ? extends Object> map) {
        super(1);
        this.$t = map;
        this.l2 = hybridCardRecyclePool;
        this.l0 = hybridCardRecyclePool2;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS262S0300000_39(SCGameEngineProxy sCGameEngineProxy, JSONObject jSONObject, C12DW c12dw, int i) {
        super(1);
        this.$t = i;
        this.l2 = sCGameEngineProxy;
        this.l0 = jSONObject;
        this.l1 = c12dw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS262S0300000_39(AudienceOrderEffect audienceOrderEffect, C19619511ig c19619511ig, JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.l2 = audienceOrderEffect;
        this.l0 = c19619511ig;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS262S0300000_39(GamePromoteCardV2 gamePromoteCardV2, ICloseClickCallback iCloseClickCallback, GameIntroduceCardItem gameIntroduceCardItem, int i) {
        super(1);
        this.$t = i;
        this.l2 = gamePromoteCardV2;
        this.l0 = iCloseClickCallback;
        this.l1 = gameIntroduceCardItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS262S0300000_39(Function0 function0, Function0<Unit> function02, CloudGameFloatViewHelper cloudGameFloatViewHelper, Function0<Unit> function03) {
        super(1);
        this.$t = function03;
        this.l0 = function0;
        this.l2 = function02;
        this.l1 = cloudGameFloatViewHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS262S0300000_39(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Runnable runnable, Function1<? super String, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = booleanRef;
        this.l2 = booleanRef2;
        this.l1 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS262S0300000_39(Function1 function1, Function1<? super PureWidget<P>, Unit> function12, GameDetailComponent<P> gameDetailComponent, PureWidget<P> pureWidget) {
        super(1);
        this.$t = pureWidget;
        this.l0 = function1;
        this.l2 = function12;
        this.l1 = gameDetailComponent;
    }
}
