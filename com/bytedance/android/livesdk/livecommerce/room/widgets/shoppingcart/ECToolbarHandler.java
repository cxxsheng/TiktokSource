package com.bytedance.android.livesdk.livecommerce.room.widgets.shoppingcart;

import X.C2347221Gnd;
import X.C2347231Gne;
import X.C625110OXa;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.IECToolbarHandler;
import com.bytedance.android.ec.adapter.api.message.model.RoomCartIcons;
import com.bytedance.android.ec.core.utils.ECLiveImageUtils;
import com.bytedance.android.ec.core.widget.ECNetImageView;
import com.bytedance.android.livesdk.livecommerce.room.widgets.shoppingcart.ECToolbarHandler;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECToolbarHandler implements IECToolbarHandler {
    public static final Lazy<Integer> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(114));
    public static boolean LIZIZ;
    public static boolean LIZJ;

    @Override // com.bytedance.android.ec.adapter.api.IECToolbarHandler
    public final void onDestroy() {
        LIZIZ = false;
        LIZJ = false;
    }

    @Override // com.bytedance.android.ec.adapter.api.IECToolbarHandler
    public final boolean onClick() {
        Integer value = LIZ.getValue();
        if (value != null && value.intValue() == 2) {
            LIZIZ = true;
        }
        LIZ("livesdk_click_fake_cart_entrance");
        return true;
    }

    public static void LIZ(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        linkedHashMap.put("enter_from", "live");
        linkedHashMap.put("ecom_group_type", "live");
        linkedHashMap.put("_param_live_platform", "live");
        C625110OXa.LJ(str, linkedHashMap);
    }

    @Override // com.bytedance.android.ec.adapter.api.IECToolbarHandler
    public final View getView(Context context) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        ECNetImageView eCNetImageView = new ECNetImageView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCNetImageView, new ViewGroup.LayoutParams(-1, -1));
        ShoppingCart.Companion.getClass();
        int iLIZ = C2347231Gne.LIZ(false);
        RoomCartIcons roomCartIcons = C2347221Gnd.LIZLLL;
        if (roomCartIcons != null && (str = roomCartIcons.staticIconUrl) != null) {
            ECLiveImageUtils.loadSimpleImage(eCNetImageView, str);
            GenericDraweeHierarchy hierarchy = eCNetImageView.getHierarchy();
            if (hierarchy != null) {
                hierarchy.setFailureImage(iLIZ);
            }
            GenericDraweeHierarchy hierarchy2 = eCNetImageView.getHierarchy();
            if (hierarchy2 != null) {
                hierarchy2.setPlaceholderImage(R.drawable.__res_0x7f0818d2);
            }
        } else {
            eCNetImageView.setImageResource(iLIZ);
        }
        eCNetImageView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0lQH
            public boolean a;

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                if (!this.a) {
                    this.a = true;
                    ECToolbarHandler.LIZJ = true;
                    this.b.getClass();
                    ECToolbarHandler.LIZ("livesdk_show_fake_cart_entrance");
                }
            }
        });
        return eCNetImageView;
    }
}
