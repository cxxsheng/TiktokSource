package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import X.AbstractActivityC1297010jkO;
import X.C0FQE;
import X.C0LYA;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1320004zL;
import X.C1486205l3;
import X.C1723450uqC;
import X.C1727080uw3;
import X.C1754270vdu;
import X.C1846880y3H;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C547220LRl;
import X.C548790LXm;
import X.C548820LXp;
import X.C549800LaZ;
import X.C549840Lad;
import X.C552370Lei;
import X.C552920Lfb;
import X.C553350LgI;
import X.C560200LrL;
import X.InterfaceC559030LpS;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS50S0100000_13;
import Y.AConsumerS100S0100000_13;
import Y.AFunctionS446S0100000_13;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceExp;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeNetApi;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.BDUploadController;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme;
import com.ss.android.ugc.aweme.im.sdk.resource.ChatThemeBackUp;
import com.ss.android.ugc.aweme.im.sdk.resource.IMResourceManager;
import com.ss.android.ugc.aweme.im.sdk.resource.ResourceConfig;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.exview.ImAvatarImageView;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS138S1100000_13;
import kotlin.jvm.internal.ALambdaS64S1000000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ChatThemeSettingActivity extends AbstractActivityC1297010jkO {
    public static final /* synthetic */ int s = 0;
    public RecyclerView a;
    public C552370Lei b;
    public WrapLinearLayoutManager c;
    public View d;
    public RemoteImageView e;
    public DuxImageView f;
    public DuxTextView g;
    public DuxTextView h;
    public DuxTextView i;
    public DuxTextView j;
    public ViewGroup k;
    public ImAvatarImageView l;

    /* renamed from: m, reason: collision with root package name */
    public ImAvatarImageView f10525m;
    public String p;
    public String q;
    public boolean n = true;
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 446));
    public final C553350LgI r = new RecyclerView.ItemDecoration() { // from class: X.0LgI
        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            int iLJI = ZoomUtils.LJI(this.a, 12);
            outRect.left = iLJI;
            Intrinsics.checkNotNull(parent.getAdapter());
            if (childAdapterPosition == r0.getItemCount() - 1) {
                outRect.right = iLJI;
            }
        }
    };

    public final ChatThemeSettingViewModel a4() {
        return (ChatThemeSettingViewModel) this.o.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final ChatTheme Z3() {
        ChatTheme chatThemeLIZ = C548820LXp.LIZ(C0LYA.a, C1723450uqC.LIZ().LJII(this.p));
        if (chatThemeLIZ == null) {
            ChatTheme.Companion.getClass();
            chatThemeLIZ = ChatTheme.DEFAULT_THEME;
        }
        ChatTheme degradeTheme = chatThemeLIZ.getDegradeTheme();
        if (degradeTheme != null) {
            return degradeTheme;
        }
        return chatThemeLIZ;
    }

    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.chatthemesettingpge.cha67", "com_ss_android_ugc_aweme_im_business_chatthemesettingpge_ChatThemeSettingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.bu.chatthemesettingpge.cha67", "com_ss_android_ugc_aweme_im_business_chatthemesettingpge_ChatThemeSettingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.__res_0x7f060edd);
        immersionBarWith.statusBarDarkFont(!PlatformAbility.LIZIZ.getApplication().isNightMode());
        immersionBarWith.fitsSystemWindows(true);
        immersionBarWith.init();
    }

    public final void setWallpaperBt(View view) {
        this.d = view;
    }

    public final InterfaceC559030LpS Y3(String str) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", this.q);
        c1849320y7D.LJJIFFI("page", "topic_setting");
        c1849320y7D.LJJIFFI("action_type", str);
        ChatThemeSettingUtils.LIZIZ(c1849320y7D, this.p);
        return c1849320y7D;
    }

    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z;
        boolean z2;
        ChatThemeBackUp chatThemeBackUpLJJLIIIJLLLLLLLZ;
        List<ChatTheme> singleThemeList;
        ChatThemeBackUp chatThemeBackUpLJJLIIIJLLLLLLLZ2;
        String name = ChatThemeSettingActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        ((C1727080uw3) ViewModelProviders.of(this).get(C1727080uw3.class)).Zk1(new C549800LaZ(), C549800LaZ.class);
        C1727080uw3 c1727080uw3 = (C1727080uw3) ViewModelProviders.of(this).get(C1727080uw3.class);
        Object objYk1 = ((C1727080uw3) ViewModelProviders.of(this).get(C1727080uw3.class)).Yk1(C549800LaZ.class);
        if (objYk1 != null) {
            c1727080uw3.Zk1(new BatchUrlListUseCase((C549800LaZ) objYk1), BatchUrlListUseCase.class);
            C1727080uw3 c1727080uw32 = (C1727080uw3) ViewModelProviders.of(this).get(C1727080uw3.class);
            C0LYA c0lya = C0LYA.a;
            Intrinsics.checkNotNull(c0lya, "null cannot be cast to non-null type kotlin.Any");
            c1727080uw32.Zk1(c0lya, C0LYA.class);
            C1727080uw3 c1727080uw33 = (C1727080uw3) ViewModelProviders.of(this).get(C1727080uw3.class);
            C548790LXm c548790LXm = C548790LXm.LIZ;
            Intrinsics.checkNotNull(c548790LXm, "null cannot be cast to non-null type kotlin.Any");
            c1727080uw33.Zk1(c548790LXm, C548790LXm.class);
            ((C1727080uw3) ViewModelProviders.of(this).get(C1727080uw3.class)).Zk1(new FetchThemeUseCase(), FetchThemeUseCase.class);
            ((C1727080uw3) ViewModelProviders.of(this).get(C1727080uw3.class)).Zk1(new BDUploadController(), BDUploadController.class);
            C1727080uw3 c1727080uw34 = (C1727080uw3) ViewModelProviders.of(this).get(C1727080uw3.class);
            Object objYk12 = ((C1727080uw3) ViewModelProviders.of(this).get(C1727080uw3.class)).Yk1(BDUploadController.class);
            if (objYk12 != null) {
                c1727080uw34.Zk1(new UploadThemeBgUseCase((BDUploadController) objYk12), UploadThemeBgUseCase.class);
                ((C1727080uw3) ViewModelProviders.of(this).get(C1727080uw3.class)).Zk1(new C549840Lad(), C549840Lad.class);
                C1727080uw3 c1727080uw35 = (C1727080uw3) ViewModelProviders.of(this).get(C1727080uw3.class);
                Object objYk13 = ((C1727080uw3) ViewModelProviders.of(this).get(C1727080uw3.class)).Yk1(UploadThemeBgUseCase.class);
                if (objYk13 != null) {
                    UploadThemeBgUseCase uploadThemeBgUseCase = (UploadThemeBgUseCase) objYk13;
                    Object objYk14 = ((C1727080uw3) ViewModelProviders.of(this).get(C1727080uw3.class)).Yk1(BatchUrlListUseCase.class);
                    if (objYk14 != null) {
                        BatchUrlListUseCase batchUrlListUseCase = (BatchUrlListUseCase) objYk14;
                        Object objYk15 = ((C1727080uw3) ViewModelProviders.of(this).get(C1727080uw3.class)).Yk1(C549840Lad.class);
                        if (objYk15 != null) {
                            c1727080uw35.Zk1(new ChatThemeSettingViewModel(uploadThemeBgUseCase, batchUrlListUseCase, (C549840Lad) objYk15), ChatThemeSettingViewModel.class);
                            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, LayoutInflater.from(ZoomUtils.LJIILJJIL(this, C1846880y3H.LIZ)).inflate(R.layout.__res_0x7f0d1631, (ViewGroup) null));
                            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                            C1754270vdu.LIZ().LIZ().setupStatusBar(this);
                            C1486205l3.LIZ(this);
                            Intent intent = getIntent();
                            this.p = intent.getStringExtra("conversation_id");
                            this.q = intent.getStringExtra("enter_from");
                            if (TextUtils.isEmpty(this.p)) {
                                finish();
                                return;
                            }
                            this.k = (ViewGroup) findViewById(R.id.dgv);
                            this.f = (DuxImageView) findViewById(R.id.dgs);
                            findViewById(R.id.dgu);
                            this.d = findViewById(R.id.dgj);
                            this.e = (RemoteImageView) findViewById(R.id.dgq);
                            this.g = (DuxTextView) findViewById(R.id.dgl);
                            this.i = (DuxTextView) findViewById(R.id.dgp);
                            this.j = (DuxTextView) findViewById(R.id.dgo);
                            this.h = (DuxTextView) findViewById(R.id.dgw);
                            this.l = (ImAvatarImageView) findViewById(R.id.dgr);
                            this.f10525m = (ImAvatarImageView) findViewById(R.id.dgt);
                            this.a = (RecyclerView) findViewById(R.id.dgn);
                            View view = this.d;
                            if (view != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS50S0100000_13(this, 165));
                            }
                            View viewFindViewById = findViewById(R.id.dgk);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 2469));
                            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.p);
                            boolean z3 = false;
                            if (((C552920Lfb) IMChatThemeEntranceExp.LIZIZ.getValue()).LIZJ() && conversationLJII != null && conversationLJII.isSingleChat() && ChatThemeSettingUtils.LIZ(conversationLJII)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            this.n = z;
                            if (z) {
                                DuxTextView duxTextView = this.g;
                                if (duxTextView != null) {
                                    duxTextView.setText(getString(R.string.__res_0x7f111dca));
                                }
                            } else {
                                DuxTextView duxTextView2 = this.g;
                                if (duxTextView2 != null) {
                                    duxTextView2.setText(getString(R.string.__res_0x7f113bd1));
                                }
                            }
                            DuxTextView duxTextView3 = this.g;
                            if (duxTextView3 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView3, new ACListenerS50S0100000_13(this, 166));
                            }
                            ImFrescoHelper.LIZ(this.f10525m, IMUser.Companion.fromUser(C0FQE.LIZIZ()).getAvatarThumb(), "ChatThemeSetting");
                            if (conversationLJII != null) {
                                if (conversationLJII.isSingleChat()) {
                                    IMUser iMUserLJIJJLI = ConversationExtKt.LJIJJLI(conversationLJII, "ChatThemeSetting");
                                    if (iMUserLJIJJLI != null) {
                                        ImFrescoHelper.LIZ(this.l, iMUserLJIJJLI.getAvatarThumb(), "ChatThemeSetting");
                                    }
                                } else {
                                    ImAvatarImageView imAvatarImageView = this.l;
                                    if (imAvatarImageView != null) {
                                        imAvatarImageView.setActualImageResource(R.drawable.im_chat_theme_preview_default_avatar);
                                    }
                                }
                            }
                            this.c = new WrapLinearLayoutManager(this, 0);
                            C552370Lei c552370Lei = new C552370Lei(Z3().getKey(), new ALambdaS950S0100000_13(this, 57), new ALambdaS950S0100000_13(this, 58));
                            this.b = c552370Lei;
                            ChatThemeSettingViewModel viewModel = a4();
                            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                            c552370Lei.f = viewModel;
                            RecyclerView recyclerView = this.a;
                            if (recyclerView != null) {
                                recyclerView.setLayoutManager(this.c);
                            }
                            RecyclerView recyclerView2 = this.a;
                            if (recyclerView2 != null) {
                                recyclerView2.setAdapter(this.b);
                            }
                            RecyclerView recyclerView3 = this.a;
                            if (recyclerView3 != null) {
                                recyclerView3.addItemDecoration(this.r);
                            }
                            a4().d.observe(this, new C1320004zL(new ALambdaS897S0100000_13(this, 421)));
                            a4().e.observe(this, new C1320004zL(new ALambdaS897S0100000_13(this, 422)));
                            Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(this.p);
                            ChatTheme chatThemeZ3 = Z3();
                            d4(chatThemeZ3, true);
                            String key = chatThemeZ3.getKey();
                            if (key == null) {
                                key = "default";
                            }
                            ChatThemeSettingViewModel chatThemeSettingViewModelA4 = a4();
                            if (conversationLJII2 != null && conversationLJII2.isGroupChat()) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                ResourceConfig resourceConfig = IMResourceManager.LIZLLL;
                                if (resourceConfig != null && (chatThemeBackUpLJJLIIIJLLLLLLLZ2 = resourceConfig.LJJLIIIJLLLLLLLZ()) != null) {
                                    singleThemeList = chatThemeBackUpLJJLIIIJLLLLLLLZ2.getGroupThemeList();
                                    if (singleThemeList == null) {
                                    }
                                }
                                singleThemeList = CollectionsKt__CollectionsKt.emptyList();
                            } else {
                                ResourceConfig resourceConfig2 = IMResourceManager.LIZLLL;
                                if (resourceConfig2 != null && (chatThemeBackUpLJJLIIIJLLLLLLLZ = resourceConfig2.LJJLIIIJLLLLLLLZ()) != null) {
                                    singleThemeList = chatThemeBackUpLJJLIIIJLLLLLLLZ.getSingleThemeList();
                                    if (singleThemeList == null) {
                                    }
                                }
                                singleThemeList = CollectionsKt__CollectionsKt.emptyList();
                            }
                            ArrayList arrayList = new ArrayList();
                            for (ChatTheme chatTheme : singleThemeList) {
                                if (Intrinsics.areEqual(chatTheme.getKey(), chatThemeZ3.getKey())) {
                                    chatTheme.setCustomBg(chatThemeZ3.getCustomBg());
                                    arrayList.add(chatTheme);
                                    z3 = true;
                                } else {
                                    arrayList.add(chatTheme);
                                }
                            }
                            if (!z3) {
                                arrayList.add(chatThemeZ3);
                            }
                            chatThemeSettingViewModelA4.getClass();
                            chatThemeSettingViewModelA4.d.setValue(new C547220LRl(arrayList, key));
                            chatThemeSettingViewModelA4.cl1(key);
                            boolean zLIZ = C560200LrL.LIZ(this.p);
                            ChatThemeSettingViewModel chatThemeSettingViewModelA42 = a4();
                            String str = this.p;
                            if (str == null) {
                                str = "";
                            }
                            chatThemeSettingViewModelA42.getClass();
                            ChatThemeNetApi.LIZ.getClass();
                            ChatThemeNetApi.Companion.LIZ().fetchThemeList(str, zLIZ ? 1 : 0).subscribeOn(Schedulers.io()).map(new AFunctionS446S0100000_13(new ALambdaS64S1000000_13(key, 10), 19)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS138S1100000_13(chatThemeSettingViewModelA42, key, 22), 50), new AConsumerS100S0100000_13(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeSettingViewModel$fetchChatThemeListAndLocTheme$3
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("fetch fail: ");
                                    sb.append(th.getMessage());
                                    IMLog.i(StringBuilderCache.release(sb));
                                    return Unit.INSTANCE;
                                }
                            }, 50));
                            C1866710yZG.LJFF("chat_topic_setting", ((C1849320y7D) Y3("show")).builder());
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chatthemesettingpge.SetThemeUseCase");
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BatchUrlListUseCase");
                }
                throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chatthemesettingpge.UploadThemeBgUseCase");
            }
            throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.BDUploadController");
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chatthemesettingpge.FetchUrlListUseCase");
    }

    public final void X3(int i, View view) {
        Drawable background;
        Drawable drawableMutate;
        if (view != null && (background = view.getBackground()) != null && (drawableMutate = background.mutate()) != null) {
            drawableMutate.setTint(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, i));
            if (view != null) {
                view.setBackground(drawableMutate);
            }
        }
    }

    public final void c4(String str, String str2) {
        C1849320y7D c1849320y7D = (C1849320y7D) Y3("click");
        c1849320y7D.LJJIFFI("click_button", str);
        if (str2 != null) {
            c1849320y7D.LJJIFFI("topic_key", str2);
            c1849320y7D.LJIL(a4().getCurrentPosition() + 1, "topic_rank");
        }
        C1866710yZG.LJFF("chat_topic_setting", c1849320y7D.builder());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ChatThemeSettingActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d4(com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeSettingActivity.d4(com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme, boolean):void");
    }
}
