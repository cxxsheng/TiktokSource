package kotlin.jvm.internal;

import X.C0JX3;
import X.C1792750wdy;
import X.C1GFQ;
import X.C1GFV;
import X.C2304101F0r;
import X.C2313031FZa;
import X.C720502kq;
import X.InterfaceC1101290eei;
import X.InterfaceC2302561Exn;
import X.InterfaceC2325791FuA;
import X.InterfaceC2326081Fud;
import android.os.Bundle;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.btm.api.PageProp;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.api.model.BufferBtm;
import com.bytedance.android.btm.api.model.PageHideParams;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.page.BufferQueue$addSourceBtmTokenBufferBtmMap$1$1;
import com.bytedance.android.btm.impl.page.BufferQueue$addSourceBtmTokenBufferBtmMap$1$2;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.page.model.PageInfoStack;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.history.HistoryMsgAIMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.sug.SystemAIMsgMiddleware;
import com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesDialogFragment;
import com.ss.android.ugc.aweme.servicimpl.aigc.AIGCStickerServiceImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class ALambdaS174S1200000_50 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1200000_50(InterfaceC2302561Exn interfaceC2302561Exn, String str, C720502kq c720502kq, int i) {
        super(0);
        this.$t = i;
        this.l2 = interfaceC2302561Exn;
        this.s0 = str;
        this.l1 = c720502kq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS174S1200000_50(HistoryMsgAIMiddleware historyMsgAIMiddleware, HistoryMsgAIMiddleware historyMsgAIMiddleware2, String str, Function1<? super List<? extends InterfaceC2326081Fud>, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l2 = historyMsgAIMiddleware;
        this.s0 = historyMsgAIMiddleware2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS174S1200000_50(SystemAIMsgMiddleware systemAIMsgMiddleware, SystemAIMsgMiddleware systemAIMsgMiddleware2, String str, Function1<? super InterfaceC1101290eei, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l2 = systemAIMsgMiddleware;
        this.s0 = systemAIMsgMiddleware2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1200000_50(String str, Bundle bundle, PageProp pageProp, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = bundle;
        this.l1 = pageProp;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS174S1200000_50 aLambdaS174S1200000_50) {
        ((SystemAIMsgMiddleware) aLambdaS174S1200000_50.l2).LIZJ(aLambdaS174S1200000_50.s0, (Function1) aLambdaS174S1200000_50.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS174S1200000_50 aLambdaS174S1200000_50) {
        IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 2311, null, null, null, false, new ALambdaS934S0100000_50(aLambdaS174S1200000_50, 24), 30, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS174S1200000_50 aLambdaS174S1200000_50) {
        C2304101F0r c2304101F0r = C2304101F0r.LJ;
        c2304101F0r.submitScheduledTask(new BufferQueue$addSourceBtmTokenBufferBtmMap$1$1(aLambdaS174S1200000_50), 2000L);
        c2304101F0r.submitScheduledTask(new BufferQueue$addSourceBtmTokenBufferBtmMap$1$2(aLambdaS174S1200000_50), ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS174S1200000_50 aLambdaS174S1200000_50) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("target: ");
        sb.append(((InterfaceC2302561Exn) aLambdaS174S1200000_50.l2).getBtm());
        sb.append(", rule: ");
        sb.append(aLambdaS174S1200000_50.s0);
        sb.append(", result: ");
        sb.append((C720502kq) aLambdaS174S1200000_50.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS174S1200000_50 aLambdaS174S1200000_50) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("page: ");
        sb.append(aLambdaS174S1200000_50.s0);
        sb.append('\n');
        sb.append("forward: ");
        sb.append((Boolean) aLambdaS174S1200000_50.l1);
        sb.append("pageHideParams: ");
        sb.append((PageHideParams) aLambdaS174S1200000_50.l2);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS174S1200000_50 aLambdaS174S1200000_50) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fragment", aLambdaS174S1200000_50.s0);
        jSONObject.put("savedInstanceState", String.valueOf((Bundle) aLambdaS174S1200000_50.l2));
        jSONObject.put("pageProp", (PageProp) aLambdaS174S1200000_50.l1);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS174S1200000_50 aLambdaS174S1200000_50) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("view", aLambdaS174S1200000_50.s0);
        jSONObject.put("savedInstanceState", String.valueOf((Bundle) aLambdaS174S1200000_50.l2));
        jSONObject.put("pageProp", (PageProp) aLambdaS174S1200000_50.l1);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS174S1200000_50 aLambdaS174S1200000_50) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("page", aLambdaS174S1200000_50.s0);
        jSONObject.put("prop", ((PageProp) aLambdaS174S1200000_50.l1).toString());
        jSONObject.put("savedInfoStack", String.valueOf((PageInfoStack) aLambdaS174S1200000_50.l2));
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS174S1200000_50 aLambdaS174S1200000_50) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            super/*androidx.fragment.app.DialogFragment*/.show(((FragmentActivity) aLambdaS174S1200000_50.l1).getSupportFragmentManager(), aLambdaS174S1200000_50.s0);
            C1GFV.b.LIZIZ = true;
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.goo1.ui.GoodsShelvesDialogFragment$show$1$1", "inv1", "java/lang/IllegalStateException", ProfileManager.VERSION);
            GoodsShelvesDialogFragment goodsShelvesDialogFragment = (GoodsShelvesDialogFragment) aLambdaS174S1200000_50.l2;
            FragmentManager supportFragmentManager = ((FragmentActivity) aLambdaS174S1200000_50.l1).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            goodsShelvesDialogFragment.showAllowStateLoss(supportFragmentManager, aLambdaS174S1200000_50.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS174S1200000_50 aLambdaS174S1200000_50) {
        ((C0JX3) aLambdaS174S1200000_50.l2).updateConsumed(((AIGCStickerModel) aLambdaS174S1200000_50.l1).getDraftId());
        Keva keva = C2313031FZa.LIZ;
        C2313031FZa.LJII(((AIGCStickerModel) aLambdaS174S1200000_50.l1).getTaskId(), 4);
        AIGCStickerServiceImpl aIGCStickerServiceImpl = AIGCStickerServiceImpl.LIZ;
        AIGCStickerServiceImpl.LIZ(aLambdaS174S1200000_50.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS174S1200000_50 aLambdaS174S1200000_50) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("page: ");
        sb.append(aLambdaS174S1200000_50.s0);
        sb.append('\n');
        sb.append("forward: ");
        sb.append((Boolean) aLambdaS174S1200000_50.l1);
        sb.append("pageHideParams: ");
        sb.append((PageHideParams) aLambdaS174S1200000_50.l2);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS174S1200000_50 aLambdaS174S1200000_50) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("page: ");
        sb.append(aLambdaS174S1200000_50.s0);
        sb.append('\n');
        sb.append("forward: ");
        sb.append((Boolean) aLambdaS174S1200000_50.l1);
        sb.append("pageHideParams: ");
        sb.append((PageHideParams) aLambdaS174S1200000_50.l2);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS174S1200000_50 aLambdaS174S1200000_50) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("page: ");
        sb.append(aLambdaS174S1200000_50.s0);
        sb.append('\n');
        sb.append("forward: ");
        sb.append((Boolean) aLambdaS174S1200000_50.l1);
        sb.append("pageShowParams: ");
        sb.append((PageShowParams) aLambdaS174S1200000_50.l2);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS174S1200000_50 aLambdaS174S1200000_50) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("page: ");
        sb.append(aLambdaS174S1200000_50.s0);
        sb.append('\n');
        sb.append("forward: ");
        sb.append((Boolean) aLambdaS174S1200000_50.l1);
        sb.append("pageShowParams: ");
        sb.append((PageShowParams) aLambdaS174S1200000_50.l2);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS174S1200000_50 aLambdaS174S1200000_50) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("page: ");
        sb.append(aLambdaS174S1200000_50.s0);
        sb.append('\n');
        sb.append("forward: ");
        sb.append((Boolean) aLambdaS174S1200000_50.l1);
        sb.append("pageShowParams: ");
        sb.append((PageShowParams) aLambdaS174S1200000_50.l2);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS174S1200000_50 aLambdaS174S1200000_50) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("activity", aLambdaS174S1200000_50.s0);
        jSONObject.put("savedInstanceState", String.valueOf((Bundle) aLambdaS174S1200000_50.l2));
        jSONObject.put("pageProp", (PageProp) aLambdaS174S1200000_50.l1);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS174S1200000_50 aLambdaS174S1200000_50) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("dialog", aLambdaS174S1200000_50.s0);
        jSONObject.put("savedInstanceState", String.valueOf((Bundle) aLambdaS174S1200000_50.l2));
        jSONObject.put("pageProp", (PageProp) aLambdaS174S1200000_50.l1);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS174S1200000_50 aLambdaS174S1200000_50) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            super/*androidx.fragment.app.DialogFragment*/.show(((FragmentActivity) aLambdaS174S1200000_50.l1).getSupportFragmentManager(), aLambdaS174S1200000_50.s0);
            C1GFQ.b.LIZIZ = true;
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.goo1.ui.GoodsShelvesDialogFragment$show$1$1", "inv1", "java/lang/IllegalStateException", ProfileManager.VERSION);
            com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesDialogFragment goodsShelvesDialogFragment = (com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesDialogFragment) aLambdaS174S1200000_50.l2;
            FragmentManager supportFragmentManager = ((FragmentActivity) aLambdaS174S1200000_50.l1).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "currentFragmentActivity.supportFragmentManager");
            goodsShelvesDialogFragment.showAllowStateLoss(supportFragmentManager, aLambdaS174S1200000_50.s0);
        }
        if (LiveLifeSaaSUtil.LJIIIIZZ()) {
            HostServiceUtilsKt.LJJJIL().LIZ(new ALambdaS173S1200000_49((com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesDialogFragment) aLambdaS174S1200000_50.l2, (FragmentActivity) aLambdaS174S1200000_50.l1, aLambdaS174S1200000_50.s0, 0), new ALambdaS881S0100000_50((com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesDialogFragment) aLambdaS174S1200000_50.l2, 112), AFLambdaS353S0000000_1.get$arr$(40));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS174S1200000_50 aLambdaS174S1200000_50) {
        InterfaceC2326081Fud interfaceC2326081FudLIZ;
        List<C1792750wdy> listLJII = ((HistoryMsgAIMiddleware) aLambdaS174S1200000_50.l2).LJI.LIZJ().LJII(aLambdaS174S1200000_50.s0);
        final ArrayList arrayList = null;
        if (listLJII != null) {
            HistoryMsgAIMiddleware historyMsgAIMiddleware = (HistoryMsgAIMiddleware) aLambdaS174S1200000_50.l2;
            arrayList = new ArrayList();
            for (C1792750wdy c1792750wdy : listLJII) {
                InterfaceC2325791FuA interfaceC2325791FuA = (InterfaceC2325791FuA) ((LinkedHashMap) historyMsgAIMiddleware.LJIILIIL).get(c1792750wdy.LIZLLL);
                if (interfaceC2325791FuA != null && (interfaceC2326081FudLIZ = interfaceC2325791FuA.LIZ(c1792750wdy, historyMsgAIMiddleware.LJIIIIZZ())) != null) {
                    arrayList.add(interfaceC2326081FudLIZ);
                }
            }
        }
        TransmitHandler transmitHandler = ((HistoryMsgAIMiddleware) aLambdaS174S1200000_50.l2).LJIIJ;
        final Function1 function1 = (Function1) aLambdaS174S1200000_50.l1;
        transmitHandler.post(new Runnable() { // from class: X.0JZQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                function1.invoke(arrayList);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1200000_50(PageProp pageProp, Pair pair, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = pageProp;
        this.l1 = pair;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1200000_50(GoodsShelvesDialogFragment goodsShelvesDialogFragment, FragmentActivity fragmentActivity, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = goodsShelvesDialogFragment;
        this.l1 = fragmentActivity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1200000_50(com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesDialogFragment goodsShelvesDialogFragment, FragmentActivity fragmentActivity, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = goodsShelvesDialogFragment;
        this.l1 = fragmentActivity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1200000_50(C0JX3 c0jx3, AIGCStickerModel aIGCStickerModel, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = c0jx3;
        this.l1 = aIGCStickerModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1200000_50(String str, Boolean bool, PageHideParams pageHideParams, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = bool;
        this.l2 = pageHideParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1200000_50(String str, BufferBtm bufferBtm, PageInfo pageInfo, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = bufferBtm;
        this.l2 = pageInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1200000_50(String str, Boolean bool, PageShowParams pageShowParams, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = bool;
        this.l2 = pageShowParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S1200000_50(String str, PageProp pageProp, PageInfoStack pageInfoStack, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = pageProp;
        this.l2 = pageInfoStack;
    }
}
