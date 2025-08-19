package com.ss.android.ugc.aweme.im.business.chat.msgcell;

import X.AbstractC1707130uPs;
import X.AbstractC576280McB;
import X.AbstractC577610MeK;
import X.C08VK;
import X.C0FF8;
import X.C0FQE;
import X.C0MFW;
import X.C0MN9;
import X.C0MRP;
import X.C0MT0;
import X.C0MWX;
import X.C0MXT;
import X.C0MYI;
import X.C0MZ8;
import X.C0X1W;
import X.C1373505Ja;
import X.C1702080uHj;
import X.C1702090uHk;
import X.C1702100uHl;
import X.C1702110uHm;
import X.C1702140uHp;
import X.C1702150uHq;
import X.C1702160uHr;
import X.C1702170uHs;
import X.C1702200uHv;
import X.C1702300uI5;
import X.C1702470uIM;
import X.C1702800uIt;
import X.C1702850uIy;
import X.C1703060uJJ;
import X.C1703070uJK;
import X.C1703080uJL;
import X.C1703230uJa;
import X.C1705250uMq;
import X.C1705260uMr;
import X.C1705310uMw;
import X.C1705330uMy;
import X.C1705520uNH;
import X.C1705690uNY;
import X.C1707170uPw;
import X.C1707340uQD;
import X.C1707360uQF;
import X.C1707880uR5;
import X.C1708260uRh;
import X.C1708530uS8;
import X.C1708670uSM;
import X.C1709030uSw;
import X.C1709040uSx;
import X.C1710020uUX;
import X.C1710760uVj;
import X.C1711330uWe;
import X.C1718080uhX;
import X.C1719030uj4;
import X.C1719280ujT;
import X.C1719990ukc;
import X.C1720520ulT;
import X.C1722320uoN;
import X.C1722330uoO;
import X.C1723450uqC;
import X.C1724400urj;
import X.C1725410utM;
import X.C1727220uwH;
import X.C1729600v07;
import X.C1729700v0H;
import X.C1731240v2l;
import X.C1731290v2q;
import X.C1731680v3T;
import X.C1736770vBg;
import X.C1740710vI2;
import X.C1743720vMt;
import X.C1743770vMy;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1838840xqJ;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1858710yMM;
import X.C1866710yZG;
import X.C20433414qf;
import X.C2171008Vt;
import X.C226300nK;
import X.C539450Kyy;
import X.C558280LoF;
import X.C559550LqI;
import X.C559630LqQ;
import X.C562270Lug;
import X.C562980Lvp;
import X.C568800MCl;
import X.C571770MNw;
import X.C575070MaE;
import X.C575800MbP;
import X.C576290McC;
import X.C576310McE;
import X.C576320McF;
import X.C576790Md0;
import X.C577070MdS;
import X.C577270Mdm;
import X.C577310Mdq;
import X.C579250Mgy;
import X.C579280Mh1;
import X.C581260MkD;
import X.C581270MkE;
import X.C581280MkF;
import X.C581290MkG;
import X.C785130UkG;
import X.C970290bFQ;
import X.InterfaceC1702120uHn;
import X.InterfaceC1702130uHo;
import X.InterfaceC1702180uHt;
import X.InterfaceC1702230uHy;
import X.InterfaceC1702260uI1;
import X.InterfaceC1702280uI3;
import X.InterfaceC1702290uI4;
import X.InterfaceC1702310uI6;
import X.InterfaceC1702330uI8;
import X.InterfaceC1702370uIC;
import X.InterfaceC1702720uIl;
import X.InterfaceC1702730uIm;
import X.InterfaceC1702770uIq;
import X.InterfaceC1709500uTh;
import X.InterfaceC1709710uU2;
import X.InterfaceC1718340uhx;
import X.InterfaceC1718840uil;
import X.InterfaceC1745750vQA;
import X.InterfaceC2170908Vs;
import X.InterfaceC576170Mc0;
import X.InterfaceC579400MhD;
import X.InterfaceC581000Mjn;
import X.RunnableC1705560uNL;
import X.ViewOnAttachStateChangeListenerC1703170uJU;
import X.ViewOnTouchListenerC1745780vQD;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS50S0100000_13;
import Y.ACListenerS541S0100000_13;
import Y.ACListenerS9S0300000_8;
import Y.ACallableS25S0110000_13;
import Y.AObjectS151S0100000_13;
import Y.AObjectS171S0100000_34;
import Y.ATListenerS445S0200000_13;
import Y.ATListenerS640S0100000_34;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.util.LruCache;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.GestureDetectorCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.hardware.Hardware;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.im.core.proto.ImDynamicPatch;
import com.bytedance.im.core.utils.MsgExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.imagepipeline.image.ImageInfo;
import com.google.gson.Gson;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.fund.transfer.card.GroupSplitBillViewHolder;
import com.ss.android.ugc.aweme.im.abtest.ABImAwemeReplyEmojiExp;
import com.ss.android.ugc.aweme.im.abtest.ABMediaMessageFailureOpt;
import com.ss.android.ugc.aweme.im.abtest.IMDynamicMessageTrackSettings;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.abtest.IMMsgPunishFoldSetting;
import com.ss.android.ugc.aweme.im.abtest.ImAddCardShowAndClickMobSettings;
import com.ss.android.ugc.aweme.im.abtest.ImLongTouchScrollSwitchSetting;
import com.ss.android.ugc.aweme.im.abtest.ImLongTouchScrollTimeSetting;
import com.ss.android.ugc.aweme.im.abtest.ShareMergeMsgPart3;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MessageEditManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MsgEditServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.logic.TickleServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.MessageCardRequestManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.dressbubble.DressBubbleServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AIChatStatusServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate.ReadStateUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate.ReadStateUIService;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate.oncesee.OnceSeeReadStateUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.ReadSendStateKey;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.ReadSendStatusController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.ReadSendStatusUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.DefaultViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.bullet.BulletViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.group.GroupMuteGuideViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.changepicturre.StoryGroupPFPViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.SystemViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.components.groupmembertag.GroupMemberTagComponent;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatComponent;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatPanelApiAdapter;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatListStillServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupMemberTagServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupMessageReplyServiceLogic;
import com.ss.android.ugc.aweme.im.business.group.viewmodel.MessageAdvTipsViewModel;
import com.ss.android.ugc.aweme.im.business.readedpage.DmLikePanel;
import com.ss.android.ugc.aweme.im.business.readedpage.lazy.DmLikeExprViewWrapper;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.ChatWallpaperHelper;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.consult.chat.IMConsultSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.abtest.UnderAgeDialogShowExperiment;
import com.ss.android.ugc.aweme.im.sdk.aidouble.SingleAIDoubleHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.ThreadInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.view.ThreadExternalInfoView;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberClubTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberFansValueTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberLabelStruct;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.LabelType;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagContainer;
import com.ss.android.ugc.aweme.im.sdk.widget.EllipsizeLayout;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.utils.awemereplay.AwemeReplyEmojiListViewModel;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.im.widget.MsgTimeLayout;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.exview.ExViewStub;
import com.ss.android.ugc.exview.ImAvatarImageView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS257S0300000_34;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;

/* loaded from: classes29.dex */
public abstract class BasicViewHolder<T extends SplitDataEx<? extends BaseContent>> extends AbstractC577610MeK<T> implements InterfaceC579400MhD, InterfaceC1702280uI3, InterfaceC576170Mc0, InterfaceC1702770uIq, InterfaceC1702310uI6, C0MT0, InterfaceC1702260uI1, C08VK, InterfaceC1702330uI8 {
    public static final Set<Integer> L4 = SetsKt__SetsKt.setOf((Object[]) new Integer[]{1001, 13, 9995, 1011, 1002, 9997, 1010, 1012, 1008, 9996, 9998, 9988, 15, 1, 1006, 9989, 14, 101, 9992, 9987, 9990, 89, 81, 103, 9980, 509, Integer.valueOf(BalanceExecutionNormalLow.ID)});
    public DmtTextView A;
    public final Lazy A4;
    public final Lazy B;
    public RecyclerView.ViewHolder B4;
    public View C;
    public BaseContent C1;
    public C577310Mdq C2;
    public C1718080uhX C3;
    public final Set<ViewGroup> C4;
    public final Lazy D;
    public final BasicViewHolder$tagUpdateObserver$1 D4;
    public final Lazy E;
    public final C1702150uHq E4;
    public LinearLayout F;
    public C1702100uHl F4;
    public ViewGroup G;
    public ImAvatarImageView G2;
    public final Lazy G3;
    public C1727220uwH G4;
    public GroupMemberTagContainer H;
    public final ChatRoomStateServiceLogic H0;
    public InterfaceC1702130uHo H1;
    public ImAvatarImageView H2;
    public boolean H3;
    public final AObjectS151S0100000_13 H4;
    public DmtTextView I;
    public final Lazy I4;

    /* renamed from: J, reason: collision with root package name */
    public DmtTextView f10478J;
    public final Lazy J4;
    public DmtTextView K;
    public final InterfaceC1702180uHt K4;
    public DmtTextView L;
    public final ListLogicApi L0;
    public C1702470uIM L1;
    public RemoteImageView M;
    public RemoteImageView N;

    /* renamed from: O, reason: collision with root package name */
    public LinearLayout f10479O;
    public DmtTextView P;
    public final GroupMessageReplyServiceLogic P0;
    public boolean P1;
    public RemoteImageView P2;
    public final AObjectS171S0100000_34 P3;
    public RecyclerView.LayoutParams Q;
    public C1703080uJL R;
    public InterfaceC1709500uTh S;
    public int T;
    public C576290McC T1;
    public RemoteImageView T2;
    public int U;
    public int V;
    public final ChatListStillServiceLogic V0;
    public final C0MZ8 V1;
    public FrameLayout V2;
    public final C579280Mh1 V3;
    public float W;

    /* renamed from: X, reason: collision with root package name */
    public float f10480X;

    /* renamed from: Y, reason: collision with root package name */
    public String f10481Y;
    public String Z;
    public View b;
    public final MsgEditServiceLogic b1;
    public final IMUser b2;
    public final ViewOnTouchListenerC1745780vQD b4;
    public TextView c;
    public AvatarImageView d;
    public CheckBox e;
    public View f;
    public View g;
    public final GroupMemberTagServiceLogic g1;
    public boolean g2;
    public DmtTextView h;
    public TextView i;
    public ViewGroup j;
    public EllipsizeLayout k;
    public final AObjectS151S0100000_13 k4;
    public DuxTextView l;
    public final Lazy l4;

    /* renamed from: m, reason: collision with root package name */
    public DuxTextView f10482m;
    public final Lazy m4;
    public View n;
    public SessionInfo n4;
    public View o;
    public FrameLayout o3;
    public final Lazy o4;
    public View p;
    public final TickleServiceLogic p1;
    public boolean p2;
    public final AdapterController<Message> p4;
    public View q;
    public final RecyclerView q4;
    public DmtTextView r;
    public final InterfaceC1702290uI4 r4;
    public DmtTextView s;
    public final InterfaceC581000Mjn s4;

    /* renamed from: t, reason: collision with root package name */
    public C576320McF f10483t;
    public final ChatWallpaperHelper t4;
    public MsgTimeLayout u;
    public final DressBubbleServiceLogic u1;
    public boolean u2;
    public final C581270MkE u4;
    public View v;
    public Message v1;
    public T v2;
    public final InterfaceC1702720uIl v4;
    public View w;
    public C1707340uQD w4;
    public ContentViewContainer x;
    public Message x1;
    public C0MRP x2;
    public ViewGroup x4;
    public View y;
    public Message y1;
    public final Lazy y2;
    public final Lazy y4;
    public View z;
    public final Lazy z4;

    public boolean G3() {
        return this instanceof BulletViewHolder;
    }

    public boolean H3() {
        return this instanceof GroupSplitBillViewHolder;
    }

    public boolean I2() {
        return !(this instanceof DefaultViewHolder);
    }

    public boolean I3() {
        return this instanceof C0MFW;
    }

    public boolean J3() {
        return false;
    }

    public C571770MNw O3() {
        return null;
    }

    public boolean P2() {
        return !(this instanceof C575800MbP);
    }

    public boolean R2(boolean z) {
        return z;
    }

    public int S2() {
        return -1;
    }

