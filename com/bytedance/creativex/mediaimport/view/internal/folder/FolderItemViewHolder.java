package com.bytedance.creativex.mediaimport.view.internal.folder;

import X.AbstractC1359900lNp;
import X.InterfaceC568000M9j;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.creativex.mediaimport.repository.api.IFolderItem;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public abstract class FolderItemViewHolder<VIEW> extends AbstractC1359900lNp<IFolderItem> {
    public final Lazy c;
    public final TextView d;
    public final TextView e;

    public abstract void h2(InterfaceC568000M9j interfaceC568000M9j);

    public abstract SimpleDraweeView i2();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FolderItemViewHolder(View itemView, Function2<? super IFolderItem, ? super Integer, Unit> folderClickListener) {
        super(itemView, folderClickListener);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(folderClickListener, "folderClickListener");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29((FolderItemViewHolder) this, 57));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1_2_res_0x7f0ab80b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1_3_res_0x7f0ab80c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}
