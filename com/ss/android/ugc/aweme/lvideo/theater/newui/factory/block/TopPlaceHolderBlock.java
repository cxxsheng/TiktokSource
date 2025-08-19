package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block;

import X.C09H8;
import X.C09HQ;
import X.C09HR;
import X.C09L0;
import X.C10CN;
import X.C2392609Iz;
import X.InterfaceC2383809Fp;
import X.InterfaceC2392009It;
import Y.ACListenerS18S0200000_4;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LVCardSpanType;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS279S0300000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes45.dex */
public final class TopPlaceHolderBlock extends C09L0 {

    public static final class Factory implements InterfaceC2392009It {
        public static final /* synthetic */ KProperty<Object>[] LIZJ;
        public final Fragment LIZ;
        public final C2392609Iz LIZIZ;

        @Override // X.InterfaceC2392009It
        public final LVCardSpanType LIZ() {
            return LVCardSpanType.FULL_SPAN;
        }

        static {
            PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Factory.class, "pageVM", "getPageVM()Lcom/ss/android/ugc/aweme/lvideo/theater/TheaterPageVM;", 0);
            Reflection.property1(propertyReference1Impl);
            LIZJ = new KProperty[]{propertyReference1Impl};
        }

        @Override // X.InterfaceC2392009It
        public final boolean LIZIZ(InterfaceC2383809Fp blockBean) {
            Intrinsics.checkNotNullParameter(blockBean, "blockBean");
            return blockBean instanceof C09HR;
        }

        @Override // X.InterfaceC2392009It
        public final C09L0 createViewHolder(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return new TopPlaceHolderBlock(parent, this.LIZ);
        }

        public Factory(Fragment fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.LIZ = fragment;
            this.LIZIZ = new C2392609Iz(new ALambdaS279S0300000_4(fragment, new ALambdaS835S0100000_4(fragment, 570), (Function0) null, 26));
        }

        @Override // X.InterfaceC2392009It
        public final C09L0 LIZJ(ViewGroup parent, C10CN c10cn, C09H8 c09h8) {
            C10CN c10cn2 = C10CN.LIZ;
            Intrinsics.checkNotNullParameter(parent, "parent");
            return null;
        }

        @Override // X.InterfaceC2392009It
        public final void LIZLLL(C09L0 holder, InterfaceC2383809Fp data, int i) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(data, "data");
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS18S0200000_4(itemView, this, 246));
        }

        @Override // X.InterfaceC2392009It
        public final void LJ(C09L0 c09l0, InterfaceC2383809Fp interfaceC2383809Fp, int i, List<Object> list) {
            C09HQ.LIZ(c09l0, interfaceC2383809Fp, list);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TopPlaceHolderBlock(ViewGroup parent, Fragment fragment) throws Throwable {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2390, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }
}
