package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.component;

import X.C039G;
import X.C0N6L;
import X.C0N6Q;
import X.C0O4K;
import X.C508780Jqb;
import X.C583870MoQ;
import X.C592600N5z;
import Y.ACListenerS51S0100000_14;
import android.graphics.drawable.Animatable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.MallFollowContext;
import com.ss.android.ugc.aweme.commerce.sdk.mall.view.MallSloganLoadingComponent;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MallFollowStatusComponent extends MallBaseViewComponent<C0N6L, MallFollowContext> {
    public static final /* synthetic */ Collection g;
    public SimpleDraweeView e;
    public final MallSloganLoadingComponent d = new MallSloganLoadingComponent();
    public final C592600N5z f = new BaseControllerListener<ImageInfo>() { // from class: X.0N5z
        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
        public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
            ImageInfo imageInfo = (ImageInfo) obj;
            SimpleDraweeView simpleDraweeView = this.LIZ.e;
            if (simpleDraweeView != null && imageInfo != null && imageInfo.getHeight() > 0) {
                simpleDraweeView.setAspectRatio(imageInfo.getWidth() / imageInfo.getHeight());
            }
        }
    };

    static {
        ArrayList arrayList = new ArrayList(3);
        g = arrayList;
        arrayList.add(new C0O4K(201, 0, MallPageState.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(202, 0, MallPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(203, 0, MallPageState.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final Collection<C0O4K<MallPageState>> getComponentMessages() {
        return g;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final String key() {
        return "MallFollowStatusComponent";
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent, X.InterfaceC202376140l
    public final View LJJJIL(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.e = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.wz8);
        return parent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent
    public final void LJ(int i, Bundle bundle, C039G c039g) {
        MutableLiveData<C583870MoQ> mutableLiveData;
        if (i == 201) {
            ((C0N6L) getViewModel()).c.observe(LIZJ(), new C508780Jqb(new ALambdaS898S0100000_14(this, 534)));
            return;
        }
        if (i == 202) {
            View view = this.c;
            if (view != null) {
                this.d.LIZJ(new ACListenerS51S0100000_14(this, 37), view);
            }
            this.d.LJII();
            C0N6Q c0n6q = ((MallFollowContext) LIZLLL()).LJI;
            if (c0n6q != null && (mutableLiveData = c0n6q.LJFF) != null) {
                mutableLiveData.observe(LIZJ(), new C508780Jqb(new ALambdaS898S0100000_14(this, 535)));
                return;
            }
            return;
        }
        if (i == 203) {
            this.d.LJ();
        }
    }
}
