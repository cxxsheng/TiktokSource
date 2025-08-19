package com.ss.android.ugc.aweme.dsp.playpage.singlepage;

import X.AbstractActivityC2192071Ajy;
import X.AbstractC2194381Anh;
import X.C2189241AfP;
import X.C2189291AfU;
import X.C2191961Ajn;
import X.C2192061Ajx;
import X.C2192401AkV;
import X.C2194531Anw;
import X.C2194581Ao1;
import android.content.Intent;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import com.ss.android.ugc.aweme.dsp.common.arch.page.Page;
import com.ss.android.ugc.aweme.dsp.common.ui.TitleBarView;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaPage;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.external.ShowFeedDiversionBottomBarScene;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.miniluna.vip.ILunaPayService;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;

/* loaded from: classes42.dex */
public abstract class CommonSinglePlayerActivity extends AbstractActivityC2192071Ajy {
    public final TransmitHandler g;
    public TitleBarView h;
    public Page i;

    public abstract AbstractC2194381Anh d4();

    public abstract MDBaseFragment k4();

    public CommonSinglePlayerActivity() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CommonSinglePlayerActivity_<init>_mHandler");
        this.g = transmitHandler;
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public void finish() {
        QmiHandler.removeCallbacksAndMessages2(this.g, null);
        EventBusWrapper.unregister(this);
        super.finish();
        overridePendingTransition(0, R.anim.__res_0x7f010023);
    }

