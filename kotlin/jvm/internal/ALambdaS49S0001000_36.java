package kotlin.jvm.internal;

import X.C1737530vCu;
import X.C1748690vUu;
import X.C1750190vXK;
import X.InterfaceC1855470yH8;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.incentive_chat.api.group.DataUpdateSource;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.group.datasource.NetCircleGroupDataDataSource;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.verify.RealNameManager;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public class ALambdaS49S0001000_36 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS49S0001000_36(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS49S0001000_36 aLambdaS49S0001000_36, Object obj) {
        RealNameManager.LIZIZ(Integer.valueOf(aLambdaS49S0001000_36.i0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS49S0001000_36 aLambdaS49S0001000_36, Object obj) {
        List<Conversation> list = (List) obj;
        Intrinsics.checkNotNullParameter(list, "list");
        NetCircleGroupDataDataSource.LIZ.getClass();
        NetCircleGroupDataDataSource.LIZJ = false;
        if (aLambdaS49S0001000_36.i0 == 0) {
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setIncentiveChatNetCircleGroupTimestamp(C1737530vCu.LIZIZ());
        }
        HashMap map = new HashMap();
        for (Conversation conversation : list) {
            if (C1748690vUu.LIZ(conversation.getConversationId())) {
                map.put(conversation.getConversationId(), ConversationExtKt.LLIIIL(conversation));
            }
        }
        if (!map.isEmpty()) {
            Iterator<InterfaceC1855470yH8> it = NetCircleGroupDataDataSource.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZ(map, DataUpdateSource.NET);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS49S0001000_36 aLambdaS49S0001000_36, Object obj) throws Throwable {
        ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(it.getContext()), R.layout.__res_0x7f0d1e08, it, false);
        int i = aLambdaS49S0001000_36.i0;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.l_d_res_0x7f0a52db);
        textView.setText(it.getContext().getString(i));
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(it.getContext(), R.color.__res_0x7f061b7e));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
        BaseStickerViewHolder baseStickerViewHolder = new BaseStickerViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        baseStickerViewHolder.setLoadIconCallback(baseStickerViewHolder.getLoadIconCallback());
        return baseStickerViewHolder;
    }
}
