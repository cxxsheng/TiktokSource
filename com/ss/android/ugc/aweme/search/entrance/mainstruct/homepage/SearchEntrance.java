package com.ss.android.ugc.aweme.search.entrance.mainstruct.homepage;

import O.O;
import X.C011U;
import X.C0HHR;
import X.C0LNJ;
import X.C0T9N;
import X.C0XUV;
import X.C0XUX;
import X.C0XW1;
import X.C1022190cb8;
import X.C1057940dWn;
import X.C1147690frY;
import X.C1166630gM6;
import X.C1167410gNM;
import X.C1167420gNN;
import X.C1179030gg6;
import X.C1221070hlu;
import X.C1225580htB;
import X.C1225600htD;
import X.C1225610htE;
import X.C1225670htK;
import X.C1225760htT;
import X.C1225790htW;
import X.C1225830hta;
import X.C1225930htk;
import X.C1225960htn;
import X.C1232430i4E;
import X.C1348450l5M;
import X.C18DZ;
import X.C19343610fH;
import X.C1975207hj;
import X.C1BN0;
import X.C1BTK;
import X.C1D5G;
import X.C1IUN;
import X.C2002107m4;
import X.C20175513qA;
import X.C20199513u2;
import X.C20517915Ag;
import X.C20524115Cq;
import X.C21626919dg;
import X.C2209211BRs;
import X.C2401111IsM;
import X.C619370OAy;
import X.C788130Up6;
import X.C870870XzG;
import X.InterfaceC1057950dWo;
import X.InterfaceC1234520i7b;
import X.InterfaceC1676770tcu;
import X.InterfaceC1681770tky;
import X.InterfaceC2137908Ja;
import X.InterfaceC853660XUb;
import X.InterfaceC853700XUf;
import Y.AObjectS164S0100000_26;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotoFirstLaunchOptAB2;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.c2feed.exp.C2FeedSearchExp;
import com.ss.android.ugc.aweme.c2feed.helper.C2GlobalVariable;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.widget.CollectionSuccessSnackBarManager;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.homepage.caption.CaptionBusiness;
import com.ss.android.ugc.aweme.homepage.caption.CaptionDismissReason;
import com.ss.android.ugc.aweme.homepage.caption.CaptionShowFailedReason;
import com.ss.android.ugc.aweme.homepage.config.HomePageRightEntranceList;
import com.ss.android.ugc.aweme.homepage.tab.defaultimpl.HomePageDiffAbilityDefaultImpl;
import com.ss.android.ugc.aweme.main.experiment.ScreenInBurnStrategyV6Experiment;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchEntranceNonshowMob;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLiveStatusTouchPrefetch;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchStartupPerfOptExperiment;
import com.ss.android.ugc.aweme.search.caption.CaptionInfo;
import com.ss.android.ugc.aweme.search.caption.LinkMatch;
import com.ss.android.ugc.aweme.search.caption.ToastMsg;
import com.ss.android.ugc.aweme.search.entrance.mainstruct.c2feed.experiment.SearchDoubleColumnSar;
import com.ss.android.ugc.aweme.search.entrance.mainstruct.homepage.SearchEntrance;
import com.ss.android.ugc.aweme.search.entrance.mainstruct.homepage.SearchEntrance$realShowSearchTaskTips$1;
import com.ss.android.ugc.aweme.search.helper.CloseReason;
import com.ss.android.ugc.aweme.search.helper.ISearchCaptionHelper;
import com.ss.android.ugc.aweme.search.helper.ISearchGuessTouchPrefetchHelper;
import com.ss.android.ugc.aweme.search.helper.ISearchInterDataPrefetchHelper;
import com.ss.android.ugc.aweme.search.helper.ISearchLiveStatusPrefetchHelper;
import com.ss.android.ugc.aweme.search.helper.SearchCaptionManager;
import com.ss.android.ugc.aweme.search.model.AfterFeedExtra;
import com.ss.android.ugc.aweme.service.lite.ISearchGoldService;
import com.ss.android.ugc.aweme.service.lite.ISearchTaskTipsPopupWindow;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class SearchEntrance extends C20517915Ag implements InterfaceC1057950dWo, WeakHandler.IHandler {
    public int A;
    public int B;
    public C1057940dWn c;
    public boolean d;
    public C1225790htW e;
    public ISearchTaskTipsPopupWindow f;
    public Disposable g;
    public final Lazy h;
    public long i;
    public boolean j;
    public boolean k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final C1221070hlu f12106m;
    public Runnable n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS164S0100000_26 f12107t;
    public boolean u;
    public boolean v;
    public final String w;
    public View x;
    public C1225600htD y;
    public CaptionInfo z;

    @Override // X.C20517915Ag
    public final String LJ() {
        return "搜索";
    }

    @Override // X.InterfaceC1057950dWo
    public final String kH() {
        return "feed";
    }

    @Override // X.InterfaceC1057950dWo
    public final C1057940dWn yt() {
        return this.c;
    }

    @Override // X.InterfaceC1057950dWo
    public final C1057940dWn Sq0() {
        C1057940dWn c1057940dWn = this.c;
        this.c = null;
        return c1057940dWn;
    }

    @Override // X.InterfaceC1057950dWo
    public final boolean dU() {
        return LJJIL();
    }

    @Override // X.InterfaceC1057950dWo
    public final View kx() {
        return LJJIJIL();
    }

    @Override // X.InterfaceC1057950dWo
    public final View uS() {
        return LJJIIZI();
    }

    public static boolean LJJIL() {
        InterfaceC853700XUf mPFHomeCaptionAbility = EzHomePage.getMPFHomeCaptionAbility();
        if (mPFHomeCaptionAbility != null && mPFHomeCaptionAbility.tZ()) {
            return true;
        }
        return false;
    }

    public final FragmentActivity LJJIFFI() {
        Context context = this.a.LIZ;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (FragmentActivity) context;
    }

    public final C21626919dg LJJIIJZLJL() {
        return (C21626919dg) this.p.getValue();
    }

    @Override // X.InterfaceC1057950dWo
    public final void LJLJJI() {
        LJJIJLIJ(CloseReason.ELSE, getAweme());
    }

    public static long LJJIJIIJIL() {
        if (PhotoFirstLaunchOptAB2.LIZ().getSearchMethod()) {
            return System.currentTimeMillis() / 1000;
        }
        return TimeManager.inst().getCurrentTimeStamp() / 1000;
    }

    @Override // X.C20517915Ag, X.InterfaceC2254871D7i
    public final C20524115Cq LIZ() {
        return HomePageDiffAbilityDefaultImpl.LJJIJIIJIL().LJJIIZ(AFLambdaS324S0000000_26.get$arr$(729));
    }

    @Override // X.C20517915Ag
    public final void LJIIIZ() {
        if (ABManager.getInstance().getIntValue(true, "entrance_component_leak_repair", 31744, 1) == 1) {
            C870870XzG.LIZIZ(LJJIFFI(), this);
        } else {
            EventBusWrapper.unregister(this);
        }
    }

    @Override // X.C20517915Ag
    public final void LJIIJ() {
        this.j = false;
        C2209211BRs.LIZ(LJJIFFI()).c.LJ(null, this.f12107t);
        LJJ(true);
    }

    public final ImageView LJJIIZI() {
        InterfaceC853660XUb topCornerAbility = EzHomePage.getTopCornerAbility();
        if (topCornerAbility != null) {
            return topCornerAbility.kG(LJI());
        }
        return null;
    }

    public final View LJJIJIL() {
        InterfaceC853660XUb topCornerAbility = EzHomePage.getTopCornerAbility();
        if (topCornerAbility != null) {
            return topCornerAbility.z1(LJI());
        }
        return null;
    }

    public final Aweme getAweme() {
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity fragmentActivityLJJIFFI = LJJIFFI();
        c788130Up6.getClass();
        InterfaceC1676770tcu interfaceC1676770tcu = (InterfaceC1676770tcu) C788130Up6.LJFF(InterfaceC1676770tcu.class, fragmentActivityLJJIFFI);
        if (interfaceC1676770tcu != null) {
            return interfaceC1676770tcu.getCurrentAweme();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0htW] */
    @Override // X.InterfaceC1057950dWo
    public final boolean se1() {
        if (this.e == null) {
            this.e = new Object() { // from class: X.0htW
                {
                    if (this.LIZ.LJJIIZI() != null) {
                        final FragmentActivity fragmentActivityLJJIFFI = this.LIZ.LJJIFFI();
                        final ImageView imageViewLJJIIZI = this.LIZ.LJJIIZI();
                        Intrinsics.checkNotNull(imageViewLJJIIZI);
                        new AbstractC1225920htj(fragmentActivityLJJIFFI, imageViewLJJIIZI) { // from class: X.0hti
                            public final Function0<Unit> LIZIZ;
                            public final Function0<Unit> LIZJ;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new Object(fragmentActivityLJJIFFI, imageViewLJJIIZI) { // from class: X.0htj
                                    public final View LIZ;

                                    {
                                        Intrinsics.checkNotNullParameter(fragmentActivityLJJIFFI, "activity");
                                        Intrinsics.checkNotNullParameter(imageViewLJJIIZI, "anchorOrParent");
                                        this.LIZ = imageViewLJJIIZI;
                                    }
                                };
                                Intrinsics.checkNotNullParameter(fragmentActivityLJJIFFI, "activity");
                                Intrinsics.checkNotNullParameter(imageViewLJJIIZI, "anchorOrParent");
                                this.LIZIZ = null;
                                this.LIZJ = null;
                            }
                        };
                    }
                }
            };
        }
        C1225790htW c1225790htW = this.e;
        Intrinsics.checkNotNull(c1225790htW);
        c1225790htW.getClass();
        return true;
    }

    @Override // X.InterfaceC1057950dWo
    public final void uP0() {
        ImageView imageViewLJJIIZI;
        if (!LJJIL() && (imageViewLJJIIZI = LJJIIZI()) != null) {
            imageViewLJJIIZI.setAlpha(1.0f);
        }
    }

    public static void LJJJLZIJ() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pop_name", "search_redpack");
        jSONObject.put("show_way", "task_to_feed");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("lite_popup_click", jSONObject, "com.ss.android.ugc.aweme.search.entrance.mainstruct.homepage.SearchEntrance", "com.ss.android.ugc.aweme.search.entrance.mainstruct.homepage.SearchEntrance", "sendPopupClickEvent", "()V", "0");
    }

    public final boolean LJJIZ() {
        String str = (String) ((HashMap) C1147690frY.LIZIZ()).get(0);
        if (str == null) {
            str = "";
        }
        return C2209211BRs.LIZ(LJJIFFI()).f.LIZJ(str);
    }

    @Override // X.C20517915Ag
    public final void LJIIIIZZ() {
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity fragmentActivityLJJIFFI = LJJIFFI();
        c788130Up6.getClass();
        C788130Up6.LJ(InterfaceC1057950dWo.class, this, fragmentActivityLJJIFFI);
        if (ABManager.getInstance().getIntValue(true, "entrance_component_leak_repair", 31744, 1) == 1) {
            C870870XzG.LIZ(LJJIFFI(), this);
        } else {
            EventBusWrapper.register(this);
        }
        this.x = LJJIIZI();
        ImageView imageViewLJJIIZI = LJJIIZI();
        if (imageViewLJJIIZI != null) {
            ViewCompat.setTransitionName(imageViewLJJIIZI, LJJIFFI().getResources().getString(R.string.__res_0x7f11784c));
        }
        C2002107m4.Yk1(LJJIFFI(), this.a.LIZ().getViewLifecycleOwner(), new InterfaceC2137908Ja() { // from class: X.0htY
            @Override // X.InterfaceC2137908Ja
            public final void Uj(Aweme aweme) {
                this.a.i = System.currentTimeMillis();
            }
        });
        ImageView imageViewLJJIIZI2 = LJJIIZI();
        if (imageViewLJJIIZI2 != null) {
            C0HHR.LJ(imageViewLJJIIZI2, new C0T9N() { // from class: X.0htS
                @Override // X.C0T9N
                public final void LIZ(View view, AccessibilityNodeInfoCompat info) {
                    String string;
                    Intrinsics.checkNotNullParameter(info, "info");
                    info.setClassName(Button.class.getName());
                    FragmentActivity fragmentActivityLJJIFFI2 = this.LIZ.LJJIFFI();
                    if (fragmentActivityLJJIFFI2 != null) {
                        string = fragmentActivityLJJIFFI2.getString(R.string.__res_0x7f110048);
                    } else {
                        string = null;
                    }
                    info.setContentDescription(string);
                }
            });
        }
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.yV(new InterfaceC1234520i7b() { // from class: X.0htZ
                @Override // X.InterfaceC1234520i7b
                public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                    this.a.LJLJJI();
                }
            }, "homepage_home");
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, kotlin.Unit] */
    @Override // X.C20517915Ag
    public final void LJIIL() {
        C1166630gM6 searchTaskModel;
        long j;
        this.j = true;
        C2209211BRs.LIZ(LJJIFFI()).c.LIZIZ(this.a.LIZ(), this.f12107t);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            Intent intent = LJJIFFI().getIntent();
            String stringExtra = intent.getStringExtra("enter_from");
            String stringExtra2 = intent.getStringExtra("search_gold_toast");
            if (TextUtils.equals("search_task", stringExtra)) {
                if ((stringExtra2 == null || stringExtra2.length() == 0) && ((searchTaskModel = C1IUN.LIZJ.LLLLZI().getSearchTaskModel()) == null || (stringExtra2 = searchTaskModel.LJIIL()) == null)) {
                    stringExtra2 = "";
                }
                if (LJJIL()) {
                    LJJIJLIJ(CloseReason.ELSE, getAweme());
                    j = 700;
                } else {
                    j = 100;
                }
                C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
                C1022190cb8 c1022190cb8 = new C1022190cb8(HomePageRightEntranceList.HOMEPAGE_RIGHT_SEARCH.getId(), 5, null, null, Integer.valueOf(ISearchGoldService.Companion.getGoldCoinIconId()), stringExtra2, 12);
                c1022190cb8.LIZLLL = false;
                c1022190cb8.LIZIZ = "right_search_routine_gold_bubble";
                View viewLJJIJIL = LJJIJIL();
                if (viewLJJIJIL != null) {
                    TimonTransmit.android_view_View_postDelayed(viewLJJIJIL, new C1225760htT(this, mPFHomeTabBubbleAbility, c1022190cb8), j);
                }
                intent.removeExtra("enter_from");
                intent.removeExtra("search_gold_toast");
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        LJIL();
        this.i = System.currentTimeMillis();
    }

    public final void LJIL() {
        CaptionInfo captionInfo;
        long endTime;
        Aweme currentAweme;
        CaptionInfo.ExtraStruct extraStruct;
        IBaseListFragmentPanel iBaseListFragmentPanelLl;
        if (!this.j || !LJJIZ() || (captionInfo = this.z) == null) {
            return;
        }
        long jLJJIJIIJIL = LJJIJIIJIL();
        CaptionInfo.ExtraStruct extraStruct2 = captionInfo.getExtraStruct();
        if (extraStruct2 != null) {
            endTime = extraStruct2.getEndTime();
        } else {
            endTime = 0;
        }
        if (jLJJIJIIJIL > endTime) {
            return;
        }
        FragmentActivity fragmentActivityLJJIFFI = LJJIFFI();
        Intrinsics.checkNotNull(fragmentActivityLJJIFFI, "null cannot be cast to non-null type com.bytedance.ies.uikit.base.AbsActivity");
        if (((AbsActivity) fragmentActivityLJJIFFI).isViewValid()) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity fragmentActivityLJJIFFI2 = LJJIFFI();
            c788130Up6.getClass();
            InterfaceC1676770tcu interfaceC1676770tcu = (InterfaceC1676770tcu) C788130Up6.LJFF(InterfaceC1676770tcu.class, fragmentActivityLJJIFFI2);
            if (interfaceC1676770tcu != null && (currentAweme = interfaceC1676770tcu.getCurrentAweme()) != null) {
                ActivityResultCaller activityResultCallerSY0 = interfaceC1676770tcu.SY0();
                if ((activityResultCallerSY0 instanceof InterfaceC1681770tky) && (iBaseListFragmentPanelLl = ((InterfaceC1681770tky) activityResultCallerSY0).Ll()) != null) {
                    iBaseListFragmentPanelLl.getCurIndex();
                }
                if (LJIIZILJ(currentAweme, interfaceC1676770tcu) && !currentAweme.isLive() && !C19343610fH.LIZIZ.LIZ().LJIIIZ() && (extraStruct = captionInfo.getExtraStruct()) != null && extraStruct.getShowStyle() == 1 && LJJJZ(currentAweme)) {
                    this.z = null;
                }
            }
        }
    }

    @Subscribe
    public final void onSearchLongBarEntranceShowEvent(C1225600htD event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.y = event;
    }

    @Override // X.C20517915Ag, X.InterfaceC2254871D7i
    public final void LIZLLL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        px0(new C1221070hlu(), false, false, false);
    }

    @Subscribe
    public final void onDeleteLivePreviewEvent(C0LNJ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.k = true;
    }

    @Subscribe
    public final void onSearchLongBarEntrancePositionEvent(C1225670htK event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.A = event.LIZ;
    }

    @Subscribe
    public final void onSearchLongBarMayShowPositionEvent(C1225610htE event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.B = event.LIZ;
    }

    @Subscribe
    public final void onSearchTaskTipsShowEvent(C619370OAy event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.u = event.LIZ;
    }

    public static String LJJIJIIJI(String str) {
        if (TextUtils.equals(str, "homepage_fresh")) {
            str = C2401111IsM.LIZIZ.LJJIIJZLJL();
        }
        if (str == null) {
            return "homepage_hot";
        }
        return str;
    }

    public final void LJJ(boolean z) {
        ISearchTaskTipsPopupWindow iSearchTaskTipsPopupWindow = this.f;
        if (iSearchTaskTipsPopupWindow != null && iSearchTaskTipsPopupWindow.isShowing()) {
            ISearchTaskTipsPopupWindow iSearchTaskTipsPopupWindow2 = this.f;
            if (iSearchTaskTipsPopupWindow2 != null) {
                iSearchTaskTipsPopupWindow2.dismiss();
            }
            if (z) {
                this.f = null;
            }
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Integer numValueOf;
        if (message != null && (numValueOf = Integer.valueOf(message.what)) != null && numValueOf.intValue() == 5000) {
            LJJJLL("5sInvisibleDiggingStrategy", true);
            vi0(true, false);
        }
    }

    @Subscribe
    public final void onSearchLongBarEntranceShowEvent(C1225580htB event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z = event.LIZ;
        this.d = z;
        if (z) {
            LJJIJLIJ(CloseReason.ELSE, getAweme());
        }
    }

    public static String LJIILJJIL(Aweme aweme) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("caption_level", LJJII(aweme));
            jSONObject.put("search_log_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.mai4.ho.sea10", "busealex", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIJJLI(com.ss.android.ugc.aweme.feed.model.Aweme r5) {
        /*
            long r3 = LJJIJIIJIL()
            if (r5 == 0) goto L27
            com.ss.android.ugc.aweme.search.caption.LinkMatch r0 = r5.getLinkMatch()
            if (r0 == 0) goto L27
            com.ss.android.ugc.aweme.search.caption.CaptionInfo r5 = r0.getCaptionInfo()
            if (r5 == 0) goto L28
            com.ss.android.ugc.aweme.search.caption.CaptionInfo$ExtraStruct r0 = r5.getExtraStruct()
            if (r0 == 0) goto L28
            long r1 = r0.getEndTime()
        L1c:
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L2b
            java.lang.String r0 = "expired"
            LJJJJI(r3, r5, r0)
            r0 = 1
            return r0
        L27:
            r5 = 0
        L28:
            r1 = 0
            goto L1c
        L2b:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.entrance.mainstruct.homepage.SearchEntrance.LJIJJLI(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    public final void LJIJ(ISearchInterDataPrefetchHelper iSearchInterDataPrefetchHelper) {
        ISearchLiveStatusPrefetchHelper iSearchLiveStatusPrefetchHelperLLLF;
        String strLJJIJIIJI = LJJIJIIJI(LJJIIJZLJL().getEventType());
        C1IUN c1iun = C1IUN.LIZJ;
        ISearchGuessTouchPrefetchHelper iSearchGuessTouchPrefetchHelperLJZI = c1iun.LJZI();
        if (iSearchGuessTouchPrefetchHelperLJZI != null) {
            iSearchGuessTouchPrefetchHelperLJZI.guessSearchFetchCancel(strLJJIJIIJI, "feed");
        }
        if (iSearchInterDataPrefetchHelper != null) {
            iSearchInterDataPrefetchHelper.cancelGold(strLJJIJIIJI, "feed");
            iSearchInterDataPrefetchHelper.cancelHot(strLJJIJIIJI, "feed");
        }
        c1iun.LLJILJILJ().cancel();
        if (SearchLiveStatusTouchPrefetch.LIZ() && (iSearchLiveStatusPrefetchHelperLLLF = c1iun.LLLF()) != null) {
            iSearchLiveStatusPrefetchHelperLLLF.reset();
        }
        Runnable runnable = this.n;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // X.InterfaceC1057950dWo
    public final void hz(final String str) {
        View view;
        if (Intrinsics.areEqual(((IGoldBoosterService) this.h.getValue()).luckyCatFragmentChange().getValue(), Boolean.TRUE)) {
            View view2 = this.x;
            if (view2 != null) {
                TimonTransmit.android_view_View_postDelayed(view2, new Runnable() { // from class: X.0htU
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ String c = "task_to_feed";

                    @Override // java.lang.Runnable
                    public final void run() {
                        View view3;
                        SearchEntrance searchEntrance = this.a;
                        String str2 = str;
                        String str3 = this.c;
                        searchEntrance.getClass();
                        if (!SearchEntrance.LJJIL() && (view3 = searchEntrance.x) != null) {
                            TimonTransmit.android_view_View_post(view3, new SearchEntrance$realShowSearchTaskTips$1(searchEntrance, str2, str3));
                        }
                    }
                }, 500L);
                return;
            }
            return;
        }
        if (LJJIL() || (view = this.x) == null) {
            return;
        }
        TimonTransmit.android_view_View_post(view, new SearchEntrance$realShowSearchTaskTips$1(this, str, "task_to_feed"));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchEntrance(C0XW1 entranceContext) {
        super(entranceContext);
        Intrinsics.checkNotNullParameter(entranceContext, "entranceContext");
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1361));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 658));
        this.f12106m = new C1221070hlu();
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 874));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 873));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 875));
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(883));
        this.s = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(728));
        this.f12107t = new AObjectS164S0100000_26(this, 154);
        this.w = "launch_to_feed";
        this.A = -1;
        this.B = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJJII(com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            java.lang.String r5 = ""
            if (r6 == 0) goto L1b
            com.ss.android.ugc.aweme.search.caption.LinkMatch r0 = r6.getLinkMatch()     // Catch: java.lang.Exception -> L36
            if (r0 == 0) goto L1b
            com.ss.android.ugc.aweme.search.caption.CaptionInfo r0 = r0.getCaptionInfo()     // Catch: java.lang.Exception -> L36
            if (r0 == 0) goto L1b
            com.ss.android.ugc.aweme.search.caption.CaptionInfo$ExtraStruct r0 = r0.getExtraStruct()     // Catch: java.lang.Exception -> L36
            if (r0 == 0) goto L1b
            java.lang.String r2 = r0.getLogPb()     // Catch: java.lang.Exception -> L36
            goto L1c
        L1b:
            r2 = 0
        L1c:
            if (r2 == 0) goto L26
            int r0 = r2.length()     // Catch: java.lang.Exception -> L36
            if (r0 == 0) goto L26
            r0 = 0
            goto L27
        L26:
            r0 = 1
        L27:
            if (r0 == 0) goto L2a
            return r5
        L2a:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L36
            r1.<init>(r2)     // Catch: java.lang.Exception -> L36
            java.lang.String r0 = "caption_level"
            java.lang.String r0 = r1.optString(r0)     // Catch: java.lang.Exception -> L36
            return r0
        L36:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sea.ent.mai4.ho.sea10"
            java.lang.String r2 = "gcap1levflpb"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.entrance.mainstruct.homepage.SearchEntrance.LJJII(com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.String");
    }

    public static String LJJJIL(String str) {
        String strCurrentShowTab;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && (strCurrentShowTab = topTabAbility.currentShowTab(true)) != null) {
            int iHashCode = strCurrentShowTab.hashCode();
            if (iHashCode != 226429261) {
                if (iHashCode != 625896011) {
                    if (iHashCode == 910603205 && strCurrentShowTab.equals("homepage_mall")) {
                        return "homepage_mall_feed";
                    }
                    return str;
                }
                if (!strCurrentShowTab.equals("homepage_hangout")) {
                    return str;
                }
                return "homepage_hangout_feed";
            }
            if (!strCurrentShowTab.equals("homepage_groupon")) {
                return str;
            }
            return "homepage_life_feed";
        }
        return str;
    }

    public final boolean LJJJZ(final Aweme aweme) {
        int width;
        int height;
        int width2;
        int height2;
        Drawable drawable;
        ImageView.ScaleType scaleType;
        View viewPB0;
        InterfaceC853700XUf mPFHomeCaptionAbility;
        String keyword;
        LinkMatch linkMatch;
        CaptionInfo captionInfo;
        int[] iArr = new int[2];
        View viewLJJIJIL = LJJIJIL();
        if (viewLJJIJIL != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLJJIJIL, iArr);
        }
        int[] iArr2 = new int[2];
        ImageView imageViewLJJIIZI = LJJIIZI();
        if (imageViewLJJIIZI != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(imageViewLJJIIZI, iArr2);
        }
        View viewLJJIJIL2 = LJJIJIL();
        if (viewLJJIJIL2 != null) {
            width = viewLJJIJIL2.getWidth();
        } else {
            width = 0;
        }
        View viewLJJIJIL3 = LJJIJIL();
        if (viewLJJIJIL3 != null) {
            height = viewLJJIJIL3.getHeight();
        } else {
            height = 0;
        }
        float f = iArr[0];
        float f2 = iArr[1];
        ImageView imageViewLJJIIZI2 = LJJIIZI();
        if (imageViewLJJIIZI2 != null) {
            width2 = imageViewLJJIIZI2.getWidth();
        } else {
            width2 = 0;
        }
        ImageView imageViewLJJIIZI3 = LJJIIZI();
        if (imageViewLJJIIZI3 != null) {
            height2 = imageViewLJJIIZI3.getHeight();
        } else {
            height2 = 0;
        }
        float f3 = iArr2[0];
        float f4 = iArr2[1];
        ImageView imageViewLJJIIZI4 = LJJIIZI();
        CaptionInfo captionInfo2 = null;
        if (imageViewLJJIIZI4 != null) {
            drawable = imageViewLJJIIZI4.getDrawable();
        } else {
            drawable = null;
        }
        ImageView imageViewLJJIIZI5 = LJJIIZI();
        if (imageViewLJJIIZI5 != null) {
            scaleType = imageViewLJJIIZI5.getScaleType();
        } else {
            scaleType = null;
        }
        this.c = new C1057940dWn(width, height, f, f2, width2, height2, f3, f4, drawable, scaleType);
        final ISearchCaptionHelper iSearchCaptionHelperZ = ISearchService.Companion.LIZ(ISearchService.LIZ).z();
        if (!iSearchCaptionHelperZ.isAllowShowNewCaption(aweme)) {
            return false;
        }
        InterfaceC853660XUb topCornerAbility = EzHomePage.getTopCornerAbility();
        if (topCornerAbility != null && (viewPB0 = topCornerAbility.PB0(LJI())) != null && (mPFHomeCaptionAbility = EzHomePage.getMPFHomeCaptionAbility()) != null) {
            long autoDismissTime = iSearchCaptionHelperZ.getAutoDismissTime();
            if (aweme != null && (linkMatch = aweme.getLinkMatch()) != null && (captionInfo = linkMatch.getCaptionInfo()) != null) {
                keyword = captionInfo.getKeyword();
            } else {
                keyword = null;
                if (aweme != null) {
                }
                mPFHomeCaptionAbility.de1("homepage_search_caption", new C0XUV(viewPB0, autoDismissTime, keyword, captionInfo2), new C0XUX() { // from class: X.0htf
                    @Override // X.C0XUX
                    public final void onClickClose() {
                    }

                    @Override // X.C0XUX
                    public final void LIZ() {
                        LinkMatch linkMatch2;
                        Aweme aweme2 = aweme;
                        if (aweme2 != null && (linkMatch2 = aweme2.getLinkMatch()) != null) {
                            linkMatch2.consumed = true;
                        }
                        SearchEntrance searchEntrance = this;
                        Aweme aweme3 = aweme;
                        searchEntrance.getClass();
                        ISearchCaptionHelper iSearchCaptionHelperZ2 = ISearchService.Companion.LIZ(ISearchService.LIZ).z();
                        IMFPageAbility.Companion companion = IMFPageAbility.LLZ;
                        int i = ((C18DZ) searchEntrance.q.getValue()).a;
                        companion.getClass();
                        iSearchCaptionHelperZ2.mobBubbleShow(aweme3, IMFPageAbility.Companion.LIZIZ(i));
                        iSearchCaptionHelperZ2.saveStateAfterAnimaForAwemeCaption();
                    }

                    public final void LJ() {
                        ITopTabAbility topTabAbility;
                        C2209671BTm viewModel;
                        MutableLiveData<Float> mutableLiveData;
                        Float value;
                        InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
                        View viewLIZIZ = C1021840caZ.LIZIZ();
                        float fFloatValue = 1.0f;
                        if (viewLIZIZ != null) {
                            viewLIZIZ.setAlpha(1.0f);
                        }
                        ImageView imageViewLJJIIZI6 = this.LJJIIZI();
                        if (imageViewLJJIIZI6 != null) {
                            if (ScreenInBurnStrategyV6Experiment.LIZ() && (topTabAbility = EzHomePage.getTopTabAbility()) != null && (viewModel = topTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.j) != null && (value = mutableLiveData.getValue()) != null) {
                                fFloatValue = value.floatValue();
                            }
                            imageViewLJJIIZI6.setAlpha(fFloatValue);
                        }
                    }

                    @Override // X.C0XUX
                    public final void LIZJ(String str) {
                        LJ();
                    }

                    @Override // X.C0XUX
                    public final void LIZLLL(CaptionShowFailedReason reason, String str) {
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("SearchCaptionFailed:");
                        sb.append(reason.getCode());
                        EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                    }

                    @Override // X.C0XUX
                    public final void LIZIZ(CaptionDismissReason reason, String str) {
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        LJ();
                        int i = C0WJW.LIZ[reason.ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    this.LJJJJIZL(aweme, CloseReason.ELSE.getDesc());
                                    return;
                                } else {
                                    this.LJJJJIZL(aweme, CloseReason.TIMEOUT_DISAPPEARS.getDesc());
                                    return;
                                }
                            }
                            iSearchCaptionHelperZ.onCaptionClickClose();
                            this.LJJJJIZL(aweme, CloseReason.CLICK_TO_CLOSE.getDesc());
                            return;
                        }
                        if (Intrinsics.areEqual(str, "tv_search_caption")) {
                            this.px0(new C1221070hlu(), false, false, true);
                            this.LJJJJIZL(aweme, CloseReason.SEARCH.getDesc());
                        } else {
                            if (!Intrinsics.areEqual(str, "iv_btn_search_caption")) {
                                return;
                            }
                            this.px0(new C1221070hlu(), true, false, false);
                            this.LJJJJIZL(aweme, CloseReason.ENTER_SEARCH.getDesc());
                        }
                    }
                });
            }
            LinkMatch linkMatch2 = aweme.getLinkMatch();
            if (linkMatch2 != null) {
                captionInfo2 = linkMatch2.getCaptionInfo();
            }
            mPFHomeCaptionAbility.de1("homepage_search_caption", new C0XUV(viewPB0, autoDismissTime, keyword, captionInfo2), new C0XUX() { // from class: X.0htf
                @Override // X.C0XUX
                public final void onClickClose() {
                }

                @Override // X.C0XUX
                public final void LIZ() {
                    LinkMatch linkMatch22;
                    Aweme aweme2 = aweme;
                    if (aweme2 != null && (linkMatch22 = aweme2.getLinkMatch()) != null) {
                        linkMatch22.consumed = true;
                    }
                    SearchEntrance searchEntrance = this;
                    Aweme aweme3 = aweme;
                    searchEntrance.getClass();
                    ISearchCaptionHelper iSearchCaptionHelperZ2 = ISearchService.Companion.LIZ(ISearchService.LIZ).z();
                    IMFPageAbility.Companion companion = IMFPageAbility.LLZ;
                    int i = ((C18DZ) searchEntrance.q.getValue()).a;
                    companion.getClass();
                    iSearchCaptionHelperZ2.mobBubbleShow(aweme3, IMFPageAbility.Companion.LIZIZ(i));
                    iSearchCaptionHelperZ2.saveStateAfterAnimaForAwemeCaption();
                }

                public final void LJ() {
                    ITopTabAbility topTabAbility;
                    C2209671BTm viewModel;
                    MutableLiveData<Float> mutableLiveData;
                    Float value;
                    InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
                    View viewLIZIZ = C1021840caZ.LIZIZ();
                    float fFloatValue = 1.0f;
                    if (viewLIZIZ != null) {
                        viewLIZIZ.setAlpha(1.0f);
                    }
                    ImageView imageViewLJJIIZI6 = this.LJJIIZI();
                    if (imageViewLJJIIZI6 != null) {
                        if (ScreenInBurnStrategyV6Experiment.LIZ() && (topTabAbility = EzHomePage.getTopTabAbility()) != null && (viewModel = topTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.j) != null && (value = mutableLiveData.getValue()) != null) {
                            fFloatValue = value.floatValue();
                        }
                        imageViewLJJIIZI6.setAlpha(fFloatValue);
                    }
                }

                @Override // X.C0XUX
                public final void LIZJ(String str) {
                    LJ();
                }

                @Override // X.C0XUX
                public final void LIZLLL(CaptionShowFailedReason reason, String str) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SearchCaptionFailed:");
                    sb.append(reason.getCode());
                    EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                }

                @Override // X.C0XUX
                public final void LIZIZ(CaptionDismissReason reason, String str) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    LJ();
                    int i = C0WJW.LIZ[reason.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                this.LJJJJIZL(aweme, CloseReason.ELSE.getDesc());
                                return;
                            } else {
                                this.LJJJJIZL(aweme, CloseReason.TIMEOUT_DISAPPEARS.getDesc());
                                return;
                            }
                        }
                        iSearchCaptionHelperZ.onCaptionClickClose();
                        this.LJJJJIZL(aweme, CloseReason.CLICK_TO_CLOSE.getDesc());
                        return;
                    }
                    if (Intrinsics.areEqual(str, "tv_search_caption")) {
                        this.px0(new C1221070hlu(), false, false, true);
                        this.LJJJJIZL(aweme, CloseReason.SEARCH.getDesc());
                    } else {
                        if (!Intrinsics.areEqual(str, "iv_btn_search_caption")) {
                            return;
                        }
                        this.px0(new C1221070hlu(), true, false, false);
                        this.LJJJJIZL(aweme, CloseReason.ENTER_SEARCH.getDesc());
                    }
                }
            });
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0048  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPushSearchCaptionEvent(X.C470510IQk r9) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.entrance.mainstruct.homepage.SearchEntrance.onPushSearchCaptionEvent(X.0IQk):void");
    }

    @Subscribe
    public final void onVideoPageChangeEvent(C1232430i4E event) {
        String title;
        LinkMatch linkMatch;
        CaptionInfo captionInfo;
        CaptionInfo.ExtraStruct extraStruct;
        LinkMatch linkMatch2;
        LinkMatch linkMatch3;
        CaptionInfo captionInfo2;
        String keyword;
        LinkMatch linkMatch4;
        CaptionInfo captionInfo3;
        String link;
        LinkMatch linkMatch5;
        int priority;
        CaptionInfo.ExtraStruct extraStruct2;
        int priority2;
        LinkMatch linkMatch6;
        LinkMatch linkMatch7;
        CaptionInfo captionInfo4;
        CaptionInfo.ExtraStruct extraStruct3;
        CaptionInfo captionInfo5;
        CaptionInfo.ExtraStruct extraStruct4;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoPageChangeEvent: ");
        Aweme aweme = event.LIZ;
        C20199513u2 c20199513u2V01 = null;
        if (aweme != null) {
            title = aweme.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        StringBuilderCache.release(sb);
        FragmentActivity fragmentActivityLJJIFFI = LJJIFFI();
        Intrinsics.checkNotNull(fragmentActivityLJJIFFI, "null cannot be cast to non-null type com.bytedance.ies.uikit.base.AbsActivity");
        if (((AbsActivity) fragmentActivityLJJIFFI).isViewValid()) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity fragmentActivityLJJIFFI2 = LJJIFFI();
            c788130Up6.getClass();
            InterfaceC1676770tcu interfaceC1676770tcu = (InterfaceC1676770tcu) C788130Up6.LJFF(InterfaceC1676770tcu.class, fragmentActivityLJJIFFI2);
            if (interfaceC1676770tcu != null) {
                Aweme currentAweme = interfaceC1676770tcu.getCurrentAweme();
                if (LJJIL()) {
                    if (currentAweme != null) {
                        LinkMatch linkMatch8 = currentAweme.getLinkMatch();
                        if (linkMatch8 != null && (captionInfo5 = linkMatch8.getCaptionInfo()) != null && (extraStruct4 = captionInfo5.getExtraStruct()) != null && extraStruct4.isDismissAfterVideo()) {
                            if (!this.k) {
                                this.k = false;
                                LJJIJLIJ(CloseReason.VIDEO_CHANGED, currentAweme);
                                return;
                            }
                            if (currentAweme != null) {
                            }
                        }
                        C1348450l5M.LIZ.getClass();
                        if (C1348450l5M.LIZIZ(currentAweme)) {
                            LJJIJLIJ(CloseReason.ELSE, currentAweme);
                            return;
                        }
                    }
                } else if (currentAweme != null) {
                    C1348450l5M.LIZ.getClass();
                    if (C1348450l5M.LIZIZ(currentAweme) && LJJIL()) {
                        LJJIJLIJ(CloseReason.ELSE, currentAweme);
                        return;
                    }
                }
                if (this.z != null) {
                    if (currentAweme != null && currentAweme.getLinkMatch() != null && currentAweme != null && (linkMatch5 = currentAweme.getLinkMatch()) != null && linkMatch5.getCaptionInfo() != null) {
                        if (currentAweme != null && (linkMatch7 = currentAweme.getLinkMatch()) != null && (captionInfo4 = linkMatch7.getCaptionInfo()) != null && (extraStruct3 = captionInfo4.getExtraStruct()) != null) {
                            priority = extraStruct3.getPriority();
                        } else {
                            priority = -1;
                        }
                        CaptionInfo captionInfo6 = this.z;
                        if (captionInfo6 != null && (extraStruct2 = captionInfo6.getExtraStruct()) != null && (priority2 = extraStruct2.getPriority()) > 0 && priority > 0 && priority2 < priority) {
                            LJIL();
                            if (currentAweme == null || (linkMatch6 = currentAweme.getLinkMatch()) == null) {
                                return;
                            }
                            linkMatch6.consumed = true;
                            return;
                        }
                        LJJJJI(LJJIJIIJIL(), this.z, "low_priority");
                        this.z = null;
                    } else {
                        LJIL();
                        return;
                    }
                }
                if ((currentAweme == null || (linkMatch2 = currentAweme.getLinkMatch()) == null || linkMatch2.getCaptionInfo() == null || (linkMatch3 = currentAweme.getLinkMatch()) == null || (captionInfo2 = linkMatch3.getCaptionInfo()) == null || (keyword = captionInfo2.getKeyword()) == null || keyword.length() == 0 || (linkMatch4 = currentAweme.getLinkMatch()) == null || (captionInfo3 = linkMatch4.getCaptionInfo()) == null || (link = captionInfo3.getLink()) == null || link.length() == 0) && LJJIL()) {
                    LJJIJLIJ(CloseReason.ELSE, currentAweme);
                    return;
                }
                if (!LJIIZILJ(currentAweme, interfaceC1676770tcu)) {
                    return;
                }
                C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
                if (mPFHomeTabBubbleAbility != null) {
                    c20199513u2V01 = mPFHomeTabBubbleAbility.V01();
                }
                if ((c20199513u2V01 instanceof C1BTK) || C19343610fH.LIZIZ.LIZ().LJIIIZ() || currentAweme == null || (linkMatch = currentAweme.getLinkMatch()) == null || (captionInfo = linkMatch.getCaptionInfo()) == null || (extraStruct = captionInfo.getExtraStruct()) == null || extraStruct.getShowStyle() != 1) {
                    return;
                }
                LJJJZ(currentAweme);
            }
        }
    }

    public final void LJJIJLIJ(CloseReason closeReason, Aweme aweme) {
        InterfaceC853700XUf mPFHomeCaptionAbility = EzHomePage.getMPFHomeCaptionAbility();
        if (mPFHomeCaptionAbility != null) {
            mPFHomeCaptionAbility.hideCaption("homepage_search_caption", CaptionBusiness.SEARCH_ENTRANCE_CAPTION.getId());
        }
        LJJJJIZL(aweme, closeReason.getDesc());
    }

    public final void LJJJLL(final String str, final boolean z) {
        if (SearchEntranceNonshowMob.INSTANCE.enable()) {
            ((ExecutorService) this.s.getValue()).execute(new Runnable() { // from class: X.0WtV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View viewLJJIIZI = this.a.LJJIIZI();
                    String strRelease = "";
                    int i = 0;
                    int i2 = 0;
                    while (true) {
                        if (i2 > 10) {
                            break;
                        }
                        if (viewLJJIIZI == null) {
                            return;
                        }
                        if (viewLJJIIZI.getVisibility() == 4) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(viewLJJIIZI.getClass().getSimpleName());
                            sb.append("INVISIBLE hierarchy:");
                            sb.append(i2);
                            strRelease = StringBuilderCache.release(sb);
                            break;
                        }
                        if (viewLJJIIZI.getVisibility() == 8) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(viewLJJIIZI.getClass().getSimpleName());
                            sb2.append("GONE hierarchy:");
                            sb2.append(i2);
                            strRelease = StringBuilderCache.release(sb2);
                            break;
                        }
                        if (z && viewLJJIIZI.getHeight() == 0) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(viewLJJIIZI.getClass().getSimpleName());
                            sb3.append("height0 hierarchy:");
                            sb3.append(i2);
                            strRelease = StringBuilderCache.release(sb3);
                        } else if (z && viewLJJIIZI.getWidth() == 0) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(viewLJJIIZI.getClass().getSimpleName());
                            sb4.append("width0 hierarchy:");
                            sb4.append(i2);
                            strRelease = StringBuilderCache.release(sb4);
                        }
                        Object parent = viewLJJIIZI.getParent();
                        if (parent instanceof View) {
                            viewLJJIIZI = (View) parent;
                        } else {
                            viewLJJIIZI = null;
                        }
                        i2++;
                    }
                    if (strRelease.length() == 0) {
                        return;
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("MFSearchEntranceComp");
                    sb5.append(str);
                    sb5.append(strRelease);
                    String strRelease2 = StringBuilderCache.release(sb5);
                    String string = this.a.r.getValue().toString();
                    List list = (List) this.a.r.getValue();
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    for (Object obj : list) {
                        int i3 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        arrayList.add(TuplesKt.to(String.valueOf(i), obj));
                        i = i3;
                    }
                    EnsureManager.ensureNotReachHere(strRelease2, (Map<String, String>) MapsKt__MapsKt.toMap(arrayList));
                    C1181130gjU.LIZIZ(strRelease2, string, null);
                }
            });
        }
    }

    public final void LJIILIIL(JSONObject jSONObject, boolean z) throws JSONException {
        try {
            String strLJJII = LJJII(C2002107m4.al1(LJJIFFI()));
            if (StringExtKt.isNotNullOrEmpty(strLJJII)) {
                jSONObject.put("caption_level", strLJJII);
            }
            if (z) {
                jSONObject.put("enter_from_second", "caption");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.mai4.ho.sea10", "apcap1p", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject.put("err_msg", "appendCaptionParamsError");
        }
    }

    public final long LJJIIJ(String str, boolean z) {
        if (z) {
            boolean z2 = C1167410gNM.LIZ;
            return C1167410gNM.LIZ(((C1167420gNN) ViewModelProviders.of(LJJIFFI()).get(C1167420gNN.class)).Zk1(str));
        }
        boolean z3 = C1167410gNM.LIZ;
        return C1167410gNM.LIZ(((C1167420gNN) ViewModelProviders.of(LJJIFFI()).get(C1167420gNN.class)).Yk1(str));
    }

    public final void LJJJJIZL(Aweme aweme, String str) {
        ISearchCaptionHelper iSearchCaptionHelperZ = ISearchService.Companion.LIZ(ISearchService.LIZ).z();
        IMFPageAbility.Companion companion = IMFPageAbility.LLZ;
        int i = ((C18DZ) this.q.getValue()).a;
        companion.getClass();
        iSearchCaptionHelperZ.mobBubbleHide(aweme, IMFPageAbility.Companion.LIZIZ(i), str);
    }

    public final boolean LJIIZILJ(Aweme aweme, InterfaceC1676770tcu interfaceC1676770tcu) {
        int curIndex;
        int i;
        IBaseListFragmentPanel iBaseListFragmentPanelLl;
        if (!LJIJJLI(aweme) && !LJJIL() && aweme != null && !C1975207hj.LIZ(aweme) && !aweme.isAd() && !this.v && !this.u) {
            ActivityResultCaller activityResultCallerSY0 = interfaceC1676770tcu.SY0();
            if ((activityResultCallerSY0 instanceof InterfaceC1681770tky) && (iBaseListFragmentPanelLl = ((InterfaceC1681770tky) activityResultCallerSY0).Ll()) != null) {
                curIndex = iBaseListFragmentPanelLl.getCurIndex();
            } else {
                curIndex = 0;
            }
            int i2 = this.A;
            if ((i2 != -1 && (curIndex == i2 || curIndex == i2 + 1)) || ((i = this.B) != -1 && curIndex == i)) {
                return false;
            }
            C1348450l5M.LIZ.getClass();
            if (!C1348450l5M.LIZIZ(aweme)) {
                return true;
            }
        }
        return false;
    }

    public static JSONObject LJJIJ(Aweme aweme, boolean z) throws JSONException {
        String aid;
        int iIntValue;
        boolean z2;
        ConcurrentHashMap<String, Integer> concurrentHashMap;
        Integer num;
        boolean z3;
        LinkMatch linkMatch;
        CaptionInfo captionInfo;
        CaptionInfo.ExtraStruct extraStruct;
        ToastMsg toastMsg;
        JSONObject jSONObject = new JSONObject();
        String string = null;
        boolean z4 = false;
        if (z) {
            iIntValue = 1;
        } else {
            if (aweme == null) {
                aid = null;
            } else {
                try {
                    aid = aweme.getAid();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.mai4.ho.sea10", "gcap1stafca", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            String captionAid = O.C("key_aweme_id_", aid);
            Intrinsics.checkNotNullParameter(captionAid, "captionAid");
            if (captionAid.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2 && (concurrentHashMap = SearchCaptionManager.LIZIZ) != null && (num = concurrentHashMap.get(captionAid)) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
        }
        jSONObject.put("caption_status", iIntValue);
        if (LJIJJLI(aweme) && (iIntValue == 1 || iIntValue == 2)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            if (aweme != null && (linkMatch = aweme.getLinkMatch()) != null && (captionInfo = linkMatch.getCaptionInfo()) != null && (extraStruct = captionInfo.getExtraStruct()) != null && (toastMsg = extraStruct.getToastMsg()) != null) {
                string = toastMsg.toString();
            }
            if (string != null && StringExtKt.isNotNullOrEmpty(string)) {
                z4 = true;
            }
            if (z4) {
                try {
                    jSONObject.put("toast_msg", new JSONObject(string));
                    return jSONObject;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.ent.mai4.ho.sea10", "pucap1p", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
        }
        return jSONObject;
    }

    @Override // X.C20517915Ag, X.InterfaceC2254871D7i
    public final boolean LIZJ(MotionEvent motionEvent, View view) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(view, "view");
        if (C011U.LIZ) {
            if (view.getVisibility() != 0) {
                return false;
            }
            return LJJIJL(motionEvent, view, false, this.f12106m);
        }
        if (view.getVisibility() != 0) {
            return false;
        }
        ObjectAnimator objectAnimatorOfFloat = null;
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.5f);
            } else if (numValueOf.intValue() == 1 || numValueOf.intValue() == 3) {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.5f, 1.0f);
            }
        }
        if (SearchStartupPerfOptExperiment.searchAlphaAnim()) {
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(100L);
                objectAnimatorOfFloat.start();
            }
        } else if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(0L);
            objectAnimatorOfFloat.start();
        }
        return false;
    }

    @Override // X.InterfaceC1057950dWo
    public final void vi0(final boolean z, final boolean z2) {
        if (SearchEntranceNonshowMob.INSTANCE.enable()) {
            final StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
            ((ExecutorService) this.s.getValue()).execute(new Runnable() { // from class: X.0htQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    List list = (List) this.a.r.getValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Visible:");
                    sb.append(z);
                    sb.append("forceInvis:");
                    sb.append(z2);
                    sb.append("//");
                    sb.append(new Date().toLocaleString());
                    sb.append("//");
                    StackTraceElement[] stackTraceElementArr = stackTrace;
                    Intrinsics.checkNotNull(stackTraceElementArr);
                    sb.append(ArraysKt___ArraysKt.take(stackTraceElementArr, 9));
                    list.add(StringBuilderCache.release(sb));
                    if (((List) this.a.r.getValue()).size() > 6) {
                        CollectionsKt__MutableCollectionsKt.removeFirst((List) this.a.r.getValue());
                    }
                }
            });
        }
        if (z) {
            View viewLJJIJIL = LJJIJIL();
            if (viewLJJIJIL != null) {
                viewLJJIJIL.setVisibility(0);
            }
            QmiHandler.removeMessages2((Handler) this.l.getValue(), 5000);
            return;
        }
        View viewLJJIJIL2 = LJJIJIL();
        if (viewLJJIJIL2 != null) {
            viewLJJIJIL2.setVisibility(4);
        }
        View viewLJJIJIL3 = LJJIJIL();
        if (viewLJJIJIL3 != null) {
            TimonTransmit.android_view_View_post(viewLJJIJIL3, new Runnable() { // from class: X.0htX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View viewLJJIJIL4 = this.a.LJJIJIL();
                    if (viewLJJIJIL4 != null && viewLJJIJIL4.getVisibility() == 0) {
                        return;
                    }
                    this.a.LJJ(false);
                }
            });
        }
        if (z2) {
            return;
        }
        for (String str : C1225830hta.LIZ) {
            if (C2209211BRs.LIZ(LJJIFFI()).f.LIZJ(str)) {
                Message messageObtainMessage = ((Handler) this.l.getValue()).obtainMessage(5000);
                Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                messageObtainMessage.obj = str;
                ((Handler) this.l.getValue()).sendMessageDelayed(messageObtainMessage, 5000L);
            }
        }
    }

    public static void LJJJJI(final long j, final CaptionInfo captionInfo, final String str) {
        Task.callInBackground(new Callable() { // from class: X.0htR
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String logPb;
                CaptionInfo.ExtraStruct extraStruct;
                C1289540jYL c1289540jYL = new C1289540jYL();
                CaptionInfo captionInfo2 = captionInfo;
                if (captionInfo2 != null && (extraStruct = captionInfo2.getExtraStruct()) != null) {
                    logPb = extraStruct.getLogPb();
                } else {
                    logPb = null;
                }
                c1289540jYL.LIZIZ("log_pb", logPb);
                c1289540jYL.LIZIZ(MiPushCommandMessage.KEY_REASON, str);
                c1289540jYL.LIZ(Long.valueOf(j), "timeStamp");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("caption_message_miss", c1289540jYL.LIZJ(), "com.ss.android.ugc.aweme.search.entrance.mainstruct.homepage.SearchEntrance", "com.ss.android.ugc.aweme.search.entrance.mainstruct.homepage.SearchEntrance$mobCaptionDrop$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC1057950dWo
    public final boolean dQ0(boolean z, View view, MotionEvent motionEvent) {
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        return LJJIJL(motionEvent, view, z, this.f12106m);
    }

    public static String LJJIII(String str, String str2, String str3) {
        String json = GsonUtil.toJson(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("search_enter_from", str), TuplesKt.to("search_enter_method", "search_bar_outer"), TuplesKt.to("search_group_id", str2), TuplesKt.to("search_author_id", str3)));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public static void LJJJJL(JSONObject jSONObject, SmartRoute smartRoute, C1179030gg6 c1179030gg6) throws JSONException {
        jSONObject.putOpt("poi_city", NearbyServiceImpl.LIZIZ().getNearbyDataProvider().getDataForSearch("life").get("poi_city"));
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        if (smartRoute != null) {
            smartRoute.withParam("middleInfoExtra", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        if (c1179030gg6 != null) {
            c1179030gg6.LJJIJIL = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
        LJJJJLL("homepage_life_feed", "poi", smartRoute, c1179030gg6);
    }

    public static void LJJJJLI(JSONObject jSONObject, SmartRoute smartRoute, C1179030gg6 c1179030gg6) {
        Set setKeySet;
        if (SearchDoubleColumnSar.LIZ()) {
            LJJJLIIL(smartRoute, c1179030gg6, "homepage_square", jSONObject);
            return;
        }
        if (!C2FeedSearchExp.LIZ()) {
            return;
        }
        AfterFeedExtra.SugSource sugSource = C2GlobalVariable.LJI;
        Map mapLIZIZ = ((C1225960htn) C2GlobalVariable.LJFF.getValue()).LIZIZ();
        List list = null;
        if (mapLIZIZ != null && (setKeySet = mapLIZIZ.keySet()) != null) {
            list = CollectionsKt___CollectionsKt.toList(setKeySet);
        }
        AfterFeedExtra afterFeedExtra = new AfterFeedExtra(sugSource, (List<AfterFeedExtra.SugSource>) list);
        if (!afterFeedExtra.isValid()) {
            return;
        }
        afterFeedExtra.putToTarget(jSONObject, AfterFeedExtra.DEFAULT_TARGET_KEYS);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        if (smartRoute != null) {
            smartRoute.withParam("search_style", LiveAudienceAvatarConfig.DEFAULT);
            smartRoute.withParam("video_info_extra", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        if (c1179030gg6 == null) {
            return;
        }
        c1179030gg6.LJJIJIIJIL = LiveAudienceAvatarConfig.DEFAULT;
        c1179030gg6.LJLJJLL = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00bc A[Catch: all -> 0x016c, TryCatch #1 {all -> 0x016c, blocks: (B:5:0x0014, B:13:0x0049, B:14:0x0052, B:32:0x008f, B:36:0x009d, B:38:0x00a3, B:40:0x00a9, B:42:0x00af, B:54:0x00cd, B:58:0x00d6, B:60:0x00dc, B:62:0x00e2, B:64:0x00e8, B:80:0x015a, B:82:0x0160, B:78:0x014e, B:47:0x00bc, B:49:0x00c2, B:67:0x0109, B:69:0x010f, B:71:0x0115, B:73:0x0142, B:74:0x0145, B:75:0x0147, B:15:0x0058, B:17:0x005e, B:20:0x0066, B:22:0x006a, B:24:0x0070, B:26:0x0076, B:28:0x0085, B:29:0x0088), top: B:89:0x0014, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cd A[Catch: all -> 0x016c, TryCatch #1 {all -> 0x016c, blocks: (B:5:0x0014, B:13:0x0049, B:14:0x0052, B:32:0x008f, B:36:0x009d, B:38:0x00a3, B:40:0x00a9, B:42:0x00af, B:54:0x00cd, B:58:0x00d6, B:60:0x00dc, B:62:0x00e2, B:64:0x00e8, B:80:0x015a, B:82:0x0160, B:78:0x014e, B:47:0x00bc, B:49:0x00c2, B:67:0x0109, B:69:0x010f, B:71:0x0115, B:73:0x0142, B:74:0x0145, B:75:0x0147, B:15:0x0058, B:17:0x005e, B:20:0x0066, B:22:0x006a, B:24:0x0070, B:26:0x0076, B:28:0x0085, B:29:0x0088), top: B:89:0x0014, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LJIILL(com.ss.android.ugc.aweme.feed.model.Aweme r18, long r19, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.entrance.mainstruct.homepage.SearchEntrance.LJIILL(com.ss.android.ugc.aweme.feed.model.Aweme, long, java.lang.String):org.json.JSONObject");
    }

    public static void LJJJJLL(String str, String str2, SmartRoute smartRoute, C1179030gg6 c1179030gg6) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"2\":\"");
        sb.append(str2);
        sb.append("\"}");
        String strRelease = StringBuilderCache.release(sb);
        if (smartRoute != null) {
            smartRoute.withParam("enter_from", str);
            smartRoute.withParam("previous_page", str);
            smartRoute.withParam("search_style", LiveAudienceAvatarConfig.DEFAULT);
            smartRoute.withParam("search_entrance_style", "icon");
            smartRoute.withParam("fixed_tab_map", strRelease);
        }
        if (c1179030gg6 != null) {
            c1179030gg6.LIZIZ = str;
            c1179030gg6.LJJIJIIJIL = LiveAudienceAvatarConfig.DEFAULT;
            c1179030gg6.LJJLIIIJJI = "icon";
            c1179030gg6.LJLJLLL = strRelease;
        }
    }

    public static void LJJJLIIL(SmartRoute smartRoute, C1179030gg6 c1179030gg6, String str, JSONObject jSONObject) {
        if (C1225930htk.LIZLLL(str, jSONObject)) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            if (smartRoute != null) {
                smartRoute.withParam("video_info_extra", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
            if (c1179030gg6 != null) {
                c1179030gg6.LJLJJLL = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            }
            if (C1225930htk.LIZJ(jSONObject)) {
                String strLIZIZ = C1225930htk.LIZIZ(str);
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                if (c1179030gg6 != null) {
                    c1179030gg6.LJ = strLIZIZ;
                }
                if (smartRoute != null) {
                    smartRoute.withParam("group_id", strLIZIZ);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC1057950dWo
    public final void px0(C1221070hlu searchPrefetchDataBean, final boolean z, final boolean z2, boolean z3) throws JSONException {
        Intrinsics.checkNotNullParameter(searchPrefetchDataBean, "searchPrefetchDataBean");
        long jCurrentTimeMillis = System.currentTimeMillis();
        C2VariableStore.INSTANCE.getClass();
        C2VariableStore.LJIIIZ("search_middle_page").LJII = jCurrentTimeMillis;
        C20175513qA.LIZ().LIZIZ(4);
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            LJJJJJ(this, LJJIIJZLJL().getEventType(), "UserAgreePrivacyPolicy", false, false, 12);
            return;
        }
        FragmentActivity fragmentActivityLJJIFFI = LJJIFFI();
        Intrinsics.checkNotNull(fragmentActivityLJJIFFI, "null cannot be cast to non-null type com.bytedance.ies.uikit.base.AbsActivity");
        if (!((AbsActivity) fragmentActivityLJJIFFI).isViewValid()) {
            LJJJJJ(this, LJJIIJZLJL().getEventType(), "ViewValid", false, false, 12);
            return;
        }
        if (((DialogShowingManager) this.o.getValue()).isSwipeUpGuideShowing(true)) {
            LJJJJJ(this, LJJIIJZLJL().getEventType(), "SwipeUpGuideShowing", false, false, 12);
            return;
        }
        C1IUN.LIZJ.LLILII(jCurrentTimeMillis);
        Task.callInBackground(new Callable() { // from class: X.0htV
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                SearchEntrance searchEntrance = this.a;
                SearchEntrance.LJJJJJ(searchEntrance, searchEntrance.LJJIIJZLJL().getEventType(), null, z, z2, 2);
                return Unit.INSTANCE;
            }
        });
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            LJJJJZ(searchPrefetchDataBean, jCurrentTimeMillis, z, z2, z3);
            CollectionSuccessSnackBarManager.a.LIZJ();
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0218  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIJL(android.view.MotionEvent r21, android.view.View r22, boolean r23, X.C1221070hlu r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 910
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.entrance.mainstruct.homepage.SearchEntrance.LJJIJL(android.view.MotionEvent, android.view.View, boolean, X.0hlu):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00de A[PHI: r9
      0x00de: PHI (r9v4 java.lang.String) = (r9v1 java.lang.String), (r9v5 java.lang.String) binds: [B:41:0x00dc, B:39:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e4 A[PHI: r9
      0x00e4: PHI (r9v3 java.lang.String) = (r9v1 java.lang.String), (r9v4 java.lang.String) binds: [B:41:0x00dc, B:43:0x00e2] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJZ(X.C1221070hlu r24, long r25, boolean r27, boolean r28, boolean r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.entrance.mainstruct.homepage.SearchEntrance.LJJJJZ(X.0hlu, long, boolean, boolean, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0075 A[Catch: JSONException -> 0x00f2, TryCatch #0 {JSONException -> 0x00f2, blocks: (B:12:0x0021, B:14:0x003f, B:15:0x0043, B:19:0x004e, B:27:0x006a, B:28:0x006f, B:30:0x0075, B:31:0x0079, B:33:0x007f, B:39:0x0093, B:41:0x009b, B:43:0x00a1, B:44:0x00a6, B:47:0x00e5, B:35:0x0085, B:38:0x008e, B:20:0x0053, B:22:0x0059, B:23:0x005e, B:25:0x0064, B:45:0x00d7), top: B:52:0x0021, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009b A[Catch: JSONException -> 0x00f2, TryCatch #0 {JSONException -> 0x00f2, blocks: (B:12:0x0021, B:14:0x003f, B:15:0x0043, B:19:0x004e, B:27:0x006a, B:28:0x006f, B:30:0x0075, B:31:0x0079, B:33:0x007f, B:39:0x0093, B:41:0x009b, B:43:0x00a1, B:44:0x00a6, B:47:0x00e5, B:35:0x0085, B:38:0x008e, B:20:0x0053, B:22:0x0059, B:23:0x005e, B:25:0x0064, B:45:0x00d7), top: B:52:0x0021, inners: #1 }] */
    /* JADX WARN: Type inference failed for: r10v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.ss.android.ugc.aweme.search.entrance.mainstruct.homepage.SearchEntrance, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJJJJ(com.ss.android.ugc.aweme.search.entrance.mainstruct.homepage.SearchEntrance r11, java.lang.String r12, java.lang.String r13, boolean r14, boolean r15, int r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.entrance.mainstruct.homepage.SearchEntrance.LJJJJJ(com.ss.android.ugc.aweme.search.entrance.mainstruct.homepage.SearchEntrance, java.lang.String, java.lang.String, boolean, boolean, int):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00f4  */
    /* JADX WARN: Type inference failed for: r0v43, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJZI(java.lang.String r18, java.lang.String r19, java.lang.String r20, com.ss.android.ugc.aweme.feed.model.Aweme r21, long r22, X.C1221070hlu r24, boolean r25, boolean r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.entrance.mainstruct.homepage.SearchEntrance.LJJJJZI(java.lang.String, java.lang.String, java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, long, X.0hlu, boolean, boolean):void");
    }
}
