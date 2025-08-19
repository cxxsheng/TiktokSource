package com.ss.android.ugc.aweme.im.sdk.share.panel;

import X.C05EC;
import X.C0FEA;
import X.C0K4F;
import X.C1027220cjF;
import X.C1140070ffG;
import X.C1299570joW;
import X.C1723450uqC;
import X.C1744080vNT;
import X.C1754270vdu;
import X.C1836410xmO;
import X.C1838810xqG;
import X.C1839400xrD;
import X.C1841940xvJ;
import X.C1844280xz5;
import X.C1844310xz8;
import X.C1845760y1T;
import X.C1846530y2i;
import X.C1846560y2l;
import X.C1846570y2m;
import X.C1847680y4Z;
import X.C1848800y6N;
import X.C1854550yFe;
import X.C1866920yZb;
import X.C1D8Q;
import X.C20647315k4;
import X.C2189808bF;
import X.C2255111D8g;
import X.C559630LqQ;
import X.C563020Lvt;
import X.C568800MCl;
import X.C775720UOh;
import X.InterfaceC1034680cvH;
import X.InterfaceC1087550eIY;
import X.InterfaceC1844110xyo;
import X.InterfaceC1844290xz6;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS129S0200000_36;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.downgradeimpl.GrowthShoppingDowngradeImpl;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.ShareAwemeRiskWarnClickListener;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.abtest.IMShareWidgetCrashFixSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareListSortExp;
import com.ss.android.ugc.aweme.im.sdk.arch.Widget;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CheckMsg;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper;
import com.ss.android.ugc.aweme.im.sdk.share.CreateGroupShareUtil;
import com.ss.android.ugc.aweme.im.sdk.share.ShareStyle;
import com.ss.android.ugc.aweme.im.sdk.share.helper.IMChatShareHelper;
import com.ss.android.ugc.aweme.im.sdk.share.panel.adapter.SharePanelHeadAdapter;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.FakeAddWeChatFriendsContact;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.FakeMoreIMContact;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.FakeRecentShareContact;
import com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelTextConfigExp;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.ChooseMode;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.model.ShowType;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.im.service.service.IImShareService;
import com.ss.android.ugc.aweme.im.service.share.callback.IImSharePanelCallback;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.playable.feed.service.PlayableServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.io.Serializable;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS135S0101000_36;
import kotlin.jvm.internal.ALambdaS310S0300000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes31.dex */
public final class SharePanelWidget extends Widget implements InterfaceC1034680cvH, InterfaceC1844290xz6 {
    public View A;
    public final ShareEmojiPanelComponent B;
    public boolean C;
    public boolean D;
    public boolean E;
    public SpannableString F;
    public C1140070ffG G;
    public C1846560y2l H;
    public CountDownTimer I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f10862J;
    public boolean K;
    public final C1844310xz8 L;
    public ViewStub M;
    public ViewStub N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f10863O;
    public final Lazy P;
    public final Lazy Q;
    public final Lazy R;
    public String S;
    public Boolean T;
    public final C1846530y2i b;
    public final IImSharePanelCallback c;
    public final boolean d;
    public final Context e;
    public SharePanelViewModel f;
    public RecyclerView g;
    public SharePanelHeadAdapter h;
    public C563020Lvt i;
    public View j;
    public DmtEditText k;
    public RemoteImageView l;

    /* renamed from: m, reason: collision with root package name */
    public FrameLayout f10864m;
    public C05EC n;
    public DmtTextView o;
    public ImageView p;
    public LinearLayout q;
    public ImageView r;
    public ImageView s;

    /* renamed from: t, reason: collision with root package name */
    public DmtTextView f10865t;
    public View u;
    public String v;
    public C1844280xz5 w;
    public View x;
    public View y;
    public final ShareSendEmojiPanel z;

