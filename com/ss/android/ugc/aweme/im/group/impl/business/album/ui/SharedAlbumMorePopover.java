package com.ss.android.ugc.aweme.im.group.impl.business.album.ui;

import X.C0LVK;
import X.C555430Lje;
import X.C556850Llw;
import X.C556930Lm4;
import X.C559090LpY;
import X.C817760Vvn;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelper;
import com.bytedance.dux.popover.menu.DuxPopoverEntranceMenuView;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS236S0300000_13;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes18.dex */
public final class SharedAlbumMorePopover implements C0LVK {
    public boolean LIZ;

    /* JADX WARN: Type inference failed for: r1v4, types: [T, kotlin.jvm.internal.ALambdaS855S0100000_24] */
    @Override // X.C0LVK
    public final void LIZ(View targetView, C556930Lm4 media, Map<String, String> logExtra) throws Throwable {
        Activity activity;
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(media, "media");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        if (this.LIZ) {
            return;
        }
        Context context = targetView.getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            Pair[] pairArr = new Pair[1];
            String str = logExtra.get("enter_from");
            if (str == null) {
                str = "";
            }
            pairArr[0] = TuplesKt.to("enter_from", str);
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            this.LIZ = true;
            DuxPopover.Builder builder = new DuxPopover.Builder(activity);
            builder.setUseDefaultView(false);
            builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f060121));
            builder.LJJIIJZLJL = true;
            builder.setAutoDismissDelayMillis(Long.MIN_VALUE);
            builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.0eDo
                @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                public final void bubbleDismiss() {
                    this.LIZ.LIZ = false;
                }
            });
            DuxPopoverEntranceMenuView.Builder builder2 = new DuxPopoverEntranceMenuView.Builder(activity);
            builder2.LJ = Boolean.TRUE;
            C559090LpY c559090LpYLJIIIIZZ = media.LJIIIIZZ();
            if (c559090LpYLJIIIIZZ != null && c559090LpYLJIIIIZZ.LIZ()) {
                builder2.LIZIZ(C817760Vvn.LJFF(R.string.__res_0x7f114aa9), Integer.valueOf(R.drawable.im_ic_shared_album_remove), new ALambdaS236S0300000_13(media, (C556930Lm4) objectRef, (Ref.ObjectRef<Function0<Unit>>) mapMutableMapOf, (Map<String, String>) 19));
            }
            builder2.LIZIZ(C817760Vvn.LJFF(R.string.__res_0x7f114aaa), Integer.valueOf(R.drawable.__res_0x7f082b49), new ALambdaS236S0300000_13(media, (C556930Lm4) objectRef, (Ref.ObjectRef<Function0<Unit>>) mapMutableMapOf, (Map<String, String>) 20));
            DuxPopoverEntranceMenuView duxPopoverEntranceMenuViewLIZJ = builder2.LIZJ();
            duxPopoverEntranceMenuViewLIZJ.setElevation(100.0f);
            builder.setView(duxPopoverEntranceMenuViewLIZJ);
            builder.LIZ(80);
            DuxPopover duxPopoverBuild = builder.build();
            objectRef.element = new ALambdaS855S0100000_24(duxPopoverBuild, 617);
            PopoverHelper.LIZ.showPopoverSmartly(duxPopoverBuild, targetView, 80, true, 0.0f, 0, 0, false);
            C555430Lje.LIZLLL(String.valueOf(media.LIZIZ()), mapMutableMapOf, false);
            return;
        }
        C556850Llw.LIZ("MediaDeletePopover context is not activity", null);
    }
}
