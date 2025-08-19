package com.ss.android.ugc.aweme.im.sdk.chat.media.mango;

import X.C02GM;
import X.C1273204rn;
import X.C1321104zW;
import X.C1501905na;
import X.C1722460uob;
import X.C1728530uyO;
import X.C1732900v5R;
import X.C1745020vOz;
import X.C1750190vXK;
import X.C1848810y6O;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C2256361DDb;
import X.C2256371DDc;
import X.C2256471DDm;
import X.C2256591DDy;
import X.C2321691FnY;
import X.C503950Jio;
import X.C503960Jip;
import X.C553640Lgl;
import X.InterfaceC1375305Js;
import X.InterfaceC1721870une;
import X.InterfaceC1745160vPD;
import X.InterfaceC2256421DDh;
import X.InterfaceC2256481DDn;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ATListenerS652S0100000_48;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Outline;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.MarginPageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.router.SmartRouter;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImSocialEffectSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImSupportSpecificEffectExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectListDialogFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectListStore;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectPanelData;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectViewHolder;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.thread.ImThreadPoolExecutor;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.DuetData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS0S0010100_12;
import kotlin.jvm.internal.ALambdaS172S1200000_48;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes44.dex */
public final class EffectListDialogFragment extends BottomSheetDialogFragment implements InterfaceC2256481DDn, SceneInterface {
    public C2256371DDc bannerAdapter;
    public View descContainer;
    public DuxTextView descMain;
    public DuxTextView descSub;
    public boolean hasIncentiveInfo;
    public boolean hasMobPerformanceShowTime;
    public DmtStatusView loadingView;
    public Integer originModelSize;
    public C2321691FnY rewardTipWidget;
    public ViewGroup rewardTips;
    public InterfaceC2256421DDh routeDataDelegate;
    public DuxButton shootButton;
    public long startTime;
    public DuxTextView titleView;
    public RemoteImageView topBg;
    public ViewPager2 viewPager;
    public final List<C2256471DDm> dataList = new ArrayList();
    public final Map<String, Boolean> effectMobMap = new LinkedHashMap();
    public int lastPosition = -1;
    public final int repeatTimes = 30;
    public final Lazy conversation$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 216));
    public final Lazy isFoldDevice$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(674));

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/chat/media/mango/EffectListDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "EffectListDialogFragment";
    }

    public final InterfaceC2256421DDh getRouteDataDelegate() {
        return this.routeDataDelegate;
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        EventBusWrapper.register(this);
    }

    private final Conversation getConversation() {
        return (Conversation) this.conversation$delegate.getValue();
    }

    private final boolean isFoldDevice() {
        return ((Boolean) this.isFoldDevice$delegate.getValue()).booleanValue();
    }

    private final String getToUid() {
        String strLJIL;
        Conversation conversation = getConversation();
        if (conversation != null) {
            strLJIL = ConversationExtKt.LJIL(conversation);
        } else {
            strLJIL = null;
        }
        if (Intrinsics.areEqual(strLJIL, GeckoXAdapter.INVALID_BUCKET_ID)) {
            return "";
        }
        return strLJIL;
    }

    private final void mobMayaClick() {
        HashMap map = new HashMap();
        map.put("enter_from", "new_year_call_chat_popup");
        C1866710yZG.LJFF("maya_driving_click", map);
    }

    private final void observeData() {
        MutableLiveData<EffectPanelData> mutableLiveData = EffectListStore.LIZ;
        EffectListStore.LIZ.observe(this, new C1321104zW(new ALambdaS932S0100000_48(this, 197)));
    }

    public final void mobMayaShow() {
        HashMap map = new HashMap();
        map.put("enter_from", "new_year_call_chat_popup");
        C1866710yZG.LJFF("maya_driving_show", map);
    }

    private final String getConversationTypeStr() {
        Integer numValueOf;
        Conversation conversation = getConversation();
        if (conversation != null && (numValueOf = Integer.valueOf(conversation.getConversationType())) != null) {
            if (numValueOf.intValue() == 1) {
                return "private";
            }
            if (numValueOf.intValue() == 2) {
                return "group";
            }
            return "";
        }
        return "";
    }

    private final String getRank() {
        ViewPager2 viewPager2 = this.viewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        int currentItem = viewPager2.getCurrentItem();
        Integer num = this.originModelSize;
        if (currentItem >= 0 && currentItem < this.dataList.size() && num != null && num.intValue() > 0) {
            return String.valueOf(currentItem % num.intValue());
        }
        return "";
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        View viewFindViewById;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.ehu)) != null) {
            final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            bottomSheetBehaviorFrom.setHideable(false);
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0BCm
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View p0, float f) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View p0, int i) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    if (i == 1) {
                        bottomSheetBehaviorFrom.setState(3);
                    }
                }
            });
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "EffectListDialogFragment_onStart");
        transmitHandler.postDelayed(new Runnable() { // from class: X.1DDj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.mobPanelShow();
            }
        }, 1000L);
    }

    private final void landingToMaya() {
        String cid;
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://im/mango/new_year_sticker_greeting?conversation_id=");
        InterfaceC2256421DDh interfaceC2256421DDh = this.routeDataDelegate;
        String cid2 = null;
        if (interfaceC2256421DDh != null) {
            cid = interfaceC2256421DDh.getCid();
        } else {
            cid = null;
        }
        sb.append(cid);
        String strLIZ = C02GM.LIZ(StringBuilderCache.release(sb), "UTF-8");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("&extra=%7B%22open_schema%22%3A%22");
        sb2.append(strLIZ);
        sb2.append("%22%7D");
        String strRelease2 = StringBuilderCache.release(sb2);
        Conversation conversation = getConversation();
        if (conversation != null && conversation.isSingleChat()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("aweme://chat/message?type=0&enter_from=guide_maya&version=v2&uid=");
            sb3.append(getToUid());
            sb3.append(strRelease2);
            strRelease = StringBuilderCache.release(sb3);
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("aweme://chat/message?type=1&enter_from=guide_maya&version=v2&cid=");
            InterfaceC2256421DDh interfaceC2256421DDh2 = this.routeDataDelegate;
            if (interfaceC2256421DDh2 != null) {
                cid2 = interfaceC2256421DDh2.getCid();
            }
            sb4.append(cid2);
            sb4.append(strRelease2);
            strRelease = StringBuilderCache.release(sb4);
        }
        String strLIZ2 = C02GM.LIZ(strRelease, "UTF-8");
        FragmentActivity activity = getActivity();
        StringBuilder sb5 = StringBuilderCache.get();
        Lazy lazy = IMMangoMayaSchema.LIZ;
        sb5.append((String) IMMangoMayaSchema.LIZ.getValue());
        sb5.append("&landing_schema=");
        sb5.append(strLIZ2);
        sb5.append("&source=new_year_call_chat_popup");
        SmartRouter.buildRoute(activity, StringBuilderCache.release(sb5)).open();
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("mango/ui, duoshan schema = ");
        sb6.append(strLIZ2);
        IMLog.i(StringBuilderCache.release(sb6));
    }

    public final void mobPanelShow() {
        boolean z;
        String enterFrom;
        String string;
        String enterFrom2;
        String cid;
        String cid2 = null;
        C2256471DDm currentItem = getCurrentItem(null);
        if (currentItem != null) {
            InterfaceC2256421DDh interfaceC2256421DDh = this.routeDataDelegate;
            int memberCount = 0;
            if (interfaceC2256421DDh != null && interfaceC2256421DDh.LIZJ()) {
                z = true;
            } else {
                z = false;
            }
            String str = ProfileManager.VERSION;
            if (z) {
                Map<String, Boolean> map = this.effectMobMap;
                String strLIZLLL = currentItem.LIZ.LIZLLL();
                String strValueOf = "";
                if (strLIZLLL == null) {
                    strLIZLLL = "";
                }
                if (!map.containsKey(strLIZLLL)) {
                    Map<String, Boolean> map2 = this.effectMobMap;
                    String strLIZLLL2 = currentItem.LIZ.LIZLLL();
                    if (strLIZLLL2 == null) {
                        strLIZLLL2 = "";
                    }
                    map2.put(strLIZLLL2, Boolean.TRUE);
                    InterfaceC2256421DDh interfaceC2256421DDh2 = this.routeDataDelegate;
                    if (interfaceC2256421DDh2 != null) {
                        enterFrom2 = interfaceC2256421DDh2.getEnterFrom();
                    } else {
                        enterFrom2 = null;
                    }
                    String conversationTypeStr = getConversationTypeStr();
                    String strLIZLLL3 = currentItem.LIZ.LIZLLL();
                    String strLJI = currentItem.LIZ.LJI();
                    C503950Jio c503950JioLIZJ = currentItem.LIZ.LIZJ();
                    if (c503950JioLIZJ == null || !c503950JioLIZJ.LIZ()) {
                        str = "0";
                    }
                    InterfaceC2256421DDh interfaceC2256421DDh3 = this.routeDataDelegate;
                    if (interfaceC2256421DDh3 != null) {
                        cid = interfaceC2256421DDh3.getCid();
                    } else {
                        cid = null;
                    }
                    String toUid = getToUid();
                    Conversation conversation = getConversation();
                    if (conversation != null) {
                        cid2 = ConversationExtKt.LJJJI(conversation);
                    }
                    Conversation conversation2 = getConversation();
                    if (conversation2 != null && conversation2.isGroupChat()) {
                        Conversation conversation3 = getConversation();
                        if (conversation3 != null) {
                            memberCount = conversation3.getMemberCount();
                        }
                        strValueOf = String.valueOf(memberCount);
                    }
                    C1848810y6O.LIZIZ("im_choose_prop_cover_show", enterFrom2, null, conversationTypeStr, strLIZLLL3, strLJI, str, cid, toUid, cid2, strValueOf, null, null, null);
                    return;
                }
                return;
            }
            InterfaceC2256421DDh interfaceC2256421DDh4 = this.routeDataDelegate;
            if (interfaceC2256421DDh4 != null) {
                enterFrom = interfaceC2256421DDh4.getEnterFrom();
            } else {
                enterFrom = null;
            }
            String conversationTypeStr2 = getConversationTypeStr();
            String strLIZLLL4 = currentItem.LIZ.LIZLLL();
            String strLJI2 = currentItem.LIZ.LJI();
            Integer numLJ = currentItem.LIZ.LJ();
            if (numLJ != null) {
                string = numLJ.toString();
            } else {
                string = null;
            }
            String progress = getProgress(currentItem);
            if (!this.hasIncentiveInfo) {
                str = "0";
            }
            InterfaceC2256421DDh interfaceC2256421DDh5 = this.routeDataDelegate;
            if (interfaceC2256421DDh5 != null) {
                cid2 = interfaceC2256421DDh5.getCid();
            }
            String toUid2 = getToUid();
            HashMap map3 = new HashMap();
            map3.put("enter_from", enterFrom);
            map3.put("chat_type", conversationTypeStr2);
            map3.put("effect_id", strLIZLLL4);
            map3.put("effect_name", strLJI2);
            map3.put("effect_type", string);
            map3.put("progress", progress);
            map3.put("has_incentive_info", str);
            map3.put("conversation_id", cid2);
            map3.put("to_user_id", toUid2);
            C1866710yZG.LJFF("new_year_call_panel_show", map3);
        }
    }

    public final void setRouteDataDelegate(InterfaceC2256421DDh interfaceC2256421DDh) {
        this.routeDataDelegate = interfaceC2256421DDh;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.startTime = System.currentTimeMillis();
    }

    public final <T> boolean useInfinite(List<? extends T> list) {
        if (list.size() > 2) {
            return true;
        }
        return false;
    }

    private final String getProgress(C2256471DDm c2256471DDm) {
        Integer numLIZJ;
        if (c2256471DDm.LIZ.LIZ() != null) {
            C2256361DDb c2256361DDbLIZ = c2256471DDm.LIZ.LIZ();
            if (c2256361DDbLIZ != null && (numLIZJ = c2256361DDbLIZ.LIZJ()) != null) {
                return numLIZJ.toString();
            }
            return null;
        }
        return "0";
    }

    @Subscribe
    public final void closePanel(C1728530uyO event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mango/ui, close by event from ");
        sb.append(event.LIZ);
        IMLog.i(StringBuilderCache.release(sb));
        dismissAllowingStateLoss();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.1DCo
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                AppCompatDialog appCompatDialog;
                View viewFindViewById;
                ViewParent parent;
                View view = null;
                if ((dialogInterface instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialogInterface) != null && (viewFindViewById = appCompatDialog.findViewById(R.id.ehu)) != null) {
                    viewFindViewById.setBackgroundColor(0);
                    final EffectListDialogFragment effectListDialogFragment = this.a;
                    Object parent2 = viewFindViewById.getParent();
                    if (parent2 instanceof CoordinatorLayout) {
                        view = (View) parent2;
                    }
                    BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                    if (bottomSheetBehaviorFrom != null) {
                        bottomSheetBehaviorFrom.setPeekHeight(0);
                        bottomSheetBehaviorFrom.setFitToContents(true);
                        bottomSheetBehaviorFrom.setSkipCollapsed(true);
                        bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.1DCp
                            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                            public final void onSlide(View bottomSheet, float f) {
                                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                            }

                            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                            public final void onStateChanged(View bottomSheet, int i) {
                                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                                if (i != 4 && i != 5) {
                                    return;
                                }
                                effectListDialogFragment.dismissAllowingStateLoss();
                            }
                        });
                    }
                    if (view != null && (parent = view.getParent()) != null) {
                        parent.requestLayout();
                    }
                }
            }
        });
        return dialogOnCreateDialog;
    }

    private final void initRewardTips(View view) {
        Conversation conversation;
        String enterFrom;
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v8h);
        this.rewardTips = viewGroup;
        if (viewGroup != null && (conversation = getConversation()) != null) {
            long jLongValue = Long.valueOf(conversation.getConversationShortId()).longValue();
            InterfaceC2256421DDh interfaceC2256421DDh = this.routeDataDelegate;
            if (interfaceC2256421DDh == null || (enterFrom = interfaceC2256421DDh.getEnterFrom()) == null) {
                enterFrom = "";
            }
            C2321691FnY c2321691FnY = new C2321691FnY(viewGroup, "new_year_call", enterFrom);
            this.rewardTipWidget = c2321691FnY;
            c2321691FnY.LIZ(jLongValue, new ALambdaS932S0100000_48(this, 195));
        }
    }

    public final void mobPerformancePanelShow(boolean z) {
        String str;
        if (!this.hasMobPerformanceShowTime) {
            HashMap map = new HashMap();
            map.put("duration", String.valueOf(System.currentTimeMillis() - this.startTime));
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            map.put("has_storage", str);
            C1866710yZG.LJFF("im_mango25_playsticker_panel_show", map);
            this.hasMobPerformanceShowTime = true;
        }
    }

    public final C2256471DDm getCurrentItem(Integer num) {
        int currentItem;
        String cid = null;
        if (num != null) {
            currentItem = num.intValue();
        } else {
            ViewPager2 viewPager2 = this.viewPager;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager2 = null;
            }
            currentItem = viewPager2.getCurrentItem();
        }
        if (currentItem >= 0 && currentItem < this.dataList.size()) {
            C2256471DDm c2256471DDm = this.dataList.get(currentItem);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mango/ui, currentSelectEffectId = ");
            sb.append(c2256471DDm.LIZ.LIZLLL());
            sb.append(", cid = ");
            InterfaceC2256421DDh interfaceC2256421DDh = this.routeDataDelegate;
            if (interfaceC2256421DDh != null) {
                cid = interfaceC2256421DDh.getCid();
            }
            sb.append(cid);
            IMLog.i(StringBuilderCache.release(sb));
            return c2256471DDm;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("mango/ui, size error, currentPosition = ");
        sb2.append(currentItem);
        sb2.append(", dataList size = ");
        sb2.append(this.dataList.size());
        IMLog.i(StringBuilderCache.release(sb2));
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1DDY] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.1DDc] */
    private final void initPagerView(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zjv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.viewPager = (ViewPager2) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4l0_res_0x7f0ac68b), new ATListenerS652S0100000_48(this, 5));
        final List<C2256471DDm> list = this.dataList;
        final ?? r0 = new InterfaceC1375305Js() { // from class: X.1DDY
            @Override // X.InterfaceC1375305Js
            public final EffectListDialogFragment getLifecycleOwner() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1375305Js
            public final ViewPager2 LIZIZ() {
                ViewPager2 viewPager2 = this.LIZ.viewPager;
                if (viewPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    return null;
                }
                return viewPager2;
            }

            @Override // X.InterfaceC1375305Js
            public final void LIZ(int i) {
                EffectListDialogFragment effectListDialogFragment = this.LIZ;
                effectListDialogFragment.handleClick(effectListDialogFragment.getActivity(), Integer.valueOf(i), true);
                this.LIZ.mobPanelClick("click_ai_complete");
            }

            @Override // X.InterfaceC1375305Js
            public final void onItemClick(int i) {
                EffectListDialogFragment effectListDialogFragment = this.LIZ;
                effectListDialogFragment.handleClick(effectListDialogFragment.getActivity(), Integer.valueOf(i), true);
                this.LIZ.mobPanelClick("click_pic");
            }
        };
        this.bannerAdapter = new RecyclerView.Adapter<EffectViewHolder>(list, r0) { // from class: X.1DDc
            public final List<C2256471DDm> a;
            public final InterfaceC1375305Js b;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.a.size();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
                EffectViewHolder holder = (EffectViewHolder) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.onViewAttachedToWindow(holder);
                holder.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("holder onAttach ");
                sb.append(holder);
                holder.i2(StringBuilderCache.release(sb));
                holder.a.LIZIZ().registerOnPageChangeCallback(holder.p);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
                EffectViewHolder holder = (EffectViewHolder) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.onViewDetachedFromWindow(holder);
                holder.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("holder onDetach ");
                sb.append(holder);
                holder.i2(StringBuilderCache.release(sb));
                holder.a.LIZIZ().unregisterOnPageChangeCallback(holder.p);
            }

            {
                Intrinsics.checkNotNullParameter(list, "dataList");
                Intrinsics.checkNotNullParameter(r0, "holderDelegate");
                this.a = list;
                this.b = r0;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                IMLog.i("mango/ui, create Holder");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1b8e, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new EffectViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
            }

            /* JADX WARN: Removed duplicated region for block: B:120:0x02c4  */
            /* JADX WARN: Removed duplicated region for block: B:124:0x02cd  */
            /* JADX WARN: Removed duplicated region for block: B:80:0x01cd  */
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r13, int r14) {
                /*
                    Method dump skipped, instructions count: 771
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2256371DDc.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
            }
        };
        ViewPager2 viewPager2 = this.viewPager;
        ViewPager2 viewPager22 = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        C2256371DDc c2256371DDc = this.bannerAdapter;
        if (c2256371DDc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerAdapter");
            c2256371DDc = null;
        }
        viewPager2.setAdapter(c2256371DDc);
        ViewPager2 viewPager23 = this.viewPager;
        if (viewPager23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager23 = null;
        }
        viewPager23.setOffscreenPageLimit(1);
        ViewPager2 viewPager24 = this.viewPager;
        if (viewPager24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager24 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewPager24, 0);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof RecyclerView) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setOverScrollMode(2);
        }
        ViewPager2 viewPager25 = this.viewPager;
        if (viewPager25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager25 = null;
        }
        CompositePageTransformer compositePageTransformer = new CompositePageTransformer();
        compositePageTransformer.addTransformer(new ViewPager2.PageTransformer() { // from class: X.1DDi
            @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
            public final void transformPage(View page, float f) {
                Intrinsics.checkNotNullParameter(page, "page");
                if (f < 1.0f && f > -1.0f) {
                    if (f < 0.0f) {
                        float f2 = 1;
                        float f3 = 0.8f + ((f + f2) * (f2 - 0.8f));
                        page.setScaleY(f3);
                        page.setScaleX(f3);
                        return;
                    }
                    float f4 = 1;
                    float f5 = ((f4 - 0.8f) * (f4 - f)) + 0.8f;
                    page.setScaleY(f5);
                    page.setScaleX(f5);
                    return;
                }
                page.setScaleY(0.8f);
                page.setScaleX(0.8f);
            }
        });
        compositePageTransformer.addTransformer(new MarginPageTransformer(C1501905na.LIZ(15.8f)));
        viewPager25.setPageTransformer(compositePageTransformer);
        ViewPager2 viewPager26 = this.viewPager;
        if (viewPager26 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        } else {
            viewPager22 = viewPager26;
        }
        viewPager22.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: X.1DDT
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int i) {
                Integer numLIZJ;
                String strLIZIZ;
                super.onPageSelected(i);
                this.a.setUIByPosition(Integer.valueOf(i), "listener");
                C2256471DDm currentItem = this.a.getCurrentItem(Integer.valueOf(i));
                if (currentItem != null) {
                    EffectListDialogFragment effectListDialogFragment = this.a;
                    C2256361DDb c2256361DDbLIZ = currentItem.LIZ.LIZ();
                    if (c2256361DDbLIZ != null && (numLIZJ = c2256361DDbLIZ.LIZJ()) != null && numLIZJ.intValue() == 3) {
                        IMLog.i("mango/ui, reportTaskStatus report taskError");
                        MutableLiveData<EffectPanelData> mutableLiveData = EffectListStore.LIZ;
                        String strLIZLLL = currentItem.LIZ.LIZLLL();
                        C2256361DDb c2256361DDbLIZ2 = currentItem.LIZ.LIZ();
                        if (c2256361DDbLIZ2 != null) {
                            strLIZIZ = c2256361DDbLIZ2.LIZIZ();
                        } else {
                            strLIZIZ = null;
                        }
                        EffectListStore.LIZLLL(2, strLIZLLL, strLIZIZ, null, null);
                    }
                    if (Intrinsics.areEqual(currentItem.LIZ.LJIIIIZZ(), Boolean.TRUE)) {
                        effectListDialogFragment.mobMayaShow();
                    }
                }
                EffectListDialogFragment effectListDialogFragment2 = this.a;
                int i2 = effectListDialogFragment2.lastPosition;
                if (i2 != -1) {
                    if (i2 < i) {
                        effectListDialogFragment2.mobPanelClick("scroll_left");
                    } else if (i2 > i) {
                        effectListDialogFragment2.mobPanelClick("scroll_right");
                    }
                }
                this.a.lastPosition = i;
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00cf, code lost:
    
        if (r14.equals("scroll_left") == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00f9, code lost:
    
        if (r14.equals("scroll_right") == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00fd, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x0024. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mobPanelClick(java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectListDialogFragment.mobPanelClick(java.lang.String):void");
    }

    public final void setUIByPosition(Integer num, String str) {
        ThreadExtensionKt.postOnUiThread(new ALambdaS172S1200000_48(num, this, str, 5));
    }

    public final <T> int findInitialIndex(List<? extends T> list, Function1<? super T, Boolean> function1) {
        int size = list.size() / 2;
        while (size > 0 && !function1.invoke(list.get(size)).booleanValue()) {
            size--;
        }
        return size;
    }

    private final int initViewPagerSize(ViewPager2 viewPager2, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i2 = (int) (i * 0.635f);
        float f = i2 / 0.749f;
        int i3 = (i - i2) / 2;
        ViewGroup.LayoutParams layoutParams = viewPager2.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams != null) {
                marginLayoutParams.height = (int) f;
                marginLayoutParams.width = i2;
                marginLayoutParams.leftMargin = i3;
                marginLayoutParams.rightMargin = i3;
            }
        } else {
            marginLayoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewPager2, marginLayoutParams);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mango/ui, sw=");
        sb.append(i);
        sb.append(", centerCardWidth=");
        sb.append(i2);
        sb.append(",  viewPagerHeight=");
        sb.append(f);
        sb.append(",  margin=");
        sb.append(i3);
        IMLog.i(StringBuilderCache.release(sb));
        return i3;
    }

    public final List<C2256471DDm> makeSeq(List<C503960Jip> list, int i) {
        ArrayList arrayList;
        if (useInfinite(list)) {
            int size = list.size() * i;
            arrayList = new ArrayList(size);
            for (int i2 = 0; i2 < size; i2++) {
                arrayList.add(new C2256471DDm(list.get(i2 % list.size())));
            }
        } else {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C2256471DDm((C503960Jip) it.next()));
            }
        }
        return arrayList;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        boolean zLIZJ;
        List<C503960Jip> effectList;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams;
        DuxTextView duxTextView;
        final boolean zIsGroupChat;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        MutableLiveData<EffectPanelData> mutableLiveData = EffectListStore.LIZ;
        Conversation conversation = getConversation();
        InterfaceC2256421DDh interfaceC2256421DDh = this.routeDataDelegate;
        final boolean z = false;
        if (interfaceC2256421DDh != null) {
            zLIZJ = interfaceC2256421DDh.LIZJ();
        } else {
            zLIZJ = false;
        }
        ViewPager2 viewPager2 = null;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (zLIZJ) {
            if (conversation != null) {
                zIsGroupChat = conversation.isGroupChat();
            } else {
                zIsGroupChat = false;
            }
            if (((Number) ImSupportSpecificEffectExperiment.LIZ.getValue()).intValue() != 1) {
                NoticeSessionUtilsKt.runOnMain(ImThreadManager.LIZ, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectListStore$fetchSocialEffectListByNetwork$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        long jCurrentTimeMillis;
                        final boolean z2;
                        List<C503960Jip> effectList2;
                        LiveData liveData = EffectListStore.LIZ;
                        liveData.setValue(new EffectPanelData(null, null, null, null));
                        Pair pair = (Pair) ((LinkedHashMap) EffectListStore.LIZIZ).get(Boolean.valueOf(zIsGroupChat));
                        if (pair != null) {
                            liveData.setValue(pair.getFirst());
                            jCurrentTimeMillis = ((Number) pair.getSecond()).longValue();
                        } else {
                            jCurrentTimeMillis = System.currentTimeMillis();
                        }
                        if (System.currentTimeMillis() - jCurrentTimeMillis > ImSocialEffectSetting.LIZ().LJIIJ()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fetchSocialEffectListByNetwork isOverTime ");
                        sb.append(z2);
                        sb.append(' ');
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        EffectPanelData effectPanelData = (EffectPanelData) liveData.getValue();
                        if (effectPanelData == null || (effectList2 = effectPanelData.getEffectList()) == null || effectList2.isEmpty() || z2) {
                            IMLog2.LJIIJ(iMModuleTag, "fetchSocialEffectListByNetwork start", null);
                            final long jCurrentTimeMillis2 = System.currentTimeMillis();
                            ImThreadPoolExecutor imThreadPoolExecutorLIZ = ImThreadManager.LIZ();
                            final boolean z3 = zIsGroupChat;
                            final boolean z4 = z;
                            imThreadPoolExecutorLIZ.execute(new Runnable() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectListStore$fetchSocialEffectListByNetwork$1.1
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    InterfaceC1721870une camera = PlatformAbility.LIZIZ.getCamera();
                                    boolean z5 = z3;
                                    camera.LIZ(z5, z2, z4, new ALambdaS0S0010100_12(jCurrentTimeMillis2, z5, 1));
                                }
                            });
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        } else {
            EffectPanelData value = EffectListStore.LIZ.getValue();
            if (value != null && (effectList = value.getEffectList()) != null && !effectList.isEmpty()) {
                EffectListStore.LIZ(false);
            } else {
                IMLog.i("mango/vm, start fetch list by disk");
                ImThreadManager.LIZ().execute(new Runnable() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectListStore$fetchListUntilNetwork$1
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ boolean a = true;
                    public final /* synthetic */ boolean b = false;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Integer numValueOf;
                        boolean z2;
                        List<C503960Jip> effectList2;
                        List<C503960Jip> effectList3;
                        IMLog.i("mango/vm, start fetch list by disk background");
                        IMKevaConfig.Companion.getClass();
                        EffectPanelData effectPanelData = (EffectPanelData) GsonUtil.LJII(EffectPanelData.class, C1750190vXK.LIZ().getMangoEffectListCache());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("mango/vm, start fetch list by disk, get size = ");
                        String panelTitle = null;
                        if (effectPanelData != null && (effectList3 = effectPanelData.getEffectList()) != null) {
                            numValueOf = Integer.valueOf(effectList3.size());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        sb.append(", title = ");
                        if (effectPanelData != null) {
                            panelTitle = effectPanelData.getPanelTitle();
                        }
                        sb.append(panelTitle);
                        IMLog.i(StringBuilderCache.release(sb));
                        if (effectPanelData != null && (effectList2 = effectPanelData.getEffectList()) != null && !effectList2.isEmpty()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        NoticeSessionUtilsKt.runOnMain(ImThreadManager.LIZ, new ALambdaS843S0100000_12(effectPanelData, 146));
                        if (this.a || z2) {
                            MutableLiveData<EffectPanelData> mutableLiveData2 = EffectListStore.LIZ;
                            EffectListStore.LIZ(this.b);
                        }
                    }
                });
            }
        }
        DuxTextView duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o3h);
        this.titleView = duxTextView2;
        if (duxTextView2 != null) {
            DuxFontHelper duxFontHelper = DuxFontHelper.INSTANCE;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Typeface fontSync = duxFontHelper.getFontSync(context, "DouyinSansBold.otf", "dux_typeface");
            if (fontSync == null) {
                fontSync = Typeface.DEFAULT;
            }
            duxTextView2.setTypeface(fontSync);
        }
        this.descMain = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fwp);
        this.descSub = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fw0);
        this.shootButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sj7);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_x_res_0x7f0a19ab);
        InterfaceC2256421DDh interfaceC2256421DDh2 = this.routeDataDelegate;
        if (interfaceC2256421DDh2 != null && interfaceC2256421DDh2.LIZJ()) {
            DuxButton duxButton = this.shootButton;
            if (duxButton != null) {
                duxButton.setText(ImSocialEffectSetting.LIZ().LJJIFFI());
            }
            view.setBackground(ResUtilKt.getDrawable(R.drawable.im_mango_dialog_bg_social_effect));
            Context context2 = view.getContext();
            if (context2 != null && (duxTextView = this.titleView) != null) {
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.TextPrimary));
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f0826f8);
        } else {
            view.setBackground(ResUtilKt.getDrawable(R.drawable.im_mango_dialog_bg));
            DuxButton duxButton2 = this.shootButton;
            if (duxButton2 != null) {
                duxButton2.setText("拍同款");
            }
        }
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.loading_view);
        this.loadingView = dmtStatusView;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(view.getContext()));
        }
        this.descContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fv_);
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.top_bg);
        this.topBg = remoteImageView;
        if (remoteImageView != null) {
            remoteImageView.setOutlineProvider(new ViewOutlineProvider() { // from class: X.04Fb
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view2, Outline outline) {
                    Intrinsics.checkNotNullParameter(view2, "view");
                    if (outline != null) {
                        outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), C1501905na.LIZLLL(12));
                    }
                }
            });
            remoteImageView.setClipToOutline(true);
            RemoteImageView remoteImageView2 = this.topBg;
            if (remoteImageView2 != null) {
                layoutParams = remoteImageView2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (isFoldDevice()) {
                if (layoutParams != null) {
                    layoutParams.height = DuxUnitExtensionKt.LJIIIIZZ(288);
                }
            } else if (layoutParams != null) {
                AhaUtil.Companion.getClass();
                Intrinsics.checkNotNullExpressionValue(view.getContext(), "getContext(...)");
                layoutParams.height = (int) (C553640Lgl.LIZIZ(r0) * 0.738f);
            }
            RemoteImageView remoteImageView3 = this.topBg;
            if (remoteImageView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView3, layoutParams);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2661));
        DuxButton duxButton3 = this.shootButton;
        if (duxButton3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton3, new ACListenerS16S0200000_2(duxButton3, this, 688));
        }
        InterfaceC2256421DDh interfaceC2256421DDh3 = this.routeDataDelegate;
        if (interfaceC2256421DDh3 == null || !interfaceC2256421DDh3.LIZJ()) {
            initRewardTips(view);
        }
        initPagerView(view);
        DmtStatusView dmtStatusView2 = this.loadingView;
        if (dmtStatusView2 != null) {
            dmtStatusView2.showLoading();
        }
        if (isFoldDevice()) {
            IMLog.i("mango/ui", "i am a fold device");
            ViewPager2 viewPager22 = this.viewPager;
            if (viewPager22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager22 = null;
            }
            initViewPagerSize(viewPager22, 840);
            DuxButton duxButton4 = this.shootButton;
            if (duxButton4 != null) {
                layoutParams2 = duxButton4.getLayoutParams();
            }
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams.bottomMargin = DuxUnitExtensionKt.LJIIIIZZ(16);
                marginLayoutParams.topMargin = DuxUnitExtensionKt.LJIIIIZZ(16);
                DuxButton duxButton5 = this.shootButton;
                if (duxButton5 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxButton5, marginLayoutParams);
                }
            }
        } else {
            IMLog.i("mango/ui", "i am a normal device");
            ViewPager2 viewPager23 = this.viewPager;
            if (viewPager23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            } else {
                viewPager2 = viewPager23;
            }
            AhaUtil.Companion.getClass();
            Context context3 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            initViewPagerSize(viewPager2, C553640Lgl.LIZIZ(context3));
        }
        observeData();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1b90, viewGroup, false);
    }

    private final void reportResultThenJump(final FragmentActivity fragmentActivity, final C2256471DDm c2256471DDm, final boolean z) {
        final String strLIZIZ;
        C2256361DDb c2256361DDbLIZ = c2256471DDm.LIZ.LIZ();
        if (c2256361DDbLIZ != null && (strLIZIZ = c2256361DDbLIZ.LIZIZ()) != null) {
            MutableLiveData<EffectPanelData> mutableLiveData = EffectListStore.LIZ;
            EffectListStore.LIZLLL(2, c2256471DDm.LIZ.LIZLLL(), strLIZIZ, null, new Function2<Boolean, String, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectListDialogFragment.reportResultThenJump.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str) {
                    String cid;
                    boolean zBooleanValue = bool.booleanValue();
                    String str2 = str;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("schema = ");
                    sb.append(str2);
                    sb.append(", success = ");
                    sb.append(zBooleanValue);
                    IMLog.i("mango/ui", StringBuilderCache.release(sb));
                    if (zBooleanValue) {
                        if (z) {
                            FragmentActivity fragmentActivity2 = fragmentActivity;
                            if (fragmentActivity2 != null) {
                                EffectListDialogFragment effectListDialogFragment = this;
                                String strLIZ = null;
                                if (str2 != null) {
                                    InterfaceC2256421DDh routeDataDelegate = effectListDialogFragment.getRouteDataDelegate();
                                    if (routeDataDelegate != null) {
                                        cid = routeDataDelegate.getCid();
                                    } else {
                                        cid = null;
                                    }
                                    String strLIZ2 = IMExtKt.LIZ(str2, "conversation_id", cid);
                                    if (strLIZ2 != null) {
                                        strLIZ = IMExtKt.LIZ(strLIZ2, "start_activity_class", fragmentActivity2.getClass().getCanonicalName());
                                    }
                                }
                                SmartRouter.buildRoute(fragmentActivity2, strLIZ).open();
                            }
                        } else {
                            this.gotoShootOrEditPage(fragmentActivity, c2256471DDm, strLIZIZ);
                        }
                    } else {
                        C1745020vOz.LJII(PlatformAbility.LIZIZ.getApplication().getApplicationContext(), R.string.__res_0x7f116154, 0, 8);
                    }
                    return Unit.INSTANCE;
                }
            });
        } else {
            gotoShootOrEditPage(fragmentActivity, c2256471DDm, null);
        }
    }

    private final void gotoShootPage(Context context, C2256471DDm c2256471DDm, String str) {
        Context applicationContext = context;
        SessionInfo sessionInfoLJJIJ = C1854550yFe.LJJIJ(str);
        C503960Jip c503960Jip = c2256471DDm.LIZ;
        if (applicationContext == null) {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        }
        String strLIZLLL = c503960Jip.LIZLLL();
        C1732900v5R c1732900v5R = new C1732900v5R();
        c1732900v5R.LIZ = false;
        c1732900v5R.LIZJ = true;
        c1732900v5R.LIZIZ = c503960Jip.LIZLLL();
        C503950Jio c503950JioLIZJ = c503960Jip.LIZJ();
        if (c503950JioLIZJ != null && c503950JioLIZJ.LIZ()) {
            DuetData duetData = new DuetData(-1, null, -1);
            duetData.setDuetRule(0);
            c1732900v5R.LIZLLL = duetData;
        }
        C1722460uob.LIZIZ(applicationContext, sessionInfoLJJIJ, strLIZLLL, "click_prop_choose_panel_play_btn", "sticker_shoot", null, c1732900v5R, null, 288);
    }

    public final void gotoShootOrEditPage(FragmentActivity fragmentActivity, C2256471DDm c2256471DDm, String str) {
        String conversationId;
        Long lValueOf;
        Integer numValueOf;
        boolean z;
        String strLIZ;
        String strLIZLLL;
        String strLIZIZ;
        String enterFrom;
        String enterMethod;
        if (fragmentActivity == null) {
            return;
        }
        InterfaceC1745160vPD avTools = PlatformAbility.LIZIZ.getAvTools();
        Conversation conversation = getConversation();
        String enterMethod2 = null;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversation2 = getConversation();
        if (conversation2 != null) {
            lValueOf = Long.valueOf(conversation2.getConversationShortId());
        } else {
            lValueOf = null;
        }
        Conversation conversation3 = getConversation();
        if (conversation3 != null) {
            numValueOf = Integer.valueOf(conversation3.getConversationType());
        } else {
            numValueOf = null;
        }
        String strLIZLLL2 = c2256471DDm.LIZ.LIZLLL();
        Integer numLJ = c2256471DDm.LIZ.LJ();
        if (numLJ != null && numLJ.intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC2256421DDh interfaceC2256421DDh = this.routeDataDelegate;
        if (interfaceC2256421DDh != null) {
            strLIZ = interfaceC2256421DDh.LIZ();
        } else {
            strLIZ = null;
        }
        InterfaceC2256421DDh interfaceC2256421DDh2 = this.routeDataDelegate;
        if (interfaceC2256421DDh2 != null) {
            strLIZLLL = interfaceC2256421DDh2.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        InterfaceC2256421DDh interfaceC2256421DDh3 = this.routeDataDelegate;
        if (interfaceC2256421DDh3 != null) {
            strLIZIZ = interfaceC2256421DDh3.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        InterfaceC2256421DDh interfaceC2256421DDh4 = this.routeDataDelegate;
        if (interfaceC2256421DDh4 != null) {
            enterFrom = interfaceC2256421DDh4.getEnterFrom();
        } else {
            enterFrom = null;
        }
        InterfaceC2256421DDh interfaceC2256421DDh5 = this.routeDataDelegate;
        if (interfaceC2256421DDh5 != null) {
            enterMethod = interfaceC2256421DDh5.getEnterMethod();
        } else {
            enterMethod = null;
        }
        avTools.LJJI(fragmentActivity, conversationId, lValueOf, numValueOf, strLIZLLL2, z, str, strLIZ, strLIZLLL, strLIZIZ, enterFrom, enterMethod, null);
        Integer numLJ2 = c2256471DDm.LIZ.LJ();
        if (numLJ2 == null || numLJ2.intValue() != 2) {
            String strLIZLLL3 = c2256471DDm.LIZ.LIZLLL();
            InterfaceC2256421DDh interfaceC2256421DDh6 = this.routeDataDelegate;
            if (interfaceC2256421DDh6 != null) {
                enterMethod2 = interfaceC2256421DDh6.getEnterMethod();
            }
            C1848810y6O.LIZ(strLIZLLL3, enterMethod2);
        }
    }

    public final void handleClick(FragmentActivity fragmentActivity, Integer num, boolean z) {
        boolean z2;
        Integer numLIZJ;
        C2256471DDm currentItem = getCurrentItem(num);
        if (currentItem != null) {
            InterfaceC2256421DDh interfaceC2256421DDh = this.routeDataDelegate;
            if (interfaceC2256421DDh != null && interfaceC2256421DDh.LIZJ()) {
                z2 = true;
            } else {
                z2 = false;
            }
            String cid = null;
            if (z2) {
                Context context = getContext();
                InterfaceC2256421DDh interfaceC2256421DDh2 = this.routeDataDelegate;
                if (interfaceC2256421DDh2 != null) {
                    cid = interfaceC2256421DDh2.getCid();
                }
                gotoShootPage(context, currentItem, cid);
                return;
            }
            if (Intrinsics.areEqual(currentItem.LIZ.LJIIIIZZ(), Boolean.TRUE) && PlatformAbility.LIZIZ.getApplication().getAppId() != 1349) {
                landingToMaya();
                mobMayaClick();
                return;
            }
            C2256361DDb c2256361DDbLIZ = currentItem.LIZ.LIZ();
            if (c2256361DDbLIZ != null && (numLIZJ = c2256361DDbLIZ.LIZJ()) != null) {
                if (numLIZJ.intValue() == 1) {
                    C1745020vOz.LJII(PlatformAbility.LIZIZ.getApplication().getApplicationContext(), R.string.__res_0x7f114423, 0, 8);
                    return;
                } else if (numLIZJ.intValue() == 2) {
                    reportResultThenJump(fragmentActivity, currentItem, z);
                    return;
                }
            }
            reportResultThenJump(fragmentActivity, currentItem, false);
        }
    }
}
