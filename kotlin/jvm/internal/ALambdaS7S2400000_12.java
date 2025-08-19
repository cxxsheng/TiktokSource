package kotlin.jvm.internal;

import X.C0L0B;
import X.C1280360jJX;
import X.C1402420mUP;
import X.C1402430mUQ;
import X.C1404970mYW;
import X.C1405530mZQ;
import X.InterfaceC497750JXe;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.SurfaceView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.MomentPageEnterParamsBuilder;
import com.ss.android.ugc.aweme.closefriends.moment.interceptor.MomentMemoryInterceptor$generateMemory$1$1$1;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentMemoryManager;
import com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesLaunchServiceImpl;
import com.ss.android.ugc.aweme.search.service.SearchVideoEditorImpl;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IComposerToolsService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.PassDataType;
import com.ss.android.ugc.aweme.services.composer.flow.result.LocalLifePoinInfoResult;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IStartEditPageCallback;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Mob;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallbackDsl;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.ugc.aweme.creation.BizData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ALambdaS7S2400000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS7S2400000_12 aLambdaS7S2400000_12, Object obj) {
        PublishCallbackDsl publishCallback = (PublishCallbackDsl) obj;
        Intrinsics.checkNotNullParameter(publishCallback, "$this$publishCallback");
        publishCallback.onFinishAction(new ALambdaS19S2400000_12((IComposerService) aLambdaS7S2400000_12.l3, (IComposerService) aLambdaS7S2400000_12.s0, (String) aLambdaS7S2400000_12.l4, (Ref.ObjectRef<IComposerToolsService.ICreativeToast>) aLambdaS7S2400000_12.l5, (SearchVideoEditorImpl) aLambdaS7S2400000_12.l2, (Activity) aLambdaS7S2400000_12.s1, (String) 1));
        publishCallback.onStartAction(new ALambdaS485S0200000_12((Ref.ObjectRef) aLambdaS7S2400000_12.l4, (Ref.ObjectRef<IComposerToolsService.ICreativeToast>) aLambdaS7S2400000_12.l2, (Activity) 265));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS7S2400000_12 aLambdaS7S2400000_12, Object obj) {
        PublishCallbackDsl publishCallback = (PublishCallbackDsl) obj;
        Intrinsics.checkNotNullParameter(publishCallback, "$this$publishCallback");
        publishCallback.onFinishAction(new ALambdaS19S2400000_12((IComposerService) aLambdaS7S2400000_12.l3, (IComposerService) aLambdaS7S2400000_12.s0, (String) aLambdaS7S2400000_12.l4, (Ref.ObjectRef<IComposerToolsService.ICreativeToast>) aLambdaS7S2400000_12.l5, (SearchVideoEditorImpl) aLambdaS7S2400000_12.l2, (Activity) aLambdaS7S2400000_12.s1, (String) 2));
        publishCallback.onStartAction(new ALambdaS485S0200000_12((Ref.ObjectRef) aLambdaS7S2400000_12.l4, (Ref.ObjectRef<IComposerToolsService.ICreativeToast>) aLambdaS7S2400000_12.l2, (Activity) 266));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS7S2400000_12 aLambdaS7S2400000_12, Object obj) {
        final IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        Activity activity = (Activity) aLambdaS7S2400000_12.l2;
        final Fragment fragment = (Fragment) aLambdaS7S2400000_12.l4;
        final String str = aLambdaS7S2400000_12.s1;
        final SurfaceView surfaceView = (SurfaceView) aLambdaS7S2400000_12.l5;
        final String str2 = aLambdaS7S2400000_12.s0;
        final InterfaceC497750JXe interfaceC497750JXe = (InterfaceC497750JXe) aLambdaS7S2400000_12.l3;
        execute.asyncService(activity, "RecognizeSense", new IExternalService.ServiceLoadCallback() { // from class: X.0JcH
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                try {
                    execute.imService().preloadAvEnv();
                    service.uiService().storyService().startInteractWithEffect(fragment, str, surfaceView, str2, interfaceC497750JXe);
                } catch (AbstractMethodError e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.ToolsServiceHelper$startInteractWithEffect$1$1", "olo", "java/lang/AbstractMethodError", ProfileManager.VERSION);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS7S2400000_12 aLambdaS7S2400000_12, Object obj) {
        HashMap map;
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay(aLambdaS7S2400000_12.s1);
        bizData.setEnterFrom(aLambdaS7S2400000_12.s0);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj2 = aLambdaS7S2400000_12.l2;
        Object obj3 = aLambdaS7S2400000_12.l3;
        Object obj4 = aLambdaS7S2400000_12.l5;
        PassDataType passDataType = PassDataType.LOCAL_LIFE;
        LocalLifePoinInfoResult localLifePoinInfoResult = new LocalLifePoinInfoResult();
        String strEncode = Uri.encode(GsonProtectorUtils.toJson(GsonUtil.getGson(), obj2));
        String strEncode2 = Uri.encode(GsonProtectorUtils.toJson(GsonUtil.getGson(), obj3));
        String strEncode3 = Uri.encode(GsonProtectorUtils.toJson(GsonUtil.getGson(), obj4));
        localLifePoinInfoResult.setPoiInfo(strEncode);
        localLifePoinInfoResult.setProductInfo(strEncode2);
        localLifePoinInfoResult.setTrackInfo(strEncode3);
        linkedHashMap.put(passDataType, localLifePoinInfoResult);
        bizData.setComposerPassData(linkedHashMap);
        Object obj5 = aLambdaS7S2400000_12.l4;
        if ((obj5 instanceof HashMap) && (map = (HashMap) obj5) != null) {
            bizData.setCreateAwemeParams(map);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S2400000_12 aLambdaS7S2400000_12, Object obj) {
        C1405530mZQ c1405530mZQ = (C1405530mZQ) obj;
        List<? extends C1402430mUQ> listLIZIZ = C1402420mUP.LIZIZ(c1405530mZQ.LIZ());
        int size = ((MomentMemoryManager) aLambdaS7S2400000_12.l4).LIZ(listLIZIZ).size();
        if (c1405530mZQ.LJFF() != 0 || size == 0) {
            C0L0B c0l0b = (C0L0B) aLambdaS7S2400000_12.l5;
            Context context = (Context) aLambdaS7S2400000_12.l3;
            String str = aLambdaS7S2400000_12.s1;
            c0l0b.getClass();
            C1404970mYW.LIZIZ(context, new MomentPageEnterParamsBuilder(new ALambdaS80S1000000_29(str, 2)), null);
            ((MomentMemoryManager) aLambdaS7S2400000_12.l4).LJI(R.string.__res_0x7f112d87, C1280360jJX.LIZIZ((Context) aLambdaS7S2400000_12.l3));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetchBasicUserResponse error code: ");
            sb.append(c1405530mZQ.LJFF());
            StringBuilderCache.release(sb);
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new MomentMemoryInterceptor$generateMemory$1$1$1((MomentMemoryManager) aLambdaS7S2400000_12.l4, (Context) aLambdaS7S2400000_12.l3, listLIZIZ, (Ref.ObjectRef) aLambdaS7S2400000_12.l2, aLambdaS7S2400000_12.s1, null), 3, null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("deal studio/moment/memory from = ");
            sb2.append(aLambdaS7S2400000_12.s0);
            sb2.append(", size = ");
            sb2.append(size);
            StringBuilderCache.release(sb2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S2400000_12 aLambdaS7S2400000_12, Object obj) {
        String enterFrom;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        MemoriesLaunchServiceImpl memoriesLaunchServiceImpl = (MemoriesLaunchServiceImpl) aLambdaS7S2400000_12.l5;
        LaunchConfig launchConfig = (LaunchConfig) aLambdaS7S2400000_12.l4;
        String str = aLambdaS7S2400000_12.s0;
        memoriesLaunchServiceImpl.getClass();
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(Uri.decode(str)).optJSONObject("biz_data");
            if (jSONObjectOptJSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            BizData bizData = (BizData) CukaieManifest.LJ().fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, BizData.class);
            if (bizData == null) {
                bizData = new BizData(null, null, new LinkedHashMap(), null, new LinkedHashMap(), null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, new ArrayList(), null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null, null, null);
            }
            Mob mob = launchConfig.getMob();
            if (mob == null) {
                mob = new Mob();
            }
            String shootWay = mob.getShootWay();
            if (shootWay == null || shootWay.length() == 0) {
                mob.setShootWay(bizData.getShootWay());
            }
            String enterFrom2 = mob.getEnterFrom();
            if (enterFrom2 == null || enterFrom2.length() == 0) {
                mob.setEnterFrom(bizData.getEnterFrom());
            }
            String enterMethod = mob.getEnterMethod();
            if (enterMethod == null || enterMethod.length() == 0) {
                mob.setEnterMethod(bizData.getEnterMethod());
            }
            String shootEnterFrom = mob.getShootEnterFrom();
            if (shootEnterFrom == null || shootEnterFrom.length() == 0) {
                mob.setShootEnterFrom(bizData.getShootEnterFrom());
            }
            launchConfig.setMob(mob);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem1.ser3.mem20", "syd", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        ILocalMemoryHelper iLocalMemoryHelperLocalMemoryHelper = execute.memoriesService().localMemoryHelper();
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS7S2400000_12.l2;
        Mob mob2 = ((LaunchConfig) aLambdaS7S2400000_12.l4).getMob();
        if (mob2 == null || (enterFrom = mob2.getEnterFrom()) == null) {
            enterFrom = "schema";
        }
        LaunchConfig launchConfig2 = (LaunchConfig) aLambdaS7S2400000_12.l4;
        iLocalMemoryHelperLocalMemoryHelper.ensureLocalMemoryCanShow(fragmentActivity, enterFrom, launchConfig2, new ALambdaS19S2400000_12((IStartEditPageCallback) aLambdaS7S2400000_12.l3, (MemoriesLaunchServiceImpl) aLambdaS7S2400000_12.l5, (FragmentActivity) aLambdaS7S2400000_12.l2, launchConfig2, aLambdaS7S2400000_12.s0, aLambdaS7S2400000_12.s1, 0));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S2400000_12(MemoriesLaunchServiceImpl memoriesLaunchServiceImpl, LaunchConfig launchConfig, String str, FragmentActivity fragmentActivity, IStartEditPageCallback iStartEditPageCallback, String str2, int i) {
        super(1);
        this.$t = i;
        this.l5 = memoriesLaunchServiceImpl;
        this.l4 = launchConfig;
        this.s0 = str;
        this.l2 = fragmentActivity;
        this.l3 = iStartEditPageCallback;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS7S2400000_12(MomentMemoryManager momentMemoryManager, MomentMemoryManager momentMemoryManager2, String str, C0L0B c0l0b, Context context, String str2, Ref.ObjectRef<String> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l4 = momentMemoryManager;
        this.s0 = momentMemoryManager2;
        this.l5 = str;
        this.l3 = c0l0b;
        this.s1 = context;
        this.l2 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S2400000_12(Activity activity, Fragment fragment, String str, SurfaceView surfaceView, String str2, InterfaceC497750JXe interfaceC497750JXe, int i) {
        super(1);
        this.$t = i;
        this.l2 = activity;
        this.l4 = fragment;
        this.s1 = str;
        this.l5 = surfaceView;
        this.s0 = str2;
        this.l3 = interfaceC497750JXe;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S2400000_12(String str, String str2, Object obj, Object obj2, Object obj3, Object obj4, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l4 = obj;
        this.l2 = obj2;
        this.l3 = obj3;
        this.l5 = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS7S2400000_12(IComposerService iComposerService, IComposerService iComposerService2, String str, Ref.ObjectRef<IComposerToolsService.ICreativeToast> objectRef, SearchVideoEditorImpl searchVideoEditorImpl, Activity activity, String str2) {
        super(1);
        this.$t = str2;
        this.l3 = iComposerService;
        this.s0 = iComposerService2;
        this.l4 = str;
        this.l5 = objectRef;
        this.l2 = searchVideoEditorImpl;
        this.s1 = activity;
    }
}
