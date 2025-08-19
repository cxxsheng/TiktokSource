package kotlin.jvm.internal;

import X.C12M5;
import X.C1EMJ;
import X.C1EMK;
import X.C20675715oe;
import X.C2277641Dyh;
import X.InterfaceC1903307Qu;
import X.InterfaceC20524015Cp;
import android.content.Context;
import com.bytedance.android.format.live.preview.interaction.FormatLivePublishLogic;
import com.bytedance.android.format.model.PublishInteractPlayResponse;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.room.share.jsbridge.UseReturnDataCallbackHandler;
import com.bytedance.android.livehostapi.business.depend.share.LiveWebShareParams;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes46.dex */
public class ALambdaS33S1400000_49 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS33S1400000_49 aLambdaS33S1400000_49, Object obj) {
        InterfaceC20524015Cp it = (InterfaceC20524015Cp) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final LiveWebShareParams liveWebShareParams = (LiveWebShareParams) aLambdaS33S1400000_49.l2;
        final C20675715oe c20675715oe = (C20675715oe) aLambdaS33S1400000_49.l3;
        final Context context = (Context) aLambdaS33S1400000_49.l1;
        final UseReturnDataCallbackHandler useReturnDataCallbackHandler = (UseReturnDataCallbackHandler) aLambdaS33S1400000_49.l4;
        final String str = aLambdaS33S1400000_49.s0;
        it.LIZJ(new Function2<InterfaceC1903307Qu, C1EMJ<Object>, Unit>() { // from class: com.bytedance.android.dynamic.utils.LiveBusinessService$shareDialog$1$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1903307Qu interfaceC1903307Qu, C1EMJ<Object> c1emj) {
                Intrinsics.checkNotNullParameter(interfaceC1903307Qu, "<unused var>");
                Intrinsics.checkNotNullParameter(c1emj, "<unused var>");
                final LiveWebShareParams liveWebShareParams2 = liveWebShareParams;
                final C20675715oe c20675715oe2 = c20675715oe;
                final Context context2 = context;
                final UseReturnDataCallbackHandler useReturnDataCallbackHandler2 = useReturnDataCallbackHandler;
                final String str2 = str;
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, true, new Function0<Unit>() { // from class: com.bytedance.android.dynamic.utils.LiveBusinessService$shareDialog$1$1$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        LiveBusinessService.LJ(liveWebShareParams2, c20675715oe2, context2, useReturnDataCallbackHandler2, str2);
                        return Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS33S1400000_49 aLambdaS33S1400000_49, Object obj) {
        C1EMK requestRotate = (C1EMK) obj;
        Intrinsics.checkNotNullParameter(requestRotate, "$this$requestRotate");
        requestRotate.LIZLLL = new ALambdaS33S1400000_49((LiveWebShareParams) aLambdaS33S1400000_49.l2, (C20675715oe) aLambdaS33S1400000_49.l3, (Context) aLambdaS33S1400000_49.l1, (UseReturnDataCallbackHandler) aLambdaS33S1400000_49.l4, aLambdaS33S1400000_49.s0, 0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS33S1400000_49 aLambdaS33S1400000_49, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        PopupToast popupToast = (PopupToast) ((Ref.ObjectRef) aLambdaS33S1400000_49.l3).element;
        if (popupToast != null) {
            popupToast.dismiss();
        }
        DATA data = c12m5.LIZJ;
        FormatLivePublishLogic formatLivePublishLogic = (FormatLivePublishLogic) aLambdaS33S1400000_49.l4;
        formatLivePublishLogic.updatePlayInfo(aLambdaS33S1400000_49.s0, (C2277641Dyh) aLambdaS33S1400000_49.l1, (C2277641Dyh) aLambdaS33S1400000_49.l2);
        ToastUtil.centerToast("发布成功");
        TransmitHandler transmitHandler = FormatUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("发布作品成功，item id ");
        sb.append(((PublishInteractPlayResponse) data).getAwemeItemId());
        FormatUtil.LJIIZILJ(StringBuilderCache.release(sb));
        formatLivePublishLogic.sendEventToWebview("success");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S1400000_49(LiveWebShareParams liveWebShareParams, C20675715oe c20675715oe, Context context, UseReturnDataCallbackHandler useReturnDataCallbackHandler, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = liveWebShareParams;
        this.l3 = c20675715oe;
        this.l1 = context;
        this.l4 = useReturnDataCallbackHandler;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS33S1400000_49(Ref.ObjectRef objectRef, Ref.ObjectRef<PopupToast> objectRef2, FormatLivePublishLogic formatLivePublishLogic, String str, C2277641Dyh c2277641Dyh, C2277641Dyh c2277641Dyh2) {
        super(1);
        this.$t = c2277641Dyh2;
        this.l3 = objectRef;
        this.l4 = objectRef2;
        this.s0 = formatLivePublishLogic;
        this.l1 = str;
        this.l2 = c2277641Dyh;
    }
}