    @Override // com.ss.android.ugc.aweme.im.sdk.arch.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x05fb  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0621  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0634  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0681  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0690  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x06a8  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x06b5  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x06c1  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x06d5  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x071b  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0720  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0731  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0754  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0761  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0787  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x07ab  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x07dd  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x07f2  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x080d  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x083d  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0848  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0852  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0872  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0893  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x08b2  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x08b8  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x08ba  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0973  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x098e  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0991  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0994  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x09a6  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0a1d  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0abd  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0ac9  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0aea  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0af9  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0b79  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0b8e A[Catch: all -> 0x0bcf, TryCatch #3 {all -> 0x0bcf, blocks: (B:414:0x0b86, B:416:0x0b8e, B:417:0x0b92, B:419:0x0b96, B:421:0x0b9c, B:422:0x0ba2, B:424:0x0bac, B:428:0x0bbd, B:430:0x0bc3, B:432:0x0bc7, B:433:0x0bcb), top: B:444:0x0b86 }] */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0bb7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0274  */
    /* JADX WARN: Type inference failed for: r4v400, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r4v454, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v2, types: [X.0Lvt] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SharePanelWidget(X.C1846530y2i r33, com.ss.android.ugc.aweme.im.service.share.callback.IImSharePanelCallback r34, boolean r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 3047
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.share.panel.SharePanelWidget.<init>(X.0y2i, com.ss.android.ugc.aweme.im.service.share.callback.IImSharePanelCallback, boolean):void");
    }

    public final void LIZLLL() {
        DmtEditText dmtEditText = this.k;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            dmtEditText = null;
        }
        KeyboardUtils.dismissKeyboard(dmtEditText);
        this.c.onDismiss();
    }

    public final String LJI() {
        Object obj = this.b.LIZIZ.getExtras().get("item_id_string");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final void LJIIJ() {
        if (Intrinsics.areEqual(this.b.LIZIZ.getItemType(), "aweme")) {
            RelationService.INSTANCE.feedService().LJIIL(this.b.LIZIZ.getExtras().getString("aid"), "share");
        }
    }

    public final boolean LJIIIIZZ() {
        Boolean boolValueOf;
        String str;
        if (this.T != null && (str = this.S) != null && str.equals(this.b.LIZIZ.getExtras().getString("im_extra"))) {
            return Intrinsics.areEqual(this.T, Boolean.TRUE);
        }
        String string = this.b.LIZIZ.getExtras().getString("im_extra");
        this.S = string;
        ShareWebContent.ImExtra imExtra = (ShareWebContent.ImExtra) C0K4F.LIZIZ(ShareWebContent.ImExtra.class, string);
        if (imExtra != null) {
            boolValueOf = Boolean.valueOf(imExtra.forbidMultiSelect);
        } else {
            boolValueOf = Boolean.FALSE;
        }
        this.T = boolValueOf;
        return Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
    }

    public final void LJIJ() {
        if (CoinShareManagerServiceImpl.LJJIJLIJ().LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updatePanelSelected size: ");
            SharePanelViewModel sharePanelViewModel = this.f;
            SharePanelViewModel sharePanelViewModel2 = null;
            if (sharePanelViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                sharePanelViewModel = null;
            }
            sb.append(sharePanelViewModel.LIZJ().size());
            IMLog.LIZIZ("SharePanelWidget", StringBuilderCache.release(sb));
            SharePanelViewModel sharePanelViewModel3 = this.f;
            if (sharePanelViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                sharePanelViewModel3 = null;
            }
            if (sharePanelViewModel3.LIZJ().size() > 0) {
                SharePanelViewModel sharePanelViewModel4 = this.f;
                if (sharePanelViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    sharePanelViewModel2 = sharePanelViewModel4;
                }
                sharePanelViewModel2.getClass();
                EventBus.getDefault().postSticky(new C775720UOh(true));
                return;
            }
            SharePanelViewModel sharePanelViewModel5 = this.f;
            if (sharePanelViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                sharePanelViewModel2 = sharePanelViewModel5;
            }
            sharePanelViewModel2.getClass();
            EventBus.getDefault().postSticky(new C775720UOh(false));
        }
    }

    public final void LJIJJLI() {
        if (C1845760y1T.LIZ(this.b.LIZIZ)) {
            SharePanelViewModel sharePanelViewModel = this.f;
            DmtTextView dmtTextView = null;
            if (sharePanelViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                sharePanelViewModel = null;
            }
            if (sharePanelViewModel.LIZJ().size() == 0) {
                DmtTextView dmtTextView2 = this.f10865t;
                if (dmtTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imShareSendToTv");
                    dmtTextView2 = null;
                }
                if (!TextUtils.equals(dmtTextView2.getText(), this.v)) {
                    DmtTextView dmtTextView3 = this.f10865t;
                    if (dmtTextView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("imShareSendToTv");
                    } else {
                        dmtTextView = dmtTextView3;
                    }
                    dmtTextView.setText(this.v);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001b A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:4:0x000f, B:6:0x0015, B:8:0x001b, B:10:0x0021, B:12:0x0027, B:14:0x002d), top: B:41:0x000f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIZ() {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.share.service.IShareUtilService r1 = com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl.LJJJLIIL()
            X.0y2i r0 = r8.b
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r0 = r0.LIZIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.extractAwemeFromSharePackage(r0)
            r5 = 0
            if (r0 == 0) goto L1b
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r0.getLiveRoom()     // Catch: java.lang.Throwable -> L32
            if (r0 == 0) goto L1b
            com.bytedance.android.livesdkapi.depend.model.live.Room r6 = com.bytedance.android.livesdkapi.util.AwemeUtilsKt.toRoom(r0)     // Catch: java.lang.Throwable -> L32
            if (r6 != 0) goto L44
        L1b:
            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()     // Catch: java.lang.Throwable -> L32
            if (r0 == 0) goto L43
            com.ss.android.ugc.aweme.live.ILive r0 = r0.getLive()     // Catch: java.lang.Throwable -> L32
            if (r0 == 0) goto L43
            com.bytedance.android.livesdkapi.depend.live.ILiveRoomService r0 = r0.roomService()     // Catch: java.lang.Throwable -> L32
            if (r0 == 0) goto L43
            com.bytedance.android.livesdkapi.depend.model.live.Room r6 = r0.getCurrentRoomFromRoomContext()     // Catch: java.lang.Throwable -> L32
            goto L44
        L32:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.sd.sha.pa.sha12"
            java.lang.String r2 = "issha5liv"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r0 = 12
            X.C559630LqQ.LJI(r4, r5, r5, r0)
        L43:
            r6 = 0
        L44:
            X.0y2i r0 = r8.b
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r0 = r0.LIZIZ
            java.lang.String r1 = r0.getItemType()
            java.lang.String r0 = "live"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L64
            if (r6 == 0) goto L64
            com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData r0 = r6.paidLiveData
            r7 = 1
            if (r0 == 0) goto L65
            int r0 = r0.paidType
            long r1 = (long) r0
            r3 = 1
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L65
        L64:
            return r5
        L65:
            boolean r0 = r6.isPaidSubscribeRoom()
            if (r0 != 0) goto L64
            boolean r0 = r6.isOfficialChannelRoom
            if (r0 != 0) goto L64
            long r3 = r6.getLiveRoomMode()
            r1 = 5
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L64
            com.bytedance.android.live.base.model.user.User r0 = r6.getOwner()
            if (r0 == 0) goto L86
            int r0 = r0.getSecret()
            if (r0 != r7) goto L86
            return r5
        L86:
            com.ss.android.ugc.aweme.account.service.IAccountService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.get()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = r0.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            java.lang.String r1 = r0.getUid()
            java.lang.String r0 = r6.getOwnerUserIdString()
            r0.toString()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L64
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.share.panel.SharePanelWidget.LJIIIZ():boolean");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.arch.Widget
    public final void onDestroy() {
        String str;
        IExternalShareService shareService;
        this.L.destroy();
        this.b.LJII.getKeyBoardObservable().unRegister(this.z);
        C1846530y2i c1846530y2i = this.b;
        SharePackage sharePackage = c1846530y2i.LIZIZ;
        if (!Intrinsics.areEqual(sharePackage.getExtras().getString("panel_type"), "share_panel") && !Intrinsics.areEqual(c1846530y2i.LIZIZ.getExtras().getString("panel_type"), "sub_share_panel")) {
            str = "more_button";
        } else {
            str = "click_share_button";
        }
        SharePanelViewModel sharePanelViewModel = this.f;
        if (sharePanelViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sharePanelViewModel = null;
        }
        Set<IMContact> setLIZLLL = sharePanelViewModel.LIZLLL();
        SharePanelViewModel sharePanelViewModel2 = this.f;
        if (sharePanelViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sharePanelViewModel2 = null;
        }
        C1848800y6N.LJLJLJ(sharePackage, str, setLIZLLL, sharePanelViewModel2.LIZJ(), this.K, false, null, 96);
        CountDownTimer countDownTimer = this.I;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.I = null;
        C1846560y2l c1846560y2l = this.H;
        if (c1846560y2l != null) {
            c1846560y2l.a = null;
        }
        this.H = null;
        IIMService iIMService = IMProxy.get();
        if (iIMService != null && (shareService = iIMService.getShareService()) != null) {
            shareService.LJJLIIIJJIZ();
        }
        ShareEmojiPanelComponent shareEmojiPanelComponent = this.B;
        if (shareEmojiPanelComponent != null) {
            shareEmojiPanelComponent.onDestroy();
        }
    }

    public final void LJFF() {
        Callback<RelationPanelData> callback;
        ShowType showType;
        LinkedHashSet<IMContact> linkedHashSet;
        DmtEditText dmtEditText = this.k;
        SharePanelViewModel sharePanelViewModel = null;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            dmtEditText = null;
        }
        KeyboardUtils.dismissKeyboard(dmtEditText);
        C1846530y2i c1846530y2i = this.b;
        if (c1846530y2i.LJI) {
            this.c.onChannelShare("chat_merge", c1846530y2i.LIZIZ);
            return;
        }
        c1846530y2i.LIZIZ.getExtras().putString("enter_method", "click_share_button_more");
        if (TextUtils.isEmpty(this.b.LIZIZ.getExtras().getString("enter_from"))) {
            this.b.LIZIZ.getExtras().putString("enter_from", "share_panel_more");
        }
        this.b.LIZIZ.getExtras().putString("click_from", "more");
        SharePackage sharePackage = this.b.LIZIZ;
        sharePackage.getExtras().putString("platform", "chat_list");
        if (Intrinsics.areEqual(sharePackage.getItemType(), "group")) {
            String string = this.b.LIZIZ.getExtras().getString("conversation_id");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("conversation_id", string);
            eventMapBuilderNewBuilder.appendParam("enter_method", "group_invite_panel");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("im_group_friend_share_panel_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.share.panel.SharePanelWidget", "com.ss.android.ugc.aweme.im.sdk.share.panel.SharePanelWidget", "enterRelationSelect", "()V", "0");
        }
        ContactSelectHelper contactSelectHelper = ContactSelectHelper.LIZ;
        Context context = this.e;
        SimpleImShareCallback simpleImShareCallback = new SimpleImShareCallback() { // from class: com.ss.android.ugc.aweme.im.sdk.share.panel.SharePanelWidget$enterRelationSelect$1
            @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onDataNotReady(SharePackage unreadySharePackage, Function1<? super SharePackage, Unit> onDataReady) {
                Intrinsics.checkNotNullParameter(unreadySharePackage, "unreadySharePackage");
                Intrinsics.checkNotNullParameter(onDataReady, "onDataReady");
                InterfaceC1087550eIY iMHooker = this.this$0.c.getIMHooker();
                if (iMHooker != null) {
                    iMHooker.onDataNotReady(unreadySharePackage, onDataReady);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onShareFailedWithUser(SharePackage sharePackage2, List<? extends IMContact> contractList, IMError iMError) {
                Object obj;
                String checkMsg;
                CheckMsg checkMsg2;
                String strLJJJJ;
                Integer numValueOf;
                String string2;
                Bundle extras;
                Intrinsics.checkNotNullParameter(contractList, "contractList");
                Integer numValueOf2 = null;
                if (sharePackage2 != null && (extras = sharePackage2.getExtras()) != null) {
                    obj = extras.get("function_type");
                } else {
                    obj = null;
                }
                if (!(obj instanceof String)) {
                    obj = null;
                }
                if (Intrinsics.areEqual(obj, "group")) {
                    if (iMError == null) {
                        checkMsg = null;
                    } else {
                        try {
                            checkMsg = iMError.getCheckMsg();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.pa.SharePanelWidget$enterRelationSelect$1", "onShareFailedWithUser", "java/lang/Exception", ProfileManager.VERSION);
                            checkMsg2 = null;
                        }
                    }
                    checkMsg2 = (CheckMsg) GsonUtil.LJ(CheckMsg.class, checkMsg);
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(sharePackage2.getIdentifier());
                    String str = "";
                    if (conversationLJII == null) {
                        strLJJJJ = "";
                    } else {
                        strLJJJJ = ConversationExtKt.LJJJJ(conversationLJII);
                    }
                    C1836410xmO c1836410xmO = C1836410xmO.LIZIZ;
                    String identifier = sharePackage2.getIdentifier();
                    Bundle extras2 = sharePackage2.getExtras();
                    if (extras2 != null && (string2 = extras2.getString("enter_from")) != null) {
                        str = string2;
                    }
                    if (iMError != null) {
                        numValueOf = Integer.valueOf((int) iMError.getCheck());
                    } else {
                        numValueOf = null;
                    }
                    if (checkMsg2 != null) {
                        numValueOf2 = Integer.valueOf(checkMsg2.getStatusCode());
                    }
                    c1836410xmO.getClass();
                    C1836410xmO.LIZIZ(numValueOf, identifier, numValueOf2, strLJJJJ, str, "private_message", "send_message_fail");
                }
            }
        };
        final InterfaceC1087550eIY iMHooker = this.c.getIMHooker();
        if (iMHooker != null) {
            final SharePackage sharePackage2 = this.b.LIZIZ;
            callback = new Callback<RelationPanelData>(iMHooker, sharePackage2) { // from class: X.0eIZ
                public final InterfaceC1087550eIY LIZ;
                public final SharePackage LIZIZ;

                public static List LIZ(RelationPanelData relationPanelData) {
                    try {
                        Serializable serializable = relationPanelData.getExtra().getSerializable("selected_contact");
                        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type kotlin.collections.Set<com.ss.android.ugc.aweme.im.service.model.IMContact>");
                        return CollectionsKt___CollectionsKt.toList((Set) serializable);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.pa.imh7", "extcon17li", "java/lang/Exception", ProfileManager.VERSION);
                        return null;
                    }
                }

                @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                public final void run(RelationPanelData relationPanelData) {
                    Integer numValueOf;
                    InterfaceC1087550eIY interfaceC1087550eIY;
                    RelationPanelData relationPanelData2 = relationPanelData;
                    if (relationPanelData2 != null && (numValueOf = Integer.valueOf(relationPanelData2.getShareStatus())) != null) {
                        if (numValueOf.intValue() == 1) {
                            List<? extends Object> listLIZ = LIZ(relationPanelData2);
                            if (listLIZ == null) {
                                InterfaceC1087550eIY interfaceC1087550eIY2 = this.LIZ;
                                if (interfaceC1087550eIY2 != null) {
                                    interfaceC1087550eIY2.LIZ(this.LIZIZ);
                                    return;
                                }
                                return;
                            }
                            InterfaceC1087550eIY interfaceC1087550eIY3 = this.LIZ;
                            if (interfaceC1087550eIY3 == null) {
                                return;
                            }
                            interfaceC1087550eIY3.onShareSuccessWithUser(this.LIZIZ, listLIZ);
                            return;
                        }
                        if (numValueOf.intValue() == 2) {
                            List<? extends Object> listLIZ2 = LIZ(relationPanelData2);
                            if (listLIZ2 == null) {
                                InterfaceC1087550eIY interfaceC1087550eIY4 = this.LIZ;
                                if (interfaceC1087550eIY4 == null) {
                                    return;
                                }
                                interfaceC1087550eIY4.onShareFailed(this.LIZIZ);
                                return;
                            }
                            InterfaceC1087550eIY interfaceC1087550eIY5 = this.LIZ;
                            if (interfaceC1087550eIY5 == null) {
                                return;
                            }
                            interfaceC1087550eIY5.onShareSuccessWithUser(this.LIZIZ, listLIZ2);
                            return;
                        }
                        if (numValueOf.intValue() == 3) {
                            InterfaceC1087550eIY interfaceC1087550eIY6 = this.LIZ;
                            if (interfaceC1087550eIY6 == null) {
                                return;
                            }
                            interfaceC1087550eIY6.onShareCancel(this.LIZIZ);
                            return;
                        }
                        if (numValueOf.intValue() != 4 || (interfaceC1087550eIY = this.LIZ) == null) {
                            return;
                        }
                        interfaceC1087550eIY.LIZJ(true);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                    this.LIZ = iMHooker;
                    this.LIZIZ = sharePackage2;
                }
            };
        } else {
            callback = null;
        }
        if (C1839400xrD.LIZ()) {
            showType = ShowType.SHORT_NEW;
        } else {
            showType = ShowType.SHORT;
        }
        SharePanelViewModel sharePanelViewModel2 = this.f;
        if (sharePanelViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sharePanelViewModel2 = null;
        }
        if (sharePanelViewModel2.LIZJ().size() > 0) {
            SharePanelViewModel sharePanelViewModel3 = this.f;
            if (sharePanelViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                sharePanelViewModel = sharePanelViewModel3;
            }
            linkedHashSet = new LinkedHashSet<>(sharePanelViewModel.LIZJ());
        } else {
            linkedHashSet = null;
        }
        ChatEnterParams chatEnterParams = new ChatEnterParams();
        chatEnterParams.setEnterChatWithFloatMode(true);
        contactSelectHelper.LIZJ(context, sharePackage, simpleImShareCallback, "share_panel_more", "direct_share_more", callback, "8", showType, new ChooseMode.Button("分享"), false, false, null, null, linkedHashSet, true, false, chatEnterParams, false, null, false, false);
        this.c.onChannelShare("chat_merge", this.b.LIZIZ);
    }

    public final void LJIJI() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        IMConversation iMConversation;
        boolean z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        DmtTextView dmtTextView = this.o;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendTv");
            dmtTextView = null;
        }
        dmtTextView.setVisibility(8);
        View view = this.A;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k_d_res_0x7f0a4cba);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        View view2 = this.A;
        if (view2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.k_j_res_0x7f0a4cc0);
        } else {
            textView = null;
        }
        View view3 = this.A;
        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ewa)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        CreateGroupShareUtil createGroupShareUtil = CreateGroupShareUtil.LIZ;
        SharePanelViewModel sharePanelViewModel = this.f;
        if (sharePanelViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sharePanelViewModel = null;
        }
        Set<IMContact> setLIZJ = sharePanelViewModel.LIZJ();
        createGroupShareUtil.getClass();
        if (setLIZJ != null && !setLIZJ.isEmpty()) {
            for (IMContact iMContact : setLIZJ) {
                if (!C568800MCl.LJIIIIZZ(iMContact.getSecUid())) {
                    CreateGroupShareUtil.LIZ.getClass();
                    CreateGroupShareUtil.LJI(iMContact);
                }
            }
        }
        SharePanelViewModel sharePanelViewModel2 = this.f;
        if (sharePanelViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sharePanelViewModel2 = null;
        }
        int size = sharePanelViewModel2.LIZJ().size();
        SharePanelViewModel sharePanelViewModel3 = this.f;
        if (sharePanelViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sharePanelViewModel3 = null;
        }
        Set<IMContact> setLIZJ2 = sharePanelViewModel3.LIZJ();
        if ((setLIZJ2 instanceof Collection) && setLIZJ2.isEmpty()) {
            z = false;
        } else {
            for (IMContact iMContact2 : setLIZJ2) {
                if ((iMContact2 instanceof IMConversation) && (iMConversation = (IMConversation) iMContact2) != null && iMConversation.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        if (size > 1) {
            View view4 = this.A;
            if (view4 != null) {
                view4.setVisibility(0);
            }
            if (textView != null) {
                textView.setVisibility(0);
                textView.setText(C0FEA.LIZ(R.string.__res_0x7f114a97));
            }
            if (size <= 10 && !z) {
                IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getGroupService().LJIILJJIL();
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 8) {
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_panel_create_group_entry", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("event_type", "show"), TuplesKt.to("show_type", "multiple_head_click")), "com.ss.android.ugc.aweme.im.sdk.share.panel.SharePanelWidget", "com.ss.android.ugc.aweme.im.sdk.share.panel.SharePanelWidget", "updatePanelSend", "()V", "0");
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                    }
                }
            } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
        } else if (size == 1) {
            View view5 = this.A;
            if (view5 != null) {
                view5.setVisibility(0);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            if (textView != null) {
                textView.setVisibility(0);
                textView.setText(C0FEA.LIZ(R.string.__res_0x7f114952));
            }
        } else {
            View view6 = this.A;
            if (view6 != null) {
                view6.setVisibility(8);
            }
        }
        IMProxy.get().getShareService().LJLLI(textView, this.d, Boolean.FALSE, null);
        LJIJJ();
    }

    public final void LJIJJ() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (Intrinsics.areEqual(this.b.LIZIZ.getItemType(), "good")) {
            int i = C1846570y2m.LIZ;
            SharePackage sharePackage = this.b.LIZIZ;
            C563020Lvt headLayout = this.i;
            ViewGroup.LayoutParams layoutParams = null;
            if (headLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headLayout");
                headLayout = null;
            }
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(headLayout, "headLayout");
            if (sharePackage.getExtras().getInt("request_page") == C1846570y2m.LJFF) {
                try {
                    ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(headLayout, R.id.gqf);
                    if (viewStub != null) {
                        viewStub.inflate();
                    }
                    IGrowthShoppingService iGrowthShoppingServiceLJIL = GrowthShoppingDowngradeImpl.LJIL();
                    if (iGrowthShoppingServiceLJIL != null) {
                        Context context = headLayout.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        iGrowthShoppingServiceLJIL.LJIIZILJ(context, sharePackage.getExtras());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.pa.com62", "wrashpanhea1lay", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("wrapSharePanelHeadLayout: dylite shopping page ");
                    sb.append(e);
                    ALog.i("CommercializeDelegate", StringBuilderCache.release(sb));
                }
            }
            if (C1027220cjF.LIZIZ().getShareExperimentService().LIZ()) {
                DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(headLayout, R.id.lcm);
                if (Intrinsics.areEqual(sharePackage.getItemType(), "good")) {
                    dmtTextView.setText(R.string.__res_0x7f113d4b);
                    dmtTextView.setTextSize(C1846570y2m.LJ);
                }
                try {
                    if (sharePackage.getExtras().getBoolean("has_benefit")) {
                        dmtTextView.setText(sharePackage.getExtras().getString("benefit_title"));
                        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(headLayout, R.id.vp6);
                        Intrinsics.checkNotNull(recyclerView);
                        C20647315k4.LIZLLL(recyclerView, null, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 126, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.sha.pa.com62", "wrashpanhea1lay", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                dmtTextView.setText(ImSharePanelTextConfigExp.LIZIZ(dmtTextView.getText().toString(), ImSharePanelTextConfigExp.LIZ().LJI()));
            }
            int i2 = C1846570y2m.LIZ;
            C1846530y2i c1846530y2i = this.b;
            SharePackage sharePackage2 = c1846530y2i.LIZIZ;
            LinearLayout linearLayout = c1846530y2i.LJIIJJI;
            Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
            try {
                if (sharePackage2.getExtras().getBoolean("has_benefit")) {
                    if (linearLayout != null) {
                        layoutParams = linearLayout.getLayoutParams();
                    }
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 45, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.sha.pa.com62", "wrashpanactlay", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x038d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL() {
        /*
            Method dump skipped, instructions count: 966
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.share.panel.SharePanelWidget.LJIILLIIL():void");
    }

    @Override // X.InterfaceC1844290xz6
    public final void LIZIZ(boolean z) {
        LJIJI();
    }

    @Override // X.InterfaceC1034680cvH
    public final void sendSharePackage(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
    }

    @Override // X.InterfaceC1034680cvH
    public final void showFastReplyFragment(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
    }

    @Override // X.InterfaceC1844290xz6
    public final boolean LIZ(int i) {
        C1299570joW c1299570joW;
        ViewGroup viewGroup;
        C1844280xz5 c1844280xz5 = this.w;
        if (c1844280xz5 != null && (c1299570joW = c1844280xz5.LIZ) != null && (viewGroup = c1299570joW.LIZ) != null) {
            viewGroup.setVisibility(8);
            return true;
        }
        return true;
    }

    public final void LJII(boolean z) {
        int i;
        View view = this.y;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sharePanelTopDivider");
            view = null;
        }
        if (z && !this.f10862J) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    public final void LJIIZILJ(boolean z) {
        C1140070ffG c1140070ffG = this.G;
        if (c1140070ffG != null) {
            Context context = this.e;
            SharePanelViewModel sharePanelViewModel = this.f;
            if (sharePanelViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                sharePanelViewModel = null;
            }
            ImageView imageView = this.r;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAwemeRiskWarning");
                imageView = null;
            }
            DmtTextView dmtTextView = this.f10865t;
            if (dmtTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imShareSendToTv");
                dmtTextView = null;
            }
            c1140070ffG.LIZ(context, sharePanelViewModel, imageView, dmtTextView, z);
        }
    }

    @Override // X.InterfaceC1034680cvH
    public final void onRemoveContact(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        RecyclerView recyclerView = this.g;
        SharePanelHeadAdapter sharePanelHeadAdapter = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headRecyclerView");
            recyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
        SharePanelHeadAdapter sharePanelHeadAdapter2 = this.h;
        if (sharePanelHeadAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headAdapter");
        } else {
            sharePanelHeadAdapter = sharePanelHeadAdapter2;
        }
        sharePanelHeadAdapter.LLLLLIL(contact);
        recyclerView.scrollToPosition(iFindFirstVisibleItemPosition);
    }

    public final void LJIIL(boolean z) {
        int iDp2px;
        if (this.C == z) {
            return;
        }
        this.C = z;
        View view = this.j;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editLayout");
            view = null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        DmtEditText dmtEditText = this.k;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            dmtEditText = null;
        }
        ViewGroup.LayoutParams layoutParams2 = dmtEditText.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams2;
        if (z) {
            iDp2px = -UnitUtils.dp2px(16.0d);
        } else {
            iDp2px = UnitUtils.dp2px(16.0d);
        }
        layoutParams3.height += iDp2px;
        DmtEditText dmtEditText2 = this.k;
        if (dmtEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            dmtEditText2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtEditText2, layoutParams3);
        layoutParams.height += iDp2px;
        View view3 = this.j;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editLayout");
        } else {
            view2 = view3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
    }

    public final void LJIILIIL(boolean z) {
        int i;
        float f;
        RemoteImageView remoteImageView = this.l;
        DmtEditText dmtEditText = null;
        if (remoteImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareCover");
            remoteImageView = null;
        }
        if (z) {
            if (((Boolean) this.P.getValue()).booleanValue()) {
                i = 4;
            } else {
                i = 0;
            }
        } else {
            i = 8;
        }
        remoteImageView.setVisibility(i);
        DmtEditText dmtEditText2 = this.k;
        if (dmtEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
        } else {
            dmtEditText = dmtEditText2;
        }
        Context context = dmtEditText.getContext();
        if (z) {
            f = 29.0f;
        } else {
            f = 16.0f;
        }
        int iDip2Px = (int) UIUtils.dip2Px(context, f);
        ViewGroup.LayoutParams layoutParams = dmtEditText.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.rightMargin = iDip2Px;
        marginLayoutParams.setMarginEnd(iDip2Px);
        dmtEditText.requestLayout();
    }

    public final void LJIILL(String str) {
        Aweme awemeExtractAwemeFromSharePackage = ShareUtilImpl.LJJJLIIL().extractAwemeFromSharePackage(this.b.LIZIZ);
        if ((awemeExtractAwemeFromSharePackage != null || (awemeExtractAwemeFromSharePackage = AwemeService.LJIJI().getAwemeById(str)) != null) && awemeExtractAwemeFromSharePackage.shareRiskWarning != null) {
            LJIIZILJ(true);
            IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getShareService().LJJJZ(awemeExtractAwemeFromSharePackage.getAid(), true);
            DmtTextView dmtTextView = null;
            if (this.F != null) {
                DmtTextView dmtTextView2 = this.f10865t;
                if (dmtTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imShareSendToTv");
                } else {
                    dmtTextView = dmtTextView2;
                }
                dmtTextView.setText(this.F);
                return;
            }
            IImShareService shareService = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getShareService();
            ShareAwemeRiskWarnClickListener shareAwemeRiskWarnClickListener = new ShareAwemeRiskWarnClickListener();
            shareAwemeRiskWarnClickListener.LIZIZ(new ALambdaS867S0100000_36(this, 752));
            SpannableString spannableStringLJLLLL = shareService.LJLLLL(awemeExtractAwemeFromSharePackage, shareAwemeRiskWarnClickListener);
            DmtTextView dmtTextView3 = this.f10865t;
            if (dmtTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imShareSendToTv");
                dmtTextView3 = null;
            }
            dmtTextView3.setMovementMethod(LinkMovementMethod.getInstance());
            DmtTextView dmtTextView4 = this.f10865t;
            if (dmtTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imShareSendToTv");
            } else {
                dmtTextView = dmtTextView4;
            }
            dmtTextView.setText(spannableStringLJLLLL);
            this.F = spannableStringLJLLLL;
        }
    }

    @Override // X.InterfaceC1034680cvH
    public final void onDefaultContactSelect(List<IMContact> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (C1845760y1T.LIZ(this.b.LIZIZ)) {
            DmtTextView dmtTextView = null;
            if (list.isEmpty()) {
                DmtTextView dmtTextView2 = this.f10865t;
                if (dmtTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imShareSendToTv");
                    dmtTextView2 = null;
                }
                if (!TextUtils.equals(dmtTextView2.getText(), this.v)) {
                    DmtTextView dmtTextView3 = this.f10865t;
                    if (dmtTextView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("imShareSendToTv");
                    } else {
                        dmtTextView = dmtTextView3;
                    }
                    dmtTextView.setText(this.v);
                    return;
                }
            }
            String string = this.b.LIZIZ.getExtras().getString("key_share_panel_top_title");
            if (string == null || string.length() <= 0) {
                return;
            }
            DmtTextView dmtTextView4 = this.f10865t;
            if (dmtTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imShareSendToTv");
            } else {
                dmtTextView = dmtTextView4;
            }
            dmtTextView.setText(string);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme] */
    /* JADX WARN: Type inference failed for: r0v56, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme] */
    public final void LJ(List<IMContact> list) {
        boolean z;
        Map linkedHashMap;
        Bundle extras = this.b.LIZIZ.getExtras();
        SharePanelHeadAdapter sharePanelHeadAdapter = this.h;
        Emoji emoji = null;
        if (sharePanelHeadAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headAdapter");
            sharePanelHeadAdapter = null;
        }
        extras.putStringArray("recentChatContactList", (String[]) ((Set) sharePanelHeadAdapter.b.B.getValue()).toArray(new String[0]));
        Bundle extras2 = this.b.LIZIZ.getExtras();
        C05EC c05ec = this.n;
        if (c05ec == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checkBoxStub");
            c05ec = null;
        }
        DuxCheckBox duxCheckBox = c05ec.a;
        if (duxCheckBox != null && duxCheckBox.isChecked()) {
            z = true;
        } else {
            z = false;
        }
        extras2.putString("im_checked", String.valueOf(z));
        if (((Boolean) this.f10863O.getValue()).booleanValue()) {
            Bundle extras3 = this.b.LIZIZ.getExtras();
            ShareEmojiPanelComponent shareEmojiPanelComponent = this.B;
            if (shareEmojiPanelComponent != null) {
                emoji = shareEmojiPanelComponent.LJIL;
            }
            extras3.putSerializable("big_emoji", emoji);
        }
        String strLJFF = PoiServiceImpl.LLJJJJLIIL().LJFF();
        if (strLJFF != null) {
            this.b.LIZIZ.getExtras().putString("life_share_ext", strLJFF);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? ExtractAwemeFromSharePackage = ShareUtilImpl.LJJJLIIL().extractAwemeFromSharePackage(this.b.LIZIZ);
        objectRef.element = ExtractAwemeFromSharePackage;
        if (ExtractAwemeFromSharePackage == 0) {
            objectRef.element = AwemeService.LJIJI().getAwemeById(LJI());
        }
        C1D8Q c1d8q = new C1D8Q((Aweme) objectRef.element, list, new ALambdaS310S0300000_36(this, (SharePanelWidget) list, (List<IMContact>) objectRef, (Ref.ObjectRef<Aweme>) 32));
        if (StringExt_androidKt.toJSONObjectOrNull(this.b.LIZIZ.getExtras().getString("ecom_share_track_params")) != null) {
            try {
                Object obj = this.b.LIZIZ.getExtras().get("mob_param_send_message_response");
                if (!TypeIntrinsics.isMutableMap(obj) || (linkedHashMap = (Map) obj) == null) {
                    linkedHashMap = new LinkedHashMap();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.pa.sha12", "dorea1sh", "java/lang/Exception", ProfileManager.VERSION);
                linkedHashMap = new LinkedHashMap();
            }
            linkedHashMap.put("share_content_type", "ecom_related");
            FragmentBundleDataDelegateKt.put(this.b.LIZIZ.getExtras(), "mob_param_send_message_response", linkedHashMap);
        }
        C1027220cjF.LIZIZ().getShareService().LJIIIIZZ(this.b.LIZIZ.getExtras().getString("ecom_share_track_params"), this.b.LIZIZ.getItemType(), "chat_merge", "chat_merge", this.b.LIZIZ.getExtras().getString("enter_from"), list);
        try {
            if (this.b.LIZIZ.getExtras().getBoolean("broadcast_share_success", false)) {
                Event event = new Event("ecomActivityShareSuccess", System.currentTimeMillis(), null);
                event.setMapParams(MapsKt__MapsKt.mapOf(TuplesKt.to("data_json", this.b.LIZIZ.getExtras().getString("data_json", "")), TuplesKt.to("share_platform", this.b.LIZIZ.getExtras().getString("platform", ""))));
                EventCenter.enqueueEvent(event);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.sha.pa.sha12", "dorea1sh", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
        }
        PlayableServiceImpl.LJIIIIZZ().LIZ((Aweme) objectRef.element, this.b.LIZIZ.getExtras().getString("item_id_string"), "IM_inner");
        C2255111D8g.LIZIZ.LJI(c1d8q);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1844110xyo nearby = platformAbility.getNearby();
        String string = this.b.LIZIZ.getExtras().getString("enter_from");
        Aweme aweme = (Aweme) objectRef.element;
        platformAbility.getNearby().LJFF();
        nearby.LIZJ(string, aweme, 1);
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC1034680cvH
    public final void onLoadComplete(List<IMContact> list) {
        boolean z;
        ViewParent parent;
        String strLIZIZ;
        boolean z2;
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ShareStyle.LIZJ(false);
            this.b.LIZLLL.setVisibility(8);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b.LJII, R.id.x5d);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.c1__res_0x7f0a17f9);
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b.LJII, R.id.x4u);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            }
        } else {
            C1846530y2i c1846530y2i = this.b;
            if (c1846530y2i.LJIIJ != null) {
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1846530y2i.LJII, R.id.x4u);
                if (viewGroup != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                }
                C563020Lvt c563020Lvt = this.i;
                if (c563020Lvt == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("headLayout");
                    c563020Lvt = null;
                }
                ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c563020Lvt, R.id.ark);
                View view = this.b.LJIIJ;
                if (view != null) {
                    parent = view.getParent();
                } else {
                    parent = null;
                }
                if (((Boolean) IMShareWidgetCrashFixSetting.LIZ.getValue()).booleanValue() && parent != null && (parent instanceof ViewGroup)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.b.LJIIJ);
                }
                viewGroup2.addView(this.b.LJIIJ);
                viewGroup2.setVisibility(0);
            }
            ShareStyle.LIZJ(true);
            SharePanelHeadAdapter sharePanelHeadAdapter = this.h;
            if (sharePanelHeadAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headAdapter");
                sharePanelHeadAdapter = null;
            }
            sharePanelHeadAdapter.LLLLLILLIL(list, true);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
            if (proxy != null) {
                proxy.logIMShareHeadShow((Map) objectRef.element);
            }
        }
        this.c.onUpdateContact(list);
        C1847680y4Z c1847680y4Z = C1847680y4Z.LIZIZ;
        SharePanelViewModel sharePanelViewModel = this.f;
        if (sharePanelViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sharePanelViewModel = null;
        }
        SharePackage sharePackage = sharePanelViewModel.b;
        if (sharePackage == null || (strLIZIZ = C1841940xvJ.LIZIZ(sharePackage)) == null) {
            strLIZIZ = "";
        }
        if (list.isEmpty()) {
            z2 = true;
        } else {
            z2 = false;
        }
        c1847680y4Z.LIZJ(2, strLIZIZ, z2, "empty_contact", null, null);
    }

    public final void LJIILJJIL(DmtTextView dmtTextView, String str) {
        int length;
        DmtEditText dmtEditText = this.k;
        Drawable drawable = null;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            dmtEditText = null;
        }
        dmtEditText.setText("给我的视频点个赞呗");
        DmtEditText dmtEditText2 = this.k;
        if (dmtEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            dmtEditText2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtEditText2, new ACListenerS40S0100000_2(this, 2916));
        if (dmtTextView != null) {
            int length2 = 0;
            if (str.length() != 0) {
                int iDp2px = UnitUtils.dp2px(13.0d);
                Drawable drawable2 = ContextCompat.getDrawable(dmtTextView.getContext(), R.drawable.__res_0x7f0826e3);
                if (drawable2 != null) {
                    drawable2.setBounds(0, 0, iDp2px, iDp2px);
                    drawable = drawable2;
                }
                C2189808bF c2189808bF = new C2189808bF(drawable, UnitUtils.dp2px(4.0d), UnitUtils.dp2px(2.0d));
                int i = -1;
                int length3 = str.length() - 1;
                if (length3 >= 0) {
                    while (true) {
                        int i2 = length3 - 1;
                        if (str.charAt(length3) == '{') {
                            i = length3;
                            break;
                        } else if (i2 < 0) {
                            break;
                        } else {
                            length3 = i2;
                        }
                    }
                }
                String strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "{}", " ", false, 4, (Object) null);
                int i3 = i + 1;
                if (strReplace$default != null) {
                    length = strReplace$default.length();
                } else {
                    length = 0;
                }
                int iMin = Math.min(i3, length);
                if (strReplace$default != null) {
                    length2 = strReplace$default.length();
                }
                SpannableString spannableString = new SpannableString(String.valueOf(strReplace$default));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c2189808bF, i, iMin, 17);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F39229")), i, length2, 17);
                dmtTextView.setText(spannableString);
            }
        }
    }

    public final void LJIIJJI(IMContact iMContact, boolean z, int i) {
        ShareEmojiPanelComponent shareEmojiPanelComponent;
        String uid;
        SharePanelViewModel sharePanelViewModel = null;
        if (z) {
            C1744080vNT.LJI(iMContact, this.b, LinkScene.OUT_SHARE);
            this.b.LIZIZ.getExtras().putString("click_position", String.valueOf(i));
            new C1854550yFe();
            C1854550yFe.LLILZ(this.b.LIZIZ, iMContact, false, false, "chat_head");
            SharePanelViewModel sharePanelViewModel2 = this.f;
            if (sharePanelViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                sharePanelViewModel2 = null;
            }
            sharePanelViewModel2.LIZJ().add(iMContact);
            this.c.onChannelShare("chat_mergeIM", this.b.LIZIZ);
            if (iMContact instanceof IMConversation) {
                uid = ((IMConversation) iMContact).getConversationId();
            } else if (iMContact instanceof IMUser) {
                uid = ((IMUser) iMContact).getUid();
            } else {
                uid = "";
            }
            Bundle extras = this.b.LIZIZ.getExtras();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("share_order_prefix_");
            sb.append(uid);
            extras.putString(StringBuilderCache.release(sb), String.valueOf(i));
        } else {
            C1744080vNT.LJ(iMContact, LinkScene.OUT_SHARE);
            SharePanelViewModel sharePanelViewModel3 = this.f;
            if (sharePanelViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                sharePanelViewModel3 = null;
            }
            sharePanelViewModel3.LIZJ().remove(iMContact);
            LJIJJLI();
        }
        SharePanelViewModel sharePanelViewModel4 = this.f;
        if (sharePanelViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            sharePanelViewModel = sharePanelViewModel4;
        }
        Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(sharePanelViewModel.LIZJ());
        if (((Boolean) this.f10863O.getValue()).booleanValue() && (shareEmojiPanelComponent = this.B) != null) {
            shareEmojiPanelComponent.LIZIZ(mutableSet.size());
        }
        C1844280xz5 c1844280xz5 = this.w;
        if (c1844280xz5 != null) {
            c1844280xz5.LIZ(mutableSet);
        }
        this.c.onContactSelect(iMContact, z);
        LJIILLIIL();
        LJIJI();
        LJIJ();
    }

    @Override // X.InterfaceC1034680cvH
    public final boolean onContactSelect(IMContact contact, boolean z, int i) {
        SharePanelWidget sharePanelWidget;
        SharePanelWidget sharePanelWidget2;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(contact, "contact");
        SharePanelViewModel sharePanelViewModel = null;
        if (contact instanceof FakeAddWeChatFriendsContact) {
            sharePanelWidget = this;
        } else {
            sharePanelWidget = null;
        }
        if (sharePanelWidget != null) {
            LIZLLL();
            return false;
        }
        if (contact instanceof FakeRecentShareContact) {
            sharePanelWidget2 = this;
        } else {
            sharePanelWidget2 = null;
        }
        if (sharePanelWidget2 != null) {
            if (!LJIIIIZZ()) {
                IMChatShareHelper iMChatShareHelper = IMChatShareHelper.LIZ;
                Context context = this.e;
                SharePanelViewModel sharePanelViewModel2 = this.f;
                if (sharePanelViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    sharePanelViewModel2 = null;
                }
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) sharePanelViewModel2.LIZJ());
                iMChatShareHelper.getClass();
                if (IMChatShareHelper.LIZIZ(context, mutableList)) {
                    C1838810xqG c1838810xqG = C1838810xqG.LIZIZ;
                    PlatformAbility.LIZIZ.getShare().recordLastShareType("chat_merge");
                    SharePanelViewModel sharePanelViewModel3 = this.f;
                    if (sharePanelViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        sharePanelViewModel3 = null;
                    }
                    ALambdaS135S0101000_36 aLambdaS135S0101000_36 = new ALambdaS135S0101000_36(this, i, 2);
                    sharePanelViewModel3.getClass();
                    List<IMContact> list = sharePanelViewModel3.s;
                    if (list != null) {
                        aLambdaS135S0101000_36.invoke(list);
                    } else {
                        if (IMShareListSortExp.LIZ() != 2 && IMShareListSortExp.LIZ() != 1) {
                            aLambdaS135S0101000_36.invoke(null);
                            return false;
                        }
                        Task.call(new ACallableS129S0200000_36(sharePanelViewModel3, aLambdaS135S0101000_36, 13), ImThreadManager.LJFF());
                        return false;
                    }
                }
            }
            return false;
        }
        if ((contact instanceof FakeMoreIMContact) && this != null) {
            LJFF();
            return false;
        }
        C1838810xqG c1838810xqG2 = C1838810xqG.LIZIZ;
        PlatformAbility.LIZIZ.getShare().recordLastShareType("chat_merge");
        boolean zLJIIIIZZ = LJIIIIZZ();
        if (zLJIIIIZZ) {
            i2 = 1;
        } else {
            i2 = 25;
        }
        if (z) {
            SharePanelViewModel sharePanelViewModel4 = this.f;
            if (sharePanelViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                sharePanelViewModel4 = null;
            }
            if (sharePanelViewModel4.LIZJ().size() >= i2) {
                SharePanelViewModel sharePanelViewModel5 = this.f;
                if (sharePanelViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    sharePanelViewModel = sharePanelViewModel5;
                }
                if (!sharePanelViewModel.LIZJ().contains(contact)) {
                    if (!zLJIIIIZZ) {
                        if (this.w == null) {
                            i3 = R.string.__res_0x7f114beb;
                        } else {
                            i3 = R.string.__res_0x7f114bec;
                        }
                        Context context2 = this.e;
                        DmtToast.makeNeutralToast(context2, context2.getString(i3, Integer.valueOf(i2))).show();
                    }
                    return false;
                }
            }
        }
        XrtcProxyServiceImpl.LJJIJ();
        LJIIJJI(contact, z, i);
        return true;
    }

    @Override // X.InterfaceC1034680cvH
    public final void checkAndShare(boolean z, IMContact iMContact, int i) {
        int length;
        String str;
        IExternalShareService shareService;
        IIMService iIMService = IMProxy.get();
        if (iIMService != null && (shareService = iIMService.getShareService()) != null) {
            shareService.LJI(LJI());
        }
        if (C1866920yZb.LIZ(this.e)) {
            return;
        }
        LJIIJ();
        if (!this.c.onPreShare(this.b.LIZIZ)) {
            CrashlyticsWrapper.log("SharePanelWidget cancel share by callback");
            return;
        }
        SharePanelViewModel sharePanelViewModel = this.f;
        if (sharePanelViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sharePanelViewModel = null;
        }
        List<IMContact> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) sharePanelViewModel.LIZJ());
        if (mutableList.isEmpty()) {
            DmtToast.makeNegativeToast(this.e, R.string.__res_0x7f1112fb).show();
            return;
        }
        DmtEditText dmtEditText = this.k;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            dmtEditText = null;
        }
        Editable text = dmtEditText.getText();
        boolean z2 = false;
        if (text != null) {
            length = text.length();
        } else {
            length = 0;
        }
        if (length > Constants.LIZIZ) {
            DmtToast.makeNegativeToast(this.e, R.string.__res_0x7f11442a).show();
            return;
        }
        this.b.LIZIZ.getExtras().putString("platform", "chat_head");
        Bundle extras = this.b.LIZIZ.getExtras();
        IMChatShareHelper.LIZ.getClass();
        extras.putString("recent_share_cnt", String.valueOf(IMChatShareHelper.LIZJ(mutableList)));
        this.b.LIZIZ.getExtras().putString("recent_share_con_ids", IMChatShareHelper.LIZLLL());
        Bundle extras2 = this.b.LIZIZ.getExtras();
        DmtEditText dmtEditText2 = this.k;
        if (dmtEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            dmtEditText2 = null;
        }
        Editable text2 = dmtEditText2.getText();
        if (text2 == null || StringsKt__StringsKt.isBlank(text2)) {
            z2 = true;
        }
        String str2 = "0";
        if (z2) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        extras2.putString("is_with_text", str);
        Bundle extras3 = this.b.LIZIZ.getExtras();
        if (mutableList.size() > 1) {
            str2 = ProfileManager.VERSION;
        }
        extras3.putString("is_more_chat", str2);
        this.b.LIZIZ.getExtras().getString("enter_method", "");
        SharePanelViewModel sharePanelViewModel2 = this.f;
        if (sharePanelViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sharePanelViewModel2 = null;
        }
        sharePanelViewModel2.LIZ();
        IMChatShareHelper.LJIIIIZZ(mutableList);
        C1844280xz5 c1844280xz5 = this.w;
        if (c1844280xz5 != null && c1844280xz5.LIZLLL) {
            CreateGroupShareUtil createGroupShareUtil = CreateGroupShareUtil.LIZ;
            SharePackage sharePackage = this.b.LIZIZ;
            ALambdaS920S0100000_36 aLambdaS920S0100000_36 = new ALambdaS920S0100000_36(this, 425);
            createGroupShareUtil.getClass();
            CreateGroupShareUtil.LJ(mutableList, sharePackage, aLambdaS920S0100000_36);
            return;
        }
        LJ(mutableList);
    }
}
