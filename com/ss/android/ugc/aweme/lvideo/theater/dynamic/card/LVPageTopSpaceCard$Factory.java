package com.ss.android.ugc.aweme.lvideo.theater.dynamic.card;

import X.C09L0;
import X.C09L3;
import X.C09L5;
import X.C2392609Iz;
import Y.ACListenerS18S0200000_4;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.container.util.ResUtil;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.idl.CardType;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.TopPlaceHolderBlock;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS279S0300000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes45.dex */
public final class LVPageTopSpaceCard$Factory implements C09L3 {
    public static final /* synthetic */ KProperty<Object>[] LIZJ;
    public final Fragment LIZ;
    public final C2392609Iz LIZIZ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LVPageTopSpaceCard$Factory.class, "pageVM", "getPageVM()Lcom/ss/android/ugc/aweme/lvideo/theater/TheaterPageVM;", 0);
        Reflection.property1(propertyReference1Impl);
        LIZJ = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.C09L3
    public final C09L0 createViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new TopPlaceHolderBlock(parent, this.LIZ);
    }

    @Override // X.C09L3
    public final boolean LIZ(C09L5 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.LIZ == CardType.SPACE.getVALUE()) {
            return true;
        }
        return false;
    }

    public LVPageTopSpaceCard$Factory(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
        this.LIZIZ = new C2392609Iz(new ALambdaS279S0300000_4(fragment, new ALambdaS835S0100000_4(fragment, 570), (Function0) null, 18));
    }

    @Override // X.C09L3
    public final void LIZIZ(C09L0 holder, C09L5 data, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(data, "data");
        ResUtil.INSTANCE.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.itemView, new ViewGroup.LayoutParams(-1, ResUtil.LIZ(56.0f)));
        holder.itemView.requestLayout();
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS18S0200000_4(itemView, this, 242));
    }
}
