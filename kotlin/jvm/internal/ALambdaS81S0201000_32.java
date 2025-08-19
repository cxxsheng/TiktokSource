package kotlin.jvm.internal;

import X.InterfaceC21118017dn;
import X.InterfaceC21118217dp;
import android.view.View;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.gift.tray.DialogStatus;
import com.bytedance.android.livesdk.gift.platform.business.tray2.manager.GiftTrayDataStore;
import com.bytedance.android.livesdk.interactivity.chatchannel.model.ChannelLinkUserInfo;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.adapter.viewbinder.ChannelMemberListItemViewBinder;
import com.ss.android.ugc.aweme.R;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes27.dex */
public class ALambdaS81S0201000_32 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS81S0201000_32 aLambdaS81S0201000_32, Object obj) {
        InterfaceC21118017dn mutateExternal = (InterfaceC21118017dn) obj;
        Intrinsics.checkNotNullParameter(mutateExternal, "$this$mutateExternal");
        GiftTrayDataStore giftTrayDataStore = (GiftTrayDataStore) aLambdaS81S0201000_32.l1;
        mutateExternal.LIZ((InterfaceC21118217dp) giftTrayDataStore.h.getValue(giftTrayDataStore, GiftTrayDataStore.k[1]), TuplesKt.to((DialogStatus) aLambdaS81S0201000_32.l0, Integer.valueOf(aLambdaS81S0201000_32.i2)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS81S0201000_32 aLambdaS81S0201000_32, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS81S0201000_32.i2 == 0) {
            ((ChannelMemberListItemViewBinder.ItemViewHolder) aLambdaS81S0201000_32.l1).b.LJII((ChannelLinkUserInfo) aLambdaS81S0201000_32.l0, false);
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11932a);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS81S0201000_32 aLambdaS81S0201000_32, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS81S0201000_32.i2 != 0) {
            ((ChannelMemberListItemViewBinder.ItemViewHolder) aLambdaS81S0201000_32.l1).b.LJII((ChannelLinkUserInfo) aLambdaS81S0201000_32.l0, true);
        } else {
            ((ChannelMemberListItemViewBinder.ItemViewHolder) aLambdaS81S0201000_32.l1).b.LJII((ChannelLinkUserInfo) aLambdaS81S0201000_32.l0, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS81S0201000_32(GiftTrayDataStore giftTrayDataStore, DialogStatus dialogStatus, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = giftTrayDataStore;
        this.l0 = dialogStatus;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS81S0201000_32(int i, ChannelMemberListItemViewBinder.ItemViewHolder itemViewHolder, ChannelLinkUserInfo channelLinkUserInfo, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l1 = itemViewHolder;
        this.l0 = channelLinkUserInfo;
    }
}