    public void U3(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public void V3(boolean z) {
    }

    public void X3(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.InterfaceC1702770uIq
    public Map<String, String> mobExt() {
        return null;
    }

    public boolean p3() {
        return this instanceof StoryGroupPFPViewHolder;
    }

    @Override // X.InterfaceC576170Mc0
    public View provideAllContentWallpaperMaskView() {
        return null;
    }

    @Override // X.InterfaceC576170Mc0
    public View provideTextContentContainer() {
        return null;
    }

    @Override // X.InterfaceC576170Mc0
    public Drawable provideTextDyDrawableBgIfNeed() {
        return null;
    }

    @Override // X.InterfaceC576170Mc0
    public View provideTextWallpaperMaskView() {
        return null;
    }

    public boolean v3() {
        return this instanceof GroupSplitBillViewHolder;
    }

    @Override // X.InterfaceC576170Mc0
    public final View getContentAndSireContainer() {
        return this.z;
    }

    @Override // X.InterfaceC576170Mc0
    public final View getContentView() {
        return this.y;
    }

    @Override // X.InterfaceC576170Mc0
    public final boolean getHighLight() {
        return this.p2;
    }

    @Override // X.InterfaceC576170Mc0
    public final SessionInfo getSessionInfo() {
        return this.n4;
    }

    @Override // X.InterfaceC576170Mc0
    public final C581270MkE styleConfigOverlay() {
        return this.u4;
    }

    public boolean y3() {
        return this.u2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x046f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x06ff  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x077d  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x078c  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x07a3  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x07c4  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x07e7  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0833  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0836  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x083a  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x083f  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0842  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0845  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0848  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x084b  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0850  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x085a  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x0882  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x08e6  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x0a20  */
    /* JADX WARN: Removed duplicated region for block: B:566:0x0a27  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:608:0x0ab8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:612:0x0ad4  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x0b5b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:669:0x0bf4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x025d  */
    /* JADX WARN: Type inference failed for: r4v252 */
    /* JADX WARN: Type inference failed for: r4v253 */
    /* JADX WARN: Type inference failed for: r4v64 */
    /* JADX WARN: Type inference failed for: r4v65, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v68 */
    /* JADX WARN: Type inference failed for: r4v69, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v208 */
    /* JADX WARN: Type inference failed for: r6v209 */
    /* JADX WARN: Type inference failed for: r6v210 */
    /* JADX WARN: Type inference failed for: r6v211 */
    /* JADX WARN: Type inference failed for: r6v49 */
    /* JADX WARN: Type inference failed for: r6v50, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARN: Type inference failed for: r6v53 */
    /* JADX WARN: Type inference failed for: r6v54, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v99 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g4(T r24, X.C1702080uHj r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 3063
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder.g4(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, X.0uHj):void");
    }

    public boolean L2() {
        return K2();
    }

    public C1702090uHk O2() {
        return new C1702090uHk();
    }

    public final void Q3() {
        InterfaceC1702130uHo interfaceC1702130uHo = this.H1;
        if (interfaceC1702130uHo != null) {
            interfaceC1702130uHo.forceHide();
        }
    }

    @Override // X.InterfaceC576170Mc0
    public final Message getCurrentMsg() {
        return Z2();
    }

    public float M2() {
        if (isMsgSender()) {
            return 1.0f;
        }
        return 0.0f;
    }

    public final Message Z2() {
        Message message = this.v1;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    public final InterfaceC1702370uIC g3() {
        return (InterfaceC1702370uIC) this.m4.getValue();
    }

    @Override // X.InterfaceC576170Mc0
    public final LifecycleOwner getLifecycleOwnerInSire() {
        Object context = this.itemView.getContext();
        if (context instanceof LifecycleOwner) {
            return (LifecycleOwner) context;
        }
        return null;
    }

    @Override // X.C08VK
    public final ViewStub getSendStatusStub() {
        return (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.e4x);
    }

    public final MessageCardRequestManager h3() {
        return (MessageCardRequestManager) this.o4.getValue();
    }

    public final InterfaceC1702120uHn j3() {
        return (InterfaceC1702120uHn) this.I4.getValue();
    }

    public final C1702090uHk l3() {
        return (C1702090uHk) this.l4.getValue();
    }

    public final boolean z3() {
        SessionInfo sessionInfo = this.n4;
        if (sessionInfo == null || sessionInfo.getChatType() != 6) {
            return false;
        }
        return true;
    }

    public ContentViewContainer N2() {
        View viewH2 = H2(R.id.content);
        if (viewH2 != null) {
            return new ContentViewContainer(viewH2);
        }
        return null;
    }

    public final String W2() {
        String conversationId;
        SessionInfo sessionInfo = this.n4;
        if (sessionInfo == null || (conversationId = sessionInfo.getConversationId()) == null) {
            return Z2().getConversationId();
        }
        return conversationId;
    }

    public void B3() {
        if (PlatformAbility.LIZIZ.getPerfOpt().LJJIII()) {
            return;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIL(Z2().getMsgType(), "im_vh_type");
        c1849320y7D.LJIL(1, "is_split");
        C1866710yZG.LJFF("im_view_holder_show", c1849320y7D.builder());
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String V2() {
        /*
            r2 = this;
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r2.n4
            if (r0 == 0) goto L33
            boolean r1 = r0.isThreadChat()
            r0 = 1
            if (r1 != r0) goto L33
        Lb:
            if (r0 == 0) goto L2a
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r1 = r2.n4
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo
            if (r0 == 0) goto L1d
            com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo r1 = (com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo) r1
            if (r1 == 0) goto L1d
            java.lang.String r0 = r1.getAttachedConversationId()
            if (r0 != 0) goto L29
        L1d:
            com.bytedance.im.core.model.Message r0 = r2.Z2()
            java.lang.String r0 = r0.getConversationId()
        L25:
            if (r0 != 0) goto L29
        L27:
            java.lang.String r0 = ""
        L29:
            return r0
        L2a:
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r2.n4
            if (r0 == 0) goto L27
            java.lang.String r0 = r0.getConversationId()
            goto L25
        L33:
            r0 = 0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder.V2():java.lang.String");
    }

    public final boolean a4() {
        MutableLiveData<Integer> mutableLiveDataLJIIZILJ;
        Integer value;
        AIChatStatusServiceLogic aIChatStatusServiceLogic = (AIChatStatusServiceLogic) this.E.getValue();
        if (aIChatStatusServiceLogic != null && (mutableLiveDataLJIIZILJ = aIChatStatusServiceLogic.LJIIZILJ()) != null && (value = mutableLiveDataLJIIZILJ.getValue()) != null && value.intValue() == 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC576170Mc0
    public boolean isMsgSender() {
        int consultRole;
        SessionInfo sessionInfo = this.n4;
        if (sessionInfo != null && true == sessionInfo.isConsultChat()) {
            SessionInfo sessionInfo2 = this.n4;
            if (sessionInfo2 instanceof IMConsultSessionInfo) {
                IMConsultSessionInfo iMConsultSessionInfo = (IMConsultSessionInfo) sessionInfo2;
                int i = C1858710yMM.LIZ;
                if (iMConsultSessionInfo != null) {
                    consultRole = (int) iMConsultSessionInfo.getConsultRole();
                } else {
                    consultRole = -1;
                }
                if (C1858710yMM.LIZJ(consultRole) && C1858710yMM.LIZLLL(C577070MdS.LIZJ(iMConsultSessionInfo, Z2()))) {
                    return true;
                }
                return y3();
            }
        }
        return y3();
    }

    @Override // X.InterfaceC576170Mc0, X.C08VK
    public final boolean isWallpaperFinalSet() {
        ChatWallpaperHelper chatWallpaperHelper;
        String conversationId;
        C581270MkE c581270MkE = this.u4;
        if ((c581270MkE != null && c581270MkE.LIZ != null) || ((chatWallpaperHelper = this.t4) != null && chatWallpaperHelper.LIZLLL())) {
            return true;
        }
        SessionInfo sessionInfo = this.n4;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        if (C558280LoF.LJFF(conversationId)) {
            return true;
        }
        return false;
    }

    public final int k3() {
        SessionInfo sessionInfo = this.n4;
        if (sessionInfo != null && sessionInfo.isInPadMode()) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ChatScreenSizeLogic chatScreenSizeLogic = (ChatScreenSizeLogic) RipsDslKt.getRipsService(context, ChatScreenSizeLogic.class, RipsScene.ChatRoom);
            if (chatScreenSizeLogic == null) {
                return ScreenUtils.getScreenWidth(this.itemView.getContext());
            }
            return chatScreenSizeLogic.LJIJI();
        }
        return ScreenUtils.getScreenWidth(this.itemView.getContext());
    }

    public final String m3() {
        Conversation conversationLJII;
        if (!x3(Z2()) && (conversationLJII = C1723450uqC.LIZ().LJII(Z2().getConversationId())) != null) {
            return ConversationExtKt.LJIL(conversationLJII);
        }
        return "";
    }

    @Override // X.AbstractViewOnClickListenerC1702500uIP
    public void onDetachedFromWindow() {
        AbstractC576280McB abstractC576280McB;
        C576290McC c576290McC = this.T1;
        if (c576290McC != null && (abstractC576280McB = c576290McC.LJII) != null) {
            abstractC576280McB.LJIIIZ();
        }
        ThreadExternalInfoView threadExternalInfoView = (ThreadExternalInfoView) this.B.getValue();
        if (threadExternalInfoView != null) {
            threadExternalInfoView.r = false;
            ThreadInfoServiceLogic threadInfoServiceLogicLJ = threadExternalInfoView.LJ();
            if (threadInfoServiceLogicLJ != null) {
                C1710020uUX o = threadExternalInfoView.f10664t;
                Intrinsics.checkNotNullParameter(o, "o");
                threadInfoServiceLogicLJ.h.remove(o);
            }
        }
        EventBusWrapper.unregister(this);
    }

    public final boolean w3() {
        SessionInfo sessionInfo;
        if (C226300nK.LIZ != 1 || !Intrinsics.areEqual(Z2().getExt().get("a:pic_reply_moment"), ProfileManager.VERSION) || (sessionInfo = this.n4) == null || !sessionInfo.isSingleChat()) {
            return false;
        }
        return true;
    }

    public void x2() {
        int i;
        EllipsizeLayout ellipsizeLayout = this.k;
        if (ellipsizeLayout != null) {
            ellipsizeLayout.setVisibility(8);
        }
        if (!p3()) {
            return;
        }
        EllipsizeLayout ellipsizeLayout2 = this.k;
        if (ellipsizeLayout2 != null) {
            if (isMsgSender()) {
                i = 8388613;
            } else {
                i = 8388611;
            }
            ellipsizeLayout2.setGravity(i);
        }
        EllipsizeLayout ellipsizeLayout3 = this.k;
        if (ellipsizeLayout3 != null) {
            ellipsizeLayout3.setVisibility(0);
        }
    }

    public final void D2() {
        String conversationId;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        SessionInfo sessionInfo = this.n4;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        if (C1702850uIy.LIZ(c20433414qfLIZ.LJII(conversationId), Z2(), this.n4)) {
            C1703060uJJ c1703060uJJ = new C1703060uJJ();
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c1703060uJJ.LIZ(context, y3());
            c1703060uJJ.LIZ.LJFF = true;
            boolean zIsWallpaperFinalSet = isWallpaperFinalSet();
            C1703070uJK c1703070uJK = c1703060uJJ.LIZ;
            c1703070uJK.LJI = zIsWallpaperFinalSet;
            ThreadExternalInfoView threadExternalInfoView = (ThreadExternalInfoView) this.B.getValue();
            if (threadExternalInfoView != null) {
                threadExternalInfoView.LIZJ(Z2(), c1703070uJK);
                return;
            }
            return;
        }
        ExViewStub exViewStub = (ExViewStub) this.B.getValue();
        if (exViewStub == null) {
            return;
        }
        exViewStub.setVisibility(8);
    }

    public void F2() {
        String conversationId;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        SessionInfo sessionInfo = this.n4;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        if (conversationLJII != null && ConversationExtKt.LLJLLIL(conversationLJII)) {
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            String conversationId2 = conversationLJII.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
            IMMember iMMemberLJII = GroupMemberManager.LJII(Z2().getSender(), conversationId2, "bindMemberTagUiData", null);
            if (iMMemberLJII != null) {
                w2(conversationLJII, iMMemberLJII);
                return;
            }
            GroupMemberTagContainer groupMemberTagContainer = this.H;
            if (groupMemberTagContainer == null) {
                return;
            }
            groupMemberTagContainer.setVisibility(8);
            return;
        }
        GroupMemberTagContainer groupMemberTagContainer2 = this.H;
        if (groupMemberTagContainer2 == null) {
            return;
        }
        groupMemberTagContainer2.setVisibility(8);
    }

    public boolean K2() {
        SessionInfo sessionInfo;
        String conversationId;
        if (Z2().isRecalled() || (sessionInfo = this.n4) == null || sessionInfo.isAuthorSupporterChat() || this.C1 == null) {
            return false;
        }
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        SessionInfo sessionInfo2 = this.n4;
        String conversationId2 = null;
        if (sessionInfo2 != null) {
            conversationId = sessionInfo2.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        if (sessionInfo.isGroupChat() && conversationLJII != null && conversationLJII.isDissolved() && C1838840xqJ.LIZIZ.LIZJ().LJ(conversationLJII)) {
            return false;
        }
        if (sessionInfo.isThreadChat()) {
            C20433414qf c20433414qfLIZ2 = C1723450uqC.LIZ();
            if (sessionInfo instanceof ThreadSessionInfo) {
                conversationId2 = sessionInfo.getConversationId();
            }
            Conversation conversationLJII2 = c20433414qfLIZ2.LJII(conversationId2);
            if (conversationLJII2 != null && conversationLJII2.isDissolved() && C1838840xqJ.LIZIZ.LIZJ().LJ(conversationLJII2)) {
                return false;
            }
        }
        return true;
    }

    public final void T3() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        if (this.P1) {
            if (this.L1 == null) {
                this.L1 = new C1702470uIM((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4q__res_0x7f0ac761));
            }
            C1702470uIM c1702470uIM = this.L1;
            if (c1702470uIM != null) {
                Message currentMessage = Z2();
                Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
                c1702470uIM.b = currentMessage;
            }
            C1702470uIM c1702470uIM2 = this.L1;
            if (c1702470uIM2 != null) {
                c1702470uIM2.setVisibility(0);
            }
            C1702470uIM c1702470uIM3 = this.L1;
            if (c1702470uIM3 != null) {
                boolean zIsWallpaperFinalSet = isWallpaperFinalSet();
                View parentView = c1702470uIM3.getParentView();
                if (parentView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.lay)) != null) {
                    if (zIsWallpaperFinalSet) {
                        i = R.drawable.im_bg_back_quick_reply_icon_wallpaper;
                    } else {
                        i = R.drawable.im_bg_back_quick_reply_icon;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(i);
                    return;
                }
                return;
            }
            return;
        }
        C1702470uIM c1702470uIM4 = this.L1;
        if (c1702470uIM4 == null) {
            return;
        }
        c1702470uIM4.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.InterfaceC1702180uHt U2() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r4.n4
            if (r0 == 0) goto L23
            boolean r1 = r0.isFormatChat()
            r0 = 1
            if (r1 != r0) goto L23
        Lb:
            java.lang.String r3 = "itemView"
            if (r0 == 0) goto L25
            com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService r1 = X.C1754270vdu.LJ()
            android.view.View r0 = r4.itemView
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            java.lang.Object r2 = r1.getFormatAIComponentDelegate(r0)
            boolean r0 = r2 instanceof X.InterfaceC1702180uHt
            if (r0 == 0) goto L43
            X.0uHt r2 = (X.InterfaceC1702180uHt) r2
            return r2
        L23:
            r0 = 0
            goto Lb
        L25:
            android.view.View r0 = r4.itemView
            android.content.Context r1 = r0.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.ss.android.ugc.aweme.RipsScene r0 = com.ss.android.ugc.aweme.RipsScene.ChatRoom
            com.ss.android.ugc.aweme.rips.InjectionAware r1 = com.ss.android.ugc.aweme.rips.RipsDslKt.closestInjectionAware(r1, r0)
            if (r1 == 0) goto L43
            com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.respcard.AIGuidanceComponent r2 = new com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.respcard.AIGuidanceComponent
            android.view.View r0 = r4.itemView
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            r2.<init>(r0, r1)
            return r2
        L43:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder.U2():X.0uHt");
    }

    public void r3() {
        if (j3() == null) {
            C1702090uHk c1702090uHkL3 = l3();
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            c1702090uHkL3.getClass();
            if (c1702090uHkL3.LIZJ == null) {
                ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4r3_res_0x7f0ac77f);
                if (viewStub != null) {
                    viewStub.inflate();
                }
                c1702090uHkL3.LIZJ = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.prd);
            }
            LinearLayout linearLayout = c1702090uHkL3.LIZJ;
            if (linearLayout != null) {
                c1702090uHkL3.LIZIZ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.y05);
                c1702090uHkL3.LIZLLL = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.y1k);
                c1702090uHkL3.LJ = new ViewOnAttachStateChangeListenerC1703170uJU(c1702090uHkL3.LIZIZ, c1702090uHkL3.LIZLLL);
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.y04);
                c1702090uHkL3.LIZ = imageView;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            }
            ViewOnAttachStateChangeListenerC1703170uJU viewOnAttachStateChangeListenerC1703170uJU = c1702090uHkL3.LJ;
            if (viewOnAttachStateChangeListenerC1703170uJU != null) {
                viewOnAttachStateChangeListenerC1703170uJU.d = c1702090uHkL3;
                return;
            }
            return;
        }
        InterfaceC1702120uHn interfaceC1702120uHnJ3 = j3();
        if (interfaceC1702120uHnJ3 == null) {
            return;
        }
        interfaceC1702120uHnJ3.LIZJ(this, this);
    }

    public final void t2() {
        View view;
        MessageEditManager messageEditManagerLJIILLIIL;
        Message messageLJ;
        z2(Z2());
        Message messageZ2 = Z2();
        MsgEditServiceLogic msgEditServiceLogic = this.b1;
        if (msgEditServiceLogic != null && (messageEditManagerLJIILLIIL = msgEditServiceLogic.LJIILLIIL()) != null && (messageLJ = messageEditManagerLJIILLIIL.LJ()) != null && messageLJ.getMsgId() == messageZ2.getMsgId()) {
            View view2 = (View) this.G3.getValue();
            if (view2 != null) {
                view2.setVisibility(0);
            }
        } else if (this.H3 && (view = (View) this.G3.getValue()) != null) {
            view.setVisibility(8);
        }
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = this.H0;
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(this.k4);
        }
    }

    public final ImAvatarImageView D3() {
        boolean zLJIJI;
        C1702080uHj c1702080uHj;
        C1702080uHj c1702080uHj2;
        C1702170uHs c1702170uHsLJII;
        C1702080uHj c1702080uHj3;
        C1702080uHj c1702080uHj4;
        C1702080uHj c1702080uHj5;
        C1702170uHs c1702170uHsLJII2;
        C1702080uHj c1702080uHj6;
        int iS2 = S2();
        if (iS2 != -1) {
            FrameLayout frameLayout = this.V2;
            if (frameLayout != null) {
                frameLayout.setVisibility(iS2);
            }
            FrameLayout frameLayout2 = this.o3;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(iS2);
            }
            T t2 = this.v2;
            if (t2 != null) {
                C1702080uHj c1702080uHj7 = t2.LIZLLL;
                if (c1702080uHj7 != null) {
                    c1702080uHj7.LJJJJZ = iS2;
                }
                C1702080uHj c1702080uHj8 = t2.LIZLLL;
                if (c1702080uHj8 != null) {
                    c1702080uHj8.LJJJJLL = iS2;
                    return null;
                }
                return null;
            }
            return null;
        }
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = this.H0;
        if (chatRoomStateServiceLogic != null) {
            zLJIJI = chatRoomStateServiceLogic.LJIJI(ChatRoomState.NORMAL);
        } else {
            zLJIJI = true;
        }
        int i = 4;
        if (isMsgSender()) {
            if (!zLJIJI) {
                FrameLayout frameLayout3 = this.V2;
                if (frameLayout3 != null) {
                    frameLayout3.setVisibility(8);
                }
                T t3 = this.v2;
                if (t3 != null && (c1702080uHj6 = t3.LIZLLL) != null) {
                    c1702080uHj6.LJJJJZ = 8;
                }
            } else {
                FrameLayout frameLayout4 = this.V2;
                if (frameLayout4 != null) {
                    frameLayout4.setVisibility(8);
                }
                T t4 = this.v2;
                if (t4 != null && (c1702080uHj4 = t4.LIZLLL) != null) {
                    c1702080uHj4.LJJJJZ = 8;
                }
            }
            T t5 = this.v2;
            if (t5 == null || (c1702170uHsLJII2 = t5.LJII()) == null || !c1702170uHsLJII2.LIZLLL) {
                i = 0;
            }
            FrameLayout frameLayout5 = this.o3;
            if (frameLayout5 != null) {
                frameLayout5.setVisibility(i);
            }
            T t6 = this.v2;
            if (t6 != null && (c1702080uHj5 = t6.LIZLLL) != null) {
                c1702080uHj5.LJJJJLL = i;
            }
            return this.H2;
        }
        if (!zLJIJI) {
            FrameLayout frameLayout6 = this.o3;
            if (frameLayout6 != null) {
                frameLayout6.setVisibility(8);
            }
            T t7 = this.v2;
            if (t7 != null && (c1702080uHj3 = t7.LIZLLL) != null) {
                c1702080uHj3.LJJJJLL = 8;
            }
        } else {
            FrameLayout frameLayout7 = this.o3;
            if (frameLayout7 != null) {
                frameLayout7.setVisibility(8);
            }
            T t8 = this.v2;
            if (t8 != null && (c1702080uHj = t8.LIZLLL) != null) {
                c1702080uHj.LJJJJLL = 8;
            }
        }
        T t9 = this.v2;
        if (t9 == null || (c1702170uHsLJII = t9.LJII()) == null || !c1702170uHsLJII.LIZLLL) {
            i = 0;
        }
        FrameLayout frameLayout8 = this.V2;
        if (frameLayout8 != null) {
            frameLayout8.setVisibility(i);
        }
        T t10 = this.v2;
        if (t10 != null && (c1702080uHj2 = t10.LIZLLL) != null) {
            c1702080uHj2.LJJJJZ = i;
        }
        return this.G2;
    }

    public final void R3() {
        boolean zLJIILLIIL;
        View view;
        int i;
        View view2;
        View view3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DressBubbleServiceLogic dressBubbleServiceLogic = this.u1;
        if (dressBubbleServiceLogic != null) {
            zLJIILLIIL = dressBubbleServiceLogic.LJIILLIIL(Z2());
        } else {
            zLJIILLIIL = false;
        }
        if (zLJIILLIIL && !Z2().isSelf() && Z2().getMsgId() != 0) {
            if (this.C == null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.k6q);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                ViewStub viewStub = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                if (viewStub == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dressBubbleBtnStb");
                    viewStub = null;
                }
                this.C = viewStub.inflate();
            }
            View view4 = this.C;
            if (view4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS40S0100000_2(this, 2427));
            }
            if (isWallpaperFinalSet()) {
                i = R.drawable.im_bg_back_quick_reply_icon_wallpaper;
            } else {
                i = R.drawable.im_bg_back_quick_reply_icon;
            }
            View view5 = this.C;
            if (view5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.laz)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(i);
            }
            View view6 = this.C;
            if ((view6 == null || view6.getVisibility() != 0) && (view2 = this.C) != null) {
                view2.setVisibility(0);
            }
            View view7 = this.C;
            if ((view7 == null || view7.getVisibility() != 0) && (view3 = this.C) != null) {
                view3.setVisibility(0);
            }
            DressBubbleServiceLogic dressBubbleServiceLogic2 = this.u1;
            if (dressBubbleServiceLogic2 != null) {
                dressBubbleServiceLogic2.LJIJJLI(Z2());
            }
            V3(true);
            return;
        }
        View view8 = this.C;
        if ((view8 == null || view8.getVisibility() != 8) && (view = this.C) != null) {
            view.setVisibility(8);
        }
        V3(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k2() {
        /*
            r4 = this;
            T extends com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx<? extends com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent> r0 = r4.v2
            r3 = 0
            if (r0 == 0) goto L91
            X.0uHs r0 = r0.LJII()
            if (r0 == 0) goto L91
            boolean r1 = r0.LIZLLL
            r0 = 1
            if (r1 != r0) goto L91
        L10:
            r1 = 8
            if (r0 == 0) goto L16
            r3 = 8
        L16:
            com.bytedance.im.core.model.Message r0 = r4.Z2()
            boolean r0 = X.C1705330uMy.LJFF(r0)
            if (r0 == 0) goto L82
            if (r3 != 0) goto L50
            android.widget.LinearLayout r0 = r4.f10479O
            if (r0 != 0) goto L50
            r0 = 2131381410(0x7f0a4ca2, float:1.8383136E38)
            android.view.View r1 = r4.H2(r0)
            android.view.ViewStub r1 = (android.view.ViewStub) r1
            r0 = 0
            if (r1 == 0) goto L7f
            android.view.View r2 = r1.inflate()
            if (r2 == 0) goto L80
            r1 = 2131363599(0x7f0a070f, float:1.8347011E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r1)
            android.widget.LinearLayout r1 = (android.widget.LinearLayout) r1
        L41:
            r4.f10479O = r1
            if (r2 == 0) goto L4e
            r0 = 2131363598(0x7f0a070e, float:1.834701E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = (com.bytedance.ies.dmt.ui.widget.DmtTextView) r0
        L4e:
            r4.P = r0
        L50:
            android.widget.LinearLayout r0 = r4.f10479O
            if (r0 == 0) goto L57
            r0.setVisibility(r3)
        L57:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r4.P
            if (r0 == 0) goto L5e
            r0.setVisibility(r3)
        L5e:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r4.P
            if (r2 == 0) goto L72
            android.view.View r0 = r4.itemView
            android.content.Context r1 = r0.getContext()
            r0 = 2131835675(0x7f113b1b, float:1.9304495E38)
            java.lang.String r0 = r1.getString(r0)
            r2.setText(r0)
        L72:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r4.P
            kotlin.jvm.internal.ALambdaS918S0100000_34 r1 = new kotlin.jvm.internal.ALambdaS918S0100000_34
            r0 = 502(0x1f6, float:7.03E-43)
            r1.<init>(r4, r0)
            r4.m4(r2, r1)
        L7e:
            return
        L7f:
            r2 = r0
        L80:
            r1 = r0
            goto L41
        L82:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r4.P
            if (r0 == 0) goto L89
            r0.setVisibility(r1)
        L89:
            android.widget.LinearLayout r0 = r4.f10479O
            if (r0 == 0) goto L7e
            r0.setVisibility(r1)
            return
        L91:
            r0 = 0
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder.k2():void");
    }

    public final void q2() {
        DmtTextView dmtTextView;
        C581260MkD c581260MkDLIZ;
        LinearLayout.LayoutParams layoutParams;
        int i;
        Message messageZ2 = Z2();
        boolean zY3 = y3();
        if (IMMsgPunishFoldSetting.LIZ() && (dmtTextView = this.r) != null) {
            dmtTextView.setVisibility(8);
            if (J2(messageZ2, zY3) && (c581260MkDLIZ = C581280MkF.LIZ(messageZ2)) != null) {
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C576790Md0.LJII(messageZ2, context);
                if (c581260MkDLIZ.LIZIZ == 1) {
                    Context context2 = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    C581280MkF.LIZJ(context2, c581260MkDLIZ);
                }
                dmtTextView.setVisibility(0);
                dmtTextView.setText(c581260MkDLIZ.LIZ);
                if (dmtTextView.getMaxWidth() <= 0) {
                    Context context3 = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    dmtTextView.setMaxWidth(C1743720vMt.LIZ(0, context3, false));
                }
                ViewGroup.LayoutParams layoutParams2 = dmtTextView.getLayoutParams();
                if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
                    if (zY3) {
                        i = 8388613;
                    } else {
                        i = 8388611;
                    }
                    layoutParams.gravity = i;
                    return;
                }
                C559630LqQ.LJFF("belowMsgNoticeTv's parent should be LinearLayout", false, false, false, 14);
            }
        }
    }

    @Override // X.AbstractViewOnClickListenerC1702500uIP
    public void unbind() {
        InterfaceC1702180uHt interfaceC1702180uHt;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<List<Long>> mutableLiveData2;
        ImAvatarImageView imAvatarImageView = this.G2;
        if (imAvatarImageView != null) {
            imAvatarImageView.f13802t = false;
        }
        ImAvatarImageView imAvatarImageView2 = this.H2;
        if (imAvatarImageView2 != null) {
            imAvatarImageView2.f13802t = false;
        }
        InterfaceC1702120uHn interfaceC1702120uHnJ3 = j3();
        if (interfaceC1702120uHnJ3 != null) {
            interfaceC1702120uHnJ3.LIZ(this, Z2());
        }
        C1702100uHl c1702100uHl = this.F4;
        if (c1702100uHl != null && c1702100uHl.LIZJ != null) {
            IMLog iMLog = IMLog.LIZ;
            c1702100uHl.LJFF = null;
            View view = c1702100uHl.LIZJ;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelRootView");
                view = null;
            }
            view.setVisibility(8);
        }
        InterfaceC1702130uHo interfaceC1702130uHo = this.H1;
        if (interfaceC1702130uHo != null) {
            interfaceC1702130uHo.unBind();
        }
        C576290McC c576290McC = this.T1;
        if (c576290McC != null) {
            c576290McC.LIZJ();
        }
        C1702470uIM c1702470uIM = this.L1;
        if (c1702470uIM != null) {
            c1702470uIM.b = null;
        }
        GroupMessageReplyServiceLogic groupMessageReplyServiceLogic = this.P0;
        if (groupMessageReplyServiceLogic != null && (mutableLiveData2 = groupMessageReplyServiceLogic.f) != null) {
            mutableLiveData2.removeObserver(this.H4);
        }
        DressBubbleServiceLogic dressBubbleServiceLogic = this.u1;
        if (dressBubbleServiceLogic != null && (mutableLiveData = dressBubbleServiceLogic.g) != null) {
            mutableLiveData.removeObserver(this.P3);
        }
        if (I2() && (interfaceC1702180uHt = this.K4) != null) {
            interfaceC1702180uHt.LIZ();
        }
        ThreadExternalInfoView threadExternalInfoView = (ThreadExternalInfoView) this.B.getValue();
        if (threadExternalInfoView != null) {
            threadExternalInfoView.LJII();
        }
        GroupMemberTagServiceLogic groupMemberTagServiceLogic = this.g1;
        if (groupMemberTagServiceLogic != null) {
            BasicViewHolder$tagUpdateObserver$1 observer = this.D4;
            Intrinsics.checkNotNullParameter(observer, "observer");
            groupMemberTagServiceLogic.n.remove(observer);
        }
        this.C1 = null;
        this.f10481Y = "";
        this.Z = "";
        this.v2 = null;
    }

    public final void K3() {
        Message messageZ2;
        BaseContent baseContent;
        SystemContent extContent;
        SystemContent.DialogKey[] dialogType;
        String conversationId;
        SystemContent extContent2;
        if (!z3() && ((messageZ2 = Z2()) == null || messageZ2.getMsgType() != 1007)) {
            BaseContent baseContent2 = this.C1;
            String strongTips = null;
            if (baseContent2 != null && (extContent2 = baseContent2.getExtContent()) != null) {
                strongTips = extContent2.getStrongTips();
            }
            if (!TextUtils.isEmpty(strongTips)) {
                EventBusWrapper.post(new C785130UkG(2, Z2()));
            }
            if (UnderAgeDialogShowExperiment.LIZ() && !y3() && (baseContent = this.C1) != null && (extContent = baseContent.getExtContent()) != null && (dialogType = extContent.getDialogType()) != null && dialogType.length != 0) {
                int key = dialogType[0].getKey();
                if (C1722320uoN.LIZ(key)) {
                    if (key == 3) {
                        C1754050vdY.LJ().LJLLLLLL(true);
                    }
                    SessionInfo sessionInfo = this.n4;
                    if (sessionInfo == null || (conversationId = sessionInfo.getConversationId()) == null) {
                        conversationId = "";
                    }
                    EventBusWrapper.post(new C1705310uMw(key, conversationId));
                }
            }
        }
        RecyclerView recyclerView = this.q4;
        if (recyclerView != null && recyclerView.getScrollState() == 0) {
            C1703230uJa c1703230uJa = C1702110uHm.LIZ;
            Message message = Z2();
            Intrinsics.checkNotNullParameter(message, "message");
            if (C1702110uHm.LIZ != null && C568800MCl.LJFF() && C1702110uHm.LIZIZ) {
                long msgId = message.getMsgId();
                long jLongValue = 0;
                if (msgId != 0) {
                    LruCache<Long, C1702140uHp> lruCache = C1702110uHm.LJFF;
                    C1702140uHp c1702140uHp = lruCache.get(Long.valueOf(msgId));
                    if (c1702140uHp == null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        message.getConversationType();
                        c1702140uHp = new C1702140uHp(jCurrentTimeMillis);
                    }
                    long j = 1000;
                    if (System.currentTimeMillis() - c1702140uHp.LIZ > C1702110uHm.LIZJ * j) {
                        c1702140uHp.LIZ = 0L;
                        c1702140uHp.LIZIZ = 0;
                        c1702140uHp.LIZ = System.currentTimeMillis();
                        c1702140uHp.LIZIZ = 1;
                        lruCache.put(Long.valueOf(msgId), c1702140uHp);
                        return;
                    }
                    int i = c1702140uHp.LIZIZ;
                    if (i > C1702110uHm.LIZLLL) {
                        C1702800uIt c1702800uIt = C1702110uHm.LJII;
                        if (c1702800uIt != null) {
                            c1702800uIt.getClass();
                            if (System.currentTimeMillis() - 0 >= 7000) {
                                LruCache<Long, Long> lruCache2 = C1702110uHm.LJI;
                                Long l = lruCache2.get(Long.valueOf(message.getMsgId()));
                                if (l != null) {
                                    jLongValue = l.longValue();
                                }
                                if (System.currentTimeMillis() - jLongValue <= C1702110uHm.LJ * j) {
                                    return;
                                }
                                lruCache2.put(Long.valueOf(message.getMsgId()), Long.valueOf(System.currentTimeMillis()));
                                InterfaceC1702230uHy interfaceC1702230uHy = C1702110uHm.LJIIIIZZ;
                                if (interfaceC1702230uHy == null) {
                                    return;
                                }
                                interfaceC1702230uHy.LIZ(message, c1702140uHp.LIZIZ);
                                return;
                            }
                        }
                        lruCache.remove(Long.valueOf(msgId));
                        return;
                    }
                    c1702140uHp.LIZIZ = i + 1;
                    lruCache.put(Long.valueOf(msgId), c1702140uHp);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractViewOnClickListenerC1702500uIP
    public void onAttachedToWindow() {
        int msgType;
        Object obj;
        ImDynamicPatch imDynamicPatch;
        String str;
        GroupMemberTagServiceLogic groupMemberTagServiceLogic;
        Set<Long> set;
        Set<Long> set2;
        boolean z;
        AbstractC576280McB abstractC576280McB;
        int i;
        SystemContent systemContent;
        C1702170uHs c1702170uHsLJII;
        C1702170uHs c1702170uHsLJII2;
        C1702170uHs c1702170uHsLJII3;
        BaseContent baseContent;
        BaseContent baseContent2;
        Message message;
        InterfaceC1718840uil bullet = PlatformAbility.LIZIZ.getBullet();
        T t2 = this.v2;
        int type = -1;
        if (t2 != null && (message = t2.LIZ) != null) {
            msgType = message.getMsgType();
        } else {
            msgType = -1;
        }
        T t3 = this.v2;
        if (t3 != null && (baseContent2 = (BaseContent) t3.LIZIZ) != null) {
            type = baseContent2.getType();
        }
        T t4 = this.v2;
        SystemContent extContent = null;
        if (t4 != null) {
            obj = t4.LIZIZ;
        } else {
            obj = null;
        }
        if (obj instanceof ImBulletViewContent) {
            if (t4 != null) {
                baseContent = (BaseContent) t4.LIZIZ;
            } else {
                baseContent = null;
            }
            Intrinsics.checkNotNull(baseContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent");
            imDynamicPatch = ((ImBulletViewContent) baseContent).getImDynamicPatch();
        } else {
            imDynamicPatch = null;
        }
        String strW2 = W2();
        if (strW2 == null) {
            strW2 = "";
        }
        bullet.LIZIZ(msgType, type, imDynamicPatch, strW2);
        C1727220uwH c1727220uwH = this.G4;
        if (c1727220uwH != null) {
            c1727220uwH.Yk1(Z2());
        }
        T t5 = this.v2;
        if (t5 != null && (c1702170uHsLJII3 = t5.LJII()) != null) {
            str = c1702170uHsLJII3.LIZ;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str) || G3()) {
            EventBusWrapper.register(this);
        }
        if (this.s != null) {
            T t6 = this.v2;
            if (t6 != null && (c1702170uHsLJII2 = t6.LJII()) != null) {
                i = c1702170uHsLJII2.LIZJ;
            } else {
                i = 0;
            }
            T t7 = this.v2;
            if (t7 != null && (c1702170uHsLJII = t7.LJII()) != null) {
                systemContent = c1702170uHsLJII.LIZIZ;
            } else {
                systemContent = null;
            }
            BaseContent baseContent3 = this.C1;
            if (baseContent3 != null && baseContent3.getExtContent() != null) {
                BaseContent baseContent4 = this.C1;
                if (baseContent4 != null) {
                    extContent = baseContent4.getExtContent();
                }
                MessageViewHelper.LJIIJ(extContent, i, Z2().getConversationId(), this.n4);
            } else if (systemContent != null) {
                MessageViewHelper.LJIIJ(systemContent, i, Z2().getConversationId(), this.n4);
            }
        }
        C1702300uI5.LIZ(new Runnable(this) { // from class: X.0urh
            public CallbackRunnable _d_p;
            public final /* synthetic */ BasicViewHolder<T> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Member member;
                GroupMemberFansValueTagModel fansValueInfo;
                List<GroupMemberLabelStruct> fansTagsList;
                BasicViewHolder<T> basicViewHolder = this.a;
                basicViewHolder.getClass();
                HashMap map = new HashMap();
                GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                String conversationId = basicViewHolder.Z2().getConversationId();
                if (conversationId == null) {
                    conversationId = "";
                }
                long sender = basicViewHolder.Z2().getSender();
                basicViewHolder.Z2().getSecSender();
                IMMember iMMemberLJIILL = GroupMemberManager.LJIILL(sender, null, conversationId, "groupChatPageReport");
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(basicViewHolder.Z2().getConversationId());
                if (iMMemberLJIILL != null) {
                    Member member2 = iMMemberLJIILL.getMember();
                    boolean z2 = true;
                    if ((member2 == null || member2.getRole() != GroupRole.MANAGER.getValue()) && ((member = iMMemberLJIILL.getMember()) == null || member.getRole() != GroupRole.OWNER.getValue())) {
                        z2 = false;
                    }
                    if (ConversationExtKt.LIZJ(conversationLJII)) {
                        map.put("to_user_id", String.valueOf(basicViewHolder.Z2().getSender()));
                        map.put("is_loyal_fans", "0");
                        map.put("is_live_fans", "0");
                        map.put("is_live_member", "0");
                        map.put("is_shopping_member", "0");
                        if (!z2 && (fansValueInfo = iMMemberLJIILL.getFansValueInfo()) != null && (fansTagsList = fansValueInfo.getFansTagsList()) != null) {
                            Iterator<T> it = fansTagsList.iterator();
                            while (it.hasNext()) {
                                int type2 = ((GroupMemberLabelStruct) it.next()).getType();
                                if (type2 == LabelType.HighValueFan.getValue()) {
                                    map.put("is_loyal_fans", ProfileManager.VERSION);
                                } else if (type2 == LabelType.LiveFans.getValue()) {
                                    map.put("is_live_fans", ProfileManager.VERSION);
                                } else if (type2 == LabelType.WebcastSubscribe.getValue()) {
                                    map.put("is_live_member", ProfileManager.VERSION);
                                } else if (type2 == LabelType.EcomSubscribe.getValue()) {
                                    map.put("is_shopping_member", ProfileManager.VERSION);
                                }
                            }
                        }
                        C1866710yZG.LJFF("group_fans_label_show", map);
                    }
                }
            }
        }, "NoticeInfo_onAttachedToWindow");
        C576290McC c576290McC = this.T1;
        if (c576290McC != null && (abstractC576280McB = c576290McC.LJII) != null) {
            abstractC576280McB.LJIIIIZZ();
        }
        ThreadExternalInfoView threadExternalInfoView = (ThreadExternalInfoView) this.B.getValue();
        if (threadExternalInfoView != null) {
            threadExternalInfoView.LJFF();
        }
        C562270Lug.LIZ(Z2());
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Message message2 = Z2();
        Intrinsics.checkNotNullParameter(message2, "message");
        if (C1729600v07.LJJIJIIJIL(message2)) {
            String conversationId = message2.getConversationId();
            String uuid = message2.getUuid();
            WeakHashMap<Context, Map<String, Set<String>>> weakHashMap = C576790Md0.LIZ;
            Intrinsics.checkNotNull(conversationId);
            Intrinsics.checkNotNull(uuid);
            if (!C576310McE.LIZIZ(weakHashMap, context, conversationId, uuid)) {
                C576310McE.LIZ(weakHashMap, context, conversationId, uuid);
                if (C577270Mdm.LJ(message2) && (message2.getMsgType() != 7 || C577270Mdm.LIZ(message2, context))) {
                    z = true;
                } else {
                    z = false;
                }
                ImTask.callInBackground("IMPunishFoldMob_tryMobRiskMessageShow", new ACallableS25S0110000_13(message2, z, 1));
            }
        }
        if (H3()) {
            C1705250uMq.LIZJ(Z2());
        }
        if (ImAddCardShowAndClickMobSettings.LIZ()) {
            C1710760uVj.LIZ(this.itemView.getContext()).LIZIZ(Z2());
        }
        if (IMDynamicMessageTrackSettings.LIZ()) {
            Map<String, C1705260uMr> map = C1705250uMq.LIZ;
            C1705250uMq.LIZIZ(Z2());
        }
        GroupMemberTagContainer groupMemberTagContainer = this.H;
        if (groupMemberTagContainer != null && groupMemberTagContainer.getVisibility() == 0 && (groupMemberTagServiceLogic = this.g1) != null && (set = groupMemberTagServiceLogic.r) != null && !set.contains(Long.valueOf(Z2().getSender()))) {
            GroupMemberTagServiceLogic groupMemberTagServiceLogic2 = this.g1;
            if (groupMemberTagServiceLogic2 != null && (set2 = groupMemberTagServiceLogic2.r) != null) {
                set2.add(Long.valueOf(Z2().getSender()));
            }
            GroupMemberTagContainer groupMemberTagContainer2 = this.H;
            if (groupMemberTagContainer2 != null) {
                groupMemberTagContainer2.LIZJ();
            }
        }
    }

    public void s3() {
        ViewGroup.LayoutParams layoutParams;
        ConstraintLayout.LayoutParams layoutParams2;
        GenericDraweeHierarchy hierarchy;
        GenericDraweeHierarchy hierarchy2;
        GenericDraweeHierarchy hierarchy3;
        this.c = (TextView) H2(R.id.l___res_0x7f0a52ac);
        this.r = (DmtTextView) H2(R.id.bvo);
        DmtTextView dmtTextView = (DmtTextView) H2(R.id.sdh);
        this.s = dmtTextView;
        if (dmtTextView != null) {
            dmtTextView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        if (((C1705690uNY) ShareMergeMsgPart3.LIZIZ.getValue()).LIZIZ() || !z3()) {
            this.f10483t = new C576320McF((ViewStub) H2(R.id.yf_), (ViewGroup) H2(R.id.vt3));
        }
        this.h = (DmtTextView) H2(R.id.user_name);
        this.i = (TextView) H2(R.id.wex);
        this.j = (ViewGroup) H2(R.id.user_name_container);
        this.k = (EllipsizeLayout) H2(R.id.qs7);
        this.l = (DuxTextView) H2(R.id.qs8);
        this.f10482m = (DuxTextView) H2(R.id.qs9);
        this.o = H2(R.id.e5k);
        this.p = H2(R.id.e4w);
        this.q = H2(R.id.b8b);
        AvatarImageView avatarImageView = (AvatarImageView) H2(R.id.avatar_iv);
        this.d = avatarImageView;
        if (avatarImageView != null && (hierarchy3 = avatarImageView.getHierarchy()) != null) {
            hierarchy3.setFadeDuration(0);
        }
        ImAvatarImageView imAvatarImageView = this.G2;
        if (imAvatarImageView != null && (hierarchy2 = imAvatarImageView.getHierarchy()) != null) {
            hierarchy2.setFadeDuration(0);
        }
        ImAvatarImageView imAvatarImageView2 = this.H2;
        if (imAvatarImageView2 != null && (hierarchy = imAvatarImageView2.getHierarchy()) != null) {
            hierarchy.setFadeDuration(0);
        }
        this.e = (CheckBox) H2(R.id.c9o);
        this.f = H2(R.id.og6);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.c9o);
        RecyclerView.LayoutParams layoutParams3 = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.u = (MsgTimeLayout) H2(R.id.k_8_res_0x7f0a4cb1);
        this.A = (DmtTextView) H2(R.id.extra_mention_tips);
        View viewH2 = H2(R.id._47__res_0x7f0aca14);
        this.v = viewH2;
        String str = C1720520ulT.LIZ;
        C1720520ulT.LIZJ(viewH2);
        this.w = H2(R.id._0e4_res_0x7f0aac30);
        this.z = H2(R.id.e3j);
        this.x = N2();
        this.n = H2(R.id.m9q);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZ.setTag(R.id.k_u_res_0x7f0a4ca3, Boolean.TRUE);
        }
        if (this.x != null) {
            C1703080uJL c1703080uJL = new C1703080uJL();
            this.R = c1703080uJL;
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            c1703080uJL.LIZJ(itemView);
        }
        View viewH22 = H2(R.id.content);
        if (viewH22 != null) {
            this.y = viewH22;
        }
        if (v3()) {
            View viewH23 = H2(R.id.content);
            if (viewH23 != null) {
                layoutParams = viewH23.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams) != null) {
                int dimensionPixelSize = C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070646);
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
                layoutParams2.matchConstraintMaxWidth = dimensionPixelSize;
                layoutParams2.matchConstraintDefaultWidth = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewH23, layoutParams2);
            }
        }
        ContentViewContainer contentViewContainer2 = this.x;
        if (contentViewContainer2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(contentViewContainer2.LIZ, new View.OnLongClickListener(this) { // from class: X.051f
                public final /* synthetic */ BasicViewHolder<T> a;

                {
                    this.a = this;
                }

                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, ViewOnLongClickListenerC13272051f.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(ViewOnLongClickListenerC13272051f viewOnLongClickListenerC13272051f, View view) {
                    boolean zHandleContentLongClick;
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC13272051f.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.BasicViewHolder$initView$3", "com_ss_android_ugc_aweme_im_business_chat_msgcell_BasicViewHolder$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    if (viewOnLongClickListenerC13272051f.a.a4()) {
                        zHandleContentLongClick = false;
                    } else {
                        BasicViewHolder<T> basicViewHolder = viewOnLongClickListenerC13272051f.a;
                        Intrinsics.checkNotNull(view);
                        zHandleContentLongClick = basicViewHolder.handleContentLongClick(view);
                    }
                    Boolean boolValueOf = Boolean.valueOf(zHandleContentLongClick);
                    if (boolValueOf != null) {
                        return boolValueOf.booleanValue();
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        this.F = (LinearLayout) H2(R.id.zz3);
        this.I = (DmtTextView) H2(R.id.k3v);
        this.H = (GroupMemberTagContainer) H2(R.id.qpj);
        this.G = (ViewGroup) H2(R.id.dz8);
        this.f10478J = (DmtTextView) H2(R.id.vi);
        this.P = (DmtTextView) H2(R.id.ac2);
        this.K = (DmtTextView) H2(R.id.eto);
        this.L = (DmtTextView) H2(R.id.kng);
        this.M = (RemoteImageView) H2(R.id.r4e);
        this.N = (RemoteImageView) H2(R.id.zev);
        this.b = H2(R.id.xth);
        ViewGroup.LayoutParams layoutParams4 = this.itemView.getLayoutParams();
        if (layoutParams4 instanceof RecyclerView.LayoutParams) {
            layoutParams3 = (RecyclerView.LayoutParams) layoutParams4;
        }
        this.Q = layoutParams3;
        C576320McF c576320McF = this.f10483t;
        if (c576320McF != null) {
            this.T1 = new C576290McC(c576320McF, this);
        }
        ContentViewContainer contentViewContainer3 = this.x;
        if (contentViewContainer3 != null) {
            ViewOnTouchListenerC1745780vQD gestureDetector = this.b4;
            Intrinsics.checkNotNullParameter(gestureDetector, "gestureDetector");
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(contentViewContainer3.LIZ, new ATListenerS445S0200000_13(gestureDetector, contentViewContainer3, 1));
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("confirmClickListener fail with type:");
            sb.append(this);
            CrashlyticsWrapper.log(4, "BasicViewHolder", StringBuilderCache.release(sb));
        }
        CheckBox checkBox = this.e;
        if (checkBox != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(checkBox, new CompoundButton.OnCheckedChangeListener(this) { // from class: X.0Mjm
                public final /* synthetic */ BasicViewHolder<T> a;

                {
                    this.a = this;
                }

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    BasicViewHolder<T> basicViewHolder = this.a;
                    InterfaceC581000Mjn interfaceC581000Mjn = basicViewHolder.s4;
                    if (interfaceC581000Mjn != null) {
                        interfaceC581000Mjn.handleMsgSelected(z, basicViewHolder.Z2());
                    }
                }
            });
        }
        AvatarImageView avatarImageView2 = this.d;
        if (avatarImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageView2, this);
        }
        AvatarImageView avatarImageView3 = this.d;
        if (avatarImageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(avatarImageView3, this);
        }
        this.G2 = (ImAvatarImageView) H2(R.id.bey);
        this.H2 = (ImAvatarImageView) H2(R.id.be0);
        this.P2 = (RemoteImageView) H2(R.id.m6e);
        this.T2 = (RemoteImageView) H2(R.id.m6f);
        this.V2 = (FrameLayout) H2(R.id.bdi);
        this.o3 = (FrameLayout) H2(R.id.bdj);
        W3(this.G2);
        W3(this.H2);
        DmtTextView dmtTextView2 = this.s;
        if (dmtTextView2 != null) {
            dmtTextView2.setTextSize(1, 12.0f);
        }
    }

    public void Y3(RecyclerView.LayoutParams layoutParams) {
        this.Q = layoutParams;
    }

    public void k4(int i) {
        View view = this.v;
        if (view != null) {
            C1707880uR5.LIZLLL(view);
        }
    }

    @Override // X.C08VK
    public final void onViewClick(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    /* JADX WARN: Incorrect return type in method signature: <T:Landroid/view/View;>(I)TT; */
    public final View H2(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, i);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return null;
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public int a3(Message message) {
        if (message != null) {
            return this.V;
        }
        return b3(3);
    }

    public boolean f4(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return message.getLocalExt().containsKey("show_unread_message_tips");
    }

    public boolean handleContentLongClick(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        return e4(v);
    }

    /* JADX WARN: Incorrect return type in method signature: <T:Lcom/ss/android/ugc/aweme/im/sdk/components/common/BaseImComponent;>(Ljava/lang/Class<TT;>;)TT; */
    public final BaseImComponent Y2(Class clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1719280ujT c1719280ujTLIZ = C1711330uWe.LIZ(context);
        if (c1719280ujTLIZ != null) {
            return c1719280ujTLIZ.LJIILJJIL(clazz);
        }
        return null;
    }

    public final int b3(int i) {
        if (IMExperienceOpt.LIZ(9)) {
            return (int) (this.f10480X * i);
        }
        return i * this.V;
    }

    public final int d3(int i) {
        if (IMExperienceOpt.LIZ(9)) {
            return (int) (this.W * i);
        }
        return i * this.U;
    }

    public final View h4(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, i);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewStub) {
            return ((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).inflate();
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void j4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!ABImAwemeReplyEmojiExp.LIZJ()) {
            return;
        }
        ((C1708670uSM) this.z4.getValue()).LJFF(isWallpaperFinalSet());
    }

    public final boolean x3(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            return true;
        }
        return false;
    }

    public static boolean t3(Message message) {
        if (!L4.contains(Integer.valueOf(message.getMsgType())) && !message.isRecalled()) {
            if (!C1731240v2l.LIZJ(message) || !C1729600v07.LJJIJIL(message) || !C1736770vBg.LJIIJJI(message)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1702330uI8
    public final ImAvatarImageView R0(String targetUid) {
        Intrinsics.checkNotNullParameter(targetUid, "targetUid");
        if (Intrinsics.areEqual(String.valueOf(Z2().getSender()), targetUid)) {
            if (Z2().isSelf()) {
                return this.H2;
            }
            return this.G2;
        }
        return null;
    }

    public InterfaceC1702130uHo T2(C1707170uPw c1707170uPw) {
        C1702200uHv c1702200uHv = InterfaceC1702130uHo.n1;
        SessionInfo sessionInfo = this.n4;
        C1702090uHk sendStatusManager = l3();
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c1702200uHv.getClass();
        Intrinsics.checkNotNullParameter(sendStatusManager, "sendStatusManager");
        if (sessionInfo != null && !(sessionInfo instanceof IMConsultSessionInfo) && !sessionInfo.isShareMerge()) {
            DmLikeExprViewWrapper dmLikeExprViewWrapper = (DmLikeExprViewWrapper) c1707170uPw.getParentView();
            if (dmLikeExprViewWrapper != null && dmLikeExprViewWrapper.getHasInit()) {
                return null;
            }
            return new DmLikePanel(c1707170uPw, sendStatusManager, this, context);
        }
        return null;
    }

    public final void W3(final ImAvatarImageView imAvatarImageView) {
        if (imAvatarImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(imAvatarImageView, this);
            GenericDraweeHierarchy hierarchy = imAvatarImageView.getHierarchy();
            if (hierarchy != null) {
                hierarchy.setFadeDuration(0);
            }
            if (C1725410utM.LIZ.LIZLLL(true)) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(imAvatarImageView, new ATListenerS640S0100000_34(new GestureDetectorCompat(this.itemView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.0MlC
                    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
                    public final boolean onSingleTapConfirmed(MotionEvent e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        IMLog2.LJIIJ(IMModuleTag.IM_TICKLE, "BasicViewHolder onSingleClick start", null);
                        this.a.onClick(imAvatarImageView);
                        return true;
                    }

                    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
                    public final boolean onDoubleTap(MotionEvent e) {
                        boolean z;
                        Intrinsics.checkNotNullParameter(e, "e");
                        IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
                        IMLog2.LJIIJ(iMModuleTag, "BasicViewHolder onDoubleClick start", null);
                        BasicViewHolder<SplitDataEx<? extends BaseContent>> basicViewHolder = this.a;
                        TickleServiceLogic tickleServiceLogic = basicViewHolder.p1;
                        if (tickleServiceLogic != null && tickleServiceLogic.LJIJJLI(imAvatarImageView, basicViewHolder.Z2())) {
                            z = true;
                        } else {
                            z = false;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("BasicViewHolder onDoubleClick end success: ");
                        sb.append(z);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        if (!z) {
                            this.a.onClick(imAvatarImageView);
                        }
                        return true;
                    }
                }), 17));
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imAvatarImageView, this);
            }
        }
    }

    @Override // X.InterfaceC576170Mc0
    public void onDeliverEvent(MotionEvent motionEvent) {
        if (!ImLongTouchScrollSwitchSetting.LIZ()) {
            return;
        }
        List<View> listLIZJ = g3().LIZJ();
        if (listLIZJ != null && this.C3 == null) {
            this.C3 = new C1718080uhX(listLIZJ, new InterfaceC1718340uhx() { // from class: X.0uXC
                @Override // X.InterfaceC1718340uhx
                public final void LIZJ(View touchedItemView) {
                    Intrinsics.checkNotNullParameter(touchedItemView, "touchedItemView");
                    touchedItemView.setSelected(false);
                }

                @Override // X.InterfaceC1718340uhx
                public final void LIZ(View touchedItemView) {
                    Intrinsics.checkNotNullParameter(touchedItemView, "touchedItemView");
                    AhaUtil.Companion.getClass();
                    C559490LqC c559490LqCVibrate = Hardware.LIZ.vibrate();
                    long jLIZ = ImLongTouchScrollTimeSetting.LIZ();
                    c559490LqCVibrate.getClass();
                    C559490LqC.LIZIZ(jLIZ);
                }

                @Override // X.InterfaceC1718340uhx
                public final void LIZIZ(View touchedItemView) {
                    Intrinsics.checkNotNullParameter(touchedItemView, "touchedItemView");
                    AhaUtil.Companion.getClass();
                    C559490LqC c559490LqCVibrate = Hardware.LIZ.vibrate();
                    long jLIZ = ImLongTouchScrollTimeSetting.LIZ();
                    c559490LqCVibrate.getClass();
                    C559490LqC.LIZIZ(jLIZ);
                    touchedItemView.setSelected(true);
                }
            });
        }
        C1718080uhX c1718080uhX = this.C3;
        if (c1718080uhX != null) {
            c1718080uhX.onLongTouchEvent(motionEvent);
        }
    }

    public boolean A3(Message message) {
        if (message == null) {
            return false;
        }
        int msgType = message.getMsgType();
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = this.H0;
        if (chatRoomStateServiceLogic == null || !chatRoomStateServiceLogic.LJIJI(ChatRoomState.MULTI_CHOOSE)) {
            return true;
        }
        InterfaceC1709500uTh interfaceC1709500uTh = this.S;
        if ((interfaceC1709500uTh != null && !interfaceC1709500uTh.LJJ()) || this.H0.LJIJJ(Z2())) {
            return false;
        }
        String[] strArr = C0MWX.LIZ;
        String[] strArr2 = C0MWX.LIZ;
        if (strArr2 == null || strArr2.length == 0) {
            return true;
        }
        return !ArraysKt___ArraysKt.contains(strArr2, String.valueOf(msgType));
    }

    public void L3(ChatRoomState chatRoomState) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(chatRoomState, "chatRoomState");
        z2(Z2());
        D3();
        ChatRoomState chatRoomState2 = ChatRoomState.NORMAL;
        if (chatRoomState == chatRoomState2) {
            i = 0;
        } else {
            i = 8;
        }
        View view = this.f;
        if (view != null) {
            if (chatRoomState == chatRoomState2) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            view.setVisibility(i2);
        }
        View view2 = this.o;
        if (view2 != null) {
            view2.setVisibility(i);
        }
        View view3 = this.p;
        if (view3 != null) {
            view3.setVisibility(i);
        }
        if (isMsgSender() && chatRoomState == chatRoomState2) {
            View view4 = this.b;
            if (view4 != null) {
                view4.setVisibility(0);
                return;
            }
            return;
        }
        View view5 = this.b;
        if (view5 == null) {
            return;
        }
        view5.setVisibility(8);
    }

    @Override // X.InterfaceC576170Mc0
    public final boolean doubleTap(MotionEvent e) {
        InterfaceC1709500uTh interfaceC1709500uTh;
        String conversationId;
        InterfaceC1702130uHo interfaceC1702130uHo;
        Intrinsics.checkNotNullParameter(e, "e");
        if (!P2() || z3() || (interfaceC1709500uTh = this.S) == null || !interfaceC1709500uTh.LJFF()) {
            return true;
        }
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        SessionInfo sessionInfo = this.n4;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        if (!C1719030uj4.LIZ(c20433414qfLIZ.LJII(conversationId)) && !CommonExtKt.LJJJLL(Z2()) && !C1731290v2q.LJIIL(Z2()) && (interfaceC1702130uHo = this.H1) != null) {
            interfaceC1702130uHo.LIZJ(Float.valueOf(e.getRawX()), Float.valueOf(e.getRawY()));
        }
        return true;
    }

    public final void e3(IMMember iMMember) {
        DmtTextView dmtTextView = this.I;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        DmtTextView dmtTextView2 = this.f10478J;
        if (dmtTextView2 != null) {
            dmtTextView2.setVisibility(8);
        }
        DmtTextView dmtTextView3 = this.K;
        if (dmtTextView3 != null) {
            dmtTextView3.setVisibility(8);
        }
        DmtTextView dmtTextView4 = this.L;
        if (dmtTextView4 != null) {
            dmtTextView4.setVisibility(8);
        }
        RemoteImageView remoteImageView = this.M;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(8);
        }
        RemoteImageView remoteImageView2 = this.N;
        if (remoteImageView2 != null) {
            remoteImageView2.setVisibility(8);
        }
        GroupMemberTagContainer groupMemberTagContainer = this.H;
        if (groupMemberTagContainer != null) {
            groupMemberTagContainer.setVisibility(8);
        }
        LinearLayout linearLayout = this.F;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        GroupMemberTagServiceLogic groupMemberTagServiceLogic = this.g1;
        if (groupMemberTagServiceLogic != null) {
            long sender = Z2().getSender();
            String secSender = Z2().getSecSender();
            Intrinsics.checkNotNullExpressionValue(secSender, "getSecSender(...)");
            groupMemberTagServiceLogic.LJJI(sender, secSender, "BasicViewHolder-getGroupMemberTag", new ALambdaS481S0200000_8((BasicViewHolder) this, iMMember, (IMMember) 54));
        }
    }

    public final boolean e4(View v) {
        boolean z;
        Intrinsics.checkNotNullParameter(v, "v");
        InterfaceC1709500uTh interfaceC1709500uTh = this.S;
        if (interfaceC1709500uTh == null) {
            return false;
        }
        SessionInfo sessionInfo = this.n4;
        if (sessionInfo != null && sessionInfo.isThreadRoot()) {
            return false;
        }
        SessionInfo sessionInfo2 = this.n4;
        if (sessionInfo2 != null && sessionInfo2.isConsultChat()) {
            z = true;
        } else {
            z = false;
        }
        AbstractC1707130uPs hadesRoom = null;
        if (z) {
            if (!K2()) {
                return false;
            }
            InterfaceC1702370uIC interfaceC1702370uICG3 = g3();
            Message messageZ2 = Z2();
            BaseContent baseContent = this.C1;
            InterfaceC1702130uHo interfaceC1702130uHo = this.H1;
            if (interfaceC1702130uHo != null) {
                hadesRoom = interfaceC1702130uHo.getHadesRoom();
            }
            interfaceC1702370uICG3.LIZLLL(v, interfaceC1709500uTh, messageZ2, baseContent, hadesRoom, null, null);
            return true;
        }
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = this.H0;
        if ((chatRoomStateServiceLogic != null && !chatRoomStateServiceLogic.LJIJI(ChatRoomState.NORMAL)) || !K2()) {
            return false;
        }
        InterfaceC1702370uIC interfaceC1702370uICG32 = g3();
        Message messageZ22 = Z2();
        BaseContent baseContent2 = this.C1;
        InterfaceC1702130uHo interfaceC1702130uHo2 = this.H1;
        if (interfaceC1702130uHo2 != null) {
            hadesRoom = interfaceC1702130uHo2.getHadesRoom();
        }
        interfaceC1702370uICG32.LIZLLL(v, interfaceC1709500uTh, messageZ22, baseContent2, hadesRoom, null, null);
        return true;
    }

    public void n4(Message msg) {
        C1702080uHj c1702080uHj;
        C1702080uHj c1702080uHj2;
        C1702080uHj c1702080uHj3;
        View view;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (z3()) {
            return;
        }
        T t2 = this.v2;
        if (t2 != null) {
            c1702080uHj = t2.LIZLLL;
        } else {
            c1702080uHj = null;
        }
        if (c1702080uHj != null && c1702080uHj.LJJLIIIIJ) {
            int i = c1702080uHj.LJJI;
            if (i == 0) {
                View view2 = this.v;
                if (view2 != null) {
                    C1707880uR5.LJFF(view2);
                    return;
                }
                return;
            }
            if (i != 8 || (view = this.v) == null) {
                return;
            }
            C1707880uR5.LIZLLL(view);
            return;
        }
        j4(msg);
        if (R2(isWallpaperFinalSet())) {
            View view3 = this.v;
            if (view3 != null) {
                C1707880uR5.LJFF(view3);
            }
            T t3 = this.v2;
            if (t3 == null || (c1702080uHj3 = t3.LIZLLL) == null) {
                return;
            }
            c1702080uHj3.LJJI = 0;
            return;
        }
        View view4 = this.v;
        if (view4 != null) {
            C1707880uR5.LIZLLL(view4);
        }
        T t4 = this.v2;
        if (t4 == null || (c1702080uHj2 = t4.LIZLLL) == null) {
            return;
        }
        c1702080uHj2.LJJI = 8;
    }

    @Subscribe
    public final void onHidden(C970290bFQ event) {
        String conversationId;
        int i;
        C1702080uHj c1702080uHj;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            if (Z2() == null) {
                return;
            }
            String str = event.LIZIZ;
            Message messageZ2 = Z2();
            if (messageZ2 != null) {
                conversationId = messageZ2.getConversationId();
            } else {
                conversationId = null;
            }
            if (Intrinsics.areEqual(str, conversationId) && event.LIZ) {
                if (f4(Z2())) {
                    i = 0;
                } else {
                    i = 8;
                }
                T t2 = this.v2;
                if (t2 != null && (c1702080uHj = t2.LIZLLL) != null) {
                    c1702080uHj.LJJIIJZLJL = i;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.bas56", "ohid", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void c4(int i) {
        C1707340uQD c1707340uQD;
        View parentView;
        if (ABImAwemeReplyEmojiExp.LIZJ()) {
            AwemeReplyEmojiListViewModel awemeReplyEmojiListViewModel = (AwemeReplyEmojiListViewModel) this.y4.getValue();
            SessionInfo sessionInfo = this.n4;
            Message msg = Z2();
            AdapterController<Message> adapterController = this.p4;
            if (adapterController != null) {
                adapterController.switchPositionInAdapter(getAdapterPosition());
            }
            awemeReplyEmojiListViewModel.getClass();
            Intrinsics.checkNotNullParameter(msg, "msg");
            Lazy<Integer> lazy = AwemeReplyEmojiListViewModel.k;
            if (!C1705520uNH.LIZIZ(sessionInfo)) {
                IMLog.i("会话类型不支持，无需规避");
            } else {
                C1708260uRh value = awemeReplyEmojiListViewModel.bl1().getValue();
                if (value != null && value.LIZ == msg.getMsgId()) {
                    IMLog.i("命中同一个msg，需规避");
                    return;
                }
            }
        }
        SessionInfo sessionInfo2 = this.n4;
        if (sessionInfo2 == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindReceiver showBackReply ");
        sb.append(Z2().getIndex());
        IMLog.i(StringBuilderCache.release(sb));
        C1707340uQD c1707340uQD2 = null;
        if (this.w4 == null) {
            Message curMsg = Z2();
            Intrinsics.checkNotNullParameter(curMsg, "curMsg");
            if (C1731680v3T.LJII(curMsg)) {
                c1707340uQD2 = new C1707340uQD();
            }
            this.w4 = c1707340uQD2;
        }
        C1707340uQD c1707340uQD3 = this.w4;
        if (c1707340uQD3 != null) {
            Message messageZ2 = Z2();
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            c1707340uQD3.LIZJ(sessionInfo2, messageZ2, itemView, isWallpaperFinalSet(), new ALambdaS865S0100000_34(this, 398));
        }
        C1702160uHr c1702160uHr = (C1702160uHr) this.A4.getValue();
        if (c1702160uHr != null && (c1707340uQD = this.w4) != null) {
            C1708530uS8 c1708530uS8 = c1707340uQD.LIZIZ;
            if (c1708530uS8 != null) {
                Intrinsics.checkNotNull(c1708530uS8);
                parentView = c1708530uS8.getParentView();
            } else {
                C1707360uQF c1707360uQF = c1707340uQD.LIZ;
                if (c1707360uQF == null) {
                    return;
                } else {
                    parentView = c1707360uQF.getParentView();
                }
            }
            if (parentView != null) {
                c1702160uHr.LIZIZ.add(parentView);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o3(boolean r4) {
        /*
            r3 = this;
            android.widget.LinearLayout r0 = r3.F
            if (r0 != 0) goto L7e
            if (r4 == 0) goto L7e
            r0 = 2131381424(0x7f0a4cb0, float:1.8383165E38)
            android.view.View r1 = r3.H2(r0)
            android.view.ViewStub r1 = (android.view.ViewStub) r1
            r0 = 0
            if (r1 == 0) goto L8b
            android.view.View r2 = r1.inflate()
            if (r2 == 0) goto L8c
            r1 = 2131405104(0x7f0aa930, float:1.8431194E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r1)
            android.widget.LinearLayout r1 = (android.widget.LinearLayout) r1
        L21:
            r3.F = r1
            if (r2 == 0) goto L89
            r1 = 2131369458(0x7f0a1df2, float:1.8358895E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r1)
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
        L2e:
            r3.G = r1
            if (r2 == 0) goto L87
            r1 = 2131381019(0x7f0a4b1b, float:1.8382343E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r1)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = (com.bytedance.ies.dmt.ui.widget.DmtTextView) r1
        L3b:
            r3.I = r1
            if (r2 == 0) goto L85
            r1 = 2131390153(0x7f0a6ec9, float:1.840087E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r1)
            com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagContainer r1 = (com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagContainer) r1
        L48:
            r3.H = r1
            if (r2 == 0) goto L83
            r1 = 2131362746(0x7f0a03ba, float:1.8345281E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r1)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = (com.bytedance.ies.dmt.ui.widget.DmtTextView) r1
        L55:
            r3.f10478J = r1
            if (r2 == 0) goto L81
            r1 = 2131380277(0x7f0a4835, float:1.8380838E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r1)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = (com.bytedance.ies.dmt.ui.widget.DmtTextView) r1
        L62:
            r3.L = r1
            if (r2 == 0) goto L7f
            r1 = 2131392355(0x7f0a7763, float:1.8405335E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r1)
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r1 = (com.ss.android.ugc.aweme.base.ui.RemoteImageView) r1
        L6f:
            r3.M = r1
            if (r2 == 0) goto L7c
            r0 = 2131404251(0x7f0aa5db, float:1.8429463E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = (com.ss.android.ugc.aweme.base.ui.RemoteImageView) r0
        L7c:
            r3.N = r0
        L7e:
            return
        L7f:
            r1 = r0
            goto L6f
        L81:
            r1 = r0
            goto L62
        L83:
            r1 = r0
            goto L55
        L85:
            r1 = r0
            goto L48
        L87:
            r1 = r0
            goto L3b
        L89:
            r1 = r0
            goto L2e
        L8b:
            r2 = r0
        L8c:
            r1 = r0
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder.o3(boolean):void");
    }

    @Override // X.AbstractViewOnClickListenerC1702500uIP, android.view.View.OnClickListener
    public void onClick(View v) throws JSONException {
        SessionInfo sessionInfo;
        String conversationId;
        String str;
        ViewEventTracker.onViewClick(v);
        Intrinsics.checkNotNullParameter(v, "v");
        if (C1373505Ja.LIZIZ(v, 1200L)) {
            return;
        }
        super.onClick(v);
        if ((!Intrinsics.areEqual(v, this.d) && !Intrinsics.areEqual(v, this.G2) && !Intrinsics.areEqual(v, this.H2)) || TextUtils.isEmpty(this.Z) || (sessionInfo = this.n4) == null) {
            return;
        }
        if ((sessionInfo.isAuthorSupporterChat() && !C1709030uSw.LIZJ()) || (sessionInfo instanceof IMConsultSessionInfo) || a4()) {
            return;
        }
        if (C1709040uSx.LJIILL(Z2()) && MsgExtKt.LIZIZ(Z2())) {
            return;
        }
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (SingleAIDoubleHelper.LJ(context, sessionInfo, Z2())) {
            return;
        }
        boolean zLIZIZ = MsgExtKt.LIZIZ(Z2());
        String str2 = "";
        if (zLIZIZ) {
            conversationId = MsgExtKt.getMergeShareCardConId(Z2());
            if (conversationId == null) {
                conversationId = "";
            }
        } else {
            conversationId = Z2().getConversationId();
        }
        Bundle bundle = new Bundle();
        if (zLIZIZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        bundle.putString("im_share_merge_scene", str);
        Gson gson = C1743770vMy.LIZ;
        C1743770vMy.LIZLLL(this.Z, conversationId, false, "scene_conversation", bundle);
        new C1854550yFe();
        C1854550yFe.LJIJ(this.Z, "", "pair");
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        String conversationId2 = Z2().getConversationId();
        if (conversationId2 != null) {
            str2 = conversationId2;
        }
        long sender = Z2().getSender();
        Z2().getSecSender();
        new C1854550yFe().LJIILJJIL(this.Z, "chat", "click_head", C1854550yFe.LJJI(GroupMemberManager.LJI(sender, str2, "enterPersonalDetail-getFansTag")));
    }

    @Override // X.AbstractViewOnClickListenerC1702500uIP, android.view.View.OnLongClickListener
    public final boolean onLongClick(View v) {
        Message messageZ2;
        InterfaceC1702290uI4 interfaceC1702290uI4;
        InterfaceC1702720uIl interfaceC1702720uIlLIZ;
        GroupChatPanelApiAdapter groupChatPanelApiAdapter;
        Intrinsics.checkNotNullParameter(v, "v");
        if (Intrinsics.areEqual(v, this.d) || Intrinsics.areEqual(v, this.G2) || Intrinsics.areEqual(v, this.H2)) {
            SessionInfo sessionInfo = this.n4;
            if (sessionInfo == null) {
                return false;
            }
            GroupChatComponent groupChatComponent = (GroupChatComponent) Y2(GroupChatComponent.class);
            if ((groupChatComponent != null && (groupChatPanelApiAdapter = groupChatComponent.h) != null && groupChatPanelApiAdapter.LIZIZ()) || (messageZ2 = Z2()) == null) {
                return false;
            }
            if (!y3() && (sessionInfo.isGroupChat() || sessionInfo.isThreadChat())) {
                GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                String conversationId = sessionInfo.getConversationId();
                long sender = messageZ2.getSender();
                messageZ2.getSecSender();
                GroupMemberManager.LJIIIIZZ(sender, new ALambdaS507S0200000_34((BasicViewHolder) this, messageZ2, (Message) 66), conversationId, "IMLongClickListener-TYPE_ITEM_AVATAR");
            } else if (sessionInfo.isSingleChat() && C1719990ukc.LIZIZ.LIZIZ().LIZ(Z2()) && (interfaceC1702290uI4 = this.r4) != null && (interfaceC1702720uIlLIZ = interfaceC1702290uI4.LIZ()) != null) {
                String strValueOf = String.valueOf(Z2().getSender());
                Z2().getSecSender();
                interfaceC1702720uIlLIZ.LIZ(strValueOf, null, Z2());
                return true;
            }
        }
        return true;
    }

    @Override // X.InterfaceC1702260uI1
    public final void resendMsg(Message message) {
        SingleSessionInfo singleSessionInfo;
        SingleSessionInfo singleSessionInfo2;
        Intrinsics.checkNotNullParameter(message, "message");
        if (y3() && !z3() && message.getMsgStatus() != 1 && message.getMsgStatus() != 2) {
            SessionInfo sessionInfo = this.n4;
            RunnableC1705560uNL runnableC1705560uNLLIZLLL = null;
            if (sessionInfo != null && sessionInfo.getChatType() != 3 && sessionInfo.getChatType() != 10 && sessionInfo.getChatType() != 5 && sessionInfo.getChatType() != 7) {
                IMUser singleChatFromUser = sessionInfo.getSingleChatFromUser();
                if ((message.getMsgType() != 2 && !C1729600v07.LJJJIL(message)) || ((singleChatFromUser != null && singleChatFromUser.getFollowerStatus() == 1) || (((sessionInfo instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo) != null && singleSessionInfo.getStrangerCanSendPic()) || IMUserExtKt.LJIIIIZZ(singleChatFromUser)))) {
                    if (C1729600v07.LJJJJ(message) && (singleChatFromUser == null || singleChatFromUser.getFollowStatus() != 2)) {
                        SessionInfo sessionInfo2 = this.n4;
                        if ((!(sessionInfo2 instanceof SingleSessionInfo) || (singleSessionInfo2 = (SingleSessionInfo) sessionInfo2) == null || !singleSessionInfo2.getStrangerCanSendPic()) && !IMUserExtKt.LJIIIIZZ(singleChatFromUser)) {
                            UIUtils.displayToast(this.itemView.getContext(), R.string.__res_0x7f1145d7);
                            return;
                        }
                    }
                } else {
                    UIUtils.displayToast(this.itemView.getContext(), R.string.__res_0x7f1145d4);
                    return;
                }
            }
            ABMediaMessageFailureOpt.LIZ.getClass();
            if (ABMediaMessageFailureOpt.LJ(message)) {
                return;
            }
            Context context = this.itemView.getContext();
            InterfaceC1702290uI4 interfaceC1702290uI4 = this.r4;
            if (interfaceC1702290uI4 != null) {
                runnableC1705560uNLLIZLLL = interfaceC1702290uI4.LIZLLL(message);
            }
            ACListenerS541S0100000_13 aCListenerS541S0100000_13 = new ACListenerS541S0100000_13(runnableC1705560uNLLIZLLL, 5);
            C0X1W.LIZLLL(context, R.string.__res_0x7f11430a, R.string.__res_0x7f113bee, aCListenerS541S0100000_13, R.string.__res_0x7f1148a1, aCListenerS541S0100000_13);
        }
    }

    public final void u2(String str) {
        boolean z;
        String conversationId;
        String strLJIIJ;
        Member member;
        String alias;
        C1702170uHs c1702170uHsLJII;
        if (this.n4 == null) {
            return;
        }
        Conversation conversationLJIJ = C1754270vdu.LIZLLL().LJIJ(str);
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        T t2 = this.v2;
        if (t2 != null && (c1702170uHsLJII = t2.LJII()) != null) {
            c1702170uHsLJII.LIZ = String.valueOf(Z2().getSender());
        }
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        long sender = Z2().getSender();
        Z2().getSecSender();
        GroupMemberManager.LJIILL(sender, new ALambdaS257S0300000_34((BasicViewHolder) this, booleanRef, (Ref.BooleanRef) conversationLJIJ, (Conversation) 9), str, "BasicViewHolder-bindGroupUserNew");
        if (!booleanRef.element) {
            LinearLayout linearLayout = this.F;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            TextView textView = this.i;
            if (textView != null) {
                textView.setVisibility(8);
            }
            boolean z2 = false;
            if (y3()) {
                Message messageZ2 = Z2();
                getPosition();
                if (this.n4 != null) {
                    if (conversationLJIJ != null && (member = conversationLJIJ.getMember()) != null && (alias = member.getAlias()) != null && alias.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    UrlModel avatarThumb = null;
                    if (z) {
                        strLJIIJ = conversationLJIJ.getMember().getAlias();
                    } else {
                        IMUser iMUser = this.b2;
                        if (conversationLJIJ != null) {
                            conversationId = conversationLJIJ.getConversationId();
                        } else {
                            conversationId = null;
                        }
                        strLJIIJ = C1729700v0H.LJIIJ(null, iMUser, conversationId);
                    }
                    IMUser iMUser2 = this.b2;
                    if (iMUser2 != null) {
                        avatarThumb = iMUser2.getAvatarThumb();
                    }
                    Intrinsics.checkNotNull(strLJIIJ);
                    m2(messageZ2, avatarThumb, strLJIIJ, "avatar-bindGroupUserNewRealWait");
                    if (conversationLJIJ != null && ConversationExtKt.LJLLILLLL(conversationLJIJ) && conversationLJIJ.isMember()) {
                        z2 = true;
                    }
                    G2(messageZ2, strLJIIJ, z2);
                    return;
                }
                return;
            }
            if (conversationLJIJ != null && ConversationExtKt.LJLLILLLL(conversationLJIJ) && conversationLJIJ.isMember()) {
                z2 = true;
            }
            G2(Z2(), "", z2);
        }
    }

    public final void z2(Message message) {
        boolean z;
        boolean zLJIIL;
        CheckBox checkBox;
        Drawable drawable;
        LiveData<Set<Message>> selectedData;
        Set<Message> value;
        InterfaceC581000Mjn interfaceC581000Mjn = this.s4;
        if (interfaceC581000Mjn != null && (selectedData = interfaceC581000Mjn.getSelectedData()) != null && (value = selectedData.getValue()) != null && value.contains(Z2())) {
            z = true;
        } else {
            z = false;
        }
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = this.H0;
        if (chatRoomStateServiceLogic == null || !chatRoomStateServiceLogic.LJIJI(ChatRoomState.NORMAL)) {
            ChatRoomStateServiceLogic chatRoomStateServiceLogic2 = this.H0;
            if (chatRoomStateServiceLogic2 != null && chatRoomStateServiceLogic2.LJIJI(ChatRoomState.MULTI_CHOOSE)) {
                zLJIIL = L2();
            } else {
                ChatRoomStateServiceLogic chatRoomStateServiceLogic3 = this.H0;
                if (chatRoomStateServiceLogic3 != null && chatRoomStateServiceLogic3.LJIJI(ChatRoomState.REPORT)) {
                    zLJIIL = true ^ C1731290v2q.LJIIL(Z2());
                }
            }
            if (zLJIIL && A3(message)) {
                View view = this.f;
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS50S0100000_13(this, 128));
                }
                View view2 = this.g;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                CheckBox checkBox2 = this.e;
                if (checkBox2 != null) {
                    checkBox2.setChecked(z);
                }
                if (!z3() && (checkBox = this.e) != null) {
                    if (!TiktokSkinHelper.isNightMode() && !isWallpaperFinalSet()) {
                        drawable = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_selector_bg_select_msg);
                    } else {
                        drawable = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_selector_bg_select_msg_not_day);
                    }
                    checkBox.setBackground(drawable);
                }
                View view3 = this.g;
                if (view3 != null) {
                    ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (message.getConversationType() == IMEnum.ConversationType.GROUP_CHAT && !y3()) {
                        marginLayoutParams.topMargin = this.T;
                    } else {
                        marginLayoutParams.topMargin = 0;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, marginLayoutParams);
                    return;
                }
                return;
            }
        }
        View view4 = this.g;
        if (view4 != null) {
            view4.setVisibility(8);
        }
        View view5 = this.f;
        if (view5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void l4(X.C1702080uHj r15) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder.l4(X.0uHj):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x01f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q3(com.bytedance.im.core.model.Message r10) {
        /*
            Method dump skipped, instructions count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder.q3(com.bytedance.im.core.model.Message):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v82, types: [com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder$tagUpdateObserver$1] */
    /* JADX WARN: Type inference failed for: r0v83, types: [X.0uHq] */
    public BasicViewHolder(View itemView) throws Resources.NotFoundException {
        Boolean bool;
        boolean zBooleanValue;
        InterfaceC1702720uIl interfaceC1702720uIlLIZ;
        long conversationShortId;
        Message message;
        Message message2;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(itemView, 400));
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(itemView, 399));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS559S0200000_34((BasicViewHolder) this, itemView, (View) 34));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f060198);
        this.f10481Y = "";
        this.Z = "";
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        RipsScene ripsScene = RipsScene.ChatRoom;
        this.H0 = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(context, ChatRoomStateServiceLogic.class, ripsScene);
        Context context2 = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.L0 = (ListLogicApi) RipsDslKt.getRipsService(context2, ListLogicApi.class, ripsScene);
        Context context3 = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        this.P0 = (GroupMessageReplyServiceLogic) RipsDslKt.getRipsService(context3, GroupMessageReplyServiceLogic.class, ripsScene);
        Context context4 = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        this.V0 = (ChatListStillServiceLogic) RipsDslKt.getRipsService(context4, ChatListStillServiceLogic.class, ripsScene);
        Context context5 = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        this.b1 = (MsgEditServiceLogic) RipsDslKt.getRipsService(context5, MsgEditServiceLogic.class, ripsScene);
        Context context6 = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        this.g1 = (GroupMemberTagServiceLogic) RipsDslKt.getRipsService(context6, GroupMemberTagServiceLogic.class, ripsScene);
        Context context7 = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
        this.p1 = (TickleServiceLogic) RipsDslKt.getRipsService(context7, TickleServiceLogic.class, ripsScene);
        Context context8 = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
        this.u1 = (DressBubbleServiceLogic) RipsDslKt.getRipsService(context8, DressBubbleServiceLogic.class, ripsScene);
        C0MZ8 c0mz8 = new C0MZ8();
        this.V1 = c0mz8;
        this.b2 = IMUser.Companion.fromUser(C0FQE.LIZIZ());
        Object tag = itemView.getTag(R.id.ow);
        Long lValueOf = null;
        if (tag instanceof Boolean) {
            bool = (Boolean) tag;
        } else {
            bool = null;
        }
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.g2 = zBooleanValue;
        this.y2 = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(itemView, 295));
        this.G3 = LazyKt__LazyJVMKt.lazy(new ALambdaS559S0200000_34((BasicViewHolder) this, itemView, (View) 35));
        this.P3 = new AObjectS171S0100000_34(this, 63);
        this.V3 = new C579280Mh1(this, itemView);
        InterfaceC1745750vQA interfaceC1745750vQA = new InterfaceC1745750vQA(this) { // from class: X.0Mh2
            public final /* synthetic */ BasicViewHolder<T> LIZ;

            @Override // X.InterfaceC1745750vQA
            public final /* synthetic */ void LIZ(MotionEvent motionEvent) {
            }

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC1745750vQA
            public void onDeliverEvent(MotionEvent motionEvent) {
                this.LIZ.onDeliverEvent(motionEvent);
            }

            @Override // X.InterfaceC1745750vQA
            public final void LIZIZ(MotionEvent event) throws Throwable {
                Intrinsics.checkNotNullParameter(event, "event");
                this.LIZ.V3.onSingleTapConfirmed(event);
            }

            @Override // X.InterfaceC1745750vQA
            public final void onDoubleClick(MotionEvent currentDownEvent) {
                Intrinsics.checkNotNullParameter(currentDownEvent, "currentDownEvent");
                this.LIZ.doubleTap(currentDownEvent);
            }
        };
        Context context9 = itemView.getContext();
        Intrinsics.checkNotNull(context9, "null cannot be cast to non-null type android.app.Activity");
        this.b4 = new ViewOnTouchListenerC1745780vQD((Activity) context9, interfaceC1745750vQA);
        this.k4 = new AObjectS151S0100000_13(this, 53);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.l4 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS865S0100000_34(this, 397));
        this.m4 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS844S0100000_13(this, 293));
        this.n4 = (SessionInfo) InjectionViewModelKt.LIZJ(this, "sessionInfo");
        this.o4 = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 294));
        this.p4 = (AdapterController) InjectionViewModelKt.LIZJ(this, "DelegateAdapter");
        this.q4 = (RecyclerView) InjectionViewModelKt.LIZJ(this, "recycler_view");
        InterfaceC1702290uI4 interfaceC1702290uI4 = (InterfaceC1702290uI4) InjectionViewModelKt.LIZJ(this, "message_handle_compatible");
        this.r4 = interfaceC1702290uI4;
        this.s4 = (InterfaceC581000Mjn) InjectionViewModelKt.LIZJ(this, "multi_choose_click");
        this.t4 = (ChatWallpaperHelper) InjectionViewModelKt.LIZJ(this, "chat_wallpaper_helper");
        this.u4 = (C581270MkE) InjectionViewModelKt.LIZJ(this, "style_config_overlay");
        if (interfaceC1702290uI4 != null) {
            interfaceC1702720uIlLIZ = interfaceC1702290uI4.LIZ();
        } else {
            interfaceC1702720uIlLIZ = null;
        }
        this.v4 = interfaceC1702720uIlLIZ;
        this.y4 = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(itemView, 394));
        this.z4 = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 393));
        this.A4 = LazyKt__LazyJVMKt.lazy(new ALambdaS559S0200000_34((BasicViewHolder) this, itemView, (View) 36));
        this.C4 = new LinkedHashSet();
        this.D4 = new InterfaceC1702730uIm(this) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder$tagUpdateObserver$1
            public final /* synthetic */ BasicViewHolder<T> LIZ;

            @Override // X.InterfaceC1702730uIm
            public final void onUpdate() {
                GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                String strV2 = this.LIZ.V2();
                long sender = this.LIZ.Z2().getSender();
                this.LIZ.Z2().getSecSender();
                GroupMemberManager.LJIILL(sender, new ALambdaS918S0100000_34((BasicViewHolder) this.LIZ, 529), strV2, "BasicViewHolder-tagUpdateObserver");
            }

            {
                this.LIZ = this;
            }
        };
        this.E4 = new InterfaceC1702310uI6() { // from class: X.0uHq
            @Override // X.InterfaceC1702310uI6
            public final InterfaceC2170908Vs C(Message message3, C2171008Vt stateContext) {
                Intrinsics.checkNotNullParameter(message3, "message");
                Intrinsics.checkNotNullParameter(stateContext, "stateContext");
                return new InterfaceC2170908Vs() { // from class: X.0ufE
                    @Override // X.InterfaceC2170908Vs
                    public final void LJIILIIL() {
                    }

                    @Override // X.InterfaceC2170908Vs
                    public final void LJIILJJIL(FragmentActivity fragmentActivity, Message msg) {
                        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
                        Intrinsics.checkNotNullParameter(msg, "msg");
                    }

                    @Override // X.InterfaceC2170808Vr
                    public final Disposable LJIIIIZZ(Function1<? super C1717290ugG, Unit> onNext) {
                        Intrinsics.checkNotNullParameter(onNext, "onNext");
                        Disposable disposableSubscribe = BehaviorSubject.createDefault(new C1717290ugG((ReadSendStateKey) null, (Message) null, 7)).subscribe();
                        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                        return disposableSubscribe;
                    }
                };
            }
        };
        this.H4 = new AObjectS151S0100000_13(this, 54);
        this.I4 = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 395));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(itemView, 396));
        this.J4 = lazy;
        this.K4 = U2();
        if (!(this instanceof SystemViewHolder)) {
            boolean z = this instanceof GroupMuteGuideViewHolder;
        }
        this.T = (int) UIUtils.dip2Px(this.itemView.getContext(), 8.0f);
        UIUtils.dip2Px(this.itemView.getContext(), 3.0f);
        this.U = (int) UIUtils.dip2Px(this.itemView.getContext(), 2.0f);
        this.V = (int) UIUtils.dip2Px(this.itemView.getContext(), 2.0f);
        this.W = DuxUnitExtensionKt.LJ(2);
        this.f10480X = DuxUnitExtensionKt.LJ(2);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f0600fd);
        String str = this.Z;
        String str2 = this.f10481Y;
        T t2 = this.v2;
        if (t2 != null && (message2 = t2.LIZ) != null) {
            lValueOf = Long.valueOf(message2.getMsgId());
        }
        T t3 = this.v2;
        if (t3 != null && (message = t3.LIZ) != null) {
            conversationShortId = message.getConversationShortId();
        } else {
            conversationShortId = 0;
        }
        this.x2 = C581290MkG.LIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, str, str2, lValueOf, Long.valueOf(conversationShortId), null, null);
        s3();
        if (this.g2 && !z3()) {
            final ReadStateUIService readStateUIService = (ReadStateUIService) lazy.getValue();
            if (readStateUIService != null) {
                readStateUIService.LIZJ(this, new C0MT0() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder$initReadStateController$1$1
                    /* JADX WARN: Type inference failed for: r3v0, types: [X.0MYD] */
                    @Override // X.C0MT0
                    public final C0MYI LLJ(BasicViewHolder<?> vh, C2171008Vt stateContext) {
                        Intrinsics.checkNotNullParameter(vh, "vh");
                        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
                        ReadStateUIService readStateUIService2 = readStateUIService;
                        final View itemView2 = this.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        BasicViewHolder<SplitDataEx<? extends BaseContent>> basicViewHolder = this;
                        final SessionInfo sessionInfo = basicViewHolder.n4;
                        Message messageZ2 = basicViewHolder.Z2();
                        final ALambdaS918S0100000_34 aLambdaS918S0100000_34 = new ALambdaS918S0100000_34((BasicViewHolder) this, 528);
                        readStateUIService2.getClass();
                        ?? r3 = new C08VK() { // from class: X.0MYD
                            @Override // X.C08VK
                            public final ViewStub getSendStatusStub() {
                                ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id._4r2_res_0x7f0ac77e);
                                if (viewStub != null) {
                                    viewStub.setLayoutResource(R.layout.__res_0x7f0d1afe);
                                    return viewStub;
                                }
                                return null;
                            }

                            @Override // X.C08VK
                            public final boolean isWallpaperFinalSet() {
                                String conversationId;
                                SessionInfo sessionInfo2 = sessionInfo;
                                if (sessionInfo2 != null && (conversationId = sessionInfo2.getConversationId()) != null) {
                                    return C558280LoF.LJII(conversationId);
                                }
                                return false;
                            }

                            @Override // X.C08VK
                            public final void onViewClick(View v) {
                                Intrinsics.checkNotNullParameter(v, "v");
                                aLambdaS918S0100000_34.invoke(v);
                            }
                        };
                        IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("initializer ");
                        sb.append(readStateUIService2.LIZIZ.LIZIZ);
                        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                        if (messageZ2 != null && C539450Kyy.LIZLLL(messageZ2)) {
                            return new OnceSeeReadStateUI(r3, readStateUIService2.LIZIZ, readStateUIService2.LIZ, sessionInfo);
                        }
                        return new ReadStateUI(r3, readStateUIService2.LIZIZ, readStateUIService2.LIZ, sessionInfo);
                    }
                });
            }
            r3();
            C1702090uHk c1702090uHkL3 = l3();
            ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 2428);
            c1702090uHkL3.getClass();
            ImageView imageView = c1702090uHkL3.LIZIZ;
            if (imageView != null) {
                Intrinsics.checkNotNull(imageView);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, aCListenerS40S0100000_2);
                c0mz8.LJIIJ(c1702090uHkL3.LIZIZ);
            } else {
                ImageView imageView2 = c1702090uHkL3.LIZ;
                if (imageView2 == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, aCListenerS40S0100000_2);
                c0mz8.LJIIJ(c1702090uHkL3.LIZ);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x014c  */
    @org.greenrobot.eventbus.Subscribe(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onUserUpdate(X.C1853250yDY r8) {
        /*
            Method dump skipped, instructions count: 532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder.onUserUpdate(X.0yDY):void");
    }

    public InterfaceC2170908Vs C(Message message, C2171008Vt stateContext) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
        return new ReadSendStatusController(this);
    }

    public C0MYI LLJ(BasicViewHolder<?> vh, C2171008Vt stateContext) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
        return new ReadSendStatusUI(vh, stateContext);
    }

    public InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C575070MaE(context, message, baseContent, y3());
    }

    public InterfaceC1709710uU2 provideHandler(Message message, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new DefaultLongClickHandler(context, message, baseContent);
    }

    public final boolean F3(Message message, boolean z) {
        ThreadInfoServiceLogic threadInfoServiceLogic;
        ThreadInfoServiceLogic threadInfoServiceLogic2;
        ListLogicApi listLogicApi = this.L0;
        if (listLogicApi != null && listLogicApi.supportThread()) {
            if (z && (((threadInfoServiceLogic = (ThreadInfoServiceLogic) this.D.getValue()) == null || !threadInfoServiceLogic.LJIILLIIL(Z2())) && ((threadInfoServiceLogic2 = (ThreadInfoServiceLogic) this.D.getValue()) == null || !threadInfoServiceLogic2.LJIILLIIL(message)))) {
                return true;
            }
            return false;
        }
        return z;
    }

    public boolean J2(Message curMsg, boolean z) {
        Intrinsics.checkNotNullParameter(curMsg, "curMsg");
        if (!C1729600v07.LJJIJIIJIL(curMsg) || curMsg.isRecalled() || curMsg.isDeleted()) {
            return false;
        }
        if (z && curMsg.getMsgStatus() == 3) {
            return false;
        }
        Object value = this.y2.getValue();
        SessionInfo sessionInfo = this.n4;
        value.getClass();
        if (MessageAdvTipsViewModel.Yk1(curMsg, sessionInfo)) {
            return false;
        }
        return true;
    }

    public int c3(Message message, boolean z) {
        int iIntValue;
        int iD3;
        Integer num;
        MsgTimeLayout msgTimeLayout;
        Number numberValueOf;
        int iIntValue2 = 0;
        if (message != null) {
            if (F3(message, z)) {
                iD3 = this.U;
            } else {
                iD3 = d3(7);
            }
        } else {
            int iD32 = d3(8);
            ChatListStillServiceLogic chatListStillServiceLogic = this.V0;
            if (chatListStillServiceLogic != null && (num = chatListStillServiceLogic.d) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            iD3 = iD32 + iIntValue;
        }
        if (IMExperienceOpt.LIZ(9) && (msgTimeLayout = this.u) != null && msgTimeLayout.getVisibility() == 0) {
            MsgTimeLayout msgTimeLayout2 = this.u;
            if (msgTimeLayout2 != null) {
                numberValueOf = Integer.valueOf(msgTimeLayout2.getPaddingTop());
            } else {
                numberValueOf = Float.valueOf(DuxUnitExtensionKt.LJ(2));
            }
            iIntValue2 = numberValueOf.intValue();
        }
        return iD3 - iIntValue2;
    }

    public final void l2(Conversation conversation, IMMember iMMember) {
        C1702080uHj c1702080uHj;
        String activeTag;
        DmtTextView dmtTextView = this.f10478J;
        T t2 = this.v2;
        if (t2 != null) {
            c1702080uHj = t2.LIZLLL;
        } else {
            c1702080uHj = null;
        }
        if (ConversationExtKt.LIZLLL(conversation)) {
            if (iMMember == null || (activeTag = iMMember.getActiveTag(conversation)) == null) {
                activeTag = "";
            }
            if (TextUtils.isEmpty(activeTag)) {
                if (dmtTextView != null) {
                    dmtTextView.setVisibility(8);
                }
                if (c1702080uHj != null) {
                    c1702080uHj.LJJIZ = 8;
                }
            } else {
                if (dmtTextView != null) {
                    dmtTextView.setVisibility(0);
                }
                if (c1702080uHj != null) {
                    c1702080uHj.LJJIZ = 0;
                }
                if (dmtTextView != null) {
                    dmtTextView.setText(activeTag);
                }
                if (c1702080uHj != null) {
                    c1702080uHj.LJJIL = activeTag;
                }
                if (ConversationExtKt.LJLLLL(conversation)) {
                    DmtTextView dmtTextView2 = this.f10478J;
                    if (dmtTextView2 == null) {
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS9S0300000_8(this, conversation, iMMember, 1));
                    return;
                }
            }
        } else {
            IMLog.i("bindActiveStatusTagIfNot:因不满足条件,GONE掉");
            if (dmtTextView != null) {
                dmtTextView.setVisibility(8);
            }
            if (c1702080uHj != null) {
                c1702080uHj.LJJIZ = 8;
            }
        }
        DmtTextView dmtTextView3 = this.f10478J;
        if (dmtTextView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView3, null);
        }
    }

    public final void m4(TextView textView, Function1<? super Integer, Unit> function1) {
        String conversationId;
        Boolean boolValueOf;
        SessionInfo sessionInfo = this.n4;
        C1702080uHj c1702080uHj = null;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        SessionInfo sessionInfo2 = this.n4;
        if (sessionInfo2 != null) {
            boolValueOf = Boolean.valueOf(sessionInfo2.getFromHalfScreen());
        } else {
            boolValueOf = null;
        }
        if (C1722330uoO.LIZ(boolValueOf, conversationId)) {
            Boolean boolValueOf2 = Boolean.valueOf(C1722330uoO.LIZ);
            T t2 = this.v2;
            if (t2 != null) {
                c1702080uHj = t2.LIZLLL;
            }
            C1722330uoO.LJII(textView, boolValueOf2, c1702080uHj);
            return;
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060198);
        if (textView != null) {
            textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        if (function1 == null) {
            return;
        }
        function1.invoke(Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
    }

    public final void o2(ImAvatarImageView imAvatarImageView, IMUser iMUser) {
        RemoteImageView remoteImageView;
        C1702080uHj c1702080uHj;
        C1702080uHj c1702080uHj2;
        SessionInfo sessionInfo = this.n4;
        if (sessionInfo == null) {
            return;
        }
        if (Intrinsics.areEqual(imAvatarImageView, this.G2)) {
            remoteImageView = this.P2;
        } else {
            remoteImageView = this.T2;
        }
        if (C1705330uMy.LJ(Z2(), sessionInfo, iMUser, y3())) {
            if (remoteImageView != null) {
                remoteImageView.setVisibility(0);
            }
            C562980Lvp.LIZ(this.itemView.getContext(), remoteImageView);
            T t2 = this.v2;
            if (t2 != null && (c1702080uHj2 = t2.LIZLLL) != null) {
                c1702080uHj2.LJJJLL = 0;
            }
            if (t2 != null && (c1702080uHj = t2.LIZLLL) != null) {
                c1702080uHj.LJJJLZIJ = 1;
            }
            if ((imAvatarImageView instanceof ImAvatarImageView) && imAvatarImageView != null) {
                imAvatarImageView.LJIIL(6.5f, 2.0f, true);
                return;
            }
            return;
        }
        if (remoteImageView != null) {
            remoteImageView.setVisibility(8);
        }
        T t3 = this.v2;
        if (t3 != null) {
            C1702080uHj c1702080uHj3 = t3.LIZLLL;
            if (c1702080uHj3 != null) {
                c1702080uHj3.LJJJLL = 8;
            }
            C1702080uHj c1702080uHj4 = t3.LIZLLL;
            if (c1702080uHj4 != null) {
                c1702080uHj4.LJJJLZIJ = -1;
            }
        }
        if (!(imAvatarImageView instanceof ImAvatarImageView) || imAvatarImageView == null) {
            return;
        }
        imAvatarImageView.LJIIL(0.0f, 2.0f, false);
    }

    public final void w2(Conversation conversation, IMMember iMMember) {
        SessionInfo sessionInfo;
        SessionInfo sessionInfo2;
        String conversationId;
        if (ConversationExtKt.LLJLLIL(conversation)) {
            e3(iMMember);
            GroupMemberTagServiceLogic groupMemberTagServiceLogic = this.g1;
            if (groupMemberTagServiceLogic != null) {
                BasicViewHolder$tagUpdateObserver$1 observer = this.D4;
                Intrinsics.checkNotNullParameter(observer, "observer");
                groupMemberTagServiceLogic.n.add(observer);
                return;
            }
            return;
        }
        if (!ConversationExtKt.LJ(conversation) || (((sessionInfo = this.n4) != null && sessionInfo.isThreadRoot()) || ((sessionInfo2 = this.n4) != null && sessionInfo2.isThreadChat()))) {
            if (iMMember == null) {
                return;
            }
            v2(conversation, iMMember);
            return;
        }
        if (iMMember != null && iMMember.activeInfoValid() && iMMember.clubInfoValid() && iMMember.fansValueInfoValid()) {
            C2(conversation, iMMember);
            return;
        }
        SessionInfo sessionInfo3 = this.n4;
        if (sessionInfo3 == null || (conversationId = sessionInfo3.getConversationId()) == null) {
            conversationId = "";
        }
        boolean zY3 = y3();
        long sender = Z2().getSender();
        String secSender = Z2().getSecSender();
        Intrinsics.checkNotNullExpressionValue(secSender, "getSecSender(...)");
        f3(conversationId, zY3, sender, secSender, conversation, iMMember);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void C3(T r9, X.C1702080uHj r10) throws org.json.JSONException {
        /*
            r8 = this;
            if (r10 == 0) goto Led
            boolean r1 = r10.LJJLIIIIJ
            r0 = 1
            if (r1 != r0) goto Led
        L7:
            r4 = 0
            if (r0 == 0) goto Le
            boolean r0 = r10.LJ
            if (r0 == 0) goto L1f
        Le:
            com.bytedance.im.core.model.Message r3 = r8.Z2()
            kotlin.jvm.internal.ALambdaS610S0200000_34 r2 = new kotlin.jvm.internal.ALambdaS610S0200000_34
            r0 = 22
            r2.<init>(r8, r10, r0)
            r1 = 4
            java.lang.String r0 = "enterprise_show_company_message"
            X.C571090MLg.LJI(r3, r0, r4, r2, r1)
        L1f:
            X.0uwH r0 = r8.G4
            if (r0 != 0) goto L3d
            boolean r0 = r8 instanceof X.C1732540v4r
            if (r0 == 0) goto L3d
            android.view.View r0 = r8.itemView
            android.content.Context r1 = r0.getContext()
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L3d
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            if (r1 == 0) goto L3d
            float r0 = X.C1727220uwH.b
            X.0uwH r0 = X.C1707040uPj.LIZ(r1)
            r8.G4 = r0
        L3d:
            com.bytedance.im.core.model.Message r6 = r9.LIZ
            boolean r0 = r8.g2
            if (r0 != 0) goto Le6
            X.0v74 r1 = X.C1733910v74.a
            int r0 = r6.getMsgType()
            r1.getClass()
            boolean r0 = X.C1733910v74.LIZJ(r0)
            if (r0 == 0) goto Le6
            java.lang.String r0 = r6.getUuid()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Le6
            java.lang.String r0 = r6.getUuid()
            java.lang.String r3 = "getUuid(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            android.util.LruCache<java.lang.String, X.0uHw> r4 = X.C1733910v74.b
            java.lang.Object r2 = r4.get(r0)
            X.0uHw r2 = (X.C1702210uHw) r2
            if (r2 == 0) goto L7d
            java.lang.Long r0 = r2.LIZIZ
            if (r0 != 0) goto L7d
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.LIZIZ = r0
        L7d:
            java.lang.String r0 = r6.getUuid()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            java.lang.Object r7 = r4.get(r0)
            X.0uHw r7 = (X.C1702210uHw) r7
            if (r7 == 0) goto Ld9
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            java.lang.String r1 = "message_type"
            int r0 = r6.getMsgType()
            r5.put(r1, r0)
            java.lang.String r2 = "from_user_id"
            long r0 = r6.getSender()
            r5.put(r2, r0)
            boolean r0 = X.C20456814uR.LIZIZ(r6)
            if (r0 == 0) goto Lea
            java.lang.String r1 = "group"
        Lab:
            java.lang.String r0 = "chat_type"
            r5.put(r0, r1)
            boolean r1 = r6.isSelf()
            java.lang.String r0 = "is_from_me"
            r5.put(r0, r1)
            java.lang.Long r0 = r7.LIZIZ
            if (r0 == 0) goto Le7
            long r2 = r0.longValue()
            java.lang.Long r0 = r7.LIZ
            if (r0 == 0) goto Le7
            long r0 = r0.longValue()
            long r2 = r2 - r0
        Lca:
            java.lang.String r0 = "render_cell_cost"
            r5.put(r0, r2)
            java.lang.String r0 = "duration"
            r5.put(r0, r2)
            java.lang.String r0 = "im_media_performance_receive"
            X.C1866710yZG.LJI(r0, r5)
        Ld9:
            java.lang.String r1 = r6.getUuid()
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto Le6
            r4.remove(r1)
        Le6:
            return
        Le7:
            r2 = -1
            goto Lca
        Lea:
            java.lang.String r1 = "private"
            goto Lab
        Led:
            r0 = 0
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder.C3(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, X.0uHj):void");
    }

    @Override // X.InterfaceC576170Mc0
    public final void bindExtraMentionTips(String str, float f) {
        String conversationId;
        Boolean boolValueOf;
        C579250Mgy c579250Mgy;
        DmtTextView dmtTextView = this.A;
        if (dmtTextView != null) {
            boolean z = true;
            if (str != null && str.length() > 0) {
                ViewGroup viewGroup = this.j;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
                EllipsizeLayout ellipsizeLayout = this.k;
                if (ellipsizeLayout != null) {
                    ellipsizeLayout.setVisibility(8);
                }
                dmtTextView.setText(str);
                dmtTextView.setVisibility(0);
                dmtTextView.setTextSize(f);
            } else {
                dmtTextView.setText((CharSequence) null);
                dmtTextView.setVisibility(8);
            }
            SessionInfo sessionInfo = this.n4;
            if (sessionInfo != null) {
                conversationId = sessionInfo.getConversationId();
            } else {
                conversationId = null;
            }
            SessionInfo sessionInfo2 = this.n4;
            if (sessionInfo2 != null) {
                boolValueOf = Boolean.valueOf(sessionInfo2.getFromHalfScreen());
            } else {
                boolValueOf = null;
            }
            if (C1722330uoO.LIZJ(boolValueOf, Boolean.valueOf(isWallpaperFinalSet()), conversationId)) {
                dmtTextView.getCurrentTextColor();
                C581270MkE c581270MkE = this.u4;
                if ((c581270MkE == null || (c579250Mgy = c581270MkE.LIZ) == null || !c579250Mgy.LIZ) && !C1722330uoO.LIZ) {
                    z = false;
                }
                C1722330uoO.LJII(dmtTextView, Boolean.valueOf(z), null);
                return;
            }
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060198));
        }
    }

    public final void d4(Message msg, C1702080uHj c1702080uHj) {
        ViewStub viewStub;
        ViewStub viewStub2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (c1702080uHj != null && c1702080uHj.LJJLIIIIJ) {
            int i = c1702080uHj.LJIIIZ;
            if (i == 8) {
                C577310Mdq c577310Mdq = this.C2;
                if (c577310Mdq != null) {
                    c577310Mdq.setVisibility(8);
                    return;
                }
                return;
            }
            if (i != 0) {
                return;
            }
            if (this.C2 == null && (viewStub2 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.k3_)) != null) {
                this.C2 = new C577310Mdq(viewStub2);
            }
            ((MessageAdvTipsViewModel) this.y2.getValue()).al1(Z2(), msg.getUuid());
            C577310Mdq c577310Mdq2 = this.C2;
            if (c577310Mdq2 != null) {
                c577310Mdq2.setVisibility(0);
            }
            C577310Mdq c577310Mdq3 = this.C2;
            if (c577310Mdq3 != null) {
                c577310Mdq3.LIZJ(msg, c1702080uHj);
            }
            C0MXT.LIZIZ(c1702080uHj.LJIIIIZZ, new ALambdaS897S0100000_13(this, (BasicViewHolder<SplitDataEx<? extends BaseContent>>) 207));
            return;
        }
        if (this.g2) {
            C577310Mdq c577310Mdq4 = this.C2;
            if (c577310Mdq4 != null) {
                c577310Mdq4.setVisibility(8);
            }
            if (c1702080uHj != null) {
                c1702080uHj.LJIIIZ = 8;
                return;
            }
            return;
        }
        Object value = this.y2.getValue();
        SessionInfo sessionInfo = this.n4;
        value.getClass();
        if (MessageAdvTipsViewModel.Yk1(msg, sessionInfo)) {
            if (this.C2 == null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.k3_)) != null) {
                this.C2 = new C577310Mdq(viewStub);
            }
            if (this.C2 != null) {
                ((MessageAdvTipsViewModel) this.y2.getValue()).al1(Z2(), msg.getUuid());
                C577310Mdq c577310Mdq5 = this.C2;
                if (c577310Mdq5 != null) {
                    c577310Mdq5.setVisibility(0);
                }
                if (c1702080uHj != null) {
                    c1702080uHj.LJIIIZ = 0;
                }
                C577310Mdq c577310Mdq6 = this.C2;
                if (c577310Mdq6 != null) {
                    c577310Mdq6.LIZJ(msg, c1702080uHj);
                }
                ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 2397);
                C577310Mdq c577310Mdq7 = this.C2;
                if (c577310Mdq7 != null) {
                    c577310Mdq7.LIZLLL(aCListenerS40S0100000_2);
                }
                if (c1702080uHj != null) {
                    c1702080uHj.LJIIIIZZ = aCListenerS40S0100000_2;
                    return;
                }
                return;
            }
            return;
        }
        C577310Mdq c577310Mdq8 = this.C2;
        if (c577310Mdq8 != null) {
            c577310Mdq8.setVisibility(8);
        }
        if (c1702080uHj == null) {
            return;
        }
        c1702080uHj.LJIIIZ = 8;
    }

    public final boolean v2(Conversation conversation, IMMember iMMember) {
        boolean z;
        C1702080uHj c1702080uHj;
        SessionInfo sessionInfo;
        C1702080uHj c1702080uHj2;
        C1702080uHj c1702080uHj3;
        C1702080uHj c1702080uHj4;
        o3(true);
        if (this.I != null) {
            SessionInfo sessionInfo2 = this.n4;
            if (sessionInfo2 != null && sessionInfo2.isThreadRoot()) {
                z = true;
            } else {
                z = false;
            }
            if (z || ((sessionInfo = this.n4) != null && sessionInfo.isThreadChat())) {
                DmtTextView dmtTextView = this.I;
                if (dmtTextView != null) {
                    dmtTextView.setVisibility(8);
                }
                T t2 = this.v2;
                if (t2 != null && (c1702080uHj = t2.LIZLLL) != null) {
                    c1702080uHj.LJJJJ = 8;
                }
            } else if (!ConversationExtKt.LLILZ(conversation) && ConversationExtKt.LLLIIIIL(conversation)) {
                DmtTextView dmtTextView2 = this.I;
                if (dmtTextView2 != null) {
                    dmtTextView2.setVisibility(8);
                }
                T t3 = this.v2;
                if (t3 != null && (c1702080uHj4 = t3.LIZLLL) != null) {
                    c1702080uHj4.LJJJJ = 8;
                    return false;
                }
            } else {
                if (conversation != null && ((ConversationExtKt.LJJJJIZL(conversation) > 100 || ConversationExtKt.LLILZ(conversation)) && conversation.isMember() && iMMember.getMember() != null)) {
                    DmtTextView dmtTextView3 = this.I;
                    T t4 = this.v2;
                    if (t4 != null) {
                        c1702080uHj3 = t4.LIZLLL;
                    } else {
                        c1702080uHj3 = null;
                    }
                    return C1724400urj.LIZLLL(iMMember, dmtTextView3, c1702080uHj3);
                }
                DmtTextView dmtTextView4 = this.I;
                if (dmtTextView4 != null) {
                    dmtTextView4.setVisibility(8);
                }
                T t5 = this.v2;
                if (t5 != null && (c1702080uHj2 = t5.LIZLLL) != null) {
                    c1702080uHj2.LJJJJ = 8;
                    return false;
                }
            }
        }
        return false;
    }

    public final void C2(Conversation conversation, IMMember iMMember) {
        C1702080uHj c1702080uHj;
        C1702080uHj c1702080uHj2;
        C1702080uHj c1702080uHj3;
        final GroupMemberClubTagModel clubInfo;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        ImageView imageView;
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        int i;
        C1702080uHj c1702080uHj4;
        C1702080uHj c1702080uHj5;
        String string;
        String string2;
        int iIntValue;
        Member member;
        C1702080uHj c1702080uHj6;
        C1702080uHj c1702080uHj7;
        C1702080uHj c1702080uHj8;
        if (conversation != null && iMMember != null) {
            LinearLayout linearLayout = this.F;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            T t2 = this.v2;
            if (t2 != null && (c1702080uHj8 = t2.LIZLLL) != null) {
                c1702080uHj8.LJIJJLI = 0;
            }
            o3(true);
            TextView textView = null;
            C1702080uHj c1702080uHj9 = null;
            if (ConversationExtKt.LIZJ(conversation)) {
                ViewGroup viewGroup = this.G;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
                T t3 = this.v2;
                if (t3 != null && (c1702080uHj7 = t3.LIZLLL) != null) {
                    c1702080uHj7.LJIJJ = 8;
                }
                Member member2 = iMMember.getMember();
                if ((member2 != null && member2.getRole() == GroupRole.MANAGER.getValue()) || ((member = iMMember.getMember()) != null && member.getRole() == GroupRole.OWNER.getValue())) {
                    DmtTextView dmtTextView = this.L;
                    if (dmtTextView != null) {
                        dmtTextView.setVisibility(8);
                    }
                    RemoteImageView remoteImageView = this.M;
                    if (remoteImageView != null) {
                        remoteImageView.setVisibility(8);
                    }
                    RemoteImageView remoteImageView2 = this.N;
                    if (remoteImageView2 != null) {
                        remoteImageView2.setVisibility(8);
                    }
                    T t4 = this.v2;
                    if (t4 != null) {
                        C1702080uHj c1702080uHj10 = t4.LIZLLL;
                        if (c1702080uHj10 != null) {
                            c1702080uHj10.LJJIJLIJ = 8;
                        }
                        C1702080uHj c1702080uHj11 = t4.LIZLLL;
                        if (c1702080uHj11 != null) {
                            c1702080uHj11.LJJIJL = 8;
                        }
                        C1702080uHj c1702080uHj12 = t4.LIZLLL;
                        if (c1702080uHj12 != null) {
                            c1702080uHj12.LJJIJIIJIL = 8;
                        }
                    }
                    v2(conversation, iMMember);
                    l2(conversation, iMMember);
                } else {
                    DmtTextView dmtTextView2 = this.I;
                    if (dmtTextView2 != null) {
                        dmtTextView2.setVisibility(8);
                    }
                    T t5 = this.v2;
                    if (t5 != null && (c1702080uHj6 = t5.LIZLLL) != null) {
                        c1702080uHj6.LJJJJ = 8;
                    }
                    l2(conversation, iMMember);
                    DmtTextView dmtTextView3 = this.L;
                    RemoteImageView remoteImageView3 = this.M;
                    RemoteImageView remoteImageView4 = this.N;
                    T t6 = this.v2;
                    if (t6 != null) {
                        c1702080uHj9 = t6.LIZLLL;
                    }
                    C1724400urj.LIZIZ(iMMember, conversation, 1, dmtTextView3, remoteImageView3, remoteImageView4, c1702080uHj9);
                }
            } else if (conversation.isMember() && conversation.getMember() != null && conversation.getMember().getRole() == GroupRole.OWNER.getValue()) {
                ViewGroup viewGroup2 = this.G;
                T t7 = this.v2;
                if (t7 != null) {
                    c1702080uHj3 = t7.LIZLLL;
                } else {
                    c1702080uHj3 = null;
                }
                if ((viewGroup2 != null || c1702080uHj3 != null) && (clubInfo = iMMember.getClubInfo()) != null) {
                    if (!C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversation) && GroupConfigsManager.LJJI(conversation) && Intrinsics.areEqual(clubInfo.getEnable(), Boolean.TRUE) && clubInfo.getLevel() != null && ConversationExtKt.LLJJJJJIL(conversation)) {
                        if (viewGroup2 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup2, 0);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
                        }
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof RemoteImageView) {
                            imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                        } else {
                            imageView = null;
                        }
                        if (viewGroup2 != null) {
                            callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup2, 1);
                        } else {
                            callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
                        }
                        if (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof TextView) {
                            textView = (TextView) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                        }
                        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(imageView);
                        Integer level = clubInfo.getLevel();
                        if (level != null && 1 <= (iIntValue = level.intValue()) && iIntValue < 6) {
                            i = 13;
                        } else {
                            i = 17;
                        }
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(UnitUtils.dp2px(i), UnitUtils.dp2px(14.0d));
                        if (imageView != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
                        }
                        if (c1702080uHj3 != null) {
                            c1702080uHj3.LJIILL = layoutParams;
                        }
                        frescoLoadParams.setCallerId("cause_GroupMemberTagHelper");
                        frescoLoadParams.LIZLLL = clubInfo.getIconUrl();
                        frescoLoadParams.LJ = R.drawable.im_icon_club_tag_default;
                        frescoLoadParams.setFrescoDisplayListener(new BaseControllerListener<ImageInfo>() { // from class: X.0urq
                            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                            public final void onFailure(String id, Throwable throwable) {
                                Intrinsics.checkNotNullParameter(id, "id");
                                Intrinsics.checkNotNullParameter(throwable, "throwable");
                                super.onFailure(id, throwable);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("load clubIcon fail: icon is : ");
                                sb.append(clubInfo.getIconUrl());
                                sb.append("excep: ");
                                sb.append(throwable.getMessage());
                                IMLog.LIZJ(StringBuilderCache.release(sb));
                            }
                        });
                        String str = "";
                        if (textView != null) {
                            Integer level2 = clubInfo.getLevel();
                            if (level2 == null || (string2 = level2.toString()) == null) {
                                string2 = "";
                            }
                            textView.setText(string2);
                        }
                        if (c1702080uHj3 != null) {
                            Integer level3 = clubInfo.getLevel();
                            if (level3 != null && (string = level3.toString()) != null) {
                                str = string;
                            }
                            c1702080uHj3.LJIILJJIL = str;
                        }
                        ImFrescoHelper.loadFresco(frescoLoadParams);
                        if (c1702080uHj3 != null) {
                            c1702080uHj3.LJIILIIL = frescoLoadParams;
                        }
                        if (viewGroup2 != null) {
                            viewGroup2.setVisibility(0);
                        }
                        if (c1702080uHj3 != null) {
                            c1702080uHj3.LJIJJ = 0;
                        }
                        if (v2(conversation, iMMember)) {
                            DmtTextView dmtTextView4 = this.f10478J;
                            if (dmtTextView4 != null) {
                                dmtTextView4.setVisibility(8);
                            }
                            T t8 = this.v2;
                            if (t8 != null && (c1702080uHj5 = t8.LIZLLL) != null) {
                                c1702080uHj5.LJJIZ = 8;
                            }
                            DmtTextView dmtTextView5 = this.K;
                            if (dmtTextView5 != null) {
                                dmtTextView5.setVisibility(8);
                            }
                            T t9 = this.v2;
                            if (t9 != null && (c1702080uHj4 = t9.LIZLLL) != null) {
                                c1702080uHj4.LJIIJ = 8;
                            }
                        } else {
                            l2(conversation, iMMember);
                        }
                    } else {
                        if (viewGroup2 != null) {
                            viewGroup2.setVisibility(8);
                        }
                        if (c1702080uHj3 != null) {
                            c1702080uHj3.LJIJJ = 8;
                        }
                        v2(conversation, iMMember);
                        l2(conversation, iMMember);
                    }
                } else {
                    v2(conversation, iMMember);
                    l2(conversation, iMMember);
                }
            } else {
                ViewGroup viewGroup3 = this.G;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(8);
                }
                T t10 = this.v2;
                if (t10 != null && (c1702080uHj2 = t10.LIZLLL) != null) {
                    c1702080uHj2.LJIJJ = 8;
                }
                v2(conversation, iMMember);
                l2(conversation, iMMember);
            }
            k2();
            return;
        }
        LinearLayout linearLayout2 = this.F;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        T t11 = this.v2;
        if (t11 != null && (c1702080uHj = t11.LIZLLL) != null) {
            c1702080uHj.LJIJJLI = 8;
        }
    }

    public void E3(boolean z, Message message, Message message2) {
        if (this.Q == null) {
            return;
        }
        Z3(z, message, message2);
    }

    public static IMUser n3(UserRequestParam.Scene scene, String str, String str2) {
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = str;
        userRequestParam.LIZIZ = str2;
        c0ff8.LIZIZ(scene);
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "BaseViewHolder-bind-consult-User-one";
        return IMUserRepository.LJIILJJIL(userRequestParam2, null);
    }

    public final void Z3(boolean z, Message message, Message message2) {
        int iC3 = c3(message, z);
        int iA3 = a3(message2);
        RecyclerView.LayoutParams layoutParams = this.Q;
        if (layoutParams != null) {
            layoutParams.setMargins(0, iC3, 0, iA3);
        }
        T t2 = this.v2;
        if (t2 != null) {
            C1702080uHj c1702080uHj = t2.LIZLLL;
            if (c1702080uHj != null) {
                c1702080uHj.LJJJJIZL = iC3;
            }
            C1702080uHj c1702080uHj2 = t2.LIZLLL;
            if (c1702080uHj2 != null) {
                c1702080uHj2.LJJJJI = iA3;
            }
        }
    }

    public final void p2(C1702080uHj c1702080uHj, RemoteImageView remoteImageView, ImAvatarImageView imAvatarImageView) {
        Integer numValueOf;
        if (remoteImageView != null && remoteImageView.getVisibility() == 0 && c1702080uHj != null && (numValueOf = Integer.valueOf(c1702080uHj.LJJJLZIJ)) != null && numValueOf.intValue() == 1) {
            C562980Lvp.LIZ(this.itemView.getContext(), remoteImageView);
            if (imAvatarImageView != null) {
                imAvatarImageView.LJIIL(6.5f, 2.0f, true);
            }
        }
    }

    public void s2(Message message, BaseContent baseContent, boolean z) {
        C1702080uHj c1702080uHj;
        CharSequence charSequence;
        T t2;
        C1702080uHj c1702080uHj2;
        Intrinsics.checkNotNullParameter(message, "message");
        DmtTextView dmtTextView = this.s;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        T t3 = this.v2;
        if (t3 != null && (c1702080uHj = t3.LIZLLL) != null && (charSequence = c1702080uHj.LJJIIJ) != null && charSequence.length() > 0 && (t2 = this.v2) != null && (c1702080uHj2 = t2.LIZLLL) != null) {
            c1702080uHj2.LJIL = 8;
        }
    }

    public void A2(IMUser iMUser, Message msg, int i) {
        C1702170uHs c1702170uHsLJII;
        C1702170uHs c1702170uHsLJII2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        T t2 = this.v2;
        UrlModel avatarThumb = null;
        if (t2 != null && (c1702170uHsLJII2 = t2.LJII()) != null) {
            c1702170uHsLJII2.LIZ = null;
        }
        if (iMUser == null || iMUser.getAvatarThumb() == null || iMUser.getDisplayName() == null) {
            T t3 = this.v2;
            if (t3 != null && (c1702170uHsLJII = t3.LJII()) != null) {
                c1702170uHsLJII.LIZ = String.valueOf(msg.getSender());
            }
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = String.valueOf(msg.getSender());
            String secSender = msg.getSecSender();
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZIZ = secSender;
            userRequestParam.LJIIIIZZ = true;
            UserRequestParam userRequestParam2 = c0ff8.LIZ;
            userRequestParam2.LJ = "BaseViewHolder-bindUser-one";
            IMUserRepository.LJIILJJIL(userRequestParam2, null);
        }
        String strLJIIJ = C1729700v0H.LJIIJ(msg, iMUser, W2());
        if (iMUser != null) {
            avatarThumb = iMUser.getAvatarThumb();
        }
        m2(msg, avatarThumb, strLJIIJ, "avatar-bindSingleUser");
        G2(msg, strLJIIJ, false);
        k2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractViewOnClickListenerC1702500uIP
    public final void bind(Object obj, int i, List payloads) {
        C1702080uHj c1702080uHj;
        StringBuilder sb;
        T item = (T) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        this.v2 = item;
        System.nanoTime();
        T t2 = this.v2;
        Integer numValueOf = null;
        if (t2 != null) {
            t2.LIZLLL = null;
            C1702080uHj c1702080uHj2 = t2.LIZLLL;
            if (c1702080uHj2 != null && (sb = c1702080uHj2.LJJLI) != null) {
                StringsKt.clear(sb);
            }
        }
        T t3 = this.v2;
        if (t3 != null && (c1702080uHj = t3.LIZLLL) != null) {
            c1702080uHj.LIZ("0");
        }
        r2(item, i, payloads);
        x2();
        if (item.LIZIZ()) {
            j2(item, i, payloads);
        } else {
            i2(item, i, payloads);
        }
        this.itemView.setTag(R.id.k5t, Integer.valueOf(item.LIZ.getMsgType()));
        View view = this.itemView;
        BaseContent baseContent = (BaseContent) item.LIZIZ;
        if (baseContent != null) {
            numValueOf = Integer.valueOf(baseContent.getType());
        }
        view.setTag(R.id.k5s, numValueOf);
        TextView textView = this.c;
        if (textView != null) {
            textView.setVisibility(8);
        }
        C571770MNw c571770MNwO3 = O3();
        if (c571770MNwO3 != null) {
            C0MN9.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, c571770MNwO3.LIZ), c571770MNwO3.LIZIZ, c571770MNwO3.LIZJ, Z2());
        }
    }

    public final void G2(Message message, String str, boolean z) {
        C1702080uHj c1702080uHj;
        C1702080uHj c1702080uHj2;
        C1702170uHs c1702170uHsLJII;
        DmtTextView dmtTextView;
        int i;
        C1702080uHj c1702080uHj3;
        C1702080uHj c1702080uHj4;
        C1702080uHj c1702080uHj5;
        C1702080uHj c1702080uHj6;
        C1702080uHj c1702080uHj7;
        C1702170uHs c1702170uHsLJII2;
        CharSequence text;
        String string;
        if (this.h != null) {
            int i2 = 8;
            if (((y3() || !x3(message)) && !z && ((message.getConversationType() != IMEnum.ConversationType.CONSULT_CHAT || y3()) && !z3())) || (((dmtTextView = this.A) != null && (text = dmtTextView.getText()) != null && (string = text.toString()) != null && string.length() > 0) || p3())) {
                if (C559550LqI.LIZ() && !x3(message) && C1709040uSx.LJIIJJI(message) && !C1705330uMy.LIZ(Z2())) {
                    T t2 = this.v2;
                    if (t2 == null || (c1702170uHsLJII = t2.LJII()) == null || !c1702170uHsLJII.LIZLLL) {
                        i2 = 0;
                    }
                    ViewGroup viewGroup = this.j;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(i2);
                    }
                    DmtTextView dmtTextView2 = this.h;
                    if (dmtTextView2 != null) {
                        dmtTextView2.setVisibility(i2);
                    }
                    DmtTextView dmtTextView3 = this.h;
                    if (dmtTextView3 != null) {
                        dmtTextView3.setText(str);
                    }
                } else {
                    ViewGroup viewGroup2 = this.j;
                    if (viewGroup2 != null) {
                        viewGroup2.setVisibility(8);
                    }
                    T t3 = this.v2;
                    if (t3 != null && (c1702080uHj2 = t3.LIZLLL) != null) {
                        c1702080uHj2.LJJJJJL = 8;
                    }
                    DmtTextView dmtTextView4 = this.h;
                    if (dmtTextView4 != null) {
                        dmtTextView4.setVisibility(8);
                    }
                    T t4 = this.v2;
                    if (t4 != null && (c1702080uHj = t4.LIZLLL) != null) {
                        c1702080uHj.LJJJJJ = 8;
                    }
                }
            } else {
                T t5 = this.v2;
                if (t5 != null && (c1702170uHsLJII2 = t5.LJII()) != null && c1702170uHsLJII2.LIZLLL) {
                    i = 8;
                } else {
                    i = 0;
                }
                ViewGroup viewGroup3 = this.j;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(i);
                }
                T t6 = this.v2;
                if (t6 != null && (c1702080uHj7 = t6.LIZLLL) != null) {
                    c1702080uHj7.LJJJJJL = i;
                }
                DmtTextView dmtTextView5 = this.A;
                if (dmtTextView5 != null) {
                    dmtTextView5.setVisibility(8);
                }
                T t7 = this.v2;
                if (t7 != null && (c1702080uHj6 = t7.LIZLLL) != null) {
                    c1702080uHj6.LJIIJJI = 8;
                }
                EllipsizeLayout ellipsizeLayout = this.k;
                if (ellipsizeLayout != null) {
                    ellipsizeLayout.setVisibility(8);
                }
                T t8 = this.v2;
                if (t8 != null && (c1702080uHj5 = t8.LIZLLL) != null) {
                    c1702080uHj5.LJIIL = 8;
                }
                DmtTextView dmtTextView6 = this.h;
                if (dmtTextView6 != null) {
                    dmtTextView6.setText(str);
                }
                T t9 = this.v2;
                if (t9 != null && (c1702080uHj4 = t9.LIZLLL) != null) {
                    c1702080uHj4.LJJJJL = str;
                }
                DmtTextView dmtTextView7 = this.h;
                if (dmtTextView7 != null) {
                    dmtTextView7.setVisibility(0);
                }
                T t10 = this.v2;
                if (t10 != null && (c1702080uHj3 = t10.LIZLLL) != null) {
                    c1702080uHj3.LJJJJJ = 0;
                }
            }
            m4(this.h, new ALambdaS918S0100000_34((BasicViewHolder) this, 523));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:181:0x037d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void r2(T r29, int r30, java.util.List<java.lang.Object> r31) {
        /*
            Method dump skipped, instructions count: 1265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:(1:13)(1:7)|8|(5:10|(0)(1:27)|28|(1:30)(1:34)|(2:32|33)(1:(2:36|37)(4:38|(1:40)|41|42)))(1:14)|43|15|(1:23)(1:19)|20|(1:22)(1:24)|28|(0)(0)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0042, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0043, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.s.a.u.aw.i.bu.cha.msgcell.bas56", "gnoti", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C581130Mk0 i3(com.bytedance.im.core.model.Message r9, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r10, boolean r11, boolean r12) {
        /*
            r8 = 0
            if (r9 != 0) goto L4
            return r8
        L4:
            if (r11 != 0) goto L16
            if (r10 == 0) goto L16
            com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent r7 = r10.getExtContent()
        Lc:
            r6 = 0
            if (r7 == 0) goto L18
            X.0MkA r5 = com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper.LJIIIIZZ(r9, r7, r6)
            if (r12 == 0) goto L4e
            goto L19
        L16:
            r7 = r8
            goto Lc
        L18:
            r5 = r8
        L19:
            java.util.Map r1 = r9.getLocalExt()     // Catch: java.lang.Exception -> L42
            java.lang.String r0 = "s:send_response_check_msg"
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Exception -> L42
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L42
            if (r1 == 0) goto L3e
            int r0 = r1.length()     // Catch: java.lang.Exception -> L42
            if (r0 == 0) goto L3e
            java.lang.Class<com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.CheckMessage> r0 = com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.CheckMessage.class
            java.lang.Object r0 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJ(r0, r1)     // Catch: java.lang.Exception -> L42
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.CheckMessage r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.CheckMessage) r0     // Catch: java.lang.Exception -> L42
        L35:
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.CheckMessageContent r4 = com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.CheckMessage.getContent(r0)     // Catch: java.lang.Exception -> L42
            if (r0 == 0) goto L40
            int r3 = r0.status_code     // Catch: java.lang.Exception -> L42
            goto L50
        L3e:
            r0 = r8
            goto L35
        L40:
            r3 = 0
            goto L50
        L42:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.bu.cha.msgcell.bas56"
            java.lang.String r2 = "gnoti"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L4e:
            r3 = 0
            r4 = r8
        L50:
            java.util.Map r1 = r9.getRisksNeedToBeenDealtWith()
            java.lang.String r0 = "tips"
            java.lang.Object r2 = r1.get(r0)
            boolean r0 = r2 instanceof X.C1703240uJb
            if (r0 == 0) goto L68
            X.0uJb r2 = (X.C1703240uJb) r2
        L60:
            if (r7 == 0) goto L6a
            X.0Mk0 r1 = new X.0Mk0
            r1.<init>(r5, r4, r3)
            return r1
        L68:
            r2 = r8
            goto L60
        L6a:
            if (r4 == 0) goto L76
            X.0Mk0 r1 = new X.0Mk0
            X.0MkA r0 = com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper.LJIIIIZZ(r9, r4, r6)
            r1.<init>(r0, r4, r3)
            return r1
        L76:
            X.0Mk0 r1 = new X.0Mk0
            if (r2 == 0) goto L7e
            X.0MkJ r8 = r2.LIZLLL()
        L7e:
            X.0MkA r0 = X.C581280MkF.LIZIZ(r8)
            r1.<init>(r0, r4, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder.i3(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent, boolean, boolean):X.0Mk0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m2(com.bytedance.im.core.model.Message r9, final com.ss.android.ugc.aweme.base.model.UrlModel r10, java.lang.String r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder.m2(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.base.model.UrlModel, java.lang.String, java.lang.String):void");
    }

    public void mobBindTime(long j, long j2, int i, int i2, Boolean bool, Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobBindTime = ");
        sb.append(i);
        IMLog.LIZ(StringBuilderCache.release(sb));
    }

    public final void f3(String groupId, boolean z, long j, String secUid, Conversation conversation, IMMember iMMember) {
        C1702080uHj c1702080uHj;
        boolean z2;
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        GroupMemberTagComponent groupMemberTagComponent = (GroupMemberTagComponent) Y2(GroupMemberTagComponent.class);
        IMMember iMMemberLJIJJLI = null;
        if (groupMemberTagComponent != null) {
            iMMemberLJIJJLI = groupMemberTagComponent.LJIJJLI(groupId, j, secUid, iMMember);
        }
        T t2 = this.v2;
        if (t2 != null && (c1702080uHj = t2.LIZLLL) != null) {
            if (iMMemberLJIJJLI != null && iMMemberLJIJJLI.getMember() != null) {
                z2 = false;
            } else {
                z2 = true;
            }
            c1702080uHj.LIZIZ = z2;
        }
        C2(conversation, iMMemberLJIJJLI);
    }
}
