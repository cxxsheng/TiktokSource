package kotlin.jvm.internal;

import X.C0CYW;
import X.C1621630sBy;
import X.C1645770sou;
import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.BottomToolbarViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.toolbar.ToolbarGiftBehavior;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.facebook.drawee.interfaces.DraweeController;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes27.dex */
public class ALambdaS90S0210000_32 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS90S0210000_32 aLambdaS90S0210000_32) {
        return new BottomToolbarViewModel((Context) aLambdaS90S0210000_32.l0, (DataCenter) aLambdaS90S0210000_32.l1, aLambdaS90S0210000_32.z2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS90S0210000_32 aLambdaS90S0210000_32) {
        float f;
        DraweeController controller;
        View view;
        View view2 = ((ToolbarGiftBehavior) aLambdaS90S0210000_32.l1).k;
        if (view2 != null) {
            view2.setBackgroundResource(0);
        }
        if (GiftUtilsKt.LJIILLIIL() && !aLambdaS90S0210000_32.z2 && (view = ((ToolbarGiftBehavior) aLambdaS90S0210000_32.l1).p) != null) {
            view.setBackgroundResource(0);
        }
        HSImageView hSImageView = ((ToolbarGiftBehavior) aLambdaS90S0210000_32.l1).l;
        if (hSImageView == null || (controller = hSImageView.getController()) == null || controller.getAnimatable() == null) {
            if (!((ToolbarGiftBehavior) aLambdaS90S0210000_32.l1).r) {
                f = 38.0f;
            } else {
                f = 36.0f;
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) C1621630sBy.LIZIZ(f), (int) C1621630sBy.LIZIZ(f));
            layoutParams.addRule(12, -1);
            HSImageView hSImageView2 = ((ToolbarGiftBehavior) aLambdaS90S0210000_32.l1).l;
            if (hSImageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView2, layoutParams);
            }
            HSImageView hSImageView3 = ((ToolbarGiftBehavior) aLambdaS90S0210000_32.l1).l;
            if (hSImageView3 != null) {
                hSImageView3.requestLayout();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS90S0210000_32 aLambdaS90S0210000_32) {
        String str;
        List<C0CYW> list = (List) aLambdaS90S0210000_32.l0;
        if (list != null) {
            GiftDialogStateDataStore giftDialogStateDataStore = (GiftDialogStateDataStore) aLambdaS90S0210000_32.l1;
            boolean z = aLambdaS90S0210000_32.z2;
            for (C0CYW c0cyw : list) {
                String strLIZ = c0cyw.LIZ();
                if (Intrinsics.areEqual(strLIZ, "livesdk_gift_tab_show")) {
                    C1645770sou c1645770sou = giftDialogStateDataStore.p;
                    Map<String, String> mapLIZIZ = c0cyw.LIZIZ();
                    c1645770sou.getClass();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    TuplesKt.to("gift_panel_session_id", c1645770sou.y);
                    if (c1645770sou.g.isAnchor()) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    TuplesKt.to("is_anchor", str);
                    if (mapLIZIZ != null) {
                        linkedHashMap.putAll(mapLIZIZ);
                    }
                    c1645770sou.LJIIIZ(linkedHashMap);
                    c1645770sou.LJJLI("livesdk_gift_tab_show", linkedHashMap, !z);
                } else if (Intrinsics.areEqual(strLIZ, "livesdk_gift_show_send_show")) {
                    giftDialogStateDataStore.p.LJJJJJ(giftDialogStateDataStore.q.LJII().LIZ.size(), giftDialogStateDataStore.o.h.getIdString(), c0cyw.LIZIZ());
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS90S0210000_32(ToolbarGiftBehavior toolbarGiftBehavior, DataCenter dataCenter, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = toolbarGiftBehavior;
        this.l0 = dataCenter;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS90S0210000_32(Context context, DataCenter dataCenter, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = dataCenter;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS90S0210000_32(List list, List<C0CYW> list2, GiftDialogStateDataStore giftDialogStateDataStore, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l0 = list;
        this.l1 = list2;
        this.z2 = giftDialogStateDataStore;
    }
}
