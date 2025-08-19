package com.ss.android.ugc.aweme.im.business.recovermsgpage;

import X.C05D0;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1320304zO;
import X.C1754270vdu;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C503370Jhs;
import X.C503690JiO;
import X.C539410Kyu;
import X.InterfaceC1512505pI;
import X.InterfaceC1847080y3b;
import X.InterfaceC559030LpS;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS49S0100000_12;
import Y.ACallableS24S0110000_12;
import Y.AContinuationS300S0200000_12;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.drawable.SpinnerProgressDrawable;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.abtest.IMRecoverMsgDeleteSetting;
import com.ss.android.ugc.aweme.im.business.recovermsgpage.ChatRecoverMsgActivity;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS40S0100100_12;
import kotlin.jvm.internal.ALambdaS82S0110000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS949S0100000_12;
import kotlin.jvm.internal.ALambdaS95S0100100_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public final class ChatRecoverMsgActivity extends AmeSSActivity {
    public ImTextTitleBar a;
    public RecyclerView b;
    public DuxTextView c;
    public DuxTextView d;
    public RelativeLayout e;
    public ConstraintLayout f;
    public ViewGroup g;
    public C503370Jhs h;
    public C05D0 i;
    public ConstraintLayout l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10553m;
    public boolean n;
    public boolean q;
    public DoubleColorBallAnimationView r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10554t;
    public long u;
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(550));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(549));
    public final Lazy o = LazyKt__LazyJVMKt.lazy((ChatRecoverMsgActivity$fakeProgressHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.im.business.recovermsgpage.ChatRecoverMsgActivity$fakeProgressHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ChatRecoverMsgActivity$fakeProgressHandler$2_invoke");
            return transmitHandler;
        }
    });
    public final long p = 500;
    public final C539410Kyu v = new JsEventSubscriber() { // from class: X.0Kyu
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            String string;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            if (Intrinsics.areEqual(jsEvent.getEventName(), "ucenter_verify_result")) {
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    string = params.getString("status");
                } else {
                    string = null;
                }
                IMModuleTag iMModuleTag = IMModuleTag.RECOVER_MSG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("status is ");
                sb.append(string);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (Intrinsics.areEqual(string, "close")) {
                    this.a.finish();
                }
            }
        }
    };

    public final MutableLiveData<Boolean> Y3() {
        return (MutableLiveData) this.k.getValue();
    }

    public final MutableLiveData<Boolean> Z3() {
        return (MutableLiveData) this.j.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        if (this.q) {
            return;
        }
        super.finish();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        IMLog2.LJIIJ(IMModuleTag.RECOVER_MSG, "onPause", null);
    }

    public final void a4() {
        this.q = false;
        ViewGroup viewGroup = this.g;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        QmiHandler.removeCallbacksAndMessages2((Handler) this.o.getValue(), null);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        EventCenter.unregisterJsEventSubscriber("ucenter_verify_result", this.v);
        C1754270vdu.LIZIZ().LLIZLLLIL();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        IMLog2.LJIIJ(IMModuleTag.RECOVER_MSG, "onResume", null);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.recovermsgpage.ChatRecoverMsgActivity", "com_ss_android_ugc_aweme_im_business_recovermsgpage_ChatRecoverMsgActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.bu.recovermsgpage.ChatRecoverMsgActivity", "com_ss_android_ugc_aweme_im_business_recovermsgpage_ChatRecoverMsgActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void initData() {
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.r;
        boolean z = false;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.setVisibility(0);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C503370Jhs c503370JhsLLD = C1754270vdu.LIZIZ().LLD();
        if (c503370JhsLLD instanceof C503370Jhs) {
            this.h = c503370JhsLLD;
        }
        C503370Jhs c503370Jhs = this.h;
        if (c503370Jhs != null) {
            List<C503690JiO> listEmptyList = c503370Jhs.LIZ;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            C503370Jhs c503370Jhs2 = this.h;
            if (c503370Jhs2 != null) {
                z = c503370Jhs2.LIZJ;
            }
            c4(jCurrentTimeMillis, listEmptyList, z);
            return;
        }
        C503370Jhs c503370Jhs3 = new C503370Jhs();
        this.h = c503370Jhs3;
        c503370Jhs3.LIZ(new ALambdaS843S0100000_12(this, 123), new ALambdaS40S0100100_12(this, jCurrentTimeMillis, 9), new ALambdaS95S0100100_12(this, jCurrentTimeMillis, 2));
    }

    public static void d4(String str) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_method", str);
        C1866710yZG.LJFF("im_recent_delete_chat_history_btn_click", c1849320y7D.builder());
    }

    public final void X3(final String str) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C503370Jhs c503370Jhs = this.h;
        if (c503370Jhs != null) {
            ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12(this, 122);
            Function2<List<? extends C503690JiO>, Boolean, Unit> function2 = new Function2<List<? extends C503690JiO>, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.recovermsgpage.ChatRecoverMsgActivity$doLoadMore$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends C503690JiO> list, Boolean bool) {
                    List<? extends C503690JiO> list2 = list;
                    boolean zBooleanValue = bool.booleanValue();
                    Intrinsics.checkNotNullParameter(list2, "list");
                    IMModuleTag iMModuleTag = IMModuleTag.RECOVER_MSG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("loadMore success ");
                    sb.append(list2.size());
                    sb.append(" hasMore ");
                    sb.append(zBooleanValue);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    this.this$0.s = zBooleanValue;
                    if (zBooleanValue && !list2.isEmpty()) {
                        C05D0 c05d0 = this.this$0.i;
                        if (c05d0 != null) {
                            c05d0.resetLoadMoreState();
                        }
                    } else {
                        C05D0 c05d02 = this.this$0.i;
                        if (c05d02 != null) {
                            c05d02.setShowFooter(false);
                        }
                    }
                    ChatRecoverMsgActivity chatRecoverMsgActivity = this.this$0;
                    long j = jCurrentTimeMillis;
                    chatRecoverMsgActivity.getClass();
                    ChatRecoverMsgActivity.j4(0, j, "loadMore", true);
                    this.this$0.l4(str, list2);
                    return Unit.INSTANCE;
                }
            };
            ALambdaS40S0100100_12 aLambdaS40S0100100_12 = new ALambdaS40S0100100_12(this, jCurrentTimeMillis, 7);
            IMModuleTag iMModuleTag = IMModuleTag.RECOVER_MSG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadMore cursor ");
            sb.append(c503370Jhs.LIZIZ);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            c503370Jhs.LIZIZ(aLambdaS843S0100000_12, c503370Jhs.LIZIZ, function2, aLambdaS40S0100100_12);
        }
    }

    public final void k4(boolean z) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIL(z ? 1 : 0, "success");
        c1849320y7D.LJIJJLI(System.currentTimeMillis() - this.u, "cost");
        C1866710yZG.LJFF("im_recent_del_page_first_frame", c1849320y7D.builder());
    }

    public final void n4(int i) {
        ImageView imageView;
        ImageView imageView2;
        ViewGroup viewGroup = this.g;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        ViewGroup viewGroup2 = this.g;
        TextView textView = null;
        if (viewGroup2 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.kif);
        } else {
            imageView = null;
        }
        ViewGroup viewGroup3 = this.g;
        if (viewGroup3 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.text);
        }
        ViewGroup viewGroup4 = this.g;
        if (viewGroup4 != null && (imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.iv_close)) != null) {
            imageView2.setVisibility(0);
        }
        if (textView != null) {
            textView.setText(getString(i));
        }
        final SpinnerProgressDrawable spinnerProgressDrawable = new SpinnerProgressDrawable();
        if (imageView != null) {
            imageView.setImageDrawable(spinnerProgressDrawable);
        }
        final TextView textView2 = (TextView) findViewById(R.id.xwy);
        final Ref.IntRef intRef = new Ref.IntRef();
        Runnable runnable = new Runnable() { // from class: X.0KFI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                Ref.IntRef intRef2 = intRef;
                int i2 = intRef2.element;
                if (i2 >= 0) {
                    if (i2 < 90) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        intRef2.element = i2 + 10;
                        ((Handler) this.o.getValue()).postDelayed(this, this.p);
                        spinnerProgressDrawable.setProgress(intRef.element);
                        TextView textView3 = textView2;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(intRef.element);
                        sb.append('%');
                        textView3.setText(StringBuilderCache.release(sb));
                        return;
                    }
                    if (90 > i2) {
                        return;
                    }
                    if (i2 < 99) {
                        intRef2.element = i2 + 1;
                        ((Handler) this.o.getValue()).postDelayed(this, this.p);
                        spinnerProgressDrawable.setProgress(intRef.element);
                        TextView textView4 = textView2;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(intRef.element);
                        sb2.append('%');
                        textView4.setText(StringBuilderCache.release(sb2));
                        return;
                    }
                    if (i2 != 99) {
                        return;
                    }
                    Handler handler = (Handler) this.o.getValue();
                    final ChatRecoverMsgActivity chatRecoverMsgActivity = this;
                    handler.postDelayed(new Runnable() { // from class: X.0KFH
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            chatRecoverMsgActivity.a4();
                        }
                    }, 120000L);
                }
            }
        };
        StringBuilder sb = StringBuilderCache.get();
        sb.append(intRef.element);
        sb.append('%');
        textView2.setText(StringBuilderCache.release(sb));
        ((Handler) this.o.getValue()).postDelayed(runnable, this.p);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.05D0, X.0kiK] */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ImageView imageView;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        String name = ChatRecoverMsgActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        this.u = System.currentTimeMillis();
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d170d);
        ImTextTitleBar imTextTitleBar = (ImTextTitleBar) findViewById(R.id.title_bar);
        this.a = imTextTitleBar;
        if (imTextTitleBar != null) {
            imTextTitleBar.setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: com.ss.android.ugc.aweme.im.business.recovermsgpage.ChatRecoverMsgActivity$initTitleBar$1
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
                public final void LIZ() {
                    boolean zBooleanValue;
                    ChatRecoverMsgActivity chatRecoverMsgActivity = this.LIZ;
                    if (!chatRecoverMsgActivity.n && !chatRecoverMsgActivity.f10553m && !chatRecoverMsgActivity.q) {
                        Boolean value = chatRecoverMsgActivity.Z3().getValue();
                        if (value != null) {
                            zBooleanValue = value.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        boolean z = !zBooleanValue;
                        if (z) {
                            this.LIZ.f10554t = true;
                            ChatRecoverMsgActivity.d4("click_select_all");
                        } else {
                            this.LIZ.f10554t = false;
                            ChatRecoverMsgActivity.d4("click_deselect_all");
                        }
                        ChatRecoverMsgActivity chatRecoverMsgActivity2 = this.LIZ;
                        C503370Jhs c503370Jhs = chatRecoverMsgActivity2.h;
                        if (c503370Jhs != null) {
                            Task.callInBackground(new ACallableS24S0110000_12(c503370Jhs, z, 0)).continueWith(new AContinuationS300S0200000_12(new ALambdaS82S0110000_12(chatRecoverMsgActivity2, z, 11), c503370Jhs, 3), Task.UI_THREAD_EXECUTOR);
                        }
                    }
                }
            });
        }
        ImTextTitleBar imTextTitleBar2 = this.a;
        if (imTextTitleBar2 != null) {
            String strLJ = IMRecoverMsgDeleteSetting.LIZ().LJ();
            if (strLJ == null) {
                strLJ = "";
            }
            imTextTitleBar2.setTitle(strLJ);
        }
        ImTextTitleBar imTextTitleBar3 = this.a;
        if (imTextTitleBar3 != null) {
            imTextTitleBar3.setRightText(R.string.__res_0x7f114931);
        }
        this.b = (RecyclerView) findViewById(R.id.spn);
        final ALambdaS949S0100000_12 aLambdaS949S0100000_12 = new ALambdaS949S0100000_12(this, 23);
        ?? r2 = new BaseAdapter<C503690JiO>(aLambdaS949S0100000_12) { // from class: X.05D0
            public final Function2<String, Boolean, Boolean> x;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aLambdaS949S0100000_12, "clickListener");
                this.x = aLambdaS949S0100000_12;
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
                Context context;
                if (viewGroup != null) {
                    context = viewGroup.getContext();
                } else {
                    context = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d170c, viewGroup, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C1247904ni(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.x);
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                C503690JiO item = (C503690JiO) this.mItems.get(i);
                if (viewHolder instanceof C1247904ni) {
                    C1247904ni c1247904ni = (C1247904ni) viewHolder;
                    Intrinsics.checkNotNull(item);
                    c1247904ni.getClass();
                    Intrinsics.checkNotNullParameter(item, "item");
                    ImageView imageView2 = c1247904ni.b;
                    if (imageView2 != null) {
                        imageView2.setSelected(item.LJFF);
                    }
                    c1247904ni.e = item.LIZ;
                    if (item.LJIIJ >= 99) {
                        DuxTextView duxTextView = c1247904ni.f;
                        if (duxTextView != null) {
                            duxTextView.setText("99+ 条消息");
                        }
                    } else {
                        DuxTextView duxTextView2 = c1247904ni.f;
                        if (duxTextView2 != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(item.LJIIJ);
                            sb.append(" 条消息");
                            duxTextView2.setText(StringBuilderCache.release(sb));
                        }
                    }
                    DuxTextView duxTextView3 = c1247904ni.g;
                    if (duxTextView3 != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(item.LJIIJJI);
                        sb2.append(" 天");
                        duxTextView3.setText(StringBuilderCache.release(sb2));
                    }
                    if (i == 0) {
                        TextView textView2 = c1247904ni.h;
                        if (textView2 != null) {
                            textView2.setVisibility(0);
                        }
                        TextView textView3 = c1247904ni.h;
                        if (textView3 != null) {
                            String strLJII = IMRecoverMsgDeleteSetting.LIZ().LJII();
                            if (strLJII == null) {
                                strLJII = "";
                            }
                            textView3.setText(strLJII);
                        }
                    } else {
                        TextView textView4 = c1247904ni.h;
                        if (textView4 != null) {
                            textView4.setVisibility(8);
                        }
                    }
                    C1725900uu9.LIZ(item, i, c1247904ni.c, c1247904ni.d);
                }
            }
        };
        this.i = r2;
        r2.o = new InterfaceC1512505pI() { // from class: X.0Kyt
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                C05D0 c05d0 = this.a.i;
                if (c05d0 != null) {
                    c05d0.showLoadMoreLoading();
                }
                this.a.X3("uiLoadMore");
            }
        };
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager() { // from class: com.ss.android.ugc.aweme.im.business.recovermsgpage.ChatRecoverMsgActivity$initContent$layoutManger$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollVertically() {
                if (this.a.q) {
                    return false;
                }
                return super.canScrollVertically();
            }

            {
                super(this.a);
            }
        };
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.i);
        }
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.wh7);
        this.e = relativeLayout;
        if (relativeLayout != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout, R.id.j1w)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        RelativeLayout relativeLayout2 = this.e;
        if (relativeLayout2 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout2, R.id.v02)) != null) {
            textView.setText("暂无聊天记录");
        }
        RelativeLayout relativeLayout3 = this.e;
        if (relativeLayout3 != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout3, R.id.iv_empty)) != null) {
            imageView.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.__res_0x7f083487));
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R.id.wh8);
        this.f = constraintLayout;
        if (constraintLayout != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.bl9)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2518));
        }
        this.g = (ViewGroup) findViewById(R.id.loading);
        this.l = (ConstraintLayout) findViewById(R.id.cj5);
        DuxTextView duxTextView = (DuxTextView) findViewById(R.id._136_res_0x7f0ab67d);
        this.c = duxTextView;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS49S0100000_12(this, 32));
        }
        DuxTextView duxTextView2 = (DuxTextView) findViewById(R.id._24q_res_0x7f0abce2);
        this.d = duxTextView2;
        if (duxTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS49S0100000_12(this, 33));
        }
        this.r = (DoubleColorBallAnimationView) findViewById(R.id.loading_view);
        initData();
        Z3().observe(this, new C1320304zO(new ALambdaS896S0100000_12(this, 393)));
        Y3().observe(this, new C1320304zO(new ALambdaS896S0100000_12(this, 394)));
        EventCenter.registerJsEventSubscriber("ucenter_verify_result", this.v);
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", "message_setting");
        C1866710yZG.LJFF("im_recent_delete_chat_history_page_show", c1849320y7D.builder());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ChatRecoverMsgActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void l4(String str, List list) {
        IMModuleTag iMModuleTag = IMModuleTag.RECOVER_MSG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshData ");
        sb.append(list.size());
        sb.append(" from ");
        sb.append(str);
        sb.append(' ');
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        ConstraintLayout constraintLayout = this.f;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        boolean zIsEmpty = list.isEmpty();
        this.f10553m = zIsEmpty;
        if (zIsEmpty) {
            C05D0 c05d0 = this.i;
            if (c05d0 != null) {
                c05d0.setData(CollectionsKt__CollectionsKt.emptyList());
            }
            RelativeLayout relativeLayout = this.e;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                recyclerView.setVisibility(4);
            }
            if ((Intrinsics.areEqual(str, "doDelete") || Intrinsics.areEqual(str, "doRecovery")) && this.s) {
                this.f10554t = false;
                X3("refreshDataWhenSelectedAll");
                return;
            }
            return;
        }
        RelativeLayout relativeLayout2 = this.e;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(0);
        }
        C05D0 c05d02 = this.i;
        if (c05d02 != null) {
            c05d02.setData(list);
        }
        if (!Intrinsics.areEqual(str, "refreshDataWhenSelectedAll")) {
            return;
        }
        MutableLiveData<Boolean> mutableLiveDataZ3 = Z3();
        Boolean bool = Boolean.FALSE;
        mutableLiveDataZ3.setValue(bool);
        Y3().setValue(bool);
    }

    public final void c4(long j, List<C503690JiO> list, boolean z) {
        this.s = z;
        this.n = false;
        l4("initData", list);
        if (!z) {
            C05D0 c05d0 = this.i;
            if (c05d0 != null) {
                c05d0.setShowFooter(true);
            }
            C05D0 c05d02 = this.i;
            if (c05d02 != null) {
                c05d02.LLLLLLLLLL();
            }
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.r;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.setVisibility(8);
        }
        j4(0, j, "init", true);
        k4(true);
    }

    public static void h4(int i, int i2, long j, String str) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_method", str);
        c1849320y7D.LJIL(i, "conversation_cnt");
        c1849320y7D.LJIJJLI(j, "cost_duration");
        c1849320y7D.LJIL(i2, "error_code");
        C1866710yZG.LJFF("im_recent_delete_chat_history_confirm_click", c1849320y7D.builder());
    }

    public static void j4(int i, long j, String str, boolean z) {
        int i2;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJIL(i2, "success");
        c1849320y7D.LJIJJLI(System.currentTimeMillis() - j, "cost");
        c1849320y7D.LJIL(i, "error_code");
        c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, str);
        C1866710yZG.LJFF("im_recent_del_page_fetch", c1849320y7D.builder());
    }
}
