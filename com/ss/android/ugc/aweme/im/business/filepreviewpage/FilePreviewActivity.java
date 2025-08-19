package com.ss.android.ugc.aweme.im.business.filepreviewpage;

import X.AbstractC525330KcC;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1486205l3;
import X.C1720520ulT;
import X.C1723450uqC;
import X.C1724660us9;
import X.C1730050v0q;
import X.C1838840xqJ;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20433414qf;
import X.C20433614qh;
import X.C522410KUa;
import X.C525290Kc8;
import X.C525300Kc9;
import X.C525310KcA;
import X.C525320KcB;
import X.C525340KcD;
import X.C525350KcE;
import X.C529980Kjh;
import X.C536140Ktd;
import X.InterfaceC1703210uJY;
import X.InterfaceC534120KqN;
import X.InterfaceC559180Lph;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS25S0200000_12;
import Y.ACListenerS540S0100000_12;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bd.im.model.group.collect.CollectState;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes5.dex */
public final class FilePreviewActivity extends BaseImSlideActivity implements InterfaceC534120KqN {
    public static final /* synthetic */ int i = 0;
    public MutableStateFlow<AbstractC525330KcC> d;
    public Message e;
    public WeakReference<DuxAlertDialog> f = new WeakReference<>(null);
    public WeakReference<DuxActionSheet> g = new WeakReference<>(null);
    public C536140Ktd h;

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void addObserver(InterfaceC534120KqN interfaceC534120KqN) {
        C529980Kjh.LIZ(this, interfaceC534120KqN);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void initMsgCallbackOnPush(String str, String str2, boolean z) {
        C529980Kjh.LIZIZ(this, str, str2, z);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final /* synthetic */ void onAddMessage(int i2, Message message) {
        C529980Kjh.LIZJ(this, i2, message);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onClearMessage(String str, boolean z) {
        C529980Kjh.LIZLLL(this, str, z);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onDelMessage(Message message) {
        C529980Kjh.LJ(this, message);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onGetFirstStrangerMessage(List list, int i2, ReceiveMsgExtra receiveMsgExtra) {
        IMessageObserver.CC.$default$onGetFirstStrangerMessage(this, list, i2, receiveMsgExtra);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final /* synthetic */ void onGetMessage(List list, int i2, ReceiveMsgExtra receiveMsgExtra) {
        C529980Kjh.LJFF(this, list, i2, receiveMsgExtra);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onGetModifyPropertyMsg(Message message, Map map, Map map2) {
        C529980Kjh.LJI(this, message, map, map2);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadFrom(String str) {
        IMessageObserver.CC.$default$onLoadFrom(this, str);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadMsgByIndexV2(List list) {
        IMessageObserver.CC.$default$onLoadMsgByIndexV2(this, list);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadNewer(List list, boolean z) {
        C529980Kjh.LJII(this, list, z);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void onLoadOlder(List list) {
        C529980Kjh.LJIIIIZZ(this, list);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadOlder(List list, boolean z) {
        C529980Kjh.LJIIIZ(this, list, z);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void onLoading() {
        C529980Kjh.LJIIJ(this);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onMinIndexUpdated() {
        IMessageObserver.CC.$default$onMinIndexUpdated(this);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void onPreSendMessage(String str, List list, boolean z, C1724660us9 c1724660us9) {
        C529980Kjh.LJIIJJI(this, str, list, z, c1724660us9);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onQueryMessage(List list, int i2, String str) {
        C529980Kjh.LJIIL(this, list, i2, str);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onRegisterStickObserver(List list) {
        C529980Kjh.LJIILJJIL(this, list);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final /* synthetic */ void onSendMessage(int i2, Message message, SendMsgMetrics sendMsgMetrics) {
        C529980Kjh.LJIILL(this, i2, message, sendMsgMetrics);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
        C529980Kjh.LJIILLIIL(this, message, z);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onSendModifyPropertyMsg(int i2, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
        C529980Kjh.LJIIZILJ(this, i2, modifyMsgPropertyMsg);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "FilePreviewActivity";
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void registerCallbackOnPush(String str, boolean z) {
        C529980Kjh.LJIJI(this, str, z);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void removeObserver(InterfaceC534120KqN interfaceC534120KqN) {
        C529980Kjh.LJIJJ(this, interfaceC534120KqN);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void unRegisterOnPush(String str, boolean z) {
        C529980Kjh.LJIJJLI(this, str, z);
    }

    public final boolean X3() {
        if (this.e != null) {
            InterfaceC559180Lph interfaceC559180LphLIZ = C1838840xqJ.LIZIZ.LIZ();
            Message message = this.e;
            if (message == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fileMessage");
                message = null;
            }
            if (interfaceC559180LphLIZ.LJIIL(message) == CollectState.HAS_COLLECTED) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final boolean Y3() {
        if (this.e != null && C1838840xqJ.LIZIZ.LIZ().LJI()) {
            Message message = this.e;
            if (message == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fileMessage");
                message = null;
            }
            if (message.getSender() != C522410KUa.LJ(PlatformAbility.LIZIZ.getAccount().getCurUserId())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean a4() {
        MutableStateFlow<AbstractC525330KcC> mutableStateFlow = this.d;
        MutableStateFlow<AbstractC525330KcC> mutableStateFlow2 = null;
        if (mutableStateFlow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fileStatus");
            mutableStateFlow = null;
        }
        if (!(mutableStateFlow.getValue() instanceof C525300Kc9)) {
            MutableStateFlow<AbstractC525330KcC> mutableStateFlow3 = this.d;
            if (mutableStateFlow3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fileStatus");
            } else {
                mutableStateFlow2 = mutableStateFlow3;
            }
            if (!(mutableStateFlow2.getValue() instanceof C525310KcA)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (this.e != null) {
            InterfaceC1703210uJY interfaceC1703210uJYLIZ = C1730050v0q.LIZ();
            Message message = this.e;
            if (message == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fileMessage");
                message = null;
            }
            String conversationId = message.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            interfaceC1703210uJYLIZ.getClass();
            C20433614qh.LJIJ().E0(conversationId, this);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.filepreviewpage.fil60", "com_ss_android_ugc_aweme_im_business_filepreviewpage_FilePreviewActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.bu.filepreviewpage.fil60", "com_ss_android_ugc_aweme_im_business_filepreviewpage_FilePreviewActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void c4(AbstractC525330KcC newStatus) {
        Intrinsics.checkNotNullParameter(newStatus, "newStatus");
        MutableStateFlow<AbstractC525330KcC> mutableStateFlow = this.d;
        if (mutableStateFlow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fileStatus");
            mutableStateFlow = null;
        }
        mutableStateFlow.setValue(newStatus);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onRecallMessage(Message message) {
        String uuid;
        FileDownloader.Downloader downloaderRemove;
        C529980Kjh.LJIILIIL(this, message);
        Message message2 = this.e;
        if (message2 != null) {
            String uuid2 = message2.getUuid();
            Object objCreateFailure = null;
            if (message != null) {
                uuid = message.getUuid();
            } else {
                uuid = null;
            }
            if (Intrinsics.areEqual(uuid2, uuid)) {
                FileDownloader fileDownloader = FileDownloader.LIZ;
                Message message3 = this.e;
                if (message3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fileMessage");
                    message3 = null;
                }
                fileDownloader.getClass();
                Intrinsics.checkNotNullParameter(message3, "message");
                Map<String, FileDownloader.Downloader> map = FileDownloader.LIZJ;
                synchronized (map) {
                    downloaderRemove = map.remove(message3.getUuid());
                }
                if (downloaderRemove != null) {
                    PlatformAbility.LIZIZ.getDownload().cancel(downloaderRemove.LJII);
                }
                DuxActionSheet duxActionSheet = this.g.get();
                if (duxActionSheet != null) {
                    duxActionSheet.dismiss();
                }
                if (this.f.get() != null) {
                    IMLog.i("FilePreviewActivity", "onMessageRecalled: dialog is showing");
                }
                try {
                    FragmentManager supportFragmentManager = getSupportFragmentManager();
                    Fragment fragmentFindFragmentById = supportFragmentManager.findFragmentById(R.id.ozw);
                    if (fragmentFindFragmentById != null) {
                        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                        fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
                        objCreateFailure = Integer.valueOf(fragmentTransactionBeginTransaction.commitAllowingStateLoss());
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.filepreviewpage.fil60", "omerec30", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    IMLog.LIZLLL("FilePreviewActivity", "onMessageRecalled: remove preview fragment failed", thM1869exceptionOrNullimpl);
                }
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this);
                duxAlertDialogBuilder.title(R.string.__res_0x7f11472f);
                duxAlertDialogBuilder.verticalButton();
                DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, R.string.__res_0x7f11472e, new ACListenerS540S0100000_12(this, 9), (ButtonStyleController.TextColorType) null, 4, (Object) null);
                DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
                this.f = new WeakReference<>(duxAlertDialogBuild);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Message message;
        ImageView imageView;
        ImageView imageView2;
        String name = FilePreviewActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00fc);
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.omy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.iyy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.rj__res_0x7f0a7437);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.ozw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.h = new C536140Ktd((ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, (FragmentContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        C1486205l3.LIZ(this);
        Serializable serializableExtra = getIntent().getSerializableExtra(PushMessageHelper.KEY_MESSAGE);
        if ((serializableExtra instanceof Message) && (message = (Message) serializableExtra) != null) {
            this.e = message;
            FileDownloader.LIZ.getClass();
            this.d = StateFlowKt.MutableStateFlow(FileDownloader.LIZ(message));
            if (C1720520ulT.LIZJ) {
                getWindow().setStatusBarColor(0);
                View viewFindViewById = findViewById(android.R.id.content);
                if (viewFindViewById != null) {
                    viewFindViewById.setBackgroundColor(C1720520ulT.LIZLLL);
                }
            }
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new FilePreviewActivity$setupPage$1(this, null), 3, null);
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new FilePreviewActivity$setupPage$2(this, null), 3, null);
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new FilePreviewActivity$setupClicker$1(this, null), 3, null);
            C536140Ktd c536140Ktd = this.h;
            if (c536140Ktd != null && (imageView2 = c536140Ktd.LIZ) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS16S0200000_2(imageView2, this, 656));
            }
            C536140Ktd c536140Ktd2 = this.h;
            if (c536140Ktd2 != null && (imageView = c536140Ktd2.LIZJ) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS25S0200000_12(imageView, this, 13));
            }
            InterfaceC1703210uJY interfaceC1703210uJYLIZ = C1730050v0q.LIZ();
            String conversationId = message.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            interfaceC1703210uJYLIZ.getClass();
            C20433614qh.LJIJ().T1(conversationId, this);
            Z3("show", true);
            return;
        }
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i2);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), FilePreviewActivity.class.getName(), null);
        }
        return super.onKeyDown(i2, keyEvent);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onUpdateMessage(List<Message> list, int i2) {
        Object next;
        C529980Kjh.LJIJ(this, list, i2);
        if (this.e == null) {
            return;
        }
        InterfaceC559180Lph interfaceC559180LphLIZ = C1838840xqJ.LIZIZ.LIZ();
        Message message = this.e;
        Message message2 = null;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fileMessage");
            message = null;
        }
        if (interfaceC559180LphLIZ.LJIIIIZZ(Long.valueOf(message.getConversationShortId())) && list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    Message message3 = (Message) next;
                    Message message4 = this.e;
                    if (message4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("fileMessage");
                        message4 = null;
                    }
                    if (message4.getMsgId() == message3.getMsgId()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Message message5 = (Message) next;
            if (message5 != null) {
                Message message6 = this.e;
                if (message6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fileMessage");
                } else {
                    message2 = message6;
                }
                message2.setExt(message5.getExt());
            }
        }
    }

    public final void Z3(String action, boolean z) {
        String mobFileType;
        Long lValueOf;
        String string;
        int i2;
        Intrinsics.checkNotNullParameter(action, "action");
        MutableStateFlow<AbstractC525330KcC> mutableStateFlow = this.d;
        if (mutableStateFlow != null && this.e != null) {
            AbstractC525330KcC value = mutableStateFlow.getValue();
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            Message message = this.e;
            String originMD5 = null;
            if (message == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fileMessage");
                message = null;
            }
            HashMap<String, String> mapLJJJJLI = ConversationExtKt.LJJJJLI(c20433414qfLIZ.LJII(message.getConversationId()));
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("action_type", action);
            c1849320y7D.LJJIFFI("content_type", "file");
            FileContent fileContentLIZ = value.LIZ();
            if (fileContentLIZ != null) {
                mobFileType = fileContentLIZ.getMobFileType();
            } else {
                mobFileType = null;
            }
            c1849320y7D.LJJIFFI("file_type", mobFileType);
            FileContent fileContentLIZ2 = value.LIZ();
            if (fileContentLIZ2 != null) {
                lValueOf = Long.valueOf(fileContentLIZ2.getFileSize());
            } else {
                lValueOf = null;
            }
            c1849320y7D.LJI(lValueOf, "file_size");
            FileContent fileContentLIZ3 = value.LIZ();
            if (fileContentLIZ3 != null) {
                originMD5 = fileContentLIZ3.getOriginMD5();
            }
            c1849320y7D.LJJIFFI("file_md5", originMD5);
            c1849320y7D.LJJIFFI("enter_method", "click_message");
            Bundle extras = getIntent().getExtras();
            if (extras == null || (string = extras.getString("enter_from")) == null) {
                string = "chat";
            }
            c1849320y7D.LJJIFFI("enter_from", string);
            c1849320y7D.LIZ.appendParam((Map<? extends String, ? extends String>) mapLJJJJLI);
            if (z) {
                if (value instanceof C525300Kc9) {
                    i2 = -2;
                } else if (!(value instanceof C525290Kc8) && !(value instanceof C525310KcA)) {
                    if (value instanceof C525320KcB) {
                        i2 = 0;
                    } else {
                        if (!(value instanceof C525340KcD) && !(value instanceof C525350KcE)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i2 = 1;
                    }
                } else {
                    i2 = -1;
                }
                c1849320y7D.LJIL(i2, "file_status");
            }
            C1866710yZG.LJFF("im_file_detail_action", c1849320y7D.builder());
        }
    }
}