    public void l4() {
        String stringExtra;
        TitleBarView titleBarView = this.h;
        if (titleBarView != null) {
            Intent intent = getIntent();
            if (intent != null) {
                stringExtra = intent.getStringExtra("KEY_SINGLE_PLAYER_PAGE_TITLE");
            } else {
                stringExtra = null;
            }
            titleBarView.setTitle(stringExtra);
        }
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        DuxTextView duxTextView;
        TitleBarView titleBarView = this.h;
        if (titleBarView != null && (duxTextView = titleBarView.d) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, null);
        }
        EventBusWrapper.unregister(this);
        super.onDestroy();
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.pla9.singlepage.CommonSinglePlayerActivity", "com_ss_android_ugc_aweme_dsp_playpage_singlepage_CommonSinglePlayerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void j4() {
        String purchaseID;
        ILunaPayService iLunaPayService = (ILunaPayService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ILunaPayService.class));
        if (iLunaPayService != null) {
            TitleBarView titleBarView = this.h;
            if (titleBarView != null) {
                titleBarView.getPurchaseID();
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            PageContext pageContext = this.c;
            if (pageContext != null) {
                MiniLunaCommonParams miniLunaCommonParamsLIZ = C2189291AfU.LIZ(pageContext, DspType.MINI);
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                MiniLunaLoggerUtil.LIZ(eventMapBuilderNewBuilder, miniLunaCommonParamsLIZ);
            }
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNull(mapBuilder);
            mapBuilder.put("from_action", "mini_feed_top");
            TitleBarView titleBarView2 = this.h;
            if (titleBarView2 == null || (purchaseID = titleBarView2.getPurchaseID()) == null) {
                purchaseID = "";
            }
            mapBuilder.put("purchase_id", purchaseID);
            iLunaPayService.LIZLLL(this, mapBuilder);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMusicDelete(C2191961Ajn c2191961Ajn) {
        AbstractC2194381Anh abstractC2194381AnhD4;
        DspPlaylist dspPlaylistLJIILIIL;
        C2189241AfP c2189241AfPLJIIJJI;
        DspPlaylist dspPlaylistLJIILIIL2;
        List<C2194581Ao1> listLIZIZ;
        if (c2191961Ajn != null && (abstractC2194381AnhD4 = d4()) != null && (dspPlaylistLJIILIIL = abstractC2194381AnhD4.LJIILIIL()) != null && (c2189241AfPLJIIJJI = dspPlaylistLJIILIIL.LJIIJJI()) != null && c2189241AfPLJIIJJI.LIZJ(c2191961Ajn.LIZLLL)) {
            AbstractC2194381Anh abstractC2194381AnhD42 = d4();
            if (abstractC2194381AnhD42 == null || (dspPlaylistLJIILIIL2 = abstractC2194381AnhD42.LJIILIIL()) == null || (listLIZIZ = dspPlaylistLJIILIIL2.LIZIZ()) == null || listLIZIZ.size() <= 0) {
                finish();
            }
        }
    }

    public final void c4(Page page) {
        Object obj;
        DspParam dspParam;
        MobParam mobParam;
        Bundle extras;
        Intent intent = getIntent();
        String previousPage = null;
        if (intent != null && (extras = intent.getExtras()) != null) {
            obj = extras.get("EXTRA_KEY_DSP_PARAM");
        } else {
            obj = null;
        }
        if ((obj instanceof DspParam) && (dspParam = (DspParam) obj) != null && (mobParam = dspParam.getMobParam()) != null) {
            previousPage = mobParam.getPreviousPage();
        }
        boolean zAreEqual = Intrinsics.areEqual(previousPage, ShowFeedDiversionBottomBarScene.EXCITATION.getValue());
        Intent intent2 = getIntent();
        if (intent2 != null && intent2.getBooleanExtra("mini_luna", false) && !zAreEqual) {
            C2192401AkV.LIZ(new ALambdaS554S0200000_29(this, page, 33), null);
        }
    }

    @Override // X.AbstractActivityC2192071Ajy, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d23c8);
        this.h = (TitleBarView) findViewById(R.id._0wg_res_0x7f0aaf00);
        l4();
        MDBaseFragment mDBaseFragmentK4 = k4();
        if (mDBaseFragmentK4 != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            fragmentTransactionBeginTransaction.add(R.id.pr2, mDBaseFragmentK4, "MDCommonSinglePlayerActivity");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            this.i = mDBaseFragmentK4.c;
        }
        TitleBarView titleBarView = this.h;
        if (titleBarView != null) {
            ViewGroup.LayoutParams layoutParams = titleBarView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = StatusBarUtils.getStatusBarHeight(this);
        }
        EventBusWrapper.register(this);
    }

    public final HashMap<String, String> h4(Page page) {
        C2194581Ao1 current;
        String playableId;
        String strLJ;
        String groupPaymentLevel;
        String purchaseID;
        String requestId;
        String strLIZIZ;
        MiniLunaSceneName scene;
        MiniLunaPage page2;
        String page3;
        MDLunaDataSource mDLunaDataSource;
        AbstractC2194381Anh abstractC2194381AnhD4 = d4();
        IPlayable lunaOriginData = null;
        if (abstractC2194381AnhD4 != null) {
            current = abstractC2194381AnhD4.getCurrent();
        } else {
            current = null;
        }
        if ((current instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) current) != null) {
            lunaOriginData = mDLunaDataSource.getLunaOriginData();
        }
        Pair[] pairArr = new Pair[8];
        String str = "";
        if (lunaOriginData == null || (playableId = lunaOriginData.getPlayableId()) == null) {
            playableId = "";
        }
        pairArr[0] = TuplesKt.to("group_id", playableId);
        if (lunaOriginData == null) {
            strLJ = "";
        } else {
            strLJ = C2194531Anw.LJ(lunaOriginData);
        }
        pairArr[1] = TuplesKt.to("group_type", strLJ);
        if (lunaOriginData == null || (groupPaymentLevel = lunaOriginData.getGroupPaymentLevel()) == null) {
            groupPaymentLevel = "";
        }
        pairArr[2] = TuplesKt.to("group_payment_level", groupPaymentLevel);
        TitleBarView titleBarView = this.h;
        if (titleBarView == null || (purchaseID = titleBarView.getPurchaseID()) == null) {
            purchaseID = "";
        }
        pairArr[3] = TuplesKt.to("purchase_id", purchaseID);
        if (lunaOriginData == null || (requestId = lunaOriginData.getRequestId()) == null) {
            requestId = "";
        }
        pairArr[4] = TuplesKt.to("request_id", requestId);
        pairArr[5] = TuplesKt.to("type", "mini_feed_top");
        if (lunaOriginData == null || (strLIZIZ = lunaOriginData.getSceneName()) == null) {
            if (page != null && (scene = page.getScene()) != null) {
                strLIZIZ = scene.getSceneName();
            } else {
                strLIZIZ = C2192061Ajx.LIZIZ(this.c);
            }
        }
        pairArr[6] = TuplesKt.to("scene_name", strLIZIZ);
        if (page != null && (page2 = page.getPage()) != null && (page3 = page2.getPage()) != null) {
            str = page3;
        }
        pairArr[7] = TuplesKt.to("mini_page", str);
        return MapsKt__MapsKt.hashMapOf(pairArr);
    }
}
