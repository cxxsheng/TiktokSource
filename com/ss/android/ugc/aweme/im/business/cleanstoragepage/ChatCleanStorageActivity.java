package com.ss.android.ugc.aweme.im.business.cleanstoragepage;

import X.AnonymousClass0567;
import X.AnonymousClass0568;
import X.C05D1;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1433305cW;
import X.C1482405kR;
import X.C1723450uqC;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C580650MjE;
import X.InterfaceC1847080y3b;
import X.InterfaceC559030LpS;
import Y.ACListenerS0S0401000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS102S0200000_2;
import Y.ACallableS390S0100000_2;
import Y.ACallableS45S0300000_2;
import Y.AContinuationS181S0300000_2;
import Y.AContinuationS296S0200000_2;
import Y.AContinuationS658S0100000_2;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.utils.recycle.IMDiskCleanOrRestore;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.im.abtest.ImChatStorageCleanExp;
import com.ss.android.ugc.aweme.im.abtest.ImChatStorageCleanSetting;
import com.ss.android.ugc.aweme.im.business.cleanstoragepage.model.AttachmentType;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.chatstorage.IChatStorageService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.ALambdaS31S0100100_2;
import kotlin.jvm.internal.ALambdaS580S0200000_2;
import kotlin.jvm.internal.ALambdaS79S0200100_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ChatCleanStorageActivity extends AmeSSActivity {
    public ImTextTitleBar a;
    public RecyclerView b;
    public C05D1 c;
    public DuxTextView d;
    public DuxTextView e;
    public boolean f;
    public ViewGroup j;
    public ViewGroup k;
    public ViewGroup l;
    public C580650MjE n;
    public boolean o;
    public boolean p;
    public long q;
    public boolean r;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(595));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(136));
    public AttachmentType i = AttachmentType.ALL;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10526m = LazyKt__LazyJVMKt.lazy((ChatCleanStorageActivity$cleanFakeProgressHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.im.business.cleanstoragepage.ChatCleanStorageActivity$cleanFakeProgressHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ChatCleanStorageActivity$cleanFakeProgressHandler$2_invoke");
            return transmitHandler;
        }
    });

    public final Handler X3() {
        return (Handler) this.f10526m.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        if (this.o) {
            return;
        }
        super.finish();
    }

    public final void hideLoading() {
        ViewGroup viewGroup = this.l;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        QmiHandler.removeCallbacksAndMessages2(X3(), null);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final void h4() {
        final C580650MjE c580650MjE = this.n;
        if (c580650MjE != null) {
            final boolean z = this.f;
            final AttachmentType attachmentType = this.i;
            final ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(this, 236);
            Intrinsics.checkNotNullParameter(attachmentType, "attachmentType");
            Task.callInBackground(new Callable() { // from class: X.05k5
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    List<C1433305cW> list = c580650MjE.LIZ;
                    boolean z2 = z;
                    Iterator it = ((ArrayList) list).iterator();
                    while (it.hasNext()) {
                        ((C1725910uuA) it.next()).LJFF = z2;
                    }
                    List<C1433305cW> list2 = c580650MjE.LIZ;
                    AttachmentType attachmentType2 = attachmentType;
                    Iterator it2 = ((ArrayList) list2).iterator();
                    long jLIZ = 0;
                    while (it2.hasNext()) {
                        C1433305cW c1433305cW = (C1433305cW) it2.next();
                        if (c1433305cW.LJFF) {
                            jLIZ += c1433305cW.LIZ(attachmentType2, true);
                        }
                    }
                    return Long.valueOf(jLIZ);
                }
            }).continueWith(new Continuation() { // from class: X.02eD
                /* JADX WARN: Multi-variable type inference failed */
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    Function1<Long, Unit> function1 = aLambdaS886S0100000_2;
                    Object result = task.getResult();
                    Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                    function1.invoke(result);
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.f = false;
        h4();
        if (this.p && ((Boolean) ImChatStorageCleanExp.LIZJ.getValue()).booleanValue()) {
            ((IMDiskCleanOrRestore) C1723450uqC.LIZ().LJIIZILJ()).i3();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cleanstoragepage.ChatCleanStorageActivity", "com_ss_android_ugc_aweme_im_business_cleanstoragepage_ChatCleanStorageActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.bu.cleanstoragepage.ChatCleanStorageActivity", "com_ss_android_ugc_aweme_im_business_cleanstoragepage_ChatCleanStorageActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void d4(Bundle bundle) {
        if (bundle != null) {
            AttachmentType attachmentType = AttachmentType.ALL;
            int i = bundle.getInt("selectTypeLast", attachmentType.ordinal());
            if (i != attachmentType.ordinal()) {
                a4(AttachmentType.values()[i]);
            }
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putInt("selectTypeLast", this.i.ordinal());
    }

    public final void Z3(long j) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJI(Double.valueOf(j / 1048576.0d), "chat_file_size");
        C1866710yZG.LJFF("enter_chat_clean_page", c1849320y7D.builder());
        C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D2.LJIJJLI(System.currentTimeMillis() - this.q, "duration");
        C1866710yZG.LJFF("chat_clean_page_first_frame", c1849320y7D2.builder());
    }

    public final void a4(AttachmentType attachmentType) {
        if (attachmentType == this.i) {
            return;
        }
        this.i = attachmentType;
        if (attachmentType.ordinal() == AttachmentType.ALL.ordinal()) {
            ImTextTitleBar imTextTitleBar = this.a;
            if (imTextTitleBar != null) {
                imTextTitleBar.setRightTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.TextPrimary));
            }
        } else {
            ImTextTitleBar imTextTitleBar2 = this.a;
            if (imTextTitleBar2 != null) {
                imTextTitleBar2.setRightTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060156));
            }
        }
        C580650MjE c580650MjE = this.n;
        if (c580650MjE != null) {
            Task.callInBackground(new ACallableS102S0200000_2(c580650MjE, attachmentType, 0)).continueWith(new AContinuationS658S0100000_2((Function1) new ALambdaS886S0100000_2(this, 235), 11), Task.UI_THREAD_EXECUTOR);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = ChatCleanStorageActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        this.q = System.currentTimeMillis();
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1725);
        ImTextTitleBar imTextTitleBar = (ImTextTitleBar) findViewById(R.id.title_bar);
        this.a = imTextTitleBar;
        if (imTextTitleBar != null) {
            imTextTitleBar.setTitle(ImChatStorageCleanSetting.LIZIZ().LJIJ());
        }
        ImTextTitleBar imTextTitleBar2 = this.a;
        if (imTextTitleBar2 != null) {
            imTextTitleBar2.setLeftText(ImChatStorageCleanSetting.LIZIZ().LJIILLIIL());
        }
        ImTextTitleBar imTextTitleBar3 = this.a;
        if (imTextTitleBar3 != null) {
            imTextTitleBar3.setRightText(ImChatStorageCleanSetting.LIZIZ().LJIIZILJ());
        }
        ImTextTitleBar imTextTitleBar4 = this.a;
        if (imTextTitleBar4 != null) {
            imTextTitleBar4.setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: com.ss.android.ugc.aweme.im.business.cleanstoragepage.ChatCleanStorageActivity$initTitleBar$1
                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void R3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void S3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void T3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void U3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void V3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void W3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void X3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void Y3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final void LIZIZ() {
                    this.LIZ.finish();
                }

                @Override // X.InterfaceC1847080y3b
                public final void LIZ() throws Throwable {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    ChatCleanStorageActivity chatCleanStorageActivity = this.LIZ;
                    if (!chatCleanStorageActivity.r) {
                        IMLog2.LJIIJ(IMModuleTag.CLEAR_CHAT_STORAGE, "hasInitData is false", null);
                        return;
                    }
                    if (chatCleanStorageActivity.o) {
                        return;
                    }
                    AnonymousClass0567 anonymousClass0567 = new AnonymousClass0567(chatCleanStorageActivity.i, new ALambdaS886S0100000_2(chatCleanStorageActivity, 234));
                    ChatCleanStorageActivity chatCleanStorageActivity2 = this.LIZ;
                    RecyclerView recyclerView = chatCleanStorageActivity2.b;
                    Intrinsics.checkNotNull(recyclerView);
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                    BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(chatCleanStorageActivity2, null, null, false, false, 30, null);
                    BasicPanelDefaultHeader.setTitle$default(basicPanelDefaultHeader, "筛选类型", null, null, 6, null);
                    basicPanelDefaultHeader.setTitleSize(13.0f, 1);
                    basicPanelDefaultHeader.setTitleColor(chatCleanStorageActivity2.getColor(R.color.__res_0x7f060198));
                    int i = 8;
                    basicPanelDefaultHeader.LJII.setVisibility(8);
                    builder.header(basicPanelDefaultHeader);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(chatCleanStorageActivity2), R.layout.__res_0x7f0d1a96, recyclerView, false);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof LinearLayout) {
                        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(AttachmentType.ALL, AttachmentType.IMAGE, AttachmentType.VIDEO, AttachmentType.FILE);
                        int i2 = 0;
                        for (Object obj : listMutableListOf) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            AttachmentType attachmentType = (AttachmentType) obj;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(chatCleanStorageActivity2), R.layout.__res_0x7f0d1a97, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, false);
                            ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate).addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.yg__res_0x7f0a9fef);
                            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.iv_icon);
                            if (anonymousClass0567.LIZ.ordinal() == attachmentType.ordinal()) {
                                imageView.setVisibility(0);
                                anonymousClass0567.LIZJ = i2;
                            } else {
                                imageView.setVisibility(i);
                            }
                            if (attachmentType == AttachmentType.ALL) {
                                String strLIZ = ImChatStorageCleanSetting.LIZ(i2);
                                if (strLIZ == null) {
                                    strLIZ = "全部";
                                }
                                textView.setText(strLIZ);
                            } else if (attachmentType == AttachmentType.IMAGE) {
                                String strLIZ2 = ImChatStorageCleanSetting.LIZ(i2);
                                if (strLIZ2 == null) {
                                    strLIZ2 = "图片";
                                }
                                textView.setText(strLIZ2);
                            } else if (attachmentType == AttachmentType.VIDEO) {
                                String strLIZ3 = ImChatStorageCleanSetting.LIZ(i2);
                                if (strLIZ3 == null) {
                                    strLIZ3 = "视频";
                                }
                                textView.setText(strLIZ3);
                            } else if (attachmentType == AttachmentType.FILE) {
                                String strLIZ4 = ImChatStorageCleanSetting.LIZ(i2);
                                if (strLIZ4 == null) {
                                    strLIZ4 = "文件";
                                }
                                textView.setText(strLIZ4);
                            }
                            if (i2 == listMutableListOf.size() - 1 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.zpb)) != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, new ACListenerS0S0401000_2(i2, imageView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, anonymousClass0567, attachmentType, 3));
                            i2 = i3;
                            i = 8;
                        }
                    }
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    builder.content(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    builder.autoSwitchDayNight(true);
                    builder.useToneBg(true);
                    DuxBasicPanel duxBasicPanelBuild = builder.build();
                    anonymousClass0567.LIZLLL = duxBasicPanelBuild;
                    duxBasicPanelBuild.show(chatCleanStorageActivity2.getSupportFragmentManager(), "");
                }
            });
        }
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.spn);
        this.b = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager() { // from class: com.ss.android.ugc.aweme.im.business.cleanstoragepage.ChatCleanStorageActivity$initContentLayout$1$layoutManger$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollVertically() {
                    if (this.a.o) {
                        return false;
                    }
                    return super.canScrollVertically();
                }

                {
                    super(this.a);
                }
            });
            C05D1 c05d1 = new C05D1(new ALambdaS939S0100000_2(this, 43));
            this.c = c05d1;
            recyclerView.setAdapter(c05d1);
        }
        View viewFindViewById = findViewById(R.id._29p_res_0x7f0abdad);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 2474));
        }
        this.d = (DuxTextView) findViewById(R.id._1uc_res_0x7f0ab4f7);
        DuxTextView duxTextView = (DuxTextView) findViewById(R.id._15__res_0x7f0ab6d2);
        this.e = duxTextView;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.business.cleanstoragepage.ChatCleanStorageActivity$initContentLayout$3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ChatCleanStorageActivity$initContentLayout$3.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ChatCleanStorageActivity$initContentLayout$3 chatCleanStorageActivity$initContentLayout$3, View view) {
                    String simpleName;
                    C580650MjE c580650MjE;
                    ChatCleanStorageActivity chatCleanStorageActivity = chatCleanStorageActivity$initContentLayout$3.a;
                    if (!chatCleanStorageActivity.o && (c580650MjE = chatCleanStorageActivity.n) != null) {
                        ALambdaS939S0100000_2 aLambdaS939S0100000_2 = new ALambdaS939S0100000_2(chatCleanStorageActivity, 44);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        Task.callInBackground(new ACallableS45S0300000_2(c580650MjE, arrayList, arrayList2, 2)).continueWith(new AContinuationS181S0300000_2(arrayList, arrayList2, aLambdaS939S0100000_2, 1));
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(chatCleanStorageActivity$initContentLayout$3.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cleanstoragepage.ChatCleanStorageActivity$initContentLayout$3", "com_ss_android_ugc_aweme_im_business_cleanstoragepage_ChatCleanStorageActivity$initContentLayout$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        this.j = (ViewGroup) findViewById(R.id.wh7);
        this.l = (ViewGroup) findViewById(R.id.loading);
        this.k = (ViewGroup) findViewById(R.id.m_3_res_0x7f0a5953);
        ((LiveData) this.g.getValue()).observe(this, new AnonymousClass0568(new ALambdaS886S0100000_2(this, 232)));
        ((LiveData) this.h.getValue()).observe(this, new AnonymousClass0568(new ALambdaS886S0100000_2(this, 233)));
        IChatStorageService.LIZ.getClass();
        C580650MjE c580650MjELIZIZ = C1482405kR.LIZ().LIZIZ();
        if (!(c580650MjELIZIZ instanceof C580650MjE)) {
            c580650MjELIZIZ = null;
        }
        this.n = c580650MjELIZIZ;
        if (c580650MjELIZIZ == null) {
            this.n = new C580650MjE();
            long jCurrentTimeMillis = System.currentTimeMillis();
            C580650MjE c580650MjE = this.n;
            if (c580650MjE != null) {
                c580650MjE.LIZ(new ALambdaS31S0100100_2(jCurrentTimeMillis, this, 6), new ALambdaS79S0200100_2(jCurrentTimeMillis, this, bundle, 0));
                return;
            }
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.CLEAR_CHAT_STORAGE, "init data use cache", null);
        C580650MjE c580650MjE2 = this.n;
        if (c580650MjE2 == null) {
            return;
        }
        Task.callInBackground(new ACallableS390S0100000_2(c580650MjE2, 5)).continueWith(new AContinuationS296S0200000_2(new ALambdaS580S0200000_2(this, bundle, 3), c580650MjE2, 3), Task.UI_THREAD_EXECUTOR);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ChatCleanStorageActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void c4(String str, List list) {
        TextView textView;
        if (list.isEmpty()) {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                recyclerView.setVisibility(4);
            }
            if (Intrinsics.areEqual(str, "initData")) {
                ViewGroup viewGroup = this.k;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
            } else if (Intrinsics.areEqual(str, "cleanData")) {
                if (this.i.ordinal() == AttachmentType.ALL.ordinal()) {
                    ViewGroup viewGroup2 = this.j;
                    if (viewGroup2 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.v02)) != null) {
                        textView.setText("内容为空");
                    }
                    ViewGroup viewGroup3 = this.k;
                    if (viewGroup3 != null) {
                        viewGroup3.setVisibility(8);
                    }
                } else {
                    ViewGroup viewGroup4 = this.k;
                    if (viewGroup4 != null) {
                        viewGroup4.setVisibility(0);
                    }
                }
            }
            ViewGroup viewGroup5 = this.j;
            if (viewGroup5 != null) {
                viewGroup5.setVisibility(0);
                return;
            }
            return;
        }
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(0);
        }
        ViewGroup viewGroup6 = this.k;
        if (viewGroup6 != null) {
            viewGroup6.setVisibility(0);
        }
        ViewGroup viewGroup7 = this.j;
        if (viewGroup7 != null) {
            viewGroup7.setVisibility(8);
        }
        C05D1 c05d1 = this.c;
        if (c05d1 != null) {
            c05d1.setData(list);
        }
        C05D1 c05d12 = this.c;
        if (c05d12 != null) {
            AttachmentType type = this.i;
            Intrinsics.checkNotNullParameter(type, "type");
            c05d12.y = type;
        }
        C05D1 c05d13 = this.c;
        if (c05d13 == null) {
            return;
        }
        c05d13.notifyDataSetChanged();
    }

    public final void Y3(long j, long j2, List<C1433305cW> list, boolean z, boolean z2, Exception exc) {
        String str;
        String message;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (z) {
            if (this.i.ordinal() == AttachmentType.VIDEO.ordinal()) {
                str = UGCMonitor.TYPE_VIDEO;
            } else if (this.i.ordinal() == AttachmentType.IMAGE.ordinal()) {
                str = "pic";
            } else if (this.i.ordinal() == AttachmentType.FILE.ordinal()) {
                str = "file";
            } else {
                str = "pic_video_file";
            }
        } else {
            str = "chat_history";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("delete_type", str);
        c1849320y7D.LJIL(list.size(), "clean_conversation_cnt");
        c1849320y7D.LJI(Double.valueOf(j2 / 1048576.0d), "clean_size");
        c1849320y7D.LJIJJLI(System.currentTimeMillis() - j, "cost");
        if (z2) {
            c1849320y7D.LJIL(1, "success");
            c1849320y7D.LJIL(0, "error_code");
        } else {
            c1849320y7D.LJIL(0, "success");
            if (exc == null || (message = exc.getMessage()) == null) {
                message = "";
            }
            c1849320y7D.LJJIFFI("error_code", message);
        }
        C1866710yZG.LJFF("chat_clean_page_del", c1849320y7D.builder());
    }
}
