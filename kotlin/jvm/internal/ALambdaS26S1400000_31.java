package kotlin.jvm.internal;

import X.AbstractC1535220pwb;
import X.C1501120p3b;
import X.C1524880pfv;
import X.C1535480px1;
import X.C1535540px7;
import X.C1535730pxQ;
import X.C1748590vUk;
import X.C504180JjB;
import X.C970260bFN;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.LruCache;
import android.view.View;
import android.webkit.WebViewClient;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.anniex.ability.service.IAnnieXLifecycleConfigService;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.btm.api.model.BtmItem;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.bridge.BtmBridgeProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.Response;
import com.bytedance.ies.bullet.base.core.common.Components;
import com.bytedance.ies.bullet.forest.ForestResourceInfo;
import com.bytedance.ies.bullet.service.base.api.UIShowConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.im.streak.pet.cache.PetInviteCache;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ALambdaS26S1400000_31 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS26S1400000_31 aLambdaS26S1400000_31, Object obj) {
        C1535480px1 createDialogHolder = (C1535480px1) obj;
        Intrinsics.checkNotNullParameter(createDialogHolder, "$this$createDialogHolder");
        createDialogHolder.LIZ(aLambdaS26S1400000_31.s0);
        createDialogHolder.LIZIZ(((UIShowConfig) aLambdaS26S1400000_31.l3).getBundle());
        createDialogHolder.LJ((FragmentActivity) ((Context) aLambdaS26S1400000_31.l4));
        AbstractC1535220pwb abstractC1535220pwb = (AbstractC1535220pwb) aLambdaS26S1400000_31.l1;
        if (abstractC1535220pwb != null) {
            createDialogHolder.LJFF = abstractC1535220pwb;
        }
        IAnnieXLifecycleConfigService iAnnieXLifecycleConfigService = (IAnnieXLifecycleConfigService) aLambdaS26S1400000_31.l2;
        if (iAnnieXLifecycleConfigService != null) {
            iAnnieXLifecycleConfigService.LJJIJIIJI();
        }
        createDialogHolder.LJIIIZ = true;
        createDialogHolder.LIZJ.putBoolean("bundle_annie_x_flow", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS26S1400000_31 aLambdaS26S1400000_31, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        jSONObject.put("jsb_name", "createBtmChain");
        BtmBridgeProvider btmBridgeProvider = BtmBridgeProvider.INSTANCE;
        String btm = aLambdaS26S1400000_31.s0;
        Intrinsics.checkExpressionValueIsNotNull(btm, "btm");
        jSONObject.put("btm", btmBridgeProvider.getBtmWithOutE(btm));
        jSONObject.put("enter_page", ((BtmItem) aLambdaS26S1400000_31.l2).getEnterPage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS26S1400000_31 aLambdaS26S1400000_31, Object obj) {
        C1535540px7 createFragmentHolder = (C1535540px7) obj;
        Intrinsics.checkNotNullParameter(createFragmentHolder, "$this$createFragmentHolder");
        createFragmentHolder.LJ((FragmentActivity) aLambdaS26S1400000_31.l1);
        C1535730pxQ c1535730pxQ = (C1535730pxQ) aLambdaS26S1400000_31.l2;
        if (c1535730pxQ == null) {
            c1535730pxQ = new C1535730pxQ() { // from class: X.0pxR
            };
        }
        createFragmentHolder.LJIIJJI = c1535730pxQ;
        createFragmentHolder.LJII = new LynxViewClient() { // from class: X.0pxT
        };
        createFragmentHolder.LJI = new WebViewClient();
        AbstractC1535220pwb abstractC1535220pwb = (AbstractC1535220pwb) aLambdaS26S1400000_31.l3;
        if (abstractC1535220pwb == null) {
            abstractC1535220pwb = new AbstractC1535220pwb() { // from class: X.0pxS
            };
        }
        createFragmentHolder.LJFF = abstractC1535220pwb;
        createFragmentHolder.LIZ(aLambdaS26S1400000_31.s0);
        Components component = Components.Activity;
        Intrinsics.checkNotNullParameter(component, "component");
        createFragmentHolder.LJIIL = component;
        Bundle extras = ((Intent) aLambdaS26S1400000_31.l4).getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        createFragmentHolder.LIZIZ(extras);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS26S1400000_31 aLambdaS26S1400000_31, Object obj) {
        LruCache<Long, C1501120p3b> lruCache = PetInviteCache.LIZ;
        PetInviteCache.LJFF((C970260bFN) aLambdaS26S1400000_31.l2, (C1748590vUk) aLambdaS26S1400000_31.l3, aLambdaS26S1400000_31.s0, null, (Throwable) obj);
        ((Function1) aLambdaS26S1400000_31.l1).invoke(Boolean.FALSE);
        long conversationShortId = ((C970260bFN) aLambdaS26S1400000_31.l2).LIZ.getConversationShortId();
        C1501120p3b c1501120p3b = (C1501120p3b) aLambdaS26S1400000_31.l4;
        LruCache<Long, C1501120p3b> lruCache2 = PetInviteCache.LIZ;
        if (Intrinsics.areEqual(lruCache2.get(Long.valueOf(conversationShortId)), c1501120p3b)) {
            lruCache2.remove(Long.valueOf(conversationShortId));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS26S1400000_31 aLambdaS26S1400000_31, Object obj) {
        Object objCreateFailure;
        Response hydrateResp = (Response) obj;
        Intrinsics.checkNotNullParameter(hydrateResp, "hydrateResp");
        MonitorManager monitorManager = MonitorManager.LIZ;
        String sessionId = ((AnnieXLynxModel) aLambdaS26S1400000_31.l2).getSessionId();
        monitorManager.getClass();
        MonitorManager.LJJIJ(sessionId);
        if (!hydrateResp.isSucceed()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(aLambdaS26S1400000_31.s0);
            sb.append("ssr hydrate template request failed, cause by:");
            sb.append(hydrateResp.getErrorInfo());
            sb.append(". ssr_url:");
            sb.append(((AnnieXLynxModel) aLambdaS26S1400000_31.l2).getUrl());
            sb.append(", hydrate_url:");
            sb.append(((C504180JjB) aLambdaS26S1400000_31.l3).LIZIZ);
            String strRelease = StringBuilderCache.release(sb);
            AnnieXLynxView annieXLynxView = (AnnieXLynxView) aLambdaS26S1400000_31.l4;
            AnnieXLynxModel annieXLynxModel = (AnnieXLynxModel) aLambdaS26S1400000_31.l2;
            annieXLynxView.LJJI(annieXLynxModel.LIZJ, annieXLynxModel.getSessionId(), -3, strRelease, (IAnnieXLifeCycle) aLambdaS26S1400000_31.l1);
        } else {
            try {
                objCreateFailure = hydrateResp.provideBytes();
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann1.ui.AnnieXLynxView$requestLynxSSRHydrate$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            AnnieXLynxView annieXLynxView2 = (AnnieXLynxView) aLambdaS26S1400000_31.l4;
            AnnieXLynxModel annieXLynxModel2 = (AnnieXLynxModel) aLambdaS26S1400000_31.l2;
            String str = aLambdaS26S1400000_31.s0;
            C504180JjB c504180JjB = (C504180JjB) aLambdaS26S1400000_31.l3;
            IAnnieXLifeCycle iAnnieXLifeCycle = (IAnnieXLifeCycle) aLambdaS26S1400000_31.l1;
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                String str2 = annieXLynxModel2.LIZJ;
                String sessionId2 = annieXLynxModel2.getSessionId();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append("fetch ssr hydrate template bytes failed, cause by:");
                sb2.append(thM1869exceptionOrNullimpl.getMessage());
                sb2.append(". ssr_url:");
                sb2.append(annieXLynxModel2.getUrl());
                sb2.append(", hydrate_url:");
                sb2.append(c504180JjB.LIZIZ);
                annieXLynxView2.LJJI(str2, sessionId2, -3, StringBuilderCache.release(sb2), iAnnieXLifeCycle);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            byte[] bArr = (byte[]) objCreateFailure;
            if (bArr != null) {
                C1524880pfv c1524880pfvLJIIJJI = ((AnnieXLynxView) aLambdaS26S1400000_31.l4).LJIIJJI((AnnieXLynxModel) aLambdaS26S1400000_31.l2);
                if (c1524880pfvLJIIJJI != null) {
                    c1524880pfvLJIIJJI.LIZ(new ForestResourceInfo(((AnnieXLynxModel) aLambdaS26S1400000_31.l2).getOriginalUri(), hydrateResp), "AnnieXSSR");
                }
                AnnieXLynxModel annieXLynxModel3 = (AnnieXLynxModel) aLambdaS26S1400000_31.l2;
                String str3 = ((C504180JjB) aLambdaS26S1400000_31.l3).LIZIZ;
                AnnieXLynxModel.ComparableByteArray comparableByteArray = new AnnieXLynxModel.ComparableByteArray(bArr);
                C504180JjB c504180JjB2 = (C504180JjB) aLambdaS26S1400000_31.l3;
                ((AnnieXLynxView) aLambdaS26S1400000_31.l4).renderSSRHydrate(AnnieXLynxModel.copy$default(annieXLynxModel3, str3, null, null, null, null, null, null, null, null, false, false, new AnnieXLynxModel.SSRHydrateConfig(comparableByteArray, c504180JjB2.LIZIZ, TemplateData.fromString(c504180JjB2.LIZLLL)), null, false, null, 30718, null));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS26S1400000_31(C970260bFN c970260bFN, C970260bFN c970260bFN2, C1748590vUk c1748590vUk, String str, Function1<? super Boolean, Unit> function1, C1501120p3b c1501120p3b) {
        super(1);
        this.$t = c1501120p3b;
        this.l2 = c970260bFN;
        this.l3 = c970260bFN2;
        this.s0 = c1748590vUk;
        this.l1 = str;
        this.l4 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S1400000_31(String str, UIShowConfig uIShowConfig, Context context, AbstractC1535220pwb abstractC1535220pwb, IAnnieXLifecycleConfigService iAnnieXLifecycleConfigService, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l3 = uIShowConfig;
        this.l4 = context;
        this.l1 = abstractC1535220pwb;
        this.l2 = iAnnieXLifecycleConfigService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S1400000_31(FragmentActivity fragmentActivity, C1535730pxQ c1535730pxQ, AbstractC1535220pwb abstractC1535220pwb, String str, Intent intent, int i) {
        super(1);
        this.$t = i;
        this.l1 = fragmentActivity;
        this.l2 = c1535730pxQ;
        this.l3 = abstractC1535220pwb;
        this.s0 = str;
        this.l4 = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S1400000_31(AnnieXLynxModel annieXLynxModel, String str, C504180JjB c504180JjB, AnnieXLynxView annieXLynxView, IAnnieXLifeCycle iAnnieXLifeCycle, int i) {
        super(1);
        this.$t = i;
        this.l2 = annieXLynxModel;
        this.s0 = str;
        this.l3 = c504180JjB;
        this.l4 = annieXLynxView;
        this.l1 = iAnnieXLifeCycle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S1400000_31(BtmItem btmItem, BtmItemBuilder btmItemBuilder, Ref.ObjectRef objectRef, View view, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = btmItem;
        this.l3 = btmItemBuilder;
        this.l1 = objectRef;
        this.l4 = view;
        this.s0 = str;
    }
}
