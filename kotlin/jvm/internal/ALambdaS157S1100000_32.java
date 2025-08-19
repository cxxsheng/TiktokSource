package kotlin.jvm.internal;

import X.AbstractC1582200rAN;
import X.C12M5;
import X.C1486800ogV;
import X.C1575390qzO;
import X.C1576880r1n;
import X.C1577630r30;
import X.C1579840r6Z;
import X.C1580300r7J;
import X.C1584160rDX;
import X.C1584380rDt;
import X.C1599580rcP;
import X.C1599590rcQ;
import X.C1621630sBy;
import X.C1640310sg6;
import X.C1642500sjd;
import X.C21236917wy;
import X.C21248617yr;
import X.C2443709b6;
import X.C284160AyB;
import X.C658270Pl8;
import X.C941030aUE;
import X.InterfaceC1580200r79;
import X.InterfaceC1584420rDx;
import X.InterfaceC1599930rcy;
import X.InterfaceC1636030sZC;
import X.InterfaceC1640960sh9;
import X.InterfaceC1641160shT;
import X.InterfaceC21118017dn;
import X.InterfaceC21118217dp;
import X.InterfaceC824070WEg;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.profit.vip.VipRepository;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.platform.business.pkTray.CrossRoomTrayDataStore;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.FePageAfterSendService;
import com.bytedance.android.livesdk.interactivity.api.emoji.FusionEmojiResponse;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelIMEmojiAnimWidget;
import com.bytedance.android.livesdk.interactivity.comment.frequentchat.presenter.FrequentChatPresenter;
import com.bytedance.android.livesdk.interactivity.comment.frequentchat.view.FrequentChatSecondaryFragment;
import com.bytedance.android.livesdk.interactivity.common.combinedtext.CombinedTextRenderView;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public class ALambdaS157S1100000_32 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS157S1100000_32(String str, C1599580rcP c1599580rcP, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c1599580rcP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS157S1100000_32(String str, C1599590rcQ c1599590rcQ, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c1599590rcQ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS157S1100000_32(String str, FePageAfterSendService fePageAfterSendService, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = fePageAfterSendService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS157S1100000_32(String str, BaseStatefulMethod.Provider provider, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = provider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS157S1100000_32(String str, String str2, BaseStatelessMethod<Object, Object> baseStatelessMethod) {
        super(1);
        this.$t = baseStatelessMethod;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS157S1100000_32(String str, String str2, Function1<? super InterfaceC1640960sh9, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l1 = str2;
    }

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
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS157S1100000_32 aLambdaS157S1100000_32, Object obj) {
        ((InterfaceC1636030sZC) C658270Pl8.LIZ(InterfaceC1636030sZC.class)).O70((Activity) aLambdaS157S1100000_32.l1, aLambdaS157S1100000_32.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS157S1100000_32 aLambdaS157S1100000_32, Object obj) {
        InterfaceC1641160shT it = (InterfaceC1641160shT) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.registerMethod(aLambdaS157S1100000_32.s0, (BaseStatefulMethod.Provider) aLambdaS157S1100000_32.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS157S1100000_32 aLambdaS157S1100000_32, Object obj) {
        InterfaceC1641160shT it = (InterfaceC1641160shT) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.registerMethod(aLambdaS157S1100000_32.s0, (BaseStatelessMethod<?, ?>) aLambdaS157S1100000_32.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS157S1100000_32 aLambdaS157S1100000_32, Object obj) {
        C1642500sjd it = (C1642500sjd) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CrossRoomTrayDataStore crossRoomTrayDataStore = (CrossRoomTrayDataStore) aLambdaS157S1100000_32.l1;
        crossRoomTrayDataStore.LIZLLL(null, new ALambdaS114S1200000_32(crossRoomTrayDataStore, aLambdaS157S1100000_32.s0, it, 6));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS157S1100000_32 aLambdaS157S1100000_32, Object obj) {
        InterfaceC1640960sh9 it = (InterfaceC1640960sh9) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getName(), aLambdaS157S1100000_32.s0)) {
            ((Function1) aLambdaS157S1100000_32.l1).invoke(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS157S1100000_32 aLambdaS157S1100000_32, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Uri uri = Uri.parse(aLambdaS157S1100000_32.s0);
        IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class);
        if (iBaseLiveActionHandler != null) {
            iBaseLiveActionHandler.handle(it.getContext(), uri);
        }
        InterfaceC1599930rcy onSchemaHandleListener = ((CombinedTextRenderView) aLambdaS157S1100000_32.l1).getOnSchemaHandleListener();
        if (onSchemaHandleListener != null) {
            onSchemaHandleListener.LIZ(aLambdaS157S1100000_32.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS157S1100000_32 aLambdaS157S1100000_32, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Uri uri = Uri.parse(aLambdaS157S1100000_32.s0);
        IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class);
        if (iBaseLiveActionHandler != null) {
            iBaseLiveActionHandler.handle(it.getContext(), uri);
        }
        InterfaceC1599930rcy onSchemaHandleListener = ((C1599580rcP) aLambdaS157S1100000_32.l1).getOnSchemaHandleListener();
        if (onSchemaHandleListener != null) {
            onSchemaHandleListener.LIZ(aLambdaS157S1100000_32.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS157S1100000_32 aLambdaS157S1100000_32, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Uri uri = Uri.parse(aLambdaS157S1100000_32.s0);
        IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class);
        if (iBaseLiveActionHandler != null) {
            iBaseLiveActionHandler.handle(it.getContext(), uri);
        }
        InterfaceC1599930rcy onSchemaHandleListener = ((C1599590rcQ) aLambdaS157S1100000_32.l1).getOnSchemaHandleListener();
        if (onSchemaHandleListener != null) {
            onSchemaHandleListener.LIZ(aLambdaS157S1100000_32.s0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS157S1100000_32 aLambdaS157S1100000_32, Object obj) {
        FusionEmojiResponse fusionEmojiResponse;
        C1579840r6Z c1579840r6Z;
        C12M5 c12m5 = (C12M5) obj;
        if (c12m5 != null && (fusionEmojiResponse = (FusionEmojiResponse) c12m5.LIZJ) != null && (c1579840r6Z = fusionEmojiResponse.b) != null) {
            C1576880r1n c1576880r1n = (C1576880r1n) aLambdaS157S1100000_32.l1;
            String str = aLambdaS157S1100000_32.s0;
            c1576880r1n.LIZJ = c1579840r6Z;
            RxBus rxBusLIZJ = RxBus.LIZJ();
            C1575390qzO c1575390qzO = new C1575390qzO();
            if (str != null) {
                c1575390qzO.LJFF = str;
            }
            rxBusLIZJ.LIZ(c1575390qzO);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS157S1100000_32 aLambdaS157S1100000_32, Object obj) {
        String str = aLambdaS157S1100000_32.s0;
        if (str != null) {
            InterfaceC824070WEg interfaceC824070WEg = (InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class);
            Context contextLJI = C1621630sBy.LJI();
            Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
            interfaceC824070WEg.S(contextLJI, str);
        }
        ((FePageAfterSendService) aLambdaS157S1100000_32.l1).LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS157S1100000_32 aLambdaS157S1100000_32, Object obj) {
        InterfaceC1580200r79 interfaceC1580200r79;
        String str = (String) obj;
        ChatChannelIMEmojiAnimWidget chatChannelIMEmojiAnimWidget = (ChatChannelIMEmojiAnimWidget) aLambdaS157S1100000_32.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("play emoji anim name=");
        sb.append(aLambdaS157S1100000_32.s0);
        sb.append(" path=");
        sb.append(str);
        chatChannelIMEmojiAnimWidget.Ig(StringBuilderCache.release(sb));
        if (str != null && (interfaceC1580200r79 = ((ChatChannelIMEmojiAnimWidget) aLambdaS157S1100000_32.l1).b) != null) {
            interfaceC1580200r79.LIZ(new C1580300r7J(str, 2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS157S1100000_32 aLambdaS157S1100000_32, Object obj) {
        C941030aUE c941030aUE = (C941030aUE) obj;
        if (c941030aUE.statusCode == 0) {
            ((FrequentChatSecondaryFragment) aLambdaS157S1100000_32.l1).callback.LJIJI(((C2443709b6) c941030aUE.data).b, aLambdaS157S1100000_32.s0);
            ((FrequentChatSecondaryFragment) aLambdaS157S1100000_32.l1).backToMainPage();
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f113333));
            C1577630r30.LIZ("livesdk_common_comment_saved", Boolean.valueOf(((FrequentChatSecondaryFragment) aLambdaS157S1100000_32.l1).panelBridge.LJJJLZIJ()), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("edit_status", "first")));
        } else {
            Intrinsics.checkNotNull(c941030aUE);
            C1584380rDt.LIZIZ("add", c941030aUE);
        }
        ((FrequentChatSecondaryFragment) aLambdaS157S1100000_32.l1).callback.LJIL(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS157S1100000_32 aLambdaS157S1100000_32, Object obj) {
        C941030aUE c941030aUE = (C941030aUE) obj;
        if (c941030aUE.statusCode == 0) {
            FrequentChatSecondaryFragment frequentChatSecondaryFragment = (FrequentChatSecondaryFragment) aLambdaS157S1100000_32.l1;
            frequentChatSecondaryFragment.callback.LJIIJ(frequentChatSecondaryFragment.editChatId, aLambdaS157S1100000_32.s0);
            ((FrequentChatSecondaryFragment) aLambdaS157S1100000_32.l1).backToMainPage();
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f113333));
            C1577630r30.LIZ("livesdk_common_comment_saved", Boolean.valueOf(((FrequentChatSecondaryFragment) aLambdaS157S1100000_32.l1).panelBridge.LJJJLZIJ()), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("edit_status", "revise")));
        } else {
            Intrinsics.checkNotNull(c941030aUE);
            C1584380rDt.LIZIZ("edit", c941030aUE);
        }
        ((FrequentChatSecondaryFragment) aLambdaS157S1100000_32.l1).callback.LJIL(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS157S1100000_32 aLambdaS157S1100000_32, Object obj) {
        InterfaceC21118017dn mutateExternal = (InterfaceC21118017dn) obj;
        Intrinsics.checkNotNullParameter(mutateExternal, "$this$mutateExternal");
        InterfaceC21118217dp<CrossRoomTrayDataStore, Map<String, C1642500sjd>> interfaceC21118217dpLJIIJ = ((CrossRoomTrayDataStore) aLambdaS157S1100000_32.l1).LJIIJ();
        Map mutableMap = MapsKt__MapsKt.toMutableMap((Map) mutateExternal.LIZIZ(((CrossRoomTrayDataStore) aLambdaS157S1100000_32.l1).LJIIJ()));
        String str = aLambdaS157S1100000_32.s0;
        C1642500sjd c1642500sjd = (C1642500sjd) mutableMap.get(str);
        if (c1642500sjd != null) {
            mutableMap.put(str, new C1642500sjd(c1642500sjd.LIZ, (IImageModel) ((FlexModel) C21248617yr.LIZLLL(IImageModel.class)), 0, c1642500sjd.LIZLLL, c1642500sjd.LJ, c1642500sjd.LJFF, 2000L));
        }
        mutateExternal.LIZ(interfaceC21118217dpLJIIJ, mutableMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS157S1100000_32 aLambdaS157S1100000_32, Object obj) {
        Boolean boolValueOf;
        C941030aUE c941030aUE = (C941030aUE) obj;
        if (c941030aUE.statusCode == 0) {
            InterfaceC1584420rDx viewInterface = ((FrequentChatPresenter) aLambdaS157S1100000_32.l1).getViewInterface();
            if (viewInterface != null) {
                viewInterface.I7();
            }
            int i = !Intrinsics.areEqual(((FrequentChatPresenter) aLambdaS157S1100000_32.l1).i, aLambdaS157S1100000_32.s0) ? 1 : 0;
            AbstractC1582200rAN abstractC1582200rAN = ((FrequentChatPresenter) aLambdaS157S1100000_32.l1).h;
            if (abstractC1582200rAN != null) {
                boolValueOf = Boolean.valueOf(abstractC1582200rAN.LJJJLZIJ());
            } else {
                boolValueOf = null;
            }
            C1577630r30.LIZ("livesdk_common_comment_rank_complete", boolValueOf, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_rerank", String.valueOf(i))));
        } else {
            Intrinsics.checkNotNull(c941030aUE);
            C1584380rDt.LIZIZ("sort", c941030aUE);
        }
        ((FrequentChatPresenter) aLambdaS157S1100000_32.l1).k = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS157S1100000_32 aLambdaS157S1100000_32, Object obj) {
        Throwable t2 = (Throwable) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        VipRepository vipRepository = (VipRepository) aLambdaS157S1100000_32.l1;
        String userId = vipRepository.j;
        String str = vipRepository.i;
        Intrinsics.checkNotNullExpressionValue(str, "access$getAnchorId$p(...)");
        long j = ((VipRepository) aLambdaS157S1100000_32.l1).h;
        String strLIZ = C284160AyB.LIZ(t2);
        if (strLIZ == null) {
            strLIZ = "";
        }
        int iLIZ = C21236917wy.LIZ(t2);
        String source = aLambdaS157S1100000_32.s0;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(source, "source");
        JSONObject jSONObjectLJIIJ = C1640310sg6.LJIIJ(Integer.valueOf(iLIZ), strLIZ, false);
        JSONObject jSONObjectLJIILIIL = C1640310sg6.LJIILIIL(null);
        JSONObject jSONObjectLJIIJJI = C1640310sg6.LJIIJJI(Long.valueOf(j), str);
        C1640310sg6.LJIJI("source", source, jSONObjectLJIIJJI);
        C1640310sg6.LJIILL("ttlive_subscribe_info_status_all", jSONObjectLJIIJ, jSONObjectLJIILIIL, jSONObjectLJIIJJI);
        C1640310sg6.LJIILL("ttlive_subscribe_info_status_error", jSONObjectLJIIJ, jSONObjectLJIILIIL, jSONObjectLJIIJJI);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("query subscribe info failed: ");
        sb.append(t2.getMessage());
        ALogger.d("VipRepository", StringBuilderCache.release(sb));
        ((VipRepository) aLambdaS157S1100000_32.l1).k.LIZJ(new C1584160rDX(null, 0, false, 0, false, false, null, false, 0, 0L, 0, 4043));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS157S1100000_32(FrequentChatPresenter frequentChatPresenter, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = frequentChatPresenter;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS157S1100000_32(C1576880r1n c1576880r1n, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1576880r1n;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS157S1100000_32(VipRepository vipRepository, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = vipRepository;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS157S1100000_32(ChatChannelIMEmojiAnimWidget chatChannelIMEmojiAnimWidget, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = chatChannelIMEmojiAnimWidget;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS157S1100000_32(CrossRoomTrayDataStore crossRoomTrayDataStore, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = crossRoomTrayDataStore;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS157S1100000_32(Activity activity, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = activity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS157S1100000_32(FrequentChatSecondaryFragment frequentChatSecondaryFragment, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = frequentChatSecondaryFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS157S1100000_32(String str, CombinedTextRenderView combinedTextRenderView, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = combinedTextRenderView;
    }
}
