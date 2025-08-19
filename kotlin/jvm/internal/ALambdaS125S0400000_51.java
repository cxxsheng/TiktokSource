package kotlin.jvm.internal;

import X.AbstractC2354141Gyn;
import X.C1HBJ;
import X.C2334011GHs;
import X.C2336451GRc;
import X.C2353941GyT;
import X.C2353961GyV;
import X.C2354121Gyl;
import X.C2354131Gym;
import X.C440100H7l;
import X.InterfaceC2336431GRa;
import X.InterfaceC2336441GRb;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.os.Debug;
import android.os.Process;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.iron.category.CategoryRecyclerView;
import com.bytedance.android.livesdk.livecommerce.iron.ui.tab.CategoryExpandView;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.chain.CancelEvent;
import com.bytedance.bdp.appbase.chain.FlatChain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.LinkChain;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.life_service.LifeServiceImRoute;
import com.ss.android.ugc.aweme.life_service.im.ILifeServiceImService;
import com.ss.android.ugc.aweme.miniapp_api.model.game.GetSocialGameListCallback;
import com.ss.android.ugc.aweme.miniapp_api.model.game.SocialGameSourceType;
import com.ss.android.ugc.aweme.miniapp_api.services.LazyMiniAppService;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes48.dex */
public class ALambdaS125S0400000_51 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS125S0400000_51 aLambdaS125S0400000_51, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((CategoryExpandView) aLambdaS125S0400000_51.l3).E1((CategoryRecyclerView) aLambdaS125S0400000_51.l0, (FrameLayout) aLambdaS125S0400000_51.l1, (RelativeLayout) aLambdaS125S0400000_51.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS125S0400000_51 aLambdaS125S0400000_51, Object obj) {
        ((LazyMiniAppService) aLambdaS125S0400000_51.l3).getService().getGameList((SocialGameSourceType) aLambdaS125S0400000_51.l2, (GetSocialGameListCallback) aLambdaS125S0400000_51.l0, (Map) aLambdaS125S0400000_51.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS125S0400000_51 aLambdaS125S0400000_51, Object obj) {
        Flow child = (Flow) obj;
        Intrinsics.checkNotNullParameter(child, "child");
        child.LIZIZ = Integer.valueOf(((Flow) aLambdaS125S0400000_51.l0).LIZ);
        child.setStartTraceLines(0);
        ((Flow) aLambdaS125S0400000_51.l0).LIZ(child);
        child.put(((FlatChain) aLambdaS125S0400000_51.l3).LJIIL, (C2334011GHs) aLambdaS125S0400000_51.l1);
        Map<String, ? extends Object> map = (Map) aLambdaS125S0400000_51.l2;
        if (map != null) {
            child.putAll(map);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS125S0400000_51 aLambdaS125S0400000_51, Object obj) {
        C2354121Gyl it = (C2354121Gyl) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS125S0400000_51.l1;
        if (!booleanRef.element) {
            if (!it.LIZ) {
                booleanRef.element = true;
                AbstractC2354141Gyn<Input, Output> abstractC2354141Gyn = ((C2353961GyV) aLambdaS125S0400000_51.l3).LIZIZ;
                if (abstractC2354141Gyn == 0) {
                    Function1 function1 = (Function1) aLambdaS125S0400000_51.l2;
                    C2354121Gyl c2354121Gyl = new C2354121Gyl();
                    C2353961GyV c2353961GyV = (C2353961GyV) aLambdaS125S0400000_51.l3;
                    c2354121Gyl.LIZ = false;
                    c2354121Gyl.LIZLLL = "LivePhotoMediaDownloadProcess picProcessChain failed";
                    c2354121Gyl.LIZJ = -8;
                    c2354121Gyl.LIZIZ = c2353961GyV.LIZ;
                    function1.invoke(c2354121Gyl);
                } else {
                    abstractC2354141Gyn.LIZ((C2353941GyT) aLambdaS125S0400000_51.l0, (Function1) aLambdaS125S0400000_51.l2);
                }
            } else {
                C2353941GyT c2353941GyT = (C2353941GyT) aLambdaS125S0400000_51.l0;
                c2353941GyT.LJII = it.LJFF;
                ((C2353961GyV) aLambdaS125S0400000_51.l3).LIZIZ(c2353941GyT, (Function1) aLambdaS125S0400000_51.l2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS125S0400000_51 aLambdaS125S0400000_51, Object obj) {
        C2354131Gym it = (C2354131Gym) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS125S0400000_51.l1;
        if (!booleanRef.element) {
            if (!it.LIZ) {
                booleanRef.element = true;
                AbstractC2354141Gyn<Input, Output> abstractC2354141Gyn = ((C2353961GyV) aLambdaS125S0400000_51.l3).LIZIZ;
                if (abstractC2354141Gyn == 0) {
                    Function1 function1 = (Function1) aLambdaS125S0400000_51.l2;
                    C2354121Gyl c2354121Gyl = new C2354121Gyl();
                    C2353961GyV c2353961GyV = (C2353961GyV) aLambdaS125S0400000_51.l3;
                    c2354121Gyl.LIZ = false;
                    c2354121Gyl.LIZLLL = "LivePhotoMediaDownloadProcess picProcessChain failed";
                    c2354121Gyl.LIZJ = -8;
                    c2354121Gyl.LIZIZ = c2353961GyV.LIZ;
                    function1.invoke(c2354121Gyl);
                } else {
                    abstractC2354141Gyn.LIZ((C2353941GyT) aLambdaS125S0400000_51.l0, (Function1) aLambdaS125S0400000_51.l2);
                }
            } else {
                C2353941GyT c2353941GyT = (C2353941GyT) aLambdaS125S0400000_51.l0;
                c2353941GyT.LJIIIIZZ = it.LJFF;
                ((C2353961GyV) aLambdaS125S0400000_51.l3).LIZIZ(c2353941GyT, (Function1) aLambdaS125S0400000_51.l2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, com.bytedance.bdp.appbase.base.bdptask.BdpTask$Stage, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS125S0400000_51 aLambdaS125S0400000_51, Object obj) throws Throwable {
        Flow flow;
        LinkChain<?, ?> linkChain;
        ?? stage = (BdpTask.Stage) obj;
        Intrinsics.checkNotNullParameter(stage, "stage");
        if (stage == BdpTask.Stage.CANCEL) {
            Flow flow2 = (Flow) aLambdaS125S0400000_51.l0;
            int i = ((Ref.IntRef) aLambdaS125S0400000_51.l3).element;
            synchronized (flow2.LJI) {
                flow2.LJI.remove(Integer.valueOf(i));
            }
            ((Flow) aLambdaS125S0400000_51.l0).cancel();
            if (((BdpTask.Stage) ((Ref.ObjectRef) aLambdaS125S0400000_51.l1).element).compareTo(BdpTask.Stage.EXECUTE) < 0 && (linkChain = (flow = (Flow) aLambdaS125S0400000_51.l0).LJIIIZ) != null) {
                flow.LJIIZILJ = null;
                flow.LJ = new C1HBJ(new CancelEvent("Send cancel exception"), "");
                LinkChain<?, ?> linkChainLIZJ = linkChain.LIZJ(flow, linkChain);
                if (linkChainLIZJ != null) {
                    linkChainLIZJ.LIZIZ(flow);
                }
            }
        } else if (stage == BdpTask.Stage.FINISH) {
            ((Flow) aLambdaS125S0400000_51.l0).LJI(((Ref.IntRef) aLambdaS125S0400000_51.l3).element);
        }
        ((Ref.ObjectRef) aLambdaS125S0400000_51.l1).element = stage;
        Function1 function1 = (Function1) aLambdaS125S0400000_51.l2;
        if (function1 != null) {
            function1.invoke(stage);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS125S0400000_51 aLambdaS125S0400000_51, Object obj) {
        float f;
        float f2;
        Float fValueOf;
        Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver;
        float fFloatValue = ((Number) obj).floatValue();
        Activity ownerActivity = ((IBDXBridgeContext) aLambdaS125S0400000_51.l0).getOwnerActivity();
        if (ownerActivity != null) {
            CompletionBlock completionBlock = (CompletionBlock) aLambdaS125S0400000_51.l1;
            C440100H7l c440100H7l = (C440100H7l) aLambdaS125S0400000_51.l3;
            InterfaceC2336441GRb interfaceC2336441GRb = (InterfaceC2336441GRb) aLambdaS125S0400000_51.l2;
            IBDXBridgeContext iBDXBridgeContext = (IBDXBridgeContext) aLambdaS125S0400000_51.l0;
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC2336431GRa.class));
            InterfaceC2336431GRa interfaceC2336431GRa = (InterfaceC2336431GRa) xBaseModelCreateXModel;
            c440100H7l.getClass();
            Object systemService = ownerActivity.getSystemService("activity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            ActivityManager activityManager = (ActivityManager) systemService;
            C2336451GRc c2336451GRc = new C2336451GRc();
            activityManager.getMemoryInfo(new ActivityManager.MemoryInfo());
            Boolean memory_all = interfaceC2336441GRb.getMemory_all();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(memory_all, bool)) {
                f = r13.totalMem / 1048576.0f;
            } else {
                f = -2.0f;
            }
            c2336451GRc.LIZ = f;
            if (Intrinsics.areEqual(interfaceC2336441GRb.getMemory_rest(), bool)) {
                f2 = r13.availMem / 1048576.0f;
            } else {
                f2 = -2.0f;
            }
            c2336451GRc.LIZJ = f2;
            float intExtra = -1.0f;
            if (Intrinsics.areEqual(interfaceC2336441GRb.getMemory_use(), bool)) {
                Debug.MemoryInfo[] processMemoryInfo = activityManager.getProcessMemoryInfo(new int[]{Process.myPid()});
                Intrinsics.checkNotNullExpressionValue(processMemoryInfo, "activityManager.getProce…ArrayOf(Process.myPid()))");
                if (processMemoryInfo.length == 0) {
                    c2336451GRc.LIZIZ = -1.0f;
                } else {
                    c2336451GRc.LIZIZ = processMemoryInfo[0].getTotalPss() / 1024.0f;
                }
            } else {
                c2336451GRc.LIZIZ = -2.0f;
            }
            if (Intrinsics.areEqual(interfaceC2336441GRb.getMemory_limit(), bool)) {
                c2336451GRc.LIZLLL = activityManager.getLargeMemoryClass();
            } else {
                c2336451GRc.LIZLLL = -2.0f;
            }
            interfaceC2336431GRa.setMemory_all(Float.valueOf(c2336451GRc.LIZ));
            interfaceC2336431GRa.setMemory_use(Float.valueOf(c2336451GRc.LIZIZ));
            interfaceC2336431GRa.setMemory_rest(Float.valueOf(c2336451GRc.LIZJ));
            interfaceC2336431GRa.setMemory_limit(Float.valueOf(c2336451GRc.LIZLLL));
            interfaceC2336431GRa.setCpu_usage(Float.valueOf(fFloatValue));
            if (Intrinsics.areEqual(interfaceC2336441GRb.getTemperature(), bool)) {
                Activity ownerActivity2 = iBDXBridgeContext.getOwnerActivity();
                if (ownerActivity2 != null && (intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(ownerActivity2, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"))) != null) {
                    intExtra = intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("temperature", 0) / 10.0f;
                }
                fValueOf = Float.valueOf(intExtra);
            } else {
                fValueOf = Float.valueOf(-2.0f);
            }
            interfaceC2336431GRa.setTemperature(fValueOf);
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS125S0400000_51 aLambdaS125S0400000_51, Object obj) {
        final Intent intentOpenLsGroupChatRoomByScheme;
        String[] strArr;
        ILifeServiceImService it = (ILifeServiceImService) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getDepend() == null) {
            it.setDepend(((LifeServiceImRoute) aLambdaS125S0400000_51.l3).getDepend());
        }
        Object serializable = null;
        if (StringsKt__StringsJVMKt.equals$default(((Uri) aLambdaS125S0400000_51.l2).getPath(), "/poi/customer_message_detail", false, 2, null)) {
            Context context = (Context) aLambdaS125S0400000_51.l0;
            Uri uri = (Uri) aLambdaS125S0400000_51.l2;
            Intrinsics.checkNotNull(uri);
            intentOpenLsGroupChatRoomByScheme = it.openLsChatRoomByScheme(context, uri);
        } else if (StringsKt__StringsJVMKt.equals$default(((Uri) aLambdaS125S0400000_51.l2).getPath(), "/poi/customer_message_list", false, 2, null)) {
            Context context2 = (Context) aLambdaS125S0400000_51.l0;
            Uri uri2 = (Uri) aLambdaS125S0400000_51.l2;
            Intrinsics.checkNotNull(uri2);
            intentOpenLsGroupChatRoomByScheme = it.openLsChatListByScheme(context2, uri2);
        } else if (StringsKt__StringsJVMKt.equals$default(((Uri) aLambdaS125S0400000_51.l2).getPath(), "/poi/customer_message_detail_image_preview", false, 2, null)) {
            Bundle bundle = (Bundle) aLambdaS125S0400000_51.l1;
            if (bundle != null) {
                serializable = bundle.getSerializable("URL_LIST");
            }
            if (!(serializable instanceof String[]) || (strArr = (String[]) serializable) == null) {
                strArr = new String[0];
            }
            intentOpenLsGroupChatRoomByScheme = it.openLsChatRoomImagePreviewBySchema((Context) aLambdaS125S0400000_51.l0, strArr);
        } else if (StringsKt__StringsJVMKt.equals$default(((Uri) aLambdaS125S0400000_51.l2).getPath(), "/poi/customer_message_detail_report", false, 2, null)) {
            Context context3 = (Context) aLambdaS125S0400000_51.l0;
            Uri uri3 = (Uri) aLambdaS125S0400000_51.l2;
            Intrinsics.checkNotNull(uri3);
            intentOpenLsGroupChatRoomByScheme = it.openLsChatRoomReportBySchema(context3, uri3);
        } else {
            if (StringsKt__StringsJVMKt.equals$default(((Uri) aLambdaS125S0400000_51.l2).getPath(), "/poi/collaborate_message_detail", false, 2, null)) {
                Context context4 = (Context) aLambdaS125S0400000_51.l0;
                Uri uri4 = (Uri) aLambdaS125S0400000_51.l2;
                Intrinsics.checkNotNull(uri4);
                intentOpenLsGroupChatRoomByScheme = it.openLsGroupChatRoomByScheme(context4, uri4);
            }
            return Unit.INSTANCE;
        }
        if (intentOpenLsGroupChatRoomByScheme != null) {
            if (!AccountProxyService.get().userService().isLogin()) {
                Activity activity = ViewUtils.getActivity((Context) aLambdaS125S0400000_51.l0);
                ILoginService iLoginServiceLoginService = AccountProxyService.get().loginService();
                IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
                loginParamBuilder.setActivity(activity);
                final Context context5 = (Context) aLambdaS125S0400000_51.l0;
                loginParamBuilder.setOnLoginAndLogoutResult(new IAccountService.OnLoginAndLogoutResult() { // from class: X.1HMI
                    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
                    public final void onResult(int i, int i2, Object obj2) {
                        if (i2 != 1) {
                            return;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context5, intentOpenLsGroupChatRoomByScheme);
                    }
                });
                iLoginServiceLoginService.showLoginAndRegisterView(loginParamBuilder.build());
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Context) aLambdaS125S0400000_51.l0, intentOpenLsGroupChatRoomByScheme);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS125S0400000_51(Flow flow, Flow flow2, FlatChain<? super T, R> flatChain, C2334011GHs<T> c2334011GHs, Map<String, ? extends Object> map) {
        super(1);
        this.$t = map;
        this.l0 = flow;
        this.l3 = flow2;
        this.l1 = flatChain;
        this.l2 = c2334011GHs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS125S0400000_51(Flow flow, Flow flow2, Ref.IntRef intRef, Ref.ObjectRef<BdpTask.Stage> objectRef, Function1<? super BdpTask.Stage, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = flow;
        this.l3 = flow2;
        this.l1 = intRef;
        this.l2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS125S0400000_51(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, C2353961GyV c2353961GyV, Function1<? super C2354121Gyl, Unit> function1, C2353941GyT c2353941GyT) {
        super(1);
        this.$t = c2353941GyT;
        this.l1 = booleanRef;
        this.l3 = booleanRef2;
        this.l2 = c2353961GyV;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS125S0400000_51(CategoryExpandView categoryExpandView, CategoryRecyclerView categoryRecyclerView, FrameLayout frameLayout, RelativeLayout relativeLayout, int i) {
        super(1);
        this.$t = i;
        this.l3 = categoryExpandView;
        this.l0 = categoryRecyclerView;
        this.l1 = frameLayout;
        this.l2 = relativeLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS125S0400000_51(IBDXBridgeContext iBDXBridgeContext, IBDXBridgeContext iBDXBridgeContext2, CompletionBlock<InterfaceC2336431GRa> completionBlock, C440100H7l c440100H7l, InterfaceC2336441GRb interfaceC2336441GRb) {
        super(1);
        this.$t = interfaceC2336441GRb;
        this.l0 = iBDXBridgeContext;
        this.l1 = iBDXBridgeContext2;
        this.l3 = completionBlock;
        this.l2 = c440100H7l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS125S0400000_51(LazyMiniAppService lazyMiniAppService, LazyMiniAppService lazyMiniAppService2, SocialGameSourceType socialGameSourceType, GetSocialGameListCallback getSocialGameListCallback, Map<String, Object> map) {
        super(1);
        this.$t = map;
        this.l3 = lazyMiniAppService;
        this.l2 = lazyMiniAppService2;
        this.l0 = socialGameSourceType;
        this.l1 = getSocialGameListCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS125S0400000_51(LifeServiceImRoute lifeServiceImRoute, Uri uri, Context context, Bundle bundle, int i) {
        super(1);
        this.$t = i;
        this.l3 = lifeServiceImRoute;
        this.l2 = uri;
        this.l0 = context;
        this.l1 = bundle;
    }
}
