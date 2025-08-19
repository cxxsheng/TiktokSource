package kotlin.jvm.internal;

import X.C095Q;
import X.C09DR;
import X.C0WTR;
import X.C0X99;
import X.C0X9C;
import X.C0X9Z;
import X.C0XAI;
import X.C0XAQ;
import X.C0XD3;
import X.C0XEY;
import X.C0XGO;
import X.C0XTA;
import X.C10IO;
import X.C1689490txQ;
import X.C1700180uEf;
import X.C410510FwU;
import X.C562600LvD;
import X.C776180UQb;
import X.C827090WPw;
import X.C828200WUd;
import X.C831060Wc9;
import X.C831100WcD;
import X.C831110WcE;
import X.C837850Wn6;
import X.C837960WnH;
import X.C840670Wre;
import X.C842950WvK;
import X.C844350Wxa;
import X.C849860XFl;
import X.C850490XHw;
import X.C852040XNv;
import X.C852050XNw;
import X.C859310Xgc;
import X.InterfaceC1684230tow;
import X.InterfaceC21628319du;
import X.InterfaceC647180PJx;
import X.InterfaceC829820Wa9;
import X.InterfaceC848240X9f;
import X.InterfaceC852270XOs;
import X.InterfaceC857550Xdm;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.gamecp.business.GameCPService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.alert.StyleController;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.classroom.bean.LessonTrialType;
import com.bytedance.ies.ugc.aweme.classroom.bean.ServiceEntrance;
import com.bytedance.ies.ugc.aweme.classroom.bean.ServiceEntranceExtra;
import com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.SwitchLessonListFragmentPresenter;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.DefaultLessonComponentBinder;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.outline.CourseServiceViewHolder;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.timonbase.pipeline.TimonPipeline;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RelatedVideoEnterParams;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.C2BottomTabStyleConfig;
import com.ss.android.ugc.aweme.common.CustomLineHeightSpan;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.model.BaseDanmakuResp;
import com.ss.android.ugc.aweme.feed.danmaku.presenter.DanFeedPlayerModeViewPresenter$inputDanmaku$inputFragment$1$1;
import com.ss.android.ugc.aweme.feed.danmaku.presenter.DanJXVerticalViewPresenter$onBind$1$inputFragment$1$2;
import com.ss.android.ugc.aweme.feed.danmaku.presenter.DanVerticalViewPresenter$onBind$1$inputFragment$1$2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.subtitle.LPPSubtitleModule;
import com.ss.android.ugc.aweme.feed.subtitle.SubtitleAndTranslationExp;
import com.ss.android.ugc.aweme.feed.subtitle.SubtitleAndTranslationMobHelper;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.ExtendCommentStruct;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.ExtendCommentItemView;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.intent.HotSearchCommentParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.ODanmakuEntrancePresenter2;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.ODanmakuEntrancePresenter2$init$4$inputFragment$1$1;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.e;
import com.ss.android.ugc.aweme.ml.video.panel.BottomEpisodePanelV2;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.PayBtnPresenter;
import com.ss.android.ugc.aweme.model.router.RelatedVideoExtraParams;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.privacy.permissions.panel.PermissionDialog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sidebar.SideBarMobHelper;
import com.ss.android.ugc.aweme.sidebar.component.collect.SideBarCollectMobExtension;
import com.ss.android.ugc.aweme.sidebar.component.collect.model.MyCollectViewBinder;
import com.ss.android.ugc.aweme.sidebar.component.collect.model.SideBarCollectDataExtension;
import com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.recentgame.RecommendGameViewBinder;
import com.ss.android.ugc.aweme.sidebar.component.recentlyhistory.RecentlyHistoryViewBinder;
import com.ss.android.ugc.aweme.sidebar.component.recentlyhistory.utils.HistoryCardDataType;
import com.ss.android.ugc.aweme.sidebar.component.recentlyhistory.utils.HistoryDataTransformer;
import com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarEntranceLogicManager;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.widget.CenterImageSpan;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.incentive_social.goldlike.GoldLikeSendBottomDialog;
import com.ss.ugc.aweme.DanmakuControlStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty1;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class ALambdaS243S0300000_20 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS243S0300000_20(C0XAI c0xai, Aweme aweme, C095Q c095q, int i) {
        super(1);
        this.$t = i;
        this.l2 = c0xai;
        this.l0 = aweme;
        this.l1 = c095q;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS243S0300000_20(C852040XNv c852040XNv, C852050XNw c852050XNw, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = c852040XNv;
        this.l2 = c852050XNw;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS243S0300000_20(C10IO c10io, C10IO c10io2, Function0<Unit> function0, User user) {
        super(1);
        this.$t = user;
        this.l2 = c10io;
        this.l0 = c10io2;
        this.l1 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS243S0300000_20(GameCPService gameCPService, GameCPService gameCPService2, InterfaceC647180PJx interfaceC647180PJx, ArrayList<JSONObject> arrayList) {
        super(1);
        this.$t = arrayList;
        this.l2 = gameCPService;
        this.l0 = gameCPService2;
        this.l1 = interfaceC647180PJx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS243S0300000_20(DefaultLessonComponentBinder defaultLessonComponentBinder, KProperty1 kProperty1, LessonTrialType lessonTrialType, int i) {
        super(1);
        this.$t = i;
        this.l2 = defaultLessonComponentBinder;
        this.l0 = kProperty1;
        this.l1 = lessonTrialType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS243S0300000_20(TimonPipeline timonPipeline, TimonEntity timonEntity, C837850Wn6 c837850Wn6, int i) {
        super(1);
        this.$t = i;
        this.l2 = timonPipeline;
        this.l1 = timonEntity;
        this.l0 = c837850Wn6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS243S0300000_20(TimonPipeline timonPipeline, TimonEntity timonEntity, Ref.ObjectRef objectRef, int i) {
        super(1);
        this.$t = i;
        this.l2 = timonPipeline;
        this.l1 = timonEntity;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS243S0300000_20(ExtendCommentItemView extendCommentItemView, ExtendCommentItemView extendCommentItemView2, Map<String, String> map, ExtendCommentStruct extendCommentStruct) {
        super(1);
        this.$t = extendCommentStruct;
        this.l2 = extendCommentItemView;
        this.l0 = extendCommentItemView2;
        this.l1 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS243S0300000_20(ODanmakuEntrancePresenter2 oDanmakuEntrancePresenter2, C095Q c095q, LandscapeFeedItem landscapeFeedItem, int i) {
        super(1);
        this.$t = i;
        this.l2 = oDanmakuEntrancePresenter2;
        this.l0 = c095q;
        this.l1 = landscapeFeedItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS243S0300000_20(PayBtnPresenter payBtnPresenter, PayBtnPresenter payBtnPresenter2, Map<String, String> map, QModel qModel) {
        super(1);
        this.$t = qModel;
        this.l2 = payBtnPresenter;
        this.l0 = payBtnPresenter2;
        this.l1 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS243S0300000_20(MyCollectViewBinder.ViewHolder viewHolder, MyCollectViewBinder myCollectViewBinder, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = viewHolder;
        this.l2 = myCollectViewBinder;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS243S0300000_20(CombineCellComponent combineCellComponent, CombineCellComponent combineCellComponent2, C827090WPw c827090WPw, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = combineCellComponent;
        this.l1 = combineCellComponent2;
        this.l0 = c827090WPw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS243S0300000_20(RecommendGameViewBinder.ViewHolder viewHolder, RecommendGameViewBinder recommendGameViewBinder, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = viewHolder;
        this.l2 = recommendGameViewBinder;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS243S0300000_20(GoldLikeSendBottomDialog goldLikeSendBottomDialog, LottieAnimationView lottieAnimationView, AnimatorSet animatorSet, int i) {
        super(1);
        this.$t = i;
        this.l2 = goldLikeSendBottomDialog;
        this.l0 = lottieAnimationView;
        this.l1 = animatorSet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS243S0300000_20(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, C2BottomTabStyleConfig c2BottomTabStyleConfig, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = atomicInteger;
        this.l2 = atomicInteger2;
        this.l1 = c2BottomTabStyleConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS243S0300000_20(Ref.IntRef intRef, Ref.IntRef intRef2, LPPSubtitleModule lPPSubtitleModule, Ref.ObjectRef<DuxTextView> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l0 = intRef;
        this.l2 = intRef2;
        this.l1 = lPPSubtitleModule;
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

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS243S0300000_20 aLambdaS243S0300000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((e) aLambdaS243S0300000_20.l1).d.LIZ((C0XGO) aLambdaS243S0300000_20.l0, ((e.b) aLambdaS243S0300000_20.l2).getAdapterPosition());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS243S0300000_20 aLambdaS243S0300000_20, Object obj) {
        ((Boolean) obj).booleanValue();
        ((Function0) aLambdaS243S0300000_20.l0).invoke();
        C850490XHw.LJIIJJI((FragmentManager) aLambdaS243S0300000_20.l1, (BottomEpisodePanelV2) aLambdaS243S0300000_20.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS243S0300000_20 aLambdaS243S0300000_20, Object obj) {
        Fragment parentFragment = (Fragment) obj;
        Intrinsics.checkNotNullParameter(parentFragment, "parentFragment");
        SwitchLessonListFragmentPresenter switchLessonListFragmentPresenter = (SwitchLessonListFragmentPresenter) aLambdaS243S0300000_20.l2;
        FragmentTransaction fragmentTransactionBeginTransaction = parentFragment.getChildFragmentManager().beginTransaction();
        Function2 function2 = (Function2) aLambdaS243S0300000_20.l0;
        View view = (View) aLambdaS243S0300000_20.l1;
        Intrinsics.checkNotNull(fragmentTransactionBeginTransaction);
        function2.invoke(fragmentTransactionBeginTransaction, view);
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "apply(...)");
        switchLessonListFragmentPresenter.getClass();
        SwitchLessonListFragmentPresenter.y0(fragmentTransactionBeginTransaction, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS243S0300000_20 aLambdaS243S0300000_20, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ALog.d("gold_like_send_bottom_dialog", "金币赞线上资源加载成功:gold_like_bottom.zip");
            ((GoldLikeSendBottomDialog) aLambdaS243S0300000_20.l2).realPlayAnimation((LottieAnimationView) aLambdaS243S0300000_20.l0, (AnimatorSet) aLambdaS243S0300000_20.l1);
        } else {
            ALog.d("gold_like_send_bottom_dialog", "金币赞线上资源加载失败:gold_like_bottom.zip");
            ((GoldLikeSendBottomDialog) aLambdaS243S0300000_20.l2).dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS243S0300000_20 aLambdaS243S0300000_20, Object obj) {
        ServiceEntranceExtra extra = ((ServiceEntrance) aLambdaS243S0300000_20.l0).getExtra();
        if (extra != null) {
            extra.setHasJoinedGroup(true);
        }
        C844350Wxa c844350Wxa = (C844350Wxa) aLambdaS243S0300000_20.l1;
        String string = ((CourseServiceViewHolder) aLambdaS243S0300000_20.l2).getContext().getString(R.string.__res_0x7f11140a);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        c844350Wxa.setServiceTitle(string);
        DuxToast.showText(((CourseServiceViewHolder) aLambdaS243S0300000_20.l2).getContext(), R.string.__res_0x7f111430);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS243S0300000_20 aLambdaS243S0300000_20, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            if (((AtomicInteger) aLambdaS243S0300000_20.l0).decrementAndGet() == 0) {
                C2BottomTabStyleConfig c2BottomTabStyleConfig = (C2BottomTabStyleConfig) aLambdaS243S0300000_20.l2;
                Boolean bool = Boolean.TRUE;
                c2BottomTabStyleConfig.LIZLLL = bool;
                ((Function1) aLambdaS243S0300000_20.l1).invoke(bool);
            }
        } else {
            ((Function1) aLambdaS243S0300000_20.l1).invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS243S0300000_20 aLambdaS243S0300000_20, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            if (((AtomicInteger) aLambdaS243S0300000_20.l0).decrementAndGet() == 0) {
                C2BottomTabStyleConfig c2BottomTabStyleConfig = (C2BottomTabStyleConfig) aLambdaS243S0300000_20.l2;
                Boolean bool = Boolean.TRUE;
                c2BottomTabStyleConfig.LIZLLL = bool;
                ((Function1) aLambdaS243S0300000_20.l1).invoke(bool);
            }
        } else {
            ((Function1) aLambdaS243S0300000_20.l1).invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS243S0300000_20 aLambdaS243S0300000_20, Object obj) throws JSONException {
        ArrayList list = (ArrayList) obj;
        Intrinsics.checkNotNullParameter(list, "list");
        InterfaceC647180PJx interfaceC647180PJx = (InterfaceC647180PJx) aLambdaS243S0300000_20.l0;
        ArrayList arrayList = (ArrayList) aLambdaS243S0300000_20.l1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C828200WUd c828200WUd = (C828200WUd) it.next();
            String str = c828200WUd.f;
            if (str != null && str.length() > 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("uri", str);
                jSONObject.put("height", c828200WUd.j);
                jSONObject.put("width", c828200WUd.i);
                arrayList.add(jSONObject);
            }
        }
        if (interfaceC647180PJx != null) {
            interfaceC647180PJx.onSuccess(arrayList);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS243S0300000_20 aLambdaS243S0300000_20, Object obj) {
        BaseDanmakuResp baseDanmakuResp;
        Throwable th = (Throwable) obj;
        if (th instanceof ApiServerException) {
            try {
                baseDanmakuResp = (BaseDanmakuResp) GsonUtil.fromJson(((ApiServerException) th).getResponse(), BaseDanmakuResp.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ul.com10.SendDanmakuCompat$sendDanmakuRequest$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                baseDanmakuResp = null;
            }
            ApiServerException apiServerException = (ApiServerException) th;
            if (apiServerException.getErrorCode() == 3002525) {
                ((C0X9Z) aLambdaS243S0300000_20.l2).LIZIZ.deleteDanmaku((C0XAQ) aLambdaS243S0300000_20.l0);
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), apiServerException.getErrorMsg(), null, null, 0, false, null, false, 252, null);
                TerminalMonitor.monitorStatusRate("danmu_post_success", 0, C0X99.LIZ((C0XAI) aLambdaS243S0300000_20.l1, baseDanmakuResp, null));
            } else {
                TerminalMonitor.monitorStatusRate("danmu_post_success", 1, C0X99.LIZ((C0XAI) aLambdaS243S0300000_20.l1, baseDanmakuResp, null));
            }
        } else {
            TerminalMonitor.monitorStatusRate("danmu_post_success", 1, C0X99.LIZ((C0XAI) aLambdaS243S0300000_20.l1, null, th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS243S0300000_20 aLambdaS243S0300000_20, Object obj) {
        long currentPosition;
        C09DR player;
        C1689490txQ playInfo;
        C0X9C builder = (C0X9C) obj;
        Intrinsics.checkNotNullParameter(builder, "$this$builder");
        builder.LIZJ = 2;
        builder.LJIILL = ((LandscapeActivityVM) ((ODanmakuEntrancePresenter2) aLambdaS243S0300000_20.l2).w.getValue()).g1;
        builder.LIZIZ = ((C095Q) aLambdaS243S0300000_20.l0).LIZIZ;
        final C095Q c095q = (C095Q) aLambdaS243S0300000_20.l0;
        builder.LJIILIIL = new ODanmakuEntrancePresenter2$init$4$inputFragment$1$1(new MutablePropertyReference0Impl(c095q) { // from class: com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.ODanmakuEntrancePresenter2$init$4$inputFragment$1$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((C095Q) this.receiver).LIZIZ;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj2) {
                C095Q c095q2 = (C095Q) this.receiver;
                String str = (String) obj2;
                c095q2.getClass();
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c095q2.LIZIZ = str;
            }
        });
        builder.LJIIJJI = new ALambdaS835S0100000_4((ODanmakuEntrancePresenter2) aLambdaS243S0300000_20.l2, 360);
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        Aweme aweme = ((LandscapeFeedItem) aLambdaS243S0300000_20.l1).getAweme();
        InterfaceC1684230tow interfaceC1684230tow = ((ODanmakuEntrancePresenter2) aLambdaS243S0300000_20.l2).h;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null && (playInfo = player.getPlayInfo()) != null) {
            currentPosition = playInfo.getCurrentPosition();
        } else {
            currentPosition = 0;
        }
        builder.LIZIZ(iDanmakuServiceLIZ.K(currentPosition, aweme));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS243S0300000_20 aLambdaS243S0300000_20, Object obj) {
        FragmentManager fragmentManager;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS243S0300000_20.l0;
        FragmentManager fragmentManager2 = (FragmentManager) aLambdaS243S0300000_20.l1;
        Fragment fragmentFindFragmentByTag = null;
        if (fragmentManager2 != null) {
            fragmentFindFragmentByTag = fragmentManager2.findFragmentByTag("PermissionDialog");
        }
        boolean z = fragmentFindFragmentByTag instanceof PermissionDialog;
        T tLIZ = fragmentFindFragmentByTag;
        if (!z || fragmentFindFragmentByTag == null) {
            C0WTR c0wtr = PermissionDialog.Companion;
            PermissionPanelParams permissionPanelParams = (PermissionPanelParams) aLambdaS243S0300000_20.l2;
            c0wtr.getClass();
            tLIZ = C0WTR.LIZ(permissionPanelParams);
        }
        objectRef.element = tLIZ;
        Fragment fragment = (Fragment) ((Ref.ObjectRef) aLambdaS243S0300000_20.l0).element;
        if ((fragment == null || !fragment.isAdded()) && (fragmentManager = (FragmentManager) aLambdaS243S0300000_20.l1) != null) {
            DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aLambdaS243S0300000_20.l0).element;
            if (dialogFragment != null) {
                dialogFragment.show(fragmentManager, "PermissionDialog");
            }
            PermissionDialog.showTime = System.currentTimeMillis();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS243S0300000_20 aLambdaS243S0300000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C10IO) aLambdaS243S0300000_20.l2).getClass();
        C10IO.LJLI("check_name");
        ((Function0) aLambdaS243S0300000_20.l0).invoke();
        Context context = it.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        final User user = (User) aLambdaS243S0300000_20.l1;
        duxAlertDialogBuilder.LJIILL(new InterfaceC857550Xdm() { // from class: X.05MQ
            @Override // X.InterfaceC857550Xdm
            public final void loadTopImg(final ImageView imageView) {
                Intrinsics.checkNotNullParameter(imageView, "imageView");
                TimonTransmit.android_view_View_post(imageView, new Runnable() { // from class: X.03Xk
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ImageView imageView2 = imageView;
                        ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
                        float f = 90;
                        layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams);
                    }
                });
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(user.getAvatarThumb()));
                CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                builderNewBuilder.roundAsCircle(true);
                lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                lightenImageRequestBuilderLoad.intoImageView(imageView);
                lightenImageRequestBuilderLoad.display();
            }
        }, 0);
        final User user2 = (User) aLambdaS243S0300000_20.l1;
        final C10IO c10io = (C10IO) aLambdaS243S0300000_20.l2;
        duxAlertDialogBuilder.body(new StyleController() { // from class: X.0XZH
            @Override // com.bytedance.dux.dialog.alert.StyleController
            public final void attachToDialog(DuxAlertDialog dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
            }

            @Override // com.bytedance.dux.dialog.alert.StyleController
            public final void attachToParent(Context context2, FrameLayout parent) throws Throwable {
                TextView textView;
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context2), R.layout.__res_0x7f0d2bba, parent, true);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate == null || (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.osw)) == null) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("名字：");
                sb.append(user2.getNickname());
                sb.append(' ');
                SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
                Drawable drawable = ResUtilKt.getDrawable(R.drawable.__res_0x7f082e8b);
                if (drawable != null) {
                    float f = 20;
                    drawable.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    CenterImageSpan centerImageSpan = new CenterImageSpan(drawable);
                    centerImageSpan.LIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
                    final C10IO c10io2 = c10io;
                    ClickableSpan clickableSpan = new ClickableSpan() { // from class: X.0XZI
                        @Override // android.text.style.ClickableSpan
                        public final void onClick(View widget) {
                            Intrinsics.checkNotNullParameter(widget, "widget");
                            c10io2.LJJLJLI("others_homepage_name_panel_click");
                        }
                    };
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, centerImageSpan, spannableString.length() - 1, spannableString.length(), 33);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, clickableSpan, spannableString.length() - 1, spannableString.length(), 33);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new CustomLineHeightSpan(textView.getLineHeight()), 0, spannableString.length(), 33);
                    textView.setMovementMethod(LinkMovementMethod.getInstance());
                    textView.setHighlightColor(0);
                    textView.setText(spannableString);
                }
            }
        });
        duxAlertDialogBuilder.positiveButton("我知道了", AFLambdaS417S0000000_4.get$arr$(103));
        DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
        duxAlertDialogBuild.setCancelable(true);
        duxAlertDialogBuild.setCanceledOnTouchOutside(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS243S0300000_20 aLambdaS243S0300000_20, Object obj) {
        String str;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TextView textView = (TextView) it;
        DefaultLessonComponentBinder defaultLessonComponentBinder = (DefaultLessonComponentBinder) aLambdaS243S0300000_20.l2;
        textView.setTextColor(((Number) defaultLessonComponentBinder.LJIL((KProperty1) aLambdaS243S0300000_20.l0, Integer.valueOf(defaultLessonComponentBinder.LJIJJ()), Integer.valueOf(C842950WvK.LIZ(0.34f, ((DefaultLessonComponentBinder) aLambdaS243S0300000_20.l2).LJIILLIIL())))).intValue());
        LessonTrialType lessonTrialType = (LessonTrialType) aLambdaS243S0300000_20.l1;
        if (lessonTrialType != null) {
            if (lessonTrialType.allowTrial()) {
                str = "可试看";
            } else {
                str = "";
            }
            textView.setText(str);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS243S0300000_20 aLambdaS243S0300000_20, Object obj) throws JSONException {
        TimonSystem timonSystem = (TimonSystem) obj;
        long jNanoTime = System.nanoTime();
        ((TimonPipeline) aLambdaS243S0300000_20.l2).validSystemAnnotation((TimonEntity) aLambdaS243S0300000_20.l1, timonSystem);
        boolean zPostInvoke = timonSystem.postInvoke((TimonEntity) aLambdaS243S0300000_20.l1);
        long jNanoTime2 = (System.nanoTime() - jNanoTime) / 1000;
        JSONObject jSONObject = (JSONObject) ((Ref.ObjectRef) aLambdaS243S0300000_20.l0).element;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("system_post_");
        sb.append(timonSystem.name());
        jSONObject.put(StringBuilderCache.release(sb), jNanoTime2);
        return Boolean.valueOf(zPostInvoke);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS243S0300000_20 aLambdaS243S0300000_20, Object obj) throws JSONException {
        TimonSystem timonSystem = (TimonSystem) obj;
        long jNanoTime = System.nanoTime();
        ((TimonPipeline) aLambdaS243S0300000_20.l2).validSystemAnnotation((TimonEntity) aLambdaS243S0300000_20.l1, timonSystem);
        boolean zPreInvoke = timonSystem.preInvoke((TimonEntity) aLambdaS243S0300000_20.l1);
        long jNanoTime2 = (System.nanoTime() - jNanoTime) / 1000;
        C837850Wn6 c837850Wn6 = (C837850Wn6) aLambdaS243S0300000_20.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("system_pre_");
        sb.append(timonSystem.name());
        c837850Wn6.put(StringBuilderCache.release(sb), jNanoTime2);
        return Boolean.valueOf(zPreInvoke);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS243S0300000_20 aLambdaS243S0300000_20, Object obj) {
        long currentPosition;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        DanmakuControlStruct danmakuControlStruct;
        String str;
        C0X9C builder = (C0X9C) obj;
        Intrinsics.checkNotNullParameter(builder, "$this$builder");
        builder.LJIILL = ((C0XAI) aLambdaS243S0300000_20.l2).getEventType();
        ((C0XAI) aLambdaS243S0300000_20.l2).getPageType();
        Aweme aweme = (Aweme) aLambdaS243S0300000_20.l0;
        if (aweme != null && (danmakuControlStruct = aweme.danmakuControl) != null && danmakuControlStruct.isPostDenied) {
            DanmakuControlStruct danmakuControlStruct2 = aweme.danmakuControl;
            if (danmakuControlStruct2 == null || (str = danmakuControlStruct2.postDeniedReason) == null) {
                str = "当前视频禁止发送弹幕";
            }
            builder.LIZ(str, str);
        } else {
            builder.LIZIZ = ((C095Q) aLambdaS243S0300000_20.l1).LIZIZ;
            ISimPlayer iSimPlayerLLIIJLIL = ((C0XAI) aLambdaS243S0300000_20.l2).LLIIJLIL();
            if (iSimPlayerLLIIJLIL != null && (videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null) {
                currentPosition = videoInfoProvider.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
            builder.LIZIZ(iDanmakuServiceLIZ.K(currentPosition, (Aweme) aLambdaS243S0300000_20.l0));
        }
        builder.LJIIJJI = AFLambdaS318S0000000_20.get$arr$(301);
        final C095Q c095q = (C095Q) aLambdaS243S0300000_20.l1;
        builder.LJIILIIL = new DanVerticalViewPresenter$onBind$1$inputFragment$1$2(new MutablePropertyReference0Impl(c095q) { // from class: com.ss.android.ugc.aweme.feed.danmaku.presenter.DanVerticalViewPresenter$onBind$1$inputFragment$1$3
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((C095Q) this.receiver).LIZIZ;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj2) {
                C095Q c095q2 = (C095Q) this.receiver;
                String str2 = (String) obj2;
                c095q2.getClass();
                Intrinsics.checkNotNullParameter(str2, "<set-?>");
                c095q2.LIZIZ = str2;
            }
        });
        builder.LJIJJ = new InterfaceC848240X9f() { // from class: X.0X9g
            @Override // X.InterfaceC848240X9f
            public final String getEnterMethod() {
                return "video_widget";
            }
        };
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS243S0300000_20 aLambdaS243S0300000_20, Object obj) {
        String aid;
        String authorUid;
        C840670Wre c840670Wre;
        int iIntValue = ((Number) obj).intValue();
        if (((Ref.IntRef) aLambdaS243S0300000_20.l0).element != iIntValue) {
            Lazy lazy = SubtitleAndTranslationMobHelper.LIZ;
            Aweme aweme = ((LPPSubtitleModule) aLambdaS243S0300000_20.l2).getAweme();
            String enterFrom = ((LPPSubtitleModule) aLambdaS243S0300000_20.l2).getEnterFrom();
            int i = ((Ref.IntRef) aLambdaS243S0300000_20.l0).element;
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            String str = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            if (aweme != null) {
                authorUid = aweme.getAuthorUid();
            } else {
                authorUid = null;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
            eventMapBuilderNewBuilder.appendParam("enter_method", "language_setting");
            eventMapBuilderNewBuilder.appendParam("to_status", "on");
            eventMapBuilderNewBuilder.appendParam("from_language", i);
            eventMapBuilderNewBuilder.appendParam("to_language", iIntValue);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("trans_subtitle_function", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.subtitle.SubtitleAndTranslationMobHelper", "com.ss.android.ugc.aweme.feed.subtitle.SubtitleAndTranslationMobHelper", "mobLanguageChange", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;II)V", "0");
            ((Ref.IntRef) aLambdaS243S0300000_20.l0).element = iIntValue;
            TextView textView = (TextView) ((Ref.ObjectRef) aLambdaS243S0300000_20.l1).element;
            if (textView != null) {
                Map map = (Map) SubtitleAndTranslationExp.LIZLLL.getValue();
                if (map != null && (c840670Wre = (C840670Wre) map.get(Integer.valueOf(iIntValue))) != null) {
                    str = c840670Wre.LIZLLL;
                }
                textView.setText(str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS243S0300000_20 aLambdaS243S0300000_20, Object obj) {
        CharSequence text;
        HotSearchCommentParam hotSearchCommentParam;
        HashMap<String, String> logData;
        TextView textView;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View currentView = ((ExtendCommentItemView) aLambdaS243S0300000_20.l2).getCommentTextSwitcher().getCurrentView();
        String jSONString = null;
        if ((currentView instanceof TextView) && (textView = (TextView) currentView) != null) {
            text = textView.getText();
        } else {
            text = null;
        }
        String str = (String) ((Map) aLambdaS243S0300000_20.l0).get(text);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((ExtendCommentItemView) aLambdaS243S0300000_20.l2).getContext(), "//hotspot/comment");
        smartRouteBuildRoute.withParam("insert_cid", str);
        smartRouteBuildRoute.withParam("sentence_id", ((ExtendCommentStruct) aLambdaS243S0300000_20.l1).getSentenceId());
        smartRouteBuildRoute.withParam("sentence", ((ExtendCommentStruct) aLambdaS243S0300000_20.l1).getSentence());
        smartRouteBuildRoute.withParam(MiPushMessage.KEY_TITLE, ((ExtendCommentStruct) aLambdaS243S0300000_20.l1).getSentence());
        smartRouteBuildRoute.withParam("data_source", ((ExtendCommentStruct) aLambdaS243S0300000_20.l1).getDatasource());
        smartRouteBuildRoute.withParam("is_gray", ((ExtendCommentStruct) aLambdaS243S0300000_20.l1).isGray());
        smartRouteBuildRoute.withParam("discussing_pv", ((ExtendCommentStruct) aLambdaS243S0300000_20.l1).getDiscussingPv());
        C859310Xgc c859310Xgc = ((ExtendCommentItemView) aLambdaS243S0300000_20.l2).h;
        if (c859310Xgc != null && (hotSearchCommentParam = c859310Xgc.h) != null && (logData = hotSearchCommentParam.getLogData()) != null) {
            jSONString = FormatExtensionKtKt.toJSONString(logData);
        }
        smartRouteBuildRoute.withParam("log_data", jSONString);
        smartRouteBuildRoute.withParam("previous_page", "hotspot_discussion");
        smartRouteBuildRoute.withParam("enter_method", "hotspot_discussion");
        smartRouteBuildRoute.open();
        ((ExtendCommentItemView) aLambdaS243S0300000_20.l2).LIZIZ("more_hotspot_discussion_item_click", ((ExtendCommentStruct) aLambdaS243S0300000_20.l1).getSentenceId(), ((ExtendCommentStruct) aLambdaS243S0300000_20.l1).getSentence());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$21(kotlin.jvm.internal.ALambdaS243S0300000_20 r6, java.lang.Object r7) {
        /*
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r4 = r7.booleanValue()
            java.lang.Object r0 = r6.l2
            com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent r0 = (com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent) r0
            X.0XFl r0 = r0.a
            androidx.fragment.app.Fragment r0 = r0.LIZ
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r6.l2
            com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent r0 = (com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent) r0
            X.0XFl r0 = r0.a
            androidx.fragment.app.Fragment r1 = r0.LIZ
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.base.ui.CommonPageFragment
            r3 = 0
            if (r0 == 0) goto Ld1
            com.bytedance.ies.uikit.base.AbsFragment r1 = (com.bytedance.ies.uikit.base.AbsFragment) r1
        L23:
            r2 = 1
            if (r1 == 0) goto L38
            boolean r0 = r1.isDestroyed()
            if (r0 != r2) goto L38
        L2c:
            X.1BQX r2 = X.C1BQX.LIZIZ
            java.lang.String r1 = "CombineCellComponent"
            java.lang.String r0 = "ensureCreateComponents failed by destroy"
            r2.LJIIIIZZ(r1, r0)
        L35:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L38:
            if (r4 == 0) goto L95
            java.lang.Object r0 = r6.l2
            com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent r0 = (com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent) r0
            X.0XFX r5 = r0.u
            java.lang.Object r4 = r6.l1
            X.0WPw r4 = (X.C827090WPw) r4
            r5.getClass()
            java.lang.String r0 = "position"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.util.Map<X.0WPw, java.lang.Integer> r0 = r5.f
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r4)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto La1
            int r0 = r0.intValue()
            if (r0 < r2) goto La1
        L5e:
            java.lang.Object r0 = r6.l1
            X.0WPw r0 = (X.C827090WPw) r0
            boolean r0 = r0.LIZIZ
            if (r0 == 0) goto L95
            java.lang.Object r0 = r6.l2
            com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent r0 = (com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent) r0
            com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarContainerViewModel r5 = r0.v
            java.lang.String r4 = "sideBarViewModel"
            if (r5 != 0) goto L74
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r5 = r3
        L74:
            java.lang.Object r0 = r6.l2
            com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent r0 = (com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent) r0
            java.util.Set<java.lang.String> r0 = r0.F
            java.util.List r1 = kotlin.collections.CollectionsKt.toList(r0)
            r5.getClass()
            java.lang.String r0 = "businessIds"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r5.g = r1
            java.lang.Object r0 = r6.l2
            com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent r0 = (com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent) r0
            com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarContainerViewModel r0 = r0.v
            if (r0 != 0) goto L9f
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
        L93:
            r3.o = r2
        L95:
            java.lang.Object r0 = r6.l0
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L35
            r0.invoke()
            goto L35
        L9f:
            r3 = r0
            goto L93
        La1:
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r5.b
            r0.lock()
            java.util.Set r0 = r5.LJFF(r4)     // Catch: java.lang.Throwable -> Ld4
            if (r0 == 0) goto Lc2
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> Ld4
        Lb0:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> Ld4
            if (r0 == 0) goto Lc2
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> Ld4
            com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent r0 = (com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent) r0     // Catch: java.lang.Throwable -> Ld4
            r0.d = r2     // Catch: java.lang.Throwable -> Ld4
            r0.LJIILIIL()     // Catch: java.lang.Throwable -> Ld4
            goto Lb0
        Lc2:
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r5.b
            r0.unlock()
            java.util.Map<X.0WPw, java.lang.Integer> r1 = r5.f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1.put(r4, r0)
            goto L5e
        Ld1:
            r1 = r3
            goto L23
        Ld4:
            r1 = move-exception
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r5.b
            r0.unlock()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS243S0300000_20.invoke$21(kotlin.jvm.internal.ALambdaS243S0300000_20, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ab A[EDGE_INSN: B:36:0x00ab->B:32:0x00ab BREAK  A[LOOP:0: B:17:0x005d->B:39:0x005d]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$25(kotlin.jvm.internal.ALambdaS243S0300000_20 r8, java.lang.Object r9) {
        /*
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r0 = r9.booleanValue()
            r6 = 1
            java.lang.String r5 = "toLowerCase(...)"
            java.lang.String r7 = "ROOT"
            if (r0 != 0) goto L3a
            java.lang.Object r1 = r8.l1
            X.0XOs r1 = (X.InterfaceC852270XOs) r1
            if (r1 == 0) goto L18
            com.ss.android.ugc.aweme.sidebar.entrance.anim.SideBarEntryAnimFailReason r0 = com.ss.android.ugc.aweme.sidebar.entrance.anim.SideBarEntryAnimFailReason.NO_BUSINESS_ID_IN_SIDEBAR
            r1.LIZ(r0)
        L18:
            java.lang.Object r0 = r8.l0
            X.0XTA r0 = (X.C0XTA) r0
            java.lang.String r4 = r0.LIZ
            java.lang.String r3 = r0.LIZIZ
            com.ss.android.ugc.aweme.sidebar.entrance.anim.SideBarEntryAnimFailReason r0 = com.ss.android.ugc.aweme.sidebar.entrance.anim.SideBarEntryAnimFailReason.NO_BUSINESS_ID_IN_SIDEBAR
            int r2 = r0.getCode()
            java.util.Locale r1 = java.util.Locale.ROOT
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r7)
            java.lang.String r0 = "NO_BUSINESS_ID_IN_SIDEBAR"
            java.lang.String r0 = r0.toLowerCase(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            com.ss.android.ugc.aweme.sidebar.mob.SideBarMonitorHelper.LIZJ(r6, r2, r4, r3, r0)
        L37:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3a:
            java.lang.Object r0 = r8.l2
            com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarEntranceLogicManager r0 = (com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarEntranceLogicManager) r0
            com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarContainerViewModel r1 = r0.s
            if (r1 == 0) goto Lab
            java.lang.Object r0 = r8.l0
            X.0XTA r0 = (X.C0XTA) r0
            java.lang.String r4 = r0.LIZ
            java.lang.String r0 = "businessId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            X.0XPC r0 = r1.bl1()
            if (r0 == 0) goto Lab
            java.util.List r0 = r0.LJI()
            if (r0 == 0) goto Lab
            java.util.Iterator r3 = r0.iterator()
        L5d:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lab
            java.lang.Object r0 = r3.next()
            X.0XFk r0 = (X.C849850XFk) r0
            java.util.List r0 = r0.LIZJ()
            if (r0 == 0) goto L5d
            java.util.Iterator r2 = r0.iterator()
        L73:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto La9
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.0XHP r0 = (X.C0XHP) r0
            java.lang.String r0 = r0.LIZIZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L73
        L8a:
            X.0XHP r1 = (X.C0XHP) r1
            if (r1 == 0) goto L5d
            boolean r0 = r1.LIZLLL()
            if (r0 != r6) goto Lab
            X.0XOq r3 = new X.0XOq
            java.lang.Object r2 = r8.l2
            com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarEntranceLogicManager r2 = (com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarEntranceLogicManager) r2
            java.lang.Object r1 = r8.l0
            X.0XTA r1 = (X.C0XTA) r1
            java.lang.Object r0 = r8.l1
            X.0XOs r0 = (X.InterfaceC852270XOs) r0
            r3.<init>()
            com.ss.android.ugc.aweme.base.utils.ThreadUtils.LIZIZ(r3)
            goto L37
        La9:
            r1 = 0
            goto L8a
        Lab:
            java.lang.Object r1 = r8.l1
            X.0XOs r1 = (X.InterfaceC852270XOs) r1
            if (r1 == 0) goto Lb6
            com.ss.android.ugc.aweme.sidebar.entrance.anim.SideBarEntryAnimFailReason r0 = com.ss.android.ugc.aweme.sidebar.entrance.anim.SideBarEntryAnimFailReason.NOT_ALLOW_BUSINESS_SHOW
            r1.LIZ(r0)
        Lb6:
            java.lang.Object r0 = r8.l0
            X.0XTA r0 = (X.C0XTA) r0
            java.lang.String r4 = r0.LIZ
            java.lang.String r3 = r0.LIZIZ
            com.ss.android.ugc.aweme.sidebar.entrance.anim.SideBarEntryAnimFailReason r0 = com.ss.android.ugc.aweme.sidebar.entrance.anim.SideBarEntryAnimFailReason.NOT_ALLOW_BUSINESS_SHOW
            int r2 = r0.getCode()
            java.util.Locale r1 = java.util.Locale.ROOT
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r7)
            java.lang.String r0 = "NOT_ALLOW_BUSINESS_SHOW"
            java.lang.String r0 = r0.toLowerCase(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            com.ss.android.ugc.aweme.sidebar.mob.SideBarMonitorHelper.LIZJ(r6, r2, r4, r3, r0)
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS243S0300000_20.invoke$25(kotlin.jvm.internal.ALambdaS243S0300000_20, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS243S0300000_20 aLambdaS243S0300000_20, Object obj) {
        long currentPosition;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        DanmakuControlStruct danmakuControlStruct;
        String str;
        C0X9C builder = (C0X9C) obj;
        Intrinsics.checkNotNullParameter(builder, "$this$builder");
        builder.LJIILL = ((C0XAI) aLambdaS243S0300000_20.l2).getEventType();
        ((C0XAI) aLambdaS243S0300000_20.l2).getPageType();
        Aweme aweme = (Aweme) aLambdaS243S0300000_20.l0;
        if (aweme != null && (danmakuControlStruct = aweme.danmakuControl) != null && danmakuControlStruct.isPostDenied) {
            DanmakuControlStruct danmakuControlStruct2 = aweme.danmakuControl;
            if (danmakuControlStruct2 == null || (str = danmakuControlStruct2.postDeniedReason) == null) {
                str = "当前视频禁止发送弹幕";
            }
            builder.LIZ(str, str);
        } else {
            builder.LIZIZ = ((C095Q) aLambdaS243S0300000_20.l1).LIZIZ;
            final C095Q c095q = (C095Q) aLambdaS243S0300000_20.l1;
            builder.LJIILIIL = new DanFeedPlayerModeViewPresenter$inputDanmaku$inputFragment$1$1(new MutablePropertyReference0Impl(c095q) { // from class: com.ss.android.ugc.aweme.feed.danmaku.presenter.DanFeedPlayerModeViewPresenter$inputDanmaku$inputFragment$1$2
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((C095Q) this.receiver).LIZIZ;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj2) {
                    C095Q c095q2 = (C095Q) this.receiver;
                    String str2 = (String) obj2;
                    c095q2.getClass();
                    Intrinsics.checkNotNullParameter(str2, "<set-?>");
                    c095q2.LIZIZ = str2;
                }
            });
            ISimPlayer iSimPlayerLLIIJLIL = ((C0XAI) aLambdaS243S0300000_20.l2).LLIIJLIL();
            if (iSimPlayerLLIIJLIL != null && (videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null) {
                currentPosition = videoInfoProvider.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
            builder.LIZIZ(iDanmakuServiceLIZ.K(currentPosition, (Aweme) aLambdaS243S0300000_20.l0));
        }
        builder.LJIJJ = new C776180UQb(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_pause_mode", ProfileManager.VERSION)));
        builder.LJIIJJI = new ALambdaS835S0100000_4((C0XAI) aLambdaS243S0300000_20.l2, 203);
        builder.LJIIL = new ALambdaS835S0100000_4((C0XAI) aLambdaS243S0300000_20.l2, 204);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS243S0300000_20 aLambdaS243S0300000_20, Object obj) {
        long currentPosition;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        DanmakuControlStruct danmakuControlStruct;
        String str;
        C0X9C builder = (C0X9C) obj;
        Intrinsics.checkNotNullParameter(builder, "$this$builder");
        builder.LJIILL = ((C0XAI) aLambdaS243S0300000_20.l2).getEventType();
        ((C0XAI) aLambdaS243S0300000_20.l2).getPageType();
        Aweme aweme = (Aweme) aLambdaS243S0300000_20.l0;
        if (aweme != null && (danmakuControlStruct = aweme.danmakuControl) != null && danmakuControlStruct.isPostDenied) {
            DanmakuControlStruct danmakuControlStruct2 = aweme.danmakuControl;
            if (danmakuControlStruct2 == null || (str = danmakuControlStruct2.postDeniedReason) == null) {
                str = "当前视频禁止发送弹幕";
            }
            builder.LIZ(str, str);
        } else {
            builder.LIZIZ = ((C095Q) aLambdaS243S0300000_20.l1).LIZIZ;
            ISimPlayer iSimPlayerLLIIJLIL = ((C0XAI) aLambdaS243S0300000_20.l2).LLIIJLIL();
            if (iSimPlayerLLIIJLIL != null && (videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null) {
                currentPosition = videoInfoProvider.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
            builder.LIZIZ(iDanmakuServiceLIZ.K(currentPosition, (Aweme) aLambdaS243S0300000_20.l0));
        }
        builder.LJIIJJI = AFLambdaS318S0000000_20.get$arr$(299);
        final C095Q c095q = (C095Q) aLambdaS243S0300000_20.l1;
        builder.LJIILIIL = new DanJXVerticalViewPresenter$onBind$1$inputFragment$1$2(new MutablePropertyReference0Impl(c095q) { // from class: com.ss.android.ugc.aweme.feed.danmaku.presenter.DanJXVerticalViewPresenter$onBind$1$inputFragment$1$3
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((C095Q) this.receiver).LIZIZ;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj2) {
                C095Q c095q2 = (C095Q) this.receiver;
                String str2 = (String) obj2;
                c095q2.getClass();
                Intrinsics.checkNotNullParameter(str2, "<set-?>");
                c095q2.LIZIZ = str2;
            }
        });
        builder.LJJ = true;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$17(kotlin.jvm.internal.ALambdaS243S0300000_20 r12, java.lang.Object r13) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS243S0300000_20.invoke$17(kotlin.jvm.internal.ALambdaS243S0300000_20, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS243S0300000_20 aLambdaS243S0300000_20, Object obj) {
        String str;
        String aid;
        Object obj2;
        String str2;
        int iIndexOf;
        String aid2;
        String aid3;
        C831060Wc9 c831060Wc9;
        Aweme awemeLIZ;
        Map<String, Object> map;
        String str3;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MyCollectViewBinder.ViewHolder viewHolder = (MyCollectViewBinder.ViewHolder) aLambdaS243S0300000_20.l1;
        Aweme aweme = viewHolder.f;
        if (aweme != null) {
            Context context = ((View) aLambdaS243S0300000_20.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (!NetworkStateManager.getInstance().LIZ()) {
                DuxToast.showText(context, R.string.network_unavailable);
            } else {
                DetailFeedParam detailFeedParam = new DetailFeedParam();
                detailFeedParam.setAid(aweme.getAid());
                detailFeedParam.setEventType("homepage_line");
                detailFeedParam.setHomePageUserId(AccountProxyService.userService().getCurUserId());
                detailFeedParam.setMyProfile(true);
                DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
                detailFeedRouterBuildRoute.feedParam(detailFeedParam);
                detailFeedRouterBuildRoute.dataExtension(SideBarCollectDataExtension.class, viewHolder.g.c);
                detailFeedRouterBuildRoute.mobExtension(SideBarCollectMobExtension.class);
                detailFeedRouterBuildRoute.open();
            }
        }
        C0XD3 c0xd3 = new C0XD3();
        C849860XFl c849860XFl = ((MyCollectViewBinder) aLambdaS243S0300000_20.l2).d;
        String str4 = "collection";
        if (c849860XFl == null || (str = c849860XFl.LIZJ) == null) {
            str = "collection";
        }
        c0xd3.LIZ = str;
        C849860XFl c849860XFl2 = ((MyCollectViewBinder) aLambdaS243S0300000_20.l2).d;
        if (c849860XFl2 != null && (str3 = c849860XFl2.LIZJ) != null) {
            str4 = str3;
        }
        c0xd3.LIZJ = str4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aid:");
        Aweme aweme2 = ((MyCollectViewBinder.ViewHolder) aLambdaS243S0300000_20.l1).f;
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        sb.append(aid);
        c0xd3.LJ(StringBuilderCache.release(sb));
        C849860XFl c849860XFl3 = ((MyCollectViewBinder) aLambdaS243S0300000_20.l2).d;
        String aid4 = null;
        if (c849860XFl3 != null && (map = c849860XFl3.LJ) != null) {
            obj2 = map.get(MiPushMessage.KEY_TITLE);
        } else {
            obj2 = null;
        }
        if (!(obj2 instanceof String) || (str2 = (String) obj2) == null) {
            str2 = "我的收藏";
        }
        c0xd3.LIZIZ = str2;
        SideBarMobHelper.LJIILLIIL(c0xd3.LIZ(), false, null, null);
        MyCollectViewBinder.ViewHolder viewHolder2 = (MyCollectViewBinder.ViewHolder) aLambdaS243S0300000_20.l1;
        Iterator<?> it2 = viewHolder2.g.a.a.iterator();
        while (true) {
            if (it2.hasNext()) {
                Object next = it2.next();
                if ((next instanceof C831060Wc9) && (c831060Wc9 = (C831060Wc9) next) != null && (awemeLIZ = c831060Wc9.LIZ()) != null) {
                    aid2 = awemeLIZ.getAid();
                } else {
                    aid2 = null;
                }
                Aweme aweme3 = viewHolder2.f;
                if (aweme3 != null) {
                    aid3 = aweme3.getAid();
                } else {
                    aid3 = null;
                }
                if (Intrinsics.areEqual(aid2, aid3)) {
                    List<?> list = viewHolder2.g.a.a;
                    Intrinsics.checkNotNullExpressionValue(list, "getItems(...)");
                    iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends Object>) list, next);
                    break;
                }
            } else {
                iIndexOf = -1;
                break;
            }
        }
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("enter_from", "homepage_line");
        pairArr[1] = TuplesKt.to("click_position", "item");
        Aweme aweme4 = viewHolder2.f;
        if (aweme4 != null) {
            aid4 = aweme4.getAid();
        }
        pairArr[2] = TuplesKt.to("group_id", aid4);
        pairArr[3] = TuplesKt.to("group_index", String.valueOf(iIndexOf));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("navigation_collection_card_item_click", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.sidebar.component.collect.model.MyCollectViewBinder", "com.ss.android.ugc.aweme.sidebar.component.collect.model.MyCollectViewBinder$ViewHolder", "mobClick", "()V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS243S0300000_20 aLambdaS243S0300000_20, Object obj) {
        SchemaInfo.Host host;
        String strLIZ;
        String enterFrom;
        String enterMethod;
        String strLJJIIJZLJL;
        String aid;
        String strLJI;
        String schema;
        String strLJIIL;
        Aweme selectedAwemeInCurTab;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SchemaInfo.Builder builder = new SchemaInfo.Builder();
        builder.protocol("sslocal");
        C0XEY c0xey = ((RecommendGameViewBinder.ViewHolder) aLambdaS243S0300000_20.l1).d;
        if (c0xey != null && c0xey.LJ() == 1) {
            host = SchemaInfo.Host.MICROAPP;
        } else {
            host = SchemaInfo.Host.MICROGAME;
        }
        builder.host(host);
        C0XEY c0xey2 = ((RecommendGameViewBinder.ViewHolder) aLambdaS243S0300000_20.l1).d;
        String str = "";
        if (c0xey2 == null || (strLIZ = c0xey2.LIZ()) == null) {
            strLIZ = "";
        }
        builder.appId(strLIZ);
        String HOMEPAGE = MicroConstants.Scene.HOMEPAGE;
        Intrinsics.checkNotNullExpressionValue(HOMEPAGE, "HOMEPAGE");
        builder.scene(HOMEPAGE);
        builder.versionType(SchemaInfo.VersionType.current);
        builder.bdpLogLaunchFrom(SideBarMobHelper.LIZLLL());
        builder.bdpLogLocation("sidebar_card");
        builder.bdpLogField("entrance_form", "solid_entrance");
        builder.bdpLogField("enter_from_merge", SideBarMobHelper.LIZLLL());
        builder.bdpLogField("enter_position", "sidebar_card");
        InterfaceC829820Wa9 interfaceC829820Wa9 = ((RecommendGameViewBinder) aLambdaS243S0300000_20.l2).b;
        if (interfaceC829820Wa9 == null || (enterFrom = interfaceC829820Wa9.getEnterFrom()) == null) {
            enterFrom = "";
        }
        builder.bdpLogField("homepage_enter_from", enterFrom);
        InterfaceC829820Wa9 interfaceC829820Wa92 = ((RecommendGameViewBinder) aLambdaS243S0300000_20.l2).b;
        if (interfaceC829820Wa92 == null || (enterMethod = interfaceC829820Wa92.getEnterMethod()) == null) {
            enterMethod = "";
        }
        builder.bdpLogField("homepage_enter_method", enterMethod);
        InterfaceC829820Wa9 interfaceC829820Wa93 = ((RecommendGameViewBinder) aLambdaS243S0300000_20.l2).b;
        if (interfaceC829820Wa93 == null || (strLJJIIJZLJL = interfaceC829820Wa93.LJJIIJZLJL()) == null) {
            strLJJIIJZLJL = "";
        }
        builder.bdpLogField("homepage_entrance_status", strLJJIIJZLJL);
        InterfaceC21628319du mainPageAbility = EzHomePage.INSTANCE.getMainPageAbility();
        if (mainPageAbility == null || (selectedAwemeInCurTab = mainPageAbility.getSelectedAwemeInCurTab()) == null || (aid = selectedAwemeInCurTab.getAid()) == null) {
            aid = "";
        }
        builder.bdpLogField("homepage_group_id", aid);
        InterfaceC829820Wa9 interfaceC829820Wa94 = ((RecommendGameViewBinder) aLambdaS243S0300000_20.l2).b;
        if (interfaceC829820Wa94 == null || (strLJI = interfaceC829820Wa94.LJI()) == null) {
            strLJI = "";
        }
        builder.bdpLogField("homepage_biz_id", strLJI);
        InterfaceC829820Wa9 interfaceC829820Wa95 = ((RecommendGameViewBinder) aLambdaS243S0300000_20.l2).b;
        if (interfaceC829820Wa95 != null && (strLJIIL = interfaceC829820Wa95.LJIIL()) != null) {
            str = strLJIIL;
        }
        builder.bdpLogField("homepage_component_id", str);
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild != null) {
            schema = schemaInfoBuild.toSchema();
        } else {
            schema = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(schema)) {
            SmartRouter.buildRoute(((View) aLambdaS243S0300000_20.l0).getContext(), schema).open();
        }
        ((RecommendGameViewBinder) aLambdaS243S0300000_20.l2).d.LIZIZ(((RecommendGameViewBinder.ViewHolder) aLambdaS243S0300000_20.l1).d);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS243S0300000_20 aLambdaS243S0300000_20, Object obj) {
        Integer numValueOf;
        Aweme aweme;
        C831110WcE c831110WcE;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Map<Integer, Class<?>> map = HistoryDataTransformer.LIZ;
        Context context = ((View) aLambdaS243S0300000_20.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C831100WcD c831100WcD = ((RecentlyHistoryViewBinder.ViewHolder) aLambdaS243S0300000_20.l1).f;
        Integer numValueOf2 = null;
        if (c831100WcD != null) {
            numValueOf = Integer.valueOf(c831100WcD.LIZIZ());
        } else {
            numValueOf = null;
        }
        int value = HistoryCardDataType.LONG_VIDEO.getValue();
        if (numValueOf != null && numValueOf.intValue() == value) {
            Object objLIZ = c831100WcD.LIZ();
            if ((objLIZ instanceof C831110WcE) && (c831110WcE = (C831110WcE) objLIZ) != null) {
                C1700180uEf.LIZ(context, new RelatedVideoEnterParams(null, c831110WcE.LIZIZ(), "long_video", "homepage_navigation", "", "", "", "related", null, "0", "", 65, MapsKt__MapsKt.hashMapOf(TuplesKt.to("module", "recently_watch_history"), TuplesKt.to("sub_tab_type", "recently_watch_history")), -1, null, null, null, new RelatedVideoExtraParams(), null, null));
            }
        } else {
            int value2 = HistoryCardDataType.AWEME.getValue();
            if (numValueOf != null && numValueOf.intValue() == value2) {
                Object objLIZ2 = c831100WcD.LIZ();
                if ((objLIZ2 instanceof Aweme) && (aweme = (Aweme) objLIZ2) != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("id", aweme.getAid());
                    bundle.putString("video_from", "media_history");
                    bundle.putString("refer", "media_history");
                    bundle.putString("sub_tab_type", "recently_watch_history");
                    bundle.putString("previous_page", "homepage_navigation");
                    ArrayList<Aweme> arrayList = HistoryDataTransformer.LIZIZ;
                    if (arrayList != null) {
                        C562600LvD.LIZ = new C410510FwU(arrayList);
                    }
                    IPadCommonServiceDelegate iPadCommonServiceDelegate = IPadCommonServiceDelegate.INSTANCE;
                    if (iPadCommonServiceDelegate.isPad()) {
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://aweme/detail/");
                        smartRouteBuildRoute.withParam(bundle);
                        iPadCommonServiceDelegate.LJIJJLI("aweme://aweme/detail/", smartRouteBuildRoute, null);
                    } else {
                        SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(context, "aweme://aweme/detail/");
                        smartRouteBuildRoute2.withParam(bundle);
                        smartRouteBuildRoute2.withCallback(new C837960WnH("recently_watch_history"));
                        smartRouteBuildRoute2.open();
                    }
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error type:");
                if (c831100WcD != null) {
                    numValueOf2 = Integer.valueOf(c831100WcD.LIZIZ());
                }
                sb.append(numValueOf2);
                ALog.e("HistoryDataTransformer", StringBuilderCache.release(sb));
            }
        }
        ((RecentlyHistoryViewBinder) aLambdaS243S0300000_20.l2).c.invoke(((RecentlyHistoryViewBinder.ViewHolder) aLambdaS243S0300000_20.l1).f);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$24(kotlin.jvm.internal.ALambdaS243S0300000_20 r22, java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 679
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS243S0300000_20.invoke$24(kotlin.jvm.internal.ALambdaS243S0300000_20, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS243S0300000_20(Function0 function0, Function0<Unit> function02, FragmentManager fragmentManager, BottomEpisodePanelV2 bottomEpisodePanelV2) {
        super(1);
        this.$t = bottomEpisodePanelV2;
        this.l0 = function0;
        this.l1 = function02;
        this.l2 = fragmentManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS243S0300000_20(View view, RecentlyHistoryViewBinder.ViewHolder viewHolder, RecentlyHistoryViewBinder recentlyHistoryViewBinder, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.l1 = viewHolder;
        this.l2 = recentlyHistoryViewBinder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS243S0300000_20(ServiceEntrance serviceEntrance, C844350Wxa c844350Wxa, CourseServiceViewHolder courseServiceViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = serviceEntrance;
        this.l1 = c844350Wxa;
        this.l2 = courseServiceViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS243S0300000_20(Ref.ObjectRef objectRef, Ref.ObjectRef<PermissionDialog> objectRef2, FragmentManager fragmentManager, PermissionPanelParams permissionPanelParams) {
        super(1);
        this.$t = permissionPanelParams;
        this.l0 = objectRef;
        this.l1 = objectRef2;
        this.l2 = fragmentManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS243S0300000_20(e eVar, C0XGO c0xgo, e.b bVar, int i) {
        super(1);
        this.$t = i;
        this.l1 = eVar;
        this.l0 = c0xgo;
        this.l2 = bVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS243S0300000_20(InterfaceC852270XOs interfaceC852270XOs, C0XTA c0xta, HomeSideBarEntranceLogicManager homeSideBarEntranceLogicManager, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC852270XOs;
        this.l0 = c0xta;
        this.l2 = homeSideBarEntranceLogicManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS243S0300000_20(SwitchLessonListFragmentPresenter switchLessonListFragmentPresenter, SwitchLessonListFragmentPresenter switchLessonListFragmentPresenter2, Function2<? super FragmentTransaction, ? super View, Unit> function2, View view) {
        super(1);
        this.$t = view;
        this.l2 = switchLessonListFragmentPresenter;
        this.l0 = switchLessonListFragmentPresenter2;
        this.l1 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS243S0300000_20(C0X9Z c0x9z, C0XAQ c0xaq, C0XAI c0xai, int i) {
        super(1);
        this.$t = i;
        this.l2 = c0x9z;
        this.l0 = c0xaq;
        this.l1 = c0xai;
    }
}
