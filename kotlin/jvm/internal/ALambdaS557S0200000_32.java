package kotlin.jvm.internal;

import X.AbstractC1582200rAN;
import X.AbstractC1587520rIx;
import X.AbstractC1588580rKf;
import X.AbstractC1614710s0o;
import X.AbstractC1621970sCW;
import X.AbstractC1622330sD6;
import X.AbstractC1622940sE5;
import X.AbstractC1625090sHY;
import X.AbstractC1649950sve;
import X.AbstractC1941107cE;
import X.C0AE9;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1363505Fe;
import X.C1486650ogG;
import X.C1486800ogV;
import X.C1575360qzL;
import X.C1575450qzU;
import X.C1577110r2A;
import X.C1577630r30;
import X.C1582740rBF;
import X.C1582920rBX;
import X.C1582970rBc;
import X.C1584410rDw;
import X.C1587820rJR;
import X.C1588120rJv;
import X.C1588990rLK;
import X.C1589600rMJ;
import X.C1589640rMN;
import X.C1590860rOL;
import X.C1597820rZZ;
import X.C1606520rnb;
import X.C1607110roY;
import X.C1608970rrY;
import X.C1609270rs2;
import X.C1609280rs3;
import X.C1609330rs8;
import X.C1609340rs9;
import X.C1609360rsB;
import X.C1610470rty;
import X.C1610530ru4;
import X.C1611370rvQ;
import X.C1614770s0u;
import X.C1614890s16;
import X.C1620930sAq;
import X.C1620950sAs;
import X.C1620960sAt;
import X.C1621210sBI;
import X.C1621630sBy;
import X.C1621960sCV;
import X.C1621980sCX;
import X.C1622070sCg;
import X.C1622980sE9;
import X.C1623620sFB;
import X.C1623960sFj;
import X.C1625800sIh;
import X.C1627380sLF;
import X.C1634940sXR;
import X.C1635000sXX;
import X.C1637570sbg;
import X.C1641710siM;
import X.C1641990sio;
import X.C1644670sn8;
import X.C1645650soi;
import X.C1646440spz;
import X.C1646760sqV;
import X.C1649570sv2;
import X.C1674706aM;
import X.C1774606qT;
import X.C17AI;
import X.C17MI;
import X.C17NE;
import X.C17PT;
import X.C1888507Lc;
import X.C1888807Lf;
import X.C1953107eA;
import X.C1963307fo;
import X.C20924216nd;
import X.C20936016pX;
import X.C21155217jn;
import X.C21198317qk;
import X.C21232417wF;
import X.C2140208Jx;
import X.C268590AXu;
import X.C658270Pl8;
import X.C671060QDt;
import X.C774580UJx;
import X.C781420UeH;
import X.C835040WiZ;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1413680mmZ;
import X.InterfaceC1575530qzc;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1585630rFu;
import X.InterfaceC1588880rL9;
import X.InterfaceC1591810rPs;
import X.InterfaceC1595270rVS;
import X.InterfaceC1597590rZC;
import X.InterfaceC1597630rZG;
import X.InterfaceC1621200sBH;
import X.InterfaceC1621600sBv;
import X.InterfaceC1623880sFb;
import X.InterfaceC1623900sFd;
import X.InterfaceC1625470sIA;
import X.InterfaceC1635130sXk;
import X.InterfaceC1639050se4;
import X.InterfaceC1642330sjM;
import X.InterfaceC1644390smg;
import X.InterfaceC1645700son;
import X.InterfaceC1650740swv;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC1721506hu;
import X.InterfaceC20867216eR;
import X.InterfaceC21151817jF;
import Y.ACListenerS66S0101000_32;
import Y.ACallableS115S0200000_20;
import Y.AConsumerS119S0100000_32;
import Y.AFunctionS464S0100000_32;
import Y.ASListenerS3S0101000_32;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.Editable;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.StartNodeInfo;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.data.activityemoji.IActivityEmoji;
import com.bytedance.android.live.base.model.push.LiveCommonPushMessage;
import com.bytedance.android.live.base.model.push.LivePushInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.fresco.FrescoHackExtKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.manager.LivePlatformExpWorkshop;
import com.bytedance.android.live.messagewindow.framework.handler.BottomRightCommonCardHandler;
import com.bytedance.android.live.messagewindow.framework.manager.FloatingBannerManager;
import com.bytedance.android.live.messagewindow.framework.process.card.DetachContainerPs;
import com.bytedance.android.live.messagewindow.framework.process.card.TransitionAnimPs;
import com.bytedance.android.live.profit.privilege.model.ProfitCheckType;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.room.api.messagewindow.anim.CardAnimType;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.model.emoji.BaseEmoji;
import com.bytedance.android.livesdk.arch.strategy.TbDoubleCheckManager;
import com.bytedance.android.livesdk.ceremony.viewmodel.CeremonyViewModel;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarDataManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentCheckManager;
import com.bytedance.android.livesdk.gift.model.GiftPreviewInfo;
import com.bytedance.android.livesdk.gift.model.GiftTrayInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.model.SeriesTrayInfo;
import com.bytedance.android.livesdk.gift.model.TrayPostEffect;
import com.bytedance.android.livesdk.gift.model.TrayPreEffect;
import com.bytedance.android.livesdk.gift.platform.business.config.DiamondConfig;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVIDynamicPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVITabView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview.GiftMVIBuffCardTopView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview.GiftMVICollectionContainerView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview.GiftMVIDIYTopView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowCollectionData;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.NormalGiftCombViewV2;
import com.bytedance.android.livesdk.gift.platform.core.preview.view.UgcGiftPoolAdapter;
import com.bytedance.android.livesdk.gift.platform.core.preview.view.UgcGiftSaleAdapter;
import com.bytedance.android.livesdk.gift.platform.core.preview.viewmodel.PanelOperationState;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftPanelMonitorService;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.interactivity.InteractivityPlatformContext;
import com.bytedance.android.livesdk.interactivity.api.IQuickCommentService;
import com.bytedance.android.livesdk.interactivity.api.PublicScreenContext;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.TextMessageTracer;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.FixedChatInfo;
import com.bytedance.android.livesdk.interactivity.comment.frequentchat.api.FrequentChatApi;
import com.bytedance.android.livesdk.interactivity.comment.frequentchat.presenter.FrequentChatPresenter;
import com.bytedance.android.livesdk.interactivity.comment.mention.MentionSectionController;
import com.bytedance.android.livesdk.interactivity.comment.newinput.LivePortraitInputDialogV3;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputPanelSectionContainer;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputSectionType;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.OGCFixedInputSectionBoard;
import com.bytedance.android.livesdk.interactivity.comment.newinput.provider.Audio2TextSectionController;
import com.bytedance.android.livesdk.interactivity.comment.newinput.provider.AudioSectionController;
import com.bytedance.android.livesdk.interactivity.comment.newinput.provider.DanmakuSectionProvider;
import com.bytedance.android.livesdk.interactivity.comment.newinput.provider.OGCFixedCommentSectionProvider;
import com.bytedance.android.livesdk.interactivity.comment.newinput.view.AudioRecordViewV3;
import com.bytedance.android.livesdk.interactivity.comment.newinput.view.AudioWaveViewV3;
import com.bytedance.android.livesdk.interactivity.pin.business.comment.AutoEllipsesTextView;
import com.bytedance.android.livesdk.interactivity.pin.business.comment.PinCommentPSHighlightView;
import com.bytedance.android.livesdk.interactivity.publicscreen.plugin.InteractivitySharePublicScreenPlugin;
import com.bytedance.android.livesdk.interactivity.publicscreen.plugin.featureplugin.AudioMessagePlayPlugin;
import com.bytedance.android.livesdk.interactivity.publicscreen.plugin.featureplugin.ChatRoomAuthPlugin;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.PSTopContainer;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.common.CommonTrayPSTopView;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.hotmsg.HotMsgPSTopView;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.hotmsg.NewHotMsgPSTopView;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.utils.LikeEggHelper;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.revenue.util.ConstantNullableTransformer;
import com.bytedance.android.livesdk.room.placeholder.widget.TopRightRow4thPlaceHolder;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentSkin;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeController;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.view.RichEditText;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.live.livehostimpl.innerpush.LiveCommonInnerPushView;
import com.ss.android.ugc.aweme.live.livehostimpl.innerpush.LiveCommonInnerPushView$env$1;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.barrage.barrage.AbsBarrage;
import com.ss.ugc.live.barrage.barrage.TextBarrage;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public class ALambdaS557S0200000_32 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(C1582740rBF c1582740rBF, IActivityEmoji iActivityEmoji, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1582740rBF;
        this.l0 = iActivityEmoji;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(C1582740rBF c1582740rBF, BaseEmoji baseEmoji, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1582740rBF;
        this.l0 = baseEmoji;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(C1582920rBX c1582920rBX, LivePortraitInputDialogV3 livePortraitInputDialogV3, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1582920rBX;
        this.l1 = livePortraitInputDialogV3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS557S0200000_32(AbstractC1587520rIx abstractC1587520rIx, AbstractC1587520rIx<?> abstractC1587520rIx2, Ref.ObjectRef<String> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l1 = abstractC1587520rIx;
        this.l0 = abstractC1587520rIx2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(AbstractC1588580rKf abstractC1588580rKf, DataCenter dataCenter, int i) {
        super(0);
        this.$t = i;
        this.l1 = abstractC1588580rKf;
        this.l0 = dataCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(InterfaceC1595270rVS interfaceC1595270rVS, PinCommentPSHighlightView pinCommentPSHighlightView, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1595270rVS;
        this.l1 = pinCommentPSHighlightView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(C1609330rs8 c1609330rs8, C1609270rs2 c1609270rs2, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1609330rs8;
        this.l1 = c1609270rs2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(C1609340rs9 c1609340rs9, C1608970rrY c1608970rrY, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1609340rs9;
        this.l1 = c1608970rrY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(C1609360rsB c1609360rsB, C1609280rs3 c1609280rs3, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1609360rsB;
        this.l1 = c1609280rs3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(C1610530ru4 c1610530ru4, C268590AXu c268590AXu, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1610530ru4;
        this.l0 = c268590AXu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(C1614890s16 c1614890s16, AbstractC1614710s0o abstractC1614710s0o, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1614890s16;
        this.l0 = abstractC1614710s0o;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(InterfaceC1621200sBH interfaceC1621200sBH, C1620960sAt c1620960sAt, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1621200sBH;
        this.l1 = c1620960sAt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(AbstractC1621970sCW abstractC1621970sCW, C1622070sCg c1622070sCg, int i) {
        super(0);
        this.$t = i;
        this.l0 = abstractC1621970sCW;
        this.l1 = c1622070sCg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(AbstractC1622330sD6 abstractC1622330sD6, TbDoubleCheckManager tbDoubleCheckManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = abstractC1622330sD6;
        this.l1 = tbDoubleCheckManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(InterfaceC1625470sIA interfaceC1625470sIA, C1625800sIh c1625800sIh, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1625470sIA;
        this.l1 = c1625800sIh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS557S0200000_32(InterfaceC1650740swv interfaceC1650740swv, InterfaceC1650740swv<?> interfaceC1650740swv2, AbstractC1649950sve abstractC1649950sve) {
        super(0);
        this.$t = abstractC1649950sve;
        this.l0 = interfaceC1650740swv;
        this.l1 = interfaceC1650740swv2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(Context context, C835040WiZ c835040WiZ, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = c835040WiZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(Context context, C1610530ru4 c1610530ru4, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = c1610530ru4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(Context context, MiddlewareRoomContext middlewareRoomContext, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = middlewareRoomContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(Context context, DataCenter dataCenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = dataCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(View view, C1590860rOL c1590860rOL, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = c1590860rOL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(View view, OGCFixedCommentSectionProvider oGCFixedCommentSectionProvider, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = oGCFixedCommentSectionProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(FrameLayout frameLayout, DanmakuSectionProvider danmakuSectionProvider, int i) {
        super(0);
        this.$t = i;
        this.l0 = frameLayout;
        this.l1 = danmakuSectionProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(DetachContainerPs detachContainerPs, C1625800sIh c1625800sIh, int i) {
        super(0);
        this.$t = i;
        this.l1 = detachContainerPs;
        this.l0 = c1625800sIh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(TransitionAnimPs transitionAnimPs, AbstractC1625090sHY abstractC1625090sHY, int i) {
        super(0);
        this.$t = i;
        this.l1 = transitionAnimPs;
        this.l0 = abstractC1625090sHY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(RoomContext roomContext, DataCenter dataCenter, int i) {
        super(0);
        this.$t = i;
        this.l1 = roomContext;
        this.l0 = dataCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(NewToolbarDataManager newToolbarDataManager, C1888507Lc c1888507Lc, int i) {
        super(0);
        this.$t = i;
        this.l1 = newToolbarDataManager;
        this.l0 = c1888507Lc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS557S0200000_32(GiftMVIDynamicPanel giftMVIDynamicPanel, GiftMVIDynamicPanel giftMVIDynamicPanel2, Map<String, ? extends Object> map) {
        super(0);
        this.$t = map;
        this.l1 = giftMVIDynamicPanel;
        this.l0 = giftMVIDynamicPanel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(GiftMVITabView giftMVITabView, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = giftMVITabView;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(GiftMVIBuffCardTopView giftMVIBuffCardTopView, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = giftMVIBuffCardTopView;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(GiftMVICollectionContainerView giftMVICollectionContainerView, ShowCollectionData showCollectionData, int i) {
        super(0);
        this.$t = i;
        this.l1 = giftMVICollectionContainerView;
        this.l0 = showCollectionData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(GiftMVIDIYTopView giftMVIDIYTopView, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = giftMVIDIYTopView;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(UgcGiftPoolAdapter ugcGiftPoolAdapter, UgcGiftPoolAdapter.InteractGiftViewHolder interactGiftViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = ugcGiftPoolAdapter;
        this.l1 = interactGiftViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(UgcGiftSaleAdapter ugcGiftSaleAdapter, UgcGiftSaleAdapter.InteractGiftViewHolder interactGiftViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = ugcGiftSaleAdapter;
        this.l1 = interactGiftViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(InteractivityPlatformContext interactivityPlatformContext, DataCenter dataCenter, int i) {
        super(0);
        this.$t = i;
        this.l1 = interactivityPlatformContext;
        this.l0 = dataCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS557S0200000_32(MentionSectionController mentionSectionController, MentionSectionController mentionSectionController2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = mentionSectionController;
        this.l0 = mentionSectionController2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(Audio2TextSectionController audio2TextSectionController, AbstractC1582200rAN abstractC1582200rAN, int i) {
        super(0);
        this.$t = i;
        this.l1 = audio2TextSectionController;
        this.l0 = abstractC1582200rAN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(AudioSectionController audioSectionController, AbstractC1582200rAN abstractC1582200rAN, int i) {
        super(0);
        this.$t = i;
        this.l1 = audioSectionController;
        this.l0 = abstractC1582200rAN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(PSTopContainer pSTopContainer, InterfaceC1597630rZG interfaceC1597630rZG, int i) {
        super(0);
        this.$t = i;
        this.l1 = pSTopContainer;
        this.l0 = interfaceC1597630rZG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(CommonTrayPSTopView commonTrayPSTopView, InterfaceC1597590rZC interfaceC1597590rZC, int i) {
        super(0);
        this.$t = i;
        this.l1 = commonTrayPSTopView;
        this.l0 = interfaceC1597590rZC;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(HotMsgPSTopView hotMsgPSTopView, InterfaceC1597590rZC interfaceC1597590rZC, int i) {
        super(0);
        this.$t = i;
        this.l1 = hotMsgPSTopView;
        this.l0 = interfaceC1597590rZC;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(NewHotMsgPSTopView newHotMsgPSTopView, InterfaceC1597590rZC interfaceC1597590rZC, int i) {
        super(0);
        this.$t = i;
        this.l1 = newHotMsgPSTopView;
        this.l0 = interfaceC1597590rZC;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(TopRightRow4thPlaceHolder topRightRow4thPlaceHolder, InterfaceC1721506hu interfaceC1721506hu, int i) {
        super(0);
        this.$t = i;
        this.l1 = topRightRow4thPlaceHolder;
        this.l0 = interfaceC1721506hu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(RichEditText richEditText, SpannableString spannableString, int i) {
        super(0);
        this.$t = i;
        this.l1 = richEditText;
        this.l0 = spannableString;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(RichEditText richEditText, Ref.IntRef intRef, int i) {
        super(0);
        this.$t = i;
        this.l1 = richEditText;
        this.l0 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(LiveCommonInnerPushView$env$1 liveCommonInnerPushView$env$1, LiveCommonInnerPushView liveCommonInnerPushView, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveCommonInnerPushView$env$1;
        this.l1 = liveCommonInnerPushView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(TextBarrage textBarrage, C1607110roY c1607110roY, int i) {
        super(0);
        this.$t = i;
        this.l1 = textBarrage;
        this.l0 = c1607110roY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS557S0200000_32(ObservableEmitter observableEmitter, ObservableEmitter<AbstractC1622940sE5> observableEmitter2, ToolbarMatchInterface toolbarMatchInterface) {
        super(0);
        this.$t = toolbarMatchInterface;
        this.l1 = observableEmitter;
        this.l0 = observableEmitter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS557S0200000_32(ArrayList arrayList, ArrayList<C1888507Lc> arrayList2, NewToolbarDataManager newToolbarDataManager) {
        super(0);
        this.$t = newToolbarDataManager;
        this.l0 = arrayList;
        this.l1 = arrayList2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS557S0200000_32(List list, List<C1888507Lc> list2, NewToolbarDataManager newToolbarDataManager) {
        super(0);
        this.$t = newToolbarDataManager;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS557S0200000_32(Function0 function0, Function0<? extends U> function02, ConstantNullableTransformer<T, U> constantNullableTransformer) {
        super(0);
        this.$t = constantNullableTransformer;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS557S0200000_32(Ref.ObjectRef objectRef, Ref.ObjectRef<FragmentActivity> objectRef2, C21155217jn c21155217jn) {
        super(0);
        this.$t = c21155217jn;
        this.l0 = objectRef;
        this.l1 = objectRef2;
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
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            case 50:
                return invoke$50(this);
            case 51:
                return invoke$51(this);
            case 52:
                return invoke$52(this);
            case 53:
                return invoke$53(this);
            case 54:
                return invoke$54(this);
            case 55:
                return invoke$55(this);
            case 56:
                return invoke$56(this);
            case 57:
                return invoke$57(this);
            case 58:
                return invoke$58(this);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this);
            case 60:
                return invoke$60(this);
            case 61:
                return invoke$61(this);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this);
            case 64:
                return invoke$64(this);
            case 65:
                return invoke$65(this);
            case 66:
                return invoke$66(this);
            case 67:
                return invoke$67(this);
            case 68:
                return invoke$68(this);
            case 69:
                return invoke$69(this);
            case 70:
                return invoke$70(this);
            case 71:
                return invoke$71(this);
            case 72:
                return invoke$72(this);
            case 73:
                return invoke$73(this);
            case 74:
                return invoke$74(this);
            case 75:
                return invoke$75(this);
            case 76:
                return invoke$76(this);
            case 77:
                return invoke$77(this);
            case 78:
                return invoke$78(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        return new FloatingBannerManager((Context) aLambdaS557S0200000_32.l0, (DataCenter) aLambdaS557S0200000_32.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        return new C1627380sLF((Context) aLambdaS557S0200000_32.l0, (MiddlewareRoomContext) aLambdaS557S0200000_32.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        return new CeremonyViewModel((RoomContext) aLambdaS557S0200000_32.l1, (DataCenter) aLambdaS557S0200000_32.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        ((InterfaceC1650740swv) aLambdaS557S0200000_32.l0).LIZ((AbstractC1649950sve) aLambdaS557S0200000_32.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        final Audio2TextSectionController audio2TextSectionController = (Audio2TextSectionController) aLambdaS557S0200000_32.l1;
        final AbstractC1582200rAN abstractC1582200rAN = (AbstractC1582200rAN) aLambdaS557S0200000_32.l0;
        return new Runnable() { // from class: X.0rDi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Audio2TextSectionController audio2TextSectionController2 = audio2TextSectionController;
                if (audio2TextSectionController2.d != null) {
                    AbstractC1582200rAN abstractC1582200rAN2 = abstractC1582200rAN;
                    C1618310s6c c1618310s6c = audio2TextSectionController2.h;
                    if (c1618310s6c != null) {
                        c1618310s6c.startAsrAudio();
                        C1487450ohY.LIZ.LJI();
                        DataCenter dataCenterLJJIJLIJ = abstractC1582200rAN2.LJJIJLIJ();
                        if (dataCenterLJJIJLIJ != null) {
                            dataCenterLJJIJLIJ.lambda$put$1("data_room_comment_is_audio_recording", Boolean.TRUE);
                        }
                        MainThreadPostUtils.LIZJ((Runnable) audio2TextSectionController2.l.getValue(), audio2TextSectionController2.g.intValue() * 1000);
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        final AudioSectionController audioSectionController = (AudioSectionController) aLambdaS557S0200000_32.l1;
        final AbstractC1582200rAN abstractC1582200rAN = (AbstractC1582200rAN) aLambdaS557S0200000_32.l0;
        return new Runnable() { // from class: X.0rDj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                int i;
                AudioSectionController audioSectionController2 = audioSectionController;
                audioSectionController2.h = true;
                AudioRecordViewV3 audioRecordViewV3 = audioSectionController2.f;
                if (audioRecordViewV3 != null) {
                    AbstractC1582200rAN abstractC1582200rAN2 = abstractC1582200rAN;
                    C1618310s6c c1618310s6c = audioSectionController2.k;
                    if (c1618310s6c != null) {
                        c1618310s6c.startRecordAudio();
                    }
                    C1487450ohY.LIZ.LJI();
                    UtilityKotlinExtentionsKt.LJIL(audioRecordViewV3);
                    if (audioSectionController2.g) {
                        i = 3;
                    } else {
                        i = 1;
                    }
                    audioRecordViewV3.b.setAlpha(0.0f);
                    audioRecordViewV3.d.setAlpha(0.0f);
                    audioRecordViewV3.e.setAlpha(0.0f);
                    char c = 0;
                    audioRecordViewV3.h = false;
                    audioRecordViewV3.g = i;
                    AudioWaveViewV3 audioWaveViewV3 = audioRecordViewV3.c;
                    audioWaveViewV3.l = false;
                    Iterator<ValueAnimator> it = audioWaveViewV3.b.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        ValueAnimator next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        ValueAnimator valueAnimator = next;
                        int viewAnimatorHeight = audioWaveViewV3.getViewAnimatorHeight();
                        int[] iArr = new int[2];
                        iArr[c] = audioWaveViewV3.f;
                        iArr[1] = viewAnimatorHeight;
                        valueAnimator.setIntValues(iArr);
                        valueAnimator.setDuration((audioWaveViewV3.k * viewAnimatorHeight) / audioWaveViewV3.e);
                        valueAnimator.start();
                        c = 0;
                    }
                    if (i == 3) {
                        audioRecordViewV3.b.setAlpha(0.0f);
                        audioRecordViewV3.d.setAlpha(1.0f);
                        audioRecordViewV3.e.setAlpha(0.0f);
                    } else {
                        audioRecordViewV3.b.setAlpha(1.0f);
                        audioRecordViewV3.d.setAlpha(0.0f);
                        audioRecordViewV3.e.setAlpha(0.0f);
                    }
                    MainThreadPostUtils.LIZLLL((Runnable) audioSectionController2.f6610m.getValue());
                    MainThreadPostUtils.LIZJ((Runnable) audioSectionController2.f6610m.getValue(), (new SettingKey<Integer>() { // from class: X.0rDm
                    }.getValue().intValue() - 4) * 1000);
                    DataCenter dataCenterLJJIJLIJ = abstractC1582200rAN2.LJJIJLIJ();
                    if (dataCenterLJJIJLIJ != null) {
                        dataCenterLJJIJLIJ.lambda$put$1("data_room_comment_is_audio_recording", Boolean.TRUE);
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        ((PSTopContainer) aLambdaS557S0200000_32.l1).LIZJ = (InterfaceC1597630rZG) aLambdaS557S0200000_32.l0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        ((PSTopContainer) aLambdaS557S0200000_32.l1).LJIIZILJ((InterfaceC1597630rZG) aLambdaS557S0200000_32.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        ((TopRightRow4thPlaceHolder) aLambdaS557S0200000_32.l1).requestDismiss((InterfaceC1721506hu) aLambdaS557S0200000_32.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        C1606520rnb<C1620930sAq> c1606520rnb = ((LivePlatformExpWorkshop) aLambdaS557S0200000_32.l1).LIZ.wP().LIZ;
        if ((c1606520rnb instanceof C1606520rnb) && c1606520rnb != null) {
            c1606520rnb.LIZJ((C1620930sAq) aLambdaS557S0200000_32.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        ((ObservableEmitter) aLambdaS557S0200000_32.l1).onNext(C1622980sE9.LIZIZ);
        if (((ToolbarMatchInterface) aLambdaS557S0200000_32.l0).LIZLLL()) {
            ((ObservableEmitter) aLambdaS557S0200000_32.l1).onComplete();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        ((C1614890s16) aLambdaS557S0200000_32.l1).Ah((C1614770s0u) ((AbstractC1614710s0o) aLambdaS557S0200000_32.l0), false, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        UtilityKotlinExtentionsKt.LJIJI((View) aLambdaS557S0200000_32.l0);
        ((C1590860rOL) aLambdaS557S0200000_32.l1).LIZJ.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        IService service = ServiceManager.getService(IRechargeService.class);
        Intrinsics.checkNotNull(service);
        ((IRechargeService) service).showRechargeDialogFragment((Context) ((Ref.ObjectRef) aLambdaS557S0200000_32.l0).element, (C21155217jn) aLambdaS557S0200000_32.l1, (InterfaceC21151817jF) null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        return ((IQuickCommentService) ServiceManager.LJIIJ(IQuickCommentService.class)).getQuickCommentService((InteractivityPlatformContext) aLambdaS557S0200000_32.l1, (DataCenter) aLambdaS557S0200000_32.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        InterfaceC1625470sIA interfaceC1625470sIA = (InterfaceC1625470sIA) aLambdaS557S0200000_32.l0;
        if (interfaceC1625470sIA != null) {
            interfaceC1625470sIA.Pb1(new ALambdaS916S0100000_32((C1625800sIh) aLambdaS557S0200000_32.l1, 51));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        ((MentionSectionController) aLambdaS557S0200000_32.l1).c.setAlpha(0.0f);
        MentionSectionController mentionSectionController = (MentionSectionController) aLambdaS557S0200000_32.l1;
        mentionSectionController.g = 0.0f;
        UtilityKotlinExtentionsKt.LJIJI(mentionSectionController.c);
        ((Function0) aLambdaS557S0200000_32.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        ((FrameLayout) aLambdaS557S0200000_32.l0).setAlpha(1.0f);
        DanmakuSectionProvider danmakuSectionProvider = (DanmakuSectionProvider) aLambdaS557S0200000_32.l1;
        danmakuSectionProvider.LJIIIZ = danmakuSectionProvider.LJIIIIZZ;
        AbstractC1582200rAN abstractC1582200rAN = danmakuSectionProvider.LIZIZ;
        if (abstractC1582200rAN != null) {
            abstractC1582200rAN.LJJLIIIJLJLI();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        ((FrameLayout) aLambdaS557S0200000_32.l0).setAlpha(1.0f);
        DanmakuSectionProvider danmakuSectionProvider = (DanmakuSectionProvider) aLambdaS557S0200000_32.l1;
        danmakuSectionProvider.LJIIIZ = danmakuSectionProvider.LJIIIIZZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        AbstractC1582200rAN abstractC1582200rAN = ((C1582740rBF) aLambdaS557S0200000_32.l1).c;
        abstractC1582200rAN.LIZIZ((BaseEmoji) aLambdaS557S0200000_32.l0, "quick", abstractC1582200rAN.LJIIIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        ImageView imageView = ((C1609340rs9) aLambdaS557S0200000_32.l0).LJI;
        if (imageView != null) {
            if (((C1608970rrY) aLambdaS557S0200000_32.l1).b) {
                imageView.setLayerType(2, null);
            }
            imageView.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        ((CommonTrayPSTopView) aLambdaS557S0200000_32.l1).LJIILL("combo finish");
        ((CommonTrayPSTopView) aLambdaS557S0200000_32.l1).LJIILLIIL((InterfaceC1597590rZC) aLambdaS557S0200000_32.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        ((CommonTrayPSTopView) aLambdaS557S0200000_32.l1).LJIILL("exitAnim end");
        ((InterfaceC1597590rZC) aLambdaS557S0200000_32.l0).LJ((CommonTrayPSTopView) aLambdaS557S0200000_32.l1);
        return Unit.INSTANCE;
    }

    public static final Object invoke$71(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        Object objInvoke = ((Function0) aLambdaS557S0200000_32.l0).invoke();
        if (objInvoke != null) {
            return ((ConstantNullableTransformer) aLambdaS557S0200000_32.l1).LIZLLL.invoke(objInvoke);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        Editable text = ((RichEditText) aLambdaS557S0200000_32.l1).getText();
        if (text != null) {
            int i = ((Ref.IntRef) aLambdaS557S0200000_32.l0).element;
            text.delete(i - 1, i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        Editable text = ((RichEditText) aLambdaS557S0200000_32.l1).getText();
        if (text != null) {
            text.insert(((RichEditText) aLambdaS557S0200000_32.l1).getSelectionStart(), (SpannableString) aLambdaS557S0200000_32.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        Editable text = ((RichEditText) aLambdaS557S0200000_32.l1).getText();
        if (text != null) {
            text.insert(((RichEditText) aLambdaS557S0200000_32.l1).getSelectionStart(), (SpannableString) aLambdaS557S0200000_32.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        Editable text = ((RichEditText) aLambdaS557S0200000_32.l1).getText();
        if (text != null) {
            text.insert(((RichEditText) aLambdaS557S0200000_32.l1).getSelectionStart(), (SpannableString) aLambdaS557S0200000_32.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0sBt] */
    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        final LivePushInfo livePushInfo = ((LiveCommonInnerPushView$env$1) aLambdaS557S0200000_32.l0).LIZ;
        final LiveCommonInnerPushView liveCommonInnerPushView = (LiveCommonInnerPushView) aLambdaS557S0200000_32.l1;
        final ?? r0 = new InterfaceC1621600sBv() { // from class: X.0sBt
            @Override // X.InterfaceC1621600sBv
            public final void LIZ() {
                liveCommonInnerPushView.getIPushView().S();
            }
        };
        return new LivePushInfo.Controller(livePushInfo, liveCommonInnerPushView, r0) { // from class: X.1CqC
            public final LivePushInfo LIZ;
            public final BaseBannerView LIZIZ;
            public final InterfaceC1621600sBv LIZJ;

            @Override // com.bytedance.android.live.base.model.push.LivePushInfo.Controller
            public final void LIZ() {
                this.LIZIZ.resetWindowTimer();
            }

            @Override // com.bytedance.android.live.base.model.push.LivePushInfo.Controller
            public final void cancelActionCountdown() {
                this.LIZJ.LIZ();
            }

            @Override // com.bytedance.android.live.base.model.push.LivePushInfo.Controller
            public final void LIZJ() throws JSONException {
                String str;
                LiveCommonPushMessage msg;
                LivePushInfo livePushInfo2 = this.LIZ;
                if (livePushInfo2 != null && (msg = livePushInfo2.getMsg()) != null) {
                    str = msg.j;
                } else {
                    str = null;
                }
                Activity currentActivity = ApplicationHolder.getCurrentActivity();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("common innerpush open scheme : ");
                sb.append(str);
                C1EWF.LIZIZ(4, "LiveCommonInnerPushView", StringBuilderCache.release(sb));
                if (str != null && str.length() > 0 && currentActivity != null && !currentActivity.isFinishing()) {
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    StartNodeInfo startNodeInfo = new StartNodeInfo();
                    startNodeInfo.setType("inner_push");
                    startNodeInfo.getExtraInfo().putOpt("schema", str);
                    btmSDK.externalEvoke(startNodeInfo);
                    C18B4.LIZJ(currentActivity, null, str);
                }
            }

            @Override // com.bytedance.android.live.base.model.push.LivePushInfo.Controller
            public final void LIZIZ(boolean z, boolean z2, Function0<Unit> function0) {
                this.LIZIZ.dismiss(z, z2, function0);
            }

            {
                Intrinsics.checkNotNullParameter(livePushInfo, "pushInfo");
                Intrinsics.checkNotNullParameter(liveCommonInnerPushView, "proxy");
                Intrinsics.checkNotNullParameter(r0, "cb");
                this.LIZ = livePushInfo;
                this.LIZIZ = liveCommonInnerPushView;
                this.LIZJ = r0;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        IToolbarComponentSkin iToolbarComponentSkin;
        ArrayList arrayList = (ArrayList) aLambdaS557S0200000_32.l0;
        NewToolbarDataManager newToolbarDataManager = (NewToolbarDataManager) aLambdaS557S0200000_32.l1;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1888507Lc c1888507Lc = (C1888507Lc) it.next();
            Map<Integer, ? extends IToolbarComponentSkin> map = newToolbarDataManager.LJFF;
            if (map != null) {
                iToolbarComponentSkin = map.get(Integer.valueOf(c1888507Lc.LIZ));
            } else {
                iToolbarComponentSkin = null;
            }
            c1888507Lc.LJII = iToolbarComponentSkin;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        IToolbarComponentSkin iToolbarComponentSkin;
        NewToolbarDataManager newToolbarDataManager = (NewToolbarDataManager) aLambdaS557S0200000_32.l1;
        C1888507Lc c1888507Lc = (C1888507Lc) aLambdaS557S0200000_32.l0;
        Map<Integer, ? extends IToolbarComponentSkin> map = newToolbarDataManager.LJFF;
        if (map != null && (iToolbarComponentSkin = map.get(Integer.valueOf(c1888507Lc.LIZ))) != null) {
            c1888507Lc.LJII = iToolbarComponentSkin;
            Boolean isPortrait = newToolbarDataManager.LIZJ;
            Intrinsics.checkNotNullExpressionValue(isPortrait, "isPortrait");
            c1888507Lc.LJIIIIZZ = C1888807Lf.LIZ(isPortrait.booleanValue(), iToolbarComponentSkin);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        HashMap mapLIZ;
        List<C1888507Lc> list = (List) aLambdaS557S0200000_32.l0;
        NewToolbarDataManager newToolbarDataManager = (NewToolbarDataManager) aLambdaS557S0200000_32.l1;
        for (C1888507Lc c1888507Lc : list) {
            Boolean bool = newToolbarDataManager.LIZJ;
            Intrinsics.checkNotNullExpressionValue(bool, "access$isPortrait$p(...)");
            boolean zBooleanValue = bool.booleanValue();
            IToolbarComponentSkin iToolbarComponentSkin = c1888507Lc.LJII;
            if (iToolbarComponentSkin == null) {
                mapLIZ = null;
            } else {
                mapLIZ = C1888807Lf.LIZ(zBooleanValue, iToolbarComponentSkin);
            }
            c1888507Lc.LJIIIIZZ = mapLIZ;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        ToolbarComponentCheckManager.LIZLLL.put(((NewToolbarButtonConstants) aLambdaS557S0200000_32.l1).getId(), (ToolbarComponentCheckInterface) aLambdaS557S0200000_32.l0);
        Lazy lazy = ToolbarComponentCheckManager.LIZ;
        Runnable runnableRemove = ToolbarComponentCheckManager.LJ.remove((NewToolbarButtonConstants) aLambdaS557S0200000_32.l1);
        if (runnableRemove != null) {
            runnableRemove.run();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        InterfaceC1621200sBH interfaceC1621200sBH = (InterfaceC1621200sBH) aLambdaS557S0200000_32.l0;
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119666);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        ((C1620960sAt) aLambdaS557S0200000_32.l1).getClass();
        return new C1621210sBI(interfaceC1621200sBH, strLJJIII, false, C1620960sAt.LIZ(), (Boolean) C1620950sAs.LJII.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        InterfaceC1621200sBH interfaceC1621200sBH = (InterfaceC1621200sBH) aLambdaS557S0200000_32.l0;
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119667);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        ((C1620960sAt) aLambdaS557S0200000_32.l1).getClass();
        return new C1621210sBI(interfaceC1621200sBH, strLJJIII, false, C1620960sAt.LIZIZ(), (Boolean) C1620950sAs.LJFF.c);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((GiftMVITabView) aLambdaS557S0200000_32.l1).LJIIZILJ(), R.id.zu6);
        Context context = (Context) aLambdaS557S0200000_32.l0;
        GiftMVITabView giftMVITabView = (GiftMVITabView) aLambdaS557S0200000_32.l1;
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        recyclerView.addOnScrollListener(new ASListenerS3S0101000_32(giftMVITabView, 0));
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.height = -1;
            marginLayoutParams.bottomMargin = 0;
        }
        return recyclerView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        final RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((GiftMVIBuffCardTopView) aLambdaS557S0200000_32.l1).LJIIZILJ(), R.id.jy4);
        recyclerView.setLayoutManager(new LinearLayoutManager((Context) aLambdaS557S0200000_32.l0, 0, false));
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0O3T
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childLayoutPosition = parent.getChildLayoutPosition(view);
                if (childLayoutPosition == 0) {
                    outRect.left = C1641050shI.LIZIZ(12);
                } else {
                    outRect.left = C1641050shI.LIZIZ(8);
                }
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                if (adapter != null && childLayoutPosition == adapter.getItemCount() - 1) {
                    outRect.right = C1641050shI.LIZIZ(12);
                }
            }
        });
        return recyclerView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        final RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((GiftMVIDIYTopView) aLambdaS557S0200000_32.l1).LJIIZILJ(), R.id.jzi);
        recyclerView.setLayoutManager(new LinearLayoutManager((Context) aLambdaS557S0200000_32.l0, 0, false));
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0O3U
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                int itemCount;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childLayoutPosition = parent.getChildLayoutPosition(view);
                if (childLayoutPosition == 0) {
                    outRect.left = C1641050shI.LIZIZ(12);
                } else {
                    outRect.left = C1641050shI.LIZIZ(8);
                }
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                if (adapter != null) {
                    itemCount = adapter.getItemCount();
                } else {
                    itemCount = 0;
                }
                if (childLayoutPosition == itemCount) {
                    outRect.right = C1641050shI.LIZIZ(12);
                }
            }
        });
        return recyclerView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        Disposable disposable = ((NormalGiftCombViewV2) aLambdaS557S0200000_32.l1).F;
        if (disposable != null) {
            disposable.dispose();
        }
        ((NormalGiftCombViewV2) aLambdaS557S0200000_32.l1).LJJIJIIJIL(((SeriesTrayInfo) aLambdaS557S0200000_32.l0).getDuration() - CameraPositionSearchWaitTime.DEFAULT);
        View viewLJIILJJIL = ((NormalGiftCombViewV2) aLambdaS557S0200000_32.l1).LJIILJJIL(R.id.gqq);
        if (viewLJIILJJIL != null) {
            viewLJIILJJIL.setAlpha(0.1f);
        }
        ((NormalGiftCombViewV2) aLambdaS557S0200000_32.l1).LJJIJLIJ(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        DetachContainerPs detachContainerPs = (DetachContainerPs) aLambdaS557S0200000_32.l1;
        C1625800sIh c1625800sIh = (C1625800sIh) aLambdaS557S0200000_32.l0;
        detachContainerPs.getClass();
        AbstractC1625090sHY abstractC1625090sHY = c1625800sIh.LIZIZ;
        InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFbNi = c1625800sIh.LIZ.Ni(abstractC1625090sHY.getPosition());
        if (interfaceC1623880sFbNi != null) {
            interfaceC1623880sFbNi.LLJILJIL(abstractC1625090sHY);
        }
        ((DetachContainerPs) aLambdaS557S0200000_32.l1).LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        UgcGiftSaleAdapter ugcGiftSaleAdapter = (UgcGiftSaleAdapter) aLambdaS557S0200000_32.l0;
        int adapterPosition = ((UgcGiftSaleAdapter.InteractGiftViewHolder) aLambdaS557S0200000_32.l1).getAdapterPosition();
        C21232417wF c21232417wF = (C21232417wF) CollectionsKt___CollectionsKt.getOrNull(ugcGiftSaleAdapter.d, adapterPosition);
        if (c21232417wF != null) {
            ugcGiftSaleAdapter.e.remove(Long.valueOf(c21232417wF.LIZ));
            C1641990sio.LIZ(adapterPosition, ugcGiftSaleAdapter.e.size(), ugcGiftSaleAdapter.d);
        }
        C21198317qk.LIZIZ(C1621630sBy.LJJIII(R.string.__res_0x7f119b48), 0);
        ugcGiftSaleAdapter.notifyDataSetChanged();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        boolean z;
        View view;
        C1582970rBc c1582970rBc = ((C1582920rBX) aLambdaS557S0200000_32.l0).LIZIZ;
        if (c1582970rBc != null && (view = c1582970rBc.a) != null && view.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        InputPanelSectionContainer inputPanelSectionContainer = ((LivePortraitInputDialogV3) aLambdaS557S0200000_32.l1).wordAssociateSectionContainer;
        if (inputPanelSectionContainer != null) {
            InputPanelSectionContainer.LJ(inputPanelSectionContainer, InputSectionType.WORD_ASSOCIATE, null, z, 2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        ((FrameLayout) aLambdaS557S0200000_32.l0).setAlpha(0.0f);
        ((DanmakuSectionProvider) aLambdaS557S0200000_32.l1).LJIIIZ = 0.0f;
        UtilityKotlinExtentionsKt.LJIL((FrameLayout) aLambdaS557S0200000_32.l0);
        AbstractC1582200rAN abstractC1582200rAN = ((DanmakuSectionProvider) aLambdaS557S0200000_32.l1).LIZIZ;
        if (abstractC1582200rAN != null) {
            abstractC1582200rAN.LJJLIIIJLJLI();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        String str;
        C1575360qzL c1575360qzL;
        ((C1582740rBF) aLambdaS557S0200000_32.l1).c.LJIIL((IActivityEmoji) aLambdaS557S0200000_32.l0);
        C1575450qzU c1575450qzULJJJI = ((C1582740rBF) aLambdaS557S0200000_32.l1).c.LJJJI();
        if (c1575450qzULJJJI != null && (c1575360qzL = c1575450qzULJJJI.LJI) != null && c1575360qzL.LJIILL) {
            str = "live_emoji";
        } else {
            str = "comment_keyboard_emoji";
        }
        C1577110r2A.LIZJ((IActivityEmoji) aLambdaS557S0200000_32.l0, str, "quick");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        String str;
        InterfaceC1702406ep<InterfaceC1575530qzc> interfaceC1702406epDr;
        InterfaceC1575530qzc value;
        FixedChatInfo fixedChatInfoBZ;
        OGCFixedInputSectionBoard oGCFixedInputSectionBoard = (OGCFixedInputSectionBoard) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS557S0200000_32.l0, R.id.is__res_0x7f0a3c8c);
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(((OGCFixedCommentSectionProvider) aLambdaS557S0200000_32.l1).LIZ, null);
        if (interfaceC1583400rCJLIZ != null && (interfaceC1702406epDr = interfaceC1583400rCJLIZ.Dr()) != null && (value = interfaceC1702406epDr.getValue()) != null && (fixedChatInfoBZ = value.BZ()) != null) {
            str = fixedChatInfoBZ.c;
        } else {
            str = null;
        }
        oGCFixedInputSectionBoard.setTitleColor(str);
        return oGCFixedInputSectionBoard;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        AbstractC1625090sHY abstractC1625090sHY;
        CardAnimType animType;
        if (((TransitionAnimPs) aLambdaS557S0200000_32.l1).LJ) {
            abstractC1625090sHY = (AbstractC1625090sHY) aLambdaS557S0200000_32.l0;
            animType = CardAnimType.ENTER;
        } else {
            abstractC1625090sHY = (AbstractC1625090sHY) aLambdaS557S0200000_32.l0;
            animType = CardAnimType.EXIT;
        }
        abstractC1625090sHY.getClass();
        Intrinsics.checkNotNullParameter(animType, "animType");
        abstractC1625090sHY.d.LJIIL(animType);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        ImageView imageView = ((C1609340rs9) aLambdaS557S0200000_32.l0).LJI;
        if (imageView != null) {
            C1608970rrY c1608970rrY = (C1608970rrY) aLambdaS557S0200000_32.l1;
            if (c1608970rrY.b) {
                imageView.setLayerType(0, null);
            }
            if (!c1608970rrY.c.release(imageView)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c1608970rrY, imageView);
            }
        }
        ((LinkedList) ((C1608970rrY) aLambdaS557S0200000_32.l1).a).remove((C1609340rs9) aLambdaS557S0200000_32.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        ImageView imageView = ((C1609360rsB) aLambdaS557S0200000_32.l0).LIZLLL;
        if (imageView != null && !((C1609280rs3) aLambdaS557S0200000_32.l1).b.release(imageView)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((C1609280rs3) aLambdaS557S0200000_32.l1, imageView);
        }
        ((C1609280rs3) aLambdaS557S0200000_32.l1).a.remove((C1609360rsB) aLambdaS557S0200000_32.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        ImageView imageView = ((C1609330rs8) aLambdaS557S0200000_32.l0).LJ;
        if (imageView != null && !((C1609270rs2) aLambdaS557S0200000_32.l1).b.release(imageView)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((C1609270rs2) aLambdaS557S0200000_32.l1, imageView);
        }
        ((C1609270rs2) aLambdaS557S0200000_32.l1).a.remove((C1609330rs8) aLambdaS557S0200000_32.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        AbstractC1625090sHY abstractC1625090sHY;
        CardAnimType animType;
        if (((TransitionAnimPs) aLambdaS557S0200000_32.l1).LJ) {
            abstractC1625090sHY = (AbstractC1625090sHY) aLambdaS557S0200000_32.l0;
            animType = CardAnimType.ENTER;
        } else {
            abstractC1625090sHY = (AbstractC1625090sHY) aLambdaS557S0200000_32.l0;
            animType = CardAnimType.EXIT;
        }
        abstractC1625090sHY.getClass();
        Intrinsics.checkNotNullParameter(animType, "animType");
        abstractC1625090sHY.d.LIZLLL(animType);
        ((TransitionAnimPs) aLambdaS557S0200000_32.l1).LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        if (!((HotMsgPSTopView) aLambdaS557S0200000_32.l1).LJIIZILJ) {
            InterfaceC1591810rPs roomContext = ((InterfaceC1597590rZC) aLambdaS557S0200000_32.l0).getRoomContext();
            if (roomContext != null) {
                roomContext.Rb(Boolean.FALSE);
            }
            UtilityKotlinExtentionsKt.LJIJI(((HotMsgPSTopView) aLambdaS557S0200000_32.l1).LJIILIIL);
            ((HotMsgPSTopView) aLambdaS557S0200000_32.l1).LJIILJJIL((InterfaceC1597590rZC) aLambdaS557S0200000_32.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        HotMsgPSTopView hotMsgPSTopView = (HotMsgPSTopView) aLambdaS557S0200000_32.l1;
        InterfaceC1597590rZC interfaceC1597590rZC = (InterfaceC1597590rZC) aLambdaS557S0200000_32.l0;
        hotMsgPSTopView.LJIILIIL.LIZIZ();
        ALambdaS505S0200000_32 aLambdaS505S0200000_32 = new ALambdaS505S0200000_32(hotMsgPSTopView, interfaceC1597590rZC, 232);
        ManyAnimator.Companion.getClass();
        ManyAnimator.Controller controllerLIZIZ = C1963307fo.LIZIZ(aLambdaS505S0200000_32, C1610470rty.LIZ());
        controllerLIZIZ.LIZ.start();
        hotMsgPSTopView.LJIILLIIL = controllerLIZIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        if (!((NewHotMsgPSTopView) aLambdaS557S0200000_32.l1).LJIIZILJ) {
            InterfaceC1591810rPs roomContext = ((InterfaceC1597590rZC) aLambdaS557S0200000_32.l0).getRoomContext();
            if (roomContext != null) {
                roomContext.Rb(Boolean.FALSE);
            }
            UtilityKotlinExtentionsKt.LJIJI(((NewHotMsgPSTopView) aLambdaS557S0200000_32.l1).LJIILIIL);
            ((NewHotMsgPSTopView) aLambdaS557S0200000_32.l1).LJIILJJIL((InterfaceC1597590rZC) aLambdaS557S0200000_32.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        NewHotMsgPSTopView newHotMsgPSTopView = (NewHotMsgPSTopView) aLambdaS557S0200000_32.l1;
        InterfaceC1597590rZC interfaceC1597590rZC = (InterfaceC1597590rZC) aLambdaS557S0200000_32.l0;
        newHotMsgPSTopView.getClass();
        ALambdaS505S0200000_32 aLambdaS505S0200000_32 = new ALambdaS505S0200000_32(newHotMsgPSTopView, interfaceC1597590rZC, 236);
        ManyAnimator.Companion.getClass();
        ManyAnimator.Controller controllerLIZIZ = C1963307fo.LIZIZ(aLambdaS505S0200000_32, C1610470rty.LIZ());
        controllerLIZIZ.LIZ.start();
        newHotMsgPSTopView.LJIILLIIL = controllerLIZIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        ALogger.i("LikeEggView", "enter animation start");
        ((C1610530ru4) aLambdaS557S0200000_32.l1).LIZIZ();
        ((C1610530ru4) aLambdaS557S0200000_32.l1).LJ((C268590AXu) aLambdaS557S0200000_32.l0);
        ((C1610530ru4) aLambdaS557S0200000_32.l1).setVisibility(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        ALogger.i("LikeEggView", "exit animation end");
        ((C1610530ru4) aLambdaS557S0200000_32.l1).setVisibility(8);
        ((C1610530ru4) aLambdaS557S0200000_32.l1).LIZIZ();
        Function1<? super C268590AXu, Unit> function1 = ((C1610530ru4) aLambdaS557S0200000_32.l1).k;
        if (function1 != null) {
            function1.invoke((C268590AXu) aLambdaS557S0200000_32.l0);
        }
        ((C1610530ru4) aLambdaS557S0200000_32.l1).setRunning(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        ToolbarMatchInterface toolbarMatchInterface;
        boolean z = false;
        if (Intrinsics.areEqual((AbstractC1621970sCW) aLambdaS557S0200000_32.l0, C1621960sCV.LIZJ) && (toolbarMatchInterface = ((C1622070sCg) aLambdaS557S0200000_32.l1).LJI) != null) {
            int componentId = toolbarMatchInterface.getComponentId();
            List<Integer> list = C1953107eA.LIZ;
            if (C1953107eA.LIZ.contains(Integer.valueOf(componentId))) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        boolean z;
        if (Intrinsics.areEqual(((C1622070sCg) ((AbstractC1622330sD6) aLambdaS557S0200000_32.l0)).LJIILL(), C1621960sCV.LIZJ) && ((TbDoubleCheckManager) aLambdaS557S0200000_32.l1).LJI((AbstractC1622330sD6) aLambdaS557S0200000_32.l0)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        AbstractC1941107cE abstractC1941107cELIZJ;
        boolean z = false;
        if (Intrinsics.areEqual(((C1622070sCg) ((AbstractC1622330sD6) aLambdaS557S0200000_32.l0)).LJIILL(), C1621980sCX.LIZJ) && (abstractC1941107cELIZJ = ((AbstractC1622330sD6) aLambdaS557S0200000_32.l0).LIZJ()) != null && abstractC1941107cELIZJ.LJIILJJIL() && ((TbDoubleCheckManager) aLambdaS557S0200000_32.l1).LJI((AbstractC1622330sD6) aLambdaS557S0200000_32.l0)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        Integer num;
        BottomRightCommonCardHandler bottomRightCommonCardHandler = (BottomRightCommonCardHandler) aLambdaS557S0200000_32.l1;
        C0AE9 c0ae9 = (C0AE9) aLambdaS557S0200000_32.l0;
        if (c0ae9 != null) {
            num = c0ae9.a;
        } else {
            num = null;
        }
        bottomRightCommonCardHandler.LJFF(num);
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        BottomRightCommonCardHandler bottomRightCommonCardHandler2 = (BottomRightCommonCardHandler) aLambdaS557S0200000_32.l1;
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL(bottomRightCommonCardHandler2.LJII);
            cardAlogParamsBuilder.LIZJ("handleJsEvent");
            cardAlogParamsBuilder.LIZ("showJsEvent", "eventType");
            cardAlogParamsBuilder.LIZ("", "params");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((InterfaceC1650740swv) aLambdaS557S0200000_32.l0).LIZ((AbstractC1649950sve) aLambdaS557S0200000_32.l1);
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload ");
        sb.append(((InterfaceC1650740swv) aLambdaS557S0200000_32.l0).resourceType());
        sb.append(" by ");
        sb.append((AbstractC1649950sve) aLambdaS557S0200000_32.l1);
        sb.append(" cost ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb.append("ms");
        log.d("ttlive_gift_preload_new", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        UgcGiftPoolAdapter ugcGiftPoolAdapter = (UgcGiftPoolAdapter) aLambdaS557S0200000_32.l0;
        int adapterPosition = ((UgcGiftPoolAdapter.InteractGiftViewHolder) aLambdaS557S0200000_32.l1).getAdapterPosition();
        C21232417wF c21232417wF = (C21232417wF) CollectionsKt___CollectionsKt.getOrNull(ugcGiftPoolAdapter.c, adapterPosition);
        if (c21232417wF != null) {
            ((ArrayList) ugcGiftPoolAdapter.f).add(Long.valueOf(c21232417wF.LIZ));
            List<Long> listLIZIZ = C1641990sio.LIZIZ(ugcGiftPoolAdapter.e, ugcGiftPoolAdapter.f);
            ugcGiftPoolAdapter.e = listLIZIZ;
            ugcGiftPoolAdapter.b.LIZ(listLIZIZ, ugcGiftPoolAdapter.f, PanelOperationState.Remove);
            C1641710siM c1641710siM = C1641710siM.LIZ;
            int i = ugcGiftPoolAdapter.g;
            String str = ugcGiftPoolAdapter.h;
            long j = c21232417wF.LIZ;
            c1641710siM.getClass();
            C1641710siM.LIZIZ(i, adapterPosition, j, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        UgcGiftSaleAdapter ugcGiftSaleAdapter = (UgcGiftSaleAdapter) aLambdaS557S0200000_32.l0;
        int adapterPosition = ((UgcGiftSaleAdapter.InteractGiftViewHolder) aLambdaS557S0200000_32.l1).getAdapterPosition();
        C21232417wF c21232417wF = (C21232417wF) CollectionsKt___CollectionsKt.getOrNull(ugcGiftSaleAdapter.d, adapterPosition);
        if (c21232417wF != null) {
            ((ArrayList) ugcGiftSaleAdapter.f).add(Long.valueOf(c21232417wF.LIZ));
            List<Long> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) C1641990sio.LIZIZ(ugcGiftSaleAdapter.e, ugcGiftSaleAdapter.f));
            ugcGiftSaleAdapter.e = mutableList;
            ugcGiftSaleAdapter.c.LIZ(mutableList, ugcGiftSaleAdapter.f, PanelOperationState.Remove);
            C1641710siM c1641710siM = C1641710siM.LIZ;
            int i = ugcGiftSaleAdapter.g;
            String str = ugcGiftSaleAdapter.h;
            long j = c21232417wF.LIZ;
            c1641710siM.getClass();
            C1641710siM.LIZIZ(i, adapterPosition, j, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        RoomContext dataContext;
        InterfaceC1702406ep<InterfaceC1585630rFu> interfaceC1702406epQf;
        InterfaceC1585630rFu value;
        InterfaceC1588880rL9 interfaceC1588880rL9LLJI;
        C1588990rLK c1588990rLKLLJI;
        InterfaceC1595270rVS interfaceC1595270rVS = (InterfaceC1595270rVS) aLambdaS557S0200000_32.l0;
        DataCenter dataCenter = null;
        if (interfaceC1595270rVS != null) {
            dataContext = interfaceC1595270rVS.getDataContext();
        } else {
            dataContext = null;
        }
        InterfaceC1595270rVS interfaceC1595270rVS2 = (InterfaceC1595270rVS) aLambdaS557S0200000_32.l0;
        if (interfaceC1595270rVS2 != null) {
            dataCenter = interfaceC1595270rVS2.getDataCenter();
        }
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(dataCenter, dataContext);
        if (interfaceC1583400rCJLIZ != null && (interfaceC1702406epQf = interfaceC1583400rCJLIZ.Qf()) != null && (value = interfaceC1702406epQf.getValue()) != null && (interfaceC1588880rL9LLJI = value.LLJI()) != null && (c1588990rLKLLJI = interfaceC1588880rL9LLJI.LLJI()) != null) {
            PinCommentPSHighlightView pinCommentPSHighlightView = (PinCommentPSHighlightView) aLambdaS557S0200000_32.l1;
            AutoEllipsesTextView autoEllipsesTextView = pinCommentPSHighlightView.a;
            if (autoEllipsesTextView != null) {
                c1588990rLKLLJI.LIZ(autoEllipsesTextView, true);
            }
            TextView textView = pinCommentPSHighlightView.b;
            if (textView != null) {
                c1588990rLKLLJI.LIZ(textView, true);
            }
            AutoEllipsesTextView autoEllipsesTextView2 = pinCommentPSHighlightView.a;
            if (autoEllipsesTextView2 != null) {
                int i = pinCommentPSHighlightView.g;
                int i2 = pinCommentPSHighlightView.h;
                autoEllipsesTextView2.setPadding(i, i2, i, i2);
            }
            TextView textView2 = pinCommentPSHighlightView.b;
            if (textView2 != null) {
                int i3 = pinCommentPSHighlightView.g;
                int i4 = pinCommentPSHighlightView.h;
                textView2.setPadding(i3, i4, i3, i4);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        Long forceInsertionPriority;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("入队一条高优折叠消息(");
        sb.append(((AbstractC1587520rIx) aLambdaS557S0200000_32.l1).LIZIZ.getMessageId());
        sb.append(")，消息类型:");
        sb.append(((AbstractC1587520rIx) aLambdaS557S0200000_32.l1).LIZIZ.getMessageMethod());
        sb.append(',');
        sb.append((String) ((Ref.ObjectRef) aLambdaS557S0200000_32.l0).element);
        sb.append("个性化,优先级是");
        IPublicAreaCommon iPublicAreaCommonLJJ = ((AbstractC1587520rIx) aLambdaS557S0200000_32.l1).LJJ();
        if (iPublicAreaCommonLJJ != null) {
            forceInsertionPriority = iPublicAreaCommonLJJ.getForceInsertionPriority();
        } else {
            forceInsertionPriority = null;
        }
        sb.append(forceInsertionPriority);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        Long forceInsertionPriority;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("入队一条普通折叠消息(");
        sb.append(((AbstractC1587520rIx) aLambdaS557S0200000_32.l1).LIZIZ.getMessageId());
        sb.append(")，消息类型:");
        sb.append(((AbstractC1587520rIx) aLambdaS557S0200000_32.l1).LIZIZ.getMessageMethod());
        sb.append(',');
        sb.append((String) ((Ref.ObjectRef) aLambdaS557S0200000_32.l0).element);
        sb.append("个性化,优先级是");
        IPublicAreaCommon iPublicAreaCommonLJJ = ((AbstractC1587520rIx) aLambdaS557S0200000_32.l1).LJJ();
        if (iPublicAreaCommonLJJ != null) {
            forceInsertionPriority = iPublicAreaCommonLJJ.getForceInsertionPriority();
        } else {
            forceInsertionPriority = null;
        }
        sb.append(forceInsertionPriority);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        HotMsgPSTopView hotMsgPSTopView = (HotMsgPSTopView) aLambdaS557S0200000_32.l1;
        if (!hotMsgPSTopView.LJIIZILJ) {
            C1597820rZZ c1597820rZZ = hotMsgPSTopView.LJIILIIL;
            ALambdaS557S0200000_32 aLambdaS557S0200000_322 = new ALambdaS557S0200000_32(hotMsgPSTopView, (InterfaceC1597590rZC) aLambdaS557S0200000_32.l0, 63);
            c1597820rZZ.getClass();
            c1597820rZZ.p = aLambdaS557S0200000_322;
            if (c1597820rZZ.h.size() > 0) {
                c1597820rZZ.c.setText(String.valueOf(c1597820rZZ.h.get(0).longValue()));
            } else {
                c1597820rZZ.c.setText(ProfileManager.VERSION);
            }
            c1597820rZZ.j = true;
            TimonTransmit.android_view_View_post(c1597820rZZ, c1597820rZZ.o);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        PipelineDraweeController pipelineDraweeController;
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
        imageDecodeOptionsBuilder.setDecodeAllFrames(false);
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        String str = LikeEggHelper.LIZJ;
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilder.build());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuilderNewBuilderWithSource.build());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        final C1610530ru4 c1610530ru4 = (C1610530ru4) aLambdaS557S0200000_32.l1;
        final Context context = (Context) aLambdaS557S0200000_32.l0;
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0ruD
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                AnimatedDrawable2 animatedDrawable2;
                if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                    final C1610530ru4 c1610530ru42 = c1610530ru4;
                    final Context context2 = context;
                    FrescoHackExtKt.LIZIZ(animatedDrawable2);
                    animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.0ruE
                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationStop(AnimatedDrawable2 animatedDrawable22) {
                            HSImageView hSImageView = c1610530ru42.c;
                            if (hSImageView != null) {
                                UtilityKotlinExtentionsKt.LJJII(hSImageView, true);
                            }
                            super.onAnimationStop(animatedDrawable22);
                        }

                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationFrame(AnimatedDrawable2 drawable, int i) {
                            Intrinsics.checkNotNullParameter(drawable, "drawable");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("on frame count ");
                            sb.append(i);
                            ALogger.d("LikeEggView", StringBuilderCache.release(sb));
                            if (i >= drawable.getFrameCount() - 1) {
                                HSImageView hSImageView = c1610530ru42.c;
                                if (hSImageView != null) {
                                    GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(context2.getResources());
                                    genericDraweeHierarchyBuilder.setFadeDuration(0);
                                    hSImageView.setHierarchy(genericDraweeHierarchyBuilder.build());
                                }
                                C1610530ru4 c1610530ru43 = c1610530ru42;
                                HSImageView hSImageView2 = c1610530ru43.c;
                                if (hSImageView2 != null) {
                                    hSImageView2.setController(c1610530ru43.getActiveWebpController());
                                }
                            }
                        }
                    });
                }
            }
        });
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        if ((abstractDraweeControllerBuild instanceof PipelineDraweeController) && (pipelineDraweeController = (PipelineDraweeController) abstractDraweeControllerBuild) != null) {
            FrescoHackExtKt.LIZ(pipelineDraweeController, (Context) aLambdaS557S0200000_32.l0, str);
        }
        return abstractDraweeControllerBuild;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        Observable observableFromCallable = Observable.fromCallable(new ACallableS115S0200000_20((Context) aLambdaS557S0200000_32.l0, (C835040WiZ) aLambdaS557S0200000_32.l1, 0));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableFromCallable.compose(new C945080aal()).map(new AFunctionS464S0100000_32((Function1) AFLambdaS369S0000000_15.get$arr$(138), 41)).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS886S0100000_2((Context) aLambdaS557S0200000_32.l0, 137), 386), new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(296), 386)), LikeEggHelper.LJII);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        TextBarrage textBarrage = (TextBarrage) aLambdaS557S0200000_32.l1;
        KProperty[] kPropertyArr = TextBarrage.LJJIII;
        Paint paintLJIIIIZZ = textBarrage.LJIIIIZZ();
        paintLJIIIIZZ.setTextSize(((TextBarrage) aLambdaS557S0200000_32.l1).LJJ);
        float f = ((C1607110roY) aLambdaS557S0200000_32.l0).LIZ;
        AbsBarrage.LJIILL.getClass();
        paintLJIIIIZZ.setColor(Color.argb((int) (f * AbsBarrage.LJIILJJIL * (Color.alpha(((TextBarrage) aLambdaS557S0200000_32.l1).LJJI) / 255)), Color.red(((TextBarrage) aLambdaS557S0200000_32.l1).LJJI), Color.green(((TextBarrage) aLambdaS557S0200000_32.l1).LJJI), Color.blue(((TextBarrage) aLambdaS557S0200000_32.l1).LJJI)));
        paintLJIIIIZZ.setTypeface(((TextBarrage) aLambdaS557S0200000_32.l1).LJJIFFI);
        paintLJIIIIZZ.setTextAlign(Paint.Align.LEFT);
        return paintLJIIIIZZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        C17MI c17miBD;
        GiftMVICollectionContainerView giftMVICollectionContainerView = (GiftMVICollectionContainerView) aLambdaS557S0200000_32.l1;
        ShowCollectionData showCollectionData = (ShowCollectionData) aLambdaS557S0200000_32.l0;
        giftMVICollectionContainerView.getClass();
        if (C1646760sqV.LIZLLL() && showCollectionData.getCanShow() && giftMVICollectionContainerView.LJIIL == null) {
            if (C671060QDt.LIZ().LIZJ()) {
                c17miBD = ((C17AI) C1486800ogV.LIZ(C17AI.class)).IC0(giftMVICollectionContainerView.LJII, Uri.parse(C1646440spz.LJIIL().LIZIZ()), null);
            } else {
                c17miBD = ((C17AI) C1486800ogV.LIZ(C17AI.class)).bD(giftMVICollectionContainerView.LJII, Uri.parse(C1646440spz.LJIIL().LIZIZ()), null);
            }
            giftMVICollectionContainerView.LJIIL = c17miBD;
            if (c17miBD != null) {
                Object value = giftMVICollectionContainerView.LJIILIIL.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((ViewGroup) value).addView(c17miBD.Md());
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C17NE<?> c17neM8 = c17miBD.m8();
                if (c17neM8 != null) {
                    c17neM8.load(null, linkedHashMap);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        String str;
        IRoom room;
        UgcGiftPoolAdapter ugcGiftPoolAdapter = (UgcGiftPoolAdapter) aLambdaS557S0200000_32.l0;
        int adapterPosition = ((UgcGiftPoolAdapter.InteractGiftViewHolder) aLambdaS557S0200000_32.l1).getAdapterPosition();
        C21232417wF c21232417wF = (C21232417wF) CollectionsKt___CollectionsKt.getOrNull(ugcGiftPoolAdapter.c, adapterPosition);
        if (c21232417wF != null) {
            ((ArrayList) ugcGiftPoolAdapter.f).remove(Long.valueOf(c21232417wF.LIZ));
            ugcGiftPoolAdapter.b.LIZ(ugcGiftPoolAdapter.e, ugcGiftPoolAdapter.f, PanelOperationState.Add);
            C1641710siM c1641710siM = C1641710siM.LIZ;
            int i = ugcGiftPoolAdapter.g;
            String request_page = ugcGiftPoolAdapter.h;
            long j = c21232417wF.LIZ;
            c1641710siM.getClass();
            Intrinsics.checkNotNullParameter(request_page, "request_page");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int i2 = (adapterPosition / 4) + 1;
            int i3 = (adapterPosition % 4) + 1;
            if (i == 1) {
                str = "live_take_page";
            } else {
                str = "live";
            }
            linkedHashMap.put("event_page", str);
            linkedHashMap.put("request_page", request_page);
            linkedHashMap.put("gift_id", String.valueOf(j));
            linkedHashMap.put("row_location", String.valueOf(i2));
            linkedHashMap.put("column_location", String.valueOf(i3));
            InterfaceC1642330sjM interfaceC1642330sjMLJIIIZ = GiftUtilsKt.LJIIIZ();
            if (interfaceC1642330sjMLJIIIZ != null && (room = interfaceC1642330sjMLJIIIZ.k6()) != null) {
                linkedHashMap.put("anchor_id", room.getAnchorId());
                linkedHashMap.put("room_id", String.valueOf(room.getRoomId()));
                C1641710siM.LIZJ("livesdk_interactive_gift_panel_gift_library_gift_add", linkedHashMap);
            } else {
                linkedHashMap.put("live_type", "video_live");
                linkedHashMap.put("anchor_id", ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUserId());
                C1641710siM.LIZLLL("livesdk_interactive_gift_panel_gift_library_gift_add", linkedHashMap);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        Object next;
        UgcGiftSaleAdapter ugcGiftSaleAdapter = (UgcGiftSaleAdapter) aLambdaS557S0200000_32.l0;
        int adapterPosition = ((UgcGiftSaleAdapter.InteractGiftViewHolder) aLambdaS557S0200000_32.l1).getAdapterPosition();
        if (ugcGiftSaleAdapter.e.size() >= 4) {
            Iterator it = ((ArrayList) ugcGiftSaleAdapter.d).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    long j = ((C21232417wF) next).LIZ;
                    Long l = (Long) CollectionsKt___CollectionsKt.lastOrNull((List) ugcGiftSaleAdapter.e);
                    if (l != null && j == l.longValue()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C21232417wF c21232417wF = (C21232417wF) next;
            if (c21232417wF != null) {
                C2140208Jx c2140208Jx = new C2140208Jx(ugcGiftSaleAdapter.a);
                c2140208Jx.setTitle(C1621630sBy.LJJIIJ(R.string.__res_0x7f119b49, c21232417wF.LIZJ));
                TextView textView = c2140208Jx.b;
                if (textView != null && textView.getVisibility() == 0) {
                    c2140208Jx.b.setVisibility(8);
                }
                C1774606qT.LIZIZ().LIZ();
                C1649570sv2 c1649570sv2Uv = ((InterfaceC1644390smg) C658270Pl8.LIZ(InterfaceC1644390smg.class)).Uv(6, ugcGiftSaleAdapter.a);
                c1649570sv2Uv.LIZLLL(c2140208Jx);
                c1649570sv2Uv.LIZ(0, R.string.__res_0x7f11b1a9, new ACListenerS66S0101000_32(ugcGiftSaleAdapter, adapterPosition, 0));
                c1649570sv2Uv.LIZ(1, R.string.__res_0x7f11a12f, new DialogInterface.OnClickListener() { // from class: X.0sn4
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                });
                c1649570sv2Uv.LJIIIZ();
            }
        } else {
            ugcGiftSaleAdapter.LLLLLILLIL(adapterPosition);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        Boolean boolValueOf;
        long jLJJJJIZL;
        Disposable disposableSubscribe;
        FrequentChatPresenter frequentChatPresenter = (FrequentChatPresenter) aLambdaS557S0200000_32.l1;
        C1363505Fe c1363505Fe = (C1363505Fe) aLambdaS557S0200000_32.l0;
        frequentChatPresenter.getClass();
        FrequentChatApi.LIZ.getClass();
        FrequentChatApi frequentChatApiLIZ = C1584410rDw.LIZ();
        if (frequentChatApiLIZ != null) {
            AbstractC1582200rAN abstractC1582200rAN = frequentChatPresenter.h;
            if (abstractC1582200rAN != null) {
                jLJJJJIZL = abstractC1582200rAN.LJJJJIZL();
            } else {
                jLJJJJIZL = 0;
            }
            Observable<C941030aUE<Object>> observableRemoveFrequentChat = frequentChatApiLIZ.removeFrequentChat(jLJJJJIZL, c1363505Fe.LIZIZ);
            if (observableRemoveFrequentChat != null) {
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Observable<R> observableCompose = observableRemoveFrequentChat.compose(new C945080aal());
                if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(frequentChatPresenter, c1363505Fe, 191), 302), new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(frequentChatPresenter, 675), 302))) != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe, frequentChatPresenter.b);
                    frequentChatPresenter.k = true;
                }
            }
        }
        AbstractC1582200rAN abstractC1582200rAN2 = ((FrequentChatPresenter) aLambdaS557S0200000_32.l1).h;
        if (abstractC1582200rAN2 != null) {
            boolValueOf = Boolean.valueOf(abstractC1582200rAN2.LJJJLZIJ());
        } else {
            boolValueOf = null;
        }
        C1577630r30.LIZ("livesdk_common_comment_delete_popup_click", boolValueOf, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("status", "delete")));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        InterfaceC1591810rPs roomDataContext;
        AbstractC1588580rKf abstractC1588580rKf = (AbstractC1588580rKf) aLambdaS557S0200000_32.l1;
        DataCenter dataCenter = (DataCenter) aLambdaS557S0200000_32.l0;
        abstractC1588580rKf.getClass();
        PublicScreenContext publicScreenContext = new PublicScreenContext(dataCenter);
        Object obj = dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        C1589640rMN c1589640rMNLIZIZ = C1589600rMJ.LIZIZ((IRoom) dataCenter.get("data_room"), ((Boolean) obj).booleanValue());
        Intrinsics.checkNotNullExpressionValue(c1589640rMNLIZIZ, "getConfig(...)");
        TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("widget update config, config is ");
        sb.append(c1589640rMNLIZIZ);
        TextMessageTracer.LJJIFFI(StringBuilderCache.release(sb));
        publicScreenContext.Zk1().LIZJ(new ALambdaS863S0100000_32(c1589640rMNLIZIZ, 291));
        ((InterfaceC1702506eq) publicScreenContext.r.LIZ(publicScreenContext, PublicScreenContext.x[16])).LIZJ(new ALambdaS306S0300000_32(abstractC1588580rKf, dataCenter, c1589640rMNLIZIZ, 26));
        dataCenter.observe("data_screen_change_status", publicScreenContext);
        IRoomContextService dataService = abstractC1588580rKf.getDataService();
        if (dataService != null && (roomDataContext = dataService.getRoomDataContext(dataCenter, 0L)) != null) {
            publicScreenContext.OD0(new InteractivitySharePublicScreenPlugin(roomDataContext, dataCenter));
        }
        publicScreenContext.dl1(new AudioMessagePlayPlugin(dataCenter, publicScreenContext));
        publicScreenContext.dl1(new ChatRoomAuthPlugin(dataCenter, publicScreenContext));
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        InterfaceC1591810rPs roomDataContext2 = null;
        if (iRoomContextService != null) {
            roomDataContext2 = iRoomContextService.getRoomDataContext(null, 0L);
        }
        if (C1587820rJR.LIZ(roomDataContext2)) {
            publicScreenContext.dl1(new C1588120rJv(dataCenter, publicScreenContext));
        }
        return publicScreenContext;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        IBaseUser owner;
        int preEffectSource;
        IGiftMessage iGiftMessageLJIILLIIL;
        GiftTrayInfo trayInfo;
        TrayPreEffect trayPreEffect;
        IRoom room;
        long preDuration;
        IGiftMessage iGiftMessageLJIILLIIL2;
        GiftTrayInfo trayInfo2;
        TrayPreEffect trayPreEffect2;
        InterfaceC1635130sXk interfaceC1635130sXk = ((C1635000sXX) aLambdaS557S0200000_32.l1).LIZLLL;
        if (interfaceC1635130sXk != null) {
            interfaceC1635130sXk.LIZJ();
        }
        final C1635000sXX c1635000sXX = (C1635000sXX) aLambdaS557S0200000_32.l1;
        ViewGroup viewGroup = c1635000sXX.LIZIZ;
        if (viewGroup != null) {
            final Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS557S0200000_32.l0;
            TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.0sXT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!booleanRef.element) {
                        C1635000sXX c1635000sXX2 = c1635000sXX;
                        HSImageView hSImageView = c1635000sXX2.LIZ;
                        if (hSImageView != null) {
                            hSImageView.setVisibility(8);
                        }
                        AnimatedDrawable2 animatedDrawable2 = c1635000sXX2.LJI;
                        if (animatedDrawable2 != null) {
                            animatedDrawable2.stop();
                        }
                        c1635000sXX2.LJI = null;
                    }
                }
            }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        }
        final C1635000sXX c1635000sXX2 = (C1635000sXX) aLambdaS557S0200000_32.l1;
        ViewGroup viewGroup2 = c1635000sXX2.LIZIZ;
        if (viewGroup2 != null) {
            final Ref.BooleanRef booleanRef2 = (Ref.BooleanRef) aLambdaS557S0200000_32.l0;
            Runnable runnable = new Runnable() { // from class: X.0sXV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AnimatedDrawable2 animatedDrawable2 = c1635000sXX2.LJI;
                    if (animatedDrawable2 != null) {
                        animatedDrawable2.stop();
                    }
                    C1635000sXX c1635000sXX3 = c1635000sXX2;
                    HSImageView hSImageView = c1635000sXX3.LIZ;
                    if (hSImageView != null) {
                        hSImageView.setVisibility(8);
                    }
                    AnimatedDrawable2 animatedDrawable22 = c1635000sXX3.LJI;
                    if (animatedDrawable22 != null) {
                        animatedDrawable22.stop();
                    }
                    c1635000sXX3.LJI = null;
                    booleanRef2.element = true;
                }
            };
            NormalGiftMessage normalGiftMessage = c1635000sXX2.LJFF;
            if (normalGiftMessage != null && (iGiftMessageLJIILLIIL2 = normalGiftMessage.LJIILLIIL()) != null && (trayInfo2 = iGiftMessageLJIILLIIL2.getTrayInfo()) != null && (trayPreEffect2 = trayInfo2.getTrayPreEffect()) != null) {
                preDuration = trayPreEffect2.getPreDuration();
            } else {
                preDuration = PageSessionHandleDelay.DEFAULT;
            }
            TimonTransmit.android_view_View_postDelayed(viewGroup2, runnable, preDuration);
        }
        NormalGiftMessage normalGiftMessage2 = ((C1635000sXX) aLambdaS557S0200000_32.l1).LJFF;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC1642330sjM interfaceC1642330sjMLJI = C1645650soi.LJI();
        if (interfaceC1642330sjMLJI != null && (room = interfaceC1642330sjMLJI.k6()) != null) {
            owner = room.getOwner();
        } else {
            owner = null;
        }
        linkedHashMap.putAll(C1645650soi.LJJIJIIJI(owner, normalGiftMessage2));
        if (normalGiftMessage2 != null && (iGiftMessageLJIILLIIL = normalGiftMessage2.LJIILLIIL()) != null && (trayInfo = iGiftMessageLJIILLIIL.getTrayInfo()) != null && (trayPreEffect = trayInfo.getTrayPreEffect()) != null) {
            preEffectSource = trayPreEffect.getPreEffectSource();
        } else {
            preEffectSource = 0;
        }
        linkedHashMap.put("effect_type", String.valueOf(preEffectSource));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.LIVE_SHARE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_tray_pre_effect_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return Unit.INSTANCE;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS557S0200000_32 aLambdaS557S0200000_32) {
        IBaseUser owner;
        int postEffectSource;
        IGiftMessage iGiftMessageLJIILLIIL;
        GiftTrayInfo trayInfo;
        TrayPostEffect trayPostEffect;
        Map<String, String> eventTrackingMap;
        IGiftMessage iGiftMessageLJIILLIIL2;
        GiftTrayInfo trayInfo2;
        TrayPostEffect trayPostEffect2;
        IRoom room;
        long postDuration;
        IGiftMessage iGiftMessageLJIILLIIL3;
        GiftTrayInfo trayInfo3;
        TrayPostEffect trayPostEffect3;
        final C1634940sXR c1634940sXR = (C1634940sXR) aLambdaS557S0200000_32.l1;
        ViewGroup viewGroup = c1634940sXR.LJ;
        if (viewGroup != null) {
            final Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS557S0200000_32.l0;
            TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.0s3x
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!booleanRef.element) {
                        c1634940sXR.LIZ();
                    }
                }
            }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        }
        final C1634940sXR c1634940sXR2 = (C1634940sXR) aLambdaS557S0200000_32.l1;
        ViewGroup viewGroup2 = c1634940sXR2.LJ;
        if (viewGroup2 != null) {
            final Ref.BooleanRef booleanRef2 = (Ref.BooleanRef) aLambdaS557S0200000_32.l0;
            Runnable runnable = new Runnable() { // from class: X.0s3w
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AnimatedDrawable2 animatedDrawable2 = c1634940sXR2.LJIIIIZZ;
                    if (animatedDrawable2 != null) {
                        animatedDrawable2.stop();
                    }
                    c1634940sXR2.LIZ();
                    booleanRef2.element = true;
                }
            };
            NormalGiftMessage normalGiftMessage = c1634940sXR2.LJII;
            if (normalGiftMessage != null && (iGiftMessageLJIILLIIL3 = normalGiftMessage.LJIILLIIL()) != null && (trayInfo3 = iGiftMessageLJIILLIIL3.getTrayInfo()) != null && (trayPostEffect3 = trayInfo3.getTrayPostEffect()) != null) {
                postDuration = trayPostEffect3.getPostDuration();
            } else {
                postDuration = 1400;
            }
            TimonTransmit.android_view_View_postDelayed(viewGroup2, runnable, postDuration);
        }
        NormalGiftMessage normalGiftMessage2 = ((C1634940sXR) aLambdaS557S0200000_32.l1).LJII;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC1642330sjM interfaceC1642330sjMLJI = C1645650soi.LJI();
        if (interfaceC1642330sjMLJI != null && (room = interfaceC1642330sjMLJI.k6()) != null) {
            owner = room.getOwner();
        } else {
            owner = null;
        }
        linkedHashMap.putAll(C1645650soi.LJJIJIIJI(owner, normalGiftMessage2));
        if (normalGiftMessage2 != null && (iGiftMessageLJIILLIIL2 = normalGiftMessage2.LJIILLIIL()) != null && (trayInfo2 = iGiftMessageLJIILLIIL2.getTrayInfo()) != null && (trayPostEffect2 = trayInfo2.getTrayPostEffect()) != null) {
            postEffectSource = trayPostEffect2.getPostEffectSource();
        } else {
            postEffectSource = 0;
        }
        linkedHashMap.put("effect_type", String.valueOf(postEffectSource));
        if (normalGiftMessage2 != null && (iGiftMessageLJIILLIIL = normalGiftMessage2.LJIILLIIL()) != null && (trayInfo = iGiftMessageLJIILLIIL.getTrayInfo()) != null && (trayPostEffect = trayInfo.getTrayPostEffect()) != null && (eventTrackingMap = trayPostEffect.getEventTrackingMap()) != null) {
            linkedHashMap.putAll(eventTrackingMap);
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.LIVE_SHARE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_tray_post_effect_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return Unit.INSTANCE;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS557S0200000_32 aLambdaS557S0200000_32) throws JSONException {
        boolean z;
        String uri;
        GiftPanelMonitorService giftPanelMonitorService = (GiftPanelMonitorService) aLambdaS557S0200000_32.l1;
        List list = (List) aLambdaS557S0200000_32.l0;
        giftPanelMonitorService.getClass();
        if (list != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C781420UeH c781420UeHLIZ = C1644670sn8.LIZ();
            GiftConfigKey giftConfigKey = GiftConfigKey.KEY_GIFT_DIALOG_DIAMOND;
            Lazy<DiamondConfig> lazy = DiamondConfig.LIZJ;
            DiamondConfig diamondConfig = (DiamondConfig) c781420UeHLIZ.LIZJ(giftConfigKey, C774580UJx.LIZ());
            Iterator it = SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(list), AFLambdaS390S0000000_32.get$arr$(193)).iterator();
            while (it.hasNext()) {
                int i = 0;
                for (Object obj : ((IGiftPage) it.next()).getGifts()) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    IGift iGift = (IGift) obj;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("display_by_server", iGift.isDisplayedOnPanel());
                    GiftPreviewInfo giftPreviewInfo = iGift.getGiftPreviewInfo();
                    if (giftPreviewInfo != null && giftPreviewInfo.getLockStatus() == GiftPreviewInfo.UNLOCKED) {
                        z = true;
                    } else {
                        z = false;
                    }
                    jSONObject.put("lock", !z);
                    jSONObject.put("position", i);
                    String name = iGift.getName();
                    if (name == null) {
                        name = "";
                    }
                    jSONObject.put("gift_name", name);
                    jSONObject.put("gift_id", iGift.getId());
                    IImageModel leftLogo = iGift.getLeftLogo();
                    if (leftLogo == null || (uri = leftLogo.getUri()) == null) {
                        uri = "";
                    }
                    jSONObject.put("gift_label_uri", uri);
                    jSONObject.put("gift_bottom_text", ((InterfaceC1639050se4) C658270Pl8.LIZ(InterfaceC1639050se4.class)).JW(iGift.getBottomText(), "").toString());
                    if (iGift.getDiamondCount() > 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(iGift.getDiamondCount());
                        sb.append(' ');
                        sb.append(diamondConfig.LIZIZ);
                        jSONObject.put("gift_bottom_text", StringBuilderCache.release(sb));
                    } else {
                        jSONObject.put("gift_bottom_text", C1621630sBy.LJJIII(R.string.__res_0x7f11a156));
                    }
                    linkedHashMap.put(String.valueOf(iGift.getId()), jSONObject);
                    i = i2;
                }
            }
            ((InterfaceC1413680mmZ) C1486650ogG.LIZJ(InterfaceC1413680mmZ.class)).z(ProfitCheckType.GIFT_LIST_INFO, linkedHashMap, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0177  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$21(kotlin.jvm.internal.ALambdaS557S0200000_32 r18) {
        /*
            Method dump skipped, instructions count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS557S0200000_32.invoke$21(kotlin.jvm.internal.ALambdaS557S0200000_32):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(BottomRightCommonCardHandler bottomRightCommonCardHandler, C0AE9 c0ae9, int i) {
        super(0);
        this.$t = i;
        this.l1 = bottomRightCommonCardHandler;
        this.l0 = c0ae9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(C1634940sXR c1634940sXR, Ref.BooleanRef booleanRef, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1634940sXR;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(NormalGiftCombViewV2 normalGiftCombViewV2, SeriesTrayInfo seriesTrayInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = normalGiftCombViewV2;
        this.l0 = seriesTrayInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(LivePlatformExpWorkshop livePlatformExpWorkshop, C1620930sAq c1620930sAq, int i) {
        super(0);
        this.$t = i;
        this.l1 = livePlatformExpWorkshop;
        this.l0 = c1620930sAq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(NewToolbarButtonConstants newToolbarButtonConstants, ToolbarComponentCheckInterface toolbarComponentCheckInterface, int i) {
        super(0);
        this.$t = i;
        this.l1 = newToolbarButtonConstants;
        this.l0 = toolbarComponentCheckInterface;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(FrequentChatPresenter frequentChatPresenter, C1363505Fe c1363505Fe, int i) {
        super(0);
        this.$t = i;
        this.l1 = frequentChatPresenter;
        this.l0 = c1363505Fe;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS557S0200000_32(GiftPanelMonitorService giftPanelMonitorService, GiftPanelMonitorService giftPanelMonitorService2, List<? extends IGiftPage> list) {
        super(0);
        this.$t = list;
        this.l1 = giftPanelMonitorService;
        this.l0 = giftPanelMonitorService2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS557S0200000_32(C1635000sXX c1635000sXX, Ref.BooleanRef booleanRef, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1635000sXX;
        this.l0 = booleanRef;
    }
}
